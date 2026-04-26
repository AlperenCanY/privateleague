/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Invest;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class AI_GrowthRate
/*    */ {
/*    */   public static final void increaseGrowthRate(int iCivID, float minGold) {
/* 11 */     int rand = Game.oR.nextInt(100);
/*    */     
/* 13 */     if (rand < Game.aiValuesBuild.INCREASE_GROWTH_RATE_SCORE_RANDOM) {
/* 14 */       for (int j = Math.min(Game.aiValues.INVEST_LIMIT_PER_TURN_RANDOM_LIMIT, 1 + Game.getCiv(iCivID).getNumOfProvinces() / 2); j >= 0; j--) {
/* 15 */         int randomProvince = Game.aiManager.getRandomProvince(iCivID);
/*    */         
/* 17 */         if (!Game.getProvince(randomProvince).addIncreaseGrowthRateInProvince()) {
/*    */           return;
/*    */         }
/*    */         
/* 21 */         if (minGold >= (Game.getCiv(iCivID)).fGold) {
/*    */           return;
/*    */         }
/*    */       } 
/*    */       
/*    */       return;
/*    */     } 
/*    */     
/* 29 */     buildScore_IncreaseGrowthRate(iCivID);
/*    */ 
/*    */     
/* 32 */     List<Integer> tInvested = new ArrayList<>();
/*    */     
/* 34 */     for (int i = Game.aiValues.INVEST_LIMIT_PER_TURN; i > 0; i--) {
/* 35 */       int investInProvinceID = -1;
/* 36 */       int checkInvestID = 0;
/*    */       
/* 38 */       for (; checkInvestID < Game.getCiv(iCivID).getNumOfProvinces(); checkInvestID++) {
/* 39 */         if (!tInvested.contains(Integer.valueOf(Game.getCiv(iCivID).getProvinceID(checkInvestID))) && 
/* 40 */           (Game.getProvince(Game.getCiv(iCivID).getProvinceID(checkInvestID))).aiInvestScore > 0.0F) {
/* 41 */           investInProvinceID = checkInvestID;
/*    */           
/*    */           break;
/*    */         } 
/*    */       } 
/*    */       
/* 47 */       if (investInProvinceID >= 0) {
/* 48 */         for (; checkInvestID < Game.getCiv(iCivID).getNumOfProvinces(); checkInvestID++) {
/* 49 */           if ((Game.getProvince(Game.getCiv(iCivID).getProvinceID(checkInvestID))).aiInvestScore > 0.0F && 
/* 50 */             (Game.getProvince(Game.getCiv(iCivID).getProvinceID(investInProvinceID))).aiInvestScore < (Game.getProvince(Game.getCiv(iCivID).getProvinceID(checkInvestID))).aiInvestScore)
/*    */           {
/*    */             
/* 53 */             if (!tInvested.contains(Integer.valueOf(Game.getCiv(iCivID).getProvinceID(checkInvestID)))) {
/* 54 */               investInProvinceID = checkInvestID;
/*    */             }
/*    */           }
/*    */         } 
/*    */         
/* 59 */         for (int a = 1 + Game.oR.nextInt(Game.aiValuesBuild.INCREASE_GROWTH_RATE_RANDOM); a >= 0; a--) {
/* 60 */           if (!Game.getProvince(Game.getCiv(iCivID).getProvinceID(investInProvinceID)).addIncreaseGrowthRateInProvince() && 
/* 61 */             (Game.getCiv(iCivID)).fGold < Game.getIncreaseGrowthRateCost(Game.getCiv(iCivID).getProvinceID(investInProvinceID))) {
/* 62 */             tInvested.clear();
/*    */ 
/*    */             
/*    */             return;
/*    */           } 
/*    */         } 
/*    */         
/* 69 */         if (minGold >= (Game.getCiv(iCivID)).fGold) {
/* 70 */           tInvested.clear();
/*    */           
/*    */           return;
/*    */         } 
/* 74 */         tInvested.add(Integer.valueOf(Game.getCiv(iCivID).getProvinceID(investInProvinceID)));
/*    */         
/* 76 */         if (tInvested.size() == Game.getCiv(iCivID).getNumOfProvinces()) {
/* 77 */           tInvested.clear();
/*    */           
/*    */           return;
/*    */         } 
/*    */       } else {
/* 82 */         tInvested.clear();
/*    */         return;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final void buildScore_IncreaseGrowthRate(int iCivID) {
/* 91 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 92 */       buildScore_IncreaseGrowthRate_ProvinceID(Game.getCiv(iCivID).getProvinceID(i));
/*    */     }
/*    */   }
/*    */   
/*    */   public static final void buildScore_IncreaseGrowthRate_ProvinceID(int provinceID) {
/* 97 */     (Game.getProvince(provinceID)).aiInvestScore = Game.aiValues.SCORE_BASE + Game.getProvince(provinceID).getEconomyWithBonuses();
/*    */     
/* 99 */     (Game.getProvince(provinceID)).aiInvestScore *= AI_InvestInEconomy.buildScore_CoreReligion(provinceID);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Invest\AI_GrowthRate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */