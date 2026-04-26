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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Continents
/*    */ {
/*    */   public static final int OCEAN_ID = 0;
/*    */   public static final int OCEAN_ID_LOW_QUALITY = -4;
/*    */   public List<Continent> lContinents;
/*    */   public int iContinentsSize;
/*    */   
/*    */   public static class Continent
/*    */   {
/*    */     public String sName;
/*    */     public int iR;
/*    */     public int iG;
/*    */     public int iB;
/*    */     public boolean prioritizeColonization = false;
/*    */   }
/*    */   
/*    */   public final void loadMapContinents() {
/* 36 */     this.lContinents = new ArrayList<>();
/*    */     
/*    */     try {
/* 39 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "Continents.json");
/*    */       
/* 41 */       String fileContent = fileList.readString();
/* 42 */       Json json = new Json();
/* 43 */       json.setElementType(LoadManager.ConfigJson.class, "Data", Continent.class);
/*    */       
/* 45 */       LoadManager.ConfigJson data = (LoadManager.ConfigJson)json.fromJson(LoadManager.ConfigJson.class, fileContent);
/*    */       
/* 47 */       for (Object e : data.Data) {
/* 48 */         this.lContinents.add((Continent)e);
/*    */       }
/*    */       
/* 51 */       this.iContinentsSize = this.lContinents.size();
/*    */       
/* 53 */       for (int i = 0; i < this.iContinentsSize; i++) {
/* 54 */         ((Continent)this.lContinents.get(i)).sName = Game.lang.get(((Continent)this.lContinents.get(i)).sName);
/*    */       }
/* 56 */     } catch (GdxRuntimeException ex) {
/* 57 */       CFG.LOG((Throwable)ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\Continents.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */