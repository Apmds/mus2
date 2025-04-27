
// Generated from crsLexer.g4 by ANTLR 4.13.2

#pragma once


#include "antlr4-runtime.h"




class  crsLexer : public antlr4::Lexer {
public:
  enum {
    BEACON = 1, SPOT = 2, WALL = 3, TARGET = 4, POSITION = 5, HEIGHT = 6, 
    RADIUS = 7, HEADING = 8, DEGREES = 9, CORNERS = 10, REAL = 11, INT = 12, 
    ID = 13, PLUS = 14, MINUS = 15, INCREMENT = 16, DECREMENT = 17, COLON = 18, 
    EQUALS = 19, LP = 20, RP = 21, COMMA = 22, SEMI_COLON = 23, INT_NUM = 24, 
    REAL_NUM = 25, LINE_COMMENT = 26, NW = 27, WS = 28, ERROR = 29
  };

  explicit crsLexer(antlr4::CharStream *input);

  ~crsLexer() override;


  std::string getGrammarFileName() const override;

  const std::vector<std::string>& getRuleNames() const override;

  const std::vector<std::string>& getChannelNames() const override;

  const std::vector<std::string>& getModeNames() const override;

  const antlr4::dfa::Vocabulary& getVocabulary() const override;

  antlr4::atn::SerializedATNView getSerializedATN() const override;

  const antlr4::atn::ATN& getATN() const override;

  // By default the static state used to implement the lexer is lazily initialized during the first
  // call to the constructor. You can call this function if you wish to initialize the static state
  // ahead of time.
  static void initialize();

private:

  // Individual action functions triggered by action() above.

  // Individual semantic predicate functions triggered by sempred() above.

};

