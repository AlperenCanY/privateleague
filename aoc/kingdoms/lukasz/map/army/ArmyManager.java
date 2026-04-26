/*     */ package aoc.kingdoms.lukasz.map.army;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArmyManager
/*     */ {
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
/*     */   public static final void loadUnits() {
/*     */     try {
/* 116 */       FileHandle fileList = FileManager.loadFile("game/units/Units.json");
/*     */       
/* 118 */       String fileContent = fileList.readString();
/* 119 */       Json json = new Json();
/*     */       
/* 121 */       json.setElementType(ConfigUnitsData.class, "Army", Data_UnitTypes.class);
/* 122 */       ConfigUnitsData data = (ConfigUnitsData)json.fromJson(ConfigUnitsData.class, fileContent);
/*     */       
/* 124 */       for (Object e : data.Army) {
/* 125 */         lUnitsTypes.add((Data_UnitTypes)e);
/*     */       }
/*     */       
/* 128 */       data = null;
/* 129 */     } catch (GdxRuntimeException ex) {
/* 130 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/*     */     
/* 133 */     iUnitsTypesSize = lUnitsTypes.size();
/*     */     
/*     */     try {
/* 136 */       loadArmies();
/* 137 */       loadArmyImages();
/* 138 */     } catch (Exception ex) {
/* 139 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void loadArmies() {
/* 144 */     for (int i = 0; i < iUnitsTypesSize; i++) {
/*     */       try {
/* 146 */         lArmy.add(new ArrayList<>());
/*     */         
/* 148 */         FileHandle fileList = FileManager.loadFile("game/units/" + ((Data_UnitTypes)lUnitsTypes.get(i)).File);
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
/* 176 */         ((Data_Army)((ArrayList)lArmy.get(j)).get(k)).Name = Game.lang.get(((Data_Army)((ArrayList)lArmy.get(j)).get(k)).Name);
/*     */         
/* 178 */         averageArmyCost += ((Data_Army)((ArrayList)lArmy.get(j)).get(k)).Cost;
/* 179 */         tempNumOfUnits++;
/*     */       } 
/*     */     } 
/*     */     
/* 183 */     averageArmyCost /= tempNumOfUnits;
/*     */   }
/*     */   
/*     */   public static final void loadArmyImages() {
/* 187 */     FileHandle tempFileT = FileManager.loadFile("game/units/unitsImages/numOfImages.txt");
/* 188 */     int numOfImages = Integer.parseInt(tempFileT.readString());
/*     */     
/* 190 */     for (int i = 0; i < numOfImages; i++) {
/* 191 */       if (FileManager.loadFile("game/units/unitsImages/" + CFG.getRescouresPath_Short() + i + ".png").exists()) {
/* 192 */         armyImages.add(new Image(ImageManager.loadTexture_RGB888("game/units/unitsImages/" + CFG.getRescouresPath_Short() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */       } else {
/*     */         
/* 195 */         armyImages.add(new Image(ImageManager.loadTexture_RGB888("game/units/unitsImages/" + CFG.getRescouresPath_Short_H() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean armyCanBeUpgraded(int iCivID, int unitTypeID, int armyID) {
/* 203 */     if (armyID + 1 >= ((Integer)lArmySize.get(unitTypeID)).intValue()) {
/* 204 */       return false;
/*     */     }
/*     */     
/*     */     try {
/* 208 */       if (Game.getCiv(iCivID).getTechResearched(((Data_Army)((ArrayList)lArmy.get(unitTypeID)).get(armyID + 1)).RequiredTechID)) {
/* 209 */         return true;
/*     */       }
/* 211 */     } catch (Exception ex) {
/* 212 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 215 */     return false;
/*     */   }
/*     */   
/*     */   public static int getUpgradeMaxArmyID(int iCivID, int unitTypeID, int armyID) {
/* 219 */     for (int i = ((Integer)lArmySize.get(unitTypeID)).intValue() - 1; i >= armyID; i--) {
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
/*     */   public static final int upgradeAllArmies(int iCivID) {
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
/* 282 */     int out = 0;
/*     */     
/* 284 */     for (int i = 0; i < (Game.getCiv(iCivID)).iArmyPositionSize; i++) {
/* 285 */       int nProvinceID = Game.getCiv(iCivID).getArmyPosition(i);
/*     */       
/* 287 */       if (nProvinceID >= 0) {
/* 288 */         for (int j = Game.getProvince(nProvinceID).getArmySize() - 1; j >= 0; j--) {
/* 289 */           if ((Game.getProvince(nProvinceID).getArmy(j)).civID == iCivID) {
/* 290 */             for (int k = (Game.getProvince(nProvinceID).getArmy(j)).iArmyRegimentSize - 1; k >= 0; k--) {
/* 291 */               if (armyCanBeUpgraded(iCivID, ((ArmyRegiment)(Game.getProvince(nProvinceID).getArmy(j)).lArmyRegiment.get(k)).uID, ((ArmyRegiment)(Game.getProvince(nProvinceID).getArmy(j)).lArmyRegiment.get(k)).aID)) {
/* 292 */                 out++;
/*     */               }
/*     */             } 
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 300 */     return out;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\army\ArmyManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */