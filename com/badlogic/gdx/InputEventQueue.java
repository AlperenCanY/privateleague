/*     */ package com.badlogic.gdx;
/*     */ 
/*     */ import com.badlogic.gdx.utils.IntArray;
/*     */ import com.badlogic.gdx.utils.Null;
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
/*     */ public class InputEventQueue
/*     */ {
/*     */   private static final int SKIP = -1;
/*     */   private static final int KEY_DOWN = 0;
/*     */   private static final int KEY_UP = 1;
/*     */   private static final int KEY_TYPED = 2;
/*     */   private static final int TOUCH_DOWN = 3;
/*     */   private static final int TOUCH_UP = 4;
/*     */   private static final int TOUCH_DRAGGED = 5;
/*     */   private static final int MOUSE_MOVED = 6;
/*     */   private static final int SCROLLED = 7;
/*  36 */   private final IntArray queue = new IntArray();
/*  37 */   private final IntArray processingQueue = new IntArray();
/*     */   private long currentEventTime;
/*     */   
/*     */   public void drain(@Null InputProcessor processor) {
/*  41 */     synchronized (this) {
/*  42 */       if (processor == null) {
/*  43 */         this.queue.clear();
/*     */         return;
/*     */       } 
/*  46 */       this.processingQueue.addAll(this.queue);
/*  47 */       this.queue.clear();
/*     */     } 
/*  49 */     int[] q = this.processingQueue.items;
/*  50 */     for (int i = 0, n = this.processingQueue.size; i < n; ) {
/*  51 */       int type = q[i++];
/*  52 */       this.currentEventTime = q[i++] << 32L | q[i++] & 0xFFFFFFFFL;
/*  53 */       switch (type) {
/*     */         case -1:
/*  55 */           i += q[i];
/*     */           continue;
/*     */         case 0:
/*  58 */           processor.keyDown(q[i++]);
/*     */           continue;
/*     */         case 1:
/*  61 */           processor.keyUp(q[i++]);
/*     */           continue;
/*     */         case 2:
/*  64 */           processor.keyTyped((char)q[i++]);
/*     */           continue;
/*     */         case 3:
/*  67 */           processor.touchDown(q[i++], q[i++], q[i++], q[i++]);
/*     */           continue;
/*     */         case 4:
/*  70 */           processor.touchUp(q[i++], q[i++], q[i++], q[i++]);
/*     */           continue;
/*     */         case 5:
/*  73 */           processor.touchDragged(q[i++], q[i++], q[i++]);
/*     */           continue;
/*     */         case 6:
/*  76 */           processor.mouseMoved(q[i++], q[i++]);
/*     */           continue;
/*     */         case 7:
/*  79 */           processor.scrolled(NumberUtils.intBitsToFloat(q[i++]), NumberUtils.intBitsToFloat(q[i++]));
/*     */           continue;
/*     */       } 
/*  82 */       throw new RuntimeException();
/*     */     } 
/*     */     
/*  85 */     this.processingQueue.clear();
/*     */   }
/*     */   
/*     */   private synchronized int next(int nextType, int i) {
/*  89 */     int[] q = this.queue.items;
/*  90 */     for (int n = this.queue.size; i < n; ) {
/*  91 */       int type = q[i];
/*  92 */       if (type == nextType) return i; 
/*  93 */       i += 3;
/*  94 */       switch (type) {
/*     */         case -1:
/*  96 */           i += q[i];
/*     */           continue;
/*     */         case 0:
/*  99 */           i++;
/*     */           continue;
/*     */         case 1:
/* 102 */           i++;
/*     */           continue;
/*     */         case 2:
/* 105 */           i++;
/*     */           continue;
/*     */         case 3:
/* 108 */           i += 4;
/*     */           continue;
/*     */         case 4:
/* 111 */           i += 4;
/*     */           continue;
/*     */         case 5:
/* 114 */           i += 3;
/*     */           continue;
/*     */         case 6:
/* 117 */           i += 2;
/*     */           continue;
/*     */         case 7:
/* 120 */           i += 2;
/*     */           continue;
/*     */       } 
/* 123 */       throw new RuntimeException();
/*     */     } 
/*     */     
/* 126 */     return -1;
/*     */   }
/*     */   
/*     */   private void queueTime(long time) {
/* 130 */     this.queue.add((int)(time >> 32L));
/* 131 */     this.queue.add((int)time);
/*     */   }
/*     */   
/*     */   public synchronized boolean keyDown(int keycode, long time) {
/* 135 */     this.queue.add(0);
/* 136 */     queueTime(time);
/* 137 */     this.queue.add(keycode);
/* 138 */     return false;
/*     */   }
/*     */   
/*     */   public synchronized boolean keyUp(int keycode, long time) {
/* 142 */     this.queue.add(1);
/* 143 */     queueTime(time);
/* 144 */     this.queue.add(keycode);
/* 145 */     return false;
/*     */   }
/*     */   
/*     */   public synchronized boolean keyTyped(char character, long time) {
/* 149 */     this.queue.add(2);
/* 150 */     queueTime(time);
/* 151 */     this.queue.add(character);
/* 152 */     return false;
/*     */   }
/*     */   
/*     */   public synchronized boolean touchDown(int screenX, int screenY, int pointer, int button, long time) {
/* 156 */     this.queue.add(3);
/* 157 */     queueTime(time);
/* 158 */     this.queue.add(screenX);
/* 159 */     this.queue.add(screenY);
/* 160 */     this.queue.add(pointer);
/* 161 */     this.queue.add(button);
/* 162 */     return false;
/*     */   }
/*     */   
/*     */   public synchronized boolean touchUp(int screenX, int screenY, int pointer, int button, long time) {
/* 166 */     this.queue.add(4);
/* 167 */     queueTime(time);
/* 168 */     this.queue.add(screenX);
/* 169 */     this.queue.add(screenY);
/* 170 */     this.queue.add(pointer);
/* 171 */     this.queue.add(button);
/* 172 */     return false;
/*     */   }
/*     */   
/*     */   public synchronized boolean touchDragged(int screenX, int screenY, int pointer, long time) {
/*     */     int i;
/* 177 */     for (i = next(5, 0); i >= 0; i = next(5, i + 6)) {
/* 178 */       if (this.queue.get(i + 5) == pointer) {
/* 179 */         this.queue.set(i, -1);
/* 180 */         this.queue.set(i + 3, 3);
/*     */       } 
/*     */     } 
/* 183 */     this.queue.add(5);
/* 184 */     queueTime(time);
/* 185 */     this.queue.add(screenX);
/* 186 */     this.queue.add(screenY);
/* 187 */     this.queue.add(pointer);
/* 188 */     return false;
/*     */   }
/*     */   
/*     */   public synchronized boolean mouseMoved(int screenX, int screenY, long time) {
/*     */     int i;
/* 193 */     for (i = next(6, 0); i >= 0; i = next(6, i + 5)) {
/* 194 */       this.queue.set(i, -1);
/* 195 */       this.queue.set(i + 3, 2);
/*     */     } 
/* 197 */     this.queue.add(6);
/* 198 */     queueTime(time);
/* 199 */     this.queue.add(screenX);
/* 200 */     this.queue.add(screenY);
/* 201 */     return false;
/*     */   }
/*     */   
/*     */   public synchronized boolean scrolled(float amountX, float amountY, long time) {
/* 205 */     this.queue.add(7);
/* 206 */     queueTime(time);
/* 207 */     this.queue.add(NumberUtils.floatToIntBits(amountX));
/* 208 */     this.queue.add(NumberUtils.floatToIntBits(amountY));
/* 209 */     return false;
/*     */   }
/*     */   
/*     */   public long getCurrentEventTime() {
/* 213 */     return this.currentEventTime;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\InputEventQueue.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */