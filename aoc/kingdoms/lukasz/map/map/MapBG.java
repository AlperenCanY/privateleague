/*      */ package aoc.kingdoms.lukasz.map.map;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*      */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMap_PrintMap;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.ScenarioSettings;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.files.FileHandle;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.PixmapIO;
/*      */ import com.badlogic.gdx.graphics.Texture;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import com.badlogic.gdx.utils.Json;
/*      */ import com.badlogic.gdx.utils.ScreenUtils;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ 
/*      */ public class MapBG
/*      */ {
/*   29 */   public List<Image> gameMap = new ArrayList<>();
/*   30 */   public int gameMapSize = 0;
/*      */   
/*   32 */   public int iMapScale = 1;
/*   33 */   public float iMapScaleBG = 1.0F;
/*   34 */   public float iMapExtraScale = 1.0F;
/*      */   
/*   36 */   private int iBackgroundSize_X = 1;
/*   37 */   private int iBackgroundSize_Y = 1;
/*      */   
/*   39 */   public static int iWidthOfMap = 1;
/*   40 */   public static int iHeightOfMap = 1;
/*      */   
/*   42 */   private int iWidthOfMap_Real = 1;
/*   43 */   private int iHeightOfMap_Real = 1;
/*      */   
/*   45 */   private int iWidthOfSingleBG = 1;
/*   46 */   private int iHeightOfSingleBG = 1;
/*      */   
/*   48 */   private int iWidthOfSingleBG_xMapScale = 1;
/*   49 */   private int iHeightOfSingleBG_xMapScale = 1;
/*      */ 
/*      */ 
/*      */   
/*   53 */   public List<Image> gameMap2 = new ArrayList<>();
/*   54 */   public int gameMap2Size = 0;
/*      */   
/*   56 */   private int iBackground2Size_X = 1;
/*   57 */   private int iBackground2Size_Y = 1;
/*      */   
/*   59 */   private int iWidthOfSingleBG2 = 1;
/*   60 */   private int iHeightOfSingleBG2 = 1;
/*      */   
/*   62 */   private int iWidthOfSingleBGTech = 1;
/*   63 */   private int iHeightOfSingleBGTech = 1;
/*      */   
/*   65 */   private int iWidthOfMapTech = 1;
/*   66 */   public int iHeightOfMapTech = 1;
/*      */   
/*      */   public boolean getHideMenuZoomOut() {
/*   69 */     return (Game.mapScale.getCurrentScale() > (Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_Scale);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean secondSideOfMap = true;
/*      */ 
/*      */ 
/*      */   
/*   79 */   public Image minimapOfCivilizations = null;
/*      */   
/*   81 */   public Image minimapBG = null;
/*   82 */   public Image minimapOver = null;
/*      */   
/*      */   public boolean requestToDisposeMinimap = false;
/*      */   
/*      */   public int iMinimapHeight;
/*      */   
/*      */   public int iMinimapWidth;
/*      */   
/*      */   public float fMinimapScaleX;
/*      */   
/*      */   public float fMinimapScaleY;
/*      */   
/*   94 */   public Image scenarioBG = null;
/*   95 */   public Image scenarioMask = null;
/*   96 */   public Image scenarioOver = null;
/*      */   
/*   98 */   public Image previewOfCivilizations = null;
/*      */ 
/*      */   
/*      */   public int iPreviewHeight;
/*      */ 
/*      */   
/*      */   public int iPreviewWidth;
/*      */ 
/*      */   
/*      */   public float fPreviewScaleX;
/*      */ 
/*      */   
/*      */   public float fPreviewScaleY;
/*      */ 
/*      */   
/*      */   public final void loadMapBG_Begin() {
/*  114 */     if (this.gameMapSize > 0) {
/*  115 */       dispose();
/*      */     }
/*      */     
/*  118 */     this.iBackgroundSize_X = (Game.map.getActiveMap_MapData()).mapData.BackgroundSize_X;
/*  119 */     this.iBackgroundSize_Y = (Game.map.getActiveMap_MapData()).mapData.BackgroundSize_Y;
/*      */   }
/*      */   
/*  122 */   public static int loadMapBG_FileID = 0; private MapShader mapShader; private List<OutsideMapImage> outsideMapImagesData; private List<Image> outsideMapImages; private int outsideMapImagesSize; private List<OutsideMapImage> outsideMapImagesData_Below; private List<Image> outsideMapImages_Below; private int outsideMapImagesSize_Below; public MapBorder mapBorder; private WorldMap worldMap; public boolean drawMapAnimation; private int iBGID; private long animationTime; private boolean inAnimation;
/*      */   
/*      */   public final boolean loadMapBG() {
/*  125 */     int j = loadMapBG_FileID++; if (j < this.iBackgroundSize_Y) {
/*  126 */       for (int i = 0; i < this.iBackgroundSize_X; i++) {
/*  127 */         this.gameMap.add(new Image(ImageManager.loadTexture("map/" + Game.map.getFile_ActiveMap_Path() + "background/main/" + j + "_" + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*      */       }
/*      */ 
/*      */       
/*  131 */       return true;
/*      */     } 
/*      */     
/*  134 */     return false;
/*      */   }
/*      */   
/*      */   public final void loadMapBG_End() {
/*  138 */     this.gameMapSize = this.gameMap.size();
/*      */     
/*  140 */     this; iWidthOfMap = 0; int i;
/*  141 */     for (i = 0; i < this.iBackgroundSize_X; i++) {
/*  142 */       this; iWidthOfMap += ((Image)this.gameMap.get(i)).getWidth();
/*      */     } 
/*      */     
/*  145 */     this; iHeightOfMap = 0;
/*  146 */     for (i = 0; i < this.iBackgroundSize_Y; i++) {
/*  147 */       this; iHeightOfMap += ((Image)this.gameMap.get(i * this.iBackgroundSize_X)).getHeight();
/*      */     } 
/*      */     
/*  150 */     iWidthOfMap = (int)(iWidthOfMap * ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundScale);
/*  151 */     iHeightOfMap = (int)(iHeightOfMap * ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundScale);
/*      */     
/*  153 */     this.iWidthOfMap_Real = iWidthOfMap;
/*  154 */     this.iHeightOfMap_Real = iHeightOfMap;
/*      */     
/*  156 */     this; iWidthOfMap *= this.iMapScale;
/*  157 */     this; iHeightOfMap *= this.iMapScale;
/*      */     
/*  159 */     Game.updateMapDistance();
/*  160 */     Game.iMaxDistance = (int)Math.ceil(Math.sqrt(Math.pow((getWidth_Real() / (Game.map.isWorldMap(Game.map.getActiveMapID()) ? 2 : 1)), 2.0D) + Math.pow(getHeight_Real(), 2.0D)));
/*  161 */     Game.iMaxDistanceManhattan = (getWidth_Real() + getHeight_Real());
/*      */     
/*  163 */     this.iWidthOfSingleBG = (int)(((Image)this.gameMap.get(this.gameMapSize - 1)).getWidth() * ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundScale);
/*  164 */     this.iHeightOfSingleBG = (int)(((Image)this.gameMap.get(this.gameMapSize - 1)).getHeight() * ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundScale);
/*      */     
/*  166 */     this.iWidthOfSingleBG_xMapScale = this.iWidthOfSingleBG * this.iMapScale;
/*  167 */     this.iHeightOfSingleBG_xMapScale = this.iHeightOfSingleBG * this.iMapScale;
/*      */     
/*  169 */     this.iMapScaleBG = this.iMapScale * ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.BackgroundScale;
/*      */     
/*  171 */     MapScale.MINSCALE = CFG.GAME_HEIGHT / getHeight();
/*      */     
/*  173 */     if (CFG.GAME_WIDTH / getWidth() > MapScale.MINSCALE) {
/*  174 */       MapScale.MINSCALE = CFG.GAME_WIDTH / getWidth();
/*      */     }
/*      */     
/*  177 */     if (MapScale.MINSCALE > 1.0F) {
/*  178 */       MapScale.MINSCALE = 1.0F;
/*      */     }
/*      */     
/*  181 */     this.iBackground2Size_X = (Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_Size_X;
/*  182 */     this.iBackground2Size_Y = (Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_Size_Y;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean loadMapBG_ZoomOut() {
/*  188 */     if ((Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_Enable) {
/*  189 */       int j = loadMapBG_FileID++; if (j < this.iBackground2Size_Y) {
/*  190 */         for (int i = 0; i < this.iBackground2Size_X; i++) {
/*  191 */           this.gameMap2.add(new Image(ImageManager.loadTexture_RGB888("map/" + Game.map.getFile_ActiveMap_Path() + "background/zoomOut/" + j + "_" + i + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge));
/*      */         }
/*      */ 
/*      */         
/*  195 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/*  199 */     return false;
/*      */   }
/*      */   
/*      */   public final void loadMapBG_ZoomOut_End() {
/*  203 */     if ((Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_Enable) {
/*  204 */       this.gameMap2Size = this.gameMap2.size();
/*      */       
/*  206 */       this.iWidthOfSingleBG2 = iWidthOfMap / this.iBackground2Size_X;
/*  207 */       this.iHeightOfSingleBG2 = iHeightOfMap / this.iBackground2Size_Y;
/*      */       
/*  209 */       this.iWidthOfSingleBGTech = ((Image)this.gameMap2.get(0)).getWidth();
/*  210 */       this.iHeightOfSingleBGTech = ((Image)this.gameMap2.get(0)).getHeight();
/*      */       
/*  212 */       this.iWidthOfMapTech = 0; int i;
/*  213 */       for (i = 0; i < this.iBackground2Size_X; i++) {
/*  214 */         this.iWidthOfMapTech += ((Image)this.gameMap2.get(i)).getWidth();
/*      */       }
/*      */       
/*  217 */       this.iHeightOfMapTech = 0;
/*  218 */       for (i = 0; i < this.iBackground2Size_Y; i++) {
/*  219 */         this.iHeightOfMapTech += ((Image)this.gameMap2.get(i * this.iBackground2Size_X)).getHeight();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public final void loadMinimap() {
/*  225 */     this.minimapBG = new Image(ImageManager.loadTexture("map/" + Game.map.getFile_ActiveMap_Path() + "background/minimap/" + CFG.getRescouresPath_Short() + "minimapBG.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*  226 */     this.minimapOver = new Image(ImageManager.loadTexture("map/" + Game.map.getFile_ActiveMap_Path() + "background/minimap/" + CFG.getRescouresPath_Short() + "minimapOver.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */     
/*  228 */     this.scenarioBG = new Image(ImageManager.loadTexture("map/" + Game.map.getFile_ActiveMap_Path() + "background/minimap/" + CFG.getRescouresPath_Short() + "scenarioBG.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*  229 */     this.scenarioOver = new Image(ImageManager.loadTexture("map/" + Game.map.getFile_ActiveMap_Path() + "background/minimap/" + CFG.getRescouresPath_Short() + "scenarioOver.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*  230 */     this.scenarioMask = new Image(ImageManager.loadTexture("map/" + Game.map.getFile_ActiveMap_Path() + "background/minimap/" + CFG.getRescouresPath_Short() + "scenarioMask.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateActiveMapBGShader() {
/*      */     try {
/*  244 */       if (Game.menuManager.getInGame() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DISEASES) {
/*      */ 
/*      */         
/*  247 */         this.mapShader = new MapShader()
/*      */           {
/*      */             public void drawMap(SpriteBatch oSB) {
/*  250 */               Renderer.setBlackWhite(oSB);
/*  251 */               MapBG.this.drawMapAnimation = false;
/*      */             }
/*      */ 
/*      */             
/*      */             public void drawMapEnd(SpriteBatch oSB) {
/*  256 */               Renderer.setShaderDefault(oSB);
/*  257 */               MapBG.this.drawMapAnimation = false;
/*      */             }
/*      */           };
/*      */       } else {
/*      */         
/*  262 */         this.mapShader = new MapShader()
/*      */           {
/*      */             public void drawMap(SpriteBatch oSB) {
/*  265 */               MapBG.this.drawMapAnimation = true;
/*      */             }
/*      */ 
/*      */             
/*      */             public void drawMapEnd(SpriteBatch oSB) {
/*  270 */               MapBG.this.drawMapAnimation = true;
/*      */             }
/*      */           };
/*      */       } 
/*  274 */     } catch (Exception ex) {
/*  275 */       this.mapShader = new MapShader()
/*      */         {
/*      */           public void drawMap(SpriteBatch oSB) {
/*  278 */             MapBG.this.drawMapAnimation = true;
/*      */           }
/*      */ 
/*      */           
/*      */           public void drawMapEnd(SpriteBatch oSB) {
/*  283 */             MapBG.this.drawMapAnimation = true;
/*      */           }
/*      */         };
/*      */     } 
/*      */   }
/*      */   
/*      */   protected final void drawMap(SpriteBatch oSB, int nPosX, int nPosY) {
/*  290 */     this.worldMap.drawMap(oSB, nPosX, nPosY);
/*      */   }
/*      */   
/*      */   protected final void drawMapBorder(SpriteBatch oSB, int nPosX, int nPosY) {
/*  294 */     this.worldMap.drawMapBorder(oSB, nPosX, nPosY);
/*      */   }
/*      */   
/*      */   public static class ConfigJson
/*      */   {
/*      */     String Age_of_History;
/*      */     ArrayList Data;
/*      */   }
/*      */   
/*      */   public static class OutsideMapImage {
/*      */     String imageFileName;
/*      */     float fPosX_Percentage;
/*      */     float fPosY_Percentage;
/*      */     float fScale;
/*      */   }
/*      */   
/*      */   public MapBG() {
/*  311 */     this.outsideMapImagesData = new ArrayList<>();
/*  312 */     this.outsideMapImages = new ArrayList<>();
/*  313 */     this.outsideMapImagesSize = 0;
/*      */     
/*  315 */     this.outsideMapImagesData_Below = new ArrayList<>();
/*  316 */     this.outsideMapImages_Below = new ArrayList<>();
/*  317 */     this.outsideMapImagesSize_Below = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  325 */     this.mapBorder = new MapBorder();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  421 */     this.worldMap = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  428 */     this.drawMapAnimation = true;
/*      */     
/*  430 */     this.iBGID = 0;
/*  431 */     this.animationTime = 0L;
/*  432 */     this.inAnimation = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  740 */     this.isOutsideInView = false;
/*  741 */     this.isOutsideInView_Bot = false;
/*      */     
/*  743 */     this.outsideScale = 1.0F;
/*  744 */     this.outsideScale2 = 1.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  985 */     this.ALPHA_MINIMAPS = 220;
/*  986 */     this.EXTRA_XY = 0.125F;
/*      */ 
/*      */     
/*  989 */     this.iMinimapScaled_PosX = 0;
/*  990 */     this.iMinimapScaled_PosY = 0;
/*  991 */     this.iMinimapScaled_Width = 1;
/*  992 */     this.iMinimapScaled_Height = 1;
/*      */     
/*  994 */     this.fMinimapScaled_Scale = 1.0F;
/*      */     
/*  996 */     this.minimapBelowZero = false;
/*      */ 
/*      */ 
/*      */     
/* 1000 */     this.iPreviewScaled_PosX = 0;
/* 1001 */     this.iPreviewScaled_PosY = 0;
/* 1002 */     this.iPreviewScaled_Width = 1;
/* 1003 */     this.iPreviewScaled_Height = 1;
/*      */     
/* 1005 */     this.fPreviewScaled_Scale = 1.0F;
/*      */     
/* 1007 */     this.PreviewBelowZero = false; updateActiveMapBGShader(); updateWorldMap(); } public static class MapBorder {
/*      */     public int ShadowY; public int OutsideTheMapMaxY_Over; public int OutsideTheMapMaxY_Below; } public final void loadMapBorder() { Json json = new Json(); FileHandle file = FileManager.loadFile("gfx/map/MapBorder.json"); this.mapBorder = (MapBorder)json.fromJson(MapBorder.class, file); loadOutsideMapImages(); loadOutsideMapImages_Below(); } private final void loadOutsideMapImages() { try { FileHandle fileList = FileManager.loadFile("gfx/map/OutsideMapImages_Over.json"); String fileContent = fileList.readString(); Json json = new Json(); json.setElementType(ConfigJson.class, "Data", OutsideMapImage.class); ConfigJson data = (ConfigJson)json.fromJson(ConfigJson.class, fileContent); for (Object e : data.Data) { OutsideMapImage tempData = (OutsideMapImage)e; this.outsideMapImagesData.add(tempData); this.outsideMapImages.add(new Image(ImageManager.loadTexture("gfx/map/" + tempData.imageFileName))); int tID = this.outsideMapImagesData.size() - 1; ((OutsideMapImage)this.outsideMapImagesData.get(tID)).fPosX_Percentage = getWidth() * ((OutsideMapImage)this.outsideMapImagesData.get(tID)).fPosX_Percentage - ((int)(((Image)this.outsideMapImages.get(tID)).getWidth() * ((OutsideMapImage)this.outsideMapImagesData.get(tID)).fScale) / 2); if (((OutsideMapImage)this.outsideMapImagesData.get(tID)).fPosX_Percentage > getWidth()) ((OutsideMapImage)this.outsideMapImagesData.get(tID)).fPosX_Percentage = (getWidth() - ((Image)this.outsideMapImages.get(tID)).getWidth() - CFG.PADDING * 4);  if (((OutsideMapImage)this.outsideMapImagesData.get(tID)).fPosY_Percentage >= 1.0F) { ((OutsideMapImage)this.outsideMapImagesData.get(tID)).fPosY_Percentage = (this.mapBorder.OutsideTheMapMaxY_Over - (int)(((Image)this.outsideMapImages.get(tID)).getHeight() * ((OutsideMapImage)this.outsideMapImagesData.get(tID)).fScale)); continue; }  ((OutsideMapImage)this.outsideMapImagesData.get(tID)).fPosY_Percentage = this.mapBorder.OutsideTheMapMaxY_Over * ((OutsideMapImage)this.outsideMapImagesData.get(tID)).fPosY_Percentage - ((int)(((Image)this.outsideMapImages.get(tID)).getHeight() * ((OutsideMapImage)this.outsideMapImagesData.get(tID)).fScale) / 2); }  this.outsideMapImagesSize = this.outsideMapImages.size(); } catch (Exception ex) { CFG.exceptionStack(ex); }  } private final void loadOutsideMapImages_Below() { try { FileHandle fileList = FileManager.loadFile("gfx/map/OutsideMapImages_Below.json"); String fileContent = fileList.readString(); Json json = new Json(); json.setElementType(ConfigJson.class, "Data", OutsideMapImage.class); ConfigJson data = (ConfigJson)json.fromJson(ConfigJson.class, fileContent); for (Object e : data.Data) { OutsideMapImage tempData = (OutsideMapImage)e; this.outsideMapImagesData_Below.add(tempData); this.outsideMapImages_Below.add(new Image(ImageManager.loadTexture("gfx/map/" + tempData.imageFileName))); int tID = this.outsideMapImagesData_Below.size() - 1; ((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fPosX_Percentage = getWidth() * ((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fPosX_Percentage - ((int)(((Image)this.outsideMapImages_Below.get(tID)).getWidth() * ((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fScale) / 2); if (((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fPosX_Percentage > getWidth()) ((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fPosX_Percentage = (getWidth() - ((Image)this.outsideMapImages_Below.get(tID)).getWidth() - CFG.PADDING * 4);  if (((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fPosY_Percentage <= 0.01F) ((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fPosY_Percentage = 0.0F;  if (((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fPosY_Percentage >= 1.0F) { ((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fPosY_Percentage = (this.mapBorder.OutsideTheMapMaxY_Below - (int)(((Image)this.outsideMapImages_Below.get(tID)).getHeight() * ((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fScale)); } else { ((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fPosY_Percentage = this.mapBorder.OutsideTheMapMaxY_Below * ((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fPosY_Percentage - ((int)(((Image)this.outsideMapImages_Below.get(tID)).getHeight() * ((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fScale) / 2); }  if (((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fPosY_Percentage + ((Image)this.outsideMapImages_Below.get(tID)).getHeight() * ((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fScale > this.mapBorder.OutsideTheMapMaxY_Below) ((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fPosY_Percentage = (this.mapBorder.OutsideTheMapMaxY_Below - CFG.PADDING * 2);  if (((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fPosY_Percentage < 0.0F) ((OutsideMapImage)this.outsideMapImagesData_Below.get(tID)).fPosY_Percentage = 0.0F;  }  this.outsideMapImagesSize_Below = this.outsideMapImages_Below.size(); } catch (Exception ex) { CFG.exceptionStack(ex); }  } public final void updateWorldMap() { if (this.gameMapSize == 0 || Game.menuManager.getInInitGameMenu() || Game.menuManager.getInInitGame_Menus() || Game.menuManager.getInMainMenu() || Game.menuManager.getInLoadGamesList() || Game.menuManager.getInLoadScenario()) { this.worldMap = new WorldMap() { public void drawMap(SpriteBatch oSB, int nPosX, int nPosY) {} public void drawMapBorder(SpriteBatch oSB, int nPosX, int nPosY) {} }
/*      */         ; } else if (Game.map.isWorldMap(Game.map.getActiveMapID())) { if ((Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_Enable) { this.worldMap = new WorldMap() { public void drawMap(SpriteBatch oSB, int nPosX, int nPosY) { try { if (MapBG.this.drawMapAnimation) { if (Game.mapScale.getCurrentScale() > (Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_Scale) { if (MapBG.this.iBGID == 1) { MapBG.this.iBGID = 0; MapBG.this.updateBGAnimationTime(); }  if (MapBG.this.inAnimation) { if (CFG.currentTimeMillis < MapBG.this.animationTime + (Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_AnimationDuration) { MapBG.this.drawMapBG_Sea(oSB, nPosX, nPosY, 1.0F * (float)(CFG.currentTimeMillis - MapBG.this.animationTime) / (Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_AnimationDuration); MapBG.this.drawMapBG(oSB, nPosX, nPosY, 1.0F); oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F - 1.0F * (float)(CFG.currentTimeMillis - MapBG.this.animationTime) / (Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_AnimationDuration)); MapBG.this.drawMapBG2(oSB, nPosX, nPosY); oSB.setColor(Color.WHITE); } else { MapBG.this.drawMapBG_Sea(oSB, nPosX, nPosY, 1.0F); MapBG.this.inAnimation = false; MapBG.this.drawMapBG(oSB, nPosX, nPosY, 1.0F); }  } else { MapBG.this.drawMapBG_Sea(oSB, nPosX, nPosY, 1.0F); MapBG.this.drawMapBG(oSB, nPosX, nPosY, 1.0F); }  } else { if (MapBG.this.iBGID == 0) { MapBG.this.iBGID = 1; MapBG.this.updateBGAnimationTime(); }  if (MapBG.this.inAnimation) { if (CFG.currentTimeMillis < MapBG.this.animationTime + (Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_AnimationDuration) { MapBG.this.drawMapBG2(oSB, nPosX, nPosY); MapBG.this.drawMapBG(oSB, nPosX, nPosY, 1.0F - 1.0F * (float)(CFG.currentTimeMillis - MapBG.this.animationTime) / (Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_AnimationDuration); oSB.setColor(Color.WHITE); } else { MapBG.this.inAnimation = false; MapBG.this.drawMapBG2(oSB, nPosX, nPosY); }  } else { MapBG.this.drawMapBG2(oSB, nPosX, nPosY); }  }  } else { MapBG.this.drawMapBG_Sea(oSB, nPosX, nPosY, 1.0F); MapBG.this.drawMapBG(oSB, nPosX, nPosY, 1.0F); }  } catch (Exception ex) { CFG.exceptionStack(ex); }  } public void drawMapBorder(SpriteBatch oSB, int nPosX, int nPosY) { MapBG.this.drawOutsideTheMap_Over(oSB, nPosX, nPosY); MapBG.this.drawOutsideTheMap_Below(oSB, nPosX, nPosY); } }
/*      */           ; } else { this.worldMap = new WorldMap() { public void drawMap(SpriteBatch oSB, int nPosX, int nPosY) { try { MapBG.this.drawMapBG_Sea(oSB, nPosX, nPosY, 1.0F); MapBG.this.drawMapBG(oSB, nPosX, nPosY, 1.0F); } catch (Exception ex) { CFG.exceptionStack(ex); }  } public void drawMapBorder(SpriteBatch oSB, int nPosX, int nPosY) { MapBG.this.drawOutsideTheMap_Over(oSB, nPosX, nPosY); MapBG.this.drawOutsideTheMap_Below(oSB, nPosX, nPosY); } }
/*      */           ; }  } else { this.worldMap = new WorldMap() { public void drawMap(SpriteBatch oSB, int nPosX, int nPosY) { try { for (int j = MapBG.this.iBackgroundSize_Y - 1, currID = MapBG.this.gameMapSize - 1, tempHeight = MapBG.iHeightOfMap - MapBG.this.iHeightOfSingleBG * MapBG.this.iMapScale; j >= 0; j--) { int tempWidth = MapBG.iWidthOfMap; for (int i = MapBG.this.iBackgroundSize_X - 1; i >= 0; i--) { ((Image)MapBG.this.gameMap.get(currID)).draw(oSB, nPosX + tempWidth - ((Image)MapBG.this.gameMap.get(currID)).getWidth() * MapBG.this.iMapScale, nPosY + tempHeight, MapBG.this.iMapScaleBG); tempWidth -= ((Image)MapBG.this.gameMap.get(currID)).getWidth() * MapBG.this.iMapScale; currID--; }  tempHeight -= MapBG.this.iHeightOfSingleBG * MapBG.this.iMapScale; }  Game.mapOver.drawMapOverlay(oSB, nPosX, nPosY, 1.0F); } catch (Exception ex) { CFG.exceptionStack(ex); }  } public void drawMapBorder(SpriteBatch oSB, int nPosX, int nPosY) { if (-nPosY + (int)Math.ceil((CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale())) > MapBG.this.getHeight()) { ImageManager.getImage(Images.map_border).draw2(oSB, nPosX + MapBG.this.mapBorder.ShadowY - ImageManager.getImage(Images.map_border).getHeight(), -ImageManager.getImage(Images.map_border).getHeight(), MapBG.this.getHeight() + nPosY, ImageManager.getImage(Images.map_border).getHeight(), -nPosY, 0, 270.0F, false, true); ImageManager.getImage(Images.map_border).draw2(oSB, nPosX - MapBG.this.mapBorder.ShadowY + MapBG.this.getWidth(), -ImageManager.getImage(Images.map_border).getHeight(), MapBG.this.getHeight() + nPosY, ImageManager.getImage(Images.map_border).getHeight(), -nPosY, 0, 270.0F, false, false); } else { ImageManager.getImage(Images.map_border).draw2(oSB, nPosX + MapBG.this.mapBorder.ShadowY - ImageManager.getImage(Images.map_border).getHeight(), -ImageManager.getImage(Images.map_border).getHeight(), (int)Math.ceil((CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale())), ImageManager.getImage(Images.map_border).getHeight(), -nPosY, 0, 270.0F, false, true); ImageManager.getImage(Images.map_border).draw2(oSB, nPosX - MapBG.this.mapBorder.ShadowY + MapBG.this.getWidth(), -ImageManager.getImage(Images.map_border).getHeight(), (int)Math.ceil((CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale())), ImageManager.getImage(Images.map_border).getHeight(), -nPosY, 0, 270.0F, false, false); }  MapBG.this.drawOutsideTheMap_Over(oSB, nPosX, nPosY); MapBG.this.drawOutsideTheMap_Below(oSB, nPosX, nPosY); } }
/*      */         ; }  } private final void updateBGAnimationTime() { if (this.inAnimation) { this.animationTime = CFG.currentTimeMillis - (Game.map.getActiveMap_MapData()).mapData.BackgroundZoomOut_AnimationDuration - CFG.currentTimeMillis - this.animationTime; } else { this.animationTime = CFG.currentTimeMillis; }  this.inAnimation = true; } public static MapBGSea mapBGSea = new MapBGSea() { public void drawMapSea(SpriteBatch oSB, int nPosX, int nPosY, float fAlpha) {} }
/* 1013 */   ; public boolean isOutsideInView; public boolean isOutsideInView_Bot; public float outsideScale; public float outsideScale2; public final int ALPHA_MINIMAPS = 220; public final float EXTRA_XY = 0.125F; public int iMinimapScaled_PosX; public int iMinimapScaled_PosY; public int iMinimapScaled_Width; public int iMinimapScaled_Height; public float fMinimapScaled_Scale; public boolean minimapBelowZero; public int iPreviewScaled_PosX; public int iPreviewScaled_PosY; public int iPreviewScaled_Width; public int iPreviewScaled_Height; public float fPreviewScaled_Scale; public boolean PreviewBelowZero; public void updateMapBGSea() { if (CFG.isDesktop() || !GameValues.value.MOBILE_DISABLE_SEA_WAVES) { mapBGSea = new MapBGSea() { public void drawMapSea(SpriteBatch oSB, int nPosX, int nPosY, float fAlpha) { oSB.setColor(new Color(Renderer.BACKGROUND_COLOR.r, Renderer.BACKGROUND_COLOR.g, Renderer.BACKGROUND_COLOR.b, ((Map_Data)Game.map.lMaps.get(Game.map.getActiveMapID())).mapData.SeaOverAlpha * fAlpha * Math.min(1.0F, Game.mapScale.getCurrentScale()))); Game.mapOverSea.drawMapOverlaySea(oSB, nPosX, nPosY, fAlpha); oSB.setColor(Color.WHITE); Renderer.setShaderWater2(oSB); ImageManager.getImage(Images.waves).draw2(oSB, 0, 0, (int)(CFG.GAME_WIDTH / Game.mapScale.getCurrentScale()), (int)(CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale()), -nPosX, -nPosY); Renderer.setShaderDefault(oSB); } }; } else { mapBGSea = new MapBGSea() { public void drawMapSea(SpriteBatch oSB, int nPosX, int nPosY, float fAlpha) {} }; }  } protected final void drawMap(SpriteBatch oSB, int nPosX, int nPosY, float scale) { scale *= this.iMapScale;
/*      */     
/* 1015 */     for (int j = this.iBackgroundSize_Y - 1, currID = this.gameMapSize - 1, tempHeight = (int)(iHeightOfMap - this.iHeightOfSingleBG * scale); j >= 0; j--)
/* 1016 */     { int tempWidth = iWidthOfMap;
/*      */       
/* 1018 */       for (int i = this.iBackgroundSize_X - 1; i >= 0; i--) {
/*      */         
/* 1020 */         ((Image)this.gameMap.get(currID)).draw(oSB, nPosX + tempWidth - (int)(((Image)this.gameMap.get(currID)).getWidth() * scale), nPosY + tempHeight, scale);
/*      */         
/* 1022 */         tempWidth = (int)(tempWidth - ((Image)this.gameMap.get(currID)).getWidth() * scale);
/*      */         
/* 1024 */         currID--;
/*      */       } 
/*      */       
/* 1027 */       tempHeight = (int)(tempHeight - this.iHeightOfSingleBG * scale); }  }
/*      */   private final void drawMapBG_Sea(SpriteBatch oSB, int nPosX, int nPosY, float fAlpha) { mapBGSea.drawMapSea(oSB, nPosX, nPosY, fAlpha); }
/*      */   private final void drawMapBG(SpriteBatch oSB, int nPosX, int nPosY, float fAlpha) { oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha)); this.mapShader.drawMap(oSB); if (this.secondSideOfMap) for (int i = this.iBackgroundSize_Y - 1, k = this.gameMapSize - 1, m = iHeightOfMap - this.iHeightOfSingleBG_xMapScale; i >= 0; i--) { if (Game.inViewY(m, m + this.iHeightOfSingleBG_xMapScale)) { int tempWidth = iWidthOfMap * 2; for (int n = this.iBackgroundSize_X - 1; n >= 0; n--) { if (Game.inViewX(tempWidth - this.iWidthOfSingleBG_xMapScale, tempWidth) || Game.inViewX2(tempWidth - this.iWidthOfSingleBG_xMapScale, tempWidth)) ((Image)this.gameMap.get(k)).draw(oSB, nPosX + tempWidth - this.iWidthOfSingleBG_xMapScale, nPosY + m, this.iMapScaleBG);  tempWidth -= this.iWidthOfSingleBG_xMapScale; k--; }  } else { k -= this.iBackgroundSize_X; }  m -= this.iHeightOfSingleBG_xMapScale; }   for (int j = this.iBackgroundSize_Y - 1, currID = this.gameMapSize - 1, tempHeight = iHeightOfMap - this.iHeightOfSingleBG_xMapScale; j >= 0; j--) { if (Game.inViewY(tempHeight, tempHeight + this.iHeightOfSingleBG_xMapScale)) { int tempWidth = iWidthOfMap; for (int i = this.iBackgroundSize_X - 1; i >= 0; i--) { if (Game.inViewX(tempWidth - this.iWidthOfSingleBG_xMapScale, tempWidth) || Game.inViewX2(tempWidth - this.iWidthOfSingleBG_xMapScale, tempWidth)) ((Image)this.gameMap.get(currID)).draw(oSB, nPosX + tempWidth - this.iWidthOfSingleBG_xMapScale, nPosY + tempHeight, this.iMapScaleBG);  tempWidth -= this.iWidthOfSingleBG_xMapScale; currID--; }  } else { currID -= this.iBackgroundSize_X; }  tempHeight -= this.iHeightOfSingleBG_xMapScale; }  this.mapShader.drawMapEnd(oSB); Game.mapOver.drawMapOverlay(oSB, nPosX, nPosY, fAlpha); }
/*      */   private final void drawMapBG2(SpriteBatch oSB, int nPosX, int nPosY) { this.mapShader.drawMap(oSB); if (this.secondSideOfMap) for (int i = this.iBackground2Size_Y - 1, k = this.gameMap2Size - 1, m = iHeightOfMap - this.iHeightOfSingleBG2; i >= 0; i--) { int tempWidth = iWidthOfMap * 2; for (int n = this.iBackground2Size_X - 1; n >= 0; n--) { ((Image)this.gameMap2.get(k)).draw(oSB, nPosX + tempWidth - this.iWidthOfSingleBG2, nPosY + m, this.iWidthOfSingleBG2, this.iHeightOfSingleBG2); tempWidth -= this.iWidthOfSingleBG2; k--; }  m -= this.iHeightOfSingleBG2; }   for (int j = this.iBackground2Size_Y - 1, currID = this.gameMap2Size - 1, tempHeight = iHeightOfMap - this.iHeightOfSingleBG2; j >= 0; j--) { int tempWidth = iWidthOfMap; for (int i = this.iBackground2Size_X - 1; i >= 0; i--) { ((Image)this.gameMap2.get(currID)).draw(oSB, nPosX + tempWidth - this.iWidthOfSingleBG2, nPosY + tempHeight, this.iWidthOfSingleBG2, this.iHeightOfSingleBG2); tempWidth -= this.iWidthOfSingleBG2; currID--; }  tempHeight -= this.iHeightOfSingleBG2; }  this.mapShader.drawMapEnd(oSB); }
/*      */   public final void drawMapBG2_TechTree(SpriteBatch oSB, int nPosX, int nPosY) { for (int j = this.iBackground2Size_Y - 1, currID = this.gameMap2Size - 1, tempHeight = this.iHeightOfMapTech - this.iHeightOfSingleBGTech; j >= 0; j--) { int tempWidth = this.iWidthOfMapTech; for (int i = this.iBackground2Size_X - 1; i >= 0; i--) { ((Image)this.gameMap2.get(currID)).draw(oSB, nPosX + tempWidth - this.iWidthOfSingleBGTech, nPosY + tempHeight, this.iWidthOfSingleBGTech, this.iHeightOfSingleBGTech); tempWidth -= this.iWidthOfSingleBGTech; currID--; }  tempHeight -= this.iHeightOfSingleBGTech; }  }
/* 1032 */   private final int drawOutsideTheMap_Shadow() { return this.mapBorder.ShadowY * 3; } public void updateOutsideTheMap_Scale() { if ((this.isOutsideInView || this.isOutsideInView_Bot) && Math.abs(this.outsideScale2 - Game.mapScale.getCurrentScale()) < 0.245F) return;  this.outsideScale2 = Game.mapScale.getCurrentScale(); if (Game.mapScale.getCurrentScale() >= 0.95F) { this.outsideScale = 1.0F; return; }  this.outsideScale = 1.0F / Game.mapScale.getCurrentScale(); } private final void drawOutsideTheMap_Over(SpriteBatch oSB, int nPosX, int nPosY) { if (Game.mapCoords.getPosY() < -this.mapBorder.ShadowY) { this.isOutsideInView = false; return; }  updateOutsideTheMap_Scale(); this.isOutsideInView = true; ImageManager.getImage(Images.outsideMap).draw2_Scale(oSB, nPosX, nPosY - this.mapBorder.OutsideTheMapMaxY_Over - ImageManager.getImage(Images.map_border).getHeight() + this.mapBorder.ShadowY, getWidth() * 2, this.mapBorder.OutsideTheMapMaxY_Over, this.outsideScale); oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F)); ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY - this.mapBorder.OutsideTheMapMaxY_Over / 2, getWidth() * 2, this.mapBorder.OutsideTheMapMaxY_Over / 2, false, true); oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F)); ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY - this.mapBorder.OutsideTheMapMaxY_Over - ImageManager.getImage(Images.map_border).getHeight(), getWidth() * 2, this.mapBorder.OutsideTheMapMaxY_Over / 8, false, false); oSB.setColor(Color.WHITE); drawOutsideTheMap_OverImages(oSB, nPosX, nPosY); if (Game.mapCoords.getSecondSideOfMap()) drawOutsideTheMap_OverImages(oSB, nPosX + getWidth(), nPosY);  ImageManager.getImage(Images.map_border).draw2(oSB, 0, nPosY + this.mapBorder.ShadowY - ImageManager.getImage(Images.map_border).getHeight(), (int)Math.ceil((CFG.GAME_WIDTH / Game.mapScale.getCurrentScale())), ImageManager.getImage(Images.map_border).getHeight(), -nPosX, 0); } private final void drawOutsideTheMap_OverImages(SpriteBatch oSB, int nPosX, int nPosY) { for (int i = 0; i < this.outsideMapImagesSize; i++) ((Image)this.outsideMapImages.get(i)).draw(oSB, nPosX + (int)((OutsideMapImage)this.outsideMapImagesData.get(i)).fPosX_Percentage, nPosY - this.mapBorder.OutsideTheMapMaxY_Over - ImageManager.getImage(Images.map_border).getHeight() + this.mapBorder.ShadowY + (int)((OutsideMapImage)this.outsideMapImagesData.get(i)).fPosY_Percentage, ((OutsideMapImage)this.outsideMapImagesData.get(i)).fScale);  } private final void drawOutsideTheMap_Below(SpriteBatch oSB, int nPosX, int nPosY) { if (-Game.mapCoords.getPosY() + CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale() < (getHeight() - this.mapBorder.ShadowY)) { this.isOutsideInView_Bot = false; return; }  updateOutsideTheMap_Scale(); this.isOutsideInView_Bot = true; ImageManager.getImage(Images.outsideMap).draw2_Scale(oSB, nPosX, nPosY + getHeight() + ImageManager.getImage(Images.map_border).getHeight() - this.mapBorder.ShadowY, getWidth() * 2, this.mapBorder.OutsideTheMapMaxY_Below, false, true, this.outsideScale); oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F)); ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY + getHeight() + ImageManager.getImage(Images.map_border).getHeight() - this.mapBorder.ShadowY, getWidth() * 2, this.mapBorder.OutsideTheMapMaxY_Below / 2); oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.55F)); ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY + getHeight() + ImageManager.getImage(Images.map_border).getHeight() - this.mapBorder.ShadowY + this.mapBorder.OutsideTheMapMaxY_Below - this.mapBorder.OutsideTheMapMaxY_Below / 8, getWidth() * 2, this.mapBorder.OutsideTheMapMaxY_Below / 8, false, true); oSB.setColor(Color.WHITE); drawOutsideTheMap_BelowImages(oSB, nPosX, nPosY); if (Game.mapCoords.getSecondSideOfMap()) drawOutsideTheMap_BelowImages(oSB, nPosX + getWidth(), nPosY);  ImageManager.getImage(Images.map_border).draw2(oSB, 0, nPosY - this.mapBorder.ShadowY + getHeight(), (int)Math.ceil((CFG.GAME_WIDTH / Game.mapScale.getCurrentScale())), ImageManager.getImage(Images.map_border).getHeight(), -nPosX, 0, 0.0F, false, true); } private final void drawOutsideTheMap_BelowImages(SpriteBatch oSB, int nPosX, int nPosY) { for (int i = 0; i < this.outsideMapImagesSize_Below; i++) ((Image)this.outsideMapImages_Below.get(i)).draw(oSB, nPosX + (int)((OutsideMapImage)this.outsideMapImagesData_Below.get(i)).fPosX_Percentage, nPosY + getHeight() + ImageManager.getImage(Images.map_border).getHeight() - this.mapBorder.ShadowY + (int)((OutsideMapImage)this.outsideMapImagesData_Below.get(i)).fPosY_Percentage, ((OutsideMapImage)this.outsideMapImagesData_Below.get(i)).fScale);  } public int getWidth() { return iWidthOfMap; } public int getHeight() { return iHeightOfMap; } public int getWidth_Real() { return this.iWidthOfMap_Real; } public int getHeight_Real() { return this.iHeightOfMap_Real; } public final void dispose() { int i; for (i = 0; i < this.gameMap.size(); i++) ((Image)this.gameMap.get(i)).getTexture().dispose();  this.gameMap.clear(); this.gameMapSize = 0; for (i = 0; i < this.gameMap2.size(); i++) ((Image)this.gameMap2.get(i)).getTexture().dispose();  this.gameMap2.clear(); this.gameMap2Size = 0; iWidthOfMap = iHeightOfMap = 0; if (this.minimapBG != null) { this.minimapBG.dispose(); this.minimapBG = null; }  if (this.minimapOver != null) { this.minimapOver.dispose(); this.minimapOver = null; }  if (this.scenarioMask != null) { this.scenarioMask.dispose(); this.scenarioMask = null; }  if (this.scenarioBG != null) { this.scenarioBG.dispose(); this.scenarioBG = null; }  if (this.scenarioOver != null) { this.scenarioOver.dispose(); this.scenarioOver = null; }  } protected final void updateMinimapScaleXY() { updateMinimapScaleX(); updateMinimapScaleY(); } protected final void updateMinimapScaleX() { this.fMinimapScaleX = getWidth() / this.iMinimapWidth; } protected final void updateMinimapScaleY() { this.fMinimapScaleY = getHeight() / this.iMinimapHeight; } public final void updateMinimapResolution() { this.iMinimapHeight = this.minimapBG.getHeight(); updateMinimapScaleY(); this.iMinimapWidth = (int)(getWidth() / this.fMinimapScaleY); updateMinimapScaleX(); } public final float getMinimapScaled_ScaleX() { return this.iMinimapScaled_Width / this.iMinimapWidth; } public final float getMinimapScaled_ScaleY() { return this.iMinimapScaled_Height / this.iMinimapHeight; } protected final void updatePreviewScaleX() { this.fPreviewScaleX = getWidth() / this.iPreviewWidth; } protected final void updatePreviewScaleY() { this.fPreviewScaleY = getHeight() / this.iPreviewHeight; } public final void updatePreviewResolution() { this.iPreviewHeight = this.scenarioBG.getHeight(); updatePreviewScaleY(); this.iPreviewWidth = (int)(getWidth() / this.fPreviewScaleY); updatePreviewScaleX(); } public final float getPreviewScaled_ScaleX() { return this.iPreviewScaled_Width / this.iPreviewWidth; } public final float getPreviewScaled_ScaleY() { return this.iPreviewScaled_Height / this.iPreviewHeight; } public final void drawMinimapTexture_Generate(SpriteBatch oSB) { if (this.minimapOfCivilizations == null && !Game.menuManager.getInInitGameMenu() && !Game.menuManager.getInInitGame_Menus() && !Game.menuManager.getInLoadScenario() && this.gameMap.size() > 0) {
/*      */       try {
/* 1034 */         int extraScale = 1;
/*      */         
/*      */         try {
/* 1037 */           Renderer.clipView_End(oSB);
/*      */           try {
/* 1039 */             oSB.end();
/* 1040 */           } catch (Exception ex) {
/* 1041 */             oSB.begin();
/* 1042 */             oSB.end();
/*      */           } 
/*      */           
/* 1045 */           this.minimapBelowZero = false;
/*      */ 
/*      */           
/* 1048 */           int tMinX = getWidth();
/* 1049 */           int tMaxX = -getWidth();
/* 1050 */           int tMinY = getHeight();
/* 1051 */           int tMaxY = 0;
/*      */           
/* 1053 */           int numOfProvinces = 0;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1124 */           tMinX = 0;
/* 1125 */           tMinY = 0;
/* 1126 */           tMaxX = getWidth();
/* 1127 */           tMaxY = getHeight();
/*      */ 
/*      */           
/* 1130 */           int tempExtra = (int)((tMaxX - tMinX) * 0.125F);
/*      */           
/* 1132 */           tMinX -= tempExtra;
/* 1133 */           tMaxX += tempExtra;
/*      */           
/* 1135 */           tempExtra = (int)((tMaxY - tMinY) * 0.125F);
/*      */           
/* 1137 */           tMinY -= tempExtra;
/* 1138 */           tMaxY += tempExtra;
/*      */           
/* 1140 */           if (tMinY < 0) {
/* 1141 */             tMinY = 0;
/*      */           }
/*      */           
/* 1144 */           int tPosX = 0;
/* 1145 */           int tPosY = 0;
/* 1146 */           float tScale = 1.0F;
/*      */           
/* 1148 */           tPosX = tMinX;
/* 1149 */           tPosY = tMinY;
/*      */ 
/*      */ 
/*      */           
/* 1153 */           int tWidth = tMaxX - tMinX;
/* 1154 */           int tHeight = tMaxY - tMinY;
/*      */ 
/*      */           
/* 1157 */           if ((tMaxX - tMinX) / getWidth() >= (tMaxY - tMinY) / getHeight()) {
/*      */             
/* 1159 */             tHeight = (int)((tMaxX - tMinX) / getWidth() * getHeight());
/*      */             
/* 1161 */             tPosY = tMinY + (tMaxY - tMinY) / 2 - tHeight / 2;
/*      */             
/* 1163 */             tScale = getHeight() / (tMaxX - tMinX) / getWidth() * getHeight();
/*      */           } else {
/*      */             
/* 1166 */             tWidth = (int)((tMaxY - tMinY) / getHeight() * getWidth());
/*      */             
/* 1168 */             tPosX = tMinX + (tMaxX - tMinX) / 2 - tWidth / 2;
/*      */             
/* 1170 */             tScale = getWidth() / (tMaxY - tMinY) / getHeight() * getWidth();
/*      */           } 
/*      */           
/* 1173 */           tPosY = Math.max(0, tPosY);
/*      */           
/* 1175 */           if (tWidth / getWidth() >= 0.95F || tHeight / getHeight() >= 0.95F || tMinY < 0 || tMaxY >= getHeight()) {
/* 1176 */             tPosX = 0;
/* 1177 */             tPosY = 0;
/* 1178 */             tScale = 1.0F;
/* 1179 */             tWidth = getWidth();
/* 1180 */             tHeight = getHeight();
/*      */           } 
/*      */           
/* 1183 */           this.iMinimapScaled_PosX = tPosX;
/* 1184 */           this.iMinimapScaled_PosY = tPosY;
/* 1185 */           this.iMinimapScaled_Width = tWidth;
/* 1186 */           this.iMinimapScaled_Height = tHeight;
/* 1187 */           this.fMinimapScaled_Scale = tScale;
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1192 */           Renderer.viewport.setWorldSize(CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/* 1193 */           Renderer.viewport.apply();
/* 1194 */           Renderer.camera.setToOrtho(true, CFG.GAME_WIDTH, -CFG.GAME_HEIGHT);
/* 1195 */           oSB.setProjectionMatrix(Renderer.camera.combined);
/*      */           
/*      */           try {
/* 1198 */             oSB.begin();
/* 1199 */           } catch (Exception ex) {
/* 1200 */             oSB.end();
/* 1201 */             oSB.begin();
/*      */           } 
/* 1203 */           this.minimapBG.draw(oSB, 0, 0, this.iMinimapWidth * extraScale, this.iMinimapHeight * extraScale);
/*      */           try {
/* 1205 */             oSB.end();
/* 1206 */           } catch (Exception ex) {
/* 1207 */             oSB.begin();
/* 1208 */             oSB.end();
/*      */           } 
/*      */           
/* 1211 */           Renderer.viewport.setWorldSize(CFG.GAME_WIDTH * getWidth() / this.iMinimapWidth / extraScale, CFG.GAME_HEIGHT * getHeight() / this.iMinimapHeight / extraScale);
/* 1212 */           Renderer.viewport.apply();
/* 1213 */           Renderer.camera.setToOrtho(true, CFG.GAME_WIDTH * getWidth() / this.iMinimapWidth / extraScale, -(CFG.GAME_HEIGHT * getHeight() / this.iMinimapHeight) / extraScale);
/* 1214 */           oSB.setProjectionMatrix(Renderer.camera.combined);
/*      */           
/*      */           try {
/* 1217 */             oSB.begin();
/* 1218 */           } catch (Exception ex) {
/* 1219 */             oSB.end();
/* 1220 */             oSB.begin();
/*      */           } 
/*      */           
/* 1223 */           Renderer.clipView_Start(oSB, 0, CFG.GAME_HEIGHT, this.iMinimapWidth * extraScale, -this.iMinimapHeight * extraScale);
/*      */           
/* 1225 */           oSB.setColor(Color.WHITE);
/*      */           
/* 1227 */           oSB.setShader(Renderer.shaderDefaultProvince);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1233 */           ProvinceDraw.drawProvinces_Minimap(oSB, -((int)(tPosX * tScale)), -((int)(tPosY * tScale)), tScale, 220);
/*      */ 
/*      */           
/* 1236 */           if (tPosX + getWidth() * tScale > getWidth())
/*      */           {
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1242 */             ProvinceDraw.drawProvinces_Minimap(oSB, -((int)(tPosX * tScale)) + (int)(getWidth() * tScale), -((int)(tPosY * tScale)), tScale, 220);
/*      */           }
/*      */ 
/*      */           
/* 1246 */           if (tPosX < 0) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */             
/* 1252 */             ProvinceDraw.drawProvinces_Minimap(oSB, -((int)(tPosX * tScale)) - (int)(getWidth() * tScale), -((int)(tPosY * tScale)), tScale, 220);
/*      */ 
/*      */             
/* 1255 */             this.minimapBelowZero = true;
/*      */           } 
/*      */           
/* 1258 */           oSB.setShader(Renderer.shaderDefault);
/*      */ 
/*      */           
/* 1261 */           Renderer.clipView_End(oSB);
/*      */           
/*      */           try {
/* 1264 */             oSB.end();
/* 1265 */           } catch (Exception ex) {
/* 1266 */             oSB.begin();
/* 1267 */             oSB.end();
/*      */           } 
/*      */         } finally {
/* 1270 */           Renderer.viewport.setWorldSize(CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/* 1271 */           Renderer.viewport.apply();
/* 1272 */           Renderer.camera.setToOrtho(true, CFG.GAME_WIDTH, -CFG.GAME_HEIGHT);
/* 1273 */           oSB.setProjectionMatrix(Renderer.camera.combined);
/*      */           
/*      */           try {
/* 1276 */             oSB.begin();
/* 1277 */           } catch (Exception ex) {
/* 1278 */             oSB.end();
/* 1279 */             oSB.begin();
/*      */           } 
/*      */ 
/*      */           
/* 1283 */           this.minimapOfCivilizations = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAME_HEIGHT - this.iMinimapHeight * extraScale, this.iMinimapWidth * extraScale, this.iMinimapHeight * extraScale)));
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1288 */           oSB.setColor(Color.BLACK);
/* 1289 */           Images.pix.draw(oSB, 0, 0, this.iMinimapWidth, this.iMinimapHeight);
/* 1290 */           oSB.setColor(Color.WHITE);
/*      */ 
/*      */           
/*      */           try {
/* 1294 */             oSB.end();
/* 1295 */           } catch (Exception ex) {
/* 1296 */             oSB.begin();
/* 1297 */             oSB.end();
/*      */           } 
/*      */           
/* 1300 */           Renderer.viewport.setWorldSize(CFG.GAME_WIDTH / Game.mapScale.getCurrentScale(), CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale());
/* 1301 */           Renderer.viewport.apply();
/* 1302 */           Renderer.camera.setToOrtho(true, CFG.GAME_WIDTH / Game.mapScale.getCurrentScale(), -CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale());
/* 1303 */           oSB.setProjectionMatrix(Renderer.camera.combined);
/*      */           try {
/* 1305 */             oSB.begin();
/* 1306 */           } catch (Exception ex) {
/* 1307 */             oSB.end();
/* 1308 */             oSB.begin();
/*      */           } 
/* 1310 */           oSB.setShader(Renderer.shaderDefault);
/*      */         } 
/* 1312 */       } catch (Exception ex) {
/* 1313 */         CFG.exceptionStack(ex);
/* 1314 */         this.requestToDisposeMinimap = true;
/*      */       } 
/*      */     } }
/*      */ 
/*      */   
/*      */   public final void disposeMinimapOfCivilizations() {
/*      */     try {
/* 1321 */       if (this.minimapOfCivilizations != null) {
/* 1322 */         this.requestToDisposeMinimap = true;
/*      */       }
/* 1324 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void disposeMinimapOfCivilizations_Real() {
/*      */     try {
/* 1331 */       if (this.minimapOfCivilizations != null) {
/* 1332 */         this.minimapOfCivilizations.getTexture().dispose();
/* 1333 */         this.minimapOfCivilizations = null;
/*      */         
/* 1335 */         this.requestToDisposeMinimap = false;
/*      */       } 
/* 1337 */     } catch (Exception exception) {}
/*      */   }
/*      */ 
/*      */   
/*      */   public final void previewTexture_Generate(SpriteBatch oSB) {
/* 1342 */     if (this.previewOfCivilizations != null) {
/* 1343 */       this.previewOfCivilizations.dispose();
/* 1344 */       this.previewOfCivilizations = null;
/*      */     } 
/*      */     
/* 1347 */     if (this.previewOfCivilizations == null && this.gameMap.size() > 0)
/*      */       try {
/* 1349 */         int extraScale = 1;
/*      */         
/*      */         try {
/* 1352 */           Renderer.clipView_End(oSB);
/*      */           try {
/* 1354 */             oSB.end();
/* 1355 */           } catch (Exception ex) {
/* 1356 */             oSB.begin();
/* 1357 */             oSB.end();
/*      */           } 
/*      */           
/* 1360 */           this.minimapBelowZero = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1368 */           int numOfProvinces = 0;
/*      */           
/* 1370 */           int tMinX = 0;
/* 1371 */           int tMinY = 0;
/* 1372 */           int tMaxX = getWidth();
/* 1373 */           int tMaxY = getHeight();
/*      */           
/* 1375 */           int tempExtra = (int)((tMaxX - tMinX) * 0.125F);
/*      */           
/* 1377 */           tMinX -= tempExtra;
/* 1378 */           tMaxX += tempExtra;
/*      */           
/* 1380 */           tempExtra = (int)((tMaxY - tMinY) * 0.125F);
/*      */           
/* 1382 */           tMinY -= tempExtra;
/* 1383 */           tMaxY += tempExtra;
/*      */           
/* 1385 */           if (tMinY < 0) {
/* 1386 */             tMinY = 0;
/*      */           }
/*      */           
/* 1389 */           int tPosX = 0;
/* 1390 */           int tPosY = 0;
/* 1391 */           float tScale = 1.0F;
/*      */           
/* 1393 */           tPosX = tMinX;
/* 1394 */           tPosY = tMinY;
/*      */ 
/*      */ 
/*      */           
/* 1398 */           int tWidth = tMaxX - tMinX;
/* 1399 */           int tHeight = tMaxY - tMinY;
/*      */ 
/*      */           
/* 1402 */           if ((tMaxX - tMinX) / getWidth() >= (tMaxY - tMinY) / getHeight()) {
/*      */             
/* 1404 */             tHeight = (int)((tMaxX - tMinX) / getWidth() * getHeight());
/*      */             
/* 1406 */             tPosY = tMinY + (tMaxY - tMinY) / 2 - tHeight / 2;
/*      */             
/* 1408 */             tScale = getHeight() / (tMaxX - tMinX) / getWidth() * getHeight();
/*      */           } else {
/*      */             
/* 1411 */             tWidth = (int)((tMaxY - tMinY) / getHeight() * getWidth());
/*      */             
/* 1413 */             tPosX = tMinX + (tMaxX - tMinX) / 2 - tWidth / 2;
/*      */             
/* 1415 */             tScale = getWidth() / (tMaxY - tMinY) / getHeight() * getWidth();
/*      */           } 
/*      */           
/* 1418 */           tPosY = Math.max(0, tPosY);
/*      */           
/* 1420 */           if (tWidth / getWidth() >= 0.95F || tHeight / getHeight() >= 0.95F || tMinY < 0 || tMaxY >= getHeight()) {
/* 1421 */             tPosX = 0;
/* 1422 */             tPosY = 0;
/* 1423 */             tScale = 1.0F;
/* 1424 */             tWidth = getWidth();
/* 1425 */             tHeight = getHeight();
/*      */           } 
/*      */           
/* 1428 */           this.iPreviewScaled_PosX = tPosX;
/* 1429 */           this.iPreviewScaled_PosY = tPosY;
/* 1430 */           this.iPreviewScaled_Width = tWidth;
/* 1431 */           this.iPreviewScaled_Height = tHeight;
/* 1432 */           this.fPreviewScaled_Scale = tScale;
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1437 */           Renderer.viewport.setWorldSize(CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/* 1438 */           Renderer.viewport.apply();
/* 1439 */           Renderer.camera.setToOrtho(true, CFG.GAME_WIDTH, -CFG.GAME_HEIGHT);
/* 1440 */           oSB.setProjectionMatrix(Renderer.camera.combined);
/*      */           
/*      */           try {
/* 1443 */             oSB.begin();
/* 1444 */           } catch (Exception ex) {
/* 1445 */             oSB.end();
/* 1446 */             oSB.begin();
/*      */           } 
/* 1448 */           this.scenarioBG.draw(oSB, 0, 0, this.iPreviewWidth * extraScale, this.iPreviewHeight * extraScale);
/*      */           try {
/* 1450 */             oSB.end();
/* 1451 */           } catch (Exception ex) {
/* 1452 */             oSB.begin();
/* 1453 */             oSB.end();
/*      */           } 
/*      */           
/* 1456 */           Renderer.viewport.setWorldSize(CFG.GAME_WIDTH * getWidth() / this.iPreviewWidth / extraScale, CFG.GAME_HEIGHT * getHeight() / this.iPreviewHeight / extraScale);
/* 1457 */           Renderer.viewport.apply();
/* 1458 */           Renderer.camera.setToOrtho(true, CFG.GAME_WIDTH * getWidth() / this.iPreviewWidth / extraScale, -(CFG.GAME_HEIGHT * getHeight() / this.iPreviewHeight) / extraScale);
/* 1459 */           oSB.setProjectionMatrix(Renderer.camera.combined);
/*      */           
/*      */           try {
/* 1462 */             oSB.begin();
/* 1463 */           } catch (Exception ex) {
/* 1464 */             oSB.end();
/* 1465 */             oSB.begin();
/*      */           } 
/*      */           
/* 1468 */           Renderer.clipView_Start(oSB, 0, CFG.GAME_HEIGHT, this.iPreviewWidth * extraScale, -this.iPreviewHeight * extraScale);
/*      */           
/* 1470 */           oSB.setColor(Color.WHITE);
/*      */           
/* 1472 */           oSB.setShader(Renderer.shaderDefaultProvince);
/*      */ 
/*      */           
/* 1475 */           if (Game.FOG_OF_WAR) {
/* 1476 */             ProvinceDraw.drawProvinces_FogOfWarDiscovery(oSB, -((int)(tPosX * tScale)), -((int)(tPosY * tScale)), tScale, 220);
/*      */           } else {
/* 1478 */             ProvinceDraw.drawProvinces(oSB, -((int)(tPosX * tScale)), -((int)(tPosY * tScale)), tScale, 220);
/*      */           } 
/*      */           
/* 1481 */           if (tPosX + getWidth() * tScale > getWidth())
/*      */           {
/*      */             
/* 1484 */             if (Game.FOG_OF_WAR) {
/* 1485 */               ProvinceDraw.drawProvinces_FogOfWarDiscovery(oSB, -((int)(tPosX * tScale)) + (int)(getWidth() * tScale), -((int)(tPosY * tScale)), tScale, 220);
/*      */             } else {
/* 1487 */               ProvinceDraw.drawProvinces(oSB, -((int)(tPosX * tScale)) + (int)(getWidth() * tScale), -((int)(tPosY * tScale)), tScale, 220);
/*      */             } 
/*      */           }
/*      */           
/* 1491 */           if (tPosX < 0) {
/*      */ 
/*      */             
/* 1494 */             if (Game.FOG_OF_WAR) {
/* 1495 */               ProvinceDraw.drawProvinces_FogOfWarDiscovery(oSB, -((int)(tPosX * tScale)) - (int)(getWidth() * tScale), -((int)(tPosY * tScale)), tScale, 220);
/*      */             } else {
/* 1497 */               ProvinceDraw.drawProvinces(oSB, -((int)(tPosX * tScale)) - (int)(getWidth() * tScale), -((int)(tPosY * tScale)), tScale, 220);
/*      */             } 
/*      */             
/* 1500 */             this.minimapBelowZero = true;
/*      */           } 
/*      */           
/* 1503 */           oSB.setShader(Renderer.shaderDefault);
/*      */ 
/*      */           
/* 1506 */           Renderer.clipView_End(oSB);
/*      */           
/*      */           try {
/* 1509 */             oSB.end();
/* 1510 */           } catch (Exception ex) {
/* 1511 */             oSB.begin();
/* 1512 */             oSB.end();
/*      */           } 
/*      */         } finally {
/* 1515 */           Renderer.viewport.setWorldSize(CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/* 1516 */           Renderer.viewport.apply();
/* 1517 */           Renderer.camera.setToOrtho(true, CFG.GAME_WIDTH, -CFG.GAME_HEIGHT);
/* 1518 */           oSB.setProjectionMatrix(Renderer.camera.combined);
/*      */           
/*      */           try {
/* 1521 */             oSB.begin();
/* 1522 */           } catch (Exception ex) {
/* 1523 */             oSB.end();
/* 1524 */             oSB.begin();
/*      */           } 
/*      */ 
/*      */           
/* 1528 */           this.previewOfCivilizations = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAME_HEIGHT - this.iPreviewHeight * extraScale, this.iPreviewWidth * extraScale, this.iPreviewHeight * extraScale)));
/*      */           
/*      */           try {
/* 1531 */             this.previewOfCivilizations.getTexture().getTextureData().prepare();
/* 1532 */           } catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */           
/* 1536 */           if (FileManager.IS_MAC) {
/* 1537 */             PixmapIO.writePNG(Gdx.files.external("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "preview.png"), EditorMap_PrintMap.flipPixmap(this.previewOfCivilizations.getTexture().getTextureData().consumePixmap()));
/*      */           } else {
/* 1539 */             PixmapIO.writePNG(Gdx.files.local("map/" + Game.map.getFile_ActiveMap_Path() + "scenarios/" + ScenarioSettings.sTag + "/" + "preview.png"), EditorMap_PrintMap.flipPixmap(this.previewOfCivilizations.getTexture().getTextureData().consumePixmap()));
/*      */           } 
/*      */ 
/*      */           
/* 1543 */           oSB.setColor(Color.BLACK);
/* 1544 */           Images.pix.draw(oSB, 0, 0, this.iPreviewWidth, this.iPreviewHeight);
/* 1545 */           oSB.setColor(Color.WHITE);
/*      */ 
/*      */           
/*      */           try {
/* 1549 */             oSB.end();
/* 1550 */           } catch (Exception ex) {
/* 1551 */             oSB.begin();
/* 1552 */             oSB.end();
/*      */           } 
/*      */           
/* 1555 */           Renderer.viewport.setWorldSize(CFG.GAME_WIDTH / Game.mapScale.getCurrentScale(), CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale());
/* 1556 */           Renderer.viewport.apply();
/* 1557 */           Renderer.camera.setToOrtho(true, CFG.GAME_WIDTH / Game.mapScale.getCurrentScale(), -CFG.GAME_HEIGHT / Game.mapScale.getCurrentScale());
/* 1558 */           oSB.setProjectionMatrix(Renderer.camera.combined);
/*      */           try {
/* 1560 */             oSB.begin();
/* 1561 */           } catch (Exception ex) {
/* 1562 */             oSB.end();
/* 1563 */             oSB.begin();
/*      */           } 
/* 1565 */           oSB.setShader(Renderer.shaderDefault);
/*      */         } 
/* 1567 */       } catch (Exception ex) {
/* 1568 */         CFG.exceptionStack(ex);
/*      */       }  
/*      */   }
/*      */   
/*      */   private static interface WorldMap {
/*      */     void drawMap(SpriteBatch param1SpriteBatch, int param1Int1, int param1Int2);
/*      */     
/*      */     void drawMapBorder(SpriteBatch param1SpriteBatch, int param1Int1, int param1Int2);
/*      */   }
/*      */   
/*      */   protected static interface MapShader {
/*      */     void drawMap(SpriteBatch param1SpriteBatch);
/*      */     
/*      */     void drawMapEnd(SpriteBatch param1SpriteBatch);
/*      */   }
/*      */   
/*      */   public static interface MapBGSea {
/*      */     void drawMapSea(SpriteBatch param1SpriteBatch, int param1Int1, int param1Int2, float param1Float);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\MapBG.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */