/*     */ package aoc.kingdoms.lukasz.map.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.codedisaster.steamworks.SteamUGC;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Map
/*     */ {
/*  25 */   public int iActiveMapID = 0;
/*     */   
/*     */   public List<Map_Data> lMaps;
/*     */ 
/*     */   
/*     */   public static class Config
/*     */   {
/*     */     private String Age_of_History;
/*     */     private ArrayList Map;
/*     */   }
/*     */   
/*     */   public static class Maps
/*     */   {
/*     */     private String Folder;
/*     */   }
/*     */   
/*     */   public Map() {
/*  42 */     Config data = new Config();
/*  43 */     Json json = new Json();
/*  44 */     json.setElementType(Config.class, "Map", Maps.class);
/*     */     
/*  46 */     data = (Config)json.fromJson(Config.class, FileManager.loadFile("map/Maps.json").reader("UTF8"));
/*     */     
/*  48 */     this.lMaps = new ArrayList<>();
/*     */     
/*  50 */     for (Object obj : data.Map) {
/*  51 */       Maps tempMapFolder = (Maps)obj;
/*  52 */       if (FileManager.loadFile("map/" + tempMapFolder.Folder + "/" + "Config.json").exists()) {
/*  53 */         this.lMaps.add(new Map_Data(tempMapFolder.Folder));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  58 */     if (CFG.isDesktop()) {
/*     */       int i;
/*     */       
/*  61 */       for (i = 0; i < SteamManager.modsFoldersSize; i++) {
/*  62 */         FileHandle[] files; if (FileManager.IS_MAC) {
/*  63 */           files = Gdx.files.external((String)SteamManager.modsFolders.get(i) + "map/").list();
/*     */         } else {
/*  65 */           files = Gdx.files.internal((String)SteamManager.modsFolders.get(i) + "map/").list();
/*     */         } 
/*     */         
/*  68 */         for (FileHandle file : files) {
/*  69 */           boolean addMap = true;
/*     */           
/*  71 */           if (file.name().indexOf("jar") >= 0 || file.name().indexOf("txt") >= 0 || file.name().indexOf("json") >= 0) {
/*  72 */             addMap = false;
/*     */           }
/*     */           
/*  75 */           if (addMap) {
/*  76 */             for (int a = 0; a < this.lMaps.size(); a++) {
/*  77 */               if (((Map_Data)this.lMaps.get(a)).Folder.equals(file.name())) {
/*  78 */                 addMap = false;
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           }
/*  84 */           if (addMap && FileManager.loadFile("map/" + file.name() + "/" + "Config.json").exists()) {
/*  85 */             this.lMaps.add(new Map_Data(file.name()));
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/*  90 */       for (i = 0; i < SteamManager.itemsInstalledSize; i++) {
/*  91 */         FileHandle[] files = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(i)).getFolder() + "/" + "map/").list();
/*     */         
/*  93 */         for (FileHandle file : files) {
/*  94 */           boolean addMap = true;
/*     */           
/*  96 */           if (file.name().indexOf("jar") >= 0 || file.name().indexOf("txt") >= 0 || file.name().indexOf("json") >= 0) {
/*  97 */             addMap = false;
/*     */           }
/*     */           
/* 100 */           if (addMap) {
/* 101 */             for (int a = 0; a < this.lMaps.size(); a++) {
/* 102 */               if (((Map_Data)this.lMaps.get(a)).Folder.equals(file.name())) {
/* 103 */                 addMap = false;
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/*     */           }
/* 109 */           if (addMap && FileManager.loadFile("map/" + file.name() + "/" + "Config.json").exists()) {
/* 110 */             this.lMaps.add(new Map_Data(file.name()));
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 116 */     setActiveMapID(this.iActiveMapID);
/*     */   }
/*     */   
/*     */   public final void updateWorldMap() {
/* 120 */     Game.mapBG.updateWorldMap();
/* 121 */     Game.mapCoords.updateWorldMap();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void update() {
/* 127 */     Game.mapScale.update();
/* 128 */     Game.mapScroll.update();
/* 129 */     Game.mapEdgeMove.updateMoveMap();
/* 130 */     Game.mapCoords.updateMapPosition();
/*     */     
/* 132 */     Game.updateInView_CordsXY();
/*     */   }
/*     */   
/*     */   public final void drawMap(SpriteBatch oSB) {
/* 136 */     if (Game.mapBG.requestToDisposeMinimap) {
/* 137 */       Game.mapBG.disposeMinimapOfCivilizations_Real();
/*     */     }
/* 139 */     Game.mapBG.drawMinimapTexture_Generate(oSB);
/*     */     
/* 141 */     Game.mapBG.drawMap(oSB, Game.mapCoords.getPosX(), Game.mapCoords.getPosY());
/*     */   }
/*     */   
/*     */   public final void drawMapBorder(SpriteBatch oSB) {
/* 145 */     Game.mapBG.drawMapBorder(oSB, Game.mapCoords.getPosX(), Game.mapCoords.getPosY());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getFile_ActiveMap_Path() {
/* 155 */     return ((Map_Data)this.lMaps.get(this.iActiveMapID)).Folder + "/";
/*     */   }
/*     */   
/*     */   public final String getFile_Map_Path(int nMapID) {
/* 159 */     return ((Map_Data)this.lMaps.get(nMapID)).Folder + "/";
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean isWorldMap(int i) {
/* 164 */     return ((Map_Data)this.lMaps.get(i)).mapData.WorldMap;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getActiveMapID() {
/* 170 */     return this.iActiveMapID;
/*     */   }
/*     */   
/*     */   public final void setActiveMapID(int nActiveMapID) {
/* 174 */     if (this.iActiveMapID != nActiveMapID) {
/* 175 */       this.iActiveMapID = nActiveMapID;
/* 176 */       updateWorldMap();
/*     */     } 
/*     */     
/* 179 */     Game.DRAW_CITIES_MIN_SCALE = ((Map_Data)this.lMaps.get(this.iActiveMapID)).mapData.DRAW_CITIES_MIN_SCALE;
/* 180 */     Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE = ((Map_Data)this.lMaps.get(this.iActiveMapID)).mapData.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE;
/* 181 */     Game.DRAW_INNER_BORDERS = ((Map_Data)this.lMaps.get(this.iActiveMapID)).mapData.DRAW_INNER_BORDERS;
/* 182 */     Game.DRAW_OCCUPIED_PROVINCES_MIN_SCALE = ((Map_Data)this.lMaps.get(this.iActiveMapID)).mapData.DRAW_OCCUPIED_PROVINCES_MIN_SCALE;
/* 183 */     Game.DRAW_ARMY_MIN_SCALE = ((Map_Data)this.lMaps.get(this.iActiveMapID)).mapData.DRAW_ARMY_MIN_SCALE;
/* 184 */     Game.DRAW_OCCUPIED_SCALE = ((Map_Data)this.lMaps.get(this.iActiveMapID)).mapData.DRAW_OCCUPIED_SCALE;
/*     */     
/* 186 */     TechnologyTree.MapResearchCost = ((Map_Data)this.lMaps.get(this.iActiveMapID)).mapData.ResearchCost;
/*     */   }
/*     */   
/*     */   public final Map_Data getActiveMap_MapData() {
/* 190 */     return this.lMaps.get(getActiveMapID());
/*     */   }
/*     */   
/*     */   public final boolean getMapWorldMap(int i) {
/* 194 */     return ((Map_Data)this.lMaps.get(i)).mapData.WorldMap;
/*     */   }
/*     */   
/*     */   public void dispose() {
/*     */     try {
/* 199 */       for (int i = 0; i < Game.mapBG.gameMap.size(); i++) {
/* 200 */         ((Image)Game.mapBG.gameMap.get(i)).getTexture().dispose();
/*     */       }
/* 202 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 207 */       for (int i = 0; i < Game.mapBG.gameMap2.size(); i++) {
/* 208 */         ((Image)Game.mapBG.gameMap2.get(i)).getTexture().dispose();
/*     */       }
/* 210 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 215 */       for (int i = 0; i < Game.mapOver.overMask.size(); i++) {
/* 216 */         ((Image)Game.mapOver.overMask.get(i)).getTexture().dispose();
/*     */       }
/* 218 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 223 */       for (int i = 0; i < Game.mapOver.overTile.size(); i++) {
/* 224 */         ((Image)Game.mapOver.overTile.get(i)).getTexture().dispose();
/*     */       }
/* 226 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 231 */       for (int i = 0; i < Game.mapOverSea.overMask.size(); i++) {
/* 232 */         ((Image)Game.mapOverSea.overMask.get(i)).getTexture().dispose();
/*     */       }
/* 234 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 239 */       for (int i = 0; i < Game.mapOverSea.overTile.size(); i++) {
/* 240 */         ((Image)Game.mapOverSea.overTile.get(i)).getTexture().dispose();
/*     */       }
/* 242 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 247 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 248 */         Game.getProvince(i).getProvinceBG().getTexture().dispose();
/*     */       }
/* 250 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 261 */   public static DrawProvincesFlags drawProvincesFlags = new DrawProvincesFlags()
/*     */     {
/*     */       public void drawCity_CivFlag(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha, int nPosX, int nPosY) {}
/*     */     };
/*     */   
/*     */   public static void updateDrawProvincesFlags() {
/* 267 */     if (Game.settingsManager.SETTINGS_PROVINCE_FLAGS == 0) {
/* 268 */       drawProvincesFlags = new DrawProvincesFlags()
/*     */         {
/*     */           
/*     */           public void drawCity_CivFlag(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha, int nPosX, int nPosY) {}
/*     */         };
/* 273 */     } else if (Game.settingsManager.SETTINGS_PROVINCE_FLAGS == 1) {
/* 274 */       drawProvincesFlags = new DrawProvincesFlags()
/*     */         {
/*     */           public void drawCity_CivFlag(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha, int nPosX, int nPosY) {
/* 277 */             Map.drawCityName_Capital_CivFlag_Low(oSB, nProvinceID, nScale, fAlpha, nPosX, nPosY);
/*     */           }
/*     */         };
/*     */     } else {
/*     */       
/* 282 */       drawProvincesFlags = new DrawProvincesFlags()
/*     */         {
/*     */           public void drawCity_CivFlag(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha, int nPosX, int nPosY) {
/* 285 */             Map.drawCityName_Capital_CivFlag(oSB, nProvinceID, nScale, fAlpha, nPosX, nPosY);
/*     */           }
/*     */         };
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void drawCityName_Capital_CivFlag(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha, int nPosX, int nPosY) {
/* 292 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.9F * fAlpha));
/*     */     
/* 294 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 296 */     Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getFlag().getTexture().bind(1);
/* 297 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 299 */     if ((Game.getCiv(Game.getProvince(nProvinceID).getCivID())).iCivRankID == 4) {
/* 300 */       nPosX -= ImageManager.getImage(Images.flagCapitalOver_l).getWidth() / 2;
/*     */       
/* 302 */       ImageManager.getImage(Images.flagCapitalMask_l).draw(oSB, nPosX, nPosY);
/*     */       
/* 304 */       oSB.flush();
/* 305 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 307 */       ImageManager.getImage(Images.flagCapitalOver_l).draw(oSB, nPosX, nPosY);
/*     */     }
/* 309 */     else if ((Game.getCiv(Game.getProvince(nProvinceID).getCivID())).iCivRankID > 1) {
/* 310 */       nPosX -= ImageManager.getImage(Images.flagCapitalOver).getWidth() / 2;
/*     */ 
/*     */       
/* 313 */       ImageManager.getImage(Images.flagCapitalMask).draw(oSB, nPosX, nPosY);
/*     */       
/* 315 */       oSB.flush();
/* 316 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 318 */       ImageManager.getImage(Images.flagCapitalOver).draw(oSB, nPosX, nPosY);
/*     */     } else {
/*     */       
/* 321 */       nPosX -= ImageManager.getImage(Images.flagCapitalOver_s).getWidth() / 2;
/*     */       
/* 323 */       ImageManager.getImage(Images.flagCapitalMask_s).draw(oSB, nPosX, nPosY);
/*     */       
/* 325 */       oSB.flush();
/* 326 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/* 328 */       ImageManager.getImage(Images.flagCapitalOver_s).draw(oSB, nPosX, nPosY);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void drawCityName_Capital_CivFlag_Low(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha, int nPosX, int nPosY) {
/* 333 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.9F * fAlpha));
/*     */     
/* 335 */     if ((Game.getCiv(Game.getProvince(nProvinceID).getCivID())).iCivRankID == 4) {
/* 336 */       nPosX -= ImageManager.getImage(Images.flagCapitalOver_l_Low).getWidth() / 2;
/*     */       
/* 338 */       Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getFlag().draw(oSB, nPosX, nPosY, ImageManager.getImage(Images.flagCapitalOver_l_Low).getWidth(), ImageManager.getImage(Images.flagCapitalOver_l_Low).getHeight());
/*     */       
/* 340 */       ImageManager.getImage(Images.flagCapitalOver_l_Low).draw(oSB, nPosX, nPosY);
/*     */     }
/* 342 */     else if ((Game.getCiv(Game.getProvince(nProvinceID).getCivID())).iCivRankID > 1) {
/* 343 */       nPosX -= ImageManager.getImage(Images.flagCapitalOver_Low).getWidth() / 2;
/*     */       
/* 345 */       Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getFlag().draw(oSB, nPosX, nPosY, ImageManager.getImage(Images.flagCapitalOver_Low).getWidth(), ImageManager.getImage(Images.flagCapitalOver_Low).getHeight());
/*     */       
/* 347 */       ImageManager.getImage(Images.flagCapitalOver_Low).draw(oSB, nPosX, nPosY);
/*     */     } else {
/*     */       
/* 350 */       nPosX -= ImageManager.getImage(Images.flagCapitalOver_s_Low).getWidth() / 2;
/*     */       
/* 352 */       Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getFlag().draw(oSB, nPosX, nPosY, ImageManager.getImage(Images.flagCapitalOver_s_Low).getWidth(), ImageManager.getImage(Images.flagCapitalOver_s_Low).getHeight());
/*     */       
/* 354 */       ImageManager.getImage(Images.flagCapitalOver_s_Low).draw(oSB, nPosX, nPosY);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static interface DrawProvincesFlags {
/*     */     void drawCity_CivFlag(SpriteBatch param1SpriteBatch, int param1Int1, float param1Float1, float param1Float2, int param1Int2, int param1Int3);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\Map.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */