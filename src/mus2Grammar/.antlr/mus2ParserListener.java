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
	 * Enter a parse tree produced by {@link mus2Parser#outputDef}.
	 * @param ctx the parse tree
	 */
	void enterOutputDef(mus2Parser.OutputDefContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#outputDef}.
	 * @param ctx the parse tree
	 */
	void exitOutputDef(mus2Parser.OutputDefContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#body}.
	 * @param ctx the parse tree
	 */
	void enterBody(mus2Parser.BodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#body}.
	 * @param ctx the parse tree
	 */
	void exitBody(mus2Parser.BodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#bodyContent}.
	 * @param ctx the parse tree
	 */
	void enterBodyContent(mus2Parser.BodyContentContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#bodyContent}.
	 * @param ctx the parse tree
	 */
	void exitBodyContent(mus2Parser.BodyContentContext ctx);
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
	 * Enter a parse tree produced by {@link mus2Parser#moveCall}.
	 * @param ctx the parse tree
	 */
	void enterMoveCall(mus2Parser.MoveCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#moveCall}.
	 * @param ctx the parse tree
	 */
	void exitMoveCall(mus2Parser.MoveCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#moveContent}.
	 * @param ctx the parse tree
	 */
	void enterMoveContent(mus2Parser.MoveContentContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#moveContent}.
	 * @param ctx the parse tree
	 */
	void exitMoveContent(mus2Parser.MoveContentContext ctx);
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
	 * Enter a parse tree produced by {@link mus2Parser#dec}.
	 * @param ctx the parse tree
	 */
	void enterDec(mus2Parser.DecContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#dec}.
	 * @param ctx the parse tree
	 */
	void exitDec(mus2Parser.DecContext ctx);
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
	 * Enter a parse tree produced by the {@code TurnLedOn}
	 * labeled alternative in {@link mus2Parser#ledCall}.
	 * @param ctx the parse tree
	 */
	void enterTurnLedOn(mus2Parser.TurnLedOnContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TurnLedOn}
	 * labeled alternative in {@link mus2Parser#ledCall}.
	 * @param ctx the parse tree
	 */
	void exitTurnLedOn(mus2Parser.TurnLedOnContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TurnLedOff}
	 * labeled alternative in {@link mus2Parser#ledCall}.
	 * @param ctx the parse tree
	 */
	void enterTurnLedOff(mus2Parser.TurnLedOffContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TurnLedOff}
	 * labeled alternative in {@link mus2Parser#ledCall}.
	 * @param ctx the parse tree
	 */
	void exitTurnLedOff(mus2Parser.TurnLedOffContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LedSense}
	 * labeled alternative in {@link mus2Parser#ledStateCall}.
	 * @param ctx the parse tree
	 */
	void enterLedSense(mus2Parser.LedSenseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LedSense}
	 * labeled alternative in {@link mus2Parser#ledStateCall}.
	 * @param ctx the parse tree
	 */
	void exitLedSense(mus2Parser.LedSenseContext ctx);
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
	 * Enter a parse tree produced by the {@code BeaconSense}
	 * labeled alternative in {@link mus2Parser#beaconCall}.
	 * @param ctx the parse tree
	 */
	void enterBeaconSense(mus2Parser.BeaconSenseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BeaconSense}
	 * labeled alternative in {@link mus2Parser#beaconCall}.
	 * @param ctx the parse tree
	 */
	void exitBeaconSense(mus2Parser.BeaconSenseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BeaconCount}
	 * labeled alternative in {@link mus2Parser#beaconCall}.
	 * @param ctx the parse tree
	 */
	void enterBeaconCount(mus2Parser.BeaconCountContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BeaconCount}
	 * labeled alternative in {@link mus2Parser#beaconCall}.
	 * @param ctx the parse tree
	 */
	void exitBeaconCount(mus2Parser.BeaconCountContext ctx);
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
	 * Enter a parse tree produced by the {@code PointVar}
	 * labeled alternative in {@link mus2Parser#point}.
	 * @param ctx the parse tree
	 */
	void enterPointVar(mus2Parser.PointVarContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PointVar}
	 * labeled alternative in {@link mus2Parser#point}.
	 * @param ctx the parse tree
	 */
	void exitPointVar(mus2Parser.PointVarContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PointFromMemberAccess}
	 * labeled alternative in {@link mus2Parser#point}.
	 * @param ctx the parse tree
	 */
	void enterPointFromMemberAccess(mus2Parser.PointFromMemberAccessContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PointFromMemberAccess}
	 * labeled alternative in {@link mus2Parser#point}.
	 * @param ctx the parse tree
	 */
	void exitPointFromMemberAccess(mus2Parser.PointFromMemberAccessContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PointFromExpr}
	 * labeled alternative in {@link mus2Parser#point}.
	 * @param ctx the parse tree
	 */
	void enterPointFromExpr(mus2Parser.PointFromExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PointFromExpr}
	 * labeled alternative in {@link mus2Parser#point}.
	 * @param ctx the parse tree
	 */
	void exitPointFromExpr(mus2Parser.PointFromExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PointGps}
	 * labeled alternative in {@link mus2Parser#point}.
	 * @param ctx the parse tree
	 */
	void enterPointGps(mus2Parser.PointGpsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PointGps}
	 * labeled alternative in {@link mus2Parser#point}.
	 * @param ctx the parse tree
	 */
	void exitPointGps(mus2Parser.PointGpsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PoseVar}
	 * labeled alternative in {@link mus2Parser#pose}.
	 * @param ctx the parse tree
	 */
	void enterPoseVar(mus2Parser.PoseVarContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PoseVar}
	 * labeled alternative in {@link mus2Parser#pose}.
	 * @param ctx the parse tree
	 */
	void exitPoseVar(mus2Parser.PoseVarContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PoseFromMemberAccess}
	 * labeled alternative in {@link mus2Parser#pose}.
	 * @param ctx the parse tree
	 */
	void enterPoseFromMemberAccess(mus2Parser.PoseFromMemberAccessContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PoseFromMemberAccess}
	 * labeled alternative in {@link mus2Parser#pose}.
	 * @param ctx the parse tree
	 */
	void exitPoseFromMemberAccess(mus2Parser.PoseFromMemberAccessContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PoseFromExpr}
	 * labeled alternative in {@link mus2Parser#pose}.
	 * @param ctx the parse tree
	 */
	void enterPoseFromExpr(mus2Parser.PoseFromExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PoseFromExpr}
	 * labeled alternative in {@link mus2Parser#pose}.
	 * @param ctx the parse tree
	 */
	void exitPoseFromExpr(mus2Parser.PoseFromExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PointDistance}
	 * labeled alternative in {@link mus2Parser#pointOperation}.
	 * @param ctx the parse tree
	 */
	void enterPointDistance(mus2Parser.PointDistanceContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PointDistance}
	 * labeled alternative in {@link mus2Parser#pointOperation}.
	 * @param ctx the parse tree
	 */
	void exitPointDistance(mus2Parser.PointDistanceContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumExprCast}
	 * labeled alternative in {@link mus2Parser#cast}.
	 * @param ctx the parse tree
	 */
	void enterNumExprCast(mus2Parser.NumExprCastContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumExprCast}
	 * labeled alternative in {@link mus2Parser#cast}.
	 * @param ctx the parse tree
	 */
	void exitNumExprCast(mus2Parser.NumExprCastContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumExprBool}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterNumExprBool(mus2Parser.NumExprBoolContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumExprBool}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitNumExprBool(mus2Parser.NumExprBoolContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumExprParenthesis}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterNumExprParenthesis(mus2Parser.NumExprParenthesisContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumExprParenthesis}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitNumExprParenthesis(mus2Parser.NumExprParenthesisContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprListElement}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprListElement(mus2Parser.ExprListElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprListElement}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprListElement(mus2Parser.ExprListElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumExprToDegrees}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterNumExprToDegrees(mus2Parser.NumExprToDegreesContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumExprToDegrees}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitNumExprToDegrees(mus2Parser.NumExprToDegreesContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Prefix}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterPrefix(mus2Parser.PrefixContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Prefix}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitPrefix(mus2Parser.PrefixContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprText}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprText(mus2Parser.ExprTextContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprText}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprText(mus2Parser.ExprTextContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumExprInt}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterNumExprInt(mus2Parser.NumExprIntContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumExprInt}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitNumExprInt(mus2Parser.NumExprIntContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LogicalOr}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterLogicalOr(mus2Parser.LogicalOrContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LogicalOr}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitLogicalOr(mus2Parser.LogicalOrContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumExprOpPoint}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterNumExprOpPoint(mus2Parser.NumExprOpPointContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumExprOpPoint}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitNumExprOpPoint(mus2Parser.NumExprOpPointContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprCast}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprCast(mus2Parser.ExprCastContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprCast}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprCast(mus2Parser.ExprCastContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MultDivMod}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterMultDivMod(mus2Parser.MultDivModContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MultDivMod}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitMultDivMod(mus2Parser.MultDivModContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LogicalAnd}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterLogicalAnd(mus2Parser.LogicalAndContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LogicalAnd}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitLogicalAnd(mus2Parser.LogicalAndContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprLoadScene}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprLoadScene(mus2Parser.ExprLoadSceneContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprLoadScene}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprLoadScene(mus2Parser.ExprLoadSceneContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprMember}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprMember(mus2Parser.ExprMemberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprMember}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprMember(mus2Parser.ExprMemberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Atan}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterAtan(mus2Parser.AtanContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Atan}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitAtan(mus2Parser.AtanContext ctx);
	/**
	 * Enter a parse tree produced by the {@code UnarySign}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterUnarySign(mus2Parser.UnarySignContext ctx);
	/**
	 * Exit a parse tree produced by the {@code UnarySign}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitUnarySign(mus2Parser.UnarySignContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BitOr}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterBitOr(mus2Parser.BitOrContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BitOr}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitBitOr(mus2Parser.BitOrContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AddSub}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterAddSub(mus2Parser.AddSubContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AddSub}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitAddSub(mus2Parser.AddSubContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BitShift}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterBitShift(mus2Parser.BitShiftContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BitShift}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitBitShift(mus2Parser.BitShiftContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprPoint}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprPoint(mus2Parser.ExprPointContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprPoint}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprPoint(mus2Parser.ExprPointContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Relational}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterRelational(mus2Parser.RelationalContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Relational}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitRelational(mus2Parser.RelationalContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumFromMus}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterNumFromMus(mus2Parser.NumFromMusContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumFromMus}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitNumFromMus(mus2Parser.NumFromMusContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprPose}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprPose(mus2Parser.ExprPoseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprPose}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprPose(mus2Parser.ExprPoseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumExprName}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterNumExprName(mus2Parser.NumExprNameContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumExprName}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitNumExprName(mus2Parser.NumExprNameContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumExprReal}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterNumExprReal(mus2Parser.NumExprRealContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumExprReal}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitNumExprReal(mus2Parser.NumExprRealContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Postfix}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterPostfix(mus2Parser.PostfixContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Postfix}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitPostfix(mus2Parser.PostfixContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BitXor}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterBitXor(mus2Parser.BitXorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BitXor}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitBitXor(mus2Parser.BitXorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExprList}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExprList(mus2Parser.ExprListContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExprList}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExprList(mus2Parser.ExprListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BitAnd}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void enterBitAnd(mus2Parser.BitAndContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BitAnd}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 */
	void exitBitAnd(mus2Parser.BitAndContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#memberAccess}.
	 * @param ctx the parse tree
	 */
	void enterMemberAccess(mus2Parser.MemberAccessContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#memberAccess}.
	 * @param ctx the parse tree
	 */
	void exitMemberAccess(mus2Parser.MemberAccessContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#member}.
	 * @param ctx the parse tree
	 */
	void enterMember(mus2Parser.MemberContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#member}.
	 * @param ctx the parse tree
	 */
	void exitMember(mus2Parser.MemberContext ctx);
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
	 * Enter a parse tree produced by the {@code BooleanType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void enterBooleanType(mus2Parser.BooleanTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BooleanType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void exitBooleanType(mus2Parser.BooleanTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TargetType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void enterTargetType(mus2Parser.TargetTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TargetType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void exitTargetType(mus2Parser.TargetTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PointType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void enterPointType(mus2Parser.PointTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PointType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void exitPointType(mus2Parser.PointTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BeaconType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void enterBeaconType(mus2Parser.BeaconTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BeaconType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void exitBeaconType(mus2Parser.BeaconTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PoseType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void enterPoseType(mus2Parser.PoseTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PoseType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void exitPoseType(mus2Parser.PoseTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code WallType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void enterWallType(mus2Parser.WallTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code WallType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void exitWallType(mus2Parser.WallTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ListType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void enterListType(mus2Parser.ListTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ListType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 */
	void exitListType(mus2Parser.ListTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TextRead}
	 * labeled alternative in {@link mus2Parser#textExpr}.
	 * @param ctx the parse tree
	 */
	void enterTextRead(mus2Parser.TextReadContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TextRead}
	 * labeled alternative in {@link mus2Parser#textExpr}.
	 * @param ctx the parse tree
	 */
	void exitTextRead(mus2Parser.TextReadContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TextDirect}
	 * labeled alternative in {@link mus2Parser#textExpr}.
	 * @param ctx the parse tree
	 */
	void enterTextDirect(mus2Parser.TextDirectContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TextDirect}
	 * labeled alternative in {@link mus2Parser#textExpr}.
	 * @param ctx the parse tree
	 */
	void exitTextDirect(mus2Parser.TextDirectContext ctx);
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
	 * Enter a parse tree produced by {@link mus2Parser#aliasDef}.
	 * @param ctx the parse tree
	 */
	void enterAliasDef(mus2Parser.AliasDefContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#aliasDef}.
	 * @param ctx the parse tree
	 */
	void exitAliasDef(mus2Parser.AliasDefContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#whileCall}.
	 * @param ctx the parse tree
	 */
	void enterWhileCall(mus2Parser.WhileCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#whileCall}.
	 * @param ctx the parse tree
	 */
	void exitWhileCall(mus2Parser.WhileCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#ifCall}.
	 * @param ctx the parse tree
	 */
	void enterIfCall(mus2Parser.IfCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#ifCall}.
	 * @param ctx the parse tree
	 */
	void exitIfCall(mus2Parser.IfCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#foreachCall}.
	 * @param ctx the parse tree
	 */
	void enterForeachCall(mus2Parser.ForeachCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#foreachCall}.
	 * @param ctx the parse tree
	 */
	void exitForeachCall(mus2Parser.ForeachCallContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TargetSense}
	 * labeled alternative in {@link mus2Parser#targetCall}.
	 * @param ctx the parse tree
	 */
	void enterTargetSense(mus2Parser.TargetSenseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TargetSense}
	 * labeled alternative in {@link mus2Parser#targetCall}.
	 * @param ctx the parse tree
	 */
	void exitTargetSense(mus2Parser.TargetSenseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TargetCount}
	 * labeled alternative in {@link mus2Parser#targetCall}.
	 * @param ctx the parse tree
	 */
	void enterTargetCount(mus2Parser.TargetCountContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TargetCount}
	 * labeled alternative in {@link mus2Parser#targetCall}.
	 * @param ctx the parse tree
	 */
	void exitTargetCount(mus2Parser.TargetCountContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#floorCall}.
	 * @param ctx the parse tree
	 */
	void enterFloorCall(mus2Parser.FloorCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#floorCall}.
	 * @param ctx the parse tree
	 */
	void exitFloorCall(mus2Parser.FloorCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#gpsCall}.
	 * @param ctx the parse tree
	 */
	void enterGpsCall(mus2Parser.GpsCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#gpsCall}.
	 * @param ctx the parse tree
	 */
	void exitGpsCall(mus2Parser.GpsCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#infraredCall}.
	 * @param ctx the parse tree
	 */
	void enterInfraredCall(mus2Parser.InfraredCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#infraredCall}.
	 * @param ctx the parse tree
	 */
	void exitInfraredCall(mus2Parser.InfraredCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#bumperCall}.
	 * @param ctx the parse tree
	 */
	void enterBumperCall(mus2Parser.BumperCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#bumperCall}.
	 * @param ctx the parse tree
	 */
	void exitBumperCall(mus2Parser.BumperCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link mus2Parser#export}.
	 * @param ctx the parse tree
	 */
	void enterExport(mus2Parser.ExportContext ctx);
	/**
	 * Exit a parse tree produced by {@link mus2Parser#export}.
	 * @param ctx the parse tree
	 */
	void exitExport(mus2Parser.ExportContext ctx);
	/**
	 * Enter a parse tree produced by the {@code XMLFileType}
	 * labeled alternative in {@link mus2Parser#filetype}.
	 * @param ctx the parse tree
	 */
	void enterXMLFileType(mus2Parser.XMLFileTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code XMLFileType}
	 * labeled alternative in {@link mus2Parser#filetype}.
	 * @param ctx the parse tree
	 */
	void exitXMLFileType(mus2Parser.XMLFileTypeContext ctx);
}