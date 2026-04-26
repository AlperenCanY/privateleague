/*     */ package com.badlogic.gdx.graphics.g3d.utils;public interface MeshPartBuilder { MeshPart getMeshPart();
/*     */   int getPrimitiveType();
/*     */   VertexAttributes getAttributes();
/*     */   void setColor(Color paramColor);
/*     */   void setColor(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */   void setUVRange(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */   void setUVRange(TextureRegion paramTextureRegion);
/*     */   Matrix4 getVertexTransform(Matrix4 paramMatrix4);
/*     */   void setVertexTransform(Matrix4 paramMatrix4);
/*     */   boolean isVertexTransformationEnabled();
/*     */   void setVertexTransformationEnabled(boolean paramBoolean);
/*     */   
/*     */   void ensureVertices(int paramInt);
/*     */   
/*     */   void ensureIndices(int paramInt);
/*     */   
/*     */   void ensureCapacity(int paramInt1, int paramInt2);
/*     */   
/*     */   void ensureTriangleIndices(int paramInt);
/*     */   
/*     */   void ensureRectangleIndices(int paramInt);
/*     */   
/*     */   short vertex(float... paramVarArgs);
/*     */   
/*     */   short vertex(Vector3 paramVector31, Vector3 paramVector32, Color paramColor, Vector2 paramVector2);
/*     */   
/*     */   short vertex(VertexInfo paramVertexInfo);
/*     */   
/*     */   short lastIndex();
/*     */   
/*     */   void index(short paramShort);
/*     */   
/*     */   void index(short paramShort1, short paramShort2);
/*     */   
/*     */   void index(short paramShort1, short paramShort2, short paramShort3);
/*     */   
/*     */   void index(short paramShort1, short paramShort2, short paramShort3, short paramShort4);
/*     */   
/*     */   void index(short paramShort1, short paramShort2, short paramShort3, short paramShort4, short paramShort5, short paramShort6);
/*     */   
/*     */   void index(short paramShort1, short paramShort2, short paramShort3, short paramShort4, short paramShort5, short paramShort6, short paramShort7, short paramShort8);
/*     */   
/*     */   void line(short paramShort1, short paramShort2);
/*     */   
/*     */   void line(VertexInfo paramVertexInfo1, VertexInfo paramVertexInfo2);
/*     */   
/*     */   void line(Vector3 paramVector31, Vector3 paramVector32);
/*     */   
/*     */   void line(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6);
/*     */   
/*     */   void line(Vector3 paramVector31, Color paramColor1, Vector3 paramVector32, Color paramColor2);
/*     */   
/*     */   void triangle(short paramShort1, short paramShort2, short paramShort3);
/*     */   
/*     */   void triangle(VertexInfo paramVertexInfo1, VertexInfo paramVertexInfo2, VertexInfo paramVertexInfo3);
/*     */   
/*     */   void triangle(Vector3 paramVector31, Vector3 paramVector32, Vector3 paramVector33);
/*     */   
/*     */   void triangle(Vector3 paramVector31, Color paramColor1, Vector3 paramVector32, Color paramColor2, Vector3 paramVector33, Color paramColor3);
/*     */   
/*     */   void rect(short paramShort1, short paramShort2, short paramShort3, short paramShort4);
/*     */   
/*     */   void rect(VertexInfo paramVertexInfo1, VertexInfo paramVertexInfo2, VertexInfo paramVertexInfo3, VertexInfo paramVertexInfo4);
/*     */   
/*     */   void rect(Vector3 paramVector31, Vector3 paramVector32, Vector3 paramVector33, Vector3 paramVector34, Vector3 paramVector35);
/*     */   
/*     */   void rect(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13, float paramFloat14, float paramFloat15);
/*     */   
/*     */   void addMesh(Mesh paramMesh);
/*     */   
/*     */   void addMesh(MeshPart paramMeshPart);
/*     */   
/*     */   void addMesh(Mesh paramMesh, int paramInt1, int paramInt2);
/*     */   
/*     */   void addMesh(float[] paramArrayOffloat, short[] paramArrayOfshort);
/*     */   
/*     */   void addMesh(float[] paramArrayOffloat, short[] paramArrayOfshort, int paramInt1, int paramInt2);
/*     */   
/*     */   @Deprecated
/*     */   void patch(VertexInfo paramVertexInfo1, VertexInfo paramVertexInfo2, VertexInfo paramVertexInfo3, VertexInfo paramVertexInfo4, int paramInt1, int paramInt2);
/*     */   
/*     */   @Deprecated
/*     */   void patch(Vector3 paramVector31, Vector3 paramVector32, Vector3 paramVector33, Vector3 paramVector34, Vector3 paramVector35, int paramInt1, int paramInt2);
/*     */   
/*     */   @Deprecated
/*     */   void patch(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13, float paramFloat14, float paramFloat15, int paramInt1, int paramInt2);
/*     */   
/*     */   @Deprecated
/*     */   void box(VertexInfo paramVertexInfo1, VertexInfo paramVertexInfo2, VertexInfo paramVertexInfo3, VertexInfo paramVertexInfo4, VertexInfo paramVertexInfo5, VertexInfo paramVertexInfo6, VertexInfo paramVertexInfo7, VertexInfo paramVertexInfo8);
/*     */   
/*     */   @Deprecated
/*     */   void box(Vector3 paramVector31, Vector3 paramVector32, Vector3 paramVector33, Vector3 paramVector34, Vector3 paramVector35, Vector3 paramVector36, Vector3 paramVector37, Vector3 paramVector38);
/*     */   
/*     */   @Deprecated
/*     */   void box(Matrix4 paramMatrix4);
/*     */   
/*     */   @Deprecated
/*     */   void box(float paramFloat1, float paramFloat2, float paramFloat3);
/*     */   
/*     */   @Deprecated
/*     */   void box(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6);
/*     */   
/*     */   @Deprecated
/*     */   void circle(float paramFloat1, int paramInt, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7);
/*     */   
/*     */   @Deprecated
/*     */   void circle(float paramFloat, int paramInt, Vector3 paramVector31, Vector3 paramVector32);
/*     */   
/*     */   @Deprecated
/*     */   void circle(float paramFloat, int paramInt, Vector3 paramVector31, Vector3 paramVector32, Vector3 paramVector33, Vector3 paramVector34);
/*     */   
/*     */   @Deprecated
/*     */   void circle(float paramFloat1, int paramInt, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13);
/*     */   
/*     */   @Deprecated
/*     */   void circle(float paramFloat1, int paramInt, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9);
/*     */   
/*     */   @Deprecated
/*     */   void circle(float paramFloat1, int paramInt, Vector3 paramVector31, Vector3 paramVector32, float paramFloat2, float paramFloat3);
/*     */   
/*     */   @Deprecated
/*     */   void circle(float paramFloat1, int paramInt, Vector3 paramVector31, Vector3 paramVector32, Vector3 paramVector33, Vector3 paramVector34, float paramFloat2, float paramFloat3);
/*     */   
/*     */   @Deprecated
/*     */   void circle(float paramFloat1, int paramInt, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13, float paramFloat14, float paramFloat15);
/*     */   
/*     */   @Deprecated
/*     */   void ellipse(float paramFloat1, float paramFloat2, int paramInt, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8);
/*     */   
/*     */   @Deprecated
/*     */   void ellipse(float paramFloat1, float paramFloat2, int paramInt, Vector3 paramVector31, Vector3 paramVector32);
/*     */   
/*     */   @Deprecated
/*     */   void ellipse(float paramFloat1, float paramFloat2, int paramInt, Vector3 paramVector31, Vector3 paramVector32, Vector3 paramVector33, Vector3 paramVector34);
/*     */   
/*     */   @Deprecated
/*     */   void ellipse(float paramFloat1, float paramFloat2, int paramInt, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13, float paramFloat14);
/*     */   
/*     */   @Deprecated
/*     */   void ellipse(float paramFloat1, float paramFloat2, int paramInt, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10);
/*     */   
/*     */   @Deprecated
/*     */   void ellipse(float paramFloat1, float paramFloat2, int paramInt, Vector3 paramVector31, Vector3 paramVector32, float paramFloat3, float paramFloat4);
/*     */   
/*     */   @Deprecated
/*     */   void ellipse(float paramFloat1, float paramFloat2, int paramInt, Vector3 paramVector31, Vector3 paramVector32, Vector3 paramVector33, Vector3 paramVector34, float paramFloat3, float paramFloat4);
/*     */   
/*     */   @Deprecated
/*     */   void ellipse(float paramFloat1, float paramFloat2, int paramInt, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13, float paramFloat14, float paramFloat15, float paramFloat16);
/*     */   
/*     */   @Deprecated
/*     */   void ellipse(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12, float paramFloat13, float paramFloat14, float paramFloat15, float paramFloat16, float paramFloat17, float paramFloat18);
/*     */   
/*     */   @Deprecated
/*     */   void ellipse(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11, float paramFloat12);
/*     */   
/*     */   @Deprecated
/*     */   void ellipse(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10);
/*     */   
/*     */   @Deprecated
/*     */   void ellipse(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, int paramInt, Vector3 paramVector31, Vector3 paramVector32);
/*     */   
/*     */   @Deprecated
/*     */   void cylinder(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt);
/*     */   
/*     */   @Deprecated
/*     */   void cylinder(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt, float paramFloat4, float paramFloat5);
/*     */   
/*     */   @Deprecated
/*     */   void cylinder(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt, float paramFloat4, float paramFloat5, boolean paramBoolean);
/*     */   
/*     */   @Deprecated
/*     */   void cone(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt);
/*     */   
/*     */   @Deprecated
/*     */   void cone(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt, float paramFloat4, float paramFloat5);
/*     */   
/*     */   @Deprecated
/*     */   void sphere(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt1, int paramInt2);
/*     */   
/*     */   @Deprecated
/*     */   void sphere(Matrix4 paramMatrix4, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt1, int paramInt2);
/*     */   
/*     */   @Deprecated
/*     */   void sphere(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt1, int paramInt2, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7);
/*     */   
/*     */   @Deprecated
/*     */   void sphere(Matrix4 paramMatrix4, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt1, int paramInt2, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7);
/*     */   
/*     */   @Deprecated
/*     */   void capsule(float paramFloat1, float paramFloat2, int paramInt);
/*     */   
/*     */   @Deprecated
/*     */   void arrow(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, int paramInt);
/*     */   
/* 196 */   public static class VertexInfo implements Pool.Poolable { public final Vector3 position = new Vector3();
/*     */     public boolean hasPosition;
/* 198 */     public final Vector3 normal = new Vector3(0.0F, 1.0F, 0.0F);
/*     */     public boolean hasNormal;
/* 200 */     public final Color color = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     public boolean hasColor;
/* 202 */     public final Vector2 uv = new Vector2();
/*     */     
/*     */     public boolean hasUV;
/*     */     
/*     */     public void reset() {
/* 207 */       this.position.set(0.0F, 0.0F, 0.0F);
/* 208 */       this.normal.set(0.0F, 1.0F, 0.0F);
/* 209 */       this.color.set(1.0F, 1.0F, 1.0F, 1.0F);
/* 210 */       this.uv.set(0.0F, 0.0F);
/*     */     }
/*     */     
/*     */     public VertexInfo set(Vector3 pos, Vector3 nor, Color col, Vector2 uv) {
/* 214 */       reset();
/* 215 */       this.hasPosition = (pos != null);
/* 216 */       if (this.hasPosition) this.position.set(pos); 
/* 217 */       this.hasNormal = (nor != null);
/* 218 */       if (this.hasNormal) this.normal.set(nor); 
/* 219 */       this.hasColor = (col != null);
/* 220 */       if (this.hasColor) this.color.set(col); 
/* 221 */       this.hasUV = (uv != null);
/* 222 */       if (this.hasUV) this.uv.set(uv); 
/* 223 */       return this;
/*     */     }
/*     */     
/*     */     public VertexInfo set(VertexInfo other) {
/* 227 */       if (other == null) return set(null, null, null, null); 
/* 228 */       this.hasPosition = other.hasPosition;
/* 229 */       this.position.set(other.position);
/* 230 */       this.hasNormal = other.hasNormal;
/* 231 */       this.normal.set(other.normal);
/* 232 */       this.hasColor = other.hasColor;
/* 233 */       this.color.set(other.color);
/* 234 */       this.hasUV = other.hasUV;
/* 235 */       this.uv.set(other.uv);
/* 236 */       return this;
/*     */     }
/*     */     
/*     */     public VertexInfo setPos(float x, float y, float z) {
/* 240 */       this.position.set(x, y, z);
/* 241 */       this.hasPosition = true;
/* 242 */       return this;
/*     */     }
/*     */     
/*     */     public VertexInfo setPos(Vector3 pos) {
/* 246 */       this.hasPosition = (pos != null);
/* 247 */       if (this.hasPosition) this.position.set(pos); 
/* 248 */       return this;
/*     */     }
/*     */     
/*     */     public VertexInfo setNor(float x, float y, float z) {
/* 252 */       this.normal.set(x, y, z);
/* 253 */       this.hasNormal = true;
/* 254 */       return this;
/*     */     }
/*     */     
/*     */     public VertexInfo setNor(Vector3 nor) {
/* 258 */       this.hasNormal = (nor != null);
/* 259 */       if (this.hasNormal) this.normal.set(nor); 
/* 260 */       return this;
/*     */     }
/*     */     
/*     */     public VertexInfo setCol(float r, float g, float b, float a) {
/* 264 */       this.color.set(r, g, b, a);
/* 265 */       this.hasColor = true;
/* 266 */       return this;
/*     */     }
/*     */     
/*     */     public VertexInfo setCol(Color col) {
/* 270 */       this.hasColor = (col != null);
/* 271 */       if (this.hasColor) this.color.set(col); 
/* 272 */       return this;
/*     */     }
/*     */     
/*     */     public VertexInfo setUV(float u, float v) {
/* 276 */       this.uv.set(u, v);
/* 277 */       this.hasUV = true;
/* 278 */       return this;
/*     */     }
/*     */     
/*     */     public VertexInfo setUV(Vector2 uv) {
/* 282 */       this.hasUV = (uv != null);
/* 283 */       if (this.hasUV) this.uv.set(uv); 
/* 284 */       return this;
/*     */     }
/*     */     
/*     */     public VertexInfo lerp(VertexInfo target, float alpha) {
/* 288 */       if (this.hasPosition && target.hasPosition) this.position.lerp(target.position, alpha); 
/* 289 */       if (this.hasNormal && target.hasNormal) this.normal.lerp(target.normal, alpha); 
/* 290 */       if (this.hasColor && target.hasColor) this.color.lerp(target.color, alpha); 
/* 291 */       if (this.hasUV && target.hasUV) this.uv.lerp(target.uv, alpha); 
/* 292 */       return this;
/*     */     } }
/*     */    }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3\\utils\MeshPartBuilder.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */