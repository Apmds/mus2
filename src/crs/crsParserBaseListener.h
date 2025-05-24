
// Generated from crsParser.g4 by ANTLR 4.13.2

#pragma once


#include "antlr4-runtime.h"
#include "crsParserListener.h"


/**
 * This class provides an empty implementation of crsParserListener,
 * which can be extended to create a listener which only needs to handle a subset
 * of the available methods.
 */
class  crsParserBaseListener : public crsParserListener {
public:

  virtual void enterProgram(crsParser::ProgramContext * /*ctx*/) override { }
  virtual void exitProgram(crsParser::ProgramContext * /*ctx*/) override { }

  virtual void enterLine(crsParser::LineContext * /*ctx*/) override { }
  virtual void exitLine(crsParser::LineContext * /*ctx*/) override { }

  virtual void enterCommand(crsParser::CommandContext * /*ctx*/) override { }
  virtual void exitCommand(crsParser::CommandContext * /*ctx*/) override { }

  virtual void enterPoint(crsParser::PointContext * /*ctx*/) override { }
  virtual void exitPoint(crsParser::PointContext * /*ctx*/) override { }

  virtual void enterUnaryOpsExpr(crsParser::UnaryOpsExprContext * /*ctx*/) override { }
  virtual void exitUnaryOpsExpr(crsParser::UnaryOpsExprContext * /*ctx*/) override { }

  virtual void enterOBJ_ATRIBUTE(crsParser::OBJ_ATRIBUTEContext * /*ctx*/) override { }
  virtual void exitOBJ_ATRIBUTE(crsParser::OBJ_ATRIBUTEContext * /*ctx*/) override { }

  virtual void enterVariableExpr(crsParser::VariableExprContext * /*ctx*/) override { }
  virtual void exitVariableExpr(crsParser::VariableExprContext * /*ctx*/) override { }

  virtual void enterIntExpr(crsParser::IntExprContext * /*ctx*/) override { }
  virtual void exitIntExpr(crsParser::IntExprContext * /*ctx*/) override { }

  virtual void enterRealExpr(crsParser::RealExprContext * /*ctx*/) override { }
  virtual void exitRealExpr(crsParser::RealExprContext * /*ctx*/) override { }

  virtual void enterAddSubExpr(crsParser::AddSubExprContext * /*ctx*/) override { }
  virtual void exitAddSubExpr(crsParser::AddSubExprContext * /*ctx*/) override { }

  virtual void enterPointExprPoint(crsParser::PointExprPointContext * /*ctx*/) override { }
  virtual void exitPointExprPoint(crsParser::PointExprPointContext * /*ctx*/) override { }

  virtual void enterPointExprId(crsParser::PointExprIdContext * /*ctx*/) override { }
  virtual void exitPointExprId(crsParser::PointExprIdContext * /*ctx*/) override { }

  virtual void enterCornerArgs(crsParser::CornerArgsContext * /*ctx*/) override { }
  virtual void exitCornerArgs(crsParser::CornerArgsContext * /*ctx*/) override { }

  virtual void enterInstance(crsParser::InstanceContext * /*ctx*/) override { }
  virtual void exitInstance(crsParser::InstanceContext * /*ctx*/) override { }

  virtual void enterArgumentOfBeacon(crsParser::ArgumentOfBeaconContext * /*ctx*/) override { }
  virtual void exitArgumentOfBeacon(crsParser::ArgumentOfBeaconContext * /*ctx*/) override { }

  virtual void enterInstanceBeacon(crsParser::InstanceBeaconContext * /*ctx*/) override { }
  virtual void exitInstanceBeacon(crsParser::InstanceBeaconContext * /*ctx*/) override { }

  virtual void enterArgumentOfSpot(crsParser::ArgumentOfSpotContext * /*ctx*/) override { }
  virtual void exitArgumentOfSpot(crsParser::ArgumentOfSpotContext * /*ctx*/) override { }

  virtual void enterInstanceSpot(crsParser::InstanceSpotContext * /*ctx*/) override { }
  virtual void exitInstanceSpot(crsParser::InstanceSpotContext * /*ctx*/) override { }

  virtual void enterArgumentOfTarget(crsParser::ArgumentOfTargetContext * /*ctx*/) override { }
  virtual void exitArgumentOfTarget(crsParser::ArgumentOfTargetContext * /*ctx*/) override { }

  virtual void enterInstanceTarget(crsParser::InstanceTargetContext * /*ctx*/) override { }
  virtual void exitInstanceTarget(crsParser::InstanceTargetContext * /*ctx*/) override { }

  virtual void enterArgumentOfWall(crsParser::ArgumentOfWallContext * /*ctx*/) override { }
  virtual void exitArgumentOfWall(crsParser::ArgumentOfWallContext * /*ctx*/) override { }

  virtual void enterInstanceWall(crsParser::InstanceWallContext * /*ctx*/) override { }
  virtual void exitInstanceWall(crsParser::InstanceWallContext * /*ctx*/) override { }

  virtual void enterAssignment(crsParser::AssignmentContext * /*ctx*/) override { }
  virtual void exitAssignment(crsParser::AssignmentContext * /*ctx*/) override { }

  virtual void enterIntDeclaration(crsParser::IntDeclarationContext * /*ctx*/) override { }
  virtual void exitIntDeclaration(crsParser::IntDeclarationContext * /*ctx*/) override { }

  virtual void enterRealDeclaration(crsParser::RealDeclarationContext * /*ctx*/) override { }
  virtual void exitRealDeclaration(crsParser::RealDeclarationContext * /*ctx*/) override { }

  virtual void enterRealDeclareAssign(crsParser::RealDeclareAssignContext * /*ctx*/) override { }
  virtual void exitRealDeclareAssign(crsParser::RealDeclareAssignContext * /*ctx*/) override { }

  virtual void enterIntDeclareAssign(crsParser::IntDeclareAssignContext * /*ctx*/) override { }
  virtual void exitIntDeclareAssign(crsParser::IntDeclareAssignContext * /*ctx*/) override { }

  virtual void enterModel_declare(crsParser::Model_declareContext * /*ctx*/) override { }
  virtual void exitModel_declare(crsParser::Model_declareContext * /*ctx*/) override { }

  virtual void enterModel_body(crsParser::Model_bodyContext * /*ctx*/) override { }
  virtual void exitModel_body(crsParser::Model_bodyContext * /*ctx*/) override { }

  virtual void enterModel_modifier(crsParser::Model_modifierContext * /*ctx*/) override { }
  virtual void exitModel_modifier(crsParser::Model_modifierContext * /*ctx*/) override { }

  virtual void enterVal(crsParser::ValContext * /*ctx*/) override { }
  virtual void exitVal(crsParser::ValContext * /*ctx*/) override { }

  virtual void enterModel_assign_values(crsParser::Model_assign_valuesContext * /*ctx*/) override { }
  virtual void exitModel_assign_values(crsParser::Model_assign_valuesContext * /*ctx*/) override { }


  virtual void enterEveryRule(antlr4::ParserRuleContext * /*ctx*/) override { }
  virtual void exitEveryRule(antlr4::ParserRuleContext * /*ctx*/) override { }
  virtual void visitTerminal(antlr4::tree::TerminalNode * /*node*/) override { }
  virtual void visitErrorNode(antlr4::tree::ErrorNode * /*node*/) override { }

};

