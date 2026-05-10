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
/*  20 */   private static final String NAVAL_UNITS_DIR = "game/navalunits";
/*  21 */   private static final String DEFAULT_NAVAL_UNITS_FILE = "Gemi.json";
/*  20 */   public static List<Data_UnitTypes> lUnitsTypes = new ArrayList<>();
/*     */   
/*     */   public static int iUnitsTypesSize;
/*  23 */   public static ArrayList<ArrayList<Data_Army>> lArmy = new ArrayList<>();
/*  24 */   public static List<Integer> lArmySize = new ArrayList<>();
/*     */   
/*  26 */   public static List<Image> armyImages = new ArrayList<>();
/*     */   
/*     */   public static final int FIRST_LINE_MIDDLE = 0;
/*     */   
/*     */   public static final int FIRST_LINE_FLANK = 1;
/*     */   
/*     */   public static final int SECOND_LINE = 2;
/*  33 */   public static float averageArmyCost = 0.0F;
/*  34 */   public static List<Integer> armyManagerUnitTypeIDs = new ArrayList<>();
/*  35 */   private static boolean syncedToArmyManager = false;
/*  36 */   private static boolean imagesLoaded = false;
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
/*     */     
/*     */     public int ImageID;
/*     */     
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
/*  74 */       return this.Attack;
/*     */     }
/*     */     
/*     */     public int getDefense() {
/*  78 */       return this.Defense;
/*     */     }
/*     */     
/*     */     public int getAttack(int iCivID) {
/*  82 */       return Math.max(1, this.Attack + (Game.getCiv(iCivID)).civBonuses.UnitsAttack + GameValues.battleTactics.BATTLE_TACTICS_ATTACK[Game.getCiv(iCivID).getBattleTacticsID()]);
/*     */     }
/*     */     
/*     */     public int getDefense(int iCivID) {
/*  86 */       return Math.max(1, this.Defense + (Game.getCiv(iCivID)).civBonuses.UnitsDefense + GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[Game.getCiv(iCivID).getBattleTacticsID()]);
/*     */     }
/*     */   }
/*     */   
/*     */   public static int getRecruitmentCost(int iCivID, int iProvinceID, int iUnitID, int iArmyID) {
/*  91 */     return getRecruitmentCost(iCivID, iProvinceID, iUnitID, iArmyID, getRecruitmentCost_Regiments(iCivID));
/*     */   }
/*     */   
/*     */   public static int getRecruitmentCost_Regiments(int iCivID) {
/*  95 */     return Game.getCiv(iCivID).getArmyRegimentSize() + (Game.getCiv(iCivID)).iArmyRecruitSize_Total;
/*     */   }
/*     */   
/*     */   public static int getRecruitmentCost(int iCivID, int iProvinceID, int iUnitID, int iArmyID, int numOfRegiments) {
/*  99 */     return (int)(((numOfRegiments >= (Game.getCiv(iCivID)).iRegimentsLimit) ? GameValues.army.REGIMENTS_LIMIT_RECRUIT_COST_OVER : 1.0F) * Math.max(1.0F, ((Data_Army)((ArrayList)lArmy.get(iUnitID)).get(iArmyID)).Cost * (1.0F + (((iProvinceID >= 0) ? (Game.getProvince(iProvinceID)).provBonuses.RecruitArmyCostInProvince : 0.0F) + (Game.getCiv(iCivID)).civBonuses.RecruitArmyCost + ((((Data_UnitTypes)lUnitsTypes.get(iUnitID)).Line == 2) ? (Game.getCiv(iCivID)).civBonuses.RecruitArmySecondLineCost : (Game.getCiv(iCivID)).civBonuses.RecruitArmyFirstLineCost)) / 100.0F)));
/*     */   }
/*     */   
/*     */   public static int getRecruitmentTime(int iCivID, int iProvinceID, int iUnitID, int iArmyID) {
/* 103 */     return 
/* 104 */       (int)Math.max(1.0F, ((Data_Army)((ArrayList)lArmy
/* 105 */         .get(iUnitID)).get(iArmyID)).RecruitmentTime * (1.0F + (
/*     */         
/* 107 */         (iProvinceID >= 0) ? (Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_RECRUITMENT_TIME_PER_LVL) : 0.0F) + 
/* 108 */         Game.getCiv(iCivID).getWarWeariness() * GameValues.warWeariness.WW_RECRUITMENT_TIME_PER_POINT + 
/* 109 */         (Game.getCiv(iCivID)).civBonuses.RecruitmentTime / 100.0F));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadUnits() { loaded = false;
/*     */     try {
/* 116 */       FileHandle fileList = FileManager.loadFile("game/navalunits/Units.json");
/* 117 */       if (fileList.exists()) {
/* 118 */         String fileContent = fileList.readString();
/* 119 */         Json json = new Json();
/*     */         
/* 121 */         json.setElementType(ConfigUnitsData.class, "Army", Data_UnitTypes.class);
/* 122 */         ConfigUnitsData data = (ConfigUnitsData)json.fromJson(ConfigUnitsData.class, fileContent);
/*     */         
/* 124 */         for (Object e : data.Army) {
/* 125 */           lUnitsTypes.add((Data_UnitTypes)e);
/*     */         }
/*     */         
/* 128 */         data = null;
/*     */       } else {
/* 130 */         buildUnitTypesFromFolder();
/*     */       } 
/* 132 */     } catch (GdxRuntimeException ex) {
/* 133 */       CFG.exceptionStack((Throwable)ex);
/* 134 */       buildUnitTypesFromFolder();
/*     */     } 
/*     */     
/* 137 */     iUnitsTypesSize = lUnitsTypes.size();
/*     */     
/*     */     try {
/* 140 */       loadArmies();
/* 141 */       syncToArmyManager();
/* 142 */     } catch (Exception ex) {
/* 143 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final void buildUnitTypesFromFolder() {
/* 148 */     try {
/* 149 */       FileHandle navalDir = FileManager.loadFile("game/navalunits");
/* 150 */       if (!navalDir.exists()) {
/*     */         return;
/*     */       }
/* 153 */       FileHandle[] entries = navalDir.list();
/* 154 */       ArrayList<String> files = new ArrayList<>();
/* 155 */       for (int i = 0; i < entries.length; i++) {
/* 156 */         String name = entries[i].name();
/* 157 */         if (!entries[i].isDirectory() && name.endsWith(".json") && !name.equalsIgnoreCase("Units.json")) {
/* 158 */           files.add(name);
/*     */         }
/*     */       } 
/* 161 */       Collections.sort(files, String.CASE_INSENSITIVE_ORDER);
/* 162 */       if (files.remove(DEFAULT_NAVAL_UNITS_FILE)) {
/* 163 */         files.add(0, DEFAULT_NAVAL_UNITS_FILE);
/*     */       }
/* 165 */       for (int j = 0; j < files.size(); j++) {
/* 166 */         Data_UnitTypes unitType = new Data_UnitTypes();
/* 167 */         unitType.File = files.get(j);
/* 168 */         unitType.ID = j;
/* 169 */         unitType.Line = 1;
/* 170 */         lUnitsTypes.add(unitType);
/*     */       } 
/* 172 */     } catch (Exception ex) {
/* 173 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void loadArmies() {
/* 144 */     for (int i = 0; i < iUnitsTypesSize; i++) {
/*     */       try {
/* 146 */         lArmy.add(new ArrayList<>());
/*     */         
/* 148 */         FileHandle fileList = FileManager.loadFile("game/navalunits/" + ((Data_UnitTypes)lUnitsTypes.get(i)).File);
/*     */         
/* 150 */         String fileContent = fileList.readString();
/* 151 */         Json json = new Json();
/*     */         
/* 153 */         json.setElementType(ConfigUnitsData.class, "Army", Data_Army.class);
/* 154 */         ConfigUnitsData data = (ConfigUnitsData)json.fromJson(ConfigUnitsData.class, fileContent);
/*     */         
/* 156 */         for (Object e : data.Army) {
/* 157 */           Data_Army dataArmy = (Data_Army)e;
/* 158 */           dataArmy.MaintenanceCost *= (Game.map.getActiveMap_MapData()).mapData.UnitsMaintenanceCost;
/* 159 */           dataArmy.Cost = (int)(dataArmy.Cost * (Game.map.getActiveMap_MapData()).mapData.UnitsRecruitCost);
/*     */           
/* 161 */           ((ArrayList<Data_Army>)lArmy.get(i)).add(dataArmy);
/*     */         } 
/*     */         
/* 164 */         lArmySize.add(Integer.valueOf(((ArrayList)lArmy.get(i)).size()));
/*     */         
/* 166 */         data = null;
/* 167 */       } catch (GdxRuntimeException ex) {
/* 168 */         CFG.exceptionStack((Throwable)ex);
/*     */       } 
/*     */     } 
/*     */     
/* 172 */     int tempNumOfUnits = 0;
/*     */     
/* 174 */     for (int j = 0; j < iUnitsTypesSize; j++) {
/* 175 */       for (int k = 0; k < ((Integer)lArmySize.get(j)).intValue(); k++) {
/* 176 */         String unitName = ((Data_Army)((ArrayList)lArmy.get(j)).get(k)).Name;
/* 177 */         String localizedName = Game.lang.get(unitName);
/* 178 */         if (localizedName != null && localizedName.length() > 0) {
/* 179 */           ((Data_Army)((ArrayList)lArmy.get(j)).get(k)).Name = localizedName;
/*     */         }
/*     */         
/* 182 */         averageArmyCost += ((Data_Army)((ArrayList)lArmy.get(j)).get(k)).Cost;
/* 183 */         tempNumOfUnits++;
/*     */       } 
/*     */     } 
/*     */     
/* 187 */     if (tempNumOfUnits > 0) averageArmyCost /= tempNumOfUnits; 
/*     */   }
/*     */   
/*     */   public static final void loadArmyImages() {
/* 191 */     int maxImageID = 0;
/* 192 */     for (int i = 0; i < iUnitsTypesSize; i++) {
/* 193 */       for (int j = 0; j < ((Integer)lArmySize.get(i)).intValue(); j++) {
/* 194 */         maxImageID = Math.max(maxImageID, ((Data_Army)((ArrayList)lArmy.get(i)).get(j)).ImageID);
/*     */       }
/*     */     } 
/* 197 */     for (int k = 0; k <= maxImageID; k++) {
/* 198 */       armyImages.add(null);
/*     */     }
/* 200 */     for (int m = 0; m < iUnitsTypesSize; m++) {
/* 201 */       for (int n = 0; n < ((Integer)lArmySize.get(m)).intValue(); n++) {
/* 202 */         int imageID = ((Data_Army)((ArrayList)lArmy.get(m)).get(n)).ImageID;
/* 203 */         if (imageID >= 0 && imageID < armyImages.size() && armyImages.get(imageID) == null) {
/* 204 */           armyImages.set(imageID, loadArmyImageByID(imageID));
/*     */         }
/*     */       } 
/*     */     } 
/* 208 */     Image fallbackImage = getFirstLoadedImage();
/* 209 */     for (int p = 0; p < armyImages.size(); p++) {
/* 210 */       if (armyImages.get(p) == null) {
/* 211 */         armyImages.set(p, fallbackImage);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static final Image loadArmyImageByID(int imageID) {
/* 217 */     String navalPath = NAVAL_UNITS_DIR + "/unitsImages/" + imageID + ".png";
/* 218 */     if (FileManager.loadFile(navalPath).exists()) {
/* 219 */       return new Image(ImageManager.loadTexture_RGB888(navalPath), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */     }
/* 221 */     String unitsPath = "game/units/unitsImages/" + CFG.getRescouresPath_Short() + imageID + ".png";
/* 222 */     if (FileManager.loadFile(unitsPath).exists()) {
/* 223 */       return new Image(ImageManager.loadTexture_RGB888(unitsPath), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */     }
/* 225 */     String unitsPathH = "game/units/unitsImages/" + CFG.getRescouresPath_Short_H() + imageID + ".png";
/* 226 */     if (FileManager.loadFile(unitsPathH).exists()) {
/* 227 */       return new Image(ImageManager.loadTexture_RGB888(unitsPathH), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */     }
/* 229 */     return null;
/*     */   }
/*     */   
/*     */   private static final Image getFirstLoadedImage() {
/* 233 */     for (int i = 0; i < armyImages.size(); i++) {
/* 234 */       if (armyImages.get(i) != null) {
/* 235 */         return (Image)armyImages.get(i);
/*     */       }
/*     */     } 
/* 238 */     return new Image(ImageManager.loadTexture_RGB888("game/units/unitsImages/" + CFG.getRescouresPath_Short() + "0.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */   }
/*     */   
/*     */   public static final void ensureImagesLoaded() {
/* 242 */     ensureLoaded();
/* 243 */     if (!imagesLoaded || armyImages.isEmpty()) {
/*     */       try {
/* 245 */         armyImages.clear();
/* 246 */         loadArmyImages();
/* 247 */         imagesLoaded = true;
/* 248 */       } catch (Exception ex) {
/* 249 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean armyCanBeUpgraded(int iCivID, int unitTypeID, int armyID) {
/* 203 */     if (unitTypeID < 0 || unitTypeID >= lArmySize.size()) {
/* 204 */       return false;
/*     */     }
/* 206 */     if (armyID < 0 || armyID + 1 >= ((Integer)lArmySize.get(unitTypeID)).intValue()) {
/* 207 */       return false;
/*     */     }
/* 209 */     if (unitTypeID >= lArmy.size() || armyID + 1 >= ((ArrayList)lArmy.get(unitTypeID)).size()) {
/* 210 */       return false;
/*     */     }
/* 212 */     try {
/* 213 */       if (Game.getCiv(iCivID).getTechResearched(((Data_Army)((ArrayList)lArmy.get(unitTypeID)).get(armyID + 1)).RequiredTechID)) {
/* 214 */         return true;
/*     */       }
/* 216 */     } catch (Exception ex) {
/* 217 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 220 */     return false;
/*     */   }
/*     */   
/*     */   public static final boolean isMappedNavalUnitType(int armyManagerUnitTypeID) {
/* 224 */     ensureLoaded();
/* 225 */     for (int i = 0; i < armyManagerUnitTypeIDs.size(); i++) {
/* 226 */       if (((Integer)armyManagerUnitTypeIDs.get(i)).intValue() == armyManagerUnitTypeID) {
/* 227 */         return true;
/*     */       }
/*     */     } 
/* 230 */     return false;
/*     */   }
/*     */   
/*     */   public static final boolean isCoastalOrSeaProvince(int provinceID) {
/* 234 */     if (provinceID < 0 || provinceID >= Game.getProvincesSize()) {
/* 235 */       return false;
/*     */     }
/* 237 */     return (Game.getProvince(provinceID).getSeaProvince() || Game.getProvince(provinceID).getNeighboringSeaProvincesSize() > 0);
/*     */   }
/*     */   
/*     */   public static final boolean isNavalArmyDivision(int provinceID, String armyKey) {
/* 241 */     if (provinceID < 0 || armyKey == null || armyKey.length() == 0) {
/* 242 */       return false;
/*     */     }
/* 244 */     try {
/* 245 */       ArmyDivision armyDivision = Game.getProvince(provinceID).getArmy(armyKey);
/* 246 */       if (armyDivision == null) {
/* 247 */         return false;
/*     */       }
/* 249 */       for (int i = 0; i < armyDivision.iArmyRegimentSize; i++) {
/* 250 */         ArmyRegiment regiment = (ArmyRegiment)armyDivision.lArmyRegiment.get(i);
/* 251 */         if (isMappedNavalUnitType(regiment.uID)) {
/* 252 */           return true;
/*     */         }
/*     */       } 
/* 255 */     } catch (Exception ex) {
/* 256 */       CFG.exceptionStack(ex);
/*     */     } 
/* 258 */     return false;
/*     */   }
/*     */   
/*     */   public static int getUpgradeMaxArmyID(int iCivID, int unitTypeID, int armyID) {
/* 224 */     if (unitTypeID < 0 || unitTypeID >= lArmySize.size()) {
/* 225 */       return armyID;
/*     */     }
/* 227 */     for (int i = ((Integer)lArmySize.get(unitTypeID)).intValue() - 1; i >= armyID; i--) {
/* 220 */       if (Game.getCiv(iCivID).getTechResearched(((Data_Army)((ArrayList)lArmy.get(unitTypeID)).get(i)).RequiredTechID)) {
/* 221 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 225 */     return armyID;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean loaded = false;
/*     */   
/*     */   public static final void ensureLoaded() {
/* 262 */     if (!loaded || lUnitsTypes.isEmpty() || lArmy.isEmpty()) reloadUnits(); 
/*     */   }
/*     */   
/*     */   public static final void reloadUnits() {
/* 266 */     lUnitsTypes.clear();
/* 267 */     lArmy.clear();
/* 268 */     lArmySize.clear();
/* 269 */     armyImages.clear();
/* 270 */     averageArmyCost = 0.0F;
/* 271 */     iUnitsTypesSize = 0;
/* 272 */     imagesLoaded = false;
/* 273 */     loadUnits();
/* 274 */     loaded = true;
/*     */   }
/*     */   
/*     */   public static final int getArmyManagerUnitTypeID(int unitTypeID) {
/* 278 */     ensureLoaded();
/* 279 */     if (unitTypeID < 0 || unitTypeID >= armyManagerUnitTypeIDs.size()) return unitTypeID; 
/* 280 */     return ((Integer)armyManagerUnitTypeIDs.get(unitTypeID)).intValue();
/*     */   }
/*     */   
/*     */   public static final boolean isUnitBestForCiv(int civID, int unitTypeID, int armyID) {
/* 284 */     ensureLoaded();
/*     */     try {
/* 286 */       if (Game.getCiv(civID).isUnitBest(getArmyManagerUnitTypeID(unitTypeID), armyID)) return true; 
/* 287 */     } catch (Exception exception) {}
/* 288 */     return (armyID == getBestResearchedArmyIDForCiv(civID, unitTypeID));
/*     */   }
/*     */   
/*     */   public static final boolean isUnitResearchedForCiv(int civID, int unitTypeID, int armyID) {
/* 292 */     ensureLoaded();
/* 293 */     if (!isValidUnit(unitTypeID, armyID)) return false; 
/*     */     try {
/* 295 */       if (Game.getCiv(civID).isUnitResearched(getArmyManagerUnitTypeID(unitTypeID), armyID)) return true; 
/* 296 */     } catch (Exception exception) {}
/* 297 */     return isRequiredTechResearched(civID, ((Data_Army)((ArrayList)lArmy.get(unitTypeID)).get(armyID)).RequiredTechID);
/*     */   }
/*     */   
/*     */   public static final boolean shouldDisplayUnitForCiv(int civID, int unitTypeID, int armyID) {
/* 301 */     ensureLoaded();
/* 302 */     if (!isUnitResearchedForCiv(civID, unitTypeID, armyID)) return false; 
/* 303 */     if (((ArrayList)lArmy.get(unitTypeID)).size() == 1) return true; 
/*     */     try {
/* 305 */       return isUnitBestForCiv(civID, unitTypeID, armyID);
/* 306 */     } catch (Exception ex) {
/* 307 */       return true;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isValidUnit(int unitTypeID, int armyID) {
/* 312 */     return (unitTypeID >= 0 && unitTypeID < lArmy.size() && armyID >= 0 && armyID < ((ArrayList)lArmy.get(unitTypeID)).size());
/*     */   }
/*     */   
/*     */   private static boolean isRequiredTechResearched(int civID, int techID) {
/* 316 */     if (techID < 0) return true; 
/*     */     try {
/* 318 */       return Game.getCiv(civID).getTechResearched(techID);
/* 319 */     } catch (Exception exception) {
/* 320 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static int getBestResearchedArmyIDForCiv(int civID, int unitTypeID) {
/* 325 */     if (unitTypeID < 0 || unitTypeID >= lArmy.size()) return -1; 
/* 326 */     int bestID = -1;
/* 327 */     int bestScore = -2147483648;
/* 328 */     for (int i = 0; i < ((ArrayList)lArmy.get(unitTypeID)).size(); i++) {
/* 329 */       if (isUnitResearchedForCiv(civID, unitTypeID, i)) {
/* 330 */         Data_Army unit = (Data_Army)((ArrayList)lArmy.get(unitTypeID)).get(i);
/* 331 */         int score = unit.UnitLevel * 100000 + unit.getAttack() * 100 + unit.getDefense();
/* 332 */         if (score >= bestScore) {
/* 333 */           bestScore = score;
/* 334 */           bestID = i;
/*     */         } 
/*     */       } 
/*     */     } 
/* 338 */     return bestID;
/*     */   }
/*     */   
/*     */   private static final void syncToArmyManager() { if (syncedToArmyManager && !armyManagerUnitTypeIDs.isEmpty()) return; if (!armyManagerUnitTypeIDs.isEmpty()) return; Json mapper = new Json(); for (int i = 0; i < iUnitsTypesSize; i++) { ArmyManager.Data_UnitTypes unitType = new ArmyManager.Data_UnitTypes(); unitType.File = ((Data_UnitTypes)lUnitsTypes.get(i)).File; unitType.ID = ((Data_UnitTypes)lUnitsTypes.get(i)).ID; unitType.Line = ((Data_UnitTypes)lUnitsTypes.get(i)).Line; ArmyManager.lUnitsTypes.add(unitType); ArmyManager.lArmy.add(new ArrayList<>()); int mappedUnitTypeID = ArmyManager.lUnitsTypes.size() - 1; armyManagerUnitTypeIDs.add(Integer.valueOf(mappedUnitTypeID)); for (int j = 0; j < ((ArrayList)lArmy.get(i)).size(); j++) { Data_Army navalArmy = (Data_Army)((ArrayList)lArmy.get(i)).get(j); ArmyManager.Data_Army armyData = (ArmyManager.Data_Army)mapper.fromJson(ArmyManager.Data_Army.class, mapper.toJson(navalArmy)); ((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(mappedUnitTypeID)).add(armyData); } ArmyManager.lArmySize.add(Integer.valueOf(((ArrayList)ArmyManager.lArmy.get(mappedUnitTypeID)).size())); } ArmyManager.iUnitsTypesSize = ArmyManager.lUnitsTypes.size(); syncedToArmyManager = true; } public static final int upgradeAllArmies(int iCivID) {
/* 231 */     int out = 0;
/*     */     
/* 233 */     for (int i = 0; i < (Game.getCiv(iCivID)).iArmyPositionSize; i++) {
/* 234 */       int nProvinceID = Game.getCiv(iCivID).getArmyPosition(i);
/*     */       
/* 236 */       if (nProvinceID >= 0) {
/* 237 */         for (int j = Game.getProvince(nProvinceID).getArmySize() - 1; j >= 0; j--) {
/* 238 */           if ((Game.getProvince(nProvinceID).getArmy(j)).civID == iCivID) {
/* 239 */             for (int k = (Game.getProvince(nProvinceID).getArmy(j)).iArmyRegimentSize - 1; k >= 0; k--) {
/* 240 */               if (armyCanBeUpgraded(iCivID, ((ArmyRegiment)(Game.getProvince(nProvinceID).getArmy(j)).lArmyRegiment.get(k)).uID, ((ArmyRegiment)(Game.getProvince(nProvinceID).getArmy(j)).lArmyRegiment.get(k)).aID)) {
/* 241 */                 int maxUpgrade = getUpgradeMaxArmyID(iCivID, ((ArmyRegiment)(Game.getProvince(nProvinceID).getArmy(j)).lArmyRegiment.get(k)).uID, ((ArmyRegiment)(Game.getProvince(nProvinceID).getArmy(j)).lArmyRegiment.get(k)).aID);
/*     */                 
/* 243 */                 if (((ArmyRegiment)(Game.getProvince(nProvinceID).getArmy(j)).lArmyRegiment.get(k)).aID < maxUpgrade) {
/* 244 */                   ((ArmyRegiment)(Game.getProvince(nProvinceID).getArmy(j)).lArmyRegiment.get(k)).aID = maxUpgrade;
/*     */                   
/* 246 */                   (Game.getCiv(iCivID)).fGold -= getUpgradeRegimentCost(iCivID);
/* 247 */                   out++;
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 256 */     return out;
/*     */   }
/*     */   
/*     */   public static final void upgradeDivisionArmy(int iCivID, int unitTypeID, int armyID, int iProvinceID, int iArmyID) {
/* 260 */     if (iCivID == (Game.getProvince(iProvinceID).getArmy(iArmyID)).civID) {
/* 261 */       int maxUpgrade = getUpgradeMaxArmyID(iCivID, unitTypeID, armyID);
/*     */       
/* 263 */       for (int i = (Game.getProvince(iProvinceID).getArmy(iArmyID)).iArmyRegimentSize - 1; i >= 0; i--) {
/* 264 */         if (((ArmyRegiment)(Game.getProvince(iProvinceID).getArmy(iArmyID)).lArmyRegiment.get(i)).uID == unitTypeID && 
/* 265 */           ((ArmyRegiment)(Game.getProvince(iProvinceID).getArmy(iArmyID)).lArmyRegiment.get(i)).aID < maxUpgrade) {
/* 266 */           ((ArmyRegiment)(Game.getProvince(iProvinceID).getArmy(iArmyID)).lArmyRegiment.get(i)).aID = maxUpgrade;
/*     */           
/* 268 */           (Game.getCiv(iCivID)).fGold -= getUpgradeRegimentCost(iCivID);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static float getUpgradeRegimentCost(int iCivID) {
/* 276 */     return GameValues.army.UPGRADE_REGIMENT_COST;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getRegimentsAvailableToUpgrade(int iCivID) {
/* 290 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\army\ArmyManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
