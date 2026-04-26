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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class VertexBufferObject
/*     */   implements VertexData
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
/*     */   public VertexBufferObject(boolean isStatic, int numVertices, VertexAttribute... attributes) {
/*  57 */     this(isStatic, numVertices, new VertexAttributes(attributes));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public VertexBufferObject(boolean isStatic, int numVertices, VertexAttributes attributes) {
/*  66 */     this.bufferHandle = Gdx.gl20.glGenBuffer();
/*     */     
/*  68 */     ByteBuffer data = BufferUtils.newUnsafeByteBuffer(attributes.vertexSize * numVertices);
/*  69 */     data.limit(0);
/*  70 */     setBuffer(data, true, attributes);
/*  71 */     setUsage(isStatic ? 35044 : 35048);
/*     */   }
/*     */   
/*     */   protected VertexBufferObject(int usage, ByteBuffer data, boolean ownsBuffer, VertexAttributes attributes) {
/*  75 */     this.bufferHandle = Gdx.gl20.glGenBuffer();
/*     */     
/*  77 */     setBuffer(data, ownsBuffer, attributes);
/*  78 */     setUsage(usage);
/*     */   }
/*     */ 
/*     */   
/*     */   public VertexAttributes getAttributes() {
/*  83 */     return this.attributes;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumVertices() {
/*  88 */     return this.buffer.limit() * 4 / this.attributes.vertexSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumMaxVertices() {
/*  93 */     return this.byteBuffer.capacity() / this.attributes.vertexSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public FloatBuffer getBuffer() {
/*  98 */     this.isDirty = true;
/*  99 */     return this.buffer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setBuffer(Buffer data, boolean ownsBuffer, VertexAttributes value) {
/* 107 */     if (this.isBound) throw new GdxRuntimeException("Cannot change attributes while VBO is bound"); 
/* 108 */     if (this.ownsBuffer && this.byteBuffer != null)
/* 109 */       BufferUtils.disposeUnsafeByteBuffer(this.byteBuffer); 
/* 110 */     this.attributes = value;
/* 111 */     if (data instanceof ByteBuffer) {
/* 112 */       this.byteBuffer = (ByteBuffer)data;
/*     */     } else {
/* 114 */       throw new GdxRuntimeException("Only ByteBuffer is currently supported");
/* 115 */     }  this.ownsBuffer = ownsBuffer;
/*     */     
/* 117 */     int l = this.byteBuffer.limit();
/* 118 */     this.byteBuffer.limit(this.byteBuffer.capacity());
/* 119 */     this.buffer = this.byteBuffer.asFloatBuffer();
/* 120 */     this.byteBuffer.limit(l);
/* 121 */     this.buffer.limit(l / 4);
/*     */   }
/*     */   
/*     */   private void bufferChanged() {
/* 125 */     if (this.isBound) {
/* 126 */       Gdx.gl20.glBufferData(34962, this.byteBuffer.limit(), this.byteBuffer, this.usage);
/* 127 */       this.isDirty = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVertices(float[] vertices, int offset, int count) {
/* 133 */     this.isDirty = true;
/* 134 */     BufferUtils.copy(vertices, this.byteBuffer, count, offset);
/* 135 */     this.buffer.position(0);
/* 136 */     this.buffer.limit(count);
/* 137 */     bufferChanged();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateVertices(int targetOffset, float[] vertices, int sourceOffset, int count) {
/* 142 */     this.isDirty = true;
/* 143 */     int pos = this.byteBuffer.position();
/* 144 */     this.byteBuffer.position(targetOffset * 4);
/* 145 */     BufferUtils.copy(vertices, sourceOffset, count, this.byteBuffer);
/* 146 */     this.byteBuffer.position(pos);
/* 147 */     this.buffer.position(0);
/* 148 */     bufferChanged();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getUsage() {
/* 154 */     return this.usage;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void setUsage(int value) {
/* 160 */     if (this.isBound) throw new GdxRuntimeException("Cannot change usage while VBO is bound"); 
/* 161 */     this.usage = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void bind(ShaderProgram shader) {
/* 168 */     bind(shader, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void bind(ShaderProgram shader, int[] locations) {
/* 173 */     GL20 gl = Gdx.gl20;
/*     */     
/* 175 */     gl.glBindBuffer(34962, this.bufferHandle);
/* 176 */     if (this.isDirty) {
/* 177 */       this.byteBuffer.limit(this.buffer.limit() * 4);
/* 178 */       gl.glBufferData(34962, this.byteBuffer.limit(), this.byteBuffer, this.usage);
/* 179 */       this.isDirty = false;
/*     */     } 
/*     */     
/* 182 */     int numAttributes = this.attributes.size();
/* 183 */     if (locations == null) {
/* 184 */       for (int i = 0; i < numAttributes; i++) {
/* 185 */         VertexAttribute attribute = this.attributes.get(i);
/* 186 */         int location = shader.getAttributeLocation(attribute.alias);
/* 187 */         if (location >= 0) {
/* 188 */           shader.enableVertexAttribute(location);
/*     */           
/* 190 */           shader.setVertexAttribute(location, attribute.numComponents, attribute.type, attribute.normalized, this.attributes.vertexSize, attribute.offset);
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 195 */       for (int i = 0; i < numAttributes; i++) {
/* 196 */         VertexAttribute attribute = this.attributes.get(i);
/* 197 */         int location = locations[i];
/* 198 */         if (location >= 0) {
/* 199 */           shader.enableVertexAttribute(location);
/*     */           
/* 201 */           shader.setVertexAttribute(location, attribute.numComponents, attribute.type, attribute.normalized, this.attributes.vertexSize, attribute.offset);
/*     */         } 
/*     */       } 
/*     */     } 
/* 205 */     this.isBound = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unbind(ShaderProgram shader) {
/* 213 */     unbind(shader, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void unbind(ShaderProgram shader, int[] locations) {
/* 218 */     GL20 gl = Gdx.gl20;
/* 219 */     int numAttributes = this.attributes.size();
/* 220 */     if (locations == null) {
/* 221 */       for (int i = 0; i < numAttributes; i++) {
/* 222 */         shader.disableVertexAttribute((this.attributes.get(i)).alias);
/*     */       }
/*     */     } else {
/* 225 */       for (int i = 0; i < numAttributes; i++) {
/* 226 */         int location = locations[i];
/* 227 */         if (location >= 0) shader.disableVertexAttribute(location); 
/*     */       } 
/*     */     } 
/* 230 */     gl.glBindBuffer(34962, 0);
/* 231 */     this.isBound = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void invalidate() {
/* 237 */     this.bufferHandle = Gdx.gl20.glGenBuffer();
/* 238 */     this.isDirty = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 244 */     GL20 gl = Gdx.gl20;
/* 245 */     gl.glBindBuffer(34962, 0);
/* 246 */     gl.glDeleteBuffer(this.bufferHandle);
/* 247 */     this.bufferHandle = 0;
/* 248 */     if (this.ownsBuffer) BufferUtils.disposeUnsafeByteBuffer(this.byteBuffer); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\VertexBufferObject.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */