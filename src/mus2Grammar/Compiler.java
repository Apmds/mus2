import org.antlr.v4.runtime.tree.ParseTreeProperty;
import org.antlr.v4.runtime.tree.TerminalNode;
import org.stringtemplate.v4.*;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

public class Compiler extends mus2ParserBaseVisitor<ST> {
    protected HashMap<String,String> typeAndVar = new HashMap<>();
    protected STGroup stg = null;
    protected String withCallContext = null;
    private String lastValCall_type = null;

    // OK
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
        return null; // No need to process command directly, handled in visitMain
    }

    @Override public ST visitCommandType(mus2Parser.CommandTypeContext ctx) {
        return null; // No need to process command directly, handled in visitMain
    }

    // OK
    @Override public ST visitAgentBlock(mus2Parser.AgentBlockContext ctx) {
       return visit(ctx.agentBody());
    }

   // OK
   @Override public ST visitBehaviorBlock(mus2Parser.BehaviorBlockContext ctx) {
      String name = ctx.NAME().getText();
      ST module = stg.getInstanceOf("behavior");
      module.add("name", name);

      module.add("behbody",visit(ctx.behaviorBody()));

      return module;
   }


   @Override public ST visitAgentBody(mus2Parser.AgentBodyContext ctx) {
      ST module = stg.getInstanceOf("abody");

      ST commands = stg.getInstanceOf("commands");
      for (mus2Parser.BodyLineContext b : ctx.bodyLine()) {
          commands.add("command", visit(b));
      }
      module.add("commands",commands);
       return module;
   }


    @Override public ST visitBehaviorBody(mus2Parser.BehaviorBodyContext ctx) {

        ST module = stg.getInstanceOf("behbody");
        for (mus2Parser.BodyLineContext b : ctx.bodyLine()) {
            if (b.inputDef() != null) {
                module.add("varArg",visit(b.inputDef()));
            } else {
                module.add("command",visit(b));
            }
        }
        return module;
   }


   @Override public ST visitBodyLine(mus2Parser.BodyLineContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitConnectCall(mus2Parser.ConnectCallContext ctx) {
      ST module = stg.getInstanceOf("commands");
      withCallContext = "connect";
      module.add("command", visit(ctx.withCall()));
      return module;
   }

    @Override public ST visitVarDec(mus2Parser.VarDecContext ctx) {
        ST module = stg.getInstanceOf("varDec");

        String varName = ctx.NAME().getText();
        String dtype = visit(ctx.dataType()).render(); // Get the type as string

        typeAndVar.put(varName, dtype);

        if (ctx.EQUALS() != null) {
            module.add("type", (ctx.VAR() != null) ? "\b" : ctx.CONST().getText());
            module.add("dtype", dtype);
            module.add("name", varName);
            module.add("content", (ctx.valGet() != null) ?
                    visit(ctx.valGet()) : visit(ctx.cast()));
        } else {
            module.add("type", (ctx.VAR() != null) ? "\b" : ctx.CONST().getText());
            module.add("dtype", dtype);
            module.add("name", varName);
        }

        return module;
    }


    @Override public ST visitVarAgn(mus2Parser.VarAgnContext ctx) {
      ST module = stg.getInstanceOf("varAgn");
      module.add("name", ctx.NAME().getText());
      module.add("content", visit((ctx.valGet() != null) ? ctx.valGet() : ctx.cast()));
      return module;
   }

   @Override public ST visitWaitCall(mus2Parser.WaitCallContext ctx) {
      ST module = stg.getInstanceOf("wait");
      module.add("duration", visit(ctx.expr()));
      return module;
   }

    // TODO
   @Override public ST visitTurnFinishLedOn(mus2Parser.TurnFinishLedOnContext ctx) {
      return visitChildren(ctx);
   }
   // TODO
   @Override public ST visitTurnFinishLedOff(mus2Parser.TurnFinishLedOffContext ctx) {
      return visitChildren(ctx);
   }

   @Override public ST visitWithCall(mus2Parser.WithCallContext ctx) {
      ST module = null;
      if (withCallContext != null)
          switch (withCallContext) {
              case "connect":
                  module = stg.getInstanceOf("connect");
                  for (mus2Parser.ArgumentContext c : ctx.argument()) {
                      if (c.NAME().getText().equals("name")) {
                          module.add("name", visit(c.valGet()));
                      }
                      if (c.NAME().getText().equals("host")) {
                          module.add("host", visit(c.valGet()));
                      }
                  }
                  break;
          }
      return module;
   }

   @Override public ST visitTwistCall(mus2Parser.TwistCallContext ctx) {
      ST module = null;
      return visitChildren(ctx);
      //return module;
   }

   @Override public ST visitRotateCall(mus2Parser.RotateCallContext ctx) {
      ST module = stg.getInstanceOf("rotate");
      module.add("expr",visit(ctx.expr()));
      if(ctx.LEFT()!=null){
        module.add("side",1);
      }
      else{
         module.add("side",2);
      }
      return module;
   }

   @Override public ST visitSpeedCall(mus2Parser.SpeedCallContext ctx) {
       ST module = stg.getInstanceOf("speed");
       module.add("speed",visit(ctx.expr()));
       return module;
   }

   @Override public ST visitCompassCall(mus2Parser.CompassCallContext ctx) {
      ST module = stg.getInstanceOf("compassSense");
      return module;
   }

   @Override public ST visitStopCall(mus2Parser.StopCallContext ctx) {
      ST module = stg.getInstanceOf("stop");
      return module;
   }

   @Override public ST visitInputDef(mus2Parser.InputDefContext ctx) {
       ST module = stg.getInstanceOf("varArg");
       module.add("dtype", visit(ctx.dataType()));
       module.add("name", ctx.NAME().getText());
       return module;
   }

   @Override public ST visitBeaconCall(mus2Parser.BeaconCallContext ctx) {
      ST module = stg.getInstanceOf("beaconSense");
      module.add("id",ctx.INTEGERV().getText());
      return module;
   }

   @Override public ST visitMusValue(mus2Parser.MusValueContext ctx) {
      ST module = null;
      return visitChildren(ctx);
      //return module;
   }
/*
   @Override public ST visitMusVarSense(mus2Parser.MusVarSenseContext ctx) {
      ST module = null;
      return visitChildren(ctx);
      //return module;
   }
*/
   @Override public ST visitExprAddSub(mus2Parser.ExprAddSubContext ctx) {
      ST module = stg.getInstanceOf("expression");
      if (lastValCall_type == "expr") {
          lastValCall_type = "num";
      }
      module.add("op1", ctx.op1.getText());
      module.add("op", ctx.op.getText());
      module.add("op2", ctx.op2.getText());
      return module;
   }

   @Override public ST visitExprName(mus2Parser.ExprNameContext ctx) {
       if (lastValCall_type == "expr") {
           lastValCall_type = "var";
       }
       return new ST(ctx.NAME().getText());
   }

   @Override public ST visitExprMultDiv(mus2Parser.ExprMultDivContext ctx) {
       ST module = stg.getInstanceOf("expression");
       if (lastValCall_type == "expr") {
           lastValCall_type = "num";
       }
       module.add("op1", ctx.op1.getText());
       module.add("op", ctx.op.getText());
       module.add("op2", ctx.op2.getText());
       return module;
   }

   @Override public ST visitExprArgumentValue(mus2Parser.ExprArgumentValueContext ctx) {
      ST module = new ST("<op><val>");
      module.add("op", (ctx.op == null) ? "" : ctx.op.getText());
      module.add("val", visit(ctx.opType()));
      return module;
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
      //return module;
   }

   @Override public ST visitSceneType(mus2Parser.SceneTypeContext ctx) {
       return new ST(ctx.SCENE().getText());
   }

   @Override public ST visitArgumentValue(mus2Parser.ArgumentValueContext ctx) {
      ST module = null;
      return visitChildren(ctx);
      //return module;
   }

   @Override public ST visitOpType(mus2Parser.OpTypeContext ctx) {
       return new ST((ctx.REALV() != null) ? ctx.REALV().getText() : ctx.INTEGERV().getText());
   }

   @Override public ST visitValGetMusValue(mus2Parser.ValGetMusValueContext ctx) {
      ST module = stg.getInstanceOf("text");
      lastValCall_type = "musValue";
      module.add("elem", visit(ctx.getChild(0)));
      return module;
   }

   @Override public ST visitValGetRead(mus2Parser.ValGetReadContext ctx) {
      ST module = null;
      lastValCall_type = "text";
      return visitChildren(ctx);
   }

   @Override public ST visitValGetLoad(mus2Parser.ValGetLoadContext ctx) {
       ST module = null;
       lastValCall_type = "scene";
       return visitChildren(ctx);
   }

   @Override public ST visitValGetExpr(mus2Parser.ValGetExprContext ctx) {
        lastValCall_type = "expr";
        return visit(ctx.expr());
   }

   @Override public ST visitValGetText(mus2Parser.ValGetTextContext ctx) {
      ST module = new ST("<content>");
      lastValCall_type = "text";
      module.add("content", ctx.TEXT().getText());
      return module;
   }

   @Override public ST visitValueCall(mus2Parser.ValueCallContext ctx) {
      ST module = null;
      return visitChildren(ctx);
      //return module;
   }

   @Override public ST visitLoadCall(mus2Parser.LoadCallContext ctx) {
       ST module = stg.getInstanceOf("load");
       String name = ctx.NAME().getText();
       module.add("name",name);
       return module;
      //return module;
   }

   @Override public ST visitReadCall(mus2Parser.ReadCallContext ctx) {
      ST module = stg.getInstanceOf("readVar");
      String text = ctx.TEXT().getText();
       module.add("text",text);
      return module;
      //return module;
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
      ST module = null;
      return visitChildren(ctx);
      //return module;
   }

   @Override public ST visitPrintCall(mus2Parser.PrintCallContext ctx) {
       if (ctx.valGet().size() == 1) {
           ST value = visit(ctx.valGet(0));

           String varName = ctx.valGet(0).getText(); // assumes valGet is a variable name
           if (typeAndVar.containsKey(varName) && typeAndVar.get(varName).equalsIgnoreCase("scene")) {
               ST module = stg.getInstanceOf("printScene");
               module.add("name", varName);
               return module;
           }

           // fallback to printCall
           ST module = stg.getInstanceOf("printCall");
           module.add("content", value);
           return module;
       }

       // If more than one valGet, use default printCall with printFrag
       ST module = stg.getInstanceOf("printCall");
       for (mus2Parser.ValGetContext val : ctx.valGet()) {
           module.add("content", visit(val));
       }
       return module;
   }

   @Override
   public ST visitCast(mus2Parser.CastContext ctx) {
        String dtype = ctx.dataType().getText().trim();
        ST value = visit(ctx.valGet());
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
        lastValCall_type = null;
        return module;
   }

}
