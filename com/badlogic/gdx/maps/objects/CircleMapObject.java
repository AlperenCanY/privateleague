/*    */ package com.badlogic.gdx.maps.objects;
/*    */ 
/*    */ import com.badlogic.gdx.maps.MapObject;
/*    */ import com.badlogic.gdx.math.Circle;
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
/*    */ public class CircleMapObject
/*    */   extends MapObject
/*    */ {
/*    */   private Circle circle;
/*    */   
/*    */   public Circle getCircle() {
/* 29 */     return this.circle;
/*    */   }
/*    */ 
/*    */   
/*    */   public CircleMapObject() {
/* 34 */     this(0.0F, 0.0F, 1.0F);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CircleMapObject(float x, float y, float radius) {
/* 44 */     this.circle = new Circle(x, y, radius);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\objects\CircleMapObject.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */