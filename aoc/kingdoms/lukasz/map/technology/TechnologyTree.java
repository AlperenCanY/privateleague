/*     */ package aoc.kingdoms.lukasz.map.technology;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.LawsManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TechnologyTree
/*     */ {
/*  24 */   public static List<Image> technologyImages = new ArrayList<>();
/*     */   
/*  26 */   public static List<Technology> lTechnology = new ArrayList<>();
/*  27 */   public static int iTechnologySize = 0;
/*     */ 
/*     */ 
/*     */   
/*  31 */   public static List<List<Building>> lTechUnlocksBuildings = new ArrayList<>();
/*     */   
/*     */   public static class Building {
/*     */     public int building;
/*     */     public int buildingID;
/*     */     
/*     */     public Building(int building, int buildingID) {
/*  38 */       this.building = building;
/*  39 */       this.buildingID = buildingID;
/*     */     } }
/*     */   
/*     */   public static void buildTechUnlocks() {
/*     */     int i;
/*  44 */     for (i = 0; i < iTechnologySize; i++) {
/*  45 */       lTechUnlocksBuildings.add(new ArrayList<>());
/*     */     }
/*     */     
/*  48 */     for (i = 0; i < BuildingsManager.buildingsResourceSize; i++) {
/*  49 */       if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).RequiredTechID != null) {
/*  50 */         for (int j = 0, jSize = ((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).RequiredTechID.length; j < jSize; j++) {
/*  51 */           if (((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).RequiredTechID[j] >= 0) {
/*  52 */             ((List<Building>)lTechUnlocksBuildings.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(i)).RequiredTechID[j])).add(new Building(i, j));
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  61 */   public static List<List<LawTech>> lTechUnlocksLaws = new ArrayList<>();
/*     */   
/*     */   public static class LawTech {
/*     */     public int law;
/*     */     public int lawID;
/*     */     
/*     */     public LawTech(int law, int lawID) {
/*  68 */       this.law = law;
/*  69 */       this.lawID = lawID;
/*     */     } }
/*     */   
/*     */   public static void buildTechUnlocks_Laws() {
/*     */     int i;
/*  74 */     for (i = 0; i < iTechnologySize; i++) {
/*  75 */       lTechUnlocksLaws.add(new ArrayList<>());
/*     */     }
/*     */     
/*  78 */     for (i = 0; i < LawsManager.iLawsSize; i++) {
/*  79 */       for (int j = 0; j < ((LawsManager.Law)LawsManager.laws.get(i)).RequiredTechID.length; j++) {
/*  80 */         if (((LawsManager.Law)LawsManager.laws.get(i)).RequiredTechID[j] >= 0)
/*  81 */           ((List<LawTech>)lTechUnlocksLaws.get(((LawsManager.Law)LawsManager.laws.get(i)).RequiredTechID[j])).add(new LawTech(i, j)); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public static final int PADDING_X = 100;
/*     */   public static final int PADDING_Y = 15;
/*     */   public static int iTechnologyWidth;
/*     */   public static int iTechnologyHeight;
/*  89 */   public static List<List<Unit>> lTechUnlocksUnits = new ArrayList<>();
/*     */   
/*     */   public static class Unit {
/*     */     public int unitID;
/*     */     public int armyID;
/*     */     
/*     */     public Unit(int unitID, int armyID) {
/*  96 */       this.unitID = unitID;
/*  97 */       this.armyID = armyID;
/*     */     } }
/*     */   
/*     */   public static void buildTechUnlocks_Units() {
/*     */     int i;
/* 102 */     for (i = 0; i < iTechnologySize; i++) {
/* 103 */       lTechUnlocksUnits.add(new ArrayList<>());
/*     */     }
/*     */     
/* 106 */     for (i = 0; i < ArmyManager.iUnitsTypesSize; i++) {
/* 107 */       for (int j = 0; j < ((Integer)ArmyManager.lArmySize.get(i)).intValue(); j++) {
/* 108 */         if (((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(i)).get(j)).RequiredTechID >= 0) {
/* 109 */           ((List<Unit>)lTechUnlocksUnits.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(i)).get(j)).RequiredTechID)).add(new Unit(i, j));
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static float getResearchCost(int iTechID, int iCivID) {
/* 118 */     try { if (lTechnology == null || lTechnology.isEmpty()) return 1.0F;  if (iTechID < 0) return 1.0F;  if (iTechID >= lTechnology.size()) iTechID = lTechnology.size() - 1;  return Math.max(1.0F, ((Technology)lTechnology.get(iTechID)).getResearchCost() * (1.0F + (Game.getCiv(iCivID)).civBonuses.TechnologyCost / 100.0F)); } catch (Exception ex) { CFG.exceptionStack(ex); return 1.0F; }
/*     */   }
/*     */   
/*     */   public static int getTechBG(int iTechID, int iCivID) {
/* 122 */     if (Game.getCiv(iCivID).getActiveTechResearch() == iTechID) {
/* 123 */       return Images.techBlue;
/*     */     }
/*     */     
/* 126 */     if (Game.getCiv(iCivID).getTechResearched(iTechID)) {
/* 127 */       return Images.techResearched;
/*     */     }
/*     */     
/* 130 */     if (((Technology)lTechnology.get(iTechID)).RequiredTech >= 0 && 
/* 131 */       !Game.getCiv(iCivID).getTechResearched(((Technology)lTechnology.get(iTechID)).RequiredTech)) {
/* 132 */       return Images.techGray;
/*     */     }
/*     */ 
/*     */     
/* 136 */     if (((Technology)lTechnology.get(iTechID)).RequiredTech2 >= 0 && 
/* 137 */       !Game.getCiv(iCivID).getTechResearched(((Technology)lTechnology.get(iTechID)).RequiredTech2)) {
/* 138 */       return Images.techGray;
/*     */     }
/*     */ 
/*     */     
/* 142 */     return Images.techAvailable;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class ConfigTechnologyData
/*     */   {
/*     */     public String Age_of_History;
/*     */     
/*     */     public ArrayList Technology;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Technology
/*     */   {
/*     */     public int ID;
/*     */     
/*     */     public String Name;
/*     */     
/*     */     public int ImageID;
/*     */     
/*     */     public boolean MaintainTechnologyName = false;
/*     */     
/*     */     public int TreeColumn;
/*     */     
/*     */     public int TreeRow;
/*     */     
/*     */     public int RequiredTech;
/*     */     
/*     */     public int RequiredTech2;
/*     */     
/*     */     public int ResearchCost;
/*     */     
/*     */     public boolean UnlocksNukes = false;
/*     */     
/*     */     public boolean UnlocksAccessToTheSea = false;
/*     */     
/*     */     public boolean UnlocksColonization = false;
/* 179 */     public int BattleWidth = 0;
/* 180 */     public int UnitsAttack = 0;
/* 181 */     public int UnitsDefense = 0;
/* 182 */     public int GeneralAttack = 0;
/* 183 */     public int GeneralDefense = 0;
/* 184 */     public int MaxMorale = 0;
/* 185 */     public int Discipline = 0;
/*     */     
/* 187 */     public int Legacy = 0;
/* 188 */     public int Gold = 0;
/*     */     
/* 190 */     public int MaximumLevelOfCapitalCity = 0;
/* 191 */     public int MaximumLevelOfTheMilitaryAcademy = 0;
/* 192 */     public int MaximumLevelOfTheMilitaryAcademyForGenerals = 0;
/*     */     
/*     */     public boolean Repeatable;
/*     */     public int AI;
/*     */     
/*     */     public int getResearchCost() {
/* 198 */       return (int)(this.ResearchCost * TechnologyTree.MapResearchCost);
/*     */     }
/*     */   }
/*     */   
/* 202 */   public static float MapResearchCost = 1.0F;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadTechnology() {
/*     */     try {
/* 208 */       FileHandle fileList = FileManager.loadFile("game/technologies/Technologies.json");
/*     */       
/* 210 */       String fileContent = fileList.readString();
/* 211 */       Json json = new Json();
/*     */       
/* 213 */       json.setElementType(ConfigTechnologyData.class, "Technology", Technology.class);
/* 214 */       ConfigTechnologyData data = (ConfigTechnologyData)json.fromJson(ConfigTechnologyData.class, fileContent);
/*     */       
/* 216 */       for (Object e : data.Technology) {
/* 217 */         lTechnology.add((Technology)e);
/*     */       }
/*     */       
/* 220 */       data = null;
/* 221 */     } catch (GdxRuntimeException ex) {
/* 222 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/* 224 */     iTechnologySize = lTechnology.size();
/*     */     
/* 226 */     loadTechnologyImages();
/*     */   }
/*     */   
/*     */   public static final void buildTechnologiesNames() {
/* 230 */     for (int i = 0; i < iTechnologySize; i++) {
/* 231 */       if (((Technology)lTechnology.get(i)).MaintainTechnologyName) {
/* 232 */         ((Technology)lTechnology.get(i)).Name = Game.lang.get(((Technology)lTechnology.get(i)).Name);
/*     */       
/*     */       }
/* 235 */       else if (((List)lTechUnlocksLaws.get(i)).size() > 0) {
/* 236 */         ((Technology)lTechnology.get(i)).Name = Game.lang.get(((LawsManager.Law)LawsManager.laws.get(((LawTech)((List)lTechUnlocksLaws.get(i)).get(0)).law)).Law[((LawTech)((List)lTechUnlocksLaws.get(i)).get(0)).lawID]);
/*     */       }
/* 238 */       else if (((List)lTechUnlocksUnits.get(i)).size() > 0) {
/* 239 */         ((Technology)lTechnology.get(i)).Name = ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((Unit)((List)lTechUnlocksUnits.get(i)).get(0)).unitID)).get(((Unit)((List)lTechUnlocksUnits.get(i)).get(0)).armyID)).Name;
/*     */       }
/* 241 */       else if (((List)lTechUnlocksBuildings.get(i)).size() > 0) {
/* 242 */         ((Technology)lTechnology.get(i)).Name = ((BuildingsManager.Buildings)BuildingsManager.buildings.get(((Building)((List)lTechUnlocksBuildings.get(i)).get(0)).building)).Name[((Building)((List)lTechUnlocksBuildings.get(i)).get(0)).buildingID];
/*     */       } else {
/*     */         
/* 245 */         ((Technology)lTechnology.get(i)).Name = Game.lang.get(((Technology)lTechnology.get(i)).Name);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void loadTechnologyImages() {
/* 252 */     FileHandle tempFileT = FileManager.loadFile("game/technologies/technologiesImages/numOfImages.txt");
/* 253 */     int numOfImages = Integer.parseInt(tempFileT.readString());
/*     */     
/* 255 */     for (int i = 0; i < numOfImages; i++) {
/* 256 */       technologyImages.add(new Image(ImageManager.loadTexture("game/technologies/technologiesImages/" + CFG.getRescouresPath_Short() + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*     */     }
/*     */     
/* 259 */     iTechnologyWidth = ImageManager.getImage(Images.techBlue).getWidth();
/* 260 */     iTechnologyHeight = ImageManager.getImage(Images.techBlue).getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final float getMaxResearch(int civID) {
/* 266 */     return GameValues.research.MAX_RESEARCH_BASE + ((Game.getCiv(civID).getCapitalProvinceID() >= 0) ? Game.getProvince(Game.getCiv(civID).getCapitalProvinceID()).getGrowthRateWithBonuses() : 1.0F) * GameValues.research.MAX_RESEARCH_PER_GROWTH_RATE_IN_CAPITAL + Game.getCiv(civID).getCapitalLevel() * GameValues.capital.CAPITAL_MAX_RESEARCH_PER_LVL;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\technology\TechnologyTree.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */