
// Generated from crsParser.g4 by ANTLR 4.13.2

#pragma once


#include "antlr4-runtime.h"
#include "crsParserVisitor.h"


/**
 * This class provides an empty implementation of crsParserVisitor, which can be
 * extended to create a visitor which only needs to handle a subset of the available methods.
 */
class  crsParserBaseVisitor : public crsParserVisitor {
public:

  virtual std::any visitProgram(crsParser::ProgramContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitLine(crsParser::LineContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitCommand(crsParser::CommandContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitPoint(crsParser::PointContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitUnaryOpsExpr(crsParser::UnaryOpsExprContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitOBJ_ATRIBUTE(crsParser::OBJ_ATRIBUTEContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitVariableExpr(crsParser::VariableExprContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitIntExpr(crsParser::IntExprContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitRealExpr(crsParser::RealExprContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitAddSubExpr(crsParser::AddSubExprContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitPointExprPoint(crsParser::PointExprPointContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitPointExprId(crsParser::PointExprIdContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitCornerArgs(crsParser::CornerArgsContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitInstance(crsParser::InstanceContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitArgumentOfBeacon(crsParser::ArgumentOfBeaconContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitInstanceBeacon(crsParser::InstanceBeaconContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitArgumentOfSpot(crsParser::ArgumentOfSpotContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitInstanceSpot(crsParser::InstanceSpotContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitArgumentOfTarget(crsParser::ArgumentOfTargetContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitInstanceTarget(crsParser::InstanceTargetContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitArgumentOfWall(crsParser::ArgumentOfWallContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitInstanceWall(crsParser::InstanceWallContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitAssignment(crsParser::AssignmentContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitIntDeclaration(crsParser::IntDeclarationContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitRealDeclaration(crsParser::RealDeclarationContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitRealDeclareAssign(crsParser::RealDeclareAssignContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitIntDeclareAssign(crsParser::IntDeclareAssignContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitModel_declare(crsParser::Model_declareContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitModel_body(crsParser::Model_bodyContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitModel_modifier(crsParser::Model_modifierContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitVal(crsParser::ValContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitModel_assign_values(crsParser::Model_assign_valuesContext *ctx) override {
    return visitChildren(ctx);
  }


};

