/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BuildingsManager
/*     */ {
/*     */   public static final int GROUP_CAPITAL = 3;
/*  23 */   public static List<Buildings> buildings = new ArrayList<>();
/*  24 */   public static List<Integer> buildingSize = new ArrayList<>();
/*     */   
/*  26 */   public static int buildingsSize = 0;
/*     */   
/*  28 */   public static int buildingsResourceStartID = 0;
/*  29 */   public static int buildingsResourceSize = 0;
/*     */   
/*  31 */   public static List<Image> buildingImages = new ArrayList<>();
/*     */ 
/*     */   
/*     */   public static class ConfigBuildingsData
/*     */   {
/*     */     public String Age_of_History;
/*     */     
/*     */     public ArrayList Buildings;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buildings
/*     */   {
/*     */     public String[] Name;
/*     */     
/*     */     public String[] NameDesc;
/*     */     public int[] ImageID;
/*     */     public int GroupID;
/*     */     public float[] CostGold;
/*     */     public float[] MaintenanceCost;
/*     */     public int[] ConstructionTime;
/*     */     public int[] RequiredTechID;
/*  53 */     public int RequiredGovernmentID = -1;
/*  54 */     public int RequiredReligionID = -1;
/*     */     
/*     */     public float[] TaxEfficiency;
/*     */     
/*     */     public float[] MonthlyLegacy;
/*     */     
/*     */     public int[] DefenseBonus;
/*     */     
/*     */     public int[] FortLevel;
/*     */     
/*     */     public int[] FortDefense;
/*     */     
/*     */     public int[] MaximumManpower;
/*     */     
/*     */     public float[] LocalManpower;
/*     */     
/*     */     public int[] ConstructionCost;
/*     */     
/*     */     public int[] ConstructionTimeBonus;
/*     */     
/*     */     public float[] RecruitArmyCostInProvince;
/*     */     
/*     */     public float[] LocalGrowthRate;
/*     */     
/*     */     public float[] InvestInEconomyCost;
/*     */     
/*     */     public float[] IncreaseManpowerCost;
/*     */     
/*     */     public float[] IncreaseTaxEfficiencyCost;
/*     */     
/*     */     public float[] DevelopInfrastructureCost;
/*     */     
/*     */     public float[] IncreaseGrowthRateCost;
/*     */     
/*     */     public float[] ProvinceMaintenance;
/*     */     
/*     */     public float[] MonthlyIncome;
/*     */     
/*     */     public float[] LocalTaxEfficiency;
/*     */     public float[] DiseaseDeathRate;
/*     */     public float[] CasualtiesNuclearAttacks;
/*     */     public float[] Economy;
/*     */     public float[] ResearchPoints;
/*     */     public float[] ProductionEfficiency;
/*     */     public float[] IncomeProduction;
/*     */     public int[] MaxInfrastructure;
/*     */     public int[] BuildingSlots;
/*     */     public float[] ArmyMovementSpeed;
/* 102 */     public int RequiredResource = -1;
/*     */     
/*     */     public boolean UniqueCapitalBuilding = false;
/*     */     
/*     */     public boolean SeaAccessRequired = false;
/*     */     
/*     */     public boolean ShowUpgrades = true;
/*     */     
/*     */     public int[] AI;
/*     */   }
/*     */   
  private static String[] ensureStringArray(String[] data, int size, String fallback) {
    String[] out = new String[size];
    for (int i = 0; i < size; i++) out[i] = (data != null && data.length > 0) ? data[Math.min(i, data.length - 1)] : fallback;
    return out;
  }
  private static int[] ensureIntArray(int[] data, int size, int fallback) {
    int[] out = new int[size];
    for (int i = 0; i < size; i++) out[i] = (data != null && data.length > 0) ? data[Math.min(i, data.length - 1)] : fallback;
    return out;
  }
  private static float[] ensureFloatArray(float[] data, int size, float fallback) {
    float[] out = new float[size];
    for (int i = 0; i < size; i++) out[i] = (data != null && data.length > 0) ? data[Math.min(i, data.length - 1)] : fallback;
    return out;
  }
  private static void normalizeBuildingData(Buildings b) {
    if (b == null) return;
    int size = (b.Name != null && b.Name.length > 0) ? b.Name.length : 1;
    b.Name = ensureStringArray(b.Name, size, "");
    b.NameDesc = ensureStringArray(b.NameDesc, size, b.Name[0] + "Desc");
    b.ImageID = ensureIntArray(b.ImageID, size, 0);
    b.CostGold = ensureFloatArray(b.CostGold, size, 0.0F);
    b.MaintenanceCost = ensureFloatArray(b.MaintenanceCost, size, 0.0F);
    b.ConstructionTime = ensureIntArray(b.ConstructionTime, size, 1);
    b.RequiredTechID = ensureIntArray(b.RequiredTechID, size, -1);
    b.TaxEfficiency = ensureFloatArray(b.TaxEfficiency, size, 0.0F);
    b.MonthlyLegacy = ensureFloatArray(b.MonthlyLegacy, size, 0.0F);
    b.DefenseBonus = ensureIntArray(b.DefenseBonus, size, 0);
    b.FortLevel = ensureIntArray(b.FortLevel, size, 0);
    b.FortDefense = ensureIntArray(b.FortDefense, size, 0);
    b.MaximumManpower = ensureIntArray(b.MaximumManpower, size, 0);
    b.LocalManpower = ensureFloatArray(b.LocalManpower, size, 0.0F);
    b.ConstructionCost = ensureIntArray(b.ConstructionCost, size, 0);
    b.ConstructionTimeBonus = ensureIntArray(b.ConstructionTimeBonus, size, 0);
    b.RecruitArmyCostInProvince = ensureFloatArray(b.RecruitArmyCostInProvince, size, 0.0F);
    b.LocalGrowthRate = ensureFloatArray(b.LocalGrowthRate, size, 0.0F);
    b.InvestInEconomyCost = ensureFloatArray(b.InvestInEconomyCost, size, 0.0F);
    b.IncreaseManpowerCost = ensureFloatArray(b.IncreaseManpowerCost, size, 0.0F);
    b.IncreaseTaxEfficiencyCost = ensureFloatArray(b.IncreaseTaxEfficiencyCost, size, 0.0F);
    b.DevelopInfrastructureCost = ensureFloatArray(b.DevelopInfrastructureCost, size, 0.0F);
    b.IncreaseGrowthRateCost = ensureFloatArray(b.IncreaseGrowthRateCost, size, 0.0F);
    b.ProvinceMaintenance = ensureFloatArray(b.ProvinceMaintenance, size, 0.0F);
    b.MonthlyIncome = ensureFloatArray(b.MonthlyIncome, size, 0.0F);
    b.LocalTaxEfficiency = ensureFloatArray(b.LocalTaxEfficiency, size, 0.0F);
    b.DiseaseDeathRate = ensureFloatArray(b.DiseaseDeathRate, size, 0.0F);
    b.CasualtiesNuclearAttacks = ensureFloatArray(b.CasualtiesNuclearAttacks, size, 0.0F);
    b.Economy = ensureFloatArray(b.Economy, size, 0.0F);
    b.ResearchPoints = ensureFloatArray(b.ResearchPoints, size, 0.0F);
    b.ProductionEfficiency = ensureFloatArray(b.ProductionEfficiency, size, 0.0F);
    b.IncomeProduction = ensureFloatArray(b.IncomeProduction, size, 0.0F);
    b.MaxInfrastructure = ensureIntArray(b.MaxInfrastructure, size, 0);
    b.BuildingSlots = ensureIntArray(b.BuildingSlots, size, 0);
    b.ArmyMovementSpeed = ensureFloatArray(b.ArmyMovementSpeed, size, 0.0F);
    b.AI = ensureIntArray(b.AI, size, 1);
  }
/*     */   public static final void loadBuildings() {
/* 114 */     int id = 0;
/*     */     
/*     */     try {
/* 117 */       FileHandle fileList = FileManager.loadFile("game/buildings/Buildings.json");
/*     */       
/* 119 */       String fileContent = fileList.readString();
/* 120 */       Json json = new Json();
/*     */       
/* 122 */       json.setElementType(ConfigBuildingsData.class, "Buildings", Buildings.class);
/* 123 */       ConfigBuildingsData data = (ConfigBuildingsData)json.fromJson(ConfigBuildingsData.class, fileContent);
/*     */       
/* 125 */       for (Object e : data.Buildings) {
/* 126 */         Buildings dataBuilding = (Buildings)e;
/* 128 */         normalizeBuildingData(dataBuilding);
/*     */         
/*     */         
/* 128 */         if (dataBuilding.CostGold != null) {
/* 129 */           for (int a = dataBuilding.CostGold.length - 1; a >= 0; a--) {
/* 130 */             dataBuilding.CostGold[a] = (int)(dataBuilding.CostGold[a] * (Game.map.getActiveMap_MapData()).mapData.BuildingsCost);
/*     */           }
/*     */         }
/*     */         
/* 134 */         if (dataBuilding.MaintenanceCost != null) {
/* 135 */           for (int a = dataBuilding.MaintenanceCost.length - 1; a >= 0; a--) {
/* 136 */             dataBuilding.MaintenanceCost[a] = dataBuilding.MaintenanceCost[a] * (Game.map.getActiveMap_MapData()).mapData.BuildingsMaintenanceCost;
/*     */           }
/*     */         }
/*     */         
/* 140 */         if (dataBuilding.ConstructionTime != null) {
/* 141 */           for (int a = dataBuilding.ConstructionTime.length - 1; a >= 0; a--) {
/* 142 */             dataBuilding.ConstructionTime[a] = (int)(dataBuilding.ConstructionTime[a] * (Game.map.getActiveMap_MapData()).mapData.BuildingsConstructionTime);
/*     */           }
/*     */         }
/*     */         
/* 146 */         buildings.add(dataBuilding);
/* 147 */         buildingSize.add(Integer.valueOf(((Buildings)buildings.get(id)).Name.length));
/* 148 */         id++;
/*     */       } 
/*     */       
/* 151 */       data = null;
/* 152 */     } catch (GdxRuntimeException ex) {
/* 153 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/*     */     
/* 156 */     buildingsSize = buildings.size();
/* 157 */     buildingsResourceStartID = buildingsSize;
/*     */     
/*     */     try {
/* 160 */       FileHandle fileList = FileManager.loadFile("game/buildings/BuildingsResources.json");
/*     */       
/* 162 */       String fileContent = fileList.readString();
/* 163 */       Json json = new Json();
/*     */       
/* 165 */       json.setElementType(ConfigBuildingsData.class, "Buildings", Buildings.class);
/* 166 */       ConfigBuildingsData data = (ConfigBuildingsData)json.fromJson(ConfigBuildingsData.class, fileContent);
/*     */       
/* 168 */       for (Object e : data.Buildings) {
/* 169 */         Buildings dataBuilding = (Buildings)e;
/* 169 */         normalizeBuildingData(dataBuilding);
/* 169 */         buildings.add(dataBuilding);
/* 170 */         buildingSize.add(Integer.valueOf(((Buildings)buildings.get(id)).Name.length));
/* 171 */         id++;
/*     */       } 
/*     */       
/* 174 */       data = null;
/* 175 */     } catch (GdxRuntimeException ex) {
/* 176 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/*     */     
/* 179 */     buildingsResourceSize = buildings.size();
/*     */     int i;
/* 181 */     for (i = 0; i < buildingsResourceSize; i++) {
/* 182 */       if (((Buildings)buildings.get(i)).NameDesc == null) {
/* 183 */         ((Buildings)buildings.get(i)).NameDesc = new String[((Buildings)buildings.get(i)).Name.length];
/*     */         
/* 185 */         for (int j = 0; j < ((Buildings)buildings.get(i)).Name.length; j++) {
/* 186 */           ((Buildings)buildings.get(i)).NameDesc[j] = ((Buildings)buildings.get(i)).Name[j] + "Desc";
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*     */     try {
/* 192 */       for (i = 0; i < buildingsResourceSize; i++) {
/* 193 */         for (int j = 0; j < ((Integer)buildingSize.get(i)).intValue(); j++) {
/* 194 */           ((Buildings)buildings.get(i)).Name[j] = Game.lang.get(((Buildings)buildings.get(i)).Name[j]);
/*     */         }
/*     */       } 
/* 197 */     } catch (Exception ex) {
/* 198 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 201 */     loadBuildingsImages();
/*     */   }
/*     */   
/*     */   public static final void loadBuildingsImages() {
/*     */     try {
/* 206 */       FileHandle tempFileT = FileManager.loadFile("game/buildings/buildingsImages/numOfImages.txt");
/* 207 */       int numOfImages = Integer.parseInt(tempFileT.readString());
/*     */       
/* 209 */       for (int i = 0; i < numOfImages; i++) {
/* 210 */         String path = "game/buildings/buildingsImages/" + CFG.getRescouresPath_Short() + i + ".png";
/* 211 */         String pathH = "game/buildings/buildingsImages/" + CFG.getRescouresPath_Short_H() + i + ".png";
/* 212 */         String loadPath = FileManager.loadFile(path).exists() ? path : (FileManager.loadFile(pathH).exists() ? pathH : "gfx/imageNotFound.png");
/* 213 */         buildingImages.add(new Image(ImageManager.loadTexture_RGB888(loadPath), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */       } 
/* 217 */     } catch (Exception ex) {
/* 218 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\BuildingsManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */