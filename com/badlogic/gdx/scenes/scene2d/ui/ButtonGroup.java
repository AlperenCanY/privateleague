/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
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
/*     */ public class ButtonGroup<T extends Button>
/*     */ {
/*  28 */   private final Array<T> buttons = new Array();
/*  29 */   private Array<T> checkedButtons = new Array(1);
/*  30 */   private int maxCheckCount = 1; private int minCheckCount;
/*     */   private boolean uncheckLast = true;
/*     */   private T lastChecked;
/*     */   
/*     */   public ButtonGroup() {
/*  35 */     this.minCheckCount = 1;
/*     */   }
/*     */   
/*     */   public ButtonGroup(T... buttons) {
/*  39 */     this.minCheckCount = 0;
/*  40 */     add(buttons);
/*  41 */     this.minCheckCount = 1;
/*     */   }
/*     */   
/*     */   public void add(T button) {
/*  45 */     if (button == null) throw new IllegalArgumentException("button cannot be null."); 
/*  46 */     ((Button)button).buttonGroup = null;
/*  47 */     boolean shouldCheck = (button.isChecked() || this.buttons.size < this.minCheckCount);
/*  48 */     button.setChecked(false);
/*  49 */     ((Button)button).buttonGroup = this;
/*  50 */     this.buttons.add(button);
/*  51 */     button.setChecked(shouldCheck);
/*     */   }
/*     */   
/*     */   public void add(T... buttons) {
/*  55 */     if (buttons == null) throw new IllegalArgumentException("buttons cannot be null."); 
/*  56 */     for (int i = 0, n = buttons.length; i < n; i++)
/*  57 */       add(buttons[i]); 
/*     */   }
/*     */   
/*     */   public void remove(T button) {
/*  61 */     if (button == null) throw new IllegalArgumentException("button cannot be null."); 
/*  62 */     ((Button)button).buttonGroup = null;
/*  63 */     this.buttons.removeValue(button, true);
/*  64 */     this.checkedButtons.removeValue(button, true);
/*     */   }
/*     */   
/*     */   public void remove(T... buttons) {
/*  68 */     if (buttons == null) throw new IllegalArgumentException("buttons cannot be null."); 
/*  69 */     for (int i = 0, n = buttons.length; i < n; i++)
/*  70 */       remove(buttons[i]); 
/*     */   }
/*     */   
/*     */   public void clear() {
/*  74 */     this.buttons.clear();
/*  75 */     this.checkedButtons.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setChecked(String text) {
/*  80 */     if (text == null) throw new IllegalArgumentException("text cannot be null."); 
/*  81 */     for (int i = 0, n = this.buttons.size; i < n; i++) {
/*  82 */       Button button = (Button)this.buttons.get(i);
/*  83 */       if (button instanceof TextButton && text.contentEquals(((TextButton)button).getText())) {
/*  84 */         button.setChecked(true);
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canCheck(T button, boolean newState) {
/*  94 */     if (((Button)button).isChecked == newState) return false;
/*     */     
/*  96 */     if (!newState) {
/*     */       
/*  98 */       if (this.checkedButtons.size <= this.minCheckCount) return false; 
/*  99 */       this.checkedButtons.removeValue(button, true);
/*     */     } else {
/*     */       
/* 102 */       if (this.maxCheckCount != -1 && this.checkedButtons.size >= this.maxCheckCount) {
/* 103 */         if (!this.uncheckLast) return false; 
/* 104 */         int tries = 0; while (true) {
/* 105 */           int old = this.minCheckCount;
/* 106 */           this.minCheckCount = 0;
/* 107 */           this.lastChecked.setChecked(false);
/* 108 */           this.minCheckCount = old;
/* 109 */           if (((Button)button).isChecked == newState) return false; 
/* 110 */           if (this.checkedButtons.size < this.maxCheckCount)
/* 111 */             break;  if (tries++ > 10) return false; 
/*     */         } 
/*     */       } 
/* 114 */       this.checkedButtons.add(button);
/* 115 */       this.lastChecked = button;
/*     */     } 
/*     */     
/* 118 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void uncheckAll() {
/* 123 */     int old = this.minCheckCount;
/* 124 */     this.minCheckCount = 0;
/* 125 */     for (int i = 0, n = this.buttons.size; i < n; i++) {
/* 126 */       Button button = (Button)this.buttons.get(i);
/* 127 */       button.setChecked(false);
/*     */     } 
/* 129 */     this.minCheckCount = old;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public T getChecked() {
/* 134 */     if (this.checkedButtons.size > 0) return (T)this.checkedButtons.get(0); 
/* 135 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCheckedIndex() {
/* 140 */     if (this.checkedButtons.size > 0) return this.buttons.indexOf(this.checkedButtons.get(0), true); 
/* 141 */     return -1;
/*     */   }
/*     */   
/*     */   public Array<T> getAllChecked() {
/* 145 */     return this.checkedButtons;
/*     */   }
/*     */   
/*     */   public Array<T> getButtons() {
/* 149 */     return this.buttons;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMinCheckCount(int minCheckCount) {
/* 154 */     this.minCheckCount = minCheckCount;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMaxCheckCount(int maxCheckCount) {
/* 159 */     if (maxCheckCount == 0) maxCheckCount = -1; 
/* 160 */     this.maxCheckCount = maxCheckCount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUncheckLast(boolean uncheckLast) {
/* 167 */     this.uncheckLast = uncheckLast;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\ButtonGroup.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */