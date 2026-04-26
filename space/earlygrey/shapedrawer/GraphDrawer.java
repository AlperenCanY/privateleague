/*     */ package space.earlygrey.shapedrawer;
/*     */ 
/*     */ import com.badlogic.gdx.math.Interpolation;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.utils.FloatArray;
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
/*     */ public class GraphDrawer
/*     */ {
/*     */   private ShapeDrawer shapeDrawer;
/*  23 */   private JoinType joinType = JoinType.SMOOTH;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  30 */   private int samples = 50;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  36 */   private float plotBegin = 0.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  42 */   private float plotEnd = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  48 */   private float domainBegin = 0.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  54 */   private float domainEnd = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean rescale = true;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  66 */   private static final FloatArray path = new FloatArray();
/*     */   
/*     */   public GraphDrawer(ShapeDrawer shapeDrawer) {
/*  69 */     this.shapeDrawer = shapeDrawer;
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
/*     */   public void draw(Interpolation interpolation, float x, float y, float width, float height, JoinType joinType, int samples, float plotBegin, float plotEnd, float domainBegin, float domainEnd, boolean rescale) {
/* 101 */     if (plotBegin >= plotEnd)
/* 102 */       throw new IllegalArgumentException("plotBegin must be less than plotEnd"); 
/* 103 */     if (domainBegin >= domainEnd)
/* 104 */       throw new IllegalArgumentException("domainBegin must be less than domainEnd"); 
/* 105 */     if (samples <= 2) {
/* 106 */       throw new IllegalArgumentException("samples must be greater than 2");
/*     */     }
/*     */     
/* 109 */     path.clear();
/* 110 */     float alpha = plotBegin;
/* 111 */     float high = 0.0F;
/* 112 */     float low = 0.0F;
/*     */ 
/*     */     
/* 115 */     for (int i = 0; i < samples * 2; i += 2) {
/* 116 */       float pointX = x + (alpha - plotBegin) / (plotEnd - plotBegin) * width;
/* 117 */       float pointY = y + interpolation.apply(alpha) * height;
/*     */       
/* 119 */       if (alpha >= domainBegin) {
/* 120 */         path.add(pointX);
/* 121 */         path.add(pointY);
/*     */       } 
/*     */ 
/*     */       
/* 125 */       if (i == 0) {
/* 126 */         high = pointY;
/* 127 */         low = pointY;
/*     */       } else {
/* 129 */         if (pointY > high) high = pointY; 
/* 130 */         if (pointY < low) low = pointY;
/*     */       
/*     */       } 
/*     */       
/* 134 */       if (alpha >= plotEnd || alpha >= domainEnd) {
/*     */         break;
/*     */       }
/* 137 */       alpha += (plotEnd - plotBegin) / (samples - 1);
/* 138 */       if (alpha > plotEnd) alpha = plotEnd; 
/* 139 */       if (alpha > domainEnd) alpha = domainEnd;
/*     */     
/*     */     } 
/* 142 */     if (rescale) {
/*     */       
/* 144 */       if (low < y) {
/* 145 */         float dif = y - low;
/* 146 */         for (int j = 1; j < path.size; j += 2) {
/* 147 */           path.set(j, path.get(j) + dif);
/*     */         }
/* 149 */         high += dif;
/*     */       } 
/*     */ 
/*     */       
/* 153 */       if (high > y + height) {
/* 154 */         float scale = height / (high - y);
/* 155 */         for (int j = 1; j < path.size; j += 2) {
/* 156 */           path.set(j, (path.get(j) - y) * scale + y);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 162 */     this.shapeDrawer.path(path, this.shapeDrawer.getDefaultLineWidth(), joinType, true);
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
/*     */   public void draw(Interpolation interpolation, float x, float y, float width, float height) {
/* 177 */     draw(interpolation, x, y, width, height, this.joinType, this.samples, this.plotBegin, this.plotEnd, this.domainBegin, this.domainEnd, this.rescale);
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
/*     */   public void draw(Interpolation interpolation, float x, float y, float width, float height, JoinType joinType) {
/* 194 */     draw(interpolation, x, y, width, height, joinType, this.samples, this.plotBegin, this.plotEnd, this.domainBegin, this.domainEnd, this.rescale);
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
/*     */   public void draw(Interpolation interpolation, Rectangle rectangle) {
/* 207 */     draw(interpolation, rectangle.x, rectangle.y, rectangle.width, rectangle.height, this.joinType, this.samples, this.plotBegin, this.plotEnd, this.domainBegin, this.domainEnd, this.rescale);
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
/*     */   public void draw(Interpolation interpolation, Rectangle rectangle, JoinType joinType) {
/* 223 */     draw(interpolation, rectangle.x, rectangle.y, rectangle.width, rectangle.height, joinType, this.samples, this.plotBegin, this.plotEnd, this.domainBegin, this.domainEnd, this.rescale);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ShapeDrawer getShapeDrawer() {
/* 233 */     return this.shapeDrawer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setShapeDrawer(ShapeDrawer shapeDrawer) {
/* 242 */     this.shapeDrawer = shapeDrawer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JoinType getJoinType() {
/* 251 */     return this.joinType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setJoinType(JoinType joinType) {
/* 260 */     this.joinType = joinType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getSamples() {
/* 271 */     return this.samples;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSamples(int samples) {
/* 282 */     this.samples = samples;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getPlotBegin() {
/* 292 */     return this.plotBegin;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPlotBegin(float plotBegin) {
/* 302 */     this.plotBegin = plotBegin;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getPlotEnd() {
/* 312 */     return this.plotEnd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPlotEnd(float plotEnd) {
/* 322 */     this.plotEnd = plotEnd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getDomainBegin() {
/* 333 */     return this.domainBegin;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDomainBegin(float domainBegin) {
/* 344 */     this.domainBegin = domainBegin;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getDomainEnd() {
/* 355 */     return this.domainEnd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDomainEnd(float domainEnd) {
/* 366 */     this.domainEnd = domainEnd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isRescale() {
/* 377 */     return this.rescale;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRescale(boolean rescale) {
/* 388 */     this.rescale = rescale;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\GraphDrawer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */