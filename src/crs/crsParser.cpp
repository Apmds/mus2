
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
      "program", "line", "command", "expr", "cornerExpr", "cornerArgs", 
      "argumentOfInstance", "instance", "argumentOfBeacon", "instanceBeacon", 
      "argumentOfSpot", "instanceSpot", "argumentOfTarget", "instanceTarget", 
      "argumentOfWall", "instanceWall", "assignment", "declaration", "declare_assign"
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
  	4,1,29,274,2,0,7,0,2,1,7,1,2,2,7,2,2,3,7,3,2,4,7,4,2,5,7,5,2,6,7,6,2,
  	7,7,7,2,8,7,8,2,9,7,9,2,10,7,10,2,11,7,11,2,12,7,12,2,13,7,13,2,14,7,
  	14,2,15,7,15,2,16,7,16,2,17,7,17,2,18,7,18,1,0,5,0,40,8,0,10,0,12,0,43,
  	9,0,1,0,1,0,1,1,4,1,48,8,1,11,1,12,1,49,1,1,3,1,53,8,1,1,1,3,1,56,8,1,
  	1,2,1,2,1,2,1,2,1,2,1,2,3,2,64,8,2,1,2,1,2,1,3,1,3,1,3,1,3,1,3,1,3,1,
  	3,1,3,1,3,1,3,3,3,78,8,3,1,3,1,3,3,3,82,8,3,1,3,1,3,3,3,86,8,3,1,3,1,
  	3,1,3,5,3,91,8,3,10,3,12,3,94,9,3,1,4,3,4,97,8,4,1,4,1,4,1,4,1,4,1,4,
  	1,4,1,5,1,5,1,5,5,5,108,8,5,10,5,12,5,111,9,5,1,6,1,6,1,7,1,7,1,7,1,7,
  	3,7,119,8,7,1,8,1,8,1,8,1,8,1,8,1,8,1,8,1,8,1,8,1,8,1,8,1,8,1,8,1,8,1,
  	8,1,8,3,8,137,8,8,1,9,1,9,1,9,1,9,1,10,1,10,1,10,1,10,1,10,1,10,1,10,
  	1,10,1,10,1,10,1,10,1,10,1,10,1,10,1,10,1,10,1,10,1,10,3,10,161,8,10,
  	1,11,1,11,1,11,1,11,1,12,1,12,1,12,1,12,1,12,1,12,1,12,1,12,1,12,1,12,
  	1,12,1,12,1,12,1,12,1,12,1,12,1,12,3,12,184,8,12,1,13,1,13,1,13,1,13,
  	1,14,1,14,1,14,1,14,1,14,1,14,1,14,1,14,1,14,1,14,1,14,1,14,1,14,1,14,
  	1,14,1,14,3,14,206,8,14,1,15,1,15,1,15,1,15,1,16,1,16,1,16,1,16,1,16,
  	1,16,1,16,5,16,219,8,16,10,16,12,16,222,9,16,1,17,1,17,1,17,1,17,5,17,
  	228,8,17,10,17,12,17,231,9,17,1,17,1,17,1,17,1,17,5,17,237,8,17,10,17,
  	12,17,240,9,17,3,17,242,8,17,1,18,1,18,1,18,1,18,1,18,1,18,1,18,1,18,
  	1,18,5,18,253,8,18,10,18,12,18,256,9,18,1,18,1,18,1,18,1,18,1,18,1,18,
  	1,18,1,18,1,18,5,18,267,8,18,10,18,12,18,270,9,18,3,18,272,8,18,1,18,
  	0,1,6,19,0,2,4,6,8,10,12,14,16,18,20,22,24,26,28,30,32,34,36,0,3,1,0,
  	16,17,1,0,14,15,1,0,5,10,286,0,41,1,0,0,0,2,55,1,0,0,0,4,63,1,0,0,0,6,
  	85,1,0,0,0,8,96,1,0,0,0,10,104,1,0,0,0,12,112,1,0,0,0,14,118,1,0,0,0,
  	16,136,1,0,0,0,18,138,1,0,0,0,20,160,1,0,0,0,22,162,1,0,0,0,24,183,1,
  	0,0,0,26,185,1,0,0,0,28,205,1,0,0,0,30,207,1,0,0,0,32,211,1,0,0,0,34,
  	241,1,0,0,0,36,271,1,0,0,0,38,40,3,2,1,0,39,38,1,0,0,0,40,43,1,0,0,0,
  	41,39,1,0,0,0,41,42,1,0,0,0,42,44,1,0,0,0,43,41,1,0,0,0,44,45,5,0,0,1,
  	45,1,1,0,0,0,46,48,3,4,2,0,47,46,1,0,0,0,48,49,1,0,0,0,49,47,1,0,0,0,
  	49,50,1,0,0,0,50,52,1,0,0,0,51,53,5,27,0,0,52,51,1,0,0,0,52,53,1,0,0,
  	0,53,56,1,0,0,0,54,56,5,27,0,0,55,47,1,0,0,0,55,54,1,0,0,0,56,3,1,0,0,
  	0,57,64,3,6,3,0,58,64,3,14,7,0,59,64,3,32,16,0,60,64,3,34,17,0,61,64,
  	3,36,18,0,62,64,1,0,0,0,63,57,1,0,0,0,63,58,1,0,0,0,63,59,1,0,0,0,63,
  	60,1,0,0,0,63,61,1,0,0,0,63,62,1,0,0,0,64,65,1,0,0,0,65,66,5,23,0,0,66,
  	5,1,0,0,0,67,68,6,3,-1,0,68,69,5,20,0,0,69,70,3,6,3,0,70,71,5,22,0,0,
  	71,72,3,6,3,0,72,73,5,21,0,0,73,86,1,0,0,0,74,75,7,0,0,0,75,86,3,6,3,
  	5,76,78,7,1,0,0,77,76,1,0,0,0,77,78,1,0,0,0,78,79,1,0,0,0,79,86,5,24,
  	0,0,80,82,7,1,0,0,81,80,1,0,0,0,81,82,1,0,0,0,82,83,1,0,0,0,83,86,5,25,
  	0,0,84,86,5,13,0,0,85,67,1,0,0,0,85,74,1,0,0,0,85,77,1,0,0,0,85,81,1,
  	0,0,0,85,84,1,0,0,0,86,92,1,0,0,0,87,88,10,4,0,0,88,89,7,1,0,0,89,91,
  	3,6,3,5,90,87,1,0,0,0,91,94,1,0,0,0,92,90,1,0,0,0,92,93,1,0,0,0,93,7,
  	1,0,0,0,94,92,1,0,0,0,95,97,7,0,0,0,96,95,1,0,0,0,96,97,1,0,0,0,97,98,
  	1,0,0,0,98,99,5,20,0,0,99,100,3,6,3,0,100,101,5,22,0,0,101,102,3,6,3,
  	0,102,103,5,21,0,0,103,9,1,0,0,0,104,109,3,8,4,0,105,106,5,15,0,0,106,
  	108,3,8,4,0,107,105,1,0,0,0,108,111,1,0,0,0,109,107,1,0,0,0,109,110,1,
  	0,0,0,110,11,1,0,0,0,111,109,1,0,0,0,112,113,7,2,0,0,113,13,1,0,0,0,114,
  	119,3,18,9,0,115,119,3,30,15,0,116,119,3,22,11,0,117,119,3,26,13,0,118,
  	114,1,0,0,0,118,115,1,0,0,0,118,116,1,0,0,0,118,117,1,0,0,0,119,15,1,
  	0,0,0,120,121,5,5,0,0,121,122,5,19,0,0,122,123,3,6,3,0,123,124,5,22,0,
  	0,124,125,5,6,0,0,125,126,5,19,0,0,126,127,3,6,3,0,127,137,1,0,0,0,128,
  	129,5,6,0,0,129,130,5,19,0,0,130,131,3,6,3,0,131,132,5,22,0,0,132,133,
  	5,5,0,0,133,134,5,19,0,0,134,135,3,6,3,0,135,137,1,0,0,0,136,120,1,0,
  	0,0,136,128,1,0,0,0,137,17,1,0,0,0,138,139,5,1,0,0,139,140,5,18,0,0,140,
  	141,3,16,8,0,141,19,1,0,0,0,142,143,5,5,0,0,143,144,5,19,0,0,144,145,
  	3,6,3,0,145,146,5,22,0,0,146,147,5,8,0,0,147,148,5,19,0,0,148,149,3,6,
  	3,0,149,150,5,9,0,0,150,161,1,0,0,0,151,152,5,8,0,0,152,153,5,19,0,0,
  	153,154,3,6,3,0,154,155,5,9,0,0,155,156,5,22,0,0,156,157,5,5,0,0,157,
  	158,5,19,0,0,158,159,3,6,3,0,159,161,1,0,0,0,160,142,1,0,0,0,160,151,
  	1,0,0,0,161,21,1,0,0,0,162,163,5,2,0,0,163,164,5,18,0,0,164,165,3,20,
  	10,0,165,23,1,0,0,0,166,167,5,5,0,0,167,168,5,19,0,0,168,169,3,6,3,0,
  	169,170,5,22,0,0,170,171,5,7,0,0,171,172,5,19,0,0,172,173,3,6,3,0,173,
  	184,1,0,0,0,174,175,5,7,0,0,175,176,5,19,0,0,176,177,3,6,3,0,177,178,
  	5,9,0,0,178,179,5,22,0,0,179,180,5,5,0,0,180,181,5,19,0,0,181,182,3,6,
  	3,0,182,184,1,0,0,0,183,166,1,0,0,0,183,174,1,0,0,0,184,25,1,0,0,0,185,
  	186,5,4,0,0,186,187,5,18,0,0,187,188,3,24,12,0,188,27,1,0,0,0,189,190,
  	5,6,0,0,190,191,5,19,0,0,191,192,3,6,3,0,192,193,5,22,0,0,193,194,5,10,
  	0,0,194,195,5,19,0,0,195,196,3,10,5,0,196,206,1,0,0,0,197,198,5,10,0,
  	0,198,199,5,19,0,0,199,200,3,10,5,0,200,201,5,22,0,0,201,202,5,6,0,0,
  	202,203,5,19,0,0,203,204,3,6,3,0,204,206,1,0,0,0,205,189,1,0,0,0,205,
  	197,1,0,0,0,206,29,1,0,0,0,207,208,5,3,0,0,208,209,5,18,0,0,209,210,3,
  	28,14,0,210,31,1,0,0,0,211,212,5,13,0,0,212,213,5,19,0,0,213,220,3,6,
  	3,0,214,215,5,22,0,0,215,216,5,13,0,0,216,217,5,19,0,0,217,219,3,6,3,
  	0,218,214,1,0,0,0,219,222,1,0,0,0,220,218,1,0,0,0,220,221,1,0,0,0,221,
  	33,1,0,0,0,222,220,1,0,0,0,223,224,5,12,0,0,224,229,5,13,0,0,225,226,
  	5,22,0,0,226,228,5,13,0,0,227,225,1,0,0,0,228,231,1,0,0,0,229,227,1,0,
  	0,0,229,230,1,0,0,0,230,242,1,0,0,0,231,229,1,0,0,0,232,233,5,11,0,0,
  	233,238,5,13,0,0,234,235,5,22,0,0,235,237,5,13,0,0,236,234,1,0,0,0,237,
  	240,1,0,0,0,238,236,1,0,0,0,238,239,1,0,0,0,239,242,1,0,0,0,240,238,1,
  	0,0,0,241,223,1,0,0,0,241,232,1,0,0,0,242,35,1,0,0,0,243,244,5,11,0,0,
  	244,245,5,18,0,0,245,246,5,13,0,0,246,247,5,19,0,0,247,254,3,6,3,0,248,
  	249,5,22,0,0,249,250,5,13,0,0,250,251,5,19,0,0,251,253,3,6,3,0,252,248,
  	1,0,0,0,253,256,1,0,0,0,254,252,1,0,0,0,254,255,1,0,0,0,255,272,1,0,0,
  	0,256,254,1,0,0,0,257,258,5,12,0,0,258,259,5,18,0,0,259,260,5,13,0,0,
  	260,261,5,19,0,0,261,268,3,6,3,0,262,263,5,22,0,0,263,264,5,13,0,0,264,
  	265,5,19,0,0,265,267,3,6,3,0,266,262,1,0,0,0,267,270,1,0,0,0,268,266,
  	1,0,0,0,268,269,1,0,0,0,269,272,1,0,0,0,270,268,1,0,0,0,271,243,1,0,0,
  	0,271,257,1,0,0,0,272,37,1,0,0,0,23,41,49,52,55,63,77,81,85,92,96,109,
  	118,136,160,183,205,220,229,238,241,254,268,271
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
    setState(41);
    _errHandler->sync(this);
    _la = _input->LA(1);
    while ((((_la & ~ 0x3fULL) == 0) &&
      ((1ULL << _la) & 194246686) != 0)) {
      setState(38);
      line();
      setState(43);
      _errHandler->sync(this);
      _la = _input->LA(1);
    }
    setState(44);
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

std::vector<crsParser::CommandContext *> crsParser::LineContext::command() {
  return getRuleContexts<crsParser::CommandContext>();
}

crsParser::CommandContext* crsParser::LineContext::command(size_t i) {
  return getRuleContext<crsParser::CommandContext>(i);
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

#if __cplusplus > 201703L
  auto onExit = finally([=, this] {
#else
  auto onExit = finally([=] {
#endif
    exitRule();
  });
  try {
    size_t alt;
    setState(55);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::BEACON:
      case crsParser::SPOT:
      case crsParser::WALL:
      case crsParser::TARGET:
      case crsParser::REAL:
      case crsParser::INT:
      case crsParser::ID:
      case crsParser::PLUS:
      case crsParser::MINUS:
      case crsParser::INCREMENT:
      case crsParser::DECREMENT:
      case crsParser::LP:
      case crsParser::SEMI_COLON:
      case crsParser::INT_NUM:
      case crsParser::REAL_NUM: {
        enterOuterAlt(_localctx, 1);
        setState(47); 
        _errHandler->sync(this);
        alt = 1;
        do {
          switch (alt) {
            case 1: {
                  setState(46);
                  command();
                  break;
                }

          default:
            throw NoViableAltException(this);
          }
          setState(49); 
          _errHandler->sync(this);
          alt = getInterpreter<atn::ParserATNSimulator>()->adaptivePredict(_input, 1, _ctx);
        } while (alt != 2 && alt != atn::ATN::INVALID_ALT_NUMBER);
        setState(52);
        _errHandler->sync(this);

        switch (getInterpreter<atn::ParserATNSimulator>()->adaptivePredict(_input, 2, _ctx)) {
        case 1: {
          setState(51);
          match(crsParser::NW);
          break;
        }

        default:
          break;
        }
        break;
      }

      case crsParser::NW: {
        enterOuterAlt(_localctx, 2);
        setState(54);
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

tree::TerminalNode* crsParser::CommandContext::SEMI_COLON() {
  return getToken(crsParser::SEMI_COLON, 0);
}

crsParser::ExprContext* crsParser::CommandContext::expr() {
  return getRuleContext<crsParser::ExprContext>(0);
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
    setState(63);
    _errHandler->sync(this);
    switch (getInterpreter<atn::ParserATNSimulator>()->adaptivePredict(_input, 4, _ctx)) {
    case 1: {
      setState(57);
      expr(0);
      break;
    }

    case 2: {
      setState(58);
      instance();
      break;
    }

    case 3: {
      setState(59);
      assignment();
      break;
    }

    case 4: {
      setState(60);
      declaration();
      break;
    }

    case 5: {
      setState(61);
      declare_assign();
      break;
    }

    case 6: {
      break;
    }

    default:
      break;
    }
    setState(65);
    match(crsParser::SEMI_COLON);
   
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
//----------------- ParenExprContext ------------------------------------------------------------------

tree::TerminalNode* crsParser::ParenExprContext::LP() {
  return getToken(crsParser::LP, 0);
}

std::vector<crsParser::ExprContext *> crsParser::ParenExprContext::expr() {
  return getRuleContexts<crsParser::ExprContext>();
}

crsParser::ExprContext* crsParser::ParenExprContext::expr(size_t i) {
  return getRuleContext<crsParser::ExprContext>(i);
}

tree::TerminalNode* crsParser::ParenExprContext::COMMA() {
  return getToken(crsParser::COMMA, 0);
}

tree::TerminalNode* crsParser::ParenExprContext::RP() {
  return getToken(crsParser::RP, 0);
}

crsParser::ParenExprContext::ParenExprContext(ExprContext *ctx) { copyFrom(ctx); }

void crsParser::ParenExprContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterParenExpr(this);
}
void crsParser::ParenExprContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitParenExpr(this);
}

std::any crsParser::ParenExprContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitParenExpr(this);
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
  size_t startState = 6;
  enterRecursionRule(_localctx, 6, crsParser::RuleExpr, precedence);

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
    setState(85);
    _errHandler->sync(this);
    switch (getInterpreter<atn::ParserATNSimulator>()->adaptivePredict(_input, 7, _ctx)) {
    case 1: {
      _localctx = _tracker.createInstance<ParenExprContext>(_localctx);
      _ctx = _localctx;
      previousContext = _localctx;

      setState(68);
      match(crsParser::LP);
      setState(69);
      expr(0);
      setState(70);
      match(crsParser::COMMA);
      setState(71);
      expr(0);
      setState(72);
      match(crsParser::RP);
      break;
    }

    case 2: {
      _localctx = _tracker.createInstance<UnaryOpsExprContext>(_localctx);
      _ctx = _localctx;
      previousContext = _localctx;
      setState(74);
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
      setState(75);
      expr(5);
      break;
    }

    case 3: {
      _localctx = _tracker.createInstance<IntExprContext>(_localctx);
      _ctx = _localctx;
      previousContext = _localctx;
      setState(77);
      _errHandler->sync(this);

      _la = _input->LA(1);
      if (_la == crsParser::PLUS

      || _la == crsParser::MINUS) {
        setState(76);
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
      setState(79);
      match(crsParser::INT_NUM);
      break;
    }

    case 4: {
      _localctx = _tracker.createInstance<RealExprContext>(_localctx);
      _ctx = _localctx;
      previousContext = _localctx;
      setState(81);
      _errHandler->sync(this);

      _la = _input->LA(1);
      if (_la == crsParser::PLUS

      || _la == crsParser::MINUS) {
        setState(80);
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
      setState(83);
      match(crsParser::REAL_NUM);
      break;
    }

    case 5: {
      _localctx = _tracker.createInstance<VariableExprContext>(_localctx);
      _ctx = _localctx;
      previousContext = _localctx;
      setState(84);
      match(crsParser::ID);
      break;
    }

    default:
      break;
    }
    _ctx->stop = _input->LT(-1);
    setState(92);
    _errHandler->sync(this);
    alt = getInterpreter<atn::ParserATNSimulator>()->adaptivePredict(_input, 8, _ctx);
    while (alt != 2 && alt != atn::ATN::INVALID_ALT_NUMBER) {
      if (alt == 1) {
        if (!_parseListeners.empty())
          triggerExitRuleEvent();
        previousContext = _localctx;
        auto newContext = _tracker.createInstance<AddSubExprContext>(_tracker.createInstance<ExprContext>(parentContext, parentState));
        _localctx = newContext;
        pushNewRecursionContext(newContext, startState, RuleExpr);
        setState(87);

        if (!(precpred(_ctx, 4))) throw FailedPredicateException(this, "precpred(_ctx, 4)");
        setState(88);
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
        setState(89);
        expr(5); 
      }
      setState(94);
      _errHandler->sync(this);
      alt = getInterpreter<atn::ParserATNSimulator>()->adaptivePredict(_input, 8, _ctx);
    }
  }
  catch (RecognitionException &e) {
    _errHandler->reportError(this, e);
    _localctx->exception = std::current_exception();
    _errHandler->recover(this, _localctx->exception);
  }
  return _localctx;
}

//----------------- CornerExprContext ------------------------------------------------------------------

crsParser::CornerExprContext::CornerExprContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

tree::TerminalNode* crsParser::CornerExprContext::LP() {
  return getToken(crsParser::LP, 0);
}

std::vector<crsParser::ExprContext *> crsParser::CornerExprContext::expr() {
  return getRuleContexts<crsParser::ExprContext>();
}

crsParser::ExprContext* crsParser::CornerExprContext::expr(size_t i) {
  return getRuleContext<crsParser::ExprContext>(i);
}

tree::TerminalNode* crsParser::CornerExprContext::COMMA() {
  return getToken(crsParser::COMMA, 0);
}

tree::TerminalNode* crsParser::CornerExprContext::RP() {
  return getToken(crsParser::RP, 0);
}

tree::TerminalNode* crsParser::CornerExprContext::INCREMENT() {
  return getToken(crsParser::INCREMENT, 0);
}

tree::TerminalNode* crsParser::CornerExprContext::DECREMENT() {
  return getToken(crsParser::DECREMENT, 0);
}


size_t crsParser::CornerExprContext::getRuleIndex() const {
  return crsParser::RuleCornerExpr;
}

void crsParser::CornerExprContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterCornerExpr(this);
}

void crsParser::CornerExprContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitCornerExpr(this);
}


std::any crsParser::CornerExprContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitCornerExpr(this);
  else
    return visitor->visitChildren(this);
}

crsParser::CornerExprContext* crsParser::cornerExpr() {
  CornerExprContext *_localctx = _tracker.createInstance<CornerExprContext>(_ctx, getState());
  enterRule(_localctx, 8, crsParser::RuleCornerExpr);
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
    setState(96);
    _errHandler->sync(this);

    _la = _input->LA(1);
    if (_la == crsParser::INCREMENT

    || _la == crsParser::DECREMENT) {
      setState(95);
      antlrcpp::downCast<CornerExprContext *>(_localctx)->op = _input->LT(1);
      _la = _input->LA(1);
      if (!(_la == crsParser::INCREMENT

      || _la == crsParser::DECREMENT)) {
        antlrcpp::downCast<CornerExprContext *>(_localctx)->op = _errHandler->recoverInline(this);
      }
      else {
        _errHandler->reportMatch(this);
        consume();
      }
    }
    setState(98);
    match(crsParser::LP);
    setState(99);
    expr(0);
    setState(100);
    match(crsParser::COMMA);
    setState(101);
    expr(0);
    setState(102);
    match(crsParser::RP);
   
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

std::vector<crsParser::CornerExprContext *> crsParser::CornerArgsContext::cornerExpr() {
  return getRuleContexts<crsParser::CornerExprContext>();
}

crsParser::CornerExprContext* crsParser::CornerArgsContext::cornerExpr(size_t i) {
  return getRuleContext<crsParser::CornerExprContext>(i);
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
  enterRule(_localctx, 10, crsParser::RuleCornerArgs);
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
    setState(104);
    cornerExpr();
    setState(109);
    _errHandler->sync(this);
    _la = _input->LA(1);
    while (_la == crsParser::MINUS) {
      setState(105);
      match(crsParser::MINUS);
      setState(106);
      cornerExpr();
      setState(111);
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

//----------------- ArgumentOfInstanceContext ------------------------------------------------------------------

crsParser::ArgumentOfInstanceContext::ArgumentOfInstanceContext(ParserRuleContext *parent, size_t invokingState)
  : ParserRuleContext(parent, invokingState) {
}

tree::TerminalNode* crsParser::ArgumentOfInstanceContext::POSITION() {
  return getToken(crsParser::POSITION, 0);
}

tree::TerminalNode* crsParser::ArgumentOfInstanceContext::HEIGHT() {
  return getToken(crsParser::HEIGHT, 0);
}

tree::TerminalNode* crsParser::ArgumentOfInstanceContext::RADIUS() {
  return getToken(crsParser::RADIUS, 0);
}

tree::TerminalNode* crsParser::ArgumentOfInstanceContext::HEADING() {
  return getToken(crsParser::HEADING, 0);
}

tree::TerminalNode* crsParser::ArgumentOfInstanceContext::DEGREES() {
  return getToken(crsParser::DEGREES, 0);
}

tree::TerminalNode* crsParser::ArgumentOfInstanceContext::CORNERS() {
  return getToken(crsParser::CORNERS, 0);
}


size_t crsParser::ArgumentOfInstanceContext::getRuleIndex() const {
  return crsParser::RuleArgumentOfInstance;
}

void crsParser::ArgumentOfInstanceContext::enterRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->enterArgumentOfInstance(this);
}

void crsParser::ArgumentOfInstanceContext::exitRule(tree::ParseTreeListener *listener) {
  auto parserListener = dynamic_cast<crsParserListener *>(listener);
  if (parserListener != nullptr)
    parserListener->exitArgumentOfInstance(this);
}


std::any crsParser::ArgumentOfInstanceContext::accept(tree::ParseTreeVisitor *visitor) {
  if (auto parserVisitor = dynamic_cast<crsParserVisitor*>(visitor))
    return parserVisitor->visitArgumentOfInstance(this);
  else
    return visitor->visitChildren(this);
}

crsParser::ArgumentOfInstanceContext* crsParser::argumentOfInstance() {
  ArgumentOfInstanceContext *_localctx = _tracker.createInstance<ArgumentOfInstanceContext>(_ctx, getState());
  enterRule(_localctx, 12, crsParser::RuleArgumentOfInstance);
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
    _la = _input->LA(1);
    if (!((((_la & ~ 0x3fULL) == 0) &&
      ((1ULL << _la) & 2016) != 0))) {
    _errHandler->recoverInline(this);
    }
    else {
      _errHandler->reportMatch(this);
      consume();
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
    setState(118);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::BEACON: {
        enterOuterAlt(_localctx, 1);
        setState(114);
        instanceBeacon();
        break;
      }

      case crsParser::WALL: {
        enterOuterAlt(_localctx, 2);
        setState(115);
        instanceWall();
        break;
      }

      case crsParser::SPOT: {
        enterOuterAlt(_localctx, 3);
        setState(116);
        instanceSpot();
        break;
      }

      case crsParser::TARGET: {
        enterOuterAlt(_localctx, 4);
        setState(117);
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

std::vector<crsParser::ExprContext *> crsParser::ArgumentOfBeaconContext::expr() {
  return getRuleContexts<crsParser::ExprContext>();
}

crsParser::ExprContext* crsParser::ArgumentOfBeaconContext::expr(size_t i) {
  return getRuleContext<crsParser::ExprContext>(i);
}

tree::TerminalNode* crsParser::ArgumentOfBeaconContext::COMMA() {
  return getToken(crsParser::COMMA, 0);
}

tree::TerminalNode* crsParser::ArgumentOfBeaconContext::HEIGHT() {
  return getToken(crsParser::HEIGHT, 0);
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
    setState(136);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::POSITION: {
        enterOuterAlt(_localctx, 1);
        setState(120);
        match(crsParser::POSITION);
        setState(121);
        match(crsParser::EQUALS);
        setState(122);
        expr(0);
        setState(123);
        match(crsParser::COMMA);
        setState(124);
        match(crsParser::HEIGHT);
        setState(125);
        match(crsParser::EQUALS);
        setState(126);
        expr(0);
        break;
      }

      case crsParser::HEIGHT: {
        enterOuterAlt(_localctx, 2);
        setState(128);
        match(crsParser::HEIGHT);
        setState(129);
        match(crsParser::EQUALS);
        setState(130);
        expr(0);
        setState(131);
        match(crsParser::COMMA);
        setState(132);
        match(crsParser::POSITION);
        setState(133);
        match(crsParser::EQUALS);
        setState(134);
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
    setState(138);
    match(crsParser::BEACON);
    setState(139);
    match(crsParser::COLON);
    setState(140);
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

std::vector<crsParser::ExprContext *> crsParser::ArgumentOfSpotContext::expr() {
  return getRuleContexts<crsParser::ExprContext>();
}

crsParser::ExprContext* crsParser::ArgumentOfSpotContext::expr(size_t i) {
  return getRuleContext<crsParser::ExprContext>(i);
}

tree::TerminalNode* crsParser::ArgumentOfSpotContext::COMMA() {
  return getToken(crsParser::COMMA, 0);
}

tree::TerminalNode* crsParser::ArgumentOfSpotContext::HEADING() {
  return getToken(crsParser::HEADING, 0);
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
    setState(160);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::POSITION: {
        enterOuterAlt(_localctx, 1);
        setState(142);
        match(crsParser::POSITION);
        setState(143);
        match(crsParser::EQUALS);
        setState(144);
        expr(0);
        setState(145);
        match(crsParser::COMMA);
        setState(146);
        match(crsParser::HEADING);
        setState(147);
        match(crsParser::EQUALS);
        setState(148);
        expr(0);
        setState(149);
        match(crsParser::DEGREES);
        break;
      }

      case crsParser::HEADING: {
        enterOuterAlt(_localctx, 2);
        setState(151);
        match(crsParser::HEADING);
        setState(152);
        match(crsParser::EQUALS);
        setState(153);
        expr(0);
        setState(154);
        match(crsParser::DEGREES);
        setState(155);
        match(crsParser::COMMA);
        setState(156);
        match(crsParser::POSITION);
        setState(157);
        match(crsParser::EQUALS);
        setState(158);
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
    setState(162);
    match(crsParser::SPOT);
    setState(163);
    match(crsParser::COLON);
    setState(164);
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

std::vector<crsParser::ExprContext *> crsParser::ArgumentOfTargetContext::expr() {
  return getRuleContexts<crsParser::ExprContext>();
}

crsParser::ExprContext* crsParser::ArgumentOfTargetContext::expr(size_t i) {
  return getRuleContext<crsParser::ExprContext>(i);
}

tree::TerminalNode* crsParser::ArgumentOfTargetContext::COMMA() {
  return getToken(crsParser::COMMA, 0);
}

tree::TerminalNode* crsParser::ArgumentOfTargetContext::RADIUS() {
  return getToken(crsParser::RADIUS, 0);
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
    setState(183);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::POSITION: {
        enterOuterAlt(_localctx, 1);
        setState(166);
        match(crsParser::POSITION);
        setState(167);
        match(crsParser::EQUALS);
        setState(168);
        expr(0);
        setState(169);
        match(crsParser::COMMA);
        setState(170);
        match(crsParser::RADIUS);
        setState(171);
        match(crsParser::EQUALS);
        setState(172);
        expr(0);
        break;
      }

      case crsParser::RADIUS: {
        enterOuterAlt(_localctx, 2);
        setState(174);
        match(crsParser::RADIUS);
        setState(175);
        match(crsParser::EQUALS);
        setState(176);
        expr(0);
        setState(177);
        match(crsParser::DEGREES);
        setState(178);
        match(crsParser::COMMA);
        setState(179);
        match(crsParser::POSITION);
        setState(180);
        match(crsParser::EQUALS);
        setState(181);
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
    setState(185);
    match(crsParser::TARGET);
    setState(186);
    match(crsParser::COLON);
    setState(187);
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
    setState(205);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::HEIGHT: {
        enterOuterAlt(_localctx, 1);
        setState(189);
        match(crsParser::HEIGHT);
        setState(190);
        match(crsParser::EQUALS);
        setState(191);
        expr(0);
        setState(192);
        match(crsParser::COMMA);
        setState(193);
        match(crsParser::CORNERS);
        setState(194);
        match(crsParser::EQUALS);
        setState(195);
        cornerArgs();
        break;
      }

      case crsParser::CORNERS: {
        enterOuterAlt(_localctx, 2);
        setState(197);
        match(crsParser::CORNERS);
        setState(198);
        match(crsParser::EQUALS);
        setState(199);
        cornerArgs();
        setState(200);
        match(crsParser::COMMA);
        setState(201);
        match(crsParser::HEIGHT);
        setState(202);
        match(crsParser::EQUALS);
        setState(203);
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
    setState(207);
    match(crsParser::WALL);
    setState(208);
    match(crsParser::COLON);
    setState(209);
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
    setState(211);
    match(crsParser::ID);
    setState(212);
    match(crsParser::EQUALS);
    setState(213);
    expr(0);
    setState(220);
    _errHandler->sync(this);
    _la = _input->LA(1);
    while (_la == crsParser::COMMA) {
      setState(214);
      match(crsParser::COMMA);
      setState(215);
      match(crsParser::ID);
      setState(216);
      match(crsParser::EQUALS);
      setState(217);
      expr(0);
      setState(222);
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
    setState(241);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::INT: {
        _localctx = _tracker.createInstance<crsParser::IntDeclarationContext>(_localctx);
        enterOuterAlt(_localctx, 1);
        setState(223);
        match(crsParser::INT);
        setState(224);
        match(crsParser::ID);
        setState(229);
        _errHandler->sync(this);
        _la = _input->LA(1);
        while (_la == crsParser::COMMA) {
          setState(225);
          match(crsParser::COMMA);
          setState(226);
          match(crsParser::ID);
          setState(231);
          _errHandler->sync(this);
          _la = _input->LA(1);
        }
        break;
      }

      case crsParser::REAL: {
        _localctx = _tracker.createInstance<crsParser::RealDeclarationContext>(_localctx);
        enterOuterAlt(_localctx, 2);
        setState(232);
        match(crsParser::REAL);
        setState(233);
        match(crsParser::ID);
        setState(238);
        _errHandler->sync(this);
        _la = _input->LA(1);
        while (_la == crsParser::COMMA) {
          setState(234);
          match(crsParser::COMMA);
          setState(235);
          match(crsParser::ID);
          setState(240);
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
    setState(271);
    _errHandler->sync(this);
    switch (_input->LA(1)) {
      case crsParser::REAL: {
        _localctx = _tracker.createInstance<crsParser::RealDeclareAssignContext>(_localctx);
        enterOuterAlt(_localctx, 1);
        setState(243);
        match(crsParser::REAL);
        setState(244);
        match(crsParser::COLON);
        setState(245);
        match(crsParser::ID);
        setState(246);
        match(crsParser::EQUALS);
        setState(247);
        expr(0);
        setState(254);
        _errHandler->sync(this);
        _la = _input->LA(1);
        while (_la == crsParser::COMMA) {
          setState(248);
          match(crsParser::COMMA);
          setState(249);
          match(crsParser::ID);
          setState(250);
          match(crsParser::EQUALS);
          setState(251);
          expr(0);
          setState(256);
          _errHandler->sync(this);
          _la = _input->LA(1);
        }
        break;
      }

      case crsParser::INT: {
        _localctx = _tracker.createInstance<crsParser::IntDeclareAssignContext>(_localctx);
        enterOuterAlt(_localctx, 2);
        setState(257);
        match(crsParser::INT);
        setState(258);
        match(crsParser::COLON);
        setState(259);
        match(crsParser::ID);
        setState(260);
        match(crsParser::EQUALS);
        setState(261);
        expr(0);
        setState(268);
        _errHandler->sync(this);
        _la = _input->LA(1);
        while (_la == crsParser::COMMA) {
          setState(262);
          match(crsParser::COMMA);
          setState(263);
          match(crsParser::ID);
          setState(264);
          match(crsParser::EQUALS);
          setState(265);
          expr(0);
          setState(270);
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

bool crsParser::sempred(RuleContext *context, size_t ruleIndex, size_t predicateIndex) {
  switch (ruleIndex) {
    case 3: return exprSempred(antlrcpp::downCast<ExprContext *>(context), predicateIndex);

  default:
    break;
  }
  return true;
}

bool crsParser::exprSempred(ExprContext *_localctx, size_t predicateIndex) {
  switch (predicateIndex) {
    case 0: return precpred(_ctx, 4);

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
