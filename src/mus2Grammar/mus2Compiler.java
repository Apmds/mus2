import org.antlr.v4.runtime.tree.ParseTree;
import org.stringtemplate.v4.ST;
import org.stringtemplate.v4.STGroup;
import org.stringtemplate.v4.STGroupFile;
import java.time.Instant;

import java.util.*;

import javax.swing.text.html.HTMLDocument.HTMLReader.IsindexAction;

@SuppressWarnings("CheckReturnValue")
public class mus2Compiler extends mus2ParserBaseVisitor<ST> {

   private enum tys{
      NUM, OBJ, STR, NONE
   }

   protected STGroup stg = null;
   private tys lastValCall_type = tys.NONE;

   private HashSet<String> alias = new HashSet<>();
   private HashMap<String, Vector<String>> beh_signatures = new HashMap<>();
   private HashMap<String,HashMap<String,tys>> vars_types = new HashMap<>();
   private String context = null;

   private boolean isInsideAlias = false;
   private HashSet<String> alias_capture = new HashSet<>();

   private ST getProperStringCast(tys t){
      if ( t.equals(tys.NUM) ) return stg.getInstanceOf("num2string");
      if ( t.equals(tys.OBJ) ) return stg.getInstanceOf("obj2string");
      return new ST("<val>");
   }

   @Override public ST visitMain(mus2Parser.MainContext ctx) {
      stg = new STGroupFile("./agent.stg");
      ST module = stg.getInstanceOf("module");

      List<ST> behaviors = new ArrayList<>();

      for (mus2Parser.CommandContext command : ctx.command()) {
         mus2Parser.CommandTypeContext typeCtx = command.commandType();

         if (typeCtx.agentBlock() != null) {
            ST agentBlock = visit(typeCtx.agentBlock());
            module.add("abody", agentBlock);
            continue;
         }

         ST behavior = visit(typeCtx.behaviorBlock());

         behaviors.add(behavior);

      }

      module.add("behbody", behaviors);
      return module;
   }

   @Override public ST visitCommand(mus2Parser.CommandContext ctx) {
      return new ST(""); // No need to process command directly, handled in visitMain
   }

   @Override public ST visitCommandType(mus2Parser.CommandTypeContext ctx) {
      return new ST(""); // No need to process command directly, handled in visitMain
   }

   @Override public ST visitAgentBlock(mus2Parser.AgentBlockContext ctx) {
      ST module = stg.getInstanceOf("abody");
      alias = new HashSet<>();

      // create context for this block
      context = "main";
      vars_types.put(context,new HashMap<>());

      module.add("commands",visit(ctx.body()));


      return module;
   }

   @Override public ST visitOutputDef(mus2Parser.OutputDefContext ctx) {
       return null; // never reaches this point
   }

   @Override public ST visitBehaviorBlock(mus2Parser.BehaviorBlockContext ctx) {
      String name = ctx.NAME().getText();
      ST module = stg.getInstanceOf("behavior");
      module.add("name", name);
      alias = new HashSet<>();

      // create context for this block
      context = name;
      vars_types.put(context,new HashMap<>());

      Vector<String> signature = new Vector<>();
      beh_signatures.put(name,signature);

      // process behaviour body lines
      ArrayList<ST> vars = new ArrayList<>();
      ArrayList<ST>vars_with_vals = new ArrayList<>();

      // read all inputs
      for ( mus2Parser.InputDefContext i : ctx.inputDef() ){
          ST res = visit(i);
         if (res.getAttribute("content") != null){
             vars_with_vals.add(res);
             continue;
         }
          vars.add(visit(i));

         signature.add(i.NAME().getText());
      }

      // create behaviour body
      ST body = stg.getInstanceOf("behbody");
      body.add("varArg",vars);
      body.add("varArg", vars_with_vals);
      body.add("command",visit(ctx.body()));

      if ( ctx.outputDef() != null){
        String outputName = ctx.outputDef().NAME().getText();
        ST dtype = visit(ctx.outputDef().dataType());
        body.add("outputName", outputName);
        body.add("outputType", dtype);
        module.add("outputType", dtype);
      }

      // mix everything
      module.add("behbody",body);

      return module;
   }

   @Override public ST visitBody(mus2Parser.BodyContext ctx) {
      // body is equal for all
      ArrayList<ST> lines = new ArrayList<>();


      for (mus2Parser.BodyContentContext child : ctx.bodyContent()){

         ST line = visit(child);
         lines.add(line);
      }

      ST module = stg.getInstanceOf("body");
      module.add("lines",lines);

      return module;
   }

   @Override public ST visitBodyContent(mus2Parser.BodyContentContext ctx) {
      for (ParseTree t : ctx.children){
         return visit(t);
      }
      return new ST(""); // never reaches this point
   }

   @Override public ST visitBodyLine(mus2Parser.BodyLineContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitMoveCall(mus2Parser.MoveCallContext ctx) {
      ST module = stg.getInstanceOf("move");

      ArrayList<ST> lines = new ArrayList<>();
      for ( mus2Parser.MoveContentContext c: ctx.moveContent()){
         lines.add(visit(c));
      }

      module.add("lines",lines);

      return module;
   }

   @Override public ST visitMoveContent(mus2Parser.MoveContentContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitTwistCall(mus2Parser.TwistCallContext ctx) {
      ST module = stg.getInstanceOf("twist");

      // get params
      int side = (ctx.LEFT() != null) ? -1 : 1;
      ST angular_speed = visit(ctx.expr());

      // fill module
      module.add("side",side);
      module.add("angular_speed",angular_speed);

      return module;
   }

   @Override public ST visitConnectCall(mus2Parser.ConnectCallContext ctx) {
      ST module = stg.getInstanceOf("connect");
      boolean h = false;
      boolean n = false;
      if (ctx.withCall() != null ){
        for (mus2Parser.ArgumentContext c : ctx.withCall().argument()) {
            if (c.NAME().getText().equals("name")) {
                module.add("name", visit(c.expr()));
                n = true;
            }
            if (c.NAME().getText().equals("host")) {
                module.add("host", visit(c.expr()));
                h = true;
            }
        }
      }

      if ( !h ) module.add("host","\"127.0.0.1\"");
      if ( !n ) module.add("name","\"little_mouse" + Instant.now()+"\"");

      return module;
   }

   @Override public ST visitDec(mus2Parser.DecContext ctx) {
      ST module = stg.getInstanceOf("varDec");

      // var type ( const/var)
      String type = ( ctx.CONST() != null ) ? "const" : "";
      module.add("type",type);

      // var dtype
      String dtype = visit(ctx.dataType()).render();
      module.add("dtype",dtype);

      // var name
      String name = ctx.NAME().getText();
      module.add("name",name);


      HashMap<String,tys> cntx_vars = vars_types.get(context);
      cntx_vars.put(name,lastValCall_type);


      return module;
   }

   @Override public ST visitVarDec(mus2Parser.VarDecContext ctx) {
      // process base declaration
      ST dec = visit(ctx.dec());

      // check if there is a direct assign
      if (ctx.EQUALS() != null){

         // process and add expr
         ST content = visit(ctx.expr());
         dec.add("content",content);
      }

      return dec;
   }

   @Override public ST visitVarAgn(mus2Parser.VarAgnContext ctx) {
      ST module = stg.getInstanceOf("varAgn");

      // process namee
      String name = ctx.NAME().getText();
      module.add("name",name);

      // process content
      ST content = visit(ctx.expr());
      module.add("content",content);

      return module;
   }

   @Override public ST visitExprPoint(mus2Parser.ExprPointContext ctx) {
      lastValCall_type = tys.OBJ;
      return visitChildren(ctx);
   }

   @Override public ST visitExprMember(mus2Parser.ExprMemberContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitExprListElement(mus2Parser.ExprListElementContext ctx) {
      ST module = stg.getInstanceOf("listElement");

      // name
      ST ob = visit(ctx.expr(0));
      String rendered = ob.render();
      if (alias.contains(rendered)){
         rendered = rendered +"()";
      }
      module.add("name",rendered);

      //index
      ST i = visit(ctx.expr(1));
      module.add("i",i);

      return module;
   }

   @Override public ST visitExprText(mus2Parser.ExprTextContext ctx) {
      lastValCall_type = tys.STR;
      return visitChildren(ctx);
   }

   @Override public ST visitExprLoadScene(mus2Parser.ExprLoadSceneContext ctx) {
      lastValCall_type = tys.OBJ;
      return visitChildren(ctx);
   }

   @Override public ST visitExprList(mus2Parser.ExprListContext ctx) {
      lastValCall_type = tys.OBJ;
      ArrayList<ST>content = new ArrayList<>();
      for ( mus2Parser.ExprContext c : ctx.expr()){
         content.add(visit(c));
      }

      // create module
      ST module = stg.getInstanceOf("vector");
      module.add("content",content);

      return module;
   }

   @Override public ST visitExprCast(mus2Parser.ExprCastContext ctx) {

      String s = ((mus2Parser.NumExprCastContext) ctx.cast()).dataType().getText();

      if ( s.equals("string")) lastValCall_type = tys.STR;
      else if ( s.equals("angle") || s.equals("beacon")
              || s.equals("target") || s.equals("pose")
              || s.equals("point") || s.equals("wall")
              || s.equals("scene")) lastValCall_type = tys.OBJ;
      else lastValCall_type = tys.NUM;

      return visitChildren(ctx);
   }

   @Override public ST visitWaitCall(mus2Parser.WaitCallContext ctx) {
      ST module = stg.getInstanceOf("wait");
      module.add("duration", visit(ctx.expr()));
      return module;
   }

   @Override public ST visitTurnLedOn(mus2Parser.TurnLedOnContext ctx) {
      String led = ctx.led.getText();

      // finish light is diff from the others
      if ( led.equals("finish")) return stg.getInstanceOf("finish");

      ST module = stg.getInstanceOf("switchLed");
      module.add("led",led);
      module.add("val","true");

      return module;
   }

   @Override public ST visitTurnLedOff(mus2Parser.TurnLedOffContext ctx) {
      String led = ctx.led.getText();

      ST module = stg.getInstanceOf("switchLed");
      module.add("led",led);
      module.add("val","false");

      return module;
   }

   @Override public ST visitWithCall(mus2Parser.WithCallContext ctx) {
       return new ST("");
   }

   @Override public ST visitRotateCall(mus2Parser.RotateCallContext ctx) {
      ST module = stg.getInstanceOf("rotate");
      int side = (ctx.LEFT() != null )? -1 : 1;
      module.add("expr",visit(ctx.expr()));
      module.add("side",side);

      return module;
   }

   @Override public ST visitSpeedCall(mus2Parser.SpeedCallContext ctx) {
      ST module = stg.getInstanceOf("speed");
      module.add("speed",visit(ctx.expr()));
      return module;
   }

   @Override public ST visitCompassCall(mus2Parser.CompassCallContext ctx) {
      return stg.getInstanceOf("compassSense");
   }

   @Override public ST visitStopCall(mus2Parser.StopCallContext ctx) {
      return stg.getInstanceOf("stop");
   }

   @Override public ST visitInputDef(mus2Parser.InputDefContext ctx) {
      ST module = stg.getInstanceOf("varArg");
      module.add("dtype", visit(ctx.dataType()));
      String name = ctx.NAME().getText();

      HashMap<String,tys> cntx_vars = vars_types.get(context);
      cntx_vars.put(name,lastValCall_type);


      module.add("name", name);
      if (ctx.EQUALS() != null) {
         // if there is a default value, add it
         ST content = visit(ctx.expr());
         module.add("content", content);
      }
      return module;
   }

   @Override public ST visitBeaconSense(mus2Parser.BeaconSenseContext ctx) {
      ST module = stg.getInstanceOf("beaconSense");
      module.add("id",visit(ctx.expr()));
      return module;
   }

   @Override public ST visitBeaconCount(mus2Parser.BeaconCountContext ctx) {
      return stg.getInstanceOf("beaconCount");
   }

   @Override public ST visitMusValue(mus2Parser.MusValueContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitPointFromExpr(mus2Parser.PointFromExprContext ctx) {

      // find x and y
      ST x = visit(ctx.expr(0));
      ST y = visit(ctx.expr(1));

      // create point
      ST module =  stg.getInstanceOf("point");
      module.add("x",x);
      module.add("y",y);

      return module;
   }


   @Override public ST visitPointGps(mus2Parser.PointGpsContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitPointVar(mus2Parser.PointVarContext ctx) {
        lastValCall_type = tys.OBJ;
        String to_add = ctx.NAME().getText();
        if ( isInsideAlias ){
            alias_capture.add(to_add);
        }
        if (alias.contains(to_add)){
            to_add = to_add + "()";
        }
        return new ST(to_add);
    }

    @Override public ST visitPointFromMemberAccess(mus2Parser.PointFromMemberAccessContext ctx) {
       lastValCall_type = tys.OBJ;
      return visit(ctx.memberAccess());
    }

   @Override public ST visitPointDistance(mus2Parser.PointDistanceContext ctx) {

      // process values
      ST p1 = visit(ctx.point(0));
      ST p2 = visit(ctx.point(1));

      lastValCall_type = tys.NUM;

      ST module = stg.getInstanceOf("distance");
      module.add("op1",p1);
      module.add("op2",p2);

      return module;
   }

   @Override public ST visitNumExprCast(mus2Parser.NumExprCastContext ctx) {
      String dtype = ctx.dataType().getText().trim();
      ST value = visit(ctx.expr());
      ST module = null;
      if (dtype.equals("string")){
         module = stg.getInstanceOf("cast2String");
         module.add("content", value);
      }
      else if ( (dtype.equals("real") || dtype.equals("angle") || dtype.equals("integer")) && lastValCall_type.equals(tys.STR) ){
         module = stg.getInstanceOf("castString");
         module.add("content", value);
         module.add("dtype", dtype);

      }
      else{
         module = stg.getInstanceOf("cast");
         module.add("content", value);
         module.add("dtype", dtype);
      }
      return module;
   }

   @Override public ST visitNumExprBool(mus2Parser.NumExprBoolContext ctx) {
      lastValCall_type = tys.NUM;
      return new ST(ctx.BOOLEANV().getText());
   }

   @Override public ST visitUnarySign(mus2Parser.UnarySignContext ctx) {
      ST val = visit(ctx.expr());

      lastValCall_type = tys.NUM;

      ST st = new ST("<sg><val>");
      st.add("sg", ctx.op.getText());
      st.add("val", val);
      return st;
   }

   @Override public ST visitBitOr(mus2Parser.BitOrContext ctx) {
      ST module = stg.getInstanceOf("bitOr");

      lastValCall_type = tys.NUM;

      module.add("op1",visit(ctx.op1));
      module.add("op2",visit(ctx.op2));
      return module;
   }

   @Override public ST visitNumExprParenthesis(mus2Parser.NumExprParenthesisContext ctx) {
      ST module = new ST("(<val>)");
      lastValCall_type = tys.NUM;
      module.add("val",visit(ctx.expr()) );
      return module;
   }

   @Override public ST visitAddSub(mus2Parser.AddSubContext ctx) {
      ST module = stg.getInstanceOf("expression");
      tys s1;
      tys s2;

      ST e1 = visit(ctx.op1);
      s1 = lastValCall_type;

      ST e2 = visit(ctx.op2);
      s2 = lastValCall_type;

      ST to_add1;
      ST to_add2;

      if ( s1.equals(tys.STR) && !s2.equals(tys.STR) ){
         // e1 is string and s2 is not
         to_add1 = e1;
         to_add2 = getProperStringCast(s2);
         to_add2.add("val",e2);
         lastValCall_type = tys.STR;
      }
      else if ( !s1.equals(tys.STR) && s2.equals(tys.STR) ){
         to_add2 = e2;
         to_add1 = getProperStringCast(s1);
         to_add1.add("val",e1);
         lastValCall_type = tys.STR;

      }
      else {
         to_add1 = e1;
         to_add2 = e2;
         // lastCallType keeps the same as it was in expression2
      }

      module.add("op1", to_add1);
      module.add("op", ctx.op.getText());
      module.add("op2", to_add2);

      return module;
   }

   @Override public ST visitBitShift(mus2Parser.BitShiftContext ctx) {

      lastValCall_type = tys.NUM;

      boolean left = ctx.op.getText().equals("<<");
      String module_name = left? "bitShiftL" : "bitShiftR";
      ST module = stg.getInstanceOf(module_name);
      module.add("op1",visit(ctx.op1));
      module.add("op2",visit(ctx.op2));
      return module;
   }

   @Override public ST visitRelational(mus2Parser.RelationalContext ctx) {
      ST module = stg.getInstanceOf("relational");
      module.add("op1", visit(ctx.op1));
      module.add("op2", visit(ctx.op2));

      lastValCall_type = tys.NUM;

      // map operators
      String op = ctx.op.getText();
      if ( op.equals("=")) op = "==";
      if (op.equals("<>")) op = "!=";

      module.add("op",op);
      return module;
   }

   @Override public ST visitNumExprToDegrees(mus2Parser.NumExprToDegreesContext ctx) {
      ST module = stg.getInstanceOf("degrees");
      module.add("val", visit(ctx.expr()));
      lastValCall_type = tys.NUM;

      return module;
   }

   @Override public ST visitNumFromMus(mus2Parser.NumFromMusContext ctx) {
      lastValCall_type = tys.NUM;
      return visitChildren(ctx);
   }

   @Override public ST visitPrefix(mus2Parser.PrefixContext ctx) {
      String op = ctx.op.getText();

      lastValCall_type = tys.NUM;

      ST module = stg.getInstanceOf("prefix");
      ST val = visit(ctx.expr());
      module.add("op",op);
      module.add("val",val);

      return module;
   }

   @Override public ST visitNumExprInt(mus2Parser.NumExprIntContext ctx) {

      lastValCall_type = tys.NUM;
      return new ST(ctx.INTEGERV().getText());
   }

   @Override public ST visitLogicalOr(mus2Parser.LogicalOrContext ctx) {
      ST module = stg.getInstanceOf("logicalOr");

      lastValCall_type = tys.NUM;

      module.add("op1",visit(ctx.op1));
      module.add("op2",visit(ctx.op2));
      return module;
   }

   @Override public ST visitNumExprName(mus2Parser.NumExprNameContext ctx) {
      String v = ctx.NAME().getText();
      String to_add;
      if ( isInsideAlias ){
          alias_capture.add(v);
      }
      if (alias.contains(v)){
         to_add = v + "()";
      }
      else {
         to_add = v;
      }
      lastValCall_type = vars_types.get(context).get(v);
      return new ST(to_add);
   }

   @Override public ST visitNumExprReal(mus2Parser.NumExprRealContext ctx) {
      lastValCall_type = tys.NUM;
      return new ST(ctx.REALV().getText());
   }

   @Override public ST visitPostfix(mus2Parser.PostfixContext ctx) {
      String op = ctx.op.getText();

      lastValCall_type = tys.NUM;

      ST module = stg.getInstanceOf("postfix");
      ST val = visit(ctx.expr());
      module.add("op",op);
      module.add("val",val);

      return module;
   }

   @Override public ST visitExport(mus2Parser.ExportContext ctx){
      ST ftype = visit(ctx.filetype());

      String name = ctx.NAME().getText();
      // check if it is a alais
      if ( alias.contains(name) ){
         name = name + "()";
      }

      ST module = stg.getInstanceOf("export");
      module.add("name",name);
      module.add("ftype",ftype);
      return module;
   }

   @Override public ST visitXMLFileType(mus2Parser.XMLFileTypeContext ctx ){
      return new ST (ctx.getText().toUpperCase());
   }

   @Override public ST visitNumExprOpPoint(mus2Parser.NumExprOpPointContext ctx) {
      lastValCall_type = tys.OBJ;

      return visitChildren(ctx);
   }

   @Override public ST visitBitXor(mus2Parser.BitXorContext ctx) {
      ST module = stg.getInstanceOf("bitXor");
      module.add("op1",visit(ctx.op1));
      module.add("op2",visit(ctx.op2));
      return module;
   }

   @Override public ST visitMultDivMod(mus2Parser.MultDivModContext ctx) {
      ST module = stg.getInstanceOf("expression");
      lastValCall_type = tys.NUM;
      module.add("op1", visit(ctx.op1));
      module.add("op2", visit(ctx.op2));
      module.add("op", ctx.op.getText());
      return module;
   }

   @Override public ST visitLogicalAnd(mus2Parser.LogicalAndContext ctx) {
      ST module = stg.getInstanceOf("logicalAnd");
      lastValCall_type = tys.NUM;
      module.add("op1",visit(ctx.op1));
      module.add("op2",visit(ctx.op2));
      return module;
   }

   @Override public ST visitBitAnd(mus2Parser.BitAndContext ctx) {
      ST module = stg.getInstanceOf("bitAnd");
      lastValCall_type = tys.NUM;
      module.add("op1",visit(ctx.op1));
      module.add("op2",visit(ctx.op2));
      return module;
   }

   @Override public ST visitAtan(mus2Parser.AtanContext ctx) {
      ST name = visit(ctx.expr());
      ST module = stg.getInstanceOf("pointAtan");
      lastValCall_type = tys.NUM;
      module.add("name",name);
      return module;
   }

   @Override public ST visitMemberAccess(mus2Parser.MemberAccessContext ctx) {
      ST module = stg.getInstanceOf("objMemberAccess");
      module.add("obj_name", ctx.NAME().getText());

      List<String> to_add = new ArrayList<>();

      for (mus2Parser.MemberContext m : ctx.member() ) {
         String temp = visit(m).render();
         temp = Character.toUpperCase(temp.charAt(0)) + temp.substring(1);
         String call = String.format("get%s()",temp);
         to_add.add(call);

      }

      module.add("access",to_add);
      return module;
   }

   @Override public ST visitMember(mus2Parser.MemberContext ctx) {
      String temp = ctx.getText();
      if ( temp.equals("x") || temp.equals("y")
              || temp.equals("id") || temp.equals("H")) lastValCall_type = tys.NUM;
      else lastValCall_type= tys.OBJ;

      return new ST (temp);
   }

   @Override public ST visitAngleType(mus2Parser.AngleTypeContext ctx) {
      lastValCall_type = tys.OBJ;
      return new ST(ctx.getText());
   }

   @Override public ST visitWallType(mus2Parser.WallTypeContext ctx) {
      lastValCall_type = tys.OBJ;
      return new ST(ctx.getText());
   }

   @Override public ST visitTargetType(mus2Parser.TargetTypeContext ctx) {
      lastValCall_type = tys.OBJ;
      return new ST(ctx.getText());
   }

   @Override public ST visitBeaconType(mus2Parser.BeaconTypeContext ctx) {
      lastValCall_type = tys.OBJ;
      return new ST(ctx.getText());
   }

   @Override public ST visitRealType(mus2Parser.RealTypeContext ctx) {
      lastValCall_type = tys.NUM;
      return new ST(ctx.getText());
   }

   @Override public ST visitIntegerType(mus2Parser.IntegerTypeContext ctx) {
      lastValCall_type = tys.NUM;
      return new ST(ctx.getText());
   }

   @Override public ST visitStringType(mus2Parser.StringTypeContext ctx) {
      lastValCall_type = tys.STR;
      return new ST(ctx.getText());
   }

   @Override public ST visitSceneType(mus2Parser.SceneTypeContext ctx) {
      lastValCall_type = tys.OBJ;
      return new ST(ctx.getText());
   }

   @Override public ST visitBooleanType(mus2Parser.BooleanTypeContext ctx) {
      lastValCall_type = tys.NUM;
      return new ST(ctx.getText());
   }

   @Override public ST visitPointType(mus2Parser.PointTypeContext ctx) {
      lastValCall_type = tys.OBJ;
      return new ST(ctx.getText());
   }

   @Override public ST visitListType(mus2Parser.ListTypeContext ctx) {
      lastValCall_type = tys.OBJ;
      ST module = stg.getInstanceOf("vector");
      module.add("of",visit(ctx.dataType()));
      return module;
   }

   @Override public ST visitTextRead(mus2Parser.TextReadContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitTextDirect(mus2Parser.TextDirectContext ctx) {
      ST st = new ST("<val>");
      st.add("val",ctx.TEXT().getText());
      return st;
   }

   @Override public ST visitLoadCall(mus2Parser.LoadCallContext ctx) {
      ST module = stg.getInstanceOf("load");
      if (ctx.NAME() != null){
         String name = ctx.NAME().getText();
         module.add("name",name);
      }
      else{
         ST v = visit(ctx.textExpr());
         module.add("name",v);
      }
      return module;
   }

   @Override public ST visitReadCall(mus2Parser.ReadCallContext ctx) {
      ST module = stg.getInstanceOf("readVar");
      ST text = visit(ctx.textExpr());
      module.add("text",text);
      return module;
   }


   @Override public ST visitRunCall(mus2Parser.RunCallContext ctx) {
      ST module = stg.getInstanceOf("behRun");

      String name =ctx.NAME(0).getText();
      module.add("behavior", name);

      Vector<String> signature = beh_signatures.get(name);
      mus2Parser.WithCallContext withCtx = ctx.withCall();
      Map<String, ST> processedArgs = new HashMap<>();

      if (withCtx != null){
        for (mus2Parser.ArgumentContext argCtx : withCtx.argument()){
            ST arg = visit(argCtx);
            String argName = argCtx.NAME().getText();
            processedArgs.put(argName,arg);
            }
      }

      for ( String s: signature){
          if ( processedArgs.containsKey(s)){
              module.add("args",processedArgs.get(s));
          }
      }

      if ( ctx.TO() != null ){
          module.add("to",ctx.NAME(1).getText());
      }

      return module;
   }

   @Override public ST visitArgument(mus2Parser.ArgumentContext ctx) {
      return new ST(visit(ctx.expr())); // already processed
   }

   @Override public ST visitPrintCall(mus2Parser.PrintCallContext ctx) {
      ST module = stg.getInstanceOf("printCall");
      for (mus2Parser.ExprContext val : ctx.expr()) {
         module.add("content", visit(val));
      }
      return module;
   }

   @Override public ST visitAliasDef(mus2Parser.AliasDefContext ctx) {
      ST module = stg.getInstanceOf("alias");

      // get parameters
      String name = ctx.NAME().getText();

      isInsideAlias = true;
      ST function = visit(ctx.expr());
      isInsideAlias = false;

      alias.add(name);
      vars_types.get(context).put(name,lastValCall_type);

      // add to module
      module.add("name",name);
      module.add("function",function);

      for ( String s : this.alias_capture ) {
        module.add("capture",s);
      }

      return module;
   }

   @Override public ST visitWhileCall(mus2Parser.WhileCallContext ctx) {
      ST condition = visit(ctx.expr());
      ST body = visit(ctx.body());
      ST module = stg.getInstanceOf("while");
      module.add("cond",condition);
      module.add("body",body);

      return module;
   }

   @Override public ST visitIfCall(mus2Parser.IfCallContext ctx) {
      List<ST> parts = new ArrayList<>();

      // visit if statement
      ST cond0 = visit(ctx.expr(0));
      ST body0 = visit(ctx.body(0));

      ST ifPart = stg.getInstanceOf("if");
      ifPart.add("cond", cond0);
      ifPart.add("body", body0);
      parts.add(ifPart);

      // visit elif statements
      int num_elifs = ctx.IF().size() -1;
      for ( int i = 0; i < num_elifs; ++i ){
         ST condei = visit ( ctx.expr(i+1));
         ST bodyei = visit(ctx.body(i+1));
         ST elif = stg.getInstanceOf("elif");
         elif.add("cond",condei);
         elif.add("body",bodyei);
         parts.add(elif);
      }

      // process else statement
      boolean has_else = ctx.ELSE().size() > num_elifs;
      int lastP  = ctx.body().size()-1;

      if( has_else ) {
         ST elseP = stg.getInstanceOf("else");
         elseP.add("body", visit(ctx.body(lastP)));
         parts.add(elseP);
      }

      ST res = stg.getInstanceOf("manyParts");
      res.add("parts", parts);
      return res;
   }

   @Override public ST visitForeachCall(mus2Parser.ForeachCallContext ctx) {
      String varName = ctx.NAME().getText();
      if (alias.contains(varName)){
         varName  = varName +"()";
      }
      ST source = visit(ctx.expr());
      ST body = visit(ctx.body());

      ST module = stg.getInstanceOf("foreach");
      module.add("varName",varName);
      module.add("source",source);
      module.add("body",body);

      return module;
   }

   @Override public ST visitTargetSense(mus2Parser.TargetSenseContext ctx) {

      ST module = stg.getInstanceOf("targetSense");

      // gte id
      ST id = visit(ctx.expr());
      module.add("id",id);

      return module;
   }

   @Override public ST visitTargetCount(mus2Parser.TargetCountContext ctx) {
      return stg.getInstanceOf("targetCount");
   }

   @Override public ST visitFloorCall(mus2Parser.FloorCallContext ctx) {
      return stg.getInstanceOf("groundSense");
   }

   @Override public ST visitGpsCall(mus2Parser.GpsCallContext ctx) {
      return stg.getInstanceOf("gps");
   }

   @Override public ST visitInfraredCall(mus2Parser.InfraredCallContext ctx) {
      ST module = stg.getInstanceOf("infraredCall");
      ST dir = visit(ctx.expr());
      module.add("dir",dir);
      return module;
   }

   @Override public ST visitBumperCall(mus2Parser.BumperCallContext ctx) {
      return stg.getInstanceOf("bumper");
   }

   @Override public ST visitLedSense(mus2Parser.LedSenseContext ctx) {
        ST module = stg.getInstanceOf("ledSense");
        String led = ctx.led.getText();
        module.add("led", led);
        return module;
   }

   @Override public ST visitPoseFromExpr(mus2Parser.PoseFromExprContext ctx) {

      lastValCall_type = tys.OBJ;

       // find x and y
       ST x = visit(ctx.expr(0));
       ST y = visit(ctx.expr(1));
       ST h = visit(ctx.expr(2));

       // create point
       ST module =  stg.getInstanceOf("pose");
       module.add("x",x);
       module.add("y",y);
       module.add("h",h);

       return module;
   }

   @Override public ST visitPoseType(mus2Parser.PoseTypeContext ctx) {
      lastValCall_type = tys.OBJ;
      return new ST(ctx.getText());
   }

   @Override public ST visitPoseVar(mus2Parser.PoseVarContext ctx) {
      lastValCall_type = tys.OBJ;
      String to_add = ctx.NAME().getText();
      if ( isInsideAlias ){
          alias_capture.add(to_add);
      }
        if (alias.contains(to_add)){
                to_add = to_add + "()";
        }

      return new ST(to_add);
   }
   @Override public ST visitPoseFromMemberAccess(mus2Parser.PoseFromMemberAccessContext ctx) {
       return visit(ctx.memberAccess());
   }
}
