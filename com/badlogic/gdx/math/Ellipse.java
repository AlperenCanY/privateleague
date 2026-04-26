/*     */ package com.badlogic.gdx.math;
/*     */ 
/*     */ import com.badlogic.gdx.utils.NumberUtils;
/*     */ import java.io.Serializable;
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
/*     */ public class Ellipse
/*     */   implements Serializable, Shape2D
/*     */ {
/*     */   public float x;
/*     */   public float y;
/*     */   public float width;
/*     */   public float height;
/*     */   private static final long serialVersionUID = 7381533206532032099L;
/*     */   
/*     */   public Ellipse() {}
/*     */   
/*     */   public Ellipse(Ellipse ellipse) {
/*  41 */     this.x = ellipse.x;
/*  42 */     this.y = ellipse.y;
/*  43 */     this.width = ellipse.width;
/*  44 */     this.height = ellipse.height;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ellipse(float x, float y, float width, float height) {
/*  54 */     this.x = x;
/*  55 */     this.y = y;
/*  56 */     this.width = width;
/*  57 */     this.height = height;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ellipse(Vector2 position, float width, float height) {
/*  66 */     this.x = position.x;
/*  67 */     this.y = position.y;
/*  68 */     this.width = width;
/*  69 */     this.height = height;
/*     */   }
/*     */   
/*     */   public Ellipse(Vector2 position, Vector2 size) {
/*  73 */     this.x = position.x;
/*  74 */     this.y = position.y;
/*  75 */     this.width = size.x;
/*  76 */     this.height = size.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ellipse(Circle circle) {
/*  83 */     this.x = circle.x;
/*  84 */     this.y = circle.y;
/*  85 */     this.width = circle.radius * 2.0F;
/*  86 */     this.height = circle.radius * 2.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contains(float x, float y) {
/*  96 */     x -= this.x;
/*  97 */     y -= this.y;
/*     */     
/*  99 */     return (x * x / this.width * 0.5F * this.width * 0.5F + y * y / this.height * 0.5F * this.height * 0.5F <= 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean contains(Vector2 point) {
/* 108 */     return contains(point.x, point.y);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(float x, float y, float width, float height) {
/* 118 */     this.x = x;
/* 119 */     this.y = y;
/* 120 */     this.width = width;
/* 121 */     this.height = height;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void set(Ellipse ellipse) {
/* 128 */     this.x = ellipse.x;
/* 129 */     this.y = ellipse.y;
/* 130 */     this.width = ellipse.width;
/* 131 */     this.height = ellipse.height;
/*     */   }
/*     */   
/*     */   public void set(Circle circle) {
/* 135 */     this.x = circle.x;
/* 136 */     this.y = circle.y;
/* 137 */     this.width = circle.radius * 2.0F;
/* 138 */     this.height = circle.radius * 2.0F;
/*     */   }
/*     */   
/*     */   public void set(Vector2 position, Vector2 size) {
/* 142 */     this.x = position.x;
/* 143 */     this.y = position.y;
/* 144 */     this.width = size.x;
/* 145 */     this.height = size.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ellipse setPosition(Vector2 position) {
/* 152 */     this.x = position.x;
/* 153 */     this.y = position.y;
/*     */     
/* 155 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ellipse setPosition(float x, float y) {
/* 163 */     this.x = x;
/* 164 */     this.y = y;
/*     */     
/* 166 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ellipse setSize(float width, float height) {
/* 174 */     this.width = width;
/* 175 */     this.height = height;
/*     */     
/* 177 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public float area() {
/* 182 */     return 3.1415927F * this.width * this.height / 4.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float circumference() {
/* 190 */     float a = this.width / 2.0F;
/* 191 */     float b = this.height / 2.0F;
/* 192 */     if (a * 3.0F > b || b * 3.0F > a)
/*     */     {
/* 194 */       return (float)(3.1415927410125732D * ((3.0F * (a + b)) - Math.sqrt(((3.0F * a + b) * (a + 3.0F * b)))));
/*     */     }
/*     */     
/* 197 */     return (float)(6.2831854820251465D * Math.sqrt(((a * a + b * b) / 2.0F)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 203 */     if (o == this) return true; 
/* 204 */     if (o == null || o.getClass() != getClass()) return false; 
/* 205 */     Ellipse e = (Ellipse)o;
/* 206 */     return (this.x == e.x && this.y == e.y && this.width == e.width && this.height == e.height);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 211 */     int prime = 53;
/* 212 */     int result = 1;
/* 213 */     result = 53 * result + NumberUtils.floatToRawIntBits(this.height);
/* 214 */     result = 53 * result + NumberUtils.floatToRawIntBits(this.width);
/* 215 */     result = 53 * result + NumberUtils.floatToRawIntBits(this.x);
/* 216 */     result = 53 * result + NumberUtils.floatToRawIntBits(this.y);
/* 217 */     return result;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\math\Ellipse.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */