#pragma once

#include "crsParserBaseVisitor.h"
#include "head/all.h"
#include "unordered_map"
#include "crsParserBaseVisitor.h"
using namespace std;
class interpreter : public crsParserBaseVisitor {

private:
    unordered_map<string,types> typeMap;
    unordered_map<types,unordered_map<string,any>> valueMap;
    unordered_map<string,pair<string,vector<crsParser::InstanceContext *>>> modelMap; // model name : { pair[varNames:types separed by ";" and list of instance ]
    int beacon_id = 1;
    int target_id = 1;
    unordered_map<string,any> local_context; // contexto local usado por uma função.

    // variables to help control the model orientation
    bool inside_model = false;
    bool model_vertical_flip = false;
    bool model_horizontal_flip = false;

    scene::builder sb;

    int lineCount = 0;

    // functions
    static float to_float(const any& value);
    template<typename T>
    any perform_operation(const any& expr1, const any& expr2, const string& op) const {
        T val1 = any_cast<T>(expr1);
        T val2 = any_cast<T>(expr2);
        if (op == "+") {
            return any( val1 + val2 );
        } else if (op == "-") {
            return any( val1 - val2 );
        }
        throw runtime_error("Invalid operator: " + op);
    }

    types variableExists(const string &varName) const;
    void putValue(types t, const string &varName, any v);
    void throwError(const string &mssg) const;


public:

   virtual any visitProgram(crsParser::ProgramContext *ctx) override;

   virtual any visitLine(crsParser::LineContext *ctx) override;

   virtual any visitCommand(crsParser::CommandContext *ctx) override;

   virtual any visitUnaryOpsExpr(crsParser::UnaryOpsExprContext *ctx) override;

   virtual any visitVariableExpr(crsParser::VariableExprContext *ctx) override;

   virtual any visitIntExpr(crsParser::IntExprContext *ctx) override;

   virtual any visitRealExpr(crsParser::RealExprContext *ctx) override;

   virtual any visitAddSubExpr(crsParser::AddSubExprContext *ctx) override;

   virtual any visitPoint(crsParser::PointContext *ctx) override;

   virtual any visitCornerArgs(crsParser::CornerArgsContext *ctx) override;

   virtual any visitInstance(crsParser::InstanceContext *ctx) override;

   virtual any visitArgumentOfBeacon(crsParser::ArgumentOfBeaconContext *ctx) override;

   virtual any visitInstanceBeacon(crsParser::InstanceBeaconContext *ctx) override;

   virtual any visitArgumentOfSpot(crsParser::ArgumentOfSpotContext *ctx) override;

   virtual any visitInstanceSpot(crsParser::InstanceSpotContext *ctx) override;

   virtual any visitArgumentOfTarget(crsParser::ArgumentOfTargetContext *ctx) override;

   virtual any visitInstanceTarget(crsParser::InstanceTargetContext *ctx) override;

   virtual any visitArgumentOfWall(crsParser::ArgumentOfWallContext *ctx) override;

   virtual any visitInstanceWall(crsParser::InstanceWallContext *ctx) override;

   virtual any visitAssignment(crsParser::AssignmentContext *ctx) override;

   virtual any visitIntDeclaration(crsParser::IntDeclarationContext *ctx) override;

   virtual any visitRealDeclaration(crsParser::RealDeclarationContext *ctx) override;

   virtual any visitRealDeclareAssign(crsParser::RealDeclareAssignContext *ctx) override;

   virtual any visitIntDeclareAssign(crsParser::IntDeclareAssignContext *ctx) override;

   virtual any visitModel_declare(crsParser::Model_declareContext *ctx) override;

   virtual any visitModel_body(crsParser::Model_bodyContext *ctx) override;

   virtual any visitModel_assign_values(crsParser::Model_assign_valuesContext *ctx) override;

    virtual any visitOBJ_ATRIBUTE(crsParser::OBJ_ATRIBUTEContext *ctx) override;

    virtual any visitPointExprPoint(crsParser::PointExprPointContext *ctx) override;

    virtual any visitPointExprId(crsParser::PointExprIdContext *ctx) override;

    virtual any visitModel_modifier(crsParser::Model_modifierContext *ctx) override;
};
