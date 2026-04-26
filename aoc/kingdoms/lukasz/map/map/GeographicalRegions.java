/*    */ package aoc.kingdoms.lukasz.map.map;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadManager;
/*    */ import com.badlogic.gdx.files.FileHandle;
/*    */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*    */ import com.badlogic.gdx.utils.Json;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GeographicalRegions
/*    */ {
/*    */   public List<GeographicalRegion> lGeographicalRegions;
/*    */   public int iGeographicalRegionsSize;
/*    */   
/*    */   public static class GeographicalRegion
/*    */   {
/*    */     public String sName;
/*    */     public int iR;
/*    */     public int iG;
/*    */     public int iB;
/*    */   }
/*    */   
/*    */   public final void loadMapGeographicalRegions() {
/* 30 */     this.lGeographicalRegions = new ArrayList<>();
/*    */     
/*    */     try {
/* 33 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "GeographicalRegions.json");
/*    */       
/* 35 */       String fileContent = fileList.readString();
/* 36 */       Json json = new Json();
/* 37 */       json.setElementType(LoadManager.ConfigJson.class, "Data", GeographicalRegion.class);
/*    */       
/* 39 */       LoadManager.ConfigJson data = (LoadManager.ConfigJson)json.fromJson(LoadManager.ConfigJson.class, fileContent);
/*    */       
/* 41 */       for (Object e : data.Data) {
/* 42 */         this.lGeographicalRegions.add((GeographicalRegion)e);
/*    */       }
/*    */       
/* 45 */       this.iGeographicalRegionsSize = this.lGeographicalRegions.size();
/*    */       
/* 47 */       for (int i = 0; i < this.iGeographicalRegionsSize; i++) {
/* 48 */         ((GeographicalRegion)this.lGeographicalRegions.get(i)).sName = Game.lang.get(((GeographicalRegion)this.lGeographicalRegions.get(i)).sName);
/*    */       }
/* 50 */     } catch (GdxRuntimeException ex) {
/* 51 */       CFG.LOG((Throwable)ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\GeographicalRegions.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */