/*      */ package com.badlogic.gdx.graphics.g2d;
/*      */ 
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.GL20;
/*      */ import com.badlogic.gdx.graphics.Mesh;
/*      */ import com.badlogic.gdx.graphics.Texture;
/*      */ import com.badlogic.gdx.graphics.VertexAttribute;
/*      */ import com.badlogic.gdx.graphics.glutils.ShaderProgram;
/*      */ import com.badlogic.gdx.math.MathUtils;
/*      */ import com.badlogic.gdx.math.Matrix4;
/*      */ import com.badlogic.gdx.utils.Array;
/*      */ import com.badlogic.gdx.utils.Disposable;
/*      */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*      */ import com.badlogic.gdx.utils.IntArray;
/*      */ import java.nio.FloatBuffer;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class SpriteCache
/*      */   implements Disposable
/*      */ {
/*   70 */   private static final float[] tempVertices = new float[30];
/*      */   
/*      */   private final Mesh mesh;
/*      */   private boolean drawing;
/*   74 */   private final Matrix4 transformMatrix = new Matrix4();
/*   75 */   private final Matrix4 projectionMatrix = new Matrix4();
/*   76 */   private Array<Cache> caches = new Array();
/*      */   
/*   78 */   private final Matrix4 combinedMatrix = new Matrix4();
/*      */   
/*      */   private final ShaderProgram shader;
/*      */   private Cache currentCache;
/*   82 */   private final Array<Texture> textures = new Array(8);
/*   83 */   private final IntArray counts = new IntArray(8);
/*      */   
/*   85 */   private final Color color = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*   86 */   private float colorPacked = Color.WHITE_FLOAT_BITS;
/*      */   
/*   88 */   private ShaderProgram customShader = null;
/*      */ 
/*      */   
/*   91 */   public int renderCalls = 0;
/*      */ 
/*      */   
/*   94 */   public int totalRenderCalls = 0;
/*      */ 
/*      */   
/*      */   public SpriteCache() {
/*   98 */     this(1000, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public SpriteCache(int size, boolean useIndices) {
/*  106 */     this(size, createDefaultShader(), useIndices);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public SpriteCache(int size, ShaderProgram shader, boolean useIndices) {
/*  114 */     this.shader = shader;
/*      */     
/*  116 */     if (useIndices && size > 8191) throw new IllegalArgumentException("Can't have more than 8191 sprites per batch: " + size);
/*      */     
/*  118 */     this.mesh = new Mesh(true, size * (useIndices ? 4 : 6), useIndices ? (size * 6) : 0, new VertexAttribute[] { new VertexAttribute(1, 2, "a_position"), new VertexAttribute(4, 4, "a_color"), new VertexAttribute(16, 2, "a_texCoord0") });
/*      */ 
/*      */ 
/*      */     
/*  122 */     this.mesh.setAutoBind(false);
/*      */     
/*  124 */     if (useIndices) {
/*  125 */       int length = size * 6;
/*  126 */       short[] indices = new short[length];
/*  127 */       short j = 0;
/*  128 */       for (int i = 0; i < length; i += 6, j = (short)(j + 4)) {
/*  129 */         indices[i + 0] = j;
/*  130 */         indices[i + 1] = (short)(j + 1);
/*  131 */         indices[i + 2] = (short)(j + 2);
/*  132 */         indices[i + 3] = (short)(j + 2);
/*  133 */         indices[i + 4] = (short)(j + 3);
/*  134 */         indices[i + 5] = j;
/*      */       } 
/*  136 */       this.mesh.setIndices(indices);
/*      */     } 
/*      */     
/*  139 */     this.projectionMatrix.setToOrtho2D(0.0F, 0.0F, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
/*      */   }
/*      */ 
/*      */   
/*      */   public void setColor(Color tint) {
/*  144 */     this.color.set(tint);
/*  145 */     this.colorPacked = tint.toFloatBits();
/*      */   }
/*      */ 
/*      */   
/*      */   public void setColor(float r, float g, float b, float a) {
/*  150 */     this.color.set(r, g, b, a);
/*  151 */     this.colorPacked = this.color.toFloatBits();
/*      */   }
/*      */   
/*      */   public Color getColor() {
/*  155 */     return this.color;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPackedColor(float packedColor) {
/*  161 */     Color.abgr8888ToColor(this.color, packedColor);
/*  162 */     this.colorPacked = packedColor;
/*      */   }
/*      */   
/*      */   public float getPackedColor() {
/*  166 */     return this.colorPacked;
/*      */   }
/*      */ 
/*      */   
/*      */   public void beginCache() {
/*  171 */     if (this.drawing) throw new IllegalStateException("end must be called before beginCache"); 
/*  172 */     if (this.currentCache != null) throw new IllegalStateException("endCache must be called before begin."); 
/*  173 */     int verticesPerImage = (this.mesh.getNumIndices() > 0) ? 4 : 6;
/*  174 */     this.currentCache = new Cache(this.caches.size, this.mesh.getVerticesBuffer().limit());
/*  175 */     this.caches.add(this.currentCache);
/*  176 */     this.mesh.getVerticesBuffer().compact();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void beginCache(int cacheID) {
/*  183 */     if (this.drawing) throw new IllegalStateException("end must be called before beginCache"); 
/*  184 */     if (this.currentCache != null) throw new IllegalStateException("endCache must be called before begin."); 
/*  185 */     if (cacheID == this.caches.size - 1) {
/*  186 */       Cache oldCache = (Cache)this.caches.removeIndex(cacheID);
/*  187 */       this.mesh.getVerticesBuffer().limit(oldCache.offset);
/*  188 */       beginCache();
/*      */       return;
/*      */     } 
/*  191 */     this.currentCache = (Cache)this.caches.get(cacheID);
/*  192 */     this.mesh.getVerticesBuffer().position(this.currentCache.offset);
/*      */   }
/*      */ 
/*      */   
/*      */   public int endCache() {
/*  197 */     if (this.currentCache == null) throw new IllegalStateException("beginCache must be called before endCache."); 
/*  198 */     Cache cache = this.currentCache;
/*  199 */     int cacheCount = this.mesh.getVerticesBuffer().position() - cache.offset;
/*  200 */     if (cache.textures == null) {
/*      */       
/*  202 */       cache.maxCount = cacheCount;
/*  203 */       cache.textureCount = this.textures.size;
/*  204 */       cache.textures = (Texture[])this.textures.toArray(Texture.class);
/*  205 */       cache.counts = new int[cache.textureCount];
/*  206 */       for (int i = 0, n = this.counts.size; i < n; i++) {
/*  207 */         cache.counts[i] = this.counts.get(i);
/*      */       }
/*  209 */       this.mesh.getVerticesBuffer().flip();
/*      */     } else {
/*      */       
/*  212 */       if (cacheCount > cache.maxCount) {
/*  213 */         throw new GdxRuntimeException("If a cache is not the last created, it cannot be redefined with more entries than when it was first created: " + cacheCount + " (" + cache.maxCount + " max)");
/*      */       }
/*      */ 
/*      */ 
/*      */       
/*  218 */       cache.textureCount = this.textures.size;
/*      */       
/*  220 */       if (cache.textures.length < cache.textureCount) cache.textures = new Texture[cache.textureCount];  int i, n;
/*  221 */       for (i = 0, n = cache.textureCount; i < n; i++) {
/*  222 */         cache.textures[i] = (Texture)this.textures.get(i);
/*      */       }
/*  224 */       if (cache.counts.length < cache.textureCount) cache.counts = new int[cache.textureCount]; 
/*  225 */       for (i = 0, n = cache.textureCount; i < n; i++) {
/*  226 */         cache.counts[i] = this.counts.get(i);
/*      */       }
/*  228 */       FloatBuffer vertices = this.mesh.getVerticesBuffer();
/*  229 */       vertices.position(0);
/*  230 */       Cache lastCache = (Cache)this.caches.get(this.caches.size - 1);
/*  231 */       vertices.limit(lastCache.offset + lastCache.maxCount);
/*      */     } 
/*      */     
/*  234 */     this.currentCache = null;
/*  235 */     this.textures.clear();
/*  236 */     this.counts.clear();
/*      */     
/*  238 */     return cache.id;
/*      */   }
/*      */ 
/*      */   
/*      */   public void clear() {
/*  243 */     this.caches.clear();
/*  244 */     this.mesh.getVerticesBuffer().clear().flip();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void add(Texture texture, float[] vertices, int offset, int length) {
/*  251 */     if (this.currentCache == null) throw new IllegalStateException("beginCache must be called before add.");
/*      */     
/*  253 */     int verticesPerImage = (this.mesh.getNumIndices() > 0) ? 4 : 6;
/*  254 */     int count = length / verticesPerImage * 5 * 6;
/*  255 */     int lastIndex = this.textures.size - 1;
/*  256 */     if (lastIndex < 0 || this.textures.get(lastIndex) != texture) {
/*  257 */       this.textures.add(texture);
/*  258 */       this.counts.add(count);
/*      */     } else {
/*  260 */       this.counts.incr(lastIndex, count);
/*      */     } 
/*  262 */     this.mesh.getVerticesBuffer().put(vertices, offset, length);
/*      */   }
/*      */ 
/*      */   
/*      */   public void add(Texture texture, float x, float y) {
/*  267 */     float fx2 = x + texture.getWidth();
/*  268 */     float fy2 = y + texture.getHeight();
/*      */     
/*  270 */     tempVertices[0] = x;
/*  271 */     tempVertices[1] = y;
/*  272 */     tempVertices[2] = this.colorPacked;
/*  273 */     tempVertices[3] = 0.0F;
/*  274 */     tempVertices[4] = 1.0F;
/*      */     
/*  276 */     tempVertices[5] = x;
/*  277 */     tempVertices[6] = fy2;
/*  278 */     tempVertices[7] = this.colorPacked;
/*  279 */     tempVertices[8] = 0.0F;
/*  280 */     tempVertices[9] = 0.0F;
/*      */     
/*  282 */     tempVertices[10] = fx2;
/*  283 */     tempVertices[11] = fy2;
/*  284 */     tempVertices[12] = this.colorPacked;
/*  285 */     tempVertices[13] = 1.0F;
/*  286 */     tempVertices[14] = 0.0F;
/*      */     
/*  288 */     if (this.mesh.getNumIndices() > 0) {
/*  289 */       tempVertices[15] = fx2;
/*  290 */       tempVertices[16] = y;
/*  291 */       tempVertices[17] = this.colorPacked;
/*  292 */       tempVertices[18] = 1.0F;
/*  293 */       tempVertices[19] = 1.0F;
/*  294 */       add(texture, tempVertices, 0, 20);
/*      */     } else {
/*  296 */       tempVertices[15] = fx2;
/*  297 */       tempVertices[16] = fy2;
/*  298 */       tempVertices[17] = this.colorPacked;
/*  299 */       tempVertices[18] = 1.0F;
/*  300 */       tempVertices[19] = 0.0F;
/*      */       
/*  302 */       tempVertices[20] = fx2;
/*  303 */       tempVertices[21] = y;
/*  304 */       tempVertices[22] = this.colorPacked;
/*  305 */       tempVertices[23] = 1.0F;
/*  306 */       tempVertices[24] = 1.0F;
/*      */       
/*  308 */       tempVertices[25] = x;
/*  309 */       tempVertices[26] = y;
/*  310 */       tempVertices[27] = this.colorPacked;
/*  311 */       tempVertices[28] = 0.0F;
/*  312 */       tempVertices[29] = 1.0F;
/*  313 */       add(texture, tempVertices, 0, 30);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void add(Texture texture, float x, float y, int srcWidth, int srcHeight, float u, float v, float u2, float v2, float color) {
/*  320 */     float fx2 = x + srcWidth;
/*  321 */     float fy2 = y + srcHeight;
/*      */     
/*  323 */     tempVertices[0] = x;
/*  324 */     tempVertices[1] = y;
/*  325 */     tempVertices[2] = color;
/*  326 */     tempVertices[3] = u;
/*  327 */     tempVertices[4] = v;
/*      */     
/*  329 */     tempVertices[5] = x;
/*  330 */     tempVertices[6] = fy2;
/*  331 */     tempVertices[7] = color;
/*  332 */     tempVertices[8] = u;
/*  333 */     tempVertices[9] = v2;
/*      */     
/*  335 */     tempVertices[10] = fx2;
/*  336 */     tempVertices[11] = fy2;
/*  337 */     tempVertices[12] = color;
/*  338 */     tempVertices[13] = u2;
/*  339 */     tempVertices[14] = v2;
/*      */     
/*  341 */     if (this.mesh.getNumIndices() > 0) {
/*  342 */       tempVertices[15] = fx2;
/*  343 */       tempVertices[16] = y;
/*  344 */       tempVertices[17] = color;
/*  345 */       tempVertices[18] = u2;
/*  346 */       tempVertices[19] = v;
/*  347 */       add(texture, tempVertices, 0, 20);
/*      */     } else {
/*  349 */       tempVertices[15] = fx2;
/*  350 */       tempVertices[16] = fy2;
/*  351 */       tempVertices[17] = color;
/*  352 */       tempVertices[18] = u2;
/*  353 */       tempVertices[19] = v2;
/*      */       
/*  355 */       tempVertices[20] = fx2;
/*  356 */       tempVertices[21] = y;
/*  357 */       tempVertices[22] = color;
/*  358 */       tempVertices[23] = u2;
/*  359 */       tempVertices[24] = v;
/*      */       
/*  361 */       tempVertices[25] = x;
/*  362 */       tempVertices[26] = y;
/*  363 */       tempVertices[27] = color;
/*  364 */       tempVertices[28] = u;
/*  365 */       tempVertices[29] = v;
/*  366 */       add(texture, tempVertices, 0, 30);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void add(Texture texture, float x, float y, int srcX, int srcY, int srcWidth, int srcHeight) {
/*  372 */     float invTexWidth = 1.0F / texture.getWidth();
/*  373 */     float invTexHeight = 1.0F / texture.getHeight();
/*  374 */     float u = srcX * invTexWidth;
/*  375 */     float v = (srcY + srcHeight) * invTexHeight;
/*  376 */     float u2 = (srcX + srcWidth) * invTexWidth;
/*  377 */     float v2 = srcY * invTexHeight;
/*  378 */     float fx2 = x + srcWidth;
/*  379 */     float fy2 = y + srcHeight;
/*      */     
/*  381 */     tempVertices[0] = x;
/*  382 */     tempVertices[1] = y;
/*  383 */     tempVertices[2] = this.colorPacked;
/*  384 */     tempVertices[3] = u;
/*  385 */     tempVertices[4] = v;
/*      */     
/*  387 */     tempVertices[5] = x;
/*  388 */     tempVertices[6] = fy2;
/*  389 */     tempVertices[7] = this.colorPacked;
/*  390 */     tempVertices[8] = u;
/*  391 */     tempVertices[9] = v2;
/*      */     
/*  393 */     tempVertices[10] = fx2;
/*  394 */     tempVertices[11] = fy2;
/*  395 */     tempVertices[12] = this.colorPacked;
/*  396 */     tempVertices[13] = u2;
/*  397 */     tempVertices[14] = v2;
/*      */     
/*  399 */     if (this.mesh.getNumIndices() > 0) {
/*  400 */       tempVertices[15] = fx2;
/*  401 */       tempVertices[16] = y;
/*  402 */       tempVertices[17] = this.colorPacked;
/*  403 */       tempVertices[18] = u2;
/*  404 */       tempVertices[19] = v;
/*  405 */       add(texture, tempVertices, 0, 20);
/*      */     } else {
/*  407 */       tempVertices[15] = fx2;
/*  408 */       tempVertices[16] = fy2;
/*  409 */       tempVertices[17] = this.colorPacked;
/*  410 */       tempVertices[18] = u2;
/*  411 */       tempVertices[19] = v2;
/*      */       
/*  413 */       tempVertices[20] = fx2;
/*  414 */       tempVertices[21] = y;
/*  415 */       tempVertices[22] = this.colorPacked;
/*  416 */       tempVertices[23] = u2;
/*  417 */       tempVertices[24] = v;
/*      */       
/*  419 */       tempVertices[25] = x;
/*  420 */       tempVertices[26] = y;
/*  421 */       tempVertices[27] = this.colorPacked;
/*  422 */       tempVertices[28] = u;
/*  423 */       tempVertices[29] = v;
/*  424 */       add(texture, tempVertices, 0, 30);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void add(Texture texture, float x, float y, float width, float height, int srcX, int srcY, int srcWidth, int srcHeight, boolean flipX, boolean flipY) {
/*  432 */     float invTexWidth = 1.0F / texture.getWidth();
/*  433 */     float invTexHeight = 1.0F / texture.getHeight();
/*  434 */     float u = srcX * invTexWidth;
/*  435 */     float v = (srcY + srcHeight) * invTexHeight;
/*  436 */     float u2 = (srcX + srcWidth) * invTexWidth;
/*  437 */     float v2 = srcY * invTexHeight;
/*  438 */     float fx2 = x + width;
/*  439 */     float fy2 = y + height;
/*      */     
/*  441 */     if (flipX) {
/*  442 */       float tmp = u;
/*  443 */       u = u2;
/*  444 */       u2 = tmp;
/*      */     } 
/*  446 */     if (flipY) {
/*  447 */       float tmp = v;
/*  448 */       v = v2;
/*  449 */       v2 = tmp;
/*      */     } 
/*      */     
/*  452 */     tempVertices[0] = x;
/*  453 */     tempVertices[1] = y;
/*  454 */     tempVertices[2] = this.colorPacked;
/*  455 */     tempVertices[3] = u;
/*  456 */     tempVertices[4] = v;
/*      */     
/*  458 */     tempVertices[5] = x;
/*  459 */     tempVertices[6] = fy2;
/*  460 */     tempVertices[7] = this.colorPacked;
/*  461 */     tempVertices[8] = u;
/*  462 */     tempVertices[9] = v2;
/*      */     
/*  464 */     tempVertices[10] = fx2;
/*  465 */     tempVertices[11] = fy2;
/*  466 */     tempVertices[12] = this.colorPacked;
/*  467 */     tempVertices[13] = u2;
/*  468 */     tempVertices[14] = v2;
/*      */     
/*  470 */     if (this.mesh.getNumIndices() > 0) {
/*  471 */       tempVertices[15] = fx2;
/*  472 */       tempVertices[16] = y;
/*  473 */       tempVertices[17] = this.colorPacked;
/*  474 */       tempVertices[18] = u2;
/*  475 */       tempVertices[19] = v;
/*  476 */       add(texture, tempVertices, 0, 20);
/*      */     } else {
/*  478 */       tempVertices[15] = fx2;
/*  479 */       tempVertices[16] = fy2;
/*  480 */       tempVertices[17] = this.colorPacked;
/*  481 */       tempVertices[18] = u2;
/*  482 */       tempVertices[19] = v2;
/*      */       
/*  484 */       tempVertices[20] = fx2;
/*  485 */       tempVertices[21] = y;
/*  486 */       tempVertices[22] = this.colorPacked;
/*  487 */       tempVertices[23] = u2;
/*  488 */       tempVertices[24] = v;
/*      */       
/*  490 */       tempVertices[25] = x;
/*  491 */       tempVertices[26] = y;
/*  492 */       tempVertices[27] = this.colorPacked;
/*  493 */       tempVertices[28] = u;
/*  494 */       tempVertices[29] = v;
/*  495 */       add(texture, tempVertices, 0, 30);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void add(Texture texture, float x, float y, float originX, float originY, float width, float height, float scaleX, float scaleY, float rotation, int srcX, int srcY, int srcWidth, int srcHeight, boolean flipX, boolean flipY) {
/*  504 */     float x1, y1, x2, y2, x3, y3, x4, y4, worldOriginX = x + originX;
/*  505 */     float worldOriginY = y + originY;
/*  506 */     float fx = -originX;
/*  507 */     float fy = -originY;
/*  508 */     float fx2 = width - originX;
/*  509 */     float fy2 = height - originY;
/*      */ 
/*      */     
/*  512 */     if (scaleX != 1.0F || scaleY != 1.0F) {
/*  513 */       fx *= scaleX;
/*  514 */       fy *= scaleY;
/*  515 */       fx2 *= scaleX;
/*  516 */       fy2 *= scaleY;
/*      */     } 
/*      */ 
/*      */     
/*  520 */     float p1x = fx;
/*  521 */     float p1y = fy;
/*  522 */     float p2x = fx;
/*  523 */     float p2y = fy2;
/*  524 */     float p3x = fx2;
/*  525 */     float p3y = fy2;
/*  526 */     float p4x = fx2;
/*  527 */     float p4y = fy;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  539 */     if (rotation != 0.0F) {
/*  540 */       float cos = MathUtils.cosDeg(rotation);
/*  541 */       float sin = MathUtils.sinDeg(rotation);
/*      */       
/*  543 */       x1 = cos * p1x - sin * p1y;
/*  544 */       y1 = sin * p1x + cos * p1y;
/*      */       
/*  546 */       x2 = cos * p2x - sin * p2y;
/*  547 */       y2 = sin * p2x + cos * p2y;
/*      */       
/*  549 */       x3 = cos * p3x - sin * p3y;
/*  550 */       y3 = sin * p3x + cos * p3y;
/*      */       
/*  552 */       x4 = x1 + x3 - x2;
/*  553 */       y4 = y3 - y2 - y1;
/*      */     } else {
/*  555 */       x1 = p1x;
/*  556 */       y1 = p1y;
/*      */       
/*  558 */       x2 = p2x;
/*  559 */       y2 = p2y;
/*      */       
/*  561 */       x3 = p3x;
/*  562 */       y3 = p3y;
/*      */       
/*  564 */       x4 = p4x;
/*  565 */       y4 = p4y;
/*      */     } 
/*      */     
/*  568 */     x1 += worldOriginX;
/*  569 */     y1 += worldOriginY;
/*  570 */     x2 += worldOriginX;
/*  571 */     y2 += worldOriginY;
/*  572 */     x3 += worldOriginX;
/*  573 */     y3 += worldOriginY;
/*  574 */     x4 += worldOriginX;
/*  575 */     y4 += worldOriginY;
/*      */     
/*  577 */     float invTexWidth = 1.0F / texture.getWidth();
/*  578 */     float invTexHeight = 1.0F / texture.getHeight();
/*  579 */     float u = srcX * invTexWidth;
/*  580 */     float v = (srcY + srcHeight) * invTexHeight;
/*  581 */     float u2 = (srcX + srcWidth) * invTexWidth;
/*  582 */     float v2 = srcY * invTexHeight;
/*      */     
/*  584 */     if (flipX) {
/*  585 */       float tmp = u;
/*  586 */       u = u2;
/*  587 */       u2 = tmp;
/*      */     } 
/*      */     
/*  590 */     if (flipY) {
/*  591 */       float tmp = v;
/*  592 */       v = v2;
/*  593 */       v2 = tmp;
/*      */     } 
/*      */     
/*  596 */     tempVertices[0] = x1;
/*  597 */     tempVertices[1] = y1;
/*  598 */     tempVertices[2] = this.colorPacked;
/*  599 */     tempVertices[3] = u;
/*  600 */     tempVertices[4] = v;
/*      */     
/*  602 */     tempVertices[5] = x2;
/*  603 */     tempVertices[6] = y2;
/*  604 */     tempVertices[7] = this.colorPacked;
/*  605 */     tempVertices[8] = u;
/*  606 */     tempVertices[9] = v2;
/*      */     
/*  608 */     tempVertices[10] = x3;
/*  609 */     tempVertices[11] = y3;
/*  610 */     tempVertices[12] = this.colorPacked;
/*  611 */     tempVertices[13] = u2;
/*  612 */     tempVertices[14] = v2;
/*      */     
/*  614 */     if (this.mesh.getNumIndices() > 0) {
/*  615 */       tempVertices[15] = x4;
/*  616 */       tempVertices[16] = y4;
/*  617 */       tempVertices[17] = this.colorPacked;
/*  618 */       tempVertices[18] = u2;
/*  619 */       tempVertices[19] = v;
/*  620 */       add(texture, tempVertices, 0, 20);
/*      */     } else {
/*  622 */       tempVertices[15] = x3;
/*  623 */       tempVertices[16] = y3;
/*  624 */       tempVertices[17] = this.colorPacked;
/*  625 */       tempVertices[18] = u2;
/*  626 */       tempVertices[19] = v2;
/*      */       
/*  628 */       tempVertices[20] = x4;
/*  629 */       tempVertices[21] = y4;
/*  630 */       tempVertices[22] = this.colorPacked;
/*  631 */       tempVertices[23] = u2;
/*  632 */       tempVertices[24] = v;
/*      */       
/*  634 */       tempVertices[25] = x1;
/*  635 */       tempVertices[26] = y1;
/*  636 */       tempVertices[27] = this.colorPacked;
/*  637 */       tempVertices[28] = u;
/*  638 */       tempVertices[29] = v;
/*  639 */       add(texture, tempVertices, 0, 30);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void add(TextureRegion region, float x, float y) {
/*  645 */     add(region, x, y, region.getRegionWidth(), region.getRegionHeight());
/*      */   }
/*      */ 
/*      */   
/*      */   public void add(TextureRegion region, float x, float y, float width, float height) {
/*  650 */     float fx2 = x + width;
/*  651 */     float fy2 = y + height;
/*  652 */     float u = region.u;
/*  653 */     float v = region.v2;
/*  654 */     float u2 = region.u2;
/*  655 */     float v2 = region.v;
/*      */     
/*  657 */     tempVertices[0] = x;
/*  658 */     tempVertices[1] = y;
/*  659 */     tempVertices[2] = this.colorPacked;
/*  660 */     tempVertices[3] = u;
/*  661 */     tempVertices[4] = v;
/*      */     
/*  663 */     tempVertices[5] = x;
/*  664 */     tempVertices[6] = fy2;
/*  665 */     tempVertices[7] = this.colorPacked;
/*  666 */     tempVertices[8] = u;
/*  667 */     tempVertices[9] = v2;
/*      */     
/*  669 */     tempVertices[10] = fx2;
/*  670 */     tempVertices[11] = fy2;
/*  671 */     tempVertices[12] = this.colorPacked;
/*  672 */     tempVertices[13] = u2;
/*  673 */     tempVertices[14] = v2;
/*      */     
/*  675 */     if (this.mesh.getNumIndices() > 0) {
/*  676 */       tempVertices[15] = fx2;
/*  677 */       tempVertices[16] = y;
/*  678 */       tempVertices[17] = this.colorPacked;
/*  679 */       tempVertices[18] = u2;
/*  680 */       tempVertices[19] = v;
/*  681 */       add(region.texture, tempVertices, 0, 20);
/*      */     } else {
/*  683 */       tempVertices[15] = fx2;
/*  684 */       tempVertices[16] = fy2;
/*  685 */       tempVertices[17] = this.colorPacked;
/*  686 */       tempVertices[18] = u2;
/*  687 */       tempVertices[19] = v2;
/*      */       
/*  689 */       tempVertices[20] = fx2;
/*  690 */       tempVertices[21] = y;
/*  691 */       tempVertices[22] = this.colorPacked;
/*  692 */       tempVertices[23] = u2;
/*  693 */       tempVertices[24] = v;
/*      */       
/*  695 */       tempVertices[25] = x;
/*  696 */       tempVertices[26] = y;
/*  697 */       tempVertices[27] = this.colorPacked;
/*  698 */       tempVertices[28] = u;
/*  699 */       tempVertices[29] = v;
/*  700 */       add(region.texture, tempVertices, 0, 30);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void add(TextureRegion region, float x, float y, float originX, float originY, float width, float height, float scaleX, float scaleY, float rotation) {
/*  709 */     float x1, y1, x2, y2, x3, y3, x4, y4, worldOriginX = x + originX;
/*  710 */     float worldOriginY = y + originY;
/*  711 */     float fx = -originX;
/*  712 */     float fy = -originY;
/*  713 */     float fx2 = width - originX;
/*  714 */     float fy2 = height - originY;
/*      */ 
/*      */     
/*  717 */     if (scaleX != 1.0F || scaleY != 1.0F) {
/*  718 */       fx *= scaleX;
/*  719 */       fy *= scaleY;
/*  720 */       fx2 *= scaleX;
/*  721 */       fy2 *= scaleY;
/*      */     } 
/*      */ 
/*      */     
/*  725 */     float p1x = fx;
/*  726 */     float p1y = fy;
/*  727 */     float p2x = fx;
/*  728 */     float p2y = fy2;
/*  729 */     float p3x = fx2;
/*  730 */     float p3y = fy2;
/*  731 */     float p4x = fx2;
/*  732 */     float p4y = fy;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  744 */     if (rotation != 0.0F) {
/*  745 */       float cos = MathUtils.cosDeg(rotation);
/*  746 */       float sin = MathUtils.sinDeg(rotation);
/*      */       
/*  748 */       x1 = cos * p1x - sin * p1y;
/*  749 */       y1 = sin * p1x + cos * p1y;
/*      */       
/*  751 */       x2 = cos * p2x - sin * p2y;
/*  752 */       y2 = sin * p2x + cos * p2y;
/*      */       
/*  754 */       x3 = cos * p3x - sin * p3y;
/*  755 */       y3 = sin * p3x + cos * p3y;
/*      */       
/*  757 */       x4 = x1 + x3 - x2;
/*  758 */       y4 = y3 - y2 - y1;
/*      */     } else {
/*  760 */       x1 = p1x;
/*  761 */       y1 = p1y;
/*      */       
/*  763 */       x2 = p2x;
/*  764 */       y2 = p2y;
/*      */       
/*  766 */       x3 = p3x;
/*  767 */       y3 = p3y;
/*      */       
/*  769 */       x4 = p4x;
/*  770 */       y4 = p4y;
/*      */     } 
/*      */     
/*  773 */     x1 += worldOriginX;
/*  774 */     y1 += worldOriginY;
/*  775 */     x2 += worldOriginX;
/*  776 */     y2 += worldOriginY;
/*  777 */     x3 += worldOriginX;
/*  778 */     y3 += worldOriginY;
/*  779 */     x4 += worldOriginX;
/*  780 */     y4 += worldOriginY;
/*      */     
/*  782 */     float u = region.u;
/*  783 */     float v = region.v2;
/*  784 */     float u2 = region.u2;
/*  785 */     float v2 = region.v;
/*      */     
/*  787 */     tempVertices[0] = x1;
/*  788 */     tempVertices[1] = y1;
/*  789 */     tempVertices[2] = this.colorPacked;
/*  790 */     tempVertices[3] = u;
/*  791 */     tempVertices[4] = v;
/*      */     
/*  793 */     tempVertices[5] = x2;
/*  794 */     tempVertices[6] = y2;
/*  795 */     tempVertices[7] = this.colorPacked;
/*  796 */     tempVertices[8] = u;
/*  797 */     tempVertices[9] = v2;
/*      */     
/*  799 */     tempVertices[10] = x3;
/*  800 */     tempVertices[11] = y3;
/*  801 */     tempVertices[12] = this.colorPacked;
/*  802 */     tempVertices[13] = u2;
/*  803 */     tempVertices[14] = v2;
/*      */     
/*  805 */     if (this.mesh.getNumIndices() > 0) {
/*  806 */       tempVertices[15] = x4;
/*  807 */       tempVertices[16] = y4;
/*  808 */       tempVertices[17] = this.colorPacked;
/*  809 */       tempVertices[18] = u2;
/*  810 */       tempVertices[19] = v;
/*  811 */       add(region.texture, tempVertices, 0, 20);
/*      */     } else {
/*  813 */       tempVertices[15] = x3;
/*  814 */       tempVertices[16] = y3;
/*  815 */       tempVertices[17] = this.colorPacked;
/*  816 */       tempVertices[18] = u2;
/*  817 */       tempVertices[19] = v2;
/*      */       
/*  819 */       tempVertices[20] = x4;
/*  820 */       tempVertices[21] = y4;
/*  821 */       tempVertices[22] = this.colorPacked;
/*  822 */       tempVertices[23] = u2;
/*  823 */       tempVertices[24] = v;
/*      */       
/*  825 */       tempVertices[25] = x1;
/*  826 */       tempVertices[26] = y1;
/*  827 */       tempVertices[27] = this.colorPacked;
/*  828 */       tempVertices[28] = u;
/*  829 */       tempVertices[29] = v;
/*  830 */       add(region.texture, tempVertices, 0, 30);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void add(Sprite sprite) {
/*  836 */     if (this.mesh.getNumIndices() > 0) {
/*  837 */       add(sprite.getTexture(), sprite.getVertices(), 0, 20);
/*      */       
/*      */       return;
/*      */     } 
/*  841 */     float[] spriteVertices = sprite.getVertices();
/*  842 */     System.arraycopy(spriteVertices, 0, tempVertices, 0, 15);
/*  843 */     System.arraycopy(spriteVertices, 10, tempVertices, 15, 5);
/*  844 */     System.arraycopy(spriteVertices, 15, tempVertices, 20, 5);
/*  845 */     System.arraycopy(spriteVertices, 0, tempVertices, 25, 5);
/*  846 */     add(sprite.getTexture(), tempVertices, 0, 30);
/*      */   }
/*      */ 
/*      */   
/*      */   public void begin() {
/*  851 */     if (this.drawing) throw new IllegalStateException("end must be called before begin."); 
/*  852 */     if (this.currentCache != null) throw new IllegalStateException("endCache must be called before begin"); 
/*  853 */     this.renderCalls = 0;
/*  854 */     this.combinedMatrix.set(this.projectionMatrix).mul(this.transformMatrix);
/*      */     
/*  856 */     Gdx.gl20.glDepthMask(false);
/*      */     
/*  858 */     if (this.customShader != null) {
/*  859 */       this.customShader.bind();
/*  860 */       this.customShader.setUniformMatrix("u_proj", this.projectionMatrix);
/*  861 */       this.customShader.setUniformMatrix("u_trans", this.transformMatrix);
/*  862 */       this.customShader.setUniformMatrix("u_projTrans", this.combinedMatrix);
/*  863 */       this.customShader.setUniformi("u_texture", 0);
/*  864 */       this.mesh.bind(this.customShader);
/*      */     } else {
/*  866 */       this.shader.bind();
/*  867 */       this.shader.setUniformMatrix("u_projectionViewMatrix", this.combinedMatrix);
/*  868 */       this.shader.setUniformi("u_texture", 0);
/*  869 */       this.mesh.bind(this.shader);
/*      */     } 
/*  871 */     this.drawing = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void end() {
/*  876 */     if (!this.drawing) throw new IllegalStateException("begin must be called before end."); 
/*  877 */     this.drawing = false;
/*      */     
/*  879 */     GL20 gl = Gdx.gl20;
/*  880 */     gl.glDepthMask(true);
/*  881 */     if (this.customShader != null) {
/*  882 */       this.mesh.unbind(this.customShader);
/*      */     } else {
/*  884 */       this.mesh.unbind(this.shader);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void draw(int cacheID) {
/*  889 */     if (!this.drawing) throw new IllegalStateException("SpriteCache.begin must be called before draw.");
/*      */     
/*  891 */     Cache cache = (Cache)this.caches.get(cacheID);
/*  892 */     int verticesPerImage = (this.mesh.getNumIndices() > 0) ? 4 : 6;
/*  893 */     int offset = cache.offset / verticesPerImage * 5 * 6;
/*  894 */     Texture[] textures = cache.textures;
/*  895 */     int[] counts = cache.counts;
/*  896 */     int textureCount = cache.textureCount;
/*  897 */     for (int i = 0; i < textureCount; i++) {
/*  898 */       int count = counts[i];
/*  899 */       textures[i].bind();
/*  900 */       if (this.customShader != null) {
/*  901 */         this.mesh.render(this.customShader, 4, offset, count);
/*      */       } else {
/*  903 */         this.mesh.render(this.shader, 4, offset, count);
/*  904 */       }  offset += count;
/*      */     } 
/*  906 */     this.renderCalls += textureCount;
/*  907 */     this.totalRenderCalls += textureCount;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void draw(int cacheID, int offset, int length) {
/*  914 */     if (!this.drawing) throw new IllegalStateException("SpriteCache.begin must be called before draw.");
/*      */     
/*  916 */     Cache cache = (Cache)this.caches.get(cacheID);
/*  917 */     int verticesPerImage = (this.mesh.getNumIndices() > 0) ? 4 : 6;
/*  918 */     offset = cache.offset / verticesPerImage * 5 * 6 + offset * 6;
/*  919 */     length *= 6;
/*  920 */     Texture[] textures = cache.textures;
/*  921 */     int[] counts = cache.counts;
/*  922 */     int textureCount = cache.textureCount;
/*  923 */     for (int i = 0; i < textureCount; i++) {
/*  924 */       textures[i].bind();
/*  925 */       int count = counts[i];
/*  926 */       if (count > length) {
/*  927 */         i = textureCount;
/*  928 */         count = length;
/*      */       } else {
/*  930 */         length -= count;
/*  931 */       }  if (this.customShader != null) {
/*  932 */         this.mesh.render(this.customShader, 4, offset, count);
/*      */       } else {
/*  934 */         this.mesh.render(this.shader, 4, offset, count);
/*  935 */       }  offset += count;
/*      */     } 
/*  937 */     this.renderCalls += cache.textureCount;
/*  938 */     this.totalRenderCalls += textureCount;
/*      */   }
/*      */ 
/*      */   
/*      */   public void dispose() {
/*  943 */     this.mesh.dispose();
/*  944 */     if (this.shader != null) this.shader.dispose(); 
/*      */   }
/*      */   
/*      */   public Matrix4 getProjectionMatrix() {
/*  948 */     return this.projectionMatrix;
/*      */   }
/*      */   
/*      */   public void setProjectionMatrix(Matrix4 projection) {
/*  952 */     if (this.drawing) throw new IllegalStateException("Can't set the matrix within begin/end."); 
/*  953 */     this.projectionMatrix.set(projection);
/*      */   }
/*      */   
/*      */   public Matrix4 getTransformMatrix() {
/*  957 */     return this.transformMatrix;
/*      */   }
/*      */   
/*      */   public void setTransformMatrix(Matrix4 transform) {
/*  961 */     if (this.drawing) throw new IllegalStateException("Can't set the matrix within begin/end."); 
/*  962 */     this.transformMatrix.set(transform);
/*      */   }
/*      */   
/*      */   private static class Cache {
/*      */     final int id;
/*      */     final int offset;
/*      */     int maxCount;
/*      */     int textureCount;
/*      */     Texture[] textures;
/*      */     int[] counts;
/*      */     
/*      */     public Cache(int id, int offset) {
/*  974 */       this.id = id;
/*  975 */       this.offset = offset;
/*      */     }
/*      */   }
/*      */   
/*      */   static ShaderProgram createDefaultShader() {
/*  980 */     String vertexShader = "attribute vec4 a_position;\nattribute vec4 a_color;\nattribute vec2 a_texCoord0;\nuniform mat4 u_projectionViewMatrix;\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\n\nvoid main()\n{\n   v_color = a_color;\n   v_color.a = v_color.a * (255.0/254.0);\n   v_texCoords = a_texCoord0;\n   gl_Position =  u_projectionViewMatrix * a_position;\n}\n";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  994 */     String fragmentShader = "#ifdef GL_ES\nprecision mediump float;\n#endif\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\nvoid main()\n{\n  gl_FragColor = v_color * texture2D(u_texture, v_texCoords);\n}";
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1004 */     ShaderProgram shader = new ShaderProgram(vertexShader, fragmentShader);
/* 1005 */     if (!shader.isCompiled()) throw new IllegalArgumentException("Error compiling shader: " + shader.getLog()); 
/* 1006 */     return shader;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setShader(ShaderProgram shader) {
/* 1019 */     this.customShader = shader;
/*      */   }
/*      */ 
/*      */   
/*      */   public ShaderProgram getCustomShader() {
/* 1024 */     return this.customShader;
/*      */   }
/*      */   
/*      */   public boolean isDrawing() {
/* 1028 */     return this.drawing;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\SpriteCache.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */