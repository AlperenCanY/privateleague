/*    */ package com.badlogic.gdx.maps.objects;
/*    */ 
/*    */ import com.badlogic.gdx.maps.MapObject;
/*    */ import com.badlogic.gdx.math.Ellipse;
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
/*    */ public class EllipseMapObject
/*    */   extends MapObject
/*    */ {
/*    */   private Ellipse ellipse;
/*    */   
/*    */   public Ellipse getEllipse() {
/* 29 */     return this.ellipse;
/*    */   }
/*    */ 
/*    */   
/*    */   public EllipseMapObject() {
/* 34 */     this(0.0F, 0.0F, 1.0F, 1.0F);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public EllipseMapObject(float x, float y, float width, float height) {
/* 45 */     this.ellipse = new Ellipse(x, y, width, height);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gdx\maps\objects\EllipseMapObject.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */