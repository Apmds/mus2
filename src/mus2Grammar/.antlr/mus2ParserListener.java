// Generated from /home/alex/Desktop/Uni/C/Projeto/comp2425-mus2-a1/src/mus2Grammar/mus2Parser.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link mus2Parser}.
 */
public interface mus2ParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link mus2Parser#main}.
	 * @param ctx the parse tree
	 */
	void enterMain(mus2Parser.MainContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#main}.
	 * @param ctx the parse tree
	 */
	void exitMain(mus2Parser.MainContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#command}.
	 * @param ctx the parse tree
	 */
	void enterCommand(mus2Parser.CommandContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#command}.
	 * @param ctx the parse tree
	 */
	void exitCommand(mus2Parser.CommandContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#commandType}.
	 * @param ctx the parse tree
	 */
	void enterCommandType(mus2Parser.CommandTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#commandType}.
	 * @param ctx the parse tree
	 */
	void exitCommandType(mus2Parser.CommandTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#agentBlock}.
	 * @param ctx the parse tree
	 */
	void enterAgentBlock(mus2Parser.AgentBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#agentBlock}.
	 * @param ctx the parse tree
	 */
	void exitAgentBlock(mus2Parser.AgentBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#behaviorBlock}.
	 * @param ctx the parse tree
	 */
	void enterBehaviorBlock(mus2Parser.BehaviorBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#behaviorBlock}.
	 * @param ctx the parse tree
	 */
	void exitBehaviorBlock(mus2Parser.BehaviorBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#agentBody}.
	 * @param ctx the parse tree
	 */
	void enterAgentBody(mus2Parser.AgentBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#agentBody}.
	 * @param ctx the parse tree
	 */
	void exitAgentBody(mus2Parser.AgentBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#behaviorBody}.
	 * @param ctx the parse tree
	 */
	void enterBehaviorBody(mus2Parser.BehaviorBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#behaviorBody}.
	 * @param ctx the parse tree
	 */
	void exitBehaviorBody(mus2Parser.BehaviorBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#bodyLine}.
	 * @param ctx the parse tree
	 */
	void enterBodyLine(mus2Parser.BodyLineContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#bodyLine}.
	 * @param ctx the parse tree
	 */
	void exitBodyLine(mus2Parser.BodyLineContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#connectCall}.
	 * @param ctx the parse tree
	 */
	void enterConnectCall(mus2Parser.ConnectCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#connectCall}.
	 * @param ctx the parse tree
	 */
	void exitConnectCall(mus2Parser.ConnectCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#varDec}.
	 * @param ctx the parse tree
	 */
	void enterVarDec(mus2Parser.VarDecContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#varDec}.
	 * @param ctx the parse tree
	 */
	void exitVarDec(mus2Parser.VarDecContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#varAgn}.
	 * @param ctx the parse tree
	 */
	void enterVarAgn(mus2Parser.VarAgnContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#varAgn}.
	 * @param ctx the parse tree
	 */
	void exitVarAgn(mus2Parser.VarAgnContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#waitCall}.
	 * @param ctx the parse tree
	 */
	void enterWaitCall(mus2Parser.WaitCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#waitCall}.
	 * @param ctx the parse tree
	 */
	void exitWaitCall(mus2Parser.WaitCallContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TurnFinishLedOn}
	 * labeled alternative in {@link mus2Parser#turnCall}.
	 * @param ctx the parse tree
	 */
	void enterTurnFinishLedOn(mus2Parser.TurnFinishLedOnContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TurnFinishLedOn}
	 * labeled alternative in {@link mus2Parser#turnCall}.
	 * @param ctx the parse tree
	 */
	void exitTurnFinishLedOn(mus2Parser.TurnFinishLedOnContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TurnFinishLedOff}
	 * labeled alternative in {@link mus2Parser#turnCall}.
	 * @param ctx the parse tree
	 */
	void enterTurnFinishLedOff(mus2Parser.TurnFinishLedOffContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TurnFinishLedOff}
	 * labeled alternative in {@link mus2Parser#turnCall}.
	 * @param ctx the parse tree
	 */
	void exitTurnFinishLedOff(mus2Parser.TurnFinishLedOffContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#withCall}.
	 * @param ctx the parse tree
	 */
	void enterWithCall(mus2Parser.WithCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#withCall}.
	 * @param ctx the parse tree
	 */
	void exitWithCall(mus2Parser.WithCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#twistCall}.
	 * @param ctx the parse tree
	 */
	void enterTwistCall(mus2Parser.TwistCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#twistCall}.
	 * @param ctx the parse tree
	 */
	void exitTwistCall(mus2Parser.TwistCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#rotateCall}.
	 * @param ctx the parse tree
	 */
	void enterRotateCall(mus2Parser.RotateCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#rotateCall}.
	 * @param ctx the parse tree
	 */
	void exitRotateCall(mus2Parser.RotateCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#speedCall}.
	 * @param ctx the parse tree
	 */
	void enterSpeedCall(mus2Parser.SpeedCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#speedCall}.
	 * @param ctx the parse tree
	 */
	void exitSpeedCall(mus2Parser.SpeedCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#compassCall}.
	 * @param ctx the parse tree
	 */
	void enterCompassCall(mus2Parser.CompassCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#compassCall}.
	 * @param ctx the parse tree
	 */
	void exitCompassCall(mus2Parser.CompassCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#stopCall}.
	 * @param ctx the parse tree
	 */
	void enterStopCall(mus2Parser.StopCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#stopCall}.
	 * @param ctx the parse tree
	 */
	void exitStopCall(mus2Parser.StopCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#inputDef}.
	 * @param ctx the parse tree
	 */
	void enterInputDef(mus2Parser.InputDefContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#inputDef}.
	 * @param ctx the parse tree
	 */
	void exitInputDef(mus2Parser.InputDefContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#beaconCall}.
	 * @param ctx the parse tree
	 */
	void enterBeaconCall(mus2Parser.BeaconCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#beaconCall}.
	 * @param ctx the parse tree
	 */
	void exitBeaconCall(mus2Parser.BeaconCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#musValue}.
	 * @param ctx the parse tree
	 */
	void enterMusValue(mus2Parser.MusValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#musValue}.
	 * @param ctx the parse tree
	 */
	void exitMusValue(mus2Parser.MusValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MusVarSense}
	 * labeled alternative in {@link mus2Parser#musVar}.
	 * @param ctx the parse tree
	 */
	void enterMusVarSense(mus2Parser.MusVarSenseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MusVarSense}
	 * labeled alternative in {@link mus2Parser#musVar}.
	 * @param ctx the parse tree
	 */
	void exitMusVarSense(mus2Parser.MusVarSenseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprAddSub}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprAddSub(mus2Parser.ExprAddSubContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprAddSub}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprAddSub(mus2Parser.ExprAddSubContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprName}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprName(mus2Parser.ExprNameContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprName}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprName(mus2Parser.ExprNameContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprMultDiv}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprMultDiv(mus2Parser.ExprMultDivContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprMultDiv}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprMultDiv(mus2Parser.ExprMultDivContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprArgumentValue}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprArgumentValue(mus2Parser.ExprArgumentValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprArgumentValue}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprArgumentValue(mus2Parser.ExprArgumentValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AngleType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void enterAngleType(mus2Parser.AngleTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AngleType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void exitAngleType(mus2Parser.AngleTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RealType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void enterRealType(mus2Parser.RealTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RealType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void exitRealType(mus2Parser.RealTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IntegerType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void enterIntegerType(mus2Parser.IntegerTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IntegerType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void exitIntegerType(mus2Parser.IntegerTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StringType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void enterStringType(mus2Parser.StringTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StringType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void exitStringType(mus2Parser.StringTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SceneType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void enterSceneType(mus2Parser.SceneTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SceneType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void exitSceneType(mus2Parser.SceneTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#argumentValue}.
	 * @param ctx the parse tree
	 */
	void enterArgumentValue(mus2Parser.ArgumentValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#argumentValue}.
	 * @param ctx the parse tree
	 */
	void exitArgumentValue(mus2Parser.ArgumentValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#opType}.
	 * @param ctx the parse tree
	 */
	void enterOpType(mus2Parser.OpTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#opType}.
	 * @param ctx the parse tree
	 */
	void exitOpType(mus2Parser.OpTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValGetMusValue}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 */
	void enterValGetMusValue(mus2Parser.ValGetMusValueContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValGetMusValue}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 */
	void exitValGetMusValue(mus2Parser.ValGetMusValueContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValGetRead}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 */
	void enterValGetRead(mus2Parser.ValGetReadContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValGetRead}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 */
	void exitValGetRead(mus2Parser.ValGetReadContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValGetLoad}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 */
	void enterValGetLoad(mus2Parser.ValGetLoadContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValGetLoad}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 */
	void exitValGetLoad(mus2Parser.ValGetLoadContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValGetExpr}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 */
	void enterValGetExpr(mus2Parser.ValGetExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValGetExpr}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 */
	void exitValGetExpr(mus2Parser.ValGetExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ValGetText}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 */
	void enterValGetText(mus2Parser.ValGetTextContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ValGetText}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 */
	void exitValGetText(mus2Parser.ValGetTextContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#valueCall}.
	 * @param ctx the parse tree
	 */
	void enterValueCall(mus2Parser.ValueCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#valueCall}.
	 * @param ctx the parse tree
	 */
	void exitValueCall(mus2Parser.ValueCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#loadCall}.
	 * @param ctx the parse tree
	 */
	void enterLoadCall(mus2Parser.LoadCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#loadCall}.
	 * @param ctx the parse tree
	 */
	void exitLoadCall(mus2Parser.LoadCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#readCall}.
	 * @param ctx the parse tree
	 */
	void enterReadCall(mus2Parser.ReadCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#readCall}.
	 * @param ctx the parse tree
	 */
	void exitReadCall(mus2Parser.ReadCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#runCall}.
	 * @param ctx the parse tree
	 */
	void enterRunCall(mus2Parser.RunCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#runCall}.
	 * @param ctx the parse tree
	 */
	void exitRunCall(mus2Parser.RunCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#argument}.
	 * @param ctx the parse tree
	 */
	void enterArgument(mus2Parser.ArgumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#argument}.
	 * @param ctx the parse tree
	 */
	void exitArgument(mus2Parser.ArgumentContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#printCall}.
	 * @param ctx the parse tree
	 */
	void enterPrintCall(mus2Parser.PrintCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#printCall}.
	 * @param ctx the parse tree
	 */
	void exitPrintCall(mus2Parser.PrintCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#cast}.
	 * @param ctx the parse tree
	 */
	void enterCast(mus2Parser.CastContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#cast}.
	 * @param ctx the parse tree
	 */
	void exitCast(mus2Parser.CastContext ctx);
}