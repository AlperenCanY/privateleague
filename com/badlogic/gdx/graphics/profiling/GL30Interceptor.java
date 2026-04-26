/*      */ package com.badlogic.gdx.graphics.profiling;
/*      */ 
/*      */ import com.badlogic.gdx.graphics.GL30;
/*      */ import java.nio.Buffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.nio.LongBuffer;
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
/*      */ public class GL30Interceptor
/*      */   extends GLInterceptor
/*      */   implements GL30
/*      */ {
/*      */   protected final GL30 gl30;
/*      */   
/*      */   protected GL30Interceptor(GLProfiler glProfiler, GL30 gl30) {
/*   34 */     super(glProfiler);
/*   35 */     this.gl30 = gl30;
/*      */   }
/*      */   
/*      */   private void check() {
/*   39 */     int error = this.gl30.glGetError();
/*   40 */     while (error != 0) {
/*   41 */       this.glProfiler.getListener().onError(error);
/*   42 */       error = this.gl30.glGetError();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void glActiveTexture(int texture) {
/*   48 */     this.calls++;
/*   49 */     this.gl30.glActiveTexture(texture);
/*   50 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBindTexture(int target, int texture) {
/*   55 */     this.textureBindings++;
/*   56 */     this.calls++;
/*   57 */     this.gl30.glBindTexture(target, texture);
/*   58 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBlendFunc(int sfactor, int dfactor) {
/*   63 */     this.calls++;
/*   64 */     this.gl30.glBlendFunc(sfactor, dfactor);
/*   65 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glClear(int mask) {
/*   70 */     this.calls++;
/*   71 */     this.gl30.glClear(mask);
/*   72 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glClearColor(float red, float green, float blue, float alpha) {
/*   77 */     this.calls++;
/*   78 */     this.gl30.glClearColor(red, green, blue, alpha);
/*   79 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glClearDepthf(float depth) {
/*   84 */     this.calls++;
/*   85 */     this.gl30.glClearDepthf(depth);
/*   86 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glClearStencil(int s) {
/*   91 */     this.calls++;
/*   92 */     this.gl30.glClearStencil(s);
/*   93 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glColorMask(boolean red, boolean green, boolean blue, boolean alpha) {
/*   98 */     this.calls++;
/*   99 */     this.gl30.glColorMask(red, green, blue, alpha);
/*  100 */     check();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void glCompressedTexImage2D(int target, int level, int internalformat, int width, int height, int border, int imageSize, Buffer data) {
/*  106 */     this.calls++;
/*  107 */     this.gl30.glCompressedTexImage2D(target, level, internalformat, width, height, border, imageSize, data);
/*  108 */     check();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void glCompressedTexSubImage2D(int target, int level, int xoffset, int yoffset, int width, int height, int format, int imageSize, Buffer data) {
/*  114 */     this.calls++;
/*  115 */     this.gl30.glCompressedTexSubImage2D(target, level, xoffset, yoffset, width, height, format, imageSize, data);
/*  116 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glCopyTexImage2D(int target, int level, int internalformat, int x, int y, int width, int height, int border) {
/*  121 */     this.calls++;
/*  122 */     this.gl30.glCopyTexImage2D(target, level, internalformat, x, y, width, height, border);
/*  123 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glCopyTexSubImage2D(int target, int level, int xoffset, int yoffset, int x, int y, int width, int height) {
/*  128 */     this.calls++;
/*  129 */     this.gl30.glCopyTexSubImage2D(target, level, xoffset, yoffset, x, y, width, height);
/*  130 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glCullFace(int mode) {
/*  135 */     this.calls++;
/*  136 */     this.gl30.glCullFace(mode);
/*  137 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteTextures(int n, IntBuffer textures) {
/*  142 */     this.calls++;
/*  143 */     this.gl30.glDeleteTextures(n, textures);
/*  144 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteTexture(int texture) {
/*  149 */     this.calls++;
/*  150 */     this.gl30.glDeleteTexture(texture);
/*  151 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDepthFunc(int func) {
/*  156 */     this.calls++;
/*  157 */     this.gl30.glDepthFunc(func);
/*  158 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDepthMask(boolean flag) {
/*  163 */     this.calls++;
/*  164 */     this.gl30.glDepthMask(flag);
/*  165 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDepthRangef(float zNear, float zFar) {
/*  170 */     this.calls++;
/*  171 */     this.gl30.glDepthRangef(zNear, zFar);
/*  172 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDisable(int cap) {
/*  177 */     this.calls++;
/*  178 */     this.gl30.glDisable(cap);
/*  179 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDrawArrays(int mode, int first, int count) {
/*  184 */     this.vertexCount.put(count);
/*  185 */     this.drawCalls++;
/*  186 */     this.calls++;
/*  187 */     this.gl30.glDrawArrays(mode, first, count);
/*  188 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDrawElements(int mode, int count, int type, Buffer indices) {
/*  193 */     this.vertexCount.put(count);
/*  194 */     this.drawCalls++;
/*  195 */     this.calls++;
/*  196 */     this.gl30.glDrawElements(mode, count, type, indices);
/*  197 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glEnable(int cap) {
/*  202 */     this.calls++;
/*  203 */     this.gl30.glEnable(cap);
/*  204 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glFinish() {
/*  209 */     this.calls++;
/*  210 */     this.gl30.glFinish();
/*  211 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glFlush() {
/*  216 */     this.calls++;
/*  217 */     this.gl30.glFlush();
/*  218 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glFrontFace(int mode) {
/*  223 */     this.calls++;
/*  224 */     this.gl30.glFrontFace(mode);
/*  225 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGenTextures(int n, IntBuffer textures) {
/*  230 */     this.calls++;
/*  231 */     this.gl30.glGenTextures(n, textures);
/*  232 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public int glGenTexture() {
/*  237 */     this.calls++;
/*  238 */     int result = this.gl30.glGenTexture();
/*  239 */     check();
/*  240 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public int glGetError() {
/*  245 */     this.calls++;
/*      */     
/*  247 */     return this.gl30.glGetError();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetIntegerv(int pname, IntBuffer params) {
/*  252 */     this.calls++;
/*  253 */     this.gl30.glGetIntegerv(pname, params);
/*  254 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public String glGetString(int name) {
/*  259 */     this.calls++;
/*  260 */     String result = this.gl30.glGetString(name);
/*  261 */     check();
/*  262 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glHint(int target, int mode) {
/*  267 */     this.calls++;
/*  268 */     this.gl30.glHint(target, mode);
/*  269 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glLineWidth(float width) {
/*  274 */     this.calls++;
/*  275 */     this.gl30.glLineWidth(width);
/*  276 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glPixelStorei(int pname, int param) {
/*  281 */     this.calls++;
/*  282 */     this.gl30.glPixelStorei(pname, param);
/*  283 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glPolygonOffset(float factor, float units) {
/*  288 */     this.calls++;
/*  289 */     this.gl30.glPolygonOffset(factor, units);
/*  290 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glReadPixels(int x, int y, int width, int height, int format, int type, Buffer pixels) {
/*  295 */     this.calls++;
/*  296 */     this.gl30.glReadPixels(x, y, width, height, format, type, pixels);
/*  297 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glScissor(int x, int y, int width, int height) {
/*  302 */     this.calls++;
/*  303 */     this.gl30.glScissor(x, y, width, height);
/*  304 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glStencilFunc(int func, int ref, int mask) {
/*  309 */     this.calls++;
/*  310 */     this.gl30.glStencilFunc(func, ref, mask);
/*  311 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glStencilMask(int mask) {
/*  316 */     this.calls++;
/*  317 */     this.gl30.glStencilMask(mask);
/*  318 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glStencilOp(int fail, int zfail, int zpass) {
/*  323 */     this.calls++;
/*  324 */     this.gl30.glStencilOp(fail, zfail, zpass);
/*  325 */     check();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void glTexImage2D(int target, int level, int internalformat, int width, int height, int border, int format, int type, Buffer pixels) {
/*  331 */     this.calls++;
/*  332 */     this.gl30.glTexImage2D(target, level, internalformat, width, height, border, format, type, pixels);
/*  333 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glTexParameterf(int target, int pname, float param) {
/*  338 */     this.calls++;
/*  339 */     this.gl30.glTexParameterf(target, pname, param);
/*  340 */     check();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void glTexSubImage2D(int target, int level, int xoffset, int yoffset, int width, int height, int format, int type, Buffer pixels) {
/*  346 */     this.calls++;
/*  347 */     this.gl30.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, pixels);
/*  348 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glViewport(int x, int y, int width, int height) {
/*  353 */     this.calls++;
/*  354 */     this.gl30.glViewport(x, y, width, height);
/*  355 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glAttachShader(int program, int shader) {
/*  360 */     this.calls++;
/*  361 */     this.gl30.glAttachShader(program, shader);
/*  362 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBindAttribLocation(int program, int index, String name) {
/*  367 */     this.calls++;
/*  368 */     this.gl30.glBindAttribLocation(program, index, name);
/*  369 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBindBuffer(int target, int buffer) {
/*  374 */     this.calls++;
/*  375 */     this.gl30.glBindBuffer(target, buffer);
/*  376 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBindFramebuffer(int target, int framebuffer) {
/*  381 */     this.calls++;
/*  382 */     this.gl30.glBindFramebuffer(target, framebuffer);
/*  383 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBindRenderbuffer(int target, int renderbuffer) {
/*  388 */     this.calls++;
/*  389 */     this.gl30.glBindRenderbuffer(target, renderbuffer);
/*  390 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBlendColor(float red, float green, float blue, float alpha) {
/*  395 */     this.calls++;
/*  396 */     this.gl30.glBlendColor(red, green, blue, alpha);
/*  397 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBlendEquation(int mode) {
/*  402 */     this.calls++;
/*  403 */     this.gl30.glBlendEquation(mode);
/*  404 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBlendEquationSeparate(int modeRGB, int modeAlpha) {
/*  409 */     this.calls++;
/*  410 */     this.gl30.glBlendEquationSeparate(modeRGB, modeAlpha);
/*  411 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBlendFuncSeparate(int srcRGB, int dstRGB, int srcAlpha, int dstAlpha) {
/*  416 */     this.calls++;
/*  417 */     this.gl30.glBlendFuncSeparate(srcRGB, dstRGB, srcAlpha, dstAlpha);
/*  418 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBufferData(int target, int size, Buffer data, int usage) {
/*  423 */     this.calls++;
/*  424 */     this.gl30.glBufferData(target, size, data, usage);
/*  425 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBufferSubData(int target, int offset, int size, Buffer data) {
/*  430 */     this.calls++;
/*  431 */     this.gl30.glBufferSubData(target, offset, size, data);
/*  432 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public int glCheckFramebufferStatus(int target) {
/*  437 */     this.calls++;
/*  438 */     int result = this.gl30.glCheckFramebufferStatus(target);
/*  439 */     check();
/*  440 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glCompileShader(int shader) {
/*  445 */     this.calls++;
/*  446 */     this.gl30.glCompileShader(shader);
/*  447 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public int glCreateProgram() {
/*  452 */     this.calls++;
/*  453 */     int result = this.gl30.glCreateProgram();
/*  454 */     check();
/*  455 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public int glCreateShader(int type) {
/*  460 */     this.calls++;
/*  461 */     int result = this.gl30.glCreateShader(type);
/*  462 */     check();
/*  463 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteBuffer(int buffer) {
/*  468 */     this.calls++;
/*  469 */     this.gl30.glDeleteBuffer(buffer);
/*  470 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteBuffers(int n, IntBuffer buffers) {
/*  475 */     this.calls++;
/*  476 */     this.gl30.glDeleteBuffers(n, buffers);
/*  477 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteFramebuffer(int framebuffer) {
/*  482 */     this.calls++;
/*  483 */     this.gl30.glDeleteFramebuffer(framebuffer);
/*  484 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteFramebuffers(int n, IntBuffer framebuffers) {
/*  489 */     this.calls++;
/*  490 */     this.gl30.glDeleteFramebuffers(n, framebuffers);
/*  491 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteProgram(int program) {
/*  496 */     this.calls++;
/*  497 */     this.gl30.glDeleteProgram(program);
/*  498 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteRenderbuffer(int renderbuffer) {
/*  503 */     this.calls++;
/*  504 */     this.gl30.glDeleteRenderbuffer(renderbuffer);
/*  505 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteRenderbuffers(int n, IntBuffer renderbuffers) {
/*  510 */     this.calls++;
/*  511 */     this.gl30.glDeleteRenderbuffers(n, renderbuffers);
/*  512 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteShader(int shader) {
/*  517 */     this.calls++;
/*  518 */     this.gl30.glDeleteShader(shader);
/*  519 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDetachShader(int program, int shader) {
/*  524 */     this.calls++;
/*  525 */     this.gl30.glDetachShader(program, shader);
/*  526 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDisableVertexAttribArray(int index) {
/*  531 */     this.calls++;
/*  532 */     this.gl30.glDisableVertexAttribArray(index);
/*  533 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDrawElements(int mode, int count, int type, int indices) {
/*  538 */     this.vertexCount.put(count);
/*  539 */     this.drawCalls++;
/*  540 */     this.calls++;
/*  541 */     this.gl30.glDrawElements(mode, count, type, indices);
/*  542 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glEnableVertexAttribArray(int index) {
/*  547 */     this.calls++;
/*  548 */     this.gl30.glEnableVertexAttribArray(index);
/*  549 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glFramebufferRenderbuffer(int target, int attachment, int renderbuffertarget, int renderbuffer) {
/*  554 */     this.calls++;
/*  555 */     this.gl30.glFramebufferRenderbuffer(target, attachment, renderbuffertarget, renderbuffer);
/*  556 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glFramebufferTexture2D(int target, int attachment, int textarget, int texture, int level) {
/*  561 */     this.calls++;
/*  562 */     this.gl30.glFramebufferTexture2D(target, attachment, textarget, texture, level);
/*  563 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public int glGenBuffer() {
/*  568 */     this.calls++;
/*  569 */     int result = this.gl30.glGenBuffer();
/*  570 */     check();
/*  571 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGenBuffers(int n, IntBuffer buffers) {
/*  576 */     this.calls++;
/*  577 */     this.gl30.glGenBuffers(n, buffers);
/*  578 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGenerateMipmap(int target) {
/*  583 */     this.calls++;
/*  584 */     this.gl30.glGenerateMipmap(target);
/*  585 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public int glGenFramebuffer() {
/*  590 */     this.calls++;
/*  591 */     int result = this.gl30.glGenFramebuffer();
/*  592 */     check();
/*  593 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGenFramebuffers(int n, IntBuffer framebuffers) {
/*  598 */     this.calls++;
/*  599 */     this.gl30.glGenFramebuffers(n, framebuffers);
/*  600 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public int glGenRenderbuffer() {
/*  605 */     this.calls++;
/*  606 */     int result = this.gl30.glGenRenderbuffer();
/*  607 */     check();
/*  608 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGenRenderbuffers(int n, IntBuffer renderbuffers) {
/*  613 */     this.calls++;
/*  614 */     this.gl30.glGenRenderbuffers(n, renderbuffers);
/*  615 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public String glGetActiveAttrib(int program, int index, IntBuffer size, IntBuffer type) {
/*  620 */     this.calls++;
/*  621 */     String result = this.gl30.glGetActiveAttrib(program, index, size, type);
/*  622 */     check();
/*  623 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public String glGetActiveUniform(int program, int index, IntBuffer size, IntBuffer type) {
/*  628 */     this.calls++;
/*  629 */     String result = this.gl30.glGetActiveUniform(program, index, size, type);
/*  630 */     check();
/*  631 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetAttachedShaders(int program, int maxcount, Buffer count, IntBuffer shaders) {
/*  636 */     this.calls++;
/*  637 */     this.gl30.glGetAttachedShaders(program, maxcount, count, shaders);
/*  638 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public int glGetAttribLocation(int program, String name) {
/*  643 */     this.calls++;
/*  644 */     int result = this.gl30.glGetAttribLocation(program, name);
/*  645 */     check();
/*  646 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetBooleanv(int pname, Buffer params) {
/*  651 */     this.calls++;
/*  652 */     this.gl30.glGetBooleanv(pname, params);
/*  653 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetBufferParameteriv(int target, int pname, IntBuffer params) {
/*  658 */     this.calls++;
/*  659 */     this.gl30.glGetBufferParameteriv(target, pname, params);
/*  660 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetFloatv(int pname, FloatBuffer params) {
/*  665 */     this.calls++;
/*  666 */     this.gl30.glGetFloatv(pname, params);
/*  667 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetFramebufferAttachmentParameteriv(int target, int attachment, int pname, IntBuffer params) {
/*  672 */     this.calls++;
/*  673 */     this.gl30.glGetFramebufferAttachmentParameteriv(target, attachment, pname, params);
/*  674 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetProgramiv(int program, int pname, IntBuffer params) {
/*  679 */     this.calls++;
/*  680 */     this.gl30.glGetProgramiv(program, pname, params);
/*  681 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public String glGetProgramInfoLog(int program) {
/*  686 */     this.calls++;
/*  687 */     String result = this.gl30.glGetProgramInfoLog(program);
/*  688 */     check();
/*  689 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetRenderbufferParameteriv(int target, int pname, IntBuffer params) {
/*  694 */     this.calls++;
/*  695 */     this.gl30.glGetRenderbufferParameteriv(target, pname, params);
/*  696 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetShaderiv(int shader, int pname, IntBuffer params) {
/*  701 */     this.calls++;
/*  702 */     this.gl30.glGetShaderiv(shader, pname, params);
/*  703 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public String glGetShaderInfoLog(int shader) {
/*  708 */     this.calls++;
/*  709 */     String result = this.gl30.glGetShaderInfoLog(shader);
/*  710 */     check();
/*  711 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetShaderPrecisionFormat(int shadertype, int precisiontype, IntBuffer range, IntBuffer precision) {
/*  716 */     this.calls++;
/*  717 */     this.gl30.glGetShaderPrecisionFormat(shadertype, precisiontype, range, precision);
/*  718 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetTexParameterfv(int target, int pname, FloatBuffer params) {
/*  723 */     this.calls++;
/*  724 */     this.gl30.glGetTexParameterfv(target, pname, params);
/*  725 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetTexParameteriv(int target, int pname, IntBuffer params) {
/*  730 */     this.calls++;
/*  731 */     this.gl30.glGetTexParameteriv(target, pname, params);
/*  732 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetUniformfv(int program, int location, FloatBuffer params) {
/*  737 */     this.calls++;
/*  738 */     this.gl30.glGetUniformfv(program, location, params);
/*  739 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetUniformiv(int program, int location, IntBuffer params) {
/*  744 */     this.calls++;
/*  745 */     this.gl30.glGetUniformiv(program, location, params);
/*  746 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public int glGetUniformLocation(int program, String name) {
/*  751 */     this.calls++;
/*  752 */     int result = this.gl30.glGetUniformLocation(program, name);
/*  753 */     check();
/*  754 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetVertexAttribfv(int index, int pname, FloatBuffer params) {
/*  759 */     this.calls++;
/*  760 */     this.gl30.glGetVertexAttribfv(index, pname, params);
/*  761 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetVertexAttribiv(int index, int pname, IntBuffer params) {
/*  766 */     this.calls++;
/*  767 */     this.gl30.glGetVertexAttribiv(index, pname, params);
/*  768 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetVertexAttribPointerv(int index, int pname, Buffer pointer) {
/*  773 */     this.calls++;
/*  774 */     this.gl30.glGetVertexAttribPointerv(index, pname, pointer);
/*  775 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean glIsBuffer(int buffer) {
/*  780 */     this.calls++;
/*  781 */     boolean result = this.gl30.glIsBuffer(buffer);
/*  782 */     check();
/*  783 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean glIsEnabled(int cap) {
/*  788 */     this.calls++;
/*  789 */     boolean result = this.gl30.glIsEnabled(cap);
/*  790 */     check();
/*  791 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean glIsFramebuffer(int framebuffer) {
/*  796 */     this.calls++;
/*  797 */     boolean result = this.gl30.glIsFramebuffer(framebuffer);
/*  798 */     check();
/*  799 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean glIsProgram(int program) {
/*  804 */     this.calls++;
/*  805 */     boolean result = this.gl30.glIsProgram(program);
/*  806 */     check();
/*  807 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean glIsRenderbuffer(int renderbuffer) {
/*  812 */     this.calls++;
/*  813 */     boolean result = this.gl30.glIsRenderbuffer(renderbuffer);
/*  814 */     check();
/*  815 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean glIsShader(int shader) {
/*  820 */     this.calls++;
/*  821 */     boolean result = this.gl30.glIsShader(shader);
/*  822 */     check();
/*  823 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean glIsTexture(int texture) {
/*  828 */     this.calls++;
/*  829 */     boolean result = this.gl30.glIsTexture(texture);
/*  830 */     check();
/*  831 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glLinkProgram(int program) {
/*  836 */     this.calls++;
/*  837 */     this.gl30.glLinkProgram(program);
/*  838 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glReleaseShaderCompiler() {
/*  843 */     this.calls++;
/*  844 */     this.gl30.glReleaseShaderCompiler();
/*  845 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glRenderbufferStorage(int target, int internalformat, int width, int height) {
/*  850 */     this.calls++;
/*  851 */     this.gl30.glRenderbufferStorage(target, internalformat, width, height);
/*  852 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glSampleCoverage(float value, boolean invert) {
/*  857 */     this.calls++;
/*  858 */     this.gl30.glSampleCoverage(value, invert);
/*  859 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glShaderBinary(int n, IntBuffer shaders, int binaryformat, Buffer binary, int length) {
/*  864 */     this.calls++;
/*  865 */     this.gl30.glShaderBinary(n, shaders, binaryformat, binary, length);
/*  866 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glShaderSource(int shader, String string) {
/*  871 */     this.calls++;
/*  872 */     this.gl30.glShaderSource(shader, string);
/*  873 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glStencilFuncSeparate(int face, int func, int ref, int mask) {
/*  878 */     this.calls++;
/*  879 */     this.gl30.glStencilFuncSeparate(face, func, ref, mask);
/*  880 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glStencilMaskSeparate(int face, int mask) {
/*  885 */     this.calls++;
/*  886 */     this.gl30.glStencilMaskSeparate(face, mask);
/*  887 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glStencilOpSeparate(int face, int fail, int zfail, int zpass) {
/*  892 */     this.calls++;
/*  893 */     this.gl30.glStencilOpSeparate(face, fail, zfail, zpass);
/*  894 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glTexParameterfv(int target, int pname, FloatBuffer params) {
/*  899 */     this.calls++;
/*  900 */     this.gl30.glTexParameterfv(target, pname, params);
/*  901 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glTexParameteri(int target, int pname, int param) {
/*  906 */     this.calls++;
/*  907 */     this.gl30.glTexParameteri(target, pname, param);
/*  908 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glTexParameteriv(int target, int pname, IntBuffer params) {
/*  913 */     this.calls++;
/*  914 */     this.gl30.glTexParameteriv(target, pname, params);
/*  915 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform1f(int location, float x) {
/*  920 */     this.calls++;
/*  921 */     this.gl30.glUniform1f(location, x);
/*  922 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform1fv(int location, int count, FloatBuffer v) {
/*  927 */     this.calls++;
/*  928 */     this.gl30.glUniform1fv(location, count, v);
/*  929 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform1fv(int location, int count, float[] v, int offset) {
/*  934 */     this.calls++;
/*  935 */     this.gl30.glUniform1fv(location, count, v, offset);
/*  936 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform1i(int location, int x) {
/*  941 */     this.calls++;
/*  942 */     this.gl30.glUniform1i(location, x);
/*  943 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform1iv(int location, int count, IntBuffer v) {
/*  948 */     this.calls++;
/*  949 */     this.gl30.glUniform1iv(location, count, v);
/*  950 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform1iv(int location, int count, int[] v, int offset) {
/*  955 */     this.calls++;
/*  956 */     this.gl30.glUniform1iv(location, count, v, offset);
/*  957 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform2f(int location, float x, float y) {
/*  962 */     this.calls++;
/*  963 */     this.gl30.glUniform2f(location, x, y);
/*  964 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform2fv(int location, int count, FloatBuffer v) {
/*  969 */     this.calls++;
/*  970 */     this.gl30.glUniform2fv(location, count, v);
/*  971 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform2fv(int location, int count, float[] v, int offset) {
/*  976 */     this.calls++;
/*  977 */     this.gl30.glUniform2fv(location, count, v, offset);
/*  978 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform2i(int location, int x, int y) {
/*  983 */     this.calls++;
/*  984 */     this.gl30.glUniform2i(location, x, y);
/*  985 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform2iv(int location, int count, IntBuffer v) {
/*  990 */     this.calls++;
/*  991 */     this.gl30.glUniform2iv(location, count, v);
/*  992 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform2iv(int location, int count, int[] v, int offset) {
/*  997 */     this.calls++;
/*  998 */     this.gl30.glUniform2iv(location, count, v, offset);
/*  999 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform3f(int location, float x, float y, float z) {
/* 1004 */     this.calls++;
/* 1005 */     this.gl30.glUniform3f(location, x, y, z);
/* 1006 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform3fv(int location, int count, FloatBuffer v) {
/* 1011 */     this.calls++;
/* 1012 */     this.gl30.glUniform3fv(location, count, v);
/* 1013 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform3fv(int location, int count, float[] v, int offset) {
/* 1018 */     this.calls++;
/* 1019 */     this.gl30.glUniform3fv(location, count, v, offset);
/* 1020 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform3i(int location, int x, int y, int z) {
/* 1025 */     this.calls++;
/* 1026 */     this.gl30.glUniform3i(location, x, y, z);
/* 1027 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform3iv(int location, int count, IntBuffer v) {
/* 1032 */     this.calls++;
/* 1033 */     this.gl30.glUniform3iv(location, count, v);
/* 1034 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform3iv(int location, int count, int[] v, int offset) {
/* 1039 */     this.calls++;
/* 1040 */     this.gl30.glUniform3iv(location, count, v, offset);
/* 1041 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform4f(int location, float x, float y, float z, float w) {
/* 1046 */     this.calls++;
/* 1047 */     this.gl30.glUniform4f(location, x, y, z, w);
/* 1048 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform4fv(int location, int count, FloatBuffer v) {
/* 1053 */     this.calls++;
/* 1054 */     this.gl30.glUniform4fv(location, count, v);
/* 1055 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform4fv(int location, int count, float[] v, int offset) {
/* 1060 */     this.calls++;
/* 1061 */     this.gl30.glUniform4fv(location, count, v, offset);
/* 1062 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform4i(int location, int x, int y, int z, int w) {
/* 1067 */     this.calls++;
/* 1068 */     this.gl30.glUniform4i(location, x, y, z, w);
/* 1069 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform4iv(int location, int count, IntBuffer v) {
/* 1074 */     this.calls++;
/* 1075 */     this.gl30.glUniform4iv(location, count, v);
/* 1076 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform4iv(int location, int count, int[] v, int offset) {
/* 1081 */     this.calls++;
/* 1082 */     this.gl30.glUniform4iv(location, count, v, offset);
/* 1083 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniformMatrix2fv(int location, int count, boolean transpose, FloatBuffer value) {
/* 1088 */     this.calls++;
/* 1089 */     this.gl30.glUniformMatrix2fv(location, count, transpose, value);
/* 1090 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniformMatrix2fv(int location, int count, boolean transpose, float[] value, int offset) {
/* 1095 */     this.calls++;
/* 1096 */     this.gl30.glUniformMatrix2fv(location, count, transpose, value, offset);
/* 1097 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniformMatrix3fv(int location, int count, boolean transpose, FloatBuffer value) {
/* 1102 */     this.calls++;
/* 1103 */     this.gl30.glUniformMatrix3fv(location, count, transpose, value);
/* 1104 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniformMatrix3fv(int location, int count, boolean transpose, float[] value, int offset) {
/* 1109 */     this.calls++;
/* 1110 */     this.gl30.glUniformMatrix3fv(location, count, transpose, value, offset);
/* 1111 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniformMatrix4fv(int location, int count, boolean transpose, FloatBuffer value) {
/* 1116 */     this.calls++;
/* 1117 */     this.gl30.glUniformMatrix4fv(location, count, transpose, value);
/* 1118 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniformMatrix4fv(int location, int count, boolean transpose, float[] value, int offset) {
/* 1123 */     this.calls++;
/* 1124 */     this.gl30.glUniformMatrix4fv(location, count, transpose, value, offset);
/* 1125 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUseProgram(int program) {
/* 1130 */     this.shaderSwitches++;
/* 1131 */     this.calls++;
/* 1132 */     this.gl30.glUseProgram(program);
/* 1133 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glValidateProgram(int program) {
/* 1138 */     this.calls++;
/* 1139 */     this.gl30.glValidateProgram(program);
/* 1140 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glVertexAttrib1f(int indx, float x) {
/* 1145 */     this.calls++;
/* 1146 */     this.gl30.glVertexAttrib1f(indx, x);
/* 1147 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glVertexAttrib1fv(int indx, FloatBuffer values) {
/* 1152 */     this.calls++;
/* 1153 */     this.gl30.glVertexAttrib1fv(indx, values);
/* 1154 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glVertexAttrib2f(int indx, float x, float y) {
/* 1159 */     this.calls++;
/* 1160 */     this.gl30.glVertexAttrib2f(indx, x, y);
/* 1161 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glVertexAttrib2fv(int indx, FloatBuffer values) {
/* 1166 */     this.calls++;
/* 1167 */     this.gl30.glVertexAttrib2fv(indx, values);
/* 1168 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glVertexAttrib3f(int indx, float x, float y, float z) {
/* 1173 */     this.calls++;
/* 1174 */     this.gl30.glVertexAttrib3f(indx, x, y, z);
/* 1175 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glVertexAttrib3fv(int indx, FloatBuffer values) {
/* 1180 */     this.calls++;
/* 1181 */     this.gl30.glVertexAttrib3fv(indx, values);
/* 1182 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glVertexAttrib4f(int indx, float x, float y, float z, float w) {
/* 1187 */     this.calls++;
/* 1188 */     this.gl30.glVertexAttrib4f(indx, x, y, z, w);
/* 1189 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glVertexAttrib4fv(int indx, FloatBuffer values) {
/* 1194 */     this.calls++;
/* 1195 */     this.gl30.glVertexAttrib4fv(indx, values);
/* 1196 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glVertexAttribPointer(int indx, int size, int type, boolean normalized, int stride, Buffer ptr) {
/* 1201 */     this.calls++;
/* 1202 */     this.gl30.glVertexAttribPointer(indx, size, type, normalized, stride, ptr);
/* 1203 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glVertexAttribPointer(int indx, int size, int type, boolean normalized, int stride, int ptr) {
/* 1208 */     this.calls++;
/* 1209 */     this.gl30.glVertexAttribPointer(indx, size, type, normalized, stride, ptr);
/* 1210 */     check();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void glReadBuffer(int mode) {
/* 1217 */     this.calls++;
/* 1218 */     this.gl30.glReadBuffer(mode);
/* 1219 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDrawRangeElements(int mode, int start, int end, int count, int type, Buffer indices) {
/* 1224 */     this.vertexCount.put(count);
/* 1225 */     this.drawCalls++;
/* 1226 */     this.calls++;
/* 1227 */     this.gl30.glDrawRangeElements(mode, start, end, count, type, indices);
/* 1228 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDrawRangeElements(int mode, int start, int end, int count, int type, int offset) {
/* 1233 */     this.vertexCount.put(count);
/* 1234 */     this.drawCalls++;
/* 1235 */     this.calls++;
/* 1236 */     this.gl30.glDrawRangeElements(mode, start, end, count, type, offset);
/* 1237 */     check();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void glTexImage3D(int target, int level, int internalformat, int width, int height, int depth, int border, int format, int type, Buffer pixels) {
/* 1243 */     this.calls++;
/* 1244 */     this.gl30.glTexImage3D(target, level, internalformat, width, height, depth, border, format, type, pixels);
/* 1245 */     check();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void glTexImage3D(int target, int level, int internalformat, int width, int height, int depth, int border, int format, int type, int offset) {
/* 1251 */     this.calls++;
/* 1252 */     this.gl30.glTexImage3D(target, level, internalformat, width, height, depth, border, format, type, offset);
/* 1253 */     check();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void glTexSubImage3D(int target, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, int format, int type, Buffer pixels) {
/* 1259 */     this.calls++;
/* 1260 */     this.gl30.glTexSubImage3D(target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, pixels);
/* 1261 */     check();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void glTexSubImage3D(int target, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, int format, int type, int offset) {
/* 1267 */     this.calls++;
/* 1268 */     this.gl30.glTexSubImage3D(target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, offset);
/* 1269 */     check();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void glCopyTexSubImage3D(int target, int level, int xoffset, int yoffset, int zoffset, int x, int y, int width, int height) {
/* 1275 */     this.calls++;
/* 1276 */     this.gl30.glCopyTexSubImage3D(target, level, xoffset, yoffset, zoffset, x, y, width, height);
/* 1277 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGenQueries(int n, int[] ids, int offset) {
/* 1282 */     this.calls++;
/* 1283 */     this.gl30.glGenQueries(n, ids, offset);
/* 1284 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGenQueries(int n, IntBuffer ids) {
/* 1289 */     this.calls++;
/* 1290 */     this.gl30.glGenQueries(n, ids);
/* 1291 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteQueries(int n, int[] ids, int offset) {
/* 1296 */     this.calls++;
/* 1297 */     this.gl30.glDeleteQueries(n, ids, offset);
/* 1298 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteQueries(int n, IntBuffer ids) {
/* 1303 */     this.calls++;
/* 1304 */     this.gl30.glDeleteQueries(n, ids);
/* 1305 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean glIsQuery(int id) {
/* 1310 */     this.calls++;
/* 1311 */     boolean result = this.gl30.glIsQuery(id);
/* 1312 */     check();
/* 1313 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBeginQuery(int target, int id) {
/* 1318 */     this.calls++;
/* 1319 */     this.gl30.glBeginQuery(target, id);
/* 1320 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glEndQuery(int target) {
/* 1325 */     this.calls++;
/* 1326 */     this.gl30.glEndQuery(target);
/* 1327 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetQueryiv(int target, int pname, IntBuffer params) {
/* 1332 */     this.calls++;
/* 1333 */     this.gl30.glGetQueryiv(target, pname, params);
/* 1334 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetQueryObjectuiv(int id, int pname, IntBuffer params) {
/* 1339 */     this.calls++;
/* 1340 */     this.gl30.glGetQueryObjectuiv(id, pname, params);
/* 1341 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean glUnmapBuffer(int target) {
/* 1346 */     this.calls++;
/* 1347 */     boolean result = this.gl30.glUnmapBuffer(target);
/* 1348 */     check();
/* 1349 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public Buffer glGetBufferPointerv(int target, int pname) {
/* 1354 */     this.calls++;
/* 1355 */     Buffer result = this.gl30.glGetBufferPointerv(target, pname);
/* 1356 */     check();
/* 1357 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDrawBuffers(int n, IntBuffer bufs) {
/* 1362 */     this.drawCalls++;
/* 1363 */     this.calls++;
/* 1364 */     this.gl30.glDrawBuffers(n, bufs);
/* 1365 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniformMatrix2x3fv(int location, int count, boolean transpose, FloatBuffer value) {
/* 1370 */     this.calls++;
/* 1371 */     this.gl30.glUniformMatrix2x3fv(location, count, transpose, value);
/* 1372 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniformMatrix3x2fv(int location, int count, boolean transpose, FloatBuffer value) {
/* 1377 */     this.calls++;
/* 1378 */     this.gl30.glUniformMatrix3x2fv(location, count, transpose, value);
/* 1379 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniformMatrix2x4fv(int location, int count, boolean transpose, FloatBuffer value) {
/* 1384 */     this.calls++;
/* 1385 */     this.gl30.glUniformMatrix2x4fv(location, count, transpose, value);
/* 1386 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniformMatrix4x2fv(int location, int count, boolean transpose, FloatBuffer value) {
/* 1391 */     this.calls++;
/* 1392 */     this.gl30.glUniformMatrix4x2fv(location, count, transpose, value);
/* 1393 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniformMatrix3x4fv(int location, int count, boolean transpose, FloatBuffer value) {
/* 1398 */     this.calls++;
/* 1399 */     this.gl30.glUniformMatrix3x4fv(location, count, transpose, value);
/* 1400 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniformMatrix4x3fv(int location, int count, boolean transpose, FloatBuffer value) {
/* 1405 */     this.calls++;
/* 1406 */     this.gl30.glUniformMatrix4x3fv(location, count, transpose, value);
/* 1407 */     check();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void glBlitFramebuffer(int srcX0, int srcY0, int srcX1, int srcY1, int dstX0, int dstY0, int dstX1, int dstY1, int mask, int filter) {
/* 1413 */     this.calls++;
/* 1414 */     this.gl30.glBlitFramebuffer(srcX0, srcY0, srcX1, srcY1, dstX0, dstY0, dstX1, dstY1, mask, filter);
/* 1415 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glRenderbufferStorageMultisample(int target, int samples, int internalformat, int width, int height) {
/* 1420 */     this.calls++;
/* 1421 */     this.gl30.glRenderbufferStorageMultisample(target, samples, internalformat, width, height);
/* 1422 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glFramebufferTextureLayer(int target, int attachment, int texture, int level, int layer) {
/* 1427 */     this.calls++;
/* 1428 */     this.gl30.glFramebufferTextureLayer(target, attachment, texture, level, layer);
/* 1429 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public Buffer glMapBufferRange(int target, int offset, int length, int access) {
/* 1434 */     this.calls++;
/* 1435 */     Buffer result = this.gl30.glMapBufferRange(target, offset, length, access);
/* 1436 */     check();
/* 1437 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glFlushMappedBufferRange(int target, int offset, int length) {
/* 1442 */     this.calls++;
/* 1443 */     this.gl30.glFlushMappedBufferRange(target, offset, length);
/* 1444 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBindVertexArray(int array) {
/* 1449 */     this.calls++;
/* 1450 */     this.gl30.glBindVertexArray(array);
/* 1451 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteVertexArrays(int n, int[] arrays, int offset) {
/* 1456 */     this.calls++;
/* 1457 */     this.gl30.glDeleteVertexArrays(n, arrays, offset);
/* 1458 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteVertexArrays(int n, IntBuffer arrays) {
/* 1463 */     this.calls++;
/* 1464 */     this.gl30.glDeleteVertexArrays(n, arrays);
/* 1465 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGenVertexArrays(int n, int[] arrays, int offset) {
/* 1470 */     this.calls++;
/* 1471 */     this.gl30.glGenVertexArrays(n, arrays, offset);
/* 1472 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGenVertexArrays(int n, IntBuffer arrays) {
/* 1477 */     this.calls++;
/* 1478 */     this.gl30.glGenVertexArrays(n, arrays);
/* 1479 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean glIsVertexArray(int array) {
/* 1484 */     this.calls++;
/* 1485 */     boolean result = this.gl30.glIsVertexArray(array);
/* 1486 */     check();
/* 1487 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBeginTransformFeedback(int primitiveMode) {
/* 1492 */     this.calls++;
/* 1493 */     this.gl30.glBeginTransformFeedback(primitiveMode);
/* 1494 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glEndTransformFeedback() {
/* 1499 */     this.calls++;
/* 1500 */     this.gl30.glEndTransformFeedback();
/* 1501 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBindBufferRange(int target, int index, int buffer, int offset, int size) {
/* 1506 */     this.calls++;
/* 1507 */     this.gl30.glBindBufferRange(target, index, buffer, offset, size);
/* 1508 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBindBufferBase(int target, int index, int buffer) {
/* 1513 */     this.calls++;
/* 1514 */     this.gl30.glBindBufferBase(target, index, buffer);
/* 1515 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glTransformFeedbackVaryings(int program, String[] varyings, int bufferMode) {
/* 1520 */     this.calls++;
/* 1521 */     this.gl30.glTransformFeedbackVaryings(program, varyings, bufferMode);
/* 1522 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glVertexAttribIPointer(int index, int size, int type, int stride, int offset) {
/* 1527 */     this.calls++;
/* 1528 */     this.gl30.glVertexAttribIPointer(index, size, type, stride, offset);
/* 1529 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetVertexAttribIiv(int index, int pname, IntBuffer params) {
/* 1534 */     this.calls++;
/* 1535 */     this.gl30.glGetVertexAttribIiv(index, pname, params);
/* 1536 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetVertexAttribIuiv(int index, int pname, IntBuffer params) {
/* 1541 */     this.calls++;
/* 1542 */     this.gl30.glGetVertexAttribIuiv(index, pname, params);
/* 1543 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glVertexAttribI4i(int index, int x, int y, int z, int w) {
/* 1548 */     this.calls++;
/* 1549 */     this.gl30.glVertexAttribI4i(index, x, y, z, w);
/* 1550 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glVertexAttribI4ui(int index, int x, int y, int z, int w) {
/* 1555 */     this.calls++;
/* 1556 */     this.gl30.glVertexAttribI4ui(index, x, y, z, w);
/* 1557 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetUniformuiv(int program, int location, IntBuffer params) {
/* 1562 */     this.calls++;
/* 1563 */     this.gl30.glGetUniformuiv(program, location, params);
/* 1564 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public int glGetFragDataLocation(int program, String name) {
/* 1569 */     this.calls++;
/* 1570 */     int result = this.gl30.glGetFragDataLocation(program, name);
/* 1571 */     check();
/* 1572 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform1uiv(int location, int count, IntBuffer value) {
/* 1577 */     this.calls++;
/* 1578 */     this.gl30.glUniform1uiv(location, count, value);
/* 1579 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform3uiv(int location, int count, IntBuffer value) {
/* 1584 */     this.calls++;
/* 1585 */     this.gl30.glUniform3uiv(location, count, value);
/* 1586 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniform4uiv(int location, int count, IntBuffer value) {
/* 1591 */     this.calls++;
/* 1592 */     this.gl30.glUniform4uiv(location, count, value);
/* 1593 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glClearBufferiv(int buffer, int drawbuffer, IntBuffer value) {
/* 1598 */     this.calls++;
/* 1599 */     this.gl30.glClearBufferiv(buffer, drawbuffer, value);
/* 1600 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glClearBufferuiv(int buffer, int drawbuffer, IntBuffer value) {
/* 1605 */     this.calls++;
/* 1606 */     this.gl30.glClearBufferuiv(buffer, drawbuffer, value);
/* 1607 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glClearBufferfv(int buffer, int drawbuffer, FloatBuffer value) {
/* 1612 */     this.calls++;
/* 1613 */     this.gl30.glClearBufferfv(buffer, drawbuffer, value);
/* 1614 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glClearBufferfi(int buffer, int drawbuffer, float depth, int stencil) {
/* 1619 */     this.calls++;
/* 1620 */     this.gl30.glClearBufferfi(buffer, drawbuffer, depth, stencil);
/* 1621 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public String glGetStringi(int name, int index) {
/* 1626 */     this.calls++;
/* 1627 */     String result = this.gl30.glGetStringi(name, index);
/* 1628 */     check();
/* 1629 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glCopyBufferSubData(int readTarget, int writeTarget, int readOffset, int writeOffset, int size) {
/* 1634 */     this.calls++;
/* 1635 */     this.gl30.glCopyBufferSubData(readTarget, writeTarget, readOffset, writeOffset, size);
/* 1636 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetUniformIndices(int program, String[] uniformNames, IntBuffer uniformIndices) {
/* 1641 */     this.calls++;
/* 1642 */     this.gl30.glGetUniformIndices(program, uniformNames, uniformIndices);
/* 1643 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetActiveUniformsiv(int program, int uniformCount, IntBuffer uniformIndices, int pname, IntBuffer params) {
/* 1648 */     this.calls++;
/* 1649 */     this.gl30.glGetActiveUniformsiv(program, uniformCount, uniformIndices, pname, params);
/* 1650 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public int glGetUniformBlockIndex(int program, String uniformBlockName) {
/* 1655 */     this.calls++;
/* 1656 */     int result = this.gl30.glGetUniformBlockIndex(program, uniformBlockName);
/* 1657 */     check();
/* 1658 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetActiveUniformBlockiv(int program, int uniformBlockIndex, int pname, IntBuffer params) {
/* 1663 */     this.calls++;
/* 1664 */     this.gl30.glGetActiveUniformBlockiv(program, uniformBlockIndex, pname, params);
/* 1665 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetActiveUniformBlockName(int program, int uniformBlockIndex, Buffer length, Buffer uniformBlockName) {
/* 1670 */     this.calls++;
/* 1671 */     this.gl30.glGetActiveUniformBlockName(program, uniformBlockIndex, length, uniformBlockName);
/* 1672 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public String glGetActiveUniformBlockName(int program, int uniformBlockIndex) {
/* 1677 */     this.calls++;
/* 1678 */     String result = this.gl30.glGetActiveUniformBlockName(program, uniformBlockIndex);
/* 1679 */     check();
/* 1680 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glUniformBlockBinding(int program, int uniformBlockIndex, int uniformBlockBinding) {
/* 1685 */     this.calls++;
/* 1686 */     this.gl30.glUniformBlockBinding(program, uniformBlockIndex, uniformBlockBinding);
/* 1687 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDrawArraysInstanced(int mode, int first, int count, int instanceCount) {
/* 1692 */     this.vertexCount.put(count);
/* 1693 */     this.drawCalls++;
/* 1694 */     this.calls++;
/* 1695 */     this.gl30.glDrawArraysInstanced(mode, first, count, instanceCount);
/* 1696 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDrawElementsInstanced(int mode, int count, int type, int indicesOffset, int instanceCount) {
/* 1701 */     this.vertexCount.put(count);
/* 1702 */     this.drawCalls++;
/* 1703 */     this.calls++;
/* 1704 */     this.gl30.glDrawElementsInstanced(mode, count, type, indicesOffset, instanceCount);
/* 1705 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetInteger64v(int pname, LongBuffer params) {
/* 1710 */     this.calls++;
/* 1711 */     this.gl30.glGetInteger64v(pname, params);
/* 1712 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetBufferParameteri64v(int target, int pname, LongBuffer params) {
/* 1717 */     this.calls++;
/* 1718 */     this.gl30.glGetBufferParameteri64v(target, pname, params);
/* 1719 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGenSamplers(int count, int[] samplers, int offset) {
/* 1724 */     this.calls++;
/* 1725 */     this.gl30.glGenSamplers(count, samplers, offset);
/* 1726 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGenSamplers(int count, IntBuffer samplers) {
/* 1731 */     this.calls++;
/* 1732 */     this.gl30.glGenSamplers(count, samplers);
/* 1733 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteSamplers(int count, int[] samplers, int offset) {
/* 1738 */     this.calls++;
/* 1739 */     this.gl30.glDeleteSamplers(count, samplers, offset);
/* 1740 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteSamplers(int count, IntBuffer samplers) {
/* 1745 */     this.calls++;
/* 1746 */     this.gl30.glDeleteSamplers(count, samplers);
/* 1747 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean glIsSampler(int sampler) {
/* 1752 */     this.calls++;
/* 1753 */     boolean result = this.gl30.glIsSampler(sampler);
/* 1754 */     check();
/* 1755 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBindSampler(int unit, int sampler) {
/* 1760 */     this.calls++;
/* 1761 */     this.gl30.glBindSampler(unit, sampler);
/* 1762 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glSamplerParameteri(int sampler, int pname, int param) {
/* 1767 */     this.calls++;
/* 1768 */     this.gl30.glSamplerParameteri(sampler, pname, param);
/* 1769 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glSamplerParameteriv(int sampler, int pname, IntBuffer param) {
/* 1774 */     this.calls++;
/* 1775 */     this.gl30.glSamplerParameteriv(sampler, pname, param);
/* 1776 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glSamplerParameterf(int sampler, int pname, float param) {
/* 1781 */     this.calls++;
/* 1782 */     this.gl30.glSamplerParameterf(sampler, pname, param);
/* 1783 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glSamplerParameterfv(int sampler, int pname, FloatBuffer param) {
/* 1788 */     this.calls++;
/* 1789 */     this.gl30.glSamplerParameterfv(sampler, pname, param);
/* 1790 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetSamplerParameteriv(int sampler, int pname, IntBuffer params) {
/* 1795 */     this.calls++;
/* 1796 */     this.gl30.glGetSamplerParameteriv(sampler, pname, params);
/* 1797 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGetSamplerParameterfv(int sampler, int pname, FloatBuffer params) {
/* 1802 */     this.calls++;
/* 1803 */     this.gl30.glGetSamplerParameterfv(sampler, pname, params);
/* 1804 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glVertexAttribDivisor(int index, int divisor) {
/* 1809 */     this.calls++;
/* 1810 */     this.gl30.glVertexAttribDivisor(index, divisor);
/* 1811 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glBindTransformFeedback(int target, int id) {
/* 1816 */     this.calls++;
/* 1817 */     this.gl30.glBindTransformFeedback(target, id);
/* 1818 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteTransformFeedbacks(int n, int[] ids, int offset) {
/* 1823 */     this.calls++;
/* 1824 */     this.gl30.glDeleteTransformFeedbacks(n, ids, offset);
/* 1825 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glDeleteTransformFeedbacks(int n, IntBuffer ids) {
/* 1830 */     this.calls++;
/* 1831 */     this.gl30.glDeleteTransformFeedbacks(n, ids);
/* 1832 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGenTransformFeedbacks(int n, int[] ids, int offset) {
/* 1837 */     this.calls++;
/* 1838 */     this.gl30.glGenTransformFeedbacks(n, ids, offset);
/* 1839 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glGenTransformFeedbacks(int n, IntBuffer ids) {
/* 1844 */     this.calls++;
/* 1845 */     this.gl30.glGenTransformFeedbacks(n, ids);
/* 1846 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean glIsTransformFeedback(int id) {
/* 1851 */     this.calls++;
/* 1852 */     boolean result = this.gl30.glIsTransformFeedback(id);
/* 1853 */     check();
/* 1854 */     return result;
/*      */   }
/*      */ 
/*      */   
/*      */   public void glPauseTransformFeedback() {
/* 1859 */     this.calls++;
/* 1860 */     this.gl30.glPauseTransformFeedback();
/* 1861 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glResumeTransformFeedback() {
/* 1866 */     this.calls++;
/* 1867 */     this.gl30.glResumeTransformFeedback();
/* 1868 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glProgramParameteri(int program, int pname, int value) {
/* 1873 */     this.calls++;
/* 1874 */     this.gl30.glProgramParameteri(program, pname, value);
/* 1875 */     check();
/*      */   }
/*      */ 
/*      */   
/*      */   public void glInvalidateFramebuffer(int target, int numAttachments, IntBuffer attachments) {
/* 1880 */     this.calls++;
/* 1881 */     this.gl30.glInvalidateFramebuffer(target, numAttachments, attachments);
/* 1882 */     check();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void glInvalidateSubFramebuffer(int target, int numAttachments, IntBuffer attachments, int x, int y, int width, int height) {
/* 1888 */     this.calls++;
/* 1889 */     this.gl30.glInvalidateSubFramebuffer(target, numAttachments, attachments, x, y, width, height);
/* 1890 */     check();
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\profiling\GL30Interceptor.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */