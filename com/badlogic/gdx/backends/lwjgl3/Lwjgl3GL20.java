/*     */ package com.badlogic.gdx.backends.lwjgl3;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.GL20;
/*     */ import com.badlogic.gdx.utils.BufferUtils;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.nio.Buffer;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ import org.lwjgl.opengl.EXTFramebufferObject;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ import org.lwjgl.opengl.GL13;
/*     */ import org.lwjgl.opengl.GL14;
/*     */ import org.lwjgl.opengl.GL15;
/*     */ import org.lwjgl.opengl.GL20;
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
/*     */ class Lwjgl3GL20
/*     */   implements GL20
/*     */ {
/*  37 */   private ByteBuffer buffer = null;
/*  38 */   private FloatBuffer floatBuffer = null;
/*  39 */   private IntBuffer intBuffer = null;
/*     */   
/*     */   private void ensureBufferCapacity(int numBytes) {
/*  42 */     if (this.buffer == null || this.buffer.capacity() < numBytes) {
/*  43 */       this.buffer = BufferUtils.newByteBuffer(numBytes);
/*  44 */       this.floatBuffer = this.buffer.asFloatBuffer();
/*  45 */       this.intBuffer = this.buffer.asIntBuffer();
/*     */     } 
/*     */   }
/*     */   
/*     */   private FloatBuffer toFloatBuffer(float[] v, int offset, int count) {
/*  50 */     ensureBufferCapacity(count << 2);
/*  51 */     this.floatBuffer.clear();
/*  52 */     this.floatBuffer.limit(count);
/*  53 */     this.floatBuffer.put(v, offset, count);
/*  54 */     this.floatBuffer.position(0);
/*  55 */     return this.floatBuffer;
/*     */   }
/*     */   
/*     */   private IntBuffer toIntBuffer(int[] v, int offset, int count) {
/*  59 */     ensureBufferCapacity(count << 2);
/*  60 */     this.intBuffer.clear();
/*  61 */     this.intBuffer.limit(count);
/*  62 */     this.intBuffer.put(v, offset, count);
/*  63 */     this.intBuffer.position(0);
/*  64 */     return this.intBuffer;
/*     */   }
/*     */   
/*     */   public void glActiveTexture(int texture) {
/*  68 */     GL13.glActiveTexture(texture);
/*     */   }
/*     */   
/*     */   public void glAttachShader(int program, int shader) {
/*  72 */     GL20.glAttachShader(program, shader);
/*     */   }
/*     */   
/*     */   public void glBindAttribLocation(int program, int index, String name) {
/*  76 */     GL20.glBindAttribLocation(program, index, name);
/*     */   }
/*     */   
/*     */   public void glBindBuffer(int target, int buffer) {
/*  80 */     GL15.glBindBuffer(target, buffer);
/*     */   }
/*     */   
/*     */   public void glBindFramebuffer(int target, int framebuffer) {
/*  84 */     EXTFramebufferObject.glBindFramebufferEXT(target, framebuffer);
/*     */   }
/*     */   
/*     */   public void glBindRenderbuffer(int target, int renderbuffer) {
/*  88 */     EXTFramebufferObject.glBindRenderbufferEXT(target, renderbuffer);
/*     */   }
/*     */   
/*     */   public void glBindTexture(int target, int texture) {
/*  92 */     GL11.glBindTexture(target, texture);
/*     */   }
/*     */   
/*     */   public void glBlendColor(float red, float green, float blue, float alpha) {
/*  96 */     GL14.glBlendColor(red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void glBlendEquation(int mode) {
/* 100 */     GL14.glBlendEquation(mode);
/*     */   }
/*     */   
/*     */   public void glBlendEquationSeparate(int modeRGB, int modeAlpha) {
/* 104 */     GL20.glBlendEquationSeparate(modeRGB, modeAlpha);
/*     */   }
/*     */   
/*     */   public void glBlendFunc(int sfactor, int dfactor) {
/* 108 */     GL11.glBlendFunc(sfactor, dfactor);
/*     */   }
/*     */   
/*     */   public void glBlendFuncSeparate(int srcRGB, int dstRGB, int srcAlpha, int dstAlpha) {
/* 112 */     GL14.glBlendFuncSeparate(srcRGB, dstRGB, srcAlpha, dstAlpha);
/*     */   }
/*     */   
/*     */   public void glBufferData(int target, int size, Buffer data, int usage) {
/* 116 */     if (data == null) {
/* 117 */       GL15.glBufferData(target, size, usage);
/* 118 */     } else if (data instanceof ByteBuffer) {
/* 119 */       GL15.glBufferData(target, (ByteBuffer)data, usage);
/* 120 */     } else if (data instanceof IntBuffer) {
/* 121 */       GL15.glBufferData(target, (IntBuffer)data, usage);
/* 122 */     } else if (data instanceof FloatBuffer) {
/* 123 */       GL15.glBufferData(target, (FloatBuffer)data, usage);
/* 124 */     } else if (data instanceof DoubleBuffer) {
/* 125 */       GL15.glBufferData(target, (DoubleBuffer)data, usage);
/* 126 */     } else if (data instanceof ShortBuffer) {
/* 127 */       GL15.glBufferData(target, (ShortBuffer)data, usage);
/*     */     } 
/*     */   }
/*     */   public void glBufferSubData(int target, int offset, int size, Buffer data) {
/* 131 */     if (data == null)
/* 132 */       throw new GdxRuntimeException("Using null for the data not possible, blame LWJGL"); 
/* 133 */     if (data instanceof ByteBuffer) {
/* 134 */       GL15.glBufferSubData(target, offset, (ByteBuffer)data);
/* 135 */     } else if (data instanceof IntBuffer) {
/* 136 */       GL15.glBufferSubData(target, offset, (IntBuffer)data);
/* 137 */     } else if (data instanceof FloatBuffer) {
/* 138 */       GL15.glBufferSubData(target, offset, (FloatBuffer)data);
/* 139 */     } else if (data instanceof DoubleBuffer) {
/* 140 */       GL15.glBufferSubData(target, offset, (DoubleBuffer)data);
/* 141 */     } else if (data instanceof ShortBuffer) {
/* 142 */       GL15.glBufferSubData(target, offset, (ShortBuffer)data);
/*     */     } 
/*     */   }
/*     */   public int glCheckFramebufferStatus(int target) {
/* 146 */     return EXTFramebufferObject.glCheckFramebufferStatusEXT(target);
/*     */   }
/*     */   
/*     */   public void glClear(int mask) {
/* 150 */     GL11.glClear(mask);
/*     */   }
/*     */   
/*     */   public void glClearColor(float red, float green, float blue, float alpha) {
/* 154 */     GL11.glClearColor(red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void glClearDepthf(float depth) {
/* 158 */     GL11.glClearDepth(depth);
/*     */   }
/*     */   
/*     */   public void glClearStencil(int s) {
/* 162 */     GL11.glClearStencil(s);
/*     */   }
/*     */   
/*     */   public void glColorMask(boolean red, boolean green, boolean blue, boolean alpha) {
/* 166 */     GL11.glColorMask(red, green, blue, alpha);
/*     */   }
/*     */   
/*     */   public void glCompileShader(int shader) {
/* 170 */     GL20.glCompileShader(shader);
/*     */   }
/*     */ 
/*     */   
/*     */   public void glCompressedTexImage2D(int target, int level, int internalformat, int width, int height, int border, int imageSize, Buffer data) {
/* 175 */     if (data instanceof ByteBuffer) {
/* 176 */       GL13.glCompressedTexImage2D(target, level, internalformat, width, height, border, (ByteBuffer)data);
/*     */     } else {
/* 178 */       throw new GdxRuntimeException("Can't use " + data.getClass().getName() + " with this method. Use ByteBuffer instead.");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void glCompressedTexSubImage2D(int target, int level, int xoffset, int yoffset, int width, int height, int format, int imageSize, Buffer data) {
/* 184 */     throw new GdxRuntimeException("not implemented");
/*     */   }
/*     */   
/*     */   public void glCopyTexImage2D(int target, int level, int internalformat, int x, int y, int width, int height, int border) {
/* 188 */     GL11.glCopyTexImage2D(target, level, internalformat, x, y, width, height, border);
/*     */   }
/*     */   
/*     */   public void glCopyTexSubImage2D(int target, int level, int xoffset, int yoffset, int x, int y, int width, int height) {
/* 192 */     GL11.glCopyTexSubImage2D(target, level, xoffset, yoffset, x, y, width, height);
/*     */   }
/*     */   
/*     */   public int glCreateProgram() {
/* 196 */     return GL20.glCreateProgram();
/*     */   }
/*     */   
/*     */   public int glCreateShader(int type) {
/* 200 */     return GL20.glCreateShader(type);
/*     */   }
/*     */   
/*     */   public void glCullFace(int mode) {
/* 204 */     GL11.glCullFace(mode);
/*     */   }
/*     */   
/*     */   public void glDeleteBuffers(int n, IntBuffer buffers) {
/* 208 */     GL15.glDeleteBuffers(buffers);
/*     */   }
/*     */ 
/*     */   
/*     */   public void glDeleteBuffer(int buffer) {
/* 213 */     GL15.glDeleteBuffers(buffer);
/*     */   }
/*     */   
/*     */   public void glDeleteFramebuffers(int n, IntBuffer framebuffers) {
/* 217 */     EXTFramebufferObject.glDeleteFramebuffersEXT(framebuffers);
/*     */   }
/*     */ 
/*     */   
/*     */   public void glDeleteFramebuffer(int framebuffer) {
/* 222 */     EXTFramebufferObject.glDeleteFramebuffersEXT(framebuffer);
/*     */   }
/*     */   
/*     */   public void glDeleteProgram(int program) {
/* 226 */     GL20.glDeleteProgram(program);
/*     */   }
/*     */   
/*     */   public void glDeleteRenderbuffers(int n, IntBuffer renderbuffers) {
/* 230 */     EXTFramebufferObject.glDeleteRenderbuffersEXT(renderbuffers);
/*     */   }
/*     */   
/*     */   public void glDeleteRenderbuffer(int renderbuffer) {
/* 234 */     EXTFramebufferObject.glDeleteRenderbuffersEXT(renderbuffer);
/*     */   }
/*     */   
/*     */   public void glDeleteShader(int shader) {
/* 238 */     GL20.glDeleteShader(shader);
/*     */   }
/*     */   
/*     */   public void glDeleteTextures(int n, IntBuffer textures) {
/* 242 */     GL11.glDeleteTextures(textures);
/*     */   }
/*     */ 
/*     */   
/*     */   public void glDeleteTexture(int texture) {
/* 247 */     GL11.glDeleteTextures(texture);
/*     */   }
/*     */   
/*     */   public void glDepthFunc(int func) {
/* 251 */     GL11.glDepthFunc(func);
/*     */   }
/*     */   
/*     */   public void glDepthMask(boolean flag) {
/* 255 */     GL11.glDepthMask(flag);
/*     */   }
/*     */   
/*     */   public void glDepthRangef(float zNear, float zFar) {
/* 259 */     GL11.glDepthRange(zNear, zFar);
/*     */   }
/*     */   
/*     */   public void glDetachShader(int program, int shader) {
/* 263 */     GL20.glDetachShader(program, shader);
/*     */   }
/*     */   
/*     */   public void glDisable(int cap) {
/* 267 */     GL11.glDisable(cap);
/*     */   }
/*     */   
/*     */   public void glDisableVertexAttribArray(int index) {
/* 271 */     GL20.glDisableVertexAttribArray(index);
/*     */   }
/*     */   
/*     */   public void glDrawArrays(int mode, int first, int count) {
/* 275 */     GL11.glDrawArrays(mode, first, count);
/*     */   }
/*     */   
/*     */   public void glDrawElements(int mode, int count, int type, Buffer indices) {
/* 279 */     if (indices instanceof ShortBuffer && type == 5123) {
/* 280 */       GL11.glDrawElements(mode, (ShortBuffer)indices);
/* 281 */     } else if (indices instanceof ByteBuffer && type == 5123) {
/* 282 */       GL11.glDrawElements(mode, ((ByteBuffer)indices).asShortBuffer());
/* 283 */     } else if (indices instanceof ByteBuffer && type == 5121) {
/* 284 */       GL11.glDrawElements(mode, (ByteBuffer)indices);
/*     */     } else {
/* 286 */       throw new GdxRuntimeException("Can't use " + indices.getClass().getName() + " with this method. Use ShortBuffer or ByteBuffer instead. Blame LWJGL");
/*     */     } 
/*     */   }
/*     */   
/*     */   public void glEnable(int cap) {
/* 291 */     GL11.glEnable(cap);
/*     */   }
/*     */   
/*     */   public void glEnableVertexAttribArray(int index) {
/* 295 */     GL20.glEnableVertexAttribArray(index);
/*     */   }
/*     */   
/*     */   public void glFinish() {
/* 299 */     GL11.glFinish();
/*     */   }
/*     */   
/*     */   public void glFlush() {
/* 303 */     GL11.glFlush();
/*     */   }
/*     */   
/*     */   public void glFramebufferRenderbuffer(int target, int attachment, int renderbuffertarget, int renderbuffer) {
/* 307 */     EXTFramebufferObject.glFramebufferRenderbufferEXT(target, attachment, renderbuffertarget, renderbuffer);
/*     */   }
/*     */   
/*     */   public void glFramebufferTexture2D(int target, int attachment, int textarget, int texture, int level) {
/* 311 */     EXTFramebufferObject.glFramebufferTexture2DEXT(target, attachment, textarget, texture, level);
/*     */   }
/*     */   
/*     */   public void glFrontFace(int mode) {
/* 315 */     GL11.glFrontFace(mode);
/*     */   }
/*     */   
/*     */   public void glGenBuffers(int n, IntBuffer buffers) {
/* 319 */     GL15.glGenBuffers(buffers);
/*     */   }
/*     */   
/*     */   public int glGenBuffer() {
/* 323 */     return GL15.glGenBuffers();
/*     */   }
/*     */   
/*     */   public void glGenFramebuffers(int n, IntBuffer framebuffers) {
/* 327 */     EXTFramebufferObject.glGenFramebuffersEXT(framebuffers);
/*     */   }
/*     */   
/*     */   public int glGenFramebuffer() {
/* 331 */     return EXTFramebufferObject.glGenFramebuffersEXT();
/*     */   }
/*     */   
/*     */   public void glGenRenderbuffers(int n, IntBuffer renderbuffers) {
/* 335 */     EXTFramebufferObject.glGenRenderbuffersEXT(renderbuffers);
/*     */   }
/*     */   
/*     */   public int glGenRenderbuffer() {
/* 339 */     return EXTFramebufferObject.glGenRenderbuffersEXT();
/*     */   }
/*     */   
/*     */   public void glGenTextures(int n, IntBuffer textures) {
/* 343 */     GL11.glGenTextures(textures);
/*     */   }
/*     */   
/*     */   public int glGenTexture() {
/* 347 */     return GL11.glGenTextures();
/*     */   }
/*     */   
/*     */   public void glGenerateMipmap(int target) {
/* 351 */     EXTFramebufferObject.glGenerateMipmapEXT(target);
/*     */   }
/*     */   
/*     */   public String glGetActiveAttrib(int program, int index, IntBuffer size, IntBuffer type) {
/* 355 */     return GL20.glGetActiveAttrib(program, index, 256, size, type);
/*     */   }
/*     */   
/*     */   public String glGetActiveUniform(int program, int index, IntBuffer size, IntBuffer type) {
/* 359 */     return GL20.glGetActiveUniform(program, index, 256, size, type);
/*     */   }
/*     */   
/*     */   public void glGetAttachedShaders(int program, int maxcount, Buffer count, IntBuffer shaders) {
/* 363 */     GL20.glGetAttachedShaders(program, (IntBuffer)count, shaders);
/*     */   }
/*     */   
/*     */   public int glGetAttribLocation(int program, String name) {
/* 367 */     return GL20.glGetAttribLocation(program, name);
/*     */   }
/*     */   
/*     */   public void glGetBooleanv(int pname, Buffer params) {
/* 371 */     GL11.glGetBooleanv(pname, (ByteBuffer)params);
/*     */   }
/*     */   
/*     */   public void glGetBufferParameteriv(int target, int pname, IntBuffer params) {
/* 375 */     GL15.glGetBufferParameteriv(target, pname, params);
/*     */   }
/*     */   
/*     */   public int glGetError() {
/* 379 */     return GL11.glGetError();
/*     */   }
/*     */   
/*     */   public void glGetFloatv(int pname, FloatBuffer params) {
/* 383 */     GL11.glGetFloatv(pname, params);
/*     */   }
/*     */   
/*     */   public void glGetFramebufferAttachmentParameteriv(int target, int attachment, int pname, IntBuffer params) {
/* 387 */     EXTFramebufferObject.glGetFramebufferAttachmentParameterivEXT(target, attachment, pname, params);
/*     */   }
/*     */   
/*     */   public void glGetIntegerv(int pname, IntBuffer params) {
/* 391 */     GL11.glGetIntegerv(pname, params);
/*     */   }
/*     */   
/*     */   public String glGetProgramInfoLog(int program) {
/* 395 */     ByteBuffer buffer = ByteBuffer.allocateDirect(10240);
/* 396 */     buffer.order(ByteOrder.nativeOrder());
/* 397 */     ByteBuffer tmp = ByteBuffer.allocateDirect(4);
/* 398 */     tmp.order(ByteOrder.nativeOrder());
/* 399 */     IntBuffer intBuffer = tmp.asIntBuffer();
/*     */     
/* 401 */     GL20.glGetProgramInfoLog(program, intBuffer, buffer);
/* 402 */     int numBytes = intBuffer.get(0);
/* 403 */     byte[] bytes = new byte[numBytes];
/* 404 */     buffer.get(bytes);
/* 405 */     return new String(bytes);
/*     */   }
/*     */   
/*     */   public void glGetProgramiv(int program, int pname, IntBuffer params) {
/* 409 */     GL20.glGetProgramiv(program, pname, params);
/*     */   }
/*     */   
/*     */   public void glGetRenderbufferParameteriv(int target, int pname, IntBuffer params) {
/* 413 */     EXTFramebufferObject.glGetRenderbufferParameterivEXT(target, pname, params);
/*     */   }
/*     */   
/*     */   public String glGetShaderInfoLog(int shader) {
/* 417 */     ByteBuffer buffer = ByteBuffer.allocateDirect(10240);
/* 418 */     buffer.order(ByteOrder.nativeOrder());
/* 419 */     ByteBuffer tmp = ByteBuffer.allocateDirect(4);
/* 420 */     tmp.order(ByteOrder.nativeOrder());
/* 421 */     IntBuffer intBuffer = tmp.asIntBuffer();
/*     */     
/* 423 */     GL20.glGetShaderInfoLog(shader, intBuffer, buffer);
/* 424 */     int numBytes = intBuffer.get(0);
/* 425 */     byte[] bytes = new byte[numBytes];
/* 426 */     buffer.get(bytes);
/* 427 */     return new String(bytes);
/*     */   }
/*     */   
/*     */   public void glGetShaderPrecisionFormat(int shadertype, int precisiontype, IntBuffer range, IntBuffer precision) {
/* 431 */     throw new UnsupportedOperationException("unsupported, won't implement");
/*     */   }
/*     */   
/*     */   public void glGetShaderiv(int shader, int pname, IntBuffer params) {
/* 435 */     GL20.glGetShaderiv(shader, pname, params);
/*     */   }
/*     */   
/*     */   public String glGetString(int name) {
/* 439 */     return GL11.glGetString(name);
/*     */   }
/*     */   
/*     */   public void glGetTexParameterfv(int target, int pname, FloatBuffer params) {
/* 443 */     GL11.glGetTexParameterfv(target, pname, params);
/*     */   }
/*     */   
/*     */   public void glGetTexParameteriv(int target, int pname, IntBuffer params) {
/* 447 */     GL11.glGetTexParameteriv(target, pname, params);
/*     */   }
/*     */   
/*     */   public int glGetUniformLocation(int program, String name) {
/* 451 */     return GL20.glGetUniformLocation(program, name);
/*     */   }
/*     */   
/*     */   public void glGetUniformfv(int program, int location, FloatBuffer params) {
/* 455 */     GL20.glGetUniformfv(program, location, params);
/*     */   }
/*     */   
/*     */   public void glGetUniformiv(int program, int location, IntBuffer params) {
/* 459 */     GL20.glGetUniformiv(program, location, params);
/*     */   }
/*     */   
/*     */   public void glGetVertexAttribPointerv(int index, int pname, Buffer pointer) {
/* 463 */     throw new UnsupportedOperationException("unsupported, won't implement");
/*     */   }
/*     */   
/*     */   public void glGetVertexAttribfv(int index, int pname, FloatBuffer params) {
/* 467 */     GL20.glGetVertexAttribfv(index, pname, params);
/*     */   }
/*     */   
/*     */   public void glGetVertexAttribiv(int index, int pname, IntBuffer params) {
/* 471 */     GL20.glGetVertexAttribiv(index, pname, params);
/*     */   }
/*     */   
/*     */   public void glHint(int target, int mode) {
/* 475 */     GL11.glHint(target, mode);
/*     */   }
/*     */   
/*     */   public boolean glIsBuffer(int buffer) {
/* 479 */     return GL15.glIsBuffer(buffer);
/*     */   }
/*     */   
/*     */   public boolean glIsEnabled(int cap) {
/* 483 */     return GL11.glIsEnabled(cap);
/*     */   }
/*     */   
/*     */   public boolean glIsFramebuffer(int framebuffer) {
/* 487 */     return EXTFramebufferObject.glIsFramebufferEXT(framebuffer);
/*     */   }
/*     */   
/*     */   public boolean glIsProgram(int program) {
/* 491 */     return GL20.glIsProgram(program);
/*     */   }
/*     */   
/*     */   public boolean glIsRenderbuffer(int renderbuffer) {
/* 495 */     return EXTFramebufferObject.glIsRenderbufferEXT(renderbuffer);
/*     */   }
/*     */   
/*     */   public boolean glIsShader(int shader) {
/* 499 */     return GL20.glIsShader(shader);
/*     */   }
/*     */   
/*     */   public boolean glIsTexture(int texture) {
/* 503 */     return GL11.glIsTexture(texture);
/*     */   }
/*     */   
/*     */   public void glLineWidth(float width) {
/* 507 */     GL11.glLineWidth(width);
/*     */   }
/*     */   
/*     */   public void glLinkProgram(int program) {
/* 511 */     GL20.glLinkProgram(program);
/*     */   }
/*     */   
/*     */   public void glPixelStorei(int pname, int param) {
/* 515 */     GL11.glPixelStorei(pname, param);
/*     */   }
/*     */   
/*     */   public void glPolygonOffset(float factor, float units) {
/* 519 */     GL11.glPolygonOffset(factor, units);
/*     */   }
/*     */   
/*     */   public void glReadPixels(int x, int y, int width, int height, int format, int type, Buffer pixels) {
/* 523 */     if (pixels instanceof ByteBuffer) {
/* 524 */       GL11.glReadPixels(x, y, width, height, format, type, (ByteBuffer)pixels);
/* 525 */     } else if (pixels instanceof ShortBuffer) {
/* 526 */       GL11.glReadPixels(x, y, width, height, format, type, (ShortBuffer)pixels);
/* 527 */     } else if (pixels instanceof IntBuffer) {
/* 528 */       GL11.glReadPixels(x, y, width, height, format, type, (IntBuffer)pixels);
/* 529 */     } else if (pixels instanceof FloatBuffer) {
/* 530 */       GL11.glReadPixels(x, y, width, height, format, type, (FloatBuffer)pixels);
/*     */     } else {
/* 532 */       throw new GdxRuntimeException("Can't use " + pixels.getClass().getName() + " with this method. Use ByteBuffer, ShortBuffer, IntBuffer or FloatBuffer instead. Blame LWJGL");
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void glReleaseShaderCompiler() {}
/*     */ 
/*     */   
/*     */   public void glRenderbufferStorage(int target, int internalformat, int width, int height) {
/* 541 */     EXTFramebufferObject.glRenderbufferStorageEXT(target, internalformat, width, height);
/*     */   }
/*     */   
/*     */   public void glSampleCoverage(float value, boolean invert) {
/* 545 */     GL13.glSampleCoverage(value, invert);
/*     */   }
/*     */   
/*     */   public void glScissor(int x, int y, int width, int height) {
/* 549 */     GL11.glScissor(x, y, width, height);
/*     */   }
/*     */   
/*     */   public void glShaderBinary(int n, IntBuffer shaders, int binaryformat, Buffer binary, int length) {
/* 553 */     throw new UnsupportedOperationException("unsupported, won't implement");
/*     */   }
/*     */   
/*     */   public void glShaderSource(int shader, String string) {
/* 557 */     GL20.glShaderSource(shader, string);
/*     */   }
/*     */   
/*     */   public void glStencilFunc(int func, int ref, int mask) {
/* 561 */     GL11.glStencilFunc(func, ref, mask);
/*     */   }
/*     */   
/*     */   public void glStencilFuncSeparate(int face, int func, int ref, int mask) {
/* 565 */     GL20.glStencilFuncSeparate(face, func, ref, mask);
/*     */   }
/*     */   
/*     */   public void glStencilMask(int mask) {
/* 569 */     GL11.glStencilMask(mask);
/*     */   }
/*     */   
/*     */   public void glStencilMaskSeparate(int face, int mask) {
/* 573 */     GL20.glStencilMaskSeparate(face, mask);
/*     */   }
/*     */   
/*     */   public void glStencilOp(int fail, int zfail, int zpass) {
/* 577 */     GL11.glStencilOp(fail, zfail, zpass);
/*     */   }
/*     */   
/*     */   public void glStencilOpSeparate(int face, int fail, int zfail, int zpass) {
/* 581 */     GL20.glStencilOpSeparate(face, fail, zfail, zpass);
/*     */   }
/*     */ 
/*     */   
/*     */   public void glTexImage2D(int target, int level, int internalformat, int width, int height, int border, int format, int type, Buffer pixels) {
/* 586 */     if (pixels == null) {
/* 587 */       GL11.glTexImage2D(target, level, internalformat, width, height, border, format, type, (ByteBuffer)null);
/* 588 */     } else if (pixels instanceof ByteBuffer) {
/* 589 */       GL11.glTexImage2D(target, level, internalformat, width, height, border, format, type, (ByteBuffer)pixels);
/* 590 */     } else if (pixels instanceof ShortBuffer) {
/* 591 */       GL11.glTexImage2D(target, level, internalformat, width, height, border, format, type, (ShortBuffer)pixels);
/* 592 */     } else if (pixels instanceof IntBuffer) {
/* 593 */       GL11.glTexImage2D(target, level, internalformat, width, height, border, format, type, (IntBuffer)pixels);
/* 594 */     } else if (pixels instanceof FloatBuffer) {
/* 595 */       GL11.glTexImage2D(target, level, internalformat, width, height, border, format, type, (FloatBuffer)pixels);
/* 596 */     } else if (pixels instanceof DoubleBuffer) {
/* 597 */       GL11.glTexImage2D(target, level, internalformat, width, height, border, format, type, (DoubleBuffer)pixels);
/*     */     } else {
/* 599 */       throw new GdxRuntimeException("Can't use " + pixels.getClass().getName() + " with this method. Use ByteBuffer, ShortBuffer, IntBuffer, FloatBuffer or DoubleBuffer instead. Blame LWJGL");
/*     */     } 
/*     */   }
/*     */   
/*     */   public void glTexParameterf(int target, int pname, float param) {
/* 604 */     GL11.glTexParameterf(target, pname, param);
/*     */   }
/*     */   
/*     */   public void glTexParameterfv(int target, int pname, FloatBuffer params) {
/* 608 */     GL11.glTexParameterfv(target, pname, params);
/*     */   }
/*     */   
/*     */   public void glTexParameteri(int target, int pname, int param) {
/* 612 */     GL11.glTexParameteri(target, pname, param);
/*     */   }
/*     */   
/*     */   public void glTexParameteriv(int target, int pname, IntBuffer params) {
/* 616 */     GL11.glTexParameteriv(target, pname, params);
/*     */   }
/*     */ 
/*     */   
/*     */   public void glTexSubImage2D(int target, int level, int xoffset, int yoffset, int width, int height, int format, int type, Buffer pixels) {
/* 621 */     if (pixels instanceof ByteBuffer) {
/* 622 */       GL11.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, (ByteBuffer)pixels);
/* 623 */     } else if (pixels instanceof ShortBuffer) {
/* 624 */       GL11.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, (ShortBuffer)pixels);
/* 625 */     } else if (pixels instanceof IntBuffer) {
/* 626 */       GL11.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, (IntBuffer)pixels);
/* 627 */     } else if (pixels instanceof FloatBuffer) {
/* 628 */       GL11.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, (FloatBuffer)pixels);
/* 629 */     } else if (pixels instanceof DoubleBuffer) {
/* 630 */       GL11.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, (DoubleBuffer)pixels);
/*     */     } else {
/* 632 */       throw new GdxRuntimeException("Can't use " + pixels.getClass().getName() + " with this method. Use ByteBuffer, ShortBuffer, IntBuffer, FloatBuffer or DoubleBuffer instead. Blame LWJGL");
/*     */     } 
/*     */   }
/*     */   
/*     */   public void glUniform1f(int location, float x) {
/* 637 */     GL20.glUniform1f(location, x);
/*     */   }
/*     */   
/*     */   public void glUniform1fv(int location, int count, FloatBuffer v) {
/* 641 */     GL20.glUniform1fv(location, v);
/*     */   }
/*     */   
/*     */   public void glUniform1fv(int location, int count, float[] v, int offset) {
/* 645 */     GL20.glUniform1fv(location, toFloatBuffer(v, offset, count));
/*     */   }
/*     */   
/*     */   public void glUniform1i(int location, int x) {
/* 649 */     GL20.glUniform1i(location, x);
/*     */   }
/*     */   
/*     */   public void glUniform1iv(int location, int count, IntBuffer v) {
/* 653 */     GL20.glUniform1iv(location, v);
/*     */   }
/*     */ 
/*     */   
/*     */   public void glUniform1iv(int location, int count, int[] v, int offset) {
/* 658 */     GL20.glUniform1iv(location, toIntBuffer(v, offset, count));
/*     */   }
/*     */   
/*     */   public void glUniform2f(int location, float x, float y) {
/* 662 */     GL20.glUniform2f(location, x, y);
/*     */   }
/*     */   
/*     */   public void glUniform2fv(int location, int count, FloatBuffer v) {
/* 666 */     GL20.glUniform2fv(location, v);
/*     */   }
/*     */   
/*     */   public void glUniform2fv(int location, int count, float[] v, int offset) {
/* 670 */     GL20.glUniform2fv(location, toFloatBuffer(v, offset, count << 1));
/*     */   }
/*     */   
/*     */   public void glUniform2i(int location, int x, int y) {
/* 674 */     GL20.glUniform2i(location, x, y);
/*     */   }
/*     */   
/*     */   public void glUniform2iv(int location, int count, IntBuffer v) {
/* 678 */     GL20.glUniform2iv(location, v);
/*     */   }
/*     */   
/*     */   public void glUniform2iv(int location, int count, int[] v, int offset) {
/* 682 */     GL20.glUniform2iv(location, toIntBuffer(v, offset, count << 1));
/*     */   }
/*     */   
/*     */   public void glUniform3f(int location, float x, float y, float z) {
/* 686 */     GL20.glUniform3f(location, x, y, z);
/*     */   }
/*     */   
/*     */   public void glUniform3fv(int location, int count, FloatBuffer v) {
/* 690 */     GL20.glUniform3fv(location, v);
/*     */   }
/*     */   
/*     */   public void glUniform3fv(int location, int count, float[] v, int offset) {
/* 694 */     GL20.glUniform3fv(location, toFloatBuffer(v, offset, count * 3));
/*     */   }
/*     */   
/*     */   public void glUniform3i(int location, int x, int y, int z) {
/* 698 */     GL20.glUniform3i(location, x, y, z);
/*     */   }
/*     */   
/*     */   public void glUniform3iv(int location, int count, IntBuffer v) {
/* 702 */     GL20.glUniform3iv(location, v);
/*     */   }
/*     */   
/*     */   public void glUniform3iv(int location, int count, int[] v, int offset) {
/* 706 */     GL20.glUniform3iv(location, toIntBuffer(v, offset, count * 3));
/*     */   }
/*     */   
/*     */   public void glUniform4f(int location, float x, float y, float z, float w) {
/* 710 */     GL20.glUniform4f(location, x, y, z, w);
/*     */   }
/*     */   
/*     */   public void glUniform4fv(int location, int count, FloatBuffer v) {
/* 714 */     GL20.glUniform4fv(location, v);
/*     */   }
/*     */   
/*     */   public void glUniform4fv(int location, int count, float[] v, int offset) {
/* 718 */     GL20.glUniform4fv(location, toFloatBuffer(v, offset, count << 2));
/*     */   }
/*     */   
/*     */   public void glUniform4i(int location, int x, int y, int z, int w) {
/* 722 */     GL20.glUniform4i(location, x, y, z, w);
/*     */   }
/*     */   
/*     */   public void glUniform4iv(int location, int count, IntBuffer v) {
/* 726 */     GL20.glUniform4iv(location, v);
/*     */   }
/*     */   
/*     */   public void glUniform4iv(int location, int count, int[] v, int offset) {
/* 730 */     GL20.glUniform4iv(location, toIntBuffer(v, offset, count << 2));
/*     */   }
/*     */   
/*     */   public void glUniformMatrix2fv(int location, int count, boolean transpose, FloatBuffer value) {
/* 734 */     GL20.glUniformMatrix2fv(location, transpose, value);
/*     */   }
/*     */   
/*     */   public void glUniformMatrix2fv(int location, int count, boolean transpose, float[] value, int offset) {
/* 738 */     GL20.glUniformMatrix2fv(location, transpose, toFloatBuffer(value, offset, count << 2));
/*     */   }
/*     */   
/*     */   public void glUniformMatrix3fv(int location, int count, boolean transpose, FloatBuffer value) {
/* 742 */     GL20.glUniformMatrix3fv(location, transpose, value);
/*     */   }
/*     */   
/*     */   public void glUniformMatrix3fv(int location, int count, boolean transpose, float[] value, int offset) {
/* 746 */     GL20.glUniformMatrix3fv(location, transpose, toFloatBuffer(value, offset, count * 9));
/*     */   }
/*     */   
/*     */   public void glUniformMatrix4fv(int location, int count, boolean transpose, FloatBuffer value) {
/* 750 */     GL20.glUniformMatrix4fv(location, transpose, value);
/*     */   }
/*     */   
/*     */   public void glUniformMatrix4fv(int location, int count, boolean transpose, float[] value, int offset) {
/* 754 */     GL20.glUniformMatrix4fv(location, transpose, toFloatBuffer(value, offset, count << 4));
/*     */   }
/*     */   
/*     */   public void glUseProgram(int program) {
/* 758 */     GL20.glUseProgram(program);
/*     */   }
/*     */   
/*     */   public void glValidateProgram(int program) {
/* 762 */     GL20.glValidateProgram(program);
/*     */   }
/*     */   
/*     */   public void glVertexAttrib1f(int indx, float x) {
/* 766 */     GL20.glVertexAttrib1f(indx, x);
/*     */   }
/*     */   
/*     */   public void glVertexAttrib1fv(int indx, FloatBuffer values) {
/* 770 */     GL20.glVertexAttrib1f(indx, values.get());
/*     */   }
/*     */   
/*     */   public void glVertexAttrib2f(int indx, float x, float y) {
/* 774 */     GL20.glVertexAttrib2f(indx, x, y);
/*     */   }
/*     */   
/*     */   public void glVertexAttrib2fv(int indx, FloatBuffer values) {
/* 778 */     GL20.glVertexAttrib2f(indx, values.get(), values.get());
/*     */   }
/*     */   
/*     */   public void glVertexAttrib3f(int indx, float x, float y, float z) {
/* 782 */     GL20.glVertexAttrib3f(indx, x, y, z);
/*     */   }
/*     */   
/*     */   public void glVertexAttrib3fv(int indx, FloatBuffer values) {
/* 786 */     GL20.glVertexAttrib3f(indx, values.get(), values.get(), values.get());
/*     */   }
/*     */   
/*     */   public void glVertexAttrib4f(int indx, float x, float y, float z, float w) {
/* 790 */     GL20.glVertexAttrib4f(indx, x, y, z, w);
/*     */   }
/*     */   
/*     */   public void glVertexAttrib4fv(int indx, FloatBuffer values) {
/* 794 */     GL20.glVertexAttrib4f(indx, values.get(), values.get(), values.get(), values.get());
/*     */   }
/*     */   
/*     */   public void glVertexAttribPointer(int indx, int size, int type, boolean normalized, int stride, Buffer buffer) {
/* 798 */     if (buffer instanceof ByteBuffer) {
/* 799 */       if (type == 5120) {
/* 800 */         GL20.glVertexAttribPointer(indx, size, type, normalized, stride, (ByteBuffer)buffer);
/* 801 */       } else if (type == 5121) {
/* 802 */         GL20.glVertexAttribPointer(indx, size, type, normalized, stride, (ByteBuffer)buffer);
/* 803 */       } else if (type == 5122) {
/* 804 */         GL20.glVertexAttribPointer(indx, size, type, normalized, stride, ((ByteBuffer)buffer).asShortBuffer());
/* 805 */       } else if (type == 5123) {
/* 806 */         GL20.glVertexAttribPointer(indx, size, type, normalized, stride, ((ByteBuffer)buffer).asShortBuffer());
/* 807 */       } else if (type == 5126) {
/* 808 */         GL20.glVertexAttribPointer(indx, size, type, normalized, stride, ((ByteBuffer)buffer).asFloatBuffer());
/*     */       } else {
/* 810 */         throw new GdxRuntimeException("Can't use " + buffer
/*     */             
/* 812 */             .getClass().getName() + " with type " + type + " with this method. Use ByteBuffer and one of GL_BYTE, GL_UNSIGNED_BYTE, GL_SHORT, GL_UNSIGNED_SHORT or GL_FLOAT for type. Blame LWJGL");
/*     */       }
/*     */     
/*     */     }
/* 816 */     else if (buffer instanceof FloatBuffer) {
/* 817 */       if (type == 5126) {
/* 818 */         GL20.glVertexAttribPointer(indx, size, type, normalized, stride, (FloatBuffer)buffer);
/*     */       } else {
/* 820 */         throw new GdxRuntimeException("Can't use " + buffer.getClass().getName() + " with type " + type + " with this method.");
/*     */       } 
/*     */     } else {
/* 823 */       throw new GdxRuntimeException("Can't use " + buffer.getClass().getName() + " with this method. Use ByteBuffer instead. Blame LWJGL");
/*     */     } 
/*     */   }
/*     */   
/*     */   public void glViewport(int x, int y, int width, int height) {
/* 828 */     GL11.glViewport(x, y, width, height);
/*     */   }
/*     */   
/*     */   public void glDrawElements(int mode, int count, int type, int indices) {
/* 832 */     GL11.glDrawElements(mode, count, type, indices);
/*     */   }
/*     */   
/*     */   public void glVertexAttribPointer(int indx, int size, int type, boolean normalized, int stride, int ptr) {
/* 836 */     GL20.glVertexAttribPointer(indx, size, type, normalized, stride, ptr);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\Lwjgl3GL20.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */