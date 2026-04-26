/*     */ package aoc.kingdoms.lukasz.map.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceNamesManager;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class City
/*     */ {
/*     */   public int iPosX;
/*     */   public int iPosY;
/*  23 */   public String sCityName = null;
/*  24 */   public String sCityNameOriginal = null;
/*     */   
/*  26 */   public int iWidth = 0;
/*  27 */   public int iHeight = 0;
/*     */   
/*  29 */   public int iCityLevel = 0;
/*     */   
/*  31 */   public int imageID = 0;
/*     */   public static final int PADDING = 10;
/*     */   public static final int PADDING_NAME = 5;
/*     */   
/*     */   public City(String sName, int nPosX, int nPosY, int iCityLevel) {
/*  36 */     this.sCityName = sName;
/*  37 */     this.sCityNameOriginal = sName;
/*     */     
/*  39 */     updateCityNameWidth();
/*     */     
/*  41 */     this.iPosX = nPosX;
/*  42 */     this.iPosY = nPosY;
/*     */     
/*  44 */     this.iCityLevel = iCityLevel;
/*     */     
/*  46 */     this.imageID = Game.oR.nextInt(Game.mapCities.imageCity.size());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawCity(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha, float fAlpha2, float fontScale) {
/*  52 */     Province province = Game.getProvince(nProvinceID);
/*     */     
/*  54 */     float tScale = province.cityScale * Game.mapScale.getCurrentScale();
/*     */ 
/*     */     
/*  57 */     if (province.getFortLevel() > 0) {
/*  58 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha2));
/*     */       
/*  60 */       ((Image)Game.mapCities.imageCityFort.get(this.imageID)).draw(oSB, 
/*  61 */           (int)((getPosX() + province.getTranslateProvincePosX()) * nScale - ((Image)Game.mapCities.imageCityFort.get(this.imageID)).getWidth() * tScale / 2.0F), 
/*  62 */           (int)((getPosY() + Game.mapCoords.getPosY()) * nScale) - (int)(((Image)Game.mapCities.imageCityFort.get(this.imageID)).getHeight() * tScale / 2.0F), tScale);
/*     */     }
/*     */     else {
/*     */       
/*  66 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha2));
/*     */       
/*  68 */       ((Image)Game.mapCities.imageCity.get(this.imageID)).draw(oSB, 
/*  69 */           (int)((getPosX() + province.getTranslateProvincePosX()) * nScale - ((Image)Game.mapCities.imageCity.get(this.imageID)).getWidth() * tScale / 2.0F), 
/*  70 */           (int)((getPosY() + Game.mapCoords.getPosY()) * nScale) - (int)(((Image)Game.mapCities.imageCity.get(this.imageID)).getHeight() * tScale / 2.0F), tScale);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawCity_CivFlagName(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha) {
/*  76 */     drawCityName_Capital_Civ(oSB, nProvinceID, nScale, fAlpha);
/*     */   }
/*     */   
/*     */   public final void drawCity_CivFlag(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha) {
/*  80 */     Map.drawProvincesFlags.drawCity_CivFlag(oSB, nProvinceID, nScale, fAlpha, getDrawPosX(nProvinceID, nScale), getDrawPosY(nProvinceID, nScale));
/*     */   }
/*     */   
/*     */   public final void drawCity_InGame(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha, float fAlpha2, float fontScale) {
/*  84 */     Province province = Game.getProvince(nProvinceID);
/*     */     
/*  86 */     float tScale = province.cityScale * Game.mapScale.getCurrentScale();
/*     */ 
/*     */     
/*  89 */     if (province.getFortLevel() > 0) {
/*  90 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha2));
/*     */       
/*  92 */       Image image = Game.mapCities.imageCityFort.get(this.imageID);
/*     */       
/*  94 */       image.draw(oSB, 
/*  95 */           (int)((getPosX() + province.getTranslateProvincePosX()) * nScale - image.getWidth() * tScale / 2.0F), 
/*  96 */           (int)((getPosY() + Game.mapCoords.getPosY()) * nScale) - (int)(image.getHeight() * tScale / 2.0F), tScale);
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */       
/* 104 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha2));
/*     */       
/* 106 */       Image image = Game.mapCities.imageCity.get(this.imageID);
/*     */       
/* 108 */       image.draw(oSB, 
/* 109 */           (int)((getPosX() + province.getTranslateProvincePosX()) * nScale - image.getWidth() * tScale / 2.0F), 
/* 110 */           (int)((getPosY() + Game.mapCoords.getPosY()) * nScale) - (int)(image.getHeight() * tScale / 2.0F), tScale);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public final void drawCity_InGame_NamesLow(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha, float fAlpha2, float fontScale) {
/* 116 */     Province province = Game.getProvince(nProvinceID);
/*     */     
/* 118 */     float tScale = Game.mapCities.citiesSettings.citiesScale_CurrentScale[this.iCityLevel];
/*     */     
/* 120 */     if (province.getFortLevel() > 0) {
/* 121 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/*     */       
/* 123 */       Image image = Game.mapCities.imageCityFort.get(this.imageID);
/*     */       
/* 125 */       image.draw(oSB, 
/* 126 */           (int)((getPosX() + province.getTranslateProvincePosX()) * nScale - image.getWidth() * tScale / 2.0F), 
/* 127 */           (int)((getPosY() + Game.mapCoords.getPosY()) * nScale) - (int)(image.getHeight() * tScale / 2.0F), tScale);
/*     */     }
/*     */     else {
/*     */       
/* 131 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha2));
/*     */       
/* 133 */       Image image = Game.mapCities.imageCity.get(this.imageID);
/*     */       
/* 135 */       image.draw(oSB, 
/* 136 */           (int)((getPosX() + province.getTranslateProvincePosX()) * nScale - image.getWidth() * tScale / 2.0F), 
/* 137 */           (int)((getPosY() + Game.mapCoords.getPosY()) * nScale) - (int)(image.getHeight() * tScale / 2.0F), tScale);
/*     */ 
/*     */       
/* 140 */       drawCityName(oSB, 
/* 141 */           (int)((getPosX() + province.getTranslateProvincePosX()) * nScale - this.iWidth * fontScale / 2.0F), 
/* 142 */           (int)((getPosY() + Game.mapCoords.getPosY()) * nScale) + (int)(image.getHeight() * tScale / 2.0F + CFG.PADDING + (CFG.PADDING / 2)), fAlpha, fontScale);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void drawCity_InGame_NamesLow_OnlyName(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha, float fAlpha2, float fontScale) {
/* 147 */     drawCityName(oSB, 
/* 148 */         (int)((getPosX() + Game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale - this.iWidth * fontScale / 2.0F), 
/* 149 */         (int)((getPosY() + Game.mapCoords.getPosY()) * nScale), fAlpha, fontScale);
/*     */     
/* 151 */     float tScale = Game.mapCities.citiesSettings.citiesScale_CurrentScale[this.iCityLevel];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawCity_NameNotCapital(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha, float fontScale) {
/* 157 */     Province province = Game.getProvince(nProvinceID);
/*     */     
/* 159 */     float tScale = Game.mapCities.citiesSettings.citiesScale_CurrentScale[this.iCityLevel];
/*     */     
/* 161 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/*     */     
/* 163 */     if (province.getFortLevel() > 0) {
/* 164 */       if (!province.isCapital) {
/* 165 */         drawCityName(oSB, 
/* 166 */             (int)((getPosX() + province.getTranslateProvincePosX()) * nScale - this.iWidth * fontScale / 2.0F), 
/* 167 */             (int)((getPosY() + Game.mapCoords.getPosY()) * nScale) + (int)(((Image)Game.mapCities.imageCityFort.get(this.imageID)).getHeight() * tScale / 2.0F + CFG.PADDING + (CFG.PADDING / 2)), fAlpha, fontScale);
/*     */       
/*     */       }
/*     */     }
/* 171 */     else if (!province.isCapital) {
/* 172 */       drawCityName(oSB, 
/* 173 */           (int)((getPosX() + province.getTranslateProvincePosX()) * nScale - this.iWidth * fontScale / 2.0F), 
/* 174 */           (int)((getPosY() + Game.mapCoords.getPosY()) * nScale) + (int)(((Image)Game.mapCities.imageCity.get(this.imageID)).getHeight() * tScale / 2.0F + CFG.PADDING + (CFG.PADDING / 2)), fAlpha, fontScale);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawCity_Name(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha, float fontScale) {
/* 181 */     Province province = Game.getProvince(nProvinceID);
/*     */     
/* 183 */     float tScale = Game.mapCities.citiesSettings.citiesScale_CurrentScale[this.iCityLevel];
/*     */     
/* 185 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/*     */     
/* 187 */     if (province.getFortLevel() > 0) {
/* 188 */       if (province.isCapital) {
/* 189 */         drawCityName_Capital(oSB, nProvinceID, nScale, fAlpha, tScale);
/*     */       } else {
/*     */         
/* 192 */         drawCityName(oSB, 
/* 193 */             (int)((getPosX() + province.getTranslateProvincePosX()) * nScale - this.iWidth * fontScale / 2.0F), 
/* 194 */             (int)((getPosY() + Game.mapCoords.getPosY()) * nScale) + (int)(((Image)Game.mapCities.imageCityFort.get(this.imageID)).getHeight() * tScale / 2.0F + CFG.PADDING + (CFG.PADDING / 2)), fAlpha, fontScale);
/*     */       }
/*     */     
/*     */     }
/* 198 */     else if (province.isCapital) {
/* 199 */       drawCityName_Capital(oSB, nProvinceID, nScale, fAlpha, tScale);
/*     */     } else {
/*     */       
/* 202 */       drawCityName(oSB, 
/* 203 */           (int)((getPosX() + province.getTranslateProvincePosX()) * nScale - this.iWidth * fontScale / 2.0F), 
/* 204 */           (int)((getPosY() + Game.mapCoords.getPosY()) * nScale) + (int)(((Image)Game.mapCities.imageCity.get(this.imageID)).getHeight() * tScale / 2.0F + CFG.PADDING + (CFG.PADDING / 2)), fAlpha, fontScale);
/*     */     } 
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
/*     */   private final void drawCityName(SpriteBatch oSB, int nX, int nY, float fAlpha, float fontScale) {
/* 217 */     ((BitmapFont)Renderer.fontMain.get(4)).getData().setScale(fontScale);
/*     */     
/* 219 */     Renderer.drawText(oSB, 4, this.sCityName, nX, nY, new Color(MapCities.COLOR_CITY_NAME.r, MapCities.COLOR_CITY_NAME.g, MapCities.COLOR_CITY_NAME.b, MapCities.COLOR_CITY_NAME.a * fAlpha));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final void drawCityName_Capital(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha, float tScale) {
/* 228 */     int nPosX = getDrawPosX(nProvinceID, nScale);
/* 229 */     int nPosY = getDrawPosY(nProvinceID, nScale);
/*     */     
/* 231 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.9F * fAlpha));
/*     */     
/* 233 */     int tWidth = getDrawWidth();
/*     */     
/* 235 */     nPosX -= tWidth / 2;
/*     */     
/* 237 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 239 */     Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getFlag().getTexture().bind(1);
/* 240 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 242 */     ImageManager.getImage(Images.capitalLeft).draw(oSB, nPosX, nPosY);
/* 243 */     if (Game.iHoveredCapitalProvinceID == nProvinceID) {
/* 244 */       ImageManager.getImage(Images.capitalLeft).draw(oSB, nPosX, nPosY);
/*     */     }
/* 246 */     oSB.flush();
/* 247 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 249 */     ImageManager.getImage(Images.capitalLeftOver).draw(oSB, nPosX, nPosY);
/*     */     
/* 251 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F * fAlpha));
/*     */     
/* 253 */     ImageManager.getImage(Images.capitalRight).draw2(oSB, nPosX + ImageManager.getImage(Images.capitalLeft).getWidth(), nPosY, this.iWidth + 5 + 10, ImageManager.getImage(Images.capitalRight).getHeight(), true, false);
/*     */     
/* 255 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 260 */     ((BitmapFont)Renderer.fontMain.get(4)).getData().setScale(Game.settingsManager.CITIES_CAPITAL_FONT_SCALE);
/*     */     
/* 262 */     Renderer.drawText(oSB, 4, "" + this.sCityName, nPosX + 
/* 263 */         ImageManager.getImage(Images.capitalLeft).getWidth() + 5, nPosY + (
/* 264 */         ImageManager.getImage(Images.capitalLeft).getHeight() - this.iHeight) / 2, new Color(MapCities.COLOR_CITY_CAPITAL_NAME.r, MapCities.COLOR_CITY_CAPITAL_NAME.g, MapCities.COLOR_CITY_CAPITAL_NAME.b, MapCities.COLOR_CITY_CAPITAL_NAME.a * fAlpha));
/*     */ 
/*     */     
/* 267 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   private final void drawCityName_Capital_Civ(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha) {
/* 271 */     int nPosX = getDrawPosX(nProvinceID, nScale);
/* 272 */     int nPosY = getDrawPosY(nProvinceID, nScale);
/*     */     
/* 274 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.9F * fAlpha));
/*     */     
/* 276 */     nPosX -= getDrawWidth() / 2;
/*     */     
/* 278 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/* 280 */     Game.getCiv(Game.getProvince(nProvinceID).getCivID()).getFlag().getTexture().bind(1);
/* 281 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 283 */     ImageManager.getImage(Images.capitalLeft).draw(oSB, nPosX, nPosY);
/* 284 */     if (Game.iHoveredCapitalProvinceID == nProvinceID) {
/* 285 */       ImageManager.getImage(Images.capitalLeft).draw(oSB, nPosX, nPosY);
/*     */     }
/* 287 */     oSB.flush();
/* 288 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 290 */     ImageManager.getImage(Images.capitalLeftOver).draw(oSB, nPosX, nPosY);
/*     */     
/* 292 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.75F * fAlpha));
/*     */     
/* 294 */     ImageManager.getImage(Images.capitalRight).draw2(oSB, nPosX + ImageManager.getImage(Images.capitalLeft).getWidth(), nPosY, (Game.getCiv(Game.getProvince(nProvinceID).getCivID())).iCapitalNameWidth + 5 + 10, ImageManager.getImage(Images.capitalRight).getHeight(), true, false);
/*     */     
/* 296 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, fAlpha));
/*     */     
/* 298 */     ((BitmapFont)Renderer.fontMain.get(4)).getData().setScale(Game.settingsManager.CITIES_CAPITAL_FONT_SCALE);
/*     */     
/* 300 */     Game.mapCities.capitalCityName.draw(oSB, nProvinceID, fAlpha, nPosX + 5, nPosY);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 306 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public final void drawCityName_Capital_CivFlag_War(SpriteBatch oSB, int nProvinceID, float nScale, float fAlpha) {
/* 310 */     int nPosX = getDrawPosX(nProvinceID, nScale);
/* 311 */     int nPosY = getDrawPosY(nProvinceID, nScale);
/*     */     
/* 313 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F * fAlpha));
/*     */     
/* 315 */     if ((Game.getCiv(Game.getProvince(nProvinceID).getCivID())).iCivRankID == 4) {
/* 316 */       ImageManager.getImage(Images.flagCapitalWar_l).draw(oSB, nPosX - ImageManager.getImage(Images.flagCapitalWar_l).getWidth() / 2, nPosY + ImageManager.getImage(Images.flagCapitalMask_l).getHeight() / 2 - ImageManager.getImage(Images.flagCapitalWar_l).getHeight() / 2);
/*     */     }
/* 318 */     else if ((Game.getCiv(Game.getProvince(nProvinceID).getCivID())).iCivRankID > 1) {
/* 319 */       ImageManager.getImage(Images.flagCapitalWar).draw(oSB, nPosX - ImageManager.getImage(Images.flagCapitalWar).getWidth() / 2, nPosY + ImageManager.getImage(Images.flagCapitalMask).getHeight() / 2 - ImageManager.getImage(Images.flagCapitalWar).getHeight() / 2);
/*     */     } else {
/*     */       
/* 322 */       ImageManager.getImage(Images.flagCapitalWar_s).draw(oSB, nPosX - ImageManager.getImage(Images.flagCapitalWar_s).getWidth() / 2, nPosY + ImageManager.getImage(Images.flagCapitalMask_s).getHeight() / 2 - ImageManager.getImage(Images.flagCapitalWar_s).getHeight() / 2);
/*     */     } 
/*     */   }
/*     */   
/*     */   public final int getDrawPosX(int nProvinceID, float nScale) {
/* 327 */     return (int)((getPosX() + Game.getProvince(nProvinceID).getTranslateProvincePosX()) * nScale);
/*     */   }
/*     */   
/*     */   public final int getDrawPosY(int nProvinceID, float nScale) {
/* 331 */     return (int)((getPosY() + Game.mapCoords.getPosY()) * nScale) + (int)(((Image)Game.mapCities.imageCityFort.get(this.imageID)).getHeight() * Game.mapCities.citiesSettings.citiesScale_CurrentScale[this.iCityLevel] / 2.0F + CFG.PADDING + (CFG.PADDING / 2));
/*     */   }
/*     */   
/*     */   public final int getDrawWidth() {
/* 335 */     return this.iWidth + ImageManager.getImage(Images.capitalLeft).getWidth() + 10 + 5;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void setCityNameOriginal(int nProvinceID) {
/* 341 */     if (!this.sCityNameOriginal.equals(this.sCityName)) {
/* 342 */       this.sCityName = this.sCityNameOriginal;
/* 343 */       updateCityNameWidth();
/*     */ 
/*     */       
/* 346 */       Game.getProvince(nProvinceID).setProvinceName(this.sCityName);
/*     */       
/* 348 */       Game.addSimpleTask(new Game.SimpleTask("buildProvNameData" + nProvinceID, nProvinceID)
/*     */           {
/*     */             public void update() {
/* 351 */               ProvinceNamesManager.buildProvNameData(this.id, true);
/*     */             }
/*     */           });
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void setCityName(int nProvinceID, String sName) {
/* 358 */     if (!this.sCityName.equals(sName)) {
/* 359 */       this.sCityName = sName;
/* 360 */       updateCityNameWidth();
/*     */ 
/*     */       
/* 363 */       Game.getProvince(nProvinceID).setProvinceName(this.sCityName);
/*     */       
/* 365 */       Game.addSimpleTask(new Game.SimpleTask("rebuildProvNameData" + nProvinceID, nProvinceID)
/*     */           {
/*     */             public void update() {
/* 368 */               ProvinceNamesManager.buildProvNameData(this.id, true);
/*     */             }
/*     */           });
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getPosX() {
/* 377 */     return this.iPosX;
/*     */   }
/*     */   
/*     */   public final int getPosY() {
/* 381 */     return this.iPosY;
/*     */   }
/*     */   
/*     */   protected final void updateCityNameWidth() {
/* 385 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */     
/* 387 */     glyphLayout.setText(Renderer.fontMain.get(4), this.sCityName);
/* 388 */     this.iWidth = (int)glyphLayout.width;
/* 389 */     this.iHeight = (int)glyphLayout.height;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\City.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */