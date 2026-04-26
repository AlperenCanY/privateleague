/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IndexBufferObject
/*     */   implements IndexData
/*     */ {
/*     */   final ShortBuffer buffer;
/*     */   final ByteBuffer byteBuffer;
/*     */   final boolean ownsBuffer;
/*     */   int bufferHandle;
/*     */   final boolean isDirect;
/*     */   boolean isDirty = true;
/*     */   boolean isBound = false;
/*     */   final int usage;
/*     */   private final boolean empty;
/*     */   
/*     */   public IndexBufferObject(int maxIndices) {
/*  65 */     this(true, maxIndices);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public IndexBufferObject(boolean isStatic, int maxIndices) {
/*  74 */     this.empty = (maxIndices == 0);
/*  75 */     if (this.empty) {
/*  76 */       maxIndices = 1;
/*     */     }
/*     */     
/*  79 */     this.byteBuffer = BufferUtils.newUnsafeByteBuffer(maxIndices * 2);
/*  80 */     this.isDirect = true;
/*     */     
/*  82 */     this.buffer = this.byteBuffer.asShortBuffer();
/*  83 */     this.ownsBuffer = true;
/*  84 */     this.buffer.flip();
/*  85 */     this.byteBuffer.flip();
/*  86 */     this.bufferHandle = Gdx.gl20.glGenBuffer();
/*  87 */     this.usage = isStatic ? 35044 : 35048;
/*     */   }
/*     */ 
/*     */   
/*     */   public IndexBufferObject(boolean isStatic, ByteBuffer data) {
/*  92 */     this.empty = (data.limit() == 0);
/*  93 */     this.byteBuffer = data;
/*  94 */     this.isDirect = true;
/*     */     
/*  96 */     this.buffer = this.byteBuffer.asShortBuffer();
/*  97 */     this.ownsBuffer = false;
/*  98 */     this.bufferHandle = Gdx.gl20.glGenBuffer();
/*  99 */     this.usage = isStatic ? 35044 : 35048;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumIndices() {
/* 104 */     return this.empty ? 0 : this.buffer.limit();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumMaxIndices() {
/* 109 */     return this.empty ? 0 : this.buffer.capacity();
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
/* 125 */     this.isDirty = true;
/* 126 */     this.buffer.clear();
/* 127 */     this.buffer.put(indices, offset, count);
/* 128 */     this.buffer.flip();
/* 129 */     this.byteBuffer.position(0);
/* 130 */     this.byteBuffer.limit(count << 1);
/*     */     
/* 132 */     if (this.isBound) {
/* 133 */       Gdx.gl20.glBufferData(34963, this.byteBuffer.limit(), this.byteBuffer, this.usage);
/* 134 */       this.isDirty = false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setIndices(ShortBuffer indices) {
/* 139 */     this.isDirty = true;
/* 140 */     int pos = indices.position();
/* 141 */     this.buffer.clear();
/* 142 */     this.buffer.put(indices);
/* 143 */     this.buffer.flip();
/* 144 */     indices.position(pos);
/* 145 */     this.byteBuffer.position(0);
/* 146 */     this.byteBuffer.limit(this.buffer.limit() << 1);
/*     */     
/* 148 */     if (this.isBound) {
/* 149 */       Gdx.gl20.glBufferData(34963, this.byteBuffer.limit(), this.byteBuffer, this.usage);
/* 150 */       this.isDirty = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateIndices(int targetOffset, short[] indices, int offset, int count) {
/* 156 */     this.isDirty = true;
/* 157 */     int pos = this.byteBuffer.position();
/* 158 */     this.byteBuffer.position(targetOffset * 2);
/* 159 */     BufferUtils.copy(indices, offset, this.byteBuffer, count);
/* 160 */     this.byteBuffer.position(pos);
/* 161 */     this.buffer.position(0);
/*     */     
/* 163 */     if (this.isBound) {
/* 164 */       Gdx.gl20.glBufferData(34963, this.byteBuffer.limit(), this.byteBuffer, this.usage);
/* 165 */       this.isDirty = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ShortBuffer getBuffer() {
/* 176 */     this.isDirty = true;
/* 177 */     return this.buffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public void bind() {
/* 182 */     if (this.bufferHandle == 0) throw new GdxRuntimeException("No buffer allocated!");
/*     */     
/* 184 */     Gdx.gl20.glBindBuffer(34963, this.bufferHandle);
/* 185 */     if (this.isDirty) {
/* 186 */       this.byteBuffer.limit(this.buffer.limit() * 2);
/* 187 */       Gdx.gl20.glBufferData(34963, this.byteBuffer.limit(), this.byteBuffer, this.usage);
/* 188 */       this.isDirty = false;
/*     */     } 
/* 190 */     this.isBound = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void unbind() {
/* 195 */     Gdx.gl20.glBindBuffer(34963, 0);
/* 196 */     this.isBound = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void invalidate() {
/* 201 */     this.bufferHandle = Gdx.gl20.glGenBuffer();
/* 202 */     this.isDirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 207 */     Gdx.gl20.glBindBuffer(34963, 0);
/* 208 */     Gdx.gl20.glDeleteBuffer(this.bufferHandle);
/* 209 */     this.bufferHandle = 0;
/*     */     
/* 211 */     if (this.ownsBuffer)
/* 212 */       BufferUtils.disposeUnsafeByteBuffer(this.byteBuffer); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\IndexBufferObject.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */