/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.GL20;
/*     */ import com.badlogic.gdx.graphics.VertexAttribute;
/*     */ import com.badlogic.gdx.graphics.VertexAttributes;
/*     */ import com.badlogic.gdx.utils.BufferUtils;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InstanceBufferObjectSubData
/*     */   implements InstanceData
/*     */ {
/*     */   final VertexAttributes attributes;
/*     */   final FloatBuffer buffer;
/*     */   final ByteBuffer byteBuffer;
/*     */   int bufferHandle;
/*     */   final boolean isDirect;
/*     */   final boolean isStatic;
/*     */   final int usage;
/*     */   boolean isDirty = false;
/*     */   boolean isBound = false;
/*     */   
/*     */   public InstanceBufferObjectSubData(boolean isStatic, int numInstances, VertexAttribute... instanceAttributes) {
/*  56 */     this(isStatic, numInstances, new VertexAttributes(instanceAttributes));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InstanceBufferObjectSubData(boolean isStatic, int numInstances, VertexAttributes instanceAttributes) {
/*  67 */     this.isStatic = isStatic;
/*  68 */     this.attributes = instanceAttributes;
/*  69 */     this.byteBuffer = BufferUtils.newByteBuffer(this.attributes.vertexSize * numInstances);
/*  70 */     this.isDirect = true;
/*     */     
/*  72 */     this.usage = isStatic ? 35044 : 35048;
/*  73 */     this.buffer = this.byteBuffer.asFloatBuffer();
/*  74 */     this.bufferHandle = createBufferObject();
/*  75 */     this.buffer.flip();
/*  76 */     this.byteBuffer.flip();
/*     */   }
/*     */   
/*     */   private int createBufferObject() {
/*  80 */     int result = Gdx.gl20.glGenBuffer();
/*  81 */     Gdx.gl20.glBindBuffer(34962, result);
/*  82 */     Gdx.gl20.glBufferData(34962, this.byteBuffer.capacity(), null, this.usage);
/*  83 */     Gdx.gl20.glBindBuffer(34962, 0);
/*  84 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public VertexAttributes getAttributes() {
/*  89 */     return this.attributes;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNumInstances() {
/*  99 */     return this.buffer.limit() * 4 / this.attributes.vertexSize;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getNumMaxInstances() {
/* 109 */     return this.byteBuffer.capacity() / this.attributes.vertexSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public FloatBuffer getBuffer() {
/* 114 */     this.isDirty = true;
/* 115 */     return this.buffer;
/*     */   }
/*     */   
/*     */   private void bufferChanged() {
/* 119 */     if (this.isBound) {
/* 120 */       Gdx.gl20.glBufferData(34962, this.byteBuffer.limit(), null, this.usage);
/* 121 */       Gdx.gl20.glBufferSubData(34962, 0, this.byteBuffer.limit(), this.byteBuffer);
/* 122 */       this.isDirty = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setInstanceData(float[] data, int offset, int count) {
/* 128 */     this.isDirty = true;
/* 129 */     if (this.isDirect) {
/* 130 */       BufferUtils.copy(data, this.byteBuffer, count, offset);
/* 131 */       this.buffer.position(0);
/* 132 */       this.buffer.limit(count);
/*     */     } else {
/* 134 */       this.buffer.clear();
/* 135 */       this.buffer.put(data, offset, count);
/* 136 */       this.buffer.flip();
/* 137 */       this.byteBuffer.position(0);
/* 138 */       this.byteBuffer.limit(this.buffer.limit() << 2);
/*     */     } 
/*     */     
/* 141 */     bufferChanged();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setInstanceData(FloatBuffer data, int count) {
/* 146 */     this.isDirty = true;
/* 147 */     if (this.isDirect) {
/* 148 */       BufferUtils.copy(data, this.byteBuffer, count);
/* 149 */       this.buffer.position(0);
/* 150 */       this.buffer.limit(count);
/*     */     } else {
/* 152 */       this.buffer.clear();
/* 153 */       this.buffer.put(data);
/* 154 */       this.buffer.flip();
/* 155 */       this.byteBuffer.position(0);
/* 156 */       this.byteBuffer.limit(this.buffer.limit() << 2);
/*     */     } 
/*     */     
/* 159 */     bufferChanged();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateInstanceData(int targetOffset, float[] data, int sourceOffset, int count) {
/* 164 */     this.isDirty = true;
/* 165 */     if (this.isDirect) {
/* 166 */       int pos = this.byteBuffer.position();
/* 167 */       this.byteBuffer.position(targetOffset * 4);
/* 168 */       BufferUtils.copy(data, sourceOffset, count, this.byteBuffer);
/* 169 */       this.byteBuffer.position(pos);
/*     */     } else {
/* 171 */       throw new GdxRuntimeException("Buffer must be allocated direct.");
/*     */     } 
/* 173 */     bufferChanged();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateInstanceData(int targetOffset, FloatBuffer data, int sourceOffset, int count) {
/* 178 */     this.isDirty = true;
/* 179 */     if (this.isDirect) {
/* 180 */       int pos = this.byteBuffer.position();
/* 181 */       this.byteBuffer.position(targetOffset * 4);
/* 182 */       data.position(sourceOffset * 4);
/* 183 */       BufferUtils.copy(data, this.byteBuffer, count);
/* 184 */       this.byteBuffer.position(pos);
/*     */     } else {
/* 186 */       throw new GdxRuntimeException("Buffer must be allocated direct.");
/*     */     } 
/* 188 */     bufferChanged();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void bind(ShaderProgram shader) {
/* 198 */     bind(shader, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void bind(ShaderProgram shader, int[] locations) {
/* 203 */     GL20 gl = Gdx.gl20;
/*     */     
/* 205 */     gl.glBindBuffer(34962, this.bufferHandle);
/* 206 */     if (this.isDirty) {
/* 207 */       this.byteBuffer.limit(this.buffer.limit() * 4);
/* 208 */       gl.glBufferData(34962, this.byteBuffer.limit(), this.byteBuffer, this.usage);
/* 209 */       this.isDirty = false;
/*     */     } 
/*     */     
/* 212 */     int numAttributes = this.attributes.size();
/* 213 */     if (locations == null)
/* 214 */     { for (int i = 0; i < numAttributes; i++) {
/* 215 */         VertexAttribute attribute = this.attributes.get(i);
/* 216 */         int location = shader.getAttributeLocation(attribute.alias);
/* 217 */         if (location >= 0) {
/*     */           
/* 219 */           int unitOffset = attribute.unit;
/* 220 */           shader.enableVertexAttribute(location + unitOffset);
/*     */           
/* 222 */           shader.setVertexAttribute(location + unitOffset, attribute.numComponents, attribute.type, attribute.normalized, this.attributes.vertexSize, attribute.offset);
/* 223 */           Gdx.gl30.glVertexAttribDivisor(location + unitOffset, 1);
/*     */         } 
/*     */       }  }
/* 226 */     else { for (int i = 0; i < numAttributes; i++) {
/* 227 */         VertexAttribute attribute = this.attributes.get(i);
/* 228 */         int location = locations[i];
/* 229 */         if (location >= 0) {
/*     */           
/* 231 */           int unitOffset = attribute.unit;
/* 232 */           shader.enableVertexAttribute(location + unitOffset);
/*     */           
/* 234 */           shader.setVertexAttribute(location + unitOffset, attribute.numComponents, attribute.type, attribute.normalized, this.attributes.vertexSize, attribute.offset);
/* 235 */           Gdx.gl30.glVertexAttribDivisor(location + unitOffset, 1);
/*     */         } 
/*     */       }  }
/* 238 */      this.isBound = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unbind(ShaderProgram shader) {
/* 248 */     unbind(shader, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void unbind(ShaderProgram shader, int[] locations) {
/* 253 */     GL20 gl = Gdx.gl20;
/* 254 */     int numAttributes = this.attributes.size();
/* 255 */     if (locations == null)
/* 256 */     { for (int i = 0; i < numAttributes; i++) {
/* 257 */         VertexAttribute attribute = this.attributes.get(i);
/* 258 */         int location = shader.getAttributeLocation(attribute.alias);
/* 259 */         if (location >= 0) {
/*     */           
/* 261 */           int unitOffset = attribute.unit;
/* 262 */           shader.disableVertexAttribute(location + unitOffset);
/*     */         } 
/*     */       }  }
/* 265 */     else { for (int i = 0; i < numAttributes; i++) {
/* 266 */         VertexAttribute attribute = this.attributes.get(i);
/* 267 */         int location = locations[i];
/* 268 */         if (location >= 0) {
/*     */           
/* 270 */           int unitOffset = attribute.unit;
/* 271 */           shader.enableVertexAttribute(location + unitOffset);
/*     */         } 
/*     */       }  }
/* 274 */      gl.glBindBuffer(34962, 0);
/* 275 */     this.isBound = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void invalidate() {
/* 282 */     this.bufferHandle = createBufferObject();
/* 283 */     this.isDirty = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 291 */     GL20 gl = Gdx.gl20;
/* 292 */     gl.glBindBuffer(34962, 0);
/* 293 */     gl.glDeleteBuffer(this.bufferHandle);
/* 294 */     this.bufferHandle = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBufferHandle() {
/* 303 */     return this.bufferHandle;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\InstanceBufferObjectSubData.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */