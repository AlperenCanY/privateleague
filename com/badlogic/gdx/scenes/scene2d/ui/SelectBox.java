/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.GlyphLayout;
/*     */ import com.badlogic.gdx.math.Interpolation;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.scenes.scene2d.Action;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.EventListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.Stage;
/*     */ import com.badlogic.gdx.scenes.scene2d.Touchable;
/*     */ import com.badlogic.gdx.scenes.scene2d.actions.Actions;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.ArraySelection;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Disableable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.ObjectSet;
/*     */ import com.badlogic.gdx.utils.OrderedSet;
/*     */ import com.badlogic.gdx.utils.Pool;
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
/*     */ 
/*     */ public class SelectBox<T>
/*     */   extends Widget
/*     */   implements Disableable
/*     */ {
/*  57 */   static final Vector2 temp = new Vector2();
/*     */   
/*     */   SelectBoxStyle style;
/*  60 */   final Array<T> items = new Array(); SelectBoxList<T> selectBoxList;
/*     */   private float prefWidth;
/*     */   private float prefHeight;
/*     */   private ClickListener clickListener;
/*     */   boolean disabled;
/*  65 */   private int alignment = 8;
/*     */   boolean selectedPrefWidth;
/*     */   
/*  68 */   final ArraySelection<T> selection = new ArraySelection(this.items) {
/*     */       public boolean fireChangeEvent() {
/*  70 */         if (SelectBox.this.selectedPrefWidth) SelectBox.this.invalidateHierarchy(); 
/*  71 */         return super.fireChangeEvent();
/*     */       }
/*     */     };
/*     */   
/*     */   public SelectBox(Skin skin) {
/*  76 */     this(skin.<SelectBoxStyle>get(SelectBoxStyle.class));
/*     */   }
/*     */   
/*     */   public SelectBox(Skin skin, String styleName) {
/*  80 */     this(skin.<SelectBoxStyle>get(styleName, SelectBoxStyle.class));
/*     */   }
/*     */   
/*     */   public SelectBox(SelectBoxStyle style) {
/*  84 */     setStyle(style);
/*  85 */     setSize(getPrefWidth(), getPrefHeight());
/*     */     
/*  87 */     this.selection.setActor(this);
/*  88 */     this.selection.setRequired(true);
/*     */     
/*  90 */     this.selectBoxList = new SelectBoxList<>(this);
/*     */     
/*  92 */     addListener((EventListener)(this.clickListener = new ClickListener() {
/*     */           public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
/*  94 */             if (pointer == 0 && button != 0) return false; 
/*  95 */             if (SelectBox.this.isDisabled()) return false; 
/*  96 */             if (SelectBox.this.selectBoxList.hasParent()) {
/*  97 */               SelectBox.this.hideList();
/*     */             } else {
/*  99 */               SelectBox.this.showList();
/* 100 */             }  return true;
/*     */           }
/*     */         }));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaxListCount(int maxListCount) {
/* 108 */     this.selectBoxList.maxListCount = maxListCount;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxListCount() {
/* 113 */     return this.selectBoxList.maxListCount;
/*     */   }
/*     */   
/*     */   protected void setStage(Stage stage) {
/* 117 */     if (stage == null) this.selectBoxList.hide(); 
/* 118 */     super.setStage(stage);
/*     */   }
/*     */   
/*     */   public void setStyle(SelectBoxStyle style) {
/* 122 */     if (style == null) throw new IllegalArgumentException("style cannot be null."); 
/* 123 */     this.style = style;
/*     */     
/* 125 */     if (this.selectBoxList != null) {
/* 126 */       this.selectBoxList.setStyle(style.scrollStyle);
/* 127 */       this.selectBoxList.list.setStyle(style.listStyle);
/*     */     } 
/* 129 */     invalidateHierarchy();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SelectBoxStyle getStyle() {
/* 135 */     return this.style;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setItems(T... newItems) {
/* 140 */     if (newItems == null) throw new IllegalArgumentException("newItems cannot be null."); 
/* 141 */     float oldPrefWidth = getPrefWidth();
/*     */     
/* 143 */     this.items.clear();
/* 144 */     this.items.addAll((Object[])newItems);
/* 145 */     this.selection.validate();
/* 146 */     this.selectBoxList.list.setItems(this.items);
/*     */     
/* 148 */     invalidate();
/* 149 */     if (oldPrefWidth != getPrefWidth()) invalidateHierarchy();
/*     */   
/*     */   }
/*     */   
/*     */   public void setItems(Array<T> newItems) {
/* 154 */     if (newItems == null) throw new IllegalArgumentException("newItems cannot be null."); 
/* 155 */     float oldPrefWidth = getPrefWidth();
/*     */     
/* 157 */     if (newItems != this.items) {
/* 158 */       this.items.clear();
/* 159 */       this.items.addAll(newItems);
/*     */     } 
/* 161 */     this.selection.validate();
/* 162 */     this.selectBoxList.list.setItems(this.items);
/*     */     
/* 164 */     invalidate();
/* 165 */     if (oldPrefWidth != getPrefWidth()) invalidateHierarchy(); 
/*     */   }
/*     */   
/*     */   public void clearItems() {
/* 169 */     if (this.items.size == 0)
/* 170 */       return;  this.items.clear();
/* 171 */     this.selection.clear();
/* 172 */     invalidateHierarchy();
/*     */   }
/*     */ 
/*     */   
/*     */   public Array<T> getItems() {
/* 177 */     return this.items;
/*     */   }
/*     */   
/*     */   public void layout() {
/* 181 */     Drawable bg = this.style.background;
/* 182 */     BitmapFont font = this.style.font;
/*     */     
/* 184 */     if (bg != null) {
/* 185 */       this.prefHeight = Math.max(bg.getTopHeight() + bg.getBottomHeight() + font.getCapHeight() - font.getDescent() * 2.0F, bg
/* 186 */           .getMinHeight());
/*     */     } else {
/* 188 */       this.prefHeight = font.getCapHeight() - font.getDescent() * 2.0F;
/*     */     } 
/* 190 */     Pool<GlyphLayout> layoutPool = Pools.get(GlyphLayout.class);
/* 191 */     GlyphLayout layout = (GlyphLayout)layoutPool.obtain();
/* 192 */     if (this.selectedPrefWidth) {
/* 193 */       this.prefWidth = 0.0F;
/* 194 */       if (bg != null) this.prefWidth = bg.getLeftWidth() + bg.getRightWidth(); 
/* 195 */       T selected = getSelected();
/* 196 */       if (selected != null) {
/* 197 */         layout.setText(font, toString(selected));
/* 198 */         this.prefWidth += layout.width;
/*     */       } 
/*     */     } else {
/* 201 */       float maxItemWidth = 0.0F;
/* 202 */       for (int i = 0; i < this.items.size; i++) {
/* 203 */         layout.setText(font, toString((T)this.items.get(i)));
/* 204 */         maxItemWidth = Math.max(layout.width, maxItemWidth);
/*     */       } 
/*     */       
/* 207 */       this.prefWidth = maxItemWidth;
/* 208 */       if (bg != null) this.prefWidth = Math.max(this.prefWidth + bg.getLeftWidth() + bg.getRightWidth(), bg.getMinWidth());
/*     */       
/* 210 */       List.ListStyle listStyle = this.style.listStyle;
/* 211 */       ScrollPane.ScrollPaneStyle scrollStyle = this.style.scrollStyle;
/* 212 */       float listWidth = maxItemWidth + listStyle.selection.getLeftWidth() + listStyle.selection.getRightWidth();
/* 213 */       bg = scrollStyle.background;
/* 214 */       if (bg != null) listWidth = Math.max(listWidth + bg.getLeftWidth() + bg.getRightWidth(), bg.getMinWidth()); 
/* 215 */       if (this.selectBoxList == null || !this.selectBoxList.disableY) {
/* 216 */         listWidth += Math.max((this.style.scrollStyle.vScroll != null) ? this.style.scrollStyle.vScroll.getMinWidth() : 0.0F, (this.style.scrollStyle.vScrollKnob != null) ? this.style.scrollStyle.vScrollKnob
/* 217 */             .getMinWidth() : 0.0F);
/*     */       }
/* 219 */       this.prefWidth = Math.max(this.prefWidth, listWidth);
/*     */     } 
/* 221 */     layoutPool.free(layout);
/*     */   }
/*     */   
/*     */   @Null
/*     */   protected Drawable getBackgroundDrawable() {
/* 226 */     if (isDisabled() && this.style.backgroundDisabled != null) return this.style.backgroundDisabled; 
/* 227 */     if (this.selectBoxList.hasParent() && this.style.backgroundOpen != null) return this.style.backgroundOpen; 
/* 228 */     if (isOver() && this.style.backgroundOver != null) return this.style.backgroundOver; 
/* 229 */     return this.style.background;
/*     */   }
/*     */   
/*     */   @Null
/*     */   protected Color getFontColor() {
/* 234 */     if (isDisabled() && this.style.disabledFontColor != null) return this.style.disabledFontColor; 
/* 235 */     if (this.style.overFontColor != null && (isOver() || this.selectBoxList.hasParent())) return this.style.overFontColor; 
/* 236 */     return this.style.fontColor;
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/* 240 */     validate();
/*     */     
/* 242 */     Drawable background = getBackgroundDrawable();
/* 243 */     Color fontColor = getFontColor();
/* 244 */     BitmapFont font = this.style.font;
/*     */     
/* 246 */     Color color = getColor();
/* 247 */     float x = getX(), y = getY();
/* 248 */     float width = getWidth(), height = getHeight();
/*     */     
/* 250 */     batch.setColor(color.r, color.g, color.b, color.a * parentAlpha);
/* 251 */     if (background != null) background.draw(batch, x, y, width, height);
/*     */     
/* 253 */     T selected = (T)this.selection.first();
/* 254 */     if (selected != null) {
/* 255 */       if (background != null) {
/* 256 */         width -= background.getLeftWidth() + background.getRightWidth();
/* 257 */         height -= background.getBottomHeight() + background.getTopHeight();
/* 258 */         x += background.getLeftWidth();
/* 259 */         y += (int)(height / 2.0F + background.getBottomHeight() + (font.getData()).capHeight / 2.0F);
/*     */       } else {
/* 261 */         y += (int)(height / 2.0F + (font.getData()).capHeight / 2.0F);
/*     */       } 
/* 263 */       font.setColor(fontColor.r, fontColor.g, fontColor.b, fontColor.a * parentAlpha);
/* 264 */       drawItem(batch, font, selected, x, y, width);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected GlyphLayout drawItem(Batch batch, BitmapFont font, T item, float x, float y, float width) {
/* 269 */     String string = toString(item);
/* 270 */     return font.draw(batch, string, x, y, 0, string.length(), width, this.alignment, false, "...");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAlignment(int alignment) {
/* 277 */     this.alignment = alignment;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ArraySelection<T> getSelection() {
/* 283 */     return this.selection;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public T getSelected() {
/* 288 */     return (T)this.selection.first();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSelected(@Null T item) {
/* 293 */     if (this.items.contains(item, false)) {
/* 294 */       this.selection.set(item);
/* 295 */     } else if (this.items.size > 0) {
/* 296 */       this.selection.set(this.items.first());
/*     */     } else {
/* 298 */       this.selection.clear();
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getSelectedIndex() {
/* 303 */     OrderedSet orderedSet = this.selection.items();
/* 304 */     return (((ObjectSet)orderedSet).size == 0) ? -1 : this.items.indexOf(orderedSet.first(), false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSelectedIndex(int index) {
/* 309 */     this.selection.set(this.items.get(index));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSelectedPrefWidth(boolean selectedPrefWidth) {
/* 314 */     this.selectedPrefWidth = selectedPrefWidth;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getMaxSelectedPrefWidth() {
/* 320 */     Pool<GlyphLayout> layoutPool = Pools.get(GlyphLayout.class);
/* 321 */     GlyphLayout layout = (GlyphLayout)layoutPool.obtain();
/* 322 */     float width = 0.0F;
/* 323 */     for (int i = 0; i < this.items.size; i++) {
/* 324 */       layout.setText(this.style.font, toString((T)this.items.get(i)));
/* 325 */       width = Math.max(layout.width, width);
/*     */     } 
/* 327 */     Drawable bg = this.style.background;
/* 328 */     if (bg != null) width = Math.max(width + bg.getLeftWidth() + bg.getRightWidth(), bg.getMinWidth()); 
/* 329 */     return width;
/*     */   }
/*     */   
/*     */   public void setDisabled(boolean disabled) {
/* 333 */     if (disabled && !this.disabled) hideList(); 
/* 334 */     this.disabled = disabled;
/*     */   }
/*     */   
/*     */   public boolean isDisabled() {
/* 338 */     return this.disabled;
/*     */   }
/*     */   
/*     */   public float getPrefWidth() {
/* 342 */     validate();
/* 343 */     return this.prefWidth;
/*     */   }
/*     */   
/*     */   public float getPrefHeight() {
/* 347 */     validate();
/* 348 */     return this.prefHeight;
/*     */   }
/*     */   
/*     */   protected String toString(T item) {
/* 352 */     return item.toString();
/*     */   }
/*     */   
/*     */   public void showList() {
/* 356 */     if (this.items.size == 0)
/* 357 */       return;  if (getStage() != null) this.selectBoxList.show(getStage()); 
/*     */   }
/*     */   
/*     */   public void hideList() {
/* 361 */     this.selectBoxList.hide();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<T> getList() {
/* 366 */     return this.selectBoxList.list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setScrollingDisabled(boolean y) {
/* 371 */     this.selectBoxList.setScrollingDisabled(true, y);
/* 372 */     invalidateHierarchy();
/*     */   }
/*     */ 
/*     */   
/*     */   public ScrollPane getScrollPane() {
/* 377 */     return this.selectBoxList;
/*     */   }
/*     */   
/*     */   public boolean isOver() {
/* 381 */     return this.clickListener.isOver();
/*     */   }
/*     */   
/*     */   public ClickListener getClickListener() {
/* 385 */     return this.clickListener;
/*     */   }
/*     */   
/*     */   protected void onShow(Actor selectBoxList, boolean below) {
/* 389 */     (selectBoxList.getColor()).a = 0.0F;
/* 390 */     selectBoxList.addAction((Action)Actions.fadeIn(0.3F, Interpolation.fade));
/*     */   }
/*     */   
/*     */   protected void onHide(Actor selectBoxList) {
/* 394 */     (selectBoxList.getColor()).a = 1.0F;
/* 395 */     selectBoxList.addAction((Action)Actions.sequence((Action)Actions.fadeOut(0.15F, Interpolation.fade), (Action)Actions.removeActor()));
/*     */   }
/*     */   
/*     */   static class SelectBoxList<T>
/*     */     extends ScrollPane {
/*     */     private final SelectBox<T> selectBox;
/*     */     int maxListCount;
/* 402 */     private final Vector2 stagePosition = new Vector2();
/*     */     final List<T> list;
/*     */     private InputListener hideListener;
/*     */     private Actor previousScrollFocus;
/*     */     
/*     */     public SelectBoxList(final SelectBox<T> selectBox) {
/* 408 */       super((Actor)null, selectBox.style.scrollStyle);
/* 409 */       this.selectBox = selectBox;
/*     */       
/* 411 */       setOverscroll(false, false);
/* 412 */       setFadeScrollBars(false);
/* 413 */       setScrollingDisabled(true, false);
/*     */       
/* 415 */       this.list = new List<T>(selectBox.style.listStyle) {
/*     */           public String toString(T obj) {
/* 417 */             return selectBox.toString(obj);
/*     */           }
/*     */         };
/* 420 */       this.list.setTouchable(Touchable.disabled);
/* 421 */       this.list.setTypeToSelect(true);
/* 422 */       setActor(this.list);
/*     */       
/* 424 */       this.list.addListener((EventListener)new ClickListener() {
/*     */             public void clicked(InputEvent event, float x, float y) {
/* 426 */               T selected = SelectBox.SelectBoxList.this.list.getSelected();
/*     */               
/* 428 */               if (selected != null) selectBox.selection.items().clear(); 
/* 429 */               selectBox.selection.choose(selected);
/* 430 */               SelectBox.SelectBoxList.this.hide();
/*     */             }
/*     */             
/*     */             public boolean mouseMoved(InputEvent event, float x, float y) {
/* 434 */               int index = SelectBox.SelectBoxList.this.list.getItemIndexAt(y);
/* 435 */               if (index != -1) SelectBox.SelectBoxList.this.list.setSelectedIndex(index); 
/* 436 */               return true;
/*     */             }
/*     */           });
/*     */       
/* 440 */       addListener((EventListener)new InputListener() {
/*     */             public void exit(InputEvent event, float x, float y, int pointer, @Null Actor toActor) {
/* 442 */               if (toActor == null || !SelectBox.SelectBoxList.this.isAscendantOf(toActor)) SelectBox.SelectBoxList.this.list.selection.set(selectBox.getSelected());
/*     */             
/*     */             }
/*     */           });
/* 446 */       this.hideListener = new InputListener() {
/*     */           public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
/* 448 */             Actor target = event.getTarget();
/* 449 */             if (SelectBox.SelectBoxList.this.isAscendantOf(target)) return false; 
/* 450 */             SelectBox.SelectBoxList.this.list.selection.set(selectBox.getSelected());
/* 451 */             SelectBox.SelectBoxList.this.hide();
/* 452 */             return false;
/*     */           }
/*     */           
/*     */           public boolean keyDown(InputEvent event, int keycode) {
/* 456 */             switch (keycode) {
/*     */               case 66:
/*     */               case 160:
/* 459 */                 selectBox.selection.choose(SelectBox.SelectBoxList.this.list.getSelected());
/*     */               
/*     */               case 111:
/* 462 */                 SelectBox.SelectBoxList.this.hide();
/* 463 */                 event.stop();
/* 464 */                 return true;
/*     */             } 
/* 466 */             return false;
/*     */           }
/*     */         };
/*     */     }
/*     */     
/*     */     public void show(Stage stage) {
/* 472 */       if (this.list.isTouchable())
/*     */         return; 
/* 474 */       stage.addActor((Actor)this);
/* 475 */       stage.addCaptureListener((EventListener)this.hideListener);
/* 476 */       stage.addListener((EventListener)this.list.getKeyListener());
/*     */       
/* 478 */       this.selectBox.localToStageCoordinates(this.stagePosition.set(0.0F, 0.0F));
/*     */ 
/*     */       
/* 481 */       float itemHeight = this.list.getItemHeight();
/* 482 */       float height = itemHeight * ((this.maxListCount <= 0) ? this.selectBox.items.size : Math.min(this.maxListCount, this.selectBox.items.size));
/* 483 */       Drawable scrollPaneBackground = (getStyle()).background;
/* 484 */       if (scrollPaneBackground != null) height += scrollPaneBackground.getTopHeight() + scrollPaneBackground.getBottomHeight(); 
/* 485 */       Drawable listBackground = (this.list.getStyle()).background;
/* 486 */       if (listBackground != null) height += listBackground.getTopHeight() + listBackground.getBottomHeight();
/*     */       
/* 488 */       float heightBelow = this.stagePosition.y;
/* 489 */       float heightAbove = stage.getHeight() - heightBelow - this.selectBox.getHeight();
/* 490 */       boolean below = true;
/* 491 */       if (height > heightBelow) {
/* 492 */         if (heightAbove > heightBelow) {
/* 493 */           below = false;
/* 494 */           height = Math.min(height, heightAbove);
/*     */         } else {
/* 496 */           height = heightBelow;
/*     */         } 
/*     */       }
/* 499 */       if (below) {
/* 500 */         setY(this.stagePosition.y - height);
/*     */       } else {
/* 502 */         setY(this.stagePosition.y + this.selectBox.getHeight());
/* 503 */       }  setX(this.stagePosition.x);
/* 504 */       setHeight(height);
/* 505 */       validate();
/* 506 */       float width = Math.max(getPrefWidth(), this.selectBox.getWidth());
/* 507 */       if (getPrefHeight() > height && !this.disableY) width += getScrollBarWidth(); 
/* 508 */       setWidth(width);
/*     */       
/* 510 */       validate();
/* 511 */       scrollTo(0.0F, this.list.getHeight() - this.selectBox.getSelectedIndex() * itemHeight - itemHeight / 2.0F, 0.0F, 0.0F, true, true);
/* 512 */       updateVisualScroll();
/*     */       
/* 514 */       this.previousScrollFocus = null;
/* 515 */       Actor actor = stage.getScrollFocus();
/* 516 */       if (actor != null && !actor.isDescendantOf((Actor)this)) this.previousScrollFocus = actor; 
/* 517 */       stage.setScrollFocus((Actor)this);
/*     */       
/* 519 */       this.list.selection.set(this.selectBox.getSelected());
/* 520 */       this.list.setTouchable(Touchable.enabled);
/* 521 */       clearActions();
/* 522 */       this.selectBox.onShow((Actor)this, below);
/*     */     }
/*     */     
/*     */     public void hide() {
/* 526 */       if (!this.list.isTouchable() || !hasParent())
/* 527 */         return;  this.list.setTouchable(Touchable.disabled);
/*     */       
/* 529 */       Stage stage = getStage();
/* 530 */       if (stage != null) {
/* 531 */         stage.removeCaptureListener((EventListener)this.hideListener);
/* 532 */         stage.removeListener((EventListener)this.list.getKeyListener());
/* 533 */         if (this.previousScrollFocus != null && this.previousScrollFocus.getStage() == null) this.previousScrollFocus = null; 
/* 534 */         Actor actor = stage.getScrollFocus();
/* 535 */         if (actor == null || isAscendantOf(actor)) stage.setScrollFocus(this.previousScrollFocus);
/*     */       
/*     */       } 
/* 538 */       clearActions();
/* 539 */       this.selectBox.onHide((Actor)this);
/*     */     }
/*     */     
/*     */     public void draw(Batch batch, float parentAlpha) {
/* 543 */       this.selectBox.localToStageCoordinates(SelectBox.temp.set(0.0F, 0.0F));
/* 544 */       if (!SelectBox.temp.equals(this.stagePosition)) hide(); 
/* 545 */       super.draw(batch, parentAlpha);
/*     */     }
/*     */     
/*     */     public void act(float delta) {
/* 549 */       super.act(delta);
/* 550 */       toFront();
/*     */     }
/*     */     
/*     */     protected void setStage(Stage stage) {
/* 554 */       Stage oldStage = getStage();
/* 555 */       if (oldStage != null) {
/* 556 */         oldStage.removeCaptureListener((EventListener)this.hideListener);
/* 557 */         oldStage.removeListener((EventListener)this.list.getKeyListener());
/*     */       } 
/* 559 */       super.setStage(stage);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class SelectBoxStyle
/*     */   {
/*     */     public BitmapFont font;
/*     */     
/* 568 */     public Color fontColor = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     
/*     */     @Null
/*     */     public Color overFontColor;
/*     */     
/*     */     @Null
/*     */     public Color disabledFontColor;
/*     */     @Null
/*     */     public Drawable background;
/*     */     public ScrollPane.ScrollPaneStyle scrollStyle;
/*     */     
/*     */     public SelectBoxStyle(BitmapFont font, Color fontColor, @Null Drawable background, ScrollPane.ScrollPaneStyle scrollStyle, List.ListStyle listStyle) {
/* 580 */       this.font = font;
/* 581 */       this.fontColor.set(fontColor);
/* 582 */       this.background = background;
/* 583 */       this.scrollStyle = scrollStyle;
/* 584 */       this.listStyle = listStyle; } public List.ListStyle listStyle; @Null
/*     */     public Drawable backgroundOver; @Null
/*     */     public Drawable backgroundOpen; @Null
/*     */     public Drawable backgroundDisabled; public SelectBoxStyle() {} public SelectBoxStyle(SelectBoxStyle style) {
/* 588 */       this.font = style.font;
/* 589 */       this.fontColor.set(style.fontColor);
/*     */       
/* 591 */       if (style.overFontColor != null) this.overFontColor = new Color(style.overFontColor); 
/* 592 */       if (style.disabledFontColor != null) this.disabledFontColor = new Color(style.disabledFontColor);
/*     */       
/* 594 */       this.background = style.background;
/* 595 */       this.scrollStyle = new ScrollPane.ScrollPaneStyle(style.scrollStyle);
/* 596 */       this.listStyle = new List.ListStyle(style.listStyle);
/*     */       
/* 598 */       this.backgroundOver = style.backgroundOver;
/* 599 */       this.backgroundOpen = style.backgroundOpen;
/* 600 */       this.backgroundDisabled = style.backgroundDisabled;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\SelectBox.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */