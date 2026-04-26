/*     */ package aoc.kingdoms.lukasz.map.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveManager;
/*     */ import aoc.kingdoms.lukasz.map.RulersManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawArmy;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.badlogic.gdx.utils.JsonValue;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MapCities
/*     */ {
/*  33 */   public static Color COLOR_CITY_NAME = new Color(0.9137255F, 0.9137255F, 0.9137255F, 0.65F);
/*  34 */   public static Color COLOR_CITY_CAPITAL_NAME = new Color(0.92156863F, 0.92156863F, 0.92156863F, 0.85F);
/*     */   
/*     */   public static final int FONT_ID = 4;
/*     */   
/*  38 */   public List<Image> imageCity = new ArrayList<>();
/*  39 */   public List<Image> imageCityFort = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*  43 */   public CitiesSettings citiesSettings = new CitiesSettings();
/*     */ 
/*     */   
/*     */   public static class CitiesSettings
/*     */   {
/*     */     public int numOfCitiesImages;
/*     */     
/*     */     public float[] citiesScale;
/*     */     
/*     */     public float[] citiesScale_CurrentScale;
/*     */   }
/*     */   
/*  55 */   public static float citiesScaleGrowthRate = 1.0F;
/*     */   
/*     */   public static final int ACTIVE_CITIES_ANIMATION_TIME = 550;
/*     */   
/*     */   public final void updateCitiesScale_CurrentScale() {
/*  60 */     for (int i = this.citiesSettings.citiesScale_CurrentScale.length - 1; i >= 0; i--) {
/*  61 */       this.citiesSettings.citiesScale_CurrentScale[i] = Game.mapCities.citiesSettings.citiesScale[i] * Game.mapScale.getCurrentScale();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  68 */   public static long lTIME_ACTIVE_CITIES = 0L;
/*     */   
/*     */   public static final int HOVERED_CITIES_ANIMATION_TIME = 2000;
/*  71 */   public static long lTIME_HOVERED_CITIES = 0L; public CitiesInGame citiesInGame; public CapitalCityName capitalCityName;
/*     */   
/*     */   public final void drawCities(SpriteBatch oSB, float nScale) {
/*  74 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_CITIES_MIN_SCALE) {
/*  75 */       drawCities_Just(oSB, nScale, ProvinceDrawArmy.DRAW_CITIES_ALPHA);
/*     */     
/*     */     }
/*  78 */     else if (ProvinceDrawArmy.drawCitiesHideAnimation) {
/*  79 */       drawCities_Just(oSB, nScale, ProvinceDrawArmy.DRAW_CITIES_ALPHA);
/*     */     } 
/*     */ 
/*     */     
/*  83 */     if (Game.settingsManager.SETTINGS_PROVINCE_FLAGS > 0) {
/*  84 */       if (Game.settingsManager.SETTINGS_PROVINCE_FLAGS == 1) {
/*  85 */         if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/*  86 */           drawCities_Just_InGame_CivFlag(oSB, nScale, ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA);
/*     */         
/*     */         }
/*  89 */         else if (ProvinceDrawArmy.drawProvinceNamesHideAnimation) {
/*  90 */           drawCities_Just_InGame_CivFlag(oSB, nScale, ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA);
/*     */         
/*     */         }
/*     */       
/*     */       }
/*  95 */       else if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/*  96 */         drawCities_Just_InGame_CivFlagName(oSB, nScale, ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA);
/*     */       
/*     */       }
/*  99 */       else if (ProvinceDrawArmy.drawProvinceNamesHideAnimation) {
/* 100 */         drawCities_Just_InGame_CivFlagName(oSB, nScale, ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawCities_HighAllTheTime(SpriteBatch oSB, float nScale) {
/* 108 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_CITIES_MIN_SCALE) {
/* 109 */       drawCities_Just(oSB, nScale, ProvinceDrawArmy.DRAW_CITIES_ALPHA);
/*     */     
/*     */     }
/* 112 */     else if (ProvinceDrawArmy.drawCitiesHideAnimation) {
/* 113 */       drawCities_Just(oSB, nScale, ProvinceDrawArmy.DRAW_CITIES_ALPHA);
/*     */     } 
/*     */ 
/*     */     
/* 117 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/* 118 */       drawCities_Just_InGame_CivFlagName(oSB, nScale, ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA);
/*     */     
/*     */     }
/* 121 */     else if (ProvinceDrawArmy.drawProvinceNamesHideAnimation) {
/* 122 */       drawCities_Just_InGame_CivFlagName(oSB, nScale, ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCities() {
/* 133 */     this.citiesInGame = new CitiesInGame()
/*     */       {
/*     */         public void draw(SpriteBatch oSB, float nScale) {}
/*     */       };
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 173 */     this.capitalCityName = new CapitalCityName() {
/*     */         public void draw(SpriteBatch oSB, int nProvinceID, float fAlpha, int nPosX, int nPosY) {}
/*     */       };
/*     */     readSettings();
/*     */   }
/*     */   
/* 179 */   public final void updateCapitalCityName() { if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_IMPROVE_RELATIONS || Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DIPLOMACY_DAMAGE_RELATIONS) {
/* 180 */       this.capitalCityName = new CapitalCityName()
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nProvinceID, float fAlpha, int nPosX, int nPosY) {
/* 183 */             Renderer.drawText(oSB, 4, "" + Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getCivName(), nPosX + 
/* 184 */                 ImageManager.getImage(Images.capitalLeft).getWidth(), nPosY + (
/* 185 */                 ImageManager.getImage(Images.capitalLeft).getHeight() - (Game.getCiv(Game.getProvince(nProvinceID).getCivID())).iCapitalNameHeight) / 2, 
/*     */                 
/* 187 */                 (Game.getCiv(Game.player.iCivID)).diplomacy.isImprovingRelations(Game.getProvince(nProvinceID).getCivID()) ? 
/* 188 */                 new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, MapCities.COLOR_CITY_CAPITAL_NAME.a * fAlpha) : (
/*     */                 
/* 190 */                 (Game.getCiv(Game.player.iCivID)).diplomacy.isDamagingRelations(Game.getProvince(nProvinceID).getCivID()) ? 
/*     */                 
/* 192 */                 new Color(Colors.HOVER_NEGATIVE.r, Colors.HOVER_NEGATIVE.g, Colors.HOVER_NEGATIVE.b, Colors.HOVER_NEGATIVE.a * fAlpha) : 
/* 193 */                 new Color(MapCities.COLOR_CITY_CAPITAL_NAME.r, MapCities.COLOR_CITY_CAPITAL_NAME.g, MapCities.COLOR_CITY_CAPITAL_NAME.b, MapCities.COLOR_CITY_CAPITAL_NAME.a * fAlpha)));
/*     */           }
/*     */         };
/*     */     }
/*     */     else {
/*     */       
/* 199 */       this.capitalCityName = new CapitalCityName()
/*     */         {
/*     */           public void draw(SpriteBatch oSB, int nProvinceID, float fAlpha, int nPosX, int nPosY) {
/* 202 */             Renderer.drawText(oSB, 4, "" + Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getCivName(), nPosX + 
/* 203 */                 ImageManager.getImage(Images.capitalLeft).getWidth(), nPosY + (
/* 204 */                 ImageManager.getImage(Images.capitalLeft).getHeight() - (Game.getCiv(Game.getProvince(nProvinceID).getCivID())).iCapitalNameHeight) / 2, new Color(MapCities.COLOR_CITY_CAPITAL_NAME.r, MapCities.COLOR_CITY_CAPITAL_NAME.g, MapCities.COLOR_CITY_CAPITAL_NAME.b, MapCities.COLOR_CITY_CAPITAL_NAME.a * fAlpha));
/*     */           }
/*     */         };
/*     */     }  }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawCities_InGame(SpriteBatch oSB, float nScale) {
/* 214 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_CITIES_MIN_SCALE) {
/* 215 */       drawCities_Just_InGame(oSB, nScale, ProvinceDrawArmy.DRAW_CITIES_ALPHA);
/*     */     
/*     */     }
/* 218 */     else if (ProvinceDrawArmy.drawCitiesHideAnimation) {
/* 219 */       drawCities_Just_InGame(oSB, nScale, ProvinceDrawArmy.DRAW_CITIES_ALPHA);
/*     */     } 
/*     */ 
/*     */     
/* 223 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE)
/* 224 */     { drawCities_Just_InGame_CivFlag(oSB, nScale, ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA);
/*     */        }
/*     */     
/* 227 */     else if (ProvinceDrawArmy.drawProvinceNamesHideAnimation)
/* 228 */     { drawCities_Just_InGame_CivFlag(oSB, nScale, ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA); } 
/*     */   } public final void updateCitiesInGame() { if (Game.settingsManager.SETTINGS_CITIES) { if (Game.settingsManager.SETTINGS_PROVINCE_NAMES == 1) { this.citiesInGame = new CitiesInGame() { public void draw(SpriteBatch oSB, float nScale) { MapCities.this.drawCities_InGame_NamesLow(oSB, nScale); } }
/*     */           ; } else { this.citiesInGame = new CitiesInGame() { public void draw(SpriteBatch oSB, float nScale) { MapCities.this.drawCities_InGame(oSB, nScale); } }
/*     */           ; }
/*     */        }
/*     */     else { this.citiesInGame = new CitiesInGame() { public void draw(SpriteBatch oSB, float nScale) {} }; }
/* 234 */      } public final void drawCities_InGame_NamesLow(SpriteBatch oSB, float nScale) { if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/* 235 */       drawCities_Just_InGame_NamesLow(oSB, nScale, ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA);
/*     */     
/*     */     }
/* 238 */     else if (ProvinceDrawArmy.drawCitiesHideAnimation) {
/* 239 */       drawCities_Just_InGame_NamesLow(oSB, nScale, ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA);
/*     */     } 
/*     */ 
/*     */     
/* 243 */     if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/* 244 */       drawCities_Just_InGame_CivFlag(oSB, nScale, ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA);
/*     */     
/*     */     }
/* 247 */     else if (ProvinceDrawArmy.drawProvinceNamesHideAnimation) {
/* 248 */       drawCities_Just_InGame_CivFlag(oSB, nScale, ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA);
/*     */     }  }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final void drawCities_Just(SpriteBatch oSB, float nScale, float fAlpha) {
/* 256 */     float fAlpha2 = fAlpha * Game.mapScale.getCurrentScale() / 3.0F;
/*     */     
/* 258 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/*     */     
/* 260 */     float fontScale = Math.min(1.0F, Game.settingsManager.CITIES_FONT_SCALE * Game.mapScale.getCurrentScale());
/* 261 */     updateCitiesScale_CurrentScale();
/*     */     int i;
/* 263 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 264 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getDrawCities()) {
/* 265 */         Game.getProvince(Game.getProvinceInViewID(i)).drawCities(oSB, nScale, fAlpha, fAlpha2, fontScale);
/*     */       }
/*     */     } 
/*     */     
/* 269 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 270 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getDrawCities()) {
/* 271 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawCities(oSB, nScale, fAlpha, fAlpha2, fontScale);
/*     */       }
/*     */     } 
/*     */     
/* 275 */     if (Game.iActiveProvince >= 0) {
/* 276 */       long tempTime = CFG.currentTimeMillis;
/*     */       
/* 278 */       if (lTIME_ACTIVE_CITIES > tempTime - 550L) {
/* 279 */         if (Game.getProvince(Game.iActiveProvince).getDrawProvince()) {
/* 280 */           Game.getProvince(Game.iActiveProvince).drawCities(oSB, nScale, fAlpha * (float)(tempTime - lTIME_ACTIVE_CITIES) / 550.0F, fAlpha * (float)(tempTime - lTIME_ACTIVE_CITIES) / 550.0F, fontScale);
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 285 */       else if (Game.getProvince(Game.iActiveProvince).getDrawProvince()) {
/* 286 */         Game.getProvince(Game.iActiveProvince).drawCities(oSB, nScale, fAlpha, fAlpha, fontScale);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 292 */     if (Game.iHoveredProvinceID >= 0 && Game.iHoveredProvinceID != Game.iActiveProvince) {
/* 293 */       long tempTime = CFG.currentTimeMillis;
/*     */       
/* 295 */       if (lTIME_HOVERED_CITIES > tempTime - 2000L) {
/* 296 */         if (Game.getProvince(Game.iHoveredProvinceID).getDrawProvince()) {
/* 297 */           Game.getProvince(Game.iHoveredProvinceID).drawCities(oSB, nScale, fAlpha * (float)(tempTime - lTIME_HOVERED_CITIES) / 2000.0F, fAlpha * (float)(tempTime - lTIME_HOVERED_CITIES) / 2000.0F, fontScale);
/*     */         
/*     */         }
/*     */       
/*     */       }
/* 302 */       else if (Game.getProvince(Game.iHoveredProvinceID).getDrawProvince()) {
/* 303 */         Game.getProvince(Game.iHoveredProvinceID).drawCities(oSB, nScale, fAlpha, fAlpha, fontScale);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 309 */     oSB.setColor(Color.WHITE);
/* 310 */     ((BitmapFont)Renderer.fontMain.get(4)).getData().setScale(1.0F);
/*     */   }
/*     */   
/*     */   private final void drawCities_Just_InGame(SpriteBatch oSB, float nScale, float fAlpha) {
/* 314 */     float fAlpha2 = fAlpha * Game.mapScale.getCurrentScale() / 3.0F;
/*     */     
/* 316 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/*     */     
/* 318 */     float fontScale = Math.min(1.0F, Game.settingsManager.CITIES_FONT_SCALE * Game.mapScale.getCurrentScale());
/* 319 */     updateCitiesScale_CurrentScale();
/*     */     int i;
/* 321 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 322 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getDrawCities()) {
/* 323 */         Game.getProvince(Game.getProvinceInViewID(i)).drawCities_InGame(oSB, nScale, fAlpha, fAlpha2, fontScale);
/*     */       }
/*     */     } 
/*     */     
/* 327 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 328 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getDrawCities()) {
/* 329 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawCities_InGame(oSB, nScale, fAlpha, fAlpha2, fontScale);
/*     */       }
/*     */     } 
/*     */     
/* 333 */     if (Game.iActiveProvince >= 0) {
/* 334 */       long tempTime = CFG.currentTimeMillis;
/*     */       
/* 336 */       if (lTIME_ACTIVE_CITIES > tempTime - 550L) {
/* 337 */         if (Game.getProvince(Game.iActiveProvince).getDrawProvince()) {
/* 338 */           Game.getProvince(Game.iActiveProvince).drawCities_InGame(oSB, nScale, fAlpha * (float)(tempTime - lTIME_ACTIVE_CITIES) / 550.0F, fAlpha * (float)(tempTime - lTIME_ACTIVE_CITIES) / 550.0F, fontScale);
/*     */         
/*     */         }
/*     */       }
/* 342 */       else if (Game.getProvince(Game.iActiveProvince).getDrawProvince()) {
/* 343 */         Game.getProvince(Game.iActiveProvince).drawCities_InGame(oSB, nScale, fAlpha, fAlpha, fontScale);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 348 */     if (Game.iHoveredProvinceID >= 0 && Game.iHoveredProvinceID != Game.iActiveProvince) {
/* 349 */       long tempTime = CFG.currentTimeMillis;
/*     */       
/* 351 */       if (lTIME_HOVERED_CITIES > tempTime - 2000L) {
/* 352 */         if (Game.getProvince(Game.iHoveredProvinceID).getDrawProvince()) {
/* 353 */           Game.getProvince(Game.iHoveredProvinceID).drawCities_InGame(oSB, nScale, fAlpha * (float)(tempTime - lTIME_HOVERED_CITIES) / 2000.0F, fAlpha * (float)(tempTime - lTIME_HOVERED_CITIES) / 2000.0F, fontScale);
/*     */         
/*     */         }
/*     */       }
/* 357 */       else if (Game.getProvince(Game.iHoveredProvinceID).getDrawProvince()) {
/* 358 */         Game.getProvince(Game.iHoveredProvinceID).drawCities_InGame(oSB, nScale, fAlpha, fAlpha, fontScale);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 363 */     oSB.setColor(Color.WHITE);
/* 364 */     ((BitmapFont)Renderer.fontMain.get(4)).getData().setScale(1.0F);
/*     */   }
/*     */   public final void drawCities_Just_InGame_CivFlagName(SpriteBatch oSB, float nScale, float fAlpha) {
/*     */     int i;
/* 368 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 369 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getDrawCities()) {
/* 370 */         Game.getProvince(Game.getProvinceInViewID(i)).drawCities_InGame_CivFlagName(oSB, nScale, fAlpha);
/*     */       }
/*     */     } 
/*     */     
/* 374 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 375 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getDrawCities()) {
/* 376 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawCities_InGame_CivFlagName(oSB, nScale, fAlpha);
/*     */       }
/*     */     } 
/*     */     
/* 380 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public final void drawCities_Just_InGame_CivFlag(SpriteBatch oSB, float nScale, float fAlpha) {
/* 384 */     if (Game.settingsManager.SETTINGS_PROVINCE_FLAGS > 0) {
/* 385 */       int i; for (i = 0; i < (Game.getCiv(Game.player.iCivID)).diplomacy.iAtWarSize; i++) {
/* 386 */         int provinceID = Game.getCiv(((Integer)(Game.getCiv(Game.player.iCivID)).diplomacy.atWar.get(i)).intValue()).getCapitalProvinceID();
/*     */         
/* 388 */         if (provinceID >= 0 && Game.getProvince(provinceID).getDrawProvince()) {
/* 389 */           Game.getProvince(provinceID).drawCities_InGame_CivFlagWar(oSB, nScale, fAlpha);
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 394 */       for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 395 */         if ((Game.getProvince(Game.getProvinceInViewID(i))).isCapital) {
/* 396 */           Game.getProvince(Game.getProvinceInViewID(i)).drawCities_InGame_CivFlag(oSB, nScale, fAlpha);
/*     */         }
/*     */       } 
/*     */       
/* 400 */       for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 401 */         if ((Game.getProvince(Game.getExtraProvinceInViewID(i))).isCapital) {
/* 402 */           Game.getProvince(Game.getExtraProvinceInViewID(i)).drawCities_InGame_CivFlag(oSB, nScale, fAlpha);
/*     */         }
/*     */       } 
/*     */       
/* 406 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void drawCities_Just_InGame_NamesLow(SpriteBatch oSB, float nScale, float fAlpha) {
/* 411 */     float fAlpha2 = fAlpha * Game.mapScale.getCurrentScale() / 2.0F;
/*     */     
/* 413 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/*     */     
/* 415 */     float fontScale = Math.min(1.0F, Game.settingsManager.CITIES_FONT_SCALE * Game.mapScale.getCurrentScale());
/* 416 */     updateCitiesScale_CurrentScale();
/*     */     int i;
/* 418 */     for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 419 */       if (Game.getProvince(Game.getProvinceInViewID(i)).getDrawCities()) {
/* 420 */         Game.getProvince(Game.getProvinceInViewID(i)).drawCities_InGame_NamesLow_OnlyName(oSB, nScale, fAlpha, fAlpha2, fontScale);
/*     */       }
/*     */     } 
/*     */     
/* 424 */     for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 425 */       if (Game.getProvince(Game.getExtraProvinceInViewID(i)).getDrawCities()) {
/* 426 */         Game.getProvince(Game.getExtraProvinceInViewID(i)).drawCities_InGame_NamesLow_OnlyName(oSB, nScale, fAlpha, fAlpha2, fontScale);
/*     */       }
/*     */     } 
/*     */     
/* 430 */     if (Game.iActiveProvince >= 0) {
/* 431 */       long tempTime = CFG.currentTimeMillis;
/*     */       
/* 433 */       if (lTIME_ACTIVE_CITIES > tempTime - 550L) {
/* 434 */         if (Game.getProvince(Game.iActiveProvince).getDrawProvince()) {
/* 435 */           Game.getProvince(Game.iActiveProvince).drawCities_InGame_NamesLow_OnlyName(oSB, nScale, fAlpha * (float)(tempTime - lTIME_ACTIVE_CITIES) / 550.0F, fAlpha * (float)(tempTime - lTIME_ACTIVE_CITIES) / 550.0F, fontScale);
/*     */         
/*     */         }
/*     */       }
/* 439 */       else if (Game.getProvince(Game.iActiveProvince).getDrawProvince()) {
/* 440 */         Game.getProvince(Game.iActiveProvince).drawCities_InGame_NamesLow_OnlyName(oSB, nScale, fAlpha, fAlpha, fontScale);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 445 */     if (Game.iHoveredProvinceID >= 0 && Game.iHoveredProvinceID != Game.iActiveProvince) {
/* 446 */       long tempTime = CFG.currentTimeMillis;
/*     */       
/* 448 */       if (lTIME_HOVERED_CITIES > tempTime - 2000L) {
/* 449 */         if (Game.getProvince(Game.iHoveredProvinceID).getDrawProvince()) {
/* 450 */           Game.getProvince(Game.iHoveredProvinceID).drawCities_InGame_NamesLow_OnlyName(oSB, nScale, fAlpha * (float)(tempTime - lTIME_HOVERED_CITIES) / 2000.0F, fAlpha * (float)(tempTime - lTIME_HOVERED_CITIES) / 2000.0F, fontScale);
/*     */         
/*     */         }
/*     */       }
/* 454 */       else if (Game.getProvince(Game.iHoveredProvinceID).getDrawProvince()) {
/* 455 */         Game.getProvince(Game.iHoveredProvinceID).drawCities_InGame_NamesLow_OnlyName(oSB, nScale, fAlpha, fAlpha, fontScale);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 460 */     oSB.setColor(Color.WHITE);
/* 461 */     ((BitmapFont)Renderer.fontMain.get(4)).getData().setScale(1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void loadCitiesImages() {
/* 467 */     if (CFG.isDesktop() || !GameValues.value.MOBILE_LOAD_CITIES_2) {
/* 468 */       int i; for (i = 0; i < this.citiesSettings.numOfCitiesImages; i++) {
/* 469 */         this.imageCity.add(ImageManager.loadImage("gfx/cities/" + i + ".png"));
/*     */       }
/*     */       
/* 472 */       for (i = 0; i < this.citiesSettings.numOfCitiesImages; i++) {
/* 473 */         this.imageCityFort.add(ImageManager.loadImage("gfx/cities/fort/" + i + ".png"));
/*     */       }
/*     */     } else {
/*     */       
/* 477 */       this.imageCity.add(ImageManager.loadImage("gfx/cities/0.png"));
/* 478 */       this.imageCityFort.add(ImageManager.loadImage("gfx/cities/fort/0.png"));
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void readSettings() {
/* 483 */     Json json = new Json();
/* 484 */     FileHandle file = FileManager.loadFile("gfx/cities/" + (Game.highTextureSettings ? "Config.json" : "ConfigLow.json"));
/* 485 */     this.citiesSettings = (CitiesSettings)json.fromJson(CitiesSettings.class, file);
/*     */     
/* 487 */     this.citiesSettings.citiesScale_CurrentScale = new float[this.citiesSettings.citiesScale.length];
/*     */   }
/*     */   
/*     */   protected static class Config
/*     */   {
/*     */     public List<MapCities.GameCity> cities;
/*     */     public String name;
/*     */   }
/*     */   
/*     */   public static class GameCity
/*     */   {
/*     */     public String Name;
/*     */     public int x;
/*     */     public int y;
/*     */     public int p;
/*     */   }
/*     */   
/*     */   public final void buildCities() {
/*     */     try {
/* 506 */       List<GameCity> saveGameCities = new ArrayList<>();
/*     */ 
/*     */ 
/*     */       
/*     */       try {
/* 511 */         Config citiesData = readCities("cities.json");
/* 512 */         for (GameCity e : citiesData.cities) {
/* 513 */           saveGameCities.add(e);
/*     */         }
/*     */         
/* 516 */         citiesData = null;
/* 517 */       } catch (GdxRuntimeException ex) {
/* 518 */         CFG.exceptionStack((Throwable)ex);
/*     */       } 
/*     */       
/* 521 */       for (int i = 0, iSize = saveGameCities.size(); i < iSize; i++) {
/* 522 */         for (int j = 0; j < Game.getProvincesSize(); j++) {
/* 523 */           if (Game.getProvince(j).getMinX() <= ((GameCity)saveGameCities.get(i)).x * Game.mapBG.iMapScale && Game.getProvince(j).getMaxX() >= ((GameCity)saveGameCities.get(i)).x * Game.mapBG.iMapScale && 
/* 524 */             Game.getProvince(j).getMinY() <= ((GameCity)saveGameCities.get(i)).y * Game.mapBG.iMapScale && Game.getProvince(j).getMaxY() >= ((GameCity)saveGameCities.get(i)).y * Game.mapBG.iMapScale)
/*     */           {
/* 526 */             if (Game.pathContains(j, ((GameCity)saveGameCities.get(i)).x * Game.mapBG.iMapScale, ((GameCity)saveGameCities.get(i)).y * Game.mapBG.iMapScale)) {
/* 527 */               ((GameCity)saveGameCities.get(i)).p = j;
/*     */               
/*     */               break;
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/* 534 */       Json json = SaveManager.getJson();
/* 535 */       json.setElementType(Config.class, "cities", GameCity.class);
/*     */       
/* 537 */       FileHandle file = FileManager.getSaveType("map/" + Game.map.getFile_ActiveMap_Path() + "cities/" + "cities.json");
/* 538 */       file.writeString(json.prettyPrint(saveGameCities), false);
/*     */       
/* 540 */       Game.menuManager.addToastGold("Cities Generated!", Images.technology2);
/*     */       return;
/* 542 */     } catch (Exception ex) {
/* 543 */       CFG.exceptionStack(ex);
/*     */ 
/*     */       
/* 546 */       Game.menuManager.addToastGold("Cities Generation Error!", Images.technology2);
/*     */       return;
/*     */     } 
/*     */   } public final void loadCities() {
/* 550 */     boolean generateCities = false;
/*     */     
/*     */     try {
/* 553 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "cities/" + "cities.json");
/*     */       
/* 555 */       Json json = new Json();
/* 556 */       ArrayList<JsonValue> tempArrayData = (ArrayList<JsonValue>)json.fromJson(ArrayList.class, fileList);
/*     */       
/* 558 */       for (JsonValue jValue : tempArrayData) {
/* 559 */         GameCity oCityData = (GameCity)json.readValue(GameCity.class, jValue);
/*     */         
/* 561 */         if (oCityData.p >= 0 && oCityData.p < Game.getProvincesSize()) {
/* 562 */           Game.getProvince(oCityData.p).addCity(new City(oCityData.Name, oCityData.x * Game.mapBG.iMapScale, oCityData.y * Game.mapBG.iMapScale, 0));
/*     */         }
/*     */       } 
/*     */       
/* 566 */       tempArrayData.clear();
/* 567 */       tempArrayData = null;
/* 568 */     } catch (Exception ex) {
/* 569 */       CFG.exceptionStack(ex);
/* 570 */       generateCities = true;
/*     */     } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 610 */       FileHandle tempFileT = FileManager.loadFile("game/random/RandomProvinceNames.txt");
/* 611 */       String[] tempSplit = tempFileT.readString().split("\n");
/*     */       
/* 613 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 614 */         if (Game.getProvince(i).getCitiesSize() == 0) {
/* 615 */           Game.getProvince(i).setProvinceName(tempSplit[i % tempSplit.length]);
/*     */         }
/*     */       } 
/*     */       
/* 619 */       tempSplit = null;
/* 620 */     } catch (GdxRuntimeException ex) {
/* 621 */       CFG.exceptionStack((Throwable)ex);
/*     */     } 
/*     */     
/*     */     try {
/* 625 */       if (generateCities) {
/* 626 */         buildCities();
/*     */       } else {
/*     */         
/* 629 */         FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "cities/" + "build_cities.txt");
/* 630 */         boolean generate = Boolean.parseBoolean(tempFileT.readString());
/*     */         
/* 632 */         if (generate) {
/* 633 */           buildCities();
/*     */         }
/*     */       } 
/* 636 */     } catch (Exception ex) {
/* 637 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   private final Config readCities(String nFileName) {
/* 642 */     Json json = new Json();
/* 643 */     json.setElementType(Config.class, "cities", GameCity.class);
/*     */     
/* 645 */     return (Config)json.fromJson(Config.class, FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "cities/" + nFileName).reader("UTF8"));
/*     */   }
/*     */   
/*     */   public final void buildProvinceNames() {
/* 649 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 650 */       if (Game.getProvince(i).getCitiesSize() > 0) {
/* 651 */         Game.getProvince(i).setProvinceName((Game.getProvince(i).getCity(0)).sCityName);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void updateNameToNewTrueOwner(int iProvinceID, boolean updateNameNow) {
/*     */     try {
/* 660 */       if (Game.getProvince(iProvinceID).getCivID() == 0 || Game.getProvince(iProvinceID).getCitiesSize() == 0) {
/*     */         return;
/*     */       }
/*     */       
/* 664 */       String sCities = "";
/*     */       
/* 666 */       if (FileManager.loadFile("game/cities/" + (String)RulersManager.groups.get((Game.getCiv(Game.getProvince(iProvinceID).getCivID())).iGroupID) + ".txt").exists()) {
/* 667 */         FileHandle tempFileT = FileManager.loadFile("game/cities/" + (String)RulersManager.groups.get((Game.getCiv(Game.getProvince(iProvinceID).getCivID())).iGroupID) + ".txt");
/* 668 */         sCities = tempFileT.readString();
/*     */       }
/* 670 */       else if (FileManager.loadFile("game/cities/" + (Game.getCiv(Game.getProvince(iProvinceID).getCivID())).realTag + ".txt").exists()) {
/* 671 */         FileHandle tempFileT = FileManager.loadFile("game/cities/" + (Game.getCiv(Game.getProvince(iProvinceID).getCivID())).realTag + ".txt");
/* 672 */         sCities = tempFileT.readString();
/*     */       } else {
/*     */         
/* 675 */         FileHandle fileList = FileManager.loadFile("game/rulersRandom/link/" + (Game.getCiv(Game.getProvince(iProvinceID).getCivID())).realTag + ".txt");
/* 676 */         String nFile = fileList.readString();
/*     */         
/* 678 */         if (FileManager.loadFile("game/rulersRandom/link/" + (Game.getCiv(Game.getProvince(iProvinceID).getCivID())).realTag + ".txt").exists() && FileManager.loadFile("game/cities/" + nFile + ".txt").exists()) {
/* 679 */           FileHandle fileList2 = FileManager.loadFile("game/cities/" + nFile + ".txt");
/* 680 */           sCities = fileList2.readString();
/*     */         } 
/*     */       } 
/*     */       
/* 684 */       if (sCities.length() > 0 && 
/* 685 */         sCities.indexOf((Game.getProvince(iProvinceID).getCity(0)).sCityName + "=") >= 0) {
/* 686 */         sCities = sCities.substring(sCities.indexOf((Game.getProvince(iProvinceID).getCity(0)).sCityName));
/*     */         
/* 688 */         int tIndex = sCities.indexOf('\n', sCities.indexOf("=") + 1);
/* 689 */         sCities = sCities.substring(sCities.indexOf("=") + 1, (tIndex < 0) ? sCities.length() : tIndex);
/*     */         
/* 691 */         if (sCities.length() > 1 && sCities.indexOf("=") < 0) {
/* 692 */           Game.addSimpleTask(new Game.SimpleTask(sCities, iProvinceID)
/*     */               {
/*     */                 public void update() {
/* 695 */                   Game.getProvince(this.id).getCity(0).setCityName(this.id, this.taskKey);
/*     */                 }
/*     */               });
/*     */ 
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/*     */       
/* 704 */       if (updateNameNow) {
/*     */         try {
/* 706 */           Game.getProvince(iProvinceID).getCity(0).setCityNameOriginal(iProvinceID);
/* 707 */         } catch (Exception ex) {
/* 708 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } else {
/*     */         
/* 712 */         Game.addSimpleTask(new Game.SimpleTask("updateCityName" + iProvinceID, iProvinceID)
/*     */             {
/*     */               public void update() {
/*     */                 try {
/* 716 */                   Game.getProvince(this.id).getCity(0).setCityNameOriginal(this.id);
/* 717 */                 } catch (Exception ex) {
/* 718 */                   CFG.exceptionStack(ex);
/*     */                 } 
/*     */               }
/*     */             });
/*     */       } 
/* 723 */     } catch (Exception ex) {
/* 724 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void updateNameToNewTrueOwner_Civ(int iCivID, boolean updateNameNow) {
/*     */     try {
/* 730 */       if (iCivID == 0 || Game.getCiv(iCivID).getNumOfProvinces() == 0) {
/*     */         return;
/*     */       }
/*     */       
/* 734 */       String sCities = "";
/*     */       
/* 736 */       if (FileManager.loadFile("game/cities/" + (String)RulersManager.groups.get((Game.getCiv(iCivID)).iGroupID) + ".txt").exists()) {
/* 737 */         FileHandle tempFileT = FileManager.loadFile("game/cities/" + (String)RulersManager.groups.get((Game.getCiv(iCivID)).iGroupID) + ".txt");
/* 738 */         sCities = tempFileT.readString();
/*     */       }
/* 740 */       else if (FileManager.loadFile("game/cities/" + (Game.getCiv(iCivID)).realTag + ".txt").exists()) {
/* 741 */         FileHandle tempFileT = FileManager.loadFile("game/cities/" + (Game.getCiv(iCivID)).realTag + ".txt");
/* 742 */         sCities = tempFileT.readString();
/*     */       } else {
/*     */         
/* 745 */         FileHandle fileList = FileManager.loadFile("game/rulersRandom/link/" + (Game.getCiv(iCivID)).realTag + ".txt");
/* 746 */         String nFile = fileList.readString();
/*     */         
/* 748 */         if (FileManager.loadFile("game/rulersRandom/link/" + (Game.getCiv(iCivID)).realTag + ".txt").exists() && FileManager.loadFile("game/cities/" + nFile + ".txt").exists()) {
/* 749 */           FileHandle fileList2 = FileManager.loadFile("game/cities/" + nFile + ".txt");
/* 750 */           sCities = fileList2.readString();
/*     */         } 
/*     */       } 
/*     */       
/* 754 */       if (sCities.length() > 0)
/* 755 */         for (int i = 0; i < Game.getCiv(iCivID).getNumOfProvinces(); i++) {
/* 756 */           if (Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getCitiesSize() > 0) {
/* 757 */             if (sCities.indexOf((Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getCity(0)).sCityName + "=") >= 0) {
/* 758 */               String tempCities = sCities.substring(sCities.indexOf((Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getCity(0)).sCityName));
/*     */               
/* 760 */               int tIndex = tempCities.indexOf('\n', tempCities.indexOf("=") + 1);
/* 761 */               tempCities = tempCities.substring(tempCities.indexOf("=") + 1, (tIndex < 0) ? tempCities.length() : tIndex);
/*     */               
/* 763 */               if (tempCities.length() > 1 && tempCities.indexOf("=") < 0) {
/* 764 */                 Game.gameThreadUpdate.addSimpleTask_First(new Game.SimpleTask(tempCities, Game.getCiv(iCivID).getProvinceID(i))
/*     */                     {
/*     */                       public void update() {
/* 767 */                         Game.getProvince(this.id).getCity(0).setCityName(this.id, this.taskKey);
/*     */                       }
/*     */                     });
/*     */                 
/*     */                 continue;
/*     */               } 
/*     */             } 
/*     */             
/* 775 */             if (updateNameNow) {
/*     */               try {
/* 777 */                 Game.getProvince(Game.getCiv(iCivID).getProvinceID(i)).getCity(0).setCityNameOriginal(Game.getCiv(iCivID).getProvinceID(i));
/* 778 */               } catch (Exception ex) {
/* 779 */                 CFG.exceptionStack(ex);
/*     */               } 
/*     */             } else {
/*     */               
/* 783 */               Game.gameThreadUpdate.addSimpleTask_First(new Game.SimpleTask("updateCityName" + Game.getCiv(iCivID).getProvinceID(i), Game.getCiv(iCivID).getProvinceID(i))
/*     */                   {
/*     */                     public void update() {
/*     */                       try {
/* 787 */                         Game.getProvince(this.id).getCity(0).setCityNameOriginal(this.id);
/* 788 */                       } catch (Exception ex) {
/* 789 */                         CFG.exceptionStack(ex);
/*     */                       } 
/*     */                     }
/*     */                   });
/*     */             } 
/*     */           } 
/*     */           continue;
/*     */         }  
/* 797 */     } catch (Exception ex) {
/* 798 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final String getProvinceCityTitle(int iProvinceID) {
/* 805 */     if (Game.getProvince(iProvinceID).getCivID() == 0) {
/* 806 */       return "";
/*     */     }
/*     */     
/* 809 */     if ((Game.getProvince(iProvinceID)).isCapital) {
/* 810 */       return Game.lang.get("CapitalCity");
/*     */     }
/*     */     
/* 813 */     if (Game.getProvince(iProvinceID).getGrowthRateWithBonuses() >= GameValues.growthRate.GROWTH_RATE_MAJOR_CITY) {
/* 814 */       return Game.lang.get("MajorCity");
/*     */     }
/*     */     
/* 817 */     if (Game.getProvince(iProvinceID).getGrowthRateWithBonuses() >= GameValues.growthRate.GROWTH_RATE_CITY) {
/* 818 */       return Game.lang.get("City");
/*     */     }
/*     */     
/* 821 */     if (Game.getProvince(iProvinceID).getGrowthRateWithBonuses() >= GameValues.growthRate.GROWTH_RATE_TOWN) {
/* 822 */       return Game.lang.get("Town");
/*     */     }
/*     */     
/* 825 */     if (Game.getProvince(iProvinceID).getGrowthRateWithBonuses() >= GameValues.growthRate.GROWTH_RATE_VILLAGE) {
/* 826 */       return Game.lang.get("Village");
/*     */     }
/*     */ 
/*     */     
/* 830 */     return Game.lang.get("SmallVillage");
/*     */   }
/*     */ 
/*     */   
/*     */   public final void updateCities() {
/*     */     int i;
/* 836 */     for (i = 0; i < Game.getProvincesSize(); i++) {
/* 837 */       Game.getProvince(i).setDrawCities(false);
/*     */     }
/*     */     
/* 840 */     for (i = 1; i < Game.getCivsSize(); i++) {
/* 841 */       updateCities(i);
/*     */     }
/*     */   }
/*     */   
/*     */   public final void updateCities(int nCivID) {
/*     */     try {
/* 847 */       int tempNumOfCities = (int)Math.ceil((Game.getCiv(nCivID).getNumOfProvinces() * Game.settingsManager.PERCENTAGE_OF_CITIES_ON_MAP));
/*     */       
/* 849 */       int tMaxPopulation = 1;
/*     */       
/* 851 */       List<Integer> tempProvinces = new ArrayList<>();
/*     */       
/* 853 */       for (int i = 0; i < Game.getCiv(nCivID).getNumOfProvinces(); i++) {
/* 854 */         tempProvinces.add(Integer.valueOf(Game.getCiv(nCivID).getProvinceID(i)));
/* 855 */         Game.getProvince(Game.getCiv(nCivID).getProvinceID(i)).setDrawCities(false);
/*     */         
/* 857 */         if (!Game.getProvince(Game.getCiv(nCivID).getProvinceID(i)).isOccupied() && tMaxPopulation < Game.getProvince(Game.getCiv(nCivID).getProvinceID(i)).getPopulationTotal()) {
/* 858 */           tMaxPopulation = Game.getProvince(Game.getCiv(nCivID).getProvinceID(i)).getPopulationTotal();
/*     */         }
/*     */       } 
/*     */       
/* 862 */       for (int j = 0; j < tempNumOfCities && tempProvinces.size() > 0; j++) {
/* 863 */         int largestProvinceID = 0;
/* 864 */         int largestPopulation = Game.getProvince(((Integer)tempProvinces.get(largestProvinceID)).intValue()).getPopulationTotal();
/*     */         
/* 866 */         for (int k = 1, iSize = tempProvinces.size(); k < iSize; k++) {
/* 867 */           if (largestPopulation < Game.getProvince(((Integer)tempProvinces.get(k)).intValue()).getPopulationTotal()) {
/* 868 */             largestProvinceID = k;
/* 869 */             largestPopulation = Game.getProvince(((Integer)tempProvinces.get(largestProvinceID)).intValue()).getPopulationTotal();
/*     */           } 
/*     */         } 
/*     */         
/* 873 */         Game.getProvince(((Integer)tempProvinces.get(largestProvinceID)).intValue()).setDrawCities(true);
/* 874 */         tempProvinces.remove(largestProvinceID);
/*     */       } 
/*     */       
/* 877 */       if (Game.getCiv(nCivID).getCapitalProvinceID() >= 0) {
/* 878 */         Game.getProvince(Game.getCiv(nCivID).getCapitalProvinceID()).setDrawCities(true);
/*     */       }
/*     */       
/* 881 */       tempProvinces.clear();
/* 882 */     } catch (Exception ex) {
/* 883 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static interface CitiesInGame {
/*     */     void draw(SpriteBatch param1SpriteBatch, float param1Float);
/*     */   }
/*     */   
/*     */   public static interface CapitalCityName {
/*     */     void draw(SpriteBatch param1SpriteBatch, int param1Int1, float param1Float, int param1Int2, int param1Int3);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\MapCities.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */