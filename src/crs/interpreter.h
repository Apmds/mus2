#pragma once

#include "crsParserBaseVisitor.h"
#include "head/all.h"
#include "unordered_map"
#include "crsParserBaseVisitor.h"

class interpreter : public crsParserBaseVisitor {

private:
    std::unordered_map<std::string,types> typeMap;
    std::unordered_map<types,std::unordered_map<std::string,std::any>> valueMap;
    scene::builder sb;
    int lineCount = 0;

    // functions
    float to_float(const std::any& value);
    template<typename T>
    std::any perform_operation(const std::any& expr1, const std::any& expr2, const std::string& op) {
        T val1 = std::any_cast<T>(expr1);
        T val2 = std::any_cast<T>(expr2);
        if (op == "+") {
            return std::any( val1 + val2 );
        } else if (op == "-") {
            return std::any( val1 - val2 );
        }
        throw std::runtime_error("Invalid operator: " + op);
    }

    types variableExists(std::string varName);
    void putValue(types t, std::string varName, std::any v);
    void throwError(std::string mssg);


public:

   virtual std::any visitProgram(crsParser::ProgramContext *ctx) override;

   virtual std::any visitLine(crsParser::LineContext *ctx) override;

   virtual std::any visitCommand(crsParser::CommandContext *ctx) override;

   virtual std::any visitUnaryOpsExpr(crsParser::UnaryOpsExprContext *ctx) override;

   virtual std::any visitVariableExpr(crsParser::VariableExprContext *ctx) override;

   virtual std::any visitIntExpr(crsParser::IntExprContext *ctx) override;

   virtual std::any visitParenExpr(crsParser::ParenExprContext *ctx) override;

   virtual std::any visitRealExpr(crsParser::RealExprContext *ctx) override;

   virtual std::any visitAddSubExpr(crsParser::AddSubExprContext *ctx) override;

   virtual std::any visitCornerExpr(crsParser::CornerExprContext *ctx) override;

   virtual std::any visitCornerArgs(crsParser::CornerArgsContext *ctx) override;

   virtual std::any visitArgumentOfInstance(crsParser::ArgumentOfInstanceContext *ctx) override;

   virtual std::any visitInstance(crsParser::InstanceContext *ctx) override;

   virtual std::any visitArgumentOfBeacon(crsParser::ArgumentOfBeaconContext *ctx) override;

   virtual std::any visitInstanceBeacon(crsParser::InstanceBeaconContext *ctx) override;

   virtual std::any visitArgumentOfSpot(crsParser::ArgumentOfSpotContext *ctx) override;

   virtual std::any visitInstanceSpot(crsParser::InstanceSpotContext *ctx) override;

   virtual std::any visitArgumentOfTarget(crsParser::ArgumentOfTargetContext *ctx) override;

   virtual std::any visitInstanceTarget(crsParser::InstanceTargetContext *ctx) override;

   virtual std::any visitArgumentOfWall(crsParser::ArgumentOfWallContext *ctx) override;

   virtual std::any visitInstanceWall(crsParser::InstanceWallContext *ctx) override;

   virtual std::any visitAssignment(crsParser::AssignmentContext *ctx) override;

   virtual std::any visitIntDeclaration(crsParser::IntDeclarationContext *ctx) override;

   virtual std::any visitRealDeclaration(crsParser::RealDeclarationContext *ctx) override;

   virtual std::any visitRealDeclareAssign(crsParser::RealDeclareAssignContext *ctx) override;

   virtual std::any visitIntDeclareAssign(crsParser::IntDeclareAssignContext *ctx) override;
};
