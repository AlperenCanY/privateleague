/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.GL20;
/*     */ import com.badlogic.gdx.utils.BufferUtils;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ public class IndexBufferObjectSubData
/*     */   implements IndexData
/*     */ {
/*     */   final ShortBuffer buffer;
/*     */   final ByteBuffer byteBuffer;
/*     */   int bufferHandle;
/*     */   final boolean isDirect;
/*     */   boolean isDirty = true;
/*     */   boolean isBound = false;
/*     */   final int usage;
/*     */   
/*     */   public IndexBufferObjectSubData(boolean isStatic, int maxIndices) {
/*  57 */     this.byteBuffer = BufferUtils.newByteBuffer(maxIndices * 2);
/*  58 */     this.isDirect = true;
/*     */     
/*  60 */     this.usage = isStatic ? 35044 : 35048;
/*  61 */     this.buffer = this.byteBuffer.asShortBuffer();
/*  62 */     this.buffer.flip();
/*  63 */     this.byteBuffer.flip();
/*  64 */     this.bufferHandle = createBufferObject();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IndexBufferObjectSubData(int maxIndices) {
/*  71 */     this.byteBuffer = BufferUtils.newByteBuffer(maxIndices * 2);
/*  72 */     this.isDirect = true;
/*     */     
/*  74 */     this.usage = 35044;
/*  75 */     this.buffer = this.byteBuffer.asShortBuffer();
/*  76 */     this.buffer.flip();
/*  77 */     this.byteBuffer.flip();
/*  78 */     this.bufferHandle = createBufferObject();
/*     */   }
/*     */   
/*     */   private int createBufferObject() {
/*  82 */     int result = Gdx.gl20.glGenBuffer();
/*  83 */     Gdx.gl20.glBindBuffer(34963, result);
/*  84 */     Gdx.gl20.glBufferData(34963, this.byteBuffer.capacity(), null, this.usage);
/*  85 */     Gdx.gl20.glBindBuffer(34963, 0);
/*  86 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumIndices() {
/*  91 */     return this.buffer.limit();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumMaxIndices() {
/*  96 */     return this.buffer.capacity();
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
/* 112 */     this.isDirty = true;
/* 113 */     this.buffer.clear();
/* 114 */     this.buffer.put(indices, offset, count);
/* 115 */     this.buffer.flip();
/* 116 */     this.byteBuffer.position(0);
/* 117 */     this.byteBuffer.limit(count << 1);
/*     */     
/* 119 */     if (this.isBound) {
/* 120 */       Gdx.gl20.glBufferSubData(34963, 0, this.byteBuffer.limit(), this.byteBuffer);
/* 121 */       this.isDirty = false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setIndices(ShortBuffer indices) {
/* 126 */     int pos = indices.position();
/* 127 */     this.isDirty = true;
/* 128 */     this.buffer.clear();
/* 129 */     this.buffer.put(indices);
/* 130 */     this.buffer.flip();
/* 131 */     indices.position(pos);
/* 132 */     this.byteBuffer.position(0);
/* 133 */     this.byteBuffer.limit(this.buffer.limit() << 1);
/*     */     
/* 135 */     if (this.isBound) {
/* 136 */       Gdx.gl20.glBufferSubData(34963, 0, this.byteBuffer.limit(), this.byteBuffer);
/* 137 */       this.isDirty = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateIndices(int targetOffset, short[] indices, int offset, int count) {
/* 143 */     this.isDirty = true;
/* 144 */     int pos = this.byteBuffer.position();
/* 145 */     this.byteBuffer.position(targetOffset * 2);
/* 146 */     BufferUtils.copy(indices, offset, this.byteBuffer, count);
/* 147 */     this.byteBuffer.position(pos);
/* 148 */     this.buffer.position(0);
/*     */     
/* 150 */     if (this.isBound) {
/* 151 */       Gdx.gl20.glBufferSubData(34963, 0, this.byteBuffer.limit(), this.byteBuffer);
/* 152 */       this.isDirty = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ShortBuffer getBuffer() {
/* 164 */     this.isDirty = true;
/* 165 */     return this.buffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public void bind() {
/* 170 */     if (this.bufferHandle == 0) throw new GdxRuntimeException("IndexBufferObject cannot be used after it has been disposed.");
/*     */     
/* 172 */     Gdx.gl20.glBindBuffer(34963, this.bufferHandle);
/* 173 */     if (this.isDirty) {
/* 174 */       this.byteBuffer.limit(this.buffer.limit() * 2);
/* 175 */       Gdx.gl20.glBufferSubData(34963, 0, this.byteBuffer.limit(), this.byteBuffer);
/* 176 */       this.isDirty = false;
/*     */     } 
/* 178 */     this.isBound = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void unbind() {
/* 183 */     Gdx.gl20.glBindBuffer(34963, 0);
/* 184 */     this.isBound = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void invalidate() {
/* 189 */     this.bufferHandle = createBufferObject();
/* 190 */     this.isDirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 195 */     GL20 gl = Gdx.gl20;
/* 196 */     gl.glBindBuffer(34963, 0);
/* 197 */     gl.glDeleteBuffer(this.bufferHandle);
/* 198 */     this.bufferHandle = 0;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\IndexBufferObjectSubData.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */