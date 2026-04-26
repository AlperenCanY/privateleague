/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.math.Circle;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.Event;
/*     */ import com.badlogic.gdx.scenes.scene2d.EventListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.Touchable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.Pools;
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
/*     */ public class Touchpad
/*     */   extends Widget
/*     */ {
/*     */   private TouchpadStyle style;
/*     */   boolean touched;
/*     */   boolean resetOnTouchUp = true;
/*     */   private float deadzoneRadius;
/*  45 */   private final Circle knobBounds = new Circle(0.0F, 0.0F, 0.0F);
/*  46 */   private final Circle touchBounds = new Circle(0.0F, 0.0F, 0.0F);
/*  47 */   private final Circle deadzoneBounds = new Circle(0.0F, 0.0F, 0.0F);
/*  48 */   private final Vector2 knobPosition = new Vector2();
/*  49 */   private final Vector2 knobPercent = new Vector2();
/*     */ 
/*     */   
/*     */   public Touchpad(float deadzoneRadius, Skin skin) {
/*  53 */     this(deadzoneRadius, skin.<TouchpadStyle>get(TouchpadStyle.class));
/*     */   }
/*     */ 
/*     */   
/*     */   public Touchpad(float deadzoneRadius, Skin skin, String styleName) {
/*  58 */     this(deadzoneRadius, skin.<TouchpadStyle>get(styleName, TouchpadStyle.class));
/*     */   }
/*     */ 
/*     */   
/*     */   public Touchpad(float deadzoneRadius, TouchpadStyle style) {
/*  63 */     if (deadzoneRadius < 0.0F) throw new IllegalArgumentException("deadzoneRadius must be > 0"); 
/*  64 */     this.deadzoneRadius = deadzoneRadius;
/*     */     
/*  66 */     this.knobPosition.set(getWidth() / 2.0F, getHeight() / 2.0F);
/*     */     
/*  68 */     setStyle(style);
/*  69 */     setSize(getPrefWidth(), getPrefHeight());
/*     */     
/*  71 */     addListener((EventListener)new InputListener() {
/*     */           public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
/*  73 */             if (Touchpad.this.touched) return false; 
/*  74 */             Touchpad.this.touched = true;
/*  75 */             Touchpad.this.calculatePositionAndValue(x, y, false);
/*  76 */             return true;
/*     */           }
/*     */           
/*     */           public void touchDragged(InputEvent event, float x, float y, int pointer) {
/*  80 */             Touchpad.this.calculatePositionAndValue(x, y, false);
/*     */           }
/*     */           
/*     */           public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
/*  84 */             Touchpad.this.touched = false;
/*  85 */             Touchpad.this.calculatePositionAndValue(x, y, Touchpad.this.resetOnTouchUp);
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   void calculatePositionAndValue(float x, float y, boolean isTouchUp) {
/*  91 */     float oldPositionX = this.knobPosition.x;
/*  92 */     float oldPositionY = this.knobPosition.y;
/*  93 */     float oldPercentX = this.knobPercent.x;
/*  94 */     float oldPercentY = this.knobPercent.y;
/*  95 */     float centerX = this.knobBounds.x;
/*  96 */     float centerY = this.knobBounds.y;
/*  97 */     this.knobPosition.set(centerX, centerY);
/*  98 */     this.knobPercent.set(0.0F, 0.0F);
/*  99 */     if (!isTouchUp && 
/* 100 */       !this.deadzoneBounds.contains(x, y)) {
/* 101 */       this.knobPercent.set((x - centerX) / this.knobBounds.radius, (y - centerY) / this.knobBounds.radius);
/* 102 */       float length = this.knobPercent.len();
/* 103 */       if (length > 1.0F) this.knobPercent.scl(1.0F / length); 
/* 104 */       if (this.knobBounds.contains(x, y)) {
/* 105 */         this.knobPosition.set(x, y);
/*     */       } else {
/* 107 */         this.knobPosition.set(this.knobPercent).nor().scl(this.knobBounds.radius).add(this.knobBounds.x, this.knobBounds.y);
/*     */       } 
/*     */     } 
/*     */     
/* 111 */     if (oldPercentX != this.knobPercent.x || oldPercentY != this.knobPercent.y) {
/* 112 */       ChangeListener.ChangeEvent changeEvent = (ChangeListener.ChangeEvent)Pools.obtain(ChangeListener.ChangeEvent.class);
/* 113 */       if (fire((Event)changeEvent)) {
/* 114 */         this.knobPercent.set(oldPercentX, oldPercentY);
/* 115 */         this.knobPosition.set(oldPositionX, oldPositionY);
/*     */       } 
/* 117 */       Pools.free(changeEvent);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setStyle(TouchpadStyle style) {
/* 122 */     if (style == null) throw new IllegalArgumentException("style cannot be null"); 
/* 123 */     this.style = style;
/* 124 */     invalidateHierarchy();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public TouchpadStyle getStyle() {
/* 130 */     return this.style;
/*     */   }
/*     */   
/*     */   public Actor hit(float x, float y, boolean touchable) {
/* 134 */     if (touchable && getTouchable() != Touchable.enabled) return null; 
/* 135 */     if (!isVisible()) return null; 
/* 136 */     return this.touchBounds.contains(x, y) ? this : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void layout() {
/* 141 */     float halfWidth = getWidth() / 2.0F;
/* 142 */     float halfHeight = getHeight() / 2.0F;
/* 143 */     float radius = Math.min(halfWidth, halfHeight);
/* 144 */     this.touchBounds.set(halfWidth, halfHeight, radius);
/* 145 */     if (this.style.knob != null) radius -= Math.max(this.style.knob.getMinWidth(), this.style.knob.getMinHeight()) / 2.0F; 
/* 146 */     this.knobBounds.set(halfWidth, halfHeight, radius);
/* 147 */     this.deadzoneBounds.set(halfWidth, halfHeight, this.deadzoneRadius);
/*     */     
/* 149 */     this.knobPosition.set(halfWidth, halfHeight);
/* 150 */     this.knobPercent.set(0.0F, 0.0F);
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/* 154 */     validate();
/*     */     
/* 156 */     Color c = getColor();
/* 157 */     batch.setColor(c.r, c.g, c.b, c.a * parentAlpha);
/*     */     
/* 159 */     float x = getX();
/* 160 */     float y = getY();
/* 161 */     float w = getWidth();
/* 162 */     float h = getHeight();
/*     */     
/* 164 */     Drawable bg = this.style.background;
/* 165 */     if (bg != null) bg.draw(batch, x, y, w, h);
/*     */     
/* 167 */     Drawable knob = this.style.knob;
/* 168 */     if (knob != null) {
/* 169 */       x += this.knobPosition.x - knob.getMinWidth() / 2.0F;
/* 170 */       y += this.knobPosition.y - knob.getMinHeight() / 2.0F;
/* 171 */       knob.draw(batch, x, y, knob.getMinWidth(), knob.getMinHeight());
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getPrefWidth() {
/* 176 */     return (this.style.background != null) ? this.style.background.getMinWidth() : 0.0F;
/*     */   }
/*     */   
/*     */   public float getPrefHeight() {
/* 180 */     return (this.style.background != null) ? this.style.background.getMinHeight() : 0.0F;
/*     */   }
/*     */   
/*     */   public boolean isTouched() {
/* 184 */     return this.touched;
/*     */   }
/*     */   
/*     */   public boolean getResetOnTouchUp() {
/* 188 */     return this.resetOnTouchUp;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setResetOnTouchUp(boolean reset) {
/* 193 */     this.resetOnTouchUp = reset;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDeadzone(float deadzoneRadius) {
/* 198 */     if (deadzoneRadius < 0.0F) throw new IllegalArgumentException("deadzoneRadius must be > 0"); 
/* 199 */     this.deadzoneRadius = deadzoneRadius;
/* 200 */     invalidate();
/*     */   }
/*     */ 
/*     */   
/*     */   public float getKnobX() {
/* 205 */     return this.knobPosition.x;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getKnobY() {
/* 210 */     return this.knobPosition.y;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getKnobPercentX() {
/* 216 */     return this.knobPercent.x;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getKnobPercentY() {
/* 222 */     return this.knobPercent.y;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class TouchpadStyle
/*     */   {
/*     */     @Null
/*     */     public Drawable background;
/*     */     @Null
/*     */     public Drawable knob;
/*     */     
/*     */     public TouchpadStyle() {}
/*     */     
/*     */     public TouchpadStyle(@Null Drawable background, @Null Drawable knob) {
/* 236 */       this.background = background;
/* 237 */       this.knob = knob;
/*     */     }
/*     */     
/*     */     public TouchpadStyle(TouchpadStyle style) {
/* 241 */       this.background = style.background;
/* 242 */       this.knob = style.knob;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\Touchpad.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */