/*    */ package com.badlogic.gdx.maps;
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
/*    */ public class MapGroupLayer
/*    */   extends MapLayer
/*    */ {
/* 22 */   private MapLayers layers = new MapLayers();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapLayers getLayers() {
/* 29 */     return this.layers;
/*    */   }
/*    */ 
/*    */   
/*    */   public void invalidateRenderOffset() {
/* 34 */     super.invalidateRenderOffset();
/* 35 */     for (int i = 0; i < this.layers.size(); i++) {
/* 36 */       MapLayer child = this.layers.get(i);
/* 37 */       child.invalidateRenderOffset();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\maps\MapGroupLayer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */