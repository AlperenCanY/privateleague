/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Invest;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.AI.AI_Loan;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AI_InvestInEconomy
/*     */ {
/*     */   public static final float SCORE_CANT_INVEST = 0.0F;
/*     */   
/*     */   public static final void investInEconomy(int iCivID, float minGold) {
/*  18 */     if ((Game.getCiv(iCivID)).fLegacy < GameValues.economy.INVEST_COST_LEGACY * 4.0F) {
/*     */       return;
/*     */     }
/*     */     
/*  22 */     int rand = Game.oR.nextInt(100);
/*     */     
/*  24 */     if (rand < Game.aiValuesBuild.INVEST_IN_ECONOMY_SCORE_RANDOM || Game.getCiv(iCivID).getNumOfProvinces() < Game.aiValues.INVEST_RANDOM_IF_PROVINCES_BELOW) {
/*  25 */       for (int j = Math.min(Game.aiValues.INVEST_LIMIT_PER_TURN_RANDOM_LIMIT, 1 + Game.getCiv(iCivID).getNumOfProvinces() / 2); j >= 0; j--) {
/*  26 */         int randomProvince = Game.aiManager.getRandomProvince(iCivID);
/*     */         
/*  28 */         if (!Game.getProvince(randomProvince).addInvestInProvince()) {
/*     */           return;
/*     */         }
/*     */         
/*  32 */         if (minGold >= (Game.getCiv(iCivID)).fGold) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */       
/*     */       return;
/*     */     } 
/*  39 */     if (rand < Game.aiValuesBuild.INVEST_IN_ECONOMY_SCORE_GROWTH_RATE) {
/*  40 */       buildScore_InvestInEconomy_GrowthRate(iCivID);
/*     */     }
/*  42 */     else if (rand < Game.aiValuesBuild.INVEST_IN_ECONOMY_SCORE_DISTANCE) {
/*  43 */       buildScore_InvestInEconomy_Distance(iCivID);
/*     */     }
/*  45 */     else if (rand < Game.aiValuesBuild.INVEST_IN_ECONOMY_SCORE_PAYOFF) {
/*  46 */       buildScore_InvestInEconomy_PayOff(iCivID);
/*     */     } else {
/*     */       
/*  49 */       buildScore_InvestInEconomy(iCivID);
/*     */     } 
/*     */     
/*  52 */     AI_Loan.takeLoan_Chance(iCivID, Game.aiValues.TAKE_LOAN_CHANCE_INVEST_IN_ECONOMY);
/*     */     
/*  54 */     List<Integer> tInvested = new ArrayList<>();
/*     */     
/*  56 */     for (int i = Game.aiValues.INVEST_LIMIT_PER_TURN; i > 0; i--) {
/*  57 */       int investInProvinceID = -1;
/*  58 */       int checkInvestID = 0;
/*     */       
/*  60 */       for (; checkInvestID < Game.getCiv(iCivID).getNumOfProvinces(); checkInvestID++) {
/*  61 */         if (!tInvested.contains(Integer.valueOf(Game.getCiv(iCivID).getProvinceID(checkInvestID))) && 
/*  62 */           (Game.getProvince(Game.getCiv(iCivID).getProvinceID(checkInvestID))).aiInvestScore > 0.0F) {
/*  63 */           investInProvinceID = checkInvestID;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */       
/*  69 */       if (investInProvinceID >= 0) {
/*  70 */         for (; checkInvestID < Game.getCiv(iCivID).getNumOfProvinces(); checkInvestID++) {
/*  71 */           if ((Game.getProvince(Game.getCiv(iCivID).getProvinceID(checkInvestID))).aiInvestScore > 0.0F && 
/*  72 */             (Game.getProvince(Game.getCiv(iCivID).getProvinceID(investInProvinceID))).aiInvestScore < (Game.getProvince(Game.getCiv(iCivID).getProvinceID(checkInvestID))).aiInvestScore)
/*     */           {
/*     */             
/*  75 */             if (!tInvested.contains(Integer.valueOf(Game.getCiv(iCivID).getProvinceID(checkInvestID)))) {
/*  76 */               investInProvinceID = checkInvestID;
/*     */             }
/*     */           }
/*     */         } 
/*     */         
/*  81 */         for (int a = 1 + Game.oR.nextInt(Game.aiValuesBuild.INVEST_IN_ECONOMY_RANDOM); a >= 0; a--) {
/*  82 */           if (!Game.getProvince(Game.getCiv(iCivID).getProvinceID(investInProvinceID)).addInvestInProvince())
/*     */           {
/*     */             
/*  85 */             if ((Game.getCiv(iCivID)).fGold < Game.getInvestCost(Game.getCiv(iCivID).getProvinceID(investInProvinceID)) || (Game.getCiv(iCivID)).fLegacy < Game.getInvestCost_Legacy(Game.getCiv(iCivID).getProvinceID(investInProvinceID))) {
/*  86 */               tInvested.clear();
/*     */               
/*     */               return;
/*     */             } 
/*     */           }
/*     */         } 
/*     */         
/*  93 */         if (minGold >= (Game.getCiv(iCivID)).fGold) {
/*  94 */           tInvested.clear();
/*     */           
/*     */           return;
/*     */         } 
/*  98 */         tInvested.add(Integer.valueOf(Game.getCiv(iCivID).getProvinceID(investInProvinceID)));
/*     */         
/* 100 */         if (tInvested.size() == Game.getCiv(iCivID).getNumOfProvinces()) {
/* 101 */           tInvested.clear();
/*     */           
/*     */           return;
/*     */         } 
/*     */       } else {
/* 106 */         tInvested.clear();
/* 107 */         if (Game.oR.nextInt(100) < Game.aiValuesBuild.INVEST_IN_ECONOMY_MAX_VALUE_INCREASE_GROWTH_RATE_CHANCE) {
/* 108 */           AI_GrowthRate.increaseGrowthRate(iCivID, minGold);
/*     */         } else {
/*     */           
/* 111 */           AI_IncreaseManpower.increaseManpower(iCivID, minGold);
/*     */         } 
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static float buildScore_CoreReligion(int provinceID) {
/* 122 */     return 1.0F + ((Game.getProvince(provinceID)).haveACore ? Game.aiValues.SCORE_INVEST_NON_CORE : 0.0F) + ((Game.getProvince(provinceID).getReligion() == Game.getCiv(Game.getProvince(provinceID).getReligion()).getReligionID()) ? 0.0F : Game.aiValues.SCORE_INVEST_DIFFERENT_RELIGION);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void buildScore_InvestInEconomy(int iCivID) {
/* 128 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 129 */       buildScore_InvestInEconomy_ProvinceID(Game.getCiv(iCivID).getProvinceID(i));
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_ProvinceID(int provinceID) {
/* 134 */     if (Game.canInvestInEconomy(provinceID)) {
/* 135 */       (Game.getProvince(provinceID)).aiInvestScore = 0.0F;
/*     */     } else {
/*     */       
/* 138 */       (Game.getProvince(provinceID))
/*     */ 
/*     */ 
/*     */         
/* 142 */         .aiInvestScore = Game.aiValues.SCORE_BASE + Game.getProvince(provinceID).getGrowthRate() / 10.0F + (((Game.getProvince(provinceID).getResourceID() >= 0 && Game.getCiv(Game.getProvince(provinceID).getCivID()).getTechResearched(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(provinceID).getResourceID())).RequiredTechID)) ? (Game.aiValues.SCORE_INVEST_ECONOMY_RESOURCE_MIN + Game.aiValues.SCORE_INVEST_ECONOMY_RESOURCE_PRICE * ResourcesManager.getPrice(Game.getProvince(provinceID).getResourceID())) : 0.0F) + (Game.aiValues.SCORE_INVEST_ECONOMY_PER_INFRASTRUCTURE * Game.getProvince(provinceID).getInfrastructure())) / Game.getProvince(provinceID).getEconomyWithBonuses();
/*     */       
/* 144 */       (Game.getProvince(provinceID)).aiInvestScore *= buildScore_CoreReligion(provinceID);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_Distance(int iCivID) {
/* 151 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 152 */       buildScore_InvestInEconomy_Distance_ProvinceID(Game.getCiv(iCivID).getProvinceID(i));
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_Distance_ProvinceID(int provinceID) {
/* 157 */     if (Game.canInvestInEconomy(provinceID)) {
/* 158 */       (Game.getProvince(provinceID)).aiInvestScore = 0.0F;
/*     */     } else {
/*     */       
/* 161 */       (Game.getProvince(provinceID))
/*     */         
/* 163 */         .aiInvestScore = Game.aiValues.SCORE_BASE + Game.aiValues.SCORE_INVEST_ECONOMY_DISTANCE * Game.aiValues.SCORE_INVEST_ECONOMY_DISTANCE_W_GR * Game.getProvince(provinceID).getGrowthRateWithBonuses() / Game.getProvince(provinceID).getEconomyWithBonuses() * Game.aiValues.SCORE_INVEST_ECONOMY_DISTANCE_W_DIS * (1.0F - (Game.getProvince(provinceID)).aiDistanceToCapital);
/*     */       
/* 165 */       (Game.getProvince(provinceID)).aiInvestScore *= buildScore_CoreReligion(provinceID);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_GrowthRate(int iCivID) {
/* 172 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 173 */       buildScore_InvestInEconomy_GrowthRate_ProvinceID(Game.getCiv(iCivID).getProvinceID(i));
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_GrowthRate_ProvinceID(int provinceID) {
/* 178 */     if (Game.canInvestInEconomy(provinceID)) {
/* 179 */       (Game.getProvince(provinceID)).aiInvestScore = 0.0F;
/*     */     } else {
/*     */       
/* 182 */       (Game.getProvince(provinceID))
/* 183 */         .aiInvestScore = Game.aiValues.SCORE_BASE + Game.aiValues.SCORE_INVEST_ECONOMY_GROWTH_RATE * Game.getProvince(provinceID).getGrowthRateWithBonuses() / Game.getProvince(provinceID).getEconomyWithBonuses();
/*     */       
/* 185 */       (Game.getProvince(provinceID)).aiInvestScore *= buildScore_CoreReligion(provinceID);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_PayOff(int iCivID) {
/* 192 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 193 */       buildScore_InvestInEconomy_PayOff_ProvinceID(Game.getCiv(iCivID).getProvinceID(i));
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_PayOff_ProvinceID(int provinceID) {
/* 198 */     if (Game.canInvestInEconomy(provinceID)) {
/* 199 */       (Game.getProvince(provinceID)).aiInvestScore = 0.0F;
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 204 */       float tIncomeProduction = (ResourcesManager.getMonthlyIncome(provinceID, Game.getProvince(provinceID).getResourceID(), ResourcesManager.getProductionEfficiency(provinceID) + ResourcesManager.getProductionEfficiency_FromEconomy(Game.getInvestEconomyGrowth(provinceID))) - ResourcesManager.getMonthlyIncome(provinceID, Game.getProvince(provinceID).getResourceID(), ResourcesManager.getProductionEfficiency(provinceID))) / 100.0F;
/*     */       
/* 206 */       (Game.getProvince(provinceID)).aiInvestScore = 100000.0F - Game.getInvestCost(provinceID) / (Game.getIncomeFromEconomy_Invest(provinceID) + tIncomeProduction);
/*     */       
/* 208 */       (Game.getProvince(provinceID)).aiInvestScore *= buildScore_CoreReligion(provinceID);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Invest\AI_InvestInEconomy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */