/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.map.MercenariesManager;
/*    */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*    */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*    */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*    */ import aoc.kingdoms.lukasz.map.province.Province;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AI_RecruitMercenaries
/*    */ {
/*    */   public static void recruitMercenaries(int civID) {
/* 18 */     if ((Game.getCiv(civID)).fGold < ArmyManager.averageArmyCost * (GameValues.army.MERCENARIES_COST_EXTRA_PER_REGIMENT + (((Game.getCiv(civID)).iRegiments > (Game.getCiv(civID)).iRegimentsLimit) ? GameValues.army.REGIMENTS_LIMIT_RECRUIT_COST_OVER : 0.0F)) * Game.aiValuesArmies.RECRUIT_MERCENARIES_MIN_REGIMENTS) {
/*    */       return;
/*    */     }
/*    */     
/* 22 */     int enemyArmy = 0;
/*    */     
/* 24 */     for (int i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 25 */       Province province = Game.getProvince(Game.getCiv(civID).getProvinceID(i));
/*    */       
/* 27 */       for (int j = 0; j < province.getArmySize(); j++) {
/* 28 */         if (DiplomacyManager.isAtWar(civID, (province.getArmy(j)).civID)) {
/* 29 */           enemyArmy += (province.getArmy(j)).iArmyRegimentSize;
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 34 */     enemyArmy = (int)(enemyArmy * Game.aiValuesArmies.RECRUIT_MERCENARIES_ENEMY_ARMIES_MODIFIER);
/*    */     
/* 36 */     if (enemyArmy > (Game.getCiv(civID)).iRegiments * Game.aiValuesArmies.RECRUIT_MERCENARIES_OWN_ARMIES_MODIFIER) {
/* 37 */       enemyArmy -= (int)((Game.getCiv(civID)).iRegiments * Game.aiValuesArmies.RECRUIT_MERCENARIES_OWN_ARMIES_MODIFIER);
/*    */     }
/*    */     
/* 40 */     recruitMercenaries(civID, Math.max(enemyArmy, 0));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static void recruitMercenaries(int civID, int limit) {
/* 46 */     if (limit < 1) {
/*    */       return;
/*    */     }
/*    */     
/* 50 */     Civilization civ = Game.getCiv(civID);
/*    */     
/* 52 */     if (civ.fGold > ArmyManager.averageArmyCost * (GameValues.army.MERCENARIES_COST_EXTRA_PER_REGIMENT + ((civ.iRegiments > civ.iRegimentsLimit) ? GameValues.army.REGIMENTS_LIMIT_RECRUIT_COST_OVER : 0.0F)) * Game.aiValuesArmies.RECRUIT_MERCENARIES_MIN_REGIMENTS) {
/* 53 */       List<Integer> possibleProvinces = new ArrayList<>();
/*    */       
/* 55 */       for (int a = 0; a < civ.getNumOfProvinces(); a++) {
/* 56 */         if (!Game.getProvince(civ.getProvinceID(a)).isOccupied()) {
/* 57 */           possibleProvinces.add(Integer.valueOf(civ.getProvinceID(a)));
/*    */         }
/*    */       } 
/*    */       
/* 61 */       if (!possibleProvinces.isEmpty()) {
/* 62 */         for (int i = 0; i < Game.aiValuesArmies.RECRUIT_MERCENARIES_ACTION_LIMIT && !possibleProvinces.isEmpty(); i++) {
/* 63 */           int bestProvinceID = Game.oR.nextInt(possibleProvinces.size());
/*    */           
/* 65 */           int recruited = recruitMercenariesArmy(civID, ((Integer)possibleProvinces.get(bestProvinceID)).intValue());
/*    */           
/* 67 */           if (recruited == 0) {
/*    */             return;
/*    */           }
/*    */           
/* 71 */           limit -= recruited;
/*    */           
/* 73 */           if (limit >= 0) {
/*    */             return;
/*    */           }
/*    */           
/* 77 */           if (possibleProvinces.size() > Game.aiValuesArmies.RECRUIT_MERCENARIES_ACTION_LIMIT) {
/* 78 */             possibleProvinces.remove(bestProvinceID);
/*    */           }
/*    */         } 
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   private static int recruitMercenariesArmy(int civID, int provinceID) {
/* 86 */     List<MercenariesManager.MercenaryArmy> mercenaryArmies = MercenariesManager.getMercenaryArmies(civID);
/*    */     
/* 88 */     for (int i = mercenaryArmies.size() - 1; i >= 0; i--) {
/* 89 */       if ((Game.getCiv(civID)).fGold > ((MercenariesManager.MercenaryArmy)mercenaryArmies.get(i)).iCost) {
/* 90 */         MercenariesManager.recruitMercenaries(civID, provinceID, mercenaryArmies.get(i));
/*    */ 
/*    */         
/* 93 */         return ((MercenariesManager.MercenaryArmy)mercenaryArmies.get(i)).iUnitID.size();
/*    */       } 
/*    */     } 
/*    */     
/* 97 */     return 0;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_RecruitMercenaries.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */