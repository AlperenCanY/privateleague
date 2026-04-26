/*    */ package com.badlogic.gdx.graphics.glutils;
/*    */ 
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import com.badlogic.gdx.graphics.GLTexture;
/*    */ import com.badlogic.gdx.graphics.Pixmap;
/*    */ import com.badlogic.gdx.graphics.Texture;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FrameBuffer
/*    */   extends GLFrameBuffer<Texture>
/*    */ {
/*    */   FrameBuffer() {}
/*    */   
/*    */   protected FrameBuffer(GLFrameBuffer.GLFrameBufferBuilder<? extends GLFrameBuffer<Texture>> bufferBuilder) {
/* 52 */     super(bufferBuilder);
/*    */   }
/*    */ 
/*    */   
/*    */   public FrameBuffer(Pixmap.Format format, int width, int height, boolean hasDepth) {
/* 57 */     this(format, width, height, hasDepth, false);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public FrameBuffer(Pixmap.Format format, int width, int height, boolean hasDepth, boolean hasStencil) {
/* 69 */     GLFrameBuffer.FrameBufferBuilder frameBufferBuilder = new GLFrameBuffer.FrameBufferBuilder(width, height);
/* 70 */     frameBufferBuilder.addBasicColorTextureAttachment(format);
/* 71 */     if (hasDepth) frameBufferBuilder.addBasicDepthRenderBuffer(); 
/* 72 */     if (hasStencil) frameBufferBuilder.addBasicStencilRenderBuffer(); 
/* 73 */     this.bufferBuilder = frameBufferBuilder;
/*    */     
/* 75 */     build();
/*    */   }
/*    */ 
/*    */   
/*    */   protected Texture createTexture(GLFrameBuffer.FrameBufferTextureAttachmentSpec attachmentSpec) {
/* 80 */     GLOnlyTextureData data = new GLOnlyTextureData(this.bufferBuilder.width, this.bufferBuilder.height, 0, attachmentSpec.internalFormat, attachmentSpec.format, attachmentSpec.type);
/* 81 */     Texture result = new Texture(data);
/* 82 */     result.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
/* 83 */     result.setWrap(Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge);
/* 84 */     return result;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void disposeColorTexture(Texture colorTexture) {
/* 89 */     colorTexture.dispose();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void attachFrameBufferColorTexture(Texture texture) {
/* 94 */     Gdx.gl20.glFramebufferTexture2D(36160, 36064, 3553, texture.getTextureObjectHandle(), 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public static void unbind() {
/* 99 */     GLFrameBuffer.unbind();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\FrameBuffer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */