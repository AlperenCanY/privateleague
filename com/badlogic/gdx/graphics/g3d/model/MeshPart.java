/*     */ package com.badlogic.gdx.graphics.g3d.model;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Mesh;
/*     */ import com.badlogic.gdx.graphics.glutils.ShaderProgram;
/*     */ import com.badlogic.gdx.math.Vector3;
/*     */ import com.badlogic.gdx.math.collision.BoundingBox;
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
/*     */ 
/*     */ public class MeshPart
/*     */ {
/*     */   public String id;
/*     */   public int primitiveType;
/*     */   public int offset;
/*     */   public int size;
/*     */   public Mesh mesh;
/*  58 */   public final Vector3 center = new Vector3();
/*     */ 
/*     */ 
/*     */   
/*  62 */   public final Vector3 halfExtents = new Vector3();
/*     */ 
/*     */   
/*  65 */   public float radius = -1.0F;
/*     */   
/*  67 */   private static final BoundingBox bounds = new BoundingBox();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MeshPart() {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MeshPart(String id, Mesh mesh, int offset, int size, int type) {
/*  80 */     set(id, mesh, offset, size, type);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MeshPart(MeshPart copyFrom) {
/*  86 */     set(copyFrom);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MeshPart set(MeshPart other) {
/*  93 */     this.id = other.id;
/*  94 */     this.mesh = other.mesh;
/*  95 */     this.offset = other.offset;
/*  96 */     this.size = other.size;
/*  97 */     this.primitiveType = other.primitiveType;
/*  98 */     this.center.set(other.center);
/*  99 */     this.halfExtents.set(other.halfExtents);
/* 100 */     this.radius = other.radius;
/* 101 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public MeshPart set(String id, Mesh mesh, int offset, int size, int type) {
/* 107 */     this.id = id;
/* 108 */     this.mesh = mesh;
/* 109 */     this.offset = offset;
/* 110 */     this.size = size;
/* 111 */     this.primitiveType = type;
/* 112 */     this.center.set(0.0F, 0.0F, 0.0F);
/* 113 */     this.halfExtents.set(0.0F, 0.0F, 0.0F);
/* 114 */     this.radius = -1.0F;
/* 115 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update() {
/* 123 */     this.mesh.calculateBoundingBox(bounds, this.offset, this.size);
/* 124 */     bounds.getCenter(this.center);
/* 125 */     bounds.getDimensions(this.halfExtents).scl(0.5F);
/* 126 */     this.radius = this.halfExtents.len();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(MeshPart other) {
/* 134 */     return (other == this || (other != null && other.mesh == this.mesh && other.primitiveType == this.primitiveType && other.offset == this.offset && other.size == this.size));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object arg0) {
/* 140 */     if (arg0 == null) return false; 
/* 141 */     if (arg0 == this) return true; 
/* 142 */     if (!(arg0 instanceof MeshPart)) return false; 
/* 143 */     return equals((MeshPart)arg0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(ShaderProgram shader, boolean autoBind) {
/* 150 */     this.mesh.render(shader, this.primitiveType, this.offset, this.size, autoBind);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void render(ShaderProgram shader) {
/* 156 */     this.mesh.render(shader, this.primitiveType, this.offset, this.size);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\model\MeshPart.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */