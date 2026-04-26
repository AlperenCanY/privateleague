/*     */ package aoc.kingdoms.lukasz.map.map.Ship;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.math.CatmullRomSpline;
/*     */ import com.badlogic.gdx.math.Vector;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Ship
/*     */ {
/*     */   public float posX;
/*     */   public float posY;
/*     */   public float moveToX;
/*     */   public float moveToY;
/*     */   public float angle;
/*     */   public Vector2[] vPoints;
/*  21 */   public List<Integer> width = new ArrayList<>();
/*     */   
/*  23 */   public float speed = 2.0F;
/*  24 */   public float currentWidth = 0.0F;
/*     */   
/*  26 */   public int iPrecision = 200;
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
/*     */   int tID;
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
/*     */   public Ship(int nX, int nY, int moveToX, int moveToY, int catX, int catY) {
/*  56 */     this.tID = 0; this.posX = nX; this.posY = nY; this.moveToX = moveToX; this.moveToY = moveToY; this.vPoints = new Vector2[this.iPrecision]; Vector2[] dataSet = new Vector2[5]; dataSet[0] = new Vector2(nX, nY); dataSet[1] = new Vector2(nX, nY); dataSet[2] = new Vector2(catX, catY); dataSet[3] = new Vector2(moveToX, moveToY); dataSet[4] = new Vector2(moveToX, moveToY); CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline((Vector[])dataSet, false); int j; for (j = 0; j < this.iPrecision; j++) {
/*     */       this.vPoints[j] = new Vector2(); oCatmull.valueAt((Vector)this.vPoints[j], j / (this.iPrecision - 1.0F));
/*     */     }  for (j = 0; j < this.iPrecision - 1; j++)
/*  59 */       this.width.add(Integer.valueOf((int)Math.ceil(Math.sqrt((((this.vPoints[j + 1]).x - (this.vPoints[j]).x) * ((this.vPoints[j + 1]).x - (this.vPoints[j]).x) + ((this.vPoints[j]).y - (this.vPoints[j + 1]).y) * ((this.vPoints[j]).y - (this.vPoints[j + 1]).y))))));  } public void drawCurrentScale(SpriteBatch oSB) { this.currentWidth += this.speed;
/*     */ 
/*     */     
/*  62 */     this.currentWidth -= ((Integer)this.width.get(this.tID)).intValue();
/*     */     
/*  64 */     if (this.currentWidth >= ((Integer)this.width.get(this.tID)).intValue() && ++this.tID > 198) {
/*  65 */       this.tID = 0;
/*     */     }
/*     */ 
/*     */     
/*  69 */     this.posX = (this.vPoints[this.tID]).x + ((this.vPoints[this.tID + 1]).x - (this.vPoints[this.tID]).x) * this.currentWidth / ((Integer)this.width.get(this.tID)).intValue();
/*  70 */     this.posY = (this.vPoints[this.tID]).y + ((this.vPoints[this.tID + 1]).y - (this.vPoints[this.tID]).y) * this.currentWidth / ((Integer)this.width.get(this.tID)).intValue();
/*     */ 
/*     */     
/*  73 */     this.angle = ((int)Math.abs(360.0D + Math.atan2(((this.vPoints[this.tID]).y - (this.vPoints[this.tID + 1]).y), (-(this.vPoints[this.tID]).x + (this.vPoints[this.tID + 1]).x)) * 180.0D / Math.PI) % 360); }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB) {
/* 119 */     this.currentWidth += this.speed;
/*     */ 
/*     */     
/* 122 */     this.currentWidth -= ((Integer)this.width.get(this.tID)).intValue();
/*     */     
/* 124 */     if (this.currentWidth >= ((Integer)this.width.get(this.tID)).intValue() && this.tID++ > 198) {
/* 125 */       this.tID = 0;
/*     */     }
/*     */ 
/*     */     
/* 129 */     this.posX = (this.vPoints[this.tID]).x + ((this.vPoints[this.tID + 1]).x - (this.vPoints[this.tID]).x) * this.currentWidth / ((Integer)this.width.get(this.tID)).intValue();
/* 130 */     this.posY = (this.vPoints[this.tID]).y + ((this.vPoints[this.tID + 1]).y - (this.vPoints[this.tID]).y) * this.currentWidth / ((Integer)this.width.get(this.tID)).intValue();
/*     */ 
/*     */     
/* 133 */     this.angle = ((int)Math.abs(360.0D + Math.atan2(((this.vPoints[this.tID]).y - (this.vPoints[this.tID + 1]).y), (-(this.vPoints[this.tID]).x + (this.vPoints[this.tID + 1]).x)) * 180.0D / Math.PI) % 360);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\Ship\Ship.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */