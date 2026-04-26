/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.GL20;
/*     */ import com.badlogic.gdx.graphics.GL30;
/*     */ import com.badlogic.gdx.graphics.VertexAttribute;
/*     */ import com.badlogic.gdx.graphics.VertexAttributes;
/*     */ import com.badlogic.gdx.utils.BufferUtils;
/*     */ import com.badlogic.gdx.utils.IntArray;
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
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
/*     */ public class VertexBufferObjectWithVAO
/*     */   implements VertexData
/*     */ {
/*  37 */   static final IntBuffer tmpHandle = BufferUtils.newIntBuffer(1);
/*     */   
/*     */   final VertexAttributes attributes;
/*     */   final FloatBuffer buffer;
/*     */   final ByteBuffer byteBuffer;
/*     */   final boolean ownsBuffer;
/*     */   int bufferHandle;
/*     */   final boolean isStatic;
/*     */   final int usage;
/*     */   boolean isDirty = false;
/*     */   boolean isBound = false;
/*  48 */   int vaoHandle = -1;
/*  49 */   IntArray cachedLocations = new IntArray();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public VertexBufferObjectWithVAO(boolean isStatic, int numVertices, VertexAttribute... attributes) {
/*  60 */     this(isStatic, numVertices, new VertexAttributes(attributes));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public VertexBufferObjectWithVAO(boolean isStatic, int numVertices, VertexAttributes attributes) {
/*  71 */     this.isStatic = isStatic;
/*  72 */     this.attributes = attributes;
/*     */     
/*  74 */     this.byteBuffer = BufferUtils.newUnsafeByteBuffer(this.attributes.vertexSize * numVertices);
/*  75 */     this.buffer = this.byteBuffer.asFloatBuffer();
/*  76 */     this.ownsBuffer = true;
/*  77 */     this.buffer.flip();
/*  78 */     this.byteBuffer.flip();
/*  79 */     this.bufferHandle = Gdx.gl20.glGenBuffer();
/*  80 */     this.usage = isStatic ? 35044 : 35048;
/*  81 */     createVAO();
/*     */   }
/*     */   
/*     */   public VertexBufferObjectWithVAO(boolean isStatic, ByteBuffer unmanagedBuffer, VertexAttributes attributes) {
/*  85 */     this.isStatic = isStatic;
/*  86 */     this.attributes = attributes;
/*     */     
/*  88 */     this.byteBuffer = unmanagedBuffer;
/*  89 */     this.ownsBuffer = false;
/*  90 */     this.buffer = this.byteBuffer.asFloatBuffer();
/*  91 */     this.buffer.flip();
/*  92 */     this.byteBuffer.flip();
/*  93 */     this.bufferHandle = Gdx.gl20.glGenBuffer();
/*  94 */     this.usage = isStatic ? 35044 : 35048;
/*  95 */     createVAO();
/*     */   }
/*     */ 
/*     */   
/*     */   public VertexAttributes getAttributes() {
/* 100 */     return this.attributes;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumVertices() {
/* 105 */     return this.buffer.limit() * 4 / this.attributes.vertexSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumMaxVertices() {
/* 110 */     return this.byteBuffer.capacity() / this.attributes.vertexSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public FloatBuffer getBuffer() {
/* 115 */     this.isDirty = true;
/* 116 */     return this.buffer;
/*     */   }
/*     */   
/*     */   private void bufferChanged() {
/* 120 */     if (this.isBound) {
/* 121 */       Gdx.gl20.glBindBuffer(34962, this.bufferHandle);
/* 122 */       Gdx.gl20.glBufferData(34962, this.byteBuffer.limit(), this.byteBuffer, this.usage);
/* 123 */       this.isDirty = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVertices(float[] vertices, int offset, int count) {
/* 129 */     this.isDirty = true;
/* 130 */     BufferUtils.copy(vertices, this.byteBuffer, count, offset);
/* 131 */     this.buffer.position(0);
/* 132 */     this.buffer.limit(count);
/* 133 */     bufferChanged();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateVertices(int targetOffset, float[] vertices, int sourceOffset, int count) {
/* 138 */     this.isDirty = true;
/* 139 */     int pos = this.byteBuffer.position();
/* 140 */     this.byteBuffer.position(targetOffset * 4);
/* 141 */     BufferUtils.copy(vertices, sourceOffset, count, this.byteBuffer);
/* 142 */     this.byteBuffer.position(pos);
/* 143 */     this.buffer.position(0);
/* 144 */     bufferChanged();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void bind(ShaderProgram shader) {
/* 154 */     bind(shader, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void bind(ShaderProgram shader, int[] locations) {
/* 159 */     GL30 gl = Gdx.gl30;
/*     */     
/* 161 */     gl.glBindVertexArray(this.vaoHandle);
/*     */     
/* 163 */     bindAttributes(shader, locations);
/*     */ 
/*     */     
/* 166 */     bindData((GL20)gl);
/*     */     
/* 168 */     this.isBound = true;
/*     */   }
/*     */   
/*     */   private void bindAttributes(ShaderProgram shader, int[] locations) {
/* 172 */     boolean stillValid = (this.cachedLocations.size != 0);
/* 173 */     int numAttributes = this.attributes.size();
/*     */     
/* 175 */     if (stillValid) {
/* 176 */       if (locations == null) {
/* 177 */         for (int i = 0; stillValid && i < numAttributes; i++) {
/* 178 */           VertexAttribute attribute = this.attributes.get(i);
/* 179 */           int location = shader.getAttributeLocation(attribute.alias);
/* 180 */           stillValid = (location == this.cachedLocations.get(i));
/*     */         } 
/*     */       } else {
/* 183 */         stillValid = (locations.length == this.cachedLocations.size);
/* 184 */         for (int i = 0; stillValid && i < numAttributes; i++) {
/* 185 */           stillValid = (locations[i] == this.cachedLocations.get(i));
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 190 */     if (!stillValid) {
/* 191 */       Gdx.gl.glBindBuffer(34962, this.bufferHandle);
/* 192 */       unbindAttributes(shader);
/* 193 */       this.cachedLocations.clear();
/*     */       
/* 195 */       for (int i = 0; i < numAttributes; i++) {
/* 196 */         VertexAttribute attribute = this.attributes.get(i);
/* 197 */         if (locations == null) {
/* 198 */           this.cachedLocations.add(shader.getAttributeLocation(attribute.alias));
/*     */         } else {
/* 200 */           this.cachedLocations.add(locations[i]);
/*     */         } 
/*     */         
/* 203 */         int location = this.cachedLocations.get(i);
/* 204 */         if (location >= 0) {
/*     */ 
/*     */ 
/*     */           
/* 208 */           shader.enableVertexAttribute(location);
/* 209 */           shader.setVertexAttribute(location, attribute.numComponents, attribute.type, attribute.normalized, this.attributes.vertexSize, attribute.offset);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   private void unbindAttributes(ShaderProgram shaderProgram) {
/* 215 */     if (this.cachedLocations.size == 0) {
/*     */       return;
/*     */     }
/* 218 */     int numAttributes = this.attributes.size();
/* 219 */     for (int i = 0; i < numAttributes; i++) {
/* 220 */       int location = this.cachedLocations.get(i);
/* 221 */       if (location >= 0)
/*     */       {
/*     */         
/* 224 */         shaderProgram.disableVertexAttribute(location); } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void bindData(GL20 gl) {
/* 229 */     if (this.isDirty) {
/* 230 */       gl.glBindBuffer(34962, this.bufferHandle);
/* 231 */       this.byteBuffer.limit(this.buffer.limit() * 4);
/* 232 */       gl.glBufferData(34962, this.byteBuffer.limit(), this.byteBuffer, this.usage);
/* 233 */       this.isDirty = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unbind(ShaderProgram shader) {
/* 244 */     unbind(shader, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void unbind(ShaderProgram shader, int[] locations) {
/* 249 */     GL30 gl = Gdx.gl30;
/* 250 */     gl.glBindVertexArray(0);
/* 251 */     this.isBound = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void invalidate() {
/* 259 */     this.bufferHandle = Gdx.gl30.glGenBuffer();
/* 260 */     createVAO();
/* 261 */     this.isDirty = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 269 */     GL30 gl = Gdx.gl30;
/*     */     
/* 271 */     gl.glBindBuffer(34962, 0);
/* 272 */     gl.glDeleteBuffer(this.bufferHandle);
/* 273 */     this.bufferHandle = 0;
/* 274 */     if (this.ownsBuffer) {
/* 275 */       BufferUtils.disposeUnsafeByteBuffer(this.byteBuffer);
/*     */     }
/* 277 */     deleteVAO();
/*     */   }
/*     */   
/*     */   private void createVAO() {
/* 281 */     tmpHandle.clear();
/* 282 */     Gdx.gl30.glGenVertexArrays(1, tmpHandle);
/* 283 */     this.vaoHandle = tmpHandle.get();
/*     */   }
/*     */   
/*     */   private void deleteVAO() {
/* 287 */     if (this.vaoHandle != -1) {
/* 288 */       tmpHandle.clear();
/* 289 */       tmpHandle.put(this.vaoHandle);
/* 290 */       tmpHandle.flip();
/* 291 */       Gdx.gl30.glDeleteVertexArrays(1, tmpHandle);
/* 292 */       this.vaoHandle = -1;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\VertexBufferObjectWithVAO.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */