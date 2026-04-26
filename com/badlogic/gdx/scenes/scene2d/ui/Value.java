/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Layout;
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
/*     */ public abstract class Value
/*     */ {
/*     */   public float get() {
/*  29 */     return get(null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  36 */   public static final Fixed zero = new Fixed(0.0F);
/*     */   
/*     */   public static class Fixed
/*     */     extends Value
/*     */   {
/*  41 */     static final Fixed[] cache = new Fixed[111];
/*     */     
/*     */     private final float value;
/*     */     
/*     */     public Fixed(float value) {
/*  46 */       this.value = value;
/*     */     }
/*     */     
/*     */     public float get(@Null Actor context) {
/*  50 */       return this.value;
/*     */     }
/*     */     
/*     */     public String toString() {
/*  54 */       return Float.toString(this.value);
/*     */     }
/*     */     
/*     */     public static Fixed valueOf(float value) {
/*  58 */       if (value == 0.0F) return zero; 
/*  59 */       if (value >= -10.0F && value <= 100.0F && value == (int)value) {
/*  60 */         Fixed fixed = cache[(int)value + 10];
/*  61 */         if (fixed == null) cache[(int)value + 10] = fixed = new Fixed(value); 
/*  62 */         return fixed;
/*     */       } 
/*  64 */       return new Fixed(value);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*  69 */   public static Value minWidth = new Value() {
/*     */       public float get(@Null Actor context) {
/*  71 */         if (context instanceof Layout) return ((Layout)context).getMinWidth(); 
/*  72 */         return (context == null) ? 0.0F : context.getWidth();
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*  77 */   public static Value minHeight = new Value() {
/*     */       public float get(@Null Actor context) {
/*  79 */         if (context instanceof Layout) return ((Layout)context).getMinHeight(); 
/*  80 */         return (context == null) ? 0.0F : context.getHeight();
/*     */       }
/*     */     };
/*     */ 
/*     */   
/*  85 */   public static Value prefWidth = new Value() {
/*     */       public float get(@Null Actor context) {
/*  87 */         if (context instanceof Layout) return ((Layout)context).getPrefWidth(); 
/*  88 */         return (context == null) ? 0.0F : context.getWidth();
/*     */       }
/*     */     };
/*     */ 
/*     */ 
/*     */   
/*  94 */   public static Value prefHeight = new Value() {
/*     */       public float get(@Null Actor context) {
/*  96 */         if (context instanceof Layout) return ((Layout)context).getPrefHeight(); 
/*  97 */         return (context == null) ? 0.0F : context.getHeight();
/*     */       }
/*     */     };
/*     */ 
/*     */   
/* 102 */   public static Value maxWidth = new Value() {
/*     */       public float get(@Null Actor context) {
/* 104 */         if (context instanceof Layout) return ((Layout)context).getMaxWidth(); 
/* 105 */         return (context == null) ? 0.0F : context.getWidth();
/*     */       }
/*     */     };
/*     */ 
/*     */   
/* 110 */   public static Value maxHeight = new Value() {
/*     */       public float get(@Null Actor context) {
/* 112 */         if (context instanceof Layout) return ((Layout)context).getMaxHeight(); 
/* 113 */         return (context == null) ? 0.0F : context.getHeight();
/*     */       }
/*     */     };
/*     */   public abstract float get(@Null Actor paramActor);
/*     */   
/*     */   public static Value percentWidth(final float percent) {
/* 119 */     return new Value() {
/*     */         public float get(@Null Actor actor) {
/* 121 */           return actor.getWidth() * percent;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public static Value percentHeight(final float percent) {
/* 128 */     return new Value() {
/*     */         public float get(@Null Actor actor) {
/* 130 */           return actor.getHeight() * percent;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public static Value percentWidth(final float percent, final Actor actor) {
/* 137 */     if (actor == null) throw new IllegalArgumentException("actor cannot be null."); 
/* 138 */     return new Value() {
/*     */         public float get(@Null Actor context) {
/* 140 */           return actor.getWidth() * percent;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public static Value percentHeight(final float percent, final Actor actor) {
/* 147 */     if (actor == null) throw new IllegalArgumentException("actor cannot be null."); 
/* 148 */     return new Value() {
/*     */         public float get(@Null Actor context) {
/* 150 */           return actor.getHeight() * percent;
/*     */         }
/*     */       };
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\Value.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */