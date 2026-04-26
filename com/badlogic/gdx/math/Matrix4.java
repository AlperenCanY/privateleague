/*      */ package com.badlogic.gdx.math;
/*      */ 
/*      */ import java.io.Serializable;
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
/*      */ public class Matrix4
/*      */   implements Serializable
/*      */ {
/*      */   private static final long serialVersionUID = -2717655254359579617L;
/*      */   public static final int M00 = 0;
/*      */   public static final int M01 = 4;
/*      */   public static final int M02 = 8;
/*      */   public static final int M03 = 12;
/*      */   public static final int M10 = 1;
/*      */   public static final int M11 = 5;
/*      */   public static final int M12 = 9;
/*      */   public static final int M13 = 13;
/*      */   public static final int M20 = 2;
/*      */   public static final int M21 = 6;
/*      */   public static final int M22 = 10;
/*      */   public static final int M23 = 14;
/*      */   public static final int M30 = 3;
/*      */   public static final int M31 = 7;
/*      */   public static final int M32 = 11;
/*      */   public static final int M33 = 15;
/*   73 */   static final Quaternion quat = new Quaternion();
/*   74 */   static final Quaternion quat2 = new Quaternion();
/*   75 */   static final Vector3 l_vez = new Vector3();
/*   76 */   static final Vector3 l_vex = new Vector3();
/*   77 */   static final Vector3 l_vey = new Vector3();
/*   78 */   static final Vector3 tmpVec = new Vector3();
/*   79 */   static final Matrix4 tmpMat = new Matrix4();
/*   80 */   static final Vector3 right = new Vector3();
/*   81 */   static final Vector3 tmpForward = new Vector3();
/*   82 */   static final Vector3 tmpUp = new Vector3();
/*      */   
/*   84 */   public final float[] val = new float[16];
/*      */ 
/*      */   
/*      */   public Matrix4() {
/*   88 */     this.val[0] = 1.0F;
/*   89 */     this.val[5] = 1.0F;
/*   90 */     this.val[10] = 1.0F;
/*   91 */     this.val[15] = 1.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4(Matrix4 matrix) {
/*   97 */     set(matrix);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4(float[] values) {
/*  104 */     set(values);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4(Quaternion quaternion) {
/*  110 */     set(quaternion);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4(Vector3 position, Quaternion rotation, Vector3 scale) {
/*  118 */     set(position, rotation, scale);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 set(Matrix4 matrix) {
/*  125 */     return set(matrix.val);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 set(float[] values) {
/*  135 */     System.arraycopy(values, 0, this.val, 0, this.val.length);
/*  136 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 set(Quaternion quaternion) {
/*  143 */     return set(quaternion.x, quaternion.y, quaternion.z, quaternion.w);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 set(float quaternionX, float quaternionY, float quaternionZ, float quaternionW) {
/*  154 */     return set(0.0F, 0.0F, 0.0F, quaternionX, quaternionY, quaternionZ, quaternionW);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 set(Vector3 position, Quaternion orientation) {
/*  162 */     return set(position.x, position.y, position.z, orientation.x, orientation.y, orientation.z, orientation.w);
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
/*      */   public Matrix4 set(float translationX, float translationY, float translationZ, float quaternionX, float quaternionY, float quaternionZ, float quaternionW) {
/*  176 */     float xs = quaternionX * 2.0F, ys = quaternionY * 2.0F, zs = quaternionZ * 2.0F;
/*  177 */     float wx = quaternionW * xs, wy = quaternionW * ys, wz = quaternionW * zs;
/*  178 */     float xx = quaternionX * xs, xy = quaternionX * ys, xz = quaternionX * zs;
/*  179 */     float yy = quaternionY * ys, yz = quaternionY * zs, zz = quaternionZ * zs;
/*      */     
/*  181 */     this.val[0] = 1.0F - yy + zz;
/*  182 */     this.val[4] = xy - wz;
/*  183 */     this.val[8] = xz + wy;
/*  184 */     this.val[12] = translationX;
/*      */     
/*  186 */     this.val[1] = xy + wz;
/*  187 */     this.val[5] = 1.0F - xx + zz;
/*  188 */     this.val[9] = yz - wx;
/*  189 */     this.val[13] = translationY;
/*      */     
/*  191 */     this.val[2] = xz - wy;
/*  192 */     this.val[6] = yz + wx;
/*  193 */     this.val[10] = 1.0F - xx + yy;
/*  194 */     this.val[14] = translationZ;
/*      */     
/*  196 */     this.val[3] = 0.0F;
/*  197 */     this.val[7] = 0.0F;
/*  198 */     this.val[11] = 0.0F;
/*  199 */     this.val[15] = 1.0F;
/*  200 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 set(Vector3 position, Quaternion orientation, Vector3 scale) {
/*  209 */     return set(position.x, position.y, position.z, orientation.x, orientation.y, orientation.z, orientation.w, scale.x, scale.y, scale.z);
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
/*      */   public Matrix4 set(float translationX, float translationY, float translationZ, float quaternionX, float quaternionY, float quaternionZ, float quaternionW, float scaleX, float scaleY, float scaleZ) {
/*  227 */     float xs = quaternionX * 2.0F, ys = quaternionY * 2.0F, zs = quaternionZ * 2.0F;
/*  228 */     float wx = quaternionW * xs, wy = quaternionW * ys, wz = quaternionW * zs;
/*  229 */     float xx = quaternionX * xs, xy = quaternionX * ys, xz = quaternionX * zs;
/*  230 */     float yy = quaternionY * ys, yz = quaternionY * zs, zz = quaternionZ * zs;
/*      */     
/*  232 */     this.val[0] = scaleX * (1.0F - yy + zz);
/*  233 */     this.val[4] = scaleY * (xy - wz);
/*  234 */     this.val[8] = scaleZ * (xz + wy);
/*  235 */     this.val[12] = translationX;
/*      */     
/*  237 */     this.val[1] = scaleX * (xy + wz);
/*  238 */     this.val[5] = scaleY * (1.0F - xx + zz);
/*  239 */     this.val[9] = scaleZ * (yz - wx);
/*  240 */     this.val[13] = translationY;
/*      */     
/*  242 */     this.val[2] = scaleX * (xz - wy);
/*  243 */     this.val[6] = scaleY * (yz + wx);
/*  244 */     this.val[10] = scaleZ * (1.0F - xx + yy);
/*  245 */     this.val[14] = translationZ;
/*      */     
/*  247 */     this.val[3] = 0.0F;
/*  248 */     this.val[7] = 0.0F;
/*  249 */     this.val[11] = 0.0F;
/*  250 */     this.val[15] = 1.0F;
/*  251 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 set(Vector3 xAxis, Vector3 yAxis, Vector3 zAxis, Vector3 pos) {
/*  261 */     this.val[0] = xAxis.x;
/*  262 */     this.val[4] = xAxis.y;
/*  263 */     this.val[8] = xAxis.z;
/*  264 */     this.val[1] = yAxis.x;
/*  265 */     this.val[5] = yAxis.y;
/*  266 */     this.val[9] = yAxis.z;
/*  267 */     this.val[2] = zAxis.x;
/*  268 */     this.val[6] = zAxis.y;
/*  269 */     this.val[10] = zAxis.z;
/*  270 */     this.val[12] = pos.x;
/*  271 */     this.val[13] = pos.y;
/*  272 */     this.val[14] = pos.z;
/*  273 */     this.val[3] = 0.0F;
/*  274 */     this.val[7] = 0.0F;
/*  275 */     this.val[11] = 0.0F;
/*  276 */     this.val[15] = 1.0F;
/*  277 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix4 cpy() {
/*  282 */     return new Matrix4(this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 trn(Vector3 vector) {
/*  289 */     this.val[12] = this.val[12] + vector.x;
/*  290 */     this.val[13] = this.val[13] + vector.y;
/*  291 */     this.val[14] = this.val[14] + vector.z;
/*  292 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 trn(float x, float y, float z) {
/*  301 */     this.val[12] = this.val[12] + x;
/*  302 */     this.val[13] = this.val[13] + y;
/*  303 */     this.val[14] = this.val[14] + z;
/*  304 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public float[] getValues() {
/*  309 */     return this.val;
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
/*      */   public Matrix4 mul(Matrix4 matrix) {
/*  321 */     mul(this.val, matrix.val);
/*  322 */     return this;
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
/*      */   public Matrix4 mulLeft(Matrix4 matrix) {
/*  334 */     tmpMat.set(matrix);
/*  335 */     mul(tmpMat.val, this.val);
/*  336 */     return set(tmpMat);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 tra() {
/*  342 */     float m01 = this.val[4];
/*  343 */     float m02 = this.val[8];
/*  344 */     float m03 = this.val[12];
/*  345 */     float m12 = this.val[9];
/*  346 */     float m13 = this.val[13];
/*  347 */     float m23 = this.val[14];
/*  348 */     this.val[4] = this.val[1];
/*  349 */     this.val[8] = this.val[2];
/*  350 */     this.val[12] = this.val[3];
/*  351 */     this.val[1] = m01;
/*  352 */     this.val[9] = this.val[6];
/*  353 */     this.val[13] = this.val[7];
/*  354 */     this.val[2] = m02;
/*  355 */     this.val[6] = m12;
/*  356 */     this.val[14] = this.val[11];
/*  357 */     this.val[3] = m03;
/*  358 */     this.val[7] = m13;
/*  359 */     this.val[11] = m23;
/*  360 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 idt() {
/*  366 */     this.val[0] = 1.0F;
/*  367 */     this.val[4] = 0.0F;
/*  368 */     this.val[8] = 0.0F;
/*  369 */     this.val[12] = 0.0F;
/*  370 */     this.val[1] = 0.0F;
/*  371 */     this.val[5] = 1.0F;
/*  372 */     this.val[9] = 0.0F;
/*  373 */     this.val[13] = 0.0F;
/*  374 */     this.val[2] = 0.0F;
/*  375 */     this.val[6] = 0.0F;
/*  376 */     this.val[10] = 1.0F;
/*  377 */     this.val[14] = 0.0F;
/*  378 */     this.val[3] = 0.0F;
/*  379 */     this.val[7] = 0.0F;
/*  380 */     this.val[11] = 0.0F;
/*  381 */     this.val[15] = 1.0F;
/*  382 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 inv() {
/*  389 */     float l_det = this.val[3] * this.val[6] * this.val[9] * this.val[12] - this.val[2] * this.val[7] * this.val[9] * this.val[12] - this.val[3] * this.val[5] * this.val[10] * this.val[12] + this.val[1] * this.val[7] * this.val[10] * this.val[12] + this.val[2] * this.val[5] * this.val[11] * this.val[12] - this.val[1] * this.val[6] * this.val[11] * this.val[12] - this.val[3] * this.val[6] * this.val[8] * this.val[13] + this.val[2] * this.val[7] * this.val[8] * this.val[13] + this.val[3] * this.val[4] * this.val[10] * this.val[13] - this.val[0] * this.val[7] * this.val[10] * this.val[13] - this.val[2] * this.val[4] * this.val[11] * this.val[13] + this.val[0] * this.val[6] * this.val[11] * this.val[13] + this.val[3] * this.val[5] * this.val[8] * this.val[14] - this.val[1] * this.val[7] * this.val[8] * this.val[14] - this.val[3] * this.val[4] * this.val[9] * this.val[14] + this.val[0] * this.val[7] * this.val[9] * this.val[14] + this.val[1] * this.val[4] * this.val[11] * this.val[14] - this.val[0] * this.val[5] * this.val[11] * this.val[14] - this.val[2] * this.val[5] * this.val[8] * this.val[15] + this.val[1] * this.val[6] * this.val[8] * this.val[15] + this.val[2] * this.val[4] * this.val[9] * this.val[15] - this.val[0] * this.val[6] * this.val[9] * this.val[15] - this.val[1] * this.val[4] * this.val[10] * this.val[15] + this.val[0] * this.val[5] * this.val[10] * this.val[15];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  398 */     if (l_det == 0.0F) throw new RuntimeException("non-invertible matrix"); 
/*  399 */     float m00 = this.val[9] * this.val[14] * this.val[7] - this.val[13] * this.val[10] * this.val[7] + this.val[13] * this.val[6] * this.val[11] - this.val[5] * this.val[14] * this.val[11] - this.val[9] * this.val[6] * this.val[15] + this.val[5] * this.val[10] * this.val[15];
/*      */     
/*  401 */     float m01 = this.val[12] * this.val[10] * this.val[7] - this.val[8] * this.val[14] * this.val[7] - this.val[12] * this.val[6] * this.val[11] + this.val[4] * this.val[14] * this.val[11] + this.val[8] * this.val[6] * this.val[15] - this.val[4] * this.val[10] * this.val[15];
/*      */     
/*  403 */     float m02 = this.val[8] * this.val[13] * this.val[7] - this.val[12] * this.val[9] * this.val[7] + this.val[12] * this.val[5] * this.val[11] - this.val[4] * this.val[13] * this.val[11] - this.val[8] * this.val[5] * this.val[15] + this.val[4] * this.val[9] * this.val[15];
/*      */     
/*  405 */     float m03 = this.val[12] * this.val[9] * this.val[6] - this.val[8] * this.val[13] * this.val[6] - this.val[12] * this.val[5] * this.val[10] + this.val[4] * this.val[13] * this.val[10] + this.val[8] * this.val[5] * this.val[14] - this.val[4] * this.val[9] * this.val[14];
/*      */     
/*  407 */     float m10 = this.val[13] * this.val[10] * this.val[3] - this.val[9] * this.val[14] * this.val[3] - this.val[13] * this.val[2] * this.val[11] + this.val[1] * this.val[14] * this.val[11] + this.val[9] * this.val[2] * this.val[15] - this.val[1] * this.val[10] * this.val[15];
/*      */     
/*  409 */     float m11 = this.val[8] * this.val[14] * this.val[3] - this.val[12] * this.val[10] * this.val[3] + this.val[12] * this.val[2] * this.val[11] - this.val[0] * this.val[14] * this.val[11] - this.val[8] * this.val[2] * this.val[15] + this.val[0] * this.val[10] * this.val[15];
/*      */     
/*  411 */     float m12 = this.val[12] * this.val[9] * this.val[3] - this.val[8] * this.val[13] * this.val[3] - this.val[12] * this.val[1] * this.val[11] + this.val[0] * this.val[13] * this.val[11] + this.val[8] * this.val[1] * this.val[15] - this.val[0] * this.val[9] * this.val[15];
/*      */     
/*  413 */     float m13 = this.val[8] * this.val[13] * this.val[2] - this.val[12] * this.val[9] * this.val[2] + this.val[12] * this.val[1] * this.val[10] - this.val[0] * this.val[13] * this.val[10] - this.val[8] * this.val[1] * this.val[14] + this.val[0] * this.val[9] * this.val[14];
/*      */     
/*  415 */     float m20 = this.val[5] * this.val[14] * this.val[3] - this.val[13] * this.val[6] * this.val[3] + this.val[13] * this.val[2] * this.val[7] - this.val[1] * this.val[14] * this.val[7] - this.val[5] * this.val[2] * this.val[15] + this.val[1] * this.val[6] * this.val[15];
/*      */     
/*  417 */     float m21 = this.val[12] * this.val[6] * this.val[3] - this.val[4] * this.val[14] * this.val[3] - this.val[12] * this.val[2] * this.val[7] + this.val[0] * this.val[14] * this.val[7] + this.val[4] * this.val[2] * this.val[15] - this.val[0] * this.val[6] * this.val[15];
/*      */     
/*  419 */     float m22 = this.val[4] * this.val[13] * this.val[3] - this.val[12] * this.val[5] * this.val[3] + this.val[12] * this.val[1] * this.val[7] - this.val[0] * this.val[13] * this.val[7] - this.val[4] * this.val[1] * this.val[15] + this.val[0] * this.val[5] * this.val[15];
/*      */     
/*  421 */     float m23 = this.val[12] * this.val[5] * this.val[2] - this.val[4] * this.val[13] * this.val[2] - this.val[12] * this.val[1] * this.val[6] + this.val[0] * this.val[13] * this.val[6] + this.val[4] * this.val[1] * this.val[14] - this.val[0] * this.val[5] * this.val[14];
/*      */     
/*  423 */     float m30 = this.val[9] * this.val[6] * this.val[3] - this.val[5] * this.val[10] * this.val[3] - this.val[9] * this.val[2] * this.val[7] + this.val[1] * this.val[10] * this.val[7] + this.val[5] * this.val[2] * this.val[11] - this.val[1] * this.val[6] * this.val[11];
/*      */     
/*  425 */     float m31 = this.val[4] * this.val[10] * this.val[3] - this.val[8] * this.val[6] * this.val[3] + this.val[8] * this.val[2] * this.val[7] - this.val[0] * this.val[10] * this.val[7] - this.val[4] * this.val[2] * this.val[11] + this.val[0] * this.val[6] * this.val[11];
/*      */     
/*  427 */     float m32 = this.val[8] * this.val[5] * this.val[3] - this.val[4] * this.val[9] * this.val[3] - this.val[8] * this.val[1] * this.val[7] + this.val[0] * this.val[9] * this.val[7] + this.val[4] * this.val[1] * this.val[11] - this.val[0] * this.val[5] * this.val[11];
/*      */     
/*  429 */     float m33 = this.val[4] * this.val[9] * this.val[2] - this.val[8] * this.val[5] * this.val[2] + this.val[8] * this.val[1] * this.val[6] - this.val[0] * this.val[9] * this.val[6] - this.val[4] * this.val[1] * this.val[10] + this.val[0] * this.val[5] * this.val[10];
/*      */     
/*  431 */     float inv_det = 1.0F / l_det;
/*  432 */     this.val[0] = m00 * inv_det;
/*  433 */     this.val[1] = m10 * inv_det;
/*  434 */     this.val[2] = m20 * inv_det;
/*  435 */     this.val[3] = m30 * inv_det;
/*  436 */     this.val[4] = m01 * inv_det;
/*  437 */     this.val[5] = m11 * inv_det;
/*  438 */     this.val[6] = m21 * inv_det;
/*  439 */     this.val[7] = m31 * inv_det;
/*  440 */     this.val[8] = m02 * inv_det;
/*  441 */     this.val[9] = m12 * inv_det;
/*  442 */     this.val[10] = m22 * inv_det;
/*  443 */     this.val[11] = m32 * inv_det;
/*  444 */     this.val[12] = m03 * inv_det;
/*  445 */     this.val[13] = m13 * inv_det;
/*  446 */     this.val[14] = m23 * inv_det;
/*  447 */     this.val[15] = m33 * inv_det;
/*  448 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public float det() {
/*  453 */     return this.val[3] * this.val[6] * this.val[9] * this.val[12] - this.val[2] * this.val[7] * this.val[9] * this.val[12] - this.val[3] * this.val[5] * this.val[10] * this.val[12] + this.val[1] * this.val[7] * this.val[10] * this.val[12] + this.val[2] * this.val[5] * this.val[11] * this.val[12] - this.val[1] * this.val[6] * this.val[11] * this.val[12] - this.val[3] * this.val[6] * this.val[8] * this.val[13] + this.val[2] * this.val[7] * this.val[8] * this.val[13] + this.val[3] * this.val[4] * this.val[10] * this.val[13] - this.val[0] * this.val[7] * this.val[10] * this.val[13] - this.val[2] * this.val[4] * this.val[11] * this.val[13] + this.val[0] * this.val[6] * this.val[11] * this.val[13] + this.val[3] * this.val[5] * this.val[8] * this.val[14] - this.val[1] * this.val[7] * this.val[8] * this.val[14] - this.val[3] * this.val[4] * this.val[9] * this.val[14] + this.val[0] * this.val[7] * this.val[9] * this.val[14] + this.val[1] * this.val[4] * this.val[11] * this.val[14] - this.val[0] * this.val[5] * this.val[11] * this.val[14] - this.val[2] * this.val[5] * this.val[8] * this.val[15] + this.val[1] * this.val[6] * this.val[8] * this.val[15] + this.val[2] * this.val[4] * this.val[9] * this.val[15] - this.val[0] * this.val[6] * this.val[9] * this.val[15] - this.val[1] * this.val[4] * this.val[10] * this.val[15] + this.val[0] * this.val[5] * this.val[10] * this.val[15];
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
/*      */   public float det3x3() {
/*  466 */     return this.val[0] * this.val[5] * this.val[10] + this.val[4] * this.val[9] * this.val[2] + this.val[8] * this.val[1] * this.val[6] - this.val[0] * this.val[9] * this.val[6] - this.val[4] * this.val[1] * this.val[10] - this.val[8] * this.val[5] * this.val[2];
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
/*      */   public Matrix4 setToProjection(float near, float far, float fovy, float aspectRatio) {
/*  479 */     idt();
/*  480 */     float l_fd = (float)(1.0D / Math.tan(fovy * 0.017453292519943295D / 2.0D));
/*  481 */     float l_a1 = (far + near) / (near - far);
/*  482 */     float l_a2 = 2.0F * far * near / (near - far);
/*  483 */     this.val[0] = l_fd / aspectRatio;
/*  484 */     this.val[1] = 0.0F;
/*  485 */     this.val[2] = 0.0F;
/*  486 */     this.val[3] = 0.0F;
/*  487 */     this.val[4] = 0.0F;
/*  488 */     this.val[5] = l_fd;
/*  489 */     this.val[6] = 0.0F;
/*  490 */     this.val[7] = 0.0F;
/*  491 */     this.val[8] = 0.0F;
/*  492 */     this.val[9] = 0.0F;
/*  493 */     this.val[10] = l_a1;
/*  494 */     this.val[11] = -1.0F;
/*  495 */     this.val[12] = 0.0F;
/*  496 */     this.val[13] = 0.0F;
/*  497 */     this.val[14] = l_a2;
/*  498 */     this.val[15] = 0.0F;
/*  499 */     return this;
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
/*      */   public Matrix4 setToProjection(float left, float right, float bottom, float top, float near, float far) {
/*  513 */     float x = 2.0F * near / (right - left);
/*  514 */     float y = 2.0F * near / (top - bottom);
/*  515 */     float a = (right + left) / (right - left);
/*  516 */     float b = (top + bottom) / (top - bottom);
/*  517 */     float l_a1 = (far + near) / (near - far);
/*  518 */     float l_a2 = 2.0F * far * near / (near - far);
/*  519 */     this.val[0] = x;
/*  520 */     this.val[1] = 0.0F;
/*  521 */     this.val[2] = 0.0F;
/*  522 */     this.val[3] = 0.0F;
/*  523 */     this.val[4] = 0.0F;
/*  524 */     this.val[5] = y;
/*  525 */     this.val[6] = 0.0F;
/*  526 */     this.val[7] = 0.0F;
/*  527 */     this.val[8] = a;
/*  528 */     this.val[9] = b;
/*  529 */     this.val[10] = l_a1;
/*  530 */     this.val[11] = -1.0F;
/*  531 */     this.val[12] = 0.0F;
/*  532 */     this.val[13] = 0.0F;
/*  533 */     this.val[14] = l_a2;
/*  534 */     this.val[15] = 0.0F;
/*  535 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setToOrtho2D(float x, float y, float width, float height) {
/*  546 */     setToOrtho(x, x + width, y, y + height, 0.0F, 1.0F);
/*  547 */     return this;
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
/*      */   public Matrix4 setToOrtho2D(float x, float y, float width, float height, float near, float far) {
/*  560 */     setToOrtho(x, x + width, y, y + height, near, far);
/*  561 */     return this;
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
/*      */   public Matrix4 setToOrtho(float left, float right, float bottom, float top, float near, float far) {
/*  574 */     float x_orth = 2.0F / (right - left);
/*  575 */     float y_orth = 2.0F / (top - bottom);
/*  576 */     float z_orth = -2.0F / (far - near);
/*      */     
/*  578 */     float tx = -(right + left) / (right - left);
/*  579 */     float ty = -(top + bottom) / (top - bottom);
/*  580 */     float tz = -(far + near) / (far - near);
/*      */     
/*  582 */     this.val[0] = x_orth;
/*  583 */     this.val[1] = 0.0F;
/*  584 */     this.val[2] = 0.0F;
/*  585 */     this.val[3] = 0.0F;
/*  586 */     this.val[4] = 0.0F;
/*  587 */     this.val[5] = y_orth;
/*  588 */     this.val[6] = 0.0F;
/*  589 */     this.val[7] = 0.0F;
/*  590 */     this.val[8] = 0.0F;
/*  591 */     this.val[9] = 0.0F;
/*  592 */     this.val[10] = z_orth;
/*  593 */     this.val[11] = 0.0F;
/*  594 */     this.val[12] = tx;
/*  595 */     this.val[13] = ty;
/*  596 */     this.val[14] = tz;
/*  597 */     this.val[15] = 1.0F;
/*  598 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setTranslation(Vector3 vector) {
/*  605 */     this.val[12] = vector.x;
/*  606 */     this.val[13] = vector.y;
/*  607 */     this.val[14] = vector.z;
/*  608 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setTranslation(float x, float y, float z) {
/*  617 */     this.val[12] = x;
/*  618 */     this.val[13] = y;
/*  619 */     this.val[14] = z;
/*  620 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setToTranslation(Vector3 vector) {
/*  628 */     idt();
/*  629 */     this.val[12] = vector.x;
/*  630 */     this.val[13] = vector.y;
/*  631 */     this.val[14] = vector.z;
/*  632 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setToTranslation(float x, float y, float z) {
/*  642 */     idt();
/*  643 */     this.val[12] = x;
/*  644 */     this.val[13] = y;
/*  645 */     this.val[14] = z;
/*  646 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setToTranslationAndScaling(Vector3 translation, Vector3 scaling) {
/*  655 */     idt();
/*  656 */     this.val[12] = translation.x;
/*  657 */     this.val[13] = translation.y;
/*  658 */     this.val[14] = translation.z;
/*  659 */     this.val[0] = scaling.x;
/*  660 */     this.val[5] = scaling.y;
/*  661 */     this.val[10] = scaling.z;
/*  662 */     return this;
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
/*      */   public Matrix4 setToTranslationAndScaling(float translationX, float translationY, float translationZ, float scalingX, float scalingY, float scalingZ) {
/*  676 */     idt();
/*  677 */     this.val[12] = translationX;
/*  678 */     this.val[13] = translationY;
/*  679 */     this.val[14] = translationZ;
/*  680 */     this.val[0] = scalingX;
/*  681 */     this.val[5] = scalingY;
/*  682 */     this.val[10] = scalingZ;
/*  683 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setToRotation(Vector3 axis, float degrees) {
/*  691 */     if (degrees == 0.0F) {
/*  692 */       idt();
/*  693 */       return this;
/*      */     } 
/*  695 */     return set(quat.set(axis, degrees));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setToRotationRad(Vector3 axis, float radians) {
/*  703 */     if (radians == 0.0F) {
/*  704 */       idt();
/*  705 */       return this;
/*      */     } 
/*  707 */     return set(quat.setFromAxisRad(axis, radians));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setToRotation(float axisX, float axisY, float axisZ, float degrees) {
/*  717 */     if (degrees == 0.0F) {
/*  718 */       idt();
/*  719 */       return this;
/*      */     } 
/*  721 */     return set(quat.setFromAxis(axisX, axisY, axisZ, degrees));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setToRotationRad(float axisX, float axisY, float axisZ, float radians) {
/*  731 */     if (radians == 0.0F) {
/*  732 */       idt();
/*  733 */       return this;
/*      */     } 
/*  735 */     return set(quat.setFromAxisRad(axisX, axisY, axisZ, radians));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setToRotation(Vector3 v1, Vector3 v2) {
/*  743 */     return set(quat.setFromCross(v1, v2));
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
/*      */   public Matrix4 setToRotation(float x1, float y1, float z1, float x2, float y2, float z2) {
/*  755 */     return set(quat.setFromCross(x1, y1, z1, x2, y2, z2));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setFromEulerAngles(float yaw, float pitch, float roll) {
/*  764 */     quat.setEulerAngles(yaw, pitch, roll);
/*  765 */     return set(quat);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setFromEulerAnglesRad(float yaw, float pitch, float roll) {
/*  774 */     quat.setEulerAnglesRad(yaw, pitch, roll);
/*  775 */     return set(quat);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setToScaling(Vector3 vector) {
/*  782 */     idt();
/*  783 */     this.val[0] = vector.x;
/*  784 */     this.val[5] = vector.y;
/*  785 */     this.val[10] = vector.z;
/*  786 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setToScaling(float x, float y, float z) {
/*  795 */     idt();
/*  796 */     this.val[0] = x;
/*  797 */     this.val[5] = y;
/*  798 */     this.val[10] = z;
/*  799 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setToLookAt(Vector3 direction, Vector3 up) {
/*  809 */     l_vez.set(direction).nor();
/*  810 */     l_vex.set(direction).crs(up).nor();
/*  811 */     l_vey.set(l_vex).crs(l_vez).nor();
/*  812 */     idt();
/*  813 */     this.val[0] = l_vex.x;
/*  814 */     this.val[4] = l_vex.y;
/*  815 */     this.val[8] = l_vex.z;
/*  816 */     this.val[1] = l_vey.x;
/*  817 */     this.val[5] = l_vey.y;
/*  818 */     this.val[9] = l_vey.z;
/*  819 */     this.val[2] = -l_vez.x;
/*  820 */     this.val[6] = -l_vez.y;
/*  821 */     this.val[10] = -l_vez.z;
/*  822 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 setToLookAt(Vector3 position, Vector3 target, Vector3 up) {
/*  832 */     tmpVec.set(target).sub(position);
/*  833 */     setToLookAt(tmpVec, up);
/*  834 */     mul(tmpMat.setToTranslation(-position.x, -position.y, -position.z));
/*  835 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix4 setToWorld(Vector3 position, Vector3 forward, Vector3 up) {
/*  840 */     tmpForward.set(forward).nor();
/*  841 */     right.set(tmpForward).crs(up).nor();
/*  842 */     tmpUp.set(right).crs(tmpForward).nor();
/*  843 */     set(right, tmpUp, tmpForward.scl(-1.0F), position);
/*  844 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 lerp(Matrix4 matrix, float alpha) {
/*  852 */     for (int i = 0; i < 16; i++)
/*  853 */       this.val[i] = this.val[i] * (1.0F - alpha) + matrix.val[i] * alpha; 
/*  854 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 avg(Matrix4 other, float w) {
/*  863 */     getScale(tmpVec);
/*  864 */     other.getScale(tmpForward);
/*      */     
/*  866 */     getRotation(quat);
/*  867 */     other.getRotation(quat2);
/*      */     
/*  869 */     getTranslation(tmpUp);
/*  870 */     other.getTranslation(right);
/*      */     
/*  872 */     setToScaling(tmpVec.scl(w).add(tmpForward.scl(1.0F - w)));
/*  873 */     rotate(quat.slerp(quat2, 1.0F - w));
/*  874 */     setTranslation(tmpUp.scl(w).add(right.scl(1.0F - w)));
/*  875 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 avg(Matrix4[] t) {
/*  883 */     float w = 1.0F / t.length;
/*      */     
/*  885 */     tmpVec.set(t[0].getScale(tmpUp).scl(w));
/*  886 */     quat.set(t[0].getRotation(quat2).exp(w));
/*  887 */     tmpForward.set(t[0].getTranslation(tmpUp).scl(w));
/*      */     
/*  889 */     for (int i = 1; i < t.length; i++) {
/*  890 */       tmpVec.add(t[i].getScale(tmpUp).scl(w));
/*  891 */       quat.mul(t[i].getRotation(quat2).exp(w));
/*  892 */       tmpForward.add(t[i].getTranslation(tmpUp).scl(w));
/*      */     } 
/*  894 */     quat.nor();
/*      */     
/*  896 */     setToScaling(tmpVec);
/*  897 */     rotate(quat);
/*  898 */     setTranslation(tmpForward);
/*  899 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 avg(Matrix4[] t, float[] w) {
/*  909 */     tmpVec.set(t[0].getScale(tmpUp).scl(w[0]));
/*  910 */     quat.set(t[0].getRotation(quat2).exp(w[0]));
/*  911 */     tmpForward.set(t[0].getTranslation(tmpUp).scl(w[0]));
/*      */     
/*  913 */     for (int i = 1; i < t.length; i++) {
/*  914 */       tmpVec.add(t[i].getScale(tmpUp).scl(w[i]));
/*  915 */       quat.mul(t[i].getRotation(quat2).exp(w[i]));
/*  916 */       tmpForward.add(t[i].getTranslation(tmpUp).scl(w[i]));
/*      */     } 
/*  918 */     quat.nor();
/*      */     
/*  920 */     setToScaling(tmpVec);
/*  921 */     rotate(quat);
/*  922 */     setTranslation(tmpForward);
/*  923 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 set(Matrix3 mat) {
/*  929 */     this.val[0] = mat.val[0];
/*  930 */     this.val[1] = mat.val[1];
/*  931 */     this.val[2] = mat.val[2];
/*  932 */     this.val[3] = 0.0F;
/*  933 */     this.val[4] = mat.val[3];
/*  934 */     this.val[5] = mat.val[4];
/*  935 */     this.val[6] = mat.val[5];
/*  936 */     this.val[7] = 0.0F;
/*  937 */     this.val[8] = 0.0F;
/*  938 */     this.val[9] = 0.0F;
/*  939 */     this.val[10] = 1.0F;
/*  940 */     this.val[11] = 0.0F;
/*  941 */     this.val[12] = mat.val[6];
/*  942 */     this.val[13] = mat.val[7];
/*  943 */     this.val[14] = 0.0F;
/*  944 */     this.val[15] = mat.val[8];
/*  945 */     return this;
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
/*      */   public Matrix4 set(Affine2 affine) {
/*  959 */     this.val[0] = affine.m00;
/*  960 */     this.val[1] = affine.m10;
/*  961 */     this.val[2] = 0.0F;
/*  962 */     this.val[3] = 0.0F;
/*  963 */     this.val[4] = affine.m01;
/*  964 */     this.val[5] = affine.m11;
/*  965 */     this.val[6] = 0.0F;
/*  966 */     this.val[7] = 0.0F;
/*  967 */     this.val[8] = 0.0F;
/*  968 */     this.val[9] = 0.0F;
/*  969 */     this.val[10] = 1.0F;
/*  970 */     this.val[11] = 0.0F;
/*  971 */     this.val[12] = affine.m02;
/*  972 */     this.val[13] = affine.m12;
/*  973 */     this.val[14] = 0.0F;
/*  974 */     this.val[15] = 1.0F;
/*  975 */     return this;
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
/*      */   public Matrix4 setAsAffine(Affine2 affine) {
/*  990 */     this.val[0] = affine.m00;
/*  991 */     this.val[1] = affine.m10;
/*  992 */     this.val[4] = affine.m01;
/*  993 */     this.val[5] = affine.m11;
/*  994 */     this.val[12] = affine.m02;
/*  995 */     this.val[13] = affine.m12;
/*  996 */     return this;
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
/*      */   public Matrix4 setAsAffine(Matrix4 mat) {
/* 1010 */     this.val[0] = mat.val[0];
/* 1011 */     this.val[1] = mat.val[1];
/* 1012 */     this.val[4] = mat.val[4];
/* 1013 */     this.val[5] = mat.val[5];
/* 1014 */     this.val[12] = mat.val[12];
/* 1015 */     this.val[13] = mat.val[13];
/* 1016 */     return this;
/*      */   }
/*      */   
/*      */   public Matrix4 scl(Vector3 scale) {
/* 1020 */     this.val[0] = this.val[0] * scale.x;
/* 1021 */     this.val[5] = this.val[5] * scale.y;
/* 1022 */     this.val[10] = this.val[10] * scale.z;
/* 1023 */     return this;
/*      */   }
/*      */   
/*      */   public Matrix4 scl(float x, float y, float z) {
/* 1027 */     this.val[0] = this.val[0] * x;
/* 1028 */     this.val[5] = this.val[5] * y;
/* 1029 */     this.val[10] = this.val[10] * z;
/* 1030 */     return this;
/*      */   }
/*      */   
/*      */   public Matrix4 scl(float scale) {
/* 1034 */     this.val[0] = this.val[0] * scale;
/* 1035 */     this.val[5] = this.val[5] * scale;
/* 1036 */     this.val[10] = this.val[10] * scale;
/* 1037 */     return this;
/*      */   }
/*      */   
/*      */   public Vector3 getTranslation(Vector3 position) {
/* 1041 */     position.x = this.val[12];
/* 1042 */     position.y = this.val[13];
/* 1043 */     position.z = this.val[14];
/* 1044 */     return position;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion getRotation(Quaternion rotation, boolean normalizeAxes) {
/* 1052 */     return rotation.setFromMatrix(normalizeAxes, this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Quaternion getRotation(Quaternion rotation) {
/* 1059 */     return rotation.setFromMatrix(this);
/*      */   }
/*      */ 
/*      */   
/*      */   public float getScaleXSquared() {
/* 1064 */     return this.val[0] * this.val[0] + this.val[4] * this.val[4] + this.val[8] * this.val[8];
/*      */   }
/*      */ 
/*      */   
/*      */   public float getScaleYSquared() {
/* 1069 */     return this.val[1] * this.val[1] + this.val[5] * this.val[5] + this.val[9] * this.val[9];
/*      */   }
/*      */ 
/*      */   
/*      */   public float getScaleZSquared() {
/* 1074 */     return this.val[2] * this.val[2] + this.val[6] * this.val[6] + this.val[10] * this.val[10];
/*      */   }
/*      */ 
/*      */   
/*      */   public float getScaleX() {
/* 1079 */     return (MathUtils.isZero(this.val[4]) && MathUtils.isZero(this.val[8])) ? Math.abs(this.val[0]) : 
/* 1080 */       (float)Math.sqrt(getScaleXSquared());
/*      */   }
/*      */ 
/*      */   
/*      */   public float getScaleY() {
/* 1085 */     return (MathUtils.isZero(this.val[1]) && MathUtils.isZero(this.val[9])) ? Math.abs(this.val[5]) : 
/* 1086 */       (float)Math.sqrt(getScaleYSquared());
/*      */   }
/*      */ 
/*      */   
/*      */   public float getScaleZ() {
/* 1091 */     return (MathUtils.isZero(this.val[2]) && MathUtils.isZero(this.val[6])) ? Math.abs(this.val[10]) : 
/* 1092 */       (float)Math.sqrt(getScaleZSquared());
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Vector3 getScale(Vector3 scale) {
/* 1098 */     return scale.set(getScaleX(), getScaleY(), getScaleZ());
/*      */   }
/*      */ 
/*      */   
/*      */   public Matrix4 toNormalMatrix() {
/* 1103 */     this.val[12] = 0.0F;
/* 1104 */     this.val[13] = 0.0F;
/* 1105 */     this.val[14] = 0.0F;
/* 1106 */     return inv().tra();
/*      */   }
/*      */   
/*      */   public String toString() {
/* 1110 */     return "[" + this.val[0] + "|" + this.val[4] + "|" + this.val[8] + "|" + this.val[12] + "]\n[" + this.val[1] + "|" + this.val[5] + "|" + this.val[9] + "|" + this.val[13] + "]\n[" + this.val[2] + "|" + this.val[6] + "|" + this.val[10] + "|" + this.val[14] + "]\n[" + this.val[3] + "|" + this.val[7] + "|" + this.val[11] + "|" + this.val[15] + "]\n";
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
/*      */   public static native void mulVec(float[] paramArrayOffloat1, float[] paramArrayOffloat2, int paramInt1, int paramInt2, int paramInt3);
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
/*      */   public static native void prj(float[] paramArrayOffloat1, float[] paramArrayOffloat2, int paramInt1, int paramInt2, int paramInt3);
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
/*      */   public static native void rot(float[] paramArrayOffloat1, float[] paramArrayOffloat2, int paramInt1, int paramInt2, int paramInt3);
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
/*      */   public static void mul(float[] mata, float[] matb) {
/* 1250 */     float m00 = mata[0] * matb[0] + mata[4] * matb[1] + mata[8] * matb[2] + mata[12] * matb[3];
/* 1251 */     float m01 = mata[0] * matb[4] + mata[4] * matb[5] + mata[8] * matb[6] + mata[12] * matb[7];
/* 1252 */     float m02 = mata[0] * matb[8] + mata[4] * matb[9] + mata[8] * matb[10] + mata[12] * matb[11];
/* 1253 */     float m03 = mata[0] * matb[12] + mata[4] * matb[13] + mata[8] * matb[14] + mata[12] * matb[15];
/* 1254 */     float m10 = mata[1] * matb[0] + mata[5] * matb[1] + mata[9] * matb[2] + mata[13] * matb[3];
/* 1255 */     float m11 = mata[1] * matb[4] + mata[5] * matb[5] + mata[9] * matb[6] + mata[13] * matb[7];
/* 1256 */     float m12 = mata[1] * matb[8] + mata[5] * matb[9] + mata[9] * matb[10] + mata[13] * matb[11];
/* 1257 */     float m13 = mata[1] * matb[12] + mata[5] * matb[13] + mata[9] * matb[14] + mata[13] * matb[15];
/* 1258 */     float m20 = mata[2] * matb[0] + mata[6] * matb[1] + mata[10] * matb[2] + mata[14] * matb[3];
/* 1259 */     float m21 = mata[2] * matb[4] + mata[6] * matb[5] + mata[10] * matb[6] + mata[14] * matb[7];
/* 1260 */     float m22 = mata[2] * matb[8] + mata[6] * matb[9] + mata[10] * matb[10] + mata[14] * matb[11];
/* 1261 */     float m23 = mata[2] * matb[12] + mata[6] * matb[13] + mata[10] * matb[14] + mata[14] * matb[15];
/* 1262 */     float m30 = mata[3] * matb[0] + mata[7] * matb[1] + mata[11] * matb[2] + mata[15] * matb[3];
/* 1263 */     float m31 = mata[3] * matb[4] + mata[7] * matb[5] + mata[11] * matb[6] + mata[15] * matb[7];
/* 1264 */     float m32 = mata[3] * matb[8] + mata[7] * matb[9] + mata[11] * matb[10] + mata[15] * matb[11];
/* 1265 */     float m33 = mata[3] * matb[12] + mata[7] * matb[13] + mata[11] * matb[14] + mata[15] * matb[15];
/* 1266 */     mata[0] = m00;
/* 1267 */     mata[1] = m10;
/* 1268 */     mata[2] = m20;
/* 1269 */     mata[3] = m30;
/* 1270 */     mata[4] = m01;
/* 1271 */     mata[5] = m11;
/* 1272 */     mata[6] = m21;
/* 1273 */     mata[7] = m31;
/* 1274 */     mata[8] = m02;
/* 1275 */     mata[9] = m12;
/* 1276 */     mata[10] = m22;
/* 1277 */     mata[11] = m32;
/* 1278 */     mata[12] = m03;
/* 1279 */     mata[13] = m13;
/* 1280 */     mata[14] = m23;
/* 1281 */     mata[15] = m33;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void mulVec(float[] mat, float[] vec) {
/* 1291 */     float x = vec[0] * mat[0] + vec[1] * mat[4] + vec[2] * mat[8] + mat[12];
/* 1292 */     float y = vec[0] * mat[1] + vec[1] * mat[5] + vec[2] * mat[9] + mat[13];
/* 1293 */     float z = vec[0] * mat[2] + vec[1] * mat[6] + vec[2] * mat[10] + mat[14];
/* 1294 */     vec[0] = x;
/* 1295 */     vec[1] = y;
/* 1296 */     vec[2] = z;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void prj(float[] mat, float[] vec) {
/* 1306 */     float inv_w = 1.0F / (vec[0] * mat[3] + vec[1] * mat[7] + vec[2] * mat[11] + mat[15]);
/* 1307 */     float x = (vec[0] * mat[0] + vec[1] * mat[4] + vec[2] * mat[8] + mat[12]) * inv_w;
/* 1308 */     float y = (vec[0] * mat[1] + vec[1] * mat[5] + vec[2] * mat[9] + mat[13]) * inv_w;
/* 1309 */     float z = (vec[0] * mat[2] + vec[1] * mat[6] + vec[2] * mat[10] + mat[14]) * inv_w;
/* 1310 */     vec[0] = x;
/* 1311 */     vec[1] = y;
/* 1312 */     vec[2] = z;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void rot(float[] mat, float[] vec) {
/* 1322 */     float x = vec[0] * mat[0] + vec[1] * mat[4] + vec[2] * mat[8];
/* 1323 */     float y = vec[0] * mat[1] + vec[1] * mat[5] + vec[2] * mat[9];
/* 1324 */     float z = vec[0] * mat[2] + vec[1] * mat[6] + vec[2] * mat[10];
/* 1325 */     vec[0] = x;
/* 1326 */     vec[1] = y;
/* 1327 */     vec[2] = z;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean inv(float[] values) {
/* 1335 */     float l_det = det(values);
/* 1336 */     if (l_det == 0.0F) return false; 
/* 1337 */     float m00 = values[9] * values[14] * values[7] - values[13] * values[10] * values[7] + values[13] * values[6] * values[11] - values[5] * values[14] * values[11] - values[9] * values[6] * values[15] + values[5] * values[10] * values[15];
/*      */ 
/*      */     
/* 1340 */     float m01 = values[12] * values[10] * values[7] - values[8] * values[14] * values[7] - values[12] * values[6] * values[11] + values[4] * values[14] * values[11] + values[8] * values[6] * values[15] - values[4] * values[10] * values[15];
/*      */ 
/*      */     
/* 1343 */     float m02 = values[8] * values[13] * values[7] - values[12] * values[9] * values[7] + values[12] * values[5] * values[11] - values[4] * values[13] * values[11] - values[8] * values[5] * values[15] + values[4] * values[9] * values[15];
/*      */ 
/*      */     
/* 1346 */     float m03 = values[12] * values[9] * values[6] - values[8] * values[13] * values[6] - values[12] * values[5] * values[10] + values[4] * values[13] * values[10] + values[8] * values[5] * values[14] - values[4] * values[9] * values[14];
/*      */ 
/*      */     
/* 1349 */     float m10 = values[13] * values[10] * values[3] - values[9] * values[14] * values[3] - values[13] * values[2] * values[11] + values[1] * values[14] * values[11] + values[9] * values[2] * values[15] - values[1] * values[10] * values[15];
/*      */ 
/*      */     
/* 1352 */     float m11 = values[8] * values[14] * values[3] - values[12] * values[10] * values[3] + values[12] * values[2] * values[11] - values[0] * values[14] * values[11] - values[8] * values[2] * values[15] + values[0] * values[10] * values[15];
/*      */ 
/*      */     
/* 1355 */     float m12 = values[12] * values[9] * values[3] - values[8] * values[13] * values[3] - values[12] * values[1] * values[11] + values[0] * values[13] * values[11] + values[8] * values[1] * values[15] - values[0] * values[9] * values[15];
/*      */ 
/*      */     
/* 1358 */     float m13 = values[8] * values[13] * values[2] - values[12] * values[9] * values[2] + values[12] * values[1] * values[10] - values[0] * values[13] * values[10] - values[8] * values[1] * values[14] + values[0] * values[9] * values[14];
/*      */ 
/*      */     
/* 1361 */     float m20 = values[5] * values[14] * values[3] - values[13] * values[6] * values[3] + values[13] * values[2] * values[7] - values[1] * values[14] * values[7] - values[5] * values[2] * values[15] + values[1] * values[6] * values[15];
/*      */ 
/*      */     
/* 1364 */     float m21 = values[12] * values[6] * values[3] - values[4] * values[14] * values[3] - values[12] * values[2] * values[7] + values[0] * values[14] * values[7] + values[4] * values[2] * values[15] - values[0] * values[6] * values[15];
/*      */ 
/*      */     
/* 1367 */     float m22 = values[4] * values[13] * values[3] - values[12] * values[5] * values[3] + values[12] * values[1] * values[7] - values[0] * values[13] * values[7] - values[4] * values[1] * values[15] + values[0] * values[5] * values[15];
/*      */ 
/*      */     
/* 1370 */     float m23 = values[12] * values[5] * values[2] - values[4] * values[13] * values[2] - values[12] * values[1] * values[6] + values[0] * values[13] * values[6] + values[4] * values[1] * values[14] - values[0] * values[5] * values[14];
/*      */ 
/*      */     
/* 1373 */     float m30 = values[9] * values[6] * values[3] - values[5] * values[10] * values[3] - values[9] * values[2] * values[7] + values[1] * values[10] * values[7] + values[5] * values[2] * values[11] - values[1] * values[6] * values[11];
/*      */ 
/*      */     
/* 1376 */     float m31 = values[4] * values[10] * values[3] - values[8] * values[6] * values[3] + values[8] * values[2] * values[7] - values[0] * values[10] * values[7] - values[4] * values[2] * values[11] + values[0] * values[6] * values[11];
/*      */ 
/*      */     
/* 1379 */     float m32 = values[8] * values[5] * values[3] - values[4] * values[9] * values[3] - values[8] * values[1] * values[7] + values[0] * values[9] * values[7] + values[4] * values[1] * values[11] - values[0] * values[5] * values[11];
/*      */ 
/*      */     
/* 1382 */     float m33 = values[4] * values[9] * values[2] - values[8] * values[5] * values[2] + values[8] * values[1] * values[6] - values[0] * values[9] * values[6] - values[4] * values[1] * values[10] + values[0] * values[5] * values[10];
/*      */ 
/*      */     
/* 1385 */     float inv_det = 1.0F / l_det;
/* 1386 */     values[0] = m00 * inv_det;
/* 1387 */     values[1] = m10 * inv_det;
/* 1388 */     values[2] = m20 * inv_det;
/* 1389 */     values[3] = m30 * inv_det;
/* 1390 */     values[4] = m01 * inv_det;
/* 1391 */     values[5] = m11 * inv_det;
/* 1392 */     values[6] = m21 * inv_det;
/* 1393 */     values[7] = m31 * inv_det;
/* 1394 */     values[8] = m02 * inv_det;
/* 1395 */     values[9] = m12 * inv_det;
/* 1396 */     values[10] = m22 * inv_det;
/* 1397 */     values[11] = m32 * inv_det;
/* 1398 */     values[12] = m03 * inv_det;
/* 1399 */     values[13] = m13 * inv_det;
/* 1400 */     values[14] = m23 * inv_det;
/* 1401 */     values[15] = m33 * inv_det;
/* 1402 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static float det(float[] values) {
/* 1410 */     return values[3] * values[6] * values[9] * values[12] - values[2] * values[7] * values[9] * values[12] - values[3] * values[5] * values[10] * values[12] + values[1] * values[7] * values[10] * values[12] + values[2] * values[5] * values[11] * values[12] - values[1] * values[6] * values[11] * values[12] - values[3] * values[6] * values[8] * values[13] + values[2] * values[7] * values[8] * values[13] + values[3] * values[4] * values[10] * values[13] - values[0] * values[7] * values[10] * values[13] - values[2] * values[4] * values[11] * values[13] + values[0] * values[6] * values[11] * values[13] + values[3] * values[5] * values[8] * values[14] - values[1] * values[7] * values[8] * values[14] - values[3] * values[4] * values[9] * values[14] + values[0] * values[7] * values[9] * values[14] + values[1] * values[4] * values[11] * values[14] - values[0] * values[5] * values[11] * values[14] - values[2] * values[5] * values[8] * values[15] + values[1] * values[6] * values[8] * values[15] + values[2] * values[4] * values[9] * values[15] - values[0] * values[6] * values[9] * values[15] - values[1] * values[4] * values[10] * values[15] + values[0] * values[5] * values[10] * values[15];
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
/*      */   public Matrix4 translate(Vector3 translation) {
/* 1427 */     return translate(translation.x, translation.y, translation.z);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 translate(float x, float y, float z) {
/* 1437 */     this.val[12] = this.val[12] + this.val[0] * x + this.val[4] * y + this.val[8] * z;
/* 1438 */     this.val[13] = this.val[13] + this.val[1] * x + this.val[5] * y + this.val[9] * z;
/* 1439 */     this.val[14] = this.val[14] + this.val[2] * x + this.val[6] * y + this.val[10] * z;
/* 1440 */     this.val[15] = this.val[15] + this.val[3] * x + this.val[7] * y + this.val[11] * z;
/* 1441 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 rotate(Vector3 axis, float degrees) {
/* 1450 */     if (degrees == 0.0F) return this; 
/* 1451 */     quat.set(axis, degrees);
/* 1452 */     return rotate(quat);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 rotateRad(Vector3 axis, float radians) {
/* 1461 */     if (radians == 0.0F) return this; 
/* 1462 */     quat.setFromAxisRad(axis, radians);
/* 1463 */     return rotate(quat);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 rotate(float axisX, float axisY, float axisZ, float degrees) {
/* 1474 */     if (degrees == 0.0F) return this; 
/* 1475 */     quat.setFromAxis(axisX, axisY, axisZ, degrees);
/* 1476 */     return rotate(quat);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 rotateRad(float axisX, float axisY, float axisZ, float radians) {
/* 1487 */     if (radians == 0.0F) return this; 
/* 1488 */     quat.setFromAxisRad(axisX, axisY, axisZ, radians);
/* 1489 */     return rotate(quat);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 rotate(Quaternion rotation) {
/* 1497 */     float x = rotation.x, y = rotation.y, z = rotation.z, w = rotation.w;
/* 1498 */     float xx = x * x;
/* 1499 */     float xy = x * y;
/* 1500 */     float xz = x * z;
/* 1501 */     float xw = x * w;
/* 1502 */     float yy = y * y;
/* 1503 */     float yz = y * z;
/* 1504 */     float yw = y * w;
/* 1505 */     float zz = z * z;
/* 1506 */     float zw = z * w;
/*      */     
/* 1508 */     float r00 = 1.0F - 2.0F * (yy + zz);
/* 1509 */     float r01 = 2.0F * (xy - zw);
/* 1510 */     float r02 = 2.0F * (xz + yw);
/* 1511 */     float r10 = 2.0F * (xy + zw);
/* 1512 */     float r11 = 1.0F - 2.0F * (xx + zz);
/* 1513 */     float r12 = 2.0F * (yz - xw);
/* 1514 */     float r20 = 2.0F * (xz - yw);
/* 1515 */     float r21 = 2.0F * (yz + xw);
/* 1516 */     float r22 = 1.0F - 2.0F * (xx + yy);
/* 1517 */     float m00 = this.val[0] * r00 + this.val[4] * r10 + this.val[8] * r20;
/* 1518 */     float m01 = this.val[0] * r01 + this.val[4] * r11 + this.val[8] * r21;
/* 1519 */     float m02 = this.val[0] * r02 + this.val[4] * r12 + this.val[8] * r22;
/* 1520 */     float m10 = this.val[1] * r00 + this.val[5] * r10 + this.val[9] * r20;
/* 1521 */     float m11 = this.val[1] * r01 + this.val[5] * r11 + this.val[9] * r21;
/* 1522 */     float m12 = this.val[1] * r02 + this.val[5] * r12 + this.val[9] * r22;
/* 1523 */     float m20 = this.val[2] * r00 + this.val[6] * r10 + this.val[10] * r20;
/* 1524 */     float m21 = this.val[2] * r01 + this.val[6] * r11 + this.val[10] * r21;
/* 1525 */     float m22 = this.val[2] * r02 + this.val[6] * r12 + this.val[10] * r22;
/* 1526 */     float m30 = this.val[3] * r00 + this.val[7] * r10 + this.val[11] * r20;
/* 1527 */     float m31 = this.val[3] * r01 + this.val[7] * r11 + this.val[11] * r21;
/* 1528 */     float m32 = this.val[3] * r02 + this.val[7] * r12 + this.val[11] * r22;
/* 1529 */     this.val[0] = m00;
/* 1530 */     this.val[1] = m10;
/* 1531 */     this.val[2] = m20;
/* 1532 */     this.val[3] = m30;
/* 1533 */     this.val[4] = m01;
/* 1534 */     this.val[5] = m11;
/* 1535 */     this.val[6] = m21;
/* 1536 */     this.val[7] = m31;
/* 1537 */     this.val[8] = m02;
/* 1538 */     this.val[9] = m12;
/* 1539 */     this.val[10] = m22;
/* 1540 */     this.val[11] = m32;
/* 1541 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 rotate(Vector3 v1, Vector3 v2) {
/* 1549 */     return rotate(quat.setFromCross(v1, v2));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 rotateTowardDirection(Vector3 direction, Vector3 up) {
/* 1557 */     l_vez.set(direction).nor();
/* 1558 */     l_vex.set(direction).crs(up).nor();
/* 1559 */     l_vey.set(l_vex).crs(l_vez).nor();
/* 1560 */     float m00 = this.val[0] * l_vex.x + this.val[4] * l_vex.y + this.val[8] * l_vex.z;
/* 1561 */     float m01 = this.val[0] * l_vey.x + this.val[4] * l_vey.y + this.val[8] * l_vey.z;
/* 1562 */     float m02 = this.val[0] * -l_vez.x + this.val[4] * -l_vez.y + this.val[8] * -l_vez.z;
/* 1563 */     float m10 = this.val[1] * l_vex.x + this.val[5] * l_vex.y + this.val[9] * l_vex.z;
/* 1564 */     float m11 = this.val[1] * l_vey.x + this.val[5] * l_vey.y + this.val[9] * l_vey.z;
/* 1565 */     float m12 = this.val[1] * -l_vez.x + this.val[5] * -l_vez.y + this.val[9] * -l_vez.z;
/* 1566 */     float m20 = this.val[2] * l_vex.x + this.val[6] * l_vex.y + this.val[10] * l_vex.z;
/* 1567 */     float m21 = this.val[2] * l_vey.x + this.val[6] * l_vey.y + this.val[10] * l_vey.z;
/* 1568 */     float m22 = this.val[2] * -l_vez.x + this.val[6] * -l_vez.y + this.val[10] * -l_vez.z;
/* 1569 */     float m30 = this.val[3] * l_vex.x + this.val[7] * l_vex.y + this.val[11] * l_vex.z;
/* 1570 */     float m31 = this.val[3] * l_vey.x + this.val[7] * l_vey.y + this.val[11] * l_vey.z;
/* 1571 */     float m32 = this.val[3] * -l_vez.x + this.val[7] * -l_vez.y + this.val[11] * -l_vez.z;
/* 1572 */     this.val[0] = m00;
/* 1573 */     this.val[1] = m10;
/* 1574 */     this.val[2] = m20;
/* 1575 */     this.val[3] = m30;
/* 1576 */     this.val[4] = m01;
/* 1577 */     this.val[5] = m11;
/* 1578 */     this.val[6] = m21;
/* 1579 */     this.val[7] = m31;
/* 1580 */     this.val[8] = m02;
/* 1581 */     this.val[9] = m12;
/* 1582 */     this.val[10] = m22;
/* 1583 */     this.val[11] = m32;
/* 1584 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 rotateTowardTarget(Vector3 target, Vector3 up) {
/* 1592 */     tmpVec.set(target.x - this.val[12], target.y - this.val[13], target.z - this.val[14]);
/* 1593 */     return rotateTowardDirection(tmpVec, up);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Matrix4 scale(float scaleX, float scaleY, float scaleZ) {
/* 1603 */     this.val[0] = this.val[0] * scaleX;
/* 1604 */     this.val[4] = this.val[4] * scaleY;
/* 1605 */     this.val[8] = this.val[8] * scaleZ;
/* 1606 */     this.val[1] = this.val[1] * scaleX;
/* 1607 */     this.val[5] = this.val[5] * scaleY;
/* 1608 */     this.val[9] = this.val[9] * scaleZ;
/* 1609 */     this.val[2] = this.val[2] * scaleX;
/* 1610 */     this.val[6] = this.val[6] * scaleY;
/* 1611 */     this.val[10] = this.val[10] * scaleZ;
/* 1612 */     this.val[3] = this.val[3] * scaleX;
/* 1613 */     this.val[7] = this.val[7] * scaleY;
/* 1614 */     this.val[11] = this.val[11] * scaleZ;
/* 1615 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void extract4x3Matrix(float[] dst) {
/* 1621 */     dst[0] = this.val[0];
/* 1622 */     dst[1] = this.val[1];
/* 1623 */     dst[2] = this.val[2];
/* 1624 */     dst[3] = this.val[4];
/* 1625 */     dst[4] = this.val[5];
/* 1626 */     dst[5] = this.val[6];
/* 1627 */     dst[6] = this.val[8];
/* 1628 */     dst[7] = this.val[9];
/* 1629 */     dst[8] = this.val[10];
/* 1630 */     dst[9] = this.val[12];
/* 1631 */     dst[10] = this.val[13];
/* 1632 */     dst[11] = this.val[14];
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasRotationOrScaling() {
/* 1637 */     return (!MathUtils.isEqual(this.val[0], 1.0F) || !MathUtils.isEqual(this.val[5], 1.0F) || !MathUtils.isEqual(this.val[10], 1.0F) || 
/* 1638 */       !MathUtils.isZero(this.val[4]) || !MathUtils.isZero(this.val[8]) || !MathUtils.isZero(this.val[1]) || !MathUtils.isZero(this.val[9]) || 
/* 1639 */       !MathUtils.isZero(this.val[2]) || !MathUtils.isZero(this.val[6]));
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\math\Matrix4.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */