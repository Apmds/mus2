#include "interpreter.h"
#include <any>
#include <iostream>
#include <iterator>
#include <ostream>
#include <string>
#include <utility>

std::any interpreter::visitProgram(crsParser::ProgramContext *ctx) {

    // init
    for ( int i = 0; i < static_cast<int>(types::TYPES_COUNT); ++i){
        valueMap[static_cast<types>(i)];
    }

    visitChildren(ctx);
    return std::any(sb.build());
}

std::any interpreter::visitLine(crsParser::LineContext *ctx) {
  lineCount++;
  return visitChildren(ctx);
}

std::any interpreter::visitCommand(crsParser::CommandContext *ctx) {

  return visitChildren(ctx);
}

std::any interpreter::visitUnaryOpsExpr(crsParser::UnaryOpsExprContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }

  std::any express = visit(ctx->expr());
  std::string op = ctx->op->getText();

  if (int *exprInt = std::any_cast<int>(&express)) {
    if (op == "--") {
      return --(*exprInt); // podes por so *exprInt - 1 i guess mas assim mostro
                           // que sabo muito de c++
    } else {
      return ++(*exprInt);
    }
  } else if (float *exprFloat = std::any_cast<float>(&express)) {
    if (op == "--") {
      return --(*exprFloat); // podes por so *exprInt - 1 i guess mas assim
                             // mostro que sabo muito de c++
    } else {
      return ++(*exprFloat);
    }
  } else if (point *exprPoint = std::any_cast<point>(&express)) {
    if (op == "--") {
      std::pair<float, float> coords = exprPoint->getPosition();
      float x = coords.first;
      float y = coords.second;
      std::pair<float, float> coordsNovas = {--x, --y};
      point ponto(coordsNovas);
      return ponto;

    } else {
      std::pair<float, float> coords = exprPoint->getPosition();
      float x = coords.first;
      float y = coords.second;
      std::pair<float, float> coordsNovas = {++x, ++y};
      point ponto(coordsNovas);
      return ponto;
    } 
  }
   return res;
}

std::any interpreter::visitVariableExpr(crsParser::VariableExprContext *ctx) {

    std::string varName = ctx->ID()->getText();
    types type = this->variableExists(varName);

    // Obtém o valor da variável
    try {
        const auto& mapNameToValue = valueMap.at(type);
        std::cout << "VarVisit " << varName << " value: " << "nao consigo prointar o valor (c++)" << std::endl;
        return mapNameToValue.at(varName);
    } catch (const std::out_of_range&) {
        throw std::runtime_error("Variable '" + varName + "' declared but not initialized");
    }
}

std::any interpreter::visitIntExpr(crsParser::IntExprContext *ctx) {

    int nmr = std::stoi(ctx->INT_NUM()->getText());

    if (ctx->sig && ctx->sig->getText() == "-") {
        nmr = -nmr;
    }
    // std::cout <<std::to_string(nmr)<<std::endl;
    std::cout << "Ints " << nmr << std::endl;
    return std::any(static_cast<float>(nmr)); // ints are converted in real numbers
}

std::any interpreter::visitParenExpr(crsParser::ParenExprContext *ctx) {
    std::any expr1 = visit(ctx->expr(0));
    std::any expr2 = visit(ctx->expr(1));

    // cast expr
    float nmr1 = to_float(expr1);
    float nmr2 = to_float(expr2);

    std::pair<float,float> cords = {nmr1,nmr2};
    point ponto(cords);
    std::cout << "Ponto expr " << "( "<< nmr1 << ", " << nmr2 << " )"<< std::endl;
    return std::any(ponto);
}

std::any interpreter::visitRealExpr(crsParser::RealExprContext *ctx) {

  float nmr = std::stof(ctx->REAL_NUM()->getText());

    if (ctx->sig && ctx->sig->getText() == "-") {
        nmr = -nmr;
    }
    std::cout << "Real " << nmr << std::endl;
  return nmr;
}

