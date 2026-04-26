/*    */ package aoc.kingdoms.lukasz.map.diplomacy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*    */ 
/*    */ public class LibertyDesireManager
/*    */ {
/*    */   public static void updateLibertyDesire() {
/*    */     try {
/* 13 */       for (int i = Game_Calendar.TURN_ID % GameValues.gameUpdate.GAME_UPDATE_VASSAL_LIBERTY_DESIRE; i < Game.getCivsSize(); i += GameValues.gameUpdate.GAME_UPDATE_VASSAL_LIBERTY_DESIRE) {
/* 14 */         if ((Game.getCiv(i)).diplomacy.iVassalsSize > 0) {
/* 15 */           if (Game.getCiv(i).getNumOfProvinces() > 0) {
/* 16 */             for (int a = 0; a < (Game.getCiv(i)).diplomacy.iVassalsSize; a++) {
/* 17 */               int vassalID = ((Vassal)(Game.getCiv(i)).diplomacy.lVassals.get(a)).c;
/*    */               
/* 19 */               ((Vassal)(Game.getCiv(i)).diplomacy.lVassals.get(a)).setLibertyDesire_Change(getUpdateLibertyDesireValue(i, vassalID));
/*    */               
/* 21 */               if (!M_Players.isPlayer(vassalID) && ((Vassal)(Game.getCiv(i)).diplomacy.lVassals.get(a)).lD > GameValues.vassal.AI_DAMAGE_RELATIONS_IF_LIBERTY_DESIRE_OVER) {
/* 22 */                 (Game.getCiv(vassalID)).diplomacy.addDamageRelations(vassalID, i);
/*    */               }
/*    */             } 
/*    */           } else {
/*    */             
/* 27 */             for (int a = (Game.getCiv(i)).diplomacy.iVassalsSize - 1; a >= 0; a--) {
/* 28 */               int vassalID = ((Vassal)(Game.getCiv(i)).diplomacy.lVassals.get(a)).c;
/*    */               
/* 30 */               Game.getCiv(vassalID).setPuppetOfCivID(vassalID);
/*    */             } 
/*    */           } 
/*    */         }
/*    */       } 
/* 35 */     } catch (Exception ex) {
/* 36 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static float getUpdateLibertyDesireValue(int lordID, int vassalID) {
/* 43 */     float out = GameValues.vassal.LIBERTY_DESIRE_CHANGE_PER_UPDATE + (Game.getCiv(vassalID)).diplomacy.getRelation(lordID) * GameValues.vassal.LIBERTY_DESIRE_CHANGE_PER_RELATION;
/*    */     
/* 45 */     if (!(Game.getCiv(lordID)).diplomacy.getVassal_CanDeclareWar(vassalID)) {
/* 46 */       out += GameValues.vassal.LIBERTY_DESIRE_CANT_DECLARE_WAR;
/*    */     }
/*    */     
/* 49 */     if ((Game.getCiv(vassalID)).iRegimentsLimit > (Game.getCiv(lordID)).iRegimentsLimit) {
/* 50 */       out += GameValues.vassal.LIBERTY_DESIRE_PER_REGIMENT_MORE_THAN_LORD * ((Game.getCiv(vassalID)).iRegimentsLimit - (Game.getCiv(lordID)).iRegimentsLimit);
/*    */     } else {
/*    */       
/* 53 */       out += GameValues.vassal.LIBERTY_DESIRE_PER_REGIMENT_LESS_THAN_LORD * ((Game.getCiv(lordID)).iRegimentsLimit - (Game.getCiv(vassalID)).iRegimentsLimit);
/*    */     } 
/*    */     
/* 56 */     if ((Game.getCiv(vassalID)).iCivRankPosition < (Game.getCiv(lordID)).iCivRankPosition) {
/* 57 */       out += GameValues.vassal.LIBERTY_DESIRE_IF_RANK_POSITION_HIGHER_THAN_LORD;
/*    */     } else {
/*    */       
/* 60 */       out += GameValues.vassal.LIBERTY_DESIRE_IF_NOT_RANK_POSITION_HIGHER_THAN_LORD;
/*    */     } 
/*    */     
/* 63 */     return out;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\diplomacy\LibertyDesireManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */