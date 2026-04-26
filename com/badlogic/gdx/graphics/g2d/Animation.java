/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.reflect.ArrayReflection;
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
/*     */ public class Animation<T>
/*     */ {
/*     */   T[] keyFrames;
/*     */   private float frameDuration;
/*     */   private float animationDuration;
/*     */   private int lastFrameNumber;
/*     */   private float lastStateTime;
/*     */   
/*     */   public enum PlayMode
/*     */   {
/*  36 */     NORMAL,
/*  37 */     REVERSED,
/*  38 */     LOOP,
/*  39 */     LOOP_REVERSED,
/*  40 */     LOOP_PINGPONG,
/*  41 */     LOOP_RANDOM;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  51 */   private PlayMode playMode = PlayMode.NORMAL;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Animation(float frameDuration, Array<? extends T> keyFrames) {
/*  59 */     this.frameDuration = frameDuration;
/*  60 */     Class<?> arrayType = keyFrames.items.getClass().getComponentType();
/*  61 */     T[] frames = (T[])ArrayReflection.newInstance(arrayType, keyFrames.size);
/*  62 */     for (int i = 0, n = keyFrames.size; i < n; i++) {
/*  63 */       frames[i] = (T)keyFrames.get(i);
/*     */     }
/*  65 */     setKeyFrames(frames);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Animation(float frameDuration, Array<? extends T> keyFrames, PlayMode playMode) {
/*  74 */     this(frameDuration, keyFrames);
/*  75 */     setPlayMode(playMode);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Animation(float frameDuration, T... keyFrames) {
/*  83 */     this.frameDuration = frameDuration;
/*  84 */     setKeyFrames(keyFrames);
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
/*     */   public T getKeyFrame(float stateTime, boolean looping) {
/*  97 */     PlayMode oldPlayMode = this.playMode;
/*  98 */     if (looping && (this.playMode == PlayMode.NORMAL || this.playMode == PlayMode.REVERSED)) {
/*  99 */       if (this.playMode == PlayMode.NORMAL)
/* 100 */       { this.playMode = PlayMode.LOOP; }
/*     */       else
/* 102 */       { this.playMode = PlayMode.LOOP_REVERSED; } 
/* 103 */     } else if (!looping && this.playMode != PlayMode.NORMAL && this.playMode != PlayMode.REVERSED) {
/* 104 */       if (this.playMode == PlayMode.LOOP_REVERSED) {
/* 105 */         this.playMode = PlayMode.REVERSED;
/*     */       } else {
/* 107 */         this.playMode = PlayMode.LOOP;
/*     */       } 
/*     */     } 
/* 110 */     T frame = getKeyFrame(stateTime);
/* 111 */     this.playMode = oldPlayMode;
/* 112 */     return frame;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T getKeyFrame(float stateTime) {
/* 122 */     int frameNumber = getKeyFrameIndex(stateTime);
/* 123 */     return this.keyFrames[frameNumber];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getKeyFrameIndex(float stateTime) {
/*     */     int lastFrameNumber;
/* 130 */     if (this.keyFrames.length == 1) return 0;
/*     */     
/* 132 */     int frameNumber = (int)(stateTime / this.frameDuration);
/* 133 */     switch (this.playMode) {
/*     */       case NORMAL:
/* 135 */         frameNumber = Math.min(this.keyFrames.length - 1, frameNumber);
/*     */         break;
/*     */       case LOOP:
/* 138 */         frameNumber %= this.keyFrames.length;
/*     */         break;
/*     */       case LOOP_PINGPONG:
/* 141 */         frameNumber %= this.keyFrames.length * 2 - 2;
/* 142 */         if (frameNumber >= this.keyFrames.length) frameNumber = this.keyFrames.length - 2 - frameNumber - this.keyFrames.length; 
/*     */         break;
/*     */       case LOOP_RANDOM:
/* 145 */         lastFrameNumber = (int)(this.lastStateTime / this.frameDuration);
/* 146 */         if (lastFrameNumber != frameNumber) {
/* 147 */           frameNumber = MathUtils.random(this.keyFrames.length - 1); break;
/*     */         } 
/* 149 */         frameNumber = this.lastFrameNumber;
/*     */         break;
/*     */       
/*     */       case REVERSED:
/* 153 */         frameNumber = Math.max(this.keyFrames.length - frameNumber - 1, 0);
/*     */         break;
/*     */       case LOOP_REVERSED:
/* 156 */         frameNumber %= this.keyFrames.length;
/* 157 */         frameNumber = this.keyFrames.length - frameNumber - 1;
/*     */         break;
/*     */     } 
/*     */     
/* 161 */     this.lastFrameNumber = frameNumber;
/* 162 */     this.lastStateTime = stateTime;
/*     */     
/* 164 */     return frameNumber;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T[] getKeyFrames() {
/* 171 */     return this.keyFrames;
/*     */   }
/*     */   
/*     */   protected void setKeyFrames(T... keyFrames) {
/* 175 */     this.keyFrames = keyFrames;
/* 176 */     this.animationDuration = keyFrames.length * this.frameDuration;
/*     */   }
/*     */ 
/*     */   
/*     */   public PlayMode getPlayMode() {
/* 181 */     return this.playMode;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPlayMode(PlayMode playMode) {
/* 188 */     this.playMode = playMode;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAnimationFinished(float stateTime) {
/* 195 */     int frameNumber = (int)(stateTime / this.frameDuration);
/* 196 */     return (this.keyFrames.length - 1 < frameNumber);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFrameDuration(float frameDuration) {
/* 202 */     this.frameDuration = frameDuration;
/* 203 */     this.animationDuration = this.keyFrames.length * frameDuration;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getFrameDuration() {
/* 208 */     return this.frameDuration;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getAnimationDuration() {
/* 213 */     return this.animationDuration;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\Animation.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */