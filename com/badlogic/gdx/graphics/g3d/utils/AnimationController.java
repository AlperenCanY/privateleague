/*     */ package com.badlogic.gdx.graphics.g3d.utils;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.g3d.ModelInstance;
/*     */ import com.badlogic.gdx.graphics.g3d.model.Animation;
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ public class AnimationController
/*     */   extends BaseAnimationController
/*     */ {
/*     */   public static class AnimationDesc
/*     */   {
/*     */     public AnimationController.AnimationListener listener;
/*     */     public Animation animation;
/*     */     public float speed;
/*     */     public float time;
/*     */     public float offset;
/*     */     public float duration;
/*     */     public int loopCount;
/*     */     
/*     */     protected float update(float delta) {
/*  77 */       if (this.loopCount != 0 && this.animation != null) {
/*     */         int loops;
/*  79 */         float diff = this.speed * delta;
/*  80 */         if (!MathUtils.isZero(this.duration)) {
/*  81 */           this.time += diff;
/*  82 */           if (this.speed < 0.0F) {
/*  83 */             float invTime = this.duration - this.time;
/*  84 */             loops = (int)Math.abs(invTime / this.duration);
/*  85 */             invTime = Math.abs(invTime % this.duration);
/*  86 */             this.time = this.duration - invTime;
/*     */           } else {
/*  88 */             loops = (int)Math.abs(this.time / this.duration);
/*  89 */             this.time = Math.abs(this.time % this.duration);
/*     */           } 
/*     */         } else {
/*  92 */           loops = 1;
/*  93 */         }  for (int i = 0; i < loops; i++) {
/*  94 */           if (this.loopCount > 0) this.loopCount--; 
/*  95 */           if (this.loopCount != 0 && this.listener != null) this.listener.onLoop(this); 
/*  96 */           if (this.loopCount == 0) {
/*  97 */             float result = (loops - 1 - i) * this.duration + ((diff < 0.0F) ? (this.duration - this.time) : this.time);
/*  98 */             this.time = (diff < 0.0F) ? 0.0F : this.duration;
/*  99 */             if (this.listener != null) this.listener.onEnd(this); 
/* 100 */             return result;
/*     */           } 
/*     */         } 
/* 103 */         return -1.0F;
/*     */       } 
/* 105 */       return delta;
/*     */     }
/*     */   }
/*     */   
/* 109 */   protected final Pool<AnimationDesc> animationPool = new Pool<AnimationDesc>()
/*     */     {
/*     */       protected AnimationController.AnimationDesc newObject() {
/* 112 */         return new AnimationController.AnimationDesc();
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   public AnimationDesc current;
/*     */   
/*     */   public AnimationDesc queued;
/*     */   
/*     */   public float queuedTransitionTime;
/*     */   
/*     */   public AnimationDesc previous;
/*     */   public float transitionCurrentTime;
/*     */   public float transitionTargetTime;
/*     */   public boolean inAction;
/*     */   public boolean paused;
/*     */   public boolean allowSameAnimation;
/*     */   
/*     */   public static interface AnimationListener
/*     */   {
/*     */     void onEnd(AnimationController.AnimationDesc param1AnimationDesc);
/*     */     
/*     */     void onLoop(AnimationController.AnimationDesc param1AnimationDesc);
/*     */   }
/*     */   
/*     */   private boolean justChangedAnimation = false;
/*     */   
/*     */   public AnimationController(ModelInstance target) {
/* 140 */     super(target);
/*     */   }
/*     */ 
/*     */   
/*     */   private AnimationDesc obtain(Animation anim, float offset, float duration, int loopCount, float speed, AnimationListener listener) {
/* 145 */     if (anim == null) return null; 
/* 146 */     AnimationDesc result = (AnimationDesc)this.animationPool.obtain();
/* 147 */     result.animation = anim;
/* 148 */     result.listener = listener;
/* 149 */     result.loopCount = loopCount;
/* 150 */     result.speed = speed;
/* 151 */     result.offset = offset;
/* 152 */     result.duration = (duration < 0.0F) ? (anim.duration - offset) : duration;
/* 153 */     result.time = (speed < 0.0F) ? result.duration : 0.0F;
/* 154 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   private AnimationDesc obtain(String id, float offset, float duration, int loopCount, float speed, AnimationListener listener) {
/* 159 */     if (id == null) return null; 
/* 160 */     Animation anim = this.target.getAnimation(id);
/* 161 */     if (anim == null) throw new GdxRuntimeException("Unknown animation: " + id); 
/* 162 */     return obtain(anim, offset, duration, loopCount, speed, listener);
/*     */   }
/*     */   
/*     */   private AnimationDesc obtain(AnimationDesc anim) {
/* 166 */     return obtain(anim.animation, anim.offset, anim.duration, anim.loopCount, anim.speed, anim.listener);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void update(float delta) {
/* 172 */     if (this.paused)
/* 173 */       return;  if (this.previous != null && (this.transitionCurrentTime += delta) >= this.transitionTargetTime) {
/* 174 */       removeAnimation(this.previous.animation);
/* 175 */       this.justChangedAnimation = true;
/* 176 */       this.animationPool.free(this.previous);
/* 177 */       this.previous = null;
/*     */     } 
/* 179 */     if (this.justChangedAnimation) {
/* 180 */       this.target.calculateTransforms();
/* 181 */       this.justChangedAnimation = false;
/*     */     } 
/* 183 */     if (this.current == null || this.current.loopCount == 0 || this.current.animation == null)
/* 184 */       return;  float remain = this.current.update(delta);
/* 185 */     if (remain >= 0.0F && this.queued != null) {
/* 186 */       this.inAction = false;
/* 187 */       animate(this.queued, this.queuedTransitionTime);
/* 188 */       this.queued = null;
/* 189 */       if (remain > 0.0F) update(remain); 
/*     */       return;
/*     */     } 
/* 192 */     if (this.previous != null) {
/* 193 */       applyAnimations(this.previous.animation, this.previous.offset + this.previous.time, this.current.animation, this.current.offset + this.current.time, this.transitionCurrentTime / this.transitionTargetTime);
/*     */     } else {
/*     */       
/* 196 */       applyAnimation(this.current.animation, this.current.offset + this.current.time);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationDesc setAnimation(String id) {
/* 204 */     return setAnimation(id, 1, 1.0F, (AnimationListener)null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationDesc setAnimation(String id, int loopCount) {
/* 214 */     return setAnimation(id, loopCount, 1.0F, (AnimationListener)null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationDesc setAnimation(String id, AnimationListener listener) {
/* 223 */     return setAnimation(id, 1, 1.0F, listener);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationDesc setAnimation(String id, int loopCount, AnimationListener listener) {
/* 234 */     return setAnimation(id, loopCount, 1.0F, listener);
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
/*     */   public AnimationDesc setAnimation(String id, int loopCount, float speed, AnimationListener listener) {
/* 248 */     return setAnimation(id, 0.0F, -1.0F, loopCount, speed, listener);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationDesc setAnimation(String id, float offset, float duration, int loopCount, float speed, AnimationListener listener) {
/* 265 */     return setAnimation(obtain(id, offset, duration, loopCount, speed, listener));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected AnimationDesc setAnimation(Animation anim, float offset, float duration, int loopCount, float speed, AnimationListener listener) {
/* 271 */     return setAnimation(obtain(anim, offset, duration, loopCount, speed, listener));
/*     */   }
/*     */ 
/*     */   
/*     */   protected AnimationDesc setAnimation(AnimationDesc anim) {
/* 276 */     if (this.current == null) {
/* 277 */       this.current = anim;
/*     */     } else {
/* 279 */       if (!this.allowSameAnimation && anim != null && this.current.animation == anim.animation) {
/* 280 */         anim.time = this.current.time;
/*     */       } else {
/* 282 */         removeAnimation(this.current.animation);
/* 283 */       }  this.animationPool.free(this.current);
/* 284 */       this.current = anim;
/*     */     } 
/* 286 */     this.justChangedAnimation = true;
/* 287 */     return anim;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationDesc animate(String id, float transitionTime) {
/* 296 */     return animate(id, 1, 1.0F, (AnimationListener)null, transitionTime);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationDesc animate(String id, AnimationListener listener, float transitionTime) {
/* 306 */     return animate(id, 1, 1.0F, listener, transitionTime);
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
/*     */   public AnimationDesc animate(String id, int loopCount, AnimationListener listener, float transitionTime) {
/* 318 */     return animate(id, loopCount, 1.0F, listener, transitionTime);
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
/*     */ 
/*     */   
/*     */   public AnimationDesc animate(String id, int loopCount, float speed, AnimationListener listener, float transitionTime) {
/* 334 */     return animate(id, 0.0F, -1.0F, loopCount, speed, listener, transitionTime);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationDesc animate(String id, float offset, float duration, int loopCount, float speed, AnimationListener listener, float transitionTime) {
/* 352 */     return animate(obtain(id, offset, duration, loopCount, speed, listener), transitionTime);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected AnimationDesc animate(Animation anim, float offset, float duration, int loopCount, float speed, AnimationListener listener, float transitionTime) {
/* 358 */     return animate(obtain(anim, offset, duration, loopCount, speed, listener), transitionTime);
/*     */   }
/*     */ 
/*     */   
/*     */   protected AnimationDesc animate(AnimationDesc anim, float transitionTime) {
/* 363 */     if (this.current == null || this.current.loopCount == 0) {
/* 364 */       this.current = anim;
/* 365 */     } else if (this.inAction) {
/* 366 */       queue(anim, transitionTime);
/* 367 */     } else if (!this.allowSameAnimation && anim != null && this.current.animation == anim.animation) {
/* 368 */       anim.time = this.current.time;
/* 369 */       this.animationPool.free(this.current);
/* 370 */       this.current = anim;
/*     */     } else {
/* 372 */       if (this.previous != null) {
/* 373 */         removeAnimation(this.previous.animation);
/* 374 */         this.animationPool.free(this.previous);
/*     */       } 
/* 376 */       this.previous = this.current;
/* 377 */       this.current = anim;
/* 378 */       this.transitionCurrentTime = 0.0F;
/* 379 */       this.transitionTargetTime = transitionTime;
/*     */     } 
/* 381 */     return anim;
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
/*     */ 
/*     */   
/*     */   public AnimationDesc queue(String id, int loopCount, float speed, AnimationListener listener, float transitionTime) {
/* 397 */     return queue(id, 0.0F, -1.0F, loopCount, speed, listener, transitionTime);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationDesc queue(String id, float offset, float duration, int loopCount, float speed, AnimationListener listener, float transitionTime) {
/* 416 */     return queue(obtain(id, offset, duration, loopCount, speed, listener), transitionTime);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected AnimationDesc queue(Animation anim, float offset, float duration, int loopCount, float speed, AnimationListener listener, float transitionTime) {
/* 422 */     return queue(obtain(anim, offset, duration, loopCount, speed, listener), transitionTime);
/*     */   }
/*     */ 
/*     */   
/*     */   protected AnimationDesc queue(AnimationDesc anim, float transitionTime) {
/* 427 */     if (this.current == null || this.current.loopCount == 0) {
/* 428 */       animate(anim, transitionTime);
/*     */     } else {
/* 430 */       if (this.queued != null) this.animationPool.free(this.queued); 
/* 431 */       this.queued = anim;
/* 432 */       this.queuedTransitionTime = transitionTime;
/* 433 */       if (this.current.loopCount < 0) this.current.loopCount = 1; 
/*     */     } 
/* 435 */     return anim;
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
/*     */ 
/*     */   
/*     */   public AnimationDesc action(String id, int loopCount, float speed, AnimationListener listener, float transitionTime) {
/* 451 */     return action(id, 0.0F, -1.0F, loopCount, speed, listener, transitionTime);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AnimationDesc action(String id, float offset, float duration, int loopCount, float speed, AnimationListener listener, float transitionTime) {
/* 469 */     return action(obtain(id, offset, duration, loopCount, speed, listener), transitionTime);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected AnimationDesc action(Animation anim, float offset, float duration, int loopCount, float speed, AnimationListener listener, float transitionTime) {
/* 475 */     return action(obtain(anim, offset, duration, loopCount, speed, listener), transitionTime);
/*     */   }
/*     */ 
/*     */   
/*     */   protected AnimationDesc action(AnimationDesc anim, float transitionTime) {
/* 480 */     if (anim.loopCount < 0) throw new GdxRuntimeException("An action cannot be continuous"); 
/* 481 */     if (this.current == null || this.current.loopCount == 0) {
/* 482 */       animate(anim, transitionTime);
/*     */     } else {
/* 484 */       AnimationDesc toQueue = this.inAction ? null : obtain(this.current);
/* 485 */       this.inAction = false;
/* 486 */       animate(anim, transitionTime);
/* 487 */       this.inAction = true;
/* 488 */       if (toQueue != null) queue(toQueue, transitionTime); 
/*     */     } 
/* 490 */     return anim;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3\\utils\AnimationController.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */