/*     */ package com.badlogic.gdx.math;
/*     */ 
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ public class Vector2
/*     */   implements Serializable, Vector<Vector2>
/*     */ {
/*     */   private static final long serialVersionUID = 913902788239530931L;
/*  29 */   public static final Vector2 X = new Vector2(1.0F, 0.0F);
/*  30 */   public static final Vector2 Y = new Vector2(0.0F, 1.0F);
/*  31 */   public static final Vector2 Zero = new Vector2(0.0F, 0.0F);
/*     */ 
/*     */   
/*     */   public float x;
/*     */ 
/*     */   
/*     */   public float y;
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2(float x, float y) {
/*  46 */     this.x = x;
/*  47 */     this.y = y;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2(Vector2 v) {
/*  53 */     set(v);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 cpy() {
/*  58 */     return new Vector2(this);
/*     */   }
/*     */   
/*     */   public static float len(float x, float y) {
/*  62 */     return (float)Math.sqrt((x * x + y * y));
/*     */   }
/*     */ 
/*     */   
/*     */   public float len() {
/*  67 */     return (float)Math.sqrt((this.x * this.x + this.y * this.y));
/*     */   }
/*     */   
/*     */   public static float len2(float x, float y) {
/*  71 */     return x * x + y * y;
/*     */   }
/*     */ 
/*     */   
/*     */   public float len2() {
/*  76 */     return this.x * this.x + this.y * this.y;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 set(Vector2 v) {
/*  81 */     this.x = v.x;
/*  82 */     this.y = v.y;
/*  83 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 set(float x, float y) {
/*  91 */     this.x = x;
/*  92 */     this.y = y;
/*  93 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 sub(Vector2 v) {
/*  98 */     this.x -= v.x;
/*  99 */     this.y -= v.y;
/* 100 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 sub(float x, float y) {
/* 108 */     this.x -= x;
/* 109 */     this.y -= y;
/* 110 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 nor() {
/* 115 */     float len = len();
/* 116 */     if (len != 0.0F) {
/* 117 */       this.x /= len;
/* 118 */       this.y /= len;
/*     */     } 
/* 120 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 add(Vector2 v) {
/* 125 */     this.x += v.x;
/* 126 */     this.y += v.y;
/* 127 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 add(float x, float y) {
/* 135 */     this.x += x;
/* 136 */     this.y += y;
/* 137 */     return this;
/*     */   }
/*     */   
/*     */   public static float dot(float x1, float y1, float x2, float y2) {
/* 141 */     return x1 * x2 + y1 * y2;
/*     */   }
/*     */ 
/*     */   
/*     */   public float dot(Vector2 v) {
/* 146 */     return this.x * v.x + this.y * v.y;
/*     */   }
/*     */   
/*     */   public float dot(float ox, float oy) {
/* 150 */     return this.x * ox + this.y * oy;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 scl(float scalar) {
/* 155 */     this.x *= scalar;
/* 156 */     this.y *= scalar;
/* 157 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 scl(float x, float y) {
/* 163 */     this.x *= x;
/* 164 */     this.y *= y;
/* 165 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 scl(Vector2 v) {
/* 170 */     this.x *= v.x;
/* 171 */     this.y *= v.y;
/* 172 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 mulAdd(Vector2 vec, float scalar) {
/* 177 */     this.x += vec.x * scalar;
/* 178 */     this.y += vec.y * scalar;
/* 179 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 mulAdd(Vector2 vec, Vector2 mulVec) {
/* 184 */     this.x += vec.x * mulVec.x;
/* 185 */     this.y += vec.y * mulVec.y;
/* 186 */     return this;
/*     */   }
/*     */   
/*     */   public static float dst(float x1, float y1, float x2, float y2) {
/* 190 */     float x_d = x2 - x1;
/* 191 */     float y_d = y2 - y1;
/* 192 */     return (float)Math.sqrt((x_d * x_d + y_d * y_d));
/*     */   }
/*     */ 
/*     */   
/*     */   public float dst(Vector2 v) {
/* 197 */     float x_d = v.x - this.x;
/* 198 */     float y_d = v.y - this.y;
/* 199 */     return (float)Math.sqrt((x_d * x_d + y_d * y_d));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float dst(float x, float y) {
/* 206 */     float x_d = x - this.x;
/* 207 */     float y_d = y - this.y;
/* 208 */     return (float)Math.sqrt((x_d * x_d + y_d * y_d));
/*     */   }
/*     */   
/*     */   public static float dst2(float x1, float y1, float x2, float y2) {
/* 212 */     float x_d = x2 - x1;
/* 213 */     float y_d = y2 - y1;
/* 214 */     return x_d * x_d + y_d * y_d;
/*     */   }
/*     */ 
/*     */   
/*     */   public float dst2(Vector2 v) {
/* 219 */     float x_d = v.x - this.x;
/* 220 */     float y_d = v.y - this.y;
/* 221 */     return x_d * x_d + y_d * y_d;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float dst2(float x, float y) {
/* 228 */     float x_d = x - this.x;
/* 229 */     float y_d = y - this.y;
/* 230 */     return x_d * x_d + y_d * y_d;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 limit(float limit) {
/* 235 */     return limit2(limit * limit);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 limit2(float limit2) {
/* 240 */     float len2 = len2();
/* 241 */     if (len2 > limit2) {
/* 242 */       return scl((float)Math.sqrt((limit2 / len2)));
/*     */     }
/* 244 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 clamp(float min, float max) {
/* 249 */     float len2 = len2();
/* 250 */     if (len2 == 0.0F) return this; 
/* 251 */     float max2 = max * max;
/* 252 */     if (len2 > max2) return scl((float)Math.sqrt((max2 / len2))); 
/* 253 */     float min2 = min * min;
/* 254 */     if (len2 < min2) return scl((float)Math.sqrt((min2 / len2))); 
/* 255 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 setLength(float len) {
/* 260 */     return setLength2(len * len);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 setLength2(float len2) {
/* 265 */     float oldLen2 = len2();
/* 266 */     return (oldLen2 == 0.0F || oldLen2 == len2) ? this : scl((float)Math.sqrt((len2 / oldLen2)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 273 */     return "(" + this.x + "," + this.y + ")";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 fromString(String v) {
/* 280 */     int s = v.indexOf(',', 1);
/* 281 */     if (s != -1 && v.charAt(0) == '(' && v.charAt(v.length() - 1) == ')') {
/*     */       try {
/* 283 */         float x = Float.parseFloat(v.substring(1, s));
/* 284 */         float y = Float.parseFloat(v.substring(s + 1, v.length() - 1));
/* 285 */         return set(x, y);
/* 286 */       } catch (NumberFormatException numberFormatException) {}
/*     */     }
/*     */ 
/*     */     
/* 290 */     throw new GdxRuntimeException("Malformed Vector2: " + v);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 mul(Matrix3 mat) {
/* 297 */     float x = this.x * mat.val[0] + this.y * mat.val[3] + mat.val[6];
/* 298 */     float y = this.x * mat.val[1] + this.y * mat.val[4] + mat.val[7];
/* 299 */     this.x = x;
/* 300 */     this.y = y;
/* 301 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float crs(Vector2 v) {
/* 308 */     return this.x * v.y - this.y * v.x;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float crs(float x, float y) {
/* 316 */     return this.x * y - this.y * x;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public float angle() {
/* 324 */     float angle = (float)Math.atan2(this.y, this.x) * 57.295776F;
/* 325 */     if (angle < 0.0F) angle += 360.0F; 
/* 326 */     return angle;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public float angle(Vector2 reference) {
/* 334 */     return (float)Math.atan2(crs(reference), dot(reference)) * 57.295776F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float angleDeg() {
/* 340 */     float angle = (float)Math.atan2(this.y, this.x) * 57.295776F;
/* 341 */     if (angle < 0.0F) angle += 360.0F; 
/* 342 */     return angle;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float angleDeg(Vector2 reference) {
/* 348 */     float angle = (float)Math.atan2(reference.crs(this), reference.dot(this)) * 57.295776F;
/* 349 */     if (angle < 0.0F) angle += 360.0F; 
/* 350 */     return angle;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float angleRad() {
/* 356 */     return (float)Math.atan2(this.y, this.x);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float angleRad(Vector2 reference) {
/* 362 */     return (float)Math.atan2(reference.crs(this), reference.dot(this));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public Vector2 setAngle(float degrees) {
/* 370 */     return setAngleRad(degrees * 0.017453292F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 setAngleDeg(float degrees) {
/* 376 */     return setAngleRad(degrees * 0.017453292F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 setAngleRad(float radians) {
/* 382 */     set(len(), 0.0F);
/* 383 */     rotateRad(radians);
/*     */     
/* 385 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public Vector2 rotate(float degrees) {
/* 393 */     return rotateRad(degrees * 0.017453292F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public Vector2 rotateAround(Vector2 reference, float degrees) {
/* 402 */     return sub(reference).rotateDeg(degrees).add(reference);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 rotateDeg(float degrees) {
/* 408 */     return rotateRad(degrees * 0.017453292F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 rotateRad(float radians) {
/* 414 */     float cos = (float)Math.cos(radians);
/* 415 */     float sin = (float)Math.sin(radians);
/*     */     
/* 417 */     float newX = this.x * cos - this.y * sin;
/* 418 */     float newY = this.x * sin + this.y * cos;
/*     */     
/* 420 */     this.x = newX;
/* 421 */     this.y = newY;
/*     */     
/* 423 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 rotateAroundDeg(Vector2 reference, float degrees) {
/* 430 */     return sub(reference).rotateDeg(degrees).add(reference);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector2 rotateAroundRad(Vector2 reference, float radians) {
/* 437 */     return sub(reference).rotateRad(radians).add(reference);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 rotate90(int dir) {
/* 442 */     float x = this.x;
/* 443 */     if (dir >= 0) {
/* 444 */       this.x = -this.y;
/* 445 */       this.y = x;
/*     */     } else {
/* 447 */       this.x = this.y;
/* 448 */       this.y = -x;
/*     */     } 
/* 450 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 lerp(Vector2 target, float alpha) {
/* 455 */     float invAlpha = 1.0F - alpha;
/* 456 */     this.x = this.x * invAlpha + target.x * alpha;
/* 457 */     this.y = this.y * invAlpha + target.y * alpha;
/* 458 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 interpolate(Vector2 target, float alpha, Interpolation interpolation) {
/* 463 */     return lerp(target, interpolation.apply(alpha));
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 setToRandomDirection() {
/* 468 */     float theta = MathUtils.random(0.0F, 6.2831855F);
/* 469 */     return set(MathUtils.cos(theta), MathUtils.sin(theta));
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 474 */     int prime = 31;
/* 475 */     int result = 1;
/* 476 */     result = 31 * result + NumberUtils.floatToIntBits(this.x);
/* 477 */     result = 31 * result + NumberUtils.floatToIntBits(this.y);
/* 478 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 483 */     if (this == obj) return true; 
/* 484 */     if (obj == null) return false; 
/* 485 */     if (getClass() != obj.getClass()) return false; 
/* 486 */     Vector2 other = (Vector2)obj;
/* 487 */     if (NumberUtils.floatToIntBits(this.x) != NumberUtils.floatToIntBits(other.x)) return false; 
/* 488 */     if (NumberUtils.floatToIntBits(this.y) != NumberUtils.floatToIntBits(other.y)) return false; 
/* 489 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean epsilonEquals(Vector2 other, float epsilon) {
/* 494 */     if (other == null) return false; 
/* 495 */     if (Math.abs(other.x - this.x) > epsilon) return false; 
/* 496 */     if (Math.abs(other.y - this.y) > epsilon) return false; 
/* 497 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean epsilonEquals(float x, float y, float epsilon) {
/* 503 */     if (Math.abs(x - this.x) > epsilon) return false; 
/* 504 */     if (Math.abs(y - this.y) > epsilon) return false; 
/* 505 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean epsilonEquals(Vector2 other) {
/* 512 */     return epsilonEquals(other, 1.0E-6F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean epsilonEquals(float x, float y) {
/* 520 */     return epsilonEquals(x, y, 1.0E-6F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isUnit() {
/* 525 */     return isUnit(1.0E-9F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isUnit(float margin) {
/* 530 */     return (Math.abs(len2() - 1.0F) < margin);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isZero() {
/* 535 */     return (this.x == 0.0F && this.y == 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isZero(float margin) {
/* 540 */     return (len2() < margin);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isOnLine(Vector2 other) {
/* 545 */     return MathUtils.isZero(this.x * other.y - this.y * other.x);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isOnLine(Vector2 other, float epsilon) {
/* 550 */     return MathUtils.isZero(this.x * other.y - this.y * other.x, epsilon);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCollinear(Vector2 other, float epsilon) {
/* 555 */     return (isOnLine(other, epsilon) && dot(other) > 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCollinear(Vector2 other) {
/* 560 */     return (isOnLine(other) && dot(other) > 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCollinearOpposite(Vector2 other, float epsilon) {
/* 565 */     return (isOnLine(other, epsilon) && dot(other) < 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCollinearOpposite(Vector2 other) {
/* 570 */     return (isOnLine(other) && dot(other) < 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPerpendicular(Vector2 vector) {
/* 575 */     return MathUtils.isZero(dot(vector));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPerpendicular(Vector2 vector, float epsilon) {
/* 580 */     return MathUtils.isZero(dot(vector), epsilon);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasSameDirection(Vector2 vector) {
/* 585 */     return (dot(vector) > 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasOppositeDirection(Vector2 vector) {
/* 590 */     return (dot(vector) < 0.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vector2 setZero() {
/* 595 */     this.x = 0.0F;
/* 596 */     this.y = 0.0F;
/* 597 */     return this;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\math\Vector2.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */