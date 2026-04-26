/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.VertexAttribute;
/*     */ import com.badlogic.gdx.graphics.VertexAttributes;
/*     */ import com.badlogic.gdx.utils.BufferUtils;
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
/*     */ public class VertexArray
/*     */   implements VertexData
/*     */ {
/*     */   final VertexAttributes attributes;
/*     */   final FloatBuffer buffer;
/*     */   final ByteBuffer byteBuffer;
/*     */   boolean isBound = false;
/*     */   
/*     */   public VertexArray(int numVertices, VertexAttribute... attributes) {
/*  49 */     this(numVertices, new VertexAttributes(attributes));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public VertexArray(int numVertices, VertexAttributes attributes) {
/*  57 */     this.attributes = attributes;
/*  58 */     this.byteBuffer = BufferUtils.newUnsafeByteBuffer(this.attributes.vertexSize * numVertices);
/*  59 */     this.buffer = this.byteBuffer.asFloatBuffer();
/*  60 */     this.buffer.flip();
/*  61 */     this.byteBuffer.flip();
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/*  66 */     BufferUtils.disposeUnsafeByteBuffer(this.byteBuffer);
/*     */   }
/*     */ 
/*     */   
/*     */   public FloatBuffer getBuffer() {
/*  71 */     return this.buffer;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNumVertices() {
/*  76 */     return this.buffer.limit() * 4 / this.attributes.vertexSize;
/*     */   }
/*     */   
/*     */   public int getNumMaxVertices() {
/*  80 */     return this.byteBuffer.capacity() / this.attributes.vertexSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVertices(float[] vertices, int offset, int count) {
/*  85 */     BufferUtils.copy(vertices, this.byteBuffer, count, offset);
/*  86 */     this.buffer.position(0);
/*  87 */     this.buffer.limit(count);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateVertices(int targetOffset, float[] vertices, int sourceOffset, int count) {
/*  92 */     int pos = this.byteBuffer.position();
/*  93 */     this.byteBuffer.position(targetOffset * 4);
/*  94 */     BufferUtils.copy(vertices, sourceOffset, count, this.byteBuffer);
/*  95 */     this.byteBuffer.position(pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public void bind(ShaderProgram shader) {
/* 100 */     bind(shader, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void bind(ShaderProgram shader, int[] locations) {
/* 105 */     int numAttributes = this.attributes.size();
/* 106 */     this.byteBuffer.limit(this.buffer.limit() * 4);
/* 107 */     if (locations == null) {
/* 108 */       for (int i = 0; i < numAttributes; i++) {
/* 109 */         VertexAttribute attribute = this.attributes.get(i);
/* 110 */         int location = shader.getAttributeLocation(attribute.alias);
/* 111 */         if (location >= 0) {
/* 112 */           shader.enableVertexAttribute(location);
/*     */           
/* 114 */           if (attribute.type == 5126) {
/* 115 */             this.buffer.position(attribute.offset / 4);
/* 116 */             shader.setVertexAttribute(location, attribute.numComponents, attribute.type, attribute.normalized, this.attributes.vertexSize, this.buffer);
/*     */           } else {
/*     */             
/* 119 */             this.byteBuffer.position(attribute.offset);
/* 120 */             shader.setVertexAttribute(location, attribute.numComponents, attribute.type, attribute.normalized, this.attributes.vertexSize, this.byteBuffer);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } else {
/* 125 */       for (int i = 0; i < numAttributes; i++) {
/* 126 */         VertexAttribute attribute = this.attributes.get(i);
/* 127 */         int location = locations[i];
/* 128 */         if (location >= 0) {
/* 129 */           shader.enableVertexAttribute(location);
/*     */           
/* 131 */           if (attribute.type == 5126) {
/* 132 */             this.buffer.position(attribute.offset / 4);
/* 133 */             shader.setVertexAttribute(location, attribute.numComponents, attribute.type, attribute.normalized, this.attributes.vertexSize, this.buffer);
/*     */           } else {
/*     */             
/* 136 */             this.byteBuffer.position(attribute.offset);
/* 137 */             shader.setVertexAttribute(location, attribute.numComponents, attribute.type, attribute.normalized, this.attributes.vertexSize, this.byteBuffer);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 142 */     this.isBound = true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unbind(ShaderProgram shader) {
/* 150 */     unbind(shader, null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void unbind(ShaderProgram shader, int[] locations) {
/* 155 */     int numAttributes = this.attributes.size();
/* 156 */     if (locations == null) {
/* 157 */       for (int i = 0; i < numAttributes; i++) {
/* 158 */         shader.disableVertexAttribute((this.attributes.get(i)).alias);
/*     */       }
/*     */     } else {
/* 161 */       for (int i = 0; i < numAttributes; i++) {
/* 162 */         int location = locations[i];
/* 163 */         if (location >= 0) shader.disableVertexAttribute(location); 
/*     */       } 
/*     */     } 
/* 166 */     this.isBound = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public VertexAttributes getAttributes() {
/* 171 */     return this.attributes;
/*     */   }
/*     */   
/*     */   public void invalidate() {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\VertexArray.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */