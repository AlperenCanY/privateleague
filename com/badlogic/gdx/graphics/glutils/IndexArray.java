/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.utils.BufferUtils;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ShortBuffer;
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
/*     */ public class IndexArray
/*     */   implements IndexData
/*     */ {
/*     */   final ShortBuffer buffer;
/*     */   final ByteBuffer byteBuffer;
/*     */   private final boolean empty;
/*     */   
/*     */   public IndexArray(int maxIndices) {
/*  37 */     this.empty = (maxIndices == 0);
/*  38 */     if (this.empty) {
/*  39 */       maxIndices = 1;
/*     */     }
/*     */     
/*  42 */     this.byteBuffer = BufferUtils.newUnsafeByteBuffer(maxIndices * 2);
/*  43 */     this.buffer = this.byteBuffer.asShortBuffer();
/*  44 */     this.buffer.flip();
/*  45 */     this.byteBuffer.flip();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumIndices() {
/*  50 */     return this.empty ? 0 : this.buffer.limit();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumMaxIndices() {
/*  55 */     return this.empty ? 0 : this.buffer.capacity();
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
/*     */   public void setIndices(short[] indices, int offset, int count) {
/*  71 */     this.buffer.clear();
/*  72 */     this.buffer.put(indices, offset, count);
/*  73 */     this.buffer.flip();
/*  74 */     this.byteBuffer.position(0);
/*  75 */     this.byteBuffer.limit(count << 1);
/*     */   }
/*     */   
/*     */   public void setIndices(ShortBuffer indices) {
/*  79 */     int pos = indices.position();
/*  80 */     this.buffer.clear();
/*  81 */     this.buffer.limit(indices.remaining());
/*  82 */     this.buffer.put(indices);
/*  83 */     this.buffer.flip();
/*  84 */     indices.position(pos);
/*  85 */     this.byteBuffer.position(0);
/*  86 */     this.byteBuffer.limit(this.buffer.limit() << 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateIndices(int targetOffset, short[] indices, int offset, int count) {
/*  91 */     int pos = this.byteBuffer.position();
/*  92 */     this.byteBuffer.position(targetOffset * 2);
/*  93 */     BufferUtils.copy(indices, offset, this.byteBuffer, count);
/*  94 */     this.byteBuffer.position(pos);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ShortBuffer getBuffer() {
/* 104 */     return this.buffer;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void bind() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void unbind() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void invalidate() {}
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 121 */     BufferUtils.disposeUnsafeByteBuffer(this.byteBuffer);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\IndexArray.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */