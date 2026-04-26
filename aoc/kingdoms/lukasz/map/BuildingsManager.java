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
/* 169 */         buildings.add((Buildings)e);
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
/* 210 */         if (FileManager.loadFile("game/buildings/buildingsImages/" + CFG.getRescouresPath_Short() + i + ".png").exists()) {
/* 211 */           buildingImages.add(new Image(ImageManager.loadTexture_RGB888("game/buildings/buildingsImages/" + CFG.getRescouresPath_Short() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */         } else {
/*     */           
/* 214 */           buildingImages.add(new Image(ImageManager.loadTexture_RGB888("game/buildings/buildingsImages/" + CFG.getRescouresPath_Short_H() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */         } 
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