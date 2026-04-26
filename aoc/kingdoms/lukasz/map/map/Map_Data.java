/*    */ package aoc.kingdoms.lukasz.map.map;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import com.badlogic.gdx.files.FileHandle;
/*    */ import com.badlogic.gdx.utils.Json;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Map_Data
/*    */ {
/*    */   public String Folder;
/*    */   public Image Icon;
/*    */   
/*    */   public static class MapData
/*    */   {
/*    */     public String Name;
/*    */     public String Author;
/*    */     public int NumOfProvinces;
/*    */     public int DefaultMapScale;
/*    */     public int ExtraMapScale;
/*    */     public boolean WorldMap;
/*    */     public int BackgroundSize_X;
/*    */     public int BackgroundSize_Y;
/*    */     public float BackgroundScale;
/*    */     public boolean BackgroundZoomOut_Enable;
/*    */     public int BackgroundZoomOut_Size_X;
/*    */     public int BackgroundZoomOut_Size_Y;
/*    */     public float BackgroundZoomOut_Scale;
/*    */     public int BackgroundZoomOut_AnimationDuration;
/*    */     public float[] BackgroundColor;
/*    */     public float[] BackgroundColor_ZoomIn;
/*    */     public float[] BackgroundColor_ZoomOut;
/*    */     public float SeaOverAlpha;
/*    */     public float[] WastelandColor;
/*    */     public float DistanceKm;
/* 49 */     public float ResearchCost = 1.0F;
/* 50 */     public float UnitsRecruitCost = 1.0F;
/* 51 */     public float UnitsMaintenanceCost = 1.0F;
/*    */     
/* 53 */     public float BuildingsCost = 1.0F;
/* 54 */     public float BuildingsMaintenanceCost = 1.0F;
/* 55 */     public float BuildingsConstructionTime = 1.0F;
/*    */     
/*    */     public String DefaultScenario;
/*    */     
/*    */     public String Wiki;
/* 60 */     public float DRAW_CITIES_MIN_SCALE = 1.3F;
/* 61 */     public float DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE = 0.6F;
/* 62 */     public float DRAW_INNER_BORDERS = 0.6F;
/* 63 */     public float DRAW_OCCUPIED_PROVINCES_MIN_SCALE = 0.15F;
/* 64 */     public float DRAW_ARMY_MIN_SCALE = 0.5F;
/*    */     
/*    */     public float DRAW_OCCUPIED_SCALE;
/*    */   }
/* 68 */   public MapData mapData = new MapData();
/*    */ 
/*    */ 
/*    */   
/*    */   public Map_Data(String MAP_TAG) {
/* 73 */     this.Folder = MAP_TAG;
/*    */     
/* 75 */     Json json = new Json();
/* 76 */     FileHandle file = FileManager.loadFile("map/" + MAP_TAG + "/" + (Game.highTextueSettings() ? "Config.json" : "ConfigLow.json"));
/* 77 */     this.mapData = (MapData)json.fromJson(MapData.class, file);
/*    */     
/*    */     try {
/* 80 */       for (int i = 0; i < 3; i++) {
/* 81 */         this.mapData.BackgroundColor[i] = this.mapData.BackgroundColor[i] / 255.0F;
/* 82 */         this.mapData.BackgroundColor_ZoomIn[i] = this.mapData.BackgroundColor_ZoomIn[i] / 255.0F;
/* 83 */         this.mapData.BackgroundColor_ZoomOut[i] = this.mapData.BackgroundColor_ZoomOut[i] / 255.0F;
/* 84 */         this.mapData.WastelandColor[i] = this.mapData.WastelandColor[i] / 255.0F;
/*    */       } 
/* 86 */     } catch (Exception ex) {
/* 87 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */     
/* 90 */     this.Icon = new Image(ImageManager.loadTexture("map/" + MAP_TAG + "/" + "icon.png"));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\Map_Data.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */