
// Generated from crsLexer.g4 by ANTLR 4.13.2

#pragma once


#include "antlr4-runtime.h"




class  crsLexer : public antlr4::Lexer {
public:
  enum {
    BEACON = 1, SPOT = 2, WALL = 3, TARGET = 4, MODEL = 5, END = 6, VERTICAL = 7, 
    HORIZONTAL = 8, FLIP = 9, POSITION = 10, HEIGHT = 11, RADIUS = 12, HEADING = 13, 
    DEGREES = 14, CORNERS = 15, REAL = 16, INT = 17, POINT = 18, ID = 19, 
    PLUS = 20, MINUS = 21, INCREMENT = 22, DECREMENT = 23, COLON = 24, EQUALS = 25, 
    LP = 26, RP = 27, COMMA = 28, SEMI_COLON = 29, RIGHT_SQB = 30, LEFT_SQB = 31, 
    DOT = 32, INT_NUM = 33, REAL_NUM = 34, LINE_COMMENT = 35, NW = 36, WS = 37, 
    ERROR = 38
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

