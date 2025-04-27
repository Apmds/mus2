
// Generated from crsParser.g4 by ANTLR 4.13.2

#pragma once


#include "antlr4-runtime.h"
#include "crsParser.h"


/**
 * This interface defines an abstract listener for a parse tree produced by crsParser.
 */
class  crsParserListener : public antlr4::tree::ParseTreeListener {
public:

  virtual void enterProgram(crsParser::ProgramContext *ctx) = 0;
  virtual void exitProgram(crsParser::ProgramContext *ctx) = 0;

  virtual void enterLine(crsParser::LineContext *ctx) = 0;
  virtual void exitLine(crsParser::LineContext *ctx) = 0;

  virtual void enterCommand(crsParser::CommandContext *ctx) = 0;
  virtual void exitCommand(crsParser::CommandContext *ctx) = 0;

  virtual void enterUnaryOpsExpr(crsParser::UnaryOpsExprContext *ctx) = 0;
  virtual void exitUnaryOpsExpr(crsParser::UnaryOpsExprContext *ctx) = 0;

  virtual void enterVariableExpr(crsParser::VariableExprContext *ctx) = 0;
  virtual void exitVariableExpr(crsParser::VariableExprContext *ctx) = 0;

  virtual void enterIntExpr(crsParser::IntExprContext *ctx) = 0;
  virtual void exitIntExpr(crsParser::IntExprContext *ctx) = 0;

  virtual void enterParenExpr(crsParser::ParenExprContext *ctx) = 0;
  virtual void exitParenExpr(crsParser::ParenExprContext *ctx) = 0;

  virtual void enterRealExpr(crsParser::RealExprContext *ctx) = 0;
  virtual void exitRealExpr(crsParser::RealExprContext *ctx) = 0;

  virtual void enterAddSubExpr(crsParser::AddSubExprContext *ctx) = 0;
  virtual void exitAddSubExpr(crsParser::AddSubExprContext *ctx) = 0;

  virtual void enterCornerExpr(crsParser::CornerExprContext *ctx) = 0;
  virtual void exitCornerExpr(crsParser::CornerExprContext *ctx) = 0;

  virtual void enterCornerArgs(crsParser::CornerArgsContext *ctx) = 0;
  virtual void exitCornerArgs(crsParser::CornerArgsContext *ctx) = 0;

  virtual void enterArgumentOfInstance(crsParser::ArgumentOfInstanceContext *ctx) = 0;
  virtual void exitArgumentOfInstance(crsParser::ArgumentOfInstanceContext *ctx) = 0;

  virtual void enterInstance(crsParser::InstanceContext *ctx) = 0;
  virtual void exitInstance(crsParser::InstanceContext *ctx) = 0;

  virtual void enterArgumentOfBeacon(crsParser::ArgumentOfBeaconContext *ctx) = 0;
  virtual void exitArgumentOfBeacon(crsParser::ArgumentOfBeaconContext *ctx) = 0;

  virtual void enterInstanceBeacon(crsParser::InstanceBeaconContext *ctx) = 0;
  virtual void exitInstanceBeacon(crsParser::InstanceBeaconContext *ctx) = 0;

  virtual void enterArgumentOfSpot(crsParser::ArgumentOfSpotContext *ctx) = 0;
  virtual void exitArgumentOfSpot(crsParser::ArgumentOfSpotContext *ctx) = 0;

  virtual void enterInstanceSpot(crsParser::InstanceSpotContext *ctx) = 0;
  virtual void exitInstanceSpot(crsParser::InstanceSpotContext *ctx) = 0;

  virtual void enterArgumentOfTarget(crsParser::ArgumentOfTargetContext *ctx) = 0;
  virtual void exitArgumentOfTarget(crsParser::ArgumentOfTargetContext *ctx) = 0;

  virtual void enterInstanceTarget(crsParser::InstanceTargetContext *ctx) = 0;
  virtual void exitInstanceTarget(crsParser::InstanceTargetContext *ctx) = 0;

  virtual void enterArgumentOfWall(crsParser::ArgumentOfWallContext *ctx) = 0;
  virtual void exitArgumentOfWall(crsParser::ArgumentOfWallContext *ctx) = 0;

  virtual void enterInstanceWall(crsParser::InstanceWallContext *ctx) = 0;
  virtual void exitInstanceWall(crsParser::InstanceWallContext *ctx) = 0;

  virtual void enterAssignment(crsParser::AssignmentContext *ctx) = 0;
  virtual void exitAssignment(crsParser::AssignmentContext *ctx) = 0;

  virtual void enterIntDeclaration(crsParser::IntDeclarationContext *ctx) = 0;
  virtual void exitIntDeclaration(crsParser::IntDeclarationContext *ctx) = 0;

  virtual void enterRealDeclaration(crsParser::RealDeclarationContext *ctx) = 0;
  virtual void exitRealDeclaration(crsParser::RealDeclarationContext *ctx) = 0;

  virtual void enterRealDeclareAssign(crsParser::RealDeclareAssignContext *ctx) = 0;
  virtual void exitRealDeclareAssign(crsParser::RealDeclareAssignContext *ctx) = 0;

  virtual void enterIntDeclareAssign(crsParser::IntDeclareAssignContext *ctx) = 0;
  virtual void exitIntDeclareAssign(crsParser::IntDeclareAssignContext *ctx) = 0;


};

