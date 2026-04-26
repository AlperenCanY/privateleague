/*     */ package aoc.kingdoms.lukasz.menu_element.pieChart;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.g2d.PolygonRegion;
/*     */ import com.badlogic.gdx.graphics.g2d.PolygonSprite;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.math.EarClippingTriangulator;
/*     */ import com.badlogic.gdx.math.Intersector;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.utils.ShortArray;
/*     */ 
/*     */ public class PieChart_Renderer {
/*     */   private PolygonSpriteBatch oPB;
/*     */   public static TextureRegion pieChart_BG;
/*     */   public static TextureRegion pieChart_BG2;
/*     */   public static Image pieChart_Frame;
/*     */   private Vector2 center;
/*     */   private Vector2 centerTop;
/*     */   private Vector2 leftTop;
/*     */   private Vector2 leftBottom;
/*  23 */   private static Color COLOR_UNKNOWN_DATA = new Color(0.0F, 0.0F, 0.0F, 1.0F);
/*     */   
/*     */   private Vector2 rightBottom;
/*     */   
/*     */   private Vector2 rightTop;
/*     */   
/*     */   private float[] fv;
/*     */   private IntersectAt intersectAt;
/*     */   
/*     */   protected enum IntersectAt
/*     */   {
/*  34 */     NONE, TOP, BOTTOM, LEFT, RIGHT;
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PieChart_Renderer() {
/*  51 */     this; pieChart_BG = new TextureRegion(ImageManager.loadTexture("ui/piechart/bg.png", Pixmap.Format.RGBA8888));
/*  52 */     this; pieChart_BG2 = new TextureRegion(ImageManager.loadTexture("ui/piechart/bg2.png", Pixmap.Format.RGBA8888));
/*  53 */     this; pieChart_Frame = new Image(ImageManager.loadTexture("ui/piechart/frame.png", Pixmap.Format.RGBA8888), Texture.TextureFilter.Linear);
/*     */     
/*  55 */     this.oPB = new PolygonSpriteBatch();
/*     */     
/*  57 */     this; this; this.center = new Vector2((pieChart_BG.getRegionWidth() / 2), (pieChart_BG.getRegionHeight() / 2));
/*  58 */     this; this; this.centerTop = new Vector2((pieChart_BG.getRegionWidth() / 2), pieChart_BG.getRegionHeight());
/*  59 */     this; this.leftTop = new Vector2(0.0F, pieChart_BG.getRegionHeight());
/*  60 */     this.leftBottom = new Vector2(0.0F, 0.0F);
/*  61 */     this; this.rightBottom = new Vector2(pieChart_BG.getRegionWidth(), 0.0F);
/*  62 */     this; this; this.rightTop = new Vector2(pieChart_BG.getRegionWidth(), pieChart_BG.getRegionHeight());
/*     */     
/*  64 */     setPercentage(0.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void draw(SpriteBatch oSB, TextureRegion nPieChartBG, int nPosX, int nPosY, int nWidth, int nHeight, PieChart_Data nData, boolean isActive, float fPerc) {
/*     */     try {
/*     */       try {
/*  72 */         drawCircle_100Percent(oSB, nPieChartBG, nPosX, nPosY, nWidth, nHeight, new Color(nData.getPieChartValue_ColorR(0), nData.getPieChartValue_ColorG(0), nData.getPieChartValue_ColorB(0), 1.0F));
/*  73 */       } catch (Exception ex) {
/*  74 */         drawCircle_100Percent(oSB, nPieChartBG, nPosX, nPosY, nWidth, nHeight, COLOR_UNKNOWN_DATA);
/*     */       } 
/*     */       
/*  77 */       oSB.end();
/*  78 */       drawPieChart_Data(nPieChartBG, nPosX, nPosY, nWidth, nHeight, nData, fPerc);
/*  79 */       oSB.begin();
/*  80 */     } catch (Exception exr) {
/*  81 */       CFG.exceptionStack(exr);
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
/*     */ 
/*     */ 
/*     */   
/*  97 */   public static Color progressBarBG = new Color(0.09803922F, 0.09803922F, 0.15686275F, 1.0F);
/*  98 */   public static Color progressBar = new Color(0.29411766F, 0.49019608F, 0.64705884F, 1.0F); public static final int ANIMATION_TIME = 150;
/*     */   
/*     */   protected final void draw2(SpriteBatch oSB, TextureRegion nPieChartBG, int nPosX, int nPosY, int nWidth, int nHeight, PieChart_Data nData, boolean isActive, float fPerc, float fPercValue, Color nColor) {
/*     */     try {
/*     */       try {
/* 103 */         drawCircle_100Percent(oSB, nPieChartBG, nPosX, nPosY, nWidth, nHeight, progressBarBG);
/* 104 */       } catch (IndexOutOfBoundsException ex) {
/* 105 */         drawCircle_100Percent(oSB, nPieChartBG, nPosX, nPosY, nWidth, nHeight, COLOR_UNKNOWN_DATA);
/*     */       } 
/*     */       
/* 108 */       oSB.end();
/* 109 */       drawPieChart_Data2(nPieChartBG, nPosX, nPosY, nWidth, nHeight, nData, fPerc, fPercValue, nColor);
/* 110 */       oSB.begin();
/* 111 */     } catch (Exception exr) {
/* 112 */       CFG.exceptionStack(exr);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final void drawPieChart_Data(TextureRegion nPieChartBG, int nPosX, int nPosY, int nWidth, int nHeight, PieChart_Data nData, float fPerc) {
/*     */     try {
/* 120 */       this.oPB.begin();
/*     */       
/* 122 */       float drawnPercentage = nData.getPieChartValue(0).getPercentage() * fPerc;
/*     */       
/* 124 */       for (int i = 1; i < nData.getPieChartValuesSize(); i++) {
/* 125 */         setPercentage(drawnPercentage);
/*     */         
/*     */         try {
/* 128 */           drawCircle(nPieChartBG, nPosX, nPosY, nWidth, nHeight, new Color(nData.getPieChartValue_ColorR(i), nData.getPieChartValue_ColorG(i), nData.getPieChartValue_ColorB(i), 1.0F));
/* 129 */         } catch (IndexOutOfBoundsException ex) {
/* 130 */           drawCircle(nPieChartBG, nPosX, nPosY, nWidth, nHeight, COLOR_UNKNOWN_DATA);
/*     */         } 
/*     */         
/* 133 */         drawnPercentage += nData.getPieChartValue(i).getPercentage() * fPerc;
/*     */       } 
/* 135 */       this.oPB.end();
/*     */     
/*     */     }
/* 138 */     catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private final void drawPieChart_Data2(TextureRegion nPieChartBG, int nPosX, int nPosY, int nWidth, int nHeight, PieChart_Data nData, float fPerc, float fPercValue, Color nColor) {
/*     */     try {
/* 145 */       this.oPB.begin();
/*     */       
/* 147 */       setPercentage(fPercValue);
/* 148 */       drawCircle2(nPieChartBG, nPosX, nPosY, nWidth, nHeight, nColor);
/*     */       
/* 150 */       this.oPB.end();
/* 151 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final void drawCircle_100Percent(SpriteBatch oSB, TextureRegion nPieChartBG, int nPosX, int nPosY, int nWidth, int nHeight, Color nColor) {
/* 159 */     oSB.setColor(nColor);
/* 160 */     oSB.draw(nPieChartBG.getTexture(), nPosX, (-nPosY - nHeight), 0.0F, 0.0F, nWidth, nHeight, 1.0F, 1.0F, 0.0F, 0, 0, nPieChartBG
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 167 */         .getRegionWidth(), nPieChartBG.getRegionHeight(), false, false);
/*     */ 
/*     */     
/* 170 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   private final void drawCircle_100Percent2(SpriteBatch oSB, TextureRegion nPieChartBG, int nPosX, int nPosY, int nWidth, int nHeight, Color nColor) {
/* 174 */     oSB.setColor(new Color(nColor.r - 0.1F, nColor.g - 0.1F, nColor.b - 0.1F, nColor.a));
/* 175 */     oSB.draw(nPieChartBG.getTexture(), nPosX, (-nPosY - nHeight), 0.0F, 0.0F, nWidth, nHeight, 1.0F, 1.0F, 0.0F, 0, 0, nPieChartBG
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 182 */         .getRegionWidth(), nPieChartBG.getRegionHeight(), false, false);
/*     */ 
/*     */     
/* 185 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   private final void drawCircle(TextureRegion nPieChartBG, int nPosX, int nPosY, int nWidth, int nHeight, Color nColor) {
/* 189 */     if (this.fv == null) {
/*     */       return;
/*     */     }
/*     */     
/* 193 */     EarClippingTriangulator e = new EarClippingTriangulator();
/* 194 */     ShortArray sv = e.computeTriangles(this.fv);
/*     */     
/* 196 */     PolygonRegion polyReg = new PolygonRegion(nPieChartBG, this.fv, sv.toArray());
/*     */     
/* 198 */     PolygonSprite poly = new PolygonSprite(polyReg);
/*     */     
/* 200 */     poly.setOrigin(0.0F, 0.0F);
/* 201 */     poly.setPosition(nPosX, (CFG.GAME_HEIGHT - nHeight - nPosY));
/* 202 */     poly.setRotation(0.0F);
/* 203 */     poly.setColor(nColor);
/* 204 */     poly.setSize(nWidth, nHeight);
/*     */     
/* 206 */     poly.draw(this.oPB);
/*     */   }
/*     */ 
/*     */   
/*     */   private final void drawCircle2(TextureRegion nPieChartBG, int nPosX, int nPosY, int nWidth, int nHeight, Color nColor) {
/* 211 */     if (this.fv == null) {
/*     */       return;
/*     */     }
/*     */     
/* 215 */     EarClippingTriangulator e = new EarClippingTriangulator();
/* 216 */     ShortArray sv = e.computeTriangles(this.fv);
/*     */     
/* 218 */     PolygonRegion polyReg = new PolygonRegion(nPieChartBG, this.fv, sv.toArray());
/*     */     
/* 220 */     PolygonSprite poly = new PolygonSprite(polyReg);
/*     */     
/* 222 */     poly.setOrigin(0.0F, 0.0F);
/* 223 */     poly.setPosition(nPosX, (CFG.GAME_HEIGHT - nHeight - nPosY));
/* 224 */     poly.setRotation(0.0F);
/* 225 */     poly.setColor(new Color(nColor.r - 0.1F, nColor.g - 0.1F, nColor.b - 0.1F, nColor.a));
/* 226 */     poly.setSize(nWidth, nHeight);
/*     */     
/* 228 */     poly.draw(this.oPB);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected final void setPercentage(float percent) {
/* 235 */     float angle = convertToRadians(90.0F);
/* 236 */     angle -= convertToRadians(percent * 360.0F / 100.0F);
/*     */     
/* 238 */     this; this; this; this; float len = (pieChart_BG.getRegionWidth() > pieChart_BG.getRegionHeight()) ? pieChart_BG.getRegionWidth() : pieChart_BG.getRegionHeight();
/* 239 */     float dy = (float)(Math.sin(angle) * len);
/* 240 */     float dx = (float)(Math.cos(angle) * len);
/* 241 */     Vector2 line = new Vector2(this.center.x + dx, this.center.y + dy);
/*     */     
/* 243 */     Vector2 v = IntersectPoint(line);
/*     */     
/* 245 */     if (this.intersectAt == IntersectAt.TOP) {
/* 246 */       this; if (v.x >= (pieChart_BG.getRegionWidth() / 2)) {
/* 247 */         this.fv = new float[] { this.center.x, this.center.y, this.centerTop.x, this.centerTop.y, this.leftTop.x, this.leftTop.y, this.leftBottom.x, this.leftBottom.y, this.rightBottom.x, this.rightBottom.y, this.rightTop.x, this.rightTop.y, v.x, v.y };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 265 */         this.fv = new float[] { this.center.x, this.center.y, this.centerTop.x, this.centerTop.y, v.x, v.y };
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 276 */     else if (this.intersectAt == IntersectAt.BOTTOM) {
/* 277 */       this.fv = new float[] { this.center.x, this.center.y, this.centerTop.x, this.centerTop.y, this.leftTop.x, this.leftTop.y, this.leftBottom.x, this.leftBottom.y, v.x, v.y };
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
/*     */     }
/* 290 */     else if (this.intersectAt == IntersectAt.LEFT) {
/* 291 */       this.fv = new float[] { this.center.x, this.center.y, this.centerTop.x, this.centerTop.y, this.leftTop.x, this.leftTop.y, v.x, v.y };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 302 */     else if (this.intersectAt == IntersectAt.RIGHT) {
/* 303 */       this.fv = new float[] { this.center.x, this.center.y, this.centerTop.x, this.centerTop.y, this.leftTop.x, this.leftTop.y, this.leftBottom.x, this.leftBottom.y, this.rightBottom.x, this.rightBottom.y, v.x, v.y };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 319 */       this.fv = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private final Vector2 IntersectPoint(Vector2 line) {
/* 324 */     Vector2 v = new Vector2();
/*     */ 
/*     */ 
/*     */     
/* 328 */     boolean isIntersect = Intersector.intersectSegments(this.leftTop, this.rightTop, this.center, line, v);
/*     */ 
/*     */     
/* 331 */     if (isIntersect) { this.intersectAt = IntersectAt.TOP; return v; }
/* 332 */      isIntersect = Intersector.intersectSegments(this.leftBottom, this.rightBottom, this.center, line, v);
/*     */ 
/*     */     
/* 335 */     if (isIntersect) { this.intersectAt = IntersectAt.BOTTOM; return v; }
/* 336 */      isIntersect = Intersector.intersectSegments(this.leftTop, this.leftBottom, this.center, line, v);
/*     */ 
/*     */     
/* 339 */     if (isIntersect) { this.intersectAt = IntersectAt.LEFT; return v; }
/* 340 */      isIntersect = Intersector.intersectSegments(this.rightTop, this.rightBottom, this.center, line, v);
/*     */     
/* 342 */     if (isIntersect) { this.intersectAt = IntersectAt.RIGHT; return v; }
/*     */     
/* 344 */     this.intersectAt = IntersectAt.NONE;
/* 345 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final float convertToRadians(float angleInDegrees) {
/* 352 */     float angleInRadians = angleInDegrees * 0.017453292F;
/* 353 */     return angleInRadians;
/*     */   }
/*     */   
/*     */   public final int getWidth() {
/* 357 */     return pieChart_Frame.getWidth();
/*     */   }
/*     */   
/*     */   public final int getHeight() {
/* 361 */     return pieChart_Frame.getHeight();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\pieChart\PieChart_Renderer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */