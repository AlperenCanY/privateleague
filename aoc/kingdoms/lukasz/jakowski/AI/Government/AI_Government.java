/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Government;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.AI.Colonization.AI_ColonizationTribal;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class AI_Government
/*    */ {
/*    */   public static final void updateGovernment() {
/*    */     try {
/* 17 */       int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_CHANGE_GOVERNMENT;
/*    */       
/* 19 */       for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_CHANGE_GOVERNMENT) {
/* 20 */         if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i)) {
/* 21 */           updateGovernment(i);
/*    */         }
/*    */       } 
/* 24 */     } catch (Exception ex) {
/* 25 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public static final void updateGovernment(int civID) {
/* 31 */     if (((Game.ideologiesManager.getIdeology(Game.getCiv(civID).getIdeologyID())).CITY_STATE && Game.getCiv(civID).getNumOfProvinces() > Game.aiValues.CHANGE_GOVERNMENT_CITY_STATE_IF_PROVINCES_OVER) || (
/* 32 */       (Game.ideologiesManager.getIdeology(Game.getCiv(civID).getIdeologyID())).TRIBAL && Game.getCiv(civID).getNumOfProvinces() > Game.aiValues.CHANGE_GOVERNMENT_TRIBAL_IF_PROVINCES_OVER) || (
/* 33 */       (Game.ideologiesManager.getIdeology(Game.getCiv(civID).getIdeologyID())).MUST_BE_CHANGED && Game_Calendar.TURN_ID > Game.aiValues.CHANGE_GOVERNMENT_MUST_BE_CHANGED_IF_TURN_OVER))
/*    */     {
/* 35 */       if (!(Game.getCiv(civID)).diplomacy.isAtWar()) {
/* 36 */         if (GameValues.colonization.AI_DONT_CHANGE_GOVERNMENT_IF_CAN_COLONIZE && (Game.ideologiesManager.getIdeology(Game.getCiv(civID).getIdeologyID())).TRIBAL && 
/* 37 */           AI_ColonizationTribal.canColonize(civID)) {
/* 38 */           AI_ColonizationTribal.colonize(civID);
/*    */           
/*    */           return;
/*    */         } 
/*    */         
/* 43 */         List<Integer> possible = new ArrayList<>();
/*    */         
/* 45 */         for (int i = 0; i < Game.ideologiesManager.getIdeologiesSize(); i++) {
/* 46 */           if (((Game.ideologiesManager.getIdeology(i)).REQUIRED_TECHNOLOGY < 0 || Game.getCiv(civID).getTechResearched((Game.ideologiesManager.getIdeology(i)).REQUIRED_TECHNOLOGY)) && 
/* 47 */             !(Game.ideologiesManager.getIdeology(i)).CITY_STATE && !(Game.ideologiesManager.getIdeology(i)).TRIBAL && !(Game.ideologiesManager.getIdeology(i)).REVOLUTIONISTS && !(Game.ideologiesManager.getIdeology(i)).MUST_BE_CHANGED) {
/* 48 */             possible.add(Integer.valueOf(i));
/*    */           }
/*    */         } 
/*    */ 
/*    */         
/* 53 */         if (!possible.isEmpty()) {
/* 54 */           Game.ideologiesManager.changeGovernmentType(civID, ((Integer)possible.get(Game.oR.nextInt(possible.size()))).intValue(), true);
/*    */           
/* 56 */           possible.clear();
/*    */         } 
/*    */       } 
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Government\AI_Government.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */