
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
      "BEACON", "SPOT", "WALL", "TARGET", "POSITION", "HEIGHT", "RADIUS", 
      "HEADING", "DEGREES", "CORNERS", "REAL", "INT", "ID", "PLUS", "MINUS", 
      "INCREMENT", "DECREMENT", "COLON", "EQUALS", "LP", "RP", "COMMA", 
      "SEMI_COLON", "INT_NUM", "REAL_NUM", "LINE_COMMENT", "NW", "WS", "ERROR"
    },
    std::vector<std::string>{
      "DEFAULT_TOKEN_CHANNEL", "HIDDEN"
    },
    std::vector<std::string>{
      "DEFAULT_MODE"
    },
    std::vector<std::string>{
      "", "'beacon'", "'spot'", "'wall'", "'target'", "'position'", "'height'", 
      "'radius'", "'heading'", "'degrees'", "'corners'", "'real'", "'int'", 
      "", "'+'", "'-'", "'++'", "'--'", "':'", "'='", "'('", "')'", "','", 
      "';'"
    },
    std::vector<std::string>{
      "", "BEACON", "SPOT", "WALL", "TARGET", "POSITION", "HEIGHT", "RADIUS", 
      "HEADING", "DEGREES", "CORNERS", "REAL", "INT", "ID", "PLUS", "MINUS", 
      "INCREMENT", "DECREMENT", "COLON", "EQUALS", "LP", "RP", "COMMA", 
      "SEMI_COLON", "INT_NUM", "REAL_NUM", "LINE_COMMENT", "NW", "WS", "ERROR"
    }
  );
  static const int32_t serializedATNSegment[] = {
  	4,0,29,211,6,-1,2,0,7,0,2,1,7,1,2,2,7,2,2,3,7,3,2,4,7,4,2,5,7,5,2,6,7,
  	6,2,7,7,7,2,8,7,8,2,9,7,9,2,10,7,10,2,11,7,11,2,12,7,12,2,13,7,13,2,14,
  	7,14,2,15,7,15,2,16,7,16,2,17,7,17,2,18,7,18,2,19,7,19,2,20,7,20,2,21,
  	7,21,2,22,7,22,2,23,7,23,2,24,7,24,2,25,7,25,2,26,7,26,2,27,7,27,2,28,
  	7,28,1,0,1,0,1,0,1,0,1,0,1,0,1,0,1,1,1,1,1,1,1,1,1,1,1,2,1,2,1,2,1,2,
  	1,2,1,3,1,3,1,3,1,3,1,3,1,3,1,3,1,4,1,4,1,4,1,4,1,4,1,4,1,4,1,4,1,4,1,
  	5,1,5,1,5,1,5,1,5,1,5,1,5,1,6,1,6,1,6,1,6,1,6,1,6,1,6,1,7,1,7,1,7,1,7,
  	1,7,1,7,1,7,1,7,1,8,1,8,1,8,1,8,1,8,1,8,1,8,1,8,1,9,1,9,1,9,1,9,1,9,1,
  	9,1,9,1,9,1,10,1,10,1,10,1,10,1,10,1,11,1,11,1,11,1,11,1,12,1,12,5,12,
  	142,8,12,10,12,12,12,145,9,12,1,13,1,13,1,14,1,14,1,15,1,15,1,15,1,16,
  	1,16,1,16,1,17,1,17,1,18,1,18,1,19,1,19,1,20,1,20,1,21,1,21,1,22,1,22,
  	1,23,4,23,170,8,23,11,23,12,23,171,1,24,4,24,175,8,24,11,24,12,24,176,
  	1,24,1,24,4,24,181,8,24,11,24,12,24,182,3,24,185,8,24,1,25,1,25,5,25,
  	189,8,25,10,25,12,25,192,9,25,1,25,1,25,1,26,3,26,197,8,26,1,26,1,26,
  	1,26,1,26,1,27,4,27,204,8,27,11,27,12,27,205,1,27,1,27,1,28,1,28,0,0,
  	29,1,1,3,2,5,3,7,4,9,5,11,6,13,7,15,8,17,9,19,10,21,11,23,12,25,13,27,
  	14,29,15,31,16,33,17,35,18,37,19,39,20,41,21,43,22,45,23,47,24,49,25,
  	51,26,53,27,55,28,57,29,1,0,5,3,0,65,90,95,95,97,122,4,0,48,57,65,90,
  	95,95,97,122,1,0,48,57,2,0,10,10,13,13,2,0,9,9,32,32,218,0,1,1,0,0,0,
  	0,3,1,0,0,0,0,5,1,0,0,0,0,7,1,0,0,0,0,9,1,0,0,0,0,11,1,0,0,0,0,13,1,0,
  	0,0,0,15,1,0,0,0,0,17,1,0,0,0,0,19,1,0,0,0,0,21,1,0,0,0,0,23,1,0,0,0,
  	0,25,1,0,0,0,0,27,1,0,0,0,0,29,1,0,0,0,0,31,1,0,0,0,0,33,1,0,0,0,0,35,
  	1,0,0,0,0,37,1,0,0,0,0,39,1,0,0,0,0,41,1,0,0,0,0,43,1,0,0,0,0,45,1,0,
  	0,0,0,47,1,0,0,0,0,49,1,0,0,0,0,51,1,0,0,0,0,53,1,0,0,0,0,55,1,0,0,0,
  	0,57,1,0,0,0,1,59,1,0,0,0,3,66,1,0,0,0,5,71,1,0,0,0,7,76,1,0,0,0,9,83,
  	1,0,0,0,11,92,1,0,0,0,13,99,1,0,0,0,15,106,1,0,0,0,17,114,1,0,0,0,19,
  	122,1,0,0,0,21,130,1,0,0,0,23,135,1,0,0,0,25,139,1,0,0,0,27,146,1,0,0,
  	0,29,148,1,0,0,0,31,150,1,0,0,0,33,153,1,0,0,0,35,156,1,0,0,0,37,158,
  	1,0,0,0,39,160,1,0,0,0,41,162,1,0,0,0,43,164,1,0,0,0,45,166,1,0,0,0,47,
  	169,1,0,0,0,49,174,1,0,0,0,51,186,1,0,0,0,53,196,1,0,0,0,55,203,1,0,0,
  	0,57,209,1,0,0,0,59,60,5,98,0,0,60,61,5,101,0,0,61,62,5,97,0,0,62,63,
  	5,99,0,0,63,64,5,111,0,0,64,65,5,110,0,0,65,2,1,0,0,0,66,67,5,115,0,0,
  	67,68,5,112,0,0,68,69,5,111,0,0,69,70,5,116,0,0,70,4,1,0,0,0,71,72,5,
  	119,0,0,72,73,5,97,0,0,73,74,5,108,0,0,74,75,5,108,0,0,75,6,1,0,0,0,76,
  	77,5,116,0,0,77,78,5,97,0,0,78,79,5,114,0,0,79,80,5,103,0,0,80,81,5,101,
  	0,0,81,82,5,116,0,0,82,8,1,0,0,0,83,84,5,112,0,0,84,85,5,111,0,0,85,86,
  	5,115,0,0,86,87,5,105,0,0,87,88,5,116,0,0,88,89,5,105,0,0,89,90,5,111,
  	0,0,90,91,5,110,0,0,91,10,1,0,0,0,92,93,5,104,0,0,93,94,5,101,0,0,94,
  	95,5,105,0,0,95,96,5,103,0,0,96,97,5,104,0,0,97,98,5,116,0,0,98,12,1,
  	0,0,0,99,100,5,114,0,0,100,101,5,97,0,0,101,102,5,100,0,0,102,103,5,105,
  	0,0,103,104,5,117,0,0,104,105,5,115,0,0,105,14,1,0,0,0,106,107,5,104,
  	0,0,107,108,5,101,0,0,108,109,5,97,0,0,109,110,5,100,0,0,110,111,5,105,
  	0,0,111,112,5,110,0,0,112,113,5,103,0,0,113,16,1,0,0,0,114,115,5,100,
  	0,0,115,116,5,101,0,0,116,117,5,103,0,0,117,118,5,114,0,0,118,119,5,101,
  	0,0,119,120,5,101,0,0,120,121,5,115,0,0,121,18,1,0,0,0,122,123,5,99,0,
  	0,123,124,5,111,0,0,124,125,5,114,0,0,125,126,5,110,0,0,126,127,5,101,
  	0,0,127,128,5,114,0,0,128,129,5,115,0,0,129,20,1,0,0,0,130,131,5,114,
  	0,0,131,132,5,101,0,0,132,133,5,97,0,0,133,134,5,108,0,0,134,22,1,0,0,
  	0,135,136,5,105,0,0,136,137,5,110,0,0,137,138,5,116,0,0,138,24,1,0,0,
  	0,139,143,7,0,0,0,140,142,7,1,0,0,141,140,1,0,0,0,142,145,1,0,0,0,143,
  	141,1,0,0,0,143,144,1,0,0,0,144,26,1,0,0,0,145,143,1,0,0,0,146,147,5,
  	43,0,0,147,28,1,0,0,0,148,149,5,45,0,0,149,30,1,0,0,0,150,151,5,43,0,
  	0,151,152,5,43,0,0,152,32,1,0,0,0,153,154,5,45,0,0,154,155,5,45,0,0,155,
  	34,1,0,0,0,156,157,5,58,0,0,157,36,1,0,0,0,158,159,5,61,0,0,159,38,1,
  	0,0,0,160,161,5,40,0,0,161,40,1,0,0,0,162,163,5,41,0,0,163,42,1,0,0,0,
  	164,165,5,44,0,0,165,44,1,0,0,0,166,167,5,59,0,0,167,46,1,0,0,0,168,170,
  	7,2,0,0,169,168,1,0,0,0,170,171,1,0,0,0,171,169,1,0,0,0,171,172,1,0,0,
  	0,172,48,1,0,0,0,173,175,7,2,0,0,174,173,1,0,0,0,175,176,1,0,0,0,176,
  	174,1,0,0,0,176,177,1,0,0,0,177,184,1,0,0,0,178,180,5,46,0,0,179,181,
  	7,2,0,0,180,179,1,0,0,0,181,182,1,0,0,0,182,180,1,0,0,0,182,183,1,0,0,
  	0,183,185,1,0,0,0,184,178,1,0,0,0,184,185,1,0,0,0,185,50,1,0,0,0,186,
  	190,5,35,0,0,187,189,8,3,0,0,188,187,1,0,0,0,189,192,1,0,0,0,190,188,
  	1,0,0,0,190,191,1,0,0,0,191,193,1,0,0,0,192,190,1,0,0,0,193,194,6,25,
  	0,0,194,52,1,0,0,0,195,197,5,13,0,0,196,195,1,0,0,0,196,197,1,0,0,0,197,
  	198,1,0,0,0,198,199,5,10,0,0,199,200,1,0,0,0,200,201,6,26,0,0,201,54,
  	1,0,0,0,202,204,7,4,0,0,203,202,1,0,0,0,204,205,1,0,0,0,205,203,1,0,0,
  	0,205,206,1,0,0,0,206,207,1,0,0,0,207,208,6,27,0,0,208,56,1,0,0,0,209,
  	210,9,0,0,0,210,58,1,0,0,0,9,0,143,171,176,182,184,190,196,205,1,6,0,
  	0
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
