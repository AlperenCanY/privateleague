/*     */ package aoc.kingdoms.lukasz.map.civilization;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.math.CatmullRomSpline;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.math.Vector;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CivilizationRegion
/*     */ {
/*     */   private int iRegionID;
/*  22 */   private List<Integer> lProvinces = new ArrayList<>();
/*     */ 
/*     */   
/*     */   private int iProvincesSize;
/*     */   
/*  27 */   protected List<Integer> lCoastlineProvinces = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*  31 */   private List<Integer> shortestLine = new ArrayList<>();
/*     */   
/*  33 */   private int iMinX = 0, iMaxX = 0;
/*  34 */   private int iMinY = 0; private int iMaxY = 0;
/*     */   
/*  36 */   public int iAveragePointPosX = 0;
/*  37 */   public int iAveragePointPosY = 0;
/*     */   
/*  39 */   private float fontScale = 1.0F;
/*  40 */   private float fontScale2 = 1.0F;
/*     */   
/*  42 */   private float fAngle = 0.0F;
/*  43 */   private float fAngle_Low = 0.0F;
/*     */   
/*  45 */   private int iCharMaxWidth = 0;
/*  46 */   private int iCharMaxHeight = 0;
/*     */   
/*  48 */   public List<Point_XY> lPoints = new ArrayList<>();
/*  49 */   public List<Matrix4> drawMatrix4 = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public Point_XY centerCharXY;
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean drawName = true;
/*     */ 
/*     */   
/*     */   private List<Boolean> triedToUse;
/*     */ 
/*     */   
/*     */   private int numOfTries;
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawCivRegion(SpriteBatch oSB) {
/*  68 */     if (this.drawName && getFontScale() * Game.mapScale.getCurrentScale() > Game.settingsManager.CIV_NAMES_MIN_SCALE_OF_FONT) {
/*  69 */       List<Integer> shortestPath = getShortestPath();
/*     */       
/*  71 */       if (shortestPath.size() > 1) {
/*  72 */         if (Game.mapCoords.getSecondSideOfMap()) {
/*  73 */           drawCivilizationName(oSB, 0, getProvince(((Integer)shortestPath.get(0)).intValue()), getFontScale());
/*  74 */           drawCivilizationName_SecondSideOfMap(oSB, 0, getProvince(((Integer)shortestPath.get(0)).intValue()), getFontScale());
/*     */         } else {
/*     */           
/*  77 */           drawCivilizationName(oSB, 0, getProvince(((Integer)shortestPath.get(0)).intValue()), getFontScale());
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void drawCivRegion_Low(SpriteBatch oSB) {
/*  84 */     if (this.drawName && getFontScale() * Game.mapScale.getCurrentScale() > Game.settingsManager.CIV_NAMES_MIN_SCALE_OF_FONT) {
/*  85 */       List<Integer> shortestPath = getShortestPath();
/*     */       
/*  87 */       if (shortestPath.size() > 1) {
/*  88 */         if (Game.mapCoords.getSecondSideOfMap()) {
/*  89 */           drawCivilizationName_Low(oSB, 0, getProvince(((Integer)shortestPath.get(0)).intValue()), this.fontScale2);
/*     */         } else {
/*     */           
/*  92 */           drawCivilizationName_Low(oSB, 0, getProvince(((Integer)shortestPath.get(0)).intValue()), this.fontScale2);
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final synchronized void drawCivilizationName(SpriteBatch oSB, int nFontID, int fromProvinceID, float fontScale) {
/* 102 */     ((BitmapFont)Renderer.fontBorder.get(nFontID)).getData().setScale(fontScale);
/*     */     
/* 104 */     for (int i = 0; i < Game.getCiv(Game.getProvince(fromProvinceID).getCivID()).getCivNameLength(); i++) {
/* 105 */       Renderer.drawTextRotatedBorder(oSB, nFontID, Game.getCiv(Game.getProvince(fromProvinceID).getCivID()).getCivNameCharacter(i), Game.mapCoords
/* 106 */           .getPosX() + ((Point_XY)this.lPoints.get(i)).getPosX() - this.centerCharXY.getPosX(), Game.mapCoords
/* 107 */           .getPosY() + ((Point_XY)this.lPoints.get(i)).getPosY() - this.centerCharXY.getPosY(), this.drawMatrix4.get(i));
/*     */     }
/*     */   }
/*     */   
/*     */   protected final synchronized void drawCivilizationName_SecondSideOfMap(SpriteBatch oSB, int nFontID, int fromProvinceID, float fontScale) {
/* 112 */     if (Game.getProvince(fromProvinceID).getTranslateProvincePosX() > 0) {
/* 113 */       ((BitmapFont)Renderer.fontBorder.get(nFontID)).getData().setScale(fontScale);
/*     */       
/* 115 */       for (int i = 0; i < Game.getCiv(Game.getProvince(fromProvinceID).getCivID()).getCivNameLength(); i++) {
/* 116 */         Renderer.drawTextRotatedBorder(oSB, nFontID, Game.getCiv(Game.getProvince(fromProvinceID).getCivID()).getCivNameCharacter(i), Game.mapCoords
/* 117 */             .getSecondSideOfMap_MoveX() + Game.mapCoords.getPosX() + ((Point_XY)this.lPoints.get(i)).getPosX() - this.centerCharXY.getPosX(), Game.mapCoords
/* 118 */             .getPosY() + ((Point_XY)this.lPoints.get(i)).getPosY() - this.centerCharXY.getPosY(), this.drawMatrix4.get(i));
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final synchronized void drawCivilizationName_Low(SpriteBatch oSB, int nFontID, int fromProvinceID, float fontScale) {
/* 126 */     ((BitmapFont)Renderer.fontBorder.get(nFontID)).getData().setScale(fontScale);
/*     */     
/* 128 */     Renderer.drawTextRotatedBorder_2(oSB, nFontID, (Game.getCiv(Game.getProvince(fromProvinceID).getCivID())).sCivName_UpperCase, Game.mapCoords
/* 129 */         .getPosX() + ((Point_XY)this.lPoints.get(0)).getPosX() - this.centerCharXY.getPosX(), Game.mapCoords
/* 130 */         .getPosY() + ((Point_XY)this.lPoints.get(0)).getPosY() - this.centerCharXY.getPosY(), this.fAngle_Low);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void addProvince(int nProvinceID) {
/* 136 */     this.lProvinces.add(Integer.valueOf(nProvinceID));
/* 137 */     this.iProvincesSize = this.lProvinces.size();
/*     */     
/* 139 */     for (int i = 0; i < Game.getProvince(nProvinceID).getNeighboringSeaProvincesSize(); i++) {
/* 140 */       if (Game.getProvince(Game.getProvince(nProvinceID).getNeighboringSeaProvinces(i)).getLevelOfPort() == -2) {
/* 141 */         this.lCoastlineProvinces.add(Integer.valueOf(nProvinceID));
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 146 */     Game.getProvince(nProvinceID).setCivRegionID(this.iRegionID);
/*     */   }
/*     */   
/*     */   public final void addProvince_Just(int nProvinceID) {
/* 150 */     this.lProvinces.add(Integer.valueOf(nProvinceID));
/* 151 */     this.iProvincesSize = this.lProvinces.size();
/*     */   }
/*     */   
/*     */   public final void removeProvinceID(int nProvinceID) {
/* 155 */     for (int i = 0; i < this.iProvincesSize; i++) {
/* 156 */       if (((Integer)this.lProvinces.get(i)).intValue() == nProvinceID) {
/* 157 */         this.lProvinces.remove(i);
/* 158 */         this.iProvincesSize = this.lProvinces.size();
/*     */         
/* 160 */         for (int j = 0; j < this.lCoastlineProvinces.size(); j++) {
/* 161 */           if (((Integer)this.lCoastlineProvinces.get(j)).intValue() == nProvinceID) {
/* 162 */             this.lCoastlineProvinces.remove(j);
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 167 */         Game.getProvince(nProvinceID).setCivRegionID(-1);
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public final void removeProvince(int i) {
/* 174 */     Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).setCivRegionID(-1);
/*     */     
/* 176 */     for (int j = 0; j < this.lCoastlineProvinces.size(); j++) {
/* 177 */       if (this.lCoastlineProvinces.get(j) == this.lProvinces.get(i)) {
/* 178 */         this.lCoastlineProvinces.remove(j);
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 183 */     this.lProvinces.remove(i);
/* 184 */     this.iProvincesSize = this.lProvinces.size();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final boolean containsProvince(int nProvinceID) {
/* 190 */     for (int i = 0; i < this.iProvincesSize; i++) {
/* 191 */       if (((Integer)this.lProvinces.get(i)).intValue() == nProvinceID) {
/* 192 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 196 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public CivilizationRegion() {
/* 201 */     this.triedToUse = new ArrayList<>();
/* 202 */     this.numOfTries = 0; } public CivilizationRegion(int nProvinceID, int iRegionID) { this.triedToUse = new ArrayList<>(); this.numOfTries = 0;
/*     */     this.iRegionID = iRegionID;
/*     */     addProvince(nProvinceID); } public final void buildRegionPath_TriedToUse() {
/* 205 */     this.triedToUse.clear(); int i;
/* 206 */     for (i = 0; i < this.iProvincesSize; i++) {
/* 207 */       this.triedToUse.add(Boolean.valueOf(false));
/*     */     }
/*     */     
/* 210 */     for (i = 0; i < this.iProvincesSize; i++) {
/* 211 */       if (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getBelowZero()) {
/* 212 */         this.triedToUse.set(i, Boolean.valueOf(true));
/*     */       }
/*     */     } 
/*     */     
/* 216 */     this.numOfTries = 0;
/*     */   }
/*     */   
/*     */   public final boolean buildRegionPath() {
/*     */     try {
/* 221 */       this.drawName = false;
/*     */       
/* 223 */       buildMinMaxBounds();
/*     */       
/* 225 */       if (this.lProvinces.size() == 1)
/* 226 */         return false; 
/* 227 */       if (this.lProvinces.size() > 1) {
/* 228 */         if (!Game.settingsManager.DRAW_CIVILIZATIONS_NAMES_OVER_PROVINCES_IN_GAME) {
/* 229 */           return false;
/*     */         }
/*     */         
/* 232 */         int startID = -1;
/* 233 */         for (int i = 0; i < this.iProvincesSize; ) {
/* 234 */           if (((Boolean)this.triedToUse.get(i)).booleanValue()) {
/*     */             i++;
/*     */             continue;
/*     */           } 
/* 238 */           startID = i;
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 243 */         if (startID == -1) {
/* 244 */           return false;
/*     */         }
/*     */         
/* 247 */         int fromProvinceID_LEFTRIGHT = startID;
/* 248 */         int toProvinceID_LEFTRIGHT = startID;
/*     */         
/* 250 */         int fromProvinceID_RIGHTLEFT = startID;
/* 251 */         int toProvinceID_RIGHTLEFT = startID;
/*     */         
/* 253 */         int fromProvinceID_BOTTOM = startID;
/* 254 */         int toProvinceID_TOP = startID;
/*     */         
/* 256 */         int fromProvinceID_LR = startID;
/* 257 */         int toProvinceID_LR = startID;
/*     */         
/* 259 */         int leftBottomDistance = (int)Math.sqrt(Math.pow((this.iMinX - Game.getProvince(((Integer)this.lProvinces.get(fromProvinceID_LEFTRIGHT)).intValue()).getCenterX()), 2.0D) + Math.pow((this.iMaxY - Game.getProvince(((Integer)this.lProvinces.get(fromProvinceID_LEFTRIGHT)).intValue()).getCenterY()), 2.0D));
/* 260 */         int rightTopDistance = (int)Math.sqrt(Math.pow((this.iMaxX - Game.getProvince(((Integer)this.lProvinces.get(fromProvinceID_LEFTRIGHT)).intValue()).getCenterX()), 2.0D) + Math.pow((this.iMinY - Game.getProvince(((Integer)this.lProvinces.get(fromProvinceID_LEFTRIGHT)).intValue()).getCenterY()), 2.0D));
/*     */         
/* 262 */         int rightBottomDistance = (int)Math.sqrt(Math.pow((this.iMaxX - Game.getProvince(((Integer)this.lProvinces.get(fromProvinceID_LEFTRIGHT)).intValue()).getCenterX()), 2.0D) + Math.pow((this.iMaxY - Game.getProvince(((Integer)this.lProvinces.get(fromProvinceID_LEFTRIGHT)).intValue()).getCenterY()), 2.0D));
/* 263 */         int leftTopDistance = (int)Math.sqrt(Math.pow((this.iMinX - Game.getProvince(((Integer)this.lProvinces.get(fromProvinceID_LEFTRIGHT)).intValue()).getCenterX()), 2.0D) + Math.pow((this.iMinY - Game.getProvince(((Integer)this.lProvinces.get(fromProvinceID_LEFTRIGHT)).intValue()).getCenterY()), 2.0D));
/*     */         
/* 265 */         this.triedToUse.add(Boolean.valueOf(true));
/*     */         
/* 267 */         for (int j = startID + 1; j < this.iProvincesSize; j++) {
/* 268 */           if (!((Boolean)this.triedToUse.get(j)).booleanValue()) {
/*     */ 
/*     */ 
/*     */             
/* 272 */             int toPosX = (Game.getProvince(((Integer)this.lProvinces.get(j)).intValue())).iCenterShiftX;
/* 273 */             int toPosY = (Game.getProvince(((Integer)this.lProvinces.get(j)).intValue())).iCenterShiftY;
/*     */             
/* 275 */             int tempDistance = getLineWidth(this.iMinX, this.iMaxY, toPosX, toPosY);
/*     */             
/* 277 */             if (tempDistance < leftBottomDistance) {
/* 278 */               leftBottomDistance = tempDistance;
/* 279 */               fromProvinceID_LEFTRIGHT = j;
/*     */             } 
/*     */             
/* 282 */             tempDistance = getLineWidth(this.iMaxX, this.iMinY, toPosX, toPosY);
/*     */             
/* 284 */             if (tempDistance < rightTopDistance) {
/* 285 */               rightTopDistance = tempDistance;
/* 286 */               toProvinceID_LEFTRIGHT = j;
/*     */             } 
/*     */ 
/*     */             
/* 290 */             tempDistance = getLineWidth(this.iMaxX, this.iMaxY, toPosX, toPosY);
/*     */             
/* 292 */             if (tempDistance < rightBottomDistance) {
/* 293 */               rightBottomDistance = tempDistance;
/* 294 */               fromProvinceID_RIGHTLEFT = j;
/*     */             } 
/*     */             
/* 297 */             tempDistance = getLineWidth(this.iMinX, this.iMinY, toPosX, toPosY);
/*     */             
/* 299 */             if (tempDistance < leftTopDistance) {
/* 300 */               leftTopDistance = tempDistance;
/* 301 */               toProvinceID_RIGHTLEFT = j;
/*     */             } 
/*     */ 
/*     */             
/* 305 */             if ((Game.getProvince(((Integer)this.lProvinces.get(fromProvinceID_BOTTOM)).intValue())).iCenterShiftY < toPosY) {
/* 306 */               fromProvinceID_BOTTOM = j;
/*     */             }
/*     */             
/* 309 */             if ((Game.getProvince(((Integer)this.lProvinces.get(toProvinceID_TOP)).intValue())).iCenterShiftY > toPosY) {
/* 310 */               toProvinceID_TOP = j;
/*     */             }
/*     */             
/* 313 */             if ((Game.getProvince(((Integer)this.lProvinces.get(fromProvinceID_LR)).intValue())).iCenterShiftX > toPosX && 
/* 314 */               toPosY >= this.iMinY + (this.iMaxY - this.iMinY) / 2) {
/* 315 */               fromProvinceID_LR = j;
/*     */             }
/*     */ 
/*     */             
/* 319 */             if ((Game.getProvince(((Integer)this.lProvinces.get(toProvinceID_LR)).intValue())).iCenterShiftX < toPosX && 
/* 320 */               toPosY <= this.iMinY + (this.iMaxY - this.iMinY) / 2) {
/* 321 */               toProvinceID_LR = j;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 326 */         if (getLineWidth(fromProvinceID_LEFTRIGHT, toProvinceID_LEFTRIGHT) > getLineWidth(fromProvinceID_RIGHTLEFT, toProvinceID_RIGHTLEFT)) {
/* 327 */           if (getLineWidth(fromProvinceID_LEFTRIGHT, toProvinceID_LEFTRIGHT) > getLineWidth(fromProvinceID_BOTTOM, toProvinceID_TOP)) {
/* 328 */             if (getLineWidth(fromProvinceID_LEFTRIGHT, toProvinceID_LEFTRIGHT) > getLineWidth(fromProvinceID_LR, toProvinceID_LR)) {
/* 329 */               this.shortestLine.add(Integer.valueOf(fromProvinceID_LEFTRIGHT));
/* 330 */               this.shortestLine.add(Integer.valueOf(toProvinceID_LEFTRIGHT));
/*     */             } else {
/* 332 */               this.shortestLine.add(Integer.valueOf(fromProvinceID_LR));
/* 333 */               this.shortestLine.add(Integer.valueOf(toProvinceID_LR));
/*     */             }
/*     */           
/* 336 */           } else if (getLineWidth(fromProvinceID_BOTTOM, toProvinceID_TOP) > getLineWidth(fromProvinceID_LR, toProvinceID_LR)) {
/* 337 */             this.shortestLine.add(Integer.valueOf(fromProvinceID_BOTTOM));
/* 338 */             this.shortestLine.add(Integer.valueOf(toProvinceID_TOP));
/*     */           } else {
/* 340 */             this.shortestLine.add(Integer.valueOf(fromProvinceID_LR));
/* 341 */             this.shortestLine.add(Integer.valueOf(toProvinceID_LR));
/*     */           
/*     */           }
/*     */         
/*     */         }
/* 346 */         else if (getLineWidth(fromProvinceID_RIGHTLEFT, toProvinceID_RIGHTLEFT) > getLineWidth(fromProvinceID_BOTTOM, toProvinceID_TOP)) {
/* 347 */           if (getLineWidth(fromProvinceID_RIGHTLEFT, toProvinceID_RIGHTLEFT) > getLineWidth(fromProvinceID_LR, toProvinceID_LR)) {
/* 348 */             this.shortestLine.add(Integer.valueOf(fromProvinceID_RIGHTLEFT));
/* 349 */             this.shortestLine.add(Integer.valueOf(toProvinceID_RIGHTLEFT));
/*     */           } else {
/* 351 */             this.shortestLine.add(Integer.valueOf(fromProvinceID_LR));
/* 352 */             this.shortestLine.add(Integer.valueOf(toProvinceID_LR));
/*     */           }
/*     */         
/* 355 */         } else if (getLineWidth(fromProvinceID_BOTTOM, toProvinceID_TOP) > getLineWidth(fromProvinceID_LR, toProvinceID_LR)) {
/* 356 */           this.shortestLine.add(Integer.valueOf(fromProvinceID_BOTTOM));
/* 357 */           this.shortestLine.add(Integer.valueOf(toProvinceID_TOP));
/*     */         } else {
/* 359 */           this.shortestLine.add(Integer.valueOf(fromProvinceID_LR));
/* 360 */           this.shortestLine.add(Integer.valueOf(toProvinceID_LR));
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 365 */         if (Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue()).getCenterX() > Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue()).getCenterX()) {
/* 366 */           int tempS = ((Integer)this.shortestLine.get(0)).intValue();
/* 367 */           this.shortestLine.set(0, this.shortestLine.get(1));
/* 368 */           this.shortestLine.set(1, Integer.valueOf(tempS));
/*     */         } 
/*     */ 
/*     */         
/* 372 */         if (this.shortestLine.size() == 0 || this.shortestLine.get(0) == this.shortestLine.get(1)) {
/* 373 */           this.shortestLine.clear();
/* 374 */           this.triedToUse.clear();
/* 375 */           return false;
/*     */         } 
/*     */         
/* 378 */         Point_XY tD = canDrawTextProperly(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue(), ((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue());
/*     */         
/* 380 */         if (tD != null) {
/* 381 */           if (getLineWidth(tD.getPosX(), tD.getPosY(), (Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue())).iCenterShiftX, (Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue())).iCenterShiftY) < 
/* 382 */             getLineWidth(tD.getPosX(), tD.getPosY(), (Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue())).iCenterShiftX, (Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue())).iCenterShiftY)) {
/*     */             
/* 384 */             this.triedToUse.set(((Integer)this.shortestLine.get(0)).intValue(), Boolean.valueOf(true));
/*     */           } else {
/* 386 */             this.triedToUse.set(((Integer)this.shortestLine.get(1)).intValue(), Boolean.valueOf(true));
/*     */           } 
/*     */           
/* 389 */           this.shortestLine.clear(); return 
/*     */             
/* 391 */             (this.numOfTries++ < 100) ? buildRegionPath() : false;
/*     */         } 
/*     */ 
/*     */         
/* 395 */         tD = null;
/* 396 */         this.triedToUse.clear();
/*     */       } 
/*     */ 
/*     */       
/* 400 */       updateDrawRegionName();
/*     */       
/* 402 */       return true;
/* 403 */     } catch (StackOverflowError ex) {
/* 404 */       CFG.exceptionStack(ex);
/* 405 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private final void buildMinMaxBounds() {
/*     */     try {
/* 411 */       this.iMinX = Game.getProvince(((Integer)this.lProvinces.get(0)).intValue()).getMinX();
/* 412 */       this.iMaxX = Game.getProvince(((Integer)this.lProvinces.get(0)).intValue()).getMaxX();
/* 413 */       this.iMinY = Game.getProvince(((Integer)this.lProvinces.get(0)).intValue()).getMinY();
/* 414 */       this.iMaxY = Game.getProvince(((Integer)this.lProvinces.get(0)).intValue()).getMaxY();
/*     */       
/* 416 */       for (int i = 1; i < this.iProvincesSize; i++) {
/* 417 */         if (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMinX() < this.iMinX) {
/* 418 */           this.iMinX = Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMinX();
/*     */         }
/*     */         
/* 421 */         if (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMaxX() > this.iMaxX) {
/* 422 */           this.iMaxX = Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMaxX();
/*     */         }
/*     */         
/* 425 */         if (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMinY() < this.iMinY) {
/* 426 */           this.iMinY = Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMinY();
/*     */         }
/*     */         
/* 429 */         if (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMaxY() > this.iMaxY) {
/* 430 */           this.iMaxY = Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMaxY();
/*     */         }
/*     */       } 
/* 433 */     } catch (Exception ex) {
/* 434 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   private final Point_XY canDrawTextProperly(int fromProvinceID, int toProvinceID) {
/* 439 */     buildAveragePoint();
/*     */     
/* 441 */     List<Point_XY> tempPoints = new ArrayList<>();
/*     */     
/* 443 */     int tX = (Game.getProvince(fromProvinceID)).iCenterShiftX;
/* 444 */     int tX2 = (Game.getProvince(toProvinceID)).iCenterShiftX;
/*     */     
/* 446 */     int extra10X = tX + (int)Math.abs((tX2 - tX) * 0.15F) * ((tX > tX2) ? -1 : 1);
/* 447 */     int extra10X2 = tX2 + (int)Math.abs((tX2 - tX) * 0.15F) * ((tX2 > tX) ? -1 : 1);
/*     */     
/* 449 */     int tY = (Game.getProvince(fromProvinceID)).iCenterShiftY;
/* 450 */     int tY2 = (Game.getProvince(toProvinceID)).iCenterShiftY;
/*     */     
/* 452 */     int extra10Y = tY + (int)Math.abs((tY2 - tY) * 0.15F) * ((tY > tY2) ? -1 : 1);
/* 453 */     int extra10Y2 = tY2 + (int)Math.abs((tY2 - tY) * 0.15F) * ((tY2 > tY) ? -1 : 1);
/*     */     
/* 455 */     int iPrecision = Game.getCiv(Game.getProvince(fromProvinceID).getCivID()).getCivNameLength() * 10;
/* 456 */     Vector2[] vPoints = new Vector2[iPrecision];
/*     */     
/* 458 */     Vector2[] dataSet = new Vector2[5];
/* 459 */     dataSet[0] = new Vector2(extra10X, extra10Y);
/* 460 */     dataSet[1] = new Vector2(extra10X, extra10Y);
/* 461 */     dataSet[2] = new Vector2(this.iAveragePointPosX, this.iAveragePointPosY);
/* 462 */     dataSet[3] = new Vector2(extra10X2, extra10Y2);
/* 463 */     dataSet[4] = new Vector2(extra10X2, extra10Y2);
/*     */     
/* 465 */     CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline((Vector[])dataSet, false);
/*     */     
/* 467 */     for (int i = 0; i < iPrecision; i++) {
/* 468 */       vPoints[i] = new Vector2();
/* 469 */       oCatmull.valueAt((Vector)vPoints[i], i / (iPrecision - 1.0F));
/*     */     } 
/*     */     
/* 472 */     float tempPrecisionWidth = 0.0F;
/*     */     
/* 474 */     for (int j = 0; j < iPrecision - 1; j++) {
/* 475 */       tempPrecisionWidth += getLineWidth2((int)(vPoints[j]).x, (int)(vPoints[j]).y, (int)(vPoints[j + 1]).x, (int)(vPoints[j + 1]).y);
/*     */     }
/*     */     
/* 478 */     tempPoints.add(new Point_XY((int)(vPoints[0]).x, (int)(vPoints[0]).y));
/*     */     
/* 480 */     float acceptableWidth = 0.0F;
/*     */     
/*     */     try {
/* 483 */       acceptableWidth = tempPrecisionWidth / (Game.getCiv(Game.getProvince(fromProvinceID).getCivID()).getCivNameLength() - 1);
/* 484 */     } catch (ArithmeticException ex) {
/*     */       
/* 486 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 491 */     float currentPointsWidth = 0.0F;
/*     */     int k, startPrecision;
/* 493 */     for (k = 1, startPrecision = 0; k < Game.getCiv(Game.getProvince(fromProvinceID).getCivID()).getCivNameLength(); k++) {
/*     */       
/* 495 */       for (; startPrecision < iPrecision - 1; startPrecision++) {
/* 496 */         float tempPrecisionWidth2 = getLineWidth2((int)(vPoints[startPrecision]).x, (int)(vPoints[startPrecision]).y, (int)(vPoints[startPrecision + 1]).x, (int)(vPoints[startPrecision + 1]).y);
/*     */         
/* 498 */         if (currentPointsWidth + tempPrecisionWidth2 >= acceptableWidth) {
/* 499 */           tempPoints.add(new Point_XY((int)(vPoints[startPrecision]).x, (int)(vPoints[startPrecision]).y));
/*     */           
/* 501 */           currentPointsWidth = acceptableWidth - currentPointsWidth + tempPrecisionWidth2;
/*     */           break;
/*     */         } 
/* 504 */         currentPointsWidth += tempPrecisionWidth2;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 509 */     tempPoints.add(new Point_XY((int)(vPoints[vPoints.length - 1]).x, (int)(vPoints[vPoints.length - 1]).y));
/*     */     
/* 511 */     for (k = tempPoints.size() - 1; k >= 0; k--) {
/* 512 */       int nNewChosenProvinceID = Game.setProvinceID_Point(((Point_XY)tempPoints.get(k)).getPosX(), ((Point_XY)tempPoints.get(k)).getPosY());
/*     */       
/* 514 */       if (nNewChosenProvinceID >= 0 && 
/*     */         
/* 516 */         Game.getProvince(fromProvinceID).getCivID() != Game.getProvince(nNewChosenProvinceID).getCivID()) {
/* 517 */         return tempPoints.get(k);
/*     */       }
/*     */     } 
/*     */     
/* 521 */     int tTextH = (int)buildScaleOfText(0);
/*     */     
/* 523 */     for (int m = tempPoints.size() - 1; m >= 0; m--) {
/* 524 */       int nNewChosenProvinceID = Game.setProvinceID_Point(((Point_XY)tempPoints.get(m)).getPosX() + tTextH, ((Point_XY)tempPoints.get(m)).getPosY());
/*     */       
/* 526 */       if (nNewChosenProvinceID >= 0 && Game.getProvince(fromProvinceID).getCivID() != Game.getProvince(nNewChosenProvinceID).getCivID()) {
/* 527 */         return tempPoints.get(m);
/*     */       }
/*     */       
/* 530 */       nNewChosenProvinceID = Game.setProvinceID_Point(((Point_XY)tempPoints.get(m)).getPosX() - tTextH, ((Point_XY)tempPoints.get(m)).getPosY());
/* 531 */       if (nNewChosenProvinceID >= 0 && Game.getProvince(fromProvinceID).getCivID() != Game.getProvince(nNewChosenProvinceID).getCivID()) {
/* 532 */         return tempPoints.get(m);
/*     */       }
/*     */       
/* 535 */       nNewChosenProvinceID = Game.setProvinceID_Point(((Point_XY)tempPoints.get(m)).getPosX(), ((Point_XY)tempPoints.get(m)).getPosY() + tTextH);
/* 536 */       if (nNewChosenProvinceID >= 0 && Game.getProvince(fromProvinceID).getCivID() != Game.getProvince(nNewChosenProvinceID).getCivID()) {
/* 537 */         return tempPoints.get(m);
/*     */       }
/*     */       
/* 540 */       nNewChosenProvinceID = Game.setProvinceID_Point(((Point_XY)tempPoints.get(m)).getPosX(), ((Point_XY)tempPoints.get(m)).getPosY() - tTextH);
/* 541 */       if (nNewChosenProvinceID >= 0 && Game.getProvince(fromProvinceID).getCivID() != Game.getProvince(nNewChosenProvinceID).getCivID()) {
/* 542 */         return tempPoints.get(m);
/*     */       }
/*     */       
/* 545 */       nNewChosenProvinceID = Game.setProvinceID_Point(((Point_XY)tempPoints.get(m)).getPosX() - tTextH, ((Point_XY)tempPoints.get(m)).getPosY() + tTextH);
/* 546 */       if (nNewChosenProvinceID >= 0 && Game.getProvince(fromProvinceID).getCivID() != Game.getProvince(nNewChosenProvinceID).getCivID()) {
/* 547 */         return tempPoints.get(m);
/*     */       }
/* 549 */       nNewChosenProvinceID = Game.setProvinceID_Point(((Point_XY)tempPoints.get(m)).getPosX() + tTextH, ((Point_XY)tempPoints.get(m)).getPosY() + tTextH);
/* 550 */       if (nNewChosenProvinceID >= 0 && Game.getProvince(fromProvinceID).getCivID() != Game.getProvince(nNewChosenProvinceID).getCivID()) {
/* 551 */         return tempPoints.get(m);
/*     */       }
/*     */       
/* 554 */       nNewChosenProvinceID = Game.setProvinceID_Point(((Point_XY)tempPoints.get(m)).getPosX() - tTextH, ((Point_XY)tempPoints.get(m)).getPosY() - tTextH);
/* 555 */       if (nNewChosenProvinceID >= 0 && Game.getProvince(fromProvinceID).getCivID() != Game.getProvince(nNewChosenProvinceID).getCivID()) {
/* 556 */         return tempPoints.get(m);
/*     */       }
/* 558 */       nNewChosenProvinceID = Game.setProvinceID_Point(((Point_XY)tempPoints.get(m)).getPosX() + tTextH, ((Point_XY)tempPoints.get(m)).getPosY() - tTextH);
/* 559 */       if (nNewChosenProvinceID >= 0 && Game.getProvince(fromProvinceID).getCivID() != Game.getProvince(nNewChosenProvinceID).getCivID()) {
/* 560 */         return tempPoints.get(m);
/*     */       }
/*     */     } 
/*     */     
/* 564 */     return null;
/*     */   }
/*     */   
/*     */   private final void buildAveragePoint() {
/* 568 */     long lAverageX = 0L;
/* 569 */     long lAverageY = 0L;
/*     */     
/* 571 */     int tempMinX = Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue()).getMinX();
/* 572 */     int tempMaxX = Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue()).getMaxX();
/* 573 */     int tempMinY = Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue()).getMinY();
/* 574 */     int tempMaxY = Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue()).getMaxY();
/*     */     
/* 576 */     if (Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue()).getMinX() < tempMinX) {
/* 577 */       tempMinX = Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue()).getMinX();
/*     */     }
/*     */     
/* 580 */     if (Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue()).getMaxX() > tempMaxX) {
/* 581 */       tempMaxX = Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue()).getMaxX();
/*     */     }
/*     */     
/* 584 */     if (Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue()).getMinY() < tempMinY) {
/* 585 */       tempMinY = Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue()).getMinY();
/*     */     }
/*     */     
/* 588 */     if (Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue()).getMaxY() > tempMaxY) {
/* 589 */       tempMaxY = Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue()).getMaxY();
/*     */     }
/*     */     
/* 592 */     int tSize = 0;
/*     */     
/* 594 */     for (int i = 0; i < getProvincesSize(); i++) {
/* 595 */       if ((Game.getProvince(getProvince(i))).iCenterShiftX >= tempMinX && (Game.getProvince(getProvince(i))).iCenterShiftX <= tempMaxX) {
/* 596 */         if ((Game.getProvince(getProvince(i))).iCenterShiftY >= tempMinY && (Game.getProvince(getProvince(i))).iCenterShiftY <= tempMaxY) {
/* 597 */           lAverageX += (Game.getProvince(getProvince(i))).iCenterShiftX;
/* 598 */           lAverageY += (Game.getProvince(getProvince(i))).iCenterShiftY;
/* 599 */           tSize++;
/*     */         }
/*     */       
/* 602 */       } else if ((Game.getProvince(getProvince(i)).getMinX() > tempMinX && Game.getProvince(getProvince(i)).getMinX() <= tempMaxX) || (
/* 603 */         Game.getProvince(getProvince(i)).getMaxX() > tempMinX && Game.getProvince(getProvince(i)).getMaxX() <= tempMaxX)) {
/*     */         
/* 605 */         if ((Game.getProvince(getProvince(i)).getMinY() >= tempMinY && Game.getProvince(getProvince(i)).getMinY() <= tempMaxY) || (
/* 606 */           Game.getProvince(getProvince(i)).getMaxY() >= tempMinY && Game.getProvince(getProvince(i)).getMaxY() <= tempMaxY)) {
/*     */           
/* 608 */           lAverageX += (Game.getProvince(getProvince(i))).iCenterShiftX;
/* 609 */           lAverageY += (Game.getProvince(getProvince(i))).iCenterShiftY;
/* 610 */           tSize++;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 615 */     if (tSize == 0) {
/* 616 */       tSize = 1;
/*     */     }
/*     */     
/* 619 */     this.iAveragePointPosX = (int)(lAverageX / tSize);
/* 620 */     this.iAveragePointPosY = (int)(lAverageY / tSize);
/*     */     
/* 622 */     int tAveX = (Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue()).getCenterX() + Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue()).getCenterX()) / 2;
/* 623 */     int tAveY = (Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue()).getCenterY() + Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue()).getCenterY()) / 2;
/*     */     
/* 625 */     this.iAveragePointPosX = (int)(tAveX + (tAveX - this.iAveragePointPosX) * 0.6F);
/* 626 */     this.iAveragePointPosY = (int)(tAveY + (tAveY - this.iAveragePointPosY) * 0.6F);
/*     */   }
/*     */   
/*     */   protected final float buildScaleOfText(int nFontID) {
/* 630 */     float outTextH = 1.0F;
/*     */     
/*     */     try {
/* 633 */       if (this.shortestLine.size() > 1) {
/* 634 */         float iDistance = (float)Math.sqrt(Math.pow(((Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue())).iCenterShiftX - (Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue())).iCenterShiftX), 2.0D) + Math.pow(((Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue())).iCenterShiftY - (Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue())).iCenterShiftY), 2.0D));
/*     */         
/* 636 */         iDistance *= 0.95F;
/*     */         
/* 638 */         GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */         
/* 640 */         synchronized (this) {
/* 641 */           glyphLayout.setText(Renderer.fontBorder.get(nFontID), (Game.getCiv(Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue()).getCivID())).sCivName_UpperCase);
/* 642 */           int tempNumOfIterations = 0;
/*     */           
/* 644 */           float tempScale = this.fontScale;
/*     */           
/*     */           try {
/*     */             while (true) {
/* 648 */               if (iDistance > glyphLayout.width) {
/* 649 */                 tempScale += 0.05F;
/* 650 */                 ((BitmapFont)Renderer.fontBorder.get(nFontID)).getData().setScale(tempScale);
/*     */                 
/* 652 */                 glyphLayout.setText(Renderer.fontBorder.get(nFontID), (Game.getCiv(Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue()).getCivID())).sCivName_UpperCase);
/*     */                 
/* 654 */                 outTextH = glyphLayout.height;
/*     */                 
/* 656 */                 if (iDistance < glyphLayout.width) {
/* 657 */                   this.fontScale = tempScale - 0.05F;
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } else {
/* 662 */                 tempScale -= 0.05F;
/* 663 */                 ((BitmapFont)Renderer.fontBorder.get(nFontID)).getData().setScale(tempScale);
/*     */                 
/* 665 */                 glyphLayout.setText(Renderer.fontBorder.get(nFontID), (Game.getCiv(Game.getProvince(((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue()).getCivID())).sCivName_UpperCase);
/*     */                 
/* 667 */                 outTextH = glyphLayout.height;
/*     */                 
/* 669 */                 if (iDistance > glyphLayout.width) {
/* 670 */                   this.fontScale = tempScale + 0.05F;
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/* 675 */               if (tempNumOfIterations++ > 999) {
/* 676 */                 this.fontScale = 1.0E-4F;
/*     */                 break;
/*     */               } 
/*     */             } 
/* 680 */           } catch (IndexOutOfBoundsException ex) {
/* 681 */             this.fontScale = 1.0E-4F;
/* 682 */           } catch (NullPointerException ex) {
/* 683 */             this.fontScale = 1.0E-4F;
/* 684 */             CFG.exceptionStack(ex);
/*     */             
/*     */             try {
/* 687 */               Game.getCiv(Game.getProvince(((Integer)this.lProvinces.get(0)).intValue()).getCivID()).setUpdateRegions(true);
/* 688 */             } catch (Exception exception) {}
/*     */           
/*     */           }
/* 691 */           catch (IllegalStateException ex) {
/* 692 */             this.fontScale = 1.0E-4F;
/* 693 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */         } 
/*     */         
/* 697 */         buildAveragePoint();
/* 698 */         buildDrawData(nFontID);
/*     */       } 
/* 700 */     } catch (NullPointerException exr) {
/* 701 */       this.fontScale = 1.0E-4F;
/*     */       try {
/* 703 */         Game.getCiv(Game.getProvince(((Integer)this.lProvinces.get(0)).intValue()).getCivID()).setUpdateRegions(true);
/* 704 */       } catch (Exception exception) {}
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 709 */     this.fontScale2 = this.fontScale * 0.875F;
/*     */     
/* 711 */     return outTextH;
/*     */   }
/*     */   
/*     */   public final void buildDrawData(int nFontID) {
/* 715 */     synchronized (this) {
/* 716 */       ((BitmapFont)Renderer.fontBorder.get(nFontID)).getData().setScale(this.fontScale);
/*     */       
/* 718 */       this.iCharMaxWidth = 1;
/* 719 */       this.iCharMaxHeight = 1;
/*     */       
/*     */       try {
/* 722 */         for (int j = 0; j < Game.getCiv(Game.getProvince(((Integer)this.shortestLine.get(0)).intValue()).getCivID()).getCivNameLength(); j++) {
/* 723 */           GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */           
/* 725 */           glyphLayout.setText(Renderer.fontBorder.get(nFontID), "" + Game.getCiv(Game.getProvince(((Integer)this.shortestLine.get(0)).intValue()).getCivID()).getCivNameCharacter(j));
/*     */           
/* 727 */           if (glyphLayout.width > this.iCharMaxWidth) {
/* 728 */             this.iCharMaxWidth = (int)glyphLayout.width;
/*     */           }
/*     */           
/* 731 */           if (glyphLayout.height > this.iCharMaxWidth) {
/* 732 */             this.iCharMaxHeight = (int)glyphLayout.height;
/*     */           }
/*     */         } 
/* 735 */       } catch (IndexOutOfBoundsException ex) {
/* 736 */         CFG.exceptionStack(ex);
/* 737 */       } catch (NullPointerException ex) {
/* 738 */         CFG.exceptionStack(ex);
/*     */         
/*     */         try {
/* 741 */           Game.getCiv(Game.getProvince(((Integer)this.lProvinces.get(0)).intValue()).getCivID()).setUpdateRegions(true);
/* 742 */         } catch (Exception exception) {}
/*     */       
/*     */       }
/* 745 */       catch (IllegalStateException ex) {
/* 746 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     } 
/*     */     
/* 750 */     this.fAngle = (float)(Math.atan2(((Game.getProvince(getProvince(((Integer)this.shortestLine.get(0)).intValue()))).iCenterShiftY - (Game.getProvince(getProvince(((Integer)this.shortestLine.get(1)).intValue()))).iCenterShiftY), (-(Game.getProvince(getProvince(((Integer)this.shortestLine.get(0)).intValue()))).iCenterShiftX + (Game.getProvince(getProvince(((Integer)this.shortestLine.get(1)).intValue()))).iCenterShiftX)) * 180.0D / Math.PI);
/*     */     
/* 752 */     this.fAngle_Low = (float)(Math.atan2(((Game.getProvince(getProvince(((Integer)this.shortestLine.get(0)).intValue()))).iCenterShiftY - (Game.getProvince(getProvince(((Integer)this.shortestLine.get(this.shortestLine.size() - 1)).intValue()))).iCenterShiftY), (-(Game.getProvince(getProvince(((Integer)this.shortestLine.get(0)).intValue()))).iCenterShiftX + (Game.getProvince(getProvince(((Integer)this.shortestLine.get(this.shortestLine.size() - 1)).intValue()))).iCenterShiftX)) * 180.0D / Math.PI);
/*     */     
/* 754 */     this.lPoints.clear();
/* 755 */     this.drawMatrix4.clear();
/* 756 */     List<Float> lPointsAngle = new ArrayList<>();
/*     */     
/*     */     try {
/* 759 */       int fromProvinceID = ((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(0)).intValue())).intValue();
/* 760 */       int toProvinceID = ((Integer)this.lProvinces.get(((Integer)this.shortestLine.get(1)).intValue())).intValue();
/*     */       
/* 762 */       int tX = (Game.getProvince(fromProvinceID)).iCenterShiftX;
/* 763 */       int tX2 = (Game.getProvince(toProvinceID)).iCenterShiftX;
/*     */       
/* 765 */       int extra10X = tX + (int)Math.abs((tX2 - tX) * 0.15F) * ((tX > tX2) ? -1 : 1);
/* 766 */       int extra10X2 = tX2 + (int)Math.abs((tX2 - tX) * 0.15F) * ((tX2 > tX) ? -1 : 1);
/*     */       
/* 768 */       int tY = (Game.getProvince(fromProvinceID)).iCenterShiftY;
/* 769 */       int tY2 = (Game.getProvince(toProvinceID)).iCenterShiftY;
/*     */       
/* 771 */       int extra10Y = tY + (int)Math.abs((tY2 - tY) * 0.15F) * ((tY > tY2) ? -1 : 1);
/* 772 */       int extra10Y2 = tY2 + (int)Math.abs((tY2 - tY) * 0.15F) * ((tY2 > tY) ? -1 : 1);
/*     */       
/* 774 */       int iPrecision = Math.max(3, Game.getCiv(Game.getProvince(fromProvinceID).getCivID()).getCivNameLength()) * 100;
/* 775 */       Vector2[] vPoints = new Vector2[iPrecision];
/*     */       
/* 777 */       Vector2[] dataSet = new Vector2[5];
/* 778 */       dataSet[0] = new Vector2(extra10X, extra10Y);
/* 779 */       dataSet[1] = new Vector2(extra10X, extra10Y);
/* 780 */       dataSet[2] = new Vector2(this.iAveragePointPosX, this.iAveragePointPosY);
/* 781 */       dataSet[3] = new Vector2(extra10X2, extra10Y2);
/* 782 */       dataSet[4] = new Vector2(extra10X2, extra10Y2);
/*     */       
/* 784 */       CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline((Vector[])dataSet, false);
/*     */       
/* 786 */       for (int j = 0; j < iPrecision; j++) {
/* 787 */         vPoints[j] = new Vector2();
/* 788 */         oCatmull.valueAt((Vector)vPoints[j], j / (iPrecision - 1.0F));
/*     */       } 
/*     */       
/* 791 */       float tempPrecissionWidth = 0.0F;
/*     */       
/* 793 */       for (int k = 0; k < iPrecision - 1; k++) {
/* 794 */         tempPrecissionWidth += getLineWidth2((int)(vPoints[k]).x, (int)(vPoints[k]).y, (int)(vPoints[k + 1]).x, (int)(vPoints[k + 1]).y);
/*     */       }
/*     */       
/* 797 */       this.lPoints.add(new Point_XY((int)(vPoints[0]).x, (int)(vPoints[0]).y));
/*     */       
/* 799 */       float acceptableWidth = 0.0F;
/*     */       
/*     */       try {
/* 802 */         acceptableWidth = tempPrecissionWidth / (Game.getCiv(Game.getProvince(fromProvinceID).getCivID()).getCivNameLength() - 1);
/* 803 */       } catch (ArithmeticException ex) {
/*     */         
/* 805 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */ 
/*     */       
/* 809 */       float currentPointsWidth = 0.0F;
/*     */       int m, startPrecision;
/* 811 */       for (m = 1, startPrecision = 0; m < Game.getCiv(Game.getProvince(fromProvinceID).getCivID()).getCivNameLength(); m++) {
/* 812 */         for (; startPrecision < iPrecision - 1; startPrecision++) {
/* 813 */           float tempPrecisionWidth = getLineWidth2((int)(vPoints[startPrecision]).x, (int)(vPoints[startPrecision]).y, (int)(vPoints[startPrecision + 1]).x, (int)(vPoints[startPrecision + 1]).y);
/*     */           
/* 815 */           if (currentPointsWidth + tempPrecisionWidth >= acceptableWidth) {
/* 816 */             this.lPoints.add(new Point_XY((int)(vPoints[startPrecision]).x, (int)(vPoints[startPrecision]).y));
/*     */             
/* 818 */             currentPointsWidth = acceptableWidth - currentPointsWidth + tempPrecisionWidth;
/*     */             break;
/*     */           } 
/* 821 */           currentPointsWidth += tempPrecisionWidth;
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/* 826 */       this.lPoints.add(new Point_XY((int)(vPoints[vPoints.length - 1]).x, (int)(vPoints[vPoints.length - 1]).y));
/*     */       
/*     */       try {
/* 829 */         for (m = 0; m < Game.getCiv(Game.getProvince(fromProvinceID).getCivID()).getCivNameLength(); m++) {
/* 830 */           float tempPointsAngle = 0.0F;
/*     */           
/*     */           try {
/* 833 */             if (m < Game.getCiv(Game.getProvince(fromProvinceID).getCivID()).getCivNameLength() - 1) {
/* 834 */               tempPointsAngle = getLinesAngle(((Point_XY)this.lPoints.get(m)).getPosX(), ((Point_XY)this.lPoints.get(m)).getPosY(), ((Point_XY)this.lPoints.get(m + 1)).getPosX(), ((Point_XY)this.lPoints.get(m + 1)).getPosY());
/*     */ 
/*     */             
/*     */             }
/* 838 */             else if (m - 1 >= 0) {
/* 839 */               tempPointsAngle = getLinesAngle(((Point_XY)this.lPoints.get(m - 1)).getPosX(), ((Point_XY)this.lPoints.get(m - 1)).getPosY(), ((Point_XY)this.lPoints.get(m)).getPosX(), ((Point_XY)this.lPoints.get(m)).getPosY());
/*     */             } 
/*     */ 
/*     */             
/* 843 */             lPointsAngle.add(Float.valueOf(tempPointsAngle));
/* 844 */           } catch (IndexOutOfBoundsException ex) {
/*     */ 
/*     */             
/* 847 */             if (m == 0) {
/*     */               try {
/* 849 */                 lPointsAngle.add(Float.valueOf(getLinesAngle(((Point_XY)this.lPoints.get(m)).getPosX(), ((Point_XY)this.lPoints.get(m)).getPosY(), ((Point_XY)this.lPoints.get(m + 1)).getPosX(), ((Point_XY)this.lPoints.get(m + 1)).getPosY())));
/* 850 */               } catch (IndexOutOfBoundsException e) {
/* 851 */                 lPointsAngle.add(Float.valueOf(this.fAngle));
/*     */               } 
/*     */             } else {
/*     */               try {
/* 855 */                 lPointsAngle.add(Float.valueOf(getLinesAngle(((Point_XY)this.lPoints.get(m - 1)).getPosX(), ((Point_XY)this.lPoints.get(m - 1)).getPosY(), ((Point_XY)this.lPoints.get(m)).getPosX(), ((Point_XY)this.lPoints.get(m)).getPosY())));
/* 856 */               } catch (IndexOutOfBoundsException e) {
/* 857 */                 lPointsAngle.add(Float.valueOf(this.fAngle));
/*     */               } 
/*     */             } 
/* 860 */           } catch (NullPointerException ex) {
/*     */ 
/*     */             
/* 863 */             if (m == 0) {
/*     */               try {
/* 865 */                 lPointsAngle.add(Float.valueOf(getLinesAngle(((Point_XY)this.lPoints.get(m)).getPosX(), ((Point_XY)this.lPoints.get(m)).getPosY(), ((Point_XY)this.lPoints.get(m + 1)).getPosX(), ((Point_XY)this.lPoints.get(m + 1)).getPosY())));
/* 866 */               } catch (IndexOutOfBoundsException e) {
/* 867 */                 lPointsAngle.add(Float.valueOf(this.fAngle));
/*     */               } 
/*     */             } else {
/*     */               try {
/* 871 */                 lPointsAngle.add(Float.valueOf(getLinesAngle(((Point_XY)this.lPoints.get(m - 1)).getPosX(), ((Point_XY)this.lPoints.get(m - 1)).getPosY(), ((Point_XY)this.lPoints.get(m)).getPosX(), ((Point_XY)this.lPoints.get(m)).getPosY())));
/* 872 */               } catch (IndexOutOfBoundsException e) {
/* 873 */                 lPointsAngle.add(Float.valueOf(this.fAngle));
/*     */               } 
/*     */             } 
/*     */             
/*     */             try {
/* 878 */               Game.getCiv(Game.getProvince(((Integer)this.lProvinces.get(0)).intValue()).getCivID()).setUpdateRegions(true);
/* 879 */             } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/*     */             
/* 881 */             } catch (NullPointerException nullPointerException) {}
/*     */           }
/*     */         
/*     */         }
/*     */       
/* 886 */       } catch (IndexOutOfBoundsException ex) {
/*     */         
/* 888 */         CFG.exceptionStack(ex);
/*     */       }
/* 890 */       catch (NullPointerException ex) {
/*     */         
/* 892 */         CFG.exceptionStack(ex);
/*     */ 
/*     */         
/*     */         try {
/* 896 */           Game.getCiv(Game.getProvince(((Integer)this.lProvinces.get(0)).intValue()).getCivID()).setUpdateRegions(true);
/* 897 */         } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/*     */         
/* 899 */         } catch (NullPointerException nullPointerException) {}
/*     */       
/*     */       }
/* 902 */       catch (IllegalStateException ex) {
/*     */         
/* 904 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */ 
/*     */       
/* 908 */       float tempAngle = 0.0F;
/*     */       
/* 910 */       for (int n = 0, i1 = lPointsAngle.size(); n < i1; n++) {
/* 911 */         tempAngle += ((Float)lPointsAngle.get(n)).floatValue();
/*     */       }
/*     */       
/* 914 */       tempAngle /= lPointsAngle.size();
/*     */       
/* 916 */       this.centerCharXY = new Point_XY((int)((getCharMaxWidth() / 2) * (1.0F - (90.0F - Math.min(Math.abs(tempAngle), 90.0F)) / 90.0F)), (int)((getCharMaxHeight() / 2) * (90.0F - Math.min(Math.abs(tempAngle), 90.0F)) / 90.0F));
/* 917 */     } catch (Exception ex) {
/* 918 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 921 */     for (int i = 0, iSize = lPointsAngle.size(); i < iSize; i++) {
/* 922 */       this.drawMatrix4.add((new Matrix4()).rotate(Renderer.textRotatedVector3, ((Float)lPointsAngle.get(i)).floatValue()));
/*     */     }
/*     */   }
/*     */   
/*     */   protected final void updateDrawRegionName() {
/* 927 */     this.drawName = true;
/*     */   }
/*     */   
/*     */   public static float getLinesAngle(int fromPosX, int fromPosY, int toPosX, int toPosY) {
/* 931 */     return (float)(Math.atan2((fromPosY - toPosY), (-fromPosX + toPosX)) * 180.0D / Math.PI);
/*     */   }
/*     */   
/*     */   public static float getLinesAngle2(float fromPosX, float fromPosY, float toPosX, float toPosY) {
/* 935 */     return (float)(Math.atan2((fromPosY - toPosY), (-fromPosX + toPosX)) * 180.0D / Math.PI);
/*     */   }
/*     */   
/*     */   protected int getLineWidth(int fromCenterPosProvinceID, int toCenterPosProvinceID) {
/* 939 */     return getLineWidth(
/* 940 */         (Game.getProvince(((Integer)this.lProvinces.get(fromCenterPosProvinceID)).intValue())).iCenterShiftX, 
/* 941 */         (Game.getProvince(((Integer)this.lProvinces.get(fromCenterPosProvinceID)).intValue())).iCenterShiftY, 
/* 942 */         (Game.getProvince(((Integer)this.lProvinces.get(toCenterPosProvinceID)).intValue())).iCenterShiftX, 
/* 943 */         (Game.getProvince(((Integer)this.lProvinces.get(toCenterPosProvinceID)).intValue())).iCenterShiftY);
/*     */   }
/*     */   
/*     */   public static int getLineWidth(int fromPosX, int fromPosY, int toPosX, int toPosY) {
/* 947 */     return (int)Math.sqrt(Math.pow((fromPosX - toPosX), 2.0D) + Math.pow((fromPosY - toPosY), 2.0D));
/*     */   }
/*     */   
/*     */   public static float getLineWidth2(int fromPosX, int fromPosY, int toPosX, int toPosY) {
/* 951 */     return (float)Math.sqrt(Math.pow((fromPosX - toPosX), 2.0D) + Math.pow((fromPosY - toPosY), 2.0D));
/*     */   }
/*     */   
/*     */   public static float getLineWidth3(float fromPosX, float fromPosY, float toPosX, float toPosY) {
/* 955 */     return (float)Math.sqrt(Math.pow((fromPosX - toPosX), 2.0D) + Math.pow((fromPosY - toPosY), 2.0D));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final int getProvince(int i) {
/* 962 */     return ((Integer)this.lProvinces.get(i)).intValue();
/*     */   }
/*     */   
/*     */   public final int getProvincesSize() {
/* 966 */     return this.iProvincesSize;
/*     */   }
/*     */   
/*     */   public final List<Integer> getShortestPath() {
/* 970 */     return this.shortestLine;
/*     */   }
/*     */   
/*     */   public final float getFontScale() {
/* 974 */     return this.fontScale;
/*     */   }
/*     */   
/*     */   public final float getAngle() {
/* 978 */     return this.fAngle;
/*     */   }
/*     */   
/*     */   public final int getCharMaxWidth() {
/* 982 */     return this.iCharMaxWidth;
/*     */   }
/*     */   
/*     */   public final int getCharMaxHeight() {
/* 986 */     return this.iCharMaxHeight;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\CivilizationRegion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */