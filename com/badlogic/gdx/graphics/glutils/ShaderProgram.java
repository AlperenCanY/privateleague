/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.Application;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.GL20;
/*     */ import com.badlogic.gdx.math.Matrix3;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.math.Vector3;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.BufferUtils;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.ObjectIntMap;
/*     */ import com.badlogic.gdx.utils.ObjectMap;
/*     */ import java.nio.Buffer;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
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
/*     */ public class ShaderProgram
/*     */   implements Disposable
/*     */ {
/*     */   public static final String POSITION_ATTRIBUTE = "a_position";
/*     */   public static final String NORMAL_ATTRIBUTE = "a_normal";
/*     */   public static final String COLOR_ATTRIBUTE = "a_color";
/*     */   public static final String TEXCOORD_ATTRIBUTE = "a_texCoord";
/*     */   public static final String TANGENT_ATTRIBUTE = "a_tangent";
/*     */   public static final String BINORMAL_ATTRIBUTE = "a_binormal";
/*     */   public static final String BONEWEIGHT_ATTRIBUTE = "a_boneWeight";
/*     */   public static boolean pedantic = true;
/*  86 */   public static String prependVertexCode = "";
/*     */ 
/*     */ 
/*     */   
/*  90 */   public static String prependFragmentCode = "";
/*     */ 
/*     */   
/*  93 */   private static final ObjectMap<Application, Array<ShaderProgram>> shaders = new ObjectMap();
/*     */ 
/*     */   
/*  96 */   private String log = "";
/*     */ 
/*     */   
/*     */   private boolean isCompiled;
/*     */ 
/*     */   
/* 102 */   private final ObjectIntMap<String> uniforms = new ObjectIntMap();
/*     */ 
/*     */   
/* 105 */   private final ObjectIntMap<String> uniformTypes = new ObjectIntMap();
/*     */ 
/*     */   
/* 108 */   private final ObjectIntMap<String> uniformSizes = new ObjectIntMap();
/*     */ 
/*     */   
/*     */   private String[] uniformNames;
/*     */ 
/*     */   
/* 114 */   private final ObjectIntMap<String> attributes = new ObjectIntMap();
/*     */ 
/*     */   
/* 117 */   private final ObjectIntMap<String> attributeTypes = new ObjectIntMap();
/*     */ 
/*     */   
/* 120 */   private final ObjectIntMap<String> attributeSizes = new ObjectIntMap();
/*     */ 
/*     */   
/*     */   private String[] attributeNames;
/*     */ 
/*     */   
/*     */   private int program;
/*     */ 
/*     */   
/*     */   private int vertexShaderHandle;
/*     */ 
/*     */   
/*     */   private int fragmentShaderHandle;
/*     */ 
/*     */   
/*     */   private final FloatBuffer matrix;
/*     */ 
/*     */   
/*     */   private final String vertexShaderSource;
/*     */ 
/*     */   
/*     */   private final String fragmentShaderSource;
/*     */ 
/*     */   
/*     */   private boolean invalidated;
/*     */ 
/*     */   
/* 147 */   private int refCount = 0;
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
/*     */   public ShaderProgram(FileHandle vertexShader, FileHandle fragmentShader) {
/* 176 */     this(vertexShader.readString(), fragmentShader.readString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void compileShaders(String vertexShader, String fragmentShader) {
/* 184 */     this.vertexShaderHandle = loadShader(35633, vertexShader);
/* 185 */     this.fragmentShaderHandle = loadShader(35632, fragmentShader);
/*     */     
/* 187 */     if (this.vertexShaderHandle == -1 || this.fragmentShaderHandle == -1) {
/* 188 */       this.isCompiled = false;
/*     */       
/*     */       return;
/*     */     } 
/* 192 */     this.program = linkProgram(createProgram());
/* 193 */     if (this.program == -1) {
/* 194 */       this.isCompiled = false;
/*     */       
/*     */       return;
/*     */     } 
/* 198 */     this.isCompiled = true;
/*     */   }
/*     */   
/*     */   private int loadShader(int type, String source) {
/* 202 */     GL20 gl = Gdx.gl20;
/* 203 */     IntBuffer intbuf = BufferUtils.newIntBuffer(1);
/*     */     
/* 205 */     int shader = gl.glCreateShader(type);
/* 206 */     if (shader == 0) return -1;
/*     */     
/* 208 */     gl.glShaderSource(shader, source);
/* 209 */     gl.glCompileShader(shader);
/* 210 */     gl.glGetShaderiv(shader, 35713, intbuf);
/*     */     
/* 212 */     int compiled = intbuf.get(0);
/* 213 */     if (compiled == 0) {
/*     */ 
/*     */ 
/*     */       
/* 217 */       String infoLog = gl.glGetShaderInfoLog(shader);
/* 218 */       this.log += (type == 35633) ? "Vertex shader\n" : "Fragment shader:\n";
/* 219 */       this.log += infoLog;
/*     */       
/* 221 */       return -1;
/*     */     } 
/*     */     
/* 224 */     return shader;
/*     */   }
/*     */   
/*     */   protected int createProgram() {
/* 228 */     GL20 gl = Gdx.gl20;
/* 229 */     int program = gl.glCreateProgram();
/* 230 */     return (program != 0) ? program : -1;
/*     */   }
/*     */   
/*     */   private int linkProgram(int program) {
/* 234 */     GL20 gl = Gdx.gl20;
/* 235 */     if (program == -1) return -1;
/*     */     
/* 237 */     gl.glAttachShader(program, this.vertexShaderHandle);
/* 238 */     gl.glAttachShader(program, this.fragmentShaderHandle);
/* 239 */     gl.glLinkProgram(program);
/*     */     
/* 241 */     ByteBuffer tmp = ByteBuffer.allocateDirect(4);
/* 242 */     tmp.order(ByteOrder.nativeOrder());
/* 243 */     IntBuffer intbuf = tmp.asIntBuffer();
/*     */     
/* 245 */     gl.glGetProgramiv(program, 35714, intbuf);
/* 246 */     int linked = intbuf.get(0);
/* 247 */     if (linked == 0) {
/*     */ 
/*     */ 
/*     */       
/* 251 */       this.log = Gdx.gl20.glGetProgramInfoLog(program);
/*     */       
/* 253 */       return -1;
/*     */     } 
/*     */     
/* 256 */     return program;
/*     */   }
/*     */   
/* 259 */   static final IntBuffer intbuf = BufferUtils.newIntBuffer(1);
/*     */   IntBuffer params;
/*     */   IntBuffer type;
/*     */   
/*     */   public String getLog() {
/* 264 */     if (this.isCompiled) {
/*     */ 
/*     */ 
/*     */       
/* 268 */       this.log = Gdx.gl20.glGetProgramInfoLog(this.program);
/*     */       
/* 270 */       return this.log;
/*     */     } 
/* 272 */     return this.log;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCompiled() {
/* 278 */     return this.isCompiled;
/*     */   }
/*     */   
/*     */   private int fetchAttributeLocation(String name) {
/* 282 */     GL20 gl = Gdx.gl20;
/*     */     
/*     */     int location;
/*     */     
/* 286 */     if ((location = this.attributes.get(name, -2)) == -2) {
/* 287 */       location = gl.glGetAttribLocation(this.program, name);
/* 288 */       this.attributes.put(name, location);
/*     */     } 
/* 290 */     return location;
/*     */   }
/*     */   
/*     */   private int fetchUniformLocation(String name) {
/* 294 */     return fetchUniformLocation(name, pedantic);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int fetchUniformLocation(String name, boolean pedantic) {
/*     */     int location;
/* 301 */     if ((location = this.uniforms.get(name, -2)) == -2) {
/* 302 */       location = Gdx.gl20.glGetUniformLocation(this.program, name);
/* 303 */       if (location == -1 && pedantic) {
/* 304 */         if (this.isCompiled) throw new IllegalArgumentException("No uniform with name '" + name + "' in shader"); 
/* 305 */         throw new IllegalStateException("An attempted fetch uniform from uncompiled shader \n" + getLog());
/*     */       } 
/* 307 */       this.uniforms.put(name, location);
/*     */     } 
/* 309 */     return location;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformi(String name, int value) {
/* 317 */     GL20 gl = Gdx.gl20;
/* 318 */     checkManaged();
/* 319 */     int location = fetchUniformLocation(name);
/* 320 */     gl.glUniform1i(location, value);
/*     */   }
/*     */   
/*     */   public void setUniformi(int location, int value) {
/* 324 */     GL20 gl = Gdx.gl20;
/* 325 */     checkManaged();
/* 326 */     gl.glUniform1i(location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformi(String name, int value1, int value2) {
/* 335 */     GL20 gl = Gdx.gl20;
/* 336 */     checkManaged();
/* 337 */     int location = fetchUniformLocation(name);
/* 338 */     gl.glUniform2i(location, value1, value2);
/*     */   }
/*     */   
/*     */   public void setUniformi(int location, int value1, int value2) {
/* 342 */     GL20 gl = Gdx.gl20;
/* 343 */     checkManaged();
/* 344 */     gl.glUniform2i(location, value1, value2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformi(String name, int value1, int value2, int value3) {
/* 354 */     GL20 gl = Gdx.gl20;
/* 355 */     checkManaged();
/* 356 */     int location = fetchUniformLocation(name);
/* 357 */     gl.glUniform3i(location, value1, value2, value3);
/*     */   }
/*     */   
/*     */   public void setUniformi(int location, int value1, int value2, int value3) {
/* 361 */     GL20 gl = Gdx.gl20;
/* 362 */     checkManaged();
/* 363 */     gl.glUniform3i(location, value1, value2, value3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformi(String name, int value1, int value2, int value3, int value4) {
/* 374 */     GL20 gl = Gdx.gl20;
/* 375 */     checkManaged();
/* 376 */     int location = fetchUniformLocation(name);
/* 377 */     gl.glUniform4i(location, value1, value2, value3, value4);
/*     */   }
/*     */   
/*     */   public void setUniformi(int location, int value1, int value2, int value3, int value4) {
/* 381 */     GL20 gl = Gdx.gl20;
/* 382 */     checkManaged();
/* 383 */     gl.glUniform4i(location, value1, value2, value3, value4);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformf(String name, float value) {
/* 391 */     GL20 gl = Gdx.gl20;
/* 392 */     checkManaged();
/* 393 */     int location = fetchUniformLocation(name);
/* 394 */     gl.glUniform1f(location, value);
/*     */   }
/*     */   
/*     */   public void setUniformf(int location, float value) {
/* 398 */     GL20 gl = Gdx.gl20;
/* 399 */     checkManaged();
/* 400 */     gl.glUniform1f(location, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformf(String name, float value1, float value2) {
/* 409 */     GL20 gl = Gdx.gl20;
/* 410 */     checkManaged();
/* 411 */     int location = fetchUniformLocation(name);
/* 412 */     gl.glUniform2f(location, value1, value2);
/*     */   }
/*     */   
/*     */   public void setUniformf(int location, float value1, float value2) {
/* 416 */     GL20 gl = Gdx.gl20;
/* 417 */     checkManaged();
/* 418 */     gl.glUniform2f(location, value1, value2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformf(String name, float value1, float value2, float value3) {
/* 428 */     GL20 gl = Gdx.gl20;
/* 429 */     checkManaged();
/* 430 */     int location = fetchUniformLocation(name);
/* 431 */     gl.glUniform3f(location, value1, value2, value3);
/*     */   }
/*     */   
/*     */   public void setUniformf(int location, float value1, float value2, float value3) {
/* 435 */     GL20 gl = Gdx.gl20;
/* 436 */     checkManaged();
/* 437 */     gl.glUniform3f(location, value1, value2, value3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformf(String name, float value1, float value2, float value3, float value4) {
/* 448 */     GL20 gl = Gdx.gl20;
/* 449 */     checkManaged();
/* 450 */     int location = fetchUniformLocation(name);
/* 451 */     gl.glUniform4f(location, value1, value2, value3, value4);
/*     */   }
/*     */   
/*     */   public void setUniformf(int location, float value1, float value2, float value3, float value4) {
/* 455 */     GL20 gl = Gdx.gl20;
/* 456 */     checkManaged();
/* 457 */     gl.glUniform4f(location, value1, value2, value3, value4);
/*     */   }
/*     */   
/*     */   public void setUniform1fv(String name, float[] values, int offset, int length) {
/* 461 */     GL20 gl = Gdx.gl20;
/* 462 */     checkManaged();
/* 463 */     int location = fetchUniformLocation(name);
/* 464 */     gl.glUniform1fv(location, length, values, offset);
/*     */   }
/*     */   
/*     */   public void setUniform1fv(int location, float[] values, int offset, int length) {
/* 468 */     GL20 gl = Gdx.gl20;
/* 469 */     checkManaged();
/* 470 */     gl.glUniform1fv(location, length, values, offset);
/*     */   }
/*     */   
/*     */   public void setUniform2fv(String name, float[] values, int offset, int length) {
/* 474 */     GL20 gl = Gdx.gl20;
/* 475 */     checkManaged();
/* 476 */     int location = fetchUniformLocation(name);
/* 477 */     gl.glUniform2fv(location, length / 2, values, offset);
/*     */   }
/*     */   
/*     */   public void setUniform2fv(int location, float[] values, int offset, int length) {
/* 481 */     GL20 gl = Gdx.gl20;
/* 482 */     checkManaged();
/* 483 */     gl.glUniform2fv(location, length / 2, values, offset);
/*     */   }
/*     */   
/*     */   public void setUniform3fv(String name, float[] values, int offset, int length) {
/* 487 */     GL20 gl = Gdx.gl20;
/* 488 */     checkManaged();
/* 489 */     int location = fetchUniformLocation(name);
/* 490 */     gl.glUniform3fv(location, length / 3, values, offset);
/*     */   }
/*     */   
/*     */   public void setUniform3fv(int location, float[] values, int offset, int length) {
/* 494 */     GL20 gl = Gdx.gl20;
/* 495 */     checkManaged();
/* 496 */     gl.glUniform3fv(location, length / 3, values, offset);
/*     */   }
/*     */   
/*     */   public void setUniform4fv(String name, float[] values, int offset, int length) {
/* 500 */     GL20 gl = Gdx.gl20;
/* 501 */     checkManaged();
/* 502 */     int location = fetchUniformLocation(name);
/* 503 */     gl.glUniform4fv(location, length / 4, values, offset);
/*     */   }
/*     */   
/*     */   public void setUniform4fv(int location, float[] values, int offset, int length) {
/* 507 */     GL20 gl = Gdx.gl20;
/* 508 */     checkManaged();
/* 509 */     gl.glUniform4fv(location, length / 4, values, offset);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformMatrix(String name, Matrix4 matrix) {
/* 517 */     setUniformMatrix(name, matrix, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformMatrix(String name, Matrix4 matrix, boolean transpose) {
/* 526 */     setUniformMatrix(fetchUniformLocation(name), matrix, transpose);
/*     */   }
/*     */   
/*     */   public void setUniformMatrix(int location, Matrix4 matrix) {
/* 530 */     setUniformMatrix(location, matrix, false);
/*     */   }
/*     */   
/*     */   public void setUniformMatrix(int location, Matrix4 matrix, boolean transpose) {
/* 534 */     GL20 gl = Gdx.gl20;
/* 535 */     checkManaged();
/* 536 */     gl.glUniformMatrix4fv(location, 1, transpose, matrix.val, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformMatrix(String name, Matrix3 matrix) {
/* 544 */     setUniformMatrix(name, matrix, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformMatrix(String name, Matrix3 matrix, boolean transpose) {
/* 553 */     setUniformMatrix(fetchUniformLocation(name), matrix, transpose);
/*     */   }
/*     */   
/*     */   public void setUniformMatrix(int location, Matrix3 matrix) {
/* 557 */     setUniformMatrix(location, matrix, false);
/*     */   }
/*     */   
/*     */   public void setUniformMatrix(int location, Matrix3 matrix, boolean transpose) {
/* 561 */     GL20 gl = Gdx.gl20;
/* 562 */     checkManaged();
/* 563 */     gl.glUniformMatrix3fv(location, 1, transpose, matrix.val, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformMatrix3fv(String name, FloatBuffer buffer, int count, boolean transpose) {
/* 572 */     GL20 gl = Gdx.gl20;
/* 573 */     checkManaged();
/* 574 */     buffer.position(0);
/* 575 */     int location = fetchUniformLocation(name);
/* 576 */     gl.glUniformMatrix3fv(location, count, transpose, buffer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformMatrix4fv(String name, FloatBuffer buffer, int count, boolean transpose) {
/* 585 */     GL20 gl = Gdx.gl20;
/* 586 */     checkManaged();
/* 587 */     buffer.position(0);
/* 588 */     int location = fetchUniformLocation(name);
/* 589 */     gl.glUniformMatrix4fv(location, count, transpose, buffer);
/*     */   }
/*     */   
/*     */   public void setUniformMatrix4fv(int location, float[] values, int offset, int length) {
/* 593 */     GL20 gl = Gdx.gl20;
/* 594 */     checkManaged();
/* 595 */     gl.glUniformMatrix4fv(location, length / 16, false, values, offset);
/*     */   }
/*     */   
/*     */   public void setUniformMatrix4fv(String name, float[] values, int offset, int length) {
/* 599 */     setUniformMatrix4fv(fetchUniformLocation(name), values, offset, length);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformf(String name, Vector2 values) {
/* 607 */     setUniformf(name, values.x, values.y);
/*     */   }
/*     */   
/*     */   public void setUniformf(int location, Vector2 values) {
/* 611 */     setUniformf(location, values.x, values.y);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformf(String name, Vector3 values) {
/* 619 */     setUniformf(name, values.x, values.y, values.z);
/*     */   }
/*     */   
/*     */   public void setUniformf(int location, Vector3 values) {
/* 623 */     setUniformf(location, values.x, values.y, values.z);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUniformf(String name, Color values) {
/* 631 */     setUniformf(name, values.r, values.g, values.b, values.a);
/*     */   }
/*     */   
/*     */   public void setUniformf(int location, Color values) {
/* 635 */     setUniformf(location, values.r, values.g, values.b, values.a);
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
/*     */   public void setVertexAttribute(String name, int size, int type, boolean normalize, int stride, Buffer buffer) {
/* 648 */     GL20 gl = Gdx.gl20;
/* 649 */     checkManaged();
/* 650 */     int location = fetchAttributeLocation(name);
/* 651 */     if (location == -1)
/* 652 */       return;  gl.glVertexAttribPointer(location, size, type, normalize, stride, buffer);
/*     */   }
/*     */   
/*     */   public void setVertexAttribute(int location, int size, int type, boolean normalize, int stride, Buffer buffer) {
/* 656 */     GL20 gl = Gdx.gl20;
/* 657 */     checkManaged();
/* 658 */     gl.glVertexAttribPointer(location, size, type, normalize, stride, buffer);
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
/*     */   public void setVertexAttribute(String name, int size, int type, boolean normalize, int stride, int offset) {
/* 671 */     GL20 gl = Gdx.gl20;
/* 672 */     checkManaged();
/* 673 */     int location = fetchAttributeLocation(name);
/* 674 */     if (location == -1)
/* 675 */       return;  gl.glVertexAttribPointer(location, size, type, normalize, stride, offset);
/*     */   }
/*     */   
/*     */   public void setVertexAttribute(int location, int size, int type, boolean normalize, int stride, int offset) {
/* 679 */     GL20 gl = Gdx.gl20;
/* 680 */     checkManaged();
/* 681 */     gl.glVertexAttribPointer(location, size, type, normalize, stride, offset);
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void begin() {
/* 687 */     bind();
/*     */   }
/*     */   
/*     */   public void bind() {
/* 691 */     GL20 gl = Gdx.gl20;
/* 692 */     checkManaged();
/* 693 */     gl.glUseProgram(this.program);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void end() {}
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 703 */     GL20 gl = Gdx.gl20;
/* 704 */     gl.glUseProgram(0);
/* 705 */     gl.glDeleteShader(this.vertexShaderHandle);
/* 706 */     gl.glDeleteShader(this.fragmentShaderHandle);
/* 707 */     gl.glDeleteProgram(this.program);
/* 708 */     if (shaders.get(Gdx.app) != null) ((Array)shaders.get(Gdx.app)).removeValue(this, true);
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void disableVertexAttribute(String name) {
/* 715 */     GL20 gl = Gdx.gl20;
/* 716 */     checkManaged();
/* 717 */     int location = fetchAttributeLocation(name);
/* 718 */     if (location == -1)
/* 719 */       return;  gl.glDisableVertexAttribArray(location);
/*     */   }
/*     */   
/*     */   public void disableVertexAttribute(int location) {
/* 723 */     GL20 gl = Gdx.gl20;
/* 724 */     checkManaged();
/* 725 */     gl.glDisableVertexAttribArray(location);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void enableVertexAttribute(String name) {
/* 732 */     GL20 gl = Gdx.gl20;
/* 733 */     checkManaged();
/* 734 */     int location = fetchAttributeLocation(name);
/* 735 */     if (location == -1)
/* 736 */       return;  gl.glEnableVertexAttribArray(location);
/*     */   }
/*     */   
/*     */   public void enableVertexAttribute(int location) {
/* 740 */     GL20 gl = Gdx.gl20;
/* 741 */     checkManaged();
/* 742 */     gl.glEnableVertexAttribArray(location);
/*     */   }
/*     */   
/*     */   private void checkManaged() {
/* 746 */     if (this.invalidated) {
/* 747 */       compileShaders(this.vertexShaderSource, this.fragmentShaderSource);
/* 748 */       this.invalidated = false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void addManagedShader(Application app, ShaderProgram shaderProgram) {
/* 753 */     Array<ShaderProgram> managedResources = (Array<ShaderProgram>)shaders.get(app);
/* 754 */     if (managedResources == null) managedResources = new Array(); 
/* 755 */     managedResources.add(shaderProgram);
/* 756 */     shaders.put(app, managedResources);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void invalidateAllShaderPrograms(Application app) {
/* 762 */     if (Gdx.gl20 == null)
/*     */       return; 
/* 764 */     Array<ShaderProgram> shaderArray = (Array<ShaderProgram>)shaders.get(app);
/* 765 */     if (shaderArray == null)
/*     */       return; 
/* 767 */     for (int i = 0; i < shaderArray.size; i++) {
/* 768 */       ((ShaderProgram)shaderArray.get(i)).invalidated = true;
/* 769 */       ((ShaderProgram)shaderArray.get(i)).checkManaged();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void clearAllShaderPrograms(Application app) {
/* 774 */     shaders.remove(app);
/*     */   }
/*     */   
/*     */   public static String getManagedStatus() {
/* 778 */     StringBuilder builder = new StringBuilder();
/* 779 */     int i = 0;
/* 780 */     builder.append("Managed shaders/app: { ");
/* 781 */     for (ObjectMap.Keys<Application> keys = shaders.keys().iterator(); keys.hasNext(); ) { Application app = keys.next();
/* 782 */       builder.append(((Array)shaders.get(app)).size);
/* 783 */       builder.append(" "); }
/*     */     
/* 785 */     builder.append("}");
/* 786 */     return builder.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getNumManagedShaderPrograms() {
/* 791 */     return ((Array)shaders.get(Gdx.app)).size;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAttributef(String name, float value1, float value2, float value3, float value4) {
/* 802 */     GL20 gl = Gdx.gl20;
/* 803 */     int location = fetchAttributeLocation(name);
/* 804 */     gl.glVertexAttrib4f(location, value1, value2, value3, value4);
/*     */   }
/*     */   
/* 807 */   public ShaderProgram(String vertexShader, String fragmentShader) { this.params = BufferUtils.newIntBuffer(1);
/* 808 */     this.type = BufferUtils.newIntBuffer(1); if (vertexShader == null) throw new IllegalArgumentException("vertex shader must not be null");  if (fragmentShader == null)
/*     */       throw new IllegalArgumentException("fragment shader must not be null");  if (prependVertexCode != null && prependVertexCode.length() > 0)
/*     */       vertexShader = prependVertexCode + vertexShader;  if (prependFragmentCode != null && prependFragmentCode.length() > 0)
/* 811 */       fragmentShader = prependFragmentCode + fragmentShader;  this.vertexShaderSource = vertexShader; this.fragmentShaderSource = fragmentShader; this.matrix = BufferUtils.newFloatBuffer(16); compileShaders(vertexShader, fragmentShader); if (isCompiled()) { fetchAttributes(); fetchUniforms(); addManagedShader(Gdx.app, this); }  } private void fetchUniforms() { this.params.clear();
/* 812 */     Gdx.gl20.glGetProgramiv(this.program, 35718, this.params);
/* 813 */     int numUniforms = this.params.get(0);
/*     */     
/* 815 */     this.uniformNames = new String[numUniforms];
/*     */     
/* 817 */     for (int i = 0; i < numUniforms; i++) {
/* 818 */       this.params.clear();
/* 819 */       this.params.put(0, 1);
/* 820 */       this.type.clear();
/* 821 */       String name = Gdx.gl20.glGetActiveUniform(this.program, i, this.params, this.type);
/* 822 */       int location = Gdx.gl20.glGetUniformLocation(this.program, name);
/* 823 */       this.uniforms.put(name, location);
/* 824 */       this.uniformTypes.put(name, this.type.get(0));
/* 825 */       this.uniformSizes.put(name, this.params.get(0));
/* 826 */       this.uniformNames[i] = name;
/*     */     }  }
/*     */ 
/*     */   
/*     */   private void fetchAttributes() {
/* 831 */     this.params.clear();
/* 832 */     Gdx.gl20.glGetProgramiv(this.program, 35721, this.params);
/* 833 */     int numAttributes = this.params.get(0);
/*     */     
/* 835 */     this.attributeNames = new String[numAttributes];
/*     */     
/* 837 */     for (int i = 0; i < numAttributes; i++) {
/* 838 */       this.params.clear();
/* 839 */       this.params.put(0, 1);
/* 840 */       this.type.clear();
/* 841 */       String name = Gdx.gl20.glGetActiveAttrib(this.program, i, this.params, this.type);
/* 842 */       int location = Gdx.gl20.glGetAttribLocation(this.program, name);
/* 843 */       this.attributes.put(name, location);
/* 844 */       this.attributeTypes.put(name, this.type.get(0));
/* 845 */       this.attributeSizes.put(name, this.params.get(0));
/* 846 */       this.attributeNames[i] = name;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasAttribute(String name) {
/* 853 */     return this.attributes.containsKey(name);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getAttributeType(String name) {
/* 859 */     return this.attributeTypes.get(name, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getAttributeLocation(String name) {
/* 865 */     return this.attributes.get(name, -1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getAttributeSize(String name) {
/* 871 */     return this.attributeSizes.get(name, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasUniform(String name) {
/* 877 */     return this.uniforms.containsKey(name);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getUniformType(String name) {
/* 883 */     return this.uniformTypes.get(name, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getUniformLocation(String name) {
/* 889 */     return this.uniforms.get(name, -1);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getUniformSize(String name) {
/* 895 */     return this.uniformSizes.get(name, 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] getAttributes() {
/* 900 */     return this.attributeNames;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] getUniforms() {
/* 905 */     return this.uniformNames;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getVertexShaderSource() {
/* 910 */     return this.vertexShaderSource;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getFragmentShaderSource() {
/* 915 */     return this.fragmentShaderSource;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHandle() {
/* 920 */     return this.program;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\ShaderProgram.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */