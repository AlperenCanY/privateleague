/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Cubemap;
/*     */ import com.badlogic.gdx.graphics.GL20;
/*     */ import com.badlogic.gdx.graphics.GLTexture;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ public class FrameBufferCubemap
/*     */   extends GLFrameBuffer<Cubemap>
/*     */ {
/*     */   private int currentSide;
/*  68 */   private static final Cubemap.CubemapSide[] cubemapSides = Cubemap.CubemapSide.values();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   FrameBufferCubemap() {}
/*     */ 
/*     */ 
/*     */   
/*     */   protected FrameBufferCubemap(GLFrameBuffer.GLFrameBufferBuilder<? extends GLFrameBuffer<Cubemap>> bufferBuilder) {
/*  78 */     super(bufferBuilder);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FrameBufferCubemap(Pixmap.Format format, int width, int height, boolean hasDepth) {
/*  88 */     this(format, width, height, hasDepth, false);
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
/*     */   public FrameBufferCubemap(Pixmap.Format format, int width, int height, boolean hasDepth, boolean hasStencil) {
/* 101 */     GLFrameBuffer.FrameBufferCubemapBuilder frameBufferBuilder = new GLFrameBuffer.FrameBufferCubemapBuilder(width, height);
/* 102 */     frameBufferBuilder.addBasicColorTextureAttachment(format);
/* 103 */     if (hasDepth) frameBufferBuilder.addBasicDepthRenderBuffer(); 
/* 104 */     if (hasStencil) frameBufferBuilder.addBasicStencilRenderBuffer(); 
/* 105 */     this.bufferBuilder = frameBufferBuilder;
/*     */     
/* 107 */     build();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected Cubemap createTexture(GLFrameBuffer.FrameBufferTextureAttachmentSpec attachmentSpec) {
/* 113 */     GLOnlyTextureData data = new GLOnlyTextureData(this.bufferBuilder.width, this.bufferBuilder.height, 0, attachmentSpec.internalFormat, attachmentSpec.format, attachmentSpec.type);
/* 114 */     Cubemap result = new Cubemap(data, data, data, data, data, data);
/* 115 */     result.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
/* 116 */     result.setWrap(Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge);
/* 117 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void disposeColorTexture(Cubemap colorTexture) {
/* 122 */     colorTexture.dispose();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void attachFrameBufferColorTexture(Cubemap texture) {
/* 127 */     GL20 gl = Gdx.gl20;
/* 128 */     int glHandle = texture.getTextureObjectHandle();
/* 129 */     Cubemap.CubemapSide[] sides = Cubemap.CubemapSide.values();
/* 130 */     for (Cubemap.CubemapSide side : sides) {
/* 131 */       gl.glFramebufferTexture2D(36160, 36064, side.glEnum, glHandle, 0);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void bind() {
/* 140 */     this.currentSide = -1;
/* 141 */     super.bind();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean nextSide() {
/* 147 */     if (this.currentSide > 5)
/* 148 */       throw new GdxRuntimeException("No remaining sides."); 
/* 149 */     if (this.currentSide == 5) {
/* 150 */       return false;
/*     */     }
/*     */     
/* 153 */     this.currentSide++;
/* 154 */     bindSide(getSide());
/* 155 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void bindSide(Cubemap.CubemapSide side) {
/* 161 */     Gdx.gl20.glFramebufferTexture2D(36160, 36064, side.glEnum, getColorBufferTexture().getTextureObjectHandle(), 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public Cubemap.CubemapSide getSide() {
/* 166 */     return (this.currentSide < 0) ? null : cubemapSides[this.currentSide];
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\FrameBufferCubemap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */