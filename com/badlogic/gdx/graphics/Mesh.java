/*      */ package com.badlogic.gdx.graphics;
/*      */ 
/*      */ import com.badlogic.gdx.Application;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.graphics.glutils.IndexArray;
/*      */ import com.badlogic.gdx.graphics.glutils.IndexBufferObject;
/*      */ import com.badlogic.gdx.graphics.glutils.IndexBufferObjectSubData;
/*      */ import com.badlogic.gdx.graphics.glutils.IndexData;
/*      */ import com.badlogic.gdx.graphics.glutils.InstanceBufferObject;
/*      */ import com.badlogic.gdx.graphics.glutils.InstanceData;
/*      */ import com.badlogic.gdx.graphics.glutils.ShaderProgram;
/*      */ import com.badlogic.gdx.graphics.glutils.VertexArray;
/*      */ import com.badlogic.gdx.graphics.glutils.VertexBufferObject;
/*      */ import com.badlogic.gdx.graphics.glutils.VertexBufferObjectSubData;
/*      */ import com.badlogic.gdx.graphics.glutils.VertexBufferObjectWithVAO;
/*      */ import com.badlogic.gdx.graphics.glutils.VertexData;
/*      */ import com.badlogic.gdx.math.Matrix3;
/*      */ import com.badlogic.gdx.math.Matrix4;
/*      */ import com.badlogic.gdx.math.Vector2;
/*      */ import com.badlogic.gdx.math.Vector3;
/*      */ import com.badlogic.gdx.math.collision.BoundingBox;
/*      */ import com.badlogic.gdx.utils.Array;
/*      */ import com.badlogic.gdx.utils.Disposable;
/*      */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.ShortBuffer;
/*      */ import java.util.HashMap;
/*      */ import java.util.Map;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Mesh
/*      */   implements Disposable
/*      */ {
/*      */   public enum VertexDataType
/*      */   {
/*   72 */     VertexArray, VertexBufferObject, VertexBufferObjectSubData, VertexBufferObjectWithVAO;
/*      */   }
/*      */ 
/*      */   
/*   76 */   static final Map<Application, Array<Mesh>> meshes = new HashMap<>();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final VertexData vertices;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final IndexData indices;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   boolean autoBind = true;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   final boolean isVertexArray;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   InstanceData instances;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   boolean isInstanced = false;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private final Vector3 tmpV;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private VertexData makeVertexBuffer(boolean isStatic, int maxVertices, VertexAttributes vertexAttributes) {
/*  143 */     if (Gdx.gl30 != null) {
/*  144 */       return (VertexData)new VertexBufferObjectWithVAO(isStatic, maxVertices, vertexAttributes);
/*      */     }
/*  146 */     return (VertexData)new VertexBufferObject(isStatic, maxVertices, vertexAttributes);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh(VertexDataType type, boolean isStatic, int maxVertices, int maxIndices, VertexAttribute... attributes) {
/*  159 */     this(type, isStatic, maxVertices, maxIndices, new VertexAttributes(attributes));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh enableInstancedRendering(boolean isStatic, int maxInstances, VertexAttribute... attributes) {
/*  198 */     if (!this.isInstanced) {
/*  199 */       this.isInstanced = true;
/*  200 */       this.instances = (InstanceData)new InstanceBufferObject(isStatic, maxInstances, attributes);
/*      */     } else {
/*  202 */       throw new GdxRuntimeException("Trying to enable InstancedRendering on same Mesh instance twice. Use disableInstancedRendering to clean up old InstanceData first");
/*      */     } 
/*      */     
/*  205 */     return this;
/*      */   }
/*      */   
/*      */   public Mesh disableInstancedRendering() {
/*  209 */     if (this.isInstanced) {
/*  210 */       this.isInstanced = false;
/*  211 */       this.instances.dispose();
/*  212 */       this.instances = null;
/*      */     } 
/*  214 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh setInstanceData(float[] instanceData, int offset, int count) {
/*  224 */     if (this.instances != null) {
/*  225 */       this.instances.setInstanceData(instanceData, offset, count);
/*      */     } else {
/*  227 */       throw new GdxRuntimeException("An InstanceBufferObject must be set before setting instance data!");
/*      */     } 
/*  229 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh setInstanceData(float[] instanceData) {
/*  237 */     if (this.instances != null) {
/*  238 */       this.instances.setInstanceData(instanceData, 0, instanceData.length);
/*      */     } else {
/*  240 */       throw new GdxRuntimeException("An InstanceBufferObject must be set before setting instance data!");
/*      */     } 
/*  242 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh setInstanceData(FloatBuffer instanceData, int count) {
/*  251 */     if (this.instances != null) {
/*  252 */       this.instances.setInstanceData(instanceData, count);
/*      */     } else {
/*  254 */       throw new GdxRuntimeException("An InstanceBufferObject must be set before setting instance data!");
/*      */     } 
/*  256 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh setInstanceData(FloatBuffer instanceData) {
/*  264 */     if (this.instances != null) {
/*  265 */       this.instances.setInstanceData(instanceData, instanceData.limit());
/*      */     } else {
/*  267 */       throw new GdxRuntimeException("An InstanceBufferObject must be set before setting instance data!");
/*      */     } 
/*      */     
/*  270 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh updateInstanceData(int targetOffset, float[] source) {
/*  277 */     return updateInstanceData(targetOffset, source, 0, source.length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh updateInstanceData(int targetOffset, float[] source, int sourceOffset, int count) {
/*  286 */     this.instances.updateInstanceData(targetOffset, source, sourceOffset, count);
/*  287 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh updateInstanceData(int targetOffset, FloatBuffer source) {
/*  294 */     return updateInstanceData(targetOffset, source, 0, source.limit());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh updateInstanceData(int targetOffset, FloatBuffer source, int sourceOffset, int count) {
/*  303 */     this.instances.updateInstanceData(targetOffset, source, sourceOffset, count);
/*  304 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh setVertices(float[] vertices) {
/*  312 */     this.vertices.setVertices(vertices, 0, vertices.length);
/*      */     
/*  314 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isInstanced() {
/*  319 */     return this.isInstanced;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh setVertices(float[] vertices, int offset, int count) {
/*  329 */     this.vertices.setVertices(vertices, offset, count);
/*      */     
/*  331 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh updateVertices(int targetOffset, float[] source) {
/*  338 */     return updateVertices(targetOffset, source, 0, source.length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh updateVertices(int targetOffset, float[] source, int sourceOffset, int count) {
/*  347 */     this.vertices.updateVertices(targetOffset, source, sourceOffset, count);
/*  348 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float[] getVertices(float[] vertices) {
/*  354 */     return getVertices(0, -1, vertices);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float[] getVertices(int srcOffset, float[] vertices) {
/*  362 */     return getVertices(srcOffset, -1, vertices);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float[] getVertices(int srcOffset, int count, float[] vertices) {
/*  370 */     return getVertices(srcOffset, count, vertices, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float[] getVertices(int srcOffset, int count, float[] vertices, int destOffset) {
/*  381 */     int max = getNumVertices() * getVertexSize() / 4;
/*  382 */     if (count == -1) {
/*  383 */       count = max - srcOffset;
/*  384 */       if (count > vertices.length - destOffset) count = vertices.length - destOffset; 
/*      */     } 
/*  386 */     if (srcOffset < 0 || count <= 0 || srcOffset + count > max || destOffset < 0 || destOffset >= vertices.length)
/*  387 */       throw new IndexOutOfBoundsException(); 
/*  388 */     if (vertices.length - destOffset < count) {
/*  389 */       throw new IllegalArgumentException("not enough room in vertices array, has " + vertices.length + " floats, needs " + count);
/*      */     }
/*  391 */     int pos = getVerticesBuffer().position();
/*  392 */     getVerticesBuffer().position(srcOffset);
/*  393 */     getVerticesBuffer().get(vertices, destOffset, count);
/*  394 */     getVerticesBuffer().position(pos);
/*  395 */     return vertices;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh setIndices(short[] indices) {
/*  403 */     this.indices.setIndices(indices, 0, indices.length);
/*      */     
/*  405 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh setIndices(short[] indices, int offset, int count) {
/*  415 */     this.indices.setIndices(indices, offset, count);
/*      */     
/*  417 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void getIndices(short[] indices) {
/*  423 */     getIndices(indices, 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getIndices(short[] indices, int destOffset) {
/*  431 */     getIndices(0, indices, destOffset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getIndices(int srcOffset, short[] indices, int destOffset) {
/*  440 */     getIndices(srcOffset, -1, indices, destOffset);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getIndices(int srcOffset, int count, short[] indices, int destOffset) {
/*  450 */     int max = getNumIndices();
/*  451 */     if (count < 0) count = max - srcOffset; 
/*  452 */     if (srcOffset < 0 || srcOffset >= max || srcOffset + count > max) {
/*  453 */       throw new IllegalArgumentException("Invalid range specified, offset: " + srcOffset + ", count: " + count + ", max: " + max);
/*      */     }
/*  455 */     if (indices.length - destOffset < count)
/*  456 */       throw new IllegalArgumentException("not enough room in indices array, has " + indices.length + " shorts, needs " + count); 
/*  457 */     int pos = getIndicesBuffer().position();
/*  458 */     getIndicesBuffer().position(srcOffset);
/*  459 */     getIndicesBuffer().get(indices, destOffset, count);
/*  460 */     getIndicesBuffer().position(pos);
/*      */   }
/*      */ 
/*      */   
/*      */   public int getNumIndices() {
/*  465 */     return this.indices.getNumIndices();
/*      */   }
/*      */ 
/*      */   
/*      */   public int getNumVertices() {
/*  470 */     return this.vertices.getNumVertices();
/*      */   }
/*      */ 
/*      */   
/*      */   public int getMaxVertices() {
/*  475 */     return this.vertices.getNumMaxVertices();
/*      */   }
/*      */ 
/*      */   
/*      */   public int getMaxIndices() {
/*  480 */     return this.indices.getNumMaxIndices();
/*      */   }
/*      */ 
/*      */   
/*      */   public int getVertexSize() {
/*  485 */     return (this.vertices.getAttributes()).vertexSize;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAutoBind(boolean autoBind) {
/*  495 */     this.autoBind = autoBind;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void bind(ShaderProgram shader) {
/*  503 */     bind(shader, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void bind(ShaderProgram shader, int[] locations) {
/*  512 */     this.vertices.bind(shader, locations);
/*  513 */     if (this.instances != null && this.instances.getNumInstances() > 0) this.instances.bind(shader, locations); 
/*  514 */     if (this.indices.getNumIndices() > 0) this.indices.bind();
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void unbind(ShaderProgram shader) {
/*  522 */     unbind(shader, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void unbind(ShaderProgram shader, int[] locations) {
/*  531 */     this.vertices.unbind(shader, locations);
/*  532 */     if (this.instances != null && this.instances.getNumInstances() > 0) this.instances.unbind(shader, locations); 
/*  533 */     if (this.indices.getNumIndices() > 0) this.indices.unbind();
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void render(ShaderProgram shader, int primitiveType) {
/*  556 */     render(shader, primitiveType, 0, (this.indices.getNumMaxIndices() > 0) ? getNumIndices() : getNumVertices(), this.autoBind);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void render(ShaderProgram shader, int primitiveType, int offset, int count) {
/*  583 */     render(shader, primitiveType, offset, count, this.autoBind);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void render(ShaderProgram shader, int primitiveType, int offset, int count, boolean autoBind) {
/*  611 */     if (count == 0)
/*      */       return; 
/*  613 */     if (autoBind) bind(shader);
/*      */     
/*  615 */     if (this.isVertexArray) {
/*  616 */       if (this.indices.getNumIndices() > 0) {
/*  617 */         ShortBuffer buffer = this.indices.getBuffer();
/*  618 */         int oldPosition = buffer.position();
/*  619 */         int oldLimit = buffer.limit();
/*  620 */         buffer.position(offset);
/*  621 */         buffer.limit(offset + count);
/*  622 */         Gdx.gl20.glDrawElements(primitiveType, count, 5123, buffer);
/*  623 */         buffer.position(oldPosition);
/*  624 */         buffer.limit(oldLimit);
/*      */       } else {
/*  626 */         Gdx.gl20.glDrawArrays(primitiveType, offset, count);
/*      */       } 
/*      */     } else {
/*  629 */       int numInstances = 0;
/*  630 */       if (this.isInstanced) numInstances = this.instances.getNumInstances();
/*      */       
/*  632 */       if (this.indices.getNumIndices() > 0) {
/*  633 */         if (count + offset > this.indices.getNumMaxIndices()) {
/*  634 */           throw new GdxRuntimeException("Mesh attempting to access memory outside of the index buffer (count: " + count + ", offset: " + offset + ", max: " + this.indices
/*  635 */               .getNumMaxIndices() + ")");
/*      */         }
/*      */         
/*  638 */         if (this.isInstanced && numInstances > 0) {
/*  639 */           Gdx.gl30.glDrawElementsInstanced(primitiveType, count, 5123, offset * 2, numInstances);
/*      */         } else {
/*  641 */           Gdx.gl20.glDrawElements(primitiveType, count, 5123, offset * 2);
/*      */         }
/*      */       
/*  644 */       } else if (this.isInstanced && numInstances > 0) {
/*  645 */         Gdx.gl30.glDrawArraysInstanced(primitiveType, offset, count, numInstances);
/*      */       } else {
/*  647 */         Gdx.gl20.glDrawArrays(primitiveType, offset, count);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  652 */     if (autoBind) unbind(shader);
/*      */   
/*      */   }
/*      */   
/*      */   public void dispose() {
/*  657 */     if (meshes.get(Gdx.app) != null) ((Array)meshes.get(Gdx.app)).removeValue(this, true); 
/*  658 */     this.vertices.dispose();
/*  659 */     if (this.instances != null) this.instances.dispose(); 
/*  660 */     this.indices.dispose();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public VertexAttribute getVertexAttribute(int usage) {
/*  668 */     VertexAttributes attributes = this.vertices.getAttributes();
/*  669 */     int len = attributes.size();
/*  670 */     for (int i = 0; i < len; i++) {
/*  671 */       if ((attributes.get(i)).usage == usage) return attributes.get(i); 
/*      */     } 
/*  673 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public VertexAttributes getVertexAttributes() {
/*  678 */     return this.vertices.getAttributes();
/*      */   }
/*      */ 
/*      */   
/*      */   public FloatBuffer getVerticesBuffer() {
/*  683 */     return this.vertices.getBuffer();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BoundingBox calculateBoundingBox() {
/*  691 */     BoundingBox bbox = new BoundingBox();
/*  692 */     calculateBoundingBox(bbox);
/*  693 */     return bbox;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void calculateBoundingBox(BoundingBox bbox) {
/*  701 */     int i, numVertices = getNumVertices();
/*  702 */     if (numVertices == 0) throw new GdxRuntimeException("No vertices defined");
/*      */     
/*  704 */     FloatBuffer verts = this.vertices.getBuffer();
/*  705 */     bbox.inf();
/*  706 */     VertexAttribute posAttrib = getVertexAttribute(1);
/*  707 */     int offset = posAttrib.offset / 4;
/*  708 */     int vertexSize = (this.vertices.getAttributes()).vertexSize / 4;
/*  709 */     int idx = offset;
/*      */     
/*  711 */     switch (posAttrib.numComponents) {
/*      */       case 1:
/*  713 */         for (i = 0; i < numVertices; i++) {
/*  714 */           bbox.ext(verts.get(idx), 0.0F, 0.0F);
/*  715 */           idx += vertexSize;
/*      */         } 
/*      */         break;
/*      */       case 2:
/*  719 */         for (i = 0; i < numVertices; i++) {
/*  720 */           bbox.ext(verts.get(idx), verts.get(idx + 1), 0.0F);
/*  721 */           idx += vertexSize;
/*      */         } 
/*      */         break;
/*      */       case 3:
/*  725 */         for (i = 0; i < numVertices; i++) {
/*  726 */           bbox.ext(verts.get(idx), verts.get(idx + 1), verts.get(idx + 2));
/*  727 */           idx += vertexSize;
/*      */         } 
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BoundingBox calculateBoundingBox(BoundingBox out, int offset, int count) {
/*  739 */     return extendBoundingBox(out.inf(), offset, count);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BoundingBox calculateBoundingBox(BoundingBox out, int offset, int count, Matrix4 transform) {
/*  748 */     return extendBoundingBox(out.inf(), offset, count, transform);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BoundingBox extendBoundingBox(BoundingBox out, int offset, int count) {
/*  757 */     return extendBoundingBox(out, offset, count, null);
/*      */   }
/*      */   
/*  760 */   protected Mesh(VertexData vertices, IndexData indices, boolean isVertexArray) { this.tmpV = new Vector3(); this.vertices = vertices; this.indices = indices; this.isVertexArray = isVertexArray; addManagedMesh(Gdx.app, this); } public Mesh(boolean isStatic, int maxVertices, int maxIndices, VertexAttribute... attributes) { this.tmpV = new Vector3(); this.vertices = makeVertexBuffer(isStatic, maxVertices, new VertexAttributes(attributes)); this.indices = (IndexData)new IndexBufferObject(isStatic, maxIndices); this.isVertexArray = false; addManagedMesh(Gdx.app, this); } public Mesh(boolean isStatic, int maxVertices, int maxIndices, VertexAttributes attributes) { this.tmpV = new Vector3(); this.vertices = makeVertexBuffer(isStatic, maxVertices, attributes); this.indices = (IndexData)new IndexBufferObject(isStatic, maxIndices); this.isVertexArray = false; addManagedMesh(Gdx.app, this); } public Mesh(boolean staticVertices, boolean staticIndices, int maxVertices, int maxIndices, VertexAttributes attributes) { this.tmpV = new Vector3(); this.vertices = makeVertexBuffer(staticVertices, maxVertices, attributes); this.indices = (IndexData)new IndexBufferObject(staticIndices, maxIndices); this.isVertexArray = false; addManagedMesh(Gdx.app, this); } public Mesh(VertexDataType type, boolean isStatic, int maxVertices, int maxIndices, VertexAttributes attributes) { this.tmpV = new Vector3(); switch (type) { case VertexBufferObject:
/*      */         this.vertices = (VertexData)new VertexBufferObject(isStatic, maxVertices, attributes); this.indices = (IndexData)new IndexBufferObject(isStatic, maxIndices); this.isVertexArray = false; break;
/*      */       case VertexBufferObjectSubData:
/*      */         this.vertices = (VertexData)new VertexBufferObjectSubData(isStatic, maxVertices, attributes); this.indices = (IndexData)new IndexBufferObjectSubData(isStatic, maxIndices); this.isVertexArray = false; break;
/*      */       case VertexBufferObjectWithVAO:
/*      */         this.vertices = (VertexData)new VertexBufferObjectWithVAO(isStatic, maxVertices, attributes); this.indices = (IndexData)new IndexBufferObjectSubData(isStatic, maxIndices); this.isVertexArray = false; break;
/*      */       default:
/*      */         this.vertices = (VertexData)new VertexArray(maxVertices, attributes); this.indices = (IndexData)new IndexArray(maxIndices); this.isVertexArray = true; break; }
/*  768 */      addManagedMesh(Gdx.app, this); } public BoundingBox extendBoundingBox(BoundingBox out, int offset, int count, Matrix4 transform) { int i, numIndices = getNumIndices();
/*  769 */     int numVertices = getNumVertices();
/*  770 */     int max = (numIndices == 0) ? numVertices : numIndices;
/*  771 */     if (offset < 0 || count < 1 || offset + count > max) {
/*  772 */       throw new GdxRuntimeException("Invalid part specified ( offset=" + offset + ", count=" + count + ", max=" + max + " )");
/*      */     }
/*  774 */     FloatBuffer verts = this.vertices.getBuffer();
/*  775 */     ShortBuffer index = this.indices.getBuffer();
/*  776 */     VertexAttribute posAttrib = getVertexAttribute(1);
/*  777 */     int posoff = posAttrib.offset / 4;
/*  778 */     int vertexSize = (this.vertices.getAttributes()).vertexSize / 4;
/*  779 */     int end = offset + count;
/*      */     
/*  781 */     switch (posAttrib.numComponents) {
/*      */       case 1:
/*  783 */         if (numIndices > 0) {
/*  784 */           for (int j = offset; j < end; j++) {
/*  785 */             int idx = (index.get(j) & 0xFFFF) * vertexSize + posoff;
/*  786 */             this.tmpV.set(verts.get(idx), 0.0F, 0.0F);
/*  787 */             if (transform != null) this.tmpV.mul(transform); 
/*  788 */             out.ext(this.tmpV);
/*      */           }  break;
/*      */         } 
/*  791 */         for (i = offset; i < end; i++) {
/*  792 */           int idx = i * vertexSize + posoff;
/*  793 */           this.tmpV.set(verts.get(idx), 0.0F, 0.0F);
/*  794 */           if (transform != null) this.tmpV.mul(transform); 
/*  795 */           out.ext(this.tmpV);
/*      */         } 
/*      */         break;
/*      */       
/*      */       case 2:
/*  800 */         if (numIndices > 0) {
/*  801 */           for (i = offset; i < end; i++) {
/*  802 */             int idx = (index.get(i) & 0xFFFF) * vertexSize + posoff;
/*  803 */             this.tmpV.set(verts.get(idx), verts.get(idx + 1), 0.0F);
/*  804 */             if (transform != null) this.tmpV.mul(transform); 
/*  805 */             out.ext(this.tmpV);
/*      */           }  break;
/*      */         } 
/*  808 */         for (i = offset; i < end; i++) {
/*  809 */           int idx = i * vertexSize + posoff;
/*  810 */           this.tmpV.set(verts.get(idx), verts.get(idx + 1), 0.0F);
/*  811 */           if (transform != null) this.tmpV.mul(transform); 
/*  812 */           out.ext(this.tmpV);
/*      */         } 
/*      */         break;
/*      */       
/*      */       case 3:
/*  817 */         if (numIndices > 0) {
/*  818 */           for (i = offset; i < end; i++) {
/*  819 */             int idx = (index.get(i) & 0xFFFF) * vertexSize + posoff;
/*  820 */             this.tmpV.set(verts.get(idx), verts.get(idx + 1), verts.get(idx + 2));
/*  821 */             if (transform != null) this.tmpV.mul(transform); 
/*  822 */             out.ext(this.tmpV);
/*      */           }  break;
/*      */         } 
/*  825 */         for (i = offset; i < end; i++) {
/*  826 */           int idx = i * vertexSize + posoff;
/*  827 */           this.tmpV.set(verts.get(idx), verts.get(idx + 1), verts.get(idx + 2));
/*  828 */           if (transform != null) this.tmpV.mul(transform); 
/*  829 */           out.ext(this.tmpV);
/*      */         } 
/*      */         break;
/*      */     } 
/*      */     
/*  834 */     return out; }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float calculateRadiusSquared(float centerX, float centerY, float centerZ, int offset, int count, Matrix4 transform) {
/*  846 */     int i, numIndices = getNumIndices();
/*  847 */     if (offset < 0 || count < 1 || offset + count > numIndices) throw new GdxRuntimeException("Not enough indices");
/*      */     
/*  849 */     FloatBuffer verts = this.vertices.getBuffer();
/*  850 */     ShortBuffer index = this.indices.getBuffer();
/*  851 */     VertexAttribute posAttrib = getVertexAttribute(1);
/*  852 */     int posoff = posAttrib.offset / 4;
/*  853 */     int vertexSize = (this.vertices.getAttributes()).vertexSize / 4;
/*  854 */     int end = offset + count;
/*      */     
/*  856 */     float result = 0.0F;
/*      */     
/*  858 */     switch (posAttrib.numComponents) {
/*      */       case 1:
/*  860 */         for (i = offset; i < end; i++) {
/*  861 */           int idx = (index.get(i) & 0xFFFF) * vertexSize + posoff;
/*  862 */           this.tmpV.set(verts.get(idx), 0.0F, 0.0F);
/*  863 */           if (transform != null) this.tmpV.mul(transform); 
/*  864 */           float r = this.tmpV.sub(centerX, centerY, centerZ).len2();
/*  865 */           if (r > result) result = r; 
/*      */         } 
/*      */         break;
/*      */       case 2:
/*  869 */         for (i = offset; i < end; i++) {
/*  870 */           int idx = (index.get(i) & 0xFFFF) * vertexSize + posoff;
/*  871 */           this.tmpV.set(verts.get(idx), verts.get(idx + 1), 0.0F);
/*  872 */           if (transform != null) this.tmpV.mul(transform); 
/*  873 */           float r = this.tmpV.sub(centerX, centerY, centerZ).len2();
/*  874 */           if (r > result) result = r; 
/*      */         } 
/*      */         break;
/*      */       case 3:
/*  878 */         for (i = offset; i < end; i++) {
/*  879 */           int idx = (index.get(i) & 0xFFFF) * vertexSize + posoff;
/*  880 */           this.tmpV.set(verts.get(idx), verts.get(idx + 1), verts.get(idx + 2));
/*  881 */           if (transform != null) this.tmpV.mul(transform); 
/*  882 */           float r = this.tmpV.sub(centerX, centerY, centerZ).len2();
/*  883 */           if (r > result) result = r; 
/*      */         } 
/*      */         break;
/*      */     } 
/*  887 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float calculateRadius(float centerX, float centerY, float centerZ, int offset, int count, Matrix4 transform) {
/*  899 */     return (float)Math.sqrt(calculateRadiusSquared(centerX, centerY, centerZ, offset, count, transform));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float calculateRadius(Vector3 center, int offset, int count, Matrix4 transform) {
/*  908 */     return calculateRadius(center.x, center.y, center.z, offset, count, transform);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float calculateRadius(float centerX, float centerY, float centerZ, int offset, int count) {
/*  919 */     return calculateRadius(centerX, centerY, centerZ, offset, count, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float calculateRadius(Vector3 center, int offset, int count) {
/*  928 */     return calculateRadius(center.x, center.y, center.z, offset, count, null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float calculateRadius(float centerX, float centerY, float centerZ) {
/*  937 */     return calculateRadius(centerX, centerY, centerZ, 0, getNumIndices(), null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float calculateRadius(Vector3 center) {
/*  944 */     return calculateRadius(center.x, center.y, center.z, 0, getNumIndices(), null);
/*      */   }
/*      */ 
/*      */   
/*      */   public ShortBuffer getIndicesBuffer() {
/*  949 */     return this.indices.getBuffer();
/*      */   }
/*      */   
/*      */   private static void addManagedMesh(Application app, Mesh mesh) {
/*  953 */     Array<Mesh> managedResources = meshes.get(app);
/*  954 */     if (managedResources == null) managedResources = new Array(); 
/*  955 */     managedResources.add(mesh);
/*  956 */     meshes.put(app, managedResources);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static void invalidateAllMeshes(Application app) {
/*  962 */     Array<Mesh> meshesArray = meshes.get(app);
/*  963 */     if (meshesArray == null)
/*  964 */       return;  for (int i = 0; i < meshesArray.size; i++) {
/*  965 */       ((Mesh)meshesArray.get(i)).vertices.invalidate();
/*  966 */       ((Mesh)meshesArray.get(i)).indices.invalidate();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static void clearAllMeshes(Application app) {
/*  972 */     meshes.remove(app);
/*      */   }
/*      */   
/*      */   public static String getManagedStatus() {
/*  976 */     StringBuilder builder = new StringBuilder();
/*  977 */     int i = 0;
/*  978 */     builder.append("Managed meshes/app: { ");
/*  979 */     for (Application app : meshes.keySet()) {
/*  980 */       builder.append(((Array)meshes.get(app)).size);
/*  981 */       builder.append(" ");
/*      */     } 
/*  983 */     builder.append("}");
/*  984 */     return builder.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void scale(float scaleX, float scaleY, float scaleZ) {
/*      */     int i;
/*  994 */     VertexAttribute posAttr = getVertexAttribute(1);
/*  995 */     int offset = posAttr.offset / 4;
/*  996 */     int numComponents = posAttr.numComponents;
/*  997 */     int numVertices = getNumVertices();
/*  998 */     int vertexSize = getVertexSize() / 4;
/*      */     
/* 1000 */     float[] vertices = new float[numVertices * vertexSize];
/* 1001 */     getVertices(vertices);
/*      */     
/* 1003 */     int idx = offset;
/* 1004 */     switch (numComponents) {
/*      */       case 1:
/* 1006 */         for (i = 0; i < numVertices; i++) {
/* 1007 */           vertices[idx] = vertices[idx] * scaleX;
/* 1008 */           idx += vertexSize;
/*      */         } 
/*      */         break;
/*      */       case 2:
/* 1012 */         for (i = 0; i < numVertices; i++) {
/* 1013 */           vertices[idx] = vertices[idx] * scaleX;
/* 1014 */           vertices[idx + 1] = vertices[idx + 1] * scaleY;
/* 1015 */           idx += vertexSize;
/*      */         } 
/*      */         break;
/*      */       case 3:
/* 1019 */         for (i = 0; i < numVertices; i++) {
/* 1020 */           vertices[idx] = vertices[idx] * scaleX;
/* 1021 */           vertices[idx + 1] = vertices[idx + 1] * scaleY;
/* 1022 */           vertices[idx + 2] = vertices[idx + 2] * scaleZ;
/* 1023 */           idx += vertexSize;
/*      */         } 
/*      */         break;
/*      */     } 
/*      */     
/* 1028 */     setVertices(vertices);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void transform(Matrix4 matrix) {
/* 1036 */     transform(matrix, 0, getNumVertices());
/*      */   }
/*      */ 
/*      */   
/*      */   public void transform(Matrix4 matrix, int start, int count) {
/* 1041 */     VertexAttribute posAttr = getVertexAttribute(1);
/* 1042 */     int posOffset = posAttr.offset / 4;
/* 1043 */     int stride = getVertexSize() / 4;
/* 1044 */     int numComponents = posAttr.numComponents;
/* 1045 */     int numVertices = getNumVertices();
/*      */     
/* 1047 */     float[] vertices = new float[count * stride];
/* 1048 */     getVertices(start * stride, count * stride, vertices);
/*      */     
/* 1050 */     transform(matrix, vertices, stride, posOffset, numComponents, 0, count);
/*      */     
/* 1052 */     updateVertices(start * stride, vertices);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void transform(Matrix4 matrix, float[] vertices, int vertexSize, int offset, int dimensions, int start, int count) {
/*      */     int i;
/* 1066 */     if (offset < 0 || dimensions < 1 || offset + dimensions > vertexSize) throw new IndexOutOfBoundsException(); 
/* 1067 */     if (start < 0 || count < 1 || (start + count) * vertexSize > vertices.length) {
/* 1068 */       throw new IndexOutOfBoundsException("start = " + start + ", count = " + count + ", vertexSize = " + vertexSize + ", length = " + vertices.length);
/*      */     }
/*      */     
/* 1071 */     Vector3 tmp = new Vector3();
/*      */     
/* 1073 */     int idx = offset + start * vertexSize;
/* 1074 */     switch (dimensions) {
/*      */       case 1:
/* 1076 */         for (i = 0; i < count; i++) {
/* 1077 */           tmp.set(vertices[idx], 0.0F, 0.0F).mul(matrix);
/* 1078 */           vertices[idx] = tmp.x;
/* 1079 */           idx += vertexSize;
/*      */         } 
/*      */         break;
/*      */       case 2:
/* 1083 */         for (i = 0; i < count; i++) {
/* 1084 */           tmp.set(vertices[idx], vertices[idx + 1], 0.0F).mul(matrix);
/* 1085 */           vertices[idx] = tmp.x;
/* 1086 */           vertices[idx + 1] = tmp.y;
/* 1087 */           idx += vertexSize;
/*      */         } 
/*      */         break;
/*      */       case 3:
/* 1091 */         for (i = 0; i < count; i++) {
/* 1092 */           tmp.set(vertices[idx], vertices[idx + 1], vertices[idx + 2]).mul(matrix);
/* 1093 */           vertices[idx] = tmp.x;
/* 1094 */           vertices[idx + 1] = tmp.y;
/* 1095 */           vertices[idx + 2] = tmp.z;
/* 1096 */           idx += vertexSize;
/*      */         } 
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void transformUV(Matrix3 matrix) {
/* 1107 */     transformUV(matrix, 0, getNumVertices());
/*      */   }
/*      */ 
/*      */   
/*      */   protected void transformUV(Matrix3 matrix, int start, int count) {
/* 1112 */     VertexAttribute posAttr = getVertexAttribute(16);
/* 1113 */     int offset = posAttr.offset / 4;
/* 1114 */     int vertexSize = getVertexSize() / 4;
/* 1115 */     int numVertices = getNumVertices();
/*      */     
/* 1117 */     float[] vertices = new float[numVertices * vertexSize];
/*      */     
/* 1119 */     getVertices(0, vertices.length, vertices);
/* 1120 */     transformUV(matrix, vertices, vertexSize, offset, start, count);
/* 1121 */     setVertices(vertices, 0, vertices.length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void transformUV(Matrix3 matrix, float[] vertices, int vertexSize, int offset, int start, int count) {
/* 1133 */     if (start < 0 || count < 1 || (start + count) * vertexSize > vertices.length) {
/* 1134 */       throw new IndexOutOfBoundsException("start = " + start + ", count = " + count + ", vertexSize = " + vertexSize + ", length = " + vertices.length);
/*      */     }
/*      */     
/* 1137 */     Vector2 tmp = new Vector2();
/*      */     
/* 1139 */     int idx = offset + start * vertexSize;
/* 1140 */     for (int i = 0; i < count; i++) {
/* 1141 */       tmp.set(vertices[idx], vertices[idx + 1]).mul(matrix);
/* 1142 */       vertices[idx] = tmp.x;
/* 1143 */       vertices[idx + 1] = tmp.y;
/* 1144 */       idx += vertexSize;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh copy(boolean isStatic, boolean removeDuplicates, int[] usage) {
/*      */     Mesh result;
/* 1157 */     int vertexSize = getVertexSize() / 4;
/* 1158 */     int numVertices = getNumVertices();
/* 1159 */     float[] vertices = new float[numVertices * vertexSize];
/* 1160 */     getVertices(0, vertices.length, vertices);
/* 1161 */     short[] checks = null;
/* 1162 */     VertexAttribute[] attrs = null;
/* 1163 */     int newVertexSize = 0;
/* 1164 */     if (usage != null) {
/* 1165 */       int size = 0;
/* 1166 */       int as = 0;
/* 1167 */       for (int i = 0; i < usage.length; i++) {
/* 1168 */         if (getVertexAttribute(usage[i]) != null) {
/* 1169 */           size += (getVertexAttribute(usage[i])).numComponents;
/* 1170 */           as++;
/*      */         } 
/* 1172 */       }  if (size > 0) {
/* 1173 */         attrs = new VertexAttribute[as];
/* 1174 */         checks = new short[size];
/* 1175 */         int idx = -1;
/* 1176 */         int ai = -1;
/* 1177 */         for (int j = 0; j < usage.length; j++) {
/* 1178 */           VertexAttribute a = getVertexAttribute(usage[j]);
/* 1179 */           if (a != null) {
/* 1180 */             for (int k = 0; k < a.numComponents; k++)
/* 1181 */               checks[++idx] = (short)(a.offset + k); 
/* 1182 */             attrs[++ai] = a.copy();
/* 1183 */             newVertexSize += a.numComponents;
/*      */           } 
/*      */         } 
/*      */       } 
/* 1187 */     }  if (checks == null) {
/* 1188 */       checks = new short[vertexSize]; short i;
/* 1189 */       for (i = 0; i < vertexSize; i = (short)(i + 1))
/* 1190 */         checks[i] = i; 
/* 1191 */       newVertexSize = vertexSize;
/*      */     } 
/*      */     
/* 1194 */     int numIndices = getNumIndices();
/* 1195 */     short[] indices = null;
/* 1196 */     if (numIndices > 0) {
/* 1197 */       indices = new short[numIndices];
/* 1198 */       getIndices(indices);
/* 1199 */       if (removeDuplicates || newVertexSize != vertexSize) {
/* 1200 */         float[] tmp = new float[vertices.length];
/* 1201 */         int size = 0;
/* 1202 */         for (int i = 0; i < numIndices; i++) {
/* 1203 */           int idx1 = indices[i] * vertexSize;
/* 1204 */           short newIndex = -1;
/* 1205 */           if (removeDuplicates) {
/* 1206 */             short j; for (j = 0; j < size && newIndex < 0; j = (short)(j + 1)) {
/* 1207 */               int idx2 = j * newVertexSize;
/* 1208 */               boolean found = true;
/* 1209 */               for (int k = 0; k < checks.length && found; k++) {
/* 1210 */                 if (tmp[idx2 + k] != vertices[idx1 + checks[k]]) found = false; 
/*      */               } 
/* 1212 */               if (found) newIndex = j; 
/*      */             } 
/*      */           } 
/* 1215 */           if (newIndex > 0) {
/* 1216 */             indices[i] = newIndex;
/*      */           } else {
/* 1218 */             int idx = size * newVertexSize;
/* 1219 */             for (int j = 0; j < checks.length; j++)
/* 1220 */               tmp[idx + j] = vertices[idx1 + checks[j]]; 
/* 1221 */             indices[i] = (short)size;
/* 1222 */             size++;
/*      */           } 
/*      */         } 
/* 1225 */         vertices = tmp;
/* 1226 */         numVertices = size;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1231 */     if (attrs == null) {
/* 1232 */       result = new Mesh(isStatic, numVertices, (indices == null) ? 0 : indices.length, getVertexAttributes());
/*      */     } else {
/* 1234 */       result = new Mesh(isStatic, numVertices, (indices == null) ? 0 : indices.length, attrs);
/* 1235 */     }  result.setVertices(vertices, 0, numVertices * newVertexSize);
/* 1236 */     if (indices != null) result.setIndices(indices); 
/* 1237 */     return result;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh copy(boolean isStatic) {
/* 1244 */     return copy(isStatic, false, null);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\Mesh.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */