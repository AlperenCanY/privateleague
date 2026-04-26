/*     */ package aoc.kingdoms.lukasz.map.province;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FBO.FBOProvinceNames;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.zOther.Point_XY;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRegion;
/*     */ import aoc.kingdoms.lukasz.menusMapEditor.EditorMapProvinceNamePoints;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.graphics.glutils.FrameBuffer;
/*     */ import com.badlogic.gdx.math.CatmullRomSpline;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.math.Vector;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ProvinceNamesManager
/*     */ {
/*     */   public static final int FONT_ID = 0;
/*  31 */   public static int NULL_INDICATOR = 666;
/*     */   
/*  33 */   public static List<ProvinceNameData> provinceNames = new ArrayList<>();
/*     */   
/*     */   public static final void buildProvNamePoints(int i) {
/*  36 */     ProvinceNameData nameData = new ProvinceNameData();
/*     */     
/*  38 */     float maxWidth = 0.0F;
/*     */     
/*  40 */     List<Boolean> was = new ArrayList<>();
/*     */     
/*  42 */     for (int j = 0; j < Game.getProvince(i).getPointsSize(); j++) {
/*  43 */       was.add(Boolean.valueOf(false));
/*     */     }
/*     */     
/*  46 */     int checkedWidthNum = 0;
/*     */     
/*  48 */     while (checkedWidthNum < Game.getProvince(i).getPointsSize() - 2 && checkedWidthNum < 299) {
/*  49 */       int iID = 0;
/*  50 */       int jID = 1;
/*     */       
/*  52 */       checkedWidthNum += 2;
/*  53 */       maxWidth = 0.0F;
/*     */ 
/*     */ 
/*     */       
/*  57 */       for (int k = 0; k < Game.getProvince(i).getPointsSize() - 1; k++) {
/*  58 */         if (!((Boolean)was.get(k)).booleanValue()) {
/*  59 */           for (int n = k + 1; n < Game.getProvince(i).getPointsSize(); n++) {
/*  60 */             if (!((Boolean)was.get(n)).booleanValue()) {
/*  61 */               float tWidth = (float)Math.ceil(Math.sqrt(((Game.getProvince(i).getPointsX(n) - Game.getProvince(i).getPointsX(k)) * (Game.getProvince(i).getPointsX(n) - Game.getProvince(i).getPointsX(k)) + (Game.getProvince(i).getPointsY(k) - Game.getProvince(i).getPointsY(n)) * (Game.getProvince(i).getPointsY(k) - Game.getProvince(i).getPointsY(n)))));
/*     */               
/*  63 */               if (tWidth > maxWidth) {
/*  64 */                 maxWidth = tWidth;
/*  65 */                 nameData.fX = Game.getProvince(i).getPointsX(k);
/*  66 */                 nameData.fX2 = Game.getProvince(i).getPointsX(n);
/*     */                 
/*  68 */                 nameData.fY = Game.getProvince(i).getPointsY(k);
/*  69 */                 nameData.fY2 = Game.getProvince(i).getPointsY(n);
/*     */                 
/*  71 */                 nameData.fCenterX = Game.getProvince(i).getCenterX();
/*  72 */                 nameData.fCenterY = Game.getProvince(i).getCenterY();
/*     */                 
/*  74 */                 iID = k;
/*  75 */                 jID = n;
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */       
/*  82 */       was.set(iID, Boolean.valueOf(true));
/*  83 */       was.set(jID, Boolean.valueOf(true));
/*     */       
/*  85 */       if (nameData.fX2 < nameData.fX) {
/*  86 */         float tSw = nameData.fX;
/*  87 */         nameData.fX = nameData.fX2;
/*  88 */         nameData.fX2 = tSw;
/*     */         
/*  90 */         tSw = nameData.fY;
/*  91 */         nameData.fY = nameData.fY2;
/*  92 */         nameData.fY2 = tSw;
/*     */       } 
/*     */       
/*  95 */       float tfX = nameData.fX + (Game.getProvince(i).getCenterX() - nameData.fX) * 0.4F;
/*  96 */       float tfY = nameData.fY + (Game.getProvince(i).getCenterY() - nameData.fY) * 0.4F;
/*  97 */       float tfX2 = nameData.fX2 + (Game.getProvince(i).getCenterX() - nameData.fX2) * 0.4F;
/*  98 */       float tfY2 = nameData.fY2 + (Game.getProvince(i).getCenterY() - nameData.fY2) * 0.4F;
/*     */       
/* 100 */       int iPrecision = Game.getProvince(i).getProvinceName().length() * 4;
/* 101 */       Vector2[] vPoints = new Vector2[iPrecision];
/*     */       
/* 103 */       Vector2[] dataSet = new Vector2[5];
/* 104 */       dataSet[0] = new Vector2(tfX, tfY);
/* 105 */       dataSet[1] = new Vector2(tfX, tfY);
/* 106 */       dataSet[2] = new Vector2(Game.getProvince(i).getCenterX(), Game.getProvince(i).getCenterY());
/* 107 */       dataSet[3] = new Vector2(tfX2, tfY2);
/* 108 */       dataSet[4] = new Vector2(tfX2, tfY2);
/*     */       
/* 110 */       boolean isInProvince = true;
/*     */       
/* 112 */       CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline((Vector[])dataSet, false);
/*     */       int m;
/* 114 */       for (m = 0; m < iPrecision; m++) {
/* 115 */         vPoints[m] = new Vector2();
/* 116 */         oCatmull.valueAt((Vector)vPoints[m], m / (iPrecision - 1.0F));
/*     */       } 
/*     */       
/* 119 */       for (m = vPoints.length - 1; m >= 0; m--) {
/* 120 */         if (Game.setProvinceID_Point((int)(vPoints[m]).x, (int)(vPoints[m]).y) != i || 
/* 121 */           Game.setProvinceID_Point((int)(vPoints[m]).x + CFG.PADDING, (int)(vPoints[m]).y) != i || 
/* 122 */           Game.setProvinceID_Point((int)(vPoints[m]).x - CFG.PADDING, (int)(vPoints[m]).y) != i || 
/* 123 */           Game.setProvinceID_Point((int)(vPoints[m]).x, (int)(vPoints[m]).y + CFG.PADDING) != i || 
/* 124 */           Game.setProvinceID_Point((int)(vPoints[m]).x, (int)(vPoints[m]).y - CFG.PADDING) != i) {
/*     */           
/* 126 */           isInProvince = false;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 131 */       if (isInProvince) {
/* 132 */         checkedWidthNum = -1;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 137 */     if (checkedWidthNum > 0) {
/*     */       
/* 139 */       provinceNames.add(null);
/*     */     } else {
/*     */       
/* 142 */       provinceNames.add(nameData);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void buildProvNameData() {
/* 147 */     boolean saveData = false;
/*     */     
/* 149 */     for (int i = 0, iPNamesSize = provinceNames.size(); i < Game.getProvincesSize(); i++) {
/* 150 */       if (iPNamesSize <= i) {
/* 151 */         buildProvNamePoints(i);
/* 152 */         iPNamesSize = provinceNames.size();
/* 153 */         saveData = true;
/*     */       } 
/*     */       
/* 156 */       buildProvNameData(i, false);
/*     */     } 
/*     */     
/* 159 */     if (saveData) {
/* 160 */       SaveManager.saveProvinceNamesPoints();
/*     */     }
/*     */   }
/*     */   
/*     */   public static void clearProvNameData(int i) {
/* 165 */     if (provinceNames.get(i) != null) {
/* 166 */       ((ProvinceNameData)provinceNames.get(i)).drawPoints.clear();
/*     */       
/* 168 */       ((ProvinceNameData)provinceNames.get(i)).drawMatrix4.clear();
/* 169 */       ((ProvinceNameData)provinceNames.get(i)).fontScale = 1.0F;
/* 170 */       ((ProvinceNameData)provinceNames.get(i)).drawAngleLow = 0.0F;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void buildProvNameData(int i, boolean rebuild) {
/* 176 */     if (provinceNames.get(i) != null) {
/*     */       
/*     */       try {
/* 179 */         if (rebuild) {
/* 180 */           ((ProvinceNameData)provinceNames.get(i)).drawPoints.clear();
/*     */           
/* 182 */           ((ProvinceNameData)provinceNames.get(i)).drawMatrix4.clear();
/* 183 */           ((ProvinceNameData)provinceNames.get(i)).fontScale = 1.0F;
/* 184 */           ((ProvinceNameData)provinceNames.get(0)).drawAngleLow = 0.0F;
/*     */         } 
/*     */         
/* 187 */         float maxWidth = CivilizationRegion.getLineWidth3(((ProvinceNameData)provinceNames.get(i)).fX, ((ProvinceNameData)provinceNames.get(i)).fY, ((ProvinceNameData)provinceNames.get(i)).fX2, ((ProvinceNameData)provinceNames.get(i)).fY2);
/*     */         
/* 189 */         float tfX = ((ProvinceNameData)provinceNames.get(i)).fX + (((ProvinceNameData)provinceNames.get(i)).fCenterX - ((ProvinceNameData)provinceNames.get(i)).fX) * 0.4F;
/* 190 */         float tfY = ((ProvinceNameData)provinceNames.get(i)).fY + (((ProvinceNameData)provinceNames.get(i)).fCenterY - ((ProvinceNameData)provinceNames.get(i)).fY) * 0.4F;
/* 191 */         float tfX2 = ((ProvinceNameData)provinceNames.get(i)).fX2 + (((ProvinceNameData)provinceNames.get(i)).fCenterX - ((ProvinceNameData)provinceNames.get(i)).fX2) * 0.4F;
/* 192 */         float tfY2 = ((ProvinceNameData)provinceNames.get(i)).fY2 + (((ProvinceNameData)provinceNames.get(i)).fCenterY - ((ProvinceNameData)provinceNames.get(i)).fY2) * 0.4F;
/*     */         
/* 194 */         int iPrecision = Game.getProvince(i).getProvinceName().length() * 8;
/* 195 */         Vector2[] vPoints = new Vector2[iPrecision];
/*     */         
/* 197 */         Vector2[] dataSet = new Vector2[5];
/* 198 */         dataSet[0] = new Vector2(tfX, tfY);
/* 199 */         dataSet[1] = new Vector2(tfX, tfY);
/* 200 */         dataSet[2] = new Vector2(((ProvinceNameData)provinceNames.get(i)).fCenterX, ((ProvinceNameData)provinceNames.get(i)).fCenterY);
/* 201 */         dataSet[3] = new Vector2(tfX2, tfY2);
/* 202 */         dataSet[4] = new Vector2(tfX2, tfY2);
/*     */         
/* 204 */         CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline((Vector[])dataSet, false);
/*     */         
/* 206 */         for (int j = 0; j < iPrecision; j++) {
/* 207 */           vPoints[j] = new Vector2();
/* 208 */           oCatmull.valueAt((Vector)vPoints[j], j / (iPrecision - 1.0F));
/*     */         } 
/*     */         
/* 211 */         float tempPrecisionWidth = 0.0F;
/*     */         
/* 213 */         for (int k = 0; k < iPrecision - 1; k++) {
/* 214 */           tempPrecisionWidth += CivilizationRegion.getLineWidth3((vPoints[k]).x, (vPoints[k]).y, (vPoints[k + 1]).x, (vPoints[k + 1]).y);
/*     */         }
/*     */         
/* 217 */         float acceptableWidth = 0.0F;
/*     */         
/*     */         try {
/* 220 */           acceptableWidth = tempPrecisionWidth / (Game.getProvince(i).getProvinceName().length() - 1);
/* 221 */         } catch (ArithmeticException ex) {
/* 222 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */         
/* 225 */         List<Vector2> tempPoints = new ArrayList<>();
/* 226 */         tempPoints.add(new Vector2((vPoints[0]).x, (vPoints[0]).y));
/*     */         
/* 228 */         float currentPointsWidth = 0.0F;
/*     */         
/* 230 */         for (int m = 1, startPrecision = 0; m < Game.getProvince(i).getProvinceName().length(); m++) {
/* 231 */           for (; startPrecision < iPrecision - 1; startPrecision++) {
/* 232 */             float tempPrecisionWidth2 = CivilizationRegion.getLineWidth3((vPoints[startPrecision]).x, (vPoints[startPrecision]).y, (vPoints[startPrecision + 1]).x, (vPoints[startPrecision + 1]).y);
/*     */             
/* 234 */             if (currentPointsWidth + tempPrecisionWidth2 >= acceptableWidth) {
/* 235 */               tempPoints.add(new Vector2((vPoints[startPrecision]).x, (vPoints[startPrecision]).y));
/*     */               
/* 237 */               currentPointsWidth = acceptableWidth - currentPointsWidth + tempPrecisionWidth2;
/*     */               break;
/*     */             } 
/* 240 */             currentPointsWidth += tempPrecisionWidth2;
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 245 */         tempPoints.add(new Vector2((vPoints[vPoints.length - 1]).x, (vPoints[vPoints.length - 1]).y));
/*     */         
/* 247 */         List<Float> lPointsAngle = new ArrayList<>();
/* 248 */         float fAngle = (float)(Math.atan2((((Vector2)tempPoints.get(0)).y - ((Vector2)tempPoints.get(1)).y), (-((Vector2)tempPoints.get(0)).x + ((Vector2)tempPoints.get(1)).y)) * 180.0D / Math.PI);
/*     */         
/* 250 */         for (int n = 0, jSize = Math.min(tempPoints.size(), Game.getProvince(i).getProvinceName().length()); n < jSize; n++) {
/*     */           try {
/*     */             float tempPointsAngle;
/*     */             
/* 254 */             if (n < Game.getProvince(i).getProvinceName().length() - 1) {
/* 255 */               tempPointsAngle = CivilizationRegion.getLinesAngle2(((Vector2)tempPoints.get(n)).x, ((Vector2)tempPoints.get(n)).y, ((Vector2)tempPoints.get(n + 1)).x, ((Vector2)tempPoints.get(n + 1)).y);
/*     */             } else {
/* 257 */               tempPointsAngle = CivilizationRegion.getLinesAngle2(((Vector2)tempPoints.get(n - 1)).x, ((Vector2)tempPoints.get(n - 1)).y, ((Vector2)tempPoints.get(n)).x, ((Vector2)tempPoints.get(n)).y);
/*     */             } 
/*     */             
/* 260 */             lPointsAngle.add(Float.valueOf(tempPointsAngle));
/* 261 */           } catch (Exception ex) {
/*     */ 
/*     */             
/* 264 */             if (n == 0) {
/*     */               try {
/* 266 */                 lPointsAngle.add(Float.valueOf(CivilizationRegion.getLinesAngle2(((Vector2)tempPoints.get(n)).x, ((Vector2)tempPoints.get(n)).y, ((Vector2)tempPoints.get(n + 1)).x, ((Vector2)tempPoints.get(n + 1)).y)));
/* 267 */               } catch (IndexOutOfBoundsException e) {
/* 268 */                 lPointsAngle.add(Float.valueOf(fAngle));
/*     */               } 
/*     */             } else {
/*     */               try {
/* 272 */                 lPointsAngle.add(Float.valueOf(CivilizationRegion.getLinesAngle2(((Vector2)tempPoints.get(n - 1)).x, ((Vector2)tempPoints.get(n - 1)).y, ((Vector2)tempPoints.get(n)).x, ((Vector2)tempPoints.get(n)).y)));
/* 273 */               } catch (IndexOutOfBoundsException e) {
/* 274 */                 lPointsAngle.add(Float.valueOf(fAngle));
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 280 */         float iDistance = maxWidth * 0.8F;
/*     */         
/* 282 */         GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*     */         
/* 284 */         synchronized (ProvinceNamesManager.class) {
/* 285 */           ((BitmapFont)Renderer.fontBorder.get(0)).getData().setScale(1.0F);
/* 286 */           glyphLayout.setText(Renderer.fontBorder.get(0), Game.getProvince(i).getProvinceNameUpperCase());
/* 287 */           int tempNumOfIterations = 0;
/*     */           
/* 289 */           float tempScale = Math.max(0.1F, iDistance / glyphLayout.width);
/*     */ 
/*     */           
/* 292 */           if (glyphLayout.width > 0.1F) {
/* 293 */             ((BitmapFont)Renderer.fontBorder.get(0)).getData().setScale(tempScale);
/*     */           }
/*     */           
/*     */           try {
/* 297 */             if (iDistance > 0.0F) {
/*     */               while (true) {
/* 299 */                 if (iDistance > glyphLayout.width) {
/* 300 */                   tempScale += 0.025F;
/*     */                   
/* 302 */                   ((BitmapFont)Renderer.fontBorder.get(0)).getData().setScale(Math.max(0.001F, tempScale));
/*     */                   
/* 304 */                   glyphLayout.setText(Renderer.fontBorder.get(0), Game.getProvince(i).getProvinceNameUpperCase());
/*     */                   
/* 306 */                   if (iDistance < glyphLayout.width) {
/* 307 */                     ((ProvinceNameData)provinceNames.get(i)).fontScale = Math.max(1.0E-4F, tempScale - 0.0125F);
/*     */                     
/*     */                     break;
/*     */                   } 
/*     */                 } else {
/* 312 */                   tempScale -= 0.025F;
/* 313 */                   ((BitmapFont)Renderer.fontBorder.get(0)).getData().setScale(Math.max(0.001F, tempScale));
/*     */                   
/* 315 */                   glyphLayout.setText(Renderer.fontBorder.get(0), Game.getProvince(i).getProvinceNameUpperCase());
/*     */                   
/* 317 */                   if (iDistance > glyphLayout.width) {
/* 318 */                     ((ProvinceNameData)provinceNames.get(i)).fontScale = Math.max(1.0E-4F, tempScale + 0.0125F);
/*     */                     
/*     */                     break;
/*     */                   } 
/*     */                 } 
/* 323 */                 if (tempNumOfIterations++ > 999) {
/* 324 */                   CFG.LOG("ProvinceNamesManager: tempNumOfIterations: " + tempNumOfIterations);
/* 325 */                   ((ProvinceNameData)provinceNames.get(i)).fontScale = 1.0E-4F;
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             }
/* 330 */           } catch (Exception ex) {
/* 331 */             ((ProvinceNameData)provinceNames.get(i)).fontScale = 1.0E-4F;
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/*     */         int i1, i2;
/*     */         
/* 338 */         for (i1 = 0, i2 = tempPoints.size(); i1 < i2; i1++) {
/* 339 */           ((ProvinceNameData)provinceNames.get(i)).drawPoints.add(new Point_XY((int)((Vector2)tempPoints.get(i1)).x, (int)((Vector2)tempPoints.get(i1)).y));
/*     */         }
/*     */         
/* 342 */         for (i1 = 0, i2 = lPointsAngle.size(); i1 < i2; i1++)
/*     */         {
/* 344 */           ((ProvinceNameData)provinceNames.get(i)).drawMatrix4.add((new Matrix4()).rotate(Renderer.textRotatedVector3, ((Float)lPointsAngle.get(i1)).floatValue()));
/*     */         }
/*     */         
/* 347 */         ((ProvinceNameData)provinceNames.get(i)).drawAngleLow = CivilizationRegion.getLinesAngle2(((Vector2)tempPoints.get(0)).x, ((Vector2)tempPoints.get(0)).y, ((Vector2)tempPoints.get(tempPoints.size() - 1)).x, ((Vector2)tempPoints.get(tempPoints.size() - 1)).y);
/*     */         
/* 349 */         for (int a = ((ProvinceNameData)provinceNames.get(i)).drawMatrix4.size(); a < Game.getProvince(i).getProvinceNameUpperCase().length(); a++) {
/* 350 */           ((ProvinceNameData)provinceNames.get(i)).drawMatrix4.add((new Matrix4()).rotate(Renderer.textRotatedVector3, 0.0F));
/*     */         }
/*     */         
/* 353 */         ((ProvinceNameData)provinceNames.get(i)).drawMatrix4.add((new Matrix4()).rotate(Renderer.textRotatedVector3, ((ProvinceNameData)provinceNames.get(i)).drawAngleLow));
/* 354 */       } catch (Exception exception) {}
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
/*     */   
/* 367 */   public static DrawProvinceNames drawProvinceNames = new DrawProvinceNames() {
/*     */       public void drawProvNames(SpriteBatch oSB) {}
/*     */     };
/*     */   
/*     */   public static final void updateDrawProvinceNames() {
/* 372 */     if (Game.settingsManager.SETTINGS_PROVINCE_NAMES > 1) {
/* 373 */       if (Game.settingsManager.SETTINGS_PROVINCE_NAMES == 2) {
/* 374 */         drawProvinceNames = new DrawProvinceNames() {
/*     */             public void drawProvNames(SpriteBatch oSB) {
/* 376 */               if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/* 377 */                 if (Game.settingsManager.FBO_PROVINCE_NAMES) {
/* 378 */                   ProvinceNamesManager.drawProvNames_Just_Medium(oSB);
/*     */                 } else {
/* 380 */                   ProvinceNamesManager.drawProvNames_Just_Medium_Default(oSB);
/*     */                 }
/*     */               
/*     */               }
/* 384 */               else if (ProvinceDrawArmy.drawCitiesHideAnimation) {
/* 385 */                 ProvinceNamesManager.drawProvNames_Just_Medium_Default(oSB);
/*     */               }
/*     */             
/*     */             }
/*     */           };
/*     */       } else {
/*     */         
/* 392 */         drawProvinceNames = new DrawProvinceNames() {
/*     */             public void drawProvNames(SpriteBatch oSB) {
/* 394 */               if (Game.mapScale.getCurrentScale() >= Game.DRAW_CIV_NAMES_START_DRAWING_MAP_SCALE) {
/* 395 */                 if (Game.settingsManager.FBO_PROVINCE_NAMES) {
/* 396 */                   ProvinceNamesManager.drawProvNames_Just(oSB);
/*     */                 } else {
/* 398 */                   ProvinceNamesManager.drawProvNames_Just_Default(oSB);
/*     */                 }
/*     */               
/*     */               }
/* 402 */               else if (ProvinceDrawArmy.drawCitiesHideAnimation) {
/* 403 */                 ProvinceNamesManager.drawProvNames_Just_Default(oSB);
/*     */               }
/*     */             
/*     */             }
/*     */           };
/*     */       } 
/*     */     } else {
/*     */       
/* 411 */       drawProvinceNames = new DrawProvinceNames()
/*     */         {
/*     */           public void drawProvNames(SpriteBatch oSB) {}
/*     */         };
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void drawProvNames(SpriteBatch oSB) {
/*     */     try {
/* 421 */       drawProvinceNames.drawProvNames(oSB);
/* 422 */     } catch (Exception ex) {
/* 423 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final synchronized void drawProvNames_Just_Default(SpriteBatch oSB) {
/* 430 */     Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();
/* 431 */     ((BitmapFont)Renderer.fontBorder.get(0)).setColor(new Color(1.0F, 1.0F, 1.0F, Game.settingsManager.PROVINCE_NAMES_ALPHA * ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA));
/*     */     
/* 433 */     drawProvNames_Just_Default_Inner(oSB);
/*     */     
/* 435 */     oSB.setTransformMatrix(oldTransformMatrix);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void drawProvNames_Just_Default_Inner(SpriteBatch oSB) {
/*     */     try {
/*     */       int i;
/* 444 */       for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 445 */         drawProvName(oSB, Game.getProvinceInViewID(i), 0);
/*     */       }
/*     */       
/* 448 */       for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 449 */         drawProvName(oSB, Game.getExtraProvinceInViewID(i), Game.mapBG.getWidth());
/*     */       }
/* 451 */     } catch (Exception ex) {
/* 452 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final synchronized void drawProvNames_Just(SpriteBatch oSB) {
/*     */     try {
/* 458 */       if (FBOProvinceNames.textureProvince_Names != null) {
/* 459 */         if (FBOProvinceNames.lastPosX == Game.mapCoords.getPosX() && FBOProvinceNames.lastPosY == Game.mapCoords.getPosY()) {
/* 460 */           FBOProvinceNames.drawProvinceNames(oSB);
/*     */         } else {
/*     */           
/* 463 */           FBOProvinceNames.disposeProvinceNamesTexture();
/* 464 */           FBOProvinceNames.disposeProvinceNamesFBO();
/*     */           
/* 466 */           drawProvNames_Just_Default(oSB);
/*     */         } 
/*     */       } else {
/*     */         
/* 470 */         FBOProvinceNames.updateFBO();
/*     */         
/* 472 */         if (FBOProvinceNames.fboNumToGenerate_Names >= GameValues.value.FBO_NUM_TO_GENERATE_NAMES) {
/* 473 */           FBOProvinceNames.fboNumToGenerate_Names = 0;
/*     */           
/* 475 */           oSB.end();
/*     */           
/* 477 */           FBOProvinceNames.disposeProvinceNamesFBO();
/* 478 */           FBOProvinceNames.disposeProvinceNamesTexture();
/*     */           
/* 480 */           FBOProvinceNames.fboProvince_Names = new FrameBuffer(Pixmap.Format.RGBA8888, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, false);
/*     */           
/* 482 */           FBOProvinceNames.fboProvince_Names.begin();
/* 483 */           oSB.begin();
/*     */           
/* 485 */           Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();
/* 486 */           ((BitmapFont)Renderer.fontBorder.get(0)).setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
/*     */           
/* 488 */           drawProvNames_Just_Default_Inner(oSB);
/*     */           
/* 490 */           oSB.setTransformMatrix(oldTransformMatrix);
/*     */           
/* 492 */           oSB.end();
/* 493 */           FBOProvinceNames.fboProvince_Names.end();
/*     */           
/* 495 */           FBOProvinceNames.textureProvince_Names = (Texture)FBOProvinceNames.fboProvince_Names.getColorBufferTexture();
/*     */           
/* 497 */           FBOProvinceNames.fboPosX = Game.mapCoords.getPosX();
/* 498 */           FBOProvinceNames.fboPosY = Game.mapCoords.getPosY();
/*     */           
/* 500 */           oSB.begin();
/*     */           
/* 502 */           if (FBOProvinceNames.textureProvince_Names != null) {
/* 503 */             FBOProvinceNames.drawProvinceNames(oSB);
/*     */           }
/*     */         } else {
/*     */           
/* 507 */           drawProvNames_Just_Default(oSB);
/*     */         } 
/*     */       } 
/* 510 */     } catch (Exception ex) {
/* 511 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final synchronized void drawProvNames_Just_Medium_Default(SpriteBatch oSB) {
/* 518 */     Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();
/* 519 */     ((BitmapFont)Renderer.fontBorder.get(0)).setColor(new Color(1.0F, 1.0F, 1.0F, Game.settingsManager.PROVINCE_NAMES_ALPHA * ProvinceDrawArmy.DRAW_PROVINCE_NAMES_ALPHA));
/*     */     
/* 521 */     drawProvNames_Just_Medium_Default_Inner(oSB);
/*     */     
/* 523 */     oSB.setTransformMatrix(oldTransformMatrix);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void drawProvNames_Just_Medium_Default_Inner(SpriteBatch oSB) {
/*     */     try {
/*     */       int i;
/* 532 */       for (i = 0; i < Game.NUM_OF_PROVINCES_IN_VIEW; i++) {
/* 533 */         drawProvName_Medium(oSB, Game.getProvinceInViewID(i), 0);
/*     */       }
/*     */       
/* 536 */       for (i = 0; i < Game.NUM_OF_EXTRA_PROVINCES_IN_VIEW; i++) {
/* 537 */         drawProvName_Medium(oSB, Game.getExtraProvinceInViewID(i), Game.mapBG.getWidth());
/*     */       }
/* 539 */     } catch (Exception ex) {
/* 540 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final synchronized void drawProvNames_Just_Medium(SpriteBatch oSB) {
/*     */     try {
/* 546 */       if (FBOProvinceNames.textureProvince_Names != null) {
/* 547 */         if (FBOProvinceNames.lastPosX == Game.mapCoords.getPosX() && FBOProvinceNames.lastPosY == Game.mapCoords.getPosY()) {
/* 548 */           FBOProvinceNames.drawProvinceNames(oSB);
/*     */         } else {
/*     */           
/* 551 */           FBOProvinceNames.disposeProvinceNamesTexture();
/* 552 */           FBOProvinceNames.disposeProvinceNamesFBO();
/*     */           
/* 554 */           drawProvNames_Just_Medium_Default(oSB);
/*     */         } 
/*     */       } else {
/*     */         
/* 558 */         FBOProvinceNames.updateFBO();
/*     */         
/* 560 */         if (FBOProvinceNames.fboNumToGenerate_Names >= GameValues.value.FBO_NUM_TO_GENERATE_NAMES) {
/* 561 */           FBOProvinceNames.fboNumToGenerate_Names = 0;
/*     */           
/* 563 */           oSB.end();
/*     */           
/* 565 */           FBOProvinceNames.disposeProvinceNamesFBO();
/* 566 */           FBOProvinceNames.disposeProvinceNamesTexture();
/*     */           
/* 568 */           FBOProvinceNames.fboProvince_Names = new FrameBuffer(Pixmap.Format.RGBA8888, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, false);
/*     */           
/* 570 */           FBOProvinceNames.fboProvince_Names.begin();
/* 571 */           oSB.begin();
/*     */           
/* 573 */           Matrix4 oldTransformMatrix = oSB.getTransformMatrix().cpy();
/* 574 */           ((BitmapFont)Renderer.fontBorder.get(0)).setColor(new Color(1.0F, 1.0F, 1.0F, 1.0F));
/*     */           
/* 576 */           drawProvNames_Just_Medium_Default_Inner(oSB);
/*     */           
/* 578 */           oSB.setTransformMatrix(oldTransformMatrix);
/*     */           
/* 580 */           oSB.end();
/* 581 */           FBOProvinceNames.fboProvince_Names.end();
/*     */           
/* 583 */           FBOProvinceNames.textureProvince_Names = (Texture)FBOProvinceNames.fboProvince_Names.getColorBufferTexture();
/*     */           
/* 585 */           FBOProvinceNames.fboPosX = Game.mapCoords.getPosX();
/* 586 */           FBOProvinceNames.fboPosY = Game.mapCoords.getPosY();
/*     */           
/* 588 */           oSB.begin();
/*     */           
/* 590 */           if (FBOProvinceNames.textureProvince_Names != null) {
/* 591 */             FBOProvinceNames.drawProvinceNames(oSB);
/*     */           }
/*     */         } else {
/*     */           
/* 595 */           drawProvNames_Just_Medium_Default(oSB);
/*     */         } 
/*     */       } 
/* 598 */     } catch (Exception ex) {
/* 599 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final synchronized void drawProvName_Old(SpriteBatch oSB, int i, int extraX) {
/*     */     try {
/* 607 */       if (!Game.getProvince(i).getSeaProvince() && provinceNames.get(i) != null) {
/* 608 */         ((BitmapFont)Renderer.fontBorder.get(0)).getData().setScale(((ProvinceNameData)provinceNames.get(i)).fontScale * Game.mapScale.getCurrentScale());
/*     */         
/* 610 */         extraX = Game.getProvince(i).getTranslateProvincePosX() + extraX;
/*     */         
/* 612 */         for (int j = (Game.getProvince(i)).iProvinceNameLength_Minus1; j >= 0; j--) {
/*     */           try {
/* 614 */             Renderer.drawTextRotatedBorder(oSB, 0, "" + Game.getProvince(i).getProvinceNameUpperCase().charAt(j), 
/* 615 */                 (int)((extraX + ((Point_XY)((ProvinceNameData)provinceNames.get(i)).drawPoints.get(j)).getPosX()) * Game.mapScale.getCurrentScale()), 
/* 616 */                 (int)((Game.mapCoords.getPosY() + ((Point_XY)((ProvinceNameData)provinceNames.get(i)).drawPoints.get(j)).getPosY()) * Game.mapScale.getCurrentScale()), ((ProvinceNameData)provinceNames
/* 617 */                 .get(i)).drawMatrix4.get(j));
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           }
/* 623 */           catch (Exception exception) {}
/*     */         }
/*     */       
/*     */       }
/*     */     
/* 628 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final synchronized void drawProvName(SpriteBatch oSB, int i, int extraX) {
/* 634 */     if (provinceNames.get(i) == null) {
/*     */       return;
/*     */     }
/*     */     
/*     */     try {
/* 639 */       ProvinceNameData provinceName = provinceNames.get(i);
/*     */       
/* 641 */       float fontScale = provinceName.fontScale * Game.mapScale.getCurrentScale();
/*     */       
/* 643 */       if (fontScale > Game.settingsManager.PROVINCE_NAMES_SCALE) {
/* 644 */         ((BitmapFont)Renderer.fontBorder.get(0)).getData().setScale(fontScale);
/*     */         
/* 646 */         extraX = Game.getProvince(i).getTranslateProvincePosX() + extraX;
/*     */         
/* 648 */         for (int j = (Game.getProvince(i)).iProvinceNameLength_Minus1; j >= 0; j--) {
/* 649 */           Renderer.drawTextRotatedBorder(oSB, 0, 
/* 650 */               String.valueOf(Game.getProvince(i).getProvinceNameUpperCase().charAt(j)), 
/* 651 */               (int)((extraX + ((Point_XY)provinceName.drawPoints.get(j)).getPosX()) * Game.mapScale.getCurrentScale()), 
/* 652 */               (int)((Game.mapCoords.getPosY() + ((Point_XY)provinceName.drawPoints.get(j)).getPosY()) * Game.mapScale.getCurrentScale()), provinceName.drawMatrix4
/* 653 */               .get(j));
/*     */         }
/*     */       } 
/* 656 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final synchronized void drawProvName_Medium(SpriteBatch oSB, int i, int extraX) {
/* 663 */     if (provinceNames.get(i) == null) {
/*     */       return;
/*     */     }
/*     */     
/* 667 */     float fontScale = ((ProvinceNameData)provinceNames.get(i)).fontScale * Game.mapScale.getCurrentScale();
/*     */     
/* 669 */     if (fontScale > Game.settingsManager.PROVINCE_NAMES_SCALE) {
/* 670 */       ((BitmapFont)Renderer.fontBorder.get(0)).getData().setScale(fontScale);
/*     */       
/* 672 */       Renderer.drawTextRotatedBorder_2(oSB, 0, "" + Game.getProvince(i).getProvinceNameUpperCase(), 
/* 673 */           (int)((Game.getProvince(i).getTranslateProvincePosX() + extraX + ((Point_XY)((ProvinceNameData)provinceNames.get(i)).drawPoints.get(0)).getPosX()) * Game.mapScale.getCurrentScale()), 
/* 674 */           (int)((Game.mapCoords.getPosY() + ((Point_XY)((ProvinceNameData)provinceNames.get(i)).drawPoints.get(0)).getPosY()) * Game.mapScale.getCurrentScale()), ((ProvinceNameData)provinceNames
/* 675 */           .get(i)).drawAngleLow);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final void drawProvNamePoints(SpriteBatch oSB, int i) {
/* 680 */     if (provinceNames.get(i) != null) {
/* 681 */       if (EditorMapProvinceNamePoints.firstPoint && !EditorMapProvinceNamePoints.centerPoint) {
/* 682 */         oSB.setColor(Color.RED);
/*     */       }
/* 684 */       Images.pix.draw(oSB, (int)(Game.mapCoords.getPosX() + ((ProvinceNameData)provinceNames.get(i)).fX) - 1, (int)(Game.mapCoords.getPosY() + ((ProvinceNameData)provinceNames.get(i)).fY) - 1, 3, 3);
/* 685 */       oSB.setColor(Color.WHITE);
/* 686 */       if (EditorMapProvinceNamePoints.centerPoint) {
/* 687 */         oSB.setColor(Color.RED);
/*     */       }
/* 689 */       Images.pix.draw(oSB, (int)(Game.mapCoords.getPosX() + ((ProvinceNameData)provinceNames.get(i)).fCenterX) - 1, (int)(Game.mapCoords.getPosY() + ((ProvinceNameData)provinceNames.get(i)).fCenterY) - 1, 3, 3);
/* 690 */       oSB.setColor(Color.WHITE);
/* 691 */       if (!EditorMapProvinceNamePoints.firstPoint && !EditorMapProvinceNamePoints.centerPoint) {
/* 692 */         oSB.setColor(Color.RED);
/*     */       }
/* 694 */       Images.pix.draw(oSB, (int)(Game.mapCoords.getPosX() + ((ProvinceNameData)provinceNames.get(i)).fX2) - 1, (int)(Game.mapCoords.getPosY() + ((ProvinceNameData)provinceNames.get(i)).fY2) - 1, 3, 3);
/* 695 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static interface DrawProvinceNames {
/*     */     void drawProvNames(SpriteBatch param1SpriteBatch);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvinceNamesManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */