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
/*     */ 
/*     */ 
/*     */ public class VertexBufferObjectSubData
/*     */   implements VertexData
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
/*     */   public VertexBufferObjectSubData(boolean isStatic, int numVertices, VertexAttribute... attributes) {
/*  58 */     this(isStatic, numVertices, new VertexAttributes(attributes));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public VertexBufferObjectSubData(boolean isStatic, int numVertices, VertexAttributes attributes) {
/*  67 */     this.isStatic = isStatic;
/*  68 */     this.attributes = attributes;
/*  69 */     this.byteBuffer = BufferUtils.newByteBuffer(this.attributes.vertexSize * numVertices);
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
/*     */   public int getNumVertices() {
/*  94 */     return this.buffer.limit() * 4 / this.attributes.vertexSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumMaxVertices() {
/*  99 */     return this.byteBuffer.capacity() / this.attributes.vertexSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public FloatBuffer getBuffer() {
/* 104 */     this.isDirty = true;
/* 105 */     return this.buffer;
/*     */   }
/*     */   
/*     */   private void bufferChanged() {
/* 109 */     if (this.isBound) {
/* 110 */       Gdx.gl20.glBufferSubData(34962, 0, this.byteBuffer.limit(), this.byteBuffer);
/* 111 */       this.isDirty = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVertices(float[] vertices, int offset, int count) {
/* 117 */     this.isDirty = true;
/* 118 */     if (this.isDirect) {
/* 119 */       BufferUtils.copy(vertices, this.byteBuffer, count, offset);
/* 120 */       this.buffer.position(0);
/* 121 */       this.buffer.limit(count);
/*     */     } else {
/* 123 */       this.buffer.clear();
/* 124 */       this.buffer.put(vertices, offset, count);
/* 125 */       this.buffer.flip();
/* 126 */       this.byteBuffer.position(0);
/* 127 */       this.byteBuffer.limit(this.buffer.limit() << 2);
/*     */     } 
/*     */     
/* 130 */     bufferChanged();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateVertices(int targetOffset, float[] vertices, int sourceOffset, int count) {
/* 135 */     this.isDirty = true;
/* 136 */     if (this.isDirect) {
/* 137 */       int pos = this.byteBuffer.position();
/* 138 */       this.byteBuffer.position(targetOffset * 4);
/* 139 */       BufferUtils.copy(vertices, sourceOffset, count, this.byteBuffer);
/* 140 */       this.byteBuffer.position(pos);
/*     */     } else {
/* 142 */       throw new GdxRuntimeException("Buffer must be allocated direct.");
/*     */     } 
/* 144 */     bufferChanged();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void bind(ShaderProgram shader) {
/* 152 */     bind(shader, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void bind(ShaderProgram shader, int[] locations) {
/* 157 */     GL20 gl = Gdx.gl20;
/*     */     
/* 159 */     gl.glBindBuffer(34962, this.bufferHandle);
/* 160 */     if (this.isDirty) {
/* 161 */       this.byteBuffer.limit(this.buffer.limit() * 4);
/* 162 */       gl.glBufferData(34962, this.byteBuffer.limit(), this.byteBuffer, this.usage);
/* 163 */       this.isDirty = false;
/*     */     } 
/*     */     
/* 166 */     int numAttributes = this.attributes.size();
/* 167 */     if (locations == null) {
/* 168 */       for (int i = 0; i < numAttributes; i++) {
/* 169 */         VertexAttribute attribute = this.attributes.get(i);
/* 170 */         int location = shader.getAttributeLocation(attribute.alias);
/* 171 */         if (location >= 0) {
/* 172 */           shader.enableVertexAttribute(location);
/*     */           
/* 174 */           shader.setVertexAttribute(location, attribute.numComponents, attribute.type, attribute.normalized, this.attributes.vertexSize, attribute.offset);
/*     */         } 
/*     */       } 
/*     */     } else {
/* 178 */       for (int i = 0; i < numAttributes; i++) {
/* 179 */         VertexAttribute attribute = this.attributes.get(i);
/* 180 */         int location = locations[i];
/* 181 */         if (location >= 0) {
/* 182 */           shader.enableVertexAttribute(location);
/*     */           
/* 184 */           shader.setVertexAttribute(location, attribute.numComponents, attribute.type, attribute.normalized, this.attributes.vertexSize, attribute.offset);
/*     */         } 
/*     */       } 
/*     */     } 
/* 188 */     this.isBound = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unbind(ShaderProgram shader) {
/* 196 */     unbind(shader, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void unbind(ShaderProgram shader, int[] locations) {
/* 201 */     GL20 gl = Gdx.gl20;
/* 202 */     int numAttributes = this.attributes.size();
/* 203 */     if (locations == null) {
/* 204 */       for (int i = 0; i < numAttributes; i++) {
/* 205 */         shader.disableVertexAttribute((this.attributes.get(i)).alias);
/*     */       }
/*     */     } else {
/* 208 */       for (int i = 0; i < numAttributes; i++) {
/* 209 */         int location = locations[i];
/* 210 */         if (location >= 0) shader.disableVertexAttribute(location); 
/*     */       } 
/*     */     } 
/* 213 */     gl.glBindBuffer(34962, 0);
/* 214 */     this.isBound = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void invalidate() {
/* 219 */     this.bufferHandle = createBufferObject();
/* 220 */     this.isDirty = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 226 */     GL20 gl = Gdx.gl20;
/* 227 */     gl.glBindBuffer(34962, 0);
/* 228 */     gl.glDeleteBuffer(this.bufferHandle);
/* 229 */     this.bufferHandle = 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBufferHandle() {
/* 235 */     return this.bufferHandle;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\VertexBufferObjectSubData.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */