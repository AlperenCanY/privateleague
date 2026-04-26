/*     */ package com.badlogic.gdx.graphics.g3d.particles.batches;
/*     */ 
/*     */ import com.badlogic.gdx.assets.AssetManager;
/*     */ import com.badlogic.gdx.graphics.GLTexture;
/*     */ import com.badlogic.gdx.graphics.Mesh;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.VertexAttribute;
/*     */ import com.badlogic.gdx.graphics.VertexAttributes;
/*     */ import com.badlogic.gdx.graphics.g3d.Attribute;
/*     */ import com.badlogic.gdx.graphics.g3d.Material;
/*     */ import com.badlogic.gdx.graphics.g3d.Renderable;
/*     */ import com.badlogic.gdx.graphics.g3d.Shader;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.BlendingAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.DepthTestAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.TextureAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.ParallelArray;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.ParticleShader;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.ResourceData;
/*     */ import com.badlogic.gdx.graphics.g3d.particles.renderers.BillboardControllerRenderData;
/*     */ import com.badlogic.gdx.graphics.g3d.shaders.DefaultShader;
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.math.Matrix3;
/*     */ import com.badlogic.gdx.math.Vector3;
/*     */ import com.badlogic.gdx.utils.Array;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BillboardParticleBatch
/*     */   extends BufferedParticleBatch<BillboardControllerRenderData>
/*     */ {
/*  50 */   protected static final Vector3 TMP_V1 = new Vector3(), TMP_V2 = new Vector3(), TMP_V3 = new Vector3(), TMP_V4 = new Vector3();
/*  51 */   protected static final Vector3 TMP_V5 = new Vector3(); protected static final Vector3 TMP_V6 = new Vector3();
/*  52 */   protected static final Matrix3 TMP_M3 = new Matrix3();
/*     */   protected static final int sizeAndRotationUsage = 512;
/*     */   protected static final int directionUsage = 1024;
/*  55 */   private static final VertexAttributes GPU_ATTRIBUTES = new VertexAttributes(new VertexAttribute[] { new VertexAttribute(1, 3, "a_position"), new VertexAttribute(16, 2, "a_texCoord0"), new VertexAttribute(2, 4, "a_color"), new VertexAttribute(512, 4, "a_sizeAndRotation") });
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
/*  66 */   private static final VertexAttributes CPU_ATTRIBUTES = new VertexAttributes(new VertexAttribute[] { new VertexAttribute(1, 3, "a_position"), new VertexAttribute(16, 2, "a_texCoord0"), new VertexAttribute(2, 4, "a_color") });
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  71 */   private static final int GPU_POSITION_OFFSET = (short)((GPU_ATTRIBUTES.findByUsage(1)).offset / 4);
/*  72 */   private static final int GPU_UV_OFFSET = (short)((GPU_ATTRIBUTES.findByUsage(16)).offset / 4);
/*  73 */   private static final int GPU_SIZE_ROTATION_OFFSET = (short)((GPU_ATTRIBUTES.findByUsage(512)).offset / 4);
/*  74 */   private static final int GPU_COLOR_OFFSET = (short)((GPU_ATTRIBUTES.findByUsage(2)).offset / 4);
/*  75 */   private static final int GPU_VERTEX_SIZE = GPU_ATTRIBUTES.vertexSize / 4;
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
/*  87 */   private static final int CPU_POSITION_OFFSET = (short)((CPU_ATTRIBUTES.findByUsage(1)).offset / 4);
/*  88 */   private static final int CPU_UV_OFFSET = (short)((CPU_ATTRIBUTES.findByUsage(16)).offset / 4);
/*  89 */   private static final int CPU_COLOR_OFFSET = (short)((CPU_ATTRIBUTES.findByUsage(2)).offset / 4);
/*  90 */   private static final int CPU_VERTEX_SIZE = CPU_ATTRIBUTES.vertexSize / 4;
/*     */   private static final int MAX_PARTICLES_PER_MESH = 8191;
/*     */   private static final int MAX_VERTICES_PER_MESH = 32764;
/*     */   private RenderablePool renderablePool;
/*     */   private Array<Renderable> renderables;
/*     */   private float[] vertices;
/*     */   private short[] indices;
/*     */   
/*     */   private class RenderablePool extends Pool<Renderable> { public Renderable newObject() {
/*  99 */       return BillboardParticleBatch.this.allocRenderable();
/*     */     } }
/*     */ 
/*     */   
/*     */   public static class Config
/*     */   {
/*     */     boolean useGPU;
/*     */     
/*     */     public Config(boolean useGPU, ParticleShader.AlignMode mode) {
/* 108 */       this.useGPU = useGPU;
/* 109 */       this.mode = mode;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     ParticleShader.AlignMode mode;
/*     */ 
/*     */     
/*     */     public Config() {}
/*     */   }
/*     */   
/* 120 */   private int currentVertexSize = 0;
/*     */   private VertexAttributes currentAttributes;
/*     */   protected boolean useGPU = false;
/* 123 */   protected ParticleShader.AlignMode mode = ParticleShader.AlignMode.Screen;
/*     */ 
/*     */   
/*     */   protected Texture texture;
/*     */ 
/*     */   
/*     */   protected BlendingAttribute blendingAttribute;
/*     */   
/*     */   protected DepthTestAttribute depthTestAttribute;
/*     */   
/*     */   Shader shader;
/*     */ 
/*     */   
/*     */   public BillboardParticleBatch(ParticleShader.AlignMode mode, boolean useGPU, int capacity, BlendingAttribute blendingAttribute, DepthTestAttribute depthTestAttribute) {
/* 137 */     super(BillboardControllerRenderData.class);
/* 138 */     this.renderables = new Array();
/* 139 */     this.renderablePool = new RenderablePool();
/* 140 */     this.blendingAttribute = blendingAttribute;
/* 141 */     this.depthTestAttribute = depthTestAttribute;
/*     */     
/* 143 */     if (this.blendingAttribute == null)
/* 144 */       this.blendingAttribute = new BlendingAttribute(1, 771, 1.0F); 
/* 145 */     if (this.depthTestAttribute == null) this.depthTestAttribute = new DepthTestAttribute(515, false);
/*     */     
/* 147 */     allocIndices();
/* 148 */     initRenderData();
/* 149 */     ensureCapacity(capacity);
/* 150 */     setUseGpu(useGPU);
/* 151 */     setAlignMode(mode);
/*     */   }
/*     */   
/*     */   public BillboardParticleBatch(ParticleShader.AlignMode mode, boolean useGPU, int capacity) {
/* 155 */     this(mode, useGPU, capacity, (BlendingAttribute)null, (DepthTestAttribute)null);
/*     */   }
/*     */   
/*     */   public BillboardParticleBatch() {
/* 159 */     this(ParticleShader.AlignMode.Screen, false, 100);
/*     */   }
/*     */   
/*     */   public BillboardParticleBatch(int capacity) {
/* 163 */     this(ParticleShader.AlignMode.Screen, false, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   public void allocParticlesData(int capacity) {
/* 168 */     this.vertices = new float[this.currentVertexSize * 4 * capacity];
/* 169 */     allocRenderables(capacity);
/*     */   }
/*     */   
/*     */   protected Renderable allocRenderable() {
/* 173 */     Renderable renderable = new Renderable();
/* 174 */     renderable.meshPart.primitiveType = 4;
/* 175 */     renderable.meshPart.offset = 0;
/* 176 */     renderable.material = new Material(new Attribute[] { (Attribute)this.blendingAttribute, (Attribute)this.depthTestAttribute, (Attribute)TextureAttribute.createDiffuse(this.texture) });
/* 177 */     renderable.meshPart.mesh = new Mesh(false, 32764, 49146, this.currentAttributes);
/* 178 */     renderable.meshPart.mesh.setIndices(this.indices);
/* 179 */     renderable.shader = this.shader;
/* 180 */     return renderable;
/*     */   }
/*     */   
/*     */   private void allocIndices() {
/* 184 */     int indicesCount = 49146;
/* 185 */     this.indices = new short[indicesCount];
/* 186 */     for (int i = 0, vertex = 0; i < indicesCount; i += 6, vertex += 4) {
/* 187 */       this.indices[i] = (short)vertex;
/* 188 */       this.indices[i + 1] = (short)(vertex + 1);
/* 189 */       this.indices[i + 2] = (short)(vertex + 2);
/* 190 */       this.indices[i + 3] = (short)(vertex + 2);
/* 191 */       this.indices[i + 4] = (short)(vertex + 3);
/* 192 */       this.indices[i + 5] = (short)vertex;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void allocRenderables(int capacity) {
/* 198 */     int meshCount = MathUtils.ceil((capacity / 8191)), free = this.renderablePool.getFree();
/* 199 */     if (free < meshCount)
/* 200 */       for (int i = 0, left = meshCount - free; i < left; i++) {
/* 201 */         this.renderablePool.free(this.renderablePool.newObject());
/*     */       } 
/*     */   }
/*     */   
/*     */   protected Shader getShader(Renderable renderable) {
/* 206 */     Shader shader = this.useGPU ? (Shader)new ParticleShader(renderable, new ParticleShader.Config(this.mode)) : (Shader)new DefaultShader(renderable);
/* 207 */     shader.init();
/* 208 */     return shader;
/*     */   }
/*     */   
/*     */   private void allocShader() {
/* 212 */     Renderable newRenderable = allocRenderable();
/* 213 */     this.shader = newRenderable.shader = getShader(newRenderable);
/* 214 */     this.renderablePool.free(newRenderable);
/*     */   }
/*     */   
/*     */   private void clearRenderablesPool() {
/* 218 */     this.renderablePool.freeAll(this.renderables);
/* 219 */     for (int i = 0, free = this.renderablePool.getFree(); i < free; i++) {
/* 220 */       Renderable renderable = (Renderable)this.renderablePool.obtain();
/* 221 */       renderable.meshPart.mesh.dispose();
/*     */     } 
/* 223 */     this.renderables.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVertexData() {
/* 228 */     if (this.useGPU) {
/* 229 */       this.currentAttributes = GPU_ATTRIBUTES;
/* 230 */       this.currentVertexSize = GPU_VERTEX_SIZE;
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 236 */       this.currentAttributes = CPU_ATTRIBUTES;
/* 237 */       this.currentVertexSize = CPU_VERTEX_SIZE;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void initRenderData() {
/* 243 */     setVertexData();
/* 244 */     clearRenderablesPool();
/* 245 */     allocShader();
/* 246 */     resetCapacity();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAlignMode(ParticleShader.AlignMode mode) {
/* 251 */     if (mode != this.mode) {
/* 252 */       this.mode = mode;
/* 253 */       if (this.useGPU) {
/* 254 */         initRenderData();
/* 255 */         allocRenderables(this.bufferedParticlesCount);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public ParticleShader.AlignMode getAlignMode() {
/* 261 */     return this.mode;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setUseGpu(boolean useGPU) {
/* 266 */     if (this.useGPU != useGPU) {
/* 267 */       this.useGPU = useGPU;
/* 268 */       initRenderData();
/* 269 */       allocRenderables(this.bufferedParticlesCount);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isUseGPU() {
/* 274 */     return this.useGPU;
/*     */   }
/*     */   
/*     */   public void setTexture(Texture texture) {
/* 278 */     this.renderablePool.freeAll(this.renderables);
/* 279 */     this.renderables.clear();
/* 280 */     for (int i = 0, free = this.renderablePool.getFree(); i < free; i++) {
/* 281 */       Renderable renderable = (Renderable)this.renderablePool.obtain();
/* 282 */       TextureAttribute attribute = (TextureAttribute)renderable.material.get(TextureAttribute.Diffuse);
/* 283 */       attribute.textureDescription.texture = (GLTexture)texture;
/*     */     } 
/* 285 */     this.texture = texture;
/*     */   }
/*     */   
/*     */   public Texture getTexture() {
/* 289 */     return this.texture;
/*     */   }
/*     */   
/*     */   public BlendingAttribute getBlendingAttribute() {
/* 293 */     return this.blendingAttribute;
/*     */   }
/*     */ 
/*     */   
/*     */   public void begin() {
/* 298 */     super.begin();
/* 299 */     this.renderablePool.freeAll(this.renderables);
/* 300 */     this.renderables.clear();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void putVertex(float[] vertices, int offset, float x, float y, float z, float u, float v, float scaleX, float scaleY, float cosRotation, float sinRotation, float r, float g, float b, float a) {
/* 308 */     vertices[offset + GPU_POSITION_OFFSET] = x;
/* 309 */     vertices[offset + GPU_POSITION_OFFSET + 1] = y;
/* 310 */     vertices[offset + GPU_POSITION_OFFSET + 2] = z;
/*     */     
/* 312 */     vertices[offset + GPU_UV_OFFSET] = u;
/* 313 */     vertices[offset + GPU_UV_OFFSET + 1] = v;
/*     */     
/* 315 */     vertices[offset + GPU_SIZE_ROTATION_OFFSET] = scaleX;
/* 316 */     vertices[offset + GPU_SIZE_ROTATION_OFFSET + 1] = scaleY;
/* 317 */     vertices[offset + GPU_SIZE_ROTATION_OFFSET + 2] = cosRotation;
/* 318 */     vertices[offset + GPU_SIZE_ROTATION_OFFSET + 3] = sinRotation;
/*     */     
/* 320 */     vertices[offset + GPU_COLOR_OFFSET] = r;
/* 321 */     vertices[offset + GPU_COLOR_OFFSET + 1] = g;
/* 322 */     vertices[offset + GPU_COLOR_OFFSET + 2] = b;
/* 323 */     vertices[offset + GPU_COLOR_OFFSET + 3] = a;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void putVertex(float[] vertices, int offset, Vector3 p, float u, float v, float r, float g, float b, float a) {
/* 343 */     vertices[offset + CPU_POSITION_OFFSET] = p.x;
/* 344 */     vertices[offset + CPU_POSITION_OFFSET + 1] = p.y;
/* 345 */     vertices[offset + CPU_POSITION_OFFSET + 2] = p.z;
/*     */     
/* 347 */     vertices[offset + CPU_UV_OFFSET] = u;
/* 348 */     vertices[offset + CPU_UV_OFFSET + 1] = v;
/*     */     
/* 350 */     vertices[offset + CPU_COLOR_OFFSET] = r;
/* 351 */     vertices[offset + CPU_COLOR_OFFSET + 1] = g;
/* 352 */     vertices[offset + CPU_COLOR_OFFSET + 2] = b;
/* 353 */     vertices[offset + CPU_COLOR_OFFSET + 3] = a;
/*     */   }
/*     */   
/*     */   private void fillVerticesGPU(int[] particlesOffset) {
/* 357 */     int tp = 0;
/* 358 */     for (Array.ArrayIterator<BillboardControllerRenderData> arrayIterator = this.renderData.iterator(); arrayIterator.hasNext(); ) { BillboardControllerRenderData data = arrayIterator.next();
/* 359 */       ParallelArray.FloatChannel scaleChannel = data.scaleChannel;
/* 360 */       ParallelArray.FloatChannel regionChannel = data.regionChannel;
/* 361 */       ParallelArray.FloatChannel positionChannel = data.positionChannel;
/* 362 */       ParallelArray.FloatChannel colorChannel = data.colorChannel;
/* 363 */       ParallelArray.FloatChannel rotationChannel = data.rotationChannel;
/* 364 */       for (int p = 0, c = data.controller.particles.size; p < c; p++, tp++) {
/* 365 */         int baseOffset = particlesOffset[tp] * this.currentVertexSize * 4;
/* 366 */         float scale = scaleChannel.data[p * scaleChannel.strideSize];
/* 367 */         int regionOffset = p * regionChannel.strideSize;
/* 368 */         int positionOffset = p * positionChannel.strideSize;
/* 369 */         int colorOffset = p * colorChannel.strideSize;
/* 370 */         int rotationOffset = p * rotationChannel.strideSize;
/* 371 */         float px = positionChannel.data[positionOffset + 0], py = positionChannel.data[positionOffset + 1];
/* 372 */         float pz = positionChannel.data[positionOffset + 2];
/* 373 */         float u = regionChannel.data[regionOffset + 0];
/* 374 */         float v = regionChannel.data[regionOffset + 1];
/* 375 */         float u2 = regionChannel.data[regionOffset + 2];
/* 376 */         float v2 = regionChannel.data[regionOffset + 3];
/* 377 */         float sx = regionChannel.data[regionOffset + 4] * scale, sy = regionChannel.data[regionOffset + 5] * scale;
/*     */ 
/*     */         
/* 380 */         float r = colorChannel.data[colorOffset + 0];
/* 381 */         float g = colorChannel.data[colorOffset + 1];
/* 382 */         float b = colorChannel.data[colorOffset + 2];
/* 383 */         float a = colorChannel.data[colorOffset + 3];
/* 384 */         float cosRotation = rotationChannel.data[rotationOffset + 0];
/* 385 */         float sinRotation = rotationChannel.data[rotationOffset + 1];
/*     */ 
/*     */         
/* 388 */         putVertex(this.vertices, baseOffset, px, py, pz, u, v2, -sx, -sy, cosRotation, sinRotation, r, g, b, a);
/* 389 */         baseOffset += this.currentVertexSize;
/* 390 */         putVertex(this.vertices, baseOffset, px, py, pz, u2, v2, sx, -sy, cosRotation, sinRotation, r, g, b, a);
/* 391 */         baseOffset += this.currentVertexSize;
/* 392 */         putVertex(this.vertices, baseOffset, px, py, pz, u2, v, sx, sy, cosRotation, sinRotation, r, g, b, a);
/* 393 */         baseOffset += this.currentVertexSize;
/* 394 */         putVertex(this.vertices, baseOffset, px, py, pz, u, v, -sx, sy, cosRotation, sinRotation, r, g, b, a);
/* 395 */         baseOffset += this.currentVertexSize;
/*     */       }  }
/*     */   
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void fillVerticesToViewPointCPU(int[] particlesOffset) {
/* 473 */     int tp = 0;
/* 474 */     for (Array.ArrayIterator<BillboardControllerRenderData> arrayIterator = this.renderData.iterator(); arrayIterator.hasNext(); ) { BillboardControllerRenderData data = arrayIterator.next();
/* 475 */       ParallelArray.FloatChannel scaleChannel = data.scaleChannel;
/* 476 */       ParallelArray.FloatChannel regionChannel = data.regionChannel;
/* 477 */       ParallelArray.FloatChannel positionChannel = data.positionChannel;
/* 478 */       ParallelArray.FloatChannel colorChannel = data.colorChannel;
/* 479 */       ParallelArray.FloatChannel rotationChannel = data.rotationChannel;
/*     */       
/* 481 */       for (int p = 0, c = data.controller.particles.size; p < c; p++, tp++) {
/* 482 */         int baseOffset = particlesOffset[tp] * this.currentVertexSize * 4;
/* 483 */         float scale = scaleChannel.data[p * scaleChannel.strideSize];
/* 484 */         int regionOffset = p * regionChannel.strideSize;
/* 485 */         int positionOffset = p * positionChannel.strideSize;
/* 486 */         int colorOffset = p * colorChannel.strideSize;
/* 487 */         int rotationOffset = p * rotationChannel.strideSize;
/* 488 */         float px = positionChannel.data[positionOffset + 0], py = positionChannel.data[positionOffset + 1];
/* 489 */         float pz = positionChannel.data[positionOffset + 2];
/* 490 */         float u = regionChannel.data[regionOffset + 0];
/* 491 */         float v = regionChannel.data[regionOffset + 1];
/* 492 */         float u2 = regionChannel.data[regionOffset + 2];
/* 493 */         float v2 = regionChannel.data[regionOffset + 3];
/* 494 */         float sx = regionChannel.data[regionOffset + 4] * scale, sy = regionChannel.data[regionOffset + 5] * scale;
/*     */ 
/*     */         
/* 497 */         float r = colorChannel.data[colorOffset + 0];
/* 498 */         float g = colorChannel.data[colorOffset + 1];
/* 499 */         float b = colorChannel.data[colorOffset + 2];
/* 500 */         float a = colorChannel.data[colorOffset + 3];
/* 501 */         float cosRotation = rotationChannel.data[rotationOffset + 0];
/* 502 */         float sinRotation = rotationChannel.data[rotationOffset + 1];
/* 503 */         Vector3 look = TMP_V3.set(this.camera.position).sub(px, py, pz).nor();
/* 504 */         Vector3 right = TMP_V1.set(this.camera.up).crs(look).nor();
/* 505 */         Vector3 up = TMP_V2.set(look).crs(right);
/* 506 */         right.scl(sx);
/* 507 */         up.scl(sy);
/*     */         
/* 509 */         if (cosRotation != 1.0F) {
/* 510 */           TMP_M3.setToRotation(look, cosRotation, sinRotation);
/* 511 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 512 */               .set(-TMP_V1.x - TMP_V2.x, -TMP_V1.y - TMP_V2.y, -TMP_V1.z - TMP_V2.z).mul(TMP_M3).add(px, py, pz), u, v2, r, g, b, a);
/*     */           
/* 514 */           baseOffset += this.currentVertexSize;
/* 515 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 516 */               .set(TMP_V1.x - TMP_V2.x, TMP_V1.y - TMP_V2.y, TMP_V1.z - TMP_V2.z).mul(TMP_M3).add(px, py, pz), u2, v2, r, g, b, a);
/*     */           
/* 518 */           baseOffset += this.currentVertexSize;
/* 519 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 520 */               .set(TMP_V1.x + TMP_V2.x, TMP_V1.y + TMP_V2.y, TMP_V1.z + TMP_V2.z).mul(TMP_M3).add(px, py, pz), u2, v, r, g, b, a);
/*     */           
/* 522 */           baseOffset += this.currentVertexSize;
/* 523 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 524 */               .set(-TMP_V1.x + TMP_V2.x, -TMP_V1.y + TMP_V2.y, -TMP_V1.z + TMP_V2.z).mul(TMP_M3).add(px, py, pz), u, v, r, g, b, a);
/*     */         } else {
/*     */           
/* 527 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 528 */               .set(-TMP_V1.x - TMP_V2.x + px, -TMP_V1.y - TMP_V2.y + py, -TMP_V1.z - TMP_V2.z + pz), u, v2, r, g, b, a);
/* 529 */           baseOffset += this.currentVertexSize;
/* 530 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 531 */               .set(TMP_V1.x - TMP_V2.x + px, TMP_V1.y - TMP_V2.y + py, TMP_V1.z - TMP_V2.z + pz), u2, v2, r, g, b, a);
/* 532 */           baseOffset += this.currentVertexSize;
/* 533 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 534 */               .set(TMP_V1.x + TMP_V2.x + px, TMP_V1.y + TMP_V2.y + py, TMP_V1.z + TMP_V2.z + pz), u2, v, r, g, b, a);
/* 535 */           baseOffset += this.currentVertexSize;
/* 536 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 537 */               .set(-TMP_V1.x + TMP_V2.x + px, -TMP_V1.y + TMP_V2.y + py, -TMP_V1.z + TMP_V2.z + pz), u, v, r, g, b, a);
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   private void fillVerticesToScreenCPU(int[] particlesOffset) {
/* 544 */     Vector3 look = TMP_V3.set(this.camera.direction).scl(-1.0F);
/* 545 */     Vector3 right = TMP_V4.set(this.camera.up).crs(look).nor();
/* 546 */     Vector3 up = this.camera.up;
/*     */     
/* 548 */     int tp = 0;
/* 549 */     for (Array.ArrayIterator<BillboardControllerRenderData> arrayIterator = this.renderData.iterator(); arrayIterator.hasNext(); ) { BillboardControllerRenderData data = arrayIterator.next();
/* 550 */       ParallelArray.FloatChannel scaleChannel = data.scaleChannel;
/* 551 */       ParallelArray.FloatChannel regionChannel = data.regionChannel;
/* 552 */       ParallelArray.FloatChannel positionChannel = data.positionChannel;
/* 553 */       ParallelArray.FloatChannel colorChannel = data.colorChannel;
/* 554 */       ParallelArray.FloatChannel rotationChannel = data.rotationChannel;
/*     */       
/* 556 */       for (int p = 0, c = data.controller.particles.size; p < c; p++, tp++) {
/* 557 */         int baseOffset = particlesOffset[tp] * this.currentVertexSize * 4;
/* 558 */         float scale = scaleChannel.data[p * scaleChannel.strideSize];
/* 559 */         int regionOffset = p * regionChannel.strideSize;
/* 560 */         int positionOffset = p * positionChannel.strideSize;
/* 561 */         int colorOffset = p * colorChannel.strideSize;
/* 562 */         int rotationOffset = p * rotationChannel.strideSize;
/* 563 */         float px = positionChannel.data[positionOffset + 0], py = positionChannel.data[positionOffset + 1];
/* 564 */         float pz = positionChannel.data[positionOffset + 2];
/* 565 */         float u = regionChannel.data[regionOffset + 0];
/* 566 */         float v = regionChannel.data[regionOffset + 1];
/* 567 */         float u2 = regionChannel.data[regionOffset + 2];
/* 568 */         float v2 = regionChannel.data[regionOffset + 3];
/* 569 */         float sx = regionChannel.data[regionOffset + 4] * scale, sy = regionChannel.data[regionOffset + 5] * scale;
/*     */ 
/*     */         
/* 572 */         float r = colorChannel.data[colorOffset + 0];
/* 573 */         float g = colorChannel.data[colorOffset + 1];
/* 574 */         float b = colorChannel.data[colorOffset + 2];
/* 575 */         float a = colorChannel.data[colorOffset + 3];
/* 576 */         float cosRotation = rotationChannel.data[rotationOffset + 0];
/* 577 */         float sinRotation = rotationChannel.data[rotationOffset + 1];
/* 578 */         TMP_V1.set(right).scl(sx);
/* 579 */         TMP_V2.set(up).scl(sy);
/*     */         
/* 581 */         if (cosRotation != 1.0F) {
/* 582 */           TMP_M3.setToRotation(look, cosRotation, sinRotation);
/* 583 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 584 */               .set(-TMP_V1.x - TMP_V2.x, -TMP_V1.y - TMP_V2.y, -TMP_V1.z - TMP_V2.z).mul(TMP_M3).add(px, py, pz), u, v2, r, g, b, a);
/*     */           
/* 586 */           baseOffset += this.currentVertexSize;
/* 587 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 588 */               .set(TMP_V1.x - TMP_V2.x, TMP_V1.y - TMP_V2.y, TMP_V1.z - TMP_V2.z).mul(TMP_M3).add(px, py, pz), u2, v2, r, g, b, a);
/*     */           
/* 590 */           baseOffset += this.currentVertexSize;
/* 591 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 592 */               .set(TMP_V1.x + TMP_V2.x, TMP_V1.y + TMP_V2.y, TMP_V1.z + TMP_V2.z).mul(TMP_M3).add(px, py, pz), u2, v, r, g, b, a);
/*     */           
/* 594 */           baseOffset += this.currentVertexSize;
/* 595 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 596 */               .set(-TMP_V1.x + TMP_V2.x, -TMP_V1.y + TMP_V2.y, -TMP_V1.z + TMP_V2.z).mul(TMP_M3).add(px, py, pz), u, v, r, g, b, a);
/*     */         } else {
/*     */           
/* 599 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 600 */               .set(-TMP_V1.x - TMP_V2.x + px, -TMP_V1.y - TMP_V2.y + py, -TMP_V1.z - TMP_V2.z + pz), u, v2, r, g, b, a);
/* 601 */           baseOffset += this.currentVertexSize;
/* 602 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 603 */               .set(TMP_V1.x - TMP_V2.x + px, TMP_V1.y - TMP_V2.y + py, TMP_V1.z - TMP_V2.z + pz), u2, v2, r, g, b, a);
/* 604 */           baseOffset += this.currentVertexSize;
/* 605 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 606 */               .set(TMP_V1.x + TMP_V2.x + px, TMP_V1.y + TMP_V2.y + py, TMP_V1.z + TMP_V2.z + pz), u2, v, r, g, b, a);
/* 607 */           baseOffset += this.currentVertexSize;
/* 608 */           putVertex(this.vertices, baseOffset, TMP_V6
/* 609 */               .set(-TMP_V1.x + TMP_V2.x + px, -TMP_V1.y + TMP_V2.y + py, -TMP_V1.z + TMP_V2.z + pz), u, v, r, g, b, a);
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void flush(int[] offsets) {
/* 619 */     if (this.useGPU)
/*     */     
/* 621 */     { fillVerticesGPU(offsets);
/*     */       
/*     */        }
/*     */     
/* 625 */     else if (this.mode == ParticleShader.AlignMode.Screen)
/* 626 */     { fillVerticesToScreenCPU(offsets); }
/* 627 */     else if (this.mode == ParticleShader.AlignMode.ViewPoint) { fillVerticesToViewPointCPU(offsets); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 633 */     int addedVertexCount = 0;
/* 634 */     int vCount = this.bufferedParticlesCount * 4; int v;
/* 635 */     for (v = 0; v < vCount; v += addedVertexCount) {
/* 636 */       addedVertexCount = Math.min(vCount - v, 32764);
/* 637 */       Renderable renderable = (Renderable)this.renderablePool.obtain();
/* 638 */       renderable.meshPart.size = addedVertexCount / 4 * 6;
/* 639 */       renderable.meshPart.mesh.setVertices(this.vertices, this.currentVertexSize * v, this.currentVertexSize * addedVertexCount);
/* 640 */       renderable.meshPart.update();
/* 641 */       this.renderables.add(renderable);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void getRenderables(Array<Renderable> renderables, Pool<Renderable> pool) {
/* 647 */     for (Array.ArrayIterator<Renderable> arrayIterator = this.renderables.iterator(); arrayIterator.hasNext(); ) { Renderable renderable = arrayIterator.next();
/* 648 */       renderables.add(((Renderable)pool.obtain()).set(renderable)); }
/*     */   
/*     */   }
/*     */   
/*     */   public void save(AssetManager manager, ResourceData resources) {
/* 653 */     ResourceData.SaveData data = resources.createSaveData("billboardBatch");
/* 654 */     data.save("cfg", new Config(this.useGPU, this.mode));
/* 655 */     data.saveAsset(manager.getAssetFileName(this.texture), Texture.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(AssetManager manager, ResourceData resources) {
/* 660 */     ResourceData.SaveData data = resources.getSaveData("billboardBatch");
/* 661 */     if (data != null) {
/* 662 */       setTexture((Texture)manager.get(data.loadAsset()));
/* 663 */       Config cfg = (Config)data.load("cfg");
/* 664 */       setUseGpu(cfg.useGPU);
/* 665 */       setAlignMode(cfg.mode);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\particles\batches\BillboardParticleBatch.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */