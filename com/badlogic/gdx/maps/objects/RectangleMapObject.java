/*    */ package com.badlogic.gdx.maps.objects;
/*    */ 
/*    */ import com.badlogic.gdx.maps.MapObject;
/*    */ import com.badlogic.gdx.math.Rectangle;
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
/*    */ public class RectangleMapObject
/*    */   extends MapObject
/*    */ {
/*    */   private Rectangle rectangle;
/*    */   
/*    */   public Rectangle getRectangle() {
/* 29 */     return this.rectangle;
/*    */   }
/*    */ 
/*    */   
/*    */   public RectangleMapObject() {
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
/*    */   public RectangleMapObject(float x, float y, float width, float height) {
/* 45 */     this.rectangle = new Rectangle(x, y, width, height);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\com\badlogic\gdx\maps\objects\RectangleMapObject.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */