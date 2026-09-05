package no.uio.aeroscript.antlr;

import org.antlr.v4.runtime.tree.ParseTreeListener;

public interface AeroScriptListener extends ParseTreeListener {
    
    void enterProgram(AeroScriptParser.ProgramContext ctx);
    
    void exitProgram(AeroScriptParser.ProgramContext ctx);
    
    void enterModedef(AeroScriptParser.ModedefContext ctx);
    
    void exitModedef(AeroScriptParser.ModedefContext ctx);
    
    void enterActionStatement(AeroScriptParser.ActionStatementContext ctx);
    
    void exitActionStatement(AeroScriptParser.ActionStatementContext ctx);
    
    void enterReactionStatement(AeroScriptParser.ReactionStatementContext ctx);
    
    void exitReactionStatement(AeroScriptParser.ReactionStatementContext ctx);
    
    void enterReaction(AeroScriptParser.ReactionContext ctx);
    
    void exitReaction(AeroScriptParser.ReactionContext ctx);
    
    void enterObstacleEvent(AeroScriptParser.ObstacleEventContext ctx);
    
    void exitObstacleEvent(AeroScriptParser.ObstacleEventContext ctx);
    
    void enterLowBatteryEvent(AeroScriptParser.LowBatteryEventContext ctx);
    
    void exitLowBatteryEvent(AeroScriptParser.LowBatteryEventContext ctx);
    
    void enterMessageEvent(AeroScriptParser.MessageEventContext ctx);
    
    void exitMessageEvent(AeroScriptParser.MessageEventContext ctx);
    
    void enterDockAction(AeroScriptParser.DockActionContext ctx);
    
    void exitDockAction(AeroScriptParser.DockActionContext ctx);
    
    void enterMoveAction(AeroScriptParser.MoveActionContext ctx);
    
    void exitMoveAction(AeroScriptParser.MoveActionContext ctx);
    
    void enterTurnAction(AeroScriptParser.TurnActionContext ctx);
    
    void exitTurnAction(AeroScriptParser.TurnActionContext ctx);
    
    void enterAscendAction(AeroScriptParser.AscendActionContext ctx);
    
    void exitAscendAction(AeroScriptParser.AscendActionContext ctx);
    
    void enterDescendAction(AeroScriptParser.DescendActionContext ctx);
    
    void exitDescendAction(AeroScriptParser.DescendActionContext ctx);
    
    void enterAcDock(AeroScriptParser.AcDockContext ctx);
    
    void exitAcDock(AeroScriptParser.AcDockContext ctx);
    
    void enterAcMove(AeroScriptParser.AcMoveContext ctx);
    
    void exitAcMove(AeroScriptParser.AcMoveContext ctx);
    
    void enterAcTurn(AeroScriptParser.AcTurnContext ctx);
    
    void exitAcTurn(AeroScriptParser.AcTurnContext ctx);
    
    void enterAcAscend(AeroScriptParser.AcAscendContext ctx);
    
    void exitAcAscend(AeroScriptParser.AcAscendContext ctx);
    
    void enterAcDescend(AeroScriptParser.AcDescendContext ctx);
    
    void exitAcDescend(AeroScriptParser.AcDescendContext ctx);
    
    void enterPlusExp(AeroScriptParser.PlusExpContext ctx);
    
    void exitPlusExp(AeroScriptParser.PlusExpContext ctx);
    
    void enterTimesExp(AeroScriptParser.TimesExpContext ctx);
    
    void exitTimesExp(AeroScriptParser.TimesExpContext ctx);
    
    void enterNegExp(AeroScriptParser.NegExpContext ctx);
    
    void exitNegExp(AeroScriptParser.NegExpContext ctx);
    
    void enterRandomExp(AeroScriptParser.RandomExpContext ctx);
    
    void exitRandomExp(AeroScriptParser.RandomExpContext ctx);
    
    void enterNumExp(AeroScriptParser.NumExpContext ctx);
    
    void exitNumExp(AeroScriptParser.NumExpContext ctx);
    
    void enterParentExp(AeroScriptParser.ParentExpContext ctx);
    
    void exitParentExp(AeroScriptParser.ParentExpContext ctx);
    
    void enterMinusExp(AeroScriptParser.MinusExpContext ctx);
    
    void exitMinusExp(AeroScriptParser.MinusExpContext ctx);
    
    void enterPointExp(AeroScriptParser.PointExpContext ctx);
    
    void exitPointExp(AeroScriptParser.PointExpContext ctx);
    
    void enterPoint(AeroScriptParser.PointContext ctx);
    
    void exitPoint(AeroScriptParser.PointContext ctx);
    
    void enterRange(AeroScriptParser.RangeContext ctx);
    
    void exitRange(AeroScriptParser.RangeContext ctx);
}
