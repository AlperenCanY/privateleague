/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.EventListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.Stage;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Layout;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SplitPane
/*     */   extends WidgetGroup
/*     */ {
/*     */   SplitPaneStyle style;
/*     */   @Null
/*     */   private Actor firstWidget;
/*     */   @Null
/*     */   private Actor secondWidget;
/*     */   boolean vertical;
/*  50 */   float splitAmount = 0.5F; float maxAmount = 1.0F;
/*     */   float minAmount;
/*  52 */   private final Rectangle firstWidgetBounds = new Rectangle();
/*  53 */   private final Rectangle secondWidgetBounds = new Rectangle();
/*  54 */   final Rectangle handleBounds = new Rectangle();
/*     */   boolean cursorOverHandle;
/*  56 */   private final Rectangle tempScissors = new Rectangle();
/*     */   
/*  58 */   Vector2 lastPoint = new Vector2();
/*  59 */   Vector2 handlePosition = new Vector2();
/*     */ 
/*     */ 
/*     */   
/*     */   public SplitPane(@Null Actor firstWidget, @Null Actor secondWidget, boolean vertical, Skin skin) {
/*  64 */     this(firstWidget, secondWidget, vertical, skin, "default-" + (vertical ? "vertical" : "horizontal"));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SplitPane(@Null Actor firstWidget, @Null Actor secondWidget, boolean vertical, Skin skin, String styleName) {
/*  70 */     this(firstWidget, secondWidget, vertical, skin.<SplitPaneStyle>get(styleName, SplitPaneStyle.class));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SplitPane(@Null Actor firstWidget, @Null Actor secondWidget, boolean vertical, SplitPaneStyle style) {
/*  76 */     this.vertical = vertical;
/*  77 */     setStyle(style);
/*  78 */     setFirstWidget(firstWidget);
/*  79 */     setSecondWidget(secondWidget);
/*  80 */     setSize(getPrefWidth(), getPrefHeight());
/*  81 */     initialize();
/*     */   }
/*     */   
/*     */   private void initialize() {
/*  85 */     addListener((EventListener)new InputListener() {
/*  86 */           int draggingPointer = -1;
/*     */           
/*     */           public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
/*  89 */             if (this.draggingPointer != -1) return false; 
/*  90 */             if (pointer == 0 && button != 0) return false; 
/*  91 */             if (SplitPane.this.handleBounds.contains(x, y)) {
/*  92 */               this.draggingPointer = pointer;
/*  93 */               SplitPane.this.lastPoint.set(x, y);
/*  94 */               SplitPane.this.handlePosition.set(SplitPane.this.handleBounds.x, SplitPane.this.handleBounds.y);
/*  95 */               return true;
/*     */             } 
/*  97 */             return false;
/*     */           }
/*     */           
/*     */           public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
/* 101 */             if (pointer == this.draggingPointer) this.draggingPointer = -1; 
/*     */           }
/*     */           
/*     */           public void touchDragged(InputEvent event, float x, float y, int pointer) {
/* 105 */             if (pointer != this.draggingPointer)
/*     */               return; 
/* 107 */             Drawable handle = SplitPane.this.style.handle;
/* 108 */             if (!SplitPane.this.vertical) {
/* 109 */               float delta = x - SplitPane.this.lastPoint.x;
/* 110 */               float availWidth = SplitPane.this.getWidth() - handle.getMinWidth();
/* 111 */               float dragX = SplitPane.this.handlePosition.x + delta;
/* 112 */               SplitPane.this.handlePosition.x = dragX;
/* 113 */               dragX = Math.max(0.0F, dragX);
/* 114 */               dragX = Math.min(availWidth, dragX);
/* 115 */               SplitPane.this.splitAmount = dragX / availWidth;
/* 116 */               SplitPane.this.lastPoint.set(x, y);
/*     */             } else {
/* 118 */               float delta = y - SplitPane.this.lastPoint.y;
/* 119 */               float availHeight = SplitPane.this.getHeight() - handle.getMinHeight();
/* 120 */               float dragY = SplitPane.this.handlePosition.y + delta;
/* 121 */               SplitPane.this.handlePosition.y = dragY;
/* 122 */               dragY = Math.max(0.0F, dragY);
/* 123 */               dragY = Math.min(availHeight, dragY);
/* 124 */               SplitPane.this.splitAmount = 1.0F - dragY / availHeight;
/* 125 */               SplitPane.this.lastPoint.set(x, y);
/*     */             } 
/* 127 */             SplitPane.this.invalidate();
/*     */           }
/*     */           
/*     */           public boolean mouseMoved(InputEvent event, float x, float y) {
/* 131 */             SplitPane.this.cursorOverHandle = SplitPane.this.handleBounds.contains(x, y);
/* 132 */             return false;
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public void setStyle(SplitPaneStyle style) {
/* 138 */     this.style = style;
/* 139 */     invalidateHierarchy();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SplitPaneStyle getStyle() {
/* 145 */     return this.style;
/*     */   }
/*     */   
/*     */   public void layout() {
/* 149 */     clampSplitAmount();
/* 150 */     if (!this.vertical) {
/* 151 */       calculateHorizBoundsAndPositions();
/*     */     } else {
/* 153 */       calculateVertBoundsAndPositions();
/*     */     } 
/* 155 */     Actor firstWidget = this.firstWidget;
/* 156 */     if (firstWidget != null) {
/* 157 */       Rectangle firstWidgetBounds = this.firstWidgetBounds;
/* 158 */       firstWidget.setBounds(firstWidgetBounds.x, firstWidgetBounds.y, firstWidgetBounds.width, firstWidgetBounds.height);
/* 159 */       if (firstWidget instanceof Layout) ((Layout)firstWidget).validate(); 
/*     */     } 
/* 161 */     Actor secondWidget = this.secondWidget;
/* 162 */     if (secondWidget != null) {
/* 163 */       Rectangle secondWidgetBounds = this.secondWidgetBounds;
/* 164 */       secondWidget.setBounds(secondWidgetBounds.x, secondWidgetBounds.y, secondWidgetBounds.width, secondWidgetBounds.height);
/* 165 */       if (secondWidget instanceof Layout) ((Layout)secondWidget).validate();
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getPrefWidth() {
/* 171 */     float first = (this.firstWidget == null) ? 0.0F : ((this.firstWidget instanceof Layout) ? ((Layout)this.firstWidget).getPrefWidth() : this.firstWidget.getWidth());
/*     */     
/* 173 */     float second = (this.secondWidget == null) ? 0.0F : ((this.secondWidget instanceof Layout) ? ((Layout)this.secondWidget).getPrefWidth() : this.secondWidget.getWidth());
/* 174 */     if (this.vertical) return Math.max(first, second); 
/* 175 */     return first + this.style.handle.getMinWidth() + second;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPrefHeight() {
/* 180 */     float first = (this.firstWidget == null) ? 0.0F : ((this.firstWidget instanceof Layout) ? ((Layout)this.firstWidget).getPrefHeight() : this.firstWidget.getHeight());
/*     */     
/* 182 */     float second = (this.secondWidget == null) ? 0.0F : ((this.secondWidget instanceof Layout) ? ((Layout)this.secondWidget).getPrefHeight() : this.secondWidget.getHeight());
/* 183 */     if (!this.vertical) return Math.max(first, second); 
/* 184 */     return first + this.style.handle.getMinHeight() + second;
/*     */   }
/*     */   
/*     */   public float getMinWidth() {
/* 188 */     float first = (this.firstWidget instanceof Layout) ? ((Layout)this.firstWidget).getMinWidth() : 0.0F;
/* 189 */     float second = (this.secondWidget instanceof Layout) ? ((Layout)this.secondWidget).getMinWidth() : 0.0F;
/* 190 */     if (this.vertical) return Math.max(first, second); 
/* 191 */     return first + this.style.handle.getMinWidth() + second;
/*     */   }
/*     */   
/*     */   public float getMinHeight() {
/* 195 */     float first = (this.firstWidget instanceof Layout) ? ((Layout)this.firstWidget).getMinHeight() : 0.0F;
/* 196 */     float second = (this.secondWidget instanceof Layout) ? ((Layout)this.secondWidget).getMinHeight() : 0.0F;
/* 197 */     if (!this.vertical) return Math.max(first, second); 
/* 198 */     return first + this.style.handle.getMinHeight() + second;
/*     */   }
/*     */   
/*     */   public void setVertical(boolean vertical) {
/* 202 */     if (this.vertical == vertical)
/* 203 */       return;  this.vertical = vertical;
/* 204 */     invalidateHierarchy();
/*     */   }
/*     */   
/*     */   public boolean isVertical() {
/* 208 */     return this.vertical;
/*     */   }
/*     */   
/*     */   private void calculateHorizBoundsAndPositions() {
/* 212 */     Drawable handle = this.style.handle;
/*     */     
/* 214 */     float height = getHeight();
/*     */     
/* 216 */     float availWidth = getWidth() - handle.getMinWidth();
/* 217 */     float leftAreaWidth = (int)(availWidth * this.splitAmount);
/* 218 */     float rightAreaWidth = availWidth - leftAreaWidth;
/* 219 */     float handleWidth = handle.getMinWidth();
/*     */     
/* 221 */     this.firstWidgetBounds.set(0.0F, 0.0F, leftAreaWidth, height);
/* 222 */     this.secondWidgetBounds.set(leftAreaWidth + handleWidth, 0.0F, rightAreaWidth, height);
/* 223 */     this.handleBounds.set(leftAreaWidth, 0.0F, handleWidth, height);
/*     */   }
/*     */   
/*     */   private void calculateVertBoundsAndPositions() {
/* 227 */     Drawable handle = this.style.handle;
/*     */     
/* 229 */     float width = getWidth();
/* 230 */     float height = getHeight();
/*     */     
/* 232 */     float availHeight = height - handle.getMinHeight();
/* 233 */     float topAreaHeight = (int)(availHeight * this.splitAmount);
/* 234 */     float bottomAreaHeight = availHeight - topAreaHeight;
/* 235 */     float handleHeight = handle.getMinHeight();
/*     */     
/* 237 */     this.firstWidgetBounds.set(0.0F, height - topAreaHeight, width, topAreaHeight);
/* 238 */     this.secondWidgetBounds.set(0.0F, 0.0F, width, bottomAreaHeight);
/* 239 */     this.handleBounds.set(0.0F, bottomAreaHeight, width, handleHeight);
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/* 243 */     Stage stage = getStage();
/* 244 */     if (stage == null)
/*     */       return; 
/* 246 */     validate();
/*     */     
/* 248 */     Color color = getColor();
/* 249 */     float alpha = color.a * parentAlpha;
/*     */     
/* 251 */     applyTransform(batch, computeTransform());
/* 252 */     if (this.firstWidget != null && this.firstWidget.isVisible()) {
/* 253 */       batch.flush();
/* 254 */       stage.calculateScissors(this.firstWidgetBounds, this.tempScissors);
/* 255 */       if (ScissorStack.pushScissors(this.tempScissors)) {
/* 256 */         this.firstWidget.draw(batch, alpha);
/* 257 */         batch.flush();
/* 258 */         ScissorStack.popScissors();
/*     */       } 
/*     */     } 
/* 261 */     if (this.secondWidget != null && this.secondWidget.isVisible()) {
/* 262 */       batch.flush();
/* 263 */       stage.calculateScissors(this.secondWidgetBounds, this.tempScissors);
/* 264 */       if (ScissorStack.pushScissors(this.tempScissors)) {
/* 265 */         this.secondWidget.draw(batch, alpha);
/* 266 */         batch.flush();
/* 267 */         ScissorStack.popScissors();
/*     */       } 
/*     */     } 
/* 270 */     batch.setColor(color.r, color.g, color.b, alpha);
/* 271 */     this.style.handle.draw(batch, this.handleBounds.x, this.handleBounds.y, this.handleBounds.width, this.handleBounds.height);
/* 272 */     resetTransform(batch);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSplitAmount(float splitAmount) {
/* 278 */     this.splitAmount = splitAmount;
/* 279 */     invalidate();
/*     */   }
/*     */   
/*     */   public float getSplitAmount() {
/* 283 */     return this.splitAmount;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void clampSplitAmount() {
/* 290 */     float effectiveMinAmount = this.minAmount, effectiveMaxAmount = this.maxAmount;
/*     */     
/* 292 */     if (this.vertical) {
/* 293 */       float availableHeight = getHeight() - this.style.handle.getMinHeight();
/* 294 */       if (this.firstWidget instanceof Layout) effectiveMinAmount = Math.max(effectiveMinAmount, 
/* 295 */             Math.min(((Layout)this.firstWidget).getMinHeight() / availableHeight, 1.0F)); 
/* 296 */       if (this.secondWidget instanceof Layout) effectiveMaxAmount = Math.min(effectiveMaxAmount, 1.0F - 
/* 297 */             Math.min(((Layout)this.secondWidget).getMinHeight() / availableHeight, 1.0F)); 
/*     */     } else {
/* 299 */       float availableWidth = getWidth() - this.style.handle.getMinWidth();
/* 300 */       if (this.firstWidget instanceof Layout)
/* 301 */         effectiveMinAmount = Math.max(effectiveMinAmount, Math.min(((Layout)this.firstWidget).getMinWidth() / availableWidth, 1.0F)); 
/* 302 */       if (this.secondWidget instanceof Layout) effectiveMaxAmount = Math.min(effectiveMaxAmount, 1.0F - 
/* 303 */             Math.min(((Layout)this.secondWidget).getMinWidth() / availableWidth, 1.0F));
/*     */     
/*     */     } 
/* 306 */     if (effectiveMinAmount > effectiveMaxAmount) {
/* 307 */       this.splitAmount = 0.5F * (effectiveMinAmount + effectiveMaxAmount);
/*     */     } else {
/* 309 */       this.splitAmount = Math.max(Math.min(this.splitAmount, effectiveMaxAmount), effectiveMinAmount);
/*     */     } 
/*     */   }
/*     */   public float getMinSplitAmount() {
/* 313 */     return this.minAmount;
/*     */   }
/*     */   
/*     */   public void setMinSplitAmount(float minAmount) {
/* 317 */     if (minAmount < 0.0F || minAmount > 1.0F) throw new GdxRuntimeException("minAmount has to be >= 0 and <= 1"); 
/* 318 */     this.minAmount = minAmount;
/*     */   }
/*     */   
/*     */   public float getMaxSplitAmount() {
/* 322 */     return this.maxAmount;
/*     */   }
/*     */   
/*     */   public void setMaxSplitAmount(float maxAmount) {
/* 326 */     if (maxAmount < 0.0F || maxAmount > 1.0F) throw new GdxRuntimeException("maxAmount has to be >= 0 and <= 1"); 
/* 327 */     this.maxAmount = maxAmount;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setFirstWidget(@Null Actor widget) {
/* 332 */     if (this.firstWidget != null) super.removeActor(this.firstWidget); 
/* 333 */     this.firstWidget = widget;
/* 334 */     if (widget != null) super.addActor(widget); 
/* 335 */     invalidate();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSecondWidget(@Null Actor widget) {
/* 340 */     if (this.secondWidget != null) super.removeActor(this.secondWidget); 
/* 341 */     this.secondWidget = widget;
/* 342 */     if (widget != null) super.addActor(widget); 
/* 343 */     invalidate();
/*     */   }
/*     */   
/*     */   public void addActor(Actor actor) {
/* 347 */     throw new UnsupportedOperationException("Use SplitPane#setWidget.");
/*     */   }
/*     */   
/*     */   public void addActorAt(int index, Actor actor) {
/* 351 */     throw new UnsupportedOperationException("Use SplitPane#setWidget.");
/*     */   }
/*     */   
/*     */   public void addActorBefore(Actor actorBefore, Actor actor) {
/* 355 */     throw new UnsupportedOperationException("Use SplitPane#setWidget.");
/*     */   }
/*     */   
/*     */   public boolean removeActor(Actor actor) {
/* 359 */     if (actor == null) throw new IllegalArgumentException("actor cannot be null."); 
/* 360 */     if (actor == this.firstWidget) {
/* 361 */       setFirstWidget((Actor)null);
/* 362 */       return true;
/*     */     } 
/* 364 */     if (actor == this.secondWidget) {
/* 365 */       setSecondWidget((Actor)null);
/* 366 */       return true;
/*     */     } 
/* 368 */     return true;
/*     */   }
/*     */   
/*     */   public boolean removeActor(Actor actor, boolean unfocus) {
/* 372 */     if (actor == null) throw new IllegalArgumentException("actor cannot be null."); 
/* 373 */     if (actor == this.firstWidget) {
/* 374 */       super.removeActor(actor, unfocus);
/* 375 */       this.firstWidget = null;
/* 376 */       invalidate();
/* 377 */       return true;
/*     */     } 
/* 379 */     if (actor == this.secondWidget) {
/* 380 */       super.removeActor(actor, unfocus);
/* 381 */       this.secondWidget = null;
/* 382 */       invalidate();
/* 383 */       return true;
/*     */     } 
/* 385 */     return false;
/*     */   }
/*     */   
/*     */   public Actor removeActorAt(int index, boolean unfocus) {
/* 389 */     Actor actor = super.removeActorAt(index, unfocus);
/* 390 */     if (actor == this.firstWidget) {
/* 391 */       super.removeActor(actor, unfocus);
/* 392 */       this.firstWidget = null;
/* 393 */       invalidate();
/* 394 */     } else if (actor == this.secondWidget) {
/* 395 */       super.removeActor(actor, unfocus);
/* 396 */       this.secondWidget = null;
/* 397 */       invalidate();
/*     */     } 
/* 399 */     return actor;
/*     */   }
/*     */   
/*     */   public boolean isCursorOverHandle() {
/* 403 */     return this.cursorOverHandle;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class SplitPaneStyle
/*     */   {
/*     */     public Drawable handle;
/*     */ 
/*     */     
/*     */     public SplitPaneStyle() {}
/*     */ 
/*     */     
/*     */     public SplitPaneStyle(Drawable handle) {
/* 416 */       this.handle = handle;
/*     */     }
/*     */     
/*     */     public SplitPaneStyle(SplitPaneStyle style) {
/* 420 */       this.handle = style.handle;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\SplitPane.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */