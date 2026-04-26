/*     */ package space.earlygrey.shapedrawer.scene2d;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.math.Interpolation;
/*     */ import space.earlygrey.shapedrawer.GraphDrawer;
/*     */ import space.earlygrey.shapedrawer.JoinType;
/*     */ import space.earlygrey.shapedrawer.ShapeDrawer;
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
/*     */ public class GraphDrawerDrawable
/*     */   extends ShapeDrawerDrawable
/*     */ {
/*     */   private transient GraphDrawer graphDrawer;
/*     */   private Interpolation interpolation;
/*  32 */   private float color = (new Color(Color.WHITE)).toFloatBits();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  37 */   private float lineWidth = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  42 */   private JoinType joinType = JoinType.SMOOTH;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  49 */   private int samples = 50;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  55 */   private float plotBegin = 0.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  61 */   private float plotEnd = 1.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  67 */   private float domainBegin = 0.0F;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  73 */   private float domainEnd = 1.0F;
/*     */ 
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
/*     */ 
/*     */   
/*     */   public GraphDrawerDrawable(GraphDrawer graphDrawer) {
/*  89 */     super(graphDrawer.getShapeDrawer());
/*  90 */     this.graphDrawer = graphDrawer;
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
/*     */   public void drawShapes(ShapeDrawer shapeDrawer, float x, float y, float width, float height) {
/* 104 */     float previousColor = shapeDrawer.getPackedColor();
/* 105 */     shapeDrawer.setColor(this.color);
/* 106 */     float previousLineWidth = shapeDrawer.getDefaultLineWidth();
/* 107 */     shapeDrawer.setDefaultLineWidth(this.lineWidth);
/* 108 */     this.graphDrawer.draw(this.interpolation, x, y, width, height, this.joinType, this.samples, this.plotBegin, this.plotEnd, this.domainBegin, this.domainEnd, this.rescale);
/*     */     
/* 110 */     shapeDrawer.setColor(previousColor);
/* 111 */     shapeDrawer.setDefaultLineWidth(previousLineWidth);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GraphDrawer getGraphDrawer() {
/* 120 */     return this.graphDrawer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setGraphDrawer(GraphDrawer graphDrawer) {
/* 129 */     this.graphDrawer = graphDrawer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Interpolation getInterpolation() {
/* 139 */     return this.interpolation;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInterpolation(Interpolation interpolation) {
/* 149 */     this.interpolation = interpolation;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getPackedColor() {
/* 158 */     return this.color;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColor(float color) {
/* 167 */     this.color = color;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColor(Color color) {
/* 176 */     this.color = color.toFloatBits();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getLineWidth() {
/* 185 */     return this.lineWidth;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setLineWidth(float lineWidth) {
/* 194 */     this.lineWidth = lineWidth;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JoinType getJoinType() {
/* 203 */     return this.joinType;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setJoinType(JoinType joinType) {
/* 212 */     this.joinType = joinType;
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
/* 223 */     return this.samples;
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
/* 234 */     this.samples = samples;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getPlotBegin() {
/* 244 */     return this.plotBegin;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPlotBegin(float plotBegin) {
/* 254 */     this.plotBegin = plotBegin;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getPlotEnd() {
/* 264 */     return this.plotEnd;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPlotEnd(float plotEnd) {
/* 274 */     this.plotEnd = plotEnd;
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
/* 285 */     return this.domainBegin;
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
/* 296 */     this.domainBegin = domainBegin;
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
/* 307 */     return this.domainEnd;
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
/* 318 */     this.domainEnd = domainEnd;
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
/* 329 */     return this.rescale;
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
/* 340 */     this.rescale = rescale;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\scene2d\GraphDrawerDrawable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */