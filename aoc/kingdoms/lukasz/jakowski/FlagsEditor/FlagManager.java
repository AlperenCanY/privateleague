/*     */ package aoc.kingdoms.lukasz.jakowski.FlagsEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.menusEditor.CreateCiv;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.PixmapIO;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.badlogic.gdx.utils.ScreenUtils;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FlagManager
/*     */ {
/*  28 */   public List<Flag_Division> lDivisions = new ArrayList<>();
/*  29 */   public List<Flag_Overlay> lOverlays = new ArrayList<>();
/*     */ 
/*     */   
/*     */   public static final int FLAG_WIDTH = 68;
/*     */   
/*     */   public static final int FLAG_HEIGHT = 44;
/*     */   
/*     */   public Flag_GameData flagEdit;
/*     */   
/*  38 */   public int activeColorID = 0;
/*     */   
/*  40 */   private List<Image> divisionLayers = new ArrayList<>();
/*     */   
/*  42 */   private List<Flag_OverlayImage> lOverlaysImages = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawFlag(SpriteBatch oSB, int nPosX, int nPosY) {
/*  47 */     drawDivision(oSB, nPosX, nPosY);
/*     */     
/*  49 */     for (int i = 0; i < this.flagEdit.lOverlays.size(); i++) {
/*  50 */       drawOverlay(oSB, nPosX, nPosY, i);
/*     */     }
/*     */   }
/*     */   
/*     */   public final void drawFlag_FlagFrameSize(SpriteBatch oSB, int nPosX, int nPosY) {
/*  55 */     drawDivision_FlagFrameSize(oSB, nPosX, nPosY);
/*     */     
/*  57 */     for (int i = 0; i < this.flagEdit.lOverlays.size(); i++) {
/*  58 */       drawOverlay_FlagFrameSize(oSB, nPosX, nPosY, i);
/*     */     }
/*     */   }
/*     */   
/*     */   public final void drawDivision(SpriteBatch oSB, int nPosX, int nPosY) {
/*  63 */     beginClip(oSB, nPosX, nPosY);
/*     */     
/*  65 */     oSB.setColor(this.flagEdit.lDivisionColors.get(0));
/*  66 */     Images.pix.draw(oSB, nPosX, nPosY, 68, 44);
/*     */     
/*  68 */     for (int i = 0; i < this.divisionLayers.size(); i++) {
/*  69 */       oSB.setColor(this.flagEdit.lDivisionColors.get(i + 1));
/*  70 */       ((Image)this.divisionLayers.get(i)).draw(oSB, nPosX, nPosY, 68, 44);
/*     */     } 
/*     */     
/*  73 */     oSB.setColor(Color.WHITE);
/*     */     
/*  75 */     endClip(oSB);
/*     */   }
/*     */   
/*     */   public final void drawDivision_FlagFrameSize(SpriteBatch oSB, int nPosX, int nPosY) {
/*  79 */     beginClip_FlagFrameSize(oSB, nPosX, nPosY);
/*     */     
/*  81 */     oSB.setColor(this.flagEdit.lDivisionColors.get(0));
/*  82 */     Images.pix.draw(oSB, nPosX, nPosY, 68, 44);
/*     */     
/*  84 */     for (int i = 0; i < this.divisionLayers.size(); i++) {
/*  85 */       oSB.setColor(this.flagEdit.lDivisionColors.get(i + 1));
/*  86 */       ((Image)this.divisionLayers.get(i)).draw(oSB, nPosX, nPosY, 68, 44);
/*     */     } 
/*     */     
/*  89 */     oSB.setColor(Color.WHITE);
/*     */     
/*  91 */     endClip(oSB);
/*     */   }
/*     */   
/*     */   public final void drawDivisionBG(SpriteBatch oSB, int nPosX, int nPosY) {
/*  95 */     beginClip(oSB, nPosX, nPosY);
/*     */     
/*  97 */     oSB.setColor(this.flagEdit.lDivisionColors.get(0));
/*  98 */     Images.pix.draw(oSB, nPosX, nPosY, 68, 44);
/*     */     
/* 100 */     oSB.setColor(Color.WHITE);
/*     */     
/* 102 */     endClip(oSB);
/*     */   }
/*     */   
/*     */   public final void drawDivision(SpriteBatch oSB, int nPosX, int nPosY, int nID) {
/* 106 */     beginClip(oSB, nPosX, nPosY);
/*     */     
/* 108 */     oSB.setColor(this.flagEdit.lDivisionColors.get(0));
/* 109 */     Images.pix.draw(oSB, nPosX, nPosY, 68, 44);
/*     */     
/* 111 */     oSB.setColor(this.flagEdit.lDivisionColors.get(nID));
/* 112 */     ((Image)this.divisionLayers.get(nID - 1)).draw(oSB, nPosX, nPosY, 68, 44);
/*     */     
/* 114 */     oSB.setColor(Color.WHITE);
/*     */     
/* 116 */     endClip(oSB);
/*     */   }
/*     */   
/*     */   public final void drawDivision_FlagFrameSize(SpriteBatch oSB, int nPosX, int nPosY, int nID) {
/* 120 */     beginClip_FlagFrameSize(oSB, nPosX, nPosY);
/*     */     
/* 122 */     oSB.setColor(this.flagEdit.lDivisionColors.get(0));
/* 123 */     Images.pix.draw(oSB, nPosX, nPosY, 68, 44);
/*     */     
/* 125 */     oSB.setColor(this.flagEdit.lDivisionColors.get(nID));
/* 126 */     ((Image)this.divisionLayers.get(nID - 1)).draw(oSB, nPosX, nPosY, 68, 44);
/*     */     
/* 128 */     oSB.setColor(Color.WHITE);
/*     */     
/* 130 */     endClip(oSB);
/*     */   }
/*     */   
/*     */   public final void drawOverlay(SpriteBatch oSB, int nPosX, int nPosY, int id) {
/* 134 */     beginClip(oSB, nPosX, nPosY);
/*     */     
/* 136 */     oSB.setColor(((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(id)).oColor);
/* 137 */     getOverlay(((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(id)).iOverlayID).draw(oSB, nPosX + ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(id)).iPosX, nPosY + ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(id)).iPosY, ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(id)).iWidth, ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(id)).iHeight);
/*     */     
/* 139 */     oSB.setColor(Color.WHITE);
/*     */     
/* 141 */     endClip(oSB);
/*     */   }
/*     */   
/*     */   public final void drawOverlay_FlagFrameSize(SpriteBatch oSB, int nPosX, int nPosY, int id) {
/* 145 */     beginClip_FlagFrameSize(oSB, nPosX, nPosY);
/*     */     
/* 147 */     float tScale = 1.0F;
/*     */     
/* 149 */     oSB.setColor(((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(id)).oColor);
/* 150 */     getOverlay(((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(id)).iOverlayID).draw(oSB, nPosX + (int)(((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(id)).iPosX * tScale), nPosY + (int)(((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(id)).iPosY * tScale), (int)(((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(id)).iWidth * tScale), (int)(((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(id)).iHeight * tScale));
/*     */     
/* 152 */     oSB.setColor(Color.WHITE);
/*     */     
/* 154 */     endClip(oSB);
/*     */   }
/*     */   
/*     */   private final void beginClip(SpriteBatch oSB, int nPosX, int nPosY) {
/* 158 */     Rectangle clipBounds = new Rectangle(nPosX, (CFG.GAME_HEIGHT - nPosY), 68.0F, -44.0F);
/* 159 */     oSB.flush();
/* 160 */     ScissorStack.pushScissors(clipBounds);
/*     */   }
/*     */   
/*     */   private final void beginClip_FlagFrameSize(SpriteBatch oSB, int nPosX, int nPosY) {
/* 164 */     Rectangle clipBounds = new Rectangle(nPosX, (CFG.GAME_HEIGHT - nPosY), 68.0F, -44.0F);
/* 165 */     oSB.flush();
/* 166 */     ScissorStack.pushScissors(clipBounds);
/*     */   }
/*     */   
/*     */   private final void endClip(SpriteBatch oSB) {
/*     */     try {
/* 171 */       oSB.flush();
/* 172 */       ScissorStack.popScissors();
/* 173 */     } catch (IllegalStateException illegalStateException) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void initFlagEdit() {
/* 181 */     this.flagEdit = new Flag_GameData();
/*     */     
/* 183 */     loadDivision();
/* 184 */     loadOverlays();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateDivision(boolean add) {
/* 190 */     this.flagEdit.iDivisionID += add ? 1 : -1;
/*     */     
/* 192 */     if (this.flagEdit.iDivisionID < 0) {
/* 193 */       this.flagEdit.iDivisionID = this.lDivisions.size() - 1;
/*     */     }
/* 195 */     else if (this.flagEdit.iDivisionID >= this.lDivisions.size()) {
/* 196 */       this.flagEdit.iDivisionID = 0;
/*     */     } 
/*     */     
/* 199 */     loadDivision();
/*     */   }
/*     */   public final void loadDivision() {
/*     */     int i;
/* 203 */     for (i = 0; i < this.divisionLayers.size(); i++) {
/* 204 */       ((Image)this.divisionLayers.get(i)).getTexture().dispose();
/*     */     }
/* 206 */     this.divisionLayers.clear();
/*     */     
/* 208 */     for (i = 0; i < ((Flag_Division)this.lDivisions.get(this.flagEdit.iDivisionID)).iLayers - 1; i++) {
/* 209 */       this.divisionLayers.add(new Image(new Texture(Gdx.files.internal("gfx/editorFlags/divisions/" + ((Flag_Division)this.lDivisions.get(this.flagEdit.iDivisionID)).sName + "_" + i + ".png")), Texture.TextureFilter.Nearest));
/*     */     }
/*     */     
/* 212 */     for (i = this.flagEdit.lDivisionColors.size(); i < ((Flag_Division)this.lDivisions.get(this.flagEdit.iDivisionID)).iLayers; i++) {
/* 213 */       if (i == 0) {
/* 214 */         this.flagEdit.lDivisionColors.add(Color.WHITE);
/*     */       }
/* 216 */       else if (i == 1) {
/* 217 */         this.flagEdit.lDivisionColors.add(new Color(0.9843137F, 0.0F, 0.2F, 1.0F));
/*     */       }
/* 219 */       else if (i == 2) {
/* 220 */         this.flagEdit.lDivisionColors.add(new Color(0.0F, 0.19607843F, 0.39607844F, 1.0F));
/* 221 */       } else if (i == 3) {
/* 222 */         this.flagEdit.lDivisionColors.add(new Color(1.0F, 0.80784315F, 0.0F, 1.0F));
/*     */       } else {
/*     */         
/* 225 */         Color tempColor = CFG.getRandomColor();
/* 226 */         this.flagEdit.lDivisionColors.add(new Color(tempColor.r, tempColor.g, tempColor.b, 1.0F));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateOverlay(int nID, boolean add) {
/* 234 */     int tempOver = ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(nID)).iOverlayID;
/*     */     
/* 236 */     ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(nID)).iOverlayID += add ? 1 : -1;
/*     */     
/* 238 */     if (((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(nID)).iOverlayID < 0) {
/* 239 */       ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(nID)).iOverlayID = this.lOverlays.size() - 1;
/*     */     }
/* 241 */     else if (((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(nID)).iOverlayID >= this.lOverlays.size()) {
/* 242 */       ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(nID)).iOverlayID = 0;
/*     */     } 
/*     */     
/* 245 */     tryRemoveOverlay(tempOver);
/* 246 */     loadOverlayImage(((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(nID)).iOverlayID);
/*     */ 
/*     */     
/* 249 */     ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1)).iWidth = (int)Math.abs(getOverlay(((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(nID)).iOverlayID).getWidth() * ((Flag_Overlay)this.lOverlays.get(((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(nID)).iOverlayID)).Scale);
/* 250 */     ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1)).iHeight = (int)Math.abs(getOverlay(((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(nID)).iOverlayID).getHeight() * ((Flag_Overlay)this.lOverlays.get(((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(nID)).iOverlayID)).Scale);
/*     */     
/* 252 */     ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1)).iPosX = 34 - ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(nID)).iWidth / 2;
/* 253 */     ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1)).iPosY = 22 - ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(nID)).iHeight / 2;
/*     */   }
/*     */   
/*     */   public final void addOverlay() {
/* 257 */     int tempOverlayID = 0;
/*     */     
/* 259 */     this.flagEdit.lOverlays.add(new Flag_Overlay_GameData(tempOverlayID));
/*     */     
/* 261 */     loadOverlayImage(tempOverlayID);
/*     */     
/* 263 */     ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1)).iWidth = (int)Math.abs(getOverlay(tempOverlayID).getWidth() * ((Flag_Overlay)this.lOverlays.get(tempOverlayID)).Scale);
/* 264 */     ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1)).iHeight = (int)Math.abs(getOverlay(tempOverlayID).getHeight() * ((Flag_Overlay)this.lOverlays.get(tempOverlayID)).Scale);
/*     */     
/* 266 */     ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1)).iPosX = 34 - ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1)).iWidth / 2;
/* 267 */     ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1)).iPosY = 22 - ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(this.flagEdit.lOverlays.size() - 1)).iHeight / 2;
/*     */   }
/*     */   
/*     */   public final void removeOverlay(int nID) {
/* 271 */     int tempOverlayID = ((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(nID)).iOverlayID;
/*     */     
/* 273 */     this.flagEdit.lOverlays.remove(nID);
/* 274 */     tryRemoveOverlay(tempOverlayID);
/*     */   }
/*     */   
/*     */   public final void moveOverlayUp(int nID) {
/* 278 */     if (nID > 0) {
/* 279 */       Flag_Overlay_GameData tempD = this.flagEdit.lOverlays.get(nID);
/* 280 */       this.flagEdit.lOverlays.set(nID, this.flagEdit.lOverlays.get(nID - 1));
/* 281 */       this.flagEdit.lOverlays.set(nID - 1, tempD);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void loadOverlayImage(int iOverlayID) {
/* 287 */     for (int i = 0; i < this.lOverlaysImages.size(); i++) {
/* 288 */       if (iOverlayID == ((Flag_OverlayImage)this.lOverlaysImages.get(i)).iOverlayID) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 293 */     this.lOverlaysImages.add(new Flag_OverlayImage(iOverlayID));
/*     */   }
/*     */   public final void tryRemoveOverlay(int iOverlayID) {
/*     */     int i;
/* 297 */     for (i = 0; i < this.flagEdit.lOverlays.size(); i++) {
/* 298 */       if (((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(i)).iOverlayID == iOverlayID) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 303 */     for (i = 0; i < this.lOverlaysImages.size(); i++) {
/* 304 */       if (iOverlayID == ((Flag_OverlayImage)this.lOverlaysImages.get(i)).iOverlayID) {
/* 305 */         ((Flag_OverlayImage)this.lOverlaysImages.get(i)).imageOverlay.getTexture().dispose();
/* 306 */         this.lOverlaysImages.remove(i);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public final Image getOverlay(int iOverlayID) {
/* 313 */     for (int i = 0; i < this.lOverlaysImages.size(); i++) {
/* 314 */       if (iOverlayID == ((Flag_OverlayImage)this.lOverlaysImages.get(i)).iOverlayID) {
/* 315 */         return ((Flag_OverlayImage)this.lOverlaysImages.get(i)).imageOverlay;
/*     */       }
/*     */     } 
/*     */     
/* 319 */     return Images.pix;
/*     */   }
/*     */   
/*     */   public static class ConfigDivisionsData
/*     */   {
/*     */     public String Age_of_Civilizations;
/*     */     public ArrayList Division;
/*     */   }
/*     */   
/*     */   public static class Data_Divisions
/*     */   {
/*     */     public String Name;
/*     */     public int Layers;
/*     */   }
/*     */   
/*     */   public final void loadDivisions() {
/* 335 */     if (this.lDivisions != null) {
/* 336 */       this.lDivisions.clear();
/*     */     }
/* 338 */     this.lDivisions = new ArrayList<>();
/*     */     
/*     */     try {
/* 341 */       FileHandle fileList = FileManager.loadFile("gfx/editorFlags/divisions.json");
/*     */       
/* 343 */       String fileContent = fileList.readString();
/* 344 */       Json json = new Json();
/*     */ 
/*     */       
/* 347 */       json.setElementType(ConfigDivisionsData.class, "Division", Data_Divisions.class);
/* 348 */       ConfigDivisionsData data = new ConfigDivisionsData();
/* 349 */       data = (ConfigDivisionsData)json.fromJson(ConfigDivisionsData.class, fileContent);
/*     */       
/* 351 */       for (Object e : data.Division) {
/* 352 */         Data_Divisions tempData = (Data_Divisions)e;
/* 353 */         this.lDivisions.add(new Flag_Division(tempData.Name, tempData.Layers));
/*     */       } 
/* 355 */     } catch (GdxRuntimeException gdxRuntimeException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   public static class ConfigOverlayData
/*     */   {
/*     */     public String Age_of_Civilizations;
/*     */     
/*     */     public ArrayList Overlay;
/*     */   }
/*     */   
/*     */   public static class Data_Overlays
/*     */   {
/*     */     public String Name;
/*     */     public float Scale;
/*     */   }
/*     */   
/*     */   public final void loadOverlays() {
/* 373 */     if (this.lOverlays != null) {
/* 374 */       this.lOverlays.clear();
/*     */     }
/* 376 */     this.lOverlays = new ArrayList<>();
/*     */     
/*     */     try {
/* 379 */       FileHandle fileList = FileManager.loadFile("gfx/editorFlags/overlays.json");
/*     */       
/* 381 */       String fileContent = fileList.readString();
/* 382 */       Json json = new Json();
/*     */       
/* 384 */       json.setElementType(ConfigOverlayData.class, "Overlay", Data_Overlays.class);
/* 385 */       ConfigOverlayData data = new ConfigOverlayData();
/* 386 */       data = (ConfigOverlayData)json.fromJson(ConfigOverlayData.class, fileContent);
/*     */       
/* 388 */       for (Object e : data.Overlay) {
/* 389 */         Data_Overlays tempData = (Data_Overlays)e;
/* 390 */         this.lOverlays.add(new Flag_Overlay(tempData.Name, tempData.Scale));
/*     */       } 
/*     */       
/* 393 */       for (int i = 0; i < this.flagEdit.lOverlays.size(); i++) {
/* 394 */         loadOverlayImage(((Flag_Overlay_GameData)this.flagEdit.lOverlays.get(i)).iOverlayID);
/*     */       }
/* 396 */     } catch (GdxRuntimeException gdxRuntimeException) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void loadData() {
/* 404 */     clearData();
/*     */     
/* 406 */     loadDivisions();
/*     */   }
/*     */   
/*     */   public final void clearData() {
/* 410 */     if (this.lDivisions != null) {
/* 411 */       this.lDivisions.clear();
/*     */     }
/*     */     
/* 414 */     if (this.lOverlays != null) {
/* 415 */       this.lOverlays.clear();
/*     */     }
/*     */     int i;
/* 418 */     for (i = 0; i < this.divisionLayers.size(); i++) {
/* 419 */       ((Image)this.divisionLayers.get(i)).getTexture().dispose();
/*     */     }
/* 421 */     this.divisionLayers.clear();
/*     */     
/* 423 */     for (i = 0; i < this.lOverlaysImages.size(); i++) {
/* 424 */       ((Flag_OverlayImage)this.lOverlaysImages.get(i)).imageOverlay.getTexture().dispose();
/*     */     }
/* 426 */     this.lOverlaysImages.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void saveFlagTexture(SpriteBatch oSB) {
/* 432 */     drawFlag(oSB, 0, 0);
/*     */     
/* 434 */     Image tempFlagImage = new Image(new Texture(ScreenUtils.getFrameBufferPixmap(0, CFG.GAME_HEIGHT - 44, 68, 44)));
/*     */     
/*     */     try {
/* 437 */       tempFlagImage.getTexture().getTextureData().prepare();
/* 438 */     } catch (GdxRuntimeException gdxRuntimeException) {}
/*     */ 
/*     */ 
/*     */     
/* 442 */     if (FileManager.IS_MAC) {
/* 443 */       PixmapIO.writePNG(Gdx.files.external("mods/GameCivs/gfx/flagsH/" + CreateCiv.nCiv.Tag + ".png"), tempFlagImage.getTexture().getTextureData().consumePixmap());
/*     */     } else {
/* 445 */       PixmapIO.writePNG(Gdx.files.local("mods/GameCivs/gfx/flagsH/" + CreateCiv.nCiv.Tag + ".png"), tempFlagImage.getTexture().getTextureData().consumePixmap());
/*     */     } 
/*     */ 
/*     */     
/* 449 */     oSB.setColor(Color.BLACK);
/* 450 */     Images.pix.draw(oSB, 0, 0, 68, 44);
/* 451 */     oSB.setColor(Color.WHITE);
/*     */     
/* 453 */     tempFlagImage.getTexture().dispose();
/* 454 */     tempFlagImage = null;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\FlagsEditor\FlagManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */