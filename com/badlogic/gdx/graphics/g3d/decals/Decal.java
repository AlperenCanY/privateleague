/*     */ package com.badlogic.gdx.graphics.g3d.decals;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.math.Quaternion;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.math.Vector3;
/*     */ import com.badlogic.gdx.utils.NumberUtils;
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
/*     */ public class Decal
/*     */ {
/*     */   private static final int VERTEX_SIZE = 6;
/*     */   public static final int SIZE = 24;
/*  41 */   private static Vector3 tmp = new Vector3();
/*  42 */   private static Vector3 tmp2 = new Vector3();
/*     */ 
/*     */   
/*     */   public int value;
/*     */   
/*  47 */   protected float[] vertices = new float[24];
/*  48 */   protected Vector3 position = new Vector3();
/*  49 */   protected Quaternion rotation = new Quaternion();
/*  50 */   protected Vector2 scale = new Vector2(1.0F, 1.0F);
/*  51 */   protected Color color = new Color();
/*     */ 
/*     */ 
/*     */   
/*  55 */   public Vector2 transformationOffset = null;
/*  56 */   protected Vector2 dimensions = new Vector2();
/*     */   
/*     */   protected DecalMaterial material;
/*     */   protected boolean updated = false;
/*     */   
/*     */   public Decal() {
/*  62 */     this.material = new DecalMaterial();
/*     */   }
/*     */   
/*     */   public Decal(DecalMaterial material) {
/*  66 */     this.material = material;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColor(float r, float g, float b, float a) {
/*  76 */     this.color.set(r, g, b, a);
/*  77 */     int intBits = (int)(255.0F * a) << 24 | (int)(255.0F * b) << 16 | (int)(255.0F * g) << 8 | (int)(255.0F * r);
/*  78 */     float color = NumberUtils.intToFloatColor(intBits);
/*  79 */     this.vertices[3] = color;
/*  80 */     this.vertices[9] = color;
/*  81 */     this.vertices[15] = color;
/*  82 */     this.vertices[21] = color;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColor(Color tint) {
/*  87 */     this.color.set(tint);
/*  88 */     float color = tint.toFloatBits();
/*  89 */     this.vertices[3] = color;
/*  90 */     this.vertices[9] = color;
/*  91 */     this.vertices[15] = color;
/*  92 */     this.vertices[21] = color;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPackedColor(float color) {
/*  98 */     Color.abgr8888ToColor(this.color, color);
/*  99 */     this.vertices[3] = color;
/* 100 */     this.vertices[9] = color;
/* 101 */     this.vertices[15] = color;
/* 102 */     this.vertices[21] = color;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRotationX(float angle) {
/* 109 */     this.rotation.set(Vector3.X, angle);
/* 110 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRotationY(float angle) {
/* 117 */     this.rotation.set(Vector3.Y, angle);
/* 118 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRotationZ(float angle) {
/* 125 */     this.rotation.set(Vector3.Z, angle);
/* 126 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rotateX(float angle) {
/* 133 */     rotator.set(Vector3.X, angle);
/* 134 */     this.rotation.mul(rotator);
/* 135 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rotateY(float angle) {
/* 142 */     rotator.set(Vector3.Y, angle);
/* 143 */     this.rotation.mul(rotator);
/* 144 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rotateZ(float angle) {
/* 151 */     rotator.set(Vector3.Z, angle);
/* 152 */     this.rotation.mul(rotator);
/* 153 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRotation(float yaw, float pitch, float roll) {
/* 161 */     this.rotation.setEulerAngles(yaw, pitch, roll);
/* 162 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRotation(Vector3 dir, Vector3 up) {
/* 169 */     tmp.set(up).crs(dir).nor();
/* 170 */     tmp2.set(dir).crs(tmp).nor();
/* 171 */     this.rotation.setFromAxes(tmp.x, tmp2.x, dir.x, tmp.y, tmp2.y, dir.y, tmp.z, tmp2.z, dir.z);
/* 172 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRotation(Quaternion q) {
/* 178 */     this.rotation.set(q);
/* 179 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Quaternion getRotation() {
/* 186 */     return this.rotation;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void translateX(float units) {
/* 193 */     this.position.x += units;
/* 194 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setX(float x) {
/* 201 */     this.position.x = x;
/* 202 */     this.updated = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getX() {
/* 207 */     return this.position.x;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void translateY(float units) {
/* 214 */     this.position.y += units;
/* 215 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setY(float y) {
/* 222 */     this.position.y = y;
/* 223 */     this.updated = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getY() {
/* 228 */     return this.position.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void translateZ(float units) {
/* 235 */     this.position.z += units;
/* 236 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setZ(float z) {
/* 243 */     this.position.z = z;
/* 244 */     this.updated = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getZ() {
/* 249 */     return this.position.z;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void translate(float x, float y, float z) {
/* 258 */     this.position.add(x, y, z);
/* 259 */     this.updated = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void translate(Vector3 trans) {
/* 264 */     this.position.add(trans);
/* 265 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPosition(float x, float y, float z) {
/* 274 */     this.position.set(x, y, z);
/* 275 */     this.updated = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPosition(Vector3 pos) {
/* 280 */     this.position.set(pos);
/* 281 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Color getColor() {
/* 288 */     return this.color;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Vector3 getPosition() {
/* 295 */     return this.position;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScaleX(float scale) {
/* 302 */     this.scale.x = scale;
/* 303 */     this.updated = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScaleX() {
/* 308 */     return this.scale.x;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScaleY(float scale) {
/* 315 */     this.scale.y = scale;
/* 316 */     this.updated = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScaleY() {
/* 321 */     return this.scale.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScale(float scaleX, float scaleY) {
/* 329 */     this.scale.set(scaleX, scaleY);
/* 330 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setScale(float scale) {
/* 337 */     this.scale.set(scale, scale);
/* 338 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWidth(float width) {
/* 345 */     this.dimensions.x = width;
/* 346 */     this.updated = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getWidth() {
/* 351 */     return this.dimensions.x;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setHeight(float height) {
/* 358 */     this.dimensions.y = height;
/* 359 */     this.updated = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getHeight() {
/* 364 */     return this.dimensions.y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDimensions(float width, float height) {
/* 372 */     this.dimensions.set(width, height);
/* 373 */     this.updated = false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float[] getVertices() {
/* 381 */     update();
/* 382 */     return this.vertices;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void update() {
/* 387 */     if (!this.updated) {
/* 388 */       resetVertices();
/* 389 */       transformVertices();
/*     */     } 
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
/*     */   protected void transformVertices() {
/*     */     float tx, ty;
/* 405 */     if (this.transformationOffset != null) {
/* 406 */       tx = -this.transformationOffset.x;
/* 407 */       ty = -this.transformationOffset.y;
/*     */     } else {
/* 409 */       tx = ty = 0.0F;
/*     */     } 
/*     */ 
/*     */     
/* 413 */     float x = (this.vertices[0] + tx) * this.scale.x;
/* 414 */     float y = (this.vertices[1] + ty) * this.scale.y;
/* 415 */     float z = this.vertices[2];
/*     */     
/* 417 */     this.vertices[0] = this.rotation.w * x + this.rotation.y * z - this.rotation.z * y;
/* 418 */     this.vertices[1] = this.rotation.w * y + this.rotation.z * x - this.rotation.x * z;
/* 419 */     this.vertices[2] = this.rotation.w * z + this.rotation.x * y - this.rotation.y * x;
/* 420 */     float w = -this.rotation.x * x - this.rotation.y * y - this.rotation.z * z;
/* 421 */     this.rotation.conjugate();
/* 422 */     x = this.vertices[0];
/* 423 */     y = this.vertices[1];
/* 424 */     z = this.vertices[2];
/* 425 */     this.vertices[0] = w * this.rotation.x + x * this.rotation.w + y * this.rotation.z - z * this.rotation.y;
/* 426 */     this.vertices[1] = w * this.rotation.y + y * this.rotation.w + z * this.rotation.x - x * this.rotation.z;
/* 427 */     this.vertices[2] = w * this.rotation.z + z * this.rotation.w + x * this.rotation.y - y * this.rotation.x;
/* 428 */     this.rotation.conjugate();
/*     */     
/* 430 */     this.vertices[0] = this.vertices[0] + this.position.x - tx;
/* 431 */     this.vertices[1] = this.vertices[1] + this.position.y - ty;
/* 432 */     this.vertices[2] = this.vertices[2] + this.position.z;
/*     */ 
/*     */     
/* 435 */     x = (this.vertices[6] + tx) * this.scale.x;
/* 436 */     y = (this.vertices[7] + ty) * this.scale.y;
/* 437 */     z = this.vertices[8];
/*     */     
/* 439 */     this.vertices[6] = this.rotation.w * x + this.rotation.y * z - this.rotation.z * y;
/* 440 */     this.vertices[7] = this.rotation.w * y + this.rotation.z * x - this.rotation.x * z;
/* 441 */     this.vertices[8] = this.rotation.w * z + this.rotation.x * y - this.rotation.y * x;
/* 442 */     w = -this.rotation.x * x - this.rotation.y * y - this.rotation.z * z;
/* 443 */     this.rotation.conjugate();
/* 444 */     x = this.vertices[6];
/* 445 */     y = this.vertices[7];
/* 446 */     z = this.vertices[8];
/* 447 */     this.vertices[6] = w * this.rotation.x + x * this.rotation.w + y * this.rotation.z - z * this.rotation.y;
/* 448 */     this.vertices[7] = w * this.rotation.y + y * this.rotation.w + z * this.rotation.x - x * this.rotation.z;
/* 449 */     this.vertices[8] = w * this.rotation.z + z * this.rotation.w + x * this.rotation.y - y * this.rotation.x;
/* 450 */     this.rotation.conjugate();
/*     */     
/* 452 */     this.vertices[6] = this.vertices[6] + this.position.x - tx;
/* 453 */     this.vertices[7] = this.vertices[7] + this.position.y - ty;
/* 454 */     this.vertices[8] = this.vertices[8] + this.position.z;
/*     */ 
/*     */     
/* 457 */     x = (this.vertices[12] + tx) * this.scale.x;
/* 458 */     y = (this.vertices[13] + ty) * this.scale.y;
/* 459 */     z = this.vertices[14];
/*     */     
/* 461 */     this.vertices[12] = this.rotation.w * x + this.rotation.y * z - this.rotation.z * y;
/* 462 */     this.vertices[13] = this.rotation.w * y + this.rotation.z * x - this.rotation.x * z;
/* 463 */     this.vertices[14] = this.rotation.w * z + this.rotation.x * y - this.rotation.y * x;
/* 464 */     w = -this.rotation.x * x - this.rotation.y * y - this.rotation.z * z;
/* 465 */     this.rotation.conjugate();
/* 466 */     x = this.vertices[12];
/* 467 */     y = this.vertices[13];
/* 468 */     z = this.vertices[14];
/* 469 */     this.vertices[12] = w * this.rotation.x + x * this.rotation.w + y * this.rotation.z - z * this.rotation.y;
/* 470 */     this.vertices[13] = w * this.rotation.y + y * this.rotation.w + z * this.rotation.x - x * this.rotation.z;
/* 471 */     this.vertices[14] = w * this.rotation.z + z * this.rotation.w + x * this.rotation.y - y * this.rotation.x;
/* 472 */     this.rotation.conjugate();
/*     */     
/* 474 */     this.vertices[12] = this.vertices[12] + this.position.x - tx;
/* 475 */     this.vertices[13] = this.vertices[13] + this.position.y - ty;
/* 476 */     this.vertices[14] = this.vertices[14] + this.position.z;
/*     */ 
/*     */     
/* 479 */     x = (this.vertices[18] + tx) * this.scale.x;
/* 480 */     y = (this.vertices[19] + ty) * this.scale.y;
/* 481 */     z = this.vertices[20];
/*     */     
/* 483 */     this.vertices[18] = this.rotation.w * x + this.rotation.y * z - this.rotation.z * y;
/* 484 */     this.vertices[19] = this.rotation.w * y + this.rotation.z * x - this.rotation.x * z;
/* 485 */     this.vertices[20] = this.rotation.w * z + this.rotation.x * y - this.rotation.y * x;
/* 486 */     w = -this.rotation.x * x - this.rotation.y * y - this.rotation.z * z;
/* 487 */     this.rotation.conjugate();
/* 488 */     x = this.vertices[18];
/* 489 */     y = this.vertices[19];
/* 490 */     z = this.vertices[20];
/* 491 */     this.vertices[18] = w * this.rotation.x + x * this.rotation.w + y * this.rotation.z - z * this.rotation.y;
/* 492 */     this.vertices[19] = w * this.rotation.y + y * this.rotation.w + z * this.rotation.x - x * this.rotation.z;
/* 493 */     this.vertices[20] = w * this.rotation.z + z * this.rotation.w + x * this.rotation.y - y * this.rotation.x;
/* 494 */     this.rotation.conjugate();
/*     */     
/* 496 */     this.vertices[18] = this.vertices[18] + this.position.x - tx;
/* 497 */     this.vertices[19] = this.vertices[19] + this.position.y - ty;
/* 498 */     this.vertices[20] = this.vertices[20] + this.position.z;
/* 499 */     this.updated = true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void resetVertices() {
/* 504 */     float left = -this.dimensions.x / 2.0F;
/* 505 */     float right = left + this.dimensions.x;
/* 506 */     float top = this.dimensions.y / 2.0F;
/* 507 */     float bottom = top - this.dimensions.y;
/*     */ 
/*     */     
/* 510 */     this.vertices[0] = left;
/* 511 */     this.vertices[1] = top;
/* 512 */     this.vertices[2] = 0.0F;
/*     */     
/* 514 */     this.vertices[6] = right;
/* 515 */     this.vertices[7] = top;
/* 516 */     this.vertices[8] = 0.0F;
/*     */     
/* 518 */     this.vertices[12] = left;
/* 519 */     this.vertices[13] = bottom;
/* 520 */     this.vertices[14] = 0.0F;
/*     */     
/* 522 */     this.vertices[18] = right;
/* 523 */     this.vertices[19] = bottom;
/* 524 */     this.vertices[20] = 0.0F;
/*     */     
/* 526 */     this.updated = false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateUVs() {
/* 531 */     TextureRegion tr = this.material.textureRegion;
/*     */     
/* 533 */     this.vertices[4] = tr.getU();
/* 534 */     this.vertices[5] = tr.getV();
/*     */     
/* 536 */     this.vertices[10] = tr.getU2();
/* 537 */     this.vertices[11] = tr.getV();
/*     */     
/* 539 */     this.vertices[16] = tr.getU();
/* 540 */     this.vertices[17] = tr.getV2();
/*     */     
/* 542 */     this.vertices[22] = tr.getU2();
/* 543 */     this.vertices[23] = tr.getV2();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTextureRegion(TextureRegion textureRegion) {
/* 550 */     this.material.textureRegion = textureRegion;
/* 551 */     updateUVs();
/*     */   }
/*     */ 
/*     */   
/*     */   public TextureRegion getTextureRegion() {
/* 556 */     return this.material.textureRegion;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBlending(int srcBlendFactor, int dstBlendFactor) {
/* 564 */     this.material.srcBlendFactor = srcBlendFactor;
/* 565 */     this.material.dstBlendFactor = dstBlendFactor;
/*     */   }
/*     */   
/*     */   public DecalMaterial getMaterial() {
/* 569 */     return this.material;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaterial(DecalMaterial material) {
/* 577 */     this.material = material;
/*     */   }
/*     */   
/* 580 */   static final Vector3 dir = new Vector3();
/*     */   public static final int X1 = 0;
/*     */   public static final int Y1 = 1;
/*     */   public static final int Z1 = 2;
/*     */   
/*     */   public void lookAt(Vector3 position, Vector3 up) {
/* 586 */     dir.set(position).sub(this.position).nor();
/* 587 */     setRotation(dir, up);
/*     */   }
/*     */ 
/*     */   
/*     */   public static final int C1 = 3;
/*     */   
/*     */   public static final int U1 = 4;
/*     */   
/*     */   public static final int V1 = 5;
/*     */   
/*     */   public static final int X2 = 6;
/*     */   
/*     */   public static final int Y2 = 7;
/*     */   public static final int Z2 = 8;
/*     */   public static final int C2 = 9;
/*     */   public static final int U2 = 10;
/*     */   public static final int V2 = 11;
/*     */   public static final int X3 = 12;
/*     */   public static final int Y3 = 13;
/*     */   public static final int Z3 = 14;
/*     */   public static final int C3 = 15;
/*     */   public static final int U3 = 16;
/*     */   public static final int V3 = 17;
/*     */   public static final int X4 = 18;
/*     */   public static final int Y4 = 19;
/*     */   public static final int Z4 = 20;
/*     */   public static final int C4 = 21;
/*     */   public static final int U4 = 22;
/*     */   public static final int V4 = 23;
/* 616 */   protected static Quaternion rotator = new Quaternion(0.0F, 0.0F, 0.0F, 0.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Decal newDecal(TextureRegion textureRegion) {
/* 623 */     return newDecal(textureRegion.getRegionWidth(), textureRegion.getRegionHeight(), textureRegion, -1, -1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Decal newDecal(TextureRegion textureRegion, boolean hasTransparency) {
/* 633 */     return newDecal(textureRegion.getRegionWidth(), textureRegion.getRegionHeight(), textureRegion, hasTransparency ? 770 : -1, hasTransparency ? 771 : -1);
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
/*     */   public static Decal newDecal(float width, float height, TextureRegion textureRegion) {
/* 647 */     return newDecal(width, height, textureRegion, -1, -1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Decal newDecal(float width, float height, TextureRegion textureRegion, boolean hasTransparency) {
/* 658 */     return newDecal(width, height, textureRegion, hasTransparency ? 770 : -1, hasTransparency ? 771 : -1);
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
/*     */   public static Decal newDecal(float width, float height, TextureRegion textureRegion, int srcBlendFactor, int dstBlendFactor) {
/* 671 */     Decal decal = new Decal();
/* 672 */     decal.setTextureRegion(textureRegion);
/* 673 */     decal.setBlending(srcBlendFactor, dstBlendFactor);
/* 674 */     decal.dimensions.x = width;
/* 675 */     decal.dimensions.y = height;
/* 676 */     decal.setColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 677 */     return decal;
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
/*     */   public static Decal newDecal(float width, float height, TextureRegion textureRegion, int srcBlendFactor, int dstBlendFactor, DecalMaterial material) {
/* 691 */     Decal decal = new Decal(material);
/* 692 */     decal.setTextureRegion(textureRegion);
/* 693 */     decal.setBlending(srcBlendFactor, dstBlendFactor);
/* 694 */     decal.dimensions.x = width;
/* 695 */     decal.dimensions.y = height;
/* 696 */     decal.setColor(1.0F, 1.0F, 1.0F, 1.0F);
/* 697 */     return decal;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\decals\Decal.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */