/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Diplomacy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*    */ import aoc.kingdoms.lukasz.map.RivalsManager;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class AI_Rivals
/*    */ {
/*    */   public static void updateAI_Rivals() {
/*    */     try {
/* 18 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_CHOOSE_RIVALS;
/*    */       
/* 20 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_CHOOSE_RIVALS) {
/* 21 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/* 22 */           chooseRivals(i);
/*    */         }
/*    */       } 
/* 25 */     } catch (Exception ex) {
/* 26 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void chooseRivals(int civID) {
/*    */     try {
/* 32 */       if ((Game.getCiv(civID)).diplomacy.rivals.size() < GameValues.rivals.RIVALS_LIMIT) {
/* 33 */         List<Integer> rivals = RivalsManager.buildRivals(civID, GameValues.rivals.NUM_OF_RIVALS_TO_CHOOSE_FROM);
/* 34 */         List<Float> score = chooseRivals_BuildScore(civID, rivals);
/*    */         
/* 36 */         int rivalsSize = rivals.size();
/*    */         
/* 38 */         for (int a = (Game.getCiv(civID)).diplomacy.rivals.size(); a < GameValues.rivals.RIVALS_LIMIT && rivals.size() > 0; a++) {
/* 39 */           int bestID = 0;
/*    */           
/* 41 */           for (int i = 1; i < rivalsSize; i++) {
/* 42 */             if (((Float)score.get(bestID)).floatValue() > ((Float)score.get(i)).floatValue()) {
/* 43 */               bestID = i;
/*    */             }
/*    */           } 
/*    */           
/* 47 */           (Game.getCiv(civID)).diplomacy.addRival(civID, ((Integer)rivals.get(bestID)).intValue());
/*    */           
/* 49 */           rivals.remove(bestID);
/* 50 */           score.remove(bestID);
/* 51 */           rivalsSize = rivals.size();
/*    */         } 
/*    */         
/* 54 */         rivals.clear();
/* 55 */         score.clear();
/*    */       } 
/* 57 */     } catch (Exception ex) {
/* 58 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static List<Float> chooseRivals_BuildScore(int civID, List<Integer> rivals) {
/* 63 */     List<Float> out = new ArrayList<>();
/*    */     
/* 65 */     for (int i = 0, iSize = rivals.size(); i < iSize; i++) {
/* 66 */       if (DiplomacyManager.isAlly(civID, ((Integer)rivals.get(i)).intValue())) {
/* 67 */         out.add(Float.valueOf(999333.0F + (Game.getCiv(civID)).diplomacy.getRelation(((Integer)rivals.get(i)).intValue())));
/*    */       }
/* 69 */       else if ((Game.getCiv(civID)).diplomacy.haveDefensivePact(((Integer)rivals.get(i)).intValue())) {
/* 70 */         out.add(Float.valueOf(899999.0F + (Game.getCiv(civID)).diplomacy.getRelation(((Integer)rivals.get(i)).intValue())));
/*    */       } else {
/*    */         
/* 73 */         float tScore = Math.abs((Game.getCiv(civID)).iCivRankScore - (Game.getCiv(((Integer)rivals.get(i)).intValue())).iCivRankScore);
/*    */         
/* 75 */         out.add(Float.valueOf((tScore * GameValues.rivals.RIVALS_SCORE_MIN + tScore * GameValues.rivals.RIVALS_SCORE_DISTANCE * 
/* 76 */               Game.getDistance_PercOfMax(Game.getCiv(civID).getCapitalProvinceID(), Game.getCiv(((Integer)rivals.get(i)).intValue()).getCapitalProvinceID()) / ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).RIVALS_DISTANCE) * (
/* 77 */               Math.max(0.0F, 1.0F - GameValues.rivals.AI_RIVALS_SCORE_RELATION) + GameValues.rivals.AI_RIVALS_SCORE_RELATION * calculateScore((Game.getCiv(civID)).diplomacy.getRelation(((Integer)rivals.get(i)).intValue())))));
/*    */       } 
/*    */     } 
/*    */     
/* 81 */     return out;
/*    */   }
/*    */   
/*    */   public static float calculateScore(float value) {
/* 85 */     return (-0.5F * value + 50.0F) / 100.0F;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Diplomacy\AI_Rivals.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */