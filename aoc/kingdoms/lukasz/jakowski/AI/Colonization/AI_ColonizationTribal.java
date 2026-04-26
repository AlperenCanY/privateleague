/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Colonization;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class AI_ColonizationTribal
/*    */ {
/*    */   public static boolean colonize(int civID) {
/* 13 */     if ((Game.getCiv(civID)).fGold > Game.aiValues.COLONIZE_MIN_GOLD && (Game.getCiv(civID)).fManpower > (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * Game.aiValues.COLONIZE_MIN_MANPOWER_X_REGIMENTS_TRIBAL)) {
/* 14 */       List<Integer> neighProvinces = new ArrayList<>();
/*    */       int i;
/* 16 */       for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 17 */         for (int j = 0; j < Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvincesSize(); j++) {
/* 18 */           if (Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j)).getCivID() == 0 && Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j)).getWasteland() < 0 && 
/* 19 */             !neighProvinces.contains(Integer.valueOf(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j)))) {
/* 20 */             neighProvinces.add(Integer.valueOf(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j)));
/*    */             
/* 22 */             (Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j))).aiInvestScore = Game.aiValues.COLONIZE_SCORE_PER_NEIGH_PROVINCE + Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j)).getGrowthRateWithBonuses();
/*    */           } 
/*    */         } 
/*    */       } 
/*    */ 
/*    */       
/* 28 */       if (neighProvinces.isEmpty() || Game.oR.nextInt(100) < Game.aiValues.COLONIZE_OVER_SEA_CHANCE) {
/* 29 */         for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 30 */           for (int j = 0; j < Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringSeaProvincesSize(); j++) {
/* 31 */             for (int k = 0; k < Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringSeaProvinces(j)).getNeighboringProvincesSize(); k++) {
/* 32 */               int pID = Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringSeaProvinces(j)).getNeighboringProvinces(k);
/*    */               
/* 34 */               if (!Game.getProvince(pID).getSeaProvince() && Game.getProvince(pID).getCivID() == 0 && Game.getProvince(pID).getWasteland() < 0) {
/* 35 */                 neighProvinces.add(Integer.valueOf(pID));
/*    */                 
/* 37 */                 (Game.getProvince(pID)).aiInvestScore = Game.aiValues.COLONIZE_SCORE_PER_NEIGH_PROVINCE + Game.getProvince(pID).getGrowthRateWithBonuses();
/*    */               } 
/*    */             } 
/*    */           } 
/*    */         } 
/*    */       }
/*    */       
/* 44 */       if (!neighProvinces.isEmpty()) {
/* 45 */         for (int a = 0; a < Game.aiValues.COLONIZE_PROVINCES_LIMIT_TRIBAL && neighProvinces.size() > 0; a++) {
/* 46 */           int bestID = 0;
/*    */           
/* 48 */           for (int j = neighProvinces.size() - 1; j > 0; j--) {
/* 49 */             if ((Game.getProvince(((Integer)neighProvinces.get(bestID)).intValue())).aiInvestScore < (Game.getProvince(((Integer)neighProvinces.get(j)).intValue())).aiInvestScore) {
/* 50 */               bestID = j;
/*    */             }
/*    */           } 
/*    */           
/* 54 */           if (!AI_Colonization.aiColonize(civID, ((Integer)neighProvinces.get(bestID)).intValue())) {
/* 55 */             neighProvinces.clear();
/* 56 */             return true;
/*    */           } 
/*    */           
/* 59 */           neighProvinces.remove(bestID);
/*    */         } 
/*    */         
/* 62 */         neighProvinces.clear();
/* 63 */         return true;
/*    */       } 
/*    */       
/* 66 */       neighProvinces.clear();
/*    */     } 
/*    */     
/* 69 */     return true;
/*    */   }
/*    */   
/*    */   public static boolean canColonize(int civID) {
/*    */     int i;
/* 74 */     for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 75 */       for (int j = 0; j < Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvincesSize(); j++) {
/* 76 */         if (Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j)).getCivID() == 0 && Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j)).getWasteland() < 0) {
/* 77 */           return true;
/*    */         }
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 83 */     for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 84 */       for (int j = 0; j < Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringSeaProvincesSize(); j++) {
/* 85 */         for (int k = 0; k < Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringSeaProvinces(j)).getNeighboringProvincesSize(); k++) {
/* 86 */           int pID = Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringSeaProvinces(j)).getNeighboringProvinces(k);
/*    */           
/* 88 */           if (!Game.getProvince(pID).getSeaProvince() && Game.getProvince(pID).getCivID() == 0 && Game.getProvince(pID).getWasteland() < 0) {
/* 89 */             return true;
/*    */           }
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 95 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Colonization\AI_ColonizationTribal.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */