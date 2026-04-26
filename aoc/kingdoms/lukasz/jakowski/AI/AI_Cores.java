/*    */ package aoc.kingdoms.lukasz.jakowski.AI;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ 
/*    */ public class AI_Cores
/*    */ {
/*    */   public static final void createCore(int civID) {
/* 10 */     if ((Game.getCiv(civID)).civilizationCores.provincesSize > 0) {
/*    */       try {
/* 12 */         for (int i = 0; i < (Game.getCiv(civID)).civilizationCores.provincesSize; i++) {
/* 13 */           buildProvince_AICoresScore_Default(civID, ((Integer)(Game.getCiv(civID)).civilizationCores.provinces.get(i)).intValue());
/*    */         }
/*    */         
/* 16 */         while ((Game.getCiv(civID)).fGold > GameValues.core.CORE_CREATION_COST_DEFAULT && (Game.getCiv(civID)).civilizationCores.provincesSize > 0) {
/* 17 */           int bestProvinceID = 0;
/*    */ 
/*    */ 
/*    */           
/* 21 */           for (int j = 1; j < (Game.getCiv(civID)).civilizationCores.provincesSize; j++) {
/* 22 */             if ((Game.getProvince(((Integer)(Game.getCiv(civID)).civilizationCores.provinces.get(bestProvinceID)).intValue())).aiScore_CoresReligion < (Game.getProvince(((Integer)(Game.getCiv(civID)).civilizationCores.provinces.get(j)).intValue())).aiScore_CoresReligion) {
/* 23 */               bestProvinceID = j;
/*    */             }
/*    */           } 
/*    */ 
/*    */ 
/*    */           
/* 29 */           if ((Game.getProvince(((Integer)(Game.getCiv(civID)).civilizationCores.provinces.get(bestProvinceID)).intValue())).aiScore_CoresReligion < 0.0F) {
/*    */             break;
/*    */           }
/*    */           
/* 33 */           if (!Game.getProvince(((Integer)(Game.getCiv(civID)).civilizationCores.provinces.get(bestProvinceID)).intValue()).addCoreCreation()) {
/* 34 */             (Game.getCiv(civID)).civilizationCores.checkProvince(((Integer)(Game.getCiv(civID)).civilizationCores.provinces.get(bestProvinceID)).intValue(), civID);
/*    */             return;
/*    */           } 
/*    */         } 
/* 38 */       } catch (Exception ex) {
/* 39 */         CFG.exceptionStack(ex);
/*    */       } 
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final void buildProvince_AICoresScore_Default(int civID, int nProvinceID) {
/* 47 */     if ((Game.getProvince(nProvinceID)).coreCreation != null) {
/* 48 */       (Game.getProvince(nProvinceID)).aiScore_CoresReligion = -999999.0F;
/*    */     }
/* 50 */     else if (Game.getProvince(nProvinceID).haveACore(civID)) {
/* 51 */       (Game.getProvince(nProvinceID)).aiScore_CoresReligion = -999999.0F;
/*    */       
/* 53 */       (Game.getCiv(civID)).civilizationCores.removeProvince(nProvinceID);
/*    */     } else {
/*    */       
/* 56 */       (Game.getProvince(nProvinceID)).aiScore_CoresReligion = Game.aiValuesCores.BUILD_SCORE_MIN;
/*    */       
/* 58 */       (Game.getProvince(nProvinceID)).aiScore_CoresReligion += Game.aiValuesCores.SCORE_PER_GROWTH_RATE * Game.getProvince(nProvinceID).getGrowthRateWithBonuses();
/* 59 */       (Game.getProvince(nProvinceID)).aiScore_CoresReligion += Game.aiValuesCores.SCORE_PER_ECONOMY * Game.getProvince(nProvinceID).getEconomyWithBonuses();
/*    */       
/* 61 */       (Game.getProvince(nProvinceID)).aiScore_CoresReligion += Game.aiValuesCores.SCORE_DISTANCE_FROM_CAPITAL * (Game.getProvince(nProvinceID)).aiDistanceToCapital;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\AI_Cores.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */