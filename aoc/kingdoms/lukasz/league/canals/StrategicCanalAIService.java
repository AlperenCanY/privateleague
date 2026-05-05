/*    */ package aoc.kingdoms.lukasz.league.canals;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ 
/*    */ 
/*    */ public final class StrategicCanalAIService
/*    */ {
/*    */   public static void EvaluateCanalDecisions(int paramInt, StrategicCanal paramStrategicCanal) {
/*    */     try {
/* 12 */       if (paramInt <= 0 || paramStrategicCanal == null || Game.player.iCivID == paramInt || paramStrategicCanal.controllerCountryId != paramInt) {
/*    */         return;
/*    */       }
/* 15 */       boolean bool = false;
/* 16 */       for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 17 */         if (b != paramInt && DiplomacyManager.isAtWar(paramInt, b)) {
/* 18 */           bool = true;
/*    */           break;
/*    */         } 
/*    */       } 
/* 22 */       if (paramStrategicCanal.status == CanalStatus.Damaged && StrategicCanalDecisionService.canExecuteDecision(paramInt, paramStrategicCanal, CanalDecision.RepairCanal) && Game.oR.nextInt(100) < 35) {
/* 23 */         StrategicCanalDecisionService.executeDecision(paramInt, paramStrategicCanal, CanalDecision.RepairCanal);
/*    */         return;
/*    */       } 
/* 26 */       if (bool && paramStrategicCanal.status == CanalStatus.Open && StrategicCanalDecisionService.canExecuteDecision(paramInt, paramStrategicCanal, CanalDecision.CloseToEnemies) && Game.oR.nextInt(100) < 18) {
/* 27 */         StrategicCanalDecisionService.executeDecision(paramInt, paramStrategicCanal, CanalDecision.CloseToEnemies);
/*    */         return;
/*    */       } 
/* 30 */       if (!bool && paramStrategicCanal.status == CanalStatus.ClosedToEnemies && StrategicCanalDecisionService.canExecuteDecision(paramInt, paramStrategicCanal, CanalDecision.OpenCanal) && Game.oR.nextInt(100) < 25) {
/* 31 */         StrategicCanalDecisionService.executeDecision(paramInt, paramStrategicCanal, CanalDecision.OpenCanal);
/*    */         return;
/*    */       } 
/* 34 */       if (!bool && (Game.getCiv(paramInt)).fGold < 500.0F && StrategicCanalDecisionService.canExecuteDecision(paramInt, paramStrategicCanal, CanalDecision.IncreaseTransitFee) && Game.oR.nextInt(100) < 15) {
/* 35 */         StrategicCanalDecisionService.executeDecision(paramInt, paramStrategicCanal, CanalDecision.IncreaseTransitFee);
/*    */       }
/* 37 */     } catch (Exception exception) {
/* 38 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\StrategicCanalAIService.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */