/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Invest;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class AI_DevelopInfrastructure
/*     */ {
/*     */   public static final void developInfrastructure(int iCivID, float minGold) {
/*  11 */     int rand = Game.oR.nextInt(100);
/*     */     
/*  13 */     if (rand < Game.aiValuesBuild.DEVELOP_INFRASTRUCTURE_SCORE_RANDOM) {
/*  14 */       for (int j = Math.min(Game.aiValues.INVEST_LIMIT_PER_TURN_RANDOM_LIMIT, 1 + Game.getCiv(iCivID).getNumOfProvinces() / 2); j >= 0; j--) {
/*  15 */         int randomProvince = Game.aiManager.getRandomProvince(iCivID);
/*     */         
/*  17 */         if (!Game.getProvince(randomProvince).addDevelopInfrastructure()) {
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
/*  28 */     if (rand < Game.aiValuesBuild.DEVELOP_INFRASTRUCTURE_SCORE_GROWTH_RATE) {
/*  29 */       buildScore_InvestInEconomy_GrowthRate(iCivID);
/*     */     }
/*  31 */     else if (rand < Game.aiValuesBuild.DEVELOP_INFRASTRUCTURE_SCORE_DISTANCE) {
/*  32 */       buildScore_InvestInEconomy_Distance(iCivID);
/*     */     } else {
/*     */       
/*  35 */       buildScore_Economy(iCivID);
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
/*  65 */         for (int a = 1 + Game.oR.nextInt(Game.aiValuesBuild.DEVELOP_INFRASTRUCTURE_RANDOM); a >= 0; a--) {
/*  66 */           if (!Game.getProvince(Game.getCiv(iCivID).getProvinceID(investInProvinceID)).addDevelopInfrastructure()) {
/*  67 */             if ((Game.getCiv(iCivID)).fGold < Game.getDevelopInfrastructureCost(Game.getCiv(iCivID).getProvinceID(investInProvinceID))) {
/*  68 */               tInvested.clear();
/*     */               
/*     */               return;
/*     */             } 
/*  72 */             if ((Game.getCiv(iCivID)).fLegacy < Game.getDevelopInfrastructureCostLegacy(Game.getCiv(iCivID).getProvinceID(investInProvinceID))) {
/*  73 */               tInvested.clear();
/*     */               
/*     */               return;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/*  80 */         if (minGold >= (Game.getCiv(iCivID)).fGold) {
/*  81 */           tInvested.clear();
/*     */           
/*     */           return;
/*     */         } 
/*  85 */         tInvested.add(Integer.valueOf(Game.getCiv(iCivID).getProvinceID(investInProvinceID)));
/*     */         
/*  87 */         if (tInvested.size() == Game.getCiv(iCivID).getNumOfProvinces()) {
/*  88 */           tInvested.clear();
/*     */           
/*     */           return;
/*     */         } 
/*     */       } else {
/*  93 */         tInvested.clear();
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_GrowthRate(int iCivID) {
/* 102 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 103 */       buildScore_InvestInEconomy_GrowthRate_ProvinceID(Game.getCiv(iCivID).getProvinceID(i));
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_GrowthRate_ProvinceID(int provinceID) {
/* 108 */     if (Game.getProvince(provinceID).getInfrastructure() >= (Game.getProvince(provinceID)).iInfrastructureMax) {
/* 109 */       (Game.getProvince(provinceID)).aiInvestScore = 0.0F;
/*     */     } else {
/*     */       
/* 112 */       (Game.getProvince(provinceID))
/* 113 */         .aiInvestScore = Game.aiValues.SCORE_BASE + Game.aiValues.SCORE_INVEST_ECONOMY_GROWTH_RATE * Game.getProvince(provinceID).getGrowthRateWithBonuses() / Game.getProvince(provinceID).getEconomyWithBonuses();
/*     */       
/* 115 */       (Game.getProvince(provinceID)).aiInvestScore *= AI_InvestInEconomy.buildScore_CoreReligion(provinceID);
/*     */     } 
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
/* 128 */     if (Game.getProvince(provinceID).getInfrastructure() >= (Game.getProvince(provinceID)).iInfrastructureMax) {
/* 129 */       (Game.getProvince(provinceID)).aiInvestScore = 0.0F;
/*     */     } else {
/*     */       
/* 132 */       (Game.getProvince(provinceID))
/*     */         
/* 134 */         .aiInvestScore = Game.aiValues.SCORE_BASE + Game.aiValues.SCORE_INVEST_ECONOMY_DISTANCE * Game.aiValues.SCORE_INVEST_ECONOMY_DISTANCE_W_GR * Game.getProvince(provinceID).getGrowthRateWithBonuses() / Game.getProvince(provinceID).getEconomyWithBonuses() * Game.aiValues.SCORE_INVEST_ECONOMY_DISTANCE_W_DIS * (1.0F - (Game.getProvince(provinceID)).aiDistanceToCapital);
/*     */       
/* 136 */       (Game.getProvince(provinceID)).aiInvestScore *= AI_InvestInEconomy.buildScore_CoreReligion(provinceID);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void buildScore_Economy(int iCivID) {
/* 143 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 144 */       buildScore_Economy_ProvinceID(Game.getCiv(iCivID).getProvinceID(i));
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void buildScore_Economy_ProvinceID(int provinceID) {
/* 149 */     if (Game.getProvince(provinceID).getInfrastructure() >= (Game.getProvince(provinceID)).iInfrastructureMax) {
/* 150 */       (Game.getProvince(provinceID)).aiInvestScore = 0.0F;
/*     */     } else {
/*     */       
/* 153 */       (Game.getProvince(provinceID))
/*     */         
/* 155 */         .aiInvestScore = Game.aiValues.SCORE_BASE + Game.aiValues.SCORE_DEVELOP_INFRASTRUCTURE_ECONOMY * Game.getProvince(provinceID).getEconomyWithBonuses() * (0.25F + 0.75F * (1.0F - Game.getProvince(provinceID).getInfrastructure() / (Game.getProvince(provinceID)).iInfrastructureMax));
/*     */       
/* 157 */       (Game.getProvince(provinceID)).aiInvestScore *= AI_InvestInEconomy.buildScore_CoreReligion(provinceID);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Invest\AI_DevelopInfrastructure.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */