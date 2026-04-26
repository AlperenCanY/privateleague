/*    */ package com.badlogic.gdx.scenes.scene2d.utils;
/*    */ 
/*    */ import com.badlogic.gdx.utils.Array;
/*    */ import com.badlogic.gdx.utils.OrderedSet;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ArraySelection<T>
/*    */   extends Selection<T>
/*    */ {
/*    */   private Array<T> array;
/*    */   private boolean rangeSelect = true;
/*    */   private T rangeStart;
/*    */   
/*    */   public ArraySelection(Array<T> array) {
/* 16 */     this.array = array;
/*    */   }
/*    */   
/*    */   public void choose(T item) {
/* 20 */     if (item == null) throw new IllegalArgumentException("item cannot be null."); 
/* 21 */     if (this.isDisabled)
/*    */       return; 
/* 23 */     if (!this.rangeSelect || !this.multiple) {
/* 24 */       super.choose(item);
/*    */       
/*    */       return;
/*    */     } 
/* 28 */     if (this.selected.size > 0 && UIUtils.shift()) {
/* 29 */       int rangeStartIndex = (this.rangeStart == null) ? -1 : this.array.indexOf(this.rangeStart, false);
/* 30 */       if (rangeStartIndex != -1) {
/* 31 */         T oldRangeStart = this.rangeStart;
/* 32 */         snapshot();
/*    */         
/* 34 */         int start = rangeStartIndex, end = this.array.indexOf(item, false);
/* 35 */         if (start > end) {
/* 36 */           int temp = end;
/* 37 */           end = start;
/* 38 */           start = temp;
/*    */         } 
/* 40 */         if (!UIUtils.ctrl()) this.selected.clear(8); 
/* 41 */         for (int i = start; i <= end; i++)
/* 42 */           this.selected.add(this.array.get(i)); 
/* 43 */         if (fireChangeEvent()) {
/* 44 */           revert();
/*    */         } else {
/* 46 */           changed();
/* 47 */         }  this.rangeStart = oldRangeStart;
/* 48 */         cleanup();
/*    */         return;
/*    */       } 
/*    */     } 
/* 52 */     super.choose(item);
/* 53 */     this.rangeStart = item;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void changed() {
/* 58 */     this.rangeStart = null;
/*    */   }
/*    */   
/*    */   public boolean getRangeSelect() {
/* 62 */     return this.rangeSelect;
/*    */   }
/*    */   
/*    */   public void setRangeSelect(boolean rangeSelect) {
/* 66 */     this.rangeSelect = rangeSelect;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void validate() {
/* 72 */     Array<T> array = this.array;
/* 73 */     if (array.size == 0) {
/* 74 */       clear();
/*    */       return;
/*    */     } 
/* 77 */     boolean changed = false;
/* 78 */     for (OrderedSet.OrderedSetIterator<T> orderedSetIterator = items().iterator(); orderedSetIterator.hasNext(); ) {
/* 79 */       T selected = orderedSetIterator.next();
/* 80 */       if (!array.contains(selected, false)) {
/* 81 */         orderedSetIterator.remove();
/* 82 */         changed = true;
/*    */       } 
/*    */     } 
/* 85 */     if (this.required && this.selected.size == 0) {
/* 86 */       set((T)array.first());
/* 87 */     } else if (changed) {
/* 88 */       changed();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\utils\ArraySelection.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */