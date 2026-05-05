/*    */ package aoc.kingdoms.lukasz.league.canals;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ 
/*    */ public abstract class StrategicCanalDecisionButton extends ButtonGame {
/*    */   public StrategicCanalDecisionButton(String paramString, int paramInt1, int paramInt2, int paramInt3, boolean paramBoolean) {
/*  8 */     super(paramString, CFG.FONT_REGULAR, -1, paramInt1, paramInt2, paramInt3, paramBoolean);
/*    */   }
/*    */   
/*    */   protected void executeDecision(StrategicCanal paramStrategicCanal, CanalDecision paramCanalDecision) {
/* 12 */     if (paramStrategicCanal == null || paramCanalDecision == null) {
/* 13 */       Game.menuManager.addToast_Error("Kanal karari su an uygulanamiyor.");
/*    */       return;
/*    */     } 
/* 16 */     if (!StrategicCanalDecisionService.canExecuteDecision(Game.player.iCivID, paramStrategicCanal, paramCanalDecision)) {
/* 17 */       Game.menuManager.addToast_Error("Bu karar su an kullanilamaz.");
/*    */       return;
/*    */     } 
/* 20 */     if (StrategicCanalDecisionService.executeDecision(Game.player.iCivID, paramStrategicCanal, paramCanalDecision))
/* 21 */       StrategicCanalPopup.open((Menu)new InGame_StrategicCanals()); 
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\StrategicCanalDecisionButton.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */