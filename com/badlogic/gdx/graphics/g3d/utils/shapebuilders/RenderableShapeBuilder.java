/*     */ package com.badlogic.gdx.graphics.g3d.utils.shapebuilders;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Mesh;
/*     */ import com.badlogic.gdx.graphics.g3d.Renderable;
/*     */ import com.badlogic.gdx.graphics.g3d.RenderableProvider;
/*     */ import com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.FlushablePool;
/*     */ import com.badlogic.gdx.utils.Pool;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RenderableShapeBuilder
/*     */   extends BaseShapeBuilder
/*     */ {
/*     */   private static short[] indices;
/*     */   private static float[] vertices;
/*     */   
/*     */   private static class RenderablePool
/*     */     extends FlushablePool<Renderable>
/*     */   {
/*     */     protected Renderable newObject() {
/*  39 */       return new Renderable();
/*     */     }
/*     */ 
/*     */     
/*     */     public Renderable obtain() {
/*  44 */       Renderable renderable = (Renderable)super.obtain();
/*  45 */       renderable.environment = null;
/*  46 */       renderable.material = null;
/*  47 */       renderable.meshPart.set("", null, 0, 0, 0);
/*  48 */       renderable.shader = null;
/*  49 */       renderable.userData = null;
/*  50 */       return renderable;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*  56 */   private static final RenderablePool renderablesPool = new RenderablePool();
/*  57 */   private static final Array<Renderable> renderables = new Array();
/*     */ 
/*     */   
/*     */   private static final int FLOAT_BYTES = 4;
/*     */ 
/*     */ 
/*     */   
/*     */   public static void buildNormals(MeshPartBuilder builder, RenderableProvider renderableProvider, float vectorSize) {
/*  65 */     buildNormals(builder, renderableProvider, vectorSize, tmpColor0.set(0.0F, 0.0F, 1.0F, 1.0F), tmpColor1.set(1.0F, 0.0F, 0.0F, 1.0F), tmpColor2
/*  66 */         .set(0.0F, 1.0F, 0.0F, 1.0F));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void buildNormals(MeshPartBuilder builder, RenderableProvider renderableProvider, float vectorSize, Color normalColor, Color tangentColor, Color binormalColor) {
/*  79 */     renderableProvider.getRenderables(renderables, (Pool)renderablesPool);
/*     */     
/*  81 */     for (Array.ArrayIterator<Renderable> arrayIterator = renderables.iterator(); arrayIterator.hasNext(); ) { Renderable renderable = arrayIterator.next();
/*  82 */       buildNormals(builder, renderable, vectorSize, normalColor, tangentColor, binormalColor); }
/*     */ 
/*     */     
/*  85 */     renderablesPool.flush();
/*  86 */     renderables.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void buildNormals(MeshPartBuilder builder, Renderable renderable, float vectorSize, Color normalColor, Color tangentColor, Color binormalColor) {
/*  98 */     Mesh mesh = renderable.meshPart.mesh;
/*     */ 
/*     */     
/* 101 */     int positionOffset = -1;
/* 102 */     if (mesh.getVertexAttribute(1) != null) {
/* 103 */       positionOffset = (mesh.getVertexAttribute(1)).offset / 4;
/*     */     }
/*     */     
/* 106 */     int normalOffset = -1;
/* 107 */     if (mesh.getVertexAttribute(8) != null) {
/* 108 */       normalOffset = (mesh.getVertexAttribute(8)).offset / 4;
/*     */     }
/*     */     
/* 111 */     int tangentOffset = -1;
/* 112 */     if (mesh.getVertexAttribute(128) != null) {
/* 113 */       tangentOffset = (mesh.getVertexAttribute(128)).offset / 4;
/*     */     }
/*     */     
/* 116 */     int binormalOffset = -1;
/* 117 */     if (mesh.getVertexAttribute(256) != null) {
/* 118 */       binormalOffset = (mesh.getVertexAttribute(256)).offset / 4;
/*     */     }
/* 120 */     int attributesSize = mesh.getVertexSize() / 4;
/* 121 */     int verticesOffset = 0;
/* 122 */     int verticesQuantity = 0;
/*     */     
/* 124 */     if (mesh.getNumIndices() > 0) {
/*     */       
/* 126 */       ensureIndicesCapacity(mesh.getNumIndices());
/* 127 */       mesh.getIndices(renderable.meshPart.offset, renderable.meshPart.size, indices, 0);
/*     */       
/* 129 */       short minVertice = minVerticeInIndices();
/* 130 */       short maxVertice = maxVerticeInIndices();
/*     */       
/* 132 */       verticesOffset = minVertice;
/* 133 */       verticesQuantity = maxVertice - minVertice;
/*     */     } else {
/* 135 */       verticesOffset = renderable.meshPart.offset;
/* 136 */       verticesQuantity = renderable.meshPart.size;
/*     */     } 
/*     */     
/* 139 */     ensureVerticesCapacity(verticesQuantity * attributesSize);
/* 140 */     mesh.getVertices(verticesOffset * attributesSize, verticesQuantity * attributesSize, vertices, 0);
/*     */     
/* 142 */     for (int i = verticesOffset; i < verticesQuantity; i++) {
/* 143 */       int id = i * attributesSize;
/*     */ 
/*     */       
/* 146 */       tmpV0.set(vertices[id + positionOffset], vertices[id + positionOffset + 1], vertices[id + positionOffset + 2]);
/*     */ 
/*     */       
/* 149 */       if (normalOffset != -1) {
/* 150 */         tmpV1.set(vertices[id + normalOffset], vertices[id + normalOffset + 1], vertices[id + normalOffset + 2]);
/* 151 */         tmpV2.set(tmpV0).add(tmpV1.scl(vectorSize));
/*     */       } 
/*     */       
/* 154 */       if (tangentOffset != -1) {
/* 155 */         tmpV3.set(vertices[id + tangentOffset], vertices[id + tangentOffset + 1], vertices[id + tangentOffset + 2]);
/* 156 */         tmpV4.set(tmpV0).add(tmpV3.scl(vectorSize));
/*     */       } 
/*     */       
/* 159 */       if (binormalOffset != -1) {
/* 160 */         tmpV5.set(vertices[id + binormalOffset], vertices[id + binormalOffset + 1], vertices[id + binormalOffset + 2]);
/* 161 */         tmpV6.set(tmpV0).add(tmpV5.scl(vectorSize));
/*     */       } 
/*     */ 
/*     */       
/* 165 */       tmpV0.mul(renderable.worldTransform);
/* 166 */       tmpV2.mul(renderable.worldTransform);
/* 167 */       tmpV4.mul(renderable.worldTransform);
/* 168 */       tmpV6.mul(renderable.worldTransform);
/*     */ 
/*     */       
/* 171 */       if (normalOffset != -1) {
/* 172 */         builder.setColor(normalColor);
/* 173 */         builder.line(tmpV0, tmpV2);
/*     */       } 
/*     */       
/* 176 */       if (tangentOffset != -1) {
/* 177 */         builder.setColor(tangentColor);
/* 178 */         builder.line(tmpV0, tmpV4);
/*     */       } 
/*     */       
/* 181 */       if (binormalOffset != -1) {
/* 182 */         builder.setColor(binormalColor);
/* 183 */         builder.line(tmpV0, tmpV6);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void ensureVerticesCapacity(int capacity) {
/* 189 */     if (vertices == null || vertices.length < capacity) vertices = new float[capacity]; 
/*     */   }
/*     */   
/*     */   private static void ensureIndicesCapacity(int capacity) {
/* 193 */     if (indices == null || indices.length < capacity) indices = new short[capacity]; 
/*     */   }
/*     */   
/*     */   private static short minVerticeInIndices() {
/* 197 */     short min = Short.MAX_VALUE;
/* 198 */     for (int i = 0; i < indices.length; i++) {
/* 199 */       if (indices[i] < min) min = indices[i]; 
/* 200 */     }  return min;
/*     */   }
/*     */   
/*     */   private static short maxVerticeInIndices() {
/* 204 */     short max = Short.MIN_VALUE;
/* 205 */     for (int i = 0; i < indices.length; i++) {
/* 206 */       if (indices[i] > max) max = indices[i]; 
/* 207 */     }  return max;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3\\utils\shapebuilders\RenderableShapeBuilder.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */