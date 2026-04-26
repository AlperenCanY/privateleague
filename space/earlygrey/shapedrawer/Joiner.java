/*    */ package space.earlygrey.shapedrawer;
/*    */ 
/*    */ import com.badlogic.gdx.math.Vector;
/*    */ import com.badlogic.gdx.math.Vector2;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class Joiner
/*    */ {
/* 14 */   static final Vector2 AB = new Vector2(), BC = new Vector2(), v = new Vector2();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static float preparePointyJoin(Vector2 A, Vector2 B, Vector2 C, Vector2 D, Vector2 E, float halfLineWidth) {
/* 24 */     AB.set(B).sub(A);
/* 25 */     BC.set(C).sub(B);
/* 26 */     float angle = ShapeUtils.angleRad(AB, BC);
/* 27 */     if (ShapeUtils.epsilonEquals(angle, 0.0F) || ShapeUtils.epsilonEquals(angle, 6.2831855F)) {
/* 28 */       prepareStraightJoin(B, D, E, halfLineWidth);
/* 29 */       return angle;
/*    */     } 
/* 31 */     float len = (float)(halfLineWidth / Math.sin(angle));
/* 32 */     boolean bendsLeft = (angle < 0.0F);
/* 33 */     AB.setLength(len);
/* 34 */     BC.setLength(len);
/* 35 */     Vector2 vector21 = bendsLeft ? D : E;
/* 36 */     Vector2 vector22 = bendsLeft ? E : D;
/* 37 */     vector21.set((Vector)B).sub((Vector)AB).add((Vector)BC);
/* 38 */     vector22.set((Vector)B).add((Vector)AB).sub((Vector)BC);
/* 39 */     return angle;
/*    */   }
/*    */   
/*    */   static boolean prepareSmoothJoin(Vector2 A, Vector2 B, Vector2 C, Vector2 D, Vector2 E, float halfLineWidth, boolean startOfEdge) {
/* 43 */     AB.set(B).sub(A);
/* 44 */     BC.set(C).sub(B);
/* 45 */     float angle = ShapeUtils.angleRad(AB, BC);
/* 46 */     if (ShapeUtils.epsilonEquals(angle, 0.0F) || ShapeUtils.epsilonEquals(angle, 6.2831855F)) {
/* 47 */       prepareStraightJoin(B, D, E, halfLineWidth);
/* 48 */       return true;
/*    */     } 
/* 50 */     float len = (float)(halfLineWidth / Math.sin(angle));
/* 51 */     AB.setLength(len);
/* 52 */     BC.setLength(len);
/* 53 */     boolean bendsLeft = (angle < 0.0F);
/* 54 */     Vector2 vector21 = bendsLeft ? D : E;
/* 55 */     Vector2 vector22 = bendsLeft ? E : D;
/* 56 */     vector21.set((Vector)B).sub((Vector)AB).add((Vector)BC);
/*    */     
/* 58 */     Vector2 edgeDirection = startOfEdge ? BC : AB;
/*    */     
/* 60 */     if (bendsLeft) {
/* 61 */       v.set(edgeDirection.y, -edgeDirection.x);
/*    */     } else {
/* 63 */       v.set(-edgeDirection.y, edgeDirection.x);
/*    */     } 
/* 65 */     v.setLength(halfLineWidth);
/* 66 */     vector22.set((Vector)B).add((Vector)v);
/* 67 */     return bendsLeft;
/*    */   }
/*    */   
/*    */   static void prepareStraightJoin(Vector2 B, Vector2 D, Vector2 E, float halfLineWidth) {
/* 71 */     AB.setLength(halfLineWidth);
/* 72 */     D.set(-AB.y, AB.x).add(B);
/* 73 */     E.set(AB.y, -AB.x).add(B);
/*    */   }
/*    */   
/*    */   static void prepareFlatEndpoint(float pathPointX, float pathPointY, float endPointX, float endPointY, Vector2 D, Vector2 E, float halfLineWidth) {
/* 77 */     v.set(endPointX, endPointY).sub(pathPointX, pathPointY).setLength(halfLineWidth);
/* 78 */     D.set(v.y, -v.x).add(endPointX, endPointY);
/* 79 */     E.set(-v.y, v.x).add(endPointX, endPointY);
/*    */   }
/*    */   
/*    */   static void prepareFlatEndpoint(Vector2 pathPoint, Vector2 endPoint, Vector2 D, Vector2 E, float halfLineWidth) {
/* 83 */     prepareFlatEndpoint(pathPoint.x, pathPoint.y, endPoint.x, endPoint.y, D, E, halfLineWidth);
/*    */   }
/*    */   
/*    */   static void prepareRadialEndpoint(Vector2 A, Vector2 D, Vector2 E, float halfLineWidth) {
/* 87 */     v.set(A).setLength(halfLineWidth);
/* 88 */     D.set(A).sub(v);
/* 89 */     E.set(A).add(v);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\space\earlygrey\shapedrawer\Joiner.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */