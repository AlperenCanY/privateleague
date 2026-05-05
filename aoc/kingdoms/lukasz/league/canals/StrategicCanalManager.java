/*     */ package aoc.kingdoms.lukasz.league.canals;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ 
/*     */ public final class StrategicCanalManager {
/*     */   private static final String CONFIG_PATH = "Data/StrategicCanals/strategic_canals.json";
/*  20 */   private static final HashMap<String, StrategicCanal> CANAL_BY_ID = new HashMap<>(); private static final String EXTERNAL_CONFIG_PATH = "game/Data/StrategicCanals/strategic_canals.json";
/*  21 */   private static final List<StrategicCanal> CANALS = new ArrayList<>();
/*     */   
/*     */   private static boolean initialized = false;
/*     */ 
/*     */   
/*     */   public static void LoadCanalsFromConfig() {
/*  27 */     CANALS.clear();
/*  28 */     CANAL_BY_ID.clear();
/*  29 */     Json json = new Json();
/*  30 */     ArrayList<StrategicCanalConfig> arrayList = tryLoadConfigs(json, FileManager.getSaveType("game/Data/StrategicCanals/strategic_canals.json"));
/*  31 */     if (arrayList == null || arrayList.isEmpty()) {
/*  32 */       arrayList = tryLoadConfigs(json, FileManager.loadFile("Data/StrategicCanals/strategic_canals.json"));
/*     */     }
/*  34 */     if (arrayList == null || arrayList.isEmpty()) {
/*  35 */       arrayList = buildDefaultConfigs();
/*     */     }
/*     */     try {
/*  38 */       for (byte b = 0; b < arrayList.size(); b++) {
/*  39 */         StrategicCanal strategicCanal = new StrategicCanal(arrayList.get(b));
/*  40 */         CANALS.add(strategicCanal);
/*  41 */         CANAL_BY_ID.put(strategicCanal.id, strategicCanal);
/*     */       } 
/*  43 */       initialized = true;
/*  44 */       UpdateCanalControllers();
/*  45 */     } catch (Exception exception) {
/*  46 */       CFG.exceptionStack(exception);
/*  47 */       initialized = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void ensureLoaded() {
/*  52 */     if (!initialized) {
/*  53 */       LoadCanalsFromConfig();
/*     */     }
/*     */   }
/*     */   
/*     */   public static List<StrategicCanal> getCanals() {
/*  58 */     ensureLoaded();
/*  59 */     return CANALS;
/*     */   }
/*     */   
/*     */   public static StrategicCanal getCanal(String paramString) {
/*  63 */     ensureLoaded();
/*  64 */     return CANAL_BY_ID.get(paramString);
/*     */   }
/*     */   
/*     */   public static StrategicCanal getCanalByProvince(int paramInt) {
/*  68 */     ensureLoaded();
/*  69 */     for (byte b = 0; b < CANALS.size(); b++) {
/*  70 */       StrategicCanal strategicCanal = CANALS.get(b);
/*  71 */       if (strategicCanal.requiredProvinceIds.contains(Integer.valueOf(paramInt)) || strategicCanal.optionalProvinceIds.contains(Integer.valueOf(paramInt))) {
/*  72 */         return strategicCanal;
/*     */       }
/*     */     } 
/*  75 */     return null;
/*     */   }
/*     */   
/*     */   public static StrategicCanal getControlledCanalByProvince(int paramInt1, int paramInt2) {
/*  79 */     UpdateCanalControllers();
/*  80 */     StrategicCanal strategicCanal = getCanalByProvince(paramInt1);
/*  81 */     if (strategicCanal == null) {
/*  82 */       return null;
/*     */     }
/*  84 */     return (strategicCanal.controllerCountryId == paramInt2 && strategicCanal.status != CanalStatus.Contested) ? strategicCanal : null;
/*     */   }
/*     */   
/*     */   public static StrategicCanal getVisibleCanalByProvince(int paramInt1, int paramInt2) {
/*  88 */     UpdateCanalControllers();
/*  89 */     StrategicCanal strategicCanal = getCanalByProvince(paramInt1);
/*  90 */     if (strategicCanal == null || paramInt2 <= 0 || paramInt1 < 0 || paramInt1 >= Game.getProvincesSize()) {
/*  91 */       return null;
/*     */     }
/*  93 */     if (strategicCanal.controllerCountryId == paramInt2 && strategicCanal.status != CanalStatus.Contested) {
/*  94 */       return strategicCanal;
/*     */     }
/*  96 */     return (Game.getProvince(paramInt1) != null && Game.getProvince(paramInt1).getCivID() == paramInt2) ? strategicCanal : null;
/*     */   }
/*     */   
/*     */   public static boolean canPlayerOpenProvinceCanal(int paramInt1, int paramInt2) {
/* 100 */     return (getControlledCanalByProvince(paramInt1, paramInt2) != null);
/*     */   }
/*     */   
/*     */   public static List<StrategicCanal> getCanalsControlledBy(int paramInt) {
/* 104 */     ensureLoaded();
/* 105 */     ArrayList<StrategicCanal> arrayList = new ArrayList();
/* 106 */     for (byte b = 0; b < CANALS.size(); b++) {
/* 107 */       StrategicCanal strategicCanal = CANALS.get(b);
/* 108 */       if (strategicCanal.controllerCountryId == paramInt) {
/* 109 */         arrayList.add(strategicCanal);
/*     */       }
/*     */     } 
/* 112 */     return arrayList;
/*     */   }
/*     */   
/*     */   public static boolean hasControlledCanal(int paramInt) {
/* 116 */     return !getCanalsControlledBy(paramInt).isEmpty();
/*     */   }
/*     */   
/*     */   public static String getControllerName(StrategicCanal paramStrategicCanal) {
/* 120 */     if (paramStrategicCanal == null || paramStrategicCanal.controllerCountryId <= 0 || paramStrategicCanal.controllerCountryId >= Game.getCivsSize()) {
/* 121 */       return "Tarafsiz";
/*     */     }
/* 123 */     return Game.getCiv(paramStrategicCanal.controllerCountryId).getCivName();
/*     */   }
/*     */   
/*     */   public static String getStatusText(StrategicCanal paramStrategicCanal) {
/* 127 */     return (paramStrategicCanal == null || paramStrategicCanal.status == null) ? CanalStatus.Contested.trName : paramStrategicCanal.status.trName;
/*     */   }
/*     */   
/*     */   public static String getMonthlyIncomeText(StrategicCanal paramStrategicCanal) {
/* 131 */     return "+" + CFG.getPrecision2(StrategicCanalBonusService.getAdjustedMonthlyGold(paramStrategicCanal), 10);
/*     */   }
/*     */   
/*     */   public static int getControllerFlagCivID(StrategicCanal paramStrategicCanal) {
/* 135 */     return (paramStrategicCanal != null && paramStrategicCanal.controllerCountryId > 0 && paramStrategicCanal.controllerCountryId < Game.getCivsSize()) ? paramStrategicCanal.controllerCountryId : Game.player.iCivID;
/*     */   }
/*     */   
/*     */   public static void UpdateCanalControllers() {
/* 139 */     ensureLoaded();
/* 140 */     for (byte b = 0; b < CANALS.size(); b++) {
/* 141 */       StrategicCanal strategicCanal = CANALS.get(b);
/* 142 */       int i = strategicCanal.controllerCountryId;
/* 143 */       int j = StrategicCanalControllerService.resolveController(strategicCanal);
/* 144 */       strategicCanal.lastControllerCountryId = i;
/* 145 */       if (j > 0) {
/* 146 */         strategicCanal.controllerCountryId = j;
/* 147 */         if (strategicCanal.status == CanalStatus.Contested) {
/* 148 */           strategicCanal.status = CanalStatus.Open;
/*     */         }
/*     */       } else {
/* 151 */         strategicCanal.controllerCountryId = -1;
/* 152 */         strategicCanal.status = CanalStatus.Contested;
/*     */       } 
/* 154 */       if (i != strategicCanal.controllerCountryId) {
/* 155 */         handleOwnershipChange(strategicCanal, i, strategicCanal.controllerCountryId);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void recalculateCanal(String paramString, boolean paramBoolean) {
/* 161 */     StrategicCanal strategicCanal = getCanal(paramString);
/* 162 */     if (strategicCanal == null) {
/*     */       return;
/*     */     }
/* 165 */     if (!paramBoolean) {
/* 166 */       UpdateCanalControllers();
/*     */     }
/* 168 */     if (strategicCanal.status == CanalStatus.Damaged && strategicCanal.repairProgress <= 0 && strategicCanal.damagedUntilTurn > 0 && Game_Calendar.TURN_ID >= strategicCanal.damagedUntilTurn) {
/* 169 */       strategicCanal.status = CanalStatus.Open;
/* 170 */       strategicCanal.damagedUntilTurn = -1;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void MonthlyTick() {
/* 175 */     ensureLoaded();
/* 176 */     UpdateCanalControllers();
/* 177 */     for (byte b = 0; b < CANALS.size(); b++) {
/* 178 */       StrategicCanal strategicCanal = CANALS.get(b);
/* 179 */       StrategicCanalDecisionService.monthlyCooldownTick(strategicCanal);
/* 180 */       tickRepair(strategicCanal);
/* 181 */       if (strategicCanal.controllerCountryId > 0 && strategicCanal.status != CanalStatus.Contested) {
/* 182 */         Civilization civilization = Game.getCiv(strategicCanal.controllerCountryId);
/* 183 */         StrategicCanalBonusService.removeBonuses(civilization, strategicCanal);
/* 184 */         StrategicCanalBonusService.applyBonuses(civilization, strategicCanal);
/* 185 */         StrategicCanalAIService.EvaluateCanalDecisions(strategicCanal.controllerCountryId, strategicCanal);
/*     */       } else {
/* 187 */         strategicCanal.activeModifiers.clear();
/*     */       } 
/*     */     } 
/* 190 */     StrategicCanalEventService.TryTriggerCanalEvents();
/*     */   }
/*     */   
/*     */   public static ArrayList<StrategicCanalSaveData> buildSaveData() {
/* 194 */     ensureLoaded();
/* 195 */     ArrayList<StrategicCanalSaveData> arrayList = new ArrayList();
/* 196 */     for (byte b = 0; b < CANALS.size(); b++) {
/* 197 */       StrategicCanal strategicCanal = CANALS.get(b);
/* 198 */       StrategicCanalSaveData strategicCanalSaveData = new StrategicCanalSaveData();
/* 199 */       strategicCanalSaveData.canalId = strategicCanal.id;
/* 200 */       strategicCanalSaveData.controllerCountryId = strategicCanal.controllerCountryId;
/* 201 */       strategicCanalSaveData.lastControllerCountryId = strategicCanal.lastControllerCountryId;
/* 202 */       strategicCanalSaveData.status = strategicCanal.status.id;
/* 203 */       strategicCanalSaveData.blockedCountries = new ArrayList<>(strategicCanal.blockedCountries);
/* 204 */       strategicCanalSaveData.activeModifiers = new HashMap<>(strategicCanal.activeModifiers);
/* 205 */       strategicCanalSaveData.decisionCooldowns = new HashMap<>(strategicCanal.decisionCooldowns);
/* 206 */       strategicCanalSaveData.damagedUntilTurn = strategicCanal.damagedUntilTurn;
/* 207 */       strategicCanalSaveData.repairProgress = strategicCanal.repairProgress;
/* 208 */       strategicCanalSaveData.transitFeeMultiplier = strategicCanal.transitFeeMultiplier;
/* 209 */       strategicCanalSaveData.militarized = strategicCanal.militarized;
/* 210 */       arrayList.add(strategicCanalSaveData);
/*     */     } 
/* 212 */     return arrayList;
/*     */   }
/*     */   
/*     */   public static void restoreSaveData(List<StrategicCanalSaveData> paramList) {
/* 216 */     ensureLoaded();
/* 217 */     if (paramList == null) {
/* 218 */       UpdateCanalControllers();
/*     */       return;
/*     */     } 
/* 221 */     for (byte b = 0; b < paramList.size(); b++) {
/* 222 */       StrategicCanalSaveData strategicCanalSaveData = paramList.get(b);
/* 223 */       StrategicCanal strategicCanal = getCanal(strategicCanalSaveData.canalId);
/* 224 */       if (strategicCanal != null) {
/*     */ 
/*     */         
/* 227 */         strategicCanal.controllerCountryId = strategicCanalSaveData.controllerCountryId;
/* 228 */         strategicCanal.lastControllerCountryId = strategicCanalSaveData.lastControllerCountryId;
/* 229 */         strategicCanal.status = CanalStatus.fromId(strategicCanalSaveData.status);
/* 230 */         strategicCanal.blockedCountries = new ArrayList<>(strategicCanalSaveData.blockedCountries);
/* 231 */         strategicCanal.activeModifiers = new HashMap<>(strategicCanalSaveData.activeModifiers);
/* 232 */         strategicCanal.decisionCooldowns = new HashMap<>(strategicCanalSaveData.decisionCooldowns);
/* 233 */         strategicCanal.damagedUntilTurn = strategicCanalSaveData.damagedUntilTurn;
/* 234 */         strategicCanal.repairProgress = strategicCanalSaveData.repairProgress;
/* 235 */         strategicCanal.transitFeeMultiplier = (strategicCanalSaveData.transitFeeMultiplier <= 0.0F) ? 1.0F : strategicCanalSaveData.transitFeeMultiplier;
/* 236 */         strategicCanal.militarized = strategicCanalSaveData.militarized;
/*     */       } 
/* 238 */     }  UpdateCanalControllers();
/*     */   }
/*     */   
/*     */   private static void tickRepair(StrategicCanal paramStrategicCanal) {
/* 242 */     if (paramStrategicCanal.status != CanalStatus.Damaged || paramStrategicCanal.repairProgress <= 0) {
/*     */       return;
/*     */     }
/* 245 */     paramStrategicCanal.repairProgress--;
/* 246 */     if (paramStrategicCanal.repairProgress <= 0) {
/* 247 */       paramStrategicCanal.status = CanalStatus.Open;
/* 248 */       paramStrategicCanal.damagedUntilTurn = -1;
/* 249 */       if (Game.player.iCivID == paramStrategicCanal.controllerCountryId) {
/* 250 */         Game.menuManager.addToastPositive("Kanal", "yeniden acildi.", Images.diplomacy);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void handleOwnershipChange(StrategicCanal paramStrategicCanal, int paramInt1, int paramInt2) {
/* 256 */     if (paramInt1 > 0) {
/* 257 */       StrategicCanalBonusService.removeBonuses(Game.getCiv(paramInt1), paramStrategicCanal);
/*     */     }
/*     */   }
/*     */   
/*     */   private static ArrayList<StrategicCanalConfig> buildDefaultConfigs() {
/* 262 */     ArrayList<StrategicCanalConfig> arrayList = new ArrayList();
/*     */     
/* 264 */     StrategicCanalConfig strategicCanalConfig1 = new StrategicCanalConfig();
/* 265 */     strategicCanalConfig1.id = "suez_canal";
/* 266 */     strategicCanalConfig1.name = "Suez Canal";
/* 267 */     strategicCanalConfig1.displayName = "Suveys Kanali";
/* 268 */     strategicCanalConfig1.description = "Akdeniz ile Kizildeniz arasindaki stratejik gecis noktasi.";
/* 269 */     strategicCanalConfig1.requiredProvinceIds.add(Integer.valueOf(2683));
/* 270 */     strategicCanalConfig1.monthlyGoldBonus = 250.0F;
/* 271 */     strategicCanalConfig1.monthlyPrestigeBonus = 2.0F;
/* 272 */     strategicCanalConfig1.diplomacyPowerBonus = 5.0F;
/* 273 */     strategicCanalConfig1.navalCapacityBonus = 0.05F;
/* 274 */     strategicCanalConfig1.oilTransportBonus = 0.1F;
/* 275 */     strategicCanalConfig1.allowedDecisions.add(CanalDecision.IncreaseTransitFee.id);
/* 276 */     strategicCanalConfig1.allowedDecisions.add(CanalDecision.CloseToEnemies.id);
/* 277 */     strategicCanalConfig1.allowedDecisions.add(CanalDecision.OpenCanal.id);
/* 278 */     strategicCanalConfig1.allowedDecisions.add(CanalDecision.MilitarizeCanalZone.id);
/* 279 */     strategicCanalConfig1.allowedDecisions.add(CanalDecision.RepairCanal.id);
/* 280 */     arrayList.add(strategicCanalConfig1);
/*     */     
/* 282 */     StrategicCanalConfig strategicCanalConfig2 = new StrategicCanalConfig();
/* 283 */     strategicCanalConfig2.id = "panama_canal";
/* 284 */     strategicCanalConfig2.name = "Panama Canal";
/* 285 */     strategicCanalConfig2.displayName = "Panama Kanali";
/* 286 */     strategicCanalConfig2.description = "Atlantik ve Pasifik arasindaki stratejik gecis noktasi.";
/* 287 */     strategicCanalConfig2.requiredProvinceIds.add(Integer.valueOf(-1));
/* 288 */     strategicCanalConfig2.monthlyGoldBonus = 220.0F;
/* 289 */     strategicCanalConfig2.monthlyPrestigeBonus = 2.0F;
/* 290 */     strategicCanalConfig2.diplomacyPowerBonus = 4.0F;
/* 291 */     strategicCanalConfig2.navalCapacityBonus = 0.05F;
/* 292 */     strategicCanalConfig2.oilTransportBonus = 0.05F;
/* 293 */     strategicCanalConfig2.allowedDecisions.add(CanalDecision.IncreaseTransitFee.id);
/* 294 */     strategicCanalConfig2.allowedDecisions.add(CanalDecision.CloseToEnemies.id);
/* 295 */     strategicCanalConfig2.allowedDecisions.add(CanalDecision.OpenCanal.id);
/* 296 */     strategicCanalConfig2.allowedDecisions.add(CanalDecision.MilitarizeCanalZone.id);
/* 297 */     strategicCanalConfig2.allowedDecisions.add(CanalDecision.RepairCanal.id);
/* 298 */     arrayList.add(strategicCanalConfig2);
/*     */     
/* 300 */     StrategicCanalConfig strategicCanalConfig3 = new StrategicCanalConfig();
/* 301 */     strategicCanalConfig3.id = "istanbul_straits";
/* 302 */     strategicCanalConfig3.name = "Turkish Straits";
/* 303 */     strategicCanalConfig3.displayName = "Turk Bogazlari";
/* 304 */     strategicCanalConfig3.description = "Karadeniz ile Marmara ve Ege hattini baglayan stratejik gecis sistemi.";
/* 305 */     strategicCanalConfig3.type = "strait";
/* 306 */     strategicCanalConfig3.requiredProvinceIds.add(Integer.valueOf(1127));
/* 307 */     strategicCanalConfig3.requiredProvinceIds.add(Integer.valueOf(1116));
/* 308 */     strategicCanalConfig3.requiredProvinceIds.add(Integer.valueOf(1114));
/* 309 */     strategicCanalConfig3.requiredProvinceIds.add(Integer.valueOf(12131));
/* 310 */     strategicCanalConfig3.monthlyGoldBonus = 180.0F;
/* 311 */     strategicCanalConfig3.monthlyPrestigeBonus = 2.0F;
/* 312 */     strategicCanalConfig3.diplomacyPowerBonus = 6.0F;
/* 313 */     strategicCanalConfig3.navalCapacityBonus = 0.03F;
/* 314 */     strategicCanalConfig3.oilTransportBonus = 0.05F;
/* 315 */     strategicCanalConfig3.allowedDecisions.add(CanalDecision.IncreaseTransitFee.id);
/* 316 */     strategicCanalConfig3.allowedDecisions.add(CanalDecision.CloseToEnemies.id);
/* 317 */     strategicCanalConfig3.allowedDecisions.add(CanalDecision.OpenCanal.id);
/* 318 */     strategicCanalConfig3.allowedDecisions.add(CanalDecision.MilitarizeCanalZone.id);
/* 319 */     strategicCanalConfig3.allowedDecisions.add(CanalDecision.RepairCanal.id);
/* 320 */     arrayList.add(strategicCanalConfig3);
/*     */     
/* 322 */     StrategicCanalConfig strategicCanalConfig4 = new StrategicCanalConfig();
/* 323 */     strategicCanalConfig4.id = "canakkale_strait";
/* 324 */     strategicCanalConfig4.name = "Dardanelles Strait";
/* 325 */     strategicCanalConfig4.displayName = "Canakkale Bogazi";
/* 326 */     strategicCanalConfig4.description = "Ege Denizi ile Marmara Denizi arasindaki stratejik bogaz hatti.";
/* 327 */     strategicCanalConfig4.type = "strait";
/* 328 */     strategicCanalConfig4.requiredProvinceIds.add(Integer.valueOf(1085));
/* 329 */     strategicCanalConfig4.requiredProvinceIds.add(Integer.valueOf(2206));
/* 330 */     strategicCanalConfig4.monthlyGoldBonus = 170.0F;
/* 331 */     strategicCanalConfig4.monthlyPrestigeBonus = 2.0F;
/* 332 */     strategicCanalConfig4.diplomacyPowerBonus = 6.0F;
/* 333 */     strategicCanalConfig4.navalCapacityBonus = 0.03F;
/* 334 */     strategicCanalConfig4.oilTransportBonus = 0.04F;
/* 335 */     strategicCanalConfig4.allowedDecisions.add(CanalDecision.IncreaseTransitFee.id);
/* 336 */     strategicCanalConfig4.allowedDecisions.add(CanalDecision.CloseToEnemies.id);
/* 337 */     strategicCanalConfig4.allowedDecisions.add(CanalDecision.OpenCanal.id);
/* 338 */     strategicCanalConfig4.allowedDecisions.add(CanalDecision.MilitarizeCanalZone.id);
/* 339 */     strategicCanalConfig4.allowedDecisions.add(CanalDecision.RepairCanal.id);
/* 340 */     arrayList.add(strategicCanalConfig4);
/*     */     
/* 342 */     StrategicCanalConfig strategicCanalConfig5 = new StrategicCanalConfig();
/* 343 */     strategicCanalConfig5.id = "hormuz_strait";
/* 344 */     strategicCanalConfig5.name = "Strait of Hormuz";
/* 345 */     strategicCanalConfig5.displayName = "Hurmuz Bogazi";
/* 346 */     strategicCanalConfig5.description = "Basra Korfezi cikisini kontrol eden kritik enerji gecis hatti.";
/* 347 */     strategicCanalConfig5.type = "strait";
/* 348 */     strategicCanalConfig5.requiredProvinceIds.add(Integer.valueOf(13887));
/* 349 */     strategicCanalConfig5.requiredProvinceIds.add(Integer.valueOf(12285));
/* 350 */     strategicCanalConfig5.monthlyGoldBonus = 240.0F;
/* 351 */     strategicCanalConfig5.monthlyPrestigeBonus = 2.0F;
/* 352 */     strategicCanalConfig5.diplomacyPowerBonus = 7.0F;
/* 353 */     strategicCanalConfig5.navalCapacityBonus = 0.03F;
/* 354 */     strategicCanalConfig5.oilTransportBonus = 0.12F;
/* 355 */     strategicCanalConfig5.allowedDecisions.add(CanalDecision.IncreaseTransitFee.id);
/* 356 */     strategicCanalConfig5.allowedDecisions.add(CanalDecision.CloseToEnemies.id);
/* 357 */     strategicCanalConfig5.allowedDecisions.add(CanalDecision.OpenCanal.id);
/* 358 */     strategicCanalConfig5.allowedDecisions.add(CanalDecision.MilitarizeCanalZone.id);
/* 359 */     strategicCanalConfig5.allowedDecisions.add(CanalDecision.RepairCanal.id);
/* 360 */     arrayList.add(strategicCanalConfig5);
/*     */     
/* 362 */     StrategicCanalConfig strategicCanalConfig6 = new StrategicCanalConfig();
/* 363 */     strategicCanalConfig6.id = "gibraltar_strait";
/* 364 */     strategicCanalConfig6.name = "Strait of Gibraltar";
/* 365 */     strategicCanalConfig6.displayName = "Cebelitarik Bogazi";
/* 366 */     strategicCanalConfig6.description = "Atlantik Okyanusu ile Akdeniz arasindaki stratejik gecis hatti.";
/* 367 */     strategicCanalConfig6.type = "strait";
/* 368 */     strategicCanalConfig6.requiredProvinceIds.add(Integer.valueOf(85));
/* 369 */     strategicCanalConfig6.requiredProvinceIds.add(Integer.valueOf(10021));
/* 370 */     strategicCanalConfig6.monthlyGoldBonus = 210.0F;
/* 371 */     strategicCanalConfig6.monthlyPrestigeBonus = 2.0F;
/* 372 */     strategicCanalConfig6.diplomacyPowerBonus = 6.0F;
/* 373 */     strategicCanalConfig6.navalCapacityBonus = 0.04F;
/* 374 */     strategicCanalConfig6.oilTransportBonus = 0.05F;
/* 375 */     strategicCanalConfig6.allowedDecisions.add(CanalDecision.IncreaseTransitFee.id);
/* 376 */     strategicCanalConfig6.allowedDecisions.add(CanalDecision.CloseToEnemies.id);
/* 377 */     strategicCanalConfig6.allowedDecisions.add(CanalDecision.OpenCanal.id);
/* 378 */     strategicCanalConfig6.allowedDecisions.add(CanalDecision.MilitarizeCanalZone.id);
/* 379 */     strategicCanalConfig6.allowedDecisions.add(CanalDecision.RepairCanal.id);
/* 380 */     arrayList.add(strategicCanalConfig6);
/*     */     
/* 382 */     return arrayList;
/*     */   }
/*     */   
/*     */   private static ArrayList<StrategicCanalConfig> tryLoadConfigs(Json paramJson, FileHandle paramFileHandle) {
/*     */     try {
/* 387 */       if (paramFileHandle == null || !paramFileHandle.exists()) {
/* 388 */         return null;
/*     */       }
/* 390 */       String str = paramFileHandle.readString("UTF-8");
/* 391 */       StrategicCanalConfig[] arrayOfStrategicCanalConfig = (StrategicCanalConfig[])paramJson.fromJson(StrategicCanalConfig[].class, str);
/* 392 */       if (arrayOfStrategicCanalConfig != null && arrayOfStrategicCanalConfig.length > 0) {
/* 393 */         ArrayList<StrategicCanalConfig> arrayList1 = new ArrayList(Arrays.asList((Object[])arrayOfStrategicCanalConfig));
/* 394 */         if (isUsableConfigList(arrayList1)) {
/* 395 */           return arrayList1;
/*     */         }
/*     */       } 
/* 398 */       ArrayList<StrategicCanalConfig> arrayList = (ArrayList)paramJson.fromJson(ArrayList.class, StrategicCanalConfig.class, str);
/* 399 */       if (isUsableConfigList(arrayList)) {
/* 400 */         return arrayList;
/*     */       }
/* 402 */       return parseConfigsFallback(str);
/* 403 */     } catch (Exception exception) {
/*     */       try {
/* 405 */         String str = paramFileHandle.readString("UTF-8");
/* 406 */         ArrayList<StrategicCanalConfig> arrayList = parseConfigsFallback(str);
/* 407 */         if (isUsableConfigList(arrayList)) {
/* 408 */           return arrayList;
/*     */         }
/* 410 */       } catch (Exception exception1) {}
/* 411 */       CFG.exceptionStack(exception);
/* 412 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isUsableConfigList(List<StrategicCanalConfig> paramList) {
/* 417 */     if (paramList == null || paramList.isEmpty()) {
/* 418 */       return false;
/*     */     }
/* 420 */     for (byte b = 0; b < paramList.size(); b++) {
/* 421 */       StrategicCanalConfig strategicCanalConfig = paramList.get(b);
/* 422 */       if (strategicCanalConfig != null && strategicCanalConfig.id != null && strategicCanalConfig.id.length() > 0 && strategicCanalConfig.requiredProvinceIds != null) {
/* 423 */         return true;
/*     */       }
/*     */     } 
/* 426 */     return false;
/*     */   }
/*     */   
/*     */   private static ArrayList<StrategicCanalConfig> parseConfigsFallback(String paramString) {
/* 430 */     ArrayList<StrategicCanalConfig> arrayList = new ArrayList();
/* 431 */     if (paramString == null || paramString.length() == 0) {
/* 432 */       return arrayList;
/*     */     }
/* 434 */     List<String> list = splitJsonObjects(paramString);
/* 435 */     for (byte b = 0; b < list.size(); b++) {
/* 436 */       StrategicCanalConfig strategicCanalConfig = parseSingleConfig(list.get(b));
/* 437 */       if (strategicCanalConfig != null && strategicCanalConfig.id != null && strategicCanalConfig.id.length() > 0) {
/* 438 */         arrayList.add(strategicCanalConfig);
/*     */       }
/*     */     } 
/* 441 */     return arrayList;
/*     */   }
/*     */   
/*     */   private static List<String> splitJsonObjects(String paramString) {
/* 445 */     ArrayList<String> arrayList = new ArrayList();
/* 446 */     byte b1 = 0;
/* 447 */     byte b = -1;
/* 448 */     boolean bool1 = false;
/* 449 */     boolean bool2 = false;
/* 450 */     for (byte b2 = 0; b2 < paramString.length(); b2++) {
/* 451 */       char c = paramString.charAt(b2);
/* 452 */       if (bool2) {
/* 453 */         bool2 = false;
/*     */       
/*     */       }
/* 456 */       else if (c == '\\') {
/* 457 */         bool2 = true;
/*     */       
/*     */       }
/* 460 */       else if (c == '"') {
/* 461 */         bool1 = !bool1 ? true : false;
/*     */       
/*     */       }
/* 464 */       else if (!bool1) {
/*     */ 
/*     */         
/* 467 */         if (c == '{') {
/* 468 */           if (!b1) {
/* 469 */             b = b2;
/*     */           }
/* 471 */           b1++;
/*     */         } else {
/* 473 */           b1--;
/* 474 */           if (c == '}' && b1 == 0 && b >= 0) {
/* 475 */             arrayList.add(paramString.substring(b, b2 + 1));
/* 476 */             b = -1;
/*     */           } 
/*     */         } 
/*     */       } 
/* 480 */     }  return arrayList;
/*     */   }
/*     */   
/*     */   private static StrategicCanalConfig parseSingleConfig(String paramString) {
/* 484 */     if (paramString == null || paramString.length() == 0) {
/* 485 */       return null;
/*     */     }
/* 487 */     StrategicCanalConfig strategicCanalConfig = new StrategicCanalConfig();
/* 488 */     strategicCanalConfig.id = parseStringValue(paramString, "id", strategicCanalConfig.id);
/* 489 */     strategicCanalConfig.name = parseStringValue(paramString, "name", strategicCanalConfig.name);
/* 490 */     strategicCanalConfig.displayName = parseStringValue(paramString, "displayName", strategicCanalConfig.displayName);
/* 491 */     strategicCanalConfig.description = parseStringValue(paramString, "description", strategicCanalConfig.description);
/* 492 */     strategicCanalConfig.type = parseStringValue(paramString, "type", strategicCanalConfig.type);
/* 493 */     strategicCanalConfig.requiredProvinceIds = parseIntArrayValue(paramString, "requiredProvinceIds");
/* 494 */     strategicCanalConfig.optionalProvinceIds = parseIntArrayValue(paramString, "optionalProvinceIds");
/* 495 */     strategicCanalConfig.monthlyGoldBonus = parseFloatValue(paramString, "monthlyGoldBonus", strategicCanalConfig.monthlyGoldBonus);
/* 496 */     strategicCanalConfig.monthlyPrestigeBonus = parseFloatValue(paramString, "monthlyPrestigeBonus", strategicCanalConfig.monthlyPrestigeBonus);
/* 497 */     strategicCanalConfig.diplomacyPowerBonus = parseFloatValue(paramString, "diplomacyPowerBonus", strategicCanalConfig.diplomacyPowerBonus);
/* 498 */     strategicCanalConfig.navalCapacityBonus = parseFloatValue(paramString, "navalCapacityBonus", strategicCanalConfig.navalCapacityBonus);
/* 499 */     strategicCanalConfig.oilTransportBonus = parseFloatValue(paramString, "oilTransportBonus", strategicCanalConfig.oilTransportBonus);
/* 500 */     strategicCanalConfig.canBeClosed = parseBooleanValue(paramString, "canBeClosed", strategicCanalConfig.canBeClosed);
/* 501 */     strategicCanalConfig.canChargeTransitFee = parseBooleanValue(paramString, "canChargeTransitFee", strategicCanalConfig.canChargeTransitFee);
/* 502 */     strategicCanalConfig.allowedDecisions = parseStringArrayValue(paramString, "allowedDecisions");
/* 503 */     strategicCanalConfig.blockedCountries = parseIntArrayValue(paramString, "blockedCountries");
/* 504 */     strategicCanalConfig.status = parseStringValue(paramString, "status", strategicCanalConfig.status);
/* 505 */     return strategicCanalConfig;
/*     */   }
/*     */   
/*     */   private static String parseStringValue(String paramString1, String paramString2, String paramString3) {
/* 509 */     Matcher matcher = Pattern.compile("\"" + Pattern.quote(paramString2) + "\"\\s*:\\s*\"([^\"]*)\"").matcher(paramString1);
/* 510 */     return matcher.find() ? matcher.group(1) : paramString3;
/*     */   }
/*     */   
/*     */   private static float parseFloatValue(String paramString1, String paramString2, float paramFloat) {
/* 514 */     Matcher matcher = Pattern.compile("\"" + Pattern.quote(paramString2) + "\"\\s*:\\s*(-?[0-9]+(?:\\.[0-9]+)?)").matcher(paramString1);
/* 515 */     if (!matcher.find()) {
/* 516 */       return paramFloat;
/*     */     }
/*     */     try {
/* 519 */       return Float.parseFloat(matcher.group(1));
/* 520 */     } catch (Exception exception) {
/* 521 */       return paramFloat;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean parseBooleanValue(String paramString1, String paramString2, boolean paramBoolean) {
/* 526 */     Matcher matcher = Pattern.compile("\"" + Pattern.quote(paramString2) + "\"\\s*:\\s*(true|false)").matcher(paramString1);
/* 527 */     return matcher.find() ? Boolean.parseBoolean(matcher.group(1)) : paramBoolean;
/*     */   }
/*     */   
/*     */   private static ArrayList<Integer> parseIntArrayValue(String paramString1, String paramString2) {
/* 531 */     ArrayList<Integer> arrayList = new ArrayList();
/* 532 */     Matcher matcher = Pattern.compile("\"" + Pattern.quote(paramString2) + "\"\\s*:\\s*\\[(.*?)\\]", 32).matcher(paramString1);
/* 533 */     if (!matcher.find()) {
/* 534 */       return arrayList;
/*     */     }
/* 536 */     String[] arrayOfString = matcher.group(1).split(",");
/* 537 */     for (byte b = 0; b < arrayOfString.length; b++) {
/* 538 */       String str = arrayOfString[b].trim();
/* 539 */       if (str.length() != 0)
/*     */         
/*     */         try {
/*     */           
/* 543 */           arrayList.add(Integer.valueOf(Integer.parseInt(str)));
/* 544 */         } catch (Exception exception) {} 
/*     */     } 
/* 546 */     return arrayList;
/*     */   }
/*     */   
/*     */   private static ArrayList<String> parseStringArrayValue(String paramString1, String paramString2) {
/* 550 */     ArrayList<String> arrayList = new ArrayList();
/* 551 */     Matcher matcher1 = Pattern.compile("\"" + Pattern.quote(paramString2) + "\"\\s*:\\s*\\[(.*?)\\]", 32).matcher(paramString1);
/* 552 */     if (!matcher1.find()) {
/* 553 */       return arrayList;
/*     */     }
/* 555 */     Matcher matcher2 = Pattern.compile("\"([^\"]*)\"").matcher(matcher1.group(1));
/* 556 */     while (matcher2.find()) {
/* 557 */       arrayList.add(matcher2.group(1));
/*     */     }
/* 559 */     return arrayList;
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\StrategicCanalManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */