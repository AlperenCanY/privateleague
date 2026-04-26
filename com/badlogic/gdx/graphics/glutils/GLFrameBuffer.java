/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.Application;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.GL20;
/*     */ import com.badlogic.gdx.graphics.GLTexture;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.BufferUtils;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ByteOrder;
/*     */ import java.nio.IntBuffer;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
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
/*     */ public abstract class GLFrameBuffer<T extends GLTexture>
/*     */   implements Disposable
/*     */ {
/*  57 */   protected static final Map<Application, Array<GLFrameBuffer>> buffers = new HashMap<>();
/*     */ 
/*     */   
/*     */   protected static final int GL_DEPTH24_STENCIL8_OES = 35056;
/*     */   
/*  62 */   protected Array<T> textureAttachments = new Array();
/*     */ 
/*     */   
/*     */   protected static int defaultFramebufferHandle;
/*     */ 
/*     */   
/*     */   protected static boolean defaultFramebufferHandleInitialized = false;
/*     */ 
/*     */   
/*     */   protected int framebufferHandle;
/*     */   
/*     */   protected int depthbufferHandle;
/*     */   
/*     */   protected int stencilbufferHandle;
/*     */   
/*     */   protected int depthStencilPackedBufferHandle;
/*     */   
/*     */   protected boolean hasDepthStencilPackedBuffer;
/*     */   
/*     */   protected boolean isMRT;
/*     */   
/*     */   protected GLFrameBufferBuilder<? extends GLFrameBuffer<T>> bufferBuilder;
/*     */ 
/*     */   
/*     */   GLFrameBuffer() {}
/*     */ 
/*     */   
/*     */   protected GLFrameBuffer(GLFrameBufferBuilder<? extends GLFrameBuffer<T>> bufferBuilder) {
/*  90 */     this.bufferBuilder = bufferBuilder;
/*  91 */     build();
/*     */   }
/*     */ 
/*     */   
/*     */   public T getColorBufferTexture() {
/*  96 */     return (T)this.textureAttachments.first();
/*     */   }
/*     */ 
/*     */   
/*     */   public Array<T> getTextureAttachments() {
/* 101 */     return this.textureAttachments;
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract T createTexture(FrameBufferTextureAttachmentSpec paramFrameBufferTextureAttachmentSpec);
/*     */ 
/*     */   
/*     */   protected abstract void disposeColorTexture(T paramT);
/*     */ 
/*     */   
/*     */   protected abstract void attachFrameBufferColorTexture(T paramT);
/*     */   
/*     */   protected void build() {
/* 114 */     GL20 gl = Gdx.gl20;
/*     */     
/* 116 */     checkValidBuilder();
/*     */ 
/*     */     
/* 119 */     if (!defaultFramebufferHandleInitialized) {
/* 120 */       defaultFramebufferHandleInitialized = true;
/* 121 */       if (Gdx.app.getType() == Application.ApplicationType.iOS) {
/* 122 */         IntBuffer intbuf = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asIntBuffer();
/* 123 */         gl.glGetIntegerv(36006, intbuf);
/* 124 */         defaultFramebufferHandle = intbuf.get(0);
/*     */       } else {
/* 126 */         defaultFramebufferHandle = 0;
/*     */       } 
/*     */     } 
/*     */     
/* 130 */     this.framebufferHandle = gl.glGenFramebuffer();
/* 131 */     gl.glBindFramebuffer(36160, this.framebufferHandle);
/*     */     
/* 133 */     int width = this.bufferBuilder.width;
/* 134 */     int height = this.bufferBuilder.height;
/*     */     
/* 136 */     if (this.bufferBuilder.hasDepthRenderBuffer) {
/* 137 */       this.depthbufferHandle = gl.glGenRenderbuffer();
/* 138 */       gl.glBindRenderbuffer(36161, this.depthbufferHandle);
/* 139 */       gl.glRenderbufferStorage(36161, this.bufferBuilder.depthRenderBufferSpec.internalFormat, width, height);
/*     */     } 
/*     */     
/* 142 */     if (this.bufferBuilder.hasStencilRenderBuffer) {
/* 143 */       this.stencilbufferHandle = gl.glGenRenderbuffer();
/* 144 */       gl.glBindRenderbuffer(36161, this.stencilbufferHandle);
/* 145 */       gl.glRenderbufferStorage(36161, this.bufferBuilder.stencilRenderBufferSpec.internalFormat, width, height);
/*     */     } 
/*     */     
/* 148 */     if (this.bufferBuilder.hasPackedStencilDepthRenderBuffer) {
/* 149 */       this.depthStencilPackedBufferHandle = gl.glGenRenderbuffer();
/* 150 */       gl.glBindRenderbuffer(36161, this.depthStencilPackedBufferHandle);
/* 151 */       gl.glRenderbufferStorage(36161, this.bufferBuilder.packedStencilDepthRenderBufferSpec.internalFormat, width, height);
/*     */     } 
/*     */ 
/*     */     
/* 155 */     this.isMRT = (this.bufferBuilder.textureAttachmentSpecs.size > 1);
/* 156 */     int colorTextureCounter = 0;
/* 157 */     if (this.isMRT) {
/* 158 */       for (Array.ArrayIterator<FrameBufferTextureAttachmentSpec> arrayIterator1 = this.bufferBuilder.textureAttachmentSpecs.iterator(); arrayIterator1.hasNext(); ) { FrameBufferTextureAttachmentSpec attachmentSpec = arrayIterator1.next();
/* 159 */         T texture = createTexture(attachmentSpec);
/* 160 */         this.textureAttachments.add(texture);
/* 161 */         if (attachmentSpec.isColorTexture()) {
/* 162 */           gl.glFramebufferTexture2D(36160, 36064 + colorTextureCounter, 3553, texture
/* 163 */               .getTextureObjectHandle(), 0);
/* 164 */           colorTextureCounter++; continue;
/* 165 */         }  if (attachmentSpec.isDepth) {
/* 166 */           gl.glFramebufferTexture2D(36160, 36096, 3553, texture
/* 167 */               .getTextureObjectHandle(), 0); continue;
/* 168 */         }  if (attachmentSpec.isStencil) {
/* 169 */           gl.glFramebufferTexture2D(36160, 36128, 3553, texture
/* 170 */               .getTextureObjectHandle(), 0);
/*     */         } }
/*     */     
/*     */     } else {
/* 174 */       T texture = createTexture((FrameBufferTextureAttachmentSpec)this.bufferBuilder.textureAttachmentSpecs.first());
/* 175 */       this.textureAttachments.add(texture);
/* 176 */       gl.glBindTexture(((GLTexture)texture).glTarget, texture.getTextureObjectHandle());
/*     */     } 
/*     */     
/* 179 */     if (this.isMRT) {
/* 180 */       IntBuffer buffer = BufferUtils.newIntBuffer(colorTextureCounter);
/* 181 */       for (int i = 0; i < colorTextureCounter; i++) {
/* 182 */         buffer.put(36064 + i);
/*     */       }
/* 184 */       buffer.position(0);
/* 185 */       Gdx.gl30.glDrawBuffers(colorTextureCounter, buffer);
/*     */     } else {
/* 187 */       attachFrameBufferColorTexture((T)this.textureAttachments.first());
/*     */     } 
/*     */     
/* 190 */     if (this.bufferBuilder.hasDepthRenderBuffer) {
/* 191 */       gl.glFramebufferRenderbuffer(36160, 36096, 36161, this.depthbufferHandle);
/*     */     }
/*     */     
/* 194 */     if (this.bufferBuilder.hasStencilRenderBuffer) {
/* 195 */       gl.glFramebufferRenderbuffer(36160, 36128, 36161, this.stencilbufferHandle);
/*     */     }
/*     */     
/* 198 */     if (this.bufferBuilder.hasPackedStencilDepthRenderBuffer) {
/* 199 */       gl.glFramebufferRenderbuffer(36160, 33306, 36161, this.depthStencilPackedBufferHandle);
/*     */     }
/*     */ 
/*     */     
/* 203 */     gl.glBindRenderbuffer(36161, 0);
/* 204 */     for (Array.ArrayIterator<GLTexture> arrayIterator = this.textureAttachments.iterator(); arrayIterator.hasNext(); ) { GLTexture gLTexture = arrayIterator.next();
/* 205 */       gl.glBindTexture(gLTexture.glTarget, 0); }
/*     */ 
/*     */     
/* 208 */     int result = gl.glCheckFramebufferStatus(36160);
/*     */     
/* 210 */     if (result == 36061 && this.bufferBuilder.hasDepthRenderBuffer && this.bufferBuilder.hasStencilRenderBuffer && (Gdx.graphics
/* 211 */       .supportsExtension("GL_OES_packed_depth_stencil") || Gdx.graphics
/* 212 */       .supportsExtension("GL_EXT_packed_depth_stencil"))) {
/* 213 */       if (this.bufferBuilder.hasDepthRenderBuffer) {
/* 214 */         gl.glDeleteRenderbuffer(this.depthbufferHandle);
/* 215 */         this.depthbufferHandle = 0;
/*     */       } 
/* 217 */       if (this.bufferBuilder.hasStencilRenderBuffer) {
/* 218 */         gl.glDeleteRenderbuffer(this.stencilbufferHandle);
/* 219 */         this.stencilbufferHandle = 0;
/*     */       } 
/* 221 */       if (this.bufferBuilder.hasPackedStencilDepthRenderBuffer) {
/* 222 */         gl.glDeleteRenderbuffer(this.depthStencilPackedBufferHandle);
/* 223 */         this.depthStencilPackedBufferHandle = 0;
/*     */       } 
/*     */       
/* 226 */       this.depthStencilPackedBufferHandle = gl.glGenRenderbuffer();
/* 227 */       this.hasDepthStencilPackedBuffer = true;
/* 228 */       gl.glBindRenderbuffer(36161, this.depthStencilPackedBufferHandle);
/* 229 */       gl.glRenderbufferStorage(36161, 35056, width, height);
/* 230 */       gl.glBindRenderbuffer(36161, 0);
/*     */       
/* 232 */       gl.glFramebufferRenderbuffer(36160, 36096, 36161, this.depthStencilPackedBufferHandle);
/*     */       
/* 234 */       gl.glFramebufferRenderbuffer(36160, 36128, 36161, this.depthStencilPackedBufferHandle);
/*     */       
/* 236 */       result = gl.glCheckFramebufferStatus(36160);
/*     */     } 
/*     */     
/* 239 */     gl.glBindFramebuffer(36160, defaultFramebufferHandle);
/*     */     
/* 241 */     if (result != 36053) {
/* 242 */       for (Array.ArrayIterator<GLTexture> arrayIterator1 = this.textureAttachments.iterator(); arrayIterator1.hasNext(); ) { GLTexture gLTexture = arrayIterator1.next();
/* 243 */         disposeColorTexture((T)gLTexture); }
/*     */ 
/*     */       
/* 246 */       if (this.hasDepthStencilPackedBuffer) {
/* 247 */         gl.glDeleteBuffer(this.depthStencilPackedBufferHandle);
/*     */       } else {
/* 249 */         if (this.bufferBuilder.hasDepthRenderBuffer) gl.glDeleteRenderbuffer(this.depthbufferHandle); 
/* 250 */         if (this.bufferBuilder.hasStencilRenderBuffer) gl.glDeleteRenderbuffer(this.stencilbufferHandle);
/*     */       
/*     */       } 
/* 253 */       gl.glDeleteFramebuffer(this.framebufferHandle);
/*     */       
/* 255 */       if (result == 36054)
/* 256 */         throw new IllegalStateException("Frame buffer couldn't be constructed: incomplete attachment"); 
/* 257 */       if (result == 36057)
/* 258 */         throw new IllegalStateException("Frame buffer couldn't be constructed: incomplete dimensions"); 
/* 259 */       if (result == 36055)
/* 260 */         throw new IllegalStateException("Frame buffer couldn't be constructed: missing attachment"); 
/* 261 */       if (result == 36061)
/* 262 */         throw new IllegalStateException("Frame buffer couldn't be constructed: unsupported combination of formats"); 
/* 263 */       throw new IllegalStateException("Frame buffer couldn't be constructed: unknown error " + result);
/*     */     } 
/*     */     
/* 266 */     addManagedFrameBuffer(Gdx.app, this);
/*     */   }
/*     */   
/*     */   private void checkValidBuilder() {
/* 270 */     boolean runningGL30 = Gdx.graphics.isGL30Available();
/*     */     
/* 272 */     if (!runningGL30) {
/* 273 */       if (this.bufferBuilder.hasPackedStencilDepthRenderBuffer) {
/* 274 */         throw new GdxRuntimeException("Packed Stencil/Render render buffers are not available on GLES 2.0");
/*     */       }
/* 276 */       if (this.bufferBuilder.textureAttachmentSpecs.size > 1) {
/* 277 */         throw new GdxRuntimeException("Multiple render targets not available on GLES 2.0");
/*     */       }
/* 279 */       for (Array.ArrayIterator<FrameBufferTextureAttachmentSpec> arrayIterator = this.bufferBuilder.textureAttachmentSpecs.iterator(); arrayIterator.hasNext(); ) { FrameBufferTextureAttachmentSpec spec = arrayIterator.next();
/* 280 */         if (spec.isDepth) throw new GdxRuntimeException("Depth texture FrameBuffer Attachment not available on GLES 2.0"); 
/* 281 */         if (spec.isStencil) throw new GdxRuntimeException("Stencil texture FrameBuffer Attachment not available on GLES 2.0"); 
/* 282 */         if (spec.isFloat && 
/* 283 */           !Gdx.graphics.supportsExtension("OES_texture_float")) {
/* 284 */           throw new GdxRuntimeException("Float texture FrameBuffer Attachment not available on GLES 2.0");
/*     */         } }
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 294 */     GL20 gl = Gdx.gl20;
/*     */     
/* 296 */     for (Array.ArrayIterator<GLTexture> arrayIterator = this.textureAttachments.iterator(); arrayIterator.hasNext(); ) { GLTexture gLTexture = arrayIterator.next();
/* 297 */       disposeColorTexture((T)gLTexture); }
/*     */ 
/*     */     
/* 300 */     if (this.hasDepthStencilPackedBuffer) {
/* 301 */       gl.glDeleteRenderbuffer(this.depthStencilPackedBufferHandle);
/*     */     } else {
/* 303 */       if (this.bufferBuilder.hasDepthRenderBuffer) gl.glDeleteRenderbuffer(this.depthbufferHandle); 
/* 304 */       if (this.bufferBuilder.hasStencilRenderBuffer) gl.glDeleteRenderbuffer(this.stencilbufferHandle);
/*     */     
/*     */     } 
/* 307 */     gl.glDeleteFramebuffer(this.framebufferHandle);
/*     */     
/* 309 */     if (buffers.get(Gdx.app) != null) ((Array)buffers.get(Gdx.app)).removeValue(this, true);
/*     */   
/*     */   }
/*     */   
/*     */   public void bind() {
/* 314 */     Gdx.gl20.glBindFramebuffer(36160, this.framebufferHandle);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void unbind() {
/* 319 */     Gdx.gl20.glBindFramebuffer(36160, defaultFramebufferHandle);
/*     */   }
/*     */ 
/*     */   
/*     */   public void begin() {
/* 324 */     bind();
/* 325 */     setFrameBufferViewport();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setFrameBufferViewport() {
/* 330 */     Gdx.gl20.glViewport(0, 0, this.bufferBuilder.width, this.bufferBuilder.height);
/*     */   }
/*     */ 
/*     */   
/*     */   public void end() {
/* 335 */     end(0, 0, Gdx.graphics.getBackBufferWidth(), Gdx.graphics.getBackBufferHeight());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void end(int x, int y, int width, int height) {
/* 345 */     unbind();
/* 346 */     Gdx.gl20.glViewport(x, y, width, height);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getFramebufferHandle() {
/* 351 */     return this.framebufferHandle;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getDepthBufferHandle() {
/* 357 */     return this.depthbufferHandle;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getStencilBufferHandle() {
/* 363 */     return this.stencilbufferHandle;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getDepthStencilPackedBuffer() {
/* 368 */     return this.depthStencilPackedBufferHandle;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 373 */     return this.bufferBuilder.height;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 378 */     return this.bufferBuilder.width;
/*     */   }
/*     */   
/*     */   private static void addManagedFrameBuffer(Application app, GLFrameBuffer frameBuffer) {
/* 382 */     Array<GLFrameBuffer> managedResources = buffers.get(app);
/* 383 */     if (managedResources == null) managedResources = new Array(); 
/* 384 */     managedResources.add(frameBuffer);
/* 385 */     buffers.put(app, managedResources);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void invalidateAllFrameBuffers(Application app) {
/* 391 */     if (Gdx.gl20 == null)
/*     */       return; 
/* 393 */     Array<GLFrameBuffer> bufferArray = buffers.get(app);
/* 394 */     if (bufferArray == null)
/* 395 */       return;  for (int i = 0; i < bufferArray.size; i++) {
/* 396 */       ((GLFrameBuffer)bufferArray.get(i)).build();
/*     */     }
/*     */   }
/*     */   
/*     */   public static void clearAllFrameBuffers(Application app) {
/* 401 */     buffers.remove(app);
/*     */   }
/*     */   
/*     */   public static StringBuilder getManagedStatus(StringBuilder builder) {
/* 405 */     builder.append("Managed buffers/app: { ");
/* 406 */     for (Application app : buffers.keySet()) {
/* 407 */       builder.append(((Array)buffers.get(app)).size);
/* 408 */       builder.append(" ");
/*     */     } 
/* 410 */     builder.append("}");
/* 411 */     return builder;
/*     */   }
/*     */   
/*     */   public static String getManagedStatus() {
/* 415 */     return getManagedStatus(new StringBuilder()).toString();
/*     */   }
/*     */   
/*     */   protected static class FrameBufferTextureAttachmentSpec
/*     */   {
/*     */     int internalFormat;
/*     */     int format;
/*     */     int type;
/*     */     
/*     */     public FrameBufferTextureAttachmentSpec(int internalformat, int format, int type) {
/* 425 */       this.internalFormat = internalformat;
/* 426 */       this.format = format;
/* 427 */       this.type = type;
/*     */     }
/*     */     boolean isFloat; boolean isGpuOnly; boolean isDepth; boolean isStencil;
/*     */     public boolean isColorTexture() {
/* 431 */       return (!this.isDepth && !this.isStencil);
/*     */     }
/*     */   }
/*     */   
/*     */   protected static class FrameBufferRenderBufferAttachmentSpec {
/*     */     int internalFormat;
/*     */     
/*     */     public FrameBufferRenderBufferAttachmentSpec(int internalFormat) {
/* 439 */       this.internalFormat = internalFormat;
/*     */     }
/*     */   }
/*     */   
/*     */   public static abstract class GLFrameBufferBuilder<U extends GLFrameBuffer<? extends GLTexture>> {
/*     */     protected int width;
/*     */     protected int height;
/* 446 */     protected Array<GLFrameBuffer.FrameBufferTextureAttachmentSpec> textureAttachmentSpecs = new Array();
/*     */     
/*     */     protected GLFrameBuffer.FrameBufferRenderBufferAttachmentSpec stencilRenderBufferSpec;
/*     */     
/*     */     protected GLFrameBuffer.FrameBufferRenderBufferAttachmentSpec depthRenderBufferSpec;
/*     */     protected GLFrameBuffer.FrameBufferRenderBufferAttachmentSpec packedStencilDepthRenderBufferSpec;
/*     */     protected boolean hasStencilRenderBuffer;
/*     */     protected boolean hasDepthRenderBuffer;
/*     */     protected boolean hasPackedStencilDepthRenderBuffer;
/*     */     
/*     */     public GLFrameBufferBuilder(int width, int height) {
/* 457 */       this.width = width;
/* 458 */       this.height = height;
/*     */     }
/*     */     
/*     */     public GLFrameBufferBuilder<U> addColorTextureAttachment(int internalFormat, int format, int type) {
/* 462 */       this.textureAttachmentSpecs.add(new GLFrameBuffer.FrameBufferTextureAttachmentSpec(internalFormat, format, type));
/* 463 */       return this;
/*     */     }
/*     */     
/*     */     public GLFrameBufferBuilder<U> addBasicColorTextureAttachment(Pixmap.Format format) {
/* 467 */       int glFormat = Pixmap.Format.toGlFormat(format);
/* 468 */       int glType = Pixmap.Format.toGlType(format);
/* 469 */       return addColorTextureAttachment(glFormat, glFormat, glType);
/*     */     }
/*     */     
/*     */     public GLFrameBufferBuilder<U> addFloatAttachment(int internalFormat, int format, int type, boolean gpuOnly) {
/* 473 */       GLFrameBuffer.FrameBufferTextureAttachmentSpec spec = new GLFrameBuffer.FrameBufferTextureAttachmentSpec(internalFormat, format, type);
/* 474 */       spec.isFloat = true;
/* 475 */       spec.isGpuOnly = gpuOnly;
/* 476 */       this.textureAttachmentSpecs.add(spec);
/* 477 */       return this;
/*     */     }
/*     */     
/*     */     public GLFrameBufferBuilder<U> addDepthTextureAttachment(int internalFormat, int type) {
/* 481 */       GLFrameBuffer.FrameBufferTextureAttachmentSpec spec = new GLFrameBuffer.FrameBufferTextureAttachmentSpec(internalFormat, 6402, type);
/*     */       
/* 483 */       spec.isDepth = true;
/* 484 */       this.textureAttachmentSpecs.add(spec);
/* 485 */       return this;
/*     */     }
/*     */     
/*     */     public GLFrameBufferBuilder<U> addStencilTextureAttachment(int internalFormat, int type) {
/* 489 */       GLFrameBuffer.FrameBufferTextureAttachmentSpec spec = new GLFrameBuffer.FrameBufferTextureAttachmentSpec(internalFormat, 36128, type);
/*     */       
/* 491 */       spec.isStencil = true;
/* 492 */       this.textureAttachmentSpecs.add(spec);
/* 493 */       return this;
/*     */     }
/*     */     
/*     */     public GLFrameBufferBuilder<U> addDepthRenderBuffer(int internalFormat) {
/* 497 */       this.depthRenderBufferSpec = new GLFrameBuffer.FrameBufferRenderBufferAttachmentSpec(internalFormat);
/* 498 */       this.hasDepthRenderBuffer = true;
/* 499 */       return this;
/*     */     }
/*     */     
/*     */     public GLFrameBufferBuilder<U> addStencilRenderBuffer(int internalFormat) {
/* 503 */       this.stencilRenderBufferSpec = new GLFrameBuffer.FrameBufferRenderBufferAttachmentSpec(internalFormat);
/* 504 */       this.hasStencilRenderBuffer = true;
/* 505 */       return this;
/*     */     }
/*     */     
/*     */     public GLFrameBufferBuilder<U> addStencilDepthPackedRenderBuffer(int internalFormat) {
/* 509 */       this.packedStencilDepthRenderBufferSpec = new GLFrameBuffer.FrameBufferRenderBufferAttachmentSpec(internalFormat);
/* 510 */       this.hasPackedStencilDepthRenderBuffer = true;
/* 511 */       return this;
/*     */     }
/*     */     
/*     */     public GLFrameBufferBuilder<U> addBasicDepthRenderBuffer() {
/* 515 */       return addDepthRenderBuffer(33189);
/*     */     }
/*     */     
/*     */     public GLFrameBufferBuilder<U> addBasicStencilRenderBuffer() {
/* 519 */       return addStencilRenderBuffer(36168);
/*     */     }
/*     */     
/*     */     public GLFrameBufferBuilder<U> addBasicStencilDepthPackedRenderBuffer() {
/* 523 */       return addStencilDepthPackedRenderBuffer(35056);
/*     */     }
/*     */     
/*     */     public abstract U build();
/*     */   }
/*     */   
/*     */   public static class FrameBufferBuilder extends GLFrameBufferBuilder<FrameBuffer> {
/*     */     public FrameBufferBuilder(int width, int height) {
/* 531 */       super(width, height);
/*     */     }
/*     */ 
/*     */     
/*     */     public FrameBuffer build() {
/* 536 */       return new FrameBuffer(this);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class FloatFrameBufferBuilder extends GLFrameBufferBuilder<FloatFrameBuffer> {
/*     */     public FloatFrameBufferBuilder(int width, int height) {
/* 542 */       super(width, height);
/*     */     }
/*     */ 
/*     */     
/*     */     public FloatFrameBuffer build() {
/* 547 */       return new FloatFrameBuffer(this);
/*     */     }
/*     */   }
/*     */   
/*     */   public static class FrameBufferCubemapBuilder extends GLFrameBufferBuilder<FrameBufferCubemap> {
/*     */     public FrameBufferCubemapBuilder(int width, int height) {
/* 553 */       super(width, height);
/*     */     }
/*     */ 
/*     */     
/*     */     public FrameBufferCubemap build() {
/* 558 */       return new FrameBufferCubemap(this);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\GLFrameBuffer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */