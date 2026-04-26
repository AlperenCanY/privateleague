/*    */ package aoc.kingdoms.lukasz.jakowski.AI;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ 
/*    */ public class AI_ConvertReligion
/*    */ {
/*    */   public static final void convertReligion(int civID) {
/* 10 */     if ((Game.getCiv(civID)).convertReligion.provincesSize > 0) {
/*    */       try {
/* 12 */         for (int i = 0; i < (Game.getCiv(civID)).convertReligion.provincesSize; i++) {
/* 13 */           buildProvince_AIConvertScore_Default(civID, ((Integer)(Game.getCiv(civID)).convertReligion.provinces.get(i)).intValue());
/*    */         }
/*    */         
/* 16 */         while ((Game.getCiv(civID)).fGold > GameValues.religion.DEFAULT_CONVERSION_COST && (Game.getCiv(civID)).convertReligion.provincesSize > 0) {
/* 17 */           int bestProvinceID = 0;
/*    */ 
/*    */           
/* 20 */           for (int j = 1; j < (Game.getCiv(civID)).convertReligion.provincesSize; j++) {
/* 21 */             if ((Game.getProvince(((Integer)(Game.getCiv(civID)).convertReligion.provinces.get(bestProvinceID)).intValue())).aiScore_CoresReligion < (Game.getProvince(((Integer)(Game.getCiv(civID)).convertReligion.provinces.get(j)).intValue())).aiScore_CoresReligion) {
/* 22 */               bestProvinceID = j;
/*    */             }
/*    */           } 
/*    */ 
/*    */ 
/*    */           
/* 28 */           if ((Game.getProvince(((Integer)(Game.getCiv(civID)).convertReligion.provinces.get(bestProvinceID)).intValue())).aiScore_CoresReligion < 0.0F) {
/*    */             break;
/*    */           }
/*    */           
/* 32 */           if (!Game.getProvince(((Integer)(Game.getCiv(civID)).convertReligion.provinces.get(bestProvinceID)).intValue()).addReligionConversion()) {
/* 33 */             (Game.getCiv(civID)).convertReligion.checkProvince(((Integer)(Game.getCiv(civID)).convertReligion.provinces.get(bestProvinceID)).intValue(), civID);
/*    */             return;
/*    */           } 
/*    */         } 
/* 37 */       } catch (Exception ex) {
/* 38 */         CFG.exceptionStack(ex);
/*    */       } 
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final void buildProvince_AIConvertScore_Default(int civID, int nProvinceID) {
/* 46 */     if ((Game.getProvince(nProvinceID)).religionConversion != null) {
/* 47 */       (Game.getProvince(nProvinceID)).aiScore_CoresReligion = -999999.0F;
/*    */     }
/* 49 */     else if (Game.getProvince(nProvinceID).getReligion() == Game.getCiv(civID).getReligionID()) {
/* 50 */       (Game.getProvince(nProvinceID)).aiScore_CoresReligion = -999999.0F;
/*    */       
/* 52 */       (Game.getCiv(civID)).convertReligion.removeProvince(nProvinceID);
/*    */     } else {
/*    */       
/* 55 */       (Game.getProvince(nProvinceID)).aiScore_CoresReligion = Game.aiValuesConvert.BUILD_SCORE_MIN;
/*    */       
/* 57 */       (Game.getProvince(nProvinceID)).aiScore_CoresReligion += Game.aiValuesConvert.SCORE_PER_GROWTH_RATE * Game.getProvince(nProvinceID).getGrowthRateWithBonuses();
/* 58 */       (Game.getProvince(nProvinceID)).aiScore_CoresReligion += Game.aiValuesConvert.SCORE_PER_ECONOMY * Game.getProvince(nProvinceID).getEconomyWithBonuses();
/*    */       
/* 60 */       (Game.getProvince(nProvinceID)).aiScore_CoresReligion += Game.aiValuesConvert.SCORE_DISTANCE_FROM_CAPITAL * (Game.getProvince(nProvinceID)).aiDistanceToCapital;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\AI_ConvertReligion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */