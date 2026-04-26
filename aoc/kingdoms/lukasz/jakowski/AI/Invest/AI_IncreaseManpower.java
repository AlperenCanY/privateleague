/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Invest;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class AI_IncreaseManpower
/*     */ {
/*     */   public static final void increaseManpower(int iCivID, float minGold) {
/*  11 */     int rand = Game.oR.nextInt(100);
/*     */     
/*  13 */     if (rand < Game.aiValuesBuild.INCREASE_MANPOWER_SCORE_RANDOM) {
/*  14 */       for (int j = Math.min(Game.aiValues.INVEST_LIMIT_PER_TURN_RANDOM_LIMIT, 1 + Game.getCiv(iCivID).getNumOfProvinces() / 2); j >= 0; j--) {
/*  15 */         int randomProvince = Game.aiManager.getRandomProvince(iCivID);
/*     */         
/*  17 */         if (!Game.getProvince(randomProvince).addIncreaseManpowerInProvince()) {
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
/*     */     
/*  29 */     buildScore_InvestInEconomy_GrowthRate(iCivID);
/*     */ 
/*     */     
/*  32 */     List<Integer> tInvested = new ArrayList<>();
/*     */     
/*  34 */     for (int i = Game.aiValues.INVEST_LIMIT_PER_TURN; i > 0; i--) {
/*  35 */       int investInProvinceID = -1;
/*  36 */       int checkInvestID = 0;
/*     */       
/*  38 */       for (; checkInvestID < Game.getCiv(iCivID).getNumOfProvinces(); checkInvestID++) {
/*  39 */         if (!tInvested.contains(Integer.valueOf(Game.getCiv(iCivID).getProvinceID(checkInvestID))) && 
/*  40 */           (Game.getProvince(Game.getCiv(iCivID).getProvinceID(checkInvestID))).aiInvestScore > 0.0F) {
/*  41 */           investInProvinceID = checkInvestID;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */       
/*  47 */       if (investInProvinceID >= 0) {
/*  48 */         for (; checkInvestID < Game.getCiv(iCivID).getNumOfProvinces(); checkInvestID++) {
/*  49 */           if ((Game.getProvince(Game.getCiv(iCivID).getProvinceID(checkInvestID))).aiInvestScore > 0.0F && 
/*  50 */             (Game.getProvince(Game.getCiv(iCivID).getProvinceID(investInProvinceID))).aiInvestScore < (Game.getProvince(Game.getCiv(iCivID).getProvinceID(checkInvestID))).aiInvestScore)
/*     */           {
/*     */             
/*  53 */             if (!tInvested.contains(Integer.valueOf(Game.getCiv(iCivID).getProvinceID(checkInvestID)))) {
/*  54 */               investInProvinceID = checkInvestID;
/*     */             }
/*     */           }
/*     */         } 
/*     */         
/*  59 */         for (int a = 1 + Game.oR.nextInt(Game.aiValuesBuild.INCREASE_MANPOWER_RANDOM); a >= 0; a--) {
/*  60 */           if (!Game.getProvince(Game.getCiv(iCivID).getProvinceID(investInProvinceID)).addIncreaseManpowerInProvince()) {
/*  61 */             if ((Game.getCiv(iCivID)).fGold < Game.getIncreaseManpowerCost(Game.getCiv(iCivID).getProvinceID(investInProvinceID))) {
/*  62 */               tInvested.clear();
/*     */               
/*     */               return;
/*     */             } 
/*  66 */             if ((Game.getCiv(iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(Game.getCiv(iCivID).getProvinceID(investInProvinceID))) {
/*  67 */               tInvested.clear();
/*     */               
/*     */               return;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/*  74 */         if (minGold >= (Game.getCiv(iCivID)).fGold) {
/*  75 */           tInvested.clear();
/*     */           
/*     */           return;
/*     */         } 
/*  79 */         tInvested.add(Integer.valueOf(Game.getCiv(iCivID).getProvinceID(investInProvinceID)));
/*     */         
/*  81 */         if (tInvested.size() == Game.getCiv(iCivID).getNumOfProvinces()) {
/*  82 */           tInvested.clear();
/*     */           
/*     */           return;
/*     */         } 
/*     */       } else {
/*  87 */         tInvested.clear();
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_GrowthRate(int iCivID) {
/*  96 */     for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/*  97 */       buildScore_InvestInEconomy_GrowthRate_ProvinceID(Game.getCiv(iCivID).getProvinceID(i));
/*     */     }
/*     */   }
/*     */   
/*     */   public static final void buildScore_InvestInEconomy_GrowthRate_ProvinceID(int provinceID) {
/* 102 */     (Game.getProvince(provinceID)).aiInvestScore = Game.aiValues.SCORE_BASE + Game.getProvince(provinceID).getGrowthRateWithBonuses() - Game.getProvince(provinceID).getManpower();
/*     */     
/* 104 */     (Game.getProvince(provinceID)).aiInvestScore *= AI_InvestInEconomy.buildScore_CoreReligion(provinceID);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Invest\AI_IncreaseManpower.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */