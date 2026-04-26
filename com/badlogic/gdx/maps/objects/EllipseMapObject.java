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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\objects\EllipseMapObject.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */