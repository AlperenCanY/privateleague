/*     */ package com.badlogic.gdx.graphics.g3d.utils.shapebuilders;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder;
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.math.Matrix3;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.utils.ShortArray;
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
/*     */ public class SphereShapeBuilder
/*     */   extends BaseShapeBuilder
/*     */ {
/*  29 */   private static final ShortArray tmpIndices = new ShortArray();
/*  30 */   private static final Matrix3 normalTransform = new Matrix3();
/*     */   
/*     */   public static void build(MeshPartBuilder builder, float width, float height, float depth, int divisionsU, int divisionsV) {
/*  33 */     build(builder, width, height, depth, divisionsU, divisionsV, 0.0F, 360.0F, 0.0F, 180.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static void build(MeshPartBuilder builder, Matrix4 transform, float width, float height, float depth, int divisionsU, int divisionsV) {
/*  40 */     build(builder, transform, width, height, depth, divisionsU, divisionsV, 0.0F, 360.0F, 0.0F, 180.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void build(MeshPartBuilder builder, float width, float height, float depth, int divisionsU, int divisionsV, float angleUFrom, float angleUTo, float angleVFrom, float angleVTo) {
/*  45 */     build(builder, matTmp1.idt(), width, height, depth, divisionsU, divisionsV, angleUFrom, angleUTo, angleVFrom, angleVTo);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static void build(MeshPartBuilder builder, Matrix4 transform, float width, float height, float depth, int divisionsU, int divisionsV, float angleUFrom, float angleUTo, float angleVFrom, float angleVTo) {
/*  52 */     boolean closedVFrom = MathUtils.isEqual(angleVFrom, 0.0F);
/*  53 */     boolean closedVTo = MathUtils.isEqual(angleVTo, 180.0F);
/*  54 */     float hw = width * 0.5F;
/*  55 */     float hh = height * 0.5F;
/*  56 */     float hd = depth * 0.5F;
/*  57 */     float auo = 0.017453292F * angleUFrom;
/*  58 */     float stepU = 0.017453292F * (angleUTo - angleUFrom) / divisionsU;
/*  59 */     float avo = 0.017453292F * angleVFrom;
/*  60 */     float stepV = 0.017453292F * (angleVTo - angleVFrom) / divisionsV;
/*  61 */     float us = 1.0F / divisionsU;
/*  62 */     float vs = 1.0F / divisionsV;
/*  63 */     float u = 0.0F;
/*  64 */     float v = 0.0F;
/*  65 */     float angleU = 0.0F;
/*  66 */     float angleV = 0.0F;
/*  67 */     MeshPartBuilder.VertexInfo curr1 = vertTmp3.set(null, null, null, null);
/*  68 */     curr1.hasUV = curr1.hasPosition = curr1.hasNormal = true;
/*     */     
/*  70 */     normalTransform.set(transform);
/*     */     
/*  72 */     int s = divisionsU + 3;
/*  73 */     tmpIndices.clear();
/*  74 */     tmpIndices.ensureCapacity(divisionsU * 2);
/*  75 */     tmpIndices.size = s;
/*  76 */     int tempOffset = 0;
/*     */     
/*  78 */     builder.ensureVertices((divisionsV + 1) * (divisionsU + 1));
/*  79 */     builder.ensureRectangleIndices(divisionsU);
/*  80 */     for (int iv = 0; iv <= divisionsV; iv++) {
/*  81 */       angleV = avo + stepV * iv;
/*  82 */       v = vs * iv;
/*  83 */       float t = MathUtils.sin(angleV);
/*  84 */       float h = MathUtils.cos(angleV) * hh;
/*  85 */       for (int iu = 0; iu <= divisionsU; iu++) {
/*  86 */         angleU = auo + stepU * iu;
/*  87 */         if ((iv == 0 && closedVFrom) || (iv == divisionsV && closedVTo)) {
/*  88 */           u = 1.0F - us * (iu - 0.5F);
/*     */         } else {
/*  90 */           u = 1.0F - us * iu;
/*     */         } 
/*  92 */         curr1.position.set(MathUtils.cos(angleU) * hw * t, h, MathUtils.sin(angleU) * hd * t);
/*  93 */         curr1.normal.set(curr1.position).mul(normalTransform).nor();
/*  94 */         curr1.position.mul(transform);
/*  95 */         curr1.uv.set(u, v);
/*  96 */         tmpIndices.set(tempOffset, builder.vertex(curr1));
/*  97 */         int o = tempOffset + s;
/*  98 */         if (iv > 0 && iu > 0) {
/*  99 */           if (iv == 1 && closedVFrom) {
/* 100 */             builder.triangle(tmpIndices.get(tempOffset), tmpIndices.get((o - 1) % s), tmpIndices
/* 101 */                 .get((o - divisionsU + 1) % s));
/* 102 */           } else if (iv == divisionsV && closedVTo) {
/* 103 */             builder.triangle(tmpIndices.get(tempOffset), tmpIndices.get((o - divisionsU + 2) % s), tmpIndices
/* 104 */                 .get((o - divisionsU + 1) % s));
/*     */           } else {
/* 106 */             builder.rect(tmpIndices.get(tempOffset), tmpIndices.get((o - 1) % s), tmpIndices
/* 107 */                 .get((o - divisionsU + 2) % s), tmpIndices.get((o - divisionsU + 1) % s));
/*     */           } 
/*     */         }
/* 110 */         tempOffset = (tempOffset + 1) % tmpIndices.size;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3\\utils\shapebuilders\SphereShapeBuilder.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */