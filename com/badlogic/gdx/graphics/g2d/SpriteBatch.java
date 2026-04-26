/*      */ package com.badlogic.gdx.graphics.g2d;
/*      */ 
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.GL20;
/*      */ import com.badlogic.gdx.graphics.Mesh;
/*      */ import com.badlogic.gdx.graphics.Texture;
/*      */ import com.badlogic.gdx.graphics.VertexAttribute;
/*      */ import com.badlogic.gdx.graphics.glutils.ShaderProgram;
/*      */ import com.badlogic.gdx.math.Affine2;
/*      */ import com.badlogic.gdx.math.MathUtils;
/*      */ import com.badlogic.gdx.math.Matrix4;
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
/*      */ public class SpriteBatch
/*      */   implements Batch
/*      */ {
/*      */   @Deprecated
/*   41 */   public static Mesh.VertexDataType defaultVertexDataType = Mesh.VertexDataType.VertexArray;
/*      */   
/*      */   private Mesh mesh;
/*      */   
/*      */   final float[] vertices;
/*   46 */   int idx = 0;
/*   47 */   Texture lastTexture = null;
/*   48 */   float invTexWidth = 0.0F; float invTexHeight = 0.0F;
/*      */   
/*      */   boolean drawing = false;
/*      */   
/*   52 */   private final Matrix4 transformMatrix = new Matrix4();
/*   53 */   private final Matrix4 projectionMatrix = new Matrix4();
/*   54 */   private final Matrix4 combinedMatrix = new Matrix4();
/*      */   
/*      */   private boolean blendingDisabled = false;
/*   57 */   private int blendSrcFunc = 770;
/*   58 */   private int blendDstFunc = 771;
/*   59 */   private int blendSrcFuncAlpha = 770;
/*   60 */   private int blendDstFuncAlpha = 771;
/*      */   
/*      */   private final ShaderProgram shader;
/*   63 */   private ShaderProgram customShader = null;
/*      */   
/*      */   private boolean ownsShader;
/*   66 */   private final Color color = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*   67 */   float colorPacked = Color.WHITE_FLOAT_BITS;
/*      */ 
/*      */   
/*   70 */   public int renderCalls = 0;
/*      */ 
/*      */   
/*   73 */   public int totalRenderCalls = 0;
/*      */ 
/*      */   
/*   76 */   public int maxSpritesInBatch = 0;
/*      */ 
/*      */ 
/*      */   
/*      */   public SpriteBatch() {
/*   81 */     this(1000, null);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public SpriteBatch(int size) {
/*   87 */     this(size, null);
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
/*      */   public SpriteBatch(int size, ShaderProgram defaultShader) {
/*  100 */     if (size > 8191) throw new IllegalArgumentException("Can't have more than 8191 sprites per batch: " + size);
/*      */     
/*  102 */     Mesh.VertexDataType vertexDataType = (Gdx.gl30 != null) ? Mesh.VertexDataType.VertexBufferObjectWithVAO : defaultVertexDataType;
/*      */     
/*  104 */     this.mesh = new Mesh(vertexDataType, false, size * 4, size * 6, new VertexAttribute[] { new VertexAttribute(1, 2, "a_position"), new VertexAttribute(4, 4, "a_color"), new VertexAttribute(16, 2, "a_texCoord0") });
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  109 */     this.projectionMatrix.setToOrtho2D(0.0F, 0.0F, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
/*      */     
/*  111 */     this.vertices = new float[size * 20];
/*      */     
/*  113 */     int len = size * 6;
/*  114 */     short[] indices = new short[len];
/*  115 */     short j = 0;
/*  116 */     for (int i = 0; i < len; i += 6, j = (short)(j + 4)) {
/*  117 */       indices[i] = j;
/*  118 */       indices[i + 1] = (short)(j + 1);
/*  119 */       indices[i + 2] = (short)(j + 2);
/*  120 */       indices[i + 3] = (short)(j + 2);
/*  121 */       indices[i + 4] = (short)(j + 3);
/*  122 */       indices[i + 5] = j;
/*      */     } 
/*  124 */     this.mesh.setIndices(indices);
/*      */     
/*  126 */     if (defaultShader == null) {
/*  127 */       this.shader = createDefaultShader();
/*  128 */       this.ownsShader = true;
/*      */     } else {
/*  130 */       this.shader = defaultShader;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static ShaderProgram createDefaultShader() {
/*  135 */     String vertexShader = "attribute vec4 a_position;\nattribute vec4 a_color;\nattribute vec2 a_texCoord0;\nuniform mat4 u_projTrans;\nvarying vec4 v_color;\nvarying vec2 v_texCoords;\n\nvoid main()\n{\n   v_color = a_color;\n   v_color.a = v_color.a * (255.0/254.0);\n   v_texCoords = a_texCoord0;\n   gl_Position =  u_projTrans * a_position;\n}\n";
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
/*  149 */     String fragmentShader = "#ifdef GL_ES\n#define LOWP lowp\nprecision mediump float;\n#else\n#define LOWP \n#endif\nvarying LOWP vec4 v_color;\nvarying vec2 v_texCoords;\nuniform sampler2D u_texture;\nvoid main()\n{\n  gl_FragColor = v_color * texture2D(u_texture, v_texCoords);\n}";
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
/*  163 */     ShaderProgram shader = new ShaderProgram(vertexShader, fragmentShader);
/*  164 */     if (!shader.isCompiled()) throw new IllegalArgumentException("Error compiling shader: " + shader.getLog()); 
/*  165 */     return shader;
/*      */   }
/*      */ 
/*      */   
/*      */   public void begin() {
/*  170 */     if (this.drawing) throw new IllegalStateException("SpriteBatch.end must be called before begin."); 
/*  171 */     this.renderCalls = 0;
/*      */     
/*  173 */     Gdx.gl.glDepthMask(false);
/*  174 */     if (this.customShader != null) {
/*  175 */       this.customShader.bind();
/*      */     } else {
/*  177 */       this.shader.bind();
/*  178 */     }  setupMatrices();
/*      */     
/*  180 */     this.drawing = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void end() {
/*  185 */     if (!this.drawing) throw new IllegalStateException("SpriteBatch.begin must be called before end."); 
/*  186 */     if (this.idx > 0) flush(); 
/*  187 */     this.lastTexture = null;
/*  188 */     this.drawing = false;
/*      */     
/*  190 */     GL20 gl = Gdx.gl;
/*  191 */     gl.glDepthMask(true);
/*  192 */     if (isBlendingEnabled()) gl.glDisable(3042);
/*      */   
/*      */   }
/*      */   
/*      */   public void setColor(Color tint) {
/*  197 */     this.color.set(tint);
/*  198 */     this.colorPacked = tint.toFloatBits();
/*      */   }
/*      */ 
/*      */   
/*      */   public void setColor(float r, float g, float b, float a) {
/*  203 */     this.color.set(r, g, b, a);
/*  204 */     this.colorPacked = this.color.toFloatBits();
/*      */   }
/*      */ 
/*      */   
/*      */   public Color getColor() {
/*  209 */     return this.color;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setPackedColor(float packedColor) {
/*  214 */     Color.abgr8888ToColor(this.color, packedColor);
/*  215 */     this.colorPacked = packedColor;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getPackedColor() {
/*  220 */     return this.colorPacked;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(Texture texture, float x, float y, float originX, float originY, float width, float height, float scaleX, float scaleY, float rotation, int srcX, int srcY, int srcWidth, int srcHeight, boolean flipX, boolean flipY) {
/*      */     float x1, y1, x2, y2, x3, y3, x4, y4;
/*  226 */     if (!this.drawing) throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
/*      */     
/*  228 */     float[] vertices = this.vertices;
/*      */     
/*  230 */     if (texture != this.lastTexture) {
/*  231 */       switchTexture(texture);
/*  232 */     } else if (this.idx == vertices.length) {
/*  233 */       flush();
/*      */     } 
/*      */     
/*  236 */     float worldOriginX = x + originX;
/*  237 */     float worldOriginY = y + originY;
/*  238 */     float fx = -originX;
/*  239 */     float fy = -originY;
/*  240 */     float fx2 = width - originX;
/*  241 */     float fy2 = height - originY;
/*      */ 
/*      */     
/*  244 */     if (scaleX != 1.0F || scaleY != 1.0F) {
/*  245 */       fx *= scaleX;
/*  246 */       fy *= scaleY;
/*  247 */       fx2 *= scaleX;
/*  248 */       fy2 *= scaleY;
/*      */     } 
/*      */ 
/*      */     
/*  252 */     float p1x = fx;
/*  253 */     float p1y = fy;
/*  254 */     float p2x = fx;
/*  255 */     float p2y = fy2;
/*  256 */     float p3x = fx2;
/*  257 */     float p3y = fy2;
/*  258 */     float p4x = fx2;
/*  259 */     float p4y = fy;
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
/*  271 */     if (rotation != 0.0F) {
/*  272 */       float cos = MathUtils.cosDeg(rotation);
/*  273 */       float sin = MathUtils.sinDeg(rotation);
/*      */       
/*  275 */       x1 = cos * p1x - sin * p1y;
/*  276 */       y1 = sin * p1x + cos * p1y;
/*      */       
/*  278 */       x2 = cos * p2x - sin * p2y;
/*  279 */       y2 = sin * p2x + cos * p2y;
/*      */       
/*  281 */       x3 = cos * p3x - sin * p3y;
/*  282 */       y3 = sin * p3x + cos * p3y;
/*      */       
/*  284 */       x4 = x1 + x3 - x2;
/*  285 */       y4 = y3 - y2 - y1;
/*      */     } else {
/*  287 */       x1 = p1x;
/*  288 */       y1 = p1y;
/*      */       
/*  290 */       x2 = p2x;
/*  291 */       y2 = p2y;
/*      */       
/*  293 */       x3 = p3x;
/*  294 */       y3 = p3y;
/*      */       
/*  296 */       x4 = p4x;
/*  297 */       y4 = p4y;
/*      */     } 
/*      */     
/*  300 */     x1 += worldOriginX;
/*  301 */     y1 += worldOriginY;
/*  302 */     x2 += worldOriginX;
/*  303 */     y2 += worldOriginY;
/*  304 */     x3 += worldOriginX;
/*  305 */     y3 += worldOriginY;
/*  306 */     x4 += worldOriginX;
/*  307 */     y4 += worldOriginY;
/*      */     
/*  309 */     float u = srcX * this.invTexWidth;
/*  310 */     float v = (srcY + srcHeight) * this.invTexHeight;
/*  311 */     float u2 = (srcX + srcWidth) * this.invTexWidth;
/*  312 */     float v2 = srcY * this.invTexHeight;
/*      */     
/*  314 */     if (flipX) {
/*  315 */       float tmp = u;
/*  316 */       u = u2;
/*  317 */       u2 = tmp;
/*      */     } 
/*      */     
/*  320 */     if (flipY) {
/*  321 */       float tmp = v;
/*  322 */       v = v2;
/*  323 */       v2 = tmp;
/*      */     } 
/*      */     
/*  326 */     float color = this.colorPacked;
/*  327 */     int idx = this.idx;
/*  328 */     vertices[idx] = x1;
/*  329 */     vertices[idx + 1] = y1;
/*  330 */     vertices[idx + 2] = color;
/*  331 */     vertices[idx + 3] = u;
/*  332 */     vertices[idx + 4] = v;
/*      */     
/*  334 */     vertices[idx + 5] = x2;
/*  335 */     vertices[idx + 6] = y2;
/*  336 */     vertices[idx + 7] = color;
/*  337 */     vertices[idx + 8] = u;
/*  338 */     vertices[idx + 9] = v2;
/*      */     
/*  340 */     vertices[idx + 10] = x3;
/*  341 */     vertices[idx + 11] = y3;
/*  342 */     vertices[idx + 12] = color;
/*  343 */     vertices[idx + 13] = u2;
/*  344 */     vertices[idx + 14] = v2;
/*      */     
/*  346 */     vertices[idx + 15] = x4;
/*  347 */     vertices[idx + 16] = y4;
/*  348 */     vertices[idx + 17] = color;
/*  349 */     vertices[idx + 18] = u2;
/*  350 */     vertices[idx + 19] = v;
/*  351 */     this.idx = idx + 20;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void draw(Texture texture, float x, float y, float width, float height, int srcX, int srcY, int srcWidth, int srcHeight, boolean flipX, boolean flipY) {
/*  357 */     if (!this.drawing) throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
/*      */     
/*  359 */     float[] vertices = this.vertices;
/*      */     
/*  361 */     if (texture != this.lastTexture) {
/*  362 */       switchTexture(texture);
/*  363 */     } else if (this.idx == vertices.length) {
/*  364 */       flush();
/*      */     } 
/*  366 */     float u = srcX * this.invTexWidth;
/*  367 */     float v = (srcY + srcHeight) * this.invTexHeight;
/*  368 */     float u2 = (srcX + srcWidth) * this.invTexWidth;
/*  369 */     float v2 = srcY * this.invTexHeight;
/*  370 */     float fx2 = x + width;
/*  371 */     float fy2 = y + height;
/*      */     
/*  373 */     if (flipX) {
/*  374 */       float tmp = u;
/*  375 */       u = u2;
/*  376 */       u2 = tmp;
/*      */     } 
/*      */     
/*  379 */     if (flipY) {
/*  380 */       float tmp = v;
/*  381 */       v = v2;
/*  382 */       v2 = tmp;
/*      */     } 
/*      */     
/*  385 */     float color = this.colorPacked;
/*  386 */     int idx = this.idx;
/*  387 */     vertices[idx] = x;
/*  388 */     vertices[idx + 1] = y;
/*  389 */     vertices[idx + 2] = color;
/*  390 */     vertices[idx + 3] = u;
/*  391 */     vertices[idx + 4] = v;
/*      */     
/*  393 */     vertices[idx + 5] = x;
/*  394 */     vertices[idx + 6] = fy2;
/*  395 */     vertices[idx + 7] = color;
/*  396 */     vertices[idx + 8] = u;
/*  397 */     vertices[idx + 9] = v2;
/*      */     
/*  399 */     vertices[idx + 10] = fx2;
/*  400 */     vertices[idx + 11] = fy2;
/*  401 */     vertices[idx + 12] = color;
/*  402 */     vertices[idx + 13] = u2;
/*  403 */     vertices[idx + 14] = v2;
/*      */     
/*  405 */     vertices[idx + 15] = fx2;
/*  406 */     vertices[idx + 16] = y;
/*  407 */     vertices[idx + 17] = color;
/*  408 */     vertices[idx + 18] = u2;
/*  409 */     vertices[idx + 19] = v;
/*  410 */     this.idx = idx + 20;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(Texture texture, float x, float y, int srcX, int srcY, int srcWidth, int srcHeight) {
/*  415 */     if (!this.drawing) throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
/*      */     
/*  417 */     float[] vertices = this.vertices;
/*      */     
/*  419 */     if (texture != this.lastTexture) {
/*  420 */       switchTexture(texture);
/*  421 */     } else if (this.idx == vertices.length) {
/*  422 */       flush();
/*      */     } 
/*  424 */     float u = srcX * this.invTexWidth;
/*  425 */     float v = (srcY + srcHeight) * this.invTexHeight;
/*  426 */     float u2 = (srcX + srcWidth) * this.invTexWidth;
/*  427 */     float v2 = srcY * this.invTexHeight;
/*  428 */     float fx2 = x + srcWidth;
/*  429 */     float fy2 = y + srcHeight;
/*      */     
/*  431 */     float color = this.colorPacked;
/*  432 */     int idx = this.idx;
/*  433 */     vertices[idx] = x;
/*  434 */     vertices[idx + 1] = y;
/*  435 */     vertices[idx + 2] = color;
/*  436 */     vertices[idx + 3] = u;
/*  437 */     vertices[idx + 4] = v;
/*      */     
/*  439 */     vertices[idx + 5] = x;
/*  440 */     vertices[idx + 6] = fy2;
/*  441 */     vertices[idx + 7] = color;
/*  442 */     vertices[idx + 8] = u;
/*  443 */     vertices[idx + 9] = v2;
/*      */     
/*  445 */     vertices[idx + 10] = fx2;
/*  446 */     vertices[idx + 11] = fy2;
/*  447 */     vertices[idx + 12] = color;
/*  448 */     vertices[idx + 13] = u2;
/*  449 */     vertices[idx + 14] = v2;
/*      */     
/*  451 */     vertices[idx + 15] = fx2;
/*  452 */     vertices[idx + 16] = y;
/*  453 */     vertices[idx + 17] = color;
/*  454 */     vertices[idx + 18] = u2;
/*  455 */     vertices[idx + 19] = v;
/*  456 */     this.idx = idx + 20;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(Texture texture, float x, float y, float width, float height, float u, float v, float u2, float v2) {
/*  461 */     if (!this.drawing) throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
/*      */     
/*  463 */     float[] vertices = this.vertices;
/*      */     
/*  465 */     if (texture != this.lastTexture) {
/*  466 */       switchTexture(texture);
/*  467 */     } else if (this.idx == vertices.length) {
/*  468 */       flush();
/*      */     } 
/*  470 */     float fx2 = x + width;
/*  471 */     float fy2 = y + height;
/*      */     
/*  473 */     float color = this.colorPacked;
/*  474 */     int idx = this.idx;
/*  475 */     vertices[idx] = x;
/*  476 */     vertices[idx + 1] = y;
/*  477 */     vertices[idx + 2] = color;
/*  478 */     vertices[idx + 3] = u;
/*  479 */     vertices[idx + 4] = v;
/*      */     
/*  481 */     vertices[idx + 5] = x;
/*  482 */     vertices[idx + 6] = fy2;
/*  483 */     vertices[idx + 7] = color;
/*  484 */     vertices[idx + 8] = u;
/*  485 */     vertices[idx + 9] = v2;
/*      */     
/*  487 */     vertices[idx + 10] = fx2;
/*  488 */     vertices[idx + 11] = fy2;
/*  489 */     vertices[idx + 12] = color;
/*  490 */     vertices[idx + 13] = u2;
/*  491 */     vertices[idx + 14] = v2;
/*      */     
/*  493 */     vertices[idx + 15] = fx2;
/*  494 */     vertices[idx + 16] = y;
/*  495 */     vertices[idx + 17] = color;
/*  496 */     vertices[idx + 18] = u2;
/*  497 */     vertices[idx + 19] = v;
/*  498 */     this.idx = idx + 20;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(Texture texture, float x, float y) {
/*  503 */     draw(texture, x, y, texture.getWidth(), texture.getHeight());
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(Texture texture, float x, float y, float width, float height) {
/*  508 */     if (!this.drawing) throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
/*      */     
/*  510 */     float[] vertices = this.vertices;
/*      */     
/*  512 */     if (texture != this.lastTexture) {
/*  513 */       switchTexture(texture);
/*  514 */     } else if (this.idx == vertices.length) {
/*  515 */       flush();
/*      */     } 
/*  517 */     float fx2 = x + width;
/*  518 */     float fy2 = y + height;
/*  519 */     float u = 0.0F;
/*  520 */     float v = 1.0F;
/*  521 */     float u2 = 1.0F;
/*  522 */     float v2 = 0.0F;
/*      */     
/*  524 */     float color = this.colorPacked;
/*  525 */     int idx = this.idx;
/*  526 */     vertices[idx] = x;
/*  527 */     vertices[idx + 1] = y;
/*  528 */     vertices[idx + 2] = color;
/*  529 */     vertices[idx + 3] = 0.0F;
/*  530 */     vertices[idx + 4] = 1.0F;
/*      */     
/*  532 */     vertices[idx + 5] = x;
/*  533 */     vertices[idx + 6] = fy2;
/*  534 */     vertices[idx + 7] = color;
/*  535 */     vertices[idx + 8] = 0.0F;
/*  536 */     vertices[idx + 9] = 0.0F;
/*      */     
/*  538 */     vertices[idx + 10] = fx2;
/*  539 */     vertices[idx + 11] = fy2;
/*  540 */     vertices[idx + 12] = color;
/*  541 */     vertices[idx + 13] = 1.0F;
/*  542 */     vertices[idx + 14] = 0.0F;
/*      */     
/*  544 */     vertices[idx + 15] = fx2;
/*  545 */     vertices[idx + 16] = y;
/*  546 */     vertices[idx + 17] = color;
/*  547 */     vertices[idx + 18] = 1.0F;
/*  548 */     vertices[idx + 19] = 1.0F;
/*  549 */     this.idx = idx + 20;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(Texture texture, float[] spriteVertices, int offset, int count) {
/*  554 */     if (!this.drawing) throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
/*      */     
/*  556 */     int verticesLength = this.vertices.length;
/*  557 */     int remainingVertices = verticesLength;
/*  558 */     if (texture != this.lastTexture) {
/*  559 */       switchTexture(texture);
/*      */     } else {
/*  561 */       remainingVertices -= this.idx;
/*  562 */       if (remainingVertices == 0) {
/*  563 */         flush();
/*  564 */         remainingVertices = verticesLength;
/*      */       } 
/*      */     } 
/*  567 */     int copyCount = Math.min(remainingVertices, count);
/*      */     
/*  569 */     System.arraycopy(spriteVertices, offset, this.vertices, this.idx, copyCount);
/*  570 */     this.idx += copyCount;
/*  571 */     count -= copyCount;
/*  572 */     while (count > 0) {
/*  573 */       offset += copyCount;
/*  574 */       flush();
/*  575 */       copyCount = Math.min(verticesLength, count);
/*  576 */       System.arraycopy(spriteVertices, offset, this.vertices, 0, copyCount);
/*  577 */       this.idx += copyCount;
/*  578 */       count -= copyCount;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(TextureRegion region, float x, float y) {
/*  584 */     draw(region, x, y, region.getRegionWidth(), region.getRegionHeight());
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(TextureRegion region, float x, float y, float width, float height) {
/*  589 */     if (!this.drawing) throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
/*      */     
/*  591 */     float[] vertices = this.vertices;
/*      */     
/*  593 */     Texture texture = region.texture;
/*  594 */     if (texture != this.lastTexture) {
/*  595 */       switchTexture(texture);
/*  596 */     } else if (this.idx == vertices.length) {
/*  597 */       flush();
/*      */     } 
/*  599 */     float fx2 = x + width;
/*  600 */     float fy2 = y + height;
/*  601 */     float u = region.u;
/*  602 */     float v = region.v2;
/*  603 */     float u2 = region.u2;
/*  604 */     float v2 = region.v;
/*      */     
/*  606 */     float color = this.colorPacked;
/*  607 */     int idx = this.idx;
/*  608 */     vertices[idx] = x;
/*  609 */     vertices[idx + 1] = y;
/*  610 */     vertices[idx + 2] = color;
/*  611 */     vertices[idx + 3] = u;
/*  612 */     vertices[idx + 4] = v;
/*      */     
/*  614 */     vertices[idx + 5] = x;
/*  615 */     vertices[idx + 6] = fy2;
/*  616 */     vertices[idx + 7] = color;
/*  617 */     vertices[idx + 8] = u;
/*  618 */     vertices[idx + 9] = v2;
/*      */     
/*  620 */     vertices[idx + 10] = fx2;
/*  621 */     vertices[idx + 11] = fy2;
/*  622 */     vertices[idx + 12] = color;
/*  623 */     vertices[idx + 13] = u2;
/*  624 */     vertices[idx + 14] = v2;
/*      */     
/*  626 */     vertices[idx + 15] = fx2;
/*  627 */     vertices[idx + 16] = y;
/*  628 */     vertices[idx + 17] = color;
/*  629 */     vertices[idx + 18] = u2;
/*  630 */     vertices[idx + 19] = v;
/*  631 */     this.idx = idx + 20;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(TextureRegion region, float x, float y, float originX, float originY, float width, float height, float scaleX, float scaleY, float rotation) {
/*      */     float x1, y1, x2, y2, x3, y3, x4, y4;
/*  637 */     if (!this.drawing) throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
/*      */     
/*  639 */     float[] vertices = this.vertices;
/*      */     
/*  641 */     Texture texture = region.texture;
/*  642 */     if (texture != this.lastTexture) {
/*  643 */       switchTexture(texture);
/*  644 */     } else if (this.idx == vertices.length) {
/*  645 */       flush();
/*      */     } 
/*      */     
/*  648 */     float worldOriginX = x + originX;
/*  649 */     float worldOriginY = y + originY;
/*  650 */     float fx = -originX;
/*  651 */     float fy = -originY;
/*  652 */     float fx2 = width - originX;
/*  653 */     float fy2 = height - originY;
/*      */ 
/*      */     
/*  656 */     if (scaleX != 1.0F || scaleY != 1.0F) {
/*  657 */       fx *= scaleX;
/*  658 */       fy *= scaleY;
/*  659 */       fx2 *= scaleX;
/*  660 */       fy2 *= scaleY;
/*      */     } 
/*      */ 
/*      */     
/*  664 */     float p1x = fx;
/*  665 */     float p1y = fy;
/*  666 */     float p2x = fx;
/*  667 */     float p2y = fy2;
/*  668 */     float p3x = fx2;
/*  669 */     float p3y = fy2;
/*  670 */     float p4x = fx2;
/*  671 */     float p4y = fy;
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
/*  683 */     if (rotation != 0.0F) {
/*  684 */       float cos = MathUtils.cosDeg(rotation);
/*  685 */       float sin = MathUtils.sinDeg(rotation);
/*      */       
/*  687 */       x1 = cos * p1x - sin * p1y;
/*  688 */       y1 = sin * p1x + cos * p1y;
/*      */       
/*  690 */       x2 = cos * p2x - sin * p2y;
/*  691 */       y2 = sin * p2x + cos * p2y;
/*      */       
/*  693 */       x3 = cos * p3x - sin * p3y;
/*  694 */       y3 = sin * p3x + cos * p3y;
/*      */       
/*  696 */       x4 = x1 + x3 - x2;
/*  697 */       y4 = y3 - y2 - y1;
/*      */     } else {
/*  699 */       x1 = p1x;
/*  700 */       y1 = p1y;
/*      */       
/*  702 */       x2 = p2x;
/*  703 */       y2 = p2y;
/*      */       
/*  705 */       x3 = p3x;
/*  706 */       y3 = p3y;
/*      */       
/*  708 */       x4 = p4x;
/*  709 */       y4 = p4y;
/*      */     } 
/*      */     
/*  712 */     x1 += worldOriginX;
/*  713 */     y1 += worldOriginY;
/*  714 */     x2 += worldOriginX;
/*  715 */     y2 += worldOriginY;
/*  716 */     x3 += worldOriginX;
/*  717 */     y3 += worldOriginY;
/*  718 */     x4 += worldOriginX;
/*  719 */     y4 += worldOriginY;
/*      */     
/*  721 */     float u = region.u;
/*  722 */     float v = region.v2;
/*  723 */     float u2 = region.u2;
/*  724 */     float v2 = region.v;
/*      */     
/*  726 */     float color = this.colorPacked;
/*  727 */     int idx = this.idx;
/*  728 */     vertices[idx] = x1;
/*  729 */     vertices[idx + 1] = y1;
/*  730 */     vertices[idx + 2] = color;
/*  731 */     vertices[idx + 3] = u;
/*  732 */     vertices[idx + 4] = v;
/*      */     
/*  734 */     vertices[idx + 5] = x2;
/*  735 */     vertices[idx + 6] = y2;
/*  736 */     vertices[idx + 7] = color;
/*  737 */     vertices[idx + 8] = u;
/*  738 */     vertices[idx + 9] = v2;
/*      */     
/*  740 */     vertices[idx + 10] = x3;
/*  741 */     vertices[idx + 11] = y3;
/*  742 */     vertices[idx + 12] = color;
/*  743 */     vertices[idx + 13] = u2;
/*  744 */     vertices[idx + 14] = v2;
/*      */     
/*  746 */     vertices[idx + 15] = x4;
/*  747 */     vertices[idx + 16] = y4;
/*  748 */     vertices[idx + 17] = color;
/*  749 */     vertices[idx + 18] = u2;
/*  750 */     vertices[idx + 19] = v;
/*  751 */     this.idx = idx + 20;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(TextureRegion region, float x, float y, float originX, float originY, float width, float height, float scaleX, float scaleY, float rotation, boolean clockwise) {
/*      */     float x1, y1, x2, y2, x3, y3, x4, y4, u1, v1, u2, v2, u3, v3, u4, v4;
/*  757 */     if (!this.drawing) throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
/*      */     
/*  759 */     float[] vertices = this.vertices;
/*      */     
/*  761 */     Texture texture = region.texture;
/*  762 */     if (texture != this.lastTexture) {
/*  763 */       switchTexture(texture);
/*  764 */     } else if (this.idx == vertices.length) {
/*  765 */       flush();
/*      */     } 
/*      */     
/*  768 */     float worldOriginX = x + originX;
/*  769 */     float worldOriginY = y + originY;
/*  770 */     float fx = -originX;
/*  771 */     float fy = -originY;
/*  772 */     float fx2 = width - originX;
/*  773 */     float fy2 = height - originY;
/*      */ 
/*      */     
/*  776 */     if (scaleX != 1.0F || scaleY != 1.0F) {
/*  777 */       fx *= scaleX;
/*  778 */       fy *= scaleY;
/*  779 */       fx2 *= scaleX;
/*  780 */       fy2 *= scaleY;
/*      */     } 
/*      */ 
/*      */     
/*  784 */     float p1x = fx;
/*  785 */     float p1y = fy;
/*  786 */     float p2x = fx;
/*  787 */     float p2y = fy2;
/*  788 */     float p3x = fx2;
/*  789 */     float p3y = fy2;
/*  790 */     float p4x = fx2;
/*  791 */     float p4y = fy;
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
/*  803 */     if (rotation != 0.0F) {
/*  804 */       float cos = MathUtils.cosDeg(rotation);
/*  805 */       float sin = MathUtils.sinDeg(rotation);
/*      */       
/*  807 */       x1 = cos * p1x - sin * p1y;
/*  808 */       y1 = sin * p1x + cos * p1y;
/*      */       
/*  810 */       x2 = cos * p2x - sin * p2y;
/*  811 */       y2 = sin * p2x + cos * p2y;
/*      */       
/*  813 */       x3 = cos * p3x - sin * p3y;
/*  814 */       y3 = sin * p3x + cos * p3y;
/*      */       
/*  816 */       x4 = x1 + x3 - x2;
/*  817 */       y4 = y3 - y2 - y1;
/*      */     } else {
/*  819 */       x1 = p1x;
/*  820 */       y1 = p1y;
/*      */       
/*  822 */       x2 = p2x;
/*  823 */       y2 = p2y;
/*      */       
/*  825 */       x3 = p3x;
/*  826 */       y3 = p3y;
/*      */       
/*  828 */       x4 = p4x;
/*  829 */       y4 = p4y;
/*      */     } 
/*      */     
/*  832 */     x1 += worldOriginX;
/*  833 */     y1 += worldOriginY;
/*  834 */     x2 += worldOriginX;
/*  835 */     y2 += worldOriginY;
/*  836 */     x3 += worldOriginX;
/*  837 */     y3 += worldOriginY;
/*  838 */     x4 += worldOriginX;
/*  839 */     y4 += worldOriginY;
/*      */ 
/*      */     
/*  842 */     if (clockwise) {
/*  843 */       u1 = region.u2;
/*  844 */       v1 = region.v2;
/*  845 */       u2 = region.u;
/*  846 */       v2 = region.v2;
/*  847 */       u3 = region.u;
/*  848 */       v3 = region.v;
/*  849 */       u4 = region.u2;
/*  850 */       v4 = region.v;
/*      */     } else {
/*  852 */       u1 = region.u;
/*  853 */       v1 = region.v;
/*  854 */       u2 = region.u2;
/*  855 */       v2 = region.v;
/*  856 */       u3 = region.u2;
/*  857 */       v3 = region.v2;
/*  858 */       u4 = region.u;
/*  859 */       v4 = region.v2;
/*      */     } 
/*      */     
/*  862 */     float color = this.colorPacked;
/*  863 */     int idx = this.idx;
/*  864 */     vertices[idx] = x1;
/*  865 */     vertices[idx + 1] = y1;
/*  866 */     vertices[idx + 2] = color;
/*  867 */     vertices[idx + 3] = u1;
/*  868 */     vertices[idx + 4] = v1;
/*      */     
/*  870 */     vertices[idx + 5] = x2;
/*  871 */     vertices[idx + 6] = y2;
/*  872 */     vertices[idx + 7] = color;
/*  873 */     vertices[idx + 8] = u2;
/*  874 */     vertices[idx + 9] = v2;
/*      */     
/*  876 */     vertices[idx + 10] = x3;
/*  877 */     vertices[idx + 11] = y3;
/*  878 */     vertices[idx + 12] = color;
/*  879 */     vertices[idx + 13] = u3;
/*  880 */     vertices[idx + 14] = v3;
/*      */     
/*  882 */     vertices[idx + 15] = x4;
/*  883 */     vertices[idx + 16] = y4;
/*  884 */     vertices[idx + 17] = color;
/*  885 */     vertices[idx + 18] = u4;
/*  886 */     vertices[idx + 19] = v4;
/*  887 */     this.idx = idx + 20;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(TextureRegion region, float width, float height, Affine2 transform) {
/*  892 */     if (!this.drawing) throw new IllegalStateException("SpriteBatch.begin must be called before draw.");
/*      */     
/*  894 */     float[] vertices = this.vertices;
/*      */     
/*  896 */     Texture texture = region.texture;
/*  897 */     if (texture != this.lastTexture) {
/*  898 */       switchTexture(texture);
/*  899 */     } else if (this.idx == vertices.length) {
/*  900 */       flush();
/*      */     } 
/*      */ 
/*      */     
/*  904 */     float x1 = transform.m02;
/*  905 */     float y1 = transform.m12;
/*  906 */     float x2 = transform.m01 * height + transform.m02;
/*  907 */     float y2 = transform.m11 * height + transform.m12;
/*  908 */     float x3 = transform.m00 * width + transform.m01 * height + transform.m02;
/*  909 */     float y3 = transform.m10 * width + transform.m11 * height + transform.m12;
/*  910 */     float x4 = transform.m00 * width + transform.m02;
/*  911 */     float y4 = transform.m10 * width + transform.m12;
/*      */     
/*  913 */     float u = region.u;
/*  914 */     float v = region.v2;
/*  915 */     float u2 = region.u2;
/*  916 */     float v2 = region.v;
/*      */     
/*  918 */     float color = this.colorPacked;
/*  919 */     int idx = this.idx;
/*  920 */     vertices[idx] = x1;
/*  921 */     vertices[idx + 1] = y1;
/*  922 */     vertices[idx + 2] = color;
/*  923 */     vertices[idx + 3] = u;
/*  924 */     vertices[idx + 4] = v;
/*      */     
/*  926 */     vertices[idx + 5] = x2;
/*  927 */     vertices[idx + 6] = y2;
/*  928 */     vertices[idx + 7] = color;
/*  929 */     vertices[idx + 8] = u;
/*  930 */     vertices[idx + 9] = v2;
/*      */     
/*  932 */     vertices[idx + 10] = x3;
/*  933 */     vertices[idx + 11] = y3;
/*  934 */     vertices[idx + 12] = color;
/*  935 */     vertices[idx + 13] = u2;
/*  936 */     vertices[idx + 14] = v2;
/*      */     
/*  938 */     vertices[idx + 15] = x4;
/*  939 */     vertices[idx + 16] = y4;
/*  940 */     vertices[idx + 17] = color;
/*  941 */     vertices[idx + 18] = u2;
/*  942 */     vertices[idx + 19] = v;
/*  943 */     this.idx = idx + 20;
/*      */   }
/*      */ 
/*      */   
/*      */   public void flush() {
/*  948 */     if (this.idx == 0)
/*      */       return; 
/*  950 */     this.renderCalls++;
/*  951 */     this.totalRenderCalls++;
/*  952 */     int spritesInBatch = this.idx / 20;
/*  953 */     if (spritesInBatch > this.maxSpritesInBatch) this.maxSpritesInBatch = spritesInBatch; 
/*  954 */     int count = spritesInBatch * 6;
/*      */     
/*  956 */     this.lastTexture.bind();
/*  957 */     Mesh mesh = this.mesh;
/*  958 */     mesh.setVertices(this.vertices, 0, this.idx);
/*  959 */     mesh.getIndicesBuffer().position(0);
/*  960 */     mesh.getIndicesBuffer().limit(count);
/*      */     
/*  962 */     if (this.blendingDisabled) {
/*  963 */       Gdx.gl.glDisable(3042);
/*      */     } else {
/*  965 */       Gdx.gl.glEnable(3042);
/*  966 */       if (this.blendSrcFunc != -1) Gdx.gl.glBlendFuncSeparate(this.blendSrcFunc, this.blendDstFunc, this.blendSrcFuncAlpha, this.blendDstFuncAlpha);
/*      */     
/*      */     } 
/*  969 */     mesh.render((this.customShader != null) ? this.customShader : this.shader, 4, 0, count);
/*      */     
/*  971 */     this.idx = 0;
/*      */   }
/*      */ 
/*      */   
/*      */   public void disableBlending() {
/*  976 */     if (this.blendingDisabled)
/*  977 */       return;  flush();
/*  978 */     this.blendingDisabled = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void enableBlending() {
/*  983 */     if (!this.blendingDisabled)
/*  984 */       return;  flush();
/*  985 */     this.blendingDisabled = false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBlendFunction(int srcFunc, int dstFunc) {
/*  990 */     setBlendFunctionSeparate(srcFunc, dstFunc, srcFunc, dstFunc);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBlendFunctionSeparate(int srcFuncColor, int dstFuncColor, int srcFuncAlpha, int dstFuncAlpha) {
/*  995 */     if (this.blendSrcFunc == srcFuncColor && this.blendDstFunc == dstFuncColor && this.blendSrcFuncAlpha == srcFuncAlpha && this.blendDstFuncAlpha == dstFuncAlpha)
/*      */       return; 
/*  997 */     flush();
/*  998 */     this.blendSrcFunc = srcFuncColor;
/*  999 */     this.blendDstFunc = dstFuncColor;
/* 1000 */     this.blendSrcFuncAlpha = srcFuncAlpha;
/* 1001 */     this.blendDstFuncAlpha = dstFuncAlpha;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getBlendSrcFunc() {
/* 1006 */     return this.blendSrcFunc;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getBlendDstFunc() {
/* 1011 */     return this.blendDstFunc;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getBlendSrcFuncAlpha() {
/* 1016 */     return this.blendSrcFuncAlpha;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getBlendDstFuncAlpha() {
/* 1021 */     return this.blendDstFuncAlpha;
/*      */   }
/*      */ 
/*      */   
/*      */   public void dispose() {
/* 1026 */     this.mesh.dispose();
/* 1027 */     if (this.ownsShader && this.shader != null) this.shader.dispose();
/*      */   
/*      */   }
/*      */   
/*      */   public Matrix4 getProjectionMatrix() {
/* 1032 */     return this.projectionMatrix;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix4 getTransformMatrix() {
/* 1037 */     return this.transformMatrix;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setProjectionMatrix(Matrix4 projection) {
/* 1042 */     if (this.drawing) flush(); 
/* 1043 */     this.projectionMatrix.set(projection);
/* 1044 */     if (this.drawing) setupMatrices();
/*      */   
/*      */   }
/*      */   
/*      */   public void setTransformMatrix(Matrix4 transform) {
/* 1049 */     if (this.drawing) flush(); 
/* 1050 */     this.transformMatrix.set(transform);
/* 1051 */     if (this.drawing) setupMatrices(); 
/*      */   }
/*      */   
/*      */   protected void setupMatrices() {
/* 1055 */     this.combinedMatrix.set(this.projectionMatrix).mul(this.transformMatrix);
/* 1056 */     if (this.customShader != null) {
/* 1057 */       this.customShader.setUniformMatrix("u_projTrans", this.combinedMatrix);
/* 1058 */       this.customShader.setUniformi("u_texture", 0);
/*      */     } else {
/* 1060 */       this.shader.setUniformMatrix("u_projTrans", this.combinedMatrix);
/* 1061 */       this.shader.setUniformi("u_texture", 0);
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void switchTexture(Texture texture) {
/* 1066 */     flush();
/* 1067 */     this.lastTexture = texture;
/* 1068 */     this.invTexWidth = 1.0F / texture.getWidth();
/* 1069 */     this.invTexHeight = 1.0F / texture.getHeight();
/*      */   }
/*      */ 
/*      */   
/*      */   public void setShader(ShaderProgram shader) {
/* 1074 */     if (this.drawing) {
/* 1075 */       flush();
/*      */     }
/* 1077 */     this.customShader = shader;
/* 1078 */     if (this.drawing) {
/* 1079 */       if (this.customShader != null) {
/* 1080 */         this.customShader.bind();
/*      */       } else {
/* 1082 */         this.shader.bind();
/* 1083 */       }  setupMatrices();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public ShaderProgram getShader() {
/* 1089 */     if (this.customShader == null) {
/* 1090 */       return this.shader;
/*      */     }
/* 1092 */     return this.customShader;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isBlendingEnabled() {
/* 1097 */     return !this.blendingDisabled;
/*      */   }
/*      */   
/*      */   public boolean isDrawing() {
/* 1101 */     return this.drawing;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\SpriteBatch.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */