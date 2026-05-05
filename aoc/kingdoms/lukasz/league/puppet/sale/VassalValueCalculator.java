/*     */ package aoc.kingdoms.lukasz.league.puppet.sale;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public final class VassalValueCalculator
/*     */ {
/*     */   public static float getEconomyValue(int paramInt) {
/*  13 */     float f = 0.0F;
/*     */     try {
/*  15 */       for (byte b = 0; b < Game.getCiv(paramInt).getNumOfProvinces(); b++) {
/*  16 */         f += Game.getProvince(Game.getCiv(paramInt).getProvinceID(b)).getEconomyWithBonuses();
/*     */       }
/*  18 */     } catch (Exception exception) {
/*  19 */       CFG.exceptionStack(exception);
/*     */     } 
/*  21 */     return f;
/*     */   }
/*     */   
/*     */   public static float getPopulationValue(int paramInt) {
/*  25 */     float f = 0.0F;
/*     */     try {
/*  27 */       for (byte b = 0; b < Game.getCiv(paramInt).getNumOfProvinces(); b++) {
/*  28 */         f += Game.getProvince(Game.getCiv(paramInt).getProvinceID(b)).getPopulationTotal();
/*     */       }
/*  30 */     } catch (Exception exception) {
/*  31 */       CFG.exceptionStack(exception);
/*     */     } 
/*  33 */     return f;
/*     */   }
/*     */   
/*     */   public static float getResourceValue(int paramInt) {
/*  37 */     float f = 0.0F;
/*     */     try {
/*  39 */       for (byte b = 0; b < Game.getCiv(paramInt).getNumOfProvinces(); b++) {
/*  40 */         Province province = Game.getProvince(Game.getCiv(paramInt).getProvinceID(b));
/*  41 */         f += getProvinceResourceValue(province);
/*     */       } 
/*  43 */     } catch (Exception exception) {
/*  44 */       CFG.exceptionStack(exception);
/*     */     } 
/*  46 */     return f;
/*     */   }
/*     */   
/*     */   public static float getStrategicValue(int paramInt1, int paramInt2) {
/*  50 */     float f = 0.0F;
/*     */     try {
/*  52 */       for (byte b = 0; b < Game.getCiv(paramInt1).getNumOfProvinces(); b++) {
/*  53 */         Province province = Game.getProvince(Game.getCiv(paramInt1).getProvinceID(b));
/*  54 */         f += province.fProvinceValue * 0.075F;
/*  55 */         if (isAdjacentToBuyer(province.getProvinceID(), paramInt2)) {
/*  56 */           f += 8.0F;
/*     */         }
/*  58 */         if (province.getLevelOfPort() >= 0) {
/*  59 */           f += 4.0F;
/*     */         }
/*     */       } 
/*  62 */     } catch (Exception exception) {
/*  63 */       CFG.exceptionStack(exception);
/*     */     } 
/*  65 */     return f;
/*     */   }
/*     */   
/*     */   public static float getTotalValue(int paramInt1, int paramInt2) {
/*  69 */     float f1 = getEconomyValue(paramInt1);
/*  70 */     float f2 = getPopulationValue(paramInt1);
/*  71 */     float f3 = getResourceValue(paramInt1);
/*  72 */     float f4 = getStrategicValue(paramInt1, paramInt2);
/*  73 */     return f1 * 1.2F + f2 / 65000.0F + f3 + f4;
/*     */   }
/*     */   
/*     */   public static float getSuggestedPrice(int paramInt1, int paramInt2) {
/*  77 */     float f1 = getTotalValue(paramInt1, paramInt2) * 6.25F;
/*  78 */     float f2 = LeagueOilManager.getMonthlyOilTotal(paramInt1) * 22.0F;
/*  79 */     return Math.max(50.0F, f1 + f2);
/*     */   }
/*     */   
/*     */   public static float getSuggestedPrice(List<Integer> paramList, int paramInt) {
/*  83 */     float f = 0.0F;
/*  84 */     for (byte b = 0; b < paramList.size(); b++) {
/*  85 */       f += getSuggestedPrice(((Integer)paramList.get(b)).intValue(), paramInt);
/*     */     }
/*  87 */     return f;
/*     */   }
/*     */   
/*     */   public static boolean isAdjacentToBuyer(int paramInt1, int paramInt2) {
/*     */     try {
/*  92 */       Province province = Game.getProvince(paramInt1);
/*  93 */       for (byte b = 0; b < province.getNeighboringProvincesSize(); b++) {
/*  94 */         if (Game.getProvince(province.getNeighboringProvinces(b)).getCivID() == paramInt2) {
/*  95 */           return true;
/*     */         }
/*     */       } 
/*  98 */     } catch (Exception exception) {
/*  99 */       CFG.exceptionStack(exception);
/*     */     } 
/* 101 */     return false;
/*     */   }
/*     */   
/*     */   public static float getProvinceResourceValue(Province paramProvince) {
/* 105 */     if (paramProvince == null) {
/* 106 */       return 0.0F;
/*     */     }
/* 108 */     float f = 0.0F;
/* 109 */     if (paramProvince.getResourceID() > 0) {
/* 110 */       f += 7.0F;
/*     */     }
/* 112 */     if (paramProvince.getResourceID() == 26) {
/* 113 */       f += 18.0F;
/*     */     }
/* 115 */     return f;
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\sale\VassalValueCalculator.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */