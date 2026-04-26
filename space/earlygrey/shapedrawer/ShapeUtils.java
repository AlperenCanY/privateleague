/*    */ package space.earlygrey.shapedrawer;
/*    */ 
/*    */ import com.badlogic.gdx.math.Vector2;
/*    */ 
/*    */ 
/*    */ public class ShapeUtils
/*    */ {
/*    */   public static final float EPSILON = 0.001F;
/*    */   public static final float PI = 3.1415927F;
/*    */   public static final float PI2 = 6.2831855F;
/*    */   public static final float PI_2 = 1.5707964F;
/*    */   public static final float PI_4 = 0.7853982F;
/* 13 */   public static final float SQRT2 = (float)Math.sqrt(2.0D);
/* 14 */   public static final float SQRT3 = (float)Math.sqrt(3.0D);
/*    */ 
/*    */ 
/*    */   
/*    */   public static class ConstantLineWidth
/*    */     implements LineWidthFunction
/*    */   {
/*    */     float width;
/*    */ 
/*    */ 
/*    */     
/*    */     public float getWidth(int i, float t) {
/* 26 */       return this.width;
/*    */     }
/*    */     
/*    */     public ConstantLineWidth width(float width) {
/* 30 */       this.width = width;
/* 31 */       return this;
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static float snap(float a, float pixelSize, float halfPixelSize) {
/* 38 */     return Math.round(a / pixelSize) * pixelSize + halfPixelSize;
/*    */   }
/*    */   
/*    */   public static boolean epsilonEquals(float a, float b) {
/* 42 */     return (Math.abs(a - b) < 0.001F);
/*    */   }
/*    */   
/*    */   public static float normaliseAngleToPositive(float angle) {
/* 46 */     angle %= 6.2831855F;
/* 47 */     angle = (angle + 6.2831855F) % 6.2831855F;
/* 48 */     return angle;
/*    */   }
/*    */   
/*    */   public static float floor(float x, float interval) {
/* 52 */     return (float)(Math.floor((x / interval)) * interval);
/*    */   }
/*    */   
/*    */   public static float ceil(float x, float interval) {
/* 56 */     return (float)(Math.ceil((x / interval)) * interval);
/*    */   }
/*    */   
/*    */   public static float angleRad(Vector2 v, Vector2 reference) {
/* 60 */     return (float)Math.atan2((reference.x * v.y - reference.y * v.x), (v.x * reference.x + v.y * reference.y));
/*    */   }
/*    */   
/*    */   static float pathLength(float[] path) {
/* 64 */     if (path.length < 4) return 0.0F; 
/* 65 */     float l = 0.0F;
/* 66 */     for (int i = 0; i < path.length - 4; i += 2) {
/* 67 */       l += Vector2.dst(path[i], path[i + 1], path[i + 2], path[i + 3]);
/*    */     }
/* 69 */     return l;
/*    */   }
/*    */   
/*    */   public static interface LineWidthFunction {
/*    */     float getWidth(int param1Int, float param1Float);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\ShapeUtils.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */