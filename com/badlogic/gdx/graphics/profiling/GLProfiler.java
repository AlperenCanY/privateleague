/*     */ package com.badlogic.gdx.graphics.profiling;
/*     */ 
/*     */ import com.badlogic.gdx.Graphics;
/*     */ import com.badlogic.gdx.graphics.GL30;
/*     */ import com.badlogic.gdx.math.FloatCounter;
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
/*     */ public class GLProfiler
/*     */ {
/*     */   private Graphics graphics;
/*     */   private GLInterceptor glInterceptor;
/*     */   private GLErrorListener listener;
/*     */   private boolean enabled = false;
/*     */   
/*     */   public GLProfiler(Graphics graphics) {
/*  45 */     this.graphics = graphics;
/*  46 */     GL30 gl30 = graphics.getGL30();
/*  47 */     if (gl30 != null) {
/*  48 */       this.glInterceptor = new GL30Interceptor(this, graphics.getGL30());
/*     */     } else {
/*  50 */       this.glInterceptor = new GL20Interceptor(this, graphics.getGL20());
/*     */     } 
/*  52 */     this.listener = GLErrorListener.LOGGING_LISTENER;
/*     */   }
/*     */ 
/*     */   
/*     */   public void enable() {
/*  57 */     if (this.enabled)
/*     */       return; 
/*  59 */     GL30 gl30 = this.graphics.getGL30();
/*  60 */     if (gl30 != null) {
/*  61 */       this.graphics.setGL30((GL30)this.glInterceptor);
/*     */     } else {
/*  63 */       this.graphics.setGL20(this.glInterceptor);
/*     */     } 
/*     */     
/*  66 */     this.enabled = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void disable() {
/*  71 */     if (!this.enabled)
/*     */       return; 
/*  73 */     GL30 gl30 = this.graphics.getGL30();
/*  74 */     if (gl30 != null) { this.graphics.setGL30(((GL30Interceptor)this.graphics.getGL30()).gl30); }
/*  75 */     else { this.graphics.setGL20(((GL20Interceptor)this.graphics.getGL20()).gl20); }
/*     */     
/*  77 */     this.enabled = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setListener(GLErrorListener errorListener) {
/*  82 */     this.listener = errorListener;
/*     */   }
/*     */ 
/*     */   
/*     */   public GLErrorListener getListener() {
/*  87 */     return this.listener;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEnabled() {
/*  92 */     return this.enabled;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getCalls() {
/* 100 */     return this.glInterceptor.getCalls();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getTextureBindings() {
/* 108 */     return this.glInterceptor.getTextureBindings();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getDrawCalls() {
/* 116 */     return this.glInterceptor.getDrawCalls();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getShaderSwitches() {
/* 124 */     return this.glInterceptor.getShaderSwitches();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FloatCounter getVertexCount() {
/* 132 */     return this.glInterceptor.getVertexCount();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset() {
/* 138 */     this.glInterceptor.reset();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\profiling\GLProfiler.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */