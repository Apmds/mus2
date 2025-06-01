#include "interpreter.h"
#include "head/beacon.h"
#include <any>
#include <iostream>
#include <ostream>
#include <string>
#include <utility>

any interpreter::visitProgram(crsParser::ProgramContext *ctx) {

    // init
    for ( int i = 0; i < static_cast<int>(types::TYPES_COUNT); ++i){
        valueMap[static_cast<types>(i)];
    }

    visitChildren(ctx);
    return any(sb.build());
}

any interpreter::visitLine(crsParser::LineContext *ctx) {
  lineCount++;
  return visitChildren(ctx);
}

any interpreter::visitCommand(crsParser::CommandContext *ctx) {

  return visitChildren(ctx);
}

any interpreter::visitUnaryOpsExpr(crsParser::UnaryOpsExprContext *ctx) {
      any res;
      any r;

    cout << "here"<< endl;

  any express = visit(ctx->expr());
  string op = ctx->op->getText();

  if (int *exprInt = any_cast<int>(&express)) {
    if (op == "--") {
      return --(*exprInt);
    } else {
      return ++(*exprInt);
    }
  } else {
    float *exprFloat = any_cast<float>(&express);
    if (op == "--") {
      return --(*exprFloat);
    } else {
      return ++(*exprFloat);
    }
  }
}

any interpreter::visitVariableExpr(crsParser::VariableExprContext *ctx) {

    string varName = ctx->ID()->getText();
    types type = this->variableExists(varName);

    // Obtém o valor da variável
    try {
        const auto& mapNameToValue = valueMap.at(type);
        return mapNameToValue.at(varName);
    } catch (const out_of_range&) {
        throw runtime_error("Variable '" + varName + "' declared but not initialized");
    }
}

any interpreter::visitIntExpr(crsParser::IntExprContext *ctx) {

    int nmr = stoi(ctx->INT_NUM()->getText());

    if (ctx->sig && ctx->sig->getText() == "-") {
        nmr = -nmr;
    }
    // cout <<to_string(nmr)<<endl;
    return any(static_cast<float>(nmr)); // ints are converted in real numbers
}


any interpreter::visitRealExpr(crsParser::RealExprContext *ctx) {

  float nmr = stof(ctx->REAL_NUM()->getText());

    if (ctx->sig && ctx->sig->getText() == "-") {
        nmr = -nmr;
    }

  return nmr;
}

any interpreter::visitAddSubExpr(crsParser::AddSubExprContext *ctx) {
    // get op
    string op = ctx->op->getText();

    // visit inner expr
    any expr1 = visit(ctx->expr(0));
    any expr2 = visit(ctx->expr(1));

    // ensure same type
    if (expr1.type() != expr2.type()) {
        throw runtime_error("Add/Sub operations require matching datatypes");
    }

    try {
        // perform operation
        if (expr1.type() == typeid(int)) {
            return perform_operation<int>(expr1, expr2, op);
        } else if (expr1.type() == typeid(float)) {
            return perform_operation<float>(expr1, expr2, op);
        } else if (expr1.type() == typeid(point)) {
            return perform_operation<point>(expr1, expr2, op);
        }
    }
    catch (const bad_any_cast&){
        cerr << "bad_any_cast on visitAddSub"<<endl;
    }

    throw runtime_error("Unsupported datatype for Add/Sub operation");
}

any interpreter::visitPoint(crsParser::PointContext *ctx) {

    // visit expr
    const any expr1 = visit(ctx->expr(0));
    const any expr2 = visit(ctx->expr(1));

    // to_float
    float nmr1 = to_float(expr1);
    float nmr2 = to_float(expr2);

    if ( ctx->op != nullptr ) {

        auto const op = ctx->op->getText();

        if (op == "++") {
            nmr1++;
            nmr2++;
        }
        if (op == "--") {
            nmr1--;
            nmr2--;
        }
    }

    // create dot
    pair<float,float> c = {nmr1, nmr2};
    point ponto(c);
    return any(ponto);
}

any interpreter::visitCornerArgs(crsParser::CornerArgsContext *ctx) {
  vector<point> res;

  for ( auto a : ctx->pointExpr() ){
      auto temp = visit(a);
      if (temp.has_value()){
          try {
              res.push_back(any_cast<point>(temp));
          }
          catch (const bad_any_cast&){
              cerr << "bad_any_cast on visitCornersArgs"<<endl;
          }
      }
  }

  return any(res);
}

any interpreter::visitInstance(crsParser::InstanceContext *ctx) {
    return visitChildren(ctx);
}

any interpreter::visitArgumentOfBeacon(crsParser::ArgumentOfBeaconContext *ctx) {
    float height = 0.0f;
    point position;

    // POSITION EQUALS expr COMMA H

    auto posAny = visit(ctx->pointExpr());
    auto heightAny = visit(ctx->expr());
    position = any_cast<point>(posAny);
    height = any_cast<float>(heightAny);

    // prepare and return
    pair<float,point> res = {height,position};
    return any(res);
}

any interpreter::visitInstanceBeacon(crsParser::InstanceBeaconContext *ctx) {

// process beacon args
  auto argsAny =  visitArgumentOfBeacon(ctx->argumentOfBeacon());
  auto args = any_cast<pair<float,point>>(argsAny);

  // create and add beacon
  beacon b(args.second,args.first, beacon_id++);
  this->sb.addBeacon(b);

  return any(true); //no need to return nothing concrete
}

any interpreter::visitArgumentOfSpot(crsParser::ArgumentOfSpotContext *ctx) {
    float heading = 0.0f;
    point position;

    auto posAny = visit(ctx->pointExpr());
    auto headingAny = visit(ctx->expr());
    position = any_cast<point>(posAny);
    heading = any_cast<float>(headingAny);
    heading = angle::normalize(heading);
    angle a(heading);

    // prepare and return
    pair<angle,point> res = {a,position};
    return res;
}

any interpreter::visitInstanceSpot(crsParser::InstanceSpotContext *ctx) {

    // process beacon args
    const auto argsAny =  visitArgumentOfSpot(ctx->argumentOfSpot());
    auto [fst, snd] = any_cast<pair<angle,point>>(argsAny);

    // create and add spot
    pose b(snd,fst);
    this->sb.addSpot(b);

    return any(true); //no need to return nothing concrete
}

any interpreter::visitArgumentOfTarget(crsParser::ArgumentOfTargetContext *ctx) {
    float radius = 0.0f;
    point position;


    auto posAny = visit(ctx->pointExpr());
    auto headingAny = visit(ctx->expr());
    position = any_cast<point>(posAny);
    radius = any_cast<float>(headingAny);

    // prepare and return
    pair<float,point> res = {radius,position};
    return any(res);
}

any interpreter::visitInstanceTarget(crsParser::InstanceTargetContext *ctx) {

    // process beacon args
    auto argsAny =  visitArgumentOfTarget(ctx->argumentOfTarget());
    auto args = any_cast<pair<float,point>>(argsAny);

    // create and add target
    target b(args.second,args.first, target_id++);
    this->sb.addTarget(b);

    return any(true); //no need to return nothing concrete
}

any interpreter::visitArgumentOfWall(crsParser::ArgumentOfWallContext *ctx) {
    float height = 0.0f;
    vector<point> corners;

    auto cornersAny = visit(ctx->cornerArgs());
    auto heightAny = visit(ctx->expr());

    // cast
    corners = any_cast<vector<point>>(cornersAny);
    height = any_cast<float>(heightAny);

    // prepare and return
    pair<float,vector<point>> res = {height,corners};
    return any(res);
}

any interpreter::visitInstanceWall(crsParser::InstanceWallContext *ctx) {
    // process beacon args
    auto argsAny =  visitArgumentOfWall(ctx->argumentOfWall());
    auto args = any_cast<pair<float,vector<point> >>(argsAny);

    // create and add target
    wall w(args.second,args.first);
    this->sb.addWall(w);

    return any(true); //no need to return nothing concrete
}

any interpreter::visitAssignment(crsParser::AssignmentContext *ctx) {

    for (int i = 0; i < ctx->ID().size(); ++i){
        string varName = ctx->ID()[i]->getText();
        types type = variableExists(varName);

        auto val = visit(ctx->expr()[i]);

        putValue(type,varName,val);

    }

    return any(true); // no need to return nothing in concrete
}

any interpreter::visitIntDeclaration(crsParser::IntDeclarationContext *ctx) {
    for ( auto id : ctx->ID() ){

        string varName = id->getText();
        putValue(types::INT,varName,any(0));

    }

    return any(true);
}

any interpreter::visitRealDeclaration(crsParser::RealDeclarationContext *ctx) {
    for ( auto id : ctx->ID() ){

        string varName = id->getText();
        putValue(types::REAL,varName,any(.0f));

    }

    return any(true);
}

any interpreter::visitRealDeclareAssign(crsParser::RealDeclareAssignContext *ctx) {
  for ( int i = 0; i < ctx->ID().size(); ++i ){

      string varName = ctx->ID().at(i)->getText();
      auto val = visit( ctx->expr().at(i));

      putValue(types::REAL, varName, val);

  }

  return any(true);
}

any interpreter::visitIntDeclareAssign(crsParser::IntDeclareAssignContext *ctx) {
    for ( int i = 0; i < ctx->ID().size(); ++i ){

        string varName = ctx->ID().at(i)->getText();
        auto val = visit( ctx->expr().at(i));

        putValue(types::INT, varName, val);

    }

    return any(true);
}

any interpreter::visitModel_declare(crsParser::Model_declareContext *ctx){

    const auto model_name = ctx->ID()[0]->getText();
    string var_name_type = ""; // TODO: remove this

    any instances = visit(ctx->model_body());
    vector<crsParser::InstanceContext*> instance_states;
    if (instances.has_value()) {
        instance_states = any_cast<vector<crsParser::InstanceContext*>>(instances);
    }

    modelMap[model_name] = make_pair(var_name_type, instance_states);

    return any(true);
}

any interpreter::visitModel_body (crsParser::Model_bodyContext *ctx){

    vector<crsParser::InstanceContext* > instances;
    for ( auto ins : ctx->instance()  )
        instances.push_back(ins);

    return any(instances);
}

any interpreter::visitModel_assign_values(crsParser::Model_assign_valuesContext *ctx){
    auto model_name = ctx->ID()[0]->getText();

    auto it = modelMap.find(model_name);
    if (it == modelMap.end()) {
        throw invalid_argument("Model [" + model_name +"] was not created");
    }

    // get model content
    const string& var_schema = it->second.first; // i think it is not needed?!?!?!
    const vector<crsParser::InstanceContext*>& instances = it->second.second;

    // process given parameters
    unordered_map<string,any> val_map;

    for ( int i = 1; i < ctx->ID().size(); ++i ) {
        string var_name = ctx->ID()[i]->getText();
        const auto value = visit(ctx->val()[i-1]);
        val_map[var_name] = value;
    }

    // change contex
    const auto local_context_prev = local_context;
    local_context = val_map; // TODO: instead of changing the local_context append val_map to it
    inside_model = true;

    if (ctx->model_modifier() != nullptr) {
        visit(ctx->model_modifier());
    }

    // process model body
    for (const auto ins : instances) {
        visit(ins);
    }

    inside_model = false;

    // restore context
    local_context = local_context_prev ;

    return any();
}

float interpreter::to_float(const any& value){
    try {
        if (value.type() == typeid(int)) {
            return static_cast<float>(any_cast<int>(value));
        } else if (value.type() == typeid(float)) {
            return any_cast<float>(value);
        }
    } catch (const bad_any_cast&) {
        // invalid cast
    }
    throw runtime_error("Expected int or float in expression");
}

types interpreter::variableExists(const string &varName) const {
    /*
     * asserts that the variable was declared
     * */

    types type;
    try {
        type = typeMap.at(varName);
    } catch (const out_of_range&) {
        throwError("Variable \"" + varName +"\" was not declared.");
    }

    return type;
}

void interpreter::throwError(const string &mssg) const {
    const string l = "Error on line " + to_string(lineCount) + ": ";
    throw runtime_error(l + mssg);
}

void interpreter::putValue(types t, const string &varName, any v) {
    auto& v_map = this->valueMap.at(t);
    v_map[varName] = v;
    typeMap[varName] = t;
}

 any interpreter::visitOBJ_ATRIBUTE(crsParser::OBJ_ATRIBUTEContext *ctx) {
    const auto var_name_a = ctx->ID()[0]->getText();
    const auto field = ctx->ID()[1]->getText();

    // check if value is in local context
    const auto it_a = local_context.find(var_name_a);
    if ( it_a == local_context.end() ) {
        throwError("Variable \"" + var_name_a +"\" was not declared.");
    }

    // try to convert any to a valid object
    const auto obj = it_a->second;
    point p;
    try {
        p = any_cast<point>(obj);
    }
    catch (const bad_any_cast&) {
        throwError("Variable \"" + var_name_a +"\" is not a point-> " +  var_name_a + "." + field+" <-  it not valid");
    }

    if ( field == "x") {
        return p.getPosition().first;
    }
    if ( field == "y") {
        return p.getPosition().second;
    }


    throwError(field + " is not a valid attribute for a point-> " + var_name_a + ".");
    return any();
}
any interpreter::visitPointExprPoint(crsParser::PointExprPointContext *ctx) {
    any res = visit(ctx->point());

    // it is not inside a model or does not need to flip
    if ( !inside_model || ( !model_horizontal_flip and !model_vertical_flip ) )
        return res ;

    // flip coordinates
    const auto p = any_cast<point>(res);
    auto coords = p.getPosition();

    if ( model_horizontal_flip ) {
        coords.first *= -1;
    }
    if ( model_vertical_flip ) {
        coords.second *= -1;
    }

    point rp(coords);

    return std::any(rp);
}

any interpreter::visitPointExprId(crsParser::PointExprIdContext *ctx) {

    const auto var_name = ctx->ID()->getText();

    // check if value is in local context
    const auto it = local_context.find(var_name);
    if ( it == local_context.end() ) {
        throwError("Variable \"" + var_name +"\" was not declared.");
    }

    return it->second;
}

any interpreter::visitModel_modifier(crsParser::Model_modifierContext *ctx) {
    if (! inside_model ) {
        return any();
    }

    const auto horizontal_count = ctx->HORIZONTAL().size();
    const auto vertical_count = ctx->VERTICAL().size();

    model_horizontal_flip = (horizontal_count%2 == 1);
    model_vertical_flip = (vertical_count%2 == 1);

    return any();

}
