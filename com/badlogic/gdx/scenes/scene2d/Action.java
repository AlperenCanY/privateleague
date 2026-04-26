/*     */ package com.badlogic.gdx.scenes.scene2d;
/*     */ 
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.Pool;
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
/*     */ 
/*     */ 
/*     */ public abstract class Action
/*     */   implements Pool.Poolable
/*     */ {
/*     */   protected Actor actor;
/*     */   protected Actor target;
/*     */   @Null
/*     */   private Pool pool;
/*     */   
/*     */   public abstract boolean act(float paramFloat);
/*     */   
/*     */   public void restart() {}
/*     */   
/*     */   public void setActor(Actor actor) {
/*  57 */     this.actor = actor;
/*  58 */     if (this.target == null) setTarget(actor); 
/*  59 */     if (actor == null && 
/*  60 */       this.pool != null) {
/*  61 */       this.pool.free(this);
/*  62 */       this.pool = null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Actor getActor() {
/*  69 */     return this.actor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTarget(Actor target) {
/*  75 */     this.target = target;
/*     */   }
/*     */ 
/*     */   
/*     */   public Actor getTarget() {
/*  80 */     return this.target;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void reset() {
/*  90 */     this.actor = null;
/*  91 */     this.target = null;
/*  92 */     this.pool = null;
/*  93 */     restart();
/*     */   }
/*     */   @Null
/*     */   public Pool getPool() {
/*  97 */     return this.pool;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPool(@Null Pool pool) {
/* 104 */     this.pool = pool;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 108 */     String name = getClass().getName();
/* 109 */     int dotIndex = name.lastIndexOf('.');
/* 110 */     if (dotIndex != -1) name = name.substring(dotIndex + 1); 
/* 111 */     if (name.endsWith("Action")) name = name.substring(0, name.length() - 6); 
/* 112 */     return name;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2d\Action.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */