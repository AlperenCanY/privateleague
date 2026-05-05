/*     */ package aoc.kingdoms.lukasz.league.canals;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.league.oil.LeagueOilManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class StrategicCanalBonusService
/*     */ {
/*     */   public static void applyBonuses(Civilization paramCivilization, StrategicCanal paramStrategicCanal) {
/*     */     try {
/*  15 */       if (paramCivilization == null || paramStrategicCanal == null || !paramStrategicCanal.isControlled()) {
/*     */         return;
/*     */       }
/*  18 */       float f = getAdjustedMonthlyGold(paramStrategicCanal);
/*  19 */       if (f != 0.0F) {
/*  20 */         paramCivilization.addGold(f);
/*  21 */         paramStrategicCanal.activeModifiers.put("monthly_gold", Float.valueOf(f));
/*     */       } 
/*  23 */       if (paramStrategicCanal.monthlyPrestigeBonus != 0.0F) {
/*  24 */         paramCivilization.addLegacy(getAdjustedPrestige(paramStrategicCanal));
/*  25 */         paramStrategicCanal.activeModifiers.put("monthly_prestige", Float.valueOf(getAdjustedPrestige(paramStrategicCanal)));
/*     */       } 
/*  27 */       if (paramStrategicCanal.diplomacyPowerBonus != 0.0F) {
/*  28 */         float f1 = getAdjustedDiplomacy(paramStrategicCanal);
/*  29 */         paramCivilization.fDiplomacy = Math.min(paramCivilization.fDiplomacyMax, paramCivilization.fDiplomacy + f1);
/*  30 */         paramStrategicCanal.activeModifiers.put("diplomacy_points", Float.valueOf(f1));
/*     */       } 
/*  32 */       if (paramStrategicCanal.oilTransportBonus > 0.0F) {
/*  33 */         int i = Math.max(0, Math.round(LeagueOilManager.getMonthlyOilTotal(paramCivilization.getCivID()) * paramStrategicCanal.oilTransportBonus));
/*  34 */         if (i > 0) {
/*  35 */           LeagueOilManager.addOil(paramCivilization.getCivID(), i);
/*  36 */           paramStrategicCanal.activeModifiers.put("oil_bonus", Float.valueOf(i));
/*     */         } 
/*     */       } 
/*  39 */       if (paramStrategicCanal.navalCapacityBonus > 0.0F) {
/*  40 */         paramStrategicCanal.activeModifiers.put("naval_capacity", Float.valueOf(paramStrategicCanal.navalCapacityBonus));
/*     */       }
/*  42 */     } catch (Exception exception) {
/*  43 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void removeBonuses(Civilization paramCivilization, StrategicCanal paramStrategicCanal) {
/*  48 */     if (paramStrategicCanal != null) {
/*  49 */       paramStrategicCanal.activeModifiers.clear();
/*     */     }
/*     */   }
/*     */   
/*     */   public static float getAdjustedMonthlyGold(StrategicCanal paramStrategicCanal) {
/*  54 */     float f = paramStrategicCanal.monthlyGoldBonus * paramStrategicCanal.transitFeeMultiplier;
/*  55 */     switch (paramStrategicCanal.status) {
/*     */       case ClosedToEnemies:
/*  57 */         return f * 0.85F;
/*     */       case FullyClosed:
/*  59 */         return f * 0.35F;
/*     */       case Damaged:
/*  61 */         return f * 0.5F;
/*     */       case Contested:
/*  63 */         return 0.0F;
/*     */     } 
/*  65 */     return f;
/*     */   }
/*     */ 
/*     */   
/*     */   public static float getAdjustedPrestige(StrategicCanal paramStrategicCanal) {
/*  70 */     return (paramStrategicCanal.status == CanalStatus.Damaged) ? (paramStrategicCanal.monthlyPrestigeBonus * 0.5F) : ((paramStrategicCanal.status == CanalStatus.Contested) ? 0.0F : paramStrategicCanal.monthlyPrestigeBonus);
/*     */   }
/*     */   
/*     */   public static float getAdjustedDiplomacy(StrategicCanal paramStrategicCanal) {
/*  74 */     float f = paramStrategicCanal.diplomacyPowerBonus;
/*  75 */     if (paramStrategicCanal.status == CanalStatus.ClosedToEnemies) {
/*  76 */       f++;
/*  77 */     } else if (paramStrategicCanal.status == CanalStatus.Damaged) {
/*  78 */       f *= 0.5F;
/*  79 */     } else if (paramStrategicCanal.status == CanalStatus.Contested) {
/*  80 */       f = 0.0F;
/*     */     } 
/*  82 */     return f;
/*     */   }
/*     */   
/*     */   public static List<String> buildBonusLines(StrategicCanal paramStrategicCanal) {
/*  86 */     ArrayList<String> arrayList = new ArrayList();
/*  87 */     if (paramStrategicCanal == null) {
/*  88 */       return arrayList;
/*     */     }
/*  90 */     if (paramStrategicCanal.monthlyGoldBonus != 0.0F) {
/*  91 */       arrayList.add("Aylik Gelir +" + CFG.getPrecision2(getAdjustedMonthlyGold(paramStrategicCanal), 10));
/*     */     }
/*  93 */     if (paramStrategicCanal.monthlyPrestigeBonus != 0.0F) {
/*  94 */       arrayList.add("Prestij +" + CFG.getPrecision2(getAdjustedPrestige(paramStrategicCanal), 10));
/*     */     }
/*  96 */     if (paramStrategicCanal.diplomacyPowerBonus != 0.0F) {
/*  97 */       arrayList.add("Diplomatik Baski +" + CFG.getPrecision2(getAdjustedDiplomacy(paramStrategicCanal), 10));
/*     */     }
/*  99 */     if (paramStrategicCanal.oilTransportBonus != 0.0F) {
/* 100 */       arrayList.add("Petrol Verimi +%" + Math.round(paramStrategicCanal.oilTransportBonus * 100.0F));
/*     */     }
/* 102 */     if (paramStrategicCanal.navalCapacityBonus != 0.0F) {
/* 103 */       arrayList.add("Deniz Kapasitesi +%" + Math.round(paramStrategicCanal.navalCapacityBonus * 100.0F));
/*     */     }
/* 105 */     return arrayList;
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\StrategicCanalBonusService.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */