/*     */ package aoc.kingdoms.lukasz.map.province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision_Shadow;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class ProvinceDrawArmy {
/*  22 */   public static final Color COLOR_ARMY = new Color(0.9019608F, 0.88235295F, 0.84313726F, 1.0F);
/*  23 */   public static final Color COLOR_ARMY2 = new Color(1.0F, 0.9607843F, 0.92156863F, 1.0F);
/*  24 */   public static final Color COLOR_ARMY_OLD = new Color(0.8627451F, 0.78431374F, 0.27450982F, 1.0F);
/*     */   
/*  26 */   public static int ARMY_HEIGHT = 1;
/*     */   
/*     */   public static final int HOVER_PADDING = 4;
/*     */   
/*     */   public static final int FLAG_PADDING_Y = 2;
/*     */   
/*     */   public static final int FLAG_PADDING_X = 3;
/*     */   
/*     */   public static final int FLAG_PADDING_X_RIGHT = 2;
/*     */   
/*     */   public static final int FLAG_PADDING_X_SUM = 5;
/*     */   
/*     */   public static final int ARMY_PADDING_X = 5;
/*     */   
/*     */   public static final float DRAW_ARMY_DEFAULT_ALPHA = 1.0F;
/*     */   
/*     */   public static boolean drawHideAnimation = false;
/*  43 */   public static float DRAW_ARMY_ALPHA = 0.1F;
/*  44 */   public static long DRAW_ARMY_TIME = 0L;
/*  45 */   public static long DRAW_ARMY_TIME_HIDE = 0L;
/*     */   
/*  47 */   public static float DRAW_ARMY_MIN_SCALE_ANIMATION = 0.3F;
/*     */   
/*     */   public static boolean drawCitiesHideAnimation = false;
/*  50 */   public static float DRAW_CITIES_ALPHA = 0.1F;
/*  51 */   public static long DRAW_CITIES_TIME = 0L;
/*  52 */   public static long DRAW_CITIES_TIME_HIDE = 0L;
/*     */   
/*     */   public static boolean drawProvinceNamesHideAnimation = false;
/*  55 */   public static float DRAW_PROVINCE_NAMES_ALPHA = 0.1F;
/*  56 */   public static long DRAW_PROVINCE_NAMES_TIME = 0L;
/*  57 */   public static long DRAW_PROVINCE_NAMES_TIME_HIDE = 0L;
/*     */   
/*     */   public static boolean drawOccupiedHideAnimation = false;
/*  60 */   public static float DRAW_OCCUPIED_ALPHA = 0.1F;
/*  61 */   public static long DRAW_OCCUPIED_TIME = 0L;
/*  62 */   public static long DRAW_OCCUPIED_TIME_HIDE = 0L;
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateArmyImgID() {
/*  67 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/*  68 */       Game.getCiv(i).updateArmyImgID();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateDrawArmyAlpha() {
/*  75 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_ARMY_MIN_SCALE) {
/*  76 */       updateTime();
/*  77 */       drawHideAnimation = true;
/*  78 */       DRAW_ARMY_TIME_HIDE = 0L;
/*     */     
/*     */     }
/*  81 */     else if (drawHideAnimation) {
/*  82 */       updateTimeHide();
/*     */     } else {
/*     */       
/*  85 */       DRAW_ARMY_TIME = 0L;
/*     */     } 
/*     */ 
/*     */     
/*  89 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_CITIES_MIN_SCALE) {
/*  90 */       updateCitiesTime();
/*  91 */       drawCitiesHideAnimation = true;
/*  92 */       DRAW_CITIES_TIME_HIDE = 0L;
/*     */     
/*     */     }
/*  95 */     else if (drawCitiesHideAnimation) {
/*  96 */       updateCitiesTimeHide();
/*     */     } else {
/*     */       
/*  99 */       DRAW_CITIES_TIME = 0L;
/*     */     } 
/*     */ 
/*     */     
/* 103 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/* 104 */       updateProvinceNamesTime();
/* 105 */       drawProvinceNamesHideAnimation = true;
/* 106 */       DRAW_PROVINCE_NAMES_TIME_HIDE = 0L;
/*     */     
/*     */     }
/* 109 */     else if (drawProvinceNamesHideAnimation) {
/* 110 */       updateProvinceNamesTimeHide();
/*     */     } else {
/*     */       
/* 113 */       DRAW_PROVINCE_NAMES_TIME = 0L;
/*     */     } 
/*     */ 
/*     */     
/* 117 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_OCCUPIED_PROVINCES_MIN_SCALE) {
/* 118 */       updateOccupiedTime();
/* 119 */       drawOccupiedHideAnimation = true;
/* 120 */       DRAW_OCCUPIED_TIME_HIDE = 0L;
/*     */     
/*     */     }
/* 123 */     else if (drawOccupiedHideAnimation) {
/* 124 */       updateOccupiedTimeHide();
/*     */     } else {
/*     */       
/* 127 */       DRAW_OCCUPIED_TIME = 0L;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void updateTime() {
/* 133 */     if (DRAW_ARMY_TIME == 0L) {
/* 134 */       DRAW_ARMY_TIME = CFG.currentTimeMillis;
/* 135 */       DRAW_ARMY_ALPHA = 0.0F;
/*     */     
/*     */     }
/* 138 */     else if (DRAW_ARMY_ALPHA < 1.0F) {
/* 139 */       DRAW_ARMY_ALPHA = 1.0F * (float)(CFG.currentTimeMillis - DRAW_ARMY_TIME) / Game.settingsManager.CIVILIZATIONS_NAMES_INTERVAL;
/*     */       
/* 141 */       if (DRAW_ARMY_ALPHA > 1.0F) {
/* 142 */         DRAW_ARMY_ALPHA = 1.0F;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateCitiesTime() {
/* 150 */     if (DRAW_CITIES_TIME == 0L) {
/* 151 */       DRAW_CITIES_TIME = CFG.currentTimeMillis;
/* 152 */       DRAW_CITIES_ALPHA = 0.0F;
/*     */     
/*     */     }
/* 155 */     else if (DRAW_CITIES_ALPHA < 1.0F) {
/* 156 */       DRAW_CITIES_ALPHA = 1.0F * (float)(CFG.currentTimeMillis - DRAW_CITIES_TIME) / Game.settingsManager.CIVILIZATIONS_NAMES_INTERVAL;
/*     */       
/* 158 */       if (DRAW_CITIES_ALPHA > 1.0F) {
/* 159 */         DRAW_CITIES_ALPHA = 1.0F;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void updateTimeHide() {
/* 166 */     if (DRAW_ARMY_TIME_HIDE == 0L) {
/* 167 */       DRAW_ARMY_TIME_HIDE = CFG.currentTimeMillis;
/* 168 */       DRAW_ARMY_ALPHA = 1.0F;
/*     */     } else {
/*     */       
/* 171 */       DRAW_ARMY_ALPHA = 1.0F - 1.0F * (float)(CFG.currentTimeMillis - DRAW_ARMY_TIME_HIDE) / Game.settingsManager.CIVILIZATIONS_NAMES_INTERVAL / 2.0F;
/*     */       
/* 173 */       if (DRAW_ARMY_ALPHA <= 0.0F) {
/* 174 */         DRAW_ARMY_ALPHA = 0.0F;
/* 175 */         drawHideAnimation = false;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void updateCitiesTimeHide() {
/* 181 */     if (DRAW_CITIES_TIME_HIDE == 0L) {
/* 182 */       DRAW_CITIES_TIME_HIDE = CFG.currentTimeMillis;
/* 183 */       DRAW_CITIES_ALPHA = 1.0F;
/*     */     } else {
/*     */       
/* 186 */       DRAW_CITIES_ALPHA = 1.0F - 1.0F * (float)(CFG.currentTimeMillis - DRAW_CITIES_TIME_HIDE) / Game.settingsManager.CIVILIZATIONS_NAMES_INTERVAL / 2.0F;
/*     */       
/* 188 */       if (DRAW_CITIES_ALPHA <= 0.0F) {
/* 189 */         DRAW_CITIES_ALPHA = 0.0F;
/* 190 */         drawCitiesHideAnimation = false;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void updateProvinceNamesTimeHide() {
/* 196 */     if (DRAW_PROVINCE_NAMES_TIME_HIDE == 0L) {
/* 197 */       DRAW_PROVINCE_NAMES_TIME_HIDE = CFG.currentTimeMillis;
/* 198 */       DRAW_PROVINCE_NAMES_ALPHA = 1.0F;
/*     */     } else {
/*     */       
/* 201 */       DRAW_PROVINCE_NAMES_ALPHA = 1.0F - 1.0F * (float)(CFG.currentTimeMillis - DRAW_PROVINCE_NAMES_TIME_HIDE) / Game.settingsManager.CIVILIZATIONS_NAMES_INTERVAL / 2.0F;
/*     */       
/* 203 */       if (DRAW_PROVINCE_NAMES_ALPHA <= 0.0F) {
/* 204 */         DRAW_PROVINCE_NAMES_ALPHA = 0.0F;
/* 205 */         drawProvinceNamesHideAnimation = false;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void updateProvinceNamesTime() {
/* 211 */     if (DRAW_PROVINCE_NAMES_TIME == 0L) {
/* 212 */       DRAW_PROVINCE_NAMES_TIME = CFG.currentTimeMillis;
/* 213 */       DRAW_PROVINCE_NAMES_ALPHA = 0.0F;
/*     */     
/*     */     }
/* 216 */     else if (DRAW_PROVINCE_NAMES_ALPHA < 1.0F) {
/* 217 */       DRAW_PROVINCE_NAMES_ALPHA = 1.0F * (float)(CFG.currentTimeMillis - DRAW_PROVINCE_NAMES_TIME) / Game.settingsManager.CIVILIZATIONS_NAMES_INTERVAL;
/*     */       
/* 219 */       if (DRAW_PROVINCE_NAMES_ALPHA > 1.0F) {
/* 220 */         DRAW_PROVINCE_NAMES_ALPHA = 1.0F;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void updateOccupiedTime() {
/* 227 */     if (DRAW_OCCUPIED_TIME == 0L) {
/* 228 */       DRAW_OCCUPIED_TIME = CFG.currentTimeMillis;
/* 229 */       DRAW_OCCUPIED_ALPHA = 0.0F;
/*     */     
/*     */     }
/* 232 */     else if (DRAW_OCCUPIED_ALPHA < 1.0F) {
/* 233 */       DRAW_OCCUPIED_ALPHA = 1.0F * (float)(CFG.currentTimeMillis - DRAW_OCCUPIED_TIME) / Game.settingsManager.CIVILIZATIONS_NAMES_INTERVAL;
/*     */       
/* 235 */       if (DRAW_OCCUPIED_ALPHA > 1.0F) {
/* 236 */         DRAW_OCCUPIED_ALPHA = 1.0F;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void updateOccupiedTimeHide() {
/* 243 */     if (DRAW_OCCUPIED_TIME_HIDE == 0L) {
/* 244 */       DRAW_OCCUPIED_TIME_HIDE = CFG.currentTimeMillis;
/* 245 */       DRAW_OCCUPIED_ALPHA = 1.0F;
/*     */     } else {
/*     */       
/* 248 */       DRAW_OCCUPIED_ALPHA = 1.0F - 1.0F * (float)(CFG.currentTimeMillis - DRAW_OCCUPIED_TIME_HIDE) / Game.settingsManager.CIVILIZATIONS_NAMES_INTERVAL / 2.0F;
/*     */       
/* 250 */       if (DRAW_OCCUPIED_ALPHA <= 0.0F) {
/* 251 */         DRAW_OCCUPIED_ALPHA = 0.0F;
/* 252 */         drawOccupiedHideAnimation = false;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void drawProvincesArmy(SpriteBatch oSB) {
/* 260 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_ARMY_MIN_SCALE) {
/* 261 */       drawProvincesArmy_Just(oSB, DRAW_ARMY_ALPHA);
/*     */     
/*     */     }
/* 264 */     else if (Game.mapTouchManager.selectMode && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_PEACE_VIEW && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_INVEST_IN_ECONOMY && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_INCREASE_TAX_EFFICIENCY && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DEVELOP_INFRASTRUCTURE && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_INCREASE_GROWTH_RATE && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_INCREASE_MANPOWER && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_CONVERT_RELIGION && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_CORE && Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_BUILDING) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 275 */       drawProvincesArmy_Just(oSB, 1.0F);
/*     */     }
/* 277 */     else if (drawHideAnimation && Game.mapScale.getCurrentScale() >= DRAW_ARMY_MIN_SCALE_ANIMATION) {
/* 278 */       drawProvincesArmy_Just(oSB, DRAW_ARMY_ALPHA);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static final void drawProvincesArmy_Just(SpriteBatch oSB, float fAlpha) {
/*     */     try {
/*     */       try {
/* 286 */         for (int i = 0; i < Game.activeArmySize; i++) {
/* 287 */           if (Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID).getDrawProvince()) {
/* 288 */             ((Game.HoveredArmy)Game.activeArmy.get(i)).iArmyID = Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID).getArmyKeyID(((Game.HoveredArmy)Game.activeArmy.get(i)).key);
/*     */             
/* 290 */             if (((Game.HoveredArmy)Game.activeArmy.get(i)).iArmyID < 0) {
/* 291 */               Game.removeActiveArmy(i);
/*     */             
/*     */             }
/* 294 */             else if (!(Game.getProvince(((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID).getArmy(((Game.HoveredArmy)Game.activeArmy.get(i)).iArmyID)).inBattle) {
/* 295 */               drawProvinceArmyActive(oSB, ((Game.HoveredArmy)Game.activeArmy.get(i)).iProvinceID, ((Game.HoveredArmy)Game.activeArmy.get(i)).iArmyID, fAlpha);
/*     */             }
/*     */           
/*     */           } 
/*     */         } 
/* 300 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 305 */         if (Game.hoveredArmy.iProvinceID >= 0) {
/* 306 */           Game.checkHoveredArmy_Fog();
/*     */           
/* 308 */           if (Game.getProvince(Game.hoveredArmy.iProvinceID).getDrawProvince()) {
/* 309 */             Game.hoveredArmy.iArmyID = Game.getProvince(Game.hoveredArmy.iProvinceID).getArmyKeyID(Game.hoveredArmy.key);
/*     */             
/* 311 */             if (!(Game.getProvince(Game.hoveredArmy.iProvinceID).getArmy(Game.hoveredArmy.iArmyID)).inBattle && 
/* 312 */               Game.hoveredArmy.iProvinceID >= 0 && Game.hoveredArmy.iArmyID >= 0) {
/* 313 */               drawProvinceArmyHover(oSB, Game.hoveredArmy.iProvinceID, Game.hoveredArmy.iArmyID, fAlpha);
/*     */             }
/*     */           }
/*     */         
/*     */         }
/*     */       
/* 319 */       } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */       
/* 323 */       drawProvinceArmyColorAlpha = new Color(1.0F, 1.0F, 1.0F, fAlpha);
/* 324 */       drawProvinceArmyTextColor = new Color(COLOR_ARMY.r, COLOR_ARMY.g, COLOR_ARMY.b, fAlpha);
/*     */       
/* 326 */       oSB.setColor(drawProvinceArmyColorAlpha);
/*     */       try {
/*     */         int i;
/* 329 */         for (i = 0; i < Game.NUM_OF_WASTELAND_PROVINCES_IN_VIEW; i++) {
/* 330 */           Game.getProvince(Game.getWastelandProvinceInViewID(i)).drawArmy(oSB, fAlpha);
/*     */         }
/*     */         
/* 333 */         for (i = 0; i < Game.NUM_OF_SEA_PROVINCES_IN_VIEW; i++) {
/* 334 */           Game.getProvince(Game.getSeaProvinceInViewID(i)).drawArmy(oSB, fAlpha);
/*     */         }
/*     */         
/* 337 */         for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 338 */           Game.getProvince(Game.getProvinceInViewID(i)).drawArmy(oSB, fAlpha);
/*     */         }
/*     */         
/* 341 */         for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 342 */           Game.getProvince(Game.getExtraProvinceInViewID(i)).drawArmy(oSB, fAlpha);
/*     */         }
/* 344 */       } catch (Exception ex) {
/* 345 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */       
/* 348 */       oSB.setColor(Color.WHITE);
/*     */       
/*     */       try {
/* 351 */         if (Game.regroupArmyShadows.size() > 0) {
/* 352 */           for (int i = 0; i < Game.regroupArmyShadows.size(); i++) {
/* 353 */             drawProvinceArmyWithFlag_Shadow(oSB, ((ArmyDivision_Shadow)Game.regroupArmyShadows.get(i)).iProvinceID, Color.WHITE, 0.5F, ((ArmyDivision_Shadow)Game.regroupArmyShadows.get(i)).sArmy, ((ArmyDivision_Shadow)Game.regroupArmyShadows.get(i)).iArmyWidth, ((ArmyDivision_Shadow)Game.regroupArmyShadows.get(i)).extraY);
/*     */           }
/*     */         }
/* 356 */       } catch (Exception exr) {
/* 357 */         CFG.exceptionStack(exr);
/*     */       } 
/* 359 */     } catch (Exception ex) {
/* 360 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 366 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static final void drawMapModeDetails(SpriteBatch oSB) {
/* 370 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_ARMY_MIN_SCALE) {
/* 371 */       int i; for (i = 0; i < Game.NUM_OF_SEA_PROVINCES_IN_VIEW; i++) {
/* 372 */         Game.getProvince(Game.getSeaProvinceInViewID(i)).drawDetails(oSB);
/*     */       }
/*     */       
/* 375 */       for (i = 0; i < Game.NUM_OF_SEA_PROVINCES_IN_VIEW; i++) {
/* 376 */         Game.getProvince(Game.getSeaProvinceInViewID(i)).drawDetailsSea(oSB);
/*     */       }
/*     */       
/* 379 */       for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 380 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawDetails(oSB);
/*     */       }
/*     */       
/* 383 */       for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 384 */         Game.getProvince(Game.getProvinceInViewID(i)).drawDetails(oSB);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final ProvinceDrawArmyINT updateDrawArmy(int nProvinceID) {
/* 396 */     if (Game.getProvince(nProvinceID).getFogDrawArmy()) {
/* 397 */       return new ProvinceDrawArmyINT()
/*     */         {
/*     */           public void drawArmy(SpriteBatch oSB, int nProvinceID, int nArmyID) {
/* 400 */             if (!(Game.getProvince(nProvinceID).getArmy(nArmyID)).inBattle) {
/* 401 */               ProvinceDrawArmy.drawProvinceArmyWithFlag(oSB, nProvinceID, nArmyID);
/*     */             }
/*     */           }
/*     */         };
/*     */     }
/*     */     
/* 407 */     return new ProvinceDrawArmyINT() {
/*     */         public void drawArmy(SpriteBatch oSB, int nProvinceID, int nArmyID) {}
/*     */       };
/*     */   }
/*     */   
/*     */   public static class ProvinceDrawDetailsINT {
/*     */     public String sText;
/*     */     public int iTextWidth;
/*     */     public int iShiftX;
/*     */     
/*     */     public ProvinceDrawDetailsINT() {
/* 418 */       this.sText = "";
/* 419 */       this.iTextWidth = 0;
/*     */       
/* 421 */       this.iShiftX = 0;
/* 422 */       this.iShiftY = 0;
/* 423 */       this.iWidth = 0;
/* 424 */       this.iHeight = 0;
/*     */     } public int iShiftY; public int iWidth; public int iHeight;
/*     */     public void drawDetails(SpriteBatch oSB, int nProvinceID) {}
/*     */     public MenuElement_Hover buildHover(int nProvinceID) {
/* 428 */       return null;
/*     */     }
/*     */     
/*     */     public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {} }
/*     */   
/*     */   public static final int getDetailsPosX(int nProvinceID) {
/* 434 */     return (int)(((Game.getProvince(nProvinceID)).iCenterShiftX + Game.getProvince(nProvinceID).getTranslateProvincePosX()) * Game.mapScale.getCurrentScale()) + (Game.getProvince(nProvinceID)).drawDetails.iShiftX;
/*     */   }
/*     */   
/*     */   public static final int getDetailsPosX_2(int nProvinceID) {
/* 438 */     return (int)(((Game.getProvince(nProvinceID)).iCenterShiftX + Game.getProvince(nProvinceID).getTranslateProvincePosX()) * Game.mapScale.getCurrentScale());
/*     */   }
/*     */   
/*     */   public static final int getDetailsPosY(int nProvinceID) {
/* 442 */     return (int)(((Game.getProvince(nProvinceID)).iCenterShiftY + Game.mapCoords.getPosY()) * Game.mapScale.getCurrentScale()) + (Game.getProvince(nProvinceID)).drawDetails.iShiftY;
/*     */   }
/*     */   
/*     */   public static final int getDetailsPosY_2(int nProvinceID) {
/* 446 */     return (int)(((Game.getProvince(nProvinceID)).iCenterShiftY + Game.mapCoords.getPosY()) * Game.mapScale.getCurrentScale());
/*     */   }
/*     */   
/*     */   public static final int getArmyPosX(int nProvinceID, int nArmyID) {
/* 450 */     return (int)(((Game.getProvince(nProvinceID)).iCenterShiftX + Game.getProvince(nProvinceID).getTranslateProvincePosX() + (Game.getProvince(nProvinceID).getArmy(nArmyID)).iShiftX_Scaled) * Game.mapScale.getCurrentScale()) + (Game.getProvince(nProvinceID).getArmy(nArmyID)).iShiftX;
/*     */   }
/*     */   
/*     */   public static final int getArmyPosY(int nProvinceID, int nArmyID) {
/* 454 */     return (int)(((Game.getProvince(nProvinceID)).iCenterShiftY + Game.mapCoords.getPosY() + (Game.getProvince(nProvinceID).getArmy(nArmyID)).iShiftY_Scaled) * Game.mapScale.getCurrentScale()) + (Game.getProvince(nProvinceID).getArmy(nArmyID)).iShiftY;
/*     */   }
/*     */   
/*     */   public static final int getArmyPosX_Shadow(int nProvinceID) {
/* 458 */     return (int)(((Game.getProvince(nProvinceID)).iCenterShiftX + Game.getProvince(nProvinceID).getTranslateProvincePosX()) * Game.mapScale.getCurrentScale());
/*     */   }
/*     */   
/*     */   public static final int getArmyPosY_Shadow(int nProvinceID) {
/* 462 */     return (int)(((Game.getProvince(nProvinceID)).iCenterShiftY + Game.mapCoords.getPosY()) * Game.mapScale.getCurrentScale());
/*     */   }
/*     */   
/*     */   public static final int getArmyWidth(int nArmyWidth) {
/* 466 */     return Images.armyLeft3_Width + nArmyWidth + 10;
/*     */   }
/*     */   
/*     */   public static final int getArmyHeight() {
/* 470 */     return ImageManager.getImage(Images.armyLeft).getHeight();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 475 */   public static Color moraleBG = new Color(0.0627451F, 0.0627451F, 0.101960786F, 1.0F);
/*     */   
/* 477 */   public static Color moraleGreen = new Color(0.11764706F, 0.50980395F, 0.101960786F, 1.0F);
/*     */   
/* 479 */   public static Color drawProvinceArmyColorAlpha = Color.WHITE;
/* 480 */   public static Color drawProvinceArmyTextColor = Color.WHITE;
/*     */   
/*     */   public static int armyFlagPosX;
/*     */   
/*     */   public static int armyFlagPosY;
/*     */   public static int armyFlagPosWidth;
/*     */   public static int armyFlagPosHeight;
/*     */   
/*     */   public static final void drawProvinceArmyWithFlag(SpriteBatch oSB, int nProvinceID, int nArmyID) {
/* 489 */     int nPosX = getArmyPosX(nProvinceID, nArmyID);
/* 490 */     int nPosY = getArmyPosY(nProvinceID, nArmyID);
/*     */     
/* 492 */     Province province = Game.getProvince(nProvinceID);
/* 493 */     ArmyDivision armyDivision = province.getArmy(nArmyID);
/*     */     
/* 495 */     drawProvinceArmyFlag_2(oSB, nPosX, nPosY, armyDivision.civID);
/* 496 */     ((Image)Images.armyLeft3.get(armyDivision.fMoraleDraw)).draw(oSB, nPosX, nPosY);
/*     */     
/* 498 */     nPosX += Images.armyLeft3_Width;
/*     */     
/* 500 */     drawProvinceArmy(oSB, nPosX, nPosY, armyDivision.iArmyWidth + 10, 
/*     */         
/* 502 */         (Game.getCiv(armyDivision.civID)).iArmyImgID, armyDivision.inRetreat);
/*     */     
/* 504 */     Renderer.drawText(oSB, CFG.FONT_ARMY, armyDivision.sArmy, nPosX + armyDivision.iArmyExtraPosX + 5, nPosY + 
/*     */         
/* 506 */         (int)(ImageManager.getImage(Images.armyLeft).getHeight() / 2.0F) - (int)(ARMY_HEIGHT / 2.0F), drawProvinceArmyTextColor);
/*     */   }
/*     */ 
/*     */   
/*     */   private static final void drawProvinceArmy(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, int ImageID, boolean inRetreat) {
/* 511 */     ImageManager.getImage(ImageID).draw2(oSB, nPosX, nPosY, nWidth, ImageManager.getImage(ImageID).getHeight(), true, false);
/*     */     
/* 513 */     if (inRetreat) {
/* 514 */       ImageManager.getImage(Images.armyRetreat).draw(oSB, nPosX + nWidth, nPosY + ImageManager.getImage(Images.armyLeft).getHeight() / 2 - ImageManager.getImage(Images.armyRetreat).getHeight() / 2);
/*     */     }
/*     */   }
/*     */   
/*     */   private static final void drawProvinceArmyFlag(SpriteBatch oSB, int nPosX, int nPosY, int nCivID, int ImageID) {
/* 519 */     ImageManager.getImage(ImageID).draw2(oSB, nPosX, nPosY, ImageManager.getImage(Images.armyFlag).getWidth() + 5, ImageManager.getImage(ImageID).getHeight());
/*     */     
/* 521 */     if (nCivID < 0) {
/* 522 */       ImageManager.getImage(Images.rebelsFlag).draw(oSB, nPosX + 3, nPosY + 2, ImageManager.getImage(Images.armyFlag).getWidth(), ImageManager.getImage(Images.armyFlag).getHeight());
/*     */     } else {
/*     */       
/* 525 */       Game.getCiv(nCivID).getFlag().draw(oSB, nPosX + 3, nPosY + 2, ImageManager.getImage(Images.armyFlag).getWidth(), ImageManager.getImage(Images.armyFlag).getHeight());
/*     */     } 
/*     */     
/* 528 */     ImageManager.getImage(Images.armyFlag).draw(oSB, nPosX + 3, nPosY + 2);
/*     */   }
/*     */   
/*     */   private static final void drawProvinceArmyFlag_2(SpriteBatch oSB, int nPosX, int nPosY, int nCivID) {
/* 532 */     if (nCivID < 0) {
/* 533 */       ImageManager.getImage(Images.rebelsFlag).draw(oSB, nPosX + armyFlagPosX, nPosY + armyFlagPosY, armyFlagPosWidth, armyFlagPosHeight);
/*     */     } else {
/*     */       
/* 536 */       Game.getCiv(nCivID).getFlag().draw(oSB, nPosX + armyFlagPosX, nPosY + armyFlagPosY, armyFlagPosWidth, armyFlagPosHeight);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void drawProvinceArmy_Units(SpriteBatch oSB, int nProvinceID, int nArmyID, Color armyColor, float fAlpha) {
/*     */     try {
/* 544 */       int nPosX = getArmyPosX(nProvinceID, nArmyID);
/* 545 */       int nPosY = getArmyPosY(nProvinceID, nArmyID);
/*     */       
/* 547 */       Province province = Game.getProvince(nProvinceID);
/*     */       
/* 549 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/*     */       
/* 551 */       int uID = ((ArmyRegiment)(province.getArmy(nArmyID)).lArmyRegiment.get(0)).uID;
/* 552 */       int aID = ((ArmyRegiment)(province.getArmy(nArmyID)).lArmyRegiment.get(0)).aID;
/* 553 */       int numOfUnits = ((ArmyRegiment)(province.getArmy(nArmyID)).lArmyRegiment.get(0)).num;
/*     */       
/* 555 */       for (int i = 1; i < (province.getArmy(nArmyID)).iArmyRegimentSize; i++) {
/* 556 */         if (uID == ((ArmyRegiment)(province.getArmy(nArmyID)).lArmyRegiment.get(i)).uID && aID == ((ArmyRegiment)(province.getArmy(nArmyID)).lArmyRegiment.get(i)).aID) {
/* 557 */           numOfUnits += ((ArmyRegiment)(province.getArmy(nArmyID)).lArmyRegiment.get(i)).num;
/*     */         } else {
/*     */ 
/*     */           
/*     */           try {
/* 562 */             Renderer.clipView_Start(oSB, nPosX, nPosY, ImageManager.getImage(Images.unitsFrameBattle).getWidth(), -ImageManager.getImage(Images.unitsFrameBattle).getHeight());
/* 563 */             ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(uID)).get(aID)).ImageID)).draw(oSB, nPosX, nPosY, ImageManager.getImage(Images.unitsFrameBattle).getHeight());
/* 564 */             Renderer.clipView_End(oSB);
/* 565 */           } catch (Exception ex) {
/* 566 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */           
/* 569 */           ImageManager.getImage(Images.unitsFrameBattle).draw(oSB, nPosX, nPosY);
/*     */           
/* 571 */           nPosX += ImageManager.getImage(Images.unitsFrameBattle).getWidth() + CFG.PADDING / 2;
/*     */           
/* 573 */           uID = ((ArmyRegiment)(province.getArmy(nArmyID)).lArmyRegiment.get(i)).uID;
/* 574 */           aID = ((ArmyRegiment)(province.getArmy(nArmyID)).lArmyRegiment.get(i)).aID;
/* 575 */           numOfUnits = ((ArmyRegiment)(province.getArmy(nArmyID)).lArmyRegiment.get(i)).num;
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 582 */       oSB.setColor(Color.WHITE);
/* 583 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void drawProvinceArmyWithFlag_Shadow(SpriteBatch oSB, int nProvinceID, Color armyColor, float fAlpha, String sArmy, int iArmyWidth, int extraY) {
/*     */     try {
/* 592 */       int nPosX = getArmyPosX_Shadow(nProvinceID) - (ImageManager.getImage(Images.armyMorale).getWidth() + ImageManager.getImage(Images.armyFlag).getWidth() + 5 + iArmyWidth + 10) / 2;
/* 593 */       int nPosY = getArmyPosY_Shadow(nProvinceID) + extraY * (getArmyHeight() + 2);
/*     */       
/* 595 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/*     */       
/* 597 */       drawProvinceArmyFlag(oSB, nPosX, nPosY, Game.player.iCivID, Images.armyLeft);
/*     */       
/* 599 */       oSB.setColor(new Color(moraleBG.r, moraleBG.g, moraleBG.b, fAlpha));
/* 600 */       Images.pix.draw2(oSB, nPosX + ImageManager.getImage(Images.armyFlag).getWidth() + 5, nPosY, ImageManager.getImage(Images.armyMorale).getWidth(), ImageManager.getImage(Images.armyMorale).getHeight());
/*     */       
/* 602 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/* 603 */       drawProvinceArmy(oSB, nPosX + ImageManager.getImage(Images.armyMorale).getWidth() + ImageManager.getImage(Images.armyFlag).getWidth() + 5, nPosY, iArmyWidth + 10, Images.army, false);
/*     */ 
/*     */ 
/*     */       
/* 607 */       Renderer.drawText(oSB, CFG.FONT_ARMY, sArmy, nPosX + 
/* 608 */           ImageManager.getImage(Images.armyMorale).getWidth() + ImageManager.getImage(Images.armyFlag).getWidth() + 5 + 5, nPosY + 
/* 609 */           (int)(ImageManager.getImage(Images.armyLeft).getHeight() / 2.0F) - (int)(ARMY_HEIGHT / 2.0F), new Color(armyColor.r, armyColor.g, armyColor.b, armyColor.a * fAlpha));
/*     */ 
/*     */       
/* 612 */       oSB.setColor(Color.WHITE);
/* 613 */     } catch (Exception ex) {
/* 614 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void drawProvinceArmyHover(SpriteBatch oSB, int nProvinceID, int nArmyID, float fAlpha) {
/* 621 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, Game.animationHover.getAlpha() / 255.0F * fAlpha));
/* 622 */     drawProvinceArmyHover(oSB, getArmyPosX(nProvinceID, nArmyID), getArmyPosY(nProvinceID, nArmyID), getArmyWidth((Game.getProvince(nProvinceID).getArmy(nArmyID)).iArmyWidth));
/* 623 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public static final void drawProvinceArmyHover_WithUnitsImages(SpriteBatch oSB, int nProvinceID, int nArmyID, float fAlpha) {
/* 627 */     int nPosX = getArmyPosX(nProvinceID, nArmyID);
/* 628 */     int nPosY = getArmyPosY(nProvinceID, nArmyID);
/*     */     
/* 630 */     List<Point_XY> tIDs = new ArrayList<>();
/* 631 */     for (int i = 0; i < (Game.getProvince(nProvinceID).getArmy(nArmyID)).iArmyRegimentSize; i++) {
/* 632 */       boolean add = true;
/*     */       
/* 634 */       for (int k = 0; k < tIDs.size(); k++) {
/* 635 */         if (((Point_XY)tIDs.get(k)).getPosX() == ((ArmyRegiment)(Game.getProvince(nProvinceID).getArmy(nArmyID)).lArmyRegiment.get(i)).uID && ((Point_XY)tIDs.get(k)).getPosY() == ((ArmyRegiment)(Game.getProvince(nProvinceID).getArmy(nArmyID)).lArmyRegiment.get(i)).aID) {
/* 636 */           add = false;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 641 */       if (add) {
/* 642 */         tIDs.add(new Point_XY(((ArmyRegiment)(Game.getProvince(nProvinceID).getArmy(nArmyID)).lArmyRegiment.get(i)).uID, ((ArmyRegiment)(Game.getProvince(nProvinceID).getArmy(nArmyID)).lArmyRegiment.get(i)).aID));
/*     */       }
/*     */     } 
/*     */     
/* 646 */     int nWidth = getArmyWidth((Game.getProvince(nProvinceID).getArmy(nArmyID)).iArmyWidth);
/* 647 */     int extraWidth = ImageManager.getImage(Images.armyUnitsFrame).getWidth() * tIDs.size();
/*     */     
/* 649 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, Game.animationHover.getAlpha() / 255.0F * fAlpha));
/* 650 */     drawProvinceArmyHover_Units(oSB, nPosX, nPosY, nWidth + extraWidth);
/* 651 */     oSB.setColor(Color.WHITE);
/*     */     
/* 653 */     drawProvinceArmy(oSB, nPosX - 5 + nWidth, nPosY, ImageManager.getImage(Images.armyUnitsFrame).getWidth(), Images.armyAlly, (Game.getProvince(nProvinceID).getArmy(nArmyID)).inRetreat);
/*     */ 
/*     */     
/* 656 */     for (int j = 0; j < tIDs.size(); j++) {
/*     */       
/* 658 */       Renderer.clipView_Start(oSB, nPosX + nWidth + 
/* 659 */           ImageManager.getImage(Images.armyUnitsFrame).getWidth() * j, CFG.GAME_HEIGHT - nPosY, 
/*     */           
/* 661 */           ImageManager.getImage(Images.armyUnitsFrame).getWidth(), 
/* 662 */           -ImageManager.getImage(Images.armyUnitsFrame).getHeight());
/*     */ 
/*     */       
/* 665 */       int unitImgWidth = (int)(((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((Point_XY)tIDs.get(j)).getPosX())).get(((Point_XY)tIDs.get(j)).getPosY())).ImageID)).getWidth() * ImageManager.getImage(Images.armyUnitsFrame).getHeight() / ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((Point_XY)tIDs.get(j)).getPosX())).get(((Point_XY)tIDs.get(j)).getPosY())).ImageID)).getHeight());
/*     */       
/* 667 */       ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(((Point_XY)tIDs.get(j)).getPosX())).get(((Point_XY)tIDs.get(j)).getPosY())).ImageID)).draw(oSB, nPosX + 
/* 668 */           ImageManager.getImage(Images.armyUnitsFrame).getWidth() / 2 - unitImgWidth / 2 + nWidth + ImageManager.getImage(Images.armyUnitsFrame).getWidth() * j, nPosY, unitImgWidth, 
/* 669 */           ImageManager.getImage(Images.armyUnitsFrame).getHeight());
/* 670 */       Renderer.clipView_End(oSB);
/* 671 */       ImageManager.getImage(Images.armyUnitsFrame).draw(oSB, nPosX + nWidth + ImageManager.getImage(Images.armyUnitsFrame).getWidth() * j, nPosY);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void drawProvinceArmyActive(SpriteBatch oSB, int nProvinceID, int nArmyID, float fAlpha) {
/*     */     try {
/* 678 */       if (nArmyID >= 0 && nArmyID < Game.getProvince(nProvinceID).getArmySize()) {
/* 679 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, Game.animationHover.getAlpha() / 255.0F * fAlpha));
/* 680 */         drawProvinceArmyActive(oSB, getArmyPosX(nProvinceID, nArmyID), getArmyPosY(nProvinceID, nArmyID), getArmyWidth((Game.getProvince(nProvinceID).getArmy(nArmyID)).iArmyWidth));
/* 681 */         oSB.setColor(Color.WHITE);
/*     */       } 
/* 683 */     } catch (Exception ex) {
/* 684 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void drawProvinceArmyHover(SpriteBatch oSB, int nPosX, int nPosY, int nWidth) {
/* 689 */     ImageManager.getImage(Images.armyHover).draw2(oSB, nPosX - 4, nPosY - 4, nWidth + 8 - ImageManager.getImage(Images.armyHover).getWidth(), ImageManager.getImage(Images.armyHover).getHeight());
/* 690 */     ImageManager.getImage(Images.armyHover).draw2(oSB, nPosX + nWidth + 4 - ImageManager.getImage(Images.armyHover).getWidth(), nPosY - 4, ImageManager.getImage(Images.armyHover).getWidth(), ImageManager.getImage(Images.armyHover).getHeight(), true, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void drawProvinceArmyHover_Units(SpriteBatch oSB, int nPosX, int nPosY, int nWidth) {
/* 698 */     ImageManager.getImage(Images.armyHover).draw2(oSB, nPosX - 4, nPosY - 4, nWidth + 8 - ImageManager.getImage(Images.armyHoverRight).getWidth(), ImageManager.getImage(Images.armyHover).getHeight());
/* 699 */     ImageManager.getImage(Images.armyHoverRight).draw2(oSB, nPosX + nWidth + 4 - ImageManager.getImage(Images.armyHoverRight).getWidth(), nPosY - 4, ImageManager.getImage(Images.armyHoverRight).getWidth(), ImageManager.getImage(Images.armyHoverRight).getHeight());
/*     */   }
/*     */ 
/*     */   
/*     */   private static final void drawProvinceArmyActive(SpriteBatch oSB, int nPosX, int nPosY, int nWidth) {
/* 704 */     ImageManager.getImage(Images.armyActive).draw2(oSB, nPosX - 4, nPosY - 4, nWidth + 8 - ImageManager.getImage(Images.armyActive).getWidth(), ImageManager.getImage(Images.armyActive).getHeight());
/* 705 */     ImageManager.getImage(Images.armyActive).draw2(oSB, nPosX + nWidth + 4 - ImageManager.getImage(Images.armyActive).getWidth(), nPosY - 4, ImageManager.getImage(Images.armyActive).getWidth(), ImageManager.getImage(Images.armyActive).getHeight(), true, false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateArmyHeight() {
/* 711 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */     
/* 713 */     glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_ARMY), "0123456789");
/* 714 */     ARMY_HEIGHT = (int)glyphLayout.height;
/*     */   }
/*     */   
/*     */   public static interface ProvinceDrawArmyINT {
/*     */     void drawArmy(SpriteBatch param1SpriteBatch, int param1Int1, int param1Int2);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvinceDrawArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */