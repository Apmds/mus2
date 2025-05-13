#include <iostream>
#include <antlr4-runtime.h>
#include "crsLexer.h"
#include "crsParser.h"
#include "interpreter.h"

using namespace std;
using namespace antlr4;
using namespace antlr4::tree;

int main(int argc, const char* argv[]) {
    if (argc < 2) {
        std::cerr << "Usage: " << argv[0] << " <input-file>" << std::endl;
        return 1;
    }

    // Open the input file
    std::ifstream file(argv[1]);
    if (!file.is_open()) {
        std::cerr << "Error: Could not open file " << argv[1] << std::endl;
        return 1;
    }

    // Create an ANTLRInputStream that reads from the file
   ANTLRInputStream* input = new antlr4::ANTLRInputStream(file);
   // create a lexer that feeds off of input ANTLRInputStream:
   crsLexer* lexer = new crsLexer(input);
   // create a buffer of tokens pulled from the lexer:
   CommonTokenStream* tokens = new CommonTokenStream(lexer);
   // create a parser that feeds off the tokens buffer:
   crsParser* parser = new crsParser(tokens);
   // replace error listener:
   //parser->removeErrorListeners(); // remove ConsoleErrorListener
   //parser->addErrorListener(new ErrorHandlingListener());
   // begin parsing at program rule:
   ParseTree* tree = parser->program();
   if (parser->getNumberOfSyntaxErrors() == 0) {
      // print LISP-style tree:
      // cout << tree->toStringTree(parser) << endl;
      auto* pInterpreter = new interpreter();
      std::any res = pInterpreter->visit(tree);
       if ( !res.has_value() ) {
           std::cerr << "Failed to interpret" << std::endl;
       }

       auto s= std::any_cast<scene>(res);
       std::cout << s.toString();

   }
}
