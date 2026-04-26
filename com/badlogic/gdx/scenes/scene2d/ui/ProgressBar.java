/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.math.Interpolation;
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.scenes.scene2d.Event;
/*     */ import com.badlogic.gdx.scenes.scene2d.Stage;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Disableable;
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
/*     */ public class ProgressBar
/*     */   extends Widget
/*     */   implements Disableable
/*     */ {
/*     */   private ProgressBarStyle style;
/*     */   float min;
/*     */   float max;
/*     */   float stepSize;
/*     */   private float value;
/*     */   private float animateFromValue;
/*     */   float position;
/*     */   final boolean vertical;
/*     */   private float animateDuration;
/*     */   private float animateTime;
/*  51 */   private Interpolation animateInterpolation = Interpolation.linear; private Interpolation visualInterpolation = Interpolation.linear;
/*     */   boolean disabled;
/*     */   private boolean round = true, programmaticChangeEvents = true;
/*     */   
/*     */   public ProgressBar(float min, float max, float stepSize, boolean vertical, Skin skin) {
/*  56 */     this(min, max, stepSize, vertical, skin.<ProgressBarStyle>get("default-" + (vertical ? "vertical" : "horizontal"), ProgressBarStyle.class));
/*     */   }
/*     */   
/*     */   public ProgressBar(float min, float max, float stepSize, boolean vertical, Skin skin, String styleName) {
/*  60 */     this(min, max, stepSize, vertical, skin.<ProgressBarStyle>get(styleName, ProgressBarStyle.class));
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
/*     */   public ProgressBar(float min, float max, float stepSize, boolean vertical, ProgressBarStyle style) {
/*  74 */     if (min > max) throw new IllegalArgumentException("max must be > min. min,max: " + min + ", " + max); 
/*  75 */     if (stepSize <= 0.0F) throw new IllegalArgumentException("stepSize must be > 0: " + stepSize); 
/*  76 */     setStyle(style);
/*  77 */     this.min = min;
/*  78 */     this.max = max;
/*  79 */     this.stepSize = stepSize;
/*  80 */     this.vertical = vertical;
/*  81 */     this.value = min;
/*  82 */     setSize(getPrefWidth(), getPrefHeight());
/*     */   }
/*     */   
/*     */   public void setStyle(ProgressBarStyle style) {
/*  86 */     if (style == null) throw new IllegalArgumentException("style cannot be null."); 
/*  87 */     this.style = style;
/*  88 */     invalidateHierarchy();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ProgressBarStyle getStyle() {
/*  94 */     return this.style;
/*     */   }
/*     */   
/*     */   public void act(float delta) {
/*  98 */     super.act(delta);
/*  99 */     if (this.animateTime > 0.0F) {
/* 100 */       this.animateTime -= delta;
/* 101 */       Stage stage = getStage();
/* 102 */       if (stage != null && stage.getActionsRequestRendering()) Gdx.graphics.requestRendering(); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/* 107 */     ProgressBarStyle style = this.style;
/* 108 */     boolean disabled = this.disabled;
/* 109 */     Drawable knob = style.knob, currentKnob = getKnobDrawable();
/* 110 */     Drawable bg = getBackgroundDrawable();
/* 111 */     Drawable knobBefore = getKnobBeforeDrawable();
/* 112 */     Drawable knobAfter = getKnobAfterDrawable();
/*     */     
/* 114 */     Color color = getColor();
/* 115 */     float x = getX(), y = getY();
/* 116 */     float width = getWidth(), height = getHeight();
/* 117 */     float knobHeight = (knob == null) ? 0.0F : knob.getMinHeight();
/* 118 */     float knobWidth = (knob == null) ? 0.0F : knob.getMinWidth();
/* 119 */     float percent = getVisualPercent();
/*     */     
/* 121 */     batch.setColor(color.r, color.g, color.b, color.a * parentAlpha);
/*     */     
/* 123 */     if (this.vertical) {
/* 124 */       float positionHeight = height;
/*     */       
/* 126 */       float bgTopHeight = 0.0F, bgBottomHeight = 0.0F;
/* 127 */       if (bg != null) {
/* 128 */         if (this.round) {
/* 129 */           bg.draw(batch, Math.round(x + (width - bg.getMinWidth()) * 0.5F), y, Math.round(bg.getMinWidth()), height);
/*     */         } else {
/* 131 */           bg.draw(batch, x + (width - bg.getMinWidth()) * 0.5F, y, bg.getMinWidth(), height);
/* 132 */         }  bgTopHeight = bg.getTopHeight();
/* 133 */         bgBottomHeight = bg.getBottomHeight();
/* 134 */         positionHeight -= bgTopHeight + bgBottomHeight;
/*     */       } 
/*     */       
/* 137 */       float knobHeightHalf = 0.0F;
/* 138 */       if (knob == null) {
/* 139 */         knobHeightHalf = (knobBefore == null) ? 0.0F : (knobBefore.getMinHeight() * 0.5F);
/* 140 */         this.position = (positionHeight - knobHeightHalf) * percent;
/* 141 */         this.position = Math.min(positionHeight - knobHeightHalf, this.position);
/*     */       } else {
/* 143 */         knobHeightHalf = knobHeight * 0.5F;
/* 144 */         this.position = (positionHeight - knobHeight) * percent;
/* 145 */         this.position = Math.min(positionHeight - knobHeight, this.position) + bgBottomHeight;
/*     */       } 
/* 147 */       this.position = Math.max(bgBottomHeight, this.position);
/*     */       
/* 149 */       if (knobBefore != null) {
/* 150 */         if (this.round) {
/* 151 */           knobBefore.draw(batch, Math.round(x + (width - knobBefore.getMinWidth()) * 0.5F), Math.round(y + bgTopHeight), 
/* 152 */               Math.round(knobBefore.getMinWidth()), Math.round(this.position + knobHeightHalf));
/*     */         } else {
/* 154 */           knobBefore.draw(batch, x + (width - knobBefore.getMinWidth()) * 0.5F, y + bgTopHeight, knobBefore.getMinWidth(), this.position + knobHeightHalf);
/*     */         } 
/*     */       }
/*     */       
/* 158 */       if (knobAfter != null) {
/* 159 */         if (this.round) {
/* 160 */           knobAfter.draw(batch, Math.round(x + (width - knobAfter.getMinWidth()) * 0.5F), 
/* 161 */               Math.round(y + this.position + knobHeightHalf), Math.round(knobAfter.getMinWidth()), 
/* 162 */               Math.round(height - this.position - knobHeightHalf - bgBottomHeight));
/*     */         } else {
/* 164 */           knobAfter.draw(batch, x + (width - knobAfter.getMinWidth()) * 0.5F, y + this.position + knobHeightHalf, knobAfter
/* 165 */               .getMinWidth(), height - this.position - knobHeightHalf - bgBottomHeight);
/*     */         } 
/*     */       }
/* 168 */       if (currentKnob != null) {
/* 169 */         float w = currentKnob.getMinWidth(), h = currentKnob.getMinHeight();
/* 170 */         x += (width - w) * 0.5F;
/* 171 */         y += (knobHeight - h) * 0.5F + this.position;
/* 172 */         if (this.round) {
/* 173 */           x = Math.round(x);
/* 174 */           y = Math.round(y);
/* 175 */           w = Math.round(w);
/* 176 */           h = Math.round(h);
/*     */         } 
/* 178 */         currentKnob.draw(batch, x, y, w, h);
/*     */       } 
/*     */     } else {
/* 181 */       float positionWidth = width;
/*     */       
/* 183 */       float bgLeftWidth = 0.0F, bgRightWidth = 0.0F;
/* 184 */       if (bg != null) {
/* 185 */         if (this.round) {
/* 186 */           bg.draw(batch, x, Math.round(y + (height - bg.getMinHeight()) * 0.5F), width, Math.round(bg.getMinHeight()));
/*     */         } else {
/* 188 */           bg.draw(batch, x, y + (height - bg.getMinHeight()) * 0.5F, width, bg.getMinHeight());
/* 189 */         }  bgLeftWidth = bg.getLeftWidth();
/* 190 */         bgRightWidth = bg.getRightWidth();
/* 191 */         positionWidth -= bgLeftWidth + bgRightWidth;
/*     */       } 
/*     */       
/* 194 */       float knobWidthHalf = 0.0F;
/* 195 */       if (knob == null) {
/* 196 */         knobWidthHalf = (knobBefore == null) ? 0.0F : (knobBefore.getMinWidth() * 0.5F);
/* 197 */         this.position = (positionWidth - knobWidthHalf) * percent;
/* 198 */         this.position = Math.min(positionWidth - knobWidthHalf, this.position);
/*     */       } else {
/* 200 */         knobWidthHalf = knobWidth * 0.5F;
/* 201 */         this.position = (positionWidth - knobWidth) * percent;
/* 202 */         this.position = Math.min(positionWidth - knobWidth, this.position) + bgLeftWidth;
/*     */       } 
/* 204 */       this.position = Math.max(bgLeftWidth, this.position);
/*     */       
/* 206 */       if (knobBefore != null) {
/* 207 */         if (this.round) {
/* 208 */           knobBefore.draw(batch, Math.round(x + bgLeftWidth), Math.round(y + (height - knobBefore.getMinHeight()) * 0.5F), 
/* 209 */               Math.round(this.position + knobWidthHalf), Math.round(knobBefore.getMinHeight()));
/*     */         } else {
/* 211 */           knobBefore.draw(batch, x + bgLeftWidth, y + (height - knobBefore.getMinHeight()) * 0.5F, this.position + knobWidthHalf, knobBefore
/* 212 */               .getMinHeight());
/*     */         } 
/*     */       }
/* 215 */       if (knobAfter != null) {
/* 216 */         if (this.round) {
/* 217 */           knobAfter.draw(batch, Math.round(x + this.position + knobWidthHalf), 
/* 218 */               Math.round(y + (height - knobAfter.getMinHeight()) * 0.5F), 
/* 219 */               Math.round(width - this.position - knobWidthHalf - bgRightWidth), Math.round(knobAfter.getMinHeight()));
/*     */         } else {
/* 221 */           knobAfter.draw(batch, x + this.position + knobWidthHalf, y + (height - knobAfter.getMinHeight()) * 0.5F, width - this.position - knobWidthHalf - bgRightWidth, knobAfter
/* 222 */               .getMinHeight());
/*     */         } 
/*     */       }
/* 225 */       if (currentKnob != null) {
/* 226 */         float w = currentKnob.getMinWidth(), h = currentKnob.getMinHeight();
/* 227 */         x += (knobWidth - w) * 0.5F + this.position;
/* 228 */         y += (height - h) * 0.5F;
/* 229 */         if (this.round) {
/* 230 */           x = Math.round(x);
/* 231 */           y = Math.round(y);
/* 232 */           w = Math.round(w);
/* 233 */           h = Math.round(h);
/*     */         } 
/* 235 */         currentKnob.draw(batch, x, y, w, h);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getValue() {
/* 241 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getVisualValue() {
/* 246 */     if (this.animateTime > 0.0F) return this.animateInterpolation.apply(this.animateFromValue, this.value, 1.0F - this.animateTime / this.animateDuration); 
/* 247 */     return this.value;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateVisualValue() {
/* 252 */     this.animateTime = 0.0F;
/*     */   }
/*     */   
/*     */   public float getPercent() {
/* 256 */     if (this.min == this.max) return 0.0F; 
/* 257 */     return (this.value - this.min) / (this.max - this.min);
/*     */   }
/*     */   
/*     */   public float getVisualPercent() {
/* 261 */     if (this.min == this.max) return 0.0F; 
/* 262 */     return this.visualInterpolation.apply((getVisualValue() - this.min) / (this.max - this.min));
/*     */   }
/*     */   @Null
/*     */   protected Drawable getBackgroundDrawable() {
/* 266 */     if (this.disabled && this.style.disabledBackground != null) return this.style.disabledBackground; 
/* 267 */     return this.style.background;
/*     */   }
/*     */   @Null
/*     */   protected Drawable getKnobDrawable() {
/* 271 */     if (this.disabled && this.style.disabledKnob != null) return this.style.disabledKnob; 
/* 272 */     return this.style.knob;
/*     */   }
/*     */   
/*     */   protected Drawable getKnobBeforeDrawable() {
/* 276 */     if (this.disabled && this.style.disabledKnobBefore != null) return this.style.disabledKnobBefore; 
/* 277 */     return this.style.knobBefore;
/*     */   }
/*     */   
/*     */   protected Drawable getKnobAfterDrawable() {
/* 281 */     if (this.disabled && this.style.disabledKnobAfter != null) return this.style.disabledKnobAfter; 
/* 282 */     return this.style.knobAfter;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getKnobPosition() {
/* 287 */     return this.position;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setValue(float value) {
/* 295 */     value = clamp(round(value));
/* 296 */     float oldValue = this.value;
/* 297 */     if (value == oldValue) return false; 
/* 298 */     float oldVisualValue = getVisualValue();
/* 299 */     this.value = value;
/*     */     
/* 301 */     if (this.programmaticChangeEvents) {
/* 302 */       ChangeListener.ChangeEvent changeEvent = (ChangeListener.ChangeEvent)Pools.obtain(ChangeListener.ChangeEvent.class);
/* 303 */       boolean cancelled = fire((Event)changeEvent);
/* 304 */       Pools.free(changeEvent);
/* 305 */       if (cancelled) {
/* 306 */         this.value = oldValue;
/* 307 */         return false;
/*     */       } 
/*     */     } 
/*     */     
/* 311 */     if (this.animateDuration > 0.0F) {
/* 312 */       this.animateFromValue = oldVisualValue;
/* 313 */       this.animateTime = this.animateDuration;
/*     */     } 
/* 315 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float round(float value) {
/* 320 */     return Math.round(value / this.stepSize) * this.stepSize;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected float clamp(float value) {
/* 326 */     return MathUtils.clamp(value, this.min, this.max);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRange(float min, float max) {
/* 331 */     if (min > max) throw new IllegalArgumentException("min must be <= max: " + min + " <= " + max); 
/* 332 */     this.min = min;
/* 333 */     this.max = max;
/* 334 */     if (this.value < min) {
/* 335 */       setValue(min);
/* 336 */     } else if (this.value > max) {
/* 337 */       setValue(max);
/*     */     } 
/*     */   }
/*     */   public void setStepSize(float stepSize) {
/* 341 */     if (stepSize <= 0.0F) throw new IllegalArgumentException("steps must be > 0: " + stepSize); 
/* 342 */     this.stepSize = stepSize;
/*     */   }
/*     */   
/*     */   public float getPrefWidth() {
/* 346 */     if (this.vertical) {
/* 347 */       Drawable knob = this.style.knob, bg = getBackgroundDrawable();
/* 348 */       return Math.max((knob == null) ? 0.0F : knob.getMinWidth(), (bg == null) ? 0.0F : bg.getMinWidth());
/*     */     } 
/* 350 */     return 140.0F;
/*     */   }
/*     */   
/*     */   public float getPrefHeight() {
/* 354 */     if (this.vertical) {
/* 355 */       return 140.0F;
/*     */     }
/* 357 */     Drawable knob = this.style.knob, bg = getBackgroundDrawable();
/* 358 */     return Math.max((knob == null) ? 0.0F : knob.getMinHeight(), (bg == null) ? 0.0F : bg.getMinHeight());
/*     */   }
/*     */ 
/*     */   
/*     */   public float getMinValue() {
/* 363 */     return this.min;
/*     */   }
/*     */   
/*     */   public float getMaxValue() {
/* 367 */     return this.max;
/*     */   }
/*     */   
/*     */   public float getStepSize() {
/* 371 */     return this.stepSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAnimateDuration(float duration) {
/* 376 */     this.animateDuration = duration;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAnimateInterpolation(Interpolation animateInterpolation) {
/* 381 */     if (animateInterpolation == null) throw new IllegalArgumentException("animateInterpolation cannot be null."); 
/* 382 */     this.animateInterpolation = animateInterpolation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisualInterpolation(Interpolation interpolation) {
/* 387 */     this.visualInterpolation = interpolation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRound(boolean round) {
/* 392 */     this.round = round;
/*     */   }
/*     */   
/*     */   public void setDisabled(boolean disabled) {
/* 396 */     this.disabled = disabled;
/*     */   }
/*     */   
/*     */   public boolean isAnimating() {
/* 400 */     return (this.animateTime > 0.0F);
/*     */   }
/*     */   
/*     */   public boolean isDisabled() {
/* 404 */     return this.disabled;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isVertical() {
/* 409 */     return this.vertical;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProgrammaticChangeEvents(boolean programmaticChangeEvents) {
/* 415 */     this.programmaticChangeEvents = programmaticChangeEvents;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class ProgressBarStyle
/*     */   {
/*     */     @Null
/*     */     public Drawable background;
/*     */     
/*     */     @Null
/*     */     public Drawable disabledBackground;
/*     */     @Null
/*     */     public Drawable knob;
/*     */     @Null
/*     */     public Drawable disabledKnob;
/*     */     
/*     */     public ProgressBarStyle(@Null Drawable background, @Null Drawable knob) {
/* 432 */       this.background = background;
/* 433 */       this.knob = knob; } @Null
/*     */     public Drawable knobBefore; @Null
/*     */     public Drawable disabledKnobBefore; @Null
/*     */     public Drawable knobAfter; @Null
/* 437 */     public Drawable disabledKnobAfter; public ProgressBarStyle() {} public ProgressBarStyle(ProgressBarStyle style) { this.background = style.background;
/* 438 */       this.disabledBackground = style.disabledBackground;
/*     */       
/* 440 */       this.knob = style.knob;
/* 441 */       this.disabledKnob = style.disabledKnob;
/*     */       
/* 443 */       this.knobBefore = style.knobBefore;
/* 444 */       this.disabledKnobBefore = style.disabledKnobBefore;
/*     */       
/* 446 */       this.knobAfter = style.knobAfter;
/* 447 */       this.disabledKnobAfter = style.disabledKnobAfter; }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\ProgressBar.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */