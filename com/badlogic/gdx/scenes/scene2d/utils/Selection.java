/*     */ package com.badlogic.gdx.scenes.scene2d.utils;
/*     */ 
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.OrderedSet;
/*     */ import com.badlogic.gdx.utils.Pools;
/*     */ import java.util.Iterator;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Selection<T>
/*     */   implements Disableable, Iterable<T>
/*     */ {
/*     */   @Null
/*     */   private Actor actor;
/*  18 */   final OrderedSet<T> selected = new OrderedSet();
/*  19 */   private final OrderedSet<T> old = new OrderedSet();
/*     */   boolean isDisabled;
/*     */   private boolean toggle;
/*     */   boolean multiple;
/*     */   boolean required;
/*     */   private boolean programmaticChangeEvents = true;
/*     */   @Null
/*     */   T lastSelected;
/*     */   
/*     */   public void setActor(@Null Actor actor) {
/*  29 */     this.actor = actor;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void choose(T item) {
/*  35 */     if (item == null) throw new IllegalArgumentException("item cannot be null."); 
/*  36 */     if (this.isDisabled)
/*  37 */       return;  snapshot();
/*     */     
/*  39 */     try { if ((this.toggle || UIUtils.ctrl()) && this.selected.contains(item)) {
/*  40 */         if (this.required && this.selected.size == 1)
/*  41 */           return;  this.selected.remove(item);
/*  42 */         this.lastSelected = null;
/*     */       } else {
/*  44 */         boolean modified = false;
/*  45 */         if (!this.multiple || (!this.toggle && !UIUtils.ctrl())) {
/*  46 */           if (this.selected.size == 1 && this.selected.contains(item))
/*  47 */             return;  modified = (this.selected.size > 0);
/*  48 */           this.selected.clear(8);
/*     */         } 
/*  50 */         if (!this.selected.add(item) && !modified)
/*  51 */           return;  this.lastSelected = item;
/*     */       } 
/*  53 */       if (fireChangeEvent()) {
/*  54 */         revert();
/*     */       } else {
/*  56 */         changed();
/*     */       }  }
/*  58 */     finally { cleanup(); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public boolean hasItems() {
/*  65 */     return (this.selected.size > 0);
/*     */   }
/*     */   
/*     */   public boolean notEmpty() {
/*  69 */     return (this.selected.size > 0);
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/*  73 */     return (this.selected.size == 0);
/*     */   }
/*     */   
/*     */   public int size() {
/*  77 */     return this.selected.size;
/*     */   }
/*     */   
/*     */   public OrderedSet<T> items() {
/*  81 */     return this.selected;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public T first() {
/*  86 */     return (this.selected.size == 0) ? null : (T)this.selected.first();
/*     */   }
/*     */   
/*     */   void snapshot() {
/*  90 */     this.old.clear(this.selected.size);
/*  91 */     this.old.addAll(this.selected);
/*     */   }
/*     */   
/*     */   void revert() {
/*  95 */     this.selected.clear(this.old.size);
/*  96 */     this.selected.addAll(this.old);
/*     */   }
/*     */   
/*     */   void cleanup() {
/* 100 */     this.old.clear(32);
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(T item) {
/* 105 */     if (item == null) throw new IllegalArgumentException("item cannot be null."); 
/* 106 */     if (this.selected.size == 1 && this.selected.first() == item)
/* 107 */       return;  snapshot();
/* 108 */     this.selected.clear(8);
/* 109 */     this.selected.add(item);
/* 110 */     if (this.programmaticChangeEvents && fireChangeEvent()) {
/* 111 */       revert();
/*     */     } else {
/* 113 */       this.lastSelected = item;
/* 114 */       changed();
/*     */     } 
/* 116 */     cleanup();
/*     */   }
/*     */   
/*     */   public void setAll(Array<T> items) {
/* 120 */     boolean added = false;
/* 121 */     snapshot();
/* 122 */     this.lastSelected = null;
/* 123 */     this.selected.clear(items.size);
/* 124 */     for (int i = 0, n = items.size; i < n; i++) {
/* 125 */       T item = (T)items.get(i);
/* 126 */       if (item == null) throw new IllegalArgumentException("item cannot be null."); 
/* 127 */       if (this.selected.add(item)) added = true; 
/*     */     } 
/* 129 */     if (added) {
/* 130 */       if (this.programmaticChangeEvents && fireChangeEvent()) {
/* 131 */         revert();
/* 132 */       } else if (items.size > 0) {
/* 133 */         this.lastSelected = (T)items.peek();
/* 134 */         changed();
/*     */       } 
/*     */     }
/* 137 */     cleanup();
/*     */   }
/*     */ 
/*     */   
/*     */   public void add(T item) {
/* 142 */     if (item == null) throw new IllegalArgumentException("item cannot be null."); 
/* 143 */     if (!this.selected.add(item))
/* 144 */       return;  if (this.programmaticChangeEvents && fireChangeEvent()) {
/* 145 */       this.selected.remove(item);
/*     */     } else {
/* 147 */       this.lastSelected = item;
/* 148 */       changed();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void addAll(Array<T> items) {
/* 153 */     boolean added = false;
/* 154 */     snapshot();
/* 155 */     for (int i = 0, n = items.size; i < n; i++) {
/* 156 */       T item = (T)items.get(i);
/* 157 */       if (item == null) throw new IllegalArgumentException("item cannot be null."); 
/* 158 */       if (this.selected.add(item)) added = true; 
/*     */     } 
/* 160 */     if (added) {
/* 161 */       if (this.programmaticChangeEvents && fireChangeEvent()) {
/* 162 */         revert();
/*     */       } else {
/* 164 */         this.lastSelected = (T)items.peek();
/* 165 */         changed();
/*     */       } 
/*     */     }
/* 168 */     cleanup();
/*     */   }
/*     */   
/*     */   public void remove(T item) {
/* 172 */     if (item == null) throw new IllegalArgumentException("item cannot be null."); 
/* 173 */     if (!this.selected.remove(item))
/* 174 */       return;  if (this.programmaticChangeEvents && fireChangeEvent()) {
/* 175 */       this.selected.add(item);
/*     */     } else {
/* 177 */       this.lastSelected = null;
/* 178 */       changed();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void removeAll(Array<T> items) {
/* 183 */     boolean removed = false;
/* 184 */     snapshot();
/* 185 */     for (int i = 0, n = items.size; i < n; i++) {
/* 186 */       T item = (T)items.get(i);
/* 187 */       if (item == null) throw new IllegalArgumentException("item cannot be null."); 
/* 188 */       if (this.selected.remove(item)) removed = true; 
/*     */     } 
/* 190 */     if (removed) {
/* 191 */       if (this.programmaticChangeEvents && fireChangeEvent()) {
/* 192 */         revert();
/*     */       } else {
/* 194 */         this.lastSelected = null;
/* 195 */         changed();
/*     */       } 
/*     */     }
/* 198 */     cleanup();
/*     */   }
/*     */   
/*     */   public void clear() {
/* 202 */     if (this.selected.size == 0)
/* 203 */       return;  snapshot();
/* 204 */     this.selected.clear(8);
/* 205 */     if (this.programmaticChangeEvents && fireChangeEvent()) {
/* 206 */       revert();
/*     */     } else {
/* 208 */       this.lastSelected = null;
/* 209 */       changed();
/*     */     } 
/* 211 */     cleanup();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void changed() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean fireChangeEvent() {
/* 222 */     if (this.actor == null) return false; 
/* 223 */     ChangeListener.ChangeEvent changeEvent = (ChangeListener.ChangeEvent)Pools.obtain(ChangeListener.ChangeEvent.class);
/*     */     try {
/* 225 */       return this.actor.fire(changeEvent);
/*     */     } finally {
/* 227 */       Pools.free(changeEvent);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean contains(@Null T item) {
/* 233 */     if (item == null) return false; 
/* 234 */     return this.selected.contains(item);
/*     */   }
/*     */   
/*     */   @Null
/*     */   public T getLastSelected() {
/* 239 */     if (this.lastSelected != null)
/* 240 */       return this.lastSelected; 
/* 241 */     if (this.selected.size > 0) {
/* 242 */       return (T)this.selected.first();
/*     */     }
/* 244 */     return null;
/*     */   }
/*     */   
/*     */   public Iterator<T> iterator() {
/* 248 */     return (Iterator<T>)this.selected.iterator();
/*     */   }
/*     */   
/*     */   public Array<T> toArray() {
/* 252 */     return this.selected.iterator().toArray();
/*     */   }
/*     */   
/*     */   public Array<T> toArray(Array<T> array) {
/* 256 */     return this.selected.iterator().toArray(array);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDisabled(boolean isDisabled) {
/* 261 */     this.isDisabled = isDisabled;
/*     */   }
/*     */   
/*     */   public boolean isDisabled() {
/* 265 */     return this.isDisabled;
/*     */   }
/*     */   
/*     */   public boolean getToggle() {
/* 269 */     return this.toggle;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setToggle(boolean toggle) {
/* 274 */     this.toggle = toggle;
/*     */   }
/*     */   
/*     */   public boolean getMultiple() {
/* 278 */     return this.multiple;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMultiple(boolean multiple) {
/* 283 */     this.multiple = multiple;
/*     */   }
/*     */   
/*     */   public boolean getRequired() {
/* 287 */     return this.required;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRequired(boolean required) {
/* 292 */     this.required = required;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setProgrammaticChangeEvents(boolean programmaticChangeEvents) {
/* 297 */     this.programmaticChangeEvents = programmaticChangeEvents;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 301 */     return this.selected.toString();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\utils\Selection.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */