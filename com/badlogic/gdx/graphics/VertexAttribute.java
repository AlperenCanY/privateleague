/*     */ package com.badlogic.gdx.graphics;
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
/*     */ public final class VertexAttribute
/*     */ {
/*     */   public final int usage;
/*     */   public final int numComponents;
/*     */   public final boolean normalized;
/*     */   public final int type;
/*     */   public int offset;
/*     */   public String alias;
/*     */   public int unit;
/*     */   private final int usageIndex;
/*     */   
/*     */   public VertexAttribute(int usage, int numComponents, String alias) {
/*  51 */     this(usage, numComponents, alias, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public VertexAttribute(int usage, int numComponents, String alias, int unit) {
/*  61 */     this(usage, numComponents, (usage == 4) ? 5121 : 5126, (usage == 4), alias, unit);
/*     */   }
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
/*     */   public VertexAttribute(int usage, int numComponents, int type, boolean normalized, String alias) {
/*  75 */     this(usage, numComponents, type, normalized, alias, 0);
/*     */   }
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
/*     */   public VertexAttribute(int usage, int numComponents, int type, boolean normalized, String alias, int unit) {
/*  89 */     this.usage = usage;
/*  90 */     this.numComponents = numComponents;
/*  91 */     this.type = type;
/*  92 */     this.normalized = normalized;
/*  93 */     this.alias = alias;
/*  94 */     this.unit = unit;
/*  95 */     this.usageIndex = Integer.numberOfTrailingZeros(usage);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public VertexAttribute copy() {
/* 101 */     return new VertexAttribute(this.usage, this.numComponents, this.type, this.normalized, this.alias, this.unit);
/*     */   }
/*     */   
/*     */   public static VertexAttribute Position() {
/* 105 */     return new VertexAttribute(1, 3, "a_position");
/*     */   }
/*     */   
/*     */   public static VertexAttribute TexCoords(int unit) {
/* 109 */     return new VertexAttribute(16, 2, "a_texCoord" + unit, unit);
/*     */   }
/*     */   
/*     */   public static VertexAttribute Normal() {
/* 113 */     return new VertexAttribute(8, 3, "a_normal");
/*     */   }
/*     */   
/*     */   public static VertexAttribute ColorPacked() {
/* 117 */     return new VertexAttribute(4, 4, 5121, true, "a_color");
/*     */   }
/*     */   
/*     */   public static VertexAttribute ColorUnpacked() {
/* 121 */     return new VertexAttribute(2, 4, 5126, false, "a_color");
/*     */   }
/*     */   
/*     */   public static VertexAttribute Tangent() {
/* 125 */     return new VertexAttribute(128, 3, "a_tangent");
/*     */   }
/*     */   
/*     */   public static VertexAttribute Binormal() {
/* 129 */     return new VertexAttribute(256, 3, "a_binormal");
/*     */   }
/*     */   
/*     */   public static VertexAttribute BoneWeight(int unit) {
/* 133 */     return new VertexAttribute(64, 2, "a_boneWeight" + unit, unit);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 139 */     if (!(obj instanceof VertexAttribute)) {
/* 140 */       return false;
/*     */     }
/* 142 */     return equals((VertexAttribute)obj);
/*     */   }
/*     */   
/*     */   public boolean equals(VertexAttribute other) {
/* 146 */     return (other != null && this.usage == other.usage && this.numComponents == other.numComponents && this.type == other.type && this.normalized == other.normalized && this.alias
/* 147 */       .equals(other.alias) && this.unit == other.unit);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getKey() {
/* 153 */     return (this.usageIndex << 8) + (this.unit & 0xFF);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSizeInBytes() {
/* 158 */     switch (this.type) {
/*     */       case 5126:
/*     */       case 5132:
/* 161 */         return 4 * this.numComponents;
/*     */       case 5120:
/*     */       case 5121:
/* 164 */         return this.numComponents;
/*     */       case 5122:
/*     */       case 5123:
/* 167 */         return 2 * this.numComponents;
/*     */     } 
/* 169 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 174 */     int result = getKey();
/* 175 */     result = 541 * result + this.numComponents;
/* 176 */     result = 541 * result + this.alias.hashCode();
/* 177 */     return result;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\VertexAttribute.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */