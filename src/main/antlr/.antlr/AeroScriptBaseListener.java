package no.uio.aeroscript.antlr;

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ErrorNode;
import org.antlr.v4.runtime.tree.TerminalNode;

@SuppressWarnings("CheckReturnValue")
public class AeroScriptBaseListener implements AeroScriptListener {
	@Override public void enterProgram(AeroScriptParser.ProgramContext ctx) { }
	
	@Override public void exitProgram(AeroScriptParser.ProgramContext ctx) { }
	
	@Override public void enterModedef(AeroScriptParser.ModedefContext ctx) { }
	
	@Override public void exitModedef(AeroScriptParser.ModedefContext ctx) { }
	
	@Override public void enterActionStatement(AeroScriptParser.ActionStatementContext ctx) { }
	
	@Override public void exitActionStatement(AeroScriptParser.ActionStatementContext ctx) { }
	
	@Override public void enterReactionStatement(AeroScriptParser.ReactionStatementContext ctx) { }
	
	@Override public void exitReactionStatement(AeroScriptParser.ReactionStatementContext ctx) { }
	
	@Override public void enterReaction(AeroScriptParser.ReactionContext ctx) { }
	
	@Override public void exitReaction(AeroScriptParser.ReactionContext ctx) { }
	
	@Override public void enterObstacleEvent(AeroScriptParser.ObstacleEventContext ctx) { }
	
	@Override public void exitObstacleEvent(AeroScriptParser.ObstacleEventContext ctx) { }
	
	@Override public void enterLowBatteryEvent(AeroScriptParser.LowBatteryEventContext ctx) { }
	
	@Override public void exitLowBatteryEvent(AeroScriptParser.LowBatteryEventContext ctx) { }
	
	@Override public void enterMessageEvent(AeroScriptParser.MessageEventContext ctx) { }
	
	@Override public void exitMessageEvent(AeroScriptParser.MessageEventContext ctx) { }
	
	@Override public void enterDockAction(AeroScriptParser.DockActionContext ctx) { }
	
	@Override public void exitDockAction(AeroScriptParser.DockActionContext ctx) { }
	
	@Override public void enterMoveAction(AeroScriptParser.MoveActionContext ctx) { }
	
	@Override public void exitMoveAction(AeroScriptParser.MoveActionContext ctx) { }
	
	@Override public void enterTurnAction(AeroScriptParser.TurnActionContext ctx) { }
	
	@Override public void exitTurnAction(AeroScriptParser.TurnActionContext ctx) { }
	
	@Override public void enterAscendAction(AeroScriptParser.AscendActionContext ctx) { }
	
	@Override public void exitAscendAction(AeroScriptParser.AscendActionContext ctx) { }
	
	@Override public void enterDescendAction(AeroScriptParser.DescendActionContext ctx) { }
	
	@Override public void exitDescendAction(AeroScriptParser.DescendActionContext ctx) { }
	
	@Override public void enterAcDock(AeroScriptParser.AcDockContext ctx) { }
	
	@Override public void exitAcDock(AeroScriptParser.AcDockContext ctx) { }
	
	@Override public void enterAcMove(AeroScriptParser.AcMoveContext ctx) { }
	
	@Override public void exitAcMove(AeroScriptParser.AcMoveContext ctx) { }
	
	@Override public void enterAcTurn(AeroScriptParser.AcTurnContext ctx) { }
	
	@Override public void exitAcTurn(AeroScriptParser.AcTurnContext ctx) { }
	
	@Override public void enterAcAscend(AeroScriptParser.AcAscendContext ctx) { }
	
	@Override public void exitAcAscend(AeroScriptParser.AcAscendContext ctx) { }
	
	@Override public void enterAcDescend(AeroScriptParser.AcDescendContext ctx) { }
	
	@Override public void exitAcDescend(AeroScriptParser.AcDescendContext ctx) { }
	
	@Override public void enterPlusExp(AeroScriptParser.PlusExpContext ctx) { }
	
	@Override public void exitPlusExp(AeroScriptParser.PlusExpContext ctx) { }
	
	@Override public void enterTimesExp(AeroScriptParser.TimesExpContext ctx) { }
	
	@Override public void exitTimesExp(AeroScriptParser.TimesExpContext ctx) { }
	
	@Override public void enterNegExp(AeroScriptParser.NegExpContext ctx) { }
	
	@Override public void exitNegExp(AeroScriptParser.NegExpContext ctx) { }
	
	@Override public void enterRandomExp(AeroScriptParser.RandomExpContext ctx) { }
	
	@Override public void exitRandomExp(AeroScriptParser.RandomExpContext ctx) { }
	
	@Override public void enterNumExp(AeroScriptParser.NumExpContext ctx) { }
	
	@Override public void exitNumExp(AeroScriptParser.NumExpContext ctx) { }
	
	@Override public void enterParentExp(AeroScriptParser.ParentExpContext ctx) { }
	
	@Override public void exitParentExp(AeroScriptParser.ParentExpContext ctx) { }
	
	@Override public void enterMinusExp(AeroScriptParser.MinusExpContext ctx) { }
	
	@Override public void exitMinusExp(AeroScriptParser.MinusExpContext ctx) { }
	
	@Override public void enterPointExp(AeroScriptParser.PointExpContext ctx) { }
	
	@Override public void exitPointExp(AeroScriptParser.PointExpContext ctx) { }
	
	@Override public void enterPoint(AeroScriptParser.PointContext ctx) { }
	
	@Override public void exitPoint(AeroScriptParser.PointContext ctx) { }
	
	@Override public void enterRange(AeroScriptParser.RangeContext ctx) { }
	
	@Override public void exitRange(AeroScriptParser.RangeContext ctx) { }

	
	@Override public void enterEveryRule(ParserRuleContext ctx) { }
	
	@Override public void exitEveryRule(ParserRuleContext ctx) { }
	
	@Override public void visitTerminal(TerminalNode node) { }
	
	@Override public void visitErrorNode(ErrorNode node) { }
}