/*    */ package aoc.kingdoms.lukasz.map.map;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ import aoc.kingdoms.lukasz.map.war.War;
/*    */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*    */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*    */ 
/*    */ 
/*    */ public final class PeaceViewHelper
/*    */ {
/*    */   public static void updatePeaceView(String paramString) {
/* 15 */     for (byte b = 0; b < Game.getCivsSize(); b++) {
/* 16 */       (Game.getCiv(b)).warView_ParticipatesInWar = false;
/*    */     }
/*    */     
/*    */     try {
/* 20 */       if (!WarManager.lWars.containsKey(paramString)) {
/*    */         return;
/*    */       }
/*    */       
/* 24 */       War war = (War)WarManager.lWars.get(paramString);
/* 25 */       if (war.isDefender(Game.player.iCivID)) {
/* 26 */         for (byte b2 = 1; b2 < Game.getCivsSize(); b2++) {
/* 27 */           if (war.isAggressor(b2)) {
/* 28 */             (Game.getCiv(b2)).warView_ParticipatesInWar = true;
/* 29 */             if (GameValues.peace.PEACE_TAKE_PROVINCES_FROM_ALLIES) {
/* 30 */               (Game.getCiv(b2)).warView_IsAggressor = !war.isAggressor(b2);
/*    */             } else {
/* 32 */               (Game.getCiv(b2)).warView_IsAggressor = (((WarCivilization)war.lAggressors.get(0)).iCivID != b2);
/*    */             } 
/* 34 */           } else if (war.isDefender(b2)) {
/* 35 */             (Game.getCiv(b2)).warView_ParticipatesInWar = true;
/* 36 */             (Game.getCiv(b2)).warView_IsAggressor = true;
/*    */           } 
/*    */         } 
/*    */       } else {
/* 40 */         for (byte b2 = 1; b2 < Game.getCivsSize(); b2++) {
/* 41 */           if (war.isAggressor(b2)) {
/* 42 */             (Game.getCiv(b2)).warView_ParticipatesInWar = true;
/* 43 */             (Game.getCiv(b2)).warView_IsAggressor = true;
/* 44 */           } else if (war.isDefender(b2)) {
/* 45 */             (Game.getCiv(b2)).warView_ParticipatesInWar = true;
/* 46 */             if (GameValues.peace.PEACE_TAKE_PROVINCES_FROM_ALLIES) {
/* 47 */               (Game.getCiv(b2)).warView_IsAggressor = !war.isDefender(b2);
/*    */             } else {
/* 49 */               (Game.getCiv(b2)).warView_IsAggressor = (((WarCivilization)war.lDefenders.get(0)).iCivID != b2);
/*    */             } 
/*    */           } 
/*    */         } 
/*    */       } 
/*    */       
/* 55 */       for (byte b1 = 0; b1 < Game.getProvincesSize(); b1++) {
/* 56 */         if (Game.getProvince(b1).getCivID() > 0 && 
/* 57 */           (Game.getCiv(Game.getProvince(b1).getCivID())).warView_ParticipatesInWar && 
/* 58 */           !(Game.getCiv(Game.getProvince(b1).getCivID())).warView_IsAggressor) {
/* 59 */           (Game.getProvince(b1)).peaceTreatyIsToTake = true;
/*    */         }
/*    */       } 
/* 62 */     } catch (Exception exception) {
/* 63 */       CFG.exceptionStack(exception);
/* 64 */       ProvinceDraw.clearBiggestCities();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\map\PeaceViewHelper.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */