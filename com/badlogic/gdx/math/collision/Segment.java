/*    */ package com.badlogic.gdx.math.collision;
/*    */ 
/*    */ import com.badlogic.gdx.math.Vector3;
/*    */ import java.io.Serializable;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Segment
/*    */   implements Serializable
/*    */ {
/*    */   private static final long serialVersionUID = 2739667069736519602L;
/* 30 */   public final Vector3 a = new Vector3();
/*    */ 
/*    */   
/* 33 */   public final Vector3 b = new Vector3();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Segment(Vector3 a, Vector3 b) {
/* 40 */     this.a.set(a);
/* 41 */     this.b.set(b);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Segment(float aX, float aY, float aZ, float bX, float bY, float bZ) {
/* 52 */     this.a.set(aX, aY, aZ);
/* 53 */     this.b.set(bX, bY, bZ);
/*    */   }
/*    */   
/*    */   public float len() {
/* 57 */     return this.a.dst(this.b);
/*    */   }
/*    */   
/*    */   public float len2() {
/* 61 */     return this.a.dst2(this.b);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 66 */     if (o == this) return true; 
/* 67 */     if (o == null || o.getClass() != getClass()) return false; 
/* 68 */     Segment s = (Segment)o;
/* 69 */     return (this.a.equals(s.a) && this.b.equals(s.b));
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 74 */     int prime = 71;
/* 75 */     int result = 1;
/* 76 */     result = 71 * result + this.a.hashCode();
/* 77 */     result = 71 * result + this.b.hashCode();
/* 78 */     return result;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\math\collision\Segment.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */