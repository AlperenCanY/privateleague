/*    */ package space.earlygrey.shapedrawer;
/*    */ 
/*    */ import com.badlogic.gdx.math.MathUtils;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DefaultSideEstimator
/*    */   implements SideEstimator
/*    */ {
/*    */   protected int minimumSides;
/*    */   protected int maximumSides;
/*    */   protected float sideMultiplier;
/*    */   
/*    */   public DefaultSideEstimator() {
/* 29 */     this(20, 4000, 1.0F);
/*    */   }
/*    */   
/*    */   public DefaultSideEstimator(int minimumSides, int maximumSides, float sideMultiplier) {
/* 33 */     this.minimumSides = minimumSides;
/* 34 */     this.maximumSides = maximumSides;
/* 35 */     this.sideMultiplier = sideMultiplier;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int estimateSidesRequired(float pixelSize, float radiusX, float radiusY) {
/* 43 */     float circumference = (float)(6.2831854820251465D * Math.sqrt(((radiusX * radiusX + radiusY * radiusY) / 2.0F)));
/* 44 */     int sides = (int)(circumference / 16.0F * pixelSize);
/* 45 */     float a = Math.min(radiusX, radiusY), b = Math.max(radiusX, radiusY);
/* 46 */     float eccentricity = (float)Math.sqrt((1.0F - a * a / b * b));
/* 47 */     sides = (int)(sides + sides * eccentricity * this.sideMultiplier / 16.0F);
/* 48 */     return MathUtils.clamp(sides, this.minimumSides, this.maximumSides);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getMinimumSides() {
/* 56 */     return this.minimumSides;
/*    */   }
/*    */   
/*    */   public void setMinimumSides(int minimumSides) {
/* 60 */     this.minimumSides = minimumSides;
/*    */   }
/*    */   
/*    */   public int getMaximumSides() {
/* 64 */     return this.maximumSides;
/*    */   }
/*    */   
/*    */   public void setMaximumSides(int maximumSides) {
/* 68 */     this.maximumSides = maximumSides;
/*    */   }
/*    */   
/*    */   public float getSideMultiplier() {
/* 72 */     return this.sideMultiplier;
/*    */   }
/*    */   
/*    */   public void setSideMultiplier(float sideMultiplier) {
/* 76 */     this.sideMultiplier = sideMultiplier;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\DefaultSideEstimator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */