// Generated from mus2Parser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link mus2Parser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface mus2ParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link mus2Parser#main}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMain(mus2Parser.MainContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#command}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCommand(mus2Parser.CommandContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#commandType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCommandType(mus2Parser.CommandTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#agentBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAgentBlock(mus2Parser.AgentBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#behaviorBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBehaviorBlock(mus2Parser.BehaviorBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#agentBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAgentBody(mus2Parser.AgentBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#behaviorBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBehaviorBody(mus2Parser.BehaviorBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#bodyLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBodyLine(mus2Parser.BodyLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#connectCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConnectCall(mus2Parser.ConnectCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#varDec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDec(mus2Parser.VarDecContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#varAgn}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarAgn(mus2Parser.VarAgnContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#waitCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWaitCall(mus2Parser.WaitCallContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TurnFinishLedOn}
	 * labeled alternative in {@link mus2Parser#turnCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTurnFinishLedOn(mus2Parser.TurnFinishLedOnContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TurnFinishLedOff}
	 * labeled alternative in {@link mus2Parser#turnCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTurnFinishLedOff(mus2Parser.TurnFinishLedOffContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#withCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWithCall(mus2Parser.WithCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#twistCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTwistCall(mus2Parser.TwistCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#rotateCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRotateCall(mus2Parser.RotateCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#speedCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpeedCall(mus2Parser.SpeedCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#compassCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompassCall(mus2Parser.CompassCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#stopCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStopCall(mus2Parser.StopCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#inputDef}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInputDef(mus2Parser.InputDefContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#beaconCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeaconCall(mus2Parser.BeaconCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#musValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMusValue(mus2Parser.MusValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MusVarSense}
	 * labeled alternative in {@link mus2Parser#musVar}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMusVarSense(mus2Parser.MusVarSenseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprAddSub}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprAddSub(mus2Parser.ExprAddSubContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprName}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprName(mus2Parser.ExprNameContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprMultDiv}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprMultDiv(mus2Parser.ExprMultDivContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprArgumentValue}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprArgumentValue(mus2Parser.ExprArgumentValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AngleType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAngleType(mus2Parser.AngleTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RealType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRealType(mus2Parser.RealTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IntegerType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntegerType(mus2Parser.IntegerTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringType(mus2Parser.StringTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SceneType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSceneType(mus2Parser.SceneTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#argumentValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgumentValue(mus2Parser.ArgumentValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#opType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOpType(mus2Parser.OpTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValGetMusValue}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValGetMusValue(mus2Parser.ValGetMusValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValGetRead}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValGetRead(mus2Parser.ValGetReadContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValGetLoad}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValGetLoad(mus2Parser.ValGetLoadContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValGetExpr}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValGetExpr(mus2Parser.ValGetExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ValGetText}
	 * labeled alternative in {@link mus2Parser#valGet}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValGetText(mus2Parser.ValGetTextContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#valueCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValueCall(mus2Parser.ValueCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#loadCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLoadCall(mus2Parser.LoadCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#readCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReadCall(mus2Parser.ReadCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#runCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRunCall(mus2Parser.RunCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#argument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgument(mus2Parser.ArgumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#printCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintCall(mus2Parser.PrintCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#cast}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCast(mus2Parser.CastContext ctx);
}