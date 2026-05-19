/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Nukes;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.Capital.M_DropAtomicBomb;
/*    */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*    */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class AI_Nuke
/*    */ {
/*    */   public static void useNukes(int civID) {
/* 14 */     if (Game.getCiv(civID).getNukes() > 0)
/*    */       try {
/* 16 */         List<Integer> possibleProvinces = new ArrayList<>();
/*    */         
/* 18 */         for (int i = 0; i < (Game.getCiv(civID)).diplomacy.iAtWarSize; i++) {
/* 19 */           Civilization civ = Game.getCiv(((Integer)(Game.getCiv(civID)).diplomacy.atWar.get(i)).intValue());
/*    */           
/* 21 */           for (int j = 0; j < civ.getNumOfProvinces(); j++) {
/* 22 */             if (!Game.getProvince(civ.getProvinceID(j)).isOccupied() && 
/* 23 */               Game.getProvince(civ.getProvinceID(j)).getDevastation() < GameValues.atomic.AI_NUKE_IF_DEVASTATION_BELOW) {
/* 24 */               possibleProvinces.add(Integer.valueOf(civ.getProvinceID(j)));
/*    */             }
/*    */           } 
/*    */         } 
/*    */ 
/*    */         
/* 30 */         while (Game.getCiv(civID).getNukes() > 0 && !possibleProvinces.isEmpty()) {
/* 31 */           int bestID = 0;
/*    */           
/*    */           int a;
/* 34 */           for (a = 0; !possibleProvinces.isEmpty() && a < Game.getProvince(((Integer)possibleProvinces.get(bestID)).intValue()).getArmySize(); a++) {
/* 35 */             if ((Game.getProvince(((Integer)possibleProvinces.get(bestID)).intValue()).getArmy(a)).civID == civID) {
/* 36 */               possibleProvinces.remove(bestID);
/*    */             }
/*    */           } 
/*    */ 
/*    */           
/* 41 */           if (possibleProvinces.isEmpty()) {
/*    */             break;
/*    */           }
/*    */           
/* 45 */           for (a = possibleProvinces.size() - 1; a >= 0; a--) {
/* 46 */             if (Game.getProvince(((Integer)possibleProvinces.get(bestID)).intValue()).getPopulationTotal() < Game.getProvince(((Integer)possibleProvinces.get(a)).intValue()).getPopulationTotal()) {
/* 47 */               bestID = a;
/*    */             }
/*    */           } 
/*    */           
/* 51 */           if (SteamMultiManager.lobbyData != null && SteamMultiManager.lobbyData.lobbyID != null && SteamMultiManager.isHost()) {
/*    */             M_DropAtomicBomb.requestCommand(civID, ((Integer)possibleProvinces.get(bestID)).intValue());
/*    */           } else {
/*    */             Game.dropAtomicBomb(civID, ((Integer)possibleProvinces.get(bestID)).intValue());
/*    */           }
/* 52 */           possibleProvinces.remove(bestID);
/*    */         } 
/*    */         
/* 55 */         possibleProvinces.clear();
/* 56 */       } catch (Exception ex) {
/* 57 */         CFG.exceptionStack(ex);
/*    */       }  
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\jakowski\AI\Nukes\AI_Nuke.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
