/*    */ package com.badlogic.gdx.graphics.g2d;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PolygonRegion
/*    */ {
/*    */   final float[] textureCoords;
/*    */   final float[] vertices;
/*    */   final short[] triangles;
/*    */   final TextureRegion region;
/*    */   
/*    */   public PolygonRegion(TextureRegion region, float[] vertices, short[] triangles) {
/* 34 */     this.region = region;
/* 35 */     this.vertices = vertices;
/* 36 */     this.triangles = triangles;
/*    */     
/* 38 */     float[] textureCoords = this.textureCoords = new float[vertices.length];
/* 39 */     float u = region.u, v = region.v;
/* 40 */     float uvWidth = region.u2 - u;
/* 41 */     float uvHeight = region.v2 - v;
/* 42 */     int width = region.regionWidth;
/* 43 */     int height = region.regionHeight;
/* 44 */     for (int i = 0, n = vertices.length; i < n; i += 2) {
/* 45 */       textureCoords[i] = u + uvWidth * vertices[i] / width;
/* 46 */       textureCoords[i + 1] = v + uvHeight * (1.0F - vertices[i + 1] / height);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public float[] getVertices() {
/* 52 */     return this.vertices;
/*    */   }
/*    */   
/*    */   public short[] getTriangles() {
/* 56 */     return this.triangles;
/*    */   }
/*    */   
/*    */   public float[] getTextureCoords() {
/* 60 */     return this.textureCoords;
/*    */   }
/*    */   
/*    */   public TextureRegion getRegion() {
/* 64 */     return this.region;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\PolygonRegion.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */