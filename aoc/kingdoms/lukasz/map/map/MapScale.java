/*     */ package aoc.kingdoms.lukasz.map.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Touch;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ 
/*     */ 
/*     */ public class MapScale
/*     */ {
/*  14 */   public static float MINSCALE = 0.01F;
/*     */   public static final float MAXSCALE = 20.0F;
/*  16 */   public static float STANDARD_SCALE = 1.0F;
/*     */ 
/*     */ 
/*     */   
/*  20 */   private float currentScale = 1.0F;
/*  21 */   private float newScale = -1.0F;
/*     */ 
/*     */   
/*     */   private boolean enableScaling = false;
/*     */ 
/*     */   
/*     */   public boolean scaleMode;
/*     */   
/*     */   private static final short REQUIRED_TIME_TO_RESET_SCALE = 175;
/*     */   
/*  31 */   private float fScaleBeforeReset = 1.5F;
/*     */   
/*     */   private float changeCurrentScaleByX;
/*     */   
/*     */   private boolean scaleChangeByTouch = true;
/*     */   
/*  37 */   protected static int animation_TIME_TO_END = 100;
/*  38 */   protected long animation_TIME_STARTED = 0L;
/*  39 */   protected float animation_StartingScale = 1.0F;
/*     */ 
/*     */   
/*  42 */   private float fScaleAnimation_PercX = 1.0F;
/*  43 */   private float fScaleAnimation_PercY = 1.0F;
/*     */   
/*     */   protected final void updateAnimationScale_CenterToXY(int nPosX, int nPosY) {
/*  46 */     this.fScaleAnimation_PercX = nPosX / CFG.GAME_WIDTH;
/*  47 */     this.fScaleAnimation_PercY = nPosY / CFG.GAME_HEIGHT;
/*     */   }
/*     */ 
/*     */   
/*     */   private int iStartScalePosY;
/*     */   
/*     */   private int iStartScalePosY2;
/*     */   
/*     */   private int iStartScalePosX;
/*     */   private int iStartScalePosX2;
/*     */   
/*     */   public final void update() {
/*  59 */     if (this.changeCurrentScaleByX != 0.0F) {
/*  60 */       updateScale();
/*     */     }
/*     */   }
/*     */   
/*     */   private final void updateScale() {
/*  65 */     float oldCurrentScale = this.currentScale;
/*     */     
/*  67 */     setCurrentScale(this.animation_StartingScale + this.changeCurrentScaleByX * (float)Math.min(CFG.currentTimeMillis - this.animation_TIME_STARTED, animation_TIME_TO_END) / animation_TIME_TO_END);
/*     */     
/*  69 */     if (CFG.currentTimeMillis - this.animation_TIME_STARTED > animation_TIME_TO_END) {
/*  70 */       if ((this.fScaleBeforeReset != STANDARD_SCALE && this.scaleChangeByTouch) || (this.currentScale > 0.9925F && this.currentScale < 1.0075F)) {
/*  71 */         setCurrentScale(STANDARD_SCALE);
/*     */       }
/*     */       
/*  74 */       resetScaleAnimation();
/*     */     } 
/*     */     
/*  77 */     Game.mapCoords.setNewPosX((int)(Game.mapCoords.getPosX() - (CFG.GAME_WIDTH / oldCurrentScale - CFG.GAME_WIDTH / this.currentScale) * this.fScaleAnimation_PercX));
/*  78 */     Game.mapCoords.setNewPosY((int)(Game.mapCoords.getPosY() - (CFG.GAME_HEIGHT / oldCurrentScale - CFG.GAME_HEIGHT / this.currentScale) * this.fScaleAnimation_PercY));
/*     */   }
/*     */ 
/*     */   
/*     */   private final void resetScaleAnimation() {
/*  83 */     this.changeCurrentScaleByX = 0.0F;
/*  84 */     this.animation_TIME_STARTED = 0L;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  91 */   public int definedScale = 1;
/*  92 */   private int definedScaleBeforeReset = 1;
/*     */ 
/*     */   
/*  95 */   public int definedScalesLength = 1;
/*     */ 
/*     */   
/*     */   public static class DefinedScales
/*     */   {
/*     */     public int definedScale_Default;
/*     */     
/*     */     public float[] definedScales;
/*     */   }
/* 104 */   public static DefinedScales defScales = new DefinedScales();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void initDefinedScales() {
/*     */     try {
/* 111 */       Json json = new Json();
/* 112 */       FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "/" + "data/" + "scales/" + (Game.highTextureSettings ? "DefinedScales.json" : "DefinedScales_Low.json"));
/* 113 */       defScales = (DefinedScales)json.fromJson(DefinedScales.class, file);
/*     */       
/* 115 */       this.definedScale = defScales.definedScale_Default;
/* 116 */       this.definedScaleBeforeReset = defScales.definedScale_Default;
/*     */       
/* 118 */       this.definedScalesLength = defScales.definedScale_Default;
/*     */       
/* 120 */       for (int i = 0, iSize = defScales.definedScales.length; i < iSize; i++) {
/* 121 */         if (defScales.definedScales[i] < MINSCALE) {
/* 122 */           defScales.definedScales[i] = MINSCALE;
/*     */         }
/*     */       } 
/*     */       
/* 126 */       if (defScales.definedScales[defScales.definedScales.length - 1] > MINSCALE) {
/* 127 */         defScales.definedScales[defScales.definedScales.length - 1] = MINSCALE;
/*     */       }
/*     */       
/* 130 */       this.definedScalesLength = defScales.definedScales.length;
/* 131 */     } catch (Exception ex) {
/* 132 */       CFG.LOG("Error loading: DefinedScales");
/* 133 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   private float getDefinedScale() {
/*     */     try {
/* 139 */       return defScales.definedScales[this.definedScale];
/* 140 */     } catch (IndexOutOfBoundsException ex) {
/* 141 */       return 1.0F;
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void scrollScale(int changeScaleByX) {
/* 146 */     if (Game.menuManager.getInMainMenu() || Game.menuManager.getInScenarios_NewGame() || Game.menuManager.getInLoadGamesList() || Game.menuManager.getInGameLegacies()) {
/*     */       return;
/*     */     }
/*     */     
/* 150 */     if (Game.mapTouchManager.selectMode) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 160 */     this.definedScale += changeScaleByX;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 169 */     if (this.definedScale < 0) {
/* 170 */       this.definedScale = 0;
/* 171 */     } else if (this.definedScale >= defScales.definedScales.length) {
/* 172 */       this.definedScale = defScales.definedScales.length - 1;
/*     */     } 
/*     */     
/* 175 */     float newMapScale = getDefinedScale();
/*     */     
/* 177 */     if (newMapScale >= 0.995F && newMapScale <= 1.005F) {
/* 178 */       newMapScale = STANDARD_SCALE;
/*     */     }
/*     */     
/* 181 */     if (newMapScale != this.currentScale && newMapScale >= MINSCALE - 0.05F) {
/*     */       
/* 183 */       resetScaleAnimation();
/*     */       
/* 185 */       this.scaleChangeByTouch = false;
/*     */       
/* 187 */       animation_TIME_TO_END = 125;
/*     */       
/* 189 */       this.animation_StartingScale = this.currentScale;
/* 190 */       this.changeCurrentScaleByX = newMapScale - this.currentScale;
/*     */       
/* 192 */       this.fScaleBeforeReset = newMapScale;
/*     */       
/* 194 */       this.animation_TIME_STARTED = CFG.currentTimeMillis;
/* 195 */       updateAnimationScale_CenterToXY(Touch.getMousePosX(), Touch.getMousePosY());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public float scrollScaleChange(boolean zoomIN) {
/* 201 */     float zoom = zoomIN ? -1.0F : 1.0F;
/*     */     
/* 203 */     if (zoomIN) {
/* 204 */       if (getCurrentScale() >= 0.75F) {
/* 205 */         return 0.05F * zoom;
/*     */       }
/* 207 */       if (getCurrentScale() >= 0.5F) {
/* 208 */         return 0.02F * zoom;
/*     */       }
/*     */       
/* 211 */       return 0.01F * zoom;
/*     */     } 
/*     */ 
/*     */     
/* 215 */     return 0.1F * zoom;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void resetScaleOfMap(long nActionDownTime) {
/* 221 */     if ((Game.settingsManager.ENABLE_DOUBLE_CLICK_TO_RESET_MAP_SCALE || CFG.isAndroid()) && nActionDownTime > 0L && this.changeCurrentScaleByX == 0.0F && 
/* 222 */       CFG.currentTimeMillis < Game.mapTouchManager.getActionDownTime() + 175L && !Game.mapCoords.getDisableMovingMap()) {
/* 223 */       resetScaleAnimation();
/*     */       
/* 225 */       this.scaleChangeByTouch = true;
/*     */       
/* 227 */       this.animation_StartingScale = this.currentScale;
/*     */       
/* 229 */       if (this.currentScale != STANDARD_SCALE) {
/* 230 */         this.fScaleBeforeReset = this.currentScale;
/*     */         
/* 232 */         this.changeCurrentScaleByX = STANDARD_SCALE - this.currentScale;
/* 233 */         this.definedScale = this.definedScaleBeforeReset;
/*     */       } else {
/*     */         
/* 236 */         this.changeCurrentScaleByX = this.fScaleBeforeReset - this.currentScale;
/*     */         
/* 238 */         this.fScaleBeforeReset = STANDARD_SCALE;
/* 239 */         this.definedScaleBeforeReset = this.definedScale;
/* 240 */         this.definedScale = defScales.definedScale_Default;
/*     */       } 
/*     */       
/* 243 */       this.animation_TIME_STARTED = CFG.currentTimeMillis;
/* 244 */       updateAnimationScale_CenterToXY(Touch.getMousePosX(), Touch.getMousePosY());
/*     */       
/* 246 */       animation_TIME_TO_END = 100;
/*     */       
/* 248 */       Game.mapTouchManager.updateStartMovePosX = true;
/* 249 */       Game.mapTouchManager.updateStartMovePosY = true;
/*     */       
/* 251 */       Game.mapScroll.resetScrollInfo();
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 256 */     Game.mapTouchManager.setActionDownTime(nActionDownTime);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 262 */   public float startScale = -1.0F;
/*     */ 
/*     */   
/*     */   public boolean scaleByYAxis = true;
/*     */   
/* 267 */   private int iStartScaleMapPosX = -1, iStartScaleMapPosY = -1;
/*     */ 
/*     */ 
/*     */   
/*     */   public final void startScaleTheMap(int nX, int nX2, int nY, int nY2) {
/* 272 */     this.scaleMode = true;
/*     */     
/* 274 */     if (Math.max(nX, nX2) - Math.min(nX, nX2) > Math.max(nY, nY2) - Math.min(nY, nY2)) {
/* 275 */       this.scaleByYAxis = false;
/*     */       
/* 277 */       this.iStartScalePosY = nX;
/* 278 */       this.iStartScalePosY2 = nX2;
/*     */     } else {
/* 280 */       this.scaleByYAxis = true;
/*     */       
/* 282 */       this.iStartScalePosY = nY;
/* 283 */       this.iStartScalePosY2 = nY2;
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void scaleTheMap(int nX, int nX2, int nY, int nY2) {
/* 288 */     if (this.scaleByYAxis) {
/* 289 */       scaleTheMap(nY, nY2, Math.abs((nX + nX2) / 2.0F), Math.abs((nY + nY2) / 2.0F));
/*     */     } else {
/* 291 */       scaleTheMap(nX, nX2, Math.abs((nX + nX2) / 2.0F), Math.abs((nY + nY2) / 2.0F));
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void scaleTheMap(int nY, int nY2, float fCenterX, float fCenterY) {
/* 296 */     if (this.startScale < 0.0F) {
/* 297 */       this.iStartScaleMapPosX = Game.mapCoords.getPosX();
/* 298 */       this.iStartScaleMapPosY = Game.mapCoords.getPosY();
/* 299 */       this.startScale = this.currentScale;
/*     */     } 
/*     */     
/* 302 */     if (this.iStartScalePosY != nY) {
/* 303 */       setNewCurrentScaleByTouch(this.currentScale + ((nY < nY2) ? (this.iStartScalePosY - nY) : (nY - this.iStartScalePosY)) / 150.0F / CFG.GUI_SCALE, fCenterX, fCenterY);
/* 304 */       this.iStartScalePosY = nY;
/* 305 */       Game.mapTouchManager.updateStartMovePosX = true;
/* 306 */       Game.mapTouchManager.updateStartMovePosY = true;
/* 307 */       resetScaleAnimation();
/*     */     } 
/*     */     
/* 310 */     if (this.iStartScalePosY2 != nY2) {
/* 311 */       setNewCurrentScaleByTouch(this.currentScale + ((nY > nY2) ? (this.iStartScalePosY2 - nY2) : (nY2 - this.iStartScalePosY2)) / 150.0F / CFG.GUI_SCALE, fCenterX, fCenterY);
/* 312 */       this.iStartScalePosY2 = nY2;
/* 313 */       Game.mapTouchManager.updateStartMovePosX = true;
/* 314 */       Game.mapTouchManager.updateStartMovePosY = true;
/* 315 */       resetScaleAnimation();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void resetStartScalePosition() {
/* 323 */     this.iStartScalePosY = this.iStartScalePosY2 = -1;
/*     */   }
/*     */   
/*     */   public final void resetScaleInfo() {
/* 327 */     resetStartScalePosition();
/* 328 */     this.scaleMode = false;
/* 329 */     this.startScale = -1.0F;
/*     */   }
/*     */   
/*     */   public final void setNewCurrentScaleByTouch(float nCurrentScale, float fCenterX, float fCenterY) {
/* 333 */     if (nCurrentScale > 20.0F) {
/* 334 */       this.newScale = 20.0F;
/* 335 */     } else if (nCurrentScale < MINSCALE) {
/* 336 */       this.newScale = MINSCALE;
/*     */     } else {
/* 338 */       this.newScale = nCurrentScale;
/*     */     } 
/*     */     
/* 341 */     this.scaleChangeByTouch = true;
/*     */     
/* 343 */     if (this.newScale > 0.0F) {
/* 344 */       if (this.currentScale != this.newScale) {
/*     */ 
/*     */ 
/*     */         
/* 348 */         this.fScaleAnimation_PercX = fCenterX / CFG.GAME_WIDTH;
/* 349 */         this.fScaleAnimation_PercY = fCenterY / CFG.GAME_HEIGHT;
/*     */         
/* 351 */         if (this.startScale < this.currentScale) {
/* 352 */           Game.mapCoords.setNewPosX(this.iStartScaleMapPosX - (int)((CFG.GAME_WIDTH / this.startScale - CFG.GAME_WIDTH / this.newScale) * this.fScaleAnimation_PercX));
/* 353 */           Game.mapCoords.setNewPosY(this.iStartScaleMapPosY - (int)((CFG.GAME_HEIGHT / this.startScale - CFG.GAME_HEIGHT / this.newScale) * this.fScaleAnimation_PercY));
/*     */         } else {
/*     */           
/* 356 */           Game.mapCoords.setNewPosX(this.iStartScaleMapPosX - (int)((CFG.GAME_WIDTH / this.startScale - CFG.GAME_WIDTH / this.newScale) / 2.0F));
/* 357 */           Game.mapCoords.setNewPosY(this.iStartScaleMapPosY - (int)((CFG.GAME_HEIGHT / this.startScale - CFG.GAME_HEIGHT / this.newScale) / 2.0F));
/*     */         } 
/*     */         
/* 360 */         this.currentScale = this.newScale;
/* 361 */         this.newScale = 0.0F;
/*     */       } 
/*     */       
/* 364 */       Game.mapCoords.checkPositionOfMapY();
/* 365 */       Game.mapCoords.checkPositionOfMapX();
/* 366 */       Game.mapCoords.updateSecondSideOfMap();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getCurrentScale() {
/* 373 */     return this.currentScale;
/*     */   }
/*     */   
/*     */   public void setCurrentScale(float currentScale) {
/* 377 */     if (20.0F < currentScale) {
/* 378 */       currentScale = 20.0F;
/* 379 */     } else if (MINSCALE > currentScale) {
/* 380 */       currentScale = MINSCALE;
/*     */     } 
/*     */     
/* 383 */     this.currentScale = currentScale;
/*     */     
/* 385 */     Renderer.updateBackgroundColor = true;
/*     */   }
/*     */   
/*     */   public boolean getEnableScaling() {
/* 389 */     return this.enableScaling;
/*     */   }
/*     */   
/*     */   public void setEnableScaling(boolean enableScaling) {
/* 393 */     this.enableScaling = enableScaling;
/*     */   }
/*     */   
/*     */   public boolean getScaleMode() {
/* 397 */     return this.scaleMode;
/*     */   }
/*     */   
/*     */   public final int getStartScalePosY() {
/* 401 */     return this.iStartScalePosY;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\MapScale.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */