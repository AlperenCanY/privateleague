/*     */ package aoc.kingdoms.lukasz.league.puppet.sale;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public final class VassalSaleAI
/*     */ {
/*     */   public static float calculateAcceptanceScore(int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
/*     */     try {
/*  14 */       float f1 = VassalValueCalculator.getTotalValue(paramInt3, paramInt2);
/*  15 */       float f2 = f1;
/*  16 */       f2 += getStrategicProximityBonus(paramInt2, paramInt3);
/*  17 */       f2 += getRelationBonus(paramInt1, paramInt2);
/*  18 */       f2 += getAdjacencyBonus(paramInt2, paramInt3);
/*  19 */       f2 += getResourceBonus(paramInt3);
/*  20 */       f2 -= getPricePenalty(paramInt3, paramInt2, paramFloat);
/*  21 */       f2 -= getDistancePenalty(paramInt2, paramInt3);
/*  22 */       f2 -= getRevoltRiskPenalty(paramInt3);
/*  23 */       f2 -= getLowFundsPenalty(paramInt2, paramFloat);
/*  24 */       if (DiplomacyManager.isAtWar(paramInt1, paramInt2) || sellerAtWar(paramInt1)) {
/*  25 */         f2 -= 18.0F;
/*     */       }
/*  27 */       return f2;
/*  28 */     } catch (Exception exception) {
/*  29 */       CFG.exceptionStack(exception);
/*  30 */       return -100.0F;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int getAcceptancePercent(float paramFloat) {
/*  35 */     if (paramFloat >= 90.0F) {
/*  36 */       return 92;
/*     */     }
/*  38 */     if (paramFloat >= 70.0F) {
/*  39 */       return 76;
/*     */     }
/*  41 */     if (paramFloat >= 55.0F) {
/*  42 */       return 58;
/*     */     }
/*  44 */     if (paramFloat >= 40.0F) {
/*  45 */       return 42;
/*     */     }
/*  47 */     if (paramFloat >= 20.0F) {
/*  48 */       return 24;
/*     */     }
/*  50 */     return 8;
/*     */   }
/*     */   
/*     */   public static boolean shouldAccept(int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
/*  54 */     if ((Game.getCiv(paramInt2)).fGold < paramFloat) {
/*  55 */       return false;
/*     */     }
/*  57 */     return (calculateAcceptanceScore(paramInt1, paramInt2, paramInt3, paramFloat) >= 40.0F);
/*     */   }
/*     */   
/*     */   public static float calculateAcceptanceScore(int paramInt1, int paramInt2, List<Integer> paramList, float paramFloat) {
/*  61 */     float f = 0.0F;
/*  62 */     for (byte b = 0; b < paramList.size(); b++) {
/*  63 */       f += calculateAcceptanceScore(paramInt1, paramInt2, ((Integer)paramList.get(b)).intValue(), 0.0F);
/*     */     }
/*  65 */     f -= getPackagePricePenalty(paramList, paramInt2, paramFloat);
/*  66 */     f -= getLowFundsPenalty(paramInt2, paramFloat);
/*  67 */     return f;
/*     */   }
/*     */   
/*     */   public static boolean shouldAccept(int paramInt1, int paramInt2, int[] paramArrayOfint, float paramFloat) {
/*  71 */     if ((Game.getCiv(paramInt2)).fGold < paramFloat) {
/*  72 */       return false;
/*     */     }
/*  74 */     return (calculateAcceptanceScore(paramInt1, paramInt2, toList(paramArrayOfint), paramFloat) >= 40.0F);
/*     */   }
/*     */   
/*     */   private static float getStrategicProximityBonus(int paramInt1, int paramInt2) {
/*  78 */     return Math.min(24.0F, VassalValueCalculator.getStrategicValue(paramInt2, paramInt1) * 0.45F);
/*     */   }
/*     */   
/*     */   private static float getRelationBonus(int paramInt1, int paramInt2) {
/*  82 */     return Math.max(-10.0F, Math.min(22.0F, (Game.getCiv(paramInt2)).diplomacy.getRelation(paramInt1) / 5.0F));
/*     */   }
/*     */   
/*     */   private static float getAdjacencyBonus(int paramInt1, int paramInt2) {
/*  86 */     float f = 0.0F;
/*  87 */     for (byte b = 0; b < Game.getCiv(paramInt2).getNumOfProvinces(); b++) {
/*  88 */       if (VassalValueCalculator.isAdjacentToBuyer(Game.getCiv(paramInt2).getProvinceID(b), paramInt1)) {
/*  89 */         f += 8.0F;
/*     */       }
/*     */     } 
/*  92 */     return Math.min(24.0F, f);
/*     */   }
/*     */   
/*     */   private static float getResourceBonus(int paramInt) {
/*  96 */     return VassalValueCalculator.getResourceValue(paramInt) + LeagueOilManager.getMonthlyOilTotal(paramInt) * 4.0F;
/*     */   }
/*     */   
/*     */   private static float getPricePenalty(int paramInt1, int paramInt2, float paramFloat) {
/* 100 */     float f1 = VassalValueCalculator.getSuggestedPrice(paramInt1, paramInt2);
/* 101 */     if (f1 <= 0.0F) {
/* 102 */       return 0.0F;
/*     */     }
/* 104 */     float f2 = paramFloat / f1;
/* 105 */     if (f2 <= 0.7F) {
/* 106 */       return -12.0F;
/*     */     }
/* 108 */     if (f2 <= 1.0F) {
/* 109 */       return (f2 - 0.7F) * 20.0F;
/*     */     }
/* 111 */     return 6.0F + (f2 - 1.0F) * 55.0F;
/*     */   }
/*     */   
/*     */   private static float getPackagePricePenalty(List<Integer> paramList, int paramInt, float paramFloat) {
/* 115 */     float f1 = VassalValueCalculator.getSuggestedPrice(paramList, paramInt);
/* 116 */     if (f1 <= 0.0F) {
/* 117 */       return 0.0F;
/*     */     }
/* 119 */     float f2 = paramFloat / f1;
/* 120 */     if (f2 <= 0.7F) {
/* 121 */       return -12.0F;
/*     */     }
/* 123 */     if (f2 <= 1.0F) {
/* 124 */       return (f2 - 0.7F) * 20.0F;
/*     */     }
/* 126 */     return 6.0F + (f2 - 1.0F) * 55.0F;
/*     */   }
/*     */   
/*     */   private static float getDistancePenalty(int paramInt1, int paramInt2) {
/*     */     try {
/* 131 */       if (Game.getCiv(paramInt1).getCapitalProvinceID() < 0 || Game.getCiv(paramInt2).getCapitalProvinceID() < 0) {
/* 132 */         return 0.0F;
/*     */       }
/* 134 */       return Game.getDistance_PercOfMax(Game.getCiv(paramInt1).getCapitalProvinceID(), Game.getCiv(paramInt2).getCapitalProvinceID()) * 28.0F;
/* 135 */     } catch (Exception exception) {
/* 136 */       CFG.exceptionStack(exception);
/* 137 */       return 0.0F;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static float getRevoltRiskPenalty(int paramInt) {
/* 142 */     float f = 0.0F;
/* 143 */     byte b1 = 0;
/* 144 */     for (byte b2 = 0; b2 < Game.getCiv(paramInt).getNumOfProvinces(); b2++) {
/* 145 */       f += Game.getProvince(Game.getCiv(paramInt).getProvinceID(b2)).getRevulutionaryRisk();
/* 146 */       b1++;
/*     */     } 
/* 148 */     if (b1 <= 0) {
/* 149 */       return 0.0F;
/*     */     }
/* 151 */     return f / b1 / 4.0F;
/*     */   }
/*     */   
/*     */   private static float getLowFundsPenalty(int paramInt, float paramFloat) {
/* 155 */     float f1 = (Game.getCiv(paramInt)).fGold;
/* 156 */     if (f1 < paramFloat) {
/* 157 */       return 1000.0F;
/*     */     }
/* 159 */     float f2 = f1 - paramFloat;
/* 160 */     if (f2 < paramFloat * 0.2F) {
/* 161 */       return 18.0F;
/*     */     }
/* 163 */     if (f2 < paramFloat * 0.5F) {
/* 164 */       return 8.0F;
/*     */     }
/* 166 */     return 0.0F;
/*     */   }
/*     */   
/*     */   private static boolean sellerAtWar(int paramInt) {
/*     */     try {
/* 171 */       return ((Game.getCiv(paramInt)).diplomacy.iAtWarSize > 0);
/* 172 */     } catch (Exception exception) {
/* 173 */       CFG.exceptionStack(exception);
/* 174 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static List<Integer> toList(int[] paramArrayOfint) {
/* 179 */     ArrayList<Integer> arrayList = new ArrayList();
/* 180 */     for (byte b = 0; b < paramArrayOfint.length; b++) {
/* 181 */       arrayList.add(Integer.valueOf(paramArrayOfint[b]));
/*     */     }
/* 183 */     return arrayList;
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\sale\VassalSaleAI.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */