#include "interpreter.h"
#include "head/point.h"
#include "head/types.h"
#include <algorithm>
#include <any>
#include <cstdlib>
#include <iostream>
#include <iterator>
#include <mutex>
#include <ostream>
#include <string>
#include <typeinfo>
#include <unordered_map>
#include <utility>

std::any interpreter::visitProgram(crsParser::ProgramContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitLine(crsParser::LineContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitCommand(crsParser::CommandContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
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

    // Obtém o tipo da variável
    types type;
    try {
        type = typeMap.at(varName);
    } catch (const std::out_of_range&) {
        throw std::runtime_error("Variable '" + varName + "' not declared");
    }

    // Obtém o valor da variável
    try {
        const auto& mapNameToValue = valueMap.at(type);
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

    return std::any(nmr);
}

std::any interpreter::visitParenExpr(crsParser::ParenExprContext *ctx) {
    std::any expr1 = visit(ctx->expr(0));
    std::any expr2 = visit(ctx->expr(1));

    // cast expr
    float nmr1 = to_float(expr1);
    float nmr2 = to_float(expr2);

    std::pair<float,float> cords = {nmr1,nmr2};
    point ponto(cords);
    return std::any(ponto);
}

std::any interpreter::visitRealExpr(crsParser::RealExprContext *ctx) {

  float nmr = std::stof(ctx->REAL_NUM()->getText());

    if (ctx->sig && ctx->sig->getText() == "-") {
        nmr = -nmr;
    }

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

    // perform operation
    if (expr1.type() == typeid(int)) {
        return perform_operation<int>(expr1, expr2, op);
    } else if (expr1.type() == typeid(float)) {
        return perform_operation<float>(expr1, expr2, op);
    } else if (expr1.type() == typeid(point)) {
        return perform_operation<point>(expr1, expr2, op);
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
    return std::any(ponto);
}

std::any interpreter::visitCornerArgs(crsParser::CornerArgsContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitArgumentOfInstance(crsParser::ArgumentOfInstanceContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitInstance(crsParser::InstanceContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitArgumentOfBeacon(crsParser::ArgumentOfBeaconContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitInstanceBeacon(crsParser::InstanceBeaconContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitArgumentOfSpot(crsParser::ArgumentOfSpotContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitInstanceSpot(crsParser::InstanceSpotContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitArgumentOfTarget(crsParser::ArgumentOfTargetContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitInstanceTarget(crsParser::InstanceTargetContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitArgumentOfWall(crsParser::ArgumentOfWallContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitInstanceWall(crsParser::InstanceWallContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitAssignment(crsParser::AssignmentContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitIntDeclaration(crsParser::IntDeclarationContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitRealDeclaration(crsParser::RealDeclarationContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitRealDeclareAssign(crsParser::RealDeclareAssignContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
}

std::any interpreter::visitIntDeclareAssign(crsParser::IntDeclareAssignContext *ctx) {
  std::any res;
  std::any r;
  // if (res.has_value()) {
  // r = std::any_cast<std::any>(res);
  // }
  return visitChildren(ctx);
  // return res;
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
