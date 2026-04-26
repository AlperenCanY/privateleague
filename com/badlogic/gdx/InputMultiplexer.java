/*     */ package com.badlogic.gdx;
/*     */ 
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.SnapshotArray;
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
/*     */ public class InputMultiplexer
/*     */   implements InputProcessor
/*     */ {
/*  26 */   private SnapshotArray<InputProcessor> processors = new SnapshotArray(4);
/*     */ 
/*     */   
/*     */   public InputMultiplexer() {}
/*     */   
/*     */   public InputMultiplexer(InputProcessor... processors) {
/*  32 */     this.processors.addAll((Object[])processors);
/*     */   }
/*     */   
/*     */   public void addProcessor(int index, InputProcessor processor) {
/*  36 */     if (processor == null) throw new NullPointerException("processor cannot be null"); 
/*  37 */     this.processors.insert(index, processor);
/*     */   }
/*     */   
/*     */   public void removeProcessor(int index) {
/*  41 */     this.processors.removeIndex(index);
/*     */   }
/*     */   
/*     */   public void addProcessor(InputProcessor processor) {
/*  45 */     if (processor == null) throw new NullPointerException("processor cannot be null"); 
/*  46 */     this.processors.add(processor);
/*     */   }
/*     */   
/*     */   public void removeProcessor(InputProcessor processor) {
/*  50 */     this.processors.removeValue(processor, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/*  55 */     return this.processors.size;
/*     */   }
/*     */   
/*     */   public void clear() {
/*  59 */     this.processors.clear();
/*     */   }
/*     */   
/*     */   public void setProcessors(InputProcessor... processors) {
/*  63 */     this.processors.clear();
/*  64 */     this.processors.addAll((Object[])processors);
/*     */   }
/*     */   
/*     */   public void setProcessors(Array<InputProcessor> processors) {
/*  68 */     this.processors.clear();
/*  69 */     this.processors.addAll(processors);
/*     */   }
/*     */   
/*     */   public SnapshotArray<InputProcessor> getProcessors() {
/*  73 */     return this.processors;
/*     */   }
/*     */   
/*     */   public boolean keyDown(int keycode) {
/*  77 */     Object[] items = this.processors.begin();
/*     */     
/*  79 */     try { for (int i = 0, n = this.processors.size; i < n; i++) {
/*  80 */         if (((InputProcessor)items[i]).keyDown(keycode)) return true; 
/*     */       }  }
/*  82 */     finally { this.processors.end(); }
/*     */     
/*  84 */     return false;
/*     */   }
/*     */   
/*     */   public boolean keyUp(int keycode) {
/*  88 */     Object[] items = this.processors.begin();
/*     */     
/*  90 */     try { for (int i = 0, n = this.processors.size; i < n; i++) {
/*  91 */         if (((InputProcessor)items[i]).keyUp(keycode)) return true; 
/*     */       }  }
/*  93 */     finally { this.processors.end(); }
/*     */     
/*  95 */     return false;
/*     */   }
/*     */   
/*     */   public boolean keyTyped(char character) {
/*  99 */     Object[] items = this.processors.begin();
/*     */     
/* 101 */     try { for (int i = 0, n = this.processors.size; i < n; i++) {
/* 102 */         if (((InputProcessor)items[i]).keyTyped(character)) return true; 
/*     */       }  }
/* 104 */     finally { this.processors.end(); }
/*     */     
/* 106 */     return false;
/*     */   }
/*     */   
/*     */   public boolean touchDown(int screenX, int screenY, int pointer, int button) {
/* 110 */     Object[] items = this.processors.begin();
/*     */     
/* 112 */     try { for (int i = 0, n = this.processors.size; i < n; i++) {
/* 113 */         if (((InputProcessor)items[i]).touchDown(screenX, screenY, pointer, button)) return true; 
/*     */       }  }
/* 115 */     finally { this.processors.end(); }
/*     */     
/* 117 */     return false;
/*     */   }
/*     */   
/*     */   public boolean touchUp(int screenX, int screenY, int pointer, int button) {
/* 121 */     Object[] items = this.processors.begin();
/*     */     
/* 123 */     try { for (int i = 0, n = this.processors.size; i < n; i++) {
/* 124 */         if (((InputProcessor)items[i]).touchUp(screenX, screenY, pointer, button)) return true; 
/*     */       }  }
/* 126 */     finally { this.processors.end(); }
/*     */     
/* 128 */     return false;
/*     */   }
/*     */   
/*     */   public boolean touchDragged(int screenX, int screenY, int pointer) {
/* 132 */     Object[] items = this.processors.begin();
/*     */     
/* 134 */     try { for (int i = 0, n = this.processors.size; i < n; i++) {
/* 135 */         if (((InputProcessor)items[i]).touchDragged(screenX, screenY, pointer)) return true; 
/*     */       }  }
/* 137 */     finally { this.processors.end(); }
/*     */     
/* 139 */     return false;
/*     */   }
/*     */   
/*     */   public boolean mouseMoved(int screenX, int screenY) {
/* 143 */     Object[] items = this.processors.begin();
/*     */     
/* 145 */     try { for (int i = 0, n = this.processors.size; i < n; i++) {
/* 146 */         if (((InputProcessor)items[i]).mouseMoved(screenX, screenY)) return true; 
/*     */       }  }
/* 148 */     finally { this.processors.end(); }
/*     */     
/* 150 */     return false;
/*     */   }
/*     */   
/*     */   public boolean scrolled(float amountX, float amountY) {
/* 154 */     Object[] items = this.processors.begin();
/*     */     
/* 156 */     try { for (int i = 0, n = this.processors.size; i < n; i++) {
/* 157 */         if (((InputProcessor)items[i]).scrolled(amountX, amountY)) return true; 
/*     */       }  }
/* 159 */     finally { this.processors.end(); }
/*     */     
/* 161 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\InputMultiplexer.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */