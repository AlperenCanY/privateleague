/*     */ package com.badlogic.gdx.input;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.InputAdapter;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.utils.TimeUtils;
/*     */ import com.badlogic.gdx.utils.Timer;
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
/*     */ public class GestureDetector
/*     */   extends InputAdapter
/*     */ {
/*     */   final GestureListener listener;
/*     */   private float tapRectangleWidth;
/*     */   private float tapRectangleHeight;
/*     */   private long tapCountInterval;
/*     */   private float longPressSeconds;
/*     */   private long maxFlingDelay;
/*     */   private boolean inTapRectangle;
/*     */   private int tapCount;
/*     */   private long lastTapTime;
/*     */   private float lastTapX;
/*     */   private float lastTapY;
/*     */   private int lastTapButton;
/*     */   private int lastTapPointer;
/*     */   boolean longPressFired;
/*     */   private boolean pinching;
/*     */   private boolean panning;
/*  47 */   private final VelocityTracker tracker = new VelocityTracker(); private float tapRectangleCenterX;
/*     */   private float tapRectangleCenterY;
/*     */   private long touchDownTime;
/*  50 */   Vector2 pointer1 = new Vector2();
/*  51 */   private final Vector2 pointer2 = new Vector2();
/*  52 */   private final Vector2 initialPointer1 = new Vector2();
/*  53 */   private final Vector2 initialPointer2 = new Vector2();
/*     */   
/*  55 */   private final Timer.Task longPressTask = new Timer.Task()
/*     */     {
/*     */       public void run() {
/*  58 */         if (!GestureDetector.this.longPressFired) GestureDetector.this.longPressFired = GestureDetector.this.listener.longPress(GestureDetector.this.pointer1.x, GestureDetector.this.pointer1.y);
/*     */       
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*     */   public GestureDetector(GestureListener listener) {
/*  65 */     this(20.0F, 0.4F, 1.1F, 2.1474836E9F, listener);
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
/*     */   public GestureDetector(float halfTapSquareSize, float tapCountInterval, float longPressDuration, float maxFlingDelay, GestureListener listener) {
/*  77 */     this(halfTapSquareSize, halfTapSquareSize, tapCountInterval, longPressDuration, maxFlingDelay, listener);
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
/*     */   public GestureDetector(float halfTapRectangleWidth, float halfTapRectangleHeight, float tapCountInterval, float longPressDuration, float maxFlingDelay, GestureListener listener) {
/*  91 */     if (listener == null) throw new IllegalArgumentException("listener cannot be null."); 
/*  92 */     this.tapRectangleWidth = halfTapRectangleWidth;
/*  93 */     this.tapRectangleHeight = halfTapRectangleHeight;
/*  94 */     this.tapCountInterval = (long)(tapCountInterval * 1.0E9F);
/*  95 */     this.longPressSeconds = longPressDuration;
/*  96 */     this.maxFlingDelay = (long)(maxFlingDelay * 1.0E9F);
/*  97 */     this.listener = listener;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean touchDown(int x, int y, int pointer, int button) {
/* 102 */     return touchDown(x, y, pointer, button);
/*     */   }
/*     */   
/*     */   public boolean touchDown(float x, float y, int pointer, int button) {
/* 106 */     if (pointer > 1) return false;
/*     */     
/* 108 */     if (pointer == 0) {
/* 109 */       this.pointer1.set(x, y);
/* 110 */       this.touchDownTime = Gdx.input.getCurrentEventTime();
/* 111 */       this.tracker.start(x, y, this.touchDownTime);
/* 112 */       if (Gdx.input.isTouched(1)) {
/*     */         
/* 114 */         this.inTapRectangle = false;
/* 115 */         this.pinching = true;
/* 116 */         this.initialPointer1.set(this.pointer1);
/* 117 */         this.initialPointer2.set(this.pointer2);
/* 118 */         this.longPressTask.cancel();
/*     */       } else {
/*     */         
/* 121 */         this.inTapRectangle = true;
/* 122 */         this.pinching = false;
/* 123 */         this.longPressFired = false;
/* 124 */         this.tapRectangleCenterX = x;
/* 125 */         this.tapRectangleCenterY = y;
/* 126 */         if (!this.longPressTask.isScheduled()) Timer.schedule(this.longPressTask, this.longPressSeconds);
/*     */       
/*     */       } 
/*     */     } else {
/* 130 */       this.pointer2.set(x, y);
/* 131 */       this.inTapRectangle = false;
/* 132 */       this.pinching = true;
/* 133 */       this.initialPointer1.set(this.pointer1);
/* 134 */       this.initialPointer2.set(this.pointer2);
/* 135 */       this.longPressTask.cancel();
/*     */     } 
/* 137 */     return this.listener.touchDown(x, y, pointer, button);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean touchDragged(int x, int y, int pointer) {
/* 142 */     return touchDragged(x, y, pointer);
/*     */   }
/*     */   
/*     */   public boolean touchDragged(float x, float y, int pointer) {
/* 146 */     if (pointer > 1) return false; 
/* 147 */     if (this.longPressFired) return false;
/*     */     
/* 149 */     if (pointer == 0) {
/* 150 */       this.pointer1.set(x, y);
/*     */     } else {
/* 152 */       this.pointer2.set(x, y);
/*     */     } 
/*     */     
/* 155 */     if (this.pinching) {
/* 156 */       if (this.listener != null) {
/* 157 */         boolean result = this.listener.pinch(this.initialPointer1, this.initialPointer2, this.pointer1, this.pointer2);
/* 158 */         return (this.listener.zoom(this.initialPointer1.dst(this.initialPointer2), this.pointer1.dst(this.pointer2)) || result);
/*     */       } 
/* 160 */       return false;
/*     */     } 
/*     */ 
/*     */     
/* 164 */     this.tracker.update(x, y, Gdx.input.getCurrentEventTime());
/*     */ 
/*     */     
/* 167 */     if (this.inTapRectangle && !isWithinTapRectangle(x, y, this.tapRectangleCenterX, this.tapRectangleCenterY)) {
/* 168 */       this.longPressTask.cancel();
/* 169 */       this.inTapRectangle = false;
/*     */     } 
/*     */ 
/*     */     
/* 173 */     if (!this.inTapRectangle) {
/* 174 */       this.panning = true;
/* 175 */       return this.listener.pan(x, y, this.tracker.deltaX, this.tracker.deltaY);
/*     */     } 
/*     */     
/* 178 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean touchUp(int x, int y, int pointer, int button) {
/* 183 */     return touchUp(x, y, pointer, button);
/*     */   }
/*     */   
/*     */   public boolean touchUp(float x, float y, int pointer, int button) {
/* 187 */     if (pointer > 1) return false;
/*     */ 
/*     */     
/* 190 */     if (this.inTapRectangle && !isWithinTapRectangle(x, y, this.tapRectangleCenterX, this.tapRectangleCenterY)) this.inTapRectangle = false;
/*     */     
/* 192 */     boolean wasPanning = this.panning;
/* 193 */     this.panning = false;
/*     */     
/* 195 */     this.longPressTask.cancel();
/* 196 */     if (this.longPressFired) return false;
/*     */     
/* 198 */     if (this.inTapRectangle) {
/*     */       
/* 200 */       if (this.lastTapButton != button || this.lastTapPointer != pointer || TimeUtils.nanoTime() - this.lastTapTime > this.tapCountInterval || 
/* 201 */         !isWithinTapRectangle(x, y, this.lastTapX, this.lastTapY)) this.tapCount = 0; 
/* 202 */       this.tapCount++;
/* 203 */       this.lastTapTime = TimeUtils.nanoTime();
/* 204 */       this.lastTapX = x;
/* 205 */       this.lastTapY = y;
/* 206 */       this.lastTapButton = button;
/* 207 */       this.lastTapPointer = pointer;
/* 208 */       this.touchDownTime = 0L;
/* 209 */       return this.listener.tap(x, y, this.tapCount, button);
/*     */     } 
/*     */     
/* 212 */     if (this.pinching) {
/*     */       
/* 214 */       this.pinching = false;
/* 215 */       this.listener.pinchStop();
/* 216 */       this.panning = true;
/*     */       
/* 218 */       if (pointer == 0) {
/*     */         
/* 220 */         this.tracker.start(this.pointer2.x, this.pointer2.y, Gdx.input.getCurrentEventTime());
/*     */       } else {
/*     */         
/* 223 */         this.tracker.start(this.pointer1.x, this.pointer1.y, Gdx.input.getCurrentEventTime());
/*     */       } 
/* 225 */       return false;
/*     */     } 
/*     */ 
/*     */     
/* 229 */     boolean handled = false;
/* 230 */     if (wasPanning && !this.panning) handled = this.listener.panStop(x, y, pointer, button);
/*     */ 
/*     */     
/* 233 */     long time = Gdx.input.getCurrentEventTime();
/* 234 */     if (time - this.touchDownTime <= this.maxFlingDelay) {
/* 235 */       this.tracker.update(x, y, time);
/* 236 */       handled = (this.listener.fling(this.tracker.getVelocityX(), this.tracker.getVelocityY(), button) || handled);
/*     */     } 
/* 238 */     this.touchDownTime = 0L;
/* 239 */     return handled;
/*     */   }
/*     */ 
/*     */   
/*     */   public void cancel() {
/* 244 */     this.longPressTask.cancel();
/* 245 */     this.longPressFired = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isLongPressed() {
/* 250 */     return isLongPressed(this.longPressSeconds);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isLongPressed(float duration) {
/* 256 */     if (this.touchDownTime == 0L) return false; 
/* 257 */     return (TimeUtils.nanoTime() - this.touchDownTime > (long)(duration * 1.0E9F));
/*     */   }
/*     */   
/*     */   public boolean isPanning() {
/* 261 */     return this.panning;
/*     */   }
/*     */   
/*     */   public void reset() {
/* 265 */     this.touchDownTime = 0L;
/* 266 */     this.panning = false;
/* 267 */     this.inTapRectangle = false;
/* 268 */     this.tracker.lastTime = 0L;
/*     */   }
/*     */   
/*     */   private boolean isWithinTapRectangle(float x, float y, float centerX, float centerY) {
/* 272 */     return (Math.abs(x - centerX) < this.tapRectangleWidth && Math.abs(y - centerY) < this.tapRectangleHeight);
/*     */   }
/*     */ 
/*     */   
/*     */   public void invalidateTapSquare() {
/* 277 */     this.inTapRectangle = false;
/*     */   }
/*     */   
/*     */   public void setTapSquareSize(float halfTapSquareSize) {
/* 281 */     setTapRectangleSize(halfTapSquareSize, halfTapSquareSize);
/*     */   }
/*     */   
/*     */   public void setTapRectangleSize(float halfTapRectangleWidth, float halfTapRectangleHeight) {
/* 285 */     this.tapRectangleWidth = halfTapRectangleWidth;
/* 286 */     this.tapRectangleHeight = halfTapRectangleHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTapCountInterval(float tapCountInterval) {
/* 292 */     this.tapCountInterval = (long)(tapCountInterval * 1.0E9F);
/*     */   }
/*     */   
/*     */   public void setLongPressSeconds(float longPressSeconds) {
/* 296 */     this.longPressSeconds = longPressSeconds;
/*     */   }
/*     */   
/*     */   public void setMaxFlingDelay(long maxFlingDelay) {
/* 300 */     this.maxFlingDelay = maxFlingDelay;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static interface GestureListener
/*     */   {
/*     */     boolean touchDown(float param1Float1, float param1Float2, int param1Int1, int param1Int2);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     boolean tap(float param1Float1, float param1Float2, int param1Int1, int param1Int2);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     boolean longPress(float param1Float1, float param1Float2);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     boolean fling(float param1Float1, float param1Float2, int param1Int);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     boolean pan(float param1Float1, float param1Float2, float param1Float3, float param1Float4);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     boolean panStop(float param1Float1, float param1Float2, int param1Int1, int param1Int2);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     boolean zoom(float param1Float1, float param1Float2);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     boolean pinch(Vector2 param1Vector21, Vector2 param1Vector22, Vector2 param1Vector23, Vector2 param1Vector24);
/*     */ 
/*     */ 
/*     */     
/*     */     void pinchStop();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class GestureAdapter
/*     */     implements GestureListener
/*     */   {
/*     */     public boolean touchDown(float x, float y, int pointer, int button) {
/* 356 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean tap(float x, float y, int count, int button) {
/* 361 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean longPress(float x, float y) {
/* 366 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean fling(float velocityX, float velocityY, int button) {
/* 371 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean pan(float x, float y, float deltaX, float deltaY) {
/* 376 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean panStop(float x, float y, int pointer, int button) {
/* 381 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean zoom(float initialDistance, float distance) {
/* 386 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean pinch(Vector2 initialPointer1, Vector2 initialPointer2, Vector2 pointer1, Vector2 pointer2) {
/* 391 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public void pinchStop() {}
/*     */   }
/*     */   
/*     */   static class VelocityTracker
/*     */   {
/* 400 */     int sampleSize = 10;
/*     */     
/*     */     float lastX;
/*     */     float lastY;
/*     */     float deltaX;
/* 405 */     float[] meanX = new float[this.sampleSize]; float deltaY; long lastTime; int numSamples;
/* 406 */     float[] meanY = new float[this.sampleSize];
/* 407 */     long[] meanTime = new long[this.sampleSize];
/*     */     
/*     */     public void start(float x, float y, long timeStamp) {
/* 410 */       this.lastX = x;
/* 411 */       this.lastY = y;
/* 412 */       this.deltaX = 0.0F;
/* 413 */       this.deltaY = 0.0F;
/* 414 */       this.numSamples = 0;
/* 415 */       for (int i = 0; i < this.sampleSize; i++) {
/* 416 */         this.meanX[i] = 0.0F;
/* 417 */         this.meanY[i] = 0.0F;
/* 418 */         this.meanTime[i] = 0L;
/*     */       } 
/* 420 */       this.lastTime = timeStamp;
/*     */     }
/*     */     
/*     */     public void update(float x, float y, long currTime) {
/* 424 */       this.deltaX = x - this.lastX;
/* 425 */       this.deltaY = y - this.lastY;
/* 426 */       this.lastX = x;
/* 427 */       this.lastY = y;
/* 428 */       long deltaTime = currTime - this.lastTime;
/* 429 */       this.lastTime = currTime;
/* 430 */       int index = this.numSamples % this.sampleSize;
/* 431 */       this.meanX[index] = this.deltaX;
/* 432 */       this.meanY[index] = this.deltaY;
/* 433 */       this.meanTime[index] = deltaTime;
/* 434 */       this.numSamples++;
/*     */     }
/*     */     
/*     */     public float getVelocityX() {
/* 438 */       float meanX = getAverage(this.meanX, this.numSamples);
/* 439 */       float meanTime = (float)getAverage(this.meanTime, this.numSamples) / 1.0E9F;
/* 440 */       if (meanTime == 0.0F) return 0.0F; 
/* 441 */       return meanX / meanTime;
/*     */     }
/*     */     
/*     */     public float getVelocityY() {
/* 445 */       float meanY = getAverage(this.meanY, this.numSamples);
/* 446 */       float meanTime = (float)getAverage(this.meanTime, this.numSamples) / 1.0E9F;
/* 447 */       if (meanTime == 0.0F) return 0.0F; 
/* 448 */       return meanY / meanTime;
/*     */     }
/*     */     
/*     */     private float getAverage(float[] values, int numSamples) {
/* 452 */       numSamples = Math.min(this.sampleSize, numSamples);
/* 453 */       float sum = 0.0F;
/* 454 */       for (int i = 0; i < numSamples; i++) {
/* 455 */         sum += values[i];
/*     */       }
/* 457 */       return sum / numSamples;
/*     */     }
/*     */     
/*     */     private long getAverage(long[] values, int numSamples) {
/* 461 */       numSamples = Math.min(this.sampleSize, numSamples);
/* 462 */       long sum = 0L;
/* 463 */       for (int i = 0; i < numSamples; i++) {
/* 464 */         sum += values[i];
/*     */       }
/* 466 */       if (numSamples == 0) return 0L; 
/* 467 */       return sum / numSamples;
/*     */     }
/*     */     
/*     */     private float getSum(float[] values, int numSamples) {
/* 471 */       numSamples = Math.min(this.sampleSize, numSamples);
/* 472 */       float sum = 0.0F;
/* 473 */       for (int i = 0; i < numSamples; i++) {
/* 474 */         sum += values[i];
/*     */       }
/* 476 */       if (numSamples == 0) return 0.0F; 
/* 477 */       return sum;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\input\GestureDetector.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */