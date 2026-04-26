/*      */ package com.badlogic.gdx.graphics.g3d.utils;
/*      */ 
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.Mesh;
/*      */ import com.badlogic.gdx.graphics.VertexAttribute;
/*      */ import com.badlogic.gdx.graphics.VertexAttributes;
/*      */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*      */ import com.badlogic.gdx.graphics.g3d.model.MeshPart;
/*      */ import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.ArrowShapeBuilder;
/*      */ import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.BoxShapeBuilder;
/*      */ import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.CapsuleShapeBuilder;
/*      */ import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.ConeShapeBuilder;
/*      */ import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.CylinderShapeBuilder;
/*      */ import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.EllipseShapeBuilder;
/*      */ import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.PatchShapeBuilder;
/*      */ import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.SphereShapeBuilder;
/*      */ import com.badlogic.gdx.math.MathUtils;
/*      */ import com.badlogic.gdx.math.Matrix3;
/*      */ import com.badlogic.gdx.math.Matrix4;
/*      */ import com.badlogic.gdx.math.Vector2;
/*      */ import com.badlogic.gdx.math.Vector3;
/*      */ import com.badlogic.gdx.math.collision.BoundingBox;
/*      */ import com.badlogic.gdx.utils.Array;
/*      */ import com.badlogic.gdx.utils.FloatArray;
/*      */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*      */ import com.badlogic.gdx.utils.IntIntMap;
/*      */ import com.badlogic.gdx.utils.ShortArray;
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
/*      */ public class MeshBuilder
/*      */   implements MeshPartBuilder
/*      */ {
/*      */   public static final int MAX_VERTICES = 65536;
/*      */   public static final int MAX_INDEX = 65535;
/*   59 */   private static final ShortArray tmpIndices = new ShortArray();
/*   60 */   private static final FloatArray tmpVertices = new FloatArray();
/*      */   
/*   62 */   private final MeshPartBuilder.VertexInfo vertTmp1 = new MeshPartBuilder.VertexInfo();
/*   63 */   private final MeshPartBuilder.VertexInfo vertTmp2 = new MeshPartBuilder.VertexInfo();
/*   64 */   private final MeshPartBuilder.VertexInfo vertTmp3 = new MeshPartBuilder.VertexInfo();
/*   65 */   private final MeshPartBuilder.VertexInfo vertTmp4 = new MeshPartBuilder.VertexInfo();
/*      */   
/*   67 */   private final Color tempC1 = new Color();
/*      */ 
/*      */   
/*      */   private VertexAttributes attributes;
/*      */   
/*   72 */   private FloatArray vertices = new FloatArray();
/*      */   
/*   74 */   private ShortArray indices = new ShortArray();
/*      */   
/*      */   private int stride;
/*      */   
/*      */   private int vindex;
/*      */   
/*      */   private int istart;
/*      */   
/*      */   private int posOffset;
/*      */   
/*      */   private int posSize;
/*      */   
/*      */   private int norOffset;
/*      */   
/*      */   private int biNorOffset;
/*      */   
/*      */   private int tangentOffset;
/*      */   
/*      */   private int colOffset;
/*      */   
/*      */   private int colSize;
/*      */   
/*      */   private int cpOffset;
/*      */   
/*      */   private int uvOffset;
/*      */   
/*      */   private MeshPart part;
/*      */   
/*  102 */   private Array<MeshPart> parts = new Array();
/*      */   
/*  104 */   private final Color color = new Color(Color.WHITE);
/*      */   
/*      */   private boolean hasColor = false;
/*      */   
/*      */   private int primitiveType;
/*  109 */   private float uOffset = 0.0F; private float uScale = 1.0F; private float vOffset = 0.0F; private float vScale = 1.0F;
/*      */   
/*      */   private boolean hasUVTransform = false;
/*      */   private float[] vertex;
/*      */   private boolean vertexTransformationEnabled = false;
/*  114 */   private final Matrix4 positionTransform = new Matrix4();
/*  115 */   private final Matrix3 normalTransform = new Matrix3();
/*  116 */   private final BoundingBox bounds = new BoundingBox();
/*      */ 
/*      */ 
/*      */   
/*      */   public static VertexAttributes createAttributes(long usage) {
/*  121 */     Array<VertexAttribute> attrs = new Array();
/*  122 */     if ((usage & 0x1L) == 1L)
/*  123 */       attrs.add(new VertexAttribute(1, 3, "a_position")); 
/*  124 */     if ((usage & 0x2L) == 2L)
/*  125 */       attrs.add(new VertexAttribute(2, 4, "a_color")); 
/*  126 */     if ((usage & 0x4L) == 4L)
/*  127 */       attrs.add(new VertexAttribute(4, 4, "a_color")); 
/*  128 */     if ((usage & 0x8L) == 8L)
/*  129 */       attrs.add(new VertexAttribute(8, 3, "a_normal")); 
/*  130 */     if ((usage & 0x10L) == 16L)
/*  131 */       attrs.add(new VertexAttribute(16, 2, "a_texCoord0")); 
/*  132 */     VertexAttribute[] attributes = new VertexAttribute[attrs.size];
/*  133 */     for (int i = 0; i < attributes.length; i++)
/*  134 */       attributes[i] = (VertexAttribute)attrs.get(i); 
/*  135 */     return new VertexAttributes(attributes);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void begin(long attributes) {
/*  142 */     begin(createAttributes(attributes), -1);
/*      */   }
/*      */ 
/*      */   
/*      */   public void begin(VertexAttributes attributes) {
/*  147 */     begin(attributes, -1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void begin(long attributes, int primitiveType) {
/*  154 */     begin(createAttributes(attributes), primitiveType);
/*      */   }
/*      */ 
/*      */   
/*      */   public void begin(VertexAttributes attributes, int primitiveType) {
/*  159 */     if (this.attributes != null) throw new RuntimeException("Call end() first"); 
/*  160 */     this.attributes = attributes;
/*  161 */     this.vertices.clear();
/*  162 */     this.indices.clear();
/*  163 */     this.parts.clear();
/*  164 */     this.vindex = 0;
/*  165 */     this.lastIndex = -1;
/*  166 */     this.istart = 0;
/*  167 */     this.part = null;
/*  168 */     this.stride = attributes.vertexSize / 4;
/*  169 */     if (this.vertex == null || this.vertex.length < this.stride) this.vertex = new float[this.stride]; 
/*  170 */     VertexAttribute a = attributes.findByUsage(1);
/*  171 */     if (a == null) throw new GdxRuntimeException("Cannot build mesh without position attribute"); 
/*  172 */     this.posOffset = a.offset / 4;
/*  173 */     this.posSize = a.numComponents;
/*  174 */     a = attributes.findByUsage(8);
/*  175 */     this.norOffset = (a == null) ? -1 : (a.offset / 4);
/*  176 */     a = attributes.findByUsage(256);
/*  177 */     this.biNorOffset = (a == null) ? -1 : (a.offset / 4);
/*  178 */     a = attributes.findByUsage(128);
/*  179 */     this.tangentOffset = (a == null) ? -1 : (a.offset / 4);
/*  180 */     a = attributes.findByUsage(2);
/*  181 */     this.colOffset = (a == null) ? -1 : (a.offset / 4);
/*  182 */     this.colSize = (a == null) ? 0 : a.numComponents;
/*  183 */     a = attributes.findByUsage(4);
/*  184 */     this.cpOffset = (a == null) ? -1 : (a.offset / 4);
/*  185 */     a = attributes.findByUsage(16);
/*  186 */     this.uvOffset = (a == null) ? -1 : (a.offset / 4);
/*  187 */     setColor(null);
/*  188 */     setVertexTransform(null);
/*  189 */     setUVRange(null);
/*  190 */     this.primitiveType = primitiveType;
/*  191 */     this.bounds.inf();
/*      */   }
/*      */   
/*      */   private void endpart() {
/*  195 */     if (this.part != null) {
/*  196 */       this.bounds.getCenter(this.part.center);
/*  197 */       this.bounds.getDimensions(this.part.halfExtents).scl(0.5F);
/*  198 */       this.part.radius = this.part.halfExtents.len();
/*  199 */       this.bounds.inf();
/*  200 */       this.part.offset = this.istart;
/*  201 */       this.part.size = this.indices.size - this.istart;
/*  202 */       this.istart = this.indices.size;
/*  203 */       this.part = null;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public MeshPart part(String id, int primitiveType) {
/*  211 */     return part(id, primitiveType, new MeshPart());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public MeshPart part(String id, int primitiveType, MeshPart meshPart) {
/*  220 */     if (this.attributes == null) throw new RuntimeException("Call begin() first"); 
/*  221 */     endpart();
/*      */     
/*  223 */     this.part = meshPart;
/*  224 */     this.part.id = id;
/*  225 */     this.primitiveType = this.part.primitiveType = primitiveType;
/*  226 */     this.parts.add(this.part);
/*      */     
/*  228 */     setColor(null);
/*  229 */     setVertexTransform(null);
/*  230 */     setUVRange(null);
/*      */     
/*  232 */     return this.part;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Mesh end(Mesh mesh) {
/*  239 */     endpart();
/*      */     
/*  241 */     if (this.attributes == null) throw new GdxRuntimeException("Call begin() first"); 
/*  242 */     if (!this.attributes.equals(mesh.getVertexAttributes())) throw new GdxRuntimeException("Mesh attributes don't match"); 
/*  243 */     if (mesh.getMaxVertices() * this.stride < this.vertices.size) {
/*  244 */       throw new GdxRuntimeException("Mesh can't hold enough vertices: " + mesh.getMaxVertices() + " * " + this.stride + " < " + this.vertices.size);
/*      */     }
/*  246 */     if (mesh.getMaxIndices() < this.indices.size) {
/*  247 */       throw new GdxRuntimeException("Mesh can't hold enough indices: " + mesh.getMaxIndices() + " < " + this.indices.size);
/*      */     }
/*  249 */     mesh.setVertices(this.vertices.items, 0, this.vertices.size);
/*  250 */     mesh.setIndices(this.indices.items, 0, this.indices.size);
/*      */     
/*  252 */     for (Array.ArrayIterator<MeshPart> arrayIterator = this.parts.iterator(); arrayIterator.hasNext(); ) { MeshPart p = arrayIterator.next();
/*  253 */       p.mesh = mesh; }
/*  254 */      this.parts.clear();
/*      */     
/*  256 */     this.attributes = null;
/*  257 */     this.vertices.clear();
/*  258 */     this.indices.clear();
/*      */     
/*  260 */     return mesh;
/*      */   }
/*      */ 
/*      */   
/*      */   public Mesh end() {
/*  265 */     return end(new Mesh(true, this.vertices.size / this.stride, this.indices.size, this.attributes));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void clear() {
/*  272 */     this.vertices.clear();
/*  273 */     this.indices.clear();
/*  274 */     this.parts.clear();
/*  275 */     this.vindex = 0;
/*  276 */     this.lastIndex = -1;
/*  277 */     this.istart = 0;
/*  278 */     this.part = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getFloatsPerVertex() {
/*  283 */     return this.stride;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getNumVertices() {
/*  288 */     return this.vertices.size / this.stride;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getVertices(float[] out, int destOffset) {
/*  296 */     if (this.attributes == null) throw new GdxRuntimeException("Must be called in between #begin and #end"); 
/*  297 */     if (destOffset < 0 || destOffset > out.length - this.vertices.size)
/*  298 */       throw new GdxRuntimeException("Array too small or offset out of range"); 
/*  299 */     System.arraycopy(this.vertices.items, 0, out, destOffset, this.vertices.size);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected float[] getVertices() {
/*  306 */     return this.vertices.items;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getNumIndices() {
/*  311 */     return this.indices.size;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void getIndices(short[] out, int destOffset) {
/*  319 */     if (this.attributes == null) throw new GdxRuntimeException("Must be called in between #begin and #end"); 
/*  320 */     if (destOffset < 0 || destOffset > out.length - this.indices.size)
/*  321 */       throw new GdxRuntimeException("Array too small or offset out of range"); 
/*  322 */     System.arraycopy(this.indices.items, 0, out, destOffset, this.indices.size);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected short[] getIndices() {
/*  329 */     return this.indices.items;
/*      */   }
/*      */ 
/*      */   
/*      */   public VertexAttributes getAttributes() {
/*  334 */     return this.attributes;
/*      */   }
/*      */ 
/*      */   
/*      */   public MeshPart getMeshPart() {
/*  339 */     return this.part;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getPrimitiveType() {
/*  344 */     return this.primitiveType;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setColor(float r, float g, float b, float a) {
/*  349 */     this.color.set(r, g, b, a);
/*  350 */     this.hasColor = !this.color.equals(Color.WHITE);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setColor(Color color) {
/*  355 */     this.color.set(!(this.hasColor = (color != null)) ? Color.WHITE : color);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setUVRange(float u1, float v1, float u2, float v2) {
/*  360 */     this.uOffset = u1;
/*  361 */     this.vOffset = v1;
/*  362 */     this.uScale = u2 - u1;
/*  363 */     this.vScale = v2 - v1;
/*  364 */     this.hasUVTransform = (!MathUtils.isZero(u1) || !MathUtils.isZero(v1) || !MathUtils.isEqual(u2, 1.0F) || !MathUtils.isEqual(v2, 1.0F));
/*      */   }
/*      */ 
/*      */   
/*      */   public void setUVRange(TextureRegion region) {
/*  369 */     if (region == null) {
/*  370 */       this.hasUVTransform = false;
/*  371 */       this.uOffset = this.vOffset = 0.0F;
/*  372 */       this.uScale = this.vScale = 1.0F;
/*      */     } else {
/*  374 */       this.hasUVTransform = true;
/*  375 */       setUVRange(region.getU(), region.getV(), region.getU2(), region.getV2());
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix4 getVertexTransform(Matrix4 out) {
/*  381 */     return out.set(this.positionTransform);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVertexTransform(Matrix4 transform) {
/*  386 */     this.vertexTransformationEnabled = (transform != null);
/*  387 */     if (this.vertexTransformationEnabled) {
/*  388 */       this.positionTransform.set(transform);
/*  389 */       this.normalTransform.set(transform).inv().transpose();
/*      */     } else {
/*  391 */       this.positionTransform.idt();
/*  392 */       this.normalTransform.idt();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isVertexTransformationEnabled() {
/*  398 */     return this.vertexTransformationEnabled;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVertexTransformationEnabled(boolean enabled) {
/*  403 */     this.vertexTransformationEnabled = enabled;
/*      */   }
/*      */ 
/*      */   
/*      */   public void ensureVertices(int numVertices) {
/*  408 */     this.vertices.ensureCapacity(this.stride * numVertices);
/*      */   }
/*      */ 
/*      */   
/*      */   public void ensureIndices(int numIndices) {
/*  413 */     this.indices.ensureCapacity(numIndices);
/*      */   }
/*      */ 
/*      */   
/*      */   public void ensureCapacity(int numVertices, int numIndices) {
/*  418 */     ensureVertices(numVertices);
/*  419 */     ensureIndices(numIndices);
/*      */   }
/*      */ 
/*      */   
/*      */   public void ensureTriangleIndices(int numTriangles) {
/*  424 */     if (this.primitiveType == 1) {
/*  425 */       ensureIndices(6 * numTriangles);
/*  426 */     } else if (this.primitiveType == 4 || this.primitiveType == 0) {
/*  427 */       ensureIndices(3 * numTriangles);
/*      */     } else {
/*  429 */       throw new GdxRuntimeException("Incorrect primtive type");
/*      */     } 
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public void ensureTriangles(int numVertices, int numTriangles) {
/*  435 */     ensureVertices(numVertices);
/*  436 */     ensureTriangleIndices(numTriangles);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void ensureTriangles(int numTriangles) {
/*  442 */     ensureVertices(3 * numTriangles);
/*  443 */     ensureTriangleIndices(numTriangles);
/*      */   }
/*      */ 
/*      */   
/*      */   public void ensureRectangleIndices(int numRectangles) {
/*  448 */     if (this.primitiveType == 0) {
/*  449 */       ensureIndices(4 * numRectangles);
/*  450 */     } else if (this.primitiveType == 1) {
/*  451 */       ensureIndices(8 * numRectangles);
/*      */     } else {
/*      */       
/*  454 */       ensureIndices(6 * numRectangles);
/*      */     } 
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public void ensureRectangles(int numVertices, int numRectangles) {
/*  460 */     ensureVertices(numVertices);
/*  461 */     ensureRectangleIndices(numRectangles);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void ensureRectangles(int numRectangles) {
/*  467 */     ensureVertices(4 * numRectangles);
/*  468 */     ensureRectangleIndices(numRectangles);
/*      */   }
/*      */   
/*  471 */   private int lastIndex = -1;
/*      */ 
/*      */   
/*      */   public short lastIndex() {
/*  475 */     return (short)this.lastIndex;
/*      */   }
/*      */   
/*  478 */   private static final Vector3 vTmp = new Vector3();
/*      */   
/*      */   private static final void transformPosition(float[] values, int offset, int size, Matrix4 transform) {
/*  481 */     if (size > 2) {
/*  482 */       vTmp.set(values[offset], values[offset + 1], values[offset + 2]).mul(transform);
/*  483 */       values[offset] = vTmp.x;
/*  484 */       values[offset + 1] = vTmp.y;
/*  485 */       values[offset + 2] = vTmp.z;
/*  486 */     } else if (size > 1) {
/*  487 */       vTmp.set(values[offset], values[offset + 1], 0.0F).mul(transform);
/*  488 */       values[offset] = vTmp.x;
/*  489 */       values[offset + 1] = vTmp.y;
/*      */     } else {
/*  491 */       values[offset] = (vTmp.set(values[offset], 0.0F, 0.0F).mul(transform)).x;
/*      */     } 
/*      */   }
/*      */   private static final void transformNormal(float[] values, int offset, int size, Matrix3 transform) {
/*  495 */     if (size > 2) {
/*  496 */       vTmp.set(values[offset], values[offset + 1], values[offset + 2]).mul(transform).nor();
/*  497 */       values[offset] = vTmp.x;
/*  498 */       values[offset + 1] = vTmp.y;
/*  499 */       values[offset + 2] = vTmp.z;
/*  500 */     } else if (size > 1) {
/*  501 */       vTmp.set(values[offset], values[offset + 1], 0.0F).mul(transform).nor();
/*  502 */       values[offset] = vTmp.x;
/*  503 */       values[offset + 1] = vTmp.y;
/*      */     } else {
/*  505 */       values[offset] = (vTmp.set(values[offset], 0.0F, 0.0F).mul(transform).nor()).x;
/*      */     } 
/*      */   }
/*      */   private final void addVertex(float[] values, int offset) {
/*  509 */     int o = this.vertices.size;
/*  510 */     this.vertices.addAll(values, offset, this.stride);
/*  511 */     this.lastIndex = this.vindex++;
/*      */     
/*  513 */     if (this.vertexTransformationEnabled) {
/*  514 */       transformPosition(this.vertices.items, o + this.posOffset, this.posSize, this.positionTransform);
/*  515 */       if (this.norOffset >= 0) transformNormal(this.vertices.items, o + this.norOffset, 3, this.normalTransform); 
/*  516 */       if (this.biNorOffset >= 0) transformNormal(this.vertices.items, o + this.biNorOffset, 3, this.normalTransform); 
/*  517 */       if (this.tangentOffset >= 0) transformNormal(this.vertices.items, o + this.tangentOffset, 3, this.normalTransform);
/*      */     
/*      */     } 
/*  520 */     float x = this.vertices.items[o + this.posOffset];
/*  521 */     float y = (this.posSize > 1) ? this.vertices.items[o + this.posOffset + 1] : 0.0F;
/*  522 */     float z = (this.posSize > 2) ? this.vertices.items[o + this.posOffset + 2] : 0.0F;
/*  523 */     this.bounds.ext(x, y, z);
/*      */     
/*  525 */     if (this.hasColor) {
/*  526 */       if (this.colOffset >= 0) {
/*  527 */         this.vertices.items[o + this.colOffset] = this.vertices.items[o + this.colOffset] * this.color.r;
/*  528 */         this.vertices.items[o + this.colOffset + 1] = this.vertices.items[o + this.colOffset + 1] * this.color.g;
/*  529 */         this.vertices.items[o + this.colOffset + 2] = this.vertices.items[o + this.colOffset + 2] * this.color.b;
/*  530 */         if (this.colSize > 3) this.vertices.items[o + this.colOffset + 3] = this.vertices.items[o + this.colOffset + 3] * this.color.a; 
/*  531 */       } else if (this.cpOffset >= 0) {
/*  532 */         Color.abgr8888ToColor(this.tempC1, this.vertices.items[o + this.cpOffset]);
/*  533 */         this.vertices.items[o + this.cpOffset] = this.tempC1.mul(this.color).toFloatBits();
/*      */       } 
/*      */     }
/*      */     
/*  537 */     if (this.hasUVTransform && this.uvOffset >= 0) {
/*  538 */       this.vertices.items[o + this.uvOffset] = this.uOffset + this.uScale * this.vertices.items[o + this.uvOffset];
/*  539 */       this.vertices.items[o + this.uvOffset + 1] = this.vOffset + this.vScale * this.vertices.items[o + this.uvOffset + 1];
/*      */     } 
/*      */   }
/*      */   
/*  543 */   private final Vector3 tmpNormal = new Vector3();
/*      */ 
/*      */   
/*      */   public short vertex(Vector3 pos, Vector3 nor, Color col, Vector2 uv) {
/*  547 */     if (this.vindex > 65535) throw new GdxRuntimeException("Too many vertices used");
/*      */     
/*  549 */     this.vertex[this.posOffset] = pos.x;
/*  550 */     if (this.posSize > 1) this.vertex[this.posOffset + 1] = pos.y; 
/*  551 */     if (this.posSize > 2) this.vertex[this.posOffset + 2] = pos.z;
/*      */     
/*  553 */     if (this.norOffset >= 0) {
/*  554 */       if (nor == null) nor = this.tmpNormal.set(pos).nor(); 
/*  555 */       this.vertex[this.norOffset] = nor.x;
/*  556 */       this.vertex[this.norOffset + 1] = nor.y;
/*  557 */       this.vertex[this.norOffset + 2] = nor.z;
/*      */     } 
/*      */     
/*  560 */     if (this.colOffset >= 0) {
/*  561 */       if (col == null) col = Color.WHITE; 
/*  562 */       this.vertex[this.colOffset] = col.r;
/*  563 */       this.vertex[this.colOffset + 1] = col.g;
/*  564 */       this.vertex[this.colOffset + 2] = col.b;
/*  565 */       if (this.colSize > 3) this.vertex[this.colOffset + 3] = col.a; 
/*  566 */     } else if (this.cpOffset > 0) {
/*  567 */       if (col == null) col = Color.WHITE; 
/*  568 */       this.vertex[this.cpOffset] = col.toFloatBits();
/*      */     } 
/*      */     
/*  571 */     if (uv != null && this.uvOffset >= 0) {
/*  572 */       this.vertex[this.uvOffset] = uv.x;
/*  573 */       this.vertex[this.uvOffset + 1] = uv.y;
/*      */     } 
/*      */     
/*  576 */     addVertex(this.vertex, 0);
/*  577 */     return (short)this.lastIndex;
/*      */   }
/*      */ 
/*      */   
/*      */   public short vertex(float... values) {
/*  582 */     int n = values.length - this.stride;
/*  583 */     for (int i = 0; i <= n; i += this.stride)
/*  584 */       addVertex(values, i); 
/*  585 */     return (short)this.lastIndex;
/*      */   }
/*      */ 
/*      */   
/*      */   public short vertex(MeshPartBuilder.VertexInfo info) {
/*  590 */     return vertex(info.hasPosition ? info.position : null, info.hasNormal ? info.normal : null, info.hasColor ? info.color : null, info.hasUV ? info.uv : null);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void index(short value) {
/*  596 */     this.indices.add(value);
/*      */   }
/*      */ 
/*      */   
/*      */   public void index(short value1, short value2) {
/*  601 */     ensureIndices(2);
/*  602 */     this.indices.add(value1);
/*  603 */     this.indices.add(value2);
/*      */   }
/*      */ 
/*      */   
/*      */   public void index(short value1, short value2, short value3) {
/*  608 */     ensureIndices(3);
/*  609 */     this.indices.add(value1);
/*  610 */     this.indices.add(value2);
/*  611 */     this.indices.add(value3);
/*      */   }
/*      */ 
/*      */   
/*      */   public void index(short value1, short value2, short value3, short value4) {
/*  616 */     ensureIndices(4);
/*  617 */     this.indices.add(value1);
/*  618 */     this.indices.add(value2);
/*  619 */     this.indices.add(value3);
/*  620 */     this.indices.add(value4);
/*      */   }
/*      */ 
/*      */   
/*      */   public void index(short value1, short value2, short value3, short value4, short value5, short value6) {
/*  625 */     ensureIndices(6);
/*  626 */     this.indices.add(value1);
/*  627 */     this.indices.add(value2);
/*  628 */     this.indices.add(value3);
/*  629 */     this.indices.add(value4);
/*  630 */     this.indices.add(value5);
/*  631 */     this.indices.add(value6);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void index(short value1, short value2, short value3, short value4, short value5, short value6, short value7, short value8) {
/*  637 */     ensureIndices(8);
/*  638 */     this.indices.add(value1);
/*  639 */     this.indices.add(value2);
/*  640 */     this.indices.add(value3);
/*  641 */     this.indices.add(value4);
/*  642 */     this.indices.add(value5);
/*  643 */     this.indices.add(value6);
/*  644 */     this.indices.add(value7);
/*  645 */     this.indices.add(value8);
/*      */   }
/*      */ 
/*      */   
/*      */   public void line(short index1, short index2) {
/*  650 */     if (this.primitiveType != 1) throw new GdxRuntimeException("Incorrect primitive type"); 
/*  651 */     index(index1, index2);
/*      */   }
/*      */ 
/*      */   
/*      */   public void line(MeshPartBuilder.VertexInfo p1, MeshPartBuilder.VertexInfo p2) {
/*  656 */     ensureVertices(2);
/*  657 */     line(vertex(p1), vertex(p2));
/*      */   }
/*      */ 
/*      */   
/*      */   public void line(Vector3 p1, Vector3 p2) {
/*  662 */     line(this.vertTmp1.set(p1, null, null, null), this.vertTmp2.set(p2, null, null, null));
/*      */   }
/*      */ 
/*      */   
/*      */   public void line(float x1, float y1, float z1, float x2, float y2, float z2) {
/*  667 */     line(this.vertTmp1.set(null, null, null, null).setPos(x1, y1, z1), this.vertTmp2.set(null, null, null, null).setPos(x2, y2, z2));
/*      */   }
/*      */ 
/*      */   
/*      */   public void line(Vector3 p1, Color c1, Vector3 p2, Color c2) {
/*  672 */     line(this.vertTmp1.set(p1, null, c1, null), this.vertTmp2.set(p2, null, c2, null));
/*      */   }
/*      */ 
/*      */   
/*      */   public void triangle(short index1, short index2, short index3) {
/*  677 */     if (this.primitiveType == 4 || this.primitiveType == 0) {
/*  678 */       index(index1, index2, index3);
/*  679 */     } else if (this.primitiveType == 1) {
/*  680 */       index(index1, index2, index2, index3, index3, index1);
/*      */     } else {
/*  682 */       throw new GdxRuntimeException("Incorrect primitive type");
/*      */     } 
/*      */   }
/*      */   
/*      */   public void triangle(MeshPartBuilder.VertexInfo p1, MeshPartBuilder.VertexInfo p2, MeshPartBuilder.VertexInfo p3) {
/*  687 */     ensureVertices(3);
/*  688 */     triangle(vertex(p1), vertex(p2), vertex(p3));
/*      */   }
/*      */ 
/*      */   
/*      */   public void triangle(Vector3 p1, Vector3 p2, Vector3 p3) {
/*  693 */     triangle(this.vertTmp1.set(p1, null, null, null), this.vertTmp2.set(p2, null, null, null), this.vertTmp3.set(p3, null, null, null));
/*      */   }
/*      */ 
/*      */   
/*      */   public void triangle(Vector3 p1, Color c1, Vector3 p2, Color c2, Vector3 p3, Color c3) {
/*  698 */     triangle(this.vertTmp1.set(p1, null, c1, null), this.vertTmp2.set(p2, null, c2, null), this.vertTmp3.set(p3, null, c3, null));
/*      */   }
/*      */ 
/*      */   
/*      */   public void rect(short corner00, short corner10, short corner11, short corner01) {
/*  703 */     if (this.primitiveType == 4) {
/*  704 */       index(corner00, corner10, corner11, corner11, corner01, corner00);
/*  705 */     } else if (this.primitiveType == 1) {
/*  706 */       index(corner00, corner10, corner10, corner11, corner11, corner01, corner01, corner00);
/*  707 */     } else if (this.primitiveType == 0) {
/*  708 */       index(corner00, corner10, corner11, corner01);
/*      */     } else {
/*  710 */       throw new GdxRuntimeException("Incorrect primitive type");
/*      */     } 
/*      */   }
/*      */   
/*      */   public void rect(MeshPartBuilder.VertexInfo corner00, MeshPartBuilder.VertexInfo corner10, MeshPartBuilder.VertexInfo corner11, MeshPartBuilder.VertexInfo corner01) {
/*  715 */     ensureVertices(4);
/*  716 */     rect(vertex(corner00), vertex(corner10), vertex(corner11), vertex(corner01));
/*      */   }
/*      */ 
/*      */   
/*      */   public void rect(Vector3 corner00, Vector3 corner10, Vector3 corner11, Vector3 corner01, Vector3 normal) {
/*  721 */     rect(this.vertTmp1.set(corner00, normal, null, null).setUV(0.0F, 1.0F), this.vertTmp2.set(corner10, normal, null, null).setUV(1.0F, 1.0F), this.vertTmp3
/*  722 */         .set(corner11, normal, null, null).setUV(1.0F, 0.0F), this.vertTmp4.set(corner01, normal, null, null).setUV(0.0F, 0.0F));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void rect(float x00, float y00, float z00, float x10, float y10, float z10, float x11, float y11, float z11, float x01, float y01, float z01, float normalX, float normalY, float normalZ) {
/*  728 */     rect(this.vertTmp1.set(null, null, null, null).setPos(x00, y00, z00).setNor(normalX, normalY, normalZ).setUV(0.0F, 1.0F), this.vertTmp2
/*  729 */         .set(null, null, null, null).setPos(x10, y10, z10).setNor(normalX, normalY, normalZ).setUV(1.0F, 1.0F), this.vertTmp3
/*  730 */         .set(null, null, null, null).setPos(x11, y11, z11).setNor(normalX, normalY, normalZ).setUV(1.0F, 0.0F), this.vertTmp4
/*  731 */         .set(null, null, null, null).setPos(x01, y01, z01).setNor(normalX, normalY, normalZ).setUV(0.0F, 0.0F));
/*      */   }
/*      */ 
/*      */   
/*      */   public void addMesh(Mesh mesh) {
/*  736 */     addMesh(mesh, 0, mesh.getNumIndices());
/*      */   }
/*      */ 
/*      */   
/*      */   public void addMesh(MeshPart meshpart) {
/*  741 */     if (meshpart.primitiveType != this.primitiveType) throw new GdxRuntimeException("Primitive type doesn't match"); 
/*  742 */     addMesh(meshpart.mesh, meshpart.offset, meshpart.size);
/*      */   }
/*      */ 
/*      */   
/*      */   public void addMesh(Mesh mesh, int indexOffset, int numIndices) {
/*  747 */     if (!this.attributes.equals(mesh.getVertexAttributes())) throw new GdxRuntimeException("Vertex attributes do not match"); 
/*  748 */     if (numIndices <= 0) {
/*      */       return;
/*      */     }
/*  751 */     int numFloats = mesh.getNumVertices() * this.stride;
/*  752 */     tmpVertices.clear();
/*  753 */     tmpVertices.ensureCapacity(numFloats);
/*  754 */     tmpVertices.size = numFloats;
/*  755 */     mesh.getVertices(tmpVertices.items);
/*      */     
/*  757 */     tmpIndices.clear();
/*  758 */     tmpIndices.ensureCapacity(numIndices);
/*  759 */     tmpIndices.size = numIndices;
/*  760 */     mesh.getIndices(indexOffset, numIndices, tmpIndices.items, 0);
/*      */     
/*  762 */     addMesh(tmpVertices.items, tmpIndices.items, 0, numIndices);
/*      */   }
/*      */   
/*  765 */   private static IntIntMap indicesMap = null;
/*      */ 
/*      */   
/*      */   public void addMesh(float[] vertices, short[] indices, int indexOffset, int numIndices) {
/*  769 */     if (indicesMap == null) {
/*  770 */       indicesMap = new IntIntMap(numIndices);
/*      */     } else {
/*  772 */       indicesMap.clear();
/*  773 */       indicesMap.ensureCapacity(numIndices);
/*      */     } 
/*  775 */     ensureIndices(numIndices);
/*  776 */     int numVertices = vertices.length / this.stride;
/*  777 */     ensureVertices((numVertices < numIndices) ? numVertices : numIndices);
/*  778 */     for (int i = 0; i < numIndices; i++) {
/*  779 */       int sidx = indices[indexOffset + i] & 0xFFFF;
/*  780 */       int didx = indicesMap.get(sidx, -1);
/*  781 */       if (didx < 0) {
/*  782 */         addVertex(vertices, sidx * this.stride);
/*  783 */         indicesMap.put(sidx, didx = this.lastIndex);
/*      */       } 
/*  785 */       index((short)didx);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void addMesh(float[] vertices, short[] indices) {
/*  791 */     int offset = this.lastIndex + 1;
/*      */     
/*  793 */     int numVertices = vertices.length / this.stride;
/*  794 */     ensureVertices(numVertices); int v;
/*  795 */     for (v = 0; v < vertices.length; v += this.stride) {
/*  796 */       addVertex(vertices, v);
/*      */     }
/*  798 */     ensureIndices(indices.length);
/*  799 */     for (int i = 0; i < indices.length; i++) {
/*  800 */       index((short)(indices[i] + offset));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void patch(MeshPartBuilder.VertexInfo corner00, MeshPartBuilder.VertexInfo corner10, MeshPartBuilder.VertexInfo corner11, MeshPartBuilder.VertexInfo corner01, int divisionsU, int divisionsV) {
/*  810 */     PatchShapeBuilder.build(this, corner00, corner10, corner11, corner01, divisionsU, divisionsV);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void patch(Vector3 corner00, Vector3 corner10, Vector3 corner11, Vector3 corner01, Vector3 normal, int divisionsU, int divisionsV) {
/*  817 */     PatchShapeBuilder.build(this, corner00, corner10, corner11, corner01, normal, divisionsU, divisionsV);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void patch(float x00, float y00, float z00, float x10, float y10, float z10, float x11, float y11, float z11, float x01, float y01, float z01, float normalX, float normalY, float normalZ, int divisionsU, int divisionsV) {
/*  824 */     PatchShapeBuilder.build(this, x00, y00, z00, x10, y10, z10, x11, y11, z11, x01, y01, z01, normalX, normalY, normalZ, divisionsU, divisionsV);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void box(MeshPartBuilder.VertexInfo corner000, MeshPartBuilder.VertexInfo corner010, MeshPartBuilder.VertexInfo corner100, MeshPartBuilder.VertexInfo corner110, MeshPartBuilder.VertexInfo corner001, MeshPartBuilder.VertexInfo corner011, MeshPartBuilder.VertexInfo corner101, MeshPartBuilder.VertexInfo corner111) {
/*  831 */     BoxShapeBuilder.build(this, corner000, corner010, corner100, corner110, corner001, corner011, corner101, corner111);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void box(Vector3 corner000, Vector3 corner010, Vector3 corner100, Vector3 corner110, Vector3 corner001, Vector3 corner011, Vector3 corner101, Vector3 corner111) {
/*  838 */     BoxShapeBuilder.build(this, corner000, corner010, corner100, corner110, corner001, corner011, corner101, corner111);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void box(Matrix4 transform) {
/*  844 */     BoxShapeBuilder.build(this, transform);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void box(float width, float height, float depth) {
/*  850 */     BoxShapeBuilder.build(this, width, height, depth);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void box(float x, float y, float z, float width, float height, float depth) {
/*  856 */     BoxShapeBuilder.build(this, x, y, z, width, height, depth);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void circle(float radius, int divisions, float centerX, float centerY, float centerZ, float normalX, float normalY, float normalZ) {
/*  863 */     EllipseShapeBuilder.build(this, radius, divisions, centerX, centerY, centerZ, normalX, normalY, normalZ);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void circle(float radius, int divisions, Vector3 center, Vector3 normal) {
/*  869 */     EllipseShapeBuilder.build(this, radius, divisions, center, normal);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void circle(float radius, int divisions, Vector3 center, Vector3 normal, Vector3 tangent, Vector3 binormal) {
/*  876 */     EllipseShapeBuilder.build(this, radius, divisions, center, normal, tangent, binormal);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void circle(float radius, int divisions, float centerX, float centerY, float centerZ, float normalX, float normalY, float normalZ, float tangentX, float tangentY, float tangentZ, float binormalX, float binormalY, float binormalZ) {
/*  883 */     EllipseShapeBuilder.build(this, radius, divisions, centerX, centerY, centerZ, normalX, normalY, normalZ, tangentX, tangentY, tangentZ, binormalX, binormalY, binormalZ);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void circle(float radius, int divisions, float centerX, float centerY, float centerZ, float normalX, float normalY, float normalZ, float angleFrom, float angleTo) {
/*  892 */     EllipseShapeBuilder.build(this, radius, divisions, centerX, centerY, centerZ, normalX, normalY, normalZ, angleFrom, angleTo);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void circle(float radius, int divisions, Vector3 center, Vector3 normal, float angleFrom, float angleTo) {
/*  898 */     EllipseShapeBuilder.build(this, radius, divisions, center, normal, angleFrom, angleTo);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void circle(float radius, int divisions, Vector3 center, Vector3 normal, Vector3 tangent, Vector3 binormal, float angleFrom, float angleTo) {
/*  905 */     circle(radius, divisions, center.x, center.y, center.z, normal.x, normal.y, normal.z, tangent.x, tangent.y, tangent.z, binormal.x, binormal.y, binormal.z, angleFrom, angleTo);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void circle(float radius, int divisions, float centerX, float centerY, float centerZ, float normalX, float normalY, float normalZ, float tangentX, float tangentY, float tangentZ, float binormalX, float binormalY, float binormalZ, float angleFrom, float angleTo) {
/*  914 */     EllipseShapeBuilder.build(this, radius, divisions, centerX, centerY, centerZ, normalX, normalY, normalZ, tangentX, tangentY, tangentZ, binormalX, binormalY, binormalZ, angleFrom, angleTo);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void ellipse(float width, float height, int divisions, float centerX, float centerY, float centerZ, float normalX, float normalY, float normalZ) {
/*  922 */     EllipseShapeBuilder.build(this, width, height, divisions, centerX, centerY, centerZ, normalX, normalY, normalZ);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void ellipse(float width, float height, int divisions, Vector3 center, Vector3 normal) {
/*  928 */     EllipseShapeBuilder.build(this, width, height, divisions, center, normal);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void ellipse(float width, float height, int divisions, Vector3 center, Vector3 normal, Vector3 tangent, Vector3 binormal) {
/*  935 */     EllipseShapeBuilder.build(this, width, height, divisions, center, normal, tangent, binormal);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void ellipse(float width, float height, int divisions, float centerX, float centerY, float centerZ, float normalX, float normalY, float normalZ, float tangentX, float tangentY, float tangentZ, float binormalX, float binormalY, float binormalZ) {
/*  943 */     EllipseShapeBuilder.build(this, width, height, divisions, centerX, centerY, centerZ, normalX, normalY, normalZ, tangentX, tangentY, tangentZ, binormalX, binormalY, binormalZ);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void ellipse(float width, float height, int divisions, float centerX, float centerY, float centerZ, float normalX, float normalY, float normalZ, float angleFrom, float angleTo) {
/*  951 */     EllipseShapeBuilder.build(this, width, height, divisions, centerX, centerY, centerZ, normalX, normalY, normalZ, angleFrom, angleTo);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void ellipse(float width, float height, int divisions, Vector3 center, Vector3 normal, float angleFrom, float angleTo) {
/*  959 */     EllipseShapeBuilder.build(this, width, height, divisions, center, normal, angleFrom, angleTo);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void ellipse(float width, float height, int divisions, Vector3 center, Vector3 normal, Vector3 tangent, Vector3 binormal, float angleFrom, float angleTo) {
/*  966 */     EllipseShapeBuilder.build(this, width, height, divisions, center, normal, tangent, binormal, angleFrom, angleTo);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void ellipse(float width, float height, int divisions, float centerX, float centerY, float centerZ, float normalX, float normalY, float normalZ, float tangentX, float tangentY, float tangentZ, float binormalX, float binormalY, float binormalZ, float angleFrom, float angleTo) {
/*  974 */     EllipseShapeBuilder.build(this, width, height, divisions, centerX, centerY, centerZ, normalX, normalY, normalZ, tangentX, tangentY, tangentZ, binormalX, binormalY, binormalZ, angleFrom, angleTo);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void ellipse(float width, float height, float innerWidth, float innerHeight, int divisions, Vector3 center, Vector3 normal) {
/*  982 */     EllipseShapeBuilder.build(this, width, height, innerWidth, innerHeight, divisions, center, normal);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void ellipse(float width, float height, float innerWidth, float innerHeight, int divisions, float centerX, float centerY, float centerZ, float normalX, float normalY, float normalZ) {
/*  989 */     EllipseShapeBuilder.build(this, width, height, innerWidth, innerHeight, divisions, centerX, centerY, centerZ, normalX, normalY, normalZ);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void ellipse(float width, float height, float innerWidth, float innerHeight, int divisions, float centerX, float centerY, float centerZ, float normalX, float normalY, float normalZ, float angleFrom, float angleTo) {
/*  997 */     EllipseShapeBuilder.build(this, width, height, innerWidth, innerHeight, divisions, centerX, centerY, centerZ, normalX, normalY, normalZ, angleFrom, angleTo);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void ellipse(float width, float height, float innerWidth, float innerHeight, int divisions, float centerX, float centerY, float centerZ, float normalX, float normalY, float normalZ, float tangentX, float tangentY, float tangentZ, float binormalX, float binormalY, float binormalZ, float angleFrom, float angleTo) {
/* 1006 */     EllipseShapeBuilder.build(this, width, height, innerWidth, innerHeight, divisions, centerX, centerY, centerZ, normalX, normalY, normalZ, tangentX, tangentY, tangentZ, binormalX, binormalY, binormalZ, angleFrom, angleTo);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void cylinder(float width, float height, float depth, int divisions) {
/* 1013 */     CylinderShapeBuilder.build(this, width, height, depth, divisions);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void cylinder(float width, float height, float depth, int divisions, float angleFrom, float angleTo) {
/* 1019 */     CylinderShapeBuilder.build(this, width, height, depth, divisions, angleFrom, angleTo);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void cylinder(float width, float height, float depth, int divisions, float angleFrom, float angleTo, boolean close) {
/* 1025 */     CylinderShapeBuilder.build(this, width, height, depth, divisions, angleFrom, angleTo, close);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void cone(float width, float height, float depth, int divisions) {
/* 1031 */     cone(width, height, depth, divisions, 0.0F, 360.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void cone(float width, float height, float depth, int divisions, float angleFrom, float angleTo) {
/* 1037 */     ConeShapeBuilder.build(this, width, height, depth, divisions, angleFrom, angleTo);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void sphere(float width, float height, float depth, int divisionsU, int divisionsV) {
/* 1043 */     SphereShapeBuilder.build(this, width, height, depth, divisionsU, divisionsV);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void sphere(Matrix4 transform, float width, float height, float depth, int divisionsU, int divisionsV) {
/* 1049 */     SphereShapeBuilder.build(this, transform, width, height, depth, divisionsU, divisionsV);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void sphere(float width, float height, float depth, int divisionsU, int divisionsV, float angleUFrom, float angleUTo, float angleVFrom, float angleVTo) {
/* 1056 */     SphereShapeBuilder.build(this, width, height, depth, divisionsU, divisionsV, angleUFrom, angleUTo, angleVFrom, angleVTo);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void sphere(Matrix4 transform, float width, float height, float depth, int divisionsU, int divisionsV, float angleUFrom, float angleUTo, float angleVFrom, float angleVTo) {
/* 1063 */     SphereShapeBuilder.build(this, transform, width, height, depth, divisionsU, divisionsV, angleUFrom, angleUTo, angleVFrom, angleVTo);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void capsule(float radius, float height, int divisions) {
/* 1070 */     CapsuleShapeBuilder.build(this, radius, height, divisions);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void arrow(float x1, float y1, float z1, float x2, float y2, float z2, float capLength, float stemThickness, int divisions) {
/* 1077 */     ArrowShapeBuilder.build(this, x1, y1, z1, x2, y2, z2, capLength, stemThickness, divisions);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3\\utils\MeshBuilder.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */