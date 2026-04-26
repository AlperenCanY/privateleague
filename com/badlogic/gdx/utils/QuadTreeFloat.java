/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import java.util.Arrays;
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
/*     */ public class QuadTreeFloat
/*     */   implements Pool.Poolable
/*     */ {
/*     */   public static final int VALUE = 0;
/*     */   public static final int X = 1;
/*     */   public static final int Y = 2;
/*     */   public static final int DISTSQR = 3;
/*     */   
/*  28 */   private static final Pool<QuadTreeFloat> pool = new Pool<QuadTreeFloat>(128, 4096) {
/*     */       protected Object newObject() {
/*  30 */         return new QuadTreeFloat();
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   public final int maxValues;
/*     */   
/*     */   public final int maxDepth;
/*     */   
/*     */   public float x;
/*     */   
/*     */   public float y;
/*     */   
/*     */   public float width;
/*     */   public float height;
/*     */   
/*     */   public QuadTreeFloat() {
/*  47 */     this(16, 8);
/*     */   }
/*     */   public int depth; @Null
/*     */   public QuadTreeFloat nw; @Null
/*     */   public QuadTreeFloat ne; @Null
/*     */   public QuadTreeFloat sw; @Null
/*     */   public QuadTreeFloat se; public float[] values; public int count;
/*     */   public QuadTreeFloat(int maxValues, int maxDepth) {
/*  55 */     this.maxValues = maxValues * 3;
/*  56 */     this.maxDepth = maxDepth;
/*  57 */     this.values = new float[this.maxValues];
/*     */   }
/*     */   
/*     */   public void setBounds(float x, float y, float width, float height) {
/*  61 */     this.x = x;
/*  62 */     this.y = y;
/*  63 */     this.width = width;
/*  64 */     this.height = height;
/*     */   }
/*     */   
/*     */   public void add(float value, float valueX, float valueY) {
/*  68 */     int count = this.count;
/*  69 */     if (count == -1) {
/*  70 */       addToChild(value, valueX, valueY);
/*     */       return;
/*     */     } 
/*  73 */     if (this.depth < this.maxDepth) {
/*  74 */       if (count == this.maxValues) {
/*  75 */         split(value, valueX, valueY);
/*     */         return;
/*     */       } 
/*  78 */     } else if (count == this.values.length) {
/*  79 */       this.values = Arrays.copyOf(this.values, growValues());
/*  80 */     }  this.values[count] = value;
/*  81 */     this.values[count + 1] = valueX;
/*  82 */     this.values[count + 2] = valueY;
/*  83 */     this.count += 3;
/*     */   }
/*     */   
/*     */   private void split(float value, float valueX, float valueY) {
/*  87 */     float[] values = this.values;
/*  88 */     for (int i = 0; i < this.maxValues; i += 3) {
/*  89 */       addToChild(values[i], values[i + 1], values[i + 2]);
/*     */     }
/*  91 */     this.count = -1;
/*  92 */     addToChild(value, valueX, valueY);
/*     */   }
/*     */   
/*     */   private void addToChild(float value, float valueX, float valueY) {
/*     */     QuadTreeFloat child;
/*  97 */     float halfWidth = this.width / 2.0F, halfHeight = this.height / 2.0F;
/*  98 */     if (valueX < this.x + halfWidth) {
/*  99 */       if (valueY < this.y + halfHeight) {
/* 100 */         child = (this.sw != null) ? this.sw : (this.sw = obtainChild(this.x, this.y, halfWidth, halfHeight, this.depth + 1));
/*     */       } else {
/* 102 */         child = (this.nw != null) ? this.nw : (this.nw = obtainChild(this.x, this.y + halfHeight, halfWidth, halfHeight, this.depth + 1));
/*     */       } 
/* 104 */     } else if (valueY < this.y + halfHeight) {
/* 105 */       child = (this.se != null) ? this.se : (this.se = obtainChild(this.x + halfWidth, this.y, halfWidth, halfHeight, this.depth + 1));
/*     */     } else {
/* 107 */       child = (this.ne != null) ? this.ne : (this.ne = obtainChild(this.x + halfWidth, this.y + halfHeight, halfWidth, halfHeight, this.depth + 1));
/*     */     } 
/* 109 */     child.add(value, valueX, valueY);
/*     */   }
/*     */   
/*     */   private QuadTreeFloat obtainChild(float x, float y, float width, float height, int depth) {
/* 113 */     QuadTreeFloat child = pool.obtain();
/* 114 */     child.x = x;
/* 115 */     child.y = y;
/* 116 */     child.width = width;
/* 117 */     child.height = height;
/* 118 */     child.depth = depth;
/* 119 */     return child;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int growValues() {
/* 125 */     return this.count + 30;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void query(float centerX, float centerY, float radius, FloatArray results) {
/* 131 */     query(centerX, centerY, radius * radius, centerX - radius, centerY - radius, radius * 2.0F, results);
/*     */   }
/*     */ 
/*     */   
/*     */   private void query(float centerX, float centerY, float radiusSqr, float rectX, float rectY, float rectSize, FloatArray results) {
/* 136 */     if (this.x >= rectX + rectSize || this.x + this.width <= rectX || this.y >= rectY + rectSize || this.y + this.height <= rectY)
/* 137 */       return;  int count = this.count;
/* 138 */     if (count != -1) {
/* 139 */       float[] values = this.values;
/* 140 */       for (int i = 1; i < count; i += 3) {
/* 141 */         float px = values[i], py = values[i + 1];
/* 142 */         float dx = px - centerX, dy = py - centerY;
/* 143 */         float d = dx * dx + dy * dy;
/* 144 */         if (d <= radiusSqr) {
/* 145 */           results.add(values[i - 1]);
/* 146 */           results.add(px);
/* 147 */           results.add(py);
/* 148 */           results.add(d);
/*     */         } 
/*     */       } 
/*     */     } else {
/* 152 */       if (this.nw != null) this.nw.query(centerX, centerY, radiusSqr, rectX, rectY, rectSize, results); 
/* 153 */       if (this.sw != null) this.sw.query(centerX, centerY, radiusSqr, rectX, rectY, rectSize, results); 
/* 154 */       if (this.ne != null) this.ne.query(centerX, centerY, radiusSqr, rectX, rectY, rectSize, results); 
/* 155 */       if (this.se != null) this.se.query(centerX, centerY, radiusSqr, rectX, rectY, rectSize, results);
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean nearest(float x, float y, FloatArray result) {
/* 165 */     result.clear();
/* 166 */     result.add(0.0F);
/* 167 */     result.add(0.0F);
/* 168 */     result.add(0.0F);
/* 169 */     result.add(Float.POSITIVE_INFINITY);
/* 170 */     findNearestInternal(x, y, result);
/* 171 */     float nearValue = result.first(), nearX = result.get(1), nearY = result.get(2), nearDist = result.get(3);
/* 172 */     boolean found = (nearDist != Float.POSITIVE_INFINITY);
/* 173 */     if (!found) {
/* 174 */       nearDist = Math.max(this.width, this.height);
/* 175 */       nearDist *= nearDist;
/*     */     } 
/*     */ 
/*     */     
/* 179 */     result.clear();
/* 180 */     query(x, y, (float)Math.sqrt(nearDist), result);
/* 181 */     for (int i = 3, n = result.size; i < n; i += 4) {
/* 182 */       float dist = result.get(i);
/* 183 */       if (dist < nearDist) {
/* 184 */         nearDist = dist;
/* 185 */         nearValue = result.get(i - 3);
/* 186 */         nearX = result.get(i - 2);
/* 187 */         nearY = result.get(i - 1);
/*     */       } 
/*     */     } 
/* 190 */     if (!found && result.isEmpty()) return false; 
/* 191 */     result.clear();
/* 192 */     result.add(nearValue);
/* 193 */     result.add(nearX);
/* 194 */     result.add(nearY);
/* 195 */     result.add(nearDist);
/* 196 */     return true;
/*     */   }
/*     */   
/*     */   private void findNearestInternal(float x, float y, FloatArray result) {
/* 200 */     if (this.x >= x || this.x + this.width <= x || this.y >= y || this.y + this.height <= y)
/*     */       return; 
/* 202 */     int count = this.count;
/* 203 */     if (count != -1) {
/* 204 */       float nearValue = result.first(), nearX = result.get(1), nearY = result.get(2), nearDist = result.get(3);
/* 205 */       float[] values = this.values;
/* 206 */       for (int i = 1; i < count; i += 3) {
/* 207 */         float px = values[i], py = values[i + 1];
/* 208 */         float dx = px - x, dy = py - y;
/* 209 */         float dist = dx * dx + dy * dy;
/* 210 */         if (dist < nearDist) {
/* 211 */           nearDist = dist;
/* 212 */           nearValue = values[i - 1];
/* 213 */           nearX = px;
/* 214 */           nearY = py;
/*     */         } 
/*     */       } 
/* 217 */       result.set(0, nearValue);
/* 218 */       result.set(1, nearX);
/* 219 */       result.set(2, nearY);
/* 220 */       result.set(3, nearDist);
/*     */     } else {
/* 222 */       if (this.nw != null) this.nw.findNearestInternal(x, y, result); 
/* 223 */       if (this.sw != null) this.sw.findNearestInternal(x, y, result); 
/* 224 */       if (this.ne != null) this.ne.findNearestInternal(x, y, result); 
/* 225 */       if (this.se != null) this.se.findNearestInternal(x, y, result); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void reset() {
/* 230 */     if (this.count == -1) {
/* 231 */       if (this.nw != null) {
/* 232 */         pool.free(this.nw);
/* 233 */         this.nw = null;
/*     */       } 
/* 235 */       if (this.sw != null) {
/* 236 */         pool.free(this.sw);
/* 237 */         this.sw = null;
/*     */       } 
/* 239 */       if (this.ne != null) {
/* 240 */         pool.free(this.ne);
/* 241 */         this.ne = null;
/*     */       } 
/* 243 */       if (this.se != null) {
/* 244 */         pool.free(this.se);
/* 245 */         this.se = null;
/*     */       } 
/*     */     } 
/* 248 */     this.count = 0;
/* 249 */     if (this.values.length > this.maxValues) this.values = new float[this.maxValues]; 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\QuadTreeFloat.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */