#include "SceneLoader.h"
#include <antlr4-runtime.h>
#include <fstream>
#include <stdexcept>
#include <string>

#include "../crs/head/scene.h"
#include "../crs/interpreter.h"
#include "../crs/crsLexer.h"
#include "../crs/crsParser.h"

using namespace antlr4;
using namespace antlr4::tree;

scene SceneLoader::load(std::string filename){
    
    // open file
    std::ifstream file(filename);
    if ( !file.is_open() ) {
        throw std::runtime_error("Could not open file: " + filename);
    }
    
    // prepare lexer and parser
    antlr4::ANTLRInputStream* input = new antlr4::ANTLRInputStream(file);
    crsLexer* lexer = new crsLexer(input);
    CommonTokenStream* tokens = new CommonTokenStream(lexer);
    crsParser* parser = new crsParser(tokens);
    
    ParseTree* tree = parser->program();

    if (parser->getNumberOfSyntaxErrors() != 0) {
        // syntax error
        throw std::runtime_error("Syntax error in file: " + filename);
    }
    
    auto* pInterpreter = new interpreter();

    std::any res = pInterpreter->visit(tree);
    if ( !res.has_value() ) {
        throw std::runtime_error("Error: No value returned from interpreter");
    }

    return std::any_cast<scene>(res);   
    
}