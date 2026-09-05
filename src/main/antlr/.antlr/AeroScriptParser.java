package no.uio.aeroscript.antlr;

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class AeroScriptParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		WS=1, COMMENT=2, LINE_COMMENT=3, LCURL=4, RCURL=5, LSQUARE=6, RSQUARE=7, 
		LPAREN=8, RPAREN=9, ARROW=10, NEG=11, SEMI=12, COMMA=13, PLUS=14, MINUS=15, 
		TIMES=16, RETURN=17, TO=18, BASE=19, MOVE=20, BY=21, TURN=22, LEFT=23, 
		RIGHT=24, ASCEND=25, DESCEND=26, GROUND=27, FOR=28, SECONDS=29, AT=30, 
		SPEED=31, RANDOM=32, POINT=33, ON=34, OBSTACLE=35, LOW=36, BATTERY=37, 
		MESSAGE=38, ID=39, NUMBER=40;
	public static final int
		RULE_program = 0, RULE_modedef = 1, RULE_statement = 2, RULE_reaction = 3, 
		RULE_event = 4, RULE_action = 5, RULE_acDock = 6, RULE_acMove = 7, RULE_acTurn = 8, 
		RULE_acAscend = 9, RULE_acDescend = 10, RULE_expression = 11, RULE_point = 12, 
		RULE_range = 13;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "modedef", "statement", "reaction", "event", "action", "acDock", 
			"acMove", "acTurn", "acAscend", "acDescend", "expression", "point", "range"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, null, "'{'", "'}'", "'['", "']'", "'('", "')'", "'->'", 
			"'--'", "';'", "','", "'+'", "'-'", "'*'", "'return'", "'to'", "'base'", 
			"'move'", "'by'", "'turn'", "'left'", "'right'", "'ascend'", "'descend'", 
			"'ground'", "'for'", "'seconds'", "'at'", "'speed'", "'random'", "'point'", 
			"'on'", "'obstacle'", "'low'", "'battery'", "'message'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "WS", "COMMENT", "LINE_COMMENT", "LCURL", "RCURL", "LSQUARE", "RSQUARE", 
			"LPAREN", "RPAREN", "ARROW", "NEG", "SEMI", "COMMA", "PLUS", "MINUS", 
			"TIMES", "RETURN", "TO", "BASE", "MOVE", "BY", "TURN", "LEFT", "RIGHT", 
			"ASCEND", "DESCEND", "GROUND", "FOR", "SECONDS", "AT", "SPEED", "RANDOM", 
			"POINT", "ON", "OBSTACLE", "LOW", "BATTERY", "MESSAGE", "ID", "NUMBER"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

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
	public String getGrammarFileName() { return "AeroScript.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public AeroScriptParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public List<ModedefContext> modedef() {
			return getRuleContexts(ModedefContext.class);
		}
		public ModedefContext modedef(int i) {
			return getRuleContext(ModedefContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitProgram(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(29); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(28);
				modedef();
				}
				}
				setState(31); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==ARROW || _la==ID );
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
	public static class ModedefContext extends ParserRuleContext {
		public Token startArrow;
		public Token name;
		public Token target;
		public TerminalNode LCURL() { return getToken(AeroScriptParser.LCURL, 0); }
		public TerminalNode RCURL() { return getToken(AeroScriptParser.RCURL, 0); }
		public List<TerminalNode> ID() { return getTokens(AeroScriptParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(AeroScriptParser.ID, i);
		}
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public List<TerminalNode> ARROW() { return getTokens(AeroScriptParser.ARROW); }
		public TerminalNode ARROW(int i) {
			return getToken(AeroScriptParser.ARROW, i);
		}
		public ModedefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_modedef; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterModedef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitModedef(this);
		}
	}

	public final ModedefContext modedef() throws RecognitionException {
		ModedefContext _localctx = new ModedefContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_modedef);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(34);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ARROW) {
				{
				setState(33);
				((ModedefContext)_localctx).startArrow = match(ARROW);
				}
			}

			setState(36);
			((ModedefContext)_localctx).name = match(ID);
			setState(37);
			match(LCURL);
			setState(41);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 17285906432L) != 0)) {
				{
				{
				setState(38);
				statement();
				}
				}
				setState(43);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(44);
			match(RCURL);
			setState(47);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				{
				setState(45);
				match(ARROW);
				setState(46);
				((ModedefContext)_localctx).target = match(ID);
				}
				break;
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
	public static class StatementContext extends ParserRuleContext {
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
	 
		public StatementContext() { }
		public void copyFrom(StatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ActionStatementContext extends StatementContext {
		public ExpressionContext duration;
		public ExpressionContext speed;
		public ActionContext action() {
			return getRuleContext(ActionContext.class,0);
		}
		public TerminalNode FOR() { return getToken(AeroScriptParser.FOR, 0); }
		public TerminalNode SECONDS() { return getToken(AeroScriptParser.SECONDS, 0); }
		public TerminalNode AT() { return getToken(AeroScriptParser.AT, 0); }
		public TerminalNode SPEED() { return getToken(AeroScriptParser.SPEED, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ActionStatementContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterActionStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitActionStatement(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ReactionStatementContext extends StatementContext {
		public ReactionContext reaction() {
			return getRuleContext(ReactionContext.class,0);
		}
		public ReactionStatementContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterReactionStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitReactionStatement(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_statement);
		try {
			setState(60);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case RETURN:
			case MOVE:
			case TURN:
			case ASCEND:
			case DESCEND:
				_localctx = new ActionStatementContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(49);
				action();
				setState(57);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case FOR:
					{
					setState(50);
					match(FOR);
					setState(51);
					((ActionStatementContext)_localctx).duration = expression(0);
					setState(52);
					match(SECONDS);
					}
					break;
				case AT:
					{
					setState(54);
					match(AT);
					setState(55);
					match(SPEED);
					setState(56);
					((ActionStatementContext)_localctx).speed = expression(0);
					}
					break;
				case RCURL:
				case RETURN:
				case MOVE:
				case TURN:
				case ASCEND:
				case DESCEND:
				case ON:
					break;
				default:
					break;
				}
				}
				break;
			case ON:
				_localctx = new ReactionStatementContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(59);
				reaction();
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
	public static class ReactionContext extends ParserRuleContext {
		public Token target;
		public TerminalNode ON() { return getToken(AeroScriptParser.ON, 0); }
		public EventContext event() {
			return getRuleContext(EventContext.class,0);
		}
		public TerminalNode ARROW() { return getToken(AeroScriptParser.ARROW, 0); }
		public TerminalNode ID() { return getToken(AeroScriptParser.ID, 0); }
		public ReactionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_reaction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterReaction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitReaction(this);
		}
	}

	public final ReactionContext reaction() throws RecognitionException {
		ReactionContext _localctx = new ReactionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_reaction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(62);
			match(ON);
			setState(63);
			event();
			setState(64);
			match(ARROW);
			setState(65);
			((ReactionContext)_localctx).target = match(ID);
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
	public static class EventContext extends ParserRuleContext {
		public EventContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_event; }
	 
		public EventContext() { }
		public void copyFrom(EventContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MessageEventContext extends EventContext {
		public Token messageName;
		public TerminalNode MESSAGE() { return getToken(AeroScriptParser.MESSAGE, 0); }
		public TerminalNode LSQUARE() { return getToken(AeroScriptParser.LSQUARE, 0); }
		public TerminalNode RSQUARE() { return getToken(AeroScriptParser.RSQUARE, 0); }
		public TerminalNode ID() { return getToken(AeroScriptParser.ID, 0); }
		public MessageEventContext(EventContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterMessageEvent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitMessageEvent(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObstacleEventContext extends EventContext {
		public TerminalNode OBSTACLE() { return getToken(AeroScriptParser.OBSTACLE, 0); }
		public ObstacleEventContext(EventContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterObstacleEvent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitObstacleEvent(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LowBatteryEventContext extends EventContext {
		public TerminalNode LOW() { return getToken(AeroScriptParser.LOW, 0); }
		public TerminalNode BATTERY() { return getToken(AeroScriptParser.BATTERY, 0); }
		public LowBatteryEventContext(EventContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterLowBatteryEvent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitLowBatteryEvent(this);
		}
	}

	public final EventContext event() throws RecognitionException {
		EventContext _localctx = new EventContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_event);
		try {
			setState(74);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case OBSTACLE:
				_localctx = new ObstacleEventContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(67);
				match(OBSTACLE);
				}
				break;
			case LOW:
				_localctx = new LowBatteryEventContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(68);
				match(LOW);
				setState(69);
				match(BATTERY);
				}
				break;
			case MESSAGE:
				_localctx = new MessageEventContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(70);
				match(MESSAGE);
				setState(71);
				match(LSQUARE);
				setState(72);
				((MessageEventContext)_localctx).messageName = match(ID);
				setState(73);
				match(RSQUARE);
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
	public static class ActionContext extends ParserRuleContext {
		public ActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_action; }
	 
		public ActionContext() { }
		public void copyFrom(ActionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MoveActionContext extends ActionContext {
		public AcMoveContext acMove() {
			return getRuleContext(AcMoveContext.class,0);
		}
		public MoveActionContext(ActionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterMoveAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitMoveAction(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AscendActionContext extends ActionContext {
		public AcAscendContext acAscend() {
			return getRuleContext(AcAscendContext.class,0);
		}
		public AscendActionContext(ActionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterAscendAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitAscendAction(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TurnActionContext extends ActionContext {
		public AcTurnContext acTurn() {
			return getRuleContext(AcTurnContext.class,0);
		}
		public TurnActionContext(ActionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterTurnAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitTurnAction(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DockActionContext extends ActionContext {
		public AcDockContext acDock() {
			return getRuleContext(AcDockContext.class,0);
		}
		public DockActionContext(ActionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterDockAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitDockAction(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DescendActionContext extends ActionContext {
		public AcDescendContext acDescend() {
			return getRuleContext(AcDescendContext.class,0);
		}
		public DescendActionContext(ActionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterDescendAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitDescendAction(this);
		}
	}

	public final ActionContext action() throws RecognitionException {
		ActionContext _localctx = new ActionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_action);
		try {
			setState(81);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case RETURN:
				_localctx = new DockActionContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(76);
				acDock();
				}
				break;
			case MOVE:
				_localctx = new MoveActionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(77);
				acMove();
				}
				break;
			case TURN:
				_localctx = new TurnActionContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(78);
				acTurn();
				}
				break;
			case ASCEND:
				_localctx = new AscendActionContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(79);
				acAscend();
				}
				break;
			case DESCEND:
				_localctx = new DescendActionContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(80);
				acDescend();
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
	public static class AcDockContext extends ParserRuleContext {
		public TerminalNode RETURN() { return getToken(AeroScriptParser.RETURN, 0); }
		public TerminalNode TO() { return getToken(AeroScriptParser.TO, 0); }
		public TerminalNode BASE() { return getToken(AeroScriptParser.BASE, 0); }
		public AcDockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_acDock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterAcDock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitAcDock(this);
		}
	}

	public final AcDockContext acDock() throws RecognitionException {
		AcDockContext _localctx = new AcDockContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_acDock);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(83);
			match(RETURN);
			setState(84);
			match(TO);
			setState(85);
			match(BASE);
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
	public static class AcMoveContext extends ParserRuleContext {
		public Token distance;
		public TerminalNode MOVE() { return getToken(AeroScriptParser.MOVE, 0); }
		public TerminalNode TO() { return getToken(AeroScriptParser.TO, 0); }
		public TerminalNode POINT() { return getToken(AeroScriptParser.POINT, 0); }
		public PointContext point() {
			return getRuleContext(PointContext.class,0);
		}
		public TerminalNode BY() { return getToken(AeroScriptParser.BY, 0); }
		public TerminalNode NUMBER() { return getToken(AeroScriptParser.NUMBER, 0); }
		public AcMoveContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_acMove; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterAcMove(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitAcMove(this);
		}
	}

	public final AcMoveContext acMove() throws RecognitionException {
		AcMoveContext _localctx = new AcMoveContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_acMove);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(87);
			match(MOVE);
			setState(93);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TO:
				{
				setState(88);
				match(TO);
				setState(89);
				match(POINT);
				setState(90);
				point();
				}
				break;
			case BY:
				{
				setState(91);
				match(BY);
				setState(92);
				((AcMoveContext)_localctx).distance = match(NUMBER);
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
	public static class AcTurnContext extends ParserRuleContext {
		public ExpressionContext angle;
		public TerminalNode TURN() { return getToken(AeroScriptParser.TURN, 0); }
		public TerminalNode BY() { return getToken(AeroScriptParser.BY, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode LEFT() { return getToken(AeroScriptParser.LEFT, 0); }
		public TerminalNode RIGHT() { return getToken(AeroScriptParser.RIGHT, 0); }
		public AcTurnContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_acTurn; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterAcTurn(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitAcTurn(this);
		}
	}

	public final AcTurnContext acTurn() throws RecognitionException {
		AcTurnContext _localctx = new AcTurnContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_acTurn);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(95);
			match(TURN);
			setState(97);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LEFT || _la==RIGHT) {
				{
				setState(96);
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

			setState(99);
			match(BY);
			setState(100);
			((AcTurnContext)_localctx).angle = expression(0);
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
	public static class AcAscendContext extends ParserRuleContext {
		public ExpressionContext distance;
		public TerminalNode ASCEND() { return getToken(AeroScriptParser.ASCEND, 0); }
		public TerminalNode BY() { return getToken(AeroScriptParser.BY, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public AcAscendContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_acAscend; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterAcAscend(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitAcAscend(this);
		}
	}

	public final AcAscendContext acAscend() throws RecognitionException {
		AcAscendContext _localctx = new AcAscendContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_acAscend);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(102);
			match(ASCEND);
			setState(103);
			match(BY);
			setState(104);
			((AcAscendContext)_localctx).distance = expression(0);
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
	public static class AcDescendContext extends ParserRuleContext {
		public ExpressionContext distance;
		public TerminalNode DESCEND() { return getToken(AeroScriptParser.DESCEND, 0); }
		public TerminalNode BY() { return getToken(AeroScriptParser.BY, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode TO() { return getToken(AeroScriptParser.TO, 0); }
		public TerminalNode GROUND() { return getToken(AeroScriptParser.GROUND, 0); }
		public AcDescendContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_acDescend; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterAcDescend(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitAcDescend(this);
		}
	}

	public final AcDescendContext acDescend() throws RecognitionException {
		AcDescendContext _localctx = new AcDescendContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_acDescend);
		try {
			setState(112);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(106);
				match(DESCEND);
				setState(107);
				match(BY);
				setState(108);
				((AcDescendContext)_localctx).distance = expression(0);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(109);
				match(DESCEND);
				setState(110);
				match(TO);
				setState(111);
				match(GROUND);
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
	public static class ExpressionContext extends ParserRuleContext {
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	 
		public ExpressionContext() { }
		public void copyFrom(ExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PlusExpContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode PLUS() { return getToken(AeroScriptParser.PLUS, 0); }
		public PlusExpContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterPlusExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitPlusExp(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TimesExpContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode TIMES() { return getToken(AeroScriptParser.TIMES, 0); }
		public TimesExpContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterTimesExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitTimesExp(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NegExpContext extends ExpressionContext {
		public TerminalNode NEG() { return getToken(AeroScriptParser.NEG, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public NegExpContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterNegExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitNegExp(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RandomExpContext extends ExpressionContext {
		public TerminalNode RANDOM() { return getToken(AeroScriptParser.RANDOM, 0); }
		public RangeContext range() {
			return getRuleContext(RangeContext.class,0);
		}
		public RandomExpContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterRandomExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitRandomExp(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumExpContext extends ExpressionContext {
		public TerminalNode NUMBER() { return getToken(AeroScriptParser.NUMBER, 0); }
		public NumExpContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterNumExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitNumExp(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParentExpContext extends ExpressionContext {
		public TerminalNode LPAREN() { return getToken(AeroScriptParser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(AeroScriptParser.RPAREN, 0); }
		public ParentExpContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterParentExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitParentExp(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MinusExpContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode MINUS() { return getToken(AeroScriptParser.MINUS, 0); }
		public MinusExpContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterMinusExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitMinusExp(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PointExpContext extends ExpressionContext {
		public TerminalNode POINT() { return getToken(AeroScriptParser.POINT, 0); }
		public PointContext point() {
			return getRuleContext(PointContext.class,0);
		}
		public PointExpContext(ExpressionContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterPointExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitPointExp(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 22;
		enterRecursionRule(_localctx, 22, RULE_expression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(128);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NEG:
				{
				_localctx = new NegExpContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(115);
				match(NEG);
				setState(116);
				expression(8);
				}
				break;
			case NUMBER:
				{
				_localctx = new NumExpContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(117);
				match(NUMBER);
				}
				break;
			case RANDOM:
				{
				_localctx = new RandomExpContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(118);
				match(RANDOM);
				setState(120);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
				case 1:
					{
					setState(119);
					range();
					}
					break;
				}
				}
				break;
			case POINT:
				{
				_localctx = new PointExpContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(122);
				match(POINT);
				setState(123);
				point();
				}
				break;
			case LPAREN:
				{
				_localctx = new ParentExpContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(124);
				match(LPAREN);
				setState(125);
				expression(0);
				setState(126);
				match(RPAREN);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(141);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,14,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(139);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
					case 1:
						{
						_localctx = new TimesExpContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(130);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(131);
						match(TIMES);
						setState(132);
						expression(8);
						}
						break;
					case 2:
						{
						_localctx = new PlusExpContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(133);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(134);
						match(PLUS);
						setState(135);
						expression(7);
						}
						break;
					case 3:
						{
						_localctx = new MinusExpContext(new ExpressionContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(136);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(137);
						match(MINUS);
						setState(138);
						expression(6);
						}
						break;
					}
					} 
				}
				setState(143);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,14,_ctx);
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
	public static class PointContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(AeroScriptParser.LPAREN, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(AeroScriptParser.COMMA, 0); }
		public TerminalNode RPAREN() { return getToken(AeroScriptParser.RPAREN, 0); }
		public PointContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_point; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterPoint(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitPoint(this);
		}
	}

	public final PointContext point() throws RecognitionException {
		PointContext _localctx = new PointContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_point);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(144);
			match(LPAREN);
			setState(145);
			expression(0);
			setState(146);
			match(COMMA);
			setState(147);
			expression(0);
			setState(148);
			match(RPAREN);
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
	public static class RangeContext extends ParserRuleContext {
		public TerminalNode LSQUARE() { return getToken(AeroScriptParser.LSQUARE, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(AeroScriptParser.COMMA, 0); }
		public TerminalNode RSQUARE() { return getToken(AeroScriptParser.RSQUARE, 0); }
		public RangeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_range; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).enterRange(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AeroScriptListener ) ((AeroScriptListener)listener).exitRange(this);
		}
	}

	public final RangeContext range() throws RecognitionException {
		RangeContext _localctx = new RangeContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_range);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(150);
			match(LSQUARE);
			setState(151);
			expression(0);
			setState(152);
			match(COMMA);
			setState(153);
			expression(0);
			setState(154);
			match(RSQUARE);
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
		case 11:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 7);
		case 1:
			return precpred(_ctx, 6);
		case 2:
			return precpred(_ctx, 5);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001(\u009d\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0001\u0000\u0004\u0000\u001e\b\u0000\u000b"+
		"\u0000\f\u0000\u001f\u0001\u0001\u0003\u0001#\b\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0005\u0001(\b\u0001\n\u0001\f\u0001+\t\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0003\u00010\b\u0001\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0003\u0002:\b\u0002\u0001\u0002\u0003\u0002=\b\u0002\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004"+
		"K\b\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0003\u0005R\b\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0003\u0007^\b\u0007\u0001\b\u0001\b\u0003\bb\b\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0003\nq\b\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0003\u000by\b\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0003\u000b\u0081\b\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u008c\b\u000b\n\u000b"+
		"\f\u000b\u008f\t\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f"+
		"\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0000\u0001\u0016"+
		"\u000e\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018"+
		"\u001a\u0000\u0001\u0001\u0000\u0017\u0018\u00a6\u0000\u001d\u0001\u0000"+
		"\u0000\u0000\u0002\"\u0001\u0000\u0000\u0000\u0004<\u0001\u0000\u0000"+
		"\u0000\u0006>\u0001\u0000\u0000\u0000\bJ\u0001\u0000\u0000\u0000\nQ\u0001"+
		"\u0000\u0000\u0000\fS\u0001\u0000\u0000\u0000\u000eW\u0001\u0000\u0000"+
		"\u0000\u0010_\u0001\u0000\u0000\u0000\u0012f\u0001\u0000\u0000\u0000\u0014"+
		"p\u0001\u0000\u0000\u0000\u0016\u0080\u0001\u0000\u0000\u0000\u0018\u0090"+
		"\u0001\u0000\u0000\u0000\u001a\u0096\u0001\u0000\u0000\u0000\u001c\u001e"+
		"\u0003\u0002\u0001\u0000\u001d\u001c\u0001\u0000\u0000\u0000\u001e\u001f"+
		"\u0001\u0000\u0000\u0000\u001f\u001d\u0001\u0000\u0000\u0000\u001f \u0001"+
		"\u0000\u0000\u0000 \u0001\u0001\u0000\u0000\u0000!#\u0005\n\u0000\u0000"+
		"\"!\u0001\u0000\u0000\u0000\"#\u0001\u0000\u0000\u0000#$\u0001\u0000\u0000"+
		"\u0000$%\u0005\'\u0000\u0000%)\u0005\u0004\u0000\u0000&(\u0003\u0004\u0002"+
		"\u0000\'&\u0001\u0000\u0000\u0000(+\u0001\u0000\u0000\u0000)\'\u0001\u0000"+
		"\u0000\u0000)*\u0001\u0000\u0000\u0000*,\u0001\u0000\u0000\u0000+)\u0001"+
		"\u0000\u0000\u0000,/\u0005\u0005\u0000\u0000-.\u0005\n\u0000\u0000.0\u0005"+
		"\'\u0000\u0000/-\u0001\u0000\u0000\u0000/0\u0001\u0000\u0000\u00000\u0003"+
		"\u0001\u0000\u0000\u000019\u0003\n\u0005\u000023\u0005\u001c\u0000\u0000"+
		"34\u0003\u0016\u000b\u000045\u0005\u001d\u0000\u00005:\u0001\u0000\u0000"+
		"\u000067\u0005\u001e\u0000\u000078\u0005\u001f\u0000\u00008:\u0003\u0016"+
		"\u000b\u000092\u0001\u0000\u0000\u000096\u0001\u0000\u0000\u00009:\u0001"+
		"\u0000\u0000\u0000:=\u0001\u0000\u0000\u0000;=\u0003\u0006\u0003\u0000"+
		"<1\u0001\u0000\u0000\u0000<;\u0001\u0000\u0000\u0000=\u0005\u0001\u0000"+
		"\u0000\u0000>?\u0005\"\u0000\u0000?@\u0003\b\u0004\u0000@A\u0005\n\u0000"+
		"\u0000AB\u0005\'\u0000\u0000B\u0007\u0001\u0000\u0000\u0000CK\u0005#\u0000"+
		"\u0000DE\u0005$\u0000\u0000EK\u0005%\u0000\u0000FG\u0005&\u0000\u0000"+
		"GH\u0005\u0006\u0000\u0000HI\u0005\'\u0000\u0000IK\u0005\u0007\u0000\u0000"+
		"JC\u0001\u0000\u0000\u0000JD\u0001\u0000\u0000\u0000JF\u0001\u0000\u0000"+
		"\u0000K\t\u0001\u0000\u0000\u0000LR\u0003\f\u0006\u0000MR\u0003\u000e"+
		"\u0007\u0000NR\u0003\u0010\b\u0000OR\u0003\u0012\t\u0000PR\u0003\u0014"+
		"\n\u0000QL\u0001\u0000\u0000\u0000QM\u0001\u0000\u0000\u0000QN\u0001\u0000"+
		"\u0000\u0000QO\u0001\u0000\u0000\u0000QP\u0001\u0000\u0000\u0000R\u000b"+
		"\u0001\u0000\u0000\u0000ST\u0005\u0011\u0000\u0000TU\u0005\u0012\u0000"+
		"\u0000UV\u0005\u0013\u0000\u0000V\r\u0001\u0000\u0000\u0000W]\u0005\u0014"+
		"\u0000\u0000XY\u0005\u0012\u0000\u0000YZ\u0005!\u0000\u0000Z^\u0003\u0018"+
		"\f\u0000[\\\u0005\u0015\u0000\u0000\\^\u0005(\u0000\u0000]X\u0001\u0000"+
		"\u0000\u0000][\u0001\u0000\u0000\u0000^\u000f\u0001\u0000\u0000\u0000"+
		"_a\u0005\u0016\u0000\u0000`b\u0007\u0000\u0000\u0000a`\u0001\u0000\u0000"+
		"\u0000ab\u0001\u0000\u0000\u0000bc\u0001\u0000\u0000\u0000cd\u0005\u0015"+
		"\u0000\u0000de\u0003\u0016\u000b\u0000e\u0011\u0001\u0000\u0000\u0000"+
		"fg\u0005\u0019\u0000\u0000gh\u0005\u0015\u0000\u0000hi\u0003\u0016\u000b"+
		"\u0000i\u0013\u0001\u0000\u0000\u0000jk\u0005\u001a\u0000\u0000kl\u0005"+
		"\u0015\u0000\u0000lq\u0003\u0016\u000b\u0000mn\u0005\u001a\u0000\u0000"+
		"no\u0005\u0012\u0000\u0000oq\u0005\u001b\u0000\u0000pj\u0001\u0000\u0000"+
		"\u0000pm\u0001\u0000\u0000\u0000q\u0015\u0001\u0000\u0000\u0000rs\u0006"+
		"\u000b\uffff\uffff\u0000st\u0005\u000b\u0000\u0000t\u0081\u0003\u0016"+
		"\u000b\bu\u0081\u0005(\u0000\u0000vx\u0005 \u0000\u0000wy\u0003\u001a"+
		"\r\u0000xw\u0001\u0000\u0000\u0000xy\u0001\u0000\u0000\u0000y\u0081\u0001"+
		"\u0000\u0000\u0000z{\u0005!\u0000\u0000{\u0081\u0003\u0018\f\u0000|}\u0005"+
		"\b\u0000\u0000}~\u0003\u0016\u000b\u0000~\u007f\u0005\t\u0000\u0000\u007f"+
		"\u0081\u0001\u0000\u0000\u0000\u0080r\u0001\u0000\u0000\u0000\u0080u\u0001"+
		"\u0000\u0000\u0000\u0080v\u0001\u0000\u0000\u0000\u0080z\u0001\u0000\u0000"+
		"\u0000\u0080|\u0001\u0000\u0000\u0000\u0081\u008d\u0001\u0000\u0000\u0000"+
		"\u0082\u0083\n\u0007\u0000\u0000\u0083\u0084\u0005\u0010\u0000\u0000\u0084"+
		"\u008c\u0003\u0016\u000b\b\u0085\u0086\n\u0006\u0000\u0000\u0086\u0087"+
		"\u0005\u000e\u0000\u0000\u0087\u008c\u0003\u0016\u000b\u0007\u0088\u0089"+
		"\n\u0005\u0000\u0000\u0089\u008a\u0005\u000f\u0000\u0000\u008a\u008c\u0003"+
		"\u0016\u000b\u0006\u008b\u0082\u0001\u0000\u0000\u0000\u008b\u0085\u0001"+
		"\u0000\u0000\u0000\u008b\u0088\u0001\u0000\u0000\u0000\u008c\u008f\u0001"+
		"\u0000\u0000\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008d\u008e\u0001"+
		"\u0000\u0000\u0000\u008e\u0017\u0001\u0000\u0000\u0000\u008f\u008d\u0001"+
		"\u0000\u0000\u0000\u0090\u0091\u0005\b\u0000\u0000\u0091\u0092\u0003\u0016"+
		"\u000b\u0000\u0092\u0093\u0005\r\u0000\u0000\u0093\u0094\u0003\u0016\u000b"+
		"\u0000\u0094\u0095\u0005\t\u0000\u0000\u0095\u0019\u0001\u0000\u0000\u0000"+
		"\u0096\u0097\u0005\u0006\u0000\u0000\u0097\u0098\u0003\u0016\u000b\u0000"+
		"\u0098\u0099\u0005\r\u0000\u0000\u0099\u009a\u0003\u0016\u000b\u0000\u009a"+
		"\u009b\u0005\u0007\u0000\u0000\u009b\u001b\u0001\u0000\u0000\u0000\u000f"+
		"\u001f\")/9<JQ]apx\u0080\u008b\u008d";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}