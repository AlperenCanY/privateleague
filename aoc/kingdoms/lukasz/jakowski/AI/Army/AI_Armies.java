/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*    */ import aoc.kingdoms.lukasz.map.army.ArmyPosition;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AI_Armies
/*    */ {
/*    */   public static final void regroupPeace(int civID) {
/*    */     try {
/* 17 */       if (!(Game.getCiv(civID)).diplomacy.isAtWar() && Game.getCiv(civID).getNumOfProvinces() > 0) {
/*    */ 
/*    */         
/* 20 */         List<ArmyPosition> toMove = new ArrayList<>();
/*    */         int i;
/* 22 */         for (i = 0; i < (Game.getCiv(civID)).iArmyPositionSize; i++) {
/* 23 */           if (Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getCivID() != civID) {
/* 24 */             ArmyDivision armyDivision = Game.getProvince(Game.getCiv(civID).getArmyPosition(i)).getArmy(Game.getCiv(civID).getArmyPositionKey(i));
/*    */             
/* 26 */             if (armyDivision != null && !armyDivision.inBattle && !armyDivision.inRetreat) {
/* 27 */               toMove.add(new ArmyPosition(Game.getCiv(civID).getArmyPosition(i), Game.getCiv(civID).getArmyPositionKey(i)));
/*    */             }
/*    */           } 
/*    */         } 
/*    */ 
/*    */         
/* 33 */         for (i = toMove.size() - 1; i >= 0; i--) {
/* 34 */           int bestID = Game.getCiv(civID).getProvinceID(0);
/* 35 */           float bestDistance = Game.getDistanceFromProvinceToProvince(((ArmyPosition)toMove.get(i)).provinceID, Game.getCiv(civID).getProvinceID(0));
/*    */           
/* 37 */           for (int j = 1; j < Game.getCiv(civID).getNumOfProvinces(); j++) {
/* 38 */             if (bestDistance > Game.getDistanceFromProvinceToProvince(((ArmyPosition)toMove.get(i)).provinceID, Game.getCiv(civID).getProvinceID(j))) {
/* 39 */               bestID = Game.getCiv(civID).getProvinceID(j);
/* 40 */               bestDistance = Game.getDistanceFromProvinceToProvince(((ArmyPosition)toMove.get(i)).provinceID, Game.getCiv(civID).getProvinceID(j));
/*    */             } 
/*    */           } 
/*    */           
/* 44 */           Game.getCiv(civID).newMove(((ArmyPosition)toMove.get(i)).provinceID, bestID, ((ArmyPosition)toMove.get(i)).key, 0, false);
/*    */         } 
/*    */       } 
/* 47 */     } catch (Exception ex) {
/* 48 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_Armies.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */