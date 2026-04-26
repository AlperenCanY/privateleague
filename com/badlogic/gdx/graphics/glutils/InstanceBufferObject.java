/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.GL20;
/*     */ import com.badlogic.gdx.graphics.VertexAttribute;
/*     */ import com.badlogic.gdx.graphics.VertexAttributes;
/*     */ import com.badlogic.gdx.utils.BufferUtils;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.nio.Buffer;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.FloatBuffer;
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
/*     */ public class InstanceBufferObject
/*     */   implements InstanceData
/*     */ {
/*     */   private VertexAttributes attributes;
/*     */   private FloatBuffer buffer;
/*     */   private ByteBuffer byteBuffer;
/*     */   private boolean ownsBuffer;
/*     */   private int bufferHandle;
/*     */   private int usage;
/*     */   boolean isDirty = false;
/*     */   boolean isBound = false;
/*     */   
/*     */   public InstanceBufferObject(boolean isStatic, int numVertices, VertexAttribute... attributes) {
/*  48 */     this(isStatic, numVertices, new VertexAttributes(attributes));
/*     */   }
/*     */   
/*     */   public InstanceBufferObject(boolean isStatic, int numVertices, VertexAttributes instanceAttributes) {
/*  52 */     if (Gdx.gl30 == null) {
/*  53 */       throw new GdxRuntimeException("InstanceBufferObject requires a device running with GLES 3.0 compatibilty");
/*     */     }
/*  55 */     this.bufferHandle = Gdx.gl20.glGenBuffer();
/*     */     
/*  57 */     ByteBuffer data = BufferUtils.newUnsafeByteBuffer(instanceAttributes.vertexSize * numVertices);
/*  58 */     data.limit(0);
/*  59 */     setBuffer(data, true, instanceAttributes);
/*  60 */     setUsage(isStatic ? 35044 : 35048);
/*     */   }
/*     */ 
/*     */   
/*     */   public VertexAttributes getAttributes() {
/*  65 */     return this.attributes;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumInstances() {
/*  70 */     return this.buffer.limit() * 4 / this.attributes.vertexSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumMaxInstances() {
/*  75 */     return this.byteBuffer.capacity() / this.attributes.vertexSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public FloatBuffer getBuffer() {
/*  80 */     this.isDirty = true;
/*  81 */     return this.buffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setBuffer(Buffer data, boolean ownsBuffer, VertexAttributes value) {
/*  92 */     if (this.isBound)
/*  93 */       throw new GdxRuntimeException("Cannot change attributes while VBO is bound"); 
/*  94 */     if (this.ownsBuffer && this.byteBuffer != null)
/*  95 */       BufferUtils.disposeUnsafeByteBuffer(this.byteBuffer); 
/*  96 */     this.attributes = value;
/*  97 */     if (data instanceof ByteBuffer) {
/*  98 */       this.byteBuffer = (ByteBuffer)data;
/*     */     } else {
/* 100 */       throw new GdxRuntimeException("Only ByteBuffer is currently supported");
/* 101 */     }  this.ownsBuffer = ownsBuffer;
/*     */     
/* 103 */     int l = this.byteBuffer.limit();
/* 104 */     this.byteBuffer.limit(this.byteBuffer.capacity());
/* 105 */     this.buffer = this.byteBuffer.asFloatBuffer();
/* 106 */     this.byteBuffer.limit(l);
/* 107 */     this.buffer.limit(l / 4);
/*     */   }
/*     */   
/*     */   private void bufferChanged() {
/* 111 */     if (this.isBound) {
/* 112 */       Gdx.gl20.glBufferData(34962, this.byteBuffer.limit(), null, this.usage);
/* 113 */       Gdx.gl20.glBufferData(34962, this.byteBuffer.limit(), this.byteBuffer, this.usage);
/* 114 */       this.isDirty = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setInstanceData(float[] data, int offset, int count) {
/* 120 */     this.isDirty = true;
/* 121 */     BufferUtils.copy(data, this.byteBuffer, count, offset);
/* 122 */     this.buffer.position(0);
/* 123 */     this.buffer.limit(count);
/* 124 */     bufferChanged();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setInstanceData(FloatBuffer data, int count) {
/* 129 */     this.isDirty = true;
/* 130 */     BufferUtils.copy(data, this.byteBuffer, count);
/* 131 */     this.buffer.position(0);
/* 132 */     this.buffer.limit(count);
/* 133 */     bufferChanged();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateInstanceData(int targetOffset, float[] data, int sourceOffset, int count) {
/* 138 */     this.isDirty = true;
/* 139 */     int pos = this.byteBuffer.position();
/* 140 */     this.byteBuffer.position(targetOffset * 4);
/* 141 */     BufferUtils.copy(data, sourceOffset, count, this.byteBuffer);
/* 142 */     this.byteBuffer.position(pos);
/* 143 */     this.buffer.position(0);
/* 144 */     bufferChanged();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateInstanceData(int targetOffset, FloatBuffer data, int sourceOffset, int count) {
/* 149 */     this.isDirty = true;
/* 150 */     int pos = this.byteBuffer.position();
/* 151 */     this.byteBuffer.position(targetOffset * 4);
/* 152 */     data.position(sourceOffset * 4);
/* 153 */     BufferUtils.copy(data, this.byteBuffer, count);
/* 154 */     this.byteBuffer.position(pos);
/* 155 */     this.buffer.position(0);
/* 156 */     bufferChanged();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getUsage() {
/* 164 */     return this.usage;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setUsage(int value) {
/* 172 */     if (this.isBound)
/* 173 */       throw new GdxRuntimeException("Cannot change usage while VBO is bound"); 
/* 174 */     this.usage = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void bind(ShaderProgram shader) {
/* 184 */     bind(shader, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void bind(ShaderProgram shader, int[] locations) {
/* 189 */     GL20 gl = Gdx.gl20;
/*     */     
/* 191 */     gl.glBindBuffer(34962, this.bufferHandle);
/* 192 */     if (this.isDirty) {
/* 193 */       this.byteBuffer.limit(this.buffer.limit() * 4);
/* 194 */       gl.glBufferData(34962, this.byteBuffer.limit(), this.byteBuffer, this.usage);
/* 195 */       this.isDirty = false;
/*     */     } 
/*     */     
/* 198 */     int numAttributes = this.attributes.size();
/* 199 */     if (locations == null) {
/* 200 */       for (int i = 0; i < numAttributes; i++) {
/* 201 */         VertexAttribute attribute = this.attributes.get(i);
/* 202 */         int location = shader.getAttributeLocation(attribute.alias);
/* 203 */         if (location >= 0) {
/*     */           
/* 205 */           int unitOffset = attribute.unit;
/* 206 */           shader.enableVertexAttribute(location + unitOffset);
/*     */           
/* 208 */           shader.setVertexAttribute(location + unitOffset, attribute.numComponents, attribute.type, attribute.normalized, this.attributes.vertexSize, attribute.offset);
/* 209 */           Gdx.gl30.glVertexAttribDivisor(location + unitOffset, 1);
/*     */         } 
/*     */       } 
/*     */     } else {
/* 213 */       for (int i = 0; i < numAttributes; i++) {
/* 214 */         VertexAttribute attribute = this.attributes.get(i);
/* 215 */         int location = locations[i];
/* 216 */         if (location >= 0) {
/*     */           
/* 218 */           int unitOffset = attribute.unit;
/* 219 */           shader.enableVertexAttribute(location + unitOffset);
/*     */           
/* 221 */           shader.setVertexAttribute(location + unitOffset, attribute.numComponents, attribute.type, attribute.normalized, this.attributes.vertexSize, attribute.offset);
/* 222 */           Gdx.gl30.glVertexAttribDivisor(location + unitOffset, 1);
/*     */         } 
/*     */       } 
/* 225 */     }  this.isBound = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unbind(ShaderProgram shader) {
/* 235 */     unbind(shader, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void unbind(ShaderProgram shader, int[] locations) {
/* 240 */     GL20 gl = Gdx.gl20;
/* 241 */     int numAttributes = this.attributes.size();
/* 242 */     if (locations == null)
/* 243 */     { for (int i = 0; i < numAttributes; i++) {
/* 244 */         VertexAttribute attribute = this.attributes.get(i);
/* 245 */         int location = shader.getAttributeLocation(attribute.alias);
/* 246 */         if (location >= 0) {
/*     */           
/* 248 */           int unitOffset = attribute.unit;
/* 249 */           shader.disableVertexAttribute(location + unitOffset);
/*     */         } 
/*     */       }  }
/* 252 */     else { for (int i = 0; i < numAttributes; i++) {
/* 253 */         VertexAttribute attribute = this.attributes.get(i);
/* 254 */         int location = locations[i];
/* 255 */         if (location >= 0) {
/*     */           
/* 257 */           int unitOffset = attribute.unit;
/* 258 */           shader.disableVertexAttribute(location + unitOffset);
/*     */         } 
/*     */       }  }
/* 261 */      gl.glBindBuffer(34962, 0);
/* 262 */     this.isBound = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void invalidate() {
/* 270 */     this.bufferHandle = Gdx.gl20.glGenBuffer();
/* 271 */     this.isDirty = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 279 */     GL20 gl = Gdx.gl20;
/* 280 */     gl.glBindBuffer(34962, 0);
/* 281 */     gl.glDeleteBuffer(this.bufferHandle);
/* 282 */     this.bufferHandle = 0;
/* 283 */     if (this.ownsBuffer)
/* 284 */       BufferUtils.disposeUnsafeByteBuffer(this.byteBuffer); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\InstanceBufferObject.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */