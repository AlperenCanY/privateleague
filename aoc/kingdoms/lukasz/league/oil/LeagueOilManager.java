/*     */ package aoc.kingdoms.lukasz.league.oil;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Vassal.M_VassalOilBuild;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Vassal.M_VassalOilSiphon;
/*     */ import aoc.kingdoms.lukasz.league.resources.LeagueResourceMarketManager;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceConstructedBuilding;
/*     */ import java.util.HashSet;
/*     */ import java.util.Locale;
/*     */ import java.util.Set;
/*     */ 
/*     */ public final class LeagueOilManager
/*     */ {
/*     */   public static final int OIL_RIG_MONTHLY_LITRES = 2;
/*     */   public static final int OIL_REFINERY_MONTHLY_LITRES = 3;
/*     */   public static final int OIL_RESOURCE_ID = 26;
/*  23 */   private static final Set<String> siphonLinks = new HashSet<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getOil(int paramInt) {
/*  28 */     int i = getStoredOil(paramInt);
/*     */     try {
/*  30 */       for (byte b = 0; b < Game.getCivsSize(); b++) {
/*  31 */         if (isOilSiphonActive(paramInt, b)) {
/*  32 */           i += getStoredOil(b);
/*     */         }
/*     */       } 
/*  35 */     } catch (Exception exception) {
/*  36 */       CFG.exceptionStack(exception);
/*     */     } 
/*  38 */     return Math.max(0, i);
/*     */   }
/*     */   
/*     */   public static int getStoredOil(int paramInt) {
/*     */     try {
/*  43 */       if (!isValidCiv(paramInt)) {
/*  44 */         return 0;
/*     */       }
/*  46 */       return Math.max(0, (Game.getCiv(paramInt)).civData4.o);
/*  47 */     } catch (Exception exception) {
/*  48 */       CFG.exceptionStack(exception);
/*  49 */       return 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void setOil(int paramInt1, int paramInt2) {
/*  54 */     setStoredOil(paramInt1, paramInt2);
/*     */   }
/*     */   
/*     */   public static void setStoredOil(int paramInt1, int paramInt2) {
/*     */     try {
/*  59 */       if (!isValidCiv(paramInt1)) {
/*     */         return;
/*     */       }
/*  62 */       (Game.getCiv(paramInt1)).civData4.o = Math.max(0, paramInt2);
/*  63 */     } catch (Exception exception) {
/*  64 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void addOil(int paramInt1, int paramInt2) {
/*  69 */     if (paramInt2 == 0) {
/*     */       return;
/*     */     }
/*  72 */     if (paramInt2 > 0) {
/*  73 */       int i = getOilOwnerForIncome(paramInt1);
/*  74 */       setStoredOil(i, getStoredOil(i) + paramInt2);
/*     */       return;
/*     */     } 
/*  77 */     consumeOil(paramInt1, -paramInt2);
/*     */   }
/*     */   
/*     */   public static int getMonthlyOilFromBuildings(int paramInt) {
/*     */     try {
/*  82 */       if (!isValidCiv(paramInt)) {
/*  83 */         return 0;
/*     */       }
/*  85 */       Civilization civilization = Game.getCiv(paramInt);
/*  86 */       if (civilization == null || civilization.getNumOfProvinces() <= 0) {
/*  87 */         return 0;
/*     */       }
/*     */       
/*  90 */       int i = 0;
/*  91 */       for (byte b = 0; b < civilization.getNumOfProvinces(); b++) {
/*  92 */         Province province = Game.getProvince(civilization.getProvinceID(b));
/*  93 */         if (province != null && province.iBuildingsSize > 0)
/*     */         {
/*     */           
/*  96 */           for (byte b1 = 0; b1 < province.iBuildingsSize; b1++) {
/*  97 */             ProvinceConstructedBuilding provinceConstructedBuilding = province.buildings.get(b1);
/*  98 */             if (provinceConstructedBuilding != null)
/*  99 */               i += getBuildingOilOutput(provinceConstructedBuilding); 
/*     */           } 
/*     */         }
/*     */       } 
/* 103 */       return i;
/* 104 */     } catch (Exception exception) {
/* 105 */       CFG.exceptionStack(exception);
/* 106 */       return 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int getMonthlyOilTotal(int paramInt) {
/* 111 */     if (getOilLordForCiv(paramInt) >= 0) {
/* 112 */       return 0;
/*     */     }
/* 114 */     int i = getOwnMonthlyOilTotal(paramInt);
/*     */     try {
/* 116 */       for (byte b = 0; b < Game.getCivsSize(); b++) {
/* 117 */         if (isOilSiphonActive(paramInt, b)) {
/* 118 */           i += getOwnMonthlyOilTotal(b);
/*     */         }
/*     */       } 
/* 121 */     } catch (Exception exception) {
/* 122 */       CFG.exceptionStack(exception);
/*     */     } 
/* 124 */     return i;
/*     */   }
/*     */   
/*     */   public static void applyMonthlyProduction() {
/*     */     try {
/* 129 */       for (byte b = 0; b < Game.getCivsSize(); b++) {
/* 130 */         if (Game.getCiv(b).getNumOfProvinces() > 0 && getOilLordForCiv(b) < 0) {
/*     */ 
/*     */           
/* 133 */           int i = getMonthlyOilTotal(b);
/* 134 */           if (i != 0)
/* 135 */             setStoredOil(b, getStoredOil(b) + i); 
/*     */         } 
/*     */       } 
/* 138 */     } catch (Exception exception) {
/* 139 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean isOilSiphonActive(int paramInt1, int paramInt2) {
/*     */     try {
/* 145 */       if (!isValidCiv(paramInt1) || !isValidCiv(paramInt2) || paramInt1 == paramInt2) {
/* 146 */         return false;
/*     */       }
/* 148 */       if (Game.getCiv(paramInt2).getPuppetOfCivID() != paramInt1) {
/* 149 */         return false;
/*     */       }
/* 151 */       return siphonLinks.contains(getSiphonKey(paramInt1, paramInt2));
/* 152 */     } catch (Exception exception) {
/* 153 */       CFG.exceptionStack(exception);
/* 154 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void setOilSiphonActive(int paramInt1, int paramInt2, boolean paramBoolean) {
/*     */     try {
/* 160 */       if (!isValidCiv(paramInt1) || !isValidCiv(paramInt2) || paramInt1 == paramInt2) {
/*     */         return;
/*     */       }
/* 163 */       String str = getSiphonKey(paramInt1, paramInt2);
/* 164 */       if (paramBoolean && Game.getCiv(paramInt2).getPuppetOfCivID() == paramInt1) {
/* 165 */         siphonLinks.add(str);
/*     */       } else {
/* 167 */         siphonLinks.remove(str);
/*     */       } 
/* 169 */     } catch (Exception exception) {
/* 170 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean toggleOilSiphon(int paramInt1, int paramInt2) {
/* 175 */     boolean bool = !isOilSiphonActive(paramInt1, paramInt2) ? true : false;
/* 176 */     setOilSiphonActive(paramInt1, paramInt2, bool);
/* 177 */     return bool;
/*     */   }
/*     */   
/*     */   public static boolean requestToggleOilSiphon(int paramInt1, int paramInt2) {
/*     */     try {
/* 182 */       if (!isValidCiv(paramInt1) || !isValidCiv(paramInt2)) {
/* 183 */         return false;
/*     */       }
/* 185 */       if (SteamMultiManager.lobbyData.gameStarted && !SteamMultiManager.isHost()) {
/* 186 */         M_VassalOilSiphon.requestCommand(paramInt1, paramInt2);
/* 187 */         return true;
/*     */       } 
/* 189 */       boolean bool = toggleOilSiphon(paramInt1, paramInt2);
/* 190 */       if (SteamMultiManager.lobbyData.gameStarted && SteamMultiManager.isHost()) {
/* 191 */         M_VassalOilSiphon.serializeCommand(paramInt1, paramInt2, bool);
/*     */       }
/* 193 */       return true;
/* 194 */     } catch (Exception exception) {
/* 195 */       CFG.exceptionStack(exception);
/* 196 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean buildOilBuildingForVassal(int paramInt1, int paramInt2) {
/*     */     try {
/* 202 */       if (!isValidCiv(paramInt1) || !isValidCiv(paramInt2) || Game.getCiv(paramInt2).getPuppetOfCivID() != paramInt1) {
/* 203 */         return false;
/*     */       }
/* 205 */       Province province = findRandomOilProvinceForBuild(paramInt2);
/* 206 */       if (province == null) {
/* 207 */         Game.menuManager.addToast_Error("Petrol: Uygun vasal eyaleti yok", LeagueOilAssets.getOilBarImage());
/* 208 */         return false;
/*     */       } 
/* 210 */       int i = ((ResourcesManager.Resources)ResourcesManager.lResources.get(province.getResourceID())).uniqueBuildingID;
/* 211 */       if (i < 0) {
/* 212 */         Game.menuManager.addToast_Error("Petrol: Petrol binasi bulunamadi", LeagueOilAssets.getOilBarImage());
/* 213 */         return false;
/*     */       } 
/* 215 */       if (!Game.getCiv(paramInt2).isBuildingResearched(i, 0)) {
/* 216 */         Game.menuManager.addToast_Error("Petrol: Vasal bina arastirmasina sahip degil", LeagueOilAssets.getOilBarImage());
/* 217 */         return false;
/*     */       } 
/* 219 */       if (SteamMultiManager.lobbyData.gameStarted && !SteamMultiManager.isHost()) {
/* 220 */         M_VassalOilBuild.requestCommand(paramInt1, paramInt2);
/* 221 */         return true;
/*     */       } 
/* 223 */       return buildOilBuildingForVassalHost(paramInt1, paramInt2);
/* 224 */     } catch (Exception exception) {
/* 225 */       CFG.exceptionStack(exception);
/* 226 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean buildOilBuildingForVassalHost(int paramInt1, int paramInt2) {
/*     */     try {
/* 232 */       if (!isValidCiv(paramInt1) || !isValidCiv(paramInt2) || Game.getCiv(paramInt2).getPuppetOfCivID() != paramInt1) {
/* 233 */         return false;
/*     */       }
/* 235 */       Province province = findRandomOilProvinceForBuild(paramInt2);
/* 236 */       if (province == null) {
/* 237 */         Game.menuManager.addToast_Error("Petrol: Uygun vasal eyaleti yok", LeagueOilAssets.getOilBarImage());
/* 238 */         return false;
/*     */       } 
/* 240 */       int i = ((ResourcesManager.Resources)ResourcesManager.lResources.get(province.getResourceID())).uniqueBuildingID;
/* 241 */       if (i < 0) {
/* 242 */         Game.menuManager.addToast_Error("Petrol: Petrol binasi bulunamadi", LeagueOilAssets.getOilBarImage());
/* 243 */         return false;
/*     */       } 
/* 245 */       return buildOilBuildingForVassalHost(paramInt1, paramInt2, province.getProvinceID(), i, 0, SteamMultiManager.lobbyData.gameStarted);
/* 246 */     } catch (Exception exception) {
/* 247 */       CFG.exceptionStack(exception);
/* 248 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean applyOilBuildingForVassalCommand(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, float paramFloat1, float paramFloat2) {
/*     */     try {
/* 254 */       if (!isValidCiv(paramInt1) || !isValidCiv(paramInt2)) {
/* 255 */         return false;
/*     */       }
/* 257 */       Province province = Game.getProvince(paramInt3);
/* 258 */       if (province == null) {
/* 259 */         return false;
/*     */       }
/* 261 */       if (!province.addBuildingConstruction(paramInt4, paramInt5, true) && !province.isUnderConstruction(paramInt4, paramInt5)) {
/* 262 */         return false;
/*     */       }
/* 264 */       (Game.getCiv(paramInt1)).fGold = paramFloat1;
/* 265 */       (Game.getCiv(paramInt2)).fGold = paramFloat2;
/* 266 */       if (Game.menuManager.getVisibleInGame_ProvinceInfo()) {
/* 267 */         Game.menuManager.rebuildInGame_ProvinceInfo(true);
/*     */       }
/* 269 */       return true;
/* 270 */     } catch (Exception exception) {
/* 271 */       CFG.exceptionStack(exception);
/* 272 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static int getOwnMonthlyOilTotal(int paramInt) {
/* 277 */     return getMonthlyOilFromBuildings(paramInt) + LeagueResourceMarketManager.getMonthlyOilDelta(paramInt);
/*     */   }
/*     */   
/*     */   private static int getOilOwnerForIncome(int paramInt) {
/* 281 */     int i = getOilLordForCiv(paramInt);
/* 282 */     return (i >= 0) ? i : paramInt;
/*     */   }
/*     */   
/*     */   private static int getOilLordForCiv(int paramInt) {
/*     */     try {
/* 287 */       if (!isValidCiv(paramInt)) {
/* 288 */         return -1;
/*     */       }
/* 290 */       int i = Game.getCiv(paramInt).getPuppetOfCivID();
/* 291 */       if (i != paramInt && isOilSiphonActive(i, paramInt)) {
/* 292 */         return i;
/*     */       }
/* 294 */     } catch (Exception exception) {
/* 295 */       CFG.exceptionStack(exception);
/*     */     } 
/* 297 */     return -1;
/*     */   }
/*     */   
/*     */   private static void consumeOil(int paramInt1, int paramInt2) {
/*     */     try {
/* 302 */       if (!isValidCiv(paramInt1) || paramInt2 <= 0) {
/*     */         return;
/*     */       }
/* 305 */       int i = paramInt2;
/* 306 */       int j = getStoredOil(paramInt1);
/* 307 */       int k = Math.min(j, i);
/* 308 */       if (k > 0) {
/* 309 */         setStoredOil(paramInt1, j - k);
/* 310 */         i -= k;
/*     */       } 
/* 312 */       if (i <= 0) {
/*     */         return;
/*     */       }
/* 315 */       for (byte b = 0; b < Game.getCivsSize() && i > 0; b++) {
/* 316 */         if (isOilSiphonActive(paramInt1, b))
/*     */         
/*     */         { 
/* 319 */           int m = getStoredOil(b);
/* 320 */           if (m > 0)
/*     */           
/*     */           { 
/* 323 */             int n = Math.min(m, i);
/* 324 */             setStoredOil(b, m - n);
/* 325 */             i -= n; }  } 
/*     */       } 
/* 327 */     } catch (Exception exception) {
/* 328 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static Province findRandomOilProvinceForBuild(int paramInt) {
/*     */     try {
/* 334 */       Civilization civilization = Game.getCiv(paramInt);
/* 335 */       if (civilization == null || civilization.getNumOfProvinces() <= 0) {
/* 336 */         return null;
/*     */       }
/* 338 */       int[] arrayOfInt = new int[civilization.getNumOfProvinces()];
/* 339 */       byte b1 = 0;
/* 340 */       for (byte b2 = 0; b2 < civilization.getNumOfProvinces(); b2++) {
/* 341 */         Province province = Game.getProvince(civilization.getProvinceID(b2));
/* 342 */         if (province != null && province.getResourceID() == 26) {
/*     */ 
/*     */           
/* 345 */           int i = ((ResourcesManager.Resources)ResourcesManager.lResources.get(province.getResourceID())).uniqueBuildingID;
/* 346 */           if (i >= 0 && !province.buildingBuilt(i, 0) && !province.isUnderConstruction(i, 0))
/*     */           {
/*     */             
/* 349 */             arrayOfInt[b1++] = province.getProvinceID(); } 
/*     */         } 
/* 351 */       }  if (b1 <= 0) {
/* 352 */         return null;
/*     */       }
/* 354 */       return Game.getProvince(arrayOfInt[Game.oR.nextInt(b1)]);
/* 355 */     } catch (Exception exception) {
/* 356 */       CFG.exceptionStack(exception);
/* 357 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean buildOilBuildingForVassalHost(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, boolean paramBoolean) {
/*     */     try {
/* 363 */       Province province = Game.getProvince(paramInt3);
/* 364 */       if (province == null || province.getCivID() != paramInt2) {
/* 365 */         return false;
/*     */       }
/* 367 */       int i = Game.getBuildingConstructionCost(paramInt1, paramInt3, paramInt4, paramInt5);
/* 368 */       if ((Game.getCiv(paramInt1)).fGold < i) {
/* 369 */         Game.menuManager.addToastInsufficient("Petrol:", CFG.getPrecision2(i, 100), LeagueOilAssets.getOilBarImage());
/* 370 */         return false;
/*     */       } 
/* 372 */       float f1 = (Game.getCiv(paramInt1)).fGold;
/* 373 */       float f2 = (Game.getCiv(paramInt2)).fGold;
/* 374 */       if (!province.addBuildingConstruction(paramInt4, paramInt5, true)) {
/* 375 */         Game.menuManager.addToastInsufficient("Petrol:", province.getProvinceName(), LeagueOilAssets.getOilBarImage());
/* 376 */         return false;
/*     */       } 
/* 378 */       (Game.getCiv(paramInt2)).fGold = f2;
/* 379 */       (Game.getCiv(paramInt1)).fGold = f1 - i;
/* 380 */       if (paramBoolean) {
/* 381 */         M_VassalOilBuild.serializeCommand(paramInt1, paramInt2, paramInt3, paramInt4, paramInt5, (Game.getCiv(paramInt1)).fGold, (Game.getCiv(paramInt2)).fGold);
/*     */       }
/* 383 */       if (Game.player != null && Game.player.iCivID == paramInt1) {
/* 384 */         Game.menuManager.addToastPositive("Petrol Binasi:", province.getProvinceName(), LeagueOilAssets.getOilBarImage());
/*     */       }
/* 386 */       return true;
/* 387 */     } catch (Exception exception) {
/* 388 */       CFG.exceptionStack(exception);
/* 389 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isValidCiv(int paramInt) {
/* 394 */     return (paramInt >= 0 && paramInt < Game.getCivsSize());
/*     */   }
/*     */   
/*     */   private static String getSiphonKey(int paramInt1, int paramInt2) {
/* 398 */     return "" + paramInt1 + ":" + paramInt1;
/*     */   }
/*     */   
/*     */   private static int getBuildingOilOutput(ProvinceConstructedBuilding paramProvinceConstructedBuilding) {
/*     */     try {
/* 403 */       BuildingsManager.Buildings buildings = BuildingsManager.buildings.get(paramProvinceConstructedBuilding.getBuilding());
/* 404 */       if (buildings == null || buildings.Name == null || buildings.Name.length == 0) {
/* 405 */         return 0;
/*     */       }
/* 407 */       int i = paramProvinceConstructedBuilding.getBuildingID();
/* 408 */       if (i < 0 || i >= buildings.Name.length) {
/* 409 */         return 0;
/*     */       }
/* 411 */       String str = normalize(buildings.Name[i]);
/* 412 */       if (isOilRig(buildings, i, str)) {
/* 413 */         return 2;
/*     */       }
/* 415 */       if (isOilRefinery(buildings, i, str)) {
/* 416 */         return 3;
/*     */       }
/* 418 */       return 0;
/* 419 */     } catch (Exception exception) {
/* 420 */       CFG.exceptionStack(exception);
/* 421 */       return 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isOilRig(BuildingsManager.Buildings paramBuildings, int paramInt, String paramString) {
/* 426 */     if (paramBuildings.RequiredResource == 26 && paramBuildings.ImageID != null && paramInt >= 0 && paramInt < paramBuildings.ImageID.length && paramBuildings.ImageID[paramInt] == 45) {
/* 427 */       return true;
/*     */     }
/* 429 */     return ("oilrig".equals(paramString) || "oil rig".equals(paramString) || paramString.contains("sondaj"));
/*     */   }
/*     */   
/*     */   private static boolean isOilRefinery(BuildingsManager.Buildings paramBuildings, int paramInt, String paramString) {
/* 433 */     if (paramBuildings.RequiredResource == 26 && paramBuildings.ImageID != null && paramInt >= 0 && paramInt < paramBuildings.ImageID.length && paramBuildings.ImageID[paramInt] == 163) {
/* 434 */       return true;
/*     */     }
/* 436 */     return ("oilrefinery".equals(paramString) || "oil refinery".equals(paramString) || paramString.contains("refinery"));
/*     */   }
/*     */   
/*     */   private static String normalize(String paramString) {
/* 440 */     if (paramString == null) {
/* 441 */       return "";
/*     */     }
/* 443 */     String str = paramString.toLowerCase(Locale.ROOT);
/* 444 */     str = str.replace("ı", "i");
/* 445 */     str = str.replace("ğ", "g");
/* 446 */     str = str.replace("ş", "s");
/* 447 */     str = str.replace("ç", "c");
/* 448 */     str = str.replace("ö", "o");
/* 449 */     str = str.replace("ü", "u");
/* 450 */     return str.trim();
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\oil\LeagueOilManager.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */