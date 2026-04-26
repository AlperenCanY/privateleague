/*    */ package aoc.kingdoms.lukasz.map.terrain;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.LoadManager;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.files.FileHandle;
/*    */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*    */ import com.badlogic.gdx.utils.Json;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TerrainManager
/*    */ {
/* 20 */   public List<Terrain> terrains = new ArrayList<>();
/* 21 */   public List<List<Image>> terrainImages = new ArrayList<>();
/*    */   
/* 23 */   public static int terrainSmallWidth = 0;
/* 24 */   public static int terrainSmallHeight = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public final void loadTerrains() {
/*    */     try {
/* 30 */       FileHandle fileList = FileManager.loadFile("game/terrain/TerrainTypes.json");
/*    */       
/* 32 */       String fileContent = fileList.readString();
/* 33 */       Json json = new Json();
/*    */       
/* 35 */       json.setElementType(LoadManager.ConfigJson.class, "Data", Terrain.class);
/* 36 */       LoadManager.ConfigJson data = (LoadManager.ConfigJson)json.fromJson(LoadManager.ConfigJson.class, fileContent);
/*    */       
/* 38 */       for (Object e : data.Data) {
/* 39 */         this.terrains.add((Terrain)e);
/*    */         
/*    */         try {
/* 42 */           ((Terrain)this.terrains.get(this.terrains.size() - 1)).Name = Game.lang.get(((Terrain)this.terrains.get(this.terrains.size() - 1)).Name);
/* 43 */         } catch (Exception exception) {}
/*    */       } 
/*    */ 
/*    */ 
/*    */       
/* 48 */       for (int i = 0, iSize = this.terrains.size(); i < iSize; i++) {
/* 49 */         ((Terrain)this.terrains.get(i)).Color[0] = ((Terrain)this.terrains.get(i)).Color[0] / 255.0F;
/* 50 */         ((Terrain)this.terrains.get(i)).Color[1] = ((Terrain)this.terrains.get(i)).Color[1] / 255.0F;
/* 51 */         ((Terrain)this.terrains.get(i)).Color[2] = ((Terrain)this.terrains.get(i)).Color[2] / 255.0F;
/*    */       } 
/*    */       
/* 54 */       data = null;
/*    */       
/* 56 */       loadTerrainImages();
/* 57 */     } catch (GdxRuntimeException ex) {
/* 58 */       CFG.LOG((Throwable)ex);
/*    */     } 
/*    */   }
/*    */   
/*    */   private final void loadTerrainImages() {
/* 63 */     for (int i = 0, iSize = this.terrains.size(); i < iSize; i++) {
/* 64 */       List<Image> nImages = new ArrayList<>();
/*    */       
/* 66 */       for (int a = 0; a < ((Terrain)this.terrains.get(i)).ImageFile.length; a++) {
/*    */         try {
/* 68 */           if (FileManager.loadFile("game/terrain/terrainImages/" + CFG.getRescouresPath_Short() + ((Terrain)this.terrains.get(i)).ImageFile[a]).exists()) {
/* 69 */             nImages.add(new Image(ImageManager.loadTexture_RGB888("game/terrain/terrainImages/" + CFG.getRescouresPath_Short() + ((Terrain)this.terrains.get(i)).ImageFile[a])));
/*    */           } else {
/*    */             
/* 72 */             nImages.add(new Image(ImageManager.loadTexture_RGB888("game/terrain/terrainImages/" + CFG.getRescouresPath_Short_H() + ((Terrain)this.terrains.get(i)).ImageFile[a])));
/*    */           } 
/* 74 */         } catch (GdxRuntimeException ex) {
/* 75 */           nImages.add(new Image(ImageManager.loadTexture_RGB888("game/terrain/terrainImages/" + CFG.getRescouresPath_Short() + "notFound.png")));
/*    */         } 
/*    */       } 
/*    */       
/* 79 */       this.terrainImages.add(nImages);
/*    */     } 
/*    */     
/* 82 */     float iconScale = ImageManager.getImage(Images.terrainSmall).getHeight() / ((Image)((List<Image>)this.terrainImages.get(0)).get(0)).getHeight();
/* 83 */     this; terrainSmallWidth = (int)(((Image)((List<Image>)this.terrainImages.get(0)).get(0)).getWidth() * iconScale);
/* 84 */     this; terrainSmallHeight = (int)(((Image)((List<Image>)this.terrainImages.get(0)).get(0)).getHeight() * iconScale);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getBattleTerrain(int terrainID) {
/* 90 */     switch (((Terrain)this.terrains.get(terrainID)).BattleOver) {
/*    */       case 0:
/* 92 */         return Images.battleOver;
/*    */       case 1:
/* 94 */         return Images.battleOver1;
/*    */       case 3:
/* 96 */         return Images.battleOver3;
/*    */     } 
/*    */     
/* 99 */     return Images.battleOver2;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\terrain\TerrainManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */