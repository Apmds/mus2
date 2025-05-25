import org.antlr.v4.runtime.tree.ParseTree;
import org.stringtemplate.v4.ST;
import org.stringtemplate.v4.STGroup;
import org.stringtemplate.v4.STGroupFile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@SuppressWarnings("CheckReturnValue")
public class mus2Compiler extends mus2ParserBaseVisitor<ST> {
   protected STGroup stg = null;
   protected String withCallContext = null;
   private String lastValCall_type = "";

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
      module.add("commands",visit(ctx.body()));
      return module;
   }

   @Override public ST visitBehaviorBlock(mus2Parser.BehaviorBlockContext ctx) {
      String name = ctx.NAME().getText();
      ST module = stg.getInstanceOf("behavior");
      module.add("name", name);

      // process behaviour body lines
      ArrayList<ST> vars = new ArrayList<>();

      // read all inputs
      for ( mus2Parser.InputDefContext i : ctx.inputDef() ){
         vars.add(visit(i));
      }

      // create behaviour body
      ST body = stg.getInstanceOf("behbody");
      body.add("varArg",vars);
      body.add("command",visit(ctx.body()));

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
      ST angular_speed = visit(ctx.numExpr());

      // fill module
      module.add("side",side);
      module.add("angular_speed",angular_speed);

      return module;
   }

   @Override public ST visitConnectCall(mus2Parser.ConnectCallContext ctx) {
      ST module = stg.getInstanceOf("commands");
      withCallContext = "connect";
      module.add("command", visit(ctx.withCall()));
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

      return module;
   }

   @Override public ST visitVarDec(mus2Parser.VarDecContext ctx) {
      // process base declaration
      ST dec = visit(ctx.dec());

      // check if there is a direct assign
      if (ctx.EQUALS() != null){

         // process and add expr
         ST content = visit(ctx.anyExpr());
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
      ST content = visit(ctx.anyExpr());
      module.add("content",content);

      return module;
   }

   @Override public ST visitExprNum(mus2Parser.ExprNumContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitExprPoint(mus2Parser.ExprPointContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitExprMember(mus2Parser.ExprMemberContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitExprListElement(mus2Parser.ExprListElementContext ctx) {
      ST module = stg.getInstanceOf("listElement");

      // name
      String name = ctx.NAME().getText();
      module.add("name",name);

      //index
      ST i = visit(ctx.numExpr());
      module.add("i",i);

      return module;
   }

   @Override public ST visitExprText(mus2Parser.ExprTextContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitExprLoadScene(mus2Parser.ExprLoadSceneContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitExprList(mus2Parser.ExprListContext ctx) {
      ArrayList<ST>content = new ArrayList<>();
      for ( mus2Parser.AnyExprContext c : ctx.anyExpr()){
         content.add(visit(c));
      }

      // create module
      ST module = stg.getInstanceOf("vector");
      module.add("content",content);

      return module;
   }

   @Override public ST visitExprCast(mus2Parser.ExprCastContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitWaitCall(mus2Parser.WaitCallContext ctx) {
      ST module = stg.getInstanceOf("wait");
      module.add("duration", visit(ctx.numExpr()));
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
      module.add("val","true");

      return module;
   }

   @Override public ST visitWithCall(mus2Parser.WithCallContext ctx) {
      ST module = new ST("");
      if (withCallContext != null)
         if (withCallContext.equals("connect")) {
            module = stg.getInstanceOf("connect");
            for (mus2Parser.ArgumentContext c : ctx.argument()) {
               if (c.NAME().getText().equals("name")) {
                  module.add("name", visit(c.anyExpr()));
               }
               if (c.NAME().getText().equals("host")) {
                  module.add("host", visit(c.anyExpr()));
               }
            }
         }
      return module;
   }

   @Override public ST visitRotateCall(mus2Parser.RotateCallContext ctx) {
      ST module = stg.getInstanceOf("rotate");
      int side = (ctx.LEFT() != null )? -1 : 1;
      module.add("expr",visit(ctx.numExpr()));
      module.add("side",side);

      return module;
   }

   @Override public ST visitSpeedCall(mus2Parser.SpeedCallContext ctx) {
      ST module = stg.getInstanceOf("speed");
      module.add("speed",visit(ctx.numExpr()));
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
      module.add("name", ctx.NAME().getText());
      return module;
   }

   @Override public ST visitBeaconSense(mus2Parser.BeaconSenseContext ctx) {
      ST module = stg.getInstanceOf("beaconSense");
      module.add("id",visit(ctx.numExpr()));
      return module;
   }

   @Override public ST visitBeaconCount(mus2Parser.BeaconCountContext ctx) {
      return stg.getInstanceOf("beaconCount");
   }

   @Override public ST visitMusValue(mus2Parser.MusValueContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitPointVar(mus2Parser.PointVarContext ctx) {
      return new ST(ctx.NAME().getText());
   }

   @Override public ST visitPointFromMemberAccess(mus2Parser.PointFromMemberAccessContext ctx) {
      return visit(ctx.memberAccess());
   }

   @Override public ST visitPointFromExpr(mus2Parser.PointFromExprContext ctx) {

      // find x and y
      ST x = visit(ctx.numExpr(0));
      ST y = visit(ctx.numExpr(1));

      // create point
      ST module =  stg.getInstanceOf("point");
      module.add("x",x);
      module.add("y",y);

      return module;
   }

   @Override public ST visitPointDirect(mus2Parser.PointDirectContext ctx) {
      String all = ctx.POINTV().getText().replace("(","").replace(")","");
      String[] parts = all.split(",");
      String x = parts[0];
      String y = parts[1];

      ST module = stg.getInstanceOf("point");
      module.add("x",x);
      module.add("y",y);

      return module;
   }

   @Override public ST visitPointGps(mus2Parser.PointGpsContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitPointDistance(mus2Parser.PointDistanceContext ctx) {

      // process values
      ST p1 = visit(ctx.point(0));
      ST p2 = visit(ctx.point(1));

      ST module = stg.getInstanceOf("distance");
      module.add("op1",p1);
      module.add("op2",p2);

      return module;
   }

   @Override public ST visitNumExprCast(mus2Parser.NumExprCastContext ctx) {
      String dtype = ctx.dataType().getText().trim();
      ST value = visit(ctx.anyExpr());
      ST module = null;
      if (dtype.equals("string")){
         module = stg.getInstanceOf("cast2String");
         module.add("content", value);
      }
      else if ( (dtype.equals("real") || dtype.equals("angle") || dtype.equals("integer")) && lastValCall_type.equals("text") ){
         module = stg.getInstanceOf("castString");
         module.add("content", value);
         module.add("dtype", dtype);

      }
      else{
         module = stg.getInstanceOf("cast");
         module.add("content", value);
         module.add("dtype", dtype);
      }
      lastValCall_type = "";
      return module;
   }

   @Override public ST visitNumExprBool(mus2Parser.NumExprBoolContext ctx) {
      return new ST(ctx.BOOLEANV().getText());
   }

   @Override public ST visitUnarySign(mus2Parser.UnarySignContext ctx) {
      ST val = visit(ctx.numExpr());

      ST st = new ST("<sg><val>");
      st.add("sg", ctx.op.getText());
      st.add("val", val);

      return st;
   }

   @Override public ST visitBitOr(mus2Parser.BitOrContext ctx) {
      ST module = stg.getInstanceOf("bitOr");
      module.add("op1",visit(ctx.op1));
      module.add("op2",visit(ctx.op2));
      return module;
   }

   @Override public ST visitNumExprParenthesis(mus2Parser.NumExprParenthesisContext ctx) {
      ST module = new ST("(<val>)");
      module.add("val",visit(ctx.numExpr()) );
      return module;
   }

   @Override public ST visitAddSub(mus2Parser.AddSubContext ctx) {
      ST module = stg.getInstanceOf("expression");
      if (lastValCall_type.equals("expr")) {
         lastValCall_type = "num";
      }
      module.add("op1", ctx.op1.getText());
      module.add("op", ctx.op.getText());
      module.add("op2", ctx.op2.getText());
      return module;
   }

   @Override public ST visitBitShift(mus2Parser.BitShiftContext ctx) {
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

      // map operators
      String op = ctx.op.getText();
      if ( op.equals("=")) op = "==";
      if (op.equals("<>")) op = "!=";

      module.add("op",op);
      return module;
   }

   @Override public ST visitNumExprToDegrees(mus2Parser.NumExprToDegreesContext ctx) {
      ST module = stg.getInstanceOf("degrees");
      module.add("val", visit(ctx.numExpr()));

      return module;
   }

   @Override public ST visitNumFromMus(mus2Parser.NumFromMusContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitPrefix(mus2Parser.PrefixContext ctx) {
      String op = ctx.op.getText();

      ST module = stg.getInstanceOf("prefix");
      ST val = visit(ctx.numExpr());
      module.add("op",op);
      module.add("val",val);

      return module;
   }

   @Override public ST visitNumFromMemberAccess(mus2Parser.NumFromMemberAccessContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitNumExprInt(mus2Parser.NumExprIntContext ctx) {
      return new ST(ctx.INTEGERV().getText());
   }

   @Override public ST visitLogicalOr(mus2Parser.LogicalOrContext ctx) {
      ST module = stg.getInstanceOf("logicalOr");
      module.add("op1",visit(ctx.op1));
      module.add("op2",visit(ctx.op2));
      return module;
   }

   @Override public ST visitNumExprName(mus2Parser.NumExprNameContext ctx) {
      return new ST(ctx.NAME().getText());
   }

   @Override public ST visitNumExprReal(mus2Parser.NumExprRealContext ctx) {
      return new ST(ctx.REALV().getText());
   }

   @Override public ST visitPostfix(mus2Parser.PostfixContext ctx) {
      String op = ctx.op.getText();

      ST module = stg.getInstanceOf("postfix");
      ST val = visit(ctx.numExpr());
      module.add("op",op);
      module.add("val",val);

      return module;
   }

   @Override public ST visitNumExprOpPoint(mus2Parser.NumExprOpPointContext ctx) {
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
      if (lastValCall_type.equals("expr")) {
         lastValCall_type = "num";
      }
      module.add("op1", ctx.op1.getText());
      module.add("op", ctx.op.getText());
      module.add("op2", ctx.op2.getText());
      return module;
   }

   @Override public ST visitLogicalAnd(mus2Parser.LogicalAndContext ctx) {
      ST module = stg.getInstanceOf("logicalAnd");
      module.add("op1",visit(ctx.op1));
      module.add("op2",visit(ctx.op2));
      return module;
   }

   @Override public ST visitBitAnd(mus2Parser.BitAndContext ctx) {
      ST module = stg.getInstanceOf("bitAnd");
      module.add("op1",visit(ctx.op1));
      module.add("op2",visit(ctx.op2));
      return module;
   }

   @Override public ST visitAtan(mus2Parser.AtanContext ctx) {
      ST val = visit(ctx.numExpr());
      ST module = stg.getInstanceOf("atan");
      module.add("val",val);
      return module;
   }

   @Override public ST visitMemberAccess(mus2Parser.MemberAccessContext ctx) {
      ST module = stg.getInstanceOf("objMemberAccess");
      module.add("obj_name", ctx.NAME().getText());
      module.add("member_name",ctx.member().getText());
      return module;
   }

   @Override public ST visitMember(mus2Parser.MemberContext ctx) {
      return new ST(ctx.getText());
   }

   @Override public ST visitAngleType(mus2Parser.AngleTypeContext ctx) {
      return new ST(ctx.getText());
   }

   @Override public ST visitRealType(mus2Parser.RealTypeContext ctx) {
      return new ST(ctx.getText());
   }

   @Override public ST visitIntegerType(mus2Parser.IntegerTypeContext ctx) {
      return new ST(ctx.getText());
   }

   @Override public ST visitStringType(mus2Parser.StringTypeContext ctx) {
      return new ST(ctx.getText());
   }

   @Override public ST visitSceneType(mus2Parser.SceneTypeContext ctx) {
      return new ST(ctx.getText());
   }

   @Override public ST visitBooleanType(mus2Parser.BooleanTypeContext ctx) {
      return new ST(ctx.getText());
   }

   @Override public ST visitPointType(mus2Parser.PointTypeContext ctx) {
      return new ST(ctx.getText());
   }

   @Override public ST visitListType(mus2Parser.ListTypeContext ctx) {
      return new ST(ctx.getText());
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
      String name = ctx.NAME().getText();
      module.add("name",name);
      return module;
   }

   @Override public ST visitReadCall(mus2Parser.ReadCallContext ctx) {
      ST module = stg.getInstanceOf("readVar");
      String text = ctx.TEXT().getText();
      module.add("text",text);
      return module;
   }

   @Override public ST visitRunCall(mus2Parser.RunCallContext ctx) {
      ST module = stg.getInstanceOf("behRun");
      module.add("behavior", ctx.NAME().getText());

      mus2Parser.WithCallContext withCtx = ctx.withCall();
      if (withCtx!=null){
         List<ST> args = new ArrayList<>();
         for (mus2Parser.ArgumentContext argCtx : withCtx.argument()){
            ST arg = visit(argCtx);
            args.add(arg);
         }
         module.add("args",args);
      }
      return module;
   }

   @Override public ST visitArgument(mus2Parser.ArgumentContext ctx) {
      return new ST(""); // already processed
   }

   @Override public ST visitPrintCall(mus2Parser.PrintCallContext ctx) {
      ST module = stg.getInstanceOf("printCall");
      for (mus2Parser.AnyExprContext val : ctx.anyExpr()) {
         module.add("content", visit(val));
      }
      return module;
   }

   // TODO
   @Override public ST visitAliasDef(mus2Parser.AliasDefContext ctx) {
      return new ST("");
   }

   @Override public ST visitWhileCall(mus2Parser.WhileCallContext ctx) {
      ST condition = visit(ctx.numExpr());
      ST body = visit(ctx.body());
      ST module = stg.getInstanceOf("while");
      module.add("cond",condition);
      module.add("body",body);

      return module;
   }

   @Override public ST visitIfCall(mus2Parser.IfCallContext ctx) {
      List<ST> parts = new ArrayList<>();

      // visit if statement
      ST cond0 = visit(ctx.numExpr(0));
      ST body0 = visit(ctx.body(0));

      ST ifPart = stg.getInstanceOf("if");
      ifPart.add("cond", cond0);
      ifPart.add("body", body0);
      parts.add(ifPart);

      // visit elif statements
      int num_elifs = ctx.IF().size() -1;
      for ( int i = 0; i < num_elifs; ++i ){
         ST condei = visit ( ctx.numExpr(i+1));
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
      ST source = visit(ctx.anyExpr());
      ST body = visit(ctx.body());

      ST module = stg.getInstanceOf("foreach");
      module.add("varName",varName);
      module.add("source",source);
      module.add("body",body);

      return module;
   }

   // TODO
   @Override public ST visitTargetSense(mus2Parser.TargetSenseContext ctx) {
      return new ST("");
   }

   // TODO
   @Override public ST visitTargetCount(mus2Parser.TargetCountContext ctx) {
      return new ST("");
   }

   // TODO
   @Override public ST visitFloorCall(mus2Parser.FloorCallContext ctx) {
      return new ST("");
   }

   @Override public ST visitGpsCall(mus2Parser.GpsCallContext ctx) {
      return stg.getInstanceOf("gps");
   }

   // TODO
   @Override public ST visitInfraredCall(mus2Parser.InfraredCallContext ctx) {
      return new ST("");
   }

   @Override public ST visitBumperCall(mus2Parser.BumperCallContext ctx) {
      return stg.getInstanceOf("bumper");
   }
}