std::any interpreter::visitAddSubExpr(crsParser::AddSubExprContext *ctx) {
    // get op
    std::string op = ctx->op->getText();

    // visit inner expr
    std::any expr1 = visit(ctx->expr(0));
    std::any expr2 = visit(ctx->expr(1));

    // ensure same type
    if (expr1.type() != expr2.type()) {
        throw std::runtime_error("Add/Sub operations require matching datatypes");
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
    catch (const std::bad_any_cast&){
        std::cerr << "bad_any_cast on visitAddSub"<<std::endl;
    }

    throw std::runtime_error("Unsupported datatype for Add/Sub operation");
}

std::any interpreter::visitCornerExpr(crsParser::CornerExprContext *ctx) {
    // visit expr
    std::any expr1 = visit(ctx->expr(0));
    std::any expr2 = visit(ctx->expr(1));

    // to_float
    float nmr1 = to_float(expr1);
    float nmr2 = to_float(expr2);

    // create dot
    std::pair<float,float> c = {nmr1, nmr2};
    point ponto(c);
    std::cout << "Corner expr " << "( "<< nmr1 << ", " << nmr2 << " )"<< std::endl;
    return std::any(ponto);
}

std::any interpreter::visitCornerArgs(crsParser::CornerArgsContext *ctx) {
  std::vector<point> res;

  for ( auto a : ctx->cornerExpr() ){
      auto temp = visit(a);
      if (temp.has_value()){
          try {
              res.push_back(std::any_cast<point>(temp));
          }
          catch (const std::bad_any_cast&){
              std::cerr << "bad_any_cast on visitCornersArgs"<<std::endl;
          }
      }
  }
  return std::any(res);
}

// TODO: remove this
std::any interpreter::visitArgumentOfInstance(crsParser::ArgumentOfInstanceContext *ctx) {
    return std::any();
}

std::any interpreter::visitInstance(crsParser::InstanceContext *ctx) {
    return visitChildren(ctx);
}

std::any interpreter::visitArgumentOfBeacon(crsParser::ArgumentOfBeaconContext *ctx) {
    float height = 0.0f;
    point position;
    int posI = 0, heightI = 1;

    // POSITION EQUALS expr COMMA HEIGHT EQUALS expr
    if ( ctx->children.at(0)->getText() != "position"){
        posI = 1;
        heightI = 0;
    }

    auto posAny = visit(ctx->expr()[posI]);
    auto heightAny = visit(ctx->expr()[heightI]);
    position = std::any_cast<point>(posAny);
    height = std::any_cast<float>(heightAny);

    // prepare and return
    std::pair<float,point> res = {height,position};
    return std::any(res);
}

std::any interpreter::visitInstanceBeacon(crsParser::InstanceBeaconContext *ctx) {

// process beacon args
  auto argsAny =  visitArgumentOfBeacon(ctx->argumentOfBeacon());
  auto args = std::any_cast<std::pair<float,point>>(argsAny);

  // create and add beacon
  beacon b(args.second,args.first);
  this->sb.addBeacon(b);
   std::cout << "Beacon created " << "first arg : " << args.first << " second arg: " << "Ponto aqui" << std::endl;
  return std::any(true); //no need to return nothing concrete
}

std::any interpreter::visitArgumentOfSpot(crsParser::ArgumentOfSpotContext *ctx) {
    float heading = 0.0f;
    point position;
    int posI = 0, headingI = 1;

    // POSITION EQUALS expr COMMA HEIGHT EQUALS expr
    if ( ctx->children.at(0)->getText() != "position"){
        posI = 1;
        headingI = 0;
    }

    auto posAny = visit(ctx->expr()[posI]);
    auto headingAny = visit(ctx->expr()[headingI]);
    position = std::any_cast<point>(posAny);
    heading = std::any_cast<float>(headingAny);

    // prepare and return
    std::pair<float,point> res = {heading,position};
    return std::any(res);
}

std::any interpreter::visitInstanceSpot(crsParser::InstanceSpotContext *ctx) {

    // process beacon args
    auto argsAny =  visitArgumentOfSpot(ctx->argumentOfSpot());
    auto args = std::any_cast<std::pair<float,point>>(argsAny);

    // create and add spot
    spot b(args.second,args.first);
    this->sb.setSpot(b);
    std::cout << "Spot created " << "first arg : " << args.first << " second arg: " << "Ponto aqui" << std::endl;
    return std::any(true); //no need to return nothing concrete
}

std::any interpreter::visitArgumentOfTarget(crsParser::ArgumentOfTargetContext *ctx) {
    float radius = 0.0f;
    point position;
    int posI = 0, radiusI = 1;

    // POSITION EQUALS expr COMMA HEIGHT EQUALS expr
    if ( ctx->children.at(0)->getText() != "position"){
        posI = 1;
        radiusI = 0;
    }

    auto posAny = visit(ctx->expr()[posI]);
    auto headingAny = visit(ctx->expr()[radiusI]);
    position = std::any_cast<point>(posAny);
    radius = std::any_cast<float>(headingAny);

    // prepare and return
    std::pair<float,point> res = {radius,position};
    return std::any(res);
}

std::any interpreter::visitInstanceTarget(crsParser::InstanceTargetContext *ctx) {

    // process beacon args
    auto argsAny =  visitArgumentOfTarget(ctx->argumentOfTarget());
    auto args = std::any_cast<std::pair<float,point>>(argsAny);

    // create and add target
    target b(args.second,args.first);
    this->sb.addTarget(b);
    std::cout << "Target created " << "first arg : " << args.first << " second arg: " << "Ponto aqui" << std::endl;
    return std::any(true); //no need to return nothing concrete
}

std::any interpreter::visitArgumentOfWall(crsParser::ArgumentOfWallContext *ctx) {
    float height = 0.0f;
    std::vector<point> corners;

    auto cornersAny = visit(ctx->cornerArgs());
    auto heightAny = visit(ctx->expr());

    // cast
    corners = std::any_cast<std::vector<point>>(cornersAny);
    height = std::any_cast<float>(heightAny);

    // prepare and return
    std::pair<float,std::vector<point>> res = {height,corners};
    return std::any(res);
}

std::any interpreter::visitInstanceWall(crsParser::InstanceWallContext *ctx) {
    // process beacon args
    auto argsAny =  visitArgumentOfWall(ctx->argumentOfWall());
    auto args = std::any_cast<std::pair<float,std::vector<point> >>(argsAny);

    // create and add target
    wall w(args.second,args.first);
    this->sb.addWall(w);

    //just print , delete after
    std::cout << "Wall created " << "first arg : " << args.first << " second args: ";
    for(auto arg : args.second){
        std::cout << "Aqui é um ponto, " ;
    }
    std::cout << std::endl;

    return std::any(true); //no need to return nothing concrete
}

std::any interpreter::visitAssignment(crsParser::AssignmentContext *ctx) {

    for (int i = 0; i < ctx->ID().size(); ++i){
        std::string varName = ctx->ID()[i]->getText();
        types type = variableExists(varName);

        auto val = visit(ctx->expr()[i]);

        putValue(type,varName,val);

    }

    return std::any(true); // no need to return nothing in concrete
}

std::any interpreter::visitIntDeclaration(crsParser::IntDeclarationContext *ctx) {
    for ( auto id : ctx->ID() ){

        std::string varName = id->getText();
        putValue(types::INT,varName,std::any(0));

        std::cout << "Int" << varName << " declared" << std::endl;
    }
    return std::any(true);
}

std::any interpreter::visitRealDeclaration(crsParser::RealDeclarationContext *ctx) {
    for ( auto id : ctx->ID() ){

        std::string varName = id->getText();
        putValue(types::REAL,varName,std::any(.0f));

    std::cout << "Real" << varName << " declared" << std::endl;
    }
    return std::any(true);
}

std::any interpreter::visitRealDeclareAssign(crsParser::RealDeclareAssignContext *ctx) {
  for ( int i = 0; i < ctx->ID().size(); ++i ){

      std::string varName = ctx->ID().at(i)->getText();
      auto val = visit( ctx->expr().at(i));

      putValue(types::REAL, varName, val);
        
      std::cout << "Real" << varName << " declared with value " << to_float(val) << std::endl;
  }
  return std::any(true);
}

std::any interpreter::visitIntDeclareAssign(crsParser::IntDeclareAssignContext *ctx) {
    for ( int i = 0; i < ctx->ID().size(); ++i ){

        std::string varName = ctx->ID().at(i)->getText();
        auto val = visit( ctx->expr().at(i));

        putValue(types::INT, varName, val);

        std::cout << "Int" << varName << " declared with value " << to_float(val) << std::endl;
    }
    return std::any(true);
}

float interpreter::to_float(const std::any& value){
    try {
        if (value.type() == typeid(int)) {
            return static_cast<float>(std::any_cast<int>(value));
        } else if (value.type() == typeid(float)) {
            return std::any_cast<float>(value);
        }
    } catch (const std::bad_any_cast&) {
        // invalid cast
    }
    throw std::runtime_error("Expected int or float in expression");
}

types interpreter::variableExists(std::string varName) {
    /*
     * asserts that the variable was declared
     * */

    types type;
    try {
        type = typeMap.at(varName);
    } catch (const std::out_of_range&) {
        throwError("Variable \"" + varName +"\" was not declared.");
    }

    return type;
}

void interpreter::throwError(std::string mssg) {
    std::string l = "Error on line " + std::to_string(lineCount) + ": ";
    throw std::runtime_error(l + mssg);
}

void interpreter::putValue(types t, std::string varName, std::any v) {
    auto& v_map = this->valueMap.at(t);
    v_map[varName] = v;
    typeMap[varName] = t;
    //std::cout << varName << std::endl;
}
