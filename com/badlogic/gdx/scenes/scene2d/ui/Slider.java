/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.math.Interpolation;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.Event;
/*     */ import com.badlogic.gdx.scenes.scene2d.EventListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputListener;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Slider
/*     */   extends ProgressBar
/*     */ {
/*  42 */   int button = -1;
/*  43 */   int draggingPointer = -1;
/*     */   boolean mouseOver;
/*  45 */   private Interpolation visualInterpolationInverse = Interpolation.linear;
/*     */   private float[] snapValues;
/*     */   private float threshold;
/*     */   
/*     */   public Slider(float min, float max, float stepSize, boolean vertical, Skin skin) {
/*  50 */     this(min, max, stepSize, vertical, skin.<SliderStyle>get("default-" + (vertical ? "vertical" : "horizontal"), SliderStyle.class));
/*     */   }
/*     */   
/*     */   public Slider(float min, float max, float stepSize, boolean vertical, Skin skin, String styleName) {
/*  54 */     this(min, max, stepSize, vertical, skin.<SliderStyle>get(styleName, SliderStyle.class));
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
/*     */   public Slider(float min, float max, float stepSize, boolean vertical, SliderStyle style) {
/*  67 */     super(min, max, stepSize, vertical, style);
/*     */     
/*  69 */     addListener((EventListener)new InputListener() {
/*     */           public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
/*  71 */             if (Slider.this.disabled) return false; 
/*  72 */             if (Slider.this.button != -1 && Slider.this.button != button) return false; 
/*  73 */             if (Slider.this.draggingPointer != -1) return false; 
/*  74 */             Slider.this.draggingPointer = pointer;
/*  75 */             Slider.this.calculatePositionAndValue(x, y);
/*  76 */             return true;
/*     */           }
/*     */           
/*     */           public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
/*  80 */             if (pointer != Slider.this.draggingPointer)
/*  81 */               return;  Slider.this.draggingPointer = -1;
/*     */             
/*  83 */             if (event.isTouchFocusCancel() || !Slider.this.calculatePositionAndValue(x, y)) {
/*     */               
/*  85 */               ChangeListener.ChangeEvent changeEvent = (ChangeListener.ChangeEvent)Pools.obtain(ChangeListener.ChangeEvent.class);
/*  86 */               Slider.this.fire((Event)changeEvent);
/*  87 */               Pools.free(changeEvent);
/*     */             } 
/*     */           }
/*     */           
/*     */           public void touchDragged(InputEvent event, float x, float y, int pointer) {
/*  92 */             Slider.this.calculatePositionAndValue(x, y);
/*     */           }
/*     */           
/*     */           public void enter(InputEvent event, float x, float y, int pointer, @Null Actor fromActor) {
/*  96 */             if (pointer == -1) Slider.this.mouseOver = true; 
/*     */           }
/*     */           
/*     */           public void exit(InputEvent event, float x, float y, int pointer, @Null Actor toActor) {
/* 100 */             if (pointer == -1) Slider.this.mouseOver = false;
/*     */           
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public SliderStyle getStyle() {
/* 108 */     return (SliderStyle)super.getStyle();
/*     */   }
/*     */   
/*     */   public boolean isOver() {
/* 112 */     return this.mouseOver;
/*     */   }
/*     */   @Null
/*     */   protected Drawable getBackgroundDrawable() {
/* 116 */     SliderStyle style = (SliderStyle)super.getStyle();
/* 117 */     if (this.disabled && style.disabledBackground != null) return style.disabledBackground; 
/* 118 */     if (isDragging() && style.backgroundDown != null) return style.backgroundDown; 
/* 119 */     if (this.mouseOver && style.backgroundOver != null) return style.backgroundOver; 
/* 120 */     return style.background;
/*     */   }
/*     */   @Null
/*     */   protected Drawable getKnobDrawable() {
/* 124 */     SliderStyle style = (SliderStyle)super.getStyle();
/* 125 */     if (this.disabled && style.disabledKnob != null) return style.disabledKnob; 
/* 126 */     if (isDragging() && style.knobDown != null) return style.knobDown; 
/* 127 */     if (this.mouseOver && style.knobOver != null) return style.knobOver; 
/* 128 */     return style.knob;
/*     */   }
/*     */   
/*     */   protected Drawable getKnobBeforeDrawable() {
/* 132 */     SliderStyle style = (SliderStyle)super.getStyle();
/* 133 */     if (this.disabled && style.disabledKnobBefore != null) return style.disabledKnobBefore; 
/* 134 */     if (isDragging() && style.knobBeforeDown != null) return style.knobBeforeDown; 
/* 135 */     if (this.mouseOver && style.knobBeforeOver != null) return style.knobBeforeOver; 
/* 136 */     return style.knobBefore;
/*     */   }
/*     */   
/*     */   protected Drawable getKnobAfterDrawable() {
/* 140 */     SliderStyle style = (SliderStyle)super.getStyle();
/* 141 */     if (this.disabled && style.disabledKnobAfter != null) return style.disabledKnobAfter; 
/* 142 */     if (isDragging() && style.knobAfterDown != null) return style.knobAfterDown; 
/* 143 */     if (this.mouseOver && style.knobAfterOver != null) return style.knobAfterOver; 
/* 144 */     return style.knobAfter;
/*     */   }
/*     */   boolean calculatePositionAndValue(float x, float y) {
/*     */     float value;
/* 148 */     SliderStyle style = getStyle();
/* 149 */     Drawable knob = style.knob;
/* 150 */     Drawable bg = getBackgroundDrawable();
/*     */ 
/*     */     
/* 153 */     float oldPosition = this.position;
/*     */     
/* 155 */     float min = getMinValue();
/* 156 */     float max = getMaxValue();
/*     */     
/* 158 */     if (this.vertical) {
/* 159 */       float height = getHeight() - bg.getTopHeight() - bg.getBottomHeight();
/* 160 */       float knobHeight = (knob == null) ? 0.0F : knob.getMinHeight();
/* 161 */       this.position = y - bg.getBottomHeight() - knobHeight * 0.5F;
/* 162 */       value = min + (max - min) * this.visualInterpolationInverse.apply(this.position / (height - knobHeight));
/* 163 */       this.position = Math.max(Math.min(0.0F, bg.getBottomHeight()), this.position);
/* 164 */       this.position = Math.min(height - knobHeight, this.position);
/*     */     } else {
/* 166 */       float width = getWidth() - bg.getLeftWidth() - bg.getRightWidth();
/* 167 */       float knobWidth = (knob == null) ? 0.0F : knob.getMinWidth();
/* 168 */       this.position = x - bg.getLeftWidth() - knobWidth * 0.5F;
/* 169 */       value = min + (max - min) * this.visualInterpolationInverse.apply(this.position / (width - knobWidth));
/* 170 */       this.position = Math.max(Math.min(0.0F, bg.getLeftWidth()), this.position);
/* 171 */       this.position = Math.min(width - knobWidth, this.position);
/*     */     } 
/*     */     
/* 174 */     float oldValue = value;
/* 175 */     if (!Gdx.input.isKeyPressed(59) && !Gdx.input.isKeyPressed(60)) value = snap(value); 
/* 176 */     boolean valueSet = setValue(value);
/* 177 */     if (value == oldValue) this.position = oldPosition; 
/* 178 */     return valueSet;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float snap(float value) {
/* 183 */     if (this.snapValues == null || this.snapValues.length == 0) return value; 
/* 184 */     float bestDiff = -1.0F, bestValue = 0.0F;
/* 185 */     for (int i = 0; i < this.snapValues.length; i++) {
/* 186 */       float snapValue = this.snapValues[i];
/* 187 */       float diff = Math.abs(value - snapValue);
/* 188 */       if (diff <= this.threshold && (
/* 189 */         bestDiff == -1.0F || diff < bestDiff)) {
/* 190 */         bestDiff = diff;
/* 191 */         bestValue = snapValue;
/*     */       } 
/*     */     } 
/*     */     
/* 195 */     return (bestDiff == -1.0F) ? value : bestValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSnapToValues(@Null float[] values, float threshold) {
/* 201 */     this.snapValues = values;
/* 202 */     this.threshold = threshold;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDragging() {
/* 207 */     return (this.draggingPointer != -1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setButton(int button) {
/* 212 */     this.button = button;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisualInterpolationInverse(Interpolation interpolation) {
/* 218 */     this.visualInterpolationInverse = interpolation;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisualPercent(float percent) {
/* 224 */     setValue(this.min + (this.max - this.min) * this.visualInterpolationInverse.apply(percent));
/*     */   }
/*     */   
/*     */   public static class SliderStyle
/*     */     extends ProgressBar.ProgressBarStyle
/*     */   {
/*     */     @Null
/*     */     public Drawable backgroundOver;
/*     */     @Null
/*     */     public Drawable backgroundDown;
/*     */     @Null
/*     */     public Drawable knobOver;
/*     */     @Null
/*     */     public Drawable knobDown;
/*     */     
/*     */     public SliderStyle(@Null Drawable background, @Null Drawable knob) {
/* 240 */       super(background, knob); } @Null
/*     */     public Drawable knobBeforeOver; @Null
/*     */     public Drawable knobBeforeDown; @Null
/*     */     public Drawable knobAfterOver; @Null
/* 244 */     public Drawable knobAfterDown; public SliderStyle() {} public SliderStyle(SliderStyle style) { super(style);
/* 245 */       this.backgroundOver = style.backgroundOver;
/* 246 */       this.backgroundDown = style.backgroundDown;
/*     */       
/* 248 */       this.knobOver = style.knobOver;
/* 249 */       this.knobDown = style.knobDown;
/*     */       
/* 251 */       this.knobBeforeOver = style.knobBeforeOver;
/* 252 */       this.knobBeforeDown = style.knobBeforeDown;
/*     */       
/* 254 */       this.knobAfterOver = style.knobAfterOver;
/* 255 */       this.knobAfterDown = style.knobAfterDown; }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\Slider.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */