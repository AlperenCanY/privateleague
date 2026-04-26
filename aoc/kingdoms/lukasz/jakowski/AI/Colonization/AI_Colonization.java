/*     */ package aoc.kingdoms.lukasz.jakowski.AI.Colonization;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.M_Players;
/*     */ import aoc.kingdoms.lukasz.map.ColonizationManager;
/*     */ import aoc.kingdoms.lukasz.map.map.Continents;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class AI_Colonization {
/*  15 */   public static List<Integer> provinces = new ArrayList<>();
/*  16 */   public static List<Integer> provincesAll = new ArrayList<>();
/*     */   
/*     */   public static void initData() {
/*  19 */     provinces.clear();
/*  20 */     provincesAll.clear();
/*     */     
/*  22 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  23 */       if (Game.getProvince(i).getCivID() == 0 && Game.getProvince(i).getWasteland() < 0 && !Game.getProvince(i).getSeaProvince()) {
/*  24 */         if ((Game.getProvince(i)).accessToMainSea) {
/*  25 */           provinces.add(Integer.valueOf(i));
/*     */         }
/*     */         
/*  28 */         provincesAll.add(Integer.valueOf(i));
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void removeProvinceID(int id) {
/*  34 */     for (int i = provinces.size() - 1; i >= 0; i--) {
/*  35 */       if (((Integer)provinces.get(i)).intValue() == id) {
/*  36 */         provinces.remove(i);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void removeProvinceID_All(int id) {
/*  43 */     for (int i = provincesAll.size() - 1; i >= 0; i--) {
/*  44 */       if (((Integer)provincesAll.get(i)).intValue() == id) {
/*  45 */         provincesAll.remove(i);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void updateColonize() {
/*     */     try {
/*  53 */       if (!provincesAll.isEmpty()) {
/*  54 */         int i = 1 + Game_Calendar.TURN_ID % GameValues.gameUpdateAI.GAME_UPDATE_AI_COLONIZE;
/*     */         
/*  56 */         for (; i < Game.getCivsSize(); i += GameValues.gameUpdateAI.GAME_UPDATE_AI_COLONIZE) {
/*  57 */           if (Game.getCiv(i).getNumOfProvinces() > 0 && !M_Players.isPlayer(i) && (Game.getCiv(i)).canColonize && 
/*  58 */             (Game.getCiv(i)).iCivRankPosition < Game.aiValues.COLONIZE_TOP_CIVS && 
/*  59 */             !(Game.getCiv(i)).diplomacy.isAtWar() && (Game.getCiv(i)).fGold > Game.aiValues.COLONIZE_MIN_GOLD && (Game.getCiv(i)).fManpower > (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * Game.aiValues.COLONIZE_MIN_MANPOWER_X_REGIMENTS)) {
/*  60 */             colonize(i);
/*     */           }
/*     */         }
/*     */       
/*     */       }
/*     */     
/*  66 */     } catch (Exception ex) {
/*  67 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void colonize(int civID) {
/*  72 */     List<Integer> neighProvinces = new ArrayList<>();
/*     */     int i;
/*  74 */     for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/*  75 */       for (int j = 0; j < Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvincesSize(); j++) {
/*  76 */         if (Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j)).getCivID() == 0 && Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j)).getWasteland() < 0) {
/*  77 */           float modifier = ((Continents.Continent)Game.continents.lContinents.get(Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j)).getContinent())).prioritizeColonization ? Game.aiValues.COLONIZE_SCORE_PRIORITIZE_CONTINENT_MODIFIER : 1.0F;
/*     */           
/*  79 */           if (!neighProvinces.contains(Integer.valueOf(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j)))) {
/*  80 */             neighProvinces.add(Integer.valueOf(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j)));
/*     */             
/*  82 */             (Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j))).aiInvestScore = (Game.aiValues.COLONIZE_SCORE_PER_NEIGH_PROVINCE + Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j)).getGrowthRateWithBonuses()) * modifier;
/*     */           } else {
/*     */             
/*  85 */             (Game.getProvince(Game.getProvince(Game.getCiv(civID).getProvinceID(i)).getNeighboringProvinces(j))).aiInvestScore += Game.aiValues.COLONIZE_SCORE_PER_NEIGH_PROVINCE * modifier;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  91 */     if (neighProvinces.isEmpty()) {
/*  92 */       for (i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/*  93 */         int provinceID = Game.getCiv(civID).getProvinceID(i);
/*     */         
/*  95 */         for (int j = 0; j < Game.getProvince(provinceID).getNeighboringProvincesSize(); j++) {
/*  96 */           int neighborProvinceID = Game.getProvince(provinceID).getNeighboringProvinces(j);
/*  97 */           float modifier = ((Continents.Continent)Game.continents.lContinents.get(Game.getProvince(neighborProvinceID).getContinent())).prioritizeColonization ? Game.aiValues.COLONIZE_SCORE_PRIORITIZE_CONTINENT_MODIFIER : 1.0F;
/*     */           
/*  99 */           if (Game.getProvince(neighborProvinceID).getCivID() == 0 && Game.getProvince(neighborProvinceID).getWasteland() < 0) {
/* 100 */             if (!neighProvinces.contains(Integer.valueOf(neighborProvinceID))) {
/* 101 */               neighProvinces.add(Integer.valueOf(neighborProvinceID));
/*     */               
/* 103 */               (Game.getProvince(neighborProvinceID)).aiInvestScore = (Game.aiValues.COLONIZE_SCORE_PER_NEIGH_PROVINCE + Game.getProvince(neighborProvinceID).getGrowthRateWithBonuses()) * modifier;
/*     */             } else {
/*     */               
/* 106 */               (Game.getProvince(neighborProvinceID)).aiInvestScore += Game.aiValues.COLONIZE_SCORE_PER_NEIGH_PROVINCE * modifier;
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 113 */     if (!neighProvinces.isEmpty()) {
/* 114 */       for (int a = 0; a < Game.aiValues.COLONIZE_PROVINCES_LIMIT && neighProvinces.size() > 0; a++) {
/* 115 */         int bestID = 0;
/*     */         
/* 117 */         for (int j = neighProvinces.size() - 1; j > 0; j--) {
/* 118 */           if ((Game.getProvince(((Integer)neighProvinces.get(bestID)).intValue())).aiInvestScore < (Game.getProvince(((Integer)neighProvinces.get(j)).intValue())).aiInvestScore) {
/* 119 */             bestID = j;
/*     */           }
/*     */         } 
/*     */         
/* 123 */         if (!aiColonize(civID, ((Integer)neighProvinces.get(bestID)).intValue())) {
/* 124 */           neighProvinces.clear();
/*     */           
/*     */           return;
/*     */         } 
/* 128 */         neighProvinces.remove(bestID);
/*     */       } 
/*     */       
/* 131 */       neighProvinces.clear();
/*     */       
/*     */       return;
/*     */     } 
/* 135 */     if ((Game.getCiv(civID)).haveAccessSea && !provinces.isEmpty()) {
/* 136 */       for (i = provinces.size() - 1; i > 0; i--) {
/* 137 */         (Game.getProvince(((Integer)provinces.get(i)).intValue())).aiInvestScore *= Math.max(0.05F, 1.0F - Game.getDistanceFromProvinceToProvince(Game.getCiv(civID).getCapitalProvinceID(), ((Integer)provinces.get(i)).intValue()));
/*     */       }
/*     */       
/* 140 */       for (int a = 0; a < Game.aiValues.COLONIZE_PROVINCES_LIMIT_SEA && provinces.size() > 0; a++) {
/* 141 */         int bestID = 0;
/*     */         
/* 143 */         for (int j = provinces.size() - 1; j > 0; j--) {
/* 144 */           if ((Game.getProvince(((Integer)provinces.get(bestID)).intValue())).aiInvestScore < (Game.getProvince(((Integer)provinces.get(j)).intValue())).aiInvestScore) {
/* 145 */             bestID = j;
/*     */           }
/*     */         } 
/*     */         
/* 149 */         if (!aiColonize(civID, ((Integer)provinces.get(bestID)).intValue())) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean aiColonize(int civID, int provinceID) {
/* 157 */     if ((Game.getCiv(civID)).fManpower < ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) {
/* 158 */       return false;
/*     */     }
/*     */     
/* 161 */     if (Game.getProvince(provinceID).getCivID() == 0 && Game.getProvince(provinceID).getWasteland() < 0 && !Game.getProvince(provinceID).getSeaProvince()) {
/* 162 */       int pop = (int)Math.max(((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE, Math.min((Game.getCiv(civID)).fManpower, (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * (1 + Game.oR.nextInt(Game.aiValues.COLONIZE_X_REGIMENTS_RANDOM)))));
/*     */       
/* 164 */       if (ColonizationManager.establishSettlement(civID, provinceID, pop)) {
/* 165 */         (Game.getCiv(civID)).fGold -= (pop / 100);
/* 166 */         Game.getCiv(civID).setManpower((Game.getCiv(civID)).fManpower - pop);
/*     */         
/* 168 */         removeProvinceID(provinceID);
/* 169 */         removeProvinceID_All(provinceID);
/*     */         
/* 171 */         if ((Game.getCiv(civID)).fManpower < ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE) {
/* 172 */           return false;
/*     */         }
/* 174 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 178 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Colonization\AI_Colonization.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */