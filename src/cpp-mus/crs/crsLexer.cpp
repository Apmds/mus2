
// Generated from crsLexer.g4 by ANTLR 4.13.2


#include "crsLexer.h"


using namespace antlr4;



using namespace antlr4;

namespace {

struct CrsLexerStaticData final {
  CrsLexerStaticData(std::vector<std::string> ruleNames,
                          std::vector<std::string> channelNames,
                          std::vector<std::string> modeNames,
                          std::vector<std::string> literalNames,
                          std::vector<std::string> symbolicNames)
      : ruleNames(std::move(ruleNames)), channelNames(std::move(channelNames)),
        modeNames(std::move(modeNames)), literalNames(std::move(literalNames)),
        symbolicNames(std::move(symbolicNames)),
        vocabulary(this->literalNames, this->symbolicNames) {}

  CrsLexerStaticData(const CrsLexerStaticData&) = delete;
  CrsLexerStaticData(CrsLexerStaticData&&) = delete;
  CrsLexerStaticData& operator=(const CrsLexerStaticData&) = delete;
  CrsLexerStaticData& operator=(CrsLexerStaticData&&) = delete;

  std::vector<antlr4::dfa::DFA> decisionToDFA;
  antlr4::atn::PredictionContextCache sharedContextCache;
  const std::vector<std::string> ruleNames;
  const std::vector<std::string> channelNames;
  const std::vector<std::string> modeNames;
  const std::vector<std::string> literalNames;
  const std::vector<std::string> symbolicNames;
  const antlr4::dfa::Vocabulary vocabulary;
  antlr4::atn::SerializedATNView serializedATN;
  std::unique_ptr<antlr4::atn::ATN> atn;
};

::antlr4::internal::OnceFlag crslexerLexerOnceFlag;
#if ANTLR4_USE_THREAD_LOCAL_CACHE
static thread_local
#endif
std::unique_ptr<CrsLexerStaticData> crslexerLexerStaticData = nullptr;

void crslexerLexerInitialize() {
#if ANTLR4_USE_THREAD_LOCAL_CACHE
  if (crslexerLexerStaticData != nullptr) {
    return;
  }
#else
  assert(crslexerLexerStaticData == nullptr);
#endif
  auto staticData = std::make_unique<CrsLexerStaticData>(
    std::vector<std::string>{
      "BEACON", "SPOT", "WALL", "TARGET", "MODEL", "END", "VERTICAL", "HORIZONTAL", 
      "FLIP", "POSITION", "HEIGHT", "RADIUS", "HEADING", "DEGREES", "CORNERS", 
      "REAL", "INT", "POINT", "ID", "PLUS", "MINUS", "INCREMENT", "DECREMENT", 
      "COLON", "EQUALS", "LP", "RP", "COMMA", "SEMI_COLON", "RIGHT_SQB", 
      "LEFT_SQB", "DOT", "INT_NUM", "REAL_NUM", "LINE_COMMENT", "NW", "WS", 
      "ERROR"
    },
    std::vector<std::string>{
      "DEFAULT_TOKEN_CHANNEL", "HIDDEN"
    },
    std::vector<std::string>{
      "DEFAULT_MODE"
    },
    std::vector<std::string>{
      "", "'beacon'", "'spot'", "'wall'", "'target'", "'model'", "'end'", 
      "'vertical'", "'horizontal'", "'flip'", "'position'", "'height'", 
      "'radius'", "'heading'", "'degrees'", "'corners'", "'real'", "'int'", 
      "'point'", "", "'+'", "'-'", "'++'", "'--'", "':'", "'='", "'('", 
      "')'", "','", "';'", "'['", "']'", "'.'"
    },
    std::vector<std::string>{
      "", "BEACON", "SPOT", "WALL", "TARGET", "MODEL", "END", "VERTICAL", 
      "HORIZONTAL", "FLIP", "POSITION", "HEIGHT", "RADIUS", "HEADING", "DEGREES", 
      "CORNERS", "REAL", "INT", "POINT", "ID", "PLUS", "MINUS", "INCREMENT", 
      "DECREMENT", "COLON", "EQUALS", "LP", "RP", "COMMA", "SEMI_COLON", 
      "RIGHT_SQB", "LEFT_SQB", "DOT", "INT_NUM", "REAL_NUM", "LINE_COMMENT", 
      "NW", "WS", "ERROR"
    }
  );
  static const int32_t serializedATNSegment[] = {
  	4,0,38,276,6,-1,2,0,7,0,2,1,7,1,2,2,7,2,2,3,7,3,2,4,7,4,2,5,7,5,2,6,7,
  	6,2,7,7,7,2,8,7,8,2,9,7,9,2,10,7,10,2,11,7,11,2,12,7,12,2,13,7,13,2,14,
  	7,14,2,15,7,15,2,16,7,16,2,17,7,17,2,18,7,18,2,19,7,19,2,20,7,20,2,21,
  	7,21,2,22,7,22,2,23,7,23,2,24,7,24,2,25,7,25,2,26,7,26,2,27,7,27,2,28,
  	7,28,2,29,7,29,2,30,7,30,2,31,7,31,2,32,7,32,2,33,7,33,2,34,7,34,2,35,
  	7,35,2,36,7,36,2,37,7,37,1,0,1,0,1,0,1,0,1,0,1,0,1,0,1,1,1,1,1,1,1,1,
  	1,1,1,2,1,2,1,2,1,2,1,2,1,3,1,3,1,3,1,3,1,3,1,3,1,3,1,4,1,4,1,4,1,4,1,
  	4,1,4,1,5,1,5,1,5,1,5,1,6,1,6,1,6,1,6,1,6,1,6,1,6,1,6,1,6,1,7,1,7,1,7,
  	1,7,1,7,1,7,1,7,1,7,1,7,1,7,1,7,1,8,1,8,1,8,1,8,1,8,1,9,1,9,1,9,1,9,1,
  	9,1,9,1,9,1,9,1,9,1,10,1,10,1,10,1,10,1,10,1,10,1,10,1,11,1,11,1,11,1,
  	11,1,11,1,11,1,11,1,12,1,12,1,12,1,12,1,12,1,12,1,12,1,12,1,13,1,13,1,
  	13,1,13,1,13,1,13,1,13,1,13,1,14,1,14,1,14,1,14,1,14,1,14,1,14,1,14,1,
  	15,1,15,1,15,1,15,1,15,1,16,1,16,1,16,1,16,1,17,1,17,1,17,1,17,1,17,1,
  	17,1,18,1,18,5,18,201,8,18,10,18,12,18,204,9,18,1,19,1,19,1,20,1,20,1,
  	21,1,21,1,21,1,22,1,22,1,22,1,23,1,23,1,24,1,24,1,25,1,25,1,26,1,26,1,
  	27,1,27,1,28,1,28,1,29,1,29,1,30,1,30,1,31,1,31,1,32,4,32,235,8,32,11,
  	32,12,32,236,1,33,4,33,240,8,33,11,33,12,33,241,1,33,1,33,4,33,246,8,
  	33,11,33,12,33,247,3,33,250,8,33,1,34,1,34,5,34,254,8,34,10,34,12,34,
  	257,9,34,1,34,1,34,1,35,3,35,262,8,35,1,35,1,35,1,35,1,35,1,36,4,36,269,
  	8,36,11,36,12,36,270,1,36,1,36,1,37,1,37,0,0,38,1,1,3,2,5,3,7,4,9,5,11,
  	6,13,7,15,8,17,9,19,10,21,11,23,12,25,13,27,14,29,15,31,16,33,17,35,18,
  	37,19,39,20,41,21,43,22,45,23,47,24,49,25,51,26,53,27,55,28,57,29,59,
  	30,61,31,63,32,65,33,67,34,69,35,71,36,73,37,75,38,1,0,5,3,0,65,90,95,
  	95,97,122,4,0,48,57,65,90,95,95,97,122,1,0,48,57,2,0,10,10,13,13,2,0,
  	9,9,32,32,283,0,1,1,0,0,0,0,3,1,0,0,0,0,5,1,0,0,0,0,7,1,0,0,0,0,9,1,0,
  	0,0,0,11,1,0,0,0,0,13,1,0,0,0,0,15,1,0,0,0,0,17,1,0,0,0,0,19,1,0,0,0,
  	0,21,1,0,0,0,0,23,1,0,0,0,0,25,1,0,0,0,0,27,1,0,0,0,0,29,1,0,0,0,0,31,
  	1,0,0,0,0,33,1,0,0,0,0,35,1,0,0,0,0,37,1,0,0,0,0,39,1,0,0,0,0,41,1,0,
  	0,0,0,43,1,0,0,0,0,45,1,0,0,0,0,47,1,0,0,0,0,49,1,0,0,0,0,51,1,0,0,0,
  	0,53,1,0,0,0,0,55,1,0,0,0,0,57,1,0,0,0,0,59,1,0,0,0,0,61,1,0,0,0,0,63,
  	1,0,0,0,0,65,1,0,0,0,0,67,1,0,0,0,0,69,1,0,0,0,0,71,1,0,0,0,0,73,1,0,
  	0,0,0,75,1,0,0,0,1,77,1,0,0,0,3,84,1,0,0,0,5,89,1,0,0,0,7,94,1,0,0,0,
  	9,101,1,0,0,0,11,107,1,0,0,0,13,111,1,0,0,0,15,120,1,0,0,0,17,131,1,0,
  	0,0,19,136,1,0,0,0,21,145,1,0,0,0,23,152,1,0,0,0,25,159,1,0,0,0,27,167,
  	1,0,0,0,29,175,1,0,0,0,31,183,1,0,0,0,33,188,1,0,0,0,35,192,1,0,0,0,37,
  	198,1,0,0,0,39,205,1,0,0,0,41,207,1,0,0,0,43,209,1,0,0,0,45,212,1,0,0,
  	0,47,215,1,0,0,0,49,217,1,0,0,0,51,219,1,0,0,0,53,221,1,0,0,0,55,223,
  	1,0,0,0,57,225,1,0,0,0,59,227,1,0,0,0,61,229,1,0,0,0,63,231,1,0,0,0,65,
  	234,1,0,0,0,67,239,1,0,0,0,69,251,1,0,0,0,71,261,1,0,0,0,73,268,1,0,0,
  	0,75,274,1,0,0,0,77,78,5,98,0,0,78,79,5,101,0,0,79,80,5,97,0,0,80,81,
  	5,99,0,0,81,82,5,111,0,0,82,83,5,110,0,0,83,2,1,0,0,0,84,85,5,115,0,0,
  	85,86,5,112,0,0,86,87,5,111,0,0,87,88,5,116,0,0,88,4,1,0,0,0,89,90,5,
  	119,0,0,90,91,5,97,0,0,91,92,5,108,0,0,92,93,5,108,0,0,93,6,1,0,0,0,94,
  	95,5,116,0,0,95,96,5,97,0,0,96,97,5,114,0,0,97,98,5,103,0,0,98,99,5,101,
  	0,0,99,100,5,116,0,0,100,8,1,0,0,0,101,102,5,109,0,0,102,103,5,111,0,
  	0,103,104,5,100,0,0,104,105,5,101,0,0,105,106,5,108,0,0,106,10,1,0,0,
  	0,107,108,5,101,0,0,108,109,5,110,0,0,109,110,5,100,0,0,110,12,1,0,0,
  	0,111,112,5,118,0,0,112,113,5,101,0,0,113,114,5,114,0,0,114,115,5,116,
  	0,0,115,116,5,105,0,0,116,117,5,99,0,0,117,118,5,97,0,0,118,119,5,108,
  	0,0,119,14,1,0,0,0,120,121,5,104,0,0,121,122,5,111,0,0,122,123,5,114,
  	0,0,123,124,5,105,0,0,124,125,5,122,0,0,125,126,5,111,0,0,126,127,5,110,
  	0,0,127,128,5,116,0,0,128,129,5,97,0,0,129,130,5,108,0,0,130,16,1,0,0,
  	0,131,132,5,102,0,0,132,133,5,108,0,0,133,134,5,105,0,0,134,135,5,112,
  	0,0,135,18,1,0,0,0,136,137,5,112,0,0,137,138,5,111,0,0,138,139,5,115,
  	0,0,139,140,5,105,0,0,140,141,5,116,0,0,141,142,5,105,0,0,142,143,5,111,
  	0,0,143,144,5,110,0,0,144,20,1,0,0,0,145,146,5,104,0,0,146,147,5,101,
  	0,0,147,148,5,105,0,0,148,149,5,103,0,0,149,150,5,104,0,0,150,151,5,116,
  	0,0,151,22,1,0,0,0,152,153,5,114,0,0,153,154,5,97,0,0,154,155,5,100,0,
  	0,155,156,5,105,0,0,156,157,5,117,0,0,157,158,5,115,0,0,158,24,1,0,0,
  	0,159,160,5,104,0,0,160,161,5,101,0,0,161,162,5,97,0,0,162,163,5,100,
  	0,0,163,164,5,105,0,0,164,165,5,110,0,0,165,166,5,103,0,0,166,26,1,0,
  	0,0,167,168,5,100,0,0,168,169,5,101,0,0,169,170,5,103,0,0,170,171,5,114,
  	0,0,171,172,5,101,0,0,172,173,5,101,0,0,173,174,5,115,0,0,174,28,1,0,
  	0,0,175,176,5,99,0,0,176,177,5,111,0,0,177,178,5,114,0,0,178,179,5,110,
  	0,0,179,180,5,101,0,0,180,181,5,114,0,0,181,182,5,115,0,0,182,30,1,0,
  	0,0,183,184,5,114,0,0,184,185,5,101,0,0,185,186,5,97,0,0,186,187,5,108,
  	0,0,187,32,1,0,0,0,188,189,5,105,0,0,189,190,5,110,0,0,190,191,5,116,
  	0,0,191,34,1,0,0,0,192,193,5,112,0,0,193,194,5,111,0,0,194,195,5,105,
  	0,0,195,196,5,110,0,0,196,197,5,116,0,0,197,36,1,0,0,0,198,202,7,0,0,
  	0,199,201,7,1,0,0,200,199,1,0,0,0,201,204,1,0,0,0,202,200,1,0,0,0,202,
  	203,1,0,0,0,203,38,1,0,0,0,204,202,1,0,0,0,205,206,5,43,0,0,206,40,1,
  	0,0,0,207,208,5,45,0,0,208,42,1,0,0,0,209,210,5,43,0,0,210,211,5,43,0,
  	0,211,44,1,0,0,0,212,213,5,45,0,0,213,214,5,45,0,0,214,46,1,0,0,0,215,
  	216,5,58,0,0,216,48,1,0,0,0,217,218,5,61,0,0,218,50,1,0,0,0,219,220,5,
  	40,0,0,220,52,1,0,0,0,221,222,5,41,0,0,222,54,1,0,0,0,223,224,5,44,0,
  	0,224,56,1,0,0,0,225,226,5,59,0,0,226,58,1,0,0,0,227,228,5,91,0,0,228,
  	60,1,0,0,0,229,230,5,93,0,0,230,62,1,0,0,0,231,232,5,46,0,0,232,64,1,
  	0,0,0,233,235,7,2,0,0,234,233,1,0,0,0,235,236,1,0,0,0,236,234,1,0,0,0,
  	236,237,1,0,0,0,237,66,1,0,0,0,238,240,7,2,0,0,239,238,1,0,0,0,240,241,
  	1,0,0,0,241,239,1,0,0,0,241,242,1,0,0,0,242,249,1,0,0,0,243,245,5,46,
  	0,0,244,246,7,2,0,0,245,244,1,0,0,0,246,247,1,0,0,0,247,245,1,0,0,0,247,
  	248,1,0,0,0,248,250,1,0,0,0,249,243,1,0,0,0,249,250,1,0,0,0,250,68,1,
  	0,0,0,251,255,5,35,0,0,252,254,8,3,0,0,253,252,1,0,0,0,254,257,1,0,0,
  	0,255,253,1,0,0,0,255,256,1,0,0,0,256,258,1,0,0,0,257,255,1,0,0,0,258,
  	259,6,34,0,0,259,70,1,0,0,0,260,262,5,13,0,0,261,260,1,0,0,0,261,262,
  	1,0,0,0,262,263,1,0,0,0,263,264,5,10,0,0,264,265,1,0,0,0,265,266,6,35,
  	0,0,266,72,1,0,0,0,267,269,7,4,0,0,268,267,1,0,0,0,269,270,1,0,0,0,270,
  	268,1,0,0,0,270,271,1,0,0,0,271,272,1,0,0,0,272,273,6,36,0,0,273,74,1,
  	0,0,0,274,275,9,0,0,0,275,76,1,0,0,0,9,0,202,236,241,247,249,255,261,
  	270,1,6,0,0
  };
  staticData->serializedATN = antlr4::atn::SerializedATNView(serializedATNSegment, sizeof(serializedATNSegment) / sizeof(serializedATNSegment[0]));

  antlr4::atn::ATNDeserializer deserializer;
  staticData->atn = deserializer.deserialize(staticData->serializedATN);

  const size_t count = staticData->atn->getNumberOfDecisions();
  staticData->decisionToDFA.reserve(count);
  for (size_t i = 0; i < count; i++) { 
    staticData->decisionToDFA.emplace_back(staticData->atn->getDecisionState(i), i);
  }
  crslexerLexerStaticData = std::move(staticData);
}

}

crsLexer::crsLexer(CharStream *input) : Lexer(input) {
  crsLexer::initialize();
  _interpreter = new atn::LexerATNSimulator(this, *crslexerLexerStaticData->atn, crslexerLexerStaticData->decisionToDFA, crslexerLexerStaticData->sharedContextCache);
}

crsLexer::~crsLexer() {
  delete _interpreter;
}

std::string crsLexer::getGrammarFileName() const {
  return "crsLexer.g4";
}

const std::vector<std::string>& crsLexer::getRuleNames() const {
  return crslexerLexerStaticData->ruleNames;
}

const std::vector<std::string>& crsLexer::getChannelNames() const {
  return crslexerLexerStaticData->channelNames;
}

const std::vector<std::string>& crsLexer::getModeNames() const {
  return crslexerLexerStaticData->modeNames;
}

const dfa::Vocabulary& crsLexer::getVocabulary() const {
  return crslexerLexerStaticData->vocabulary;
}

antlr4::atn::SerializedATNView crsLexer::getSerializedATN() const {
  return crslexerLexerStaticData->serializedATN;
}

const atn::ATN& crsLexer::getATN() const {
  return *crslexerLexerStaticData->atn;
}




void crsLexer::initialize() {
#if ANTLR4_USE_THREAD_LOCAL_CACHE
  crslexerLexerInitialize();
#else
  ::antlr4::internal::call_once(crslexerLexerOnceFlag, crslexerLexerInitialize);
#endif
}
