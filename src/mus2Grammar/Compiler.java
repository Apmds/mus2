import org.antlr.v4.runtime.tree.ParseTreeProperty;
import org.antlr.v4.runtime.tree.TerminalNode;
import org.stringtemplate.v4.*;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

@SuppressWarnings("CheckReturnValue")
public class Compiler extends mus2ParserBaseVisitor<ST> {
   HashMap<String,String> typeAndVar = new HashMap<>();

  @Override public ST visitMain(mus2Parser.MainContext ctx) {
      stg = new STGroupFile("../templates/agent.stg");
      ST res = stg.getInstanceOf("module");

      List<ST> behaviors = new ArrayList<>();

      for (mus2Parser.CommandContext c : ctx.command()) {
          mus2Parser.CommandTypeContext typeCtx = c.commandType();

          if (typeCtx.agentBlock() != null) {
              ST agentBlock = visit(typeCtx.agentBlock());
              res.add("abody", agentBlock);
          } else if (typeCtx.behaviorBlock() != null) {
              ST b = visit(typeCtx.behaviorBlock());
              behaviors.add(b);
          }
      }

      res.add("behbody", behaviors);
      return res;
   }

      @Override public ST visitCommand(mus2Parser.CommandContext ctx) {
         return visitChildren(ctx);
      }

      @Override public ST visitCommandType(mus2Parser.CommandTypeContext ctx) {
          return visitChildren(ctx);
      }

   @Override public ST visitAgentBlock(mus2Parser.AgentBlockContext ctx) {
       return visit(ctx.agentBody());
   }

   @Override public ST visitBehaviorBlock(mus2Parser.BehaviorBlockContext ctx) {
      String name = ctx.NAME().getText();
      ST res = stg.getInstanceOf("behavior");
      res.add("name", name);

      res.add("behbody",visit(ctx.behaviorBody()));


      return res;
   }


   @Override public ST visitAgentBody(mus2Parser.AgentBodyContext ctx) {
      ST res = stg.getInstanceOf("abody");

      ST commands = stg.getInstanceOf("commands");
      for (mus2Parser.BodyLineContext b : ctx.bodyLine()) {
          commands.add("command", visit(b));
      }
      res.add("commands",commands);
       return res;
   }


   @Override public ST visitBehaviorBody(mus2Parser.BehaviorBodyContext ctx) {

       ST res = stg.getInstanceOf("behbody");
       for (mus2Parser.BodyLineContext b : ctx.bodyLine()) {
           if (b.inputDef() != null) {
               res.add("varArg",visit(b.inputDef()));
           } else {
               res.add("command",visit(b));
           }
       }
       return res;
   }


   @Override public ST visitBodyLine(mus2Parser.BodyLineContext ctx) {
      ST res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public ST visitConnectCall(mus2Parser.ConnectCallContext ctx) {
      ST res = stg.getInstanceOf("commands");
      withCallContext = "connect";
      res.add("command", visit(ctx.withCall()));
      return res;
   }

    @Override public ST visitVarDec(mus2Parser.VarDecContext ctx) {
        ST res = stg.getInstanceOf("varDec");

        String varName = ctx.NAME().getText();
        String dtype = visit(ctx.dataType()).render(); // Get the type as string

        typeAndVar.put(varName, dtype);

        if (ctx.EQUALS() != null) {
            res.add("type", (ctx.VAR() != null) ? "\b" : ctx.CONST().getText());
            res.add("dtype", dtype);
            res.add("name", varName);
            res.add("content", (ctx.valGet() != null) ?
                    visit(ctx.valGet()) : visit(ctx.cast()));
        } else {
            res.add("type", (ctx.VAR() != null) ? "\b" : ctx.CONST().getText());
            res.add("dtype", dtype);
            res.add("name", varName);
        }

        return res;
    }


    @Override public ST visitVarAgn(mus2Parser.VarAgnContext ctx) {
      ST res = stg.getInstanceOf("varAgn");
      res.add("name", ctx.NAME().getText());
      res.add("content", visit((ctx.valGet() != null) ? ctx.valGet() : ctx.cast()));
      return res;
   }

   @Override public ST visitWaitCall(mus2Parser.WaitCallContext ctx) {
      ST res = stg.getInstanceOf("wait");
      res.add("duration", visit(ctx.expr()));
      return res;
   }

   @Override public ST visitTurnFinishLedOn(mus2Parser.TurnFinishLedOnContext ctx) {
      ST res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public ST visitTurnFinishLedOff(mus2Parser.TurnFinishLedOffContext ctx) {
      ST res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public ST visitWithCall(mus2Parser.WithCallContext ctx) {
      ST res = null;
      if (withCallContext != null)
          switch (withCallContext) {
              case "connect":
                  res = stg.getInstanceOf("connect");
                  for (mus2Parser.ArgumentContext c : ctx.argument()) {
                      if (c.NAME().getText().equals("name")) {
                          res.add("name", visit(c.valGet()));
                      }
                      if (c.NAME().getText().equals("host")) {
                          res.add("host", visit(c.valGet()));
                      }
                  }
                  break;
          }
      return res;
   }

   @Override public ST visitTwistCall(mus2Parser.TwistCallContext ctx) {
      ST res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public ST visitRotateCall(mus2Parser.RotateCallContext ctx) {
      ST res = stg.getInstanceOf("rotate");
      res.add("speed",visit(ctx.expr()));
      if(ctx.LEFT()!=null){
        res.add("side",1);
      }
      else{
         res.add("side",2);
      }
      return res;
   }

   @Override public ST visitSpeedCall(mus2Parser.SpeedCallContext ctx) {
       ST res = stg.getInstanceOf("speed");
       res.add("speed",visit(ctx.expr()));
       return res;
   }

   @Override public ST visitCompassCall(mus2Parser.CompassCallContext ctx) {
      ST res = stg.getInstanceOf("compassSense");
      return res;
   }

   @Override public ST visitStopCall(mus2Parser.StopCallContext ctx) {
      ST res = stg.getInstanceOf("stop");
      return res;
   }

   @Override public ST visitInputDef(mus2Parser.InputDefContext ctx) {
       ST res = stg.getInstanceOf("varArg");
       res.add("dtype", visit(ctx.dataType()));
       res.add("name", ctx.NAME().getText());
       return res;
   }

   @Override public ST visitBeaconCall(mus2Parser.BeaconCallContext ctx) {
      ST res = stg.getInstanceOf("beaconSense");
      res.add("id",ctx.INTEGERV().getText());
      return res;
   }

   @Override public ST visitMusValue(mus2Parser.MusValueContext ctx) {
      ST res = null;
      return visitChildren(ctx);
      //return res;
   }
/*
   @Override public ST visitMusVarSense(mus2Parser.MusVarSenseContext ctx) {
      ST res = null;
      return visitChildren(ctx);
      //return res;
   }
*/
   @Override public ST visitExprAddSub(mus2Parser.ExprAddSubContext ctx) {
      ST res = stg.getInstanceOf("expression");
      res.add("op1", ctx.op1.getText());
      res.add("op", ctx.op.getText());
      res.add("op2", ctx.op2.getText());
      return res;
   }

   @Override public ST visitExprName(mus2Parser.ExprNameContext ctx) {
      return new ST(ctx.NAME().getText());
   }

   @Override public ST visitExprMultDiv(mus2Parser.ExprMultDivContext ctx) {
       ST res = stg.getInstanceOf("expression");
       res.add("op1", ctx.op1.getText());
       res.add("op", ctx.op.getText());
       res.add("op2", ctx.op2.getText());
       return res;
   }

   @Override public ST visitExprArgumentValue(mus2Parser.ExprArgumentValueContext ctx) {
      ST res = new ST("<op><val>");
      res.add("op", (ctx.op == null) ? "" : ctx.op.getText());
      res.add("val", visit(ctx.opType()));
      return res;
   }

   @Override public ST visitAngleType(mus2Parser.AngleTypeContext ctx) {
      return new ST(ctx.ANGLE().getText());
   }

   @Override public ST visitRealType(mus2Parser.RealTypeContext ctx) {
       return new ST(ctx.REAL().getText());
   }

   @Override public ST visitIntegerType(mus2Parser.IntegerTypeContext ctx) {
       return new ST(ctx.INTEGER().getText());
   }

   @Override public ST visitStringType(mus2Parser.StringTypeContext ctx) {
       return new ST(ctx.STRING().getText());
      //return res;
   }

   @Override public ST visitSceneType(mus2Parser.SceneTypeContext ctx) {
       return new ST(ctx.SCENE().getText());
   }

   @Override public ST visitArgumentValue(mus2Parser.ArgumentValueContext ctx) {
      ST res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public ST visitOpType(mus2Parser.OpTypeContext ctx) {
       return new ST((ctx.REALV() != null) ? ctx.REALV().getText() : ctx.INTEGERV().getText());
   }

   @Override public ST visitValGetMusValue(mus2Parser.ValGetMusValueContext ctx) {
      ST res = stg.getInstanceOf("text");
      res.add("elem", visit(ctx.getChild(0)));
      return res;
   }

   @Override public ST visitValGetRead(mus2Parser.ValGetReadContext ctx) {
      ST res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public ST visitValGetLoad(mus2Parser.ValGetLoadContext ctx) {
      ST res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public ST visitValGetExpr(mus2Parser.ValGetExprContext ctx) {
      return visit(ctx.expr());
   }

   @Override public ST visitValGetText(mus2Parser.ValGetTextContext ctx) {
      ST res = new ST("<content>");
      res.add("content", ctx.TEXT().getText());
      return res;
   }

   @Override public ST visitValueCall(mus2Parser.ValueCallContext ctx) {
      ST res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public ST visitLoadCall(mus2Parser.LoadCallContext ctx) {
       ST res = stg.getInstanceOf("load");
       String name = ctx.NAME().getText();
       res.add("name",name);
       return res;
      //return res;
   }

   @Override public ST visitReadCall(mus2Parser.ReadCallContext ctx) {
      ST res = stg.getInstanceOf("readVar");
      String text = ctx.TEXT().getText();
       res.add("text",text);
      return res;
      //return res;
   }

   @Override public ST visitRunCall(mus2Parser.RunCallContext ctx) {
      ST res = stg.getInstanceOf("behRun");
      res.add("behavior", ctx.NAME().getText());

      mus2Parser.WithCallContext withCtx = ctx.withCall();
      if (withCtx!=null){
        List<ST> args = new ArrayList<>();
        for (mus2Parser.ArgumentContext argCtx : withCtx.argument()){
            ST arg = visit(argCtx);
            args.add(arg);
        }
        res.add("args",args);
      }
      return res;
   }

   @Override public ST visitArgument(mus2Parser.ArgumentContext ctx) {
      ST res = null;
      return visitChildren(ctx);
      //return res;
   }

   @Override public ST visitPrintCall(mus2Parser.PrintCallContext ctx) {
       if (ctx.valGet().size() == 1) {
           ST value = visit(ctx.valGet(0));

           String varName = ctx.valGet(0).getText(); // assumes valGet is a variable name
           if (typeAndVar.containsKey(varName) && typeAndVar.get(varName).equalsIgnoreCase("scene")) {
               ST res = stg.getInstanceOf("printScene");
               res.add("name", varName);
               return res;
           }

           // fallback to printCall
           ST res = stg.getInstanceOf("printCall");
           res.add("content", value);
           return res;
       }

       // If more than one valGet, use default printCall with printFrag
       ST res = stg.getInstanceOf("printCall");
       for (mus2Parser.ValGetContext val : ctx.valGet()) {
           res.add("content", visit(val));
       }
       return res;
   }

   @Override public ST visitCast(mus2Parser.CastContext ctx) {
       String dtype = ctx.dataType().getText();
       ST value = visit(ctx.valGet());
       ST res = stg.getInstanceOf("cast");
       res.add("dtype", dtype.toLowerCase()); // Ensure it matches "typeValue" keys
       res.add("content", value);
       return res;
   }

   protected STGroup stg = null;
   protected String withCallContext = null;
}