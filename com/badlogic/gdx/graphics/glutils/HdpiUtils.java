/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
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
/*     */ public class HdpiUtils
/*     */ {
/*  29 */   private static HdpiMode mode = HdpiMode.Logical;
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
/*     */   public static void setMode(HdpiMode mode) {
/*  47 */     HdpiUtils.mode = mode;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glScissor(int x, int y, int width, int height) {
/*  53 */     if (mode == HdpiMode.Logical && (Gdx.graphics.getWidth() != Gdx.graphics.getBackBufferWidth() || Gdx.graphics
/*  54 */       .getHeight() != Gdx.graphics.getBackBufferHeight())) {
/*  55 */       Gdx.gl.glScissor(toBackBufferX(x), toBackBufferY(y), toBackBufferX(width), toBackBufferY(height));
/*     */     } else {
/*  57 */       Gdx.gl.glScissor(x, y, width, height);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glViewport(int x, int y, int width, int height) {
/*  64 */     if (mode == HdpiMode.Logical && (Gdx.graphics.getWidth() != Gdx.graphics.getBackBufferWidth() || Gdx.graphics
/*  65 */       .getHeight() != Gdx.graphics.getBackBufferHeight())) {
/*  66 */       Gdx.gl.glViewport(toBackBufferX(x), toBackBufferY(y), toBackBufferX(width), toBackBufferY(height));
/*     */     } else {
/*  68 */       Gdx.gl.glViewport(x, y, width, height);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int toLogicalX(int backBufferX) {
/*  77 */     return (int)((backBufferX * Gdx.graphics.getWidth()) / Gdx.graphics.getBackBufferWidth());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int toLogicalY(int backBufferY) {
/*  85 */     return (int)((backBufferY * Gdx.graphics.getHeight()) / Gdx.graphics.getBackBufferHeight());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int toBackBufferX(int logicalX) {
/*  93 */     return (int)((logicalX * Gdx.graphics.getBackBufferWidth()) / Gdx.graphics.getWidth());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int toBackBufferY(int logicalY) {
/* 101 */     return (int)((logicalY * Gdx.graphics.getBackBufferHeight()) / Gdx.graphics.getHeight());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\HdpiUtils.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */