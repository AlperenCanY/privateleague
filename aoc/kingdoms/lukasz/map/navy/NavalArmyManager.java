/*     */ package aoc.kingdoms.lukasz.map.navy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NavalArmyManager
/*     */ {
/*     */   private static final String NAVAL_UNITS_DIR = "game/navalunits";
/*     */   private static final String DEFAULT_NAVAL_UNITS_FILE = "Gemi.json";
/*  26 */   public static List<Data_UnitTypes> lUnitsTypes = new ArrayList<>();
/*     */   
/*     */   public static int iUnitsTypesSize;
/*  29 */   public static ArrayList<ArrayList<Data_Army>> lArmy = new ArrayList<>();
/*  30 */   public static List<Integer> lArmySize = new ArrayList<>();
/*     */   
/*  32 */   public static List<Image> armyImages = new ArrayList<>();
/*     */   
/*     */   public static final int FIRST_LINE_MIDDLE = 0;
/*     */   
/*     */   public static final int FIRST_LINE_FLANK = 1;
/*     */   
/*     */   public static final int SECOND_LINE = 2;
/*  39 */   public static float averageArmyCost = 0.0F;
/*  40 */   public static List<Integer> armyManagerUnitTypeIDs = new ArrayList<>();
/*     */   
/*     */   private static boolean syncedToArmyManager = false;
/*     */   
/*     */   private static boolean imagesLoaded = false;
/*     */ 
/*     */   
/*     */   public static class ConfigUnitsData
/*     */   {
/*     */     public String Age_of_History;
/*     */     
/*     */     public ArrayList Army;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Data_UnitTypes
/*     */   {
/*     */     public String File;
/*     */     
/*     */     public int ID;
/*     */     
/*     */     public int Line;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Data_Army
/*     */   {
/*     */     public String Name;
/*     */     public int ImageID;
/*     */     public int UnitLevel;
/*     */     private int Attack;
/*     */     private int Defense;
/*     */     public float MovementSpeed;
/*     */     public int AttackRange;
/*     */     public float SiegeProgress;
/*     */     public int RequiredTechID;
/*     */     public int Cost;
/*     */     public float MaintenanceCost;
/*     */     public int RecruitmentTime;
/*     */     public boolean isSettler = false;
/*     */     public boolean SiegeUnit = false;
/*     */     
/*     */     public int getAttack() {
/*  83 */       return this.Attack;
/*     */     }
/*     */     
/*     */     public int getDefense() {
/*  87 */       return this.Defense;
/*     */     }
/*     */     
/*     */     public int getAttack(int param1Int) {
/*  91 */       return Math.max(1, this.Attack + (Game.getCiv(param1Int)).civBonuses.UnitsAttack + GameValues.battleTactics.BATTLE_TACTICS_ATTACK[Game.getCiv(param1Int).getBattleTacticsID()]);
/*     */     }
/*     */     
/*     */     public int getDefense(int param1Int) {
/*  95 */       return Math.max(1, this.Defense + (Game.getCiv(param1Int)).civBonuses.UnitsDefense + GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[Game.getCiv(param1Int).getBattleTacticsID()]);
/*     */     }
/*     */   }
/*     */   
/*     */   public static int getRecruitmentCost(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/* 100 */     return getRecruitmentCost(paramInt1, paramInt2, paramInt3, paramInt4, getRecruitmentCost_Regiments(paramInt1));
/*     */   }
/*     */   
/*     */   public static int getRecruitmentCost_Regiments(int paramInt) {
/* 104 */     return Game.getCiv(paramInt).getArmyRegimentSize() + (Game.getCiv(paramInt)).iArmyRecruitSize_Total;
/*     */   }
/*     */   
/*     */   public static int getRecruitmentCost(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
/* 108 */     return (int)(((paramInt5 >= (Game.getCiv(paramInt1)).iRegimentsLimit) ? GameValues.army.REGIMENTS_LIMIT_RECRUIT_COST_OVER : 1.0F) * Math.max(1.0F, ((Data_Army)((ArrayList)lArmy.get(paramInt3)).get(paramInt4)).Cost * (1.0F + (((paramInt2 >= 0) ? (Game.getProvince(paramInt2)).provBonuses.RecruitArmyCostInProvince : 0.0F) + (Game.getCiv(paramInt1)).civBonuses.RecruitArmyCost + ((((Data_UnitTypes)lUnitsTypes.get(paramInt3)).Line == 2) ? (Game.getCiv(paramInt1)).civBonuses.RecruitArmySecondLineCost : (Game.getCiv(paramInt1)).civBonuses.RecruitArmyFirstLineCost)) / 100.0F)));
/*     */   }
/*     */   
/*     */   public static int getRecruitmentTime(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
/* 112 */     return 
/* 113 */       (int)Math.max(1.0F, ((Data_Army)((ArrayList)lArmy
/* 114 */         .get(paramInt3)).get(paramInt4)).RecruitmentTime * (1.0F + (
/*     */         
/* 116 */         (paramInt2 >= 0) ? (Game.getProvince(paramInt2).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_RECRUITMENT_TIME_PER_LVL) : 0.0F) + 
/* 117 */         Game.getCiv(paramInt1).getWarWeariness() * GameValues.warWeariness.WW_RECRUITMENT_TIME_PER_POINT + 
/* 118 */         (Game.getCiv(paramInt1)).civBonuses.RecruitmentTime / 100.0F));
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void loadUnits() {
/* 123 */     loaded = false;
/*     */     try {
/* 125 */       FileHandle fileHandle = FileManager.loadFile("game/navalunits/Units.json");
/* 126 */       if (fileHandle.exists()) {
/* 127 */         String str = fileHandle.readString();
/* 128 */         Json json = new Json();
/*     */         
/* 130 */         json.setElementType(ConfigUnitsData.class, "Army", Data_UnitTypes.class);
/* 131 */         ConfigUnitsData configUnitsData = (ConfigUnitsData)json.fromJson(ConfigUnitsData.class, str);
/*     */         
/* 133 */         for (Data_UnitTypes data_UnitTypes : configUnitsData.Army) {
/* 134 */           lUnitsTypes.add(data_UnitTypes);
/*     */         }
/*     */         
/* 137 */         configUnitsData = null;
/*     */       } else {
/* 139 */         buildUnitTypesFromFolder();
/*     */       } 
/* 141 */     } catch (GdxRuntimeException gdxRuntimeException) {
/* 142 */       CFG.exceptionStack((Throwable)gdxRuntimeException);
/* 143 */       buildUnitTypesFromFolder();
/*     */     } 
/*     */     
/* 146 */     iUnitsTypesSize = lUnitsTypes.size();
/*     */     
/*     */     try {
/* 149 */       loadArmies();
/* 150 */       syncToArmyManager();
/* 151 */     } catch (Exception exception) {
/* 152 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void buildUnitTypesFromFolder() {
/*     */     try {
/* 158 */       FileHandle fileHandle = FileManager.loadFile("game/navalunits");
/* 159 */       if (!fileHandle.exists()) {
/*     */         return;
/*     */       }
/* 162 */       FileHandle[] arrayOfFileHandle = fileHandle.list();
/* 163 */       ArrayList<String> arrayList = new ArrayList(); byte b;
/* 164 */       for (b = 0; b < arrayOfFileHandle.length; b++) {
/* 165 */         String str = arrayOfFileHandle[b].name();
/* 166 */         if (!arrayOfFileHandle[b].isDirectory() && str.endsWith(".json") && !str.equalsIgnoreCase("Units.json")) {
/* 167 */           arrayList.add(str);
/*     */         }
/*     */       } 
/* 170 */       Collections.sort(arrayList, String.CASE_INSENSITIVE_ORDER);
/* 171 */       if (arrayList.remove("Gemi.json")) {
/* 172 */         arrayList.add(0, "Gemi.json");
/*     */       }
/* 174 */       for (b = 0; b < arrayList.size(); b++) {
/* 175 */         Data_UnitTypes data_UnitTypes = new Data_UnitTypes();
/* 176 */         data_UnitTypes.File = arrayList.get(b);
/* 177 */         data_UnitTypes.ID = b;
/* 178 */         data_UnitTypes.Line = 1;
/* 179 */         lUnitsTypes.add(data_UnitTypes);
/*     */       } 
/* 181 */     } catch (Exception exception) {
/* 182 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */   public static final void loadArmies() {
/*     */     byte b1;
/* 187 */     for (b1 = 0; b1 < iUnitsTypesSize; b1++) {
/*     */       try {
/* 189 */         lArmy.add(new ArrayList<>());
/*     */         
/* 191 */         FileHandle fileHandle = FileManager.loadFile("game/navalunits/" + ((Data_UnitTypes)lUnitsTypes.get(b1)).File);
/*     */         
/* 193 */         String str = fileHandle.readString();
/* 194 */         Json json = new Json();
/*     */         
/* 196 */         json.setElementType(ConfigUnitsData.class, "Army", Data_Army.class);
/* 197 */         ConfigUnitsData configUnitsData = (ConfigUnitsData)json.fromJson(ConfigUnitsData.class, str);
/*     */         
/* 199 */         for (Data_Army data_Army1 : configUnitsData.Army) {
/* 200 */           Data_Army data_Army2 = data_Army1;
/* 201 */           data_Army2.MaintenanceCost *= (Game.map.getActiveMap_MapData()).mapData.UnitsMaintenanceCost;
/* 202 */           data_Army2.Cost = (int)(data_Army2.Cost * (Game.map.getActiveMap_MapData()).mapData.UnitsRecruitCost);
/*     */           
/* 204 */           ((ArrayList<Data_Army>)lArmy.get(b1)).add(data_Army2);
/*     */         } 
/*     */         
/* 207 */         lArmySize.add(Integer.valueOf(((ArrayList)lArmy.get(b1)).size()));
/*     */         
/* 209 */         configUnitsData = null;
/* 210 */       } catch (GdxRuntimeException gdxRuntimeException) {
/* 211 */         CFG.exceptionStack((Throwable)gdxRuntimeException);
/*     */       } 
/*     */     } 
/*     */     
/* 215 */     b1 = 0;
/*     */     
/* 217 */     for (byte b2 = 0; b2 < iUnitsTypesSize; b2++) {
/* 218 */       for (byte b = 0; b < ((Integer)lArmySize.get(b2)).intValue(); b++) {
/* 219 */         String str1 = ((Data_Army)((ArrayList)lArmy.get(b2)).get(b)).Name;
/* 220 */         String str2 = Game.lang.get(str1);
/* 221 */         if (str2 != null && str2.length() > 0) {
/* 222 */           ((Data_Army)((ArrayList)lArmy.get(b2)).get(b)).Name = str2;
/*     */         }
/*     */         
/* 225 */         averageArmyCost += ((Data_Army)((ArrayList)lArmy.get(b2)).get(b)).Cost;
/* 226 */         b1++;
/*     */       } 
/*     */     } 
/*     */     
/* 230 */     if (b1 > 0) averageArmyCost /= b1; 
/*     */   }
/*     */   
/*     */   public static final void loadArmyImages() {
/* 234 */     int i = 0; byte b1;
/* 235 */     for (b1 = 0; b1 < iUnitsTypesSize; b1++) {
/* 236 */       for (byte b = 0; b < ((Integer)lArmySize.get(b1)).intValue(); b++) {
/* 237 */         i = Math.max(i, ((Data_Army)((ArrayList)lArmy.get(b1)).get(b)).ImageID);
/*     */       }
/*     */     } 
/* 240 */     for (b1 = 0; b1 <= i; b1++) {
/* 241 */       armyImages.add(null);
/*     */     }
/* 243 */     for (b1 = 0; b1 < iUnitsTypesSize; b1++) {
/* 244 */       for (byte b = 0; b < ((Integer)lArmySize.get(b1)).intValue(); b++) {
/* 245 */         int j = ((Data_Army)((ArrayList)lArmy.get(b1)).get(b)).ImageID;
/* 246 */         if (j >= 0 && j < armyImages.size() && armyImages.get(j) == null) {
/* 247 */           armyImages.set(j, loadArmyImageByID(j));
/*     */         }
/*     */       } 
/*     */     } 
/* 251 */     Image image = getFirstLoadedImage();
/* 252 */     for (byte b2 = 0; b2 < armyImages.size(); b2++) {
/* 253 */       if (armyImages.get(b2) == null) {
/* 254 */         armyImages.set(b2, image);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final Image loadArmyImageByID(int paramInt) {
/* 260 */     String str1 = "game/navalunits/unitsImages/" + paramInt + ".png";
/* 261 */     if (FileManager.loadFile(str1).exists()) {
/* 262 */       return new Image(ImageManager.loadTexture_RGB888(str1), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */     }
/* 264 */     String str2 = "game/units/unitsImages/" + CFG.getRescouresPath_Short() + paramInt + ".png";
/* 265 */     if (FileManager.loadFile(str2).exists()) {
/* 266 */       return new Image(ImageManager.loadTexture_RGB888(str2), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */     }
/* 268 */     String str3 = "game/units/unitsImages/" + CFG.getRescouresPath_Short_H() + paramInt + ".png";
/* 269 */     if (FileManager.loadFile(str3).exists()) {
/* 270 */       return new Image(ImageManager.loadTexture_RGB888(str3), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */     }
/* 272 */     return null;
/*     */   }
/*     */   
/*     */   private static final Image getFirstLoadedImage() {
/* 276 */     for (byte b = 0; b < armyImages.size(); b++) {
/* 277 */       if (armyImages.get(b) != null) {
/* 278 */         return armyImages.get(b);
/*     */       }
/*     */     } 
/* 281 */     return new Image(ImageManager.loadTexture_RGB888("game/units/unitsImages/" + CFG.getRescouresPath_Short() + "0.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */   }
/*     */   
/*     */   public static final void ensureImagesLoaded() {
/* 285 */     ensureLoaded();
/* 286 */     if (!imagesLoaded || armyImages.isEmpty()) {
/*     */       try {
/* 288 */         armyImages.clear();
/* 289 */         loadArmyImages();
/* 290 */         imagesLoaded = true;
/* 291 */       } catch (Exception exception) {
/* 292 */         CFG.exceptionStack(exception);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean armyCanBeUpgraded(int paramInt1, int paramInt2, int paramInt3) {
/* 300 */     if (paramInt2 < 0 || paramInt2 >= lArmySize.size()) {
/* 301 */       return false;
/*     */     }
/* 303 */     if (paramInt3 < 0 || paramInt3 + 1 >= ((Integer)lArmySize.get(paramInt2)).intValue()) {
/* 304 */       return false;
/*     */     }
/* 306 */     if (paramInt2 >= lArmy.size() || paramInt3 + 1 >= ((ArrayList)lArmy.get(paramInt2)).size()) {
/* 307 */       return false;
/*     */     }
/*     */     try {
/* 310 */       if (Game.getCiv(paramInt1).getTechResearched(((Data_Army)((ArrayList)lArmy.get(paramInt2)).get(paramInt3 + 1)).RequiredTechID)) {
/* 311 */         return true;
/*     */       }
/* 313 */     } catch (Exception exception) {
/* 314 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 317 */     return false;
/*     */   }
/*     */   
/*     */   public static final boolean isMappedNavalUnitType(int paramInt) {
/* 321 */     ensureLoaded();
/* 322 */     for (byte b = 0; b < armyManagerUnitTypeIDs.size(); b++) {
/* 323 */       if (((Integer)armyManagerUnitTypeIDs.get(b)).intValue() == paramInt) {
/* 324 */         return true;
/*     */       }
/*     */     } 
/* 327 */     return false;
/*     */   }
/*     */   
/*     */   public static final boolean isCoastalOrSeaProvince(int paramInt) {
/* 331 */     if (paramInt < 0 || paramInt >= Game.getProvincesSize()) {
/* 332 */       return false;
/*     */     }
/* 334 */     return (Game.getProvince(paramInt).getSeaProvince() || Game.getProvince(paramInt).getNeighboringSeaProvincesSize() > 0);
/*     */   }
/*     */   
/*     */   public static final boolean isNavalArmyDivision(int paramInt, String paramString) {
/* 338 */     if (paramInt < 0 || paramString == null || paramString.length() == 0) {
/* 339 */       return false;
/*     */     }
/*     */     try {
/* 342 */       ArmyDivision armyDivision = Game.getProvince(paramInt).getArmy(paramString);
/* 343 */       if (armyDivision == null) {
/* 344 */         return false;
/*     */       }
/* 346 */       for (byte b = 0; b < armyDivision.iArmyRegimentSize; b++) {
/* 347 */         ArmyRegiment armyRegiment = armyDivision.lArmyRegiment.get(b);
/* 348 */         if (isMappedNavalUnitType(armyRegiment.uID)) {
/* 349 */           return true;
/*     */         }
/*     */       } 
/* 352 */     } catch (Exception exception) {
/* 353 */       CFG.exceptionStack(exception);
/*     */     } 
/* 355 */     return false;
/*     */   }
/*     */   
/*     */   public static int getUpgradeMaxArmyID(int paramInt1, int paramInt2, int paramInt3) {
/* 359 */     if (paramInt2 < 0 || paramInt2 >= lArmySize.size()) {
/* 360 */       return paramInt3;
/*     */     }
/* 362 */     for (int i = ((Integer)lArmySize.get(paramInt2)).intValue() - 1; i >= paramInt3; i--) {
/* 363 */       if (Game.getCiv(paramInt1).getTechResearched(((Data_Army)((ArrayList)lArmy.get(paramInt2)).get(i)).RequiredTechID)) {
/* 364 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 368 */     return paramInt3;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean loaded = false;
/*     */ 
/*     */   
/*     */   public static final void ensureLoaded() {
/* 376 */     if (!loaded || lUnitsTypes.isEmpty() || lArmy.isEmpty()) reloadUnits(); 
/*     */   }
/*     */   
/*     */   public static final void reloadUnits() {
/* 380 */     lUnitsTypes.clear();
/* 381 */     lArmy.clear();
/* 382 */     lArmySize.clear();
/* 383 */     armyImages.clear();
/* 384 */     averageArmyCost = 0.0F;
/* 385 */     iUnitsTypesSize = 0;
/* 386 */     imagesLoaded = false;
/* 387 */     loadUnits();
/* 388 */     loaded = true;
/*     */   }
/*     */   
/*     */   public static final int getArmyManagerUnitTypeID(int paramInt) {
/* 392 */     ensureLoaded();
/* 393 */     if (paramInt < 0 || paramInt >= armyManagerUnitTypeIDs.size()) return paramInt; 
/* 394 */     return ((Integer)armyManagerUnitTypeIDs.get(paramInt)).intValue();
/*     */   }
/*     */   
/*     */   public static final boolean isUnitBestForCiv(int paramInt1, int paramInt2, int paramInt3) {
/* 398 */     ensureLoaded();
/*     */     try {
/* 400 */       if (Game.getCiv(paramInt1).isUnitBest(getArmyManagerUnitTypeID(paramInt2), paramInt3)) return true; 
/* 401 */     } catch (Exception exception) {}
/* 402 */     return (paramInt3 == getBestResearchedArmyIDForCiv(paramInt1, paramInt2));
/*     */   }
/*     */   
/*     */   public static final boolean isUnitResearchedForCiv(int paramInt1, int paramInt2, int paramInt3) {
/* 406 */     ensureLoaded();
/* 407 */     if (!isValidUnit(paramInt2, paramInt3)) return false; 
/*     */     try {
/* 409 */       if (Game.getCiv(paramInt1).isUnitResearched(getArmyManagerUnitTypeID(paramInt2), paramInt3)) return true; 
/* 410 */     } catch (Exception exception) {}
/* 411 */     return isRequiredTechResearched(paramInt1, ((Data_Army)((ArrayList)lArmy.get(paramInt2)).get(paramInt3)).RequiredTechID);
/*     */   }
/*     */   
/*     */   public static final boolean shouldDisplayUnitForCiv(int paramInt1, int paramInt2, int paramInt3) {
/* 415 */     ensureLoaded();
/* 416 */     if (!isUnitResearchedForCiv(paramInt1, paramInt2, paramInt3)) return false; 
/* 417 */     if (((ArrayList)lArmy.get(paramInt2)).size() == 1) return true; 
/*     */     try {
/* 419 */       return isUnitBestForCiv(paramInt1, paramInt2, paramInt3);
/* 420 */     } catch (Exception exception) {
/* 421 */       return true;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isValidUnit(int paramInt1, int paramInt2) {
/* 426 */     return (paramInt1 >= 0 && paramInt1 < lArmy.size() && paramInt2 >= 0 && paramInt2 < ((ArrayList)lArmy.get(paramInt1)).size());
/*     */   }
/*     */   
/*     */   private static boolean isRequiredTechResearched(int paramInt1, int paramInt2) {
/* 430 */     if (paramInt2 < 0) return true; 
/*     */     try {
/* 432 */       return Game.getCiv(paramInt1).getTechResearched(paramInt2);
/* 433 */     } catch (Exception exception) {
/* 434 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static int getBestResearchedArmyIDForCiv(int paramInt1, int paramInt2) {
/* 439 */     if (paramInt2 < 0 || paramInt2 >= lArmy.size()) return -1; 
/* 440 */     byte b = -1;
/* 441 */     int i = Integer.MIN_VALUE;
/* 442 */     for (byte b1 = 0; b1 < ((ArrayList)lArmy.get(paramInt2)).size(); b1++) {
/* 443 */       if (isUnitResearchedForCiv(paramInt1, paramInt2, b1)) {
/* 444 */         Data_Army data_Army = ((ArrayList<Data_Army>)lArmy.get(paramInt2)).get(b1);
/* 445 */         int j = data_Army.UnitLevel * 100000 + data_Army.getAttack() * 100 + data_Army.getDefense();
/* 446 */         if (j >= i) {
/* 447 */           i = j;
/* 448 */           b = b1;
/*     */         } 
/*     */       } 
/*     */     } 
/* 452 */     return b;
/*     */   }
/*     */   
/* 455 */   private static final void syncToArmyManager() { if (syncedToArmyManager && !armyManagerUnitTypeIDs.isEmpty()) return;  if (!armyManagerUnitTypeIDs.isEmpty()) return;  Json json; byte b; for (json = new Json(), b = 0; b < iUnitsTypesSize; ) { ArmyManager.Data_UnitTypes data_UnitTypes = new ArmyManager.Data_UnitTypes(); data_UnitTypes.File = ((Data_UnitTypes)lUnitsTypes.get(b)).File; data_UnitTypes.ID = ((Data_UnitTypes)lUnitsTypes.get(b)).ID; data_UnitTypes.Line = ((Data_UnitTypes)lUnitsTypes.get(b)).Line; ArmyManager.lUnitsTypes.add(data_UnitTypes); ArmyManager.lArmy.add(new ArrayList()); int i = ArmyManager.lUnitsTypes.size() - 1; armyManagerUnitTypeIDs.add(Integer.valueOf(i)); for (byte b1 = 0; b1 < ((ArrayList)lArmy.get(b)).size(); ) { Data_Army data_Army = ((ArrayList<Data_Army>)lArmy.get(b)).get(b1); ArmyManager.Data_Army data_Army1 = (ArmyManager.Data_Army)json.fromJson(ArmyManager.Data_Army.class, json.toJson(data_Army)); ((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(i)).add(data_Army1); b1++; }  ArmyManager.lArmySize.add(Integer.valueOf(((ArrayList)ArmyManager.lArmy.get(i)).size())); b++; }  ArmyManager.iUnitsTypesSize = ArmyManager.lUnitsTypes.size(); syncedToArmyManager = true; } public static final int upgradeAllArmies(int paramInt) {
/* 456 */     byte b1 = 0;
/*     */     
/* 458 */     for (byte b2 = 0; b2 < (Game.getCiv(paramInt)).iArmyPositionSize; b2++) {
/* 459 */       int i = Game.getCiv(paramInt).getArmyPosition(b2);
/*     */       
/* 461 */       if (i >= 0) {
/* 462 */         for (int j = Game.getProvince(i).getArmySize() - 1; j >= 0; j--) {
/* 463 */           if ((Game.getProvince(i).getArmy(j)).civID == paramInt) {
/* 464 */             for (int k = (Game.getProvince(i).getArmy(j)).iArmyRegimentSize - 1; k >= 0; k--) {
/* 465 */               if (armyCanBeUpgraded(paramInt, ((ArmyRegiment)(Game.getProvince(i).getArmy(j)).lArmyRegiment.get(k)).uID, ((ArmyRegiment)(Game.getProvince(i).getArmy(j)).lArmyRegiment.get(k)).aID)) {
/* 466 */                 int m = getUpgradeMaxArmyID(paramInt, ((ArmyRegiment)(Game.getProvince(i).getArmy(j)).lArmyRegiment.get(k)).uID, ((ArmyRegiment)(Game.getProvince(i).getArmy(j)).lArmyRegiment.get(k)).aID);
/*     */                 
/* 468 */                 if (((ArmyRegiment)(Game.getProvince(i).getArmy(j)).lArmyRegiment.get(k)).aID < m) {
/* 469 */                   ((ArmyRegiment)(Game.getProvince(i).getArmy(j)).lArmyRegiment.get(k)).aID = m;
/*     */                   
/* 471 */                   (Game.getCiv(paramInt)).fGold -= getUpgradeRegimentCost(paramInt);
/* 472 */                   b1++;
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 481 */     return b1;
/*     */   }
/*     */   
/*     */   public static final void upgradeDivisionArmy(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
/* 485 */     if (paramInt1 == (Game.getProvince(paramInt4).getArmy(paramInt5)).civID) {
/* 486 */       int i = getUpgradeMaxArmyID(paramInt1, paramInt2, paramInt3);
/*     */       
/* 488 */       for (int j = (Game.getProvince(paramInt4).getArmy(paramInt5)).iArmyRegimentSize - 1; j >= 0; j--) {
/* 489 */         if (((ArmyRegiment)(Game.getProvince(paramInt4).getArmy(paramInt5)).lArmyRegiment.get(j)).uID == paramInt2 && 
/* 490 */           ((ArmyRegiment)(Game.getProvince(paramInt4).getArmy(paramInt5)).lArmyRegiment.get(j)).aID < i) {
/* 491 */           ((ArmyRegiment)(Game.getProvince(paramInt4).getArmy(paramInt5)).lArmyRegiment.get(j)).aID = i;
/*     */           
/* 493 */           (Game.getCiv(paramInt1)).fGold -= getUpgradeRegimentCost(paramInt1);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static float getUpgradeRegimentCost(int paramInt) {
/* 501 */     return GameValues.army.UPGRADE_REGIMENT_COST;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getRegimentsAvailableToUpgrade(int paramInt) {
/* 507 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\navy\NavalArmyManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */