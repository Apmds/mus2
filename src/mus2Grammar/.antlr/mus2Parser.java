// Generated from /home/alex/Desktop/Uni/C/Projeto/comp2425-mus2-a1/src/mus2Grammar/mus2Parser.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class mus2Parser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		XML=1, EXPORT=2, LOAD=3, READ=4, OUTPUT=5, AGENT=6, TO=7, END=8, COLON=9, 
		SEMICOLON=10, RUN=11, CONNECT=12, WITH=13, PRINT=14, VAR=15, CONST=16, 
		COMMA=17, BEHAVIOR=18, WAIT=19, ROTATE=20, LEFT=21, RIGHT=22, AT=23, TURN=24, 
		FINISH=25, VISITING=26, RETURNING=27, LED=28, SPEED=29, STOP=30, INPUT=31, 
		COMPASS=32, SENSE=33, BEACON=34, COUNT=35, TWIST=36, ALIAS=37, WHILE=38, 
		IF=39, ELSE=40, FOREACH=41, IN=42, TARGET=43, WALL=44, FLOOR=45, GPS=46, 
		INFRARED=47, BUMPER=48, DEGREES=49, LP=50, RP=51, LPR=52, RPR=53, ON=54, 
		OFF=55, ANGLE=56, REAL=57, INTEGER=58, STRING=59, SCENE=60, BOOLEAN=61, 
		POINT=62, POSE=63, LISTOF=64, ADD=65, SUB=66, MUL=67, DIV=68, EQUALS=69, 
		ASSIGNOP=70, PLUSPLUS=71, MINUSMINUS=72, MOD=73, DOT=74, DISTANCE=75, 
		ATAN=76, SHIFTLEFT=77, SHIFTRIGHT=78, BITWISEAND=79, BITWISEXOR=80, BITWISEOR=81, 
		LOGICALAND=82, LOGICALOR=83, BOOLEANDIFFERENT=84, LESSTHAN=85, LESSOREQUALS=86, 
		MORETHAN=87, MOREOREQUALS=88, X=89, Y=90, H=91, POSITION=92, ID=93, WALLS=94, 
		CORNERS=95, BEACONS=96, TARGETS=97, SPOTS=98, RADIUS=99, HEIGHT=100, INTEGERV=101, 
		REALV=102, TEXT=103, BOOLEANV=104, POINTV=105, POSEV=106, NAME=107, LINE_COMMENT=108, 
		BLOCK_COMMENT=109, WS=110, ERROR=111;
	public static final int
		RULE_main = 0, RULE_command = 1, RULE_commandType = 2, RULE_agentBlock = 3, 
		RULE_behaviorBlock = 4, RULE_outputDef = 5, RULE_body = 6, RULE_bodyContent = 7, 
		RULE_bodyLine = 8, RULE_moveCall = 9, RULE_moveContent = 10, RULE_twistCall = 11, 
		RULE_connectCall = 12, RULE_dec = 13, RULE_varDec = 14, RULE_varAgn = 15, 
		RULE_waitCall = 16, RULE_ledCall = 17, RULE_ledStateCall = 18, RULE_withCall = 19, 
		RULE_rotateCall = 20, RULE_speedCall = 21, RULE_compassCall = 22, RULE_stopCall = 23, 
		RULE_inputDef = 24, RULE_beaconCall = 25, RULE_musValue = 26, RULE_point = 27, 
		RULE_pose = 28, RULE_pointOperation = 29, RULE_cast = 30, RULE_expr = 31, 
		RULE_memberAccess = 32, RULE_member = 33, RULE_dataType = 34, RULE_textExpr = 35, 
		RULE_loadCall = 36, RULE_readCall = 37, RULE_runCall = 38, RULE_argument = 39, 
		RULE_printCall = 40, RULE_aliasDef = 41, RULE_whileCall = 42, RULE_ifCall = 43, 
		RULE_foreachCall = 44, RULE_targetCall = 45, RULE_floorCall = 46, RULE_gpsCall = 47, 
		RULE_infraredCall = 48, RULE_bumperCall = 49, RULE_export = 50, RULE_filetype = 51;
	private static String[] makeRuleNames() {
		return new String[] {
			"main", "command", "commandType", "agentBlock", "behaviorBlock", "outputDef", 
			"body", "bodyContent", "bodyLine", "moveCall", "moveContent", "twistCall", 
			"connectCall", "dec", "varDec", "varAgn", "waitCall", "ledCall", "ledStateCall", 
			"withCall", "rotateCall", "speedCall", "compassCall", "stopCall", "inputDef", 
			"beaconCall", "musValue", "point", "pose", "pointOperation", "cast", 
			"expr", "memberAccess", "member", "dataType", "textExpr", "loadCall", 
			"readCall", "runCall", "argument", "printCall", "aliasDef", "whileCall", 
			"ifCall", "foreachCall", "targetCall", "floorCall", "gpsCall", "infraredCall", 
			"bumperCall", "export", "filetype"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'xml'", "'export'", "'load'", "'read'", "'output'", "'agent'", 
			"'to'", "'end'", "':'", "';'", "'run'", "'connect'", "'with'", "'print'", 
			"'var'", "'const'", "','", "'behavior'", "'wait'", "'rotate'", "'left'", 
			"'right'", "'at'", "'turn'", "'finish'", "'visiting'", "'returning'", 
			"'led'", "'speed'", "'stop'", "'input'", "'compass'", "'sense'", "'beacon'", 
			"'count'", "'twist'", "'alias'", "'while'", "'if'", "'else'", "'for each'", 
			"'in'", "'target'", "'wall'", "'floor'", "'GPS'", "'infrared'", "'bumper'", 
			"'degrees'", "'('", "')'", "'['", "']'", "'on'", "'off'", "'angle'", 
			"'real'", "'integer'", "'string'", "'scene'", "'boolean'", "'point'", 
			"'pose'", "'list of'", "'+'", "'-'", "'*'", "'/'", "'='", "':='", "'++'", 
			"'--'", "'%'", "'.'", "'<->'", "'atan'", "'<<'", "'>>'", "'&'", "'^'", 
			"'|'", "'and'", "'or'", "'<>'", "'<'", "'<='", "'>'", "'>='", "'x'", 
			"'y'", "'h'", "'position'", "'id'", "'walls'", "'corners'", "'beacons'", 
			"'targets'", "'spots'", "'radius'", "'height'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "XML", "EXPORT", "LOAD", "READ", "OUTPUT", "AGENT", "TO", "END", 
			"COLON", "SEMICOLON", "RUN", "CONNECT", "WITH", "PRINT", "VAR", "CONST", 
			"COMMA", "BEHAVIOR", "WAIT", "ROTATE", "LEFT", "RIGHT", "AT", "TURN", 
			"FINISH", "VISITING", "RETURNING", "LED", "SPEED", "STOP", "INPUT", "COMPASS", 
			"SENSE", "BEACON", "COUNT", "TWIST", "ALIAS", "WHILE", "IF", "ELSE", 
			"FOREACH", "IN", "TARGET", "WALL", "FLOOR", "GPS", "INFRARED", "BUMPER", 
			"DEGREES", "LP", "RP", "LPR", "RPR", "ON", "OFF", "ANGLE", "REAL", "INTEGER", 
			"STRING", "SCENE", "BOOLEAN", "POINT", "POSE", "LISTOF", "ADD", "SUB", 
			"MUL", "DIV", "EQUALS", "ASSIGNOP", "PLUSPLUS", "MINUSMINUS", "MOD", 
			"DOT", "DISTANCE", "ATAN", "SHIFTLEFT", "SHIFTRIGHT", "BITWISEAND", "BITWISEXOR", 
			"BITWISEOR", "LOGICALAND", "LOGICALOR", "BOOLEANDIFFERENT", "LESSTHAN", 
			"LESSOREQUALS", "MORETHAN", "MOREOREQUALS", "X", "Y", "H", "POSITION", 
			"ID", "WALLS", "CORNERS", "BEACONS", "TARGETS", "SPOTS", "RADIUS", "HEIGHT", 
			"INTEGERV", "REALV", "TEXT", "BOOLEANV", "POINTV", "POSEV", "NAME", "LINE_COMMENT", 
			"BLOCK_COMMENT", "WS", "ERROR"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "mus2Parser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public mus2Parser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MainContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(mus2Parser.EOF, 0); }
		public List<CommandContext> command() {
			return getRuleContexts(CommandContext.class);
		}
		public CommandContext command(int i) {
			return getRuleContext(CommandContext.class,i);
		}
		public MainContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_main; }
	}

	public final MainContext main() throws RecognitionException {
		MainContext _localctx = new MainContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_main);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(107);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==AGENT || _la==BEHAVIOR) {
				{
				{
				setState(104);
				command();
				}
				}
				setState(109);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(110);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CommandContext extends ParserRuleContext {
		public CommandTypeContext commandType() {
			return getRuleContext(CommandTypeContext.class,0);
		}
		public CommandContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_command; }
	}

	public final CommandContext command() throws RecognitionException {
		CommandContext _localctx = new CommandContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_command);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(112);
			commandType();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CommandTypeContext extends ParserRuleContext {
		public AgentBlockContext agentBlock() {
			return getRuleContext(AgentBlockContext.class,0);
		}
		public BehaviorBlockContext behaviorBlock() {
			return getRuleContext(BehaviorBlockContext.class,0);
		}
		public CommandTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_commandType; }
	}

	public final CommandTypeContext commandType() throws RecognitionException {
		CommandTypeContext _localctx = new CommandTypeContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_commandType);
		try {
			setState(116);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case AGENT:
				enterOuterAlt(_localctx, 1);
				{
				setState(114);
				agentBlock();
				}
				break;
			case BEHAVIOR:
				enterOuterAlt(_localctx, 2);
				{
				setState(115);
				behaviorBlock();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AgentBlockContext extends ParserRuleContext {
		public TerminalNode AGENT() { return getToken(mus2Parser.AGENT, 0); }
		public TerminalNode COLON() { return getToken(mus2Parser.COLON, 0); }
		public BodyContext body() {
			return getRuleContext(BodyContext.class,0);
		}
		public TerminalNode END() { return getToken(mus2Parser.END, 0); }
		public AgentBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_agentBlock; }
	}

	public final AgentBlockContext agentBlock() throws RecognitionException {
		AgentBlockContext _localctx = new AgentBlockContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_agentBlock);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(118);
			match(AGENT);
			setState(119);
			match(COLON);
			setState(120);
			body();
			setState(121);
			match(END);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BehaviorBlockContext extends ParserRuleContext {
		public TerminalNode BEHAVIOR() { return getToken(mus2Parser.BEHAVIOR, 0); }
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public TerminalNode COLON() { return getToken(mus2Parser.COLON, 0); }
		public BodyContext body() {
			return getRuleContext(BodyContext.class,0);
		}
		public TerminalNode END() { return getToken(mus2Parser.END, 0); }
		public List<InputDefContext> inputDef() {
			return getRuleContexts(InputDefContext.class);
		}
		public InputDefContext inputDef(int i) {
			return getRuleContext(InputDefContext.class,i);
		}
		public List<TerminalNode> SEMICOLON() { return getTokens(mus2Parser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(mus2Parser.SEMICOLON, i);
		}
		public OutputDefContext outputDef() {
			return getRuleContext(OutputDefContext.class,0);
		}
		public BehaviorBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_behaviorBlock; }
	}

	public final BehaviorBlockContext behaviorBlock() throws RecognitionException {
		BehaviorBlockContext _localctx = new BehaviorBlockContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_behaviorBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(123);
			match(BEHAVIOR);
			setState(124);
			match(NAME);
			setState(125);
			match(COLON);
			setState(131);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==INPUT) {
				{
				{
				setState(126);
				inputDef();
				setState(127);
				match(SEMICOLON);
				}
				}
				setState(133);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(137);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==OUTPUT) {
				{
				setState(134);
				outputDef();
				setState(135);
				match(SEMICOLON);
				}
			}

			setState(139);
			body();
			setState(140);
			match(END);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OutputDefContext extends ParserRuleContext {
		public TerminalNode OUTPUT() { return getToken(mus2Parser.OUTPUT, 0); }
		public DataTypeContext dataType() {
			return getRuleContext(DataTypeContext.class,0);
		}
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public TerminalNode EQUALS() { return getToken(mus2Parser.EQUALS, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public OutputDefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_outputDef; }
	}

	public final OutputDefContext outputDef() throws RecognitionException {
		OutputDefContext _localctx = new OutputDefContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_outputDef);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(142);
			match(OUTPUT);
			setState(143);
			dataType();
			setState(144);
			match(NAME);
			setState(147);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EQUALS) {
				{
				setState(145);
				match(EQUALS);
				setState(146);
				expr(0);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BodyContext extends ParserRuleContext {
		public List<BodyContentContext> bodyContent() {
			return getRuleContexts(BodyContentContext.class);
		}
		public BodyContentContext bodyContent(int i) {
			return getRuleContext(BodyContentContext.class,i);
		}
		public BodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_body; }
	}

	public final BodyContext body() throws RecognitionException {
		BodyContext _localctx = new BodyContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_body);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(152);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 3231444490244L) != 0) || _la==NAME) {
				{
				{
				setState(149);
				bodyContent();
				}
				}
				setState(154);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BodyContentContext extends ParserRuleContext {
		public BodyLineContext bodyLine() {
			return getRuleContext(BodyLineContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(mus2Parser.SEMICOLON, 0); }
		public WhileCallContext whileCall() {
			return getRuleContext(WhileCallContext.class,0);
		}
		public IfCallContext ifCall() {
			return getRuleContext(IfCallContext.class,0);
		}
		public ForeachCallContext foreachCall() {
			return getRuleContext(ForeachCallContext.class,0);
		}
		public BodyContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bodyContent; }
	}

	public final BodyContentContext bodyContent() throws RecognitionException {
		BodyContentContext _localctx = new BodyContentContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_bodyContent);
		try {
			setState(161);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case EXPORT:
			case RUN:
			case CONNECT:
			case PRINT:
			case VAR:
			case CONST:
			case WAIT:
			case ROTATE:
			case TURN:
			case SPEED:
			case STOP:
			case TWIST:
			case ALIAS:
			case NAME:
				enterOuterAlt(_localctx, 1);
				{
				{
				setState(155);
				bodyLine();
				setState(156);
				match(SEMICOLON);
				}
				}
				break;
			case WHILE:
				enterOuterAlt(_localctx, 2);
				{
				setState(158);
				whileCall();
				}
				break;
			case IF:
				enterOuterAlt(_localctx, 3);
				{
				setState(159);
				ifCall();
				}
				break;
			case FOREACH:
				enterOuterAlt(_localctx, 4);
				{
				setState(160);
				foreachCall();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BodyLineContext extends ParserRuleContext {
		public ConnectCallContext connectCall() {
			return getRuleContext(ConnectCallContext.class,0);
		}
		public PrintCallContext printCall() {
			return getRuleContext(PrintCallContext.class,0);
		}
		public ExportContext export() {
			return getRuleContext(ExportContext.class,0);
		}
		public WaitCallContext waitCall() {
			return getRuleContext(WaitCallContext.class,0);
		}
		public LedCallContext ledCall() {
			return getRuleContext(LedCallContext.class,0);
		}
		public VarDecContext varDec() {
			return getRuleContext(VarDecContext.class,0);
		}
		public VarAgnContext varAgn() {
			return getRuleContext(VarAgnContext.class,0);
		}
		public StopCallContext stopCall() {
			return getRuleContext(StopCallContext.class,0);
		}
		public RunCallContext runCall() {
			return getRuleContext(RunCallContext.class,0);
		}
		public AliasDefContext aliasDef() {
			return getRuleContext(AliasDefContext.class,0);
		}
		public MoveCallContext moveCall() {
			return getRuleContext(MoveCallContext.class,0);
		}
		public BodyLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bodyLine; }
	}

	public final BodyLineContext bodyLine() throws RecognitionException {
		BodyLineContext _localctx = new BodyLineContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_bodyLine);
		try {
			setState(174);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CONNECT:
				enterOuterAlt(_localctx, 1);
				{
				setState(163);
				connectCall();
				}
				break;
			case PRINT:
				enterOuterAlt(_localctx, 2);
				{
				setState(164);
				printCall();
				}
				break;
			case EXPORT:
				enterOuterAlt(_localctx, 3);
				{
				setState(165);
				export();
				}
				break;
			case WAIT:
				enterOuterAlt(_localctx, 4);
				{
				setState(166);
				waitCall();
				}
				break;
			case TURN:
				enterOuterAlt(_localctx, 5);
				{
				setState(167);
				ledCall();
				}
				break;
			case VAR:
			case CONST:
				enterOuterAlt(_localctx, 6);
				{
				setState(168);
				varDec();
				}
				break;
			case NAME:
				enterOuterAlt(_localctx, 7);
				{
				setState(169);
				varAgn();
				}
				break;
			case STOP:
				enterOuterAlt(_localctx, 8);
				{
				setState(170);
				stopCall();
				}
				break;
			case RUN:
				enterOuterAlt(_localctx, 9);
				{
				setState(171);
				runCall();
				}
				break;
			case ALIAS:
				enterOuterAlt(_localctx, 10);
				{
				setState(172);
				aliasDef();
				}
				break;
			case ROTATE:
			case SPEED:
			case TWIST:
				enterOuterAlt(_localctx, 11);
				{
				setState(173);
				moveCall();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MoveCallContext extends ParserRuleContext {
		public List<MoveContentContext> moveContent() {
			return getRuleContexts(MoveContentContext.class);
		}
		public MoveContentContext moveContent(int i) {
			return getRuleContext(MoveContentContext.class,i);
		}
		public List<TerminalNode> ADD() { return getTokens(mus2Parser.ADD); }
		public TerminalNode ADD(int i) {
			return getToken(mus2Parser.ADD, i);
		}
		public MoveCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_moveCall; }
	}

	public final MoveCallContext moveCall() throws RecognitionException {
		MoveCallContext _localctx = new MoveCallContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_moveCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(176);
			moveContent();
			setState(181);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==ADD) {
				{
				{
				setState(177);
				match(ADD);
				setState(178);
				moveContent();
				}
				}
				setState(183);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MoveContentContext extends ParserRuleContext {
		public SpeedCallContext speedCall() {
			return getRuleContext(SpeedCallContext.class,0);
		}
		public RotateCallContext rotateCall() {
			return getRuleContext(RotateCallContext.class,0);
		}
		public TwistCallContext twistCall() {
			return getRuleContext(TwistCallContext.class,0);
		}
		public MoveContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_moveContent; }
	}

	public final MoveContentContext moveContent() throws RecognitionException {
		MoveContentContext _localctx = new MoveContentContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_moveContent);
		try {
			setState(187);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SPEED:
				enterOuterAlt(_localctx, 1);
				{
				setState(184);
				speedCall();
				}
				break;
			case ROTATE:
				enterOuterAlt(_localctx, 2);
				{
				setState(185);
				rotateCall();
				}
				break;
			case TWIST:
				enterOuterAlt(_localctx, 3);
				{
				setState(186);
				twistCall();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TwistCallContext extends ParserRuleContext {
		public TerminalNode TWIST() { return getToken(mus2Parser.TWIST, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode LEFT() { return getToken(mus2Parser.LEFT, 0); }
		public TerminalNode RIGHT() { return getToken(mus2Parser.RIGHT, 0); }
		public TwistCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_twistCall; }
	}

	public final TwistCallContext twistCall() throws RecognitionException {
		TwistCallContext _localctx = new TwistCallContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_twistCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(189);
			match(TWIST);
			setState(190);
			_la = _input.LA(1);
			if ( !(_la==LEFT || _la==RIGHT) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(191);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConnectCallContext extends ParserRuleContext {
		public TerminalNode CONNECT() { return getToken(mus2Parser.CONNECT, 0); }
		public WithCallContext withCall() {
			return getRuleContext(WithCallContext.class,0);
		}
		public ConnectCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_connectCall; }
	}

	public final ConnectCallContext connectCall() throws RecognitionException {
		ConnectCallContext _localctx = new ConnectCallContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_connectCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(193);
			match(CONNECT);
			setState(195);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WITH) {
				{
				setState(194);
				withCall();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DecContext extends ParserRuleContext {
		public DataTypeContext dataType() {
			return getRuleContext(DataTypeContext.class,0);
		}
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public TerminalNode VAR() { return getToken(mus2Parser.VAR, 0); }
		public TerminalNode CONST() { return getToken(mus2Parser.CONST, 0); }
		public DecContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dec; }
	}

	public final DecContext dec() throws RecognitionException {
		DecContext _localctx = new DecContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_dec);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(197);
			_la = _input.LA(1);
			if ( !(_la==VAR || _la==CONST) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(198);
			dataType();
			setState(199);
			match(NAME);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VarDecContext extends ParserRuleContext {
		public DecContext dec() {
			return getRuleContext(DecContext.class,0);
		}
		public TerminalNode EQUALS() { return getToken(mus2Parser.EQUALS, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public VarDecContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varDec; }
	}

	public final VarDecContext varDec() throws RecognitionException {
		VarDecContext _localctx = new VarDecContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_varDec);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(201);
			dec();
			setState(204);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EQUALS) {
				{
				setState(202);
				match(EQUALS);
				setState(203);
				expr(0);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VarAgnContext extends ParserRuleContext {
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public TerminalNode ASSIGNOP() { return getToken(mus2Parser.ASSIGNOP, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public VarAgnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varAgn; }
	}

	public final VarAgnContext varAgn() throws RecognitionException {
		VarAgnContext _localctx = new VarAgnContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_varAgn);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(206);
			match(NAME);
			setState(207);
			match(ASSIGNOP);
			setState(208);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WaitCallContext extends ParserRuleContext {
		public TerminalNode WAIT() { return getToken(mus2Parser.WAIT, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public WaitCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_waitCall; }
	}

	public final WaitCallContext waitCall() throws RecognitionException {
		WaitCallContext _localctx = new WaitCallContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_waitCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(210);
			match(WAIT);
			setState(211);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LedCallContext extends ParserRuleContext {
		public LedCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ledCall; }
	 
		public LedCallContext() { }
		public void copyFrom(LedCallContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TurnLedOffContext extends LedCallContext {
		public Token led;
		public TerminalNode TURN() { return getToken(mus2Parser.TURN, 0); }
		public TerminalNode LED() { return getToken(mus2Parser.LED, 0); }
		public TerminalNode OFF() { return getToken(mus2Parser.OFF, 0); }
		public TerminalNode VISITING() { return getToken(mus2Parser.VISITING, 0); }
		public TerminalNode RETURNING() { return getToken(mus2Parser.RETURNING, 0); }
		public TurnLedOffContext(LedCallContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TurnLedOnContext extends LedCallContext {
		public Token led;
		public TerminalNode TURN() { return getToken(mus2Parser.TURN, 0); }
		public TerminalNode LED() { return getToken(mus2Parser.LED, 0); }
		public TerminalNode ON() { return getToken(mus2Parser.ON, 0); }
		public TerminalNode FINISH() { return getToken(mus2Parser.FINISH, 0); }
		public TerminalNode VISITING() { return getToken(mus2Parser.VISITING, 0); }
		public TerminalNode RETURNING() { return getToken(mus2Parser.RETURNING, 0); }
		public TurnLedOnContext(LedCallContext ctx) { copyFrom(ctx); }
	}

	public final LedCallContext ledCall() throws RecognitionException {
		LedCallContext _localctx = new LedCallContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_ledCall);
		int _la;
		try {
			setState(221);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,12,_ctx) ) {
			case 1:
				_localctx = new TurnLedOnContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(213);
				match(TURN);
				setState(214);
				((TurnLedOnContext)_localctx).led = _input.LT(1);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 234881024L) != 0)) ) {
					((TurnLedOnContext)_localctx).led = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(215);
				match(LED);
				setState(216);
				match(ON);
				}
				break;
			case 2:
				_localctx = new TurnLedOffContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(217);
				match(TURN);
				setState(218);
				((TurnLedOffContext)_localctx).led = _input.LT(1);
				_la = _input.LA(1);
				if ( !(_la==VISITING || _la==RETURNING) ) {
					((TurnLedOffContext)_localctx).led = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(219);
				match(LED);
				setState(220);
				match(OFF);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LedStateCallContext extends ParserRuleContext {
		public LedStateCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ledStateCall; }
	 
		public LedStateCallContext() { }
		public void copyFrom(LedStateCallContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LedSenseContext extends LedStateCallContext {
		public Token led;
		public TerminalNode LED() { return getToken(mus2Parser.LED, 0); }
		public TerminalNode SENSE() { return getToken(mus2Parser.SENSE, 0); }
		public TerminalNode FINISH() { return getToken(mus2Parser.FINISH, 0); }
		public TerminalNode VISITING() { return getToken(mus2Parser.VISITING, 0); }
		public TerminalNode RETURNING() { return getToken(mus2Parser.RETURNING, 0); }
		public LedSenseContext(LedStateCallContext ctx) { copyFrom(ctx); }
	}

	public final LedStateCallContext ledStateCall() throws RecognitionException {
		LedStateCallContext _localctx = new LedStateCallContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_ledStateCall);
		int _la;
		try {
			_localctx = new LedSenseContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(223);
			((LedSenseContext)_localctx).led = _input.LT(1);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 234881024L) != 0)) ) {
				((LedSenseContext)_localctx).led = (Token)_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(224);
			match(LED);
			setState(225);
			match(SENSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WithCallContext extends ParserRuleContext {
		public TerminalNode WITH() { return getToken(mus2Parser.WITH, 0); }
		public List<ArgumentContext> argument() {
			return getRuleContexts(ArgumentContext.class);
		}
		public ArgumentContext argument(int i) {
			return getRuleContext(ArgumentContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(mus2Parser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(mus2Parser.COMMA, i);
		}
		public WithCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_withCall; }
	}

	public final WithCallContext withCall() throws RecognitionException {
		WithCallContext _localctx = new WithCallContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_withCall);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(227);
			match(WITH);
			setState(233);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(228);
					argument();
					setState(229);
					match(COMMA);
					}
					} 
				}
				setState(235);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
			}
			setState(236);
			argument();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RotateCallContext extends ParserRuleContext {
		public TerminalNode ROTATE() { return getToken(mus2Parser.ROTATE, 0); }
		public TerminalNode AT() { return getToken(mus2Parser.AT, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode LEFT() { return getToken(mus2Parser.LEFT, 0); }
		public TerminalNode RIGHT() { return getToken(mus2Parser.RIGHT, 0); }
		public RotateCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rotateCall; }
	}

	public final RotateCallContext rotateCall() throws RecognitionException {
		RotateCallContext _localctx = new RotateCallContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_rotateCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(238);
			match(ROTATE);
			setState(240);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LEFT || _la==RIGHT) {
				{
				setState(239);
				_la = _input.LA(1);
				if ( !(_la==LEFT || _la==RIGHT) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(242);
			match(AT);
			setState(243);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SpeedCallContext extends ParserRuleContext {
		public TerminalNode SPEED() { return getToken(mus2Parser.SPEED, 0); }
		public TerminalNode AT() { return getToken(mus2Parser.AT, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public SpeedCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_speedCall; }
	}

	public final SpeedCallContext speedCall() throws RecognitionException {
		SpeedCallContext _localctx = new SpeedCallContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_speedCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(245);
			match(SPEED);
			setState(246);
			match(AT);
			setState(247);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CompassCallContext extends ParserRuleContext {
		public TerminalNode COMPASS() { return getToken(mus2Parser.COMPASS, 0); }
		public TerminalNode SENSE() { return getToken(mus2Parser.SENSE, 0); }
		public CompassCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_compassCall; }
	}

	public final CompassCallContext compassCall() throws RecognitionException {
		CompassCallContext _localctx = new CompassCallContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_compassCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(249);
			match(COMPASS);
			setState(250);
			match(SENSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StopCallContext extends ParserRuleContext {
		public TerminalNode STOP() { return getToken(mus2Parser.STOP, 0); }
		public StopCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stopCall; }
	}

	public final StopCallContext stopCall() throws RecognitionException {
		StopCallContext _localctx = new StopCallContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_stopCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(252);
			match(STOP);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InputDefContext extends ParserRuleContext {
		public TerminalNode INPUT() { return getToken(mus2Parser.INPUT, 0); }
		public DataTypeContext dataType() {
			return getRuleContext(DataTypeContext.class,0);
		}
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public TerminalNode EQUALS() { return getToken(mus2Parser.EQUALS, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public InputDefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inputDef; }
	}

	public final InputDefContext inputDef() throws RecognitionException {
		InputDefContext _localctx = new InputDefContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_inputDef);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(254);
			match(INPUT);
			setState(255);
			dataType();
			setState(256);
			match(NAME);
			setState(259);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EQUALS) {
				{
				setState(257);
				match(EQUALS);
				setState(258);
				expr(0);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BeaconCallContext extends ParserRuleContext {
		public BeaconCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_beaconCall; }
	 
		public BeaconCallContext() { }
		public void copyFrom(BeaconCallContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BeaconCountContext extends BeaconCallContext {
		public TerminalNode BEACON() { return getToken(mus2Parser.BEACON, 0); }
		public TerminalNode COUNT() { return getToken(mus2Parser.COUNT, 0); }
		public BeaconCountContext(BeaconCallContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BeaconSenseContext extends BeaconCallContext {
		public TerminalNode BEACON() { return getToken(mus2Parser.BEACON, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode SENSE() { return getToken(mus2Parser.SENSE, 0); }
		public BeaconSenseContext(BeaconCallContext ctx) { copyFrom(ctx); }
	}

	public final BeaconCallContext beaconCall() throws RecognitionException {
		BeaconCallContext _localctx = new BeaconCallContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_beaconCall);
		try {
			setState(267);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				_localctx = new BeaconSenseContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(261);
				match(BEACON);
				setState(262);
				expr(0);
				setState(263);
				match(SENSE);
				}
				break;
			case 2:
				_localctx = new BeaconCountContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(265);
				match(BEACON);
				setState(266);
				match(COUNT);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MusValueContext extends ParserRuleContext {
		public CompassCallContext compassCall() {
			return getRuleContext(CompassCallContext.class,0);
		}
		public BeaconCallContext beaconCall() {
			return getRuleContext(BeaconCallContext.class,0);
		}
		public TargetCallContext targetCall() {
			return getRuleContext(TargetCallContext.class,0);
		}
		public FloorCallContext floorCall() {
			return getRuleContext(FloorCallContext.class,0);
		}
		public GpsCallContext gpsCall() {
			return getRuleContext(GpsCallContext.class,0);
		}
		public InfraredCallContext infraredCall() {
			return getRuleContext(InfraredCallContext.class,0);
		}
		public BumperCallContext bumperCall() {
			return getRuleContext(BumperCallContext.class,0);
		}
		public LedStateCallContext ledStateCall() {
			return getRuleContext(LedStateCallContext.class,0);
		}
		public MusValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_musValue; }
	}

	public final MusValueContext musValue() throws RecognitionException {
		MusValueContext _localctx = new MusValueContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_musValue);
		try {
			setState(277);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case COMPASS:
				enterOuterAlt(_localctx, 1);
				{
				setState(269);
				compassCall();
				}
				break;
			case BEACON:
				enterOuterAlt(_localctx, 2);
				{
				setState(270);
				beaconCall();
				}
				break;
			case TARGET:
				enterOuterAlt(_localctx, 3);
				{
				setState(271);
				targetCall();
				}
				break;
			case FLOOR:
				enterOuterAlt(_localctx, 4);
				{
				setState(272);
				floorCall();
				}
				break;
			case GPS:
				enterOuterAlt(_localctx, 5);
				{
				setState(273);
				gpsCall();
				}
				break;
			case INFRARED:
				enterOuterAlt(_localctx, 6);
				{
				setState(274);
				infraredCall();
				}
				break;
			case BUMPER:
				enterOuterAlt(_localctx, 7);
				{
				setState(275);
				bumperCall();
				}
				break;
			case FINISH:
			case VISITING:
			case RETURNING:
				enterOuterAlt(_localctx, 8);
				{
				setState(276);
				ledStateCall();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PointContext extends ParserRuleContext {
		public PointContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_point; }
	 
		public PointContext() { }
		public void copyFrom(PointContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PointFromMemberAccessContext extends PointContext {
		public MemberAccessContext memberAccess() {
			return getRuleContext(MemberAccessContext.class,0);
		}
		public PointFromMemberAccessContext(PointContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PointVarContext extends PointContext {
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public PointVarContext(PointContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PointFromExprContext extends PointContext {
		public TerminalNode LP() { return getToken(mus2Parser.LP, 0); }
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(mus2Parser.COMMA, 0); }
		public TerminalNode RP() { return getToken(mus2Parser.RP, 0); }
		public PointFromExprContext(PointContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PointGpsContext extends PointContext {
		public GpsCallContext gpsCall() {
			return getRuleContext(GpsCallContext.class,0);
		}
		public PointGpsContext(PointContext ctx) { copyFrom(ctx); }
	}

	public final PointContext point() throws RecognitionException {
		PointContext _localctx = new PointContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_point);
		try {
			setState(288);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,18,_ctx) ) {
			case 1:
				_localctx = new PointVarContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(279);
				match(NAME);
				}
				break;
			case 2:
				_localctx = new PointFromMemberAccessContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(280);
				memberAccess();
				}
				break;
			case 3:
				_localctx = new PointFromExprContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(281);
				match(LP);
				setState(282);
				expr(0);
				setState(283);
				match(COMMA);
				setState(284);
				expr(0);
				setState(285);
				match(RP);
				}
				break;
			case 4:
				_localctx = new PointGpsContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(287);
				gpsCall();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PoseContext extends ParserRuleContext {
		public PoseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pose; }
	 
		public PoseContext() { }
		public void copyFrom(PoseContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PoseVarContext extends PoseContext {
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public PoseVarContext(PoseContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PoseFromMemberAccessContext extends PoseContext {
		public MemberAccessContext memberAccess() {
			return getRuleContext(MemberAccessContext.class,0);
		}
		public PoseFromMemberAccessContext(PoseContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PoseFromExprContext extends PoseContext {
		public TerminalNode LP() { return getToken(mus2Parser.LP, 0); }
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(mus2Parser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(mus2Parser.COMMA, i);
		}
		public TerminalNode RP() { return getToken(mus2Parser.RP, 0); }
		public PoseFromExprContext(PoseContext ctx) { copyFrom(ctx); }
	}

	public final PoseContext pose() throws RecognitionException {
		PoseContext _localctx = new PoseContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_pose);
		try {
			setState(300);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				_localctx = new PoseVarContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(290);
				match(NAME);
				}
				break;
			case 2:
				_localctx = new PoseFromMemberAccessContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(291);
				memberAccess();
				}
				break;
			case 3:
				_localctx = new PoseFromExprContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(292);
				match(LP);
				setState(293);
				expr(0);
				setState(294);
				match(COMMA);
				setState(295);
				expr(0);
				setState(296);
				match(COMMA);
				setState(297);
				expr(0);
				setState(298);
				match(RP);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PointOperationContext extends ParserRuleContext {
		public PointOperationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pointOperation; }
	 
		public PointOperationContext() { }
		public void copyFrom(PointOperationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PointDistanceContext extends PointOperationContext {
		public Token op;
		public List<PointContext> point() {
			return getRuleContexts(PointContext.class);
		}
		public PointContext point(int i) {
			return getRuleContext(PointContext.class,i);
		}
		public TerminalNode DISTANCE() { return getToken(mus2Parser.DISTANCE, 0); }
		public PointDistanceContext(PointOperationContext ctx) { copyFrom(ctx); }
	}

	public final PointOperationContext pointOperation() throws RecognitionException {
		PointOperationContext _localctx = new PointOperationContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_pointOperation);
		try {
			_localctx = new PointDistanceContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(302);
			point();
			setState(303);
			((PointDistanceContext)_localctx).op = match(DISTANCE);
			setState(304);
			point();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CastContext extends ParserRuleContext {
		public CastContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cast; }
	 
		public CastContext() { }
		public void copyFrom(CastContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumExprCastContext extends CastContext {
		public DataTypeContext dataType() {
			return getRuleContext(DataTypeContext.class,0);
		}
		public TerminalNode LP() { return getToken(mus2Parser.LP, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode RP() { return getToken(mus2Parser.RP, 0); }
		public NumExprCastContext(CastContext ctx) { copyFrom(ctx); }
	}

	public final CastContext cast() throws RecognitionException {
		CastContext _localctx = new CastContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_cast);
		try {
			_localctx = new NumExprCastContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(306);
			dataType();
			setState(307);
			match(LP);
			setState(308);
			expr(0);
			setState(309);
			match(RP);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExprContext extends ParserRuleContext {
		public ExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr; }
	 
		public ExprContext() { }
		public void copyFrom(ExprContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumExprBoolContext extends ExprContext {
		public TerminalNode BOOLEANV() { return getToken(mus2Parser.BOOLEANV, 0); }
		public NumExprBoolContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumExprParenthesisContext extends ExprContext {
		public TerminalNode LP() { return getToken(mus2Parser.LP, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode RP() { return getToken(mus2Parser.RP, 0); }
		public NumExprParenthesisContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprListElementContext extends ExprContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode LPR() { return getToken(mus2Parser.LPR, 0); }
		public TerminalNode RPR() { return getToken(mus2Parser.RPR, 0); }
		public ExprListElementContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumExprToDegreesContext extends ExprContext {
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode DEGREES() { return getToken(mus2Parser.DEGREES, 0); }
		public NumExprToDegreesContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PrefixContext extends ExprContext {
		public Token op;
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode PLUSPLUS() { return getToken(mus2Parser.PLUSPLUS, 0); }
		public TerminalNode MINUSMINUS() { return getToken(mus2Parser.MINUSMINUS, 0); }
		public PrefixContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprTextContext extends ExprContext {
		public TextExprContext textExpr() {
			return getRuleContext(TextExprContext.class,0);
		}
		public ExprTextContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumExprIntContext extends ExprContext {
		public TerminalNode INTEGERV() { return getToken(mus2Parser.INTEGERV, 0); }
		public NumExprIntContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LogicalOrContext extends ExprContext {
		public ExprContext op1;
		public Token op;
		public ExprContext op2;
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode LOGICALOR() { return getToken(mus2Parser.LOGICALOR, 0); }
		public LogicalOrContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumExprOpPointContext extends ExprContext {
		public PointOperationContext pointOperation() {
			return getRuleContext(PointOperationContext.class,0);
		}
		public NumExprOpPointContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprCastContext extends ExprContext {
		public CastContext cast() {
			return getRuleContext(CastContext.class,0);
		}
		public ExprCastContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MultDivModContext extends ExprContext {
		public ExprContext op1;
		public Token op;
		public ExprContext op2;
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode DIV() { return getToken(mus2Parser.DIV, 0); }
		public TerminalNode MUL() { return getToken(mus2Parser.MUL, 0); }
		public TerminalNode MOD() { return getToken(mus2Parser.MOD, 0); }
		public MultDivModContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LogicalAndContext extends ExprContext {
		public ExprContext op1;
		public Token op;
		public ExprContext op2;
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode LOGICALAND() { return getToken(mus2Parser.LOGICALAND, 0); }
		public LogicalAndContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprLoadSceneContext extends ExprContext {
		public LoadCallContext loadCall() {
			return getRuleContext(LoadCallContext.class,0);
		}
		public ExprLoadSceneContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprMemberContext extends ExprContext {
		public MemberAccessContext memberAccess() {
			return getRuleContext(MemberAccessContext.class,0);
		}
		public ExprMemberContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AtanContext extends ExprContext {
		public TerminalNode ATAN() { return getToken(mus2Parser.ATAN, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public AtanContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UnarySignContext extends ExprContext {
		public Token op;
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode ADD() { return getToken(mus2Parser.ADD, 0); }
		public TerminalNode SUB() { return getToken(mus2Parser.SUB, 0); }
		public UnarySignContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BitOrContext extends ExprContext {
		public ExprContext op1;
		public Token op;
		public ExprContext op2;
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode BITWISEOR() { return getToken(mus2Parser.BITWISEOR, 0); }
		public BitOrContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AddSubContext extends ExprContext {
		public ExprContext op1;
		public Token op;
		public ExprContext op2;
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode ADD() { return getToken(mus2Parser.ADD, 0); }
		public TerminalNode SUB() { return getToken(mus2Parser.SUB, 0); }
		public AddSubContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BitShiftContext extends ExprContext {
		public ExprContext op1;
		public Token op;
		public ExprContext op2;
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode SHIFTLEFT() { return getToken(mus2Parser.SHIFTLEFT, 0); }
		public TerminalNode SHIFTRIGHT() { return getToken(mus2Parser.SHIFTRIGHT, 0); }
		public BitShiftContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprPointContext extends ExprContext {
		public PointContext point() {
			return getRuleContext(PointContext.class,0);
		}
		public ExprPointContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RelationalContext extends ExprContext {
		public ExprContext op1;
		public Token op;
		public ExprContext op2;
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode LESSTHAN() { return getToken(mus2Parser.LESSTHAN, 0); }
		public TerminalNode MORETHAN() { return getToken(mus2Parser.MORETHAN, 0); }
		public TerminalNode LESSOREQUALS() { return getToken(mus2Parser.LESSOREQUALS, 0); }
		public TerminalNode MOREOREQUALS() { return getToken(mus2Parser.MOREOREQUALS, 0); }
		public TerminalNode BOOLEANDIFFERENT() { return getToken(mus2Parser.BOOLEANDIFFERENT, 0); }
		public TerminalNode EQUALS() { return getToken(mus2Parser.EQUALS, 0); }
		public RelationalContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumFromMusContext extends ExprContext {
		public MusValueContext musValue() {
			return getRuleContext(MusValueContext.class,0);
		}
		public NumFromMusContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprPoseContext extends ExprContext {
		public PoseContext pose() {
			return getRuleContext(PoseContext.class,0);
		}
		public ExprPoseContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumExprNameContext extends ExprContext {
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public NumExprNameContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumExprRealContext extends ExprContext {
		public TerminalNode REALV() { return getToken(mus2Parser.REALV, 0); }
		public NumExprRealContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PostfixContext extends ExprContext {
		public Token op;
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode MINUSMINUS() { return getToken(mus2Parser.MINUSMINUS, 0); }
		public TerminalNode PLUSPLUS() { return getToken(mus2Parser.PLUSPLUS, 0); }
		public PostfixContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BitXorContext extends ExprContext {
		public ExprContext op1;
		public Token op;
		public ExprContext op2;
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode BITWISEXOR() { return getToken(mus2Parser.BITWISEXOR, 0); }
		public BitXorContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExprListContext extends ExprContext {
		public TerminalNode LPR() { return getToken(mus2Parser.LPR, 0); }
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode RPR() { return getToken(mus2Parser.RPR, 0); }
		public List<TerminalNode> COMMA() { return getTokens(mus2Parser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(mus2Parser.COMMA, i);
		}
		public ExprListContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BitAndContext extends ExprContext {
		public ExprContext op1;
		public Token op;
		public ExprContext op2;
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode BITWISEAND() { return getToken(mus2Parser.BITWISEAND, 0); }
		public BitAndContext(ExprContext ctx) { copyFrom(ctx); }
	}

	public final ExprContext expr() throws RecognitionException {
		return expr(0);
	}

	private ExprContext expr(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExprContext _localctx = new ExprContext(_ctx, _parentState);
		ExprContext _prevctx = _localctx;
		int _startState = 62;
		enterRecursionRule(_localctx, 62, RULE_expr, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(345);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,21,_ctx) ) {
			case 1:
				{
				_localctx = new NumExprParenthesisContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(312);
				match(LP);
				setState(313);
				expr(0);
				setState(314);
				match(RP);
				}
				break;
			case 2:
				{
				_localctx = new PrefixContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(316);
				((PrefixContext)_localctx).op = _input.LT(1);
				_la = _input.LA(1);
				if ( !(_la==PLUSPLUS || _la==MINUSMINUS) ) {
					((PrefixContext)_localctx).op = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(317);
				expr(28);
				}
				break;
			case 3:
				{
				_localctx = new UnarySignContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(318);
				((UnarySignContext)_localctx).op = _input.LT(1);
				_la = _input.LA(1);
				if ( !(_la==ADD || _la==SUB) ) {
					((UnarySignContext)_localctx).op = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(319);
				expr(27);
				}
				break;
			case 4:
				{
				_localctx = new AtanContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(320);
				match(ATAN);
				setState(321);
				expr(25);
				}
				break;
			case 5:
				{
				_localctx = new NumExprOpPointContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(322);
				pointOperation();
				}
				break;
			case 6:
				{
				_localctx = new NumFromMusContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(323);
				musValue();
				}
				break;
			case 7:
				{
				_localctx = new NumExprNameContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(324);
				match(NAME);
				}
				break;
			case 8:
				{
				_localctx = new NumExprBoolContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(325);
				match(BOOLEANV);
				}
				break;
			case 9:
				{
				_localctx = new NumExprRealContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(326);
				match(REALV);
				}
				break;
			case 10:
				{
				_localctx = new NumExprIntContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(327);
				match(INTEGERV);
				}
				break;
			case 11:
				{
				_localctx = new ExprPointContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(328);
				point();
				}
				break;
			case 12:
				{
				_localctx = new ExprPoseContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(329);
				pose();
				}
				break;
			case 13:
				{
				_localctx = new ExprMemberContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(330);
				memberAccess();
				}
				break;
			case 14:
				{
				_localctx = new ExprTextContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(331);
				textExpr();
				}
				break;
			case 15:
				{
				_localctx = new ExprLoadSceneContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(332);
				loadCall();
				}
				break;
			case 16:
				{
				_localctx = new ExprListContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(333);
				match(LPR);
				setState(334);
				expr(0);
				setState(339);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(335);
					match(COMMA);
					setState(336);
					expr(0);
					}
					}
					setState(341);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(342);
				match(RPR);
				}
				break;
			case 17:
				{
				_localctx = new ExprCastContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(344);
				cast();
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(388);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(386);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,23,_ctx) ) {
					case 1:
						{
						_localctx = new MultDivModContext(new ExprContext(_parentctx, _parentState));
						((MultDivModContext)_localctx).op1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(347);
						if (!(precpred(_ctx, 17))) throw new FailedPredicateException(this, "precpred(_ctx, 17)");
						setState(348);
						((MultDivModContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 67L) != 0)) ) {
							((MultDivModContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(349);
						((MultDivModContext)_localctx).op2 = expr(18);
						}
						break;
					case 2:
						{
						_localctx = new AddSubContext(new ExprContext(_parentctx, _parentState));
						((AddSubContext)_localctx).op1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(350);
						if (!(precpred(_ctx, 16))) throw new FailedPredicateException(this, "precpred(_ctx, 16)");
						setState(351);
						((AddSubContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==ADD || _la==SUB) ) {
							((AddSubContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(352);
						((AddSubContext)_localctx).op2 = expr(17);
						}
						break;
					case 3:
						{
						_localctx = new BitShiftContext(new ExprContext(_parentctx, _parentState));
						((BitShiftContext)_localctx).op1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(353);
						if (!(precpred(_ctx, 15))) throw new FailedPredicateException(this, "precpred(_ctx, 15)");
						setState(354);
						((BitShiftContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==SHIFTLEFT || _la==SHIFTRIGHT) ) {
							((BitShiftContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(355);
						((BitShiftContext)_localctx).op2 = expr(16);
						}
						break;
					case 4:
						{
						_localctx = new BitAndContext(new ExprContext(_parentctx, _parentState));
						((BitAndContext)_localctx).op1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(356);
						if (!(precpred(_ctx, 14))) throw new FailedPredicateException(this, "precpred(_ctx, 14)");
						setState(357);
						((BitAndContext)_localctx).op = match(BITWISEAND);
						setState(358);
						((BitAndContext)_localctx).op2 = expr(15);
						}
						break;
					case 5:
						{
						_localctx = new BitXorContext(new ExprContext(_parentctx, _parentState));
						((BitXorContext)_localctx).op1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(359);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(360);
						((BitXorContext)_localctx).op = match(BITWISEXOR);
						setState(361);
						((BitXorContext)_localctx).op2 = expr(14);
						}
						break;
					case 6:
						{
						_localctx = new BitOrContext(new ExprContext(_parentctx, _parentState));
						((BitOrContext)_localctx).op1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(362);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(363);
						((BitOrContext)_localctx).op = match(BITWISEOR);
						setState(364);
						((BitOrContext)_localctx).op2 = expr(13);
						}
						break;
					case 7:
						{
						_localctx = new RelationalContext(new ExprContext(_parentctx, _parentState));
						((RelationalContext)_localctx).op1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(365);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(366);
						((RelationalContext)_localctx).op = _input.LT(1);
						_la = _input.LA(1);
						if ( !(((((_la - 69)) & ~0x3f) == 0 && ((1L << (_la - 69)) & 1015809L) != 0)) ) {
							((RelationalContext)_localctx).op = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(367);
						((RelationalContext)_localctx).op2 = expr(12);
						}
						break;
					case 8:
						{
						_localctx = new LogicalAndContext(new ExprContext(_parentctx, _parentState));
						((LogicalAndContext)_localctx).op1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(368);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(369);
						((LogicalAndContext)_localctx).op = match(LOGICALAND);
						setState(370);
						((LogicalAndContext)_localctx).op2 = expr(11);
						}
						break;
					case 9:
						{
						_localctx = new LogicalOrContext(new ExprContext(_parentctx, _parentState));
						((LogicalOrContext)_localctx).op1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(371);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(372);
						((LogicalOrContext)_localctx).op = match(LOGICALOR);
						setState(373);
						((LogicalOrContext)_localctx).op2 = expr(10);
						}
						break;
					case 10:
						{
						_localctx = new PostfixContext(new ExprContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(374);
						if (!(precpred(_ctx, 26))) throw new FailedPredicateException(this, "precpred(_ctx, 26)");
						setState(377);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case PLUSPLUS:
							{
							setState(375);
							((PostfixContext)_localctx).op = match(PLUSPLUS);
							}
							break;
						case MINUSMINUS:
							{
							setState(376);
							match(MINUSMINUS);
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						}
						break;
					case 11:
						{
						_localctx = new NumExprToDegreesContext(new ExprContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(379);
						if (!(precpred(_ctx, 24))) throw new FailedPredicateException(this, "precpred(_ctx, 24)");
						setState(380);
						match(DEGREES);
						}
						break;
					case 12:
						{
						_localctx = new ExprListElementContext(new ExprContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(381);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						{
						setState(382);
						match(LPR);
						setState(383);
						expr(0);
						setState(384);
						match(RPR);
						}
						}
						break;
					}
					} 
				}
				setState(390);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MemberAccessContext extends ParserRuleContext {
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public List<TerminalNode> DOT() { return getTokens(mus2Parser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(mus2Parser.DOT, i);
		}
		public List<MemberContext> member() {
			return getRuleContexts(MemberContext.class);
		}
		public MemberContext member(int i) {
			return getRuleContext(MemberContext.class,i);
		}
		public MemberAccessContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_memberAccess; }
	}

	public final MemberAccessContext memberAccess() throws RecognitionException {
		MemberAccessContext _localctx = new MemberAccessContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_memberAccess);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(391);
			match(NAME);
			setState(394); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(392);
					match(DOT);
					setState(393);
					member();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(396); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,25,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MemberContext extends ParserRuleContext {
		public TerminalNode X() { return getToken(mus2Parser.X, 0); }
		public TerminalNode Y() { return getToken(mus2Parser.Y, 0); }
		public TerminalNode H() { return getToken(mus2Parser.H, 0); }
		public TerminalNode POSITION() { return getToken(mus2Parser.POSITION, 0); }
		public TerminalNode ID() { return getToken(mus2Parser.ID, 0); }
		public TerminalNode WALLS() { return getToken(mus2Parser.WALLS, 0); }
		public TerminalNode CORNERS() { return getToken(mus2Parser.CORNERS, 0); }
		public TerminalNode BEACONS() { return getToken(mus2Parser.BEACONS, 0); }
		public TerminalNode TARGETS() { return getToken(mus2Parser.TARGETS, 0); }
		public TerminalNode SPOTS() { return getToken(mus2Parser.SPOTS, 0); }
		public TerminalNode RADIUS() { return getToken(mus2Parser.RADIUS, 0); }
		public TerminalNode HEIGHT() { return getToken(mus2Parser.HEIGHT, 0); }
		public MemberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_member; }
	}

	public final MemberContext member() throws RecognitionException {
		MemberContext _localctx = new MemberContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_member);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(398);
			_la = _input.LA(1);
			if ( !(((((_la - 89)) & ~0x3f) == 0 && ((1L << (_la - 89)) & 4095L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DataTypeContext extends ParserRuleContext {
		public DataTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dataType; }
	 
		public DataTypeContext() { }
		public void copyFrom(DataTypeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IntegerTypeContext extends DataTypeContext {
		public TerminalNode INTEGER() { return getToken(mus2Parser.INTEGER, 0); }
		public IntegerTypeContext(DataTypeContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SceneTypeContext extends DataTypeContext {
		public TerminalNode SCENE() { return getToken(mus2Parser.SCENE, 0); }
		public SceneTypeContext(DataTypeContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringTypeContext extends DataTypeContext {
		public TerminalNode STRING() { return getToken(mus2Parser.STRING, 0); }
		public StringTypeContext(DataTypeContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BeaconTypeContext extends DataTypeContext {
		public TerminalNode BEACON() { return getToken(mus2Parser.BEACON, 0); }
		public BeaconTypeContext(DataTypeContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ListTypeContext extends DataTypeContext {
		public TerminalNode LISTOF() { return getToken(mus2Parser.LISTOF, 0); }
		public DataTypeContext dataType() {
			return getRuleContext(DataTypeContext.class,0);
		}
		public ListTypeContext(DataTypeContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AngleTypeContext extends DataTypeContext {
		public TerminalNode ANGLE() { return getToken(mus2Parser.ANGLE, 0); }
		public AngleTypeContext(DataTypeContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BooleanTypeContext extends DataTypeContext {
		public TerminalNode BOOLEAN() { return getToken(mus2Parser.BOOLEAN, 0); }
		public BooleanTypeContext(DataTypeContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TargetTypeContext extends DataTypeContext {
		public TerminalNode TARGET() { return getToken(mus2Parser.TARGET, 0); }
		public TargetTypeContext(DataTypeContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PointTypeContext extends DataTypeContext {
		public TerminalNode POINT() { return getToken(mus2Parser.POINT, 0); }
		public PointTypeContext(DataTypeContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class WallTypeContext extends DataTypeContext {
		public TerminalNode WALL() { return getToken(mus2Parser.WALL, 0); }
		public WallTypeContext(DataTypeContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RealTypeContext extends DataTypeContext {
		public TerminalNode REAL() { return getToken(mus2Parser.REAL, 0); }
		public RealTypeContext(DataTypeContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PoseTypeContext extends DataTypeContext {
		public TerminalNode POSE() { return getToken(mus2Parser.POSE, 0); }
		public PoseTypeContext(DataTypeContext ctx) { copyFrom(ctx); }
	}

	public final DataTypeContext dataType() throws RecognitionException {
		DataTypeContext _localctx = new DataTypeContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_dataType);
		try {
			setState(413);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ANGLE:
				_localctx = new AngleTypeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(400);
				match(ANGLE);
				}
				break;
			case REAL:
				_localctx = new RealTypeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(401);
				match(REAL);
				}
				break;
			case INTEGER:
				_localctx = new IntegerTypeContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(402);
				match(INTEGER);
				}
				break;
			case STRING:
				_localctx = new StringTypeContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(403);
				match(STRING);
				}
				break;
			case SCENE:
				_localctx = new SceneTypeContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(404);
				match(SCENE);
				}
				break;
			case BOOLEAN:
				_localctx = new BooleanTypeContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(405);
				match(BOOLEAN);
				}
				break;
			case TARGET:
				_localctx = new TargetTypeContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(406);
				match(TARGET);
				}
				break;
			case POINT:
				_localctx = new PointTypeContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(407);
				match(POINT);
				}
				break;
			case BEACON:
				_localctx = new BeaconTypeContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(408);
				match(BEACON);
				}
				break;
			case POSE:
				_localctx = new PoseTypeContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(409);
				match(POSE);
				}
				break;
			case WALL:
				_localctx = new WallTypeContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(410);
				match(WALL);
				}
				break;
			case LISTOF:
				_localctx = new ListTypeContext(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(411);
				match(LISTOF);
				setState(412);
				dataType();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TextExprContext extends ParserRuleContext {
		public TextExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_textExpr; }
	 
		public TextExprContext() { }
		public void copyFrom(TextExprContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TextReadContext extends TextExprContext {
		public ReadCallContext readCall() {
			return getRuleContext(ReadCallContext.class,0);
		}
		public TextReadContext(TextExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TextDirectContext extends TextExprContext {
		public TerminalNode TEXT() { return getToken(mus2Parser.TEXT, 0); }
		public TextDirectContext(TextExprContext ctx) { copyFrom(ctx); }
	}

	public final TextExprContext textExpr() throws RecognitionException {
		TextExprContext _localctx = new TextExprContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_textExpr);
		try {
			setState(417);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case READ:
				_localctx = new TextReadContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(415);
				readCall();
				}
				break;
			case TEXT:
				_localctx = new TextDirectContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(416);
				match(TEXT);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LoadCallContext extends ParserRuleContext {
		public TerminalNode LOAD() { return getToken(mus2Parser.LOAD, 0); }
		public TextExprContext textExpr() {
			return getRuleContext(TextExprContext.class,0);
		}
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public LoadCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_loadCall; }
	}

	public final LoadCallContext loadCall() throws RecognitionException {
		LoadCallContext _localctx = new LoadCallContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_loadCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(419);
			match(LOAD);
			setState(422);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case READ:
			case TEXT:
				{
				setState(420);
				textExpr();
				}
				break;
			case NAME:
				{
				setState(421);
				match(NAME);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReadCallContext extends ParserRuleContext {
		public TerminalNode READ() { return getToken(mus2Parser.READ, 0); }
		public TextExprContext textExpr() {
			return getRuleContext(TextExprContext.class,0);
		}
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public ReadCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_readCall; }
	}

	public final ReadCallContext readCall() throws RecognitionException {
		ReadCallContext _localctx = new ReadCallContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_readCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(424);
			match(READ);
			setState(427);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case READ:
			case TEXT:
				{
				setState(425);
				textExpr();
				}
				break;
			case NAME:
				{
				setState(426);
				match(NAME);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RunCallContext extends ParserRuleContext {
		public TerminalNode RUN() { return getToken(mus2Parser.RUN, 0); }
		public List<TerminalNode> NAME() { return getTokens(mus2Parser.NAME); }
		public TerminalNode NAME(int i) {
			return getToken(mus2Parser.NAME, i);
		}
		public WithCallContext withCall() {
			return getRuleContext(WithCallContext.class,0);
		}
		public TerminalNode TO() { return getToken(mus2Parser.TO, 0); }
		public RunCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_runCall; }
	}

	public final RunCallContext runCall() throws RecognitionException {
		RunCallContext _localctx = new RunCallContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_runCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(429);
			match(RUN);
			setState(430);
			match(NAME);
			setState(432);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WITH) {
				{
				setState(431);
				withCall();
				}
			}

			setState(436);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TO) {
				{
				setState(434);
				match(TO);
				setState(435);
				match(NAME);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentContext extends ParserRuleContext {
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public TerminalNode EQUALS() { return getToken(mus2Parser.EQUALS, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public ArgumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argument; }
	}

	public final ArgumentContext argument() throws RecognitionException {
		ArgumentContext _localctx = new ArgumentContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_argument);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(438);
			match(NAME);
			setState(439);
			match(EQUALS);
			setState(440);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrintCallContext extends ParserRuleContext {
		public TerminalNode PRINT() { return getToken(mus2Parser.PRINT, 0); }
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(mus2Parser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(mus2Parser.COMMA, i);
		}
		public PrintCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_printCall; }
	}

	public final PrintCallContext printCall() throws RecognitionException {
		PrintCallContext _localctx = new PrintCallContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_printCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(442);
			match(PRINT);
			{
			setState(443);
			expr(0);
			}
			setState(448);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				{
				setState(444);
				match(COMMA);
				}
				{
				setState(445);
				expr(0);
				}
				}
				}
				setState(450);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AliasDefContext extends ParserRuleContext {
		public TerminalNode ALIAS() { return getToken(mus2Parser.ALIAS, 0); }
		public DataTypeContext dataType() {
			return getRuleContext(DataTypeContext.class,0);
		}
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public TerminalNode EQUALS() { return getToken(mus2Parser.EQUALS, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public AliasDefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_aliasDef; }
	}

	public final AliasDefContext aliasDef() throws RecognitionException {
		AliasDefContext _localctx = new AliasDefContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_aliasDef);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(451);
			match(ALIAS);
			setState(452);
			dataType();
			setState(453);
			match(NAME);
			setState(454);
			match(EQUALS);
			setState(455);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WhileCallContext extends ParserRuleContext {
		public TerminalNode WHILE() { return getToken(mus2Parser.WHILE, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode COLON() { return getToken(mus2Parser.COLON, 0); }
		public BodyContext body() {
			return getRuleContext(BodyContext.class,0);
		}
		public TerminalNode END() { return getToken(mus2Parser.END, 0); }
		public WhileCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileCall; }
	}

	public final WhileCallContext whileCall() throws RecognitionException {
		WhileCallContext _localctx = new WhileCallContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_whileCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(457);
			match(WHILE);
			setState(458);
			expr(0);
			setState(459);
			match(COLON);
			setState(460);
			body();
			setState(461);
			match(END);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfCallContext extends ParserRuleContext {
		public List<TerminalNode> IF() { return getTokens(mus2Parser.IF); }
		public TerminalNode IF(int i) {
			return getToken(mus2Parser.IF, i);
		}
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<TerminalNode> COLON() { return getTokens(mus2Parser.COLON); }
		public TerminalNode COLON(int i) {
			return getToken(mus2Parser.COLON, i);
		}
		public List<BodyContext> body() {
			return getRuleContexts(BodyContext.class);
		}
		public BodyContext body(int i) {
			return getRuleContext(BodyContext.class,i);
		}
		public TerminalNode END() { return getToken(mus2Parser.END, 0); }
		public List<TerminalNode> ELSE() { return getTokens(mus2Parser.ELSE); }
		public TerminalNode ELSE(int i) {
			return getToken(mus2Parser.ELSE, i);
		}
		public IfCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifCall; }
	}

	public final IfCallContext ifCall() throws RecognitionException {
		IfCallContext _localctx = new IfCallContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_ifCall);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(463);
			match(IF);
			setState(464);
			expr(0);
			setState(465);
			match(COLON);
			setState(466);
			body();
			setState(475);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(467);
					match(ELSE);
					setState(468);
					match(IF);
					setState(469);
					expr(0);
					setState(470);
					match(COLON);
					setState(471);
					body();
					}
					} 
				}
				setState(477);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,33,_ctx);
			}
			setState(480);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE) {
				{
				setState(478);
				match(ELSE);
				setState(479);
				body();
				}
			}

			setState(482);
			match(END);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForeachCallContext extends ParserRuleContext {
		public TerminalNode FOREACH() { return getToken(mus2Parser.FOREACH, 0); }
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public TerminalNode IN() { return getToken(mus2Parser.IN, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode COLON() { return getToken(mus2Parser.COLON, 0); }
		public BodyContext body() {
			return getRuleContext(BodyContext.class,0);
		}
		public TerminalNode END() { return getToken(mus2Parser.END, 0); }
		public ForeachCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_foreachCall; }
	}

	public final ForeachCallContext foreachCall() throws RecognitionException {
		ForeachCallContext _localctx = new ForeachCallContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_foreachCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(484);
			match(FOREACH);
			setState(485);
			match(NAME);
			setState(486);
			match(IN);
			setState(487);
			expr(0);
			setState(488);
			match(COLON);
			setState(489);
			body();
			setState(490);
			match(END);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TargetCallContext extends ParserRuleContext {
		public TargetCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_targetCall; }
	 
		public TargetCallContext() { }
		public void copyFrom(TargetCallContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TargetCountContext extends TargetCallContext {
		public TerminalNode TARGET() { return getToken(mus2Parser.TARGET, 0); }
		public TerminalNode COUNT() { return getToken(mus2Parser.COUNT, 0); }
		public TargetCountContext(TargetCallContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TargetSenseContext extends TargetCallContext {
		public TerminalNode TARGET() { return getToken(mus2Parser.TARGET, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode SENSE() { return getToken(mus2Parser.SENSE, 0); }
		public TargetSenseContext(TargetCallContext ctx) { copyFrom(ctx); }
	}

	public final TargetCallContext targetCall() throws RecognitionException {
		TargetCallContext _localctx = new TargetCallContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_targetCall);
		try {
			setState(498);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,35,_ctx) ) {
			case 1:
				_localctx = new TargetSenseContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(492);
				match(TARGET);
				setState(493);
				expr(0);
				setState(494);
				match(SENSE);
				}
				break;
			case 2:
				_localctx = new TargetCountContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(496);
				match(TARGET);
				setState(497);
				match(COUNT);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FloorCallContext extends ParserRuleContext {
		public TerminalNode FLOOR() { return getToken(mus2Parser.FLOOR, 0); }
		public TerminalNode SENSE() { return getToken(mus2Parser.SENSE, 0); }
		public FloorCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_floorCall; }
	}

	public final FloorCallContext floorCall() throws RecognitionException {
		FloorCallContext _localctx = new FloorCallContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_floorCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(500);
			match(FLOOR);
			setState(501);
			match(SENSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GpsCallContext extends ParserRuleContext {
		public TerminalNode GPS() { return getToken(mus2Parser.GPS, 0); }
		public TerminalNode SENSE() { return getToken(mus2Parser.SENSE, 0); }
		public GpsCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_gpsCall; }
	}

	public final GpsCallContext gpsCall() throws RecognitionException {
		GpsCallContext _localctx = new GpsCallContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_gpsCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(503);
			match(GPS);
			setState(504);
			match(SENSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InfraredCallContext extends ParserRuleContext {
		public TerminalNode INFRARED() { return getToken(mus2Parser.INFRARED, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode SENSE() { return getToken(mus2Parser.SENSE, 0); }
		public InfraredCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_infraredCall; }
	}

	public final InfraredCallContext infraredCall() throws RecognitionException {
		InfraredCallContext _localctx = new InfraredCallContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_infraredCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(506);
			match(INFRARED);
			setState(507);
			expr(0);
			setState(508);
			match(SENSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BumperCallContext extends ParserRuleContext {
		public TerminalNode BUMPER() { return getToken(mus2Parser.BUMPER, 0); }
		public TerminalNode SENSE() { return getToken(mus2Parser.SENSE, 0); }
		public BumperCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bumperCall; }
	}

	public final BumperCallContext bumperCall() throws RecognitionException {
		BumperCallContext _localctx = new BumperCallContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_bumperCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(510);
			match(BUMPER);
			setState(511);
			match(SENSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExportContext extends ParserRuleContext {
		public TerminalNode EXPORT() { return getToken(mus2Parser.EXPORT, 0); }
		public TerminalNode NAME() { return getToken(mus2Parser.NAME, 0); }
		public TerminalNode TO() { return getToken(mus2Parser.TO, 0); }
		public FiletypeContext filetype() {
			return getRuleContext(FiletypeContext.class,0);
		}
		public ExportContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_export; }
	}

	public final ExportContext export() throws RecognitionException {
		ExportContext _localctx = new ExportContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_export);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(513);
			match(EXPORT);
			setState(514);
			match(NAME);
			setState(515);
			match(TO);
			setState(516);
			filetype();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FiletypeContext extends ParserRuleContext {
		public FiletypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_filetype; }
	 
		public FiletypeContext() { }
		public void copyFrom(FiletypeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class XMLFileTypeContext extends FiletypeContext {
		public TerminalNode XML() { return getToken(mus2Parser.XML, 0); }
		public XMLFileTypeContext(FiletypeContext ctx) { copyFrom(ctx); }
	}

	public final FiletypeContext filetype() throws RecognitionException {
		FiletypeContext _localctx = new FiletypeContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_filetype);
		try {
			_localctx = new XMLFileTypeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(518);
			match(XML);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 31:
			return expr_sempred((ExprContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expr_sempred(ExprContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 17);
		case 1:
			return precpred(_ctx, 16);
		case 2:
			return precpred(_ctx, 15);
		case 3:
			return precpred(_ctx, 14);
		case 4:
			return precpred(_ctx, 13);
		case 5:
			return precpred(_ctx, 12);
		case 6:
			return precpred(_ctx, 11);
		case 7:
			return precpred(_ctx, 10);
		case 8:
			return precpred(_ctx, 9);
		case 9:
			return precpred(_ctx, 26);
		case 10:
			return precpred(_ctx, 24);
		case 11:
			return precpred(_ctx, 5);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001o\u0209\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007,\u0002"+
		"-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u00071\u0002"+
		"2\u00072\u00023\u00073\u0001\u0000\u0005\u0000j\b\u0000\n\u0000\f\u0000"+
		"m\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0002"+
		"\u0001\u0002\u0003\u0002u\b\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0005\u0004\u0082\b\u0004\n\u0004\f\u0004\u0085"+
		"\t\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u008a\b\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0003\u0005\u0094\b\u0005\u0001\u0006\u0005\u0006"+
		"\u0097\b\u0006\n\u0006\f\u0006\u009a\t\u0006\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u00a2\b\u0007\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0003\b\u00af\b\b\u0001\t\u0001\t\u0001\t\u0005\t\u00b4\b\t"+
		"\n\t\f\t\u00b7\t\t\u0001\n\u0001\n\u0001\n\u0003\n\u00bc\b\n\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0003\f\u00c4\b\f"+
		"\u0001\r\u0001\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000e\u0003"+
		"\u000e\u00cd\b\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u00de"+
		"\b\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0005\u0013\u00e8\b\u0013\n\u0013\f\u0013"+
		"\u00eb\t\u0013\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014\u0003\u0014"+
		"\u00f1\b\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0017"+
		"\u0001\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018"+
		"\u0003\u0018\u0104\b\u0018\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0003\u0019\u010c\b\u0019\u0001\u001a\u0001\u001a"+
		"\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a"+
		"\u0003\u001a\u0116\b\u001a\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b"+
		"\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0003\u001b"+
		"\u0121\b\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0003\u001c"+
		"\u012d\b\u001c\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001e"+
		"\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001f\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f"+
		"\u0005\u001f\u0152\b\u001f\n\u001f\f\u001f\u0155\t\u001f\u0001\u001f\u0001"+
		"\u001f\u0001\u001f\u0003\u001f\u015a\b\u001f\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0003\u001f\u017a\b\u001f\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0005\u001f\u0183\b\u001f\n\u001f\f\u001f\u0186\t\u001f\u0001 "+
		"\u0001 \u0001 \u0004 \u018b\b \u000b \f \u018c\u0001!\u0001!\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0003\"\u019e\b\"\u0001#\u0001#\u0003#\u01a2\b#\u0001"+
		"$\u0001$\u0001$\u0003$\u01a7\b$\u0001%\u0001%\u0001%\u0003%\u01ac\b%\u0001"+
		"&\u0001&\u0001&\u0003&\u01b1\b&\u0001&\u0001&\u0003&\u01b5\b&\u0001\'"+
		"\u0001\'\u0001\'\u0001\'\u0001(\u0001(\u0001(\u0001(\u0005(\u01bf\b(\n"+
		"(\f(\u01c2\t(\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001*\u0001*"+
		"\u0001*\u0001*\u0001*\u0001*\u0001+\u0001+\u0001+\u0001+\u0001+\u0001"+
		"+\u0001+\u0001+\u0001+\u0001+\u0005+\u01da\b+\n+\f+\u01dd\t+\u0001+\u0001"+
		"+\u0003+\u01e1\b+\u0001+\u0001+\u0001,\u0001,\u0001,\u0001,\u0001,\u0001"+
		",\u0001,\u0001,\u0001-\u0001-\u0001-\u0001-\u0001-\u0001-\u0003-\u01f3"+
		"\b-\u0001.\u0001.\u0001.\u0001/\u0001/\u0001/\u00010\u00010\u00010\u0001"+
		"0\u00011\u00011\u00011\u00012\u00012\u00012\u00012\u00012\u00013\u0001"+
		"3\u00013\u0000\u0001>4\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012"+
		"\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02468:<>@BDFHJLNPRTVXZ\\"+
		"^`bdf\u0000\n\u0001\u0000\u0015\u0016\u0001\u0000\u000f\u0010\u0001\u0000"+
		"\u0019\u001b\u0001\u0000\u001a\u001b\u0001\u0000GH\u0001\u0000AB\u0002"+
		"\u0000CDII\u0001\u0000MN\u0002\u0000EETX\u0001\u0000Yd\u0230\u0000k\u0001"+
		"\u0000\u0000\u0000\u0002p\u0001\u0000\u0000\u0000\u0004t\u0001\u0000\u0000"+
		"\u0000\u0006v\u0001\u0000\u0000\u0000\b{\u0001\u0000\u0000\u0000\n\u008e"+
		"\u0001\u0000\u0000\u0000\f\u0098\u0001\u0000\u0000\u0000\u000e\u00a1\u0001"+
		"\u0000\u0000\u0000\u0010\u00ae\u0001\u0000\u0000\u0000\u0012\u00b0\u0001"+
		"\u0000\u0000\u0000\u0014\u00bb\u0001\u0000\u0000\u0000\u0016\u00bd\u0001"+
		"\u0000\u0000\u0000\u0018\u00c1\u0001\u0000\u0000\u0000\u001a\u00c5\u0001"+
		"\u0000\u0000\u0000\u001c\u00c9\u0001\u0000\u0000\u0000\u001e\u00ce\u0001"+
		"\u0000\u0000\u0000 \u00d2\u0001\u0000\u0000\u0000\"\u00dd\u0001\u0000"+
		"\u0000\u0000$\u00df\u0001\u0000\u0000\u0000&\u00e3\u0001\u0000\u0000\u0000"+
		"(\u00ee\u0001\u0000\u0000\u0000*\u00f5\u0001\u0000\u0000\u0000,\u00f9"+
		"\u0001\u0000\u0000\u0000.\u00fc\u0001\u0000\u0000\u00000\u00fe\u0001\u0000"+
		"\u0000\u00002\u010b\u0001\u0000\u0000\u00004\u0115\u0001\u0000\u0000\u0000"+
		"6\u0120\u0001\u0000\u0000\u00008\u012c\u0001\u0000\u0000\u0000:\u012e"+
		"\u0001\u0000\u0000\u0000<\u0132\u0001\u0000\u0000\u0000>\u0159\u0001\u0000"+
		"\u0000\u0000@\u0187\u0001\u0000\u0000\u0000B\u018e\u0001\u0000\u0000\u0000"+
		"D\u019d\u0001\u0000\u0000\u0000F\u01a1\u0001\u0000\u0000\u0000H\u01a3"+
		"\u0001\u0000\u0000\u0000J\u01a8\u0001\u0000\u0000\u0000L\u01ad\u0001\u0000"+
		"\u0000\u0000N\u01b6\u0001\u0000\u0000\u0000P\u01ba\u0001\u0000\u0000\u0000"+
		"R\u01c3\u0001\u0000\u0000\u0000T\u01c9\u0001\u0000\u0000\u0000V\u01cf"+
		"\u0001\u0000\u0000\u0000X\u01e4\u0001\u0000\u0000\u0000Z\u01f2\u0001\u0000"+
		"\u0000\u0000\\\u01f4\u0001\u0000\u0000\u0000^\u01f7\u0001\u0000\u0000"+
		"\u0000`\u01fa\u0001\u0000\u0000\u0000b\u01fe\u0001\u0000\u0000\u0000d"+
		"\u0201\u0001\u0000\u0000\u0000f\u0206\u0001\u0000\u0000\u0000hj\u0003"+
		"\u0002\u0001\u0000ih\u0001\u0000\u0000\u0000jm\u0001\u0000\u0000\u0000"+
		"ki\u0001\u0000\u0000\u0000kl\u0001\u0000\u0000\u0000ln\u0001\u0000\u0000"+
		"\u0000mk\u0001\u0000\u0000\u0000no\u0005\u0000\u0000\u0001o\u0001\u0001"+
		"\u0000\u0000\u0000pq\u0003\u0004\u0002\u0000q\u0003\u0001\u0000\u0000"+
		"\u0000ru\u0003\u0006\u0003\u0000su\u0003\b\u0004\u0000tr\u0001\u0000\u0000"+
		"\u0000ts\u0001\u0000\u0000\u0000u\u0005\u0001\u0000\u0000\u0000vw\u0005"+
		"\u0006\u0000\u0000wx\u0005\t\u0000\u0000xy\u0003\f\u0006\u0000yz\u0005"+
		"\b\u0000\u0000z\u0007\u0001\u0000\u0000\u0000{|\u0005\u0012\u0000\u0000"+
		"|}\u0005k\u0000\u0000}\u0083\u0005\t\u0000\u0000~\u007f\u00030\u0018\u0000"+
		"\u007f\u0080\u0005\n\u0000\u0000\u0080\u0082\u0001\u0000\u0000\u0000\u0081"+
		"~\u0001\u0000\u0000\u0000\u0082\u0085\u0001\u0000\u0000\u0000\u0083\u0081"+
		"\u0001\u0000\u0000\u0000\u0083\u0084\u0001\u0000\u0000\u0000\u0084\u0089"+
		"\u0001\u0000\u0000\u0000\u0085\u0083\u0001\u0000\u0000\u0000\u0086\u0087"+
		"\u0003\n\u0005\u0000\u0087\u0088\u0005\n\u0000\u0000\u0088\u008a\u0001"+
		"\u0000\u0000\u0000\u0089\u0086\u0001\u0000\u0000\u0000\u0089\u008a\u0001"+
		"\u0000\u0000\u0000\u008a\u008b\u0001\u0000\u0000\u0000\u008b\u008c\u0003"+
		"\f\u0006\u0000\u008c\u008d\u0005\b\u0000\u0000\u008d\t\u0001\u0000\u0000"+
		"\u0000\u008e\u008f\u0005\u0005\u0000\u0000\u008f\u0090\u0003D\"\u0000"+
		"\u0090\u0093\u0005k\u0000\u0000\u0091\u0092\u0005E\u0000\u0000\u0092\u0094"+
		"\u0003>\u001f\u0000\u0093\u0091\u0001\u0000\u0000\u0000\u0093\u0094\u0001"+
		"\u0000\u0000\u0000\u0094\u000b\u0001\u0000\u0000\u0000\u0095\u0097\u0003"+
		"\u000e\u0007\u0000\u0096\u0095\u0001\u0000\u0000\u0000\u0097\u009a\u0001"+
		"\u0000\u0000\u0000\u0098\u0096\u0001\u0000\u0000\u0000\u0098\u0099\u0001"+
		"\u0000\u0000\u0000\u0099\r\u0001\u0000\u0000\u0000\u009a\u0098\u0001\u0000"+
		"\u0000\u0000\u009b\u009c\u0003\u0010\b\u0000\u009c\u009d\u0005\n\u0000"+
		"\u0000\u009d\u00a2\u0001\u0000\u0000\u0000\u009e\u00a2\u0003T*\u0000\u009f"+
		"\u00a2\u0003V+\u0000\u00a0\u00a2\u0003X,\u0000\u00a1\u009b\u0001\u0000"+
		"\u0000\u0000\u00a1\u009e\u0001\u0000\u0000\u0000\u00a1\u009f\u0001\u0000"+
		"\u0000\u0000\u00a1\u00a0\u0001\u0000\u0000\u0000\u00a2\u000f\u0001\u0000"+
		"\u0000\u0000\u00a3\u00af\u0003\u0018\f\u0000\u00a4\u00af\u0003P(\u0000"+
		"\u00a5\u00af\u0003d2\u0000\u00a6\u00af\u0003 \u0010\u0000\u00a7\u00af"+
		"\u0003\"\u0011\u0000\u00a8\u00af\u0003\u001c\u000e\u0000\u00a9\u00af\u0003"+
		"\u001e\u000f\u0000\u00aa\u00af\u0003.\u0017\u0000\u00ab\u00af\u0003L&"+
		"\u0000\u00ac\u00af\u0003R)\u0000\u00ad\u00af\u0003\u0012\t\u0000\u00ae"+
		"\u00a3\u0001\u0000\u0000\u0000\u00ae\u00a4\u0001\u0000\u0000\u0000\u00ae"+
		"\u00a5\u0001\u0000\u0000\u0000\u00ae\u00a6\u0001\u0000\u0000\u0000\u00ae"+
		"\u00a7\u0001\u0000\u0000\u0000\u00ae\u00a8\u0001\u0000\u0000\u0000\u00ae"+
		"\u00a9\u0001\u0000\u0000\u0000\u00ae\u00aa\u0001\u0000\u0000\u0000\u00ae"+
		"\u00ab\u0001\u0000\u0000\u0000\u00ae\u00ac\u0001\u0000\u0000\u0000\u00ae"+
		"\u00ad\u0001\u0000\u0000\u0000\u00af\u0011\u0001\u0000\u0000\u0000\u00b0"+
		"\u00b5\u0003\u0014\n\u0000\u00b1\u00b2\u0005A\u0000\u0000\u00b2\u00b4"+
		"\u0003\u0014\n\u0000\u00b3\u00b1\u0001\u0000\u0000\u0000\u00b4\u00b7\u0001"+
		"\u0000\u0000\u0000\u00b5\u00b3\u0001\u0000\u0000\u0000\u00b5\u00b6\u0001"+
		"\u0000\u0000\u0000\u00b6\u0013\u0001\u0000\u0000\u0000\u00b7\u00b5\u0001"+
		"\u0000\u0000\u0000\u00b8\u00bc\u0003*\u0015\u0000\u00b9\u00bc\u0003(\u0014"+
		"\u0000\u00ba\u00bc\u0003\u0016\u000b\u0000\u00bb\u00b8\u0001\u0000\u0000"+
		"\u0000\u00bb\u00b9\u0001\u0000\u0000\u0000\u00bb\u00ba\u0001\u0000\u0000"+
		"\u0000\u00bc\u0015\u0001\u0000\u0000\u0000\u00bd\u00be\u0005$\u0000\u0000"+
		"\u00be\u00bf\u0007\u0000\u0000\u0000\u00bf\u00c0\u0003>\u001f\u0000\u00c0"+
		"\u0017\u0001\u0000\u0000\u0000\u00c1\u00c3\u0005\f\u0000\u0000\u00c2\u00c4"+
		"\u0003&\u0013\u0000\u00c3\u00c2\u0001\u0000\u0000\u0000\u00c3\u00c4\u0001"+
		"\u0000\u0000\u0000\u00c4\u0019\u0001\u0000\u0000\u0000\u00c5\u00c6\u0007"+
		"\u0001\u0000\u0000\u00c6\u00c7\u0003D\"\u0000\u00c7\u00c8\u0005k\u0000"+
		"\u0000\u00c8\u001b\u0001\u0000\u0000\u0000\u00c9\u00cc\u0003\u001a\r\u0000"+
		"\u00ca\u00cb\u0005E\u0000\u0000\u00cb\u00cd\u0003>\u001f\u0000\u00cc\u00ca"+
		"\u0001\u0000\u0000\u0000\u00cc\u00cd\u0001\u0000\u0000\u0000\u00cd\u001d"+
		"\u0001\u0000\u0000\u0000\u00ce\u00cf\u0005k\u0000\u0000\u00cf\u00d0\u0005"+
		"F\u0000\u0000\u00d0\u00d1\u0003>\u001f\u0000\u00d1\u001f\u0001\u0000\u0000"+
		"\u0000\u00d2\u00d3\u0005\u0013\u0000\u0000\u00d3\u00d4\u0003>\u001f\u0000"+
		"\u00d4!\u0001\u0000\u0000\u0000\u00d5\u00d6\u0005\u0018\u0000\u0000\u00d6"+
		"\u00d7\u0007\u0002\u0000\u0000\u00d7\u00d8\u0005\u001c\u0000\u0000\u00d8"+
		"\u00de\u00056\u0000\u0000\u00d9\u00da\u0005\u0018\u0000\u0000\u00da\u00db"+
		"\u0007\u0003\u0000\u0000\u00db\u00dc\u0005\u001c\u0000\u0000\u00dc\u00de"+
		"\u00057\u0000\u0000\u00dd\u00d5\u0001\u0000\u0000\u0000\u00dd\u00d9\u0001"+
		"\u0000\u0000\u0000\u00de#\u0001\u0000\u0000\u0000\u00df\u00e0\u0007\u0002"+
		"\u0000\u0000\u00e0\u00e1\u0005\u001c\u0000\u0000\u00e1\u00e2\u0005!\u0000"+
		"\u0000\u00e2%\u0001\u0000\u0000\u0000\u00e3\u00e9\u0005\r\u0000\u0000"+
		"\u00e4\u00e5\u0003N\'\u0000\u00e5\u00e6\u0005\u0011\u0000\u0000\u00e6"+
		"\u00e8\u0001\u0000\u0000\u0000\u00e7\u00e4\u0001\u0000\u0000\u0000\u00e8"+
		"\u00eb\u0001\u0000\u0000\u0000\u00e9\u00e7\u0001\u0000\u0000\u0000\u00e9"+
		"\u00ea\u0001\u0000\u0000\u0000\u00ea\u00ec\u0001\u0000\u0000\u0000\u00eb"+
		"\u00e9\u0001\u0000\u0000\u0000\u00ec\u00ed\u0003N\'\u0000\u00ed\'\u0001"+
		"\u0000\u0000\u0000\u00ee\u00f0\u0005\u0014\u0000\u0000\u00ef\u00f1\u0007"+
		"\u0000\u0000\u0000\u00f0\u00ef\u0001\u0000\u0000\u0000\u00f0\u00f1\u0001"+
		"\u0000\u0000\u0000\u00f1\u00f2\u0001\u0000\u0000\u0000\u00f2\u00f3\u0005"+
		"\u0017\u0000\u0000\u00f3\u00f4\u0003>\u001f\u0000\u00f4)\u0001\u0000\u0000"+
		"\u0000\u00f5\u00f6\u0005\u001d\u0000\u0000\u00f6\u00f7\u0005\u0017\u0000"+
		"\u0000\u00f7\u00f8\u0003>\u001f\u0000\u00f8+\u0001\u0000\u0000\u0000\u00f9"+
		"\u00fa\u0005 \u0000\u0000\u00fa\u00fb\u0005!\u0000\u0000\u00fb-\u0001"+
		"\u0000\u0000\u0000\u00fc\u00fd\u0005\u001e\u0000\u0000\u00fd/\u0001\u0000"+
		"\u0000\u0000\u00fe\u00ff\u0005\u001f\u0000\u0000\u00ff\u0100\u0003D\""+
		"\u0000\u0100\u0103\u0005k\u0000\u0000\u0101\u0102\u0005E\u0000\u0000\u0102"+
		"\u0104\u0003>\u001f\u0000\u0103\u0101\u0001\u0000\u0000\u0000\u0103\u0104"+
		"\u0001\u0000\u0000\u0000\u01041\u0001\u0000\u0000\u0000\u0105\u0106\u0005"+
		"\"\u0000\u0000\u0106\u0107\u0003>\u001f\u0000\u0107\u0108\u0005!\u0000"+
		"\u0000\u0108\u010c\u0001\u0000\u0000\u0000\u0109\u010a\u0005\"\u0000\u0000"+
		"\u010a\u010c\u0005#\u0000\u0000\u010b\u0105\u0001\u0000\u0000\u0000\u010b"+
		"\u0109\u0001\u0000\u0000\u0000\u010c3\u0001\u0000\u0000\u0000\u010d\u0116"+
		"\u0003,\u0016\u0000\u010e\u0116\u00032\u0019\u0000\u010f\u0116\u0003Z"+
		"-\u0000\u0110\u0116\u0003\\.\u0000\u0111\u0116\u0003^/\u0000\u0112\u0116"+
		"\u0003`0\u0000\u0113\u0116\u0003b1\u0000\u0114\u0116\u0003$\u0012\u0000"+
		"\u0115\u010d\u0001\u0000\u0000\u0000\u0115\u010e\u0001\u0000\u0000\u0000"+
		"\u0115\u010f\u0001\u0000\u0000\u0000\u0115\u0110\u0001\u0000\u0000\u0000"+
		"\u0115\u0111\u0001\u0000\u0000\u0000\u0115\u0112\u0001\u0000\u0000\u0000"+
		"\u0115\u0113\u0001\u0000\u0000\u0000\u0115\u0114\u0001\u0000\u0000\u0000"+
		"\u01165\u0001\u0000\u0000\u0000\u0117\u0121\u0005k\u0000\u0000\u0118\u0121"+
		"\u0003@ \u0000\u0119\u011a\u00052\u0000\u0000\u011a\u011b\u0003>\u001f"+
		"\u0000\u011b\u011c\u0005\u0011\u0000\u0000\u011c\u011d\u0003>\u001f\u0000"+
		"\u011d\u011e\u00053\u0000\u0000\u011e\u0121\u0001\u0000\u0000\u0000\u011f"+
		"\u0121\u0003^/\u0000\u0120\u0117\u0001\u0000\u0000\u0000\u0120\u0118\u0001"+
		"\u0000\u0000\u0000\u0120\u0119\u0001\u0000\u0000\u0000\u0120\u011f\u0001"+
		"\u0000\u0000\u0000\u01217\u0001\u0000\u0000\u0000\u0122\u012d\u0005k\u0000"+
		"\u0000\u0123\u012d\u0003@ \u0000\u0124\u0125\u00052\u0000\u0000\u0125"+
		"\u0126\u0003>\u001f\u0000\u0126\u0127\u0005\u0011\u0000\u0000\u0127\u0128"+
		"\u0003>\u001f\u0000\u0128\u0129\u0005\u0011\u0000\u0000\u0129\u012a\u0003"+
		">\u001f\u0000\u012a\u012b\u00053\u0000\u0000\u012b\u012d\u0001\u0000\u0000"+
		"\u0000\u012c\u0122\u0001\u0000\u0000\u0000\u012c\u0123\u0001\u0000\u0000"+
		"\u0000\u012c\u0124\u0001\u0000\u0000\u0000\u012d9\u0001\u0000\u0000\u0000"+
		"\u012e\u012f\u00036\u001b\u0000\u012f\u0130\u0005K\u0000\u0000\u0130\u0131"+
		"\u00036\u001b\u0000\u0131;\u0001\u0000\u0000\u0000\u0132\u0133\u0003D"+
		"\"\u0000\u0133\u0134\u00052\u0000\u0000\u0134\u0135\u0003>\u001f\u0000"+
		"\u0135\u0136\u00053\u0000\u0000\u0136=\u0001\u0000\u0000\u0000\u0137\u0138"+
		"\u0006\u001f\uffff\uffff\u0000\u0138\u0139\u00052\u0000\u0000\u0139\u013a"+
		"\u0003>\u001f\u0000\u013a\u013b\u00053\u0000\u0000\u013b\u015a\u0001\u0000"+
		"\u0000\u0000\u013c\u013d\u0007\u0004\u0000\u0000\u013d\u015a\u0003>\u001f"+
		"\u001c\u013e\u013f\u0007\u0005\u0000\u0000\u013f\u015a\u0003>\u001f\u001b"+
		"\u0140\u0141\u0005L\u0000\u0000\u0141\u015a\u0003>\u001f\u0019\u0142\u015a"+
		"\u0003:\u001d\u0000\u0143\u015a\u00034\u001a\u0000\u0144\u015a\u0005k"+
		"\u0000\u0000\u0145\u015a\u0005h\u0000\u0000\u0146\u015a\u0005f\u0000\u0000"+
		"\u0147\u015a\u0005e\u0000\u0000\u0148\u015a\u00036\u001b\u0000\u0149\u015a"+
		"\u00038\u001c\u0000\u014a\u015a\u0003@ \u0000\u014b\u015a\u0003F#\u0000"+
		"\u014c\u015a\u0003H$\u0000\u014d\u014e\u00054\u0000\u0000\u014e\u0153"+
		"\u0003>\u001f\u0000\u014f\u0150\u0005\u0011\u0000\u0000\u0150\u0152\u0003"+
		">\u001f\u0000\u0151\u014f\u0001\u0000\u0000\u0000\u0152\u0155\u0001\u0000"+
		"\u0000\u0000\u0153\u0151\u0001\u0000\u0000\u0000\u0153\u0154\u0001\u0000"+
		"\u0000\u0000\u0154\u0156\u0001\u0000\u0000\u0000\u0155\u0153\u0001\u0000"+
		"\u0000\u0000\u0156\u0157\u00055\u0000\u0000\u0157\u015a\u0001\u0000\u0000"+
		"\u0000\u0158\u015a\u0003<\u001e\u0000\u0159\u0137\u0001\u0000\u0000\u0000"+
		"\u0159\u013c\u0001\u0000\u0000\u0000\u0159\u013e\u0001\u0000\u0000\u0000"+
		"\u0159\u0140\u0001\u0000\u0000\u0000\u0159\u0142\u0001\u0000\u0000\u0000"+
		"\u0159\u0143\u0001\u0000\u0000\u0000\u0159\u0144\u0001\u0000\u0000\u0000"+
		"\u0159\u0145\u0001\u0000\u0000\u0000\u0159\u0146\u0001\u0000\u0000\u0000"+
		"\u0159\u0147\u0001\u0000\u0000\u0000\u0159\u0148\u0001\u0000\u0000\u0000"+
		"\u0159\u0149\u0001\u0000\u0000\u0000\u0159\u014a\u0001\u0000\u0000\u0000"+
		"\u0159\u014b\u0001\u0000\u0000\u0000\u0159\u014c\u0001\u0000\u0000\u0000"+
		"\u0159\u014d\u0001\u0000\u0000\u0000\u0159\u0158\u0001\u0000\u0000\u0000"+
		"\u015a\u0184\u0001\u0000\u0000\u0000\u015b\u015c\n\u0011\u0000\u0000\u015c"+
		"\u015d\u0007\u0006\u0000\u0000\u015d\u0183\u0003>\u001f\u0012\u015e\u015f"+
		"\n\u0010\u0000\u0000\u015f\u0160\u0007\u0005\u0000\u0000\u0160\u0183\u0003"+
		">\u001f\u0011\u0161\u0162\n\u000f\u0000\u0000\u0162\u0163\u0007\u0007"+
		"\u0000\u0000\u0163\u0183\u0003>\u001f\u0010\u0164\u0165\n\u000e\u0000"+
		"\u0000\u0165\u0166\u0005O\u0000\u0000\u0166\u0183\u0003>\u001f\u000f\u0167"+
		"\u0168\n\r\u0000\u0000\u0168\u0169\u0005P\u0000\u0000\u0169\u0183\u0003"+
		">\u001f\u000e\u016a\u016b\n\f\u0000\u0000\u016b\u016c\u0005Q\u0000\u0000"+
		"\u016c\u0183\u0003>\u001f\r\u016d\u016e\n\u000b\u0000\u0000\u016e\u016f"+
		"\u0007\b\u0000\u0000\u016f\u0183\u0003>\u001f\f\u0170\u0171\n\n\u0000"+
		"\u0000\u0171\u0172\u0005R\u0000\u0000\u0172\u0183\u0003>\u001f\u000b\u0173"+
		"\u0174\n\t\u0000\u0000\u0174\u0175\u0005S\u0000\u0000\u0175\u0183\u0003"+
		">\u001f\n\u0176\u0179\n\u001a\u0000\u0000\u0177\u017a\u0005G\u0000\u0000"+
		"\u0178\u017a\u0005H\u0000\u0000\u0179\u0177\u0001\u0000\u0000\u0000\u0179"+
		"\u0178\u0001\u0000\u0000\u0000\u017a\u0183\u0001\u0000\u0000\u0000\u017b"+
		"\u017c\n\u0018\u0000\u0000\u017c\u0183\u00051\u0000\u0000\u017d\u017e"+
		"\n\u0005\u0000\u0000\u017e\u017f\u00054\u0000\u0000\u017f\u0180\u0003"+
		">\u001f\u0000\u0180\u0181\u00055\u0000\u0000\u0181\u0183\u0001\u0000\u0000"+
		"\u0000\u0182\u015b\u0001\u0000\u0000\u0000\u0182\u015e\u0001\u0000\u0000"+
		"\u0000\u0182\u0161\u0001\u0000\u0000\u0000\u0182\u0164\u0001\u0000\u0000"+
		"\u0000\u0182\u0167\u0001\u0000\u0000\u0000\u0182\u016a\u0001\u0000\u0000"+
		"\u0000\u0182\u016d\u0001\u0000\u0000\u0000\u0182\u0170\u0001\u0000\u0000"+
		"\u0000\u0182\u0173\u0001\u0000\u0000\u0000\u0182\u0176\u0001\u0000\u0000"+
		"\u0000\u0182\u017b\u0001\u0000\u0000\u0000\u0182\u017d\u0001\u0000\u0000"+
		"\u0000\u0183\u0186\u0001\u0000\u0000\u0000\u0184\u0182\u0001\u0000\u0000"+
		"\u0000\u0184\u0185\u0001\u0000\u0000\u0000\u0185?\u0001\u0000\u0000\u0000"+
		"\u0186\u0184\u0001\u0000\u0000\u0000\u0187\u018a\u0005k\u0000\u0000\u0188"+
		"\u0189\u0005J\u0000\u0000\u0189\u018b\u0003B!\u0000\u018a\u0188\u0001"+
		"\u0000\u0000\u0000\u018b\u018c\u0001\u0000\u0000\u0000\u018c\u018a\u0001"+
		"\u0000\u0000\u0000\u018c\u018d\u0001\u0000\u0000\u0000\u018dA\u0001\u0000"+
		"\u0000\u0000\u018e\u018f\u0007\t\u0000\u0000\u018fC\u0001\u0000\u0000"+
		"\u0000\u0190\u019e\u00058\u0000\u0000\u0191\u019e\u00059\u0000\u0000\u0192"+
		"\u019e\u0005:\u0000\u0000\u0193\u019e\u0005;\u0000\u0000\u0194\u019e\u0005"+
		"<\u0000\u0000\u0195\u019e\u0005=\u0000\u0000\u0196\u019e\u0005+\u0000"+
		"\u0000\u0197\u019e\u0005>\u0000\u0000\u0198\u019e\u0005\"\u0000\u0000"+
		"\u0199\u019e\u0005?\u0000\u0000\u019a\u019e\u0005,\u0000\u0000\u019b\u019c"+
		"\u0005@\u0000\u0000\u019c\u019e\u0003D\"\u0000\u019d\u0190\u0001\u0000"+
		"\u0000\u0000\u019d\u0191\u0001\u0000\u0000\u0000\u019d\u0192\u0001\u0000"+
		"\u0000\u0000\u019d\u0193\u0001\u0000\u0000\u0000\u019d\u0194\u0001\u0000"+
		"\u0000\u0000\u019d\u0195\u0001\u0000\u0000\u0000\u019d\u0196\u0001\u0000"+
		"\u0000\u0000\u019d\u0197\u0001\u0000\u0000\u0000\u019d\u0198\u0001\u0000"+
		"\u0000\u0000\u019d\u0199\u0001\u0000\u0000\u0000\u019d\u019a\u0001\u0000"+
		"\u0000\u0000\u019d\u019b\u0001\u0000\u0000\u0000\u019eE\u0001\u0000\u0000"+
		"\u0000\u019f\u01a2\u0003J%\u0000\u01a0\u01a2\u0005g\u0000\u0000\u01a1"+
		"\u019f\u0001\u0000\u0000\u0000\u01a1\u01a0\u0001\u0000\u0000\u0000\u01a2"+
		"G\u0001\u0000\u0000\u0000\u01a3\u01a6\u0005\u0003\u0000\u0000\u01a4\u01a7"+
		"\u0003F#\u0000\u01a5\u01a7\u0005k\u0000\u0000\u01a6\u01a4\u0001\u0000"+
		"\u0000\u0000\u01a6\u01a5\u0001\u0000\u0000\u0000\u01a7I\u0001\u0000\u0000"+
		"\u0000\u01a8\u01ab\u0005\u0004\u0000\u0000\u01a9\u01ac\u0003F#\u0000\u01aa"+
		"\u01ac\u0005k\u0000\u0000\u01ab\u01a9\u0001\u0000\u0000\u0000\u01ab\u01aa"+
		"\u0001\u0000\u0000\u0000\u01acK\u0001\u0000\u0000\u0000\u01ad\u01ae\u0005"+
		"\u000b\u0000\u0000\u01ae\u01b0\u0005k\u0000\u0000\u01af\u01b1\u0003&\u0013"+
		"\u0000\u01b0\u01af\u0001\u0000\u0000\u0000\u01b0\u01b1\u0001\u0000\u0000"+
		"\u0000\u01b1\u01b4\u0001\u0000\u0000\u0000\u01b2\u01b3\u0005\u0007\u0000"+
		"\u0000\u01b3\u01b5\u0005k\u0000\u0000\u01b4\u01b2\u0001\u0000\u0000\u0000"+
		"\u01b4\u01b5\u0001\u0000\u0000\u0000\u01b5M\u0001\u0000\u0000\u0000\u01b6"+
		"\u01b7\u0005k\u0000\u0000\u01b7\u01b8\u0005E\u0000\u0000\u01b8\u01b9\u0003"+
		">\u001f\u0000\u01b9O\u0001\u0000\u0000\u0000\u01ba\u01bb\u0005\u000e\u0000"+
		"\u0000\u01bb\u01c0\u0003>\u001f\u0000\u01bc\u01bd\u0005\u0011\u0000\u0000"+
		"\u01bd\u01bf\u0003>\u001f\u0000\u01be\u01bc\u0001\u0000\u0000\u0000\u01bf"+
		"\u01c2\u0001\u0000\u0000\u0000\u01c0\u01be\u0001\u0000\u0000\u0000\u01c0"+
		"\u01c1\u0001\u0000\u0000\u0000\u01c1Q\u0001\u0000\u0000\u0000\u01c2\u01c0"+
		"\u0001\u0000\u0000\u0000\u01c3\u01c4\u0005%\u0000\u0000\u01c4\u01c5\u0003"+
		"D\"\u0000\u01c5\u01c6\u0005k\u0000\u0000\u01c6\u01c7\u0005E\u0000\u0000"+
		"\u01c7\u01c8\u0003>\u001f\u0000\u01c8S\u0001\u0000\u0000\u0000\u01c9\u01ca"+
		"\u0005&\u0000\u0000\u01ca\u01cb\u0003>\u001f\u0000\u01cb\u01cc\u0005\t"+
		"\u0000\u0000\u01cc\u01cd\u0003\f\u0006\u0000\u01cd\u01ce\u0005\b\u0000"+
		"\u0000\u01ceU\u0001\u0000\u0000\u0000\u01cf\u01d0\u0005\'\u0000\u0000"+
		"\u01d0\u01d1\u0003>\u001f\u0000\u01d1\u01d2\u0005\t\u0000\u0000\u01d2"+
		"\u01db\u0003\f\u0006\u0000\u01d3\u01d4\u0005(\u0000\u0000\u01d4\u01d5"+
		"\u0005\'\u0000\u0000\u01d5\u01d6\u0003>\u001f\u0000\u01d6\u01d7\u0005"+
		"\t\u0000\u0000\u01d7\u01d8\u0003\f\u0006\u0000\u01d8\u01da\u0001\u0000"+
		"\u0000\u0000\u01d9\u01d3\u0001\u0000\u0000\u0000\u01da\u01dd\u0001\u0000"+
		"\u0000\u0000\u01db\u01d9\u0001\u0000\u0000\u0000\u01db\u01dc\u0001\u0000"+
		"\u0000\u0000\u01dc\u01e0\u0001\u0000\u0000\u0000\u01dd\u01db\u0001\u0000"+
		"\u0000\u0000\u01de\u01df\u0005(\u0000\u0000\u01df\u01e1\u0003\f\u0006"+
		"\u0000\u01e0\u01de\u0001\u0000\u0000\u0000\u01e0\u01e1\u0001\u0000\u0000"+
		"\u0000\u01e1\u01e2\u0001\u0000\u0000\u0000\u01e2\u01e3\u0005\b\u0000\u0000"+
		"\u01e3W\u0001\u0000\u0000\u0000\u01e4\u01e5\u0005)\u0000\u0000\u01e5\u01e6"+
		"\u0005k\u0000\u0000\u01e6\u01e7\u0005*\u0000\u0000\u01e7\u01e8\u0003>"+
		"\u001f\u0000\u01e8\u01e9\u0005\t\u0000\u0000\u01e9\u01ea\u0003\f\u0006"+
		"\u0000\u01ea\u01eb\u0005\b\u0000\u0000\u01ebY\u0001\u0000\u0000\u0000"+
		"\u01ec\u01ed\u0005+\u0000\u0000\u01ed\u01ee\u0003>\u001f\u0000\u01ee\u01ef"+
		"\u0005!\u0000\u0000\u01ef\u01f3\u0001\u0000\u0000\u0000\u01f0\u01f1\u0005"+
		"+\u0000\u0000\u01f1\u01f3\u0005#\u0000\u0000\u01f2\u01ec\u0001\u0000\u0000"+
		"\u0000\u01f2\u01f0\u0001\u0000\u0000\u0000\u01f3[\u0001\u0000\u0000\u0000"+
		"\u01f4\u01f5\u0005-\u0000\u0000\u01f5\u01f6\u0005!\u0000\u0000\u01f6]"+
		"\u0001\u0000\u0000\u0000\u01f7\u01f8\u0005.\u0000\u0000\u01f8\u01f9\u0005"+
		"!\u0000\u0000\u01f9_\u0001\u0000\u0000\u0000\u01fa\u01fb\u0005/\u0000"+
		"\u0000\u01fb\u01fc\u0003>\u001f\u0000\u01fc\u01fd\u0005!\u0000\u0000\u01fd"+
		"a\u0001\u0000\u0000\u0000\u01fe\u01ff\u00050\u0000\u0000\u01ff\u0200\u0005"+
		"!\u0000\u0000\u0200c\u0001\u0000\u0000\u0000\u0201\u0202\u0005\u0002\u0000"+
		"\u0000\u0202\u0203\u0005k\u0000\u0000\u0203\u0204\u0005\u0007\u0000\u0000"+
		"\u0204\u0205\u0003f3\u0000\u0205e\u0001\u0000\u0000\u0000\u0206\u0207"+
		"\u0005\u0001\u0000\u0000\u0207g\u0001\u0000\u0000\u0000$kt\u0083\u0089"+
		"\u0093\u0098\u00a1\u00ae\u00b5\u00bb\u00c3\u00cc\u00dd\u00e9\u00f0\u0103"+
		"\u010b\u0115\u0120\u012c\u0153\u0159\u0179\u0182\u0184\u018c\u019d\u01a1"+
		"\u01a6\u01ab\u01b0\u01b4\u01c0\u01db\u01e0\u01f2";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}