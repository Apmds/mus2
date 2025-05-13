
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

  virtual std::any visitUnaryOpsExpr(crsParser::UnaryOpsExprContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitVariableExpr(crsParser::VariableExprContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitIntExpr(crsParser::IntExprContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitParenExpr(crsParser::ParenExprContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitRealExpr(crsParser::RealExprContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitAddSubExpr(crsParser::AddSubExprContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitCornerExpr(crsParser::CornerExprContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitCornerArgs(crsParser::CornerArgsContext *ctx) override {
    return visitChildren(ctx);
  }

  virtual std::any visitArgumentOfInstance(crsParser::ArgumentOfInstanceContext *ctx) override {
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


};

