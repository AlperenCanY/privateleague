/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.math.Vector2;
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
/*     */ public abstract class Scaling
/*     */ {
/*  24 */   protected static final Vector2 temp = new Vector2();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  32 */   public static final Scaling fit = new Scaling() {
/*     */       public Vector2 apply(float sourceWidth, float sourceHeight, float targetWidth, float targetHeight) {
/*  34 */         float targetRatio = targetHeight / targetWidth;
/*  35 */         float sourceRatio = sourceHeight / sourceWidth;
/*  36 */         float scale = (targetRatio > sourceRatio) ? (targetWidth / sourceWidth) : (targetHeight / sourceHeight);
/*  37 */         temp.x = sourceWidth * scale;
/*  38 */         temp.y = sourceHeight * scale;
/*  39 */         return temp;
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*  45 */   public static final Scaling fill = new Scaling() {
/*     */       public Vector2 apply(float sourceWidth, float sourceHeight, float targetWidth, float targetHeight) {
/*  47 */         float targetRatio = targetHeight / targetWidth;
/*  48 */         float sourceRatio = sourceHeight / sourceWidth;
/*  49 */         float scale = (targetRatio < sourceRatio) ? (targetWidth / sourceWidth) : (targetHeight / sourceHeight);
/*  50 */         temp.x = sourceWidth * scale;
/*  51 */         temp.y = sourceHeight * scale;
/*  52 */         return temp;
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*  58 */   public static final Scaling fillX = new Scaling() {
/*     */       public Vector2 apply(float sourceWidth, float sourceHeight, float targetWidth, float targetHeight) {
/*  60 */         float scale = targetWidth / sourceWidth;
/*  61 */         temp.x = sourceWidth * scale;
/*  62 */         temp.y = sourceHeight * scale;
/*  63 */         return temp;
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*  69 */   public static final Scaling fillY = new Scaling() {
/*     */       public Vector2 apply(float sourceWidth, float sourceHeight, float targetWidth, float targetHeight) {
/*  71 */         float scale = targetHeight / sourceHeight;
/*  72 */         temp.x = sourceWidth * scale;
/*  73 */         temp.y = sourceHeight * scale;
/*  74 */         return temp;
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*  79 */   public static final Scaling stretch = new Scaling() {
/*     */       public Vector2 apply(float sourceWidth, float sourceHeight, float targetWidth, float targetHeight) {
/*  81 */         temp.x = targetWidth;
/*  82 */         temp.y = targetHeight;
/*  83 */         return temp;
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*  89 */   public static final Scaling stretchX = new Scaling() {
/*     */       public Vector2 apply(float sourceWidth, float sourceHeight, float targetWidth, float targetHeight) {
/*  91 */         temp.x = targetWidth;
/*  92 */         temp.y = sourceHeight;
/*  93 */         return temp;
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*  99 */   public static final Scaling stretchY = new Scaling() {
/*     */       public Vector2 apply(float sourceWidth, float sourceHeight, float targetWidth, float targetHeight) {
/* 101 */         temp.x = sourceWidth;
/* 102 */         temp.y = targetHeight;
/* 103 */         return temp;
/*     */       }
/*     */     };
/*     */ 
/*     */   
/* 108 */   public static final Scaling none = new Scaling() {
/*     */       public Vector2 apply(float sourceWidth, float sourceHeight, float targetWidth, float targetHeight) {
/* 110 */         temp.x = sourceWidth;
/* 111 */         temp.y = sourceHeight;
/* 112 */         return temp;
/*     */       }
/*     */     };
/*     */   
/*     */   public abstract Vector2 apply(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\Scaling.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */