/*     */ package com.badlogic.gdx.scenes.scene2d.utils;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Camera;
/*     */ import com.badlogic.gdx.graphics.glutils.HdpiUtils;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.math.Vector3;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Null;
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
/*     */ public class ScissorStack
/*     */ {
/*  34 */   private static Array<Rectangle> scissors = new Array();
/*  35 */   static Vector3 tmp = new Vector3();
/*  36 */   static final Rectangle viewport = new Rectangle();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean pushScissors(Rectangle scissor) {
/*  47 */     fix(scissor);
/*     */     
/*  49 */     if (scissors.size == 0) {
/*  50 */       if (scissor.width < 1.0F || scissor.height < 1.0F) return false; 
/*  51 */       Gdx.gl.glEnable(3089);
/*     */     } else {
/*     */       
/*  54 */       Rectangle parent = (Rectangle)scissors.get(scissors.size - 1);
/*  55 */       float minX = Math.max(parent.x, scissor.x);
/*  56 */       float maxX = Math.min(parent.x + parent.width, scissor.x + scissor.width);
/*  57 */       if (maxX - minX < 1.0F) return false;
/*     */       
/*  59 */       float minY = Math.max(parent.y, scissor.y);
/*  60 */       float maxY = Math.min(parent.y + parent.height, scissor.y + scissor.height);
/*  61 */       if (maxY - minY < 1.0F) return false;
/*     */       
/*  63 */       scissor.x = minX;
/*  64 */       scissor.y = minY;
/*  65 */       scissor.width = maxX - minX;
/*  66 */       scissor.height = Math.max(1.0F, maxY - minY);
/*     */     } 
/*  68 */     scissors.add(scissor);
/*  69 */     HdpiUtils.glScissor((int)scissor.x, (int)scissor.y, (int)scissor.width, (int)scissor.height);
/*  70 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Rectangle popScissors() {
/*  78 */     Rectangle old = (Rectangle)scissors.pop();
/*  79 */     if (scissors.size == 0) {
/*  80 */       Gdx.gl.glDisable(3089);
/*     */     } else {
/*  82 */       Rectangle scissor = (Rectangle)scissors.peek();
/*  83 */       HdpiUtils.glScissor((int)scissor.x, (int)scissor.y, (int)scissor.width, (int)scissor.height);
/*     */     } 
/*  85 */     return old;
/*     */   }
/*     */ 
/*     */   
/*     */   @Null
/*     */   public static Rectangle peekScissors() {
/*  91 */     if (scissors.size == 0) return null; 
/*  92 */     return (Rectangle)scissors.peek();
/*     */   }
/*     */   
/*     */   private static void fix(Rectangle rect) {
/*  96 */     rect.x = Math.round(rect.x);
/*  97 */     rect.y = Math.round(rect.y);
/*  98 */     rect.width = Math.round(rect.width);
/*  99 */     rect.height = Math.round(rect.height);
/* 100 */     if (rect.width < 0.0F) {
/* 101 */       rect.width = -rect.width;
/* 102 */       rect.x -= rect.width;
/*     */     } 
/* 104 */     if (rect.height < 0.0F) {
/* 105 */       rect.height = -rect.height;
/* 106 */       rect.y -= rect.height;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void calculateScissors(Camera camera, Matrix4 batchTransform, Rectangle area, Rectangle scissor) {
/* 114 */     calculateScissors(camera, 0.0F, 0.0F, Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), batchTransform, area, scissor);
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
/*     */   public static void calculateScissors(Camera camera, float viewportX, float viewportY, float viewportWidth, float viewportHeight, Matrix4 batchTransform, Rectangle area, Rectangle scissor) {
/* 128 */     tmp.set(area.x, area.y, 0.0F);
/* 129 */     tmp.mul(batchTransform);
/* 130 */     camera.project(tmp, viewportX, viewportY, viewportWidth, viewportHeight);
/* 131 */     scissor.x = tmp.x;
/* 132 */     scissor.y = tmp.y;
/*     */     
/* 134 */     tmp.set(area.x + area.width, area.y + area.height, 0.0F);
/* 135 */     tmp.mul(batchTransform);
/* 136 */     camera.project(tmp, viewportX, viewportY, viewportWidth, viewportHeight);
/* 137 */     scissor.width = tmp.x - scissor.x;
/* 138 */     scissor.height = tmp.y - scissor.y;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Rectangle getViewport() {
/* 143 */     if (scissors.size == 0) {
/* 144 */       viewport.set(0.0F, 0.0F, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
/* 145 */       return viewport;
/*     */     } 
/* 147 */     Rectangle scissor = (Rectangle)scissors.peek();
/* 148 */     viewport.set(scissor);
/* 149 */     return viewport;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\utils\ScissorStack.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */