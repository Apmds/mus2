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
	 * Visit a parse tree produced by {@link mus2Parser#body}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBody(mus2Parser.BodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#bodyContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBodyContent(mus2Parser.BodyContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#bodyLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBodyLine(mus2Parser.BodyLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#moveCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMoveCall(mus2Parser.MoveCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#moveContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMoveContent(mus2Parser.MoveContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#twistCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTwistCall(mus2Parser.TwistCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#connectCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConnectCall(mus2Parser.ConnectCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#dec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDec(mus2Parser.DecContext ctx);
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
	 * Visit a parse tree produced by the {@code TurnLedOn}
	 * labeled alternative in {@link mus2Parser#ledCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTurnLedOn(mus2Parser.TurnLedOnContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TurnLedOff}
	 * labeled alternative in {@link mus2Parser#ledCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTurnLedOff(mus2Parser.TurnLedOffContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LedSense}
	 * labeled alternative in {@link mus2Parser#ledStateCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLedSense(mus2Parser.LedSenseContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#withCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWithCall(mus2Parser.WithCallContext ctx);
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
	 * Visit a parse tree produced by the {@code BeaconSense}
	 * labeled alternative in {@link mus2Parser#beaconCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeaconSense(mus2Parser.BeaconSenseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BeaconCount}
	 * labeled alternative in {@link mus2Parser#beaconCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeaconCount(mus2Parser.BeaconCountContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#musValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMusValue(mus2Parser.MusValueContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PointVar}
	 * labeled alternative in {@link mus2Parser#point}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPointVar(mus2Parser.PointVarContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PointFromMemberAccess}
	 * labeled alternative in {@link mus2Parser#point}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPointFromMemberAccess(mus2Parser.PointFromMemberAccessContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PointFromExpr}
	 * labeled alternative in {@link mus2Parser#point}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPointFromExpr(mus2Parser.PointFromExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PointGps}
	 * labeled alternative in {@link mus2Parser#point}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPointGps(mus2Parser.PointGpsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PoseVar}
	 * labeled alternative in {@link mus2Parser#pose}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPoseVar(mus2Parser.PoseVarContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PoseFromMemberAccess}
	 * labeled alternative in {@link mus2Parser#pose}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPoseFromMemberAccess(mus2Parser.PoseFromMemberAccessContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PoseFromExpr}
	 * labeled alternative in {@link mus2Parser#pose}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPoseFromExpr(mus2Parser.PoseFromExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PointDistance}
	 * labeled alternative in {@link mus2Parser#pointOperation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPointDistance(mus2Parser.PointDistanceContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumExprCast}
	 * labeled alternative in {@link mus2Parser#cast}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumExprCast(mus2Parser.NumExprCastContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumExprBool}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumExprBool(mus2Parser.NumExprBoolContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumExprParenthesis}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumExprParenthesis(mus2Parser.NumExprParenthesisContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprListElement}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprListElement(mus2Parser.ExprListElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumExprToDegrees}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumExprToDegrees(mus2Parser.NumExprToDegreesContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Prefix}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrefix(mus2Parser.PrefixContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprText}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprText(mus2Parser.ExprTextContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumExprInt}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumExprInt(mus2Parser.NumExprIntContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LogicalOr}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalOr(mus2Parser.LogicalOrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumExprOpPoint}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumExprOpPoint(mus2Parser.NumExprOpPointContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprCast}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprCast(mus2Parser.ExprCastContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MultDivMod}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultDivMod(mus2Parser.MultDivModContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LogicalAnd}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalAnd(mus2Parser.LogicalAndContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprLoadScene}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprLoadScene(mus2Parser.ExprLoadSceneContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprMember}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprMember(mus2Parser.ExprMemberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Atan}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtan(mus2Parser.AtanContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringConcat}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringConcat(mus2Parser.StringConcatContext ctx);
	/**
	 * Visit a parse tree produced by the {@code UnarySign}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnarySign(mus2Parser.UnarySignContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BitOr}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBitOr(mus2Parser.BitOrContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AddSub}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddSub(mus2Parser.AddSubContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BitShift}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBitShift(mus2Parser.BitShiftContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprPoint}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprPoint(mus2Parser.ExprPointContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Relational}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelational(mus2Parser.RelationalContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumFromMus}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumFromMus(mus2Parser.NumFromMusContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumFromMemberAccess}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumFromMemberAccess(mus2Parser.NumFromMemberAccessContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprPose}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprPose(mus2Parser.ExprPoseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumExprName}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumExprName(mus2Parser.NumExprNameContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumExprReal}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumExprReal(mus2Parser.NumExprRealContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Postfix}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostfix(mus2Parser.PostfixContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BitXor}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBitXor(mus2Parser.BitXorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExprList}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprList(mus2Parser.ExprListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BitAnd}
	 * labeled alternative in {@link mus2Parser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBitAnd(mus2Parser.BitAndContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#memberAccess}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMemberAccess(mus2Parser.MemberAccessContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#member}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMember(mus2Parser.MemberContext ctx);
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
	 * Visit a parse tree produced by the {@code BooleanType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBooleanType(mus2Parser.BooleanTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TargetType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTargetType(mus2Parser.TargetTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PointType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPointType(mus2Parser.PointTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BeaconType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBeaconType(mus2Parser.BeaconTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PoseType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPoseType(mus2Parser.PoseTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code WallType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWallType(mus2Parser.WallTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ListType}
	 * labeled alternative in {@link mus2Parser#dataType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListType(mus2Parser.ListTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TextRead}
	 * labeled alternative in {@link mus2Parser#textExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTextRead(mus2Parser.TextReadContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TextDirect}
	 * labeled alternative in {@link mus2Parser#textExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTextDirect(mus2Parser.TextDirectContext ctx);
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
	 * Visit a parse tree produced by {@link mus2Parser#aliasDef}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAliasDef(mus2Parser.AliasDefContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#whileCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileCall(mus2Parser.WhileCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#ifCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfCall(mus2Parser.IfCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#foreachCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForeachCall(mus2Parser.ForeachCallContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TargetSense}
	 * labeled alternative in {@link mus2Parser#targetCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTargetSense(mus2Parser.TargetSenseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TargetCount}
	 * labeled alternative in {@link mus2Parser#targetCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTargetCount(mus2Parser.TargetCountContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#floorCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFloorCall(mus2Parser.FloorCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#gpsCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGpsCall(mus2Parser.GpsCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#infraredCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInfraredCall(mus2Parser.InfraredCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link mus2Parser#bumperCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBumperCall(mus2Parser.BumperCallContext ctx);
}