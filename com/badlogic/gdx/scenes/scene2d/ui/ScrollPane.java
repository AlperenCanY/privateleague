/*      */ package com.badlogic.gdx.scenes.scene2d.ui;
/*      */ 
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.Batch;
/*      */ import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
/*      */ import com.badlogic.gdx.math.Interpolation;
/*      */ import com.badlogic.gdx.math.MathUtils;
/*      */ import com.badlogic.gdx.math.Rectangle;
/*      */ import com.badlogic.gdx.math.Vector2;
/*      */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*      */ import com.badlogic.gdx.scenes.scene2d.Event;
/*      */ import com.badlogic.gdx.scenes.scene2d.EventListener;
/*      */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*      */ import com.badlogic.gdx.scenes.scene2d.InputListener;
/*      */ import com.badlogic.gdx.scenes.scene2d.Stage;
/*      */ import com.badlogic.gdx.scenes.scene2d.Touchable;
/*      */ import com.badlogic.gdx.scenes.scene2d.utils.ActorGestureListener;
/*      */ import com.badlogic.gdx.scenes.scene2d.utils.Cullable;
/*      */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*      */ import com.badlogic.gdx.scenes.scene2d.utils.Layout;
/*      */ import com.badlogic.gdx.utils.Null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ScrollPane
/*      */   extends WidgetGroup
/*      */ {
/*      */   private ScrollPaneStyle style;
/*      */   private Actor widget;
/*   52 */   final Rectangle widgetArea = new Rectangle();
/*   53 */   final Rectangle hScrollBounds = new Rectangle(), hKnobBounds = new Rectangle();
/*   54 */   final Rectangle vScrollBounds = new Rectangle(); final Rectangle vKnobBounds = new Rectangle(); private ActorGestureListener flickScrollListener; boolean scrollX; boolean scrollY; boolean vScrollOnRight = true; boolean hScrollOnBottom = true; float amountX; float amountY;
/*   55 */   private final Rectangle widgetCullingArea = new Rectangle();
/*      */   
/*      */   float visualAmountX;
/*      */   
/*      */   float visualAmountY;
/*      */   float maxX;
/*      */   float maxY;
/*      */   boolean touchScrollH;
/*      */   boolean touchScrollV;
/*   64 */   final Vector2 lastPoint = new Vector2(); boolean fadeScrollBars = true; boolean smoothScrolling = true; boolean scrollBarTouch = true;
/*      */   float fadeAlpha;
/*   66 */   float fadeAlphaSeconds = 1.0F; float fadeDelay; float fadeDelaySeconds = 1.0F;
/*      */   
/*      */   boolean cancelTouchFocus = true;
/*      */   boolean flickScroll = true;
/*   70 */   float flingTime = 1.0F; float flingTimer; float velocityX; float velocityY; private boolean overscrollX = true;
/*      */   private boolean overscrollY = true;
/*   72 */   private float overscrollDistance = 50.0F; private float overscrollSpeedMin = 30.0F; private float overscrollSpeedMax = 200.0F; private boolean forceScrollX; private boolean forceScrollY;
/*      */   boolean disableX;
/*      */   boolean disableY;
/*      */   private boolean clamp = true;
/*      */   private boolean scrollbarsOnTop;
/*      */   private boolean variableSizeKnobs = true;
/*   78 */   int draggingPointer = -1;
/*      */ 
/*      */   
/*      */   public ScrollPane(@Null Actor widget) {
/*   82 */     this(widget, new ScrollPaneStyle());
/*      */   }
/*      */ 
/*      */   
/*      */   public ScrollPane(@Null Actor widget, Skin skin) {
/*   87 */     this(widget, skin.<ScrollPaneStyle>get(ScrollPaneStyle.class));
/*      */   }
/*      */ 
/*      */   
/*      */   public ScrollPane(@Null Actor widget, Skin skin, String styleName) {
/*   92 */     this(widget, skin.<ScrollPaneStyle>get(styleName, ScrollPaneStyle.class));
/*      */   }
/*      */ 
/*      */   
/*      */   public ScrollPane(@Null Actor widget, ScrollPaneStyle style) {
/*   97 */     if (style == null) throw new IllegalArgumentException("style cannot be null."); 
/*   98 */     this.style = style;
/*   99 */     setActor(widget);
/*  100 */     setSize(150.0F, 150.0F);
/*      */     
/*  102 */     addCaptureListener();
/*  103 */     this.flickScrollListener = getFlickScrollListener();
/*  104 */     addListener((EventListener)this.flickScrollListener);
/*  105 */     addScrollListener();
/*      */   }
/*      */   
/*      */   protected void addCaptureListener() {
/*  109 */     addCaptureListener((EventListener)new InputListener() {
/*      */           private float handlePosition;
/*      */           
/*      */           public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
/*  113 */             if (ScrollPane.this.draggingPointer != -1) return false; 
/*  114 */             if (pointer == 0 && button != 0) return false; 
/*  115 */             if (ScrollPane.this.getStage() != null) ScrollPane.this.getStage().setScrollFocus((Actor)ScrollPane.this);
/*      */             
/*  117 */             if (!ScrollPane.this.flickScroll) ScrollPane.this.setScrollbarsVisible(true);
/*      */             
/*  119 */             if (ScrollPane.this.fadeAlpha == 0.0F) return false;
/*      */             
/*  121 */             if (ScrollPane.this.scrollBarTouch && ScrollPane.this.scrollX && ScrollPane.this.hScrollBounds.contains(x, y)) {
/*  122 */               event.stop();
/*  123 */               ScrollPane.this.setScrollbarsVisible(true);
/*  124 */               if (ScrollPane.this.hKnobBounds.contains(x, y)) {
/*  125 */                 ScrollPane.this.lastPoint.set(x, y);
/*  126 */                 this.handlePosition = ScrollPane.this.hKnobBounds.x;
/*  127 */                 ScrollPane.this.touchScrollH = true;
/*  128 */                 ScrollPane.this.draggingPointer = pointer;
/*  129 */                 return true;
/*      */               } 
/*  131 */               ScrollPane.this.setScrollX(ScrollPane.this.amountX + ScrollPane.this.widgetArea.width * ((x < ScrollPane.this.hKnobBounds.x) ? -1 : true));
/*  132 */               return true;
/*      */             } 
/*  134 */             if (ScrollPane.this.scrollBarTouch && ScrollPane.this.scrollY && ScrollPane.this.vScrollBounds.contains(x, y)) {
/*  135 */               event.stop();
/*  136 */               ScrollPane.this.setScrollbarsVisible(true);
/*  137 */               if (ScrollPane.this.vKnobBounds.contains(x, y)) {
/*  138 */                 ScrollPane.this.lastPoint.set(x, y);
/*  139 */                 this.handlePosition = ScrollPane.this.vKnobBounds.y;
/*  140 */                 ScrollPane.this.touchScrollV = true;
/*  141 */                 ScrollPane.this.draggingPointer = pointer;
/*  142 */                 return true;
/*      */               } 
/*  144 */               ScrollPane.this.setScrollY(ScrollPane.this.amountY + ScrollPane.this.widgetArea.height * ((y < ScrollPane.this.vKnobBounds.y) ? true : -1));
/*  145 */               return true;
/*      */             } 
/*  147 */             return false;
/*      */           }
/*      */           
/*      */           public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
/*  151 */             if (pointer != ScrollPane.this.draggingPointer)
/*  152 */               return;  ScrollPane.this.cancel();
/*      */           }
/*      */           
/*      */           public void touchDragged(InputEvent event, float x, float y, int pointer) {
/*  156 */             if (pointer != ScrollPane.this.draggingPointer)
/*  157 */               return;  if (ScrollPane.this.touchScrollH) {
/*  158 */               float delta = x - ScrollPane.this.lastPoint.x;
/*  159 */               float scrollH = this.handlePosition + delta;
/*  160 */               this.handlePosition = scrollH;
/*  161 */               scrollH = Math.max(ScrollPane.this.hScrollBounds.x, scrollH);
/*  162 */               scrollH = Math.min(ScrollPane.this.hScrollBounds.x + ScrollPane.this.hScrollBounds.width - ScrollPane.this.hKnobBounds.width, scrollH);
/*  163 */               float total = ScrollPane.this.hScrollBounds.width - ScrollPane.this.hKnobBounds.width;
/*  164 */               if (total != 0.0F) ScrollPane.this.setScrollPercentX((scrollH - ScrollPane.this.hScrollBounds.x) / total); 
/*  165 */               ScrollPane.this.lastPoint.set(x, y);
/*  166 */             } else if (ScrollPane.this.touchScrollV) {
/*  167 */               float delta = y - ScrollPane.this.lastPoint.y;
/*  168 */               float scrollV = this.handlePosition + delta;
/*  169 */               this.handlePosition = scrollV;
/*  170 */               scrollV = Math.max(ScrollPane.this.vScrollBounds.y, scrollV);
/*  171 */               scrollV = Math.min(ScrollPane.this.vScrollBounds.y + ScrollPane.this.vScrollBounds.height - ScrollPane.this.vKnobBounds.height, scrollV);
/*  172 */               float total = ScrollPane.this.vScrollBounds.height - ScrollPane.this.vKnobBounds.height;
/*  173 */               if (total != 0.0F) ScrollPane.this.setScrollPercentY(1.0F - (scrollV - ScrollPane.this.vScrollBounds.y) / total); 
/*  174 */               ScrollPane.this.lastPoint.set(x, y);
/*      */             } 
/*      */           }
/*      */           
/*      */           public boolean mouseMoved(InputEvent event, float x, float y) {
/*  179 */             if (!ScrollPane.this.flickScroll) ScrollPane.this.setScrollbarsVisible(true); 
/*  180 */             return false;
/*      */           }
/*      */         });
/*      */   }
/*      */   
/*      */   protected ActorGestureListener getFlickScrollListener() {
/*  186 */     return new ActorGestureListener() {
/*      */         public void pan(InputEvent event, float x, float y, float deltaX, float deltaY) {
/*  188 */           ScrollPane.this.setScrollbarsVisible(true);
/*  189 */           ScrollPane.this.amountX -= deltaX;
/*  190 */           ScrollPane.this.amountY += deltaY;
/*  191 */           ScrollPane.this.clamp();
/*  192 */           if (ScrollPane.this.cancelTouchFocus && ((ScrollPane.this.scrollX && deltaX != 0.0F) || (ScrollPane.this.scrollY && deltaY != 0.0F))) ScrollPane.this.cancelTouchFocus(); 
/*      */         }
/*      */         
/*      */         public void fling(InputEvent event, float x, float y, int button) {
/*  196 */           if (Math.abs(x) > 150.0F && ScrollPane.this.scrollX) {
/*  197 */             ScrollPane.this.flingTimer = ScrollPane.this.flingTime;
/*  198 */             ScrollPane.this.velocityX = x;
/*  199 */             if (ScrollPane.this.cancelTouchFocus) ScrollPane.this.cancelTouchFocus(); 
/*      */           } 
/*  201 */           if (Math.abs(y) > 150.0F && ScrollPane.this.scrollY) {
/*  202 */             ScrollPane.this.flingTimer = ScrollPane.this.flingTime;
/*  203 */             ScrollPane.this.velocityY = -y;
/*  204 */             if (ScrollPane.this.cancelTouchFocus) ScrollPane.this.cancelTouchFocus(); 
/*      */           } 
/*      */         }
/*      */         
/*      */         public boolean handle(Event event) {
/*  209 */           if (super.handle(event)) {
/*  210 */             if (((InputEvent)event).getType() == InputEvent.Type.touchDown) ScrollPane.this.flingTimer = 0.0F; 
/*  211 */             return true;
/*  212 */           }  if (event instanceof InputEvent && ((InputEvent)event).isTouchFocusCancel())
/*  213 */             ScrollPane.this.cancel(); 
/*  214 */           return false;
/*      */         }
/*      */       };
/*      */   }
/*      */   
/*      */   protected void addScrollListener() {
/*  220 */     addListener((EventListener)new InputListener() {
/*      */           public boolean scrolled(InputEvent event, float x, float y, float scrollAmountX, float scrollAmountY) {
/*  222 */             ScrollPane.this.setScrollbarsVisible(true);
/*  223 */             if (ScrollPane.this.scrollY || ScrollPane.this.scrollX) {
/*  224 */               if (ScrollPane.this.scrollY)
/*  225 */               { if (!ScrollPane.this.scrollX && scrollAmountY == 0.0F) scrollAmountY = scrollAmountX;
/*      */                  }
/*  227 */               else if (ScrollPane.this.scrollX && scrollAmountX == 0.0F) { scrollAmountX = scrollAmountY; }
/*      */               
/*  229 */               ScrollPane.this.setScrollY(ScrollPane.this.amountY + ScrollPane.this.getMouseWheelY() * scrollAmountY);
/*  230 */               ScrollPane.this.setScrollX(ScrollPane.this.amountX + ScrollPane.this.getMouseWheelX() * scrollAmountX);
/*      */             } else {
/*  232 */               return false;
/*  233 */             }  return true;
/*      */           }
/*      */         });
/*      */   }
/*      */ 
/*      */   
/*      */   public void setScrollbarsVisible(boolean visible) {
/*  240 */     if (visible) {
/*  241 */       this.fadeAlpha = this.fadeAlphaSeconds;
/*  242 */       this.fadeDelay = this.fadeDelaySeconds;
/*      */     } else {
/*  244 */       this.fadeAlpha = 0.0F;
/*  245 */       this.fadeDelay = 0.0F;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void cancelTouchFocus() {
/*  253 */     Stage stage = getStage();
/*  254 */     if (stage != null) stage.cancelTouchFocusExcept((EventListener)this.flickScrollListener, (Actor)this);
/*      */   
/*      */   }
/*      */   
/*      */   public void cancel() {
/*  259 */     this.draggingPointer = -1;
/*  260 */     this.touchScrollH = false;
/*  261 */     this.touchScrollV = false;
/*  262 */     this.flickScrollListener.getGestureDetector().cancel();
/*      */   }
/*      */   
/*      */   void clamp() {
/*  266 */     if (!this.clamp)
/*  267 */       return;  scrollX(this.overscrollX ? MathUtils.clamp(this.amountX, -this.overscrollDistance, this.maxX + this.overscrollDistance) : 
/*  268 */         MathUtils.clamp(this.amountX, 0.0F, this.maxX));
/*  269 */     scrollY(this.overscrollY ? MathUtils.clamp(this.amountY, -this.overscrollDistance, this.maxY + this.overscrollDistance) : 
/*  270 */         MathUtils.clamp(this.amountY, 0.0F, this.maxY));
/*      */   }
/*      */   
/*      */   public void setStyle(ScrollPaneStyle style) {
/*  274 */     if (style == null) throw new IllegalArgumentException("style cannot be null."); 
/*  275 */     this.style = style;
/*  276 */     invalidateHierarchy();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ScrollPaneStyle getStyle() {
/*  282 */     return this.style;
/*      */   }
/*      */   
/*      */   public void act(float delta) {
/*  286 */     super.act(delta);
/*      */     
/*  288 */     boolean panning = this.flickScrollListener.getGestureDetector().isPanning();
/*  289 */     boolean animating = false;
/*      */     
/*  291 */     if (this.fadeAlpha > 0.0F && this.fadeScrollBars && !panning && !this.touchScrollH && !this.touchScrollV) {
/*  292 */       this.fadeDelay -= delta;
/*  293 */       if (this.fadeDelay <= 0.0F) this.fadeAlpha = Math.max(0.0F, this.fadeAlpha - delta); 
/*  294 */       animating = true;
/*      */     } 
/*      */     
/*  297 */     if (this.flingTimer > 0.0F) {
/*  298 */       setScrollbarsVisible(true);
/*      */       
/*  300 */       float alpha = this.flingTimer / this.flingTime;
/*  301 */       this.amountX -= this.velocityX * alpha * delta;
/*  302 */       this.amountY -= this.velocityY * alpha * delta;
/*  303 */       clamp();
/*      */ 
/*      */       
/*  306 */       if (this.amountX == -this.overscrollDistance) this.velocityX = 0.0F; 
/*  307 */       if (this.amountX >= this.maxX + this.overscrollDistance) this.velocityX = 0.0F; 
/*  308 */       if (this.amountY == -this.overscrollDistance) this.velocityY = 0.0F; 
/*  309 */       if (this.amountY >= this.maxY + this.overscrollDistance) this.velocityY = 0.0F;
/*      */       
/*  311 */       this.flingTimer -= delta;
/*  312 */       if (this.flingTimer <= 0.0F) {
/*  313 */         this.velocityX = 0.0F;
/*  314 */         this.velocityY = 0.0F;
/*      */       } 
/*      */       
/*  317 */       animating = true;
/*      */     } 
/*      */     
/*  320 */     if (this.smoothScrolling && this.flingTimer <= 0.0F && !panning && (!this.touchScrollH || (this.scrollX && this.maxX / (this.hScrollBounds.width - this.hKnobBounds.width) > this.widgetArea.width * 0.1F)) && (!this.touchScrollV || (this.scrollY && this.maxY / (this.vScrollBounds.height - this.vKnobBounds.height) > this.widgetArea.height * 0.1F))) {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  325 */       if (this.visualAmountX != this.amountX) {
/*  326 */         if (this.visualAmountX < this.amountX) {
/*  327 */           visualScrollX(Math.min(this.amountX, this.visualAmountX + Math.max(200.0F * delta, (this.amountX - this.visualAmountX) * 7.0F * delta)));
/*      */         } else {
/*  329 */           visualScrollX(Math.max(this.amountX, this.visualAmountX - Math.max(200.0F * delta, (this.visualAmountX - this.amountX) * 7.0F * delta)));
/*  330 */         }  animating = true;
/*      */       } 
/*  332 */       if (this.visualAmountY != this.amountY) {
/*  333 */         if (this.visualAmountY < this.amountY) {
/*  334 */           visualScrollY(Math.min(this.amountY, this.visualAmountY + Math.max(200.0F * delta, (this.amountY - this.visualAmountY) * 7.0F * delta)));
/*      */         } else {
/*  336 */           visualScrollY(Math.max(this.amountY, this.visualAmountY - Math.max(200.0F * delta, (this.visualAmountY - this.amountY) * 7.0F * delta)));
/*  337 */         }  animating = true;
/*      */       } 
/*      */     } else {
/*  340 */       if (this.visualAmountX != this.amountX) visualScrollX(this.amountX); 
/*  341 */       if (this.visualAmountY != this.amountY) visualScrollY(this.amountY);
/*      */     
/*      */     } 
/*  344 */     if (!panning) {
/*  345 */       if (this.overscrollX && this.scrollX) {
/*  346 */         if (this.amountX < 0.0F) {
/*  347 */           setScrollbarsVisible(true);
/*  348 */           this.amountX += (this.overscrollSpeedMin + (this.overscrollSpeedMax - this.overscrollSpeedMin) * -this.amountX / this.overscrollDistance) * delta;
/*      */           
/*  350 */           if (this.amountX > 0.0F) scrollX(0.0F); 
/*  351 */           animating = true;
/*  352 */         } else if (this.amountX > this.maxX) {
/*  353 */           setScrollbarsVisible(true);
/*  354 */           this.amountX -= (this.overscrollSpeedMin + (this.overscrollSpeedMax - this.overscrollSpeedMin) * -(this.maxX - this.amountX) / this.overscrollDistance) * delta;
/*      */           
/*  356 */           if (this.amountX < this.maxX) scrollX(this.maxX); 
/*  357 */           animating = true;
/*      */         } 
/*      */       }
/*  360 */       if (this.overscrollY && this.scrollY) {
/*  361 */         if (this.amountY < 0.0F) {
/*  362 */           setScrollbarsVisible(true);
/*  363 */           this.amountY += (this.overscrollSpeedMin + (this.overscrollSpeedMax - this.overscrollSpeedMin) * -this.amountY / this.overscrollDistance) * delta;
/*      */           
/*  365 */           if (this.amountY > 0.0F) scrollY(0.0F); 
/*  366 */           animating = true;
/*  367 */         } else if (this.amountY > this.maxY) {
/*  368 */           setScrollbarsVisible(true);
/*  369 */           this.amountY -= (this.overscrollSpeedMin + (this.overscrollSpeedMax - this.overscrollSpeedMin) * -(this.maxY - this.amountY) / this.overscrollDistance) * delta;
/*      */           
/*  371 */           if (this.amountY < this.maxY) scrollY(this.maxY); 
/*  372 */           animating = true;
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/*  377 */     if (animating) {
/*  378 */       Stage stage = getStage();
/*  379 */       if (stage != null && stage.getActionsRequestRendering()) Gdx.graphics.requestRendering(); 
/*      */     } 
/*      */   }
/*      */   
/*      */   public void layout() {
/*  384 */     Drawable bg = this.style.background, hScrollKnob = this.style.hScrollKnob, vScrollKnob = this.style.vScrollKnob;
/*  385 */     float bgLeftWidth = 0.0F, bgRightWidth = 0.0F, bgTopHeight = 0.0F, bgBottomHeight = 0.0F;
/*  386 */     if (bg != null) {
/*  387 */       bgLeftWidth = bg.getLeftWidth();
/*  388 */       bgRightWidth = bg.getRightWidth();
/*  389 */       bgTopHeight = bg.getTopHeight();
/*  390 */       bgBottomHeight = bg.getBottomHeight();
/*      */     } 
/*  392 */     float width = getWidth(), height = getHeight();
/*  393 */     this.widgetArea.set(bgLeftWidth, bgBottomHeight, width - bgLeftWidth - bgRightWidth, height - bgTopHeight - bgBottomHeight);
/*      */     
/*  395 */     if (this.widget == null)
/*      */       return; 
/*  397 */     float scrollbarHeight = 0.0F, scrollbarWidth = 0.0F;
/*  398 */     if (hScrollKnob != null) scrollbarHeight = hScrollKnob.getMinHeight(); 
/*  399 */     if (this.style.hScroll != null) scrollbarHeight = Math.max(scrollbarHeight, this.style.hScroll.getMinHeight()); 
/*  400 */     if (vScrollKnob != null) scrollbarWidth = vScrollKnob.getMinWidth(); 
/*  401 */     if (this.style.vScroll != null) scrollbarWidth = Math.max(scrollbarWidth, this.style.vScroll.getMinWidth());
/*      */ 
/*      */ 
/*      */     
/*  405 */     if (this.widget instanceof Layout) {
/*  406 */       Layout layout = (Layout)this.widget;
/*  407 */       widgetWidth = layout.getPrefWidth();
/*  408 */       widgetHeight = layout.getPrefHeight();
/*      */     } else {
/*  410 */       widgetWidth = this.widget.getWidth();
/*  411 */       widgetHeight = this.widget.getHeight();
/*      */     } 
/*      */ 
/*      */     
/*  415 */     this.scrollX = (this.forceScrollX || (widgetWidth > this.widgetArea.width && !this.disableX));
/*  416 */     this.scrollY = (this.forceScrollY || (widgetHeight > this.widgetArea.height && !this.disableY));
/*      */ 
/*      */     
/*  419 */     if (!this.scrollbarsOnTop) {
/*  420 */       if (this.scrollY) {
/*  421 */         this.widgetArea.width -= scrollbarWidth;
/*  422 */         if (!this.vScrollOnRight) this.widgetArea.x += scrollbarWidth;
/*      */         
/*  424 */         if (!this.scrollX && widgetWidth > this.widgetArea.width && !this.disableX) this.scrollX = true; 
/*      */       } 
/*  426 */       if (this.scrollX) {
/*  427 */         this.widgetArea.height -= scrollbarHeight;
/*  428 */         if (this.hScrollOnBottom) this.widgetArea.y += scrollbarHeight;
/*      */         
/*  430 */         if (!this.scrollY && widgetHeight > this.widgetArea.height && !this.disableY) {
/*  431 */           this.scrollY = true;
/*  432 */           this.widgetArea.width -= scrollbarWidth;
/*  433 */           if (!this.vScrollOnRight) this.widgetArea.x += scrollbarWidth;
/*      */         
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  439 */     float widgetWidth = this.disableX ? this.widgetArea.width : Math.max(this.widgetArea.width, widgetWidth);
/*  440 */     float widgetHeight = this.disableY ? this.widgetArea.height : Math.max(this.widgetArea.height, widgetHeight);
/*      */     
/*  442 */     this.maxX = widgetWidth - this.widgetArea.width;
/*  443 */     this.maxY = widgetHeight - this.widgetArea.height;
/*  444 */     scrollX(MathUtils.clamp(this.amountX, 0.0F, this.maxX));
/*  445 */     scrollY(MathUtils.clamp(this.amountY, 0.0F, this.maxY));
/*      */ 
/*      */     
/*  448 */     if (this.scrollX) {
/*  449 */       if (hScrollKnob != null) {
/*  450 */         float x = this.scrollbarsOnTop ? bgLeftWidth : this.widgetArea.x;
/*  451 */         float y = this.hScrollOnBottom ? bgBottomHeight : (height - bgTopHeight - scrollbarHeight);
/*  452 */         this.hScrollBounds.set(x, y, this.widgetArea.width, scrollbarHeight);
/*  453 */         if (this.scrollY && this.scrollbarsOnTop) {
/*  454 */           this.hScrollBounds.width -= scrollbarWidth;
/*  455 */           if (!this.vScrollOnRight) this.hScrollBounds.x += scrollbarWidth;
/*      */         
/*      */         } 
/*  458 */         if (this.variableSizeKnobs) {
/*  459 */           this.hKnobBounds.width = Math.max(hScrollKnob.getMinWidth(), (int)(this.hScrollBounds.width * this.widgetArea.width / widgetWidth));
/*      */         } else {
/*      */           
/*  462 */           this.hKnobBounds.width = hScrollKnob.getMinWidth();
/*  463 */         }  if (this.hKnobBounds.width > widgetWidth) this.hKnobBounds.width = 0.0F; 
/*  464 */         this.hKnobBounds.height = hScrollKnob.getMinHeight();
/*  465 */         this.hScrollBounds.x += (int)((this.hScrollBounds.width - this.hKnobBounds.width) * getScrollPercentX());
/*  466 */         this.hKnobBounds.y = this.hScrollBounds.y;
/*      */       } else {
/*  468 */         this.hScrollBounds.set(0.0F, 0.0F, 0.0F, 0.0F);
/*  469 */         this.hKnobBounds.set(0.0F, 0.0F, 0.0F, 0.0F);
/*      */       } 
/*      */     }
/*  472 */     if (this.scrollY) {
/*  473 */       if (vScrollKnob != null) {
/*  474 */         float x = this.vScrollOnRight ? (width - bgRightWidth - scrollbarWidth) : bgLeftWidth;
/*  475 */         float y = this.scrollbarsOnTop ? bgBottomHeight : this.widgetArea.y;
/*  476 */         this.vScrollBounds.set(x, y, scrollbarWidth, this.widgetArea.height);
/*  477 */         if (this.scrollX && this.scrollbarsOnTop) {
/*  478 */           this.vScrollBounds.height -= scrollbarHeight;
/*  479 */           if (this.hScrollOnBottom) this.vScrollBounds.y += scrollbarHeight;
/*      */         
/*      */         } 
/*  482 */         this.vKnobBounds.width = vScrollKnob.getMinWidth();
/*  483 */         if (this.variableSizeKnobs) {
/*  484 */           this.vKnobBounds.height = Math.max(vScrollKnob.getMinHeight(), (int)(this.vScrollBounds.height * this.widgetArea.height / widgetHeight));
/*      */         } else {
/*      */           
/*  487 */           this.vKnobBounds.height = vScrollKnob.getMinHeight();
/*  488 */         }  if (this.vKnobBounds.height > widgetHeight) this.vKnobBounds.height = 0.0F; 
/*  489 */         this.vKnobBounds.x = this.vScrollOnRight ? (width - bgRightWidth - vScrollKnob.getMinWidth()) : bgLeftWidth;
/*  490 */         this.vScrollBounds.y += (int)((this.vScrollBounds.height - this.vKnobBounds.height) * (1.0F - getScrollPercentY()));
/*      */       } else {
/*  492 */         this.vScrollBounds.set(0.0F, 0.0F, 0.0F, 0.0F);
/*  493 */         this.vKnobBounds.set(0.0F, 0.0F, 0.0F, 0.0F);
/*      */       } 
/*      */     }
/*      */     
/*  497 */     updateWidgetPosition();
/*  498 */     if (this.widget instanceof Layout) {
/*  499 */       this.widget.setSize(widgetWidth, widgetHeight);
/*  500 */       ((Layout)this.widget).validate();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void updateWidgetPosition() {
/*  506 */     float x = this.widgetArea.x - (this.scrollX ? (int)this.visualAmountX : false);
/*  507 */     float y = this.widgetArea.y - (int)(this.scrollY ? (this.maxY - this.visualAmountY) : this.maxY);
/*  508 */     this.widget.setPosition(x, y);
/*      */     
/*  510 */     if (this.widget instanceof Cullable) {
/*  511 */       this.widgetArea.x -= x;
/*  512 */       this.widgetArea.y -= y;
/*  513 */       this.widgetCullingArea.width = this.widgetArea.width;
/*  514 */       this.widgetCullingArea.height = this.widgetArea.height;
/*  515 */       ((Cullable)this.widget).setCullingArea(this.widgetCullingArea);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void draw(Batch batch, float parentAlpha) {
/*  520 */     if (this.widget == null)
/*      */       return; 
/*  522 */     validate();
/*      */ 
/*      */     
/*  525 */     applyTransform(batch, computeTransform());
/*      */     
/*  527 */     if (this.scrollX) this.hScrollBounds.x += (int)((this.hScrollBounds.width - this.hKnobBounds.width) * getVisualScrollPercentX()); 
/*  528 */     if (this.scrollY) {
/*  529 */       this.vScrollBounds.y += (int)((this.vScrollBounds.height - this.vKnobBounds.height) * (1.0F - getVisualScrollPercentY()));
/*      */     }
/*  531 */     updateWidgetPosition();
/*      */ 
/*      */     
/*  534 */     Color color = getColor();
/*  535 */     float alpha = color.a * parentAlpha;
/*  536 */     if (this.style.background != null) {
/*  537 */       batch.setColor(color.r, color.g, color.b, alpha);
/*  538 */       this.style.background.draw(batch, 0.0F, 0.0F, getWidth(), getHeight());
/*      */     } 
/*      */     
/*  541 */     batch.flush();
/*  542 */     if (clipBegin(this.widgetArea.x, this.widgetArea.y, this.widgetArea.width, this.widgetArea.height)) {
/*  543 */       drawChildren(batch, parentAlpha);
/*  544 */       batch.flush();
/*  545 */       clipEnd();
/*      */     } 
/*      */ 
/*      */     
/*  549 */     batch.setColor(color.r, color.g, color.b, alpha);
/*  550 */     if (this.fadeScrollBars) alpha *= Interpolation.fade.apply(this.fadeAlpha / this.fadeAlphaSeconds); 
/*  551 */     drawScrollBars(batch, color.r, color.g, color.b, alpha);
/*      */     
/*  553 */     resetTransform(batch);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void drawScrollBars(Batch batch, float r, float g, float b, float a) {
/*  559 */     if (a <= 0.0F)
/*  560 */       return;  batch.setColor(r, g, b, a);
/*      */     
/*  562 */     boolean x = (this.scrollX && this.hKnobBounds.width > 0.0F);
/*  563 */     boolean y = (this.scrollY && this.vKnobBounds.height > 0.0F);
/*  564 */     if (x && y && 
/*  565 */       this.style.corner != null) {
/*  566 */       this.style.corner.draw(batch, this.hScrollBounds.x + this.hScrollBounds.width, this.hScrollBounds.y, this.vScrollBounds.width, this.vScrollBounds.y);
/*      */     }
/*      */ 
/*      */     
/*  570 */     if (x) {
/*  571 */       if (this.style.hScroll != null)
/*  572 */         this.style.hScroll.draw(batch, this.hScrollBounds.x, this.hScrollBounds.y, this.hScrollBounds.width, this.hScrollBounds.height); 
/*  573 */       if (this.style.hScrollKnob != null)
/*  574 */         this.style.hScrollKnob.draw(batch, this.hKnobBounds.x, this.hKnobBounds.y, this.hKnobBounds.width, this.hKnobBounds.height); 
/*      */     } 
/*  576 */     if (y) {
/*  577 */       if (this.style.vScroll != null)
/*  578 */         this.style.vScroll.draw(batch, this.vScrollBounds.x, this.vScrollBounds.y, this.vScrollBounds.width, this.vScrollBounds.height); 
/*  579 */       if (this.style.vScrollKnob != null) {
/*  580 */         this.style.vScrollKnob.draw(batch, this.vKnobBounds.x, this.vKnobBounds.y, this.vKnobBounds.width, this.vKnobBounds.height);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void fling(float flingTime, float velocityX, float velocityY) {
/*  589 */     this.flingTimer = flingTime;
/*  590 */     this.velocityX = velocityX;
/*  591 */     this.velocityY = velocityY;
/*      */   }
/*      */   
/*      */   public float getPrefWidth() {
/*  595 */     float width = 0.0F;
/*  596 */     if (this.widget instanceof Layout) {
/*  597 */       width = ((Layout)this.widget).getPrefWidth();
/*  598 */     } else if (this.widget != null) {
/*  599 */       width = this.widget.getWidth();
/*      */     } 
/*  601 */     Drawable background = this.style.background;
/*  602 */     if (background != null) {
/*  603 */       width = Math.max(width + background.getLeftWidth() + background.getRightWidth(), background.getMinWidth());
/*      */     }
/*  605 */     if (this.scrollY) {
/*  606 */       float scrollbarWidth = 0.0F;
/*  607 */       if (this.style.vScrollKnob != null) scrollbarWidth = this.style.vScrollKnob.getMinWidth(); 
/*  608 */       if (this.style.vScroll != null) scrollbarWidth = Math.max(scrollbarWidth, this.style.vScroll.getMinWidth()); 
/*  609 */       width += scrollbarWidth;
/*      */     } 
/*  611 */     return width;
/*      */   }
/*      */   
/*      */   public float getPrefHeight() {
/*  615 */     float height = 0.0F;
/*  616 */     if (this.widget instanceof Layout) {
/*  617 */       height = ((Layout)this.widget).getPrefHeight();
/*  618 */     } else if (this.widget != null) {
/*  619 */       height = this.widget.getHeight();
/*      */     } 
/*  621 */     Drawable background = this.style.background;
/*  622 */     if (background != null) {
/*  623 */       height = Math.max(height + background.getTopHeight() + background.getBottomHeight(), background.getMinHeight());
/*      */     }
/*  625 */     if (this.scrollX) {
/*  626 */       float scrollbarHeight = 0.0F;
/*  627 */       if (this.style.hScrollKnob != null) scrollbarHeight = this.style.hScrollKnob.getMinHeight(); 
/*  628 */       if (this.style.hScroll != null) scrollbarHeight = Math.max(scrollbarHeight, this.style.hScroll.getMinHeight()); 
/*  629 */       height += scrollbarHeight;
/*      */     } 
/*  631 */     return height;
/*      */   }
/*      */   
/*      */   public float getMinWidth() {
/*  635 */     return 0.0F;
/*      */   }
/*      */   
/*      */   public float getMinHeight() {
/*  639 */     return 0.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setActor(@Null Actor actor) {
/*  645 */     if (this.widget == this) throw new IllegalArgumentException("widget cannot be the ScrollPane."); 
/*  646 */     if (this.widget != null) super.removeActor(this.widget); 
/*  647 */     this.widget = actor;
/*  648 */     if (this.widget != null) super.addActor(this.widget); 
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Actor getActor() {
/*  653 */     return this.widget;
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void setWidget(@Null Actor actor) {
/*  659 */     setActor(actor);
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   @Null
/*      */   public Actor getWidget() {
/*  665 */     return this.widget;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void addActor(Actor actor) {
/*  672 */     throw new UnsupportedOperationException("Use ScrollPane#setWidget.");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void addActorAt(int index, Actor actor) {
/*  679 */     throw new UnsupportedOperationException("Use ScrollPane#setWidget.");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void addActorBefore(Actor actorBefore, Actor actor) {
/*  686 */     throw new UnsupportedOperationException("Use ScrollPane#setWidget.");
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public void addActorAfter(Actor actorAfter, Actor actor) {
/*  693 */     throw new UnsupportedOperationException("Use ScrollPane#setWidget.");
/*      */   }
/*      */   
/*      */   public boolean removeActor(Actor actor) {
/*  697 */     if (actor == null) throw new IllegalArgumentException("actor cannot be null."); 
/*  698 */     if (actor != this.widget) return false; 
/*  699 */     setActor((Actor)null);
/*  700 */     return true;
/*      */   }
/*      */   
/*      */   public boolean removeActor(Actor actor, boolean unfocus) {
/*  704 */     if (actor == null) throw new IllegalArgumentException("actor cannot be null."); 
/*  705 */     if (actor != this.widget) return false; 
/*  706 */     this.widget = null;
/*  707 */     return super.removeActor(actor, unfocus);
/*      */   }
/*      */   
/*      */   public Actor removeActorAt(int index, boolean unfocus) {
/*  711 */     Actor actor = super.removeActorAt(index, unfocus);
/*  712 */     if (actor == this.widget) this.widget = null; 
/*  713 */     return actor;
/*      */   }
/*      */   @Null
/*      */   public Actor hit(float x, float y, boolean touchable) {
/*  717 */     if (x < 0.0F || x >= getWidth() || y < 0.0F || y >= getHeight()) return null; 
/*  718 */     if (touchable && getTouchable() == Touchable.enabled && isVisible()) {
/*  719 */       if (this.scrollX && this.touchScrollH && this.hScrollBounds.contains(x, y)) return (Actor)this; 
/*  720 */       if (this.scrollY && this.touchScrollV && this.vScrollBounds.contains(x, y)) return (Actor)this; 
/*      */     } 
/*  722 */     return super.hit(x, y, touchable);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void scrollX(float pixelsX) {
/*  727 */     this.amountX = pixelsX;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void scrollY(float pixelsY) {
/*  732 */     this.amountY = pixelsY;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void visualScrollX(float pixelsX) {
/*  737 */     this.visualAmountX = pixelsX;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void visualScrollY(float pixelsY) {
/*  742 */     this.visualAmountY = pixelsY;
/*      */   }
/*      */ 
/*      */   
/*      */   protected float getMouseWheelX() {
/*  747 */     return Math.min(this.widgetArea.width, Math.max(this.widgetArea.width * 0.9F, this.maxX * 0.1F) / 4.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   protected float getMouseWheelY() {
/*  752 */     return Math.min(this.widgetArea.height, Math.max(this.widgetArea.height * 0.9F, this.maxY * 0.1F) / 4.0F);
/*      */   }
/*      */   
/*      */   public void setScrollX(float pixels) {
/*  756 */     scrollX(MathUtils.clamp(pixels, 0.0F, this.maxX));
/*      */   }
/*      */ 
/*      */   
/*      */   public float getScrollX() {
/*  761 */     return this.amountX;
/*      */   }
/*      */   
/*      */   public void setScrollY(float pixels) {
/*  765 */     scrollY(MathUtils.clamp(pixels, 0.0F, this.maxY));
/*      */   }
/*      */ 
/*      */   
/*      */   public float getScrollY() {
/*  770 */     return this.amountY;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateVisualScroll() {
/*  776 */     this.visualAmountX = this.amountX;
/*  777 */     this.visualAmountY = this.amountY;
/*      */   }
/*      */   
/*      */   public float getVisualScrollX() {
/*  781 */     return !this.scrollX ? 0.0F : this.visualAmountX;
/*      */   }
/*      */   
/*      */   public float getVisualScrollY() {
/*  785 */     return !this.scrollY ? 0.0F : this.visualAmountY;
/*      */   }
/*      */   
/*      */   public float getVisualScrollPercentX() {
/*  789 */     if (this.maxX == 0.0F) return 0.0F; 
/*  790 */     return MathUtils.clamp(this.visualAmountX / this.maxX, 0.0F, 1.0F);
/*      */   }
/*      */   
/*      */   public float getVisualScrollPercentY() {
/*  794 */     if (this.maxY == 0.0F) return 0.0F; 
/*  795 */     return MathUtils.clamp(this.visualAmountY / this.maxY, 0.0F, 1.0F);
/*      */   }
/*      */   
/*      */   public float getScrollPercentX() {
/*  799 */     if (this.maxX == 0.0F) return 0.0F; 
/*  800 */     return MathUtils.clamp(this.amountX / this.maxX, 0.0F, 1.0F);
/*      */   }
/*      */   
/*      */   public void setScrollPercentX(float percentX) {
/*  804 */     scrollX(this.maxX * MathUtils.clamp(percentX, 0.0F, 1.0F));
/*      */   }
/*      */   
/*      */   public float getScrollPercentY() {
/*  808 */     if (this.maxY == 0.0F) return 0.0F; 
/*  809 */     return MathUtils.clamp(this.amountY / this.maxY, 0.0F, 1.0F);
/*      */   }
/*      */   
/*      */   public void setScrollPercentY(float percentY) {
/*  813 */     scrollY(this.maxY * MathUtils.clamp(percentY, 0.0F, 1.0F));
/*      */   }
/*      */   
/*      */   public void setFlickScroll(boolean flickScroll) {
/*  817 */     if (this.flickScroll == flickScroll)
/*  818 */       return;  this.flickScroll = flickScroll;
/*  819 */     if (flickScroll) {
/*  820 */       addListener((EventListener)this.flickScrollListener);
/*      */     } else {
/*  822 */       removeListener((EventListener)this.flickScrollListener);
/*  823 */     }  invalidate();
/*      */   }
/*      */   
/*      */   public void setFlickScrollTapSquareSize(float halfTapSquareSize) {
/*  827 */     this.flickScrollListener.getGestureDetector().setTapSquareSize(halfTapSquareSize);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void scrollTo(float x, float y, float width, float height) {
/*  833 */     scrollTo(x, y, width, height, false, false);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void scrollTo(float x, float y, float width, float height, boolean centerHorizontal, boolean centerVertical) {
/*  839 */     validate();
/*      */     
/*  841 */     float amountX = this.amountX;
/*  842 */     if (centerHorizontal) {
/*  843 */       amountX = x - this.widgetArea.width / 2.0F + width / 2.0F;
/*      */     } else {
/*  845 */       if (x + width > amountX + this.widgetArea.width) amountX = x + width - this.widgetArea.width; 
/*  846 */       if (x < amountX) amountX = x; 
/*      */     } 
/*  848 */     scrollX(MathUtils.clamp(amountX, 0.0F, this.maxX));
/*      */     
/*  850 */     float amountY = this.amountY;
/*  851 */     if (centerVertical) {
/*  852 */       amountY = this.maxY - y + this.widgetArea.height / 2.0F - height / 2.0F;
/*      */     } else {
/*  854 */       if (amountY > this.maxY - y - height + this.widgetArea.height) amountY = this.maxY - y - height + this.widgetArea.height; 
/*  855 */       if (amountY < this.maxY - y) amountY = this.maxY - y; 
/*      */     } 
/*  857 */     scrollY(MathUtils.clamp(amountY, 0.0F, this.maxY));
/*      */   }
/*      */ 
/*      */   
/*      */   public float getMaxX() {
/*  862 */     return this.maxX;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getMaxY() {
/*  867 */     return this.maxY;
/*      */   }
/*      */   
/*      */   public float getScrollBarHeight() {
/*  871 */     if (!this.scrollX) return 0.0F; 
/*  872 */     float height = 0.0F;
/*  873 */     if (this.style.hScrollKnob != null) height = this.style.hScrollKnob.getMinHeight(); 
/*  874 */     if (this.style.hScroll != null) height = Math.max(height, this.style.hScroll.getMinHeight()); 
/*  875 */     return height;
/*      */   }
/*      */   
/*      */   public float getScrollBarWidth() {
/*  879 */     if (!this.scrollY) return 0.0F; 
/*  880 */     float width = 0.0F;
/*  881 */     if (this.style.vScrollKnob != null) width = this.style.vScrollKnob.getMinWidth(); 
/*  882 */     if (this.style.vScroll != null) width = Math.max(width, this.style.vScroll.getMinWidth()); 
/*  883 */     return width;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getScrollWidth() {
/*  888 */     return this.widgetArea.width;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getScrollHeight() {
/*  893 */     return this.widgetArea.height;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isScrollX() {
/*  898 */     return this.scrollX;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isScrollY() {
/*  903 */     return this.scrollY;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setScrollingDisabled(boolean x, boolean y) {
/*  908 */     this.disableX = x;
/*  909 */     this.disableY = y;
/*  910 */     invalidate();
/*      */   }
/*      */   
/*      */   public boolean isScrollingDisabledX() {
/*  914 */     return this.disableX;
/*      */   }
/*      */   
/*      */   public boolean isScrollingDisabledY() {
/*  918 */     return this.disableY;
/*      */   }
/*      */   
/*      */   public boolean isLeftEdge() {
/*  922 */     return (!this.scrollX || this.amountX <= 0.0F);
/*      */   }
/*      */   
/*      */   public boolean isRightEdge() {
/*  926 */     return (!this.scrollX || this.amountX >= this.maxX);
/*      */   }
/*      */   
/*      */   public boolean isTopEdge() {
/*  930 */     return (!this.scrollY || this.amountY <= 0.0F);
/*      */   }
/*      */   
/*      */   public boolean isBottomEdge() {
/*  934 */     return (!this.scrollY || this.amountY >= this.maxY);
/*      */   }
/*      */   
/*      */   public boolean isDragging() {
/*  938 */     return (this.draggingPointer != -1);
/*      */   }
/*      */   
/*      */   public boolean isPanning() {
/*  942 */     return this.flickScrollListener.getGestureDetector().isPanning();
/*      */   }
/*      */   
/*      */   public boolean isFlinging() {
/*  946 */     return (this.flingTimer > 0.0F);
/*      */   }
/*      */   
/*      */   public void setVelocityX(float velocityX) {
/*  950 */     this.velocityX = velocityX;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getVelocityX() {
/*  955 */     return this.velocityX;
/*      */   }
/*      */   
/*      */   public void setVelocityY(float velocityY) {
/*  959 */     this.velocityY = velocityY;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getVelocityY() {
/*  964 */     return this.velocityY;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setOverscroll(boolean overscrollX, boolean overscrollY) {
/*  970 */     this.overscrollX = overscrollX;
/*  971 */     this.overscrollY = overscrollY;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setupOverscroll(float distance, float speedMin, float speedMax) {
/*  977 */     this.overscrollDistance = distance;
/*  978 */     this.overscrollSpeedMin = speedMin;
/*  979 */     this.overscrollSpeedMax = speedMax;
/*      */   }
/*      */   
/*      */   public float getOverscrollDistance() {
/*  983 */     return this.overscrollDistance;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setForceScroll(boolean x, boolean y) {
/*  989 */     this.forceScrollX = x;
/*  990 */     this.forceScrollY = y;
/*      */   }
/*      */   
/*      */   public boolean isForceScrollX() {
/*  994 */     return this.forceScrollX;
/*      */   }
/*      */   
/*      */   public boolean isForceScrollY() {
/*  998 */     return this.forceScrollY;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setFlingTime(float flingTime) {
/* 1003 */     this.flingTime = flingTime;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setClamp(boolean clamp) {
/* 1008 */     this.clamp = clamp;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setScrollBarPositions(boolean bottom, boolean right) {
/* 1013 */     this.hScrollOnBottom = bottom;
/* 1014 */     this.vScrollOnRight = right;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setFadeScrollBars(boolean fadeScrollBars) {
/* 1019 */     if (this.fadeScrollBars == fadeScrollBars)
/* 1020 */       return;  this.fadeScrollBars = fadeScrollBars;
/* 1021 */     if (!fadeScrollBars) this.fadeAlpha = this.fadeAlphaSeconds; 
/* 1022 */     invalidate();
/*      */   }
/*      */   
/*      */   public void setupFadeScrollBars(float fadeAlphaSeconds, float fadeDelaySeconds) {
/* 1026 */     this.fadeAlphaSeconds = fadeAlphaSeconds;
/* 1027 */     this.fadeDelaySeconds = fadeDelaySeconds;
/*      */   }
/*      */   
/*      */   public boolean getFadeScrollBars() {
/* 1031 */     return this.fadeScrollBars;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setScrollBarTouch(boolean scrollBarTouch) {
/* 1036 */     this.scrollBarTouch = scrollBarTouch;
/*      */   }
/*      */   
/*      */   public void setSmoothScrolling(boolean smoothScrolling) {
/* 1040 */     this.smoothScrolling = smoothScrolling;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setScrollbarsOnTop(boolean scrollbarsOnTop) {
/* 1047 */     this.scrollbarsOnTop = scrollbarsOnTop;
/* 1048 */     invalidate();
/*      */   }
/*      */   
/*      */   public boolean getVariableSizeKnobs() {
/* 1052 */     return this.variableSizeKnobs;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setVariableSizeKnobs(boolean variableSizeKnobs) {
/* 1058 */     this.variableSizeKnobs = variableSizeKnobs;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCancelTouchFocus(boolean cancelTouchFocus) {
/* 1064 */     this.cancelTouchFocus = cancelTouchFocus;
/*      */   }
/*      */   
/*      */   public void drawDebug(ShapeRenderer shapes) {
/* 1068 */     drawDebugBounds(shapes);
/* 1069 */     applyTransform(shapes, computeTransform());
/* 1070 */     if (clipBegin(this.widgetArea.x, this.widgetArea.y, this.widgetArea.width, this.widgetArea.height)) {
/* 1071 */       drawDebugChildren(shapes);
/* 1072 */       shapes.flush();
/* 1073 */       clipEnd();
/*      */     } 
/* 1075 */     resetTransform(shapes);
/*      */   }
/*      */   public static class ScrollPaneStyle { @Null
/*      */     public Drawable background; @Null
/*      */     public Drawable corner; @Null
/*      */     public Drawable hScroll;
/*      */     @Null
/*      */     public Drawable hScrollKnob;
/*      */     @Null
/*      */     public Drawable vScroll;
/*      */     @Null
/*      */     public Drawable vScrollKnob;
/*      */     
/*      */     public ScrollPaneStyle() {}
/*      */     
/*      */     public ScrollPaneStyle(@Null Drawable background, @Null Drawable hScroll, @Null Drawable hScrollKnob, @Null Drawable vScroll, @Null Drawable vScrollKnob) {
/* 1091 */       this.background = background;
/* 1092 */       this.hScroll = hScroll;
/* 1093 */       this.hScrollKnob = hScrollKnob;
/* 1094 */       this.vScroll = vScroll;
/* 1095 */       this.vScrollKnob = vScrollKnob;
/*      */     }
/*      */     
/*      */     public ScrollPaneStyle(ScrollPaneStyle style) {
/* 1099 */       this.background = style.background;
/* 1100 */       this.corner = style.corner;
/*      */       
/* 1102 */       this.hScroll = style.hScroll;
/* 1103 */       this.hScrollKnob = style.hScrollKnob;
/*      */       
/* 1105 */       this.vScroll = style.vScroll;
/* 1106 */       this.vScrollKnob = style.vScrollKnob;
/*      */     } }
/*      */ 
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\ScrollPane.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */