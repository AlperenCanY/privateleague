/*    */ package aoc.kingdoms.lukasz.league.canals;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import java.util.List;
/*    */ 
/*    */ public final class StrategicCanalEventService
/*    */ {
/*    */   public static void TryTriggerCanalEvents() {
/*    */     try {
/* 13 */       List<StrategicCanal> list = StrategicCanalManager.getCanals();
/* 14 */       for (byte b = 0; b < list.size(); b++) {
/* 15 */         StrategicCanal strategicCanal = list.get(b);
/* 16 */         if (strategicCanal != null && strategicCanal.controllerCountryId > 0 && strategicCanal.status != CanalStatus.Damaged)
/*    */         {
/*    */           
/* 19 */           if (isControllerAtWar(strategicCanal.controllerCountryId) && Game.oR.nextInt(100) < 2) {
/* 20 */             strategicCanal.status = CanalStatus.Damaged;
/* 21 */             strategicCanal.damagedUntilTurn = -1;
/* 22 */             strategicCanal.repairProgress = 0;
/* 23 */             if (Game.player.iCivID == strategicCanal.controllerCountryId) {
/* 24 */               Game.menuManager.addToast_Error("Kanal sabotaj sonucu hasar aldi.");
/*    */             }
/* 26 */           } else if (strategicCanal.status == CanalStatus.Open && !isControllerAtWar(strategicCanal.controllerCountryId) && Game.oR.nextInt(100) < 3) {
/* 27 */             strategicCanal.transitFeeMultiplier = Math.max(strategicCanal.transitFeeMultiplier, 1.1F);
/* 28 */             if (Game.player.iCivID == strategicCanal.controllerCountryId)
/* 29 */               Game.menuManager.addToastGold("Kanal gelirleri artti.", Images.gold); 
/*    */           } 
/*    */         }
/*    */       } 
/* 33 */     } catch (Exception exception) {
/* 34 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   private static boolean isControllerAtWar(int paramInt) {
/* 39 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 40 */       if (b != paramInt && DiplomacyManager.isAtWar(paramInt, b)) {
/* 41 */         return true;
/*    */       }
/*    */     } 
/* 44 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\StrategicCanalEventService.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */