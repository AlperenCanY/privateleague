/*     */ package com.badlogic.gdx.graphics.g3d.environment;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.math.Vector3;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ public class AmbientCubemap
/*     */ {
/*     */   private static final int NUM_VALUES = 18;
/*     */   public final float[] data;
/*     */   
/*     */   private static final float clamp(float v) {
/*  27 */     return (v < 0.0F) ? 0.0F : ((v > 1.0F) ? 1.0F : v);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public AmbientCubemap() {
/*  33 */     this.data = new float[18];
/*     */   }
/*     */   
/*     */   public AmbientCubemap(float[] copyFrom) {
/*  37 */     if (copyFrom.length != 18) throw new GdxRuntimeException("Incorrect array size"); 
/*  38 */     this.data = new float[copyFrom.length];
/*  39 */     System.arraycopy(copyFrom, 0, this.data, 0, this.data.length);
/*     */   }
/*     */   
/*     */   public AmbientCubemap(AmbientCubemap copyFrom) {
/*  43 */     this(copyFrom.data);
/*     */   }
/*     */   
/*     */   public AmbientCubemap set(float[] values) {
/*  47 */     for (int i = 0; i < this.data.length; i++)
/*  48 */       this.data[i] = values[i]; 
/*  49 */     return this;
/*     */   }
/*     */   
/*     */   public AmbientCubemap set(AmbientCubemap other) {
/*  53 */     return set(other.data);
/*     */   }
/*     */   
/*     */   public AmbientCubemap set(Color color) {
/*  57 */     return set(color.r, color.g, color.b);
/*     */   }
/*     */   
/*     */   public AmbientCubemap set(float r, float g, float b) {
/*  61 */     for (int idx = 0; idx < 18; ) {
/*  62 */       this.data[idx] = r;
/*  63 */       this.data[idx + 1] = g;
/*  64 */       this.data[idx + 2] = b;
/*  65 */       idx += 3;
/*     */     } 
/*  67 */     return this;
/*     */   }
/*     */   
/*     */   public Color getColor(Color out, int side) {
/*  71 */     side *= 3;
/*  72 */     return out.set(this.data[side], this.data[side + 1], this.data[side + 2], 1.0F);
/*     */   }
/*     */   
/*     */   public AmbientCubemap clear() {
/*  76 */     for (int i = 0; i < this.data.length; i++)
/*  77 */       this.data[i] = 0.0F; 
/*  78 */     return this;
/*     */   }
/*     */   
/*     */   public AmbientCubemap clamp() {
/*  82 */     for (int i = 0; i < this.data.length; i++)
/*  83 */       this.data[i] = clamp(this.data[i]); 
/*  84 */     return this;
/*     */   }
/*     */   
/*     */   public AmbientCubemap add(float r, float g, float b) {
/*  88 */     for (int idx = 0; idx < this.data.length; ) {
/*  89 */       this.data[idx++] = this.data[idx++] + r;
/*  90 */       this.data[idx++] = this.data[idx++] + g;
/*  91 */       this.data[idx++] = this.data[idx++] + b;
/*     */     } 
/*  93 */     return this;
/*     */   }
/*     */   
/*     */   public AmbientCubemap add(Color color) {
/*  97 */     return add(color.r, color.g, color.b);
/*     */   }
/*     */   
/*     */   public AmbientCubemap add(float r, float g, float b, float x, float y, float z) {
/* 101 */     float x2 = x * x, y2 = y * y, z2 = z * z;
/* 102 */     float d = x2 + y2 + z2;
/* 103 */     if (d == 0.0F) return this; 
/* 104 */     d = 1.0F / d * (d + 1.0F);
/* 105 */     float rd = r * d, gd = g * d, bd = b * d;
/* 106 */     int idx = (x > 0.0F) ? 0 : 3;
/* 107 */     this.data[idx] = this.data[idx] + x2 * rd;
/* 108 */     this.data[idx + 1] = this.data[idx + 1] + x2 * gd;
/* 109 */     this.data[idx + 2] = this.data[idx + 2] + x2 * bd;
/* 110 */     idx = (y > 0.0F) ? 6 : 9;
/* 111 */     this.data[idx] = this.data[idx] + y2 * rd;
/* 112 */     this.data[idx + 1] = this.data[idx + 1] + y2 * gd;
/* 113 */     this.data[idx + 2] = this.data[idx + 2] + y2 * bd;
/* 114 */     idx = (z > 0.0F) ? 12 : 15;
/* 115 */     this.data[idx] = this.data[idx] + z2 * rd;
/* 116 */     this.data[idx + 1] = this.data[idx + 1] + z2 * gd;
/* 117 */     this.data[idx + 2] = this.data[idx + 2] + z2 * bd;
/* 118 */     return this;
/*     */   }
/*     */   
/*     */   public AmbientCubemap add(Color color, Vector3 direction) {
/* 122 */     return add(color.r, color.g, color.b, direction.x, direction.y, direction.z);
/*     */   }
/*     */   
/*     */   public AmbientCubemap add(float r, float g, float b, Vector3 direction) {
/* 126 */     return add(r, g, b, direction.x, direction.y, direction.z);
/*     */   }
/*     */   
/*     */   public AmbientCubemap add(Color color, float x, float y, float z) {
/* 130 */     return add(color.r, color.g, color.b, x, y, z);
/*     */   }
/*     */   
/*     */   public AmbientCubemap add(Color color, Vector3 point, Vector3 target) {
/* 134 */     return add(color.r, color.g, color.b, target.x - point.x, target.y - point.y, target.z - point.z);
/*     */   }
/*     */   
/*     */   public AmbientCubemap add(Color color, Vector3 point, Vector3 target, float intensity) {
/* 138 */     float t = intensity / (1.0F + target.dst(point));
/* 139 */     return add(color.r * t, color.g * t, color.b * t, target.x - point.x, target.y - point.y, target.z - point.z);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 144 */     String result = "";
/* 145 */     for (int i = 0; i < this.data.length; i += 3) {
/* 146 */       result = result + Float.toString(this.data[i]) + ", " + Float.toString(this.data[i + 1]) + ", " + Float.toString(this.data[i + 2]) + "\n";
/*     */     }
/* 148 */     return result;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\environment\AmbientCubemap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */