/*    */ package aoc.kingdoms.lukasz.map.rebels;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.province.Province;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class HappinessAI
/*    */ {
/*    */   public static void update() {
/*    */     try {
/* 17 */       if (!M_Players.players.isEmpty() && !SteamMultiManager.isHost()) {
/*    */         return;
/*    */       }
/*    */       
/* 21 */       int i = Math.max(1, GameValues.gameUpdate.GAME_UPDATE_UPRISING_STEPS);
/* 22 */       int j = Game_Calendar.TURN_ID % i;
/* 23 */       while (j < Game.getCivsSize()) {
/* 24 */         updateCiv(j);
/* 25 */         j += i;
/*    */       }
/*    */     
/* 28 */     } catch (Exception exception) {
/* 29 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   private static void updateCiv(int paramInt) {
/* 34 */     if (paramInt <= 0 || paramInt == Game.player.iCivID || M_Players.isPlayer(paramInt)) {
/*    */       return;
/*    */     }
/* 37 */     if (Game.getCiv(paramInt).getNumOfProvinces() <= 0 || (Game.getCiv(paramInt)).fGold < GameValues.province.UNREST_DECREASE_COST_GOLD) {
/*    */       return;
/*    */     }
/*    */     
/* 41 */     int i = -1;
/* 42 */     float f = 0.0F;
/* 43 */     for (byte b = 0; b < Game.getCiv(paramInt).getNumOfProvinces(); b++) {
/* 44 */       int j = Game.getCiv(paramInt).getProvinceID(b);
/* 45 */       Province province = Game.getProvince(j);
/* 46 */       if (!province.isOccupied() && province.getRevulutionaryRisk() > f) {
/* 47 */         f = province.getRevulutionaryRisk();
/* 48 */         i = j;
/*    */       } 
/*    */     } 
/*    */     
/* 52 */     if (i >= 0 && f > 0.0F)
/* 53 */       Game.revolutionManager.decreaseRevolutionaryRisk(paramInt, i); 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\rebels\HappinessAI.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */