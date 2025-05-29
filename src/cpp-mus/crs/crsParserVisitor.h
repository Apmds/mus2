
// Generated from crsParser.g4 by ANTLR 4.13.2

#pragma once


#include "antlr4-runtime.h"
#include "crsParser.h"



/**
 * This class defines an abstract visitor for a parse tree
 * produced by crsParser.
 */
class  crsParserVisitor : public antlr4::tree::AbstractParseTreeVisitor {
public:

  /**
   * Visit parse trees produced by crsParser.
   */
    virtual std::any visitProgram(crsParser::ProgramContext *context) = 0;

    virtual std::any visitLine(crsParser::LineContext *context) = 0;

    virtual std::any visitCommand(crsParser::CommandContext *context) = 0;

    virtual std::any visitPoint(crsParser::PointContext *context) = 0;

    virtual std::any visitUnaryOpsExpr(crsParser::UnaryOpsExprContext *context) = 0;

    virtual std::any visitOBJ_ATRIBUTE(crsParser::OBJ_ATRIBUTEContext *context) = 0;

    virtual std::any visitVariableExpr(crsParser::VariableExprContext *context) = 0;

    virtual std::any visitIntExpr(crsParser::IntExprContext *context) = 0;

    virtual std::any visitRealExpr(crsParser::RealExprContext *context) = 0;

    virtual std::any visitAddSubExpr(crsParser::AddSubExprContext *context) = 0;

    virtual std::any visitPointExprPoint(crsParser::PointExprPointContext *context) = 0;

    virtual std::any visitPointExprId(crsParser::PointExprIdContext *context) = 0;

    virtual std::any visitCornerArgs(crsParser::CornerArgsContext *context) = 0;

    virtual std::any visitInstance(crsParser::InstanceContext *context) = 0;

    virtual std::any visitArgumentOfBeacon(crsParser::ArgumentOfBeaconContext *context) = 0;

    virtual std::any visitInstanceBeacon(crsParser::InstanceBeaconContext *context) = 0;

    virtual std::any visitArgumentOfSpot(crsParser::ArgumentOfSpotContext *context) = 0;

    virtual std::any visitInstanceSpot(crsParser::InstanceSpotContext *context) = 0;

    virtual std::any visitArgumentOfTarget(crsParser::ArgumentOfTargetContext *context) = 0;

    virtual std::any visitInstanceTarget(crsParser::InstanceTargetContext *context) = 0;

    virtual std::any visitArgumentOfWall(crsParser::ArgumentOfWallContext *context) = 0;

    virtual std::any visitInstanceWall(crsParser::InstanceWallContext *context) = 0;

    virtual std::any visitAssignment(crsParser::AssignmentContext *context) = 0;

    virtual std::any visitIntDeclaration(crsParser::IntDeclarationContext *context) = 0;

    virtual std::any visitRealDeclaration(crsParser::RealDeclarationContext *context) = 0;

    virtual std::any visitRealDeclareAssign(crsParser::RealDeclareAssignContext *context) = 0;

    virtual std::any visitIntDeclareAssign(crsParser::IntDeclareAssignContext *context) = 0;

    virtual std::any visitModel_declare(crsParser::Model_declareContext *context) = 0;

    virtual std::any visitModel_body(crsParser::Model_bodyContext *context) = 0;

    virtual std::any visitModel_modifier(crsParser::Model_modifierContext *context) = 0;

    virtual std::any visitVal(crsParser::ValContext *context) = 0;

    virtual std::any visitModel_assign_values(crsParser::Model_assign_valuesContext *context) = 0;


};

