/*     */ package aoc.kingdoms.lukasz.league.canals;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public final class StrategicCanalDecisionService
/*     */ {
/*     */   public static final float MILITARIZE_COST = 350.0F;
/*     */   public static final float REPAIR_COST = 500.0F;
/*     */   
/*     */   public static boolean CanExecuteDecision(int paramInt, StrategicCanal paramStrategicCanal, String paramString) {
/*  17 */     return canExecuteDecision(paramInt, paramStrategicCanal, CanalDecision.fromId(paramString));
/*     */   }
/*     */   
/*     */   public static boolean canExecuteDecision(int paramInt, StrategicCanal paramStrategicCanal, CanalDecision paramCanalDecision) {
/*     */     try {
/*  22 */       if (paramCanalDecision == null || paramStrategicCanal == null || paramInt <= 0 || paramStrategicCanal.controllerCountryId != paramInt) {
/*  23 */         return false;
/*     */       }
/*  25 */       if (!paramStrategicCanal.allowsDecision(paramCanalDecision)) {
/*  26 */         return false;
/*     */       }
/*  28 */       if (usesCooldown(paramCanalDecision) && getCooldownRemaining(paramStrategicCanal, paramCanalDecision) > 0) {
/*  29 */         return false;
/*     */       }
/*  31 */       switch (paramCanalDecision) {
/*     */         case IncreaseTransitFee:
/*  33 */           return (paramStrategicCanal.status == CanalStatus.Open || paramStrategicCanal.status == CanalStatus.ClosedToEnemies);
/*     */         case CloseToEnemies:
/*  35 */           return (paramStrategicCanal.canBeClosed && paramStrategicCanal.status == CanalStatus.Open);
/*     */         case OpenCanal:
/*  37 */           return (paramStrategicCanal.status == CanalStatus.ClosedToEnemies || paramStrategicCanal.status == CanalStatus.FullyClosed);
/*     */         case MilitarizeCanalZone:
/*  39 */           return ((Game.getCiv(paramInt)).fGold >= 350.0F);
/*     */         case RepairCanal:
/*  41 */           return (paramStrategicCanal.status == CanalStatus.Damaged && (Game.getCiv(paramInt)).fGold >= 500.0F);
/*     */       } 
/*  43 */     } catch (Exception exception) {
/*  44 */       CFG.exceptionStack(exception);
/*     */     } 
/*  46 */     return false;
/*     */   }
/*     */   
/*     */   public static boolean ExecuteDecision(int paramInt, StrategicCanal paramStrategicCanal, String paramString) {
/*  50 */     return executeDecision(paramInt, paramStrategicCanal, CanalDecision.fromId(paramString));
/*     */   }
/*     */   
/*     */   public static boolean executeDecision(int paramInt, StrategicCanal paramStrategicCanal, CanalDecision paramCanalDecision) {
/*     */     try {
/*  55 */       if (!canExecuteDecision(paramInt, paramStrategicCanal, paramCanalDecision)) {
/*  56 */         return false;
/*     */       }
/*  58 */       switch (paramCanalDecision) {
/*     */         case IncreaseTransitFee:
/*  60 */           paramStrategicCanal.transitFeeMultiplier = Math.min(paramStrategicCanal.transitFeeMultiplier + 0.25F, 10.0F);
/*  61 */           paramStrategicCanal.decisionCooldowns.remove(paramCanalDecision.id);
/*  62 */           adjustAllRelations(paramInt, -3.0F);
/*  63 */           Game.menuManager.addToastGold("Kanal gelirleri artti.", Images.gold);
/*     */           break;
/*     */         case CloseToEnemies:
/*  66 */           paramStrategicCanal.status = CanalStatus.ClosedToEnemies;
/*  67 */           paramStrategicCanal.blockedCountries.clear();
/*  68 */           paramStrategicCanal.blockedCountries.addAll(getEnemyCountries(paramInt));
/*  69 */           paramStrategicCanal.decisionCooldowns.remove(paramCanalDecision.id);
/*  70 */           adjustListedRelations(paramInt, paramStrategicCanal.blockedCountries, -8.0F);
/*  71 */           Game.menuManager.addToast_Error("Kanal dusman devletlere kapatildi.");
/*     */           break;
/*     */         case OpenCanal:
/*  74 */           paramStrategicCanal.status = CanalStatus.Open;
/*  75 */           paramStrategicCanal.blockedCountries.clear();
/*  76 */           paramStrategicCanal.transitFeeMultiplier = Math.max(1.0F, paramStrategicCanal.transitFeeMultiplier);
/*  77 */           paramStrategicCanal.decisionCooldowns.remove(paramCanalDecision.id);
/*  78 */           Game.menuManager.addToastPositive("Kanal", "yeniden acildi.", Images.diplomacy);
/*     */           break;
/*     */         case MilitarizeCanalZone:
/*  81 */           Game.getCiv(paramInt).addGold(-350.0F);
/*  82 */           paramStrategicCanal.militarized = true;
/*  83 */           applyCooldown(paramStrategicCanal, paramCanalDecision, 36);
/*  84 */           adjustAllRelations(paramInt, -2.0F);
/*  85 */           Game.menuManager.addToastPositive("Kanal bolgesi", "askerilestirildi.", Images.vassal);
/*     */           break;
/*     */         case RepairCanal:
/*  88 */           Game.getCiv(paramInt).addGold(-500.0F);
/*  89 */           paramStrategicCanal.repairProgress = 3;
/*  90 */           paramStrategicCanal.damagedUntilTurn = Game_Calendar.TURN_ID + 90;
/*  91 */           applyCooldown(paramStrategicCanal, paramCanalDecision, 6);
/*  92 */           Game.menuManager.addToastGold("Kanal tamir calismalari basladi.", Images.gold);
/*     */           break;
/*     */       } 
/*  95 */       StrategicCanalManager.recalculateCanal(paramStrategicCanal.id, true);
/*  96 */       return true;
/*  97 */     } catch (Exception exception) {
/*  98 */       CFG.exceptionStack(exception);
/*  99 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void applyCooldown(StrategicCanal paramStrategicCanal, CanalDecision paramCanalDecision, int paramInt) {
/* 104 */     if (paramStrategicCanal != null && paramCanalDecision != null) {
/* 105 */       paramStrategicCanal.decisionCooldowns.put(paramCanalDecision.id, Integer.valueOf(Math.max(0, paramInt)));
/*     */     }
/*     */   }
/*     */   
/*     */   public static int getCooldownRemaining(StrategicCanal paramStrategicCanal, CanalDecision paramCanalDecision) {
/* 110 */     if (paramStrategicCanal == null || paramCanalDecision == null) {
/* 111 */       return 0;
/*     */     }
/* 113 */     Integer integer = paramStrategicCanal.decisionCooldowns.get(paramCanalDecision.id);
/* 114 */     return (integer == null) ? 0 : Math.max(0, integer.intValue());
/*     */   }
/*     */   
/*     */   private static boolean usesCooldown(CanalDecision paramCanalDecision) {
/* 118 */     return (paramCanalDecision == CanalDecision.MilitarizeCanalZone || paramCanalDecision == CanalDecision.RepairCanal);
/*     */   }
/*     */   
/*     */   public static void monthlyCooldownTick(StrategicCanal paramStrategicCanal) {
/* 122 */     if (paramStrategicCanal == null || paramStrategicCanal.decisionCooldowns.isEmpty()) {
/*     */       return;
/*     */     }
/* 125 */     ArrayList<String> arrayList = new ArrayList(paramStrategicCanal.decisionCooldowns.keySet());
/* 126 */     for (byte b = 0; b < arrayList.size(); b++) {
/* 127 */       String str = arrayList.get(b);
/* 128 */       Integer integer = paramStrategicCanal.decisionCooldowns.get(str);
/* 129 */       if (integer != null) {
/*     */ 
/*     */         
/* 132 */         int i = integer.intValue() - 1;
/* 133 */         if (i <= 0) {
/* 134 */           paramStrategicCanal.decisionCooldowns.remove(str);
/*     */         } else {
/* 136 */           paramStrategicCanal.decisionCooldowns.put(str, Integer.valueOf(i));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   private static boolean hasEnemyCountries(int paramInt) {
/* 142 */     return !getEnemyCountries(paramInt).isEmpty();
/*     */   }
/*     */   
/*     */   public static boolean isCountryBlocked(StrategicCanal paramStrategicCanal, int paramInt) {
/* 146 */     return (paramStrategicCanal != null && paramInt > 0 && paramStrategicCanal.blockedCountries != null && paramStrategicCanal.blockedCountries.contains(Integer.valueOf(paramInt)));
/*     */   }
/*     */   
/*     */   public static boolean setCountryBlocked(int paramInt1, StrategicCanal paramStrategicCanal, int paramInt2, boolean paramBoolean) {
/*     */     try {
/* 151 */       if (paramStrategicCanal == null || paramInt1 <= 0 || paramInt2 <= 0 || paramStrategicCanal.controllerCountryId != paramInt1) {
/* 152 */         return false;
/*     */       }
/* 154 */       if (paramInt2 == paramInt1 || paramInt2 >= Game.getCivsSize() || Game.getCiv(paramInt2).getNumOfProvinces() <= 0) {
/* 155 */         return false;
/*     */       }
/* 157 */       boolean bool = false;
/* 158 */       if (paramBoolean) {
/* 159 */         if (!paramStrategicCanal.blockedCountries.contains(Integer.valueOf(paramInt2))) {
/* 160 */           paramStrategicCanal.blockedCountries.add(Integer.valueOf(paramInt2));
/* 161 */           bool = true;
/*     */         } 
/* 163 */       } else if (paramStrategicCanal.blockedCountries.remove(Integer.valueOf(paramInt2))) {
/* 164 */         bool = true;
/*     */       } 
/* 166 */       if (!bool) {
/* 167 */         return false;
/*     */       }
/* 169 */       if (paramStrategicCanal.blockedCountries.isEmpty()) {
/* 170 */         if (paramStrategicCanal.status == CanalStatus.ClosedToEnemies) {
/* 171 */           paramStrategicCanal.status = CanalStatus.Open;
/*     */         }
/* 173 */       } else if (paramStrategicCanal.status == CanalStatus.Open) {
/* 174 */         paramStrategicCanal.status = CanalStatus.ClosedToEnemies;
/*     */       } 
/* 176 */       StrategicCanalManager.recalculateCanal(paramStrategicCanal.id, true);
/* 177 */       return true;
/* 178 */     } catch (Exception exception) {
/* 179 */       CFG.exceptionStack(exception);
/* 180 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean toggleBlockedCountry(int paramInt1, StrategicCanal paramStrategicCanal, int paramInt2) {
/* 185 */     return setCountryBlocked(paramInt1, paramStrategicCanal, paramInt2, !isCountryBlocked(paramStrategicCanal, paramInt2));
/*     */   }
/*     */   
/*     */   public static boolean clearBlockedCountries(int paramInt, StrategicCanal paramStrategicCanal) {
/*     */     try {
/* 190 */       if (paramStrategicCanal == null || paramInt <= 0 || paramStrategicCanal.controllerCountryId != paramInt) {
/* 191 */         return false;
/*     */       }
/* 193 */       if (paramStrategicCanal.blockedCountries.isEmpty() && paramStrategicCanal.status != CanalStatus.ClosedToEnemies) {
/* 194 */         return false;
/*     */       }
/* 196 */       paramStrategicCanal.blockedCountries.clear();
/* 197 */       if (paramStrategicCanal.status == CanalStatus.ClosedToEnemies) {
/* 198 */         paramStrategicCanal.status = CanalStatus.Open;
/*     */       }
/* 200 */       StrategicCanalManager.recalculateCanal(paramStrategicCanal.id, true);
/* 201 */       return true;
/* 202 */     } catch (Exception exception) {
/* 203 */       CFG.exceptionStack(exception);
/* 204 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean blockEnemyCountries(int paramInt, StrategicCanal paramStrategicCanal) {
/*     */     try {
/* 210 */       if (paramStrategicCanal == null || paramInt <= 0 || paramStrategicCanal.controllerCountryId != paramInt) {
/* 211 */         return false;
/*     */       }
/* 213 */       paramStrategicCanal.blockedCountries.clear();
/* 214 */       paramStrategicCanal.blockedCountries.addAll(getEnemyCountries(paramInt));
/* 215 */       paramStrategicCanal.status = paramStrategicCanal.blockedCountries.isEmpty() ? CanalStatus.Open : CanalStatus.ClosedToEnemies;
/* 216 */       StrategicCanalManager.recalculateCanal(paramStrategicCanal.id, true);
/* 217 */       return true;
/* 218 */     } catch (Exception exception) {
/* 219 */       CFG.exceptionStack(exception);
/* 220 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean adjustTransitFee(int paramInt, StrategicCanal paramStrategicCanal, float paramFloat) {
/*     */     try {
/* 226 */       if (paramStrategicCanal == null || paramInt <= 0 || paramStrategicCanal.controllerCountryId != paramInt || !paramStrategicCanal.canChargeTransitFee) {
/* 227 */         return false;
/*     */       }
/* 229 */       float f = Math.max(1.0F, Math.min(10.0F, paramStrategicCanal.transitFeeMultiplier + paramFloat));
/* 230 */       if (Math.abs(f - paramStrategicCanal.transitFeeMultiplier) < 0.001F) {
/* 231 */         return false;
/*     */       }
/* 233 */       paramStrategicCanal.transitFeeMultiplier = f;
/* 234 */       StrategicCanalManager.recalculateCanal(paramStrategicCanal.id, true);
/* 235 */       return true;
/* 236 */     } catch (Exception exception) {
/* 237 */       CFG.exceptionStack(exception);
/* 238 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static List<Integer> getEnemyCountries(int paramInt) {
/* 243 */     ArrayList<Integer> arrayList = new ArrayList();
/* 244 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 245 */       if (b != paramInt && Game.getCiv(b).getNumOfProvinces() > 0 && DiplomacyManager.isAtWar(paramInt, b)) {
/* 246 */         arrayList.add(Integer.valueOf(b));
/*     */       }
/*     */     } 
/* 249 */     return arrayList;
/*     */   }
/*     */   
/*     */   private static void adjustAllRelations(int paramInt, float paramFloat) {
/* 253 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 254 */       if (b != paramInt && Game.getCiv(b).getNumOfProvinces() > 0) {
/* 255 */         (Game.getCiv(paramInt)).diplomacy.updateRelation(paramInt, b, paramFloat);
/* 256 */         (Game.getCiv(b)).diplomacy.updateRelation(b, paramInt, paramFloat);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void adjustListedRelations(int paramInt, List<Integer> paramList, float paramFloat) {
/* 262 */     for (byte b = 0; b < paramList.size(); b++) {
/* 263 */       int i = ((Integer)paramList.get(b)).intValue();
/* 264 */       if (i > 0 && i < Game.getCivsSize()) {
/* 265 */         (Game.getCiv(paramInt)).diplomacy.updateRelation(paramInt, i, paramFloat);
/* 266 */         (Game.getCiv(i)).diplomacy.updateRelation(i, paramInt, paramFloat);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\StrategicCanalDecisionService.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */