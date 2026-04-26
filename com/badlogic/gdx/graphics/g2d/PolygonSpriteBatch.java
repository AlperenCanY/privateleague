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
/*      */ public class PolygonSpriteBatch
/*      */   implements PolygonBatch
/*      */ {
/*      */   private Mesh mesh;
/*      */   private final float[] vertices;
/*      */   private final short[] triangles;
/*      */   private int vertexIndex;
/*      */   private int triangleIndex;
/*      */   private Texture lastTexture;
/*   65 */   private float invTexWidth = 0.0F; private float invTexHeight = 0.0F;
/*      */   
/*      */   private boolean drawing;
/*   68 */   private final Matrix4 transformMatrix = new Matrix4();
/*   69 */   private final Matrix4 projectionMatrix = new Matrix4();
/*   70 */   private final Matrix4 combinedMatrix = new Matrix4();
/*      */   
/*      */   private boolean blendingDisabled;
/*   73 */   private int blendSrcFunc = 770;
/*   74 */   private int blendDstFunc = 771;
/*   75 */   private int blendSrcFuncAlpha = 770;
/*   76 */   private int blendDstFuncAlpha = 771;
/*      */   
/*      */   private final ShaderProgram shader;
/*      */   
/*      */   private ShaderProgram customShader;
/*      */   private boolean ownsShader;
/*   82 */   private final Color color = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*   83 */   float colorPacked = Color.WHITE_FLOAT_BITS;
/*      */ 
/*      */   
/*   86 */   public int renderCalls = 0;
/*      */ 
/*      */   
/*   89 */   public int totalRenderCalls = 0;
/*      */ 
/*      */   
/*   92 */   public int maxTrianglesInBatch = 0;
/*      */ 
/*      */ 
/*      */   
/*      */   public PolygonSpriteBatch() {
/*   97 */     this(2000, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PolygonSpriteBatch(int size) {
/*  104 */     this(size, size * 2, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PolygonSpriteBatch(int size, ShaderProgram defaultShader) {
/*  111 */     this(size, size * 2, defaultShader);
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
/*      */ 
/*      */   
/*      */   public PolygonSpriteBatch(int maxVertices, int maxTriangles, ShaderProgram defaultShader) {
/*  126 */     if (maxVertices > 32767) {
/*  127 */       throw new IllegalArgumentException("Can't have more than 32767 vertices per batch: " + maxVertices);
/*      */     }
/*  129 */     Mesh.VertexDataType vertexDataType = Mesh.VertexDataType.VertexArray;
/*  130 */     if (Gdx.gl30 != null) {
/*  131 */       vertexDataType = Mesh.VertexDataType.VertexBufferObjectWithVAO;
/*      */     }
/*  133 */     this.mesh = new Mesh(vertexDataType, false, maxVertices, maxTriangles * 3, new VertexAttribute[] { new VertexAttribute(1, 2, "a_position"), new VertexAttribute(4, 4, "a_color"), new VertexAttribute(16, 2, "a_texCoord0") });
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  138 */     this.vertices = new float[maxVertices * 5];
/*  139 */     this.triangles = new short[maxTriangles * 3];
/*      */     
/*  141 */     if (defaultShader == null) {
/*  142 */       this.shader = SpriteBatch.createDefaultShader();
/*  143 */       this.ownsShader = true;
/*      */     } else {
/*  145 */       this.shader = defaultShader;
/*      */     } 
/*  147 */     this.projectionMatrix.setToOrtho2D(0.0F, 0.0F, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
/*      */   }
/*      */ 
/*      */   
/*      */   public void begin() {
/*  152 */     if (this.drawing) throw new IllegalStateException("PolygonSpriteBatch.end must be called before begin."); 
/*  153 */     this.renderCalls = 0;
/*      */     
/*  155 */     Gdx.gl.glDepthMask(false);
/*  156 */     if (this.customShader != null) {
/*  157 */       this.customShader.bind();
/*      */     } else {
/*  159 */       this.shader.bind();
/*  160 */     }  setupMatrices();
/*      */     
/*  162 */     this.drawing = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void end() {
/*  167 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before end."); 
/*  168 */     if (this.vertexIndex > 0) flush(); 
/*  169 */     this.lastTexture = null;
/*  170 */     this.drawing = false;
/*      */     
/*  172 */     GL20 gl = Gdx.gl;
/*  173 */     gl.glDepthMask(true);
/*  174 */     if (isBlendingEnabled()) gl.glDisable(3042);
/*      */   
/*      */   }
/*      */   
/*      */   public void setColor(Color tint) {
/*  179 */     this.color.set(tint);
/*  180 */     this.colorPacked = tint.toFloatBits();
/*      */   }
/*      */ 
/*      */   
/*      */   public void setColor(float r, float g, float b, float a) {
/*  185 */     this.color.set(r, g, b, a);
/*  186 */     this.colorPacked = this.color.toFloatBits();
/*      */   }
/*      */ 
/*      */   
/*      */   public void setPackedColor(float packedColor) {
/*  191 */     Color.abgr8888ToColor(this.color, packedColor);
/*  192 */     this.colorPacked = packedColor;
/*      */   }
/*      */ 
/*      */   
/*      */   public Color getColor() {
/*  197 */     return this.color;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getPackedColor() {
/*  202 */     return this.colorPacked;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(PolygonRegion region, float x, float y) {
/*  207 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
/*      */     
/*  209 */     short[] triangles = this.triangles;
/*  210 */     short[] regionTriangles = region.triangles;
/*  211 */     int regionTrianglesLength = regionTriangles.length;
/*  212 */     float[] regionVertices = region.vertices;
/*  213 */     int regionVerticesLength = regionVertices.length;
/*      */     
/*  215 */     Texture texture = region.region.texture;
/*  216 */     if (texture != this.lastTexture) {
/*  217 */       switchTexture(texture);
/*  218 */     } else if (this.triangleIndex + regionTrianglesLength > triangles.length || this.vertexIndex + regionVerticesLength * 5 / 2 > this.vertices.length) {
/*  219 */       flush();
/*      */     } 
/*  221 */     int triangleIndex = this.triangleIndex;
/*  222 */     int vertexIndex = this.vertexIndex;
/*  223 */     int startVertex = vertexIndex / 5;
/*      */     
/*  225 */     for (int i = 0; i < regionTrianglesLength; i++)
/*  226 */       triangles[triangleIndex++] = (short)(regionTriangles[i] + startVertex); 
/*  227 */     this.triangleIndex = triangleIndex;
/*      */     
/*  229 */     float[] vertices = this.vertices;
/*  230 */     float color = this.colorPacked;
/*  231 */     float[] textureCoords = region.textureCoords;
/*      */     
/*  233 */     for (int j = 0; j < regionVerticesLength; j += 2) {
/*  234 */       vertices[vertexIndex++] = regionVertices[j] + x;
/*  235 */       vertices[vertexIndex++] = regionVertices[j + 1] + y;
/*  236 */       vertices[vertexIndex++] = color;
/*  237 */       vertices[vertexIndex++] = textureCoords[j];
/*  238 */       vertices[vertexIndex++] = textureCoords[j + 1];
/*      */     } 
/*  240 */     this.vertexIndex = vertexIndex;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(PolygonRegion region, float x, float y, float width, float height) {
/*  245 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
/*      */     
/*  247 */     short[] triangles = this.triangles;
/*  248 */     short[] regionTriangles = region.triangles;
/*  249 */     int regionTrianglesLength = regionTriangles.length;
/*  250 */     float[] regionVertices = region.vertices;
/*  251 */     int regionVerticesLength = regionVertices.length;
/*  252 */     TextureRegion textureRegion = region.region;
/*      */     
/*  254 */     Texture texture = textureRegion.texture;
/*  255 */     if (texture != this.lastTexture) {
/*  256 */       switchTexture(texture);
/*  257 */     } else if (this.triangleIndex + regionTrianglesLength > triangles.length || this.vertexIndex + regionVerticesLength * 5 / 2 > this.vertices.length) {
/*  258 */       flush();
/*      */     } 
/*  260 */     int triangleIndex = this.triangleIndex;
/*  261 */     int vertexIndex = this.vertexIndex;
/*  262 */     int startVertex = vertexIndex / 5;
/*      */     
/*  264 */     for (int i = 0, n = regionTriangles.length; i < n; i++)
/*  265 */       triangles[triangleIndex++] = (short)(regionTriangles[i] + startVertex); 
/*  266 */     this.triangleIndex = triangleIndex;
/*      */     
/*  268 */     float[] vertices = this.vertices;
/*  269 */     float color = this.colorPacked;
/*  270 */     float[] textureCoords = region.textureCoords;
/*  271 */     float sX = width / textureRegion.regionWidth;
/*  272 */     float sY = height / textureRegion.regionHeight;
/*      */     
/*  274 */     for (int j = 0; j < regionVerticesLength; j += 2) {
/*  275 */       vertices[vertexIndex++] = regionVertices[j] * sX + x;
/*  276 */       vertices[vertexIndex++] = regionVertices[j + 1] * sY + y;
/*  277 */       vertices[vertexIndex++] = color;
/*  278 */       vertices[vertexIndex++] = textureCoords[j];
/*  279 */       vertices[vertexIndex++] = textureCoords[j + 1];
/*      */     } 
/*  281 */     this.vertexIndex = vertexIndex;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void draw(PolygonRegion region, float x, float y, float originX, float originY, float width, float height, float scaleX, float scaleY, float rotation) {
/*  287 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
/*      */     
/*  289 */     short[] triangles = this.triangles;
/*  290 */     short[] regionTriangles = region.triangles;
/*  291 */     int regionTrianglesLength = regionTriangles.length;
/*  292 */     float[] regionVertices = region.vertices;
/*  293 */     int regionVerticesLength = regionVertices.length;
/*  294 */     TextureRegion textureRegion = region.region;
/*      */     
/*  296 */     Texture texture = textureRegion.texture;
/*  297 */     if (texture != this.lastTexture) {
/*  298 */       switchTexture(texture);
/*  299 */     } else if (this.triangleIndex + regionTrianglesLength > triangles.length || this.vertexIndex + regionVerticesLength * 5 / 2 > this.vertices.length) {
/*  300 */       flush();
/*      */     } 
/*  302 */     int triangleIndex = this.triangleIndex;
/*  303 */     int vertexIndex = this.vertexIndex;
/*  304 */     int startVertex = vertexIndex / 5;
/*      */     
/*  306 */     for (int i = 0; i < regionTrianglesLength; i++)
/*  307 */       triangles[triangleIndex++] = (short)(regionTriangles[i] + startVertex); 
/*  308 */     this.triangleIndex = triangleIndex;
/*      */     
/*  310 */     float[] vertices = this.vertices;
/*  311 */     float color = this.colorPacked;
/*  312 */     float[] textureCoords = region.textureCoords;
/*      */     
/*  314 */     float worldOriginX = x + originX;
/*  315 */     float worldOriginY = y + originY;
/*  316 */     float sX = width / textureRegion.regionWidth;
/*  317 */     float sY = height / textureRegion.regionHeight;
/*  318 */     float cos = MathUtils.cosDeg(rotation);
/*  319 */     float sin = MathUtils.sinDeg(rotation);
/*      */ 
/*      */     
/*  322 */     for (int j = 0; j < regionVerticesLength; j += 2) {
/*  323 */       float fx = (regionVertices[j] * sX - originX) * scaleX;
/*  324 */       float fy = (regionVertices[j + 1] * sY - originY) * scaleY;
/*  325 */       vertices[vertexIndex++] = cos * fx - sin * fy + worldOriginX;
/*  326 */       vertices[vertexIndex++] = sin * fx + cos * fy + worldOriginY;
/*  327 */       vertices[vertexIndex++] = color;
/*  328 */       vertices[vertexIndex++] = textureCoords[j];
/*  329 */       vertices[vertexIndex++] = textureCoords[j + 1];
/*      */     } 
/*  331 */     this.vertexIndex = vertexIndex;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void draw(Texture texture, float[] polygonVertices, int verticesOffset, int verticesCount, short[] polygonTriangles, int trianglesOffset, int trianglesCount) {
/*  337 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
/*      */     
/*  339 */     short[] triangles = this.triangles;
/*  340 */     float[] vertices = this.vertices;
/*      */     
/*  342 */     if (texture != this.lastTexture) {
/*  343 */       switchTexture(texture);
/*  344 */     } else if (this.triangleIndex + trianglesCount > triangles.length || this.vertexIndex + verticesCount > vertices.length) {
/*  345 */       flush();
/*      */     } 
/*  347 */     int triangleIndex = this.triangleIndex;
/*  348 */     int vertexIndex = this.vertexIndex;
/*  349 */     int startVertex = vertexIndex / 5;
/*      */     
/*  351 */     for (int i = trianglesOffset, n = i + trianglesCount; i < n; i++)
/*  352 */       triangles[triangleIndex++] = (short)(polygonTriangles[i] + startVertex); 
/*  353 */     this.triangleIndex = triangleIndex;
/*      */     
/*  355 */     System.arraycopy(polygonVertices, verticesOffset, vertices, vertexIndex, verticesCount);
/*  356 */     this.vertexIndex += verticesCount;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(Texture texture, float x, float y, float originX, float originY, float width, float height, float scaleX, float scaleY, float rotation, int srcX, int srcY, int srcWidth, int srcHeight, boolean flipX, boolean flipY) {
/*      */     float x1, y1, x2, y2, x3, y3, x4, y4;
/*  362 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
/*      */     
/*  364 */     short[] triangles = this.triangles;
/*  365 */     float[] vertices = this.vertices;
/*      */     
/*  367 */     if (texture != this.lastTexture) {
/*  368 */       switchTexture(texture);
/*  369 */     } else if (this.triangleIndex + 6 > triangles.length || this.vertexIndex + 20 > vertices.length) {
/*  370 */       flush();
/*      */     } 
/*  372 */     int triangleIndex = this.triangleIndex;
/*  373 */     int startVertex = this.vertexIndex / 5;
/*  374 */     triangles[triangleIndex++] = (short)startVertex;
/*  375 */     triangles[triangleIndex++] = (short)(startVertex + 1);
/*  376 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/*  377 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/*  378 */     triangles[triangleIndex++] = (short)(startVertex + 3);
/*  379 */     triangles[triangleIndex++] = (short)startVertex;
/*  380 */     this.triangleIndex = triangleIndex;
/*      */ 
/*      */     
/*  383 */     float worldOriginX = x + originX;
/*  384 */     float worldOriginY = y + originY;
/*  385 */     float fx = -originX;
/*  386 */     float fy = -originY;
/*  387 */     float fx2 = width - originX;
/*  388 */     float fy2 = height - originY;
/*      */ 
/*      */     
/*  391 */     if (scaleX != 1.0F || scaleY != 1.0F) {
/*  392 */       fx *= scaleX;
/*  393 */       fy *= scaleY;
/*  394 */       fx2 *= scaleX;
/*  395 */       fy2 *= scaleY;
/*      */     } 
/*      */ 
/*      */     
/*  399 */     float p1x = fx;
/*  400 */     float p1y = fy;
/*  401 */     float p2x = fx;
/*  402 */     float p2y = fy2;
/*  403 */     float p3x = fx2;
/*  404 */     float p3y = fy2;
/*  405 */     float p4x = fx2;
/*  406 */     float p4y = fy;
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
/*  418 */     if (rotation != 0.0F) {
/*  419 */       float cos = MathUtils.cosDeg(rotation);
/*  420 */       float sin = MathUtils.sinDeg(rotation);
/*      */       
/*  422 */       x1 = cos * p1x - sin * p1y;
/*  423 */       y1 = sin * p1x + cos * p1y;
/*      */       
/*  425 */       x2 = cos * p2x - sin * p2y;
/*  426 */       y2 = sin * p2x + cos * p2y;
/*      */       
/*  428 */       x3 = cos * p3x - sin * p3y;
/*  429 */       y3 = sin * p3x + cos * p3y;
/*      */       
/*  431 */       x4 = x1 + x3 - x2;
/*  432 */       y4 = y3 - y2 - y1;
/*      */     } else {
/*  434 */       x1 = p1x;
/*  435 */       y1 = p1y;
/*      */       
/*  437 */       x2 = p2x;
/*  438 */       y2 = p2y;
/*      */       
/*  440 */       x3 = p3x;
/*  441 */       y3 = p3y;
/*      */       
/*  443 */       x4 = p4x;
/*  444 */       y4 = p4y;
/*      */     } 
/*      */     
/*  447 */     x1 += worldOriginX;
/*  448 */     y1 += worldOriginY;
/*  449 */     x2 += worldOriginX;
/*  450 */     y2 += worldOriginY;
/*  451 */     x3 += worldOriginX;
/*  452 */     y3 += worldOriginY;
/*  453 */     x4 += worldOriginX;
/*  454 */     y4 += worldOriginY;
/*      */     
/*  456 */     float u = srcX * this.invTexWidth;
/*  457 */     float v = (srcY + srcHeight) * this.invTexHeight;
/*  458 */     float u2 = (srcX + srcWidth) * this.invTexWidth;
/*  459 */     float v2 = srcY * this.invTexHeight;
/*      */     
/*  461 */     if (flipX) {
/*  462 */       float tmp = u;
/*  463 */       u = u2;
/*  464 */       u2 = tmp;
/*      */     } 
/*      */     
/*  467 */     if (flipY) {
/*  468 */       float tmp = v;
/*  469 */       v = v2;
/*  470 */       v2 = tmp;
/*      */     } 
/*      */     
/*  473 */     float color = this.colorPacked;
/*  474 */     int idx = this.vertexIndex;
/*  475 */     vertices[idx++] = x1;
/*  476 */     vertices[idx++] = y1;
/*  477 */     vertices[idx++] = color;
/*  478 */     vertices[idx++] = u;
/*  479 */     vertices[idx++] = v;
/*      */     
/*  481 */     vertices[idx++] = x2;
/*  482 */     vertices[idx++] = y2;
/*  483 */     vertices[idx++] = color;
/*  484 */     vertices[idx++] = u;
/*  485 */     vertices[idx++] = v2;
/*      */     
/*  487 */     vertices[idx++] = x3;
/*  488 */     vertices[idx++] = y3;
/*  489 */     vertices[idx++] = color;
/*  490 */     vertices[idx++] = u2;
/*  491 */     vertices[idx++] = v2;
/*      */     
/*  493 */     vertices[idx++] = x4;
/*  494 */     vertices[idx++] = y4;
/*  495 */     vertices[idx++] = color;
/*  496 */     vertices[idx++] = u2;
/*  497 */     vertices[idx++] = v;
/*  498 */     this.vertexIndex = idx;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void draw(Texture texture, float x, float y, float width, float height, int srcX, int srcY, int srcWidth, int srcHeight, boolean flipX, boolean flipY) {
/*  504 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
/*      */     
/*  506 */     short[] triangles = this.triangles;
/*  507 */     float[] vertices = this.vertices;
/*      */     
/*  509 */     if (texture != this.lastTexture) {
/*  510 */       switchTexture(texture);
/*  511 */     } else if (this.triangleIndex + 6 > triangles.length || this.vertexIndex + 20 > vertices.length) {
/*  512 */       flush();
/*      */     } 
/*  514 */     int triangleIndex = this.triangleIndex;
/*  515 */     int startVertex = this.vertexIndex / 5;
/*  516 */     triangles[triangleIndex++] = (short)startVertex;
/*  517 */     triangles[triangleIndex++] = (short)(startVertex + 1);
/*  518 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/*  519 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/*  520 */     triangles[triangleIndex++] = (short)(startVertex + 3);
/*  521 */     triangles[triangleIndex++] = (short)startVertex;
/*  522 */     this.triangleIndex = triangleIndex;
/*      */     
/*  524 */     float u = srcX * this.invTexWidth;
/*  525 */     float v = (srcY + srcHeight) * this.invTexHeight;
/*  526 */     float u2 = (srcX + srcWidth) * this.invTexWidth;
/*  527 */     float v2 = srcY * this.invTexHeight;
/*  528 */     float fx2 = x + width;
/*  529 */     float fy2 = y + height;
/*      */     
/*  531 */     if (flipX) {
/*  532 */       float tmp = u;
/*  533 */       u = u2;
/*  534 */       u2 = tmp;
/*      */     } 
/*      */     
/*  537 */     if (flipY) {
/*  538 */       float tmp = v;
/*  539 */       v = v2;
/*  540 */       v2 = tmp;
/*      */     } 
/*      */     
/*  543 */     float color = this.colorPacked;
/*  544 */     int idx = this.vertexIndex;
/*  545 */     vertices[idx++] = x;
/*  546 */     vertices[idx++] = y;
/*  547 */     vertices[idx++] = color;
/*  548 */     vertices[idx++] = u;
/*  549 */     vertices[idx++] = v;
/*      */     
/*  551 */     vertices[idx++] = x;
/*  552 */     vertices[idx++] = fy2;
/*  553 */     vertices[idx++] = color;
/*  554 */     vertices[idx++] = u;
/*  555 */     vertices[idx++] = v2;
/*      */     
/*  557 */     vertices[idx++] = fx2;
/*  558 */     vertices[idx++] = fy2;
/*  559 */     vertices[idx++] = color;
/*  560 */     vertices[idx++] = u2;
/*  561 */     vertices[idx++] = v2;
/*      */     
/*  563 */     vertices[idx++] = fx2;
/*  564 */     vertices[idx++] = y;
/*  565 */     vertices[idx++] = color;
/*  566 */     vertices[idx++] = u2;
/*  567 */     vertices[idx++] = v;
/*  568 */     this.vertexIndex = idx;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(Texture texture, float x, float y, int srcX, int srcY, int srcWidth, int srcHeight) {
/*  573 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
/*      */     
/*  575 */     short[] triangles = this.triangles;
/*  576 */     float[] vertices = this.vertices;
/*      */     
/*  578 */     if (texture != this.lastTexture) {
/*  579 */       switchTexture(texture);
/*  580 */     } else if (this.triangleIndex + 6 > triangles.length || this.vertexIndex + 20 > vertices.length) {
/*  581 */       flush();
/*      */     } 
/*  583 */     int triangleIndex = this.triangleIndex;
/*  584 */     int startVertex = this.vertexIndex / 5;
/*  585 */     triangles[triangleIndex++] = (short)startVertex;
/*  586 */     triangles[triangleIndex++] = (short)(startVertex + 1);
/*  587 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/*  588 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/*  589 */     triangles[triangleIndex++] = (short)(startVertex + 3);
/*  590 */     triangles[triangleIndex++] = (short)startVertex;
/*  591 */     this.triangleIndex = triangleIndex;
/*      */     
/*  593 */     float u = srcX * this.invTexWidth;
/*  594 */     float v = (srcY + srcHeight) * this.invTexHeight;
/*  595 */     float u2 = (srcX + srcWidth) * this.invTexWidth;
/*  596 */     float v2 = srcY * this.invTexHeight;
/*  597 */     float fx2 = x + srcWidth;
/*  598 */     float fy2 = y + srcHeight;
/*      */     
/*  600 */     float color = this.colorPacked;
/*  601 */     int idx = this.vertexIndex;
/*  602 */     vertices[idx++] = x;
/*  603 */     vertices[idx++] = y;
/*  604 */     vertices[idx++] = color;
/*  605 */     vertices[idx++] = u;
/*  606 */     vertices[idx++] = v;
/*      */     
/*  608 */     vertices[idx++] = x;
/*  609 */     vertices[idx++] = fy2;
/*  610 */     vertices[idx++] = color;
/*  611 */     vertices[idx++] = u;
/*  612 */     vertices[idx++] = v2;
/*      */     
/*  614 */     vertices[idx++] = fx2;
/*  615 */     vertices[idx++] = fy2;
/*  616 */     vertices[idx++] = color;
/*  617 */     vertices[idx++] = u2;
/*  618 */     vertices[idx++] = v2;
/*      */     
/*  620 */     vertices[idx++] = fx2;
/*  621 */     vertices[idx++] = y;
/*  622 */     vertices[idx++] = color;
/*  623 */     vertices[idx++] = u2;
/*  624 */     vertices[idx++] = v;
/*  625 */     this.vertexIndex = idx;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(Texture texture, float x, float y, float width, float height, float u, float v, float u2, float v2) {
/*  630 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
/*      */     
/*  632 */     short[] triangles = this.triangles;
/*  633 */     float[] vertices = this.vertices;
/*      */     
/*  635 */     if (texture != this.lastTexture) {
/*  636 */       switchTexture(texture);
/*  637 */     } else if (this.triangleIndex + 6 > triangles.length || this.vertexIndex + 20 > vertices.length) {
/*  638 */       flush();
/*      */     } 
/*  640 */     int triangleIndex = this.triangleIndex;
/*  641 */     int startVertex = this.vertexIndex / 5;
/*  642 */     triangles[triangleIndex++] = (short)startVertex;
/*  643 */     triangles[triangleIndex++] = (short)(startVertex + 1);
/*  644 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/*  645 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/*  646 */     triangles[triangleIndex++] = (short)(startVertex + 3);
/*  647 */     triangles[triangleIndex++] = (short)startVertex;
/*  648 */     this.triangleIndex = triangleIndex;
/*      */     
/*  650 */     float fx2 = x + width;
/*  651 */     float fy2 = y + height;
/*      */     
/*  653 */     float color = this.colorPacked;
/*  654 */     int idx = this.vertexIndex;
/*  655 */     vertices[idx++] = x;
/*  656 */     vertices[idx++] = y;
/*  657 */     vertices[idx++] = color;
/*  658 */     vertices[idx++] = u;
/*  659 */     vertices[idx++] = v;
/*      */     
/*  661 */     vertices[idx++] = x;
/*  662 */     vertices[idx++] = fy2;
/*  663 */     vertices[idx++] = color;
/*  664 */     vertices[idx++] = u;
/*  665 */     vertices[idx++] = v2;
/*      */     
/*  667 */     vertices[idx++] = fx2;
/*  668 */     vertices[idx++] = fy2;
/*  669 */     vertices[idx++] = color;
/*  670 */     vertices[idx++] = u2;
/*  671 */     vertices[idx++] = v2;
/*      */     
/*  673 */     vertices[idx++] = fx2;
/*  674 */     vertices[idx++] = y;
/*  675 */     vertices[idx++] = color;
/*  676 */     vertices[idx++] = u2;
/*  677 */     vertices[idx++] = v;
/*  678 */     this.vertexIndex = idx;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(Texture texture, float x, float y) {
/*  683 */     draw(texture, x, y, texture.getWidth(), texture.getHeight());
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(Texture texture, float x, float y, float width, float height) {
/*  688 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
/*      */     
/*  690 */     short[] triangles = this.triangles;
/*  691 */     float[] vertices = this.vertices;
/*      */     
/*  693 */     if (texture != this.lastTexture) {
/*  694 */       switchTexture(texture);
/*  695 */     } else if (this.triangleIndex + 6 > triangles.length || this.vertexIndex + 20 > vertices.length) {
/*  696 */       flush();
/*      */     } 
/*  698 */     int triangleIndex = this.triangleIndex;
/*  699 */     int startVertex = this.vertexIndex / 5;
/*  700 */     triangles[triangleIndex++] = (short)startVertex;
/*  701 */     triangles[triangleIndex++] = (short)(startVertex + 1);
/*  702 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/*  703 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/*  704 */     triangles[triangleIndex++] = (short)(startVertex + 3);
/*  705 */     triangles[triangleIndex++] = (short)startVertex;
/*  706 */     this.triangleIndex = triangleIndex;
/*      */     
/*  708 */     float fx2 = x + width;
/*  709 */     float fy2 = y + height;
/*  710 */     float u = 0.0F;
/*  711 */     float v = 1.0F;
/*  712 */     float u2 = 1.0F;
/*  713 */     float v2 = 0.0F;
/*      */     
/*  715 */     float color = this.colorPacked;
/*  716 */     int idx = this.vertexIndex;
/*  717 */     vertices[idx++] = x;
/*  718 */     vertices[idx++] = y;
/*  719 */     vertices[idx++] = color;
/*  720 */     vertices[idx++] = 0.0F;
/*  721 */     vertices[idx++] = 1.0F;
/*      */     
/*  723 */     vertices[idx++] = x;
/*  724 */     vertices[idx++] = fy2;
/*  725 */     vertices[idx++] = color;
/*  726 */     vertices[idx++] = 0.0F;
/*  727 */     vertices[idx++] = 0.0F;
/*      */     
/*  729 */     vertices[idx++] = fx2;
/*  730 */     vertices[idx++] = fy2;
/*  731 */     vertices[idx++] = color;
/*  732 */     vertices[idx++] = 1.0F;
/*  733 */     vertices[idx++] = 0.0F;
/*      */     
/*  735 */     vertices[idx++] = fx2;
/*  736 */     vertices[idx++] = y;
/*  737 */     vertices[idx++] = color;
/*  738 */     vertices[idx++] = 1.0F;
/*  739 */     vertices[idx++] = 1.0F;
/*  740 */     this.vertexIndex = idx;
/*      */   }
/*      */   
/*      */   public void draw(Texture texture, float[] spriteVertices, int offset, int count) {
/*      */     int batch;
/*  745 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
/*      */     
/*  747 */     short[] triangles = this.triangles;
/*  748 */     float[] vertices = this.vertices;
/*      */     
/*  750 */     int triangleCount = count / 20 * 6;
/*      */     
/*  752 */     if (texture != this.lastTexture) {
/*  753 */       switchTexture(texture);
/*  754 */       batch = Math.min(Math.min(count, vertices.length - vertices.length % 20), triangles.length / 6 * 20);
/*  755 */       triangleCount = batch / 20 * 6;
/*  756 */     } else if (this.triangleIndex + triangleCount > triangles.length || this.vertexIndex + count > vertices.length) {
/*  757 */       flush();
/*  758 */       batch = Math.min(Math.min(count, vertices.length - vertices.length % 20), triangles.length / 6 * 20);
/*  759 */       triangleCount = batch / 20 * 6;
/*      */     } else {
/*  761 */       batch = count;
/*      */     } 
/*  763 */     int vertexIndex = this.vertexIndex;
/*  764 */     short vertex = (short)(vertexIndex / 5);
/*  765 */     int triangleIndex = this.triangleIndex;
/*  766 */     for (int n = triangleIndex + triangleCount; triangleIndex < n; triangleIndex += 6, vertex = (short)(vertex + 4)) {
/*  767 */       triangles[triangleIndex] = vertex;
/*  768 */       triangles[triangleIndex + 1] = (short)(vertex + 1);
/*  769 */       triangles[triangleIndex + 2] = (short)(vertex + 2);
/*  770 */       triangles[triangleIndex + 3] = (short)(vertex + 2);
/*  771 */       triangles[triangleIndex + 4] = (short)(vertex + 3);
/*  772 */       triangles[triangleIndex + 5] = vertex;
/*      */     } 
/*      */     
/*      */     while (true) {
/*  776 */       System.arraycopy(spriteVertices, offset, vertices, vertexIndex, batch);
/*  777 */       this.vertexIndex = vertexIndex + batch;
/*  778 */       this.triangleIndex = triangleIndex;
/*  779 */       count -= batch;
/*  780 */       if (count == 0)
/*  781 */         break;  offset += batch;
/*  782 */       flush();
/*  783 */       vertexIndex = 0;
/*  784 */       if (batch > count) {
/*  785 */         batch = Math.min(count, triangles.length / 6 * 20);
/*  786 */         triangleIndex = batch / 20 * 6;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(TextureRegion region, float x, float y) {
/*  793 */     draw(region, x, y, region.getRegionWidth(), region.getRegionHeight());
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(TextureRegion region, float x, float y, float width, float height) {
/*  798 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
/*      */     
/*  800 */     short[] triangles = this.triangles;
/*  801 */     float[] vertices = this.vertices;
/*      */     
/*  803 */     Texture texture = region.texture;
/*  804 */     if (texture != this.lastTexture) {
/*  805 */       switchTexture(texture);
/*  806 */     } else if (this.triangleIndex + 6 > triangles.length || this.vertexIndex + 20 > vertices.length) {
/*  807 */       flush();
/*      */     } 
/*  809 */     int triangleIndex = this.triangleIndex;
/*  810 */     int startVertex = this.vertexIndex / 5;
/*  811 */     triangles[triangleIndex++] = (short)startVertex;
/*  812 */     triangles[triangleIndex++] = (short)(startVertex + 1);
/*  813 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/*  814 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/*  815 */     triangles[triangleIndex++] = (short)(startVertex + 3);
/*  816 */     triangles[triangleIndex++] = (short)startVertex;
/*  817 */     this.triangleIndex = triangleIndex;
/*      */     
/*  819 */     float fx2 = x + width;
/*  820 */     float fy2 = y + height;
/*  821 */     float u = region.u;
/*  822 */     float v = region.v2;
/*  823 */     float u2 = region.u2;
/*  824 */     float v2 = region.v;
/*      */     
/*  826 */     float color = this.colorPacked;
/*  827 */     int idx = this.vertexIndex;
/*  828 */     vertices[idx++] = x;
/*  829 */     vertices[idx++] = y;
/*  830 */     vertices[idx++] = color;
/*  831 */     vertices[idx++] = u;
/*  832 */     vertices[idx++] = v;
/*      */     
/*  834 */     vertices[idx++] = x;
/*  835 */     vertices[idx++] = fy2;
/*  836 */     vertices[idx++] = color;
/*  837 */     vertices[idx++] = u;
/*  838 */     vertices[idx++] = v2;
/*      */     
/*  840 */     vertices[idx++] = fx2;
/*  841 */     vertices[idx++] = fy2;
/*  842 */     vertices[idx++] = color;
/*  843 */     vertices[idx++] = u2;
/*  844 */     vertices[idx++] = v2;
/*      */     
/*  846 */     vertices[idx++] = fx2;
/*  847 */     vertices[idx++] = y;
/*  848 */     vertices[idx++] = color;
/*  849 */     vertices[idx++] = u2;
/*  850 */     vertices[idx++] = v;
/*  851 */     this.vertexIndex = idx;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(TextureRegion region, float x, float y, float originX, float originY, float width, float height, float scaleX, float scaleY, float rotation) {
/*      */     float x1, y1, x2, y2, x3, y3, x4, y4;
/*  857 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
/*      */     
/*  859 */     short[] triangles = this.triangles;
/*  860 */     float[] vertices = this.vertices;
/*      */     
/*  862 */     Texture texture = region.texture;
/*  863 */     if (texture != this.lastTexture) {
/*  864 */       switchTexture(texture);
/*  865 */     } else if (this.triangleIndex + 6 > triangles.length || this.vertexIndex + 20 > vertices.length) {
/*  866 */       flush();
/*      */     } 
/*  868 */     int triangleIndex = this.triangleIndex;
/*  869 */     int startVertex = this.vertexIndex / 5;
/*  870 */     triangles[triangleIndex++] = (short)startVertex;
/*  871 */     triangles[triangleIndex++] = (short)(startVertex + 1);
/*  872 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/*  873 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/*  874 */     triangles[triangleIndex++] = (short)(startVertex + 3);
/*  875 */     triangles[triangleIndex++] = (short)startVertex;
/*  876 */     this.triangleIndex = triangleIndex;
/*      */ 
/*      */     
/*  879 */     float worldOriginX = x + originX;
/*  880 */     float worldOriginY = y + originY;
/*  881 */     float fx = -originX;
/*  882 */     float fy = -originY;
/*  883 */     float fx2 = width - originX;
/*  884 */     float fy2 = height - originY;
/*      */ 
/*      */     
/*  887 */     if (scaleX != 1.0F || scaleY != 1.0F) {
/*  888 */       fx *= scaleX;
/*  889 */       fy *= scaleY;
/*  890 */       fx2 *= scaleX;
/*  891 */       fy2 *= scaleY;
/*      */     } 
/*      */ 
/*      */     
/*  895 */     float p1x = fx;
/*  896 */     float p1y = fy;
/*  897 */     float p2x = fx;
/*  898 */     float p2y = fy2;
/*  899 */     float p3x = fx2;
/*  900 */     float p3y = fy2;
/*  901 */     float p4x = fx2;
/*  902 */     float p4y = fy;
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
/*  914 */     if (rotation != 0.0F) {
/*  915 */       float cos = MathUtils.cosDeg(rotation);
/*  916 */       float sin = MathUtils.sinDeg(rotation);
/*      */       
/*  918 */       x1 = cos * p1x - sin * p1y;
/*  919 */       y1 = sin * p1x + cos * p1y;
/*      */       
/*  921 */       x2 = cos * p2x - sin * p2y;
/*  922 */       y2 = sin * p2x + cos * p2y;
/*      */       
/*  924 */       x3 = cos * p3x - sin * p3y;
/*  925 */       y3 = sin * p3x + cos * p3y;
/*      */       
/*  927 */       x4 = x1 + x3 - x2;
/*  928 */       y4 = y3 - y2 - y1;
/*      */     } else {
/*  930 */       x1 = p1x;
/*  931 */       y1 = p1y;
/*      */       
/*  933 */       x2 = p2x;
/*  934 */       y2 = p2y;
/*      */       
/*  936 */       x3 = p3x;
/*  937 */       y3 = p3y;
/*      */       
/*  939 */       x4 = p4x;
/*  940 */       y4 = p4y;
/*      */     } 
/*      */     
/*  943 */     x1 += worldOriginX;
/*  944 */     y1 += worldOriginY;
/*  945 */     x2 += worldOriginX;
/*  946 */     y2 += worldOriginY;
/*  947 */     x3 += worldOriginX;
/*  948 */     y3 += worldOriginY;
/*  949 */     x4 += worldOriginX;
/*  950 */     y4 += worldOriginY;
/*      */     
/*  952 */     float u = region.u;
/*  953 */     float v = region.v2;
/*  954 */     float u2 = region.u2;
/*  955 */     float v2 = region.v;
/*      */     
/*  957 */     float color = this.colorPacked;
/*  958 */     int idx = this.vertexIndex;
/*  959 */     vertices[idx++] = x1;
/*  960 */     vertices[idx++] = y1;
/*  961 */     vertices[idx++] = color;
/*  962 */     vertices[idx++] = u;
/*  963 */     vertices[idx++] = v;
/*      */     
/*  965 */     vertices[idx++] = x2;
/*  966 */     vertices[idx++] = y2;
/*  967 */     vertices[idx++] = color;
/*  968 */     vertices[idx++] = u;
/*  969 */     vertices[idx++] = v2;
/*      */     
/*  971 */     vertices[idx++] = x3;
/*  972 */     vertices[idx++] = y3;
/*  973 */     vertices[idx++] = color;
/*  974 */     vertices[idx++] = u2;
/*  975 */     vertices[idx++] = v2;
/*      */     
/*  977 */     vertices[idx++] = x4;
/*  978 */     vertices[idx++] = y4;
/*  979 */     vertices[idx++] = color;
/*  980 */     vertices[idx++] = u2;
/*  981 */     vertices[idx++] = v;
/*  982 */     this.vertexIndex = idx;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(TextureRegion region, float x, float y, float originX, float originY, float width, float height, float scaleX, float scaleY, float rotation, boolean clockwise) {
/*      */     float x1, y1, x2, y2, x3, y3, x4, y4, u1, v1, u2, v2, u3, v3, u4, v4;
/*  988 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
/*      */     
/*  990 */     short[] triangles = this.triangles;
/*  991 */     float[] vertices = this.vertices;
/*      */     
/*  993 */     Texture texture = region.texture;
/*  994 */     if (texture != this.lastTexture) {
/*  995 */       switchTexture(texture);
/*  996 */     } else if (this.triangleIndex + 6 > triangles.length || this.vertexIndex + 20 > vertices.length) {
/*  997 */       flush();
/*      */     } 
/*  999 */     int triangleIndex = this.triangleIndex;
/* 1000 */     int startVertex = this.vertexIndex / 5;
/* 1001 */     triangles[triangleIndex++] = (short)startVertex;
/* 1002 */     triangles[triangleIndex++] = (short)(startVertex + 1);
/* 1003 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/* 1004 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/* 1005 */     triangles[triangleIndex++] = (short)(startVertex + 3);
/* 1006 */     triangles[triangleIndex++] = (short)startVertex;
/* 1007 */     this.triangleIndex = triangleIndex;
/*      */ 
/*      */     
/* 1010 */     float worldOriginX = x + originX;
/* 1011 */     float worldOriginY = y + originY;
/* 1012 */     float fx = -originX;
/* 1013 */     float fy = -originY;
/* 1014 */     float fx2 = width - originX;
/* 1015 */     float fy2 = height - originY;
/*      */ 
/*      */     
/* 1018 */     if (scaleX != 1.0F || scaleY != 1.0F) {
/* 1019 */       fx *= scaleX;
/* 1020 */       fy *= scaleY;
/* 1021 */       fx2 *= scaleX;
/* 1022 */       fy2 *= scaleY;
/*      */     } 
/*      */ 
/*      */     
/* 1026 */     float p1x = fx;
/* 1027 */     float p1y = fy;
/* 1028 */     float p2x = fx;
/* 1029 */     float p2y = fy2;
/* 1030 */     float p3x = fx2;
/* 1031 */     float p3y = fy2;
/* 1032 */     float p4x = fx2;
/* 1033 */     float p4y = fy;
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
/* 1045 */     if (rotation != 0.0F) {
/* 1046 */       float cos = MathUtils.cosDeg(rotation);
/* 1047 */       float sin = MathUtils.sinDeg(rotation);
/*      */       
/* 1049 */       x1 = cos * p1x - sin * p1y;
/* 1050 */       y1 = sin * p1x + cos * p1y;
/*      */       
/* 1052 */       x2 = cos * p2x - sin * p2y;
/* 1053 */       y2 = sin * p2x + cos * p2y;
/*      */       
/* 1055 */       x3 = cos * p3x - sin * p3y;
/* 1056 */       y3 = sin * p3x + cos * p3y;
/*      */       
/* 1058 */       x4 = x1 + x3 - x2;
/* 1059 */       y4 = y3 - y2 - y1;
/*      */     } else {
/* 1061 */       x1 = p1x;
/* 1062 */       y1 = p1y;
/*      */       
/* 1064 */       x2 = p2x;
/* 1065 */       y2 = p2y;
/*      */       
/* 1067 */       x3 = p3x;
/* 1068 */       y3 = p3y;
/*      */       
/* 1070 */       x4 = p4x;
/* 1071 */       y4 = p4y;
/*      */     } 
/*      */     
/* 1074 */     x1 += worldOriginX;
/* 1075 */     y1 += worldOriginY;
/* 1076 */     x2 += worldOriginX;
/* 1077 */     y2 += worldOriginY;
/* 1078 */     x3 += worldOriginX;
/* 1079 */     y3 += worldOriginY;
/* 1080 */     x4 += worldOriginX;
/* 1081 */     y4 += worldOriginY;
/*      */ 
/*      */     
/* 1084 */     if (clockwise) {
/* 1085 */       u1 = region.u2;
/* 1086 */       v1 = region.v2;
/* 1087 */       u2 = region.u;
/* 1088 */       v2 = region.v2;
/* 1089 */       u3 = region.u;
/* 1090 */       v3 = region.v;
/* 1091 */       u4 = region.u2;
/* 1092 */       v4 = region.v;
/*      */     } else {
/* 1094 */       u1 = region.u;
/* 1095 */       v1 = region.v;
/* 1096 */       u2 = region.u2;
/* 1097 */       v2 = region.v;
/* 1098 */       u3 = region.u2;
/* 1099 */       v3 = region.v2;
/* 1100 */       u4 = region.u;
/* 1101 */       v4 = region.v2;
/*      */     } 
/*      */     
/* 1104 */     float color = this.colorPacked;
/* 1105 */     int idx = this.vertexIndex;
/* 1106 */     vertices[idx++] = x1;
/* 1107 */     vertices[idx++] = y1;
/* 1108 */     vertices[idx++] = color;
/* 1109 */     vertices[idx++] = u1;
/* 1110 */     vertices[idx++] = v1;
/*      */     
/* 1112 */     vertices[idx++] = x2;
/* 1113 */     vertices[idx++] = y2;
/* 1114 */     vertices[idx++] = color;
/* 1115 */     vertices[idx++] = u2;
/* 1116 */     vertices[idx++] = v2;
/*      */     
/* 1118 */     vertices[idx++] = x3;
/* 1119 */     vertices[idx++] = y3;
/* 1120 */     vertices[idx++] = color;
/* 1121 */     vertices[idx++] = u3;
/* 1122 */     vertices[idx++] = v3;
/*      */     
/* 1124 */     vertices[idx++] = x4;
/* 1125 */     vertices[idx++] = y4;
/* 1126 */     vertices[idx++] = color;
/* 1127 */     vertices[idx++] = u4;
/* 1128 */     vertices[idx++] = v4;
/* 1129 */     this.vertexIndex = idx;
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(TextureRegion region, float width, float height, Affine2 transform) {
/* 1134 */     if (!this.drawing) throw new IllegalStateException("PolygonSpriteBatch.begin must be called before draw.");
/*      */     
/* 1136 */     short[] triangles = this.triangles;
/* 1137 */     float[] vertices = this.vertices;
/*      */     
/* 1139 */     Texture texture = region.texture;
/* 1140 */     if (texture != this.lastTexture) {
/* 1141 */       switchTexture(texture);
/* 1142 */     } else if (this.triangleIndex + 6 > triangles.length || this.vertexIndex + 20 > vertices.length) {
/* 1143 */       flush();
/*      */     } 
/* 1145 */     int triangleIndex = this.triangleIndex;
/* 1146 */     int startVertex = this.vertexIndex / 5;
/* 1147 */     triangles[triangleIndex++] = (short)startVertex;
/* 1148 */     triangles[triangleIndex++] = (short)(startVertex + 1);
/* 1149 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/* 1150 */     triangles[triangleIndex++] = (short)(startVertex + 2);
/* 1151 */     triangles[triangleIndex++] = (short)(startVertex + 3);
/* 1152 */     triangles[triangleIndex++] = (short)startVertex;
/* 1153 */     this.triangleIndex = triangleIndex;
/*      */ 
/*      */     
/* 1156 */     float x1 = transform.m02;
/* 1157 */     float y1 = transform.m12;
/* 1158 */     float x2 = transform.m01 * height + transform.m02;
/* 1159 */     float y2 = transform.m11 * height + transform.m12;
/* 1160 */     float x3 = transform.m00 * width + transform.m01 * height + transform.m02;
/* 1161 */     float y3 = transform.m10 * width + transform.m11 * height + transform.m12;
/* 1162 */     float x4 = transform.m00 * width + transform.m02;
/* 1163 */     float y4 = transform.m10 * width + transform.m12;
/*      */     
/* 1165 */     float u = region.u;
/* 1166 */     float v = region.v2;
/* 1167 */     float u2 = region.u2;
/* 1168 */     float v2 = region.v;
/*      */     
/* 1170 */     float color = this.colorPacked;
/* 1171 */     int idx = this.vertexIndex;
/* 1172 */     vertices[idx++] = x1;
/* 1173 */     vertices[idx++] = y1;
/* 1174 */     vertices[idx++] = color;
/* 1175 */     vertices[idx++] = u;
/* 1176 */     vertices[idx++] = v;
/*      */     
/* 1178 */     vertices[idx++] = x2;
/* 1179 */     vertices[idx++] = y2;
/* 1180 */     vertices[idx++] = color;
/* 1181 */     vertices[idx++] = u;
/* 1182 */     vertices[idx++] = v2;
/*      */     
/* 1184 */     vertices[idx++] = x3;
/* 1185 */     vertices[idx++] = y3;
/* 1186 */     vertices[idx++] = color;
/* 1187 */     vertices[idx++] = u2;
/* 1188 */     vertices[idx++] = v2;
/*      */     
/* 1190 */     vertices[idx++] = x4;
/* 1191 */     vertices[idx++] = y4;
/* 1192 */     vertices[idx++] = color;
/* 1193 */     vertices[idx++] = u2;
/* 1194 */     vertices[idx++] = v;
/* 1195 */     this.vertexIndex = idx;
/*      */   }
/*      */ 
/*      */   
/*      */   public void flush() {
/* 1200 */     if (this.vertexIndex == 0)
/*      */       return; 
/* 1202 */     this.renderCalls++;
/* 1203 */     this.totalRenderCalls++;
/* 1204 */     int trianglesInBatch = this.triangleIndex;
/* 1205 */     if (trianglesInBatch > this.maxTrianglesInBatch) this.maxTrianglesInBatch = trianglesInBatch;
/*      */     
/* 1207 */     this.lastTexture.bind();
/* 1208 */     Mesh mesh = this.mesh;
/* 1209 */     mesh.setVertices(this.vertices, 0, this.vertexIndex);
/* 1210 */     mesh.setIndices(this.triangles, 0, trianglesInBatch);
/* 1211 */     if (this.blendingDisabled) {
/* 1212 */       Gdx.gl.glDisable(3042);
/*      */     } else {
/* 1214 */       Gdx.gl.glEnable(3042);
/* 1215 */       if (this.blendSrcFunc != -1) Gdx.gl.glBlendFuncSeparate(this.blendSrcFunc, this.blendDstFunc, this.blendSrcFuncAlpha, this.blendDstFuncAlpha);
/*      */     
/*      */     } 
/* 1218 */     mesh.render((this.customShader != null) ? this.customShader : this.shader, 4, 0, trianglesInBatch);
/*      */     
/* 1220 */     this.vertexIndex = 0;
/* 1221 */     this.triangleIndex = 0;
/*      */   }
/*      */ 
/*      */   
/*      */   public void disableBlending() {
/* 1226 */     flush();
/* 1227 */     this.blendingDisabled = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void enableBlending() {
/* 1232 */     flush();
/* 1233 */     this.blendingDisabled = false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBlendFunction(int srcFunc, int dstFunc) {
/* 1238 */     setBlendFunctionSeparate(srcFunc, dstFunc, srcFunc, dstFunc);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBlendFunctionSeparate(int srcFuncColor, int dstFuncColor, int srcFuncAlpha, int dstFuncAlpha) {
/* 1243 */     if (this.blendSrcFunc == srcFuncColor && this.blendDstFunc == dstFuncColor && this.blendSrcFuncAlpha == srcFuncAlpha && this.blendDstFuncAlpha == dstFuncAlpha)
/*      */       return; 
/* 1245 */     flush();
/* 1246 */     this.blendSrcFunc = srcFuncColor;
/* 1247 */     this.blendDstFunc = dstFuncColor;
/* 1248 */     this.blendSrcFuncAlpha = srcFuncAlpha;
/* 1249 */     this.blendDstFuncAlpha = dstFuncAlpha;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getBlendSrcFunc() {
/* 1254 */     return this.blendSrcFunc;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getBlendDstFunc() {
/* 1259 */     return this.blendDstFunc;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getBlendSrcFuncAlpha() {
/* 1264 */     return this.blendSrcFuncAlpha;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getBlendDstFuncAlpha() {
/* 1269 */     return this.blendDstFuncAlpha;
/*      */   }
/*      */ 
/*      */   
/*      */   public void dispose() {
/* 1274 */     this.mesh.dispose();
/* 1275 */     if (this.ownsShader && this.shader != null) this.shader.dispose();
/*      */   
/*      */   }
/*      */   
/*      */   public Matrix4 getProjectionMatrix() {
/* 1280 */     return this.projectionMatrix;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix4 getTransformMatrix() {
/* 1285 */     return this.transformMatrix;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setProjectionMatrix(Matrix4 projection) {
/* 1290 */     if (this.drawing) flush(); 
/* 1291 */     this.projectionMatrix.set(projection);
/* 1292 */     if (this.drawing) setupMatrices();
/*      */   
/*      */   }
/*      */   
/*      */   public void setTransformMatrix(Matrix4 transform) {
/* 1297 */     if (this.drawing) flush(); 
/* 1298 */     this.transformMatrix.set(transform);
/* 1299 */     if (this.drawing) setupMatrices(); 
/*      */   }
/*      */   
/*      */   protected void setupMatrices() {
/* 1303 */     this.combinedMatrix.set(this.projectionMatrix).mul(this.transformMatrix);
/* 1304 */     if (this.customShader != null) {
/* 1305 */       this.customShader.setUniformMatrix("u_projTrans", this.combinedMatrix);
/* 1306 */       this.customShader.setUniformi("u_texture", 0);
/*      */     } else {
/* 1308 */       this.shader.setUniformMatrix("u_projTrans", this.combinedMatrix);
/* 1309 */       this.shader.setUniformi("u_texture", 0);
/*      */     } 
/*      */   }
/*      */   
/*      */   private void switchTexture(Texture texture) {
/* 1314 */     flush();
/* 1315 */     this.lastTexture = texture;
/* 1316 */     this.invTexWidth = 1.0F / texture.getWidth();
/* 1317 */     this.invTexHeight = 1.0F / texture.getHeight();
/*      */   }
/*      */ 
/*      */   
/*      */   public void setShader(ShaderProgram shader) {
/* 1322 */     if (this.drawing) {
/* 1323 */       flush();
/*      */     }
/* 1325 */     this.customShader = shader;
/* 1326 */     if (this.drawing) {
/* 1327 */       if (this.customShader != null) {
/* 1328 */         this.customShader.bind();
/*      */       } else {
/* 1330 */         this.shader.bind();
/* 1331 */       }  setupMatrices();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public ShaderProgram getShader() {
/* 1337 */     if (this.customShader == null) {
/* 1338 */       return this.shader;
/*      */     }
/* 1340 */     return this.customShader;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isBlendingEnabled() {
/* 1345 */     return !this.blendingDisabled;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isDrawing() {
/* 1350 */     return this.drawing;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\PolygonSpriteBatch.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */