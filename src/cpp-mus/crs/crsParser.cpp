
// Generated from crsParser.g4 by ANTLR 4.13.2


#include "crsParserListener.h"
#include "crsParserVisitor.h"

#include "crsParser.h"


using namespace antlrcpp;

using namespace antlr4;

namespace {

struct CrsParserStaticData final {
  CrsParserStaticData(std::vector<std::string> ruleNames,
                        std::vector<std::string> literalNames,
                        std::vector<std::string> symbolicNames)
      : ruleNames(std::move(ruleNames)), literalNames(std::move(literalNames)),
        symbolicNames(std::move(symbolicNames)),
        vocabulary(this->literalNames, this->symbolicNames) {}

  CrsParserStaticData(const CrsParserStaticData&) = delete;
  CrsParserStaticData(CrsParserStaticData&&) = delete;
  CrsParserStaticData& operator=(const CrsParserStaticData&) = delete;
  CrsParserStaticData& operator=(CrsParserStaticData&&) = delete;

  std::vector<antlr4::dfa::DFA> decisionToDFA;
  antlr4::atn::PredictionContextCache sharedContextCache;
  const std::vector<std::string> ruleNames;
  const std::vector<std::string> literalNames;
  const std::vector<std::string> symbolicNames;
  const antlr4::dfa::Vocabulary vocabulary;
  antlr4::atn::SerializedATNView serializedATN;
  std::unique_ptr<antlr4::atn::ATN> atn;
};

::antlr4::internal::OnceFlag crsparserParserOnceFlag;
#if ANTLR4_USE_THREAD_LOCAL_CACHE
static thread_local
#endif
std::unique_ptr<CrsParserStaticData> crsparserParserStaticData = nullptr;

void crsparserParserInitialize() {
#if ANTLR4_USE_THREAD_LOCAL_CACHE
  if (crsparserParserStaticData != nullptr) {
    return;
  }
#else
  assert(crsparserParserStaticData == nullptr);
#endif
  auto staticData = std::make_unique<CrsParserStaticData>(
    std::vector<std::string>{
      "program", "line", "command", "point", "expr", "pointExpr", "cornerArgs", 
      "instance", "argumentOfBeacon", "instanceBeacon", "argumentOfSpot", 
      "instanceSpot", "argumentOfTarget", "instanceTarget", "argumentOfWall", 
      "instanceWall", "assignment", "declaration", "declare_assign", "model_declare", 
      "model_body", "model_modifier", "val", "model_assign_values"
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
  	4,1,38,339,2,0,7,0,2,1,7,1,2,2,7,2,2,3,7,3,2,4,7,4,2,5,7,5,2,6,7,6,2,
  	7,7,7,2,8,7,8,2,9,7,9,2,10,7,10,2,11,7,11,2,12,7,12,2,13,7,13,2,14,7,
  	14,2,15,7,15,2,16,7,16,2,17,7,17,2,18,7,18,2,19,7,19,2,20,7,20,2,21,7,
  	21,2,22,7,22,2,23,7,23,1,0,5,0,50,8,0,10,0,12,0,53,9,0,1,0,1,0,1,1,1,
  	1,4,1,59,8,1,11,1,12,1,60,1,1,1,1,1,1,3,1,66,8,1,1,2,1,2,1,2,1,2,1,2,
  	3,2,73,8,2,1,3,3,3,76,8,3,1,3,1,3,1,3,1,3,1,3,1,3,1,4,1,4,1,4,1,4,3,4,
  	88,8,4,1,4,1,4,3,4,92,8,4,1,4,1,4,1,4,1,4,1,4,3,4,99,8,4,1,4,1,4,1,4,
  	5,4,104,8,4,10,4,12,4,107,9,4,1,5,1,5,3,5,111,8,5,1,6,1,6,1,6,5,6,116,
  	8,6,10,6,12,6,119,9,6,1,7,1,7,1,7,1,7,3,7,125,8,7,1,8,1,8,1,8,1,8,1,8,
  	1,8,1,8,1,8,1,8,1,8,1,8,1,8,1,8,1,8,1,8,1,8,3,8,143,8,8,1,9,1,9,1,9,1,
  	9,1,10,1,10,1,10,1,10,1,10,1,10,1,10,1,10,1,10,1,10,1,10,1,10,1,10,1,
  	10,1,10,1,10,1,10,1,10,3,10,167,8,10,1,11,1,11,1,11,1,11,1,12,1,12,1,
  	12,1,12,1,12,1,12,1,12,1,12,1,12,1,12,1,12,1,12,1,12,1,12,1,12,1,12,1,
  	12,3,12,190,8,12,1,13,1,13,1,13,1,13,1,14,1,14,1,14,1,14,1,14,1,14,1,
  	14,1,14,1,14,1,14,1,14,1,14,1,14,1,14,1,14,1,14,3,14,212,8,14,1,15,1,
  	15,1,15,1,15,1,16,1,16,1,16,1,16,1,16,1,16,1,16,5,16,225,8,16,10,16,12,
  	16,228,9,16,1,17,1,17,1,17,1,17,5,17,234,8,17,10,17,12,17,237,9,17,1,
  	17,1,17,1,17,1,17,5,17,243,8,17,10,17,12,17,246,9,17,3,17,248,8,17,1,
  	18,1,18,1,18,1,18,1,18,1,18,1,18,1,18,1,18,5,18,259,8,18,10,18,12,18,
  	262,9,18,1,18,1,18,1,18,1,18,1,18,1,18,1,18,1,18,1,18,5,18,273,8,18,10,
  	18,12,18,276,9,18,3,18,278,8,18,1,19,1,19,1,19,1,19,1,19,1,19,1,19,1,
  	19,1,19,1,19,5,19,290,8,19,10,19,12,19,293,9,19,1,19,1,19,1,19,1,19,1,
  	19,1,20,1,20,1,20,5,20,303,8,20,10,20,12,20,306,9,20,1,21,1,21,1,21,1,
  	21,1,21,5,21,313,8,21,10,21,12,21,316,9,21,1,22,1,22,3,22,320,8,22,1,
  	23,1,23,1,23,1,23,1,23,1,23,1,23,1,23,5,23,330,8,23,10,23,12,23,333,9,
  	23,1,23,1,23,3,23,337,8,23,1,23,0,1,8,24,0,2,4,6,8,10,12,14,16,18,20,
  	22,24,26,28,30,32,34,36,38,40,42,44,46,0,4,1,0,22,23,1,0,20,21,1,0,16,
  	18,1,0,7,8,352,0,51,1,0,0,0,2,65,1,0,0,0,4,72,1,0,0,0,6,75,1,0,0,0,8,
  	98,1,0,0,0,10,110,1,0,0,0,12,112,1,0,0,0,14,124,1,0,0,0,16,142,1,0,0,
  	0,18,144,1,0,0,0,20,166,1,0,0,0,22,168,1,0,0,0,24,189,1,0,0,0,26,191,
  	1,0,0,0,28,211,1,0,0,0,30,213,1,0,0,0,32,217,1,0,0,0,34,247,1,0,0,0,36,
  	277,1,0,0,0,38,279,1,0,0,0,40,304,1,0,0,0,42,307,1,0,0,0,44,319,1,0,0,
  	0,46,321,1,0,0,0,48,50,3,2,1,0,49,48,1,0,0,0,50,53,1,0,0,0,51,49,1,0,
  	0,0,51,52,1,0,0,0,52,54,1,0,0,0,53,51,1,0,0,0,54,55,5,0,0,1,55,1,1,0,
  	0,0,56,59,3,4,2,0,57,59,3,38,19,0,58,56,1,0,0,0,58,57,1,0,0,0,59,60,1,
  	0,0,0,60,58,1,0,0,0,60,61,1,0,0,0,61,62,1,0,0,0,62,63,5,29,0,0,63,66,
  	1,0,0,0,64,66,5,36,0,0,65,58,1,0,0,0,65,64,1,0,0,0,66,3,1,0,0,0,67,73,
  	3,14,7,0,68,73,3,32,16,0,69,73,3,34,17,0,70,73,3,36,18,0,71,73,3,46,23,
  	0,72,67,1,0,0,0,72,68,1,0,0,0,72,69,1,0,0,0,72,70,1,0,0,0,72,71,1,0,0,
  	0,73,5,1,0,0,0,74,76,7,0,0,0,75,74,1,0,0,0,75,76,1,0,0,0,76,77,1,0,0,
  	0,77,78,5,26,0,0,78,79,3,8,4,0,79,80,5,28,0,0,80,81,3,8,4,0,81,82,5,27,
  	0,0,82,7,1,0,0,0,83,84,6,4,-1,0,84,85,7,0,0,0,85,99,3,8,4,6,86,88,7,1,
  	0,0,87,86,1,0,0,0,87,88,1,0,0,0,88,89,1,0,0,0,89,99,5,33,0,0,90,92,7,
  	1,0,0,91,90,1,0,0,0,91,92,1,0,0,0,92,93,1,0,0,0,93,99,5,34,0,0,94,99,
  	5,19,0,0,95,96,5,19,0,0,96,97,5,32,0,0,97,99,5,19,0,0,98,83,1,0,0,0,98,
  	87,1,0,0,0,98,91,1,0,0,0,98,94,1,0,0,0,98,95,1,0,0,0,99,105,1,0,0,0,100,
  	101,10,5,0,0,101,102,7,1,0,0,102,104,3,8,4,6,103,100,1,0,0,0,104,107,
  	1,0,0,0,105,103,1,0,0,0,105,106,1,0,0,0,106,9,1,0,0,0,107,105,1,0,0,0,
  	108,111,3,6,3,0,109,111,5,19,0,0,110,108,1,0,0,0,110,109,1,0,0,0,111,
  	11,1,0,0,0,112,117,3,10,5,0,113,114,5,21,0,0,114,116,3,10,5,0,115,113,
  	1,0,0,0,116,119,1,0,0,0,117,115,1,0,0,0,117,118,1,0,0,0,118,13,1,0,0,
  	0,119,117,1,0,0,0,120,125,3,18,9,0,121,125,3,30,15,0,122,125,3,22,11,
  	0,123,125,3,26,13,0,124,120,1,0,0,0,124,121,1,0,0,0,124,122,1,0,0,0,124,
  	123,1,0,0,0,125,15,1,0,0,0,126,127,5,10,0,0,127,128,5,25,0,0,128,129,
  	3,10,5,0,129,130,5,28,0,0,130,131,5,11,0,0,131,132,5,25,0,0,132,133,3,
  	8,4,0,133,143,1,0,0,0,134,135,5,11,0,0,135,136,5,25,0,0,136,137,3,8,4,
  	0,137,138,5,28,0,0,138,139,5,10,0,0,139,140,5,25,0,0,140,141,3,10,5,0,
  	141,143,1,0,0,0,142,126,1,0,0,0,142,134,1,0,0,0,143,17,1,0,0,0,144,145,
  	5,1,0,0,145,146,5,24,0,0,146,147,3,16,8,0,147,19,1,0,0,0,148,149,5,10,
  	0,0,149,150,5,25,0,0,150,151,3,10,5,0,151,152,5,28,0,0,152,153,5,13,0,
  	0,153,154,5,25,0,0,154,155,3,8,4,0,155,156,5,14,0,0,156,167,1,0,0,0,157,
  	158,5,13,0,0,158,159,5,25,0,0,159,160,3,8,4,0,160,161,5,14,0,0,161,162,
  	5,28,0,0,162,163,5,10,0,0,163,164,5,25,0,0,164,165,3,10,5,0,165,167,1,
  	0,0,0,166,148,1,0,0,0,166,157,1,0,0,0,167,21,1,0,0,0,168,169,5,2,0,0,
  	169,170,5,24,0,0,170,171,3,20,10,0,171,23,1,0,0,0,172,173,5,10,0,0,173,
  	174,5,25,0,0,174,175,3,10,5,0,175,176,5,28,0,0,176,177,5,12,0,0,177,178,
  	5,25,0,0,178,179,3,8,4,0,179,190,1,0,0,0,180,181,5,12,0,0,181,182,5,25,
  	0,0,182,183,3,8,4,0,183,184,5,14,0,0,184,185,5,28,0,0,185,186,5,10,0,
  	0,186,187,5,25,0,0,187,188,3,10,5,0,188,190,1,0,0,0,189,172,1,0,0,0,189,
  	180,1,0,0,0,190,25,1,0,0,0,191,192,5,4,0,0,192,193,5,24,0,0,193,194,3,
  	24,12,0,194,27,1,0,0,0,195,196,5,11,0,0,196,197,5,25,0,0,197,198,3,8,
  	4,0,198,199,5,28,0,0,199,200,5,15,0,0,200,201,5,25,0,0,201,202,3,12,6,
  	0,202,212,1,0,0,0,203,204,5,15,0,0,204,205,5,25,0,0,205,206,3,12,6,0,
  	206,207,5,28,0,0,207,208,5,11,0,0,208,209,5,25,0,0,209,210,3,8,4,0,210,
  	212,1,0,0,0,211,195,1,0,0,0,211,203,1,0,0,0,212,29,1,0,0,0,213,214,5,
  	3,0,0,214,215,5,24,0,0,215,216,3,28,14,0,216,31,1,0,0,0,217,218,5,19,
  	0,0,218,219,5,25,0,0,219,226,3,8,4,0,220,221,5,28,0,0,221,222,5,19,0,
  	0,222,223,5,25,0,0,223,225,3,8,4,0,224,220,1,0,0,0,225,228,1,0,0,0,226,
  	224,1,0,0,0,226,227,1,0,0,0,227,33,1,0,0,0,228,226,1,0,0,0,229,230,5,
  	17,0,0,230,235,5,19,0,0,231,232,5,28,0,0,232,234,5,19,0,0,233,231,1,0,
  	0,0,234,237,1,0,0,0,235,233,1,0,0,0,235,236,1,0,0,0,236,248,1,0,0,0,237,
  	235,1,0,0,0,238,239,5,16,0,0,239,244,5,19,0,0,240,241,5,28,0,0,241,243,
  	5,19,0,0,242,240,1,0,0,0,243,246,1,0,0,0,244,242,1,0,0,0,244,245,1,0,
  	0,0,245,248,1,0,0,0,246,244,1,0,0,0,247,229,1,0,0,0,247,238,1,0,0,0,248,
  	35,1,0,0,0,249,250,5,16,0,0,250,251,5,24,0,0,251,252,5,19,0,0,252,253,
  	5,25,0,0,253,260,3,8,4,0,254,255,5,28,0,0,255,256,5,19,0,0,256,257,5,
  	25,0,0,257,259,3,8,4,0,258,254,1,0,0,0,259,262,1,0,0,0,260,258,1,0,0,
  	0,260,261,1,0,0,0,261,278,1,0,0,0,262,260,1,0,0,0,263,264,5,17,0,0,264,
  	265,5,24,0,0,265,266,5,19,0,0,266,267,5,25,0,0,267,274,3,8,4,0,268,269,
  	5,28,0,0,269,270,5,19,0,0,270,271,5,25,0,0,271,273,3,8,4,0,272,268,1,
  	0,0,0,273,276,1,0,0,0,274,272,1,0,0,0,274,275,1,0,0,0,275,278,1,0,0,0,
  	276,274,1,0,0,0,277,249,1,0,0,0,277,263,1,0,0,0,278,37,1,0,0,0,279,280,
  	5,5,0,0,280,281,5,19,0,0,281,282,5,30,0,0,282,283,7,2,0,0,283,284,5,24,
  	0,0,284,291,5,19,0,0,285,286,5,28,0,0,286,287,7,2,0,0,287,288,5,24,0,
  	0,288,290,5,19,0,0,289,285,1,0,0,0,290,293,1,0,0,0,291,289,1,0,0,0,291,
  	292,1,0,0,0,292,294,1,0,0,0,293,291,1,0,0,0,294,295,5,31,0,0,295,296,
  	5,24,0,0,296,297,3,40,20,0,297,298,5,6,0,0,298,39,1,0,0,0,299,300,3,14,
  	7,0,300,301,5,29,0,0,301,303,1,0,0,0,302,299,1,0,0,0,303,306,1,0,0,0,
  	304,302,1,0,0,0,304,305,1,0,0,0,305,41,1,0,0,0,306,304,1,0,0,0,307,308,
  	7,3,0,0,308,314,5,9,0,0,309,310,5,28,0,0,310,311,7,3,0,0,311,313,5,9,
  	0,0,312,309,1,0,0,0,313,316,1,0,0,0,314,312,1,0,0,0,314,315,1,0,0,0,315,
  	43,1,0,0,0,316,314,1,0,0,0,317,320,3,8,4,0,318,320,3,10,5,0,319,317,1,
  	0,0,0,319,318,1,0,0,0,320,45,1,0,0,0,321,322,5,19,0,0,322,323,5,24,0,
  	0,323,324,5,19,0,0,324,325,5,25,0,0,325,331,3,44,22,0,326,327,5,19,0,
  	0,327,328,5,25,0,0,328,330,3,44,22,0,329,326,1,0,0,0,330,333,1,0,0,0,
  	331,329,1,0,0,0,331,332,1,0,0,0,332,336,1,0,0,0,333,331,1,0,0,0,334,335,
  	5,28,0,0,335,337,3,42,21,0,336,334,1,0,0,0,336,337,1,0,0,0,337,47,1,0,
  	0,0,30,51,58,60,65,72,75,87,91,98,105,110,117,124,142,166,189,211,226,
  	235,244,247,260,274,277,291,304,314,319,331,336
  };
  staticData->serializedATN = antlr4::atn::SerializedATNView(serializedATNSegment, sizeof(serializedATNSegment) / sizeof(serializedATNSegment[0]));

  antlr4::atn::ATNDeserializer deserializer;
  staticData->atn = deserializer.deserialize(staticData->serializedATN);

  const size_t count = staticData->atn->getNumberOfDecisions();
  staticData->decisionToDFA.reserve(count);
  for (size_t i = 0; i < count; i++) { 
    staticData->decisionToDFA.emplace_back(staticData->atn->getDecisionState(i), i);
  }
  crsparserParserStaticData = std::move(staticData);
}

}

crsParser::crsParser(TokenStream *input) : crsParser(input, antlr4::atn::ParserATNSimulatorOptions()) {}

crsParser::crsParser(TokenStream *input, const antlr4::atn::ParserATNSimulatorOptions &options) : Parser(input) {
  crsParser::initialize();
  _interpreter = new atn::ParserATNSimulator(this, *crsparserParserStaticData->atn, crsparserParserStaticData->decisionToDFA, crsparserParserStaticData->sharedContextCache, options);
}

crsParser::~crsParser() {
  delete _interpreter;
}

const atn::ATN& crsParser::getATN() const {
  return *crsparserParserStaticData->atn;
}

std::string crsParser::getGrammarFileName() const {
  return "crsParser.g4";
}

const std::vector<std::string>& crsParser::getRuleNames() const {
  return crsparserParserStaticData->ruleNames;
}

const dfa::Vocabulary& crsParser::getVocabulary() const {
  return crsparserParserStaticData->vocabulary;
}

antlr4::atn::SerializedATNView crsParser::getSerializedATN() const {
  return crsparserParserStaticData->serializedATN;
}


//----------------- ProgramContext ------------------------------------------------------------------

crsParser::ProgramContext::ProgramContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

tree::TerminalNode* crsParser::ProgramContext::EOF() {
  return getToken(crsParser::EOF, 0);
}

std::vector<crsParser::LineContext *> crsParser::ProgramContext::line() {
  return getRuleContexts<crsParser::LineContext>();
}

crsParser::LineContext* crsParser::ProgramContext::line(size_t i) {
  return getRuleContext<crsParser::LineContext>(i);
}


size_t crsParser::ProgramContext::getRuleIndex() const {
  return crsParser::RuleProgram;
}

void crsParser::ProgramContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterProgram(this);
}

void crsParser::ProgramContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitProgram(this);
}


std::any crsParser::ProgramContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitProgram(this);
  else
    return visitor->visitChildren(this);
}

crsParser::ProgramContext* crsParser::program() {
  ProgramContext *_localctx = _tracker.createInstance<ProgramContext>(_ctx, getState());
  enterRule(_localctx, 0, crsParser::RuleProgram);
  size_t _la = 0;

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    enterOuterAlt(_localctx, 1);
    setState(51);
    _errHandler->sync(this);
    _la = _input->LA(1);
    while ((((_la & ~ 0x3fULL) == 0) &&
      ((1ULL << _la) & 68720197694) != 0)) {
      setState(48);
      line();
      setState(53);
      _errHandler->sync(this);
      _la = _input->LA(1);
    }
    setState(54);
    match(crsParser::EOF);
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- LineContext ------------------------------------------------------------------

crsParser::LineContext::LineContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

tree::TerminalNode* crsParser::LineContext::SEMI_COLON() {
  return getToken(crsParser::SEMI_COLON, 0);
}

std::vector<crsParser::CommandContext *> crsParser::LineContext::command() {
  return getRuleContexts<crsParser::CommandContext>();
}

crsParser::CommandContext* crsParser::LineContext::command(size_t i) {
  return getRuleContext<crsParser::CommandContext>(i);
}

std::vector<crsParser::Model_declareContext *> crsParser::LineContext::model_declare() {
  return getRuleContexts<crsParser::Model_declareContext>();
}

crsParser::Model_declareContext* crsParser::LineContext::model_declare(size_t i) {
  return getRuleContext<crsParser::Model_declareContext>(i);
}

tree::TerminalNode* crsParser::LineContext::NW() {
  return getToken(crsParser::NW, 0);
}


size_t crsParser::LineContext::getRuleIndex() const {
  return crsParser::RuleLine;
}

void crsParser::LineContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterLine(this);
}

void crsParser::LineContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitLine(this);
}


std::any crsParser::LineContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitLine(this);
  else
    return visitor->visitChildren(this);
}

crsParser::LineContext* crsParser::line() {
  LineContext *_localctx = _tracker.createInstance<LineContext>(_ctx, getState());
  enterRule(_localctx, 2, crsParser::RuleLine);
  size_t _la = 0;

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    setState(65);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::BEACON:
      case crsParser::SPOT:
      case crsParser::WALL:
      case crsParser::TARGET:
      case crsParser::MODEL:
      case crsParser::REAL:
      case crsParser::INT:
      case crsParser::ID: {
        enterOuterAlt(_localctx, 1);
        setState(58); 
        _errHandler->sync(this);
        _la = _input->LA(1);
        do {
          setState(58);
          _errHandler->sync(this);
          switch (_input->LA(1)) {
            case crsParser::BEACON:
            case crsParser::SPOT:
            case crsParser::WALL:
            case crsParser::TARGET:
            case crsParser::REAL:
            case crsParser::INT:
            case crsParser::ID: {
              setState(56);
              command();
              break;
            }

            case crsParser::MODEL: {
              setState(57);
              model_declare();
              break;
            }

          default:
            throw NoViableAltException(this);
          }
          setState(60); 
          _errHandler->sync(this);
          _la = _input->LA(1);
        } while ((((_la & ~ 0x3fULL) == 0) &&
          ((1ULL << _la) & 720958) != 0));
        setState(62);
        match(crsParser::SEMI_COLON);
        break;
      }

      case crsParser::NW: {
        enterOuterAlt(_localctx, 2);
        setState(64);
        match(crsParser::NW);
        break;
      }

    default:
      throw NoViableAltException(this);
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- CommandContext ------------------------------------------------------------------

crsParser::CommandContext::CommandContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

crsParser::InstanceContext* crsParser::CommandContext::instance() {
  return getRuleContext<crsParser::InstanceContext>(0);
}

crsParser::AssignmentContext* crsParser::CommandContext::assignment() {
  return getRuleContext<crsParser::AssignmentContext>(0);
}

crsParser::DeclarationContext* crsParser::CommandContext::declaration() {
  return getRuleContext<crsParser::DeclarationContext>(0);
}

crsParser::Declare_assignContext* crsParser::CommandContext::declare_assign() {
  return getRuleContext<crsParser::Declare_assignContext>(0);
}

crsParser::Model_assign_valuesContext* crsParser::CommandContext::model_assign_values() {
  return getRuleContext<crsParser::Model_assign_valuesContext>(0);
}


size_t crsParser::CommandContext::getRuleIndex() const {
  return crsParser::RuleCommand;
}

void crsParser::CommandContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterCommand(this);
}

void crsParser::CommandContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitCommand(this);
}


std::any crsParser::CommandContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitCommand(this);
  else
    return visitor->visitChildren(this);
}

crsParser::CommandContext* crsParser::command() {
  CommandContext *_localctx = _tracker.createInstance<CommandContext>(_ctx, getState());
  enterRule(_localctx, 4, crsParser::RuleCommand);

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    enterOuterAlt(_localctx, 1);
    setState(72);
    _errHandler->sync(this);
    switch (getInterpreter<atn::ParserATNSimulator>()->adaptivePredict(_input, 4, _ctx)) {
    case 1: {
      setState(67);
      instance();
      break;
    }

    case 2: {
      setState(68);
      assignment();
      break;
    }

    case 3: {
      setState(69);
      declaration();
      break;
    }

    case 4: {
      setState(70);
      declare_assign();
      break;
    }

    case 5: {
      setState(71);
      model_assign_values();
      break;
    }

    default:
      break;
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- PointContext ------------------------------------------------------------------

crsParser::PointContext::PointContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

tree::TerminalNode* crsParser::PointContext::LP() {
  return getToken(crsParser::LP, 0);
}

std::vector<crsParser::ExprContext *> crsParser::PointContext::expr() {
  return getRuleContexts<crsParser::ExprContext>();
}

crsParser::ExprContext* crsParser::PointContext::expr(size_t i) {
  return getRuleContext<crsParser::ExprContext>(i);
}

tree::TerminalNode* crsParser::PointContext::COMMA() {
  return getToken(crsParser::COMMA, 0);
}

tree::TerminalNode* crsParser::PointContext::RP() {
  return getToken(crsParser::RP, 0);
}

tree::TerminalNode* crsParser::PointContext::INCREMENT() {
  return getToken(crsParser::INCREMENT, 0);
}

tree::TerminalNode* crsParser::PointContext::DECREMENT() {
  return getToken(crsParser::DECREMENT, 0);
}


size_t crsParser::PointContext::getRuleIndex() const {
  return crsParser::RulePoint;
}

void crsParser::PointContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterPoint(this);
}

void crsParser::PointContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitPoint(this);
}


std::any crsParser::PointContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitPoint(this);
  else
    return visitor->visitChildren(this);
}

crsParser::PointContext* crsParser::point() {
  PointContext *_localctx = _tracker.createInstance<PointContext>(_ctx, getState());
  enterRule(_localctx, 6, crsParser::RulePoint);
  size_t _la = 0;

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    enterOuterAlt(_localctx, 1);
    setState(75);
    _errHandler->sync(this);

    _la = _input->LA(1);
    if (_la == crsParser::INCREMENT

    || _la == crsParser::DECREMENT) {
      setState(74);
      antlrcpp::downCast<PointContext *>(_localctx)->op = _input->LT(1);
      _la = _input->LA(1);
      if (!(_la == crsParser::INCREMENT

      || _la == crsParser::DECREMENT)) {
        antlrcpp::downCast<PointContext *>(_localctx)->op = _errHandler->recoverInline(this);
      }
      else {
        _errHandler->reportMatch(this);
        consume();
      }
    }
    setState(77);
    match(crsParser::LP);
    setState(78);
    expr(0);
    setState(79);
    match(crsParser::COMMA);
    setState(80);
    expr(0);
    setState(81);
    match(crsParser::RP);
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- ExprContext ------------------------------------------------------------------

crsParser::ExprContext::ExprContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}


size_t crsParser::ExprContext::getRuleIndex() const {
  return crsParser::RuleExpr;
}

void crsParser::ExprContext::copyFrom(ExprContext *ctx) {
  ParserRuleContext::copyFrom(ctx);
}

//----------------- UnaryOpsExprContext ------------------------------------------------------------------

crsParser::ExprContext* crsParser::UnaryOpsExprContext::expr() {
  return getRuleContext<crsParser::ExprContext>(0);
}

tree::TerminalNode* crsParser::UnaryOpsExprContext::DECREMENT() {
  return getToken(crsParser::DECREMENT, 0);
}

tree::TerminalNode* crsParser::UnaryOpsExprContext::INCREMENT() {
  return getToken(crsParser::INCREMENT, 0);
}

crsParser::UnaryOpsExprContext::UnaryOpsExprContext(ExprContext *ctx) { copyFrom(ctx); }

void crsParser::UnaryOpsExprContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterUnaryOpsExpr(this);
}
void crsParser::UnaryOpsExprContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitUnaryOpsExpr(this);
}

std::any crsParser::UnaryOpsExprContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitUnaryOpsExpr(this);
  else
    return visitor->visitChildren(this);
}
//----------------- OBJ_ATRIBUTEContext ------------------------------------------------------------------

std::vector<tree::TerminalNode *> crsParser::OBJ_ATRIBUTEContext::ID() {
  return getTokens(crsParser::ID);
}

tree::TerminalNode* crsParser::OBJ_ATRIBUTEContext::ID(size_t i) {
  return getToken(crsParser::ID, i);
}

tree::TerminalNode* crsParser::OBJ_ATRIBUTEContext::DOT() {
  return getToken(crsParser::DOT, 0);
}

crsParser::OBJ_ATRIBUTEContext::OBJ_ATRIBUTEContext(ExprContext *ctx) { copyFrom(ctx); }

void crsParser::OBJ_ATRIBUTEContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterOBJ_ATRIBUTE(this);
}
void crsParser::OBJ_ATRIBUTEContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitOBJ_ATRIBUTE(this);
}

std::any crsParser::OBJ_ATRIBUTEContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitOBJ_ATRIBUTE(this);
  else
    return visitor->visitChildren(this);
}
//----------------- VariableExprContext ------------------------------------------------------------------

tree::TerminalNode* crsParser::VariableExprContext::ID() {
  return getToken(crsParser::ID, 0);
}

crsParser::VariableExprContext::VariableExprContext(ExprContext *ctx) { copyFrom(ctx); }

void crsParser::VariableExprContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterVariableExpr(this);
}
void crsParser::VariableExprContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitVariableExpr(this);
}

std::any crsParser::VariableExprContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitVariableExpr(this);
  else
    return visitor->visitChildren(this);
}
//----------------- IntExprContext ------------------------------------------------------------------

tree::TerminalNode* crsParser::IntExprContext::INT_NUM() {
  return getToken(crsParser::INT_NUM, 0);
}

tree::TerminalNode* crsParser::IntExprContext::PLUS() {
  return getToken(crsParser::PLUS, 0);
}

tree::TerminalNode* crsParser::IntExprContext::MINUS() {
  return getToken(crsParser::MINUS, 0);
}

crsParser::IntExprContext::IntExprContext(ExprContext *ctx) { copyFrom(ctx); }

void crsParser::IntExprContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterIntExpr(this);
}
void crsParser::IntExprContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitIntExpr(this);
}

std::any crsParser::IntExprContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitIntExpr(this);
  else
    return visitor->visitChildren(this);
}
//----------------- RealExprContext ------------------------------------------------------------------

tree::TerminalNode* crsParser::RealExprContext::REAL_NUM() {
  return getToken(crsParser::REAL_NUM, 0);
}

tree::TerminalNode* crsParser::RealExprContext::PLUS() {
  return getToken(crsParser::PLUS, 0);
}

tree::TerminalNode* crsParser::RealExprContext::MINUS() {
  return getToken(crsParser::MINUS, 0);
}

crsParser::RealExprContext::RealExprContext(ExprContext *ctx) { copyFrom(ctx); }

void crsParser::RealExprContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterRealExpr(this);
}
void crsParser::RealExprContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitRealExpr(this);
}

std::any crsParser::RealExprContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitRealExpr(this);
  else
    return visitor->visitChildren(this);
}
//----------------- AddSubExprContext ------------------------------------------------------------------

std::vector<crsParser::ExprContext *> crsParser::AddSubExprContext::expr() {
  return getRuleContexts<crsParser::ExprContext>();
}

crsParser::ExprContext* crsParser::AddSubExprContext::expr(size_t i) {
  return getRuleContext<crsParser::ExprContext>(i);
}

tree::TerminalNode* crsParser::AddSubExprContext::PLUS() {
  return getToken(crsParser::PLUS, 0);
}

tree::TerminalNode* crsParser::AddSubExprContext::MINUS() {
  return getToken(crsParser::MINUS, 0);
}

crsParser::AddSubExprContext::AddSubExprContext(ExprContext *ctx) { copyFrom(ctx); }

void crsParser::AddSubExprContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterAddSubExpr(this);
}
void crsParser::AddSubExprContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitAddSubExpr(this);
}

std::any crsParser::AddSubExprContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitAddSubExpr(this);
  else
    return visitor->visitChildren(this);
}

crsParser::ExprContext* crsParser::expr() {
   return expr(0);
}

crsParser::ExprContext* crsParser::expr(int precedence) {
  ParserRuleContext *parentContext = _ctx;
  size_t parentState = getState();
  crsParser::ExprContext *_localctx = _tracker.createInstance<ExprContext>(_ctx, parentState);
  crsParser::ExprContext *previousContext = _localctx;
  (void)previousContext; // Silence compiler, in case the context is not used by generated code.
  size_t startState = 8;
  enterRecursionRule(_localctx, 8, crsParser::RuleExpr, precedence);

    size_t _la = 0;

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    unrollRecursionContexts(parentContext);
  });
  try {
    size_t alt;
    enterOuterAlt(_localctx, 1);
    setState(98);
    _errHandler->sync(this);
    switch (getInterpreter<atn::ParserATNSimulator>()->adaptivePredict(_input, 8, _ctx)) {
    case 1: {
      _localctx = _tracker.createInstance<UnaryOpsExprContext>(_localctx);
      _ctx = _localctx;
      previousContext = _localctx;

      setState(84);
      antlrcpp::downCast<UnaryOpsExprContext *>(_localctx)->op = _input->LT(1);
      _la = _input->LA(1);
      if (!(_la == crsParser::INCREMENT

      || _la == crsParser::DECREMENT)) {
        antlrcpp::downCast<UnaryOpsExprContext *>(_localctx)->op = _errHandler->recoverInline(this);
      }
      else {
        _errHandler->reportMatch(this);
        consume();
      }
      setState(85);
      expr(6);
      break;
    }

    case 2: {
      _localctx = _tracker.createInstance<IntExprContext>(_localctx);
      _ctx = _localctx;
      previousContext = _localctx;
      setState(87);
      _errHandler->sync(this);

      _la = _input->LA(1);
      if (_la == crsParser::PLUS

      || _la == crsParser::MINUS) {
        setState(86);
        antlrcpp::downCast<IntExprContext *>(_localctx)->sig = _input->LT(1);
        _la = _input->LA(1);
        if (!(_la == crsParser::PLUS

        || _la == crsParser::MINUS)) {
          antlrcpp::downCast<IntExprContext *>(_localctx)->sig = _errHandler->recoverInline(this);
        }
        else {
          _errHandler->reportMatch(this);
          consume();
        }
      }
      setState(89);
      match(crsParser::INT_NUM);
      break;
    }

    case 3: {
      _localctx = _tracker.createInstance<RealExprContext>(_localctx);
      _ctx = _localctx;
      previousContext = _localctx;
      setState(91);
      _errHandler->sync(this);

      _la = _input->LA(1);
      if (_la == crsParser::PLUS

      || _la == crsParser::MINUS) {
        setState(90);
        antlrcpp::downCast<RealExprContext *>(_localctx)->sig = _input->LT(1);
        _la = _input->LA(1);
        if (!(_la == crsParser::PLUS

        || _la == crsParser::MINUS)) {
          antlrcpp::downCast<RealExprContext *>(_localctx)->sig = _errHandler->recoverInline(this);
        }
        else {
          _errHandler->reportMatch(this);
          consume();
        }
      }
      setState(93);
      match(crsParser::REAL_NUM);
      break;
    }

    case 4: {
      _localctx = _tracker.createInstance<VariableExprContext>(_localctx);
      _ctx = _localctx;
      previousContext = _localctx;
      setState(94);
      match(crsParser::ID);
      break;
    }

    case 5: {
      _localctx = _tracker.createInstance<OBJ_ATRIBUTEContext>(_localctx);
      _ctx = _localctx;
      previousContext = _localctx;
      setState(95);
      match(crsParser::ID);
      setState(96);
      match(crsParser::DOT);
      setState(97);
      match(crsParser::ID);
      break;
    }

    default:
      break;
    }
    _ctx->stop = _input->LT(-1);
    setState(105);
    _errHandler->sync(this);
    alt = getInterpreter<atn::ParserATNSimulator>()->adaptivePredict(_input, 9, _ctx);
    while (alt != 2 && alt != atn::ATN::INVALID_ALT_NUMBER) {
      if (alt == 1) {
        if (!_parseListeners.empty())
          triggerExitRuleEvent();
        previousContext = _localctx;
        auto newContext = _tracker.createInstance<AddSubExprContext>(_tracker.createInstance<ExprContext>(parentContext, parentState));
        _localctx = newContext;
        pushNewRecursionContext(newContext, startState, RuleExpr);
        setState(100);

        if (!(precpred(_ctx, 5))) throw FailedPredicateException(this, "precpred(_ctx, 5)");
        setState(101);
        antlrcpp::downCast<AddSubExprContext *>(_localctx)->op = _input->LT(1);
        _la = _input->LA(1);
        if (!(_la == crsParser::PLUS

        || _la == crsParser::MINUS)) {
          antlrcpp::downCast<AddSubExprContext *>(_localctx)->op = _errHandler->recoverInline(this);
        }
        else {
          _errHandler->reportMatch(this);
          consume();
        }
        setState(102);
        expr(6); 
      }
      setState(107);
      _errHandler->sync(this);
      alt = getInterpreter<atn::ParserATNSimulator>()->adaptivePredict(_input, 9, _ctx);
    }
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }
  return _localctx;
}

//----------------- PointExprContext ------------------------------------------------------------------

crsParser::PointExprContext::PointExprContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}


size_t crsParser::PointExprContext::getRuleIndex() const {
  return crsParser::RulePointExpr;
}

void crsParser::PointExprContext::copyFrom(PointExprContext *ctx) {
  ParserRuleContext::copyFrom(ctx);
}

//----------------- PointExprIdContext ------------------------------------------------------------------

tree::TerminalNode* crsParser::PointExprIdContext::ID() {
  return getToken(crsParser::ID, 0);
}

crsParser::PointExprIdContext::PointExprIdContext(PointExprContext *ctx) { copyFrom(ctx); }

void crsParser::PointExprIdContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterPointExprId(this);
}
void crsParser::PointExprIdContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitPointExprId(this);
}

std::any crsParser::PointExprIdContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitPointExprId(this);
  else
    return visitor->visitChildren(this);
}
//----------------- PointExprPointContext ------------------------------------------------------------------

crsParser::PointContext* crsParser::PointExprPointContext::point() {
  return getRuleContext<crsParser::PointContext>(0);
}

crsParser::PointExprPointContext::PointExprPointContext(PointExprContext *ctx) { copyFrom(ctx); }

void crsParser::PointExprPointContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterPointExprPoint(this);
}
void crsParser::PointExprPointContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitPointExprPoint(this);
}

std::any crsParser::PointExprPointContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitPointExprPoint(this);
  else
    return visitor->visitChildren(this);
}
crsParser::PointExprContext* crsParser::pointExpr() {
  PointExprContext *_localctx = _tracker.createInstance<PointExprContext>(_ctx, getState());
  enterRule(_localctx, 10, crsParser::RulePointExpr);

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    setState(110);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::INCREMENT:
      case crsParser::DECREMENT:
      case crsParser::LP: {
        _localctx = _tracker.createInstance<crsParser::PointExprPointContext>(_localctx);
        enterOuterAlt(_localctx, 1);
        setState(108);
        point();
        break;
      }

      case crsParser::ID: {
        _localctx = _tracker.createInstance<crsParser::PointExprIdContext>(_localctx);
        enterOuterAlt(_localctx, 2);
        setState(109);
        match(crsParser::ID);
        break;
      }

    default:
      throw NoViableAltException(this);
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- CornerArgsContext ------------------------------------------------------------------

crsParser::CornerArgsContext::CornerArgsContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

std::vector<crsParser::PointExprContext *> crsParser::CornerArgsContext::pointExpr() {
  return getRuleContexts<crsParser::PointExprContext>();
}

crsParser::PointExprContext* crsParser::CornerArgsContext::pointExpr(size_t i) {
  return getRuleContext<crsParser::PointExprContext>(i);
}

std::vector<tree::TerminalNode *> crsParser::CornerArgsContext::MINUS() {
  return getTokens(crsParser::MINUS);
}

tree::TerminalNode* crsParser::CornerArgsContext::MINUS(size_t i) {
  return getToken(crsParser::MINUS, i);
}


size_t crsParser::CornerArgsContext::getRuleIndex() const {
  return crsParser::RuleCornerArgs;
}

void crsParser::CornerArgsContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterCornerArgs(this);
}

void crsParser::CornerArgsContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitCornerArgs(this);
}


std::any crsParser::CornerArgsContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitCornerArgs(this);
  else
    return visitor->visitChildren(this);
}

crsParser::CornerArgsContext* crsParser::cornerArgs() {
  CornerArgsContext *_localctx = _tracker.createInstance<CornerArgsContext>(_ctx, getState());
  enterRule(_localctx, 12, crsParser::RuleCornerArgs);
  size_t _la = 0;

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    enterOuterAlt(_localctx, 1);
    setState(112);
    pointExpr();
    setState(117);
    _errHandler->sync(this);
    _la = _input->LA(1);
    while (_la == crsParser::MINUS) {
      setState(113);
      match(crsParser::MINUS);
      setState(114);
      pointExpr();
      setState(119);
      _errHandler->sync(this);
      _la = _input->LA(1);
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- InstanceContext ------------------------------------------------------------------

crsParser::InstanceContext::InstanceContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

crsParser::InstanceBeaconContext* crsParser::InstanceContext::instanceBeacon() {
  return getRuleContext<crsParser::InstanceBeaconContext>(0);
}

crsParser::InstanceWallContext* crsParser::InstanceContext::instanceWall() {
  return getRuleContext<crsParser::InstanceWallContext>(0);
}

crsParser::InstanceSpotContext* crsParser::InstanceContext::instanceSpot() {
  return getRuleContext<crsParser::InstanceSpotContext>(0);
}

crsParser::InstanceTargetContext* crsParser::InstanceContext::instanceTarget() {
  return getRuleContext<crsParser::InstanceTargetContext>(0);
}


size_t crsParser::InstanceContext::getRuleIndex() const {
  return crsParser::RuleInstance;
}

void crsParser::InstanceContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterInstance(this);
}

void crsParser::InstanceContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitInstance(this);
}


std::any crsParser::InstanceContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitInstance(this);
  else
    return visitor->visitChildren(this);
}

crsParser::InstanceContext* crsParser::instance() {
  InstanceContext *_localctx = _tracker.createInstance<InstanceContext>(_ctx, getState());
  enterRule(_localctx, 14, crsParser::RuleInstance);

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    setState(124);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::BEACON: {
        enterOuterAlt(_localctx, 1);
        setState(120);
        instanceBeacon();
        break;
      }

      case crsParser::WALL: {
        enterOuterAlt(_localctx, 2);
        setState(121);
        instanceWall();
        break;
      }

      case crsParser::SPOT: {
        enterOuterAlt(_localctx, 3);
        setState(122);
        instanceSpot();
        break;
      }

      case crsParser::TARGET: {
        enterOuterAlt(_localctx, 4);
        setState(123);
        instanceTarget();
        break;
      }

    default:
      throw NoViableAltException(this);
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- ArgumentOfBeaconContext ------------------------------------------------------------------

crsParser::ArgumentOfBeaconContext::ArgumentOfBeaconContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

tree::TerminalNode* crsParser::ArgumentOfBeaconContext::POSITION() {
  return getToken(crsParser::POSITION, 0);
}

std::vector<tree::TerminalNode *> crsParser::ArgumentOfBeaconContext::EQUALS() {
  return getTokens(crsParser::EQUALS);
}

tree::TerminalNode* crsParser::ArgumentOfBeaconContext::EQUALS(size_t i) {
  return getToken(crsParser::EQUALS, i);
}

crsParser::PointExprContext* crsParser::ArgumentOfBeaconContext::pointExpr() {
  return getRuleContext<crsParser::PointExprContext>(0);
}

tree::TerminalNode* crsParser::ArgumentOfBeaconContext::COMMA() {
  return getToken(crsParser::COMMA, 0);
}

tree::TerminalNode* crsParser::ArgumentOfBeaconContext::HEIGHT() {
  return getToken(crsParser::HEIGHT, 0);
}

crsParser::ExprContext* crsParser::ArgumentOfBeaconContext::expr() {
  return getRuleContext<crsParser::ExprContext>(0);
}


size_t crsParser::ArgumentOfBeaconContext::getRuleIndex() const {
  return crsParser::RuleArgumentOfBeacon;
}

void crsParser::ArgumentOfBeaconContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterArgumentOfBeacon(this);
}

void crsParser::ArgumentOfBeaconContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitArgumentOfBeacon(this);
}


std::any crsParser::ArgumentOfBeaconContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitArgumentOfBeacon(this);
  else
    return visitor->visitChildren(this);
}

crsParser::ArgumentOfBeaconContext* crsParser::argumentOfBeacon() {
  ArgumentOfBeaconContext *_localctx = _tracker.createInstance<ArgumentOfBeaconContext>(_ctx, getState());
  enterRule(_localctx, 16, crsParser::RuleArgumentOfBeacon);

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    setState(142);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::POSITION: {
        enterOuterAlt(_localctx, 1);
        setState(126);
        match(crsParser::POSITION);
        setState(127);
        match(crsParser::EQUALS);
        setState(128);
        pointExpr();
        setState(129);
        match(crsParser::COMMA);
        setState(130);
        match(crsParser::HEIGHT);
        setState(131);
        match(crsParser::EQUALS);
        setState(132);
        expr(0);
        break;
      }

      case crsParser::HEIGHT: {
        enterOuterAlt(_localctx, 2);
        setState(134);
        match(crsParser::HEIGHT);
        setState(135);
        match(crsParser::EQUALS);
        setState(136);
        expr(0);
        setState(137);
        match(crsParser::COMMA);
        setState(138);
        match(crsParser::POSITION);
        setState(139);
        match(crsParser::EQUALS);
        setState(140);
        pointExpr();
        break;
      }

    default:
      throw NoViableAltException(this);
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- InstanceBeaconContext ------------------------------------------------------------------

crsParser::InstanceBeaconContext::InstanceBeaconContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

tree::TerminalNode* crsParser::InstanceBeaconContext::BEACON() {
  return getToken(crsParser::BEACON, 0);
}

tree::TerminalNode* crsParser::InstanceBeaconContext::COLON() {
  return getToken(crsParser::COLON, 0);
}

crsParser::ArgumentOfBeaconContext* crsParser::InstanceBeaconContext::argumentOfBeacon() {
  return getRuleContext<crsParser::ArgumentOfBeaconContext>(0);
}


size_t crsParser::InstanceBeaconContext::getRuleIndex() const {
  return crsParser::RuleInstanceBeacon;
}

void crsParser::InstanceBeaconContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterInstanceBeacon(this);
}

void crsParser::InstanceBeaconContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitInstanceBeacon(this);
}


std::any crsParser::InstanceBeaconContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitInstanceBeacon(this);
  else
    return visitor->visitChildren(this);
}

crsParser::InstanceBeaconContext* crsParser::instanceBeacon() {
  InstanceBeaconContext *_localctx = _tracker.createInstance<InstanceBeaconContext>(_ctx, getState());
  enterRule(_localctx, 18, crsParser::RuleInstanceBeacon);

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    enterOuterAlt(_localctx, 1);
    setState(144);
    match(crsParser::BEACON);
    setState(145);
    match(crsParser::COLON);
    setState(146);
    argumentOfBeacon();
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- ArgumentOfSpotContext ------------------------------------------------------------------

crsParser::ArgumentOfSpotContext::ArgumentOfSpotContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

tree::TerminalNode* crsParser::ArgumentOfSpotContext::POSITION() {
  return getToken(crsParser::POSITION, 0);
}

std::vector<tree::TerminalNode *> crsParser::ArgumentOfSpotContext::EQUALS() {
  return getTokens(crsParser::EQUALS);
}

tree::TerminalNode* crsParser::ArgumentOfSpotContext::EQUALS(size_t i) {
  return getToken(crsParser::EQUALS, i);
}

crsParser::PointExprContext* crsParser::ArgumentOfSpotContext::pointExpr() {
  return getRuleContext<crsParser::PointExprContext>(0);
}

tree::TerminalNode* crsParser::ArgumentOfSpotContext::COMMA() {
  return getToken(crsParser::COMMA, 0);
}

tree::TerminalNode* crsParser::ArgumentOfSpotContext::HEADING() {
  return getToken(crsParser::HEADING, 0);
}

crsParser::ExprContext* crsParser::ArgumentOfSpotContext::expr() {
  return getRuleContext<crsParser::ExprContext>(0);
}

tree::TerminalNode* crsParser::ArgumentOfSpotContext::DEGREES() {
  return getToken(crsParser::DEGREES, 0);
}


size_t crsParser::ArgumentOfSpotContext::getRuleIndex() const {
  return crsParser::RuleArgumentOfSpot;
}

void crsParser::ArgumentOfSpotContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterArgumentOfSpot(this);
}

void crsParser::ArgumentOfSpotContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitArgumentOfSpot(this);
}


std::any crsParser::ArgumentOfSpotContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitArgumentOfSpot(this);
  else
    return visitor->visitChildren(this);
}

crsParser::ArgumentOfSpotContext* crsParser::argumentOfSpot() {
  ArgumentOfSpotContext *_localctx = _tracker.createInstance<ArgumentOfSpotContext>(_ctx, getState());
  enterRule(_localctx, 20, crsParser::RuleArgumentOfSpot);

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    setState(166);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::POSITION: {
        enterOuterAlt(_localctx, 1);
        setState(148);
        match(crsParser::POSITION);
        setState(149);
        match(crsParser::EQUALS);
        setState(150);
        pointExpr();
        setState(151);
        match(crsParser::COMMA);
        setState(152);
        match(crsParser::HEADING);
        setState(153);
        match(crsParser::EQUALS);
        setState(154);
        expr(0);
        setState(155);
        match(crsParser::DEGREES);
        break;
      }

      case crsParser::HEADING: {
        enterOuterAlt(_localctx, 2);
        setState(157);
        match(crsParser::HEADING);
        setState(158);
        match(crsParser::EQUALS);
        setState(159);
        expr(0);
        setState(160);
        match(crsParser::DEGREES);
        setState(161);
        match(crsParser::COMMA);
        setState(162);
        match(crsParser::POSITION);
        setState(163);
        match(crsParser::EQUALS);
        setState(164);
        pointExpr();
        break;
      }

    default:
      throw NoViableAltException(this);
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- InstanceSpotContext ------------------------------------------------------------------

crsParser::InstanceSpotContext::InstanceSpotContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

tree::TerminalNode* crsParser::InstanceSpotContext::SPOT() {
  return getToken(crsParser::SPOT, 0);
}

tree::TerminalNode* crsParser::InstanceSpotContext::COLON() {
  return getToken(crsParser::COLON, 0);
}

crsParser::ArgumentOfSpotContext* crsParser::InstanceSpotContext::argumentOfSpot() {
  return getRuleContext<crsParser::ArgumentOfSpotContext>(0);
}


size_t crsParser::InstanceSpotContext::getRuleIndex() const {
  return crsParser::RuleInstanceSpot;
}

void crsParser::InstanceSpotContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterInstanceSpot(this);
}

void crsParser::InstanceSpotContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitInstanceSpot(this);
}


std::any crsParser::InstanceSpotContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitInstanceSpot(this);
  else
    return visitor->visitChildren(this);
}

crsParser::InstanceSpotContext* crsParser::instanceSpot() {
  InstanceSpotContext *_localctx = _tracker.createInstance<InstanceSpotContext>(_ctx, getState());
  enterRule(_localctx, 22, crsParser::RuleInstanceSpot);

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    enterOuterAlt(_localctx, 1);
    setState(168);
    match(crsParser::SPOT);
    setState(169);
    match(crsParser::COLON);
    setState(170);
    argumentOfSpot();
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- ArgumentOfTargetContext ------------------------------------------------------------------

crsParser::ArgumentOfTargetContext::ArgumentOfTargetContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

tree::TerminalNode* crsParser::ArgumentOfTargetContext::POSITION() {
  return getToken(crsParser::POSITION, 0);
}

std::vector<tree::TerminalNode *> crsParser::ArgumentOfTargetContext::EQUALS() {
  return getTokens(crsParser::EQUALS);
}

tree::TerminalNode* crsParser::ArgumentOfTargetContext::EQUALS(size_t i) {
  return getToken(crsParser::EQUALS, i);
}

crsParser::PointExprContext* crsParser::ArgumentOfTargetContext::pointExpr() {
  return getRuleContext<crsParser::PointExprContext>(0);
}

tree::TerminalNode* crsParser::ArgumentOfTargetContext::COMMA() {
  return getToken(crsParser::COMMA, 0);
}

tree::TerminalNode* crsParser::ArgumentOfTargetContext::RADIUS() {
  return getToken(crsParser::RADIUS, 0);
}

crsParser::ExprContext* crsParser::ArgumentOfTargetContext::expr() {
  return getRuleContext<crsParser::ExprContext>(0);
}

tree::TerminalNode* crsParser::ArgumentOfTargetContext::DEGREES() {
  return getToken(crsParser::DEGREES, 0);
}


size_t crsParser::ArgumentOfTargetContext::getRuleIndex() const {
  return crsParser::RuleArgumentOfTarget;
}

void crsParser::ArgumentOfTargetContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterArgumentOfTarget(this);
}

void crsParser::ArgumentOfTargetContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitArgumentOfTarget(this);
}


std::any crsParser::ArgumentOfTargetContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitArgumentOfTarget(this);
  else
    return visitor->visitChildren(this);
}

crsParser::ArgumentOfTargetContext* crsParser::argumentOfTarget() {
  ArgumentOfTargetContext *_localctx = _tracker.createInstance<ArgumentOfTargetContext>(_ctx, getState());
  enterRule(_localctx, 24, crsParser::RuleArgumentOfTarget);

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    setState(189);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::POSITION: {
        enterOuterAlt(_localctx, 1);
        setState(172);
        match(crsParser::POSITION);
        setState(173);
        match(crsParser::EQUALS);
        setState(174);
        pointExpr();
        setState(175);
        match(crsParser::COMMA);
        setState(176);
        match(crsParser::RADIUS);
        setState(177);
        match(crsParser::EQUALS);
        setState(178);
        expr(0);
        break;
      }

      case crsParser::RADIUS: {
        enterOuterAlt(_localctx, 2);
        setState(180);
        match(crsParser::RADIUS);
        setState(181);
        match(crsParser::EQUALS);
        setState(182);
        expr(0);
        setState(183);
        match(crsParser::DEGREES);
        setState(184);
        match(crsParser::COMMA);
        setState(185);
        match(crsParser::POSITION);
        setState(186);
        match(crsParser::EQUALS);
        setState(187);
        pointExpr();
        break;
      }

    default:
      throw NoViableAltException(this);
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- InstanceTargetContext ------------------------------------------------------------------

crsParser::InstanceTargetContext::InstanceTargetContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

tree::TerminalNode* crsParser::InstanceTargetContext::TARGET() {
  return getToken(crsParser::TARGET, 0);
}

tree::TerminalNode* crsParser::InstanceTargetContext::COLON() {
  return getToken(crsParser::COLON, 0);
}

crsParser::ArgumentOfTargetContext* crsParser::InstanceTargetContext::argumentOfTarget() {
  return getRuleContext<crsParser::ArgumentOfTargetContext>(0);
}


size_t crsParser::InstanceTargetContext::getRuleIndex() const {
  return crsParser::RuleInstanceTarget;
}

void crsParser::InstanceTargetContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterInstanceTarget(this);
}

void crsParser::InstanceTargetContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitInstanceTarget(this);
}


std::any crsParser::InstanceTargetContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitInstanceTarget(this);
  else
    return visitor->visitChildren(this);
}

crsParser::InstanceTargetContext* crsParser::instanceTarget() {
  InstanceTargetContext *_localctx = _tracker.createInstance<InstanceTargetContext>(_ctx, getState());
  enterRule(_localctx, 26, crsParser::RuleInstanceTarget);

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    enterOuterAlt(_localctx, 1);
    setState(191);
    match(crsParser::TARGET);
    setState(192);
    match(crsParser::COLON);
    setState(193);
    argumentOfTarget();
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- ArgumentOfWallContext ------------------------------------------------------------------

crsParser::ArgumentOfWallContext::ArgumentOfWallContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

tree::TerminalNode* crsParser::ArgumentOfWallContext::HEIGHT() {
  return getToken(crsParser::HEIGHT, 0);
}

std::vector<tree::TerminalNode *> crsParser::ArgumentOfWallContext::EQUALS() {
  return getTokens(crsParser::EQUALS);
}

tree::TerminalNode* crsParser::ArgumentOfWallContext::EQUALS(size_t i) {
  return getToken(crsParser::EQUALS, i);
}

crsParser::ExprContext* crsParser::ArgumentOfWallContext::expr() {
  return getRuleContext<crsParser::ExprContext>(0);
}

tree::TerminalNode* crsParser::ArgumentOfWallContext::COMMA() {
  return getToken(crsParser::COMMA, 0);
}

tree::TerminalNode* crsParser::ArgumentOfWallContext::CORNERS() {
  return getToken(crsParser::CORNERS, 0);
}

crsParser::CornerArgsContext* crsParser::ArgumentOfWallContext::cornerArgs() {
  return getRuleContext<crsParser::CornerArgsContext>(0);
}


size_t crsParser::ArgumentOfWallContext::getRuleIndex() const {
  return crsParser::RuleArgumentOfWall;
}

void crsParser::ArgumentOfWallContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterArgumentOfWall(this);
}

void crsParser::ArgumentOfWallContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitArgumentOfWall(this);
}


std::any crsParser::ArgumentOfWallContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitArgumentOfWall(this);
  else
    return visitor->visitChildren(this);
}

crsParser::ArgumentOfWallContext* crsParser::argumentOfWall() {
  ArgumentOfWallContext *_localctx = _tracker.createInstance<ArgumentOfWallContext>(_ctx, getState());
  enterRule(_localctx, 28, crsParser::RuleArgumentOfWall);

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    setState(211);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::HEIGHT: {
        enterOuterAlt(_localctx, 1);
        setState(195);
        match(crsParser::HEIGHT);
        setState(196);
        match(crsParser::EQUALS);
        setState(197);
        expr(0);
        setState(198);
        match(crsParser::COMMA);
        setState(199);
        match(crsParser::CORNERS);
        setState(200);
        match(crsParser::EQUALS);
        setState(201);
        cornerArgs();
        break;
      }

      case crsParser::CORNERS: {
        enterOuterAlt(_localctx, 2);
        setState(203);
        match(crsParser::CORNERS);
        setState(204);
        match(crsParser::EQUALS);
        setState(205);
        cornerArgs();
        setState(206);
        match(crsParser::COMMA);
        setState(207);
        match(crsParser::HEIGHT);
        setState(208);
        match(crsParser::EQUALS);
        setState(209);
        expr(0);
        break;
      }

    default:
      throw NoViableAltException(this);
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- InstanceWallContext ------------------------------------------------------------------

crsParser::InstanceWallContext::InstanceWallContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

tree::TerminalNode* crsParser::InstanceWallContext::WALL() {
  return getToken(crsParser::WALL, 0);
}

tree::TerminalNode* crsParser::InstanceWallContext::COLON() {
  return getToken(crsParser::COLON, 0);
}

crsParser::ArgumentOfWallContext* crsParser::InstanceWallContext::argumentOfWall() {
  return getRuleContext<crsParser::ArgumentOfWallContext>(0);
}


size_t crsParser::InstanceWallContext::getRuleIndex() const {
  return crsParser::RuleInstanceWall;
}

void crsParser::InstanceWallContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterInstanceWall(this);
}

void crsParser::InstanceWallContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitInstanceWall(this);
}


std::any crsParser::InstanceWallContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitInstanceWall(this);
  else
    return visitor->visitChildren(this);
}

crsParser::InstanceWallContext* crsParser::instanceWall() {
  InstanceWallContext *_localctx = _tracker.createInstance<InstanceWallContext>(_ctx, getState());
  enterRule(_localctx, 30, crsParser::RuleInstanceWall);

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    enterOuterAlt(_localctx, 1);
    setState(213);
    match(crsParser::WALL);
    setState(214);
    match(crsParser::COLON);
    setState(215);
    argumentOfWall();
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- AssignmentContext ------------------------------------------------------------------

crsParser::AssignmentContext::AssignmentContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

std::vector<tree::TerminalNode *> crsParser::AssignmentContext::ID() {
  return getTokens(crsParser::ID);
}

tree::TerminalNode* crsParser::AssignmentContext::ID(size_t i) {
  return getToken(crsParser::ID, i);
}

std::vector<tree::TerminalNode *> crsParser::AssignmentContext::EQUALS() {
  return getTokens(crsParser::EQUALS);
}

tree::TerminalNode* crsParser::AssignmentContext::EQUALS(size_t i) {
  return getToken(crsParser::EQUALS, i);
}

std::vector<crsParser::ExprContext *> crsParser::AssignmentContext::expr() {
  return getRuleContexts<crsParser::ExprContext>();
}

crsParser::ExprContext* crsParser::AssignmentContext::expr(size_t i) {
  return getRuleContext<crsParser::ExprContext>(i);
}

std::vector<tree::TerminalNode *> crsParser::AssignmentContext::COMMA() {
  return getTokens(crsParser::COMMA);
}

tree::TerminalNode* crsParser::AssignmentContext::COMMA(size_t i) {
  return getToken(crsParser::COMMA, i);
}


size_t crsParser::AssignmentContext::getRuleIndex() const {
  return crsParser::RuleAssignment;
}

void crsParser::AssignmentContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterAssignment(this);
}

void crsParser::AssignmentContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitAssignment(this);
}


std::any crsParser::AssignmentContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitAssignment(this);
  else
    return visitor->visitChildren(this);
}

crsParser::AssignmentContext* crsParser::assignment() {
  AssignmentContext *_localctx = _tracker.createInstance<AssignmentContext>(_ctx, getState());
  enterRule(_localctx, 32, crsParser::RuleAssignment);
  size_t _la = 0;

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    enterOuterAlt(_localctx, 1);
    setState(217);
    match(crsParser::ID);
    setState(218);
    match(crsParser::EQUALS);
    setState(219);
    expr(0);
    setState(226);
    _errHandler->sync(this);
    _la = _input->LA(1);
    while (_la == crsParser::COMMA) {
      setState(220);
      match(crsParser::COMMA);
      setState(221);
      match(crsParser::ID);
      setState(222);
      match(crsParser::EQUALS);
      setState(223);
      expr(0);
      setState(228);
      _errHandler->sync(this);
      _la = _input->LA(1);
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- DeclarationContext ------------------------------------------------------------------

crsParser::DeclarationContext::DeclarationContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}


size_t crsParser::DeclarationContext::getRuleIndex() const {
  return crsParser::RuleDeclaration;
}

void crsParser::DeclarationContext::copyFrom(DeclarationContext *ctx) {
  ParserRuleContext::copyFrom(ctx);
}

//----------------- IntDeclarationContext ------------------------------------------------------------------

tree::TerminalNode* crsParser::IntDeclarationContext::INT() {
  return getToken(crsParser::INT, 0);
}

std::vector<tree::TerminalNode *> crsParser::IntDeclarationContext::ID() {
  return getTokens(crsParser::ID);
}

tree::TerminalNode* crsParser::IntDeclarationContext::ID(size_t i) {
  return getToken(crsParser::ID, i);
}

std::vector<tree::TerminalNode *> crsParser::IntDeclarationContext::COMMA() {
  return getTokens(crsParser::COMMA);
}

tree::TerminalNode* crsParser::IntDeclarationContext::COMMA(size_t i) {
  return getToken(crsParser::COMMA, i);
}

crsParser::IntDeclarationContext::IntDeclarationContext(DeclarationContext *ctx) { copyFrom(ctx); }

void crsParser::IntDeclarationContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterIntDeclaration(this);
}
void crsParser::IntDeclarationContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitIntDeclaration(this);
}

std::any crsParser::IntDeclarationContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitIntDeclaration(this);
  else
    return visitor->visitChildren(this);
}
//----------------- RealDeclarationContext ------------------------------------------------------------------

tree::TerminalNode* crsParser::RealDeclarationContext::REAL() {
  return getToken(crsParser::REAL, 0);
}

std::vector<tree::TerminalNode *> crsParser::RealDeclarationContext::ID() {
  return getTokens(crsParser::ID);
}

tree::TerminalNode* crsParser::RealDeclarationContext::ID(size_t i) {
  return getToken(crsParser::ID, i);
}

std::vector<tree::TerminalNode *> crsParser::RealDeclarationContext::COMMA() {
  return getTokens(crsParser::COMMA);
}

tree::TerminalNode* crsParser::RealDeclarationContext::COMMA(size_t i) {
  return getToken(crsParser::COMMA, i);
}

crsParser::RealDeclarationContext::RealDeclarationContext(DeclarationContext *ctx) { copyFrom(ctx); }

void crsParser::RealDeclarationContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterRealDeclaration(this);
}
void crsParser::RealDeclarationContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitRealDeclaration(this);
}

std::any crsParser::RealDeclarationContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitRealDeclaration(this);
  else
    return visitor->visitChildren(this);
}
crsParser::DeclarationContext* crsParser::declaration() {
  DeclarationContext *_localctx = _tracker.createInstance<DeclarationContext>(_ctx, getState());
  enterRule(_localctx, 34, crsParser::RuleDeclaration);
  size_t _la = 0;

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    setState(247);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::INT: {
        _localctx = _tracker.createInstance<crsParser::IntDeclarationContext>(_localctx);
        enterOuterAlt(_localctx, 1);
        setState(229);
        match(crsParser::INT);
        setState(230);
        match(crsParser::ID);
        setState(235);
        _errHandler->sync(this);
        _la = _input->LA(1);
        while (_la == crsParser::COMMA) {
          setState(231);
          match(crsParser::COMMA);
          setState(232);
          match(crsParser::ID);
          setState(237);
          _errHandler->sync(this);
          _la = _input->LA(1);
        }
        break;
      }

      case crsParser::REAL: {
        _localctx = _tracker.createInstance<crsParser::RealDeclarationContext>(_localctx);
        enterOuterAlt(_localctx, 2);
        setState(238);
        match(crsParser::REAL);
        setState(239);
        match(crsParser::ID);
        setState(244);
        _errHandler->sync(this);
        _la = _input->LA(1);
        while (_la == crsParser::COMMA) {
          setState(240);
          match(crsParser::COMMA);
          setState(241);
          match(crsParser::ID);
          setState(246);
          _errHandler->sync(this);
          _la = _input->LA(1);
        }
        break;
      }

    default:
      throw NoViableAltException(this);
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- Declare_assignContext ------------------------------------------------------------------

crsParser::Declare_assignContext::Declare_assignContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}


size_t crsParser::Declare_assignContext::getRuleIndex() const {
  return crsParser::RuleDeclare_assign;
}

void crsParser::Declare_assignContext::copyFrom(Declare_assignContext *ctx) {
  ParserRuleContext::copyFrom(ctx);
}

//----------------- RealDeclareAssignContext ------------------------------------------------------------------

tree::TerminalNode* crsParser::RealDeclareAssignContext::REAL() {
  return getToken(crsParser::REAL, 0);
}

tree::TerminalNode* crsParser::RealDeclareAssignContext::COLON() {
  return getToken(crsParser::COLON, 0);
}

std::vector<tree::TerminalNode *> crsParser::RealDeclareAssignContext::ID() {
  return getTokens(crsParser::ID);
}

tree::TerminalNode* crsParser::RealDeclareAssignContext::ID(size_t i) {
  return getToken(crsParser::ID, i);
}

std::vector<tree::TerminalNode *> crsParser::RealDeclareAssignContext::EQUALS() {
  return getTokens(crsParser::EQUALS);
}

tree::TerminalNode* crsParser::RealDeclareAssignContext::EQUALS(size_t i) {
  return getToken(crsParser::EQUALS, i);
}

std::vector<crsParser::ExprContext *> crsParser::RealDeclareAssignContext::expr() {
  return getRuleContexts<crsParser::ExprContext>();
}

crsParser::ExprContext* crsParser::RealDeclareAssignContext::expr(size_t i) {
  return getRuleContext<crsParser::ExprContext>(i);
}

std::vector<tree::TerminalNode *> crsParser::RealDeclareAssignContext::COMMA() {
  return getTokens(crsParser::COMMA);
}

tree::TerminalNode* crsParser::RealDeclareAssignContext::COMMA(size_t i) {
  return getToken(crsParser::COMMA, i);
}

crsParser::RealDeclareAssignContext::RealDeclareAssignContext(Declare_assignContext *ctx) { copyFrom(ctx); }

void crsParser::RealDeclareAssignContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterRealDeclareAssign(this);
}
void crsParser::RealDeclareAssignContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitRealDeclareAssign(this);
}

std::any crsParser::RealDeclareAssignContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitRealDeclareAssign(this);
  else
    return visitor->visitChildren(this);
}
//----------------- IntDeclareAssignContext ------------------------------------------------------------------

tree::TerminalNode* crsParser::IntDeclareAssignContext::INT() {
  return getToken(crsParser::INT, 0);
}

tree::TerminalNode* crsParser::IntDeclareAssignContext::COLON() {
  return getToken(crsParser::COLON, 0);
}

std::vector<tree::TerminalNode *> crsParser::IntDeclareAssignContext::ID() {
  return getTokens(crsParser::ID);
}

tree::TerminalNode* crsParser::IntDeclareAssignContext::ID(size_t i) {
  return getToken(crsParser::ID, i);
}

std::vector<tree::TerminalNode *> crsParser::IntDeclareAssignContext::EQUALS() {
  return getTokens(crsParser::EQUALS);
}

tree::TerminalNode* crsParser::IntDeclareAssignContext::EQUALS(size_t i) {
  return getToken(crsParser::EQUALS, i);
}

std::vector<crsParser::ExprContext *> crsParser::IntDeclareAssignContext::expr() {
  return getRuleContexts<crsParser::ExprContext>();
}

crsParser::ExprContext* crsParser::IntDeclareAssignContext::expr(size_t i) {
  return getRuleContext<crsParser::ExprContext>(i);
}

std::vector<tree::TerminalNode *> crsParser::IntDeclareAssignContext::COMMA() {
  return getTokens(crsParser::COMMA);
}

tree::TerminalNode* crsParser::IntDeclareAssignContext::COMMA(size_t i) {
  return getToken(crsParser::COMMA, i);
}

crsParser::IntDeclareAssignContext::IntDeclareAssignContext(Declare_assignContext *ctx) { copyFrom(ctx); }

void crsParser::IntDeclareAssignContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterIntDeclareAssign(this);
}
void crsParser::IntDeclareAssignContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitIntDeclareAssign(this);
}

std::any crsParser::IntDeclareAssignContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitIntDeclareAssign(this);
  else
    return visitor->visitChildren(this);
}
crsParser::Declare_assignContext* crsParser::declare_assign() {
  Declare_assignContext *_localctx = _tracker.createInstance<Declare_assignContext>(_ctx, getState());
  enterRule(_localctx, 36, crsParser::RuleDeclare_assign);
  size_t _la = 0;

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    setState(277);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::REAL: {
        _localctx = _tracker.createInstance<crsParser::RealDeclareAssignContext>(_localctx);
        enterOuterAlt(_localctx, 1);
        setState(249);
        match(crsParser::REAL);
        setState(250);
        match(crsParser::COLON);
        setState(251);
        match(crsParser::ID);
        setState(252);
        match(crsParser::EQUALS);
        setState(253);
        expr(0);
        setState(260);
        _errHandler->sync(this);
        _la = _input->LA(1);
        while (_la == crsParser::COMMA) {
          setState(254);
          match(crsParser::COMMA);
          setState(255);
          match(crsParser::ID);
          setState(256);
          match(crsParser::EQUALS);
          setState(257);
          expr(0);
          setState(262);
          _errHandler->sync(this);
          _la = _input->LA(1);
        }
        break;
      }

      case crsParser::INT: {
        _localctx = _tracker.createInstance<crsParser::IntDeclareAssignContext>(_localctx);
        enterOuterAlt(_localctx, 2);
        setState(263);
        match(crsParser::INT);
        setState(264);
        match(crsParser::COLON);
        setState(265);
        match(crsParser::ID);
        setState(266);
        match(crsParser::EQUALS);
        setState(267);
        expr(0);
        setState(274);
        _errHandler->sync(this);
        _la = _input->LA(1);
        while (_la == crsParser::COMMA) {
          setState(268);
          match(crsParser::COMMA);
          setState(269);
          match(crsParser::ID);
          setState(270);
          match(crsParser::EQUALS);
          setState(271);
          expr(0);
          setState(276);
          _errHandler->sync(this);
          _la = _input->LA(1);
        }
        break;
      }

    default:
      throw NoViableAltException(this);
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- Model_declareContext ------------------------------------------------------------------

crsParser::Model_declareContext::Model_declareContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

tree::TerminalNode* crsParser::Model_declareContext::MODEL() {
  return getToken(crsParser::MODEL, 0);
}

std::vector<tree::TerminalNode *> crsParser::Model_declareContext::ID() {
  return getTokens(crsParser::ID);
}

tree::TerminalNode* crsParser::Model_declareContext::ID(size_t i) {
  return getToken(crsParser::ID, i);
}

tree::TerminalNode* crsParser::Model_declareContext::RIGHT_SQB() {
  return getToken(crsParser::RIGHT_SQB, 0);
}

std::vector<tree::TerminalNode *> crsParser::Model_declareContext::COLON() {
  return getTokens(crsParser::COLON);
}

tree::TerminalNode* crsParser::Model_declareContext::COLON(size_t i) {
  return getToken(crsParser::COLON, i);
}

tree::TerminalNode* crsParser::Model_declareContext::LEFT_SQB() {
  return getToken(crsParser::LEFT_SQB, 0);
}

crsParser::Model_bodyContext* crsParser::Model_declareContext::model_body() {
  return getRuleContext<crsParser::Model_bodyContext>(0);
}

tree::TerminalNode* crsParser::Model_declareContext::END() {
  return getToken(crsParser::END, 0);
}

std::vector<tree::TerminalNode *> crsParser::Model_declareContext::INT() {
  return getTokens(crsParser::INT);
}

tree::TerminalNode* crsParser::Model_declareContext::INT(size_t i) {
  return getToken(crsParser::INT, i);
}

std::vector<tree::TerminalNode *> crsParser::Model_declareContext::REAL() {
  return getTokens(crsParser::REAL);
}

tree::TerminalNode* crsParser::Model_declareContext::REAL(size_t i) {
  return getToken(crsParser::REAL, i);
}

std::vector<tree::TerminalNode *> crsParser::Model_declareContext::POINT() {
  return getTokens(crsParser::POINT);
}

tree::TerminalNode* crsParser::Model_declareContext::POINT(size_t i) {
  return getToken(crsParser::POINT, i);
}

std::vector<tree::TerminalNode *> crsParser::Model_declareContext::COMMA() {
  return getTokens(crsParser::COMMA);
}

tree::TerminalNode* crsParser::Model_declareContext::COMMA(size_t i) {
  return getToken(crsParser::COMMA, i);
}


size_t crsParser::Model_declareContext::getRuleIndex() const {
  return crsParser::RuleModel_declare;
}

void crsParser::Model_declareContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterModel_declare(this);
}

void crsParser::Model_declareContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitModel_declare(this);
}


std::any crsParser::Model_declareContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitModel_declare(this);
  else
    return visitor->visitChildren(this);
}

crsParser::Model_declareContext* crsParser::model_declare() {
  Model_declareContext *_localctx = _tracker.createInstance<Model_declareContext>(_ctx, getState());
  enterRule(_localctx, 38, crsParser::RuleModel_declare);
  size_t _la = 0;

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    enterOuterAlt(_localctx, 1);
    setState(279);
    match(crsParser::MODEL);
    setState(280);
    match(crsParser::ID);
    setState(281);
    match(crsParser::RIGHT_SQB);
    setState(282);
    antlrcpp::downCast<Model_declareContext *>(_localctx)->dataType = _input->LT(1);
    _la = _input->LA(1);
    if (!((((_la & ~ 0x3fULL) == 0) &&
      ((1ULL << _la) & 458752) != 0))) {
      antlrcpp::downCast<Model_declareContext *>(_localctx)->dataType = _errHandler->recoverInline(this);
    }
    else {
      _errHandler->reportMatch(this);
      consume();
    }
    setState(283);
    match(crsParser::COLON);
    setState(284);
    match(crsParser::ID);
    setState(291);
    _errHandler->sync(this);
    _la = _input->LA(1);
    while (_la == crsParser::COMMA) {
      setState(285);
      match(crsParser::COMMA);
      setState(286);
      antlrcpp::downCast<Model_declareContext *>(_localctx)->dataType = _input->LT(1);
      _la = _input->LA(1);
      if (!((((_la & ~ 0x3fULL) == 0) &&
        ((1ULL << _la) & 458752) != 0))) {
        antlrcpp::downCast<Model_declareContext *>(_localctx)->dataType = _errHandler->recoverInline(this);
      }
      else {
        _errHandler->reportMatch(this);
        consume();
      }
      setState(287);
      match(crsParser::COLON);
      setState(288);
      match(crsParser::ID);
      setState(293);
      _errHandler->sync(this);
      _la = _input->LA(1);
    }
    setState(294);
    match(crsParser::LEFT_SQB);
    setState(295);
    match(crsParser::COLON);
    setState(296);
    model_body();
    setState(297);
    match(crsParser::END);
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- Model_bodyContext ------------------------------------------------------------------

crsParser::Model_bodyContext::Model_bodyContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

std::vector<crsParser::InstanceContext *> crsParser::Model_bodyContext::instance() {
  return getRuleContexts<crsParser::InstanceContext>();
}

crsParser::InstanceContext* crsParser::Model_bodyContext::instance(size_t i) {
  return getRuleContext<crsParser::InstanceContext>(i);
}

std::vector<tree::TerminalNode *> crsParser::Model_bodyContext::SEMI_COLON() {
  return getTokens(crsParser::SEMI_COLON);
}

tree::TerminalNode* crsParser::Model_bodyContext::SEMI_COLON(size_t i) {
  return getToken(crsParser::SEMI_COLON, i);
}


size_t crsParser::Model_bodyContext::getRuleIndex() const {
  return crsParser::RuleModel_body;
}

void crsParser::Model_bodyContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterModel_body(this);
}

void crsParser::Model_bodyContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitModel_body(this);
}


std::any crsParser::Model_bodyContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitModel_body(this);
  else
    return visitor->visitChildren(this);
}

crsParser::Model_bodyContext* crsParser::model_body() {
  Model_bodyContext *_localctx = _tracker.createInstance<Model_bodyContext>(_ctx, getState());
  enterRule(_localctx, 40, crsParser::RuleModel_body);
  size_t _la = 0;

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    enterOuterAlt(_localctx, 1);
    setState(304);
    _errHandler->sync(this);
    _la = _input->LA(1);
    while ((((_la & ~ 0x3fULL) == 0) &&
      ((1ULL << _la) & 30) != 0)) {
      setState(299);
      instance();
      setState(300);
      match(crsParser::SEMI_COLON);
      setState(306);
      _errHandler->sync(this);
      _la = _input->LA(1);
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- Model_modifierContext ------------------------------------------------------------------

crsParser::Model_modifierContext::Model_modifierContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

std::vector<tree::TerminalNode *> crsParser::Model_modifierContext::FLIP() {
  return getTokens(crsParser::FLIP);
}

tree::TerminalNode* crsParser::Model_modifierContext::FLIP(size_t i) {
  return getToken(crsParser::FLIP, i);
}

std::vector<tree::TerminalNode *> crsParser::Model_modifierContext::VERTICAL() {
  return getTokens(crsParser::VERTICAL);
}

tree::TerminalNode* crsParser::Model_modifierContext::VERTICAL(size_t i) {
  return getToken(crsParser::VERTICAL, i);
}

std::vector<tree::TerminalNode *> crsParser::Model_modifierContext::HORIZONTAL() {
  return getTokens(crsParser::HORIZONTAL);
}

tree::TerminalNode* crsParser::Model_modifierContext::HORIZONTAL(size_t i) {
  return getToken(crsParser::HORIZONTAL, i);
}

std::vector<tree::TerminalNode *> crsParser::Model_modifierContext::COMMA() {
  return getTokens(crsParser::COMMA);
}

tree::TerminalNode* crsParser::Model_modifierContext::COMMA(size_t i) {
  return getToken(crsParser::COMMA, i);
}


size_t crsParser::Model_modifierContext::getRuleIndex() const {
  return crsParser::RuleModel_modifier;
}

void crsParser::Model_modifierContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterModel_modifier(this);
}

void crsParser::Model_modifierContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitModel_modifier(this);
}


std::any crsParser::Model_modifierContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitModel_modifier(this);
  else
    return visitor->visitChildren(this);
}

crsParser::Model_modifierContext* crsParser::model_modifier() {
  Model_modifierContext *_localctx = _tracker.createInstance<Model_modifierContext>(_ctx, getState());
  enterRule(_localctx, 42, crsParser::RuleModel_modifier);
  size_t _la = 0;

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    enterOuterAlt(_localctx, 1);
    setState(307);
    _la = _input->LA(1);
    if (!(_la == crsParser::VERTICAL

    || _la == crsParser::HORIZONTAL)) {
    _errHandler->recoverInline(this);
    }
    else {
      _errHandler->reportMatch(this);
      consume();
    }
    setState(308);
    match(crsParser::FLIP);
    setState(314);
    _errHandler->sync(this);
    _la = _input->LA(1);
    while (_la == crsParser::COMMA) {
      setState(309);
      match(crsParser::COMMA);
      setState(310);
      _la = _input->LA(1);
      if (!(_la == crsParser::VERTICAL

      || _la == crsParser::HORIZONTAL)) {
      _errHandler->recoverInline(this);
      }
      else {
        _errHandler->reportMatch(this);
        consume();
      }
      setState(311);
      match(crsParser::FLIP);
      setState(316);
      _errHandler->sync(this);
      _la = _input->LA(1);
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- ValContext ------------------------------------------------------------------

crsParser::ValContext::ValContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

crsParser::ExprContext* crsParser::ValContext::expr() {
  return getRuleContext<crsParser::ExprContext>(0);
}

crsParser::PointExprContext* crsParser::ValContext::pointExpr() {
  return getRuleContext<crsParser::PointExprContext>(0);
}


size_t crsParser::ValContext::getRuleIndex() const {
  return crsParser::RuleVal;
}

void crsParser::ValContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterVal(this);
}

void crsParser::ValContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitVal(this);
}


std::any crsParser::ValContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitVal(this);
  else
    return visitor->visitChildren(this);
}

crsParser::ValContext* crsParser::val() {
  ValContext *_localctx = _tracker.createInstance<ValContext>(_ctx, getState());
  enterRule(_localctx, 44, crsParser::RuleVal);

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    setState(319);
    _errHandler->sync(this);
    switch (getInterpreter<atn::ParserATNSimulator>()->adaptivePredict(_input, 27, _ctx)) {
    case 1: {
      enterOuterAlt(_localctx, 1);
      setState(317);
      expr(0);
      break;
    }

    case 2: {
      enterOuterAlt(_localctx, 2);
      setState(318);
      pointExpr();
      break;
    }

    default:
      break;
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

//----------------- Model_assign_valuesContext ------------------------------------------------------------------

crsParser::Model_assign_valuesContext::Model_assign_valuesContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

std::vector<tree::TerminalNode *> crsParser::Model_assign_valuesContext::ID() {
  return getTokens(crsParser::ID);
}

tree::TerminalNode* crsParser::Model_assign_valuesContext::ID(size_t i) {
  return getToken(crsParser::ID, i);
}

tree::TerminalNode* crsParser::Model_assign_valuesContext::COLON() {
  return getToken(crsParser::COLON, 0);
}

std::vector<tree::TerminalNode *> crsParser::Model_assign_valuesContext::EQUALS() {
  return getTokens(crsParser::EQUALS);
}

tree::TerminalNode* crsParser::Model_assign_valuesContext::EQUALS(size_t i) {
  return getToken(crsParser::EQUALS, i);
}

std::vector<crsParser::ValContext *> crsParser::Model_assign_valuesContext::val() {
  return getRuleContexts<crsParser::ValContext>();
}

crsParser::ValContext* crsParser::Model_assign_valuesContext::val(size_t i) {
  return getRuleContext<crsParser::ValContext>(i);
}

tree::TerminalNode* crsParser::Model_assign_valuesContext::COMMA() {
  return getToken(crsParser::COMMA, 0);
}

crsParser::Model_modifierContext* crsParser::Model_assign_valuesContext::model_modifier() {
  return getRuleContext<crsParser::Model_modifierContext>(0);
}


size_t crsParser::Model_assign_valuesContext::getRuleIndex() const {
  return crsParser::RuleModel_assign_values;
}

void crsParser::Model_assign_valuesContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterModel_assign_values(this);
}

void crsParser::Model_assign_valuesContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitModel_assign_values(this);
}


std::any crsParser::Model_assign_valuesContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitModel_assign_values(this);
  else
    return visitor->visitChildren(this);
}

crsParser::Model_assign_valuesContext* crsParser::model_assign_values() {
  Model_assign_valuesContext *_localctx = _tracker.createInstance<Model_assign_valuesContext>(_ctx, getState());
  enterRule(_localctx, 46, crsParser::RuleModel_assign_values);
  size_t _la = 0;

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    size_t alt;
    enterOuterAlt(_localctx, 1);
    setState(321);
    match(crsParser::ID);
    setState(322);
    match(crsParser::COLON);
    setState(323);
    match(crsParser::ID);
    setState(324);
    match(crsParser::EQUALS);
    setState(325);
    val();
    setState(331);
    _errHandler->sync(this);
    alt = getInterpreter<atn::ParserATNSimulator>()->adaptivePredict(_input, 28, _ctx);
    while (alt != 2 && alt != atn::ATN::INVALID_ALT_NUMBER) {
      if (alt == 1) {
        setState(326);
        match(crsParser::ID);
        setState(327);
        match(crsParser::EQUALS);
        setState(328);
        val(); 
      }
      setState(333);
      _errHandler->sync(this);
      alt = getInterpreter<atn::ParserATNSimulator>()->adaptivePredict(_input, 28, _ctx);
    }
    setState(336);
    _errHandler->sync(this);

    _la = _input->LA(1);
    if (_la == crsParser::COMMA) {
      setState(334);
      match(crsParser::COMMA);
      setState(335);
      model_modifier();
    }
   
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }

  return _localctx;
}

bool crsParser::sempred(RuleContext *context, size_t ruleIndex, size_t predicateIndex) {
  switch (ruleIndex) {
    case 4: return exprSempred(antlrcpp::downCast<ExprContext *>(context), predicateIndex);

  default:
    break;
  }
  return true;
}

bool crsParser::exprSempred(ExprContext *_localctx, size_t predicateIndex) {
  switch (predicateIndex) {
    case 0: return precpred(_ctx, 5);

  default:
    break;
  }
  return true;
}

void crsParser::initialize() {
#if ANTLR4_USE_THREAD_LOCAL_CACHE
  crsparserParserInitialize();
#else
  ::antlr4::internal::call_once(crsparserParserOnceFlag, crsparserParserInitialize);
#endif
}
