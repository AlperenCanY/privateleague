/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Invest;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class AI_IncreaseTaxEfficiency
/*     */ {
/*     */   public static final void increaseTaxEfficiency(int iCivID, float minGold) {
/*  11 */     int rand = Game.oR.nextInt(100);
/*     */     
/*  13 */     if (rand < Game.aiValuesBuild.INCREASE_TAX_EFFICIENCY_SCORE_RANDOM) {
/*  14 */       for (int j = Math.min(Game.aiValues.INVEST_LIMIT_PER_TURN_RANDOM_LIMIT, 1 + Game.getCiv(iCivID).getNumOfProvinces() / 2); j >= 0; j--) {
/*  15 */         int randomProvince = Game.aiManager.getRandomProvince(iCivID);
/*     */         
/*  17 */         if (!Game.getProvince(randomProvince).addIncreaseTaxEfficiencyInProvince()) {
/*     */           return;
/*     */         }
/*     */         
/*  21 */         if (minGold >= (Game.getCiv(iCivID)).fGold) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */       
/*     */       return;
/*     */     } 
/*  28 */     if (rand < Game.aiValuesBuild.INCREASE_TAX_EFFICIENCY_SCORE_GROWTH_RATE) {
/*  29 */       buildScore_InvestInEconomy_GrowthRate(iCivID);
/*     */     }
/*  31 */     else if (rand < Game.aiValuesBuild.INCREASE_TAX_EFFICIENCY_SCORE_DISTANCE) {
/*  32 */       buildScore_InvestInEconomy_Distance(iCivID);
/*     */     } else {
/*     */       
/*  35 */       buildScore_Invest_PayOff(iCivID);
/*     */     } 
/*     */     
/*  38 */     List<Integer> tInvested = new ArrayList<>();
/*     */     
/*  40 */     for (int i = Game.aiValues.INVEST_LIMIT_PER_TURN; i > 0; i--) {
/*  41 */       int investInProvinceID = -1;
/*  42 */       int checkInvestID = 0;
/*     */       
/*  44 */       for (; checkInvestID < Game.getCiv(iCivID).getNumOfProvinces(); checkInvestID++) {
/*  45 */         if (!tInvested.contains(Integer.valueOf(Game.getCiv(iCivID).getProvinceID(checkInvestID))) && 
/*  46 */           (Game.getProvince(Game.getCiv(iCivID).getProvinceID(checkInvestID))).aiInvestScore > 0.0F) {
/*  47 */           investInProvinceID = checkInvestID;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */       
/*  53 */       if (investInProvinceID >= 0) {
/*  54 */         for (; checkInvestID < Game.getCiv(iCivID).getNumOfProvinces(); checkInvestID++) {
/*  55 */           if ((Game.getProvince(Game.getCiv(iCivID).getProvinceID(checkInvestID))).aiInvestScore > 0.0F && 
/*  56 */             (Game.getProvince(Game.getCiv(iCivID).getProvinceID(investInProvinceID))).aiInvestScore < (Game.getProvince(Game.getCiv(iCivID).getProvinceID(checkInvestID))).aiInvestScore)
/*     */           {
/*     */             
/*  59 */             if (!tInvested.contains(Integer.valueOf(Game.getCiv(iCivID).getProvinceID(checkInvestID)))) {
/*  60 */               investInProvinceID = checkInvestID;
/*     */             }
/*     */           }
/*     */         } 
/*     */ 
/*     */         
/*  66 */         for (int a = 1 + Game.oR.nextInt(Game.aiValuesBuild.INCREASE_TAX_EFFICIENCY_RANDOM); a >= 0; a--) {
/*  67 */           if (!Game.getProvince(Game.getCiv(iCivID).getProvinceID(investInProvinceID)).addIncreaseTaxEfficiencyInProvince()) {
/*  68 */             if ((Game.getCiv(iCivID)).fGold < Game.getIncreaseTaxEfficiencyCost(Game.getCiv(iCivID).getProvinceID(investInProvinceID))) {
/*  69 */               tInvested.clear();
/*     */               
/*     */               return;
/*     */             } 
/*  73 */             if ((Game.getCiv(iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(Game.getCiv(iCivID).getProvinceID(investInProvinceID))) {
/*  74 */               tInvested.clear();
/*     */               
/*     */               return;
/*     */             } 
/*     */             
/*  79 */             if (Game.oR.nextInt(100) < Game.aiValuesBuild.INVEST_IN_ECONOMY_AFTER_INCREASE_TAXATION_IN_PROVINCE_CHANCE) {
/*  80 */               Game.getProvince(Game.getCiv(iCivID).getProvinceID(investInProvinceID)).addInvestInProvince();
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/*  85 */         if (minGold >= (Game.getCiv(iCivID)).fGold) {
/*  86 */           tInvested.clear();
/*     */           
/*     */           return;
/*     */         } 
/*  90 */         tInvested.add(Integer.valueOf(Game.getCiv(iCivID).getProvinceID(investInProvinceID)));
/*     */         
/*  92 */         if (tInvested.size() == Game.getCiv(iCivID).getNumOfProvinces()) {
/*  93 */           tInvested.clear();
/*     */           
/*     */           return;
/*     */         } 
/*     */       } else {
/*  98 */         tInvested.clear();
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_GrowthRate(int iCivID) {
/* 107 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 108 */       buildScore_InvestInEconomy_GrowthRate_ProvinceID(Game.getCiv(iCivID).getProvinceID(i));
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_GrowthRate_ProvinceID(int provinceID) {
/* 113 */     (Game.getProvince(provinceID))
/* 114 */       .aiInvestScore = Game.aiValues.SCORE_BASE + Game.aiValues.SCORE_INVEST_ECONOMY_GROWTH_RATE * Game.getProvince(provinceID).getGrowthRateWithBonuses() / Game.getProvince(provinceID).getEconomyWithBonuses();
/*     */     
/* 116 */     (Game.getProvince(provinceID)).aiInvestScore *= AI_InvestInEconomy.buildScore_CoreReligion(provinceID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_Distance(int iCivID) {
/* 122 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 123 */       buildScore_InvestInEconomy_Distance_ProvinceID(Game.getCiv(iCivID).getProvinceID(i));
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_Distance_ProvinceID(int provinceID) {
/* 128 */     (Game.getProvince(provinceID))
/*     */       
/* 130 */       .aiInvestScore = Game.aiValues.SCORE_BASE + Game.aiValues.SCORE_INVEST_ECONOMY_DISTANCE * Game.aiValues.SCORE_INVEST_ECONOMY_DISTANCE_W_GR * Game.getProvince(provinceID).getGrowthRateWithBonuses() / Game.getProvince(provinceID).getEconomyWithBonuses() * Game.aiValues.SCORE_INVEST_ECONOMY_DISTANCE_W_DIS * (1.0F - (Game.getProvince(provinceID)).aiDistanceToCapital);
/*     */     
/* 132 */     (Game.getProvince(provinceID)).aiInvestScore *= AI_InvestInEconomy.buildScore_CoreReligion(provinceID);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void buildScore_Invest_PayOff(int iCivID) {
/* 138 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 139 */       buildScore_Invest_PayOff_ProvinceID(Game.getCiv(iCivID).getProvinceID(i));
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void buildScore_Invest_PayOff_ProvinceID(int provinceID) {
/* 144 */     (Game.getProvince(provinceID)).aiInvestScore = 100000.0F - Game.getIncreaseTaxEfficiencyCost(provinceID) / Game.getIncomePopulationTaxation_Invest(provinceID);
/*     */     
/* 146 */     (Game.getProvince(provinceID)).aiInvestScore *= AI_InvestInEconomy.buildScore_CoreReligion(provinceID);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Invest\AI_IncreaseTaxEfficiency.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */