/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.GlyphLayout;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.EventListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.ArraySelection;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Cullable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.UIUtils;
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
/*     */ public class List<T>
/*     */   extends Widget
/*     */   implements Cullable
/*     */ {
/*     */   ListStyle style;
/*  49 */   final Array<T> items = new Array();
/*  50 */   ArraySelection<T> selection = new ArraySelection(this.items); private Rectangle cullingArea;
/*     */   private float prefWidth;
/*     */   private float prefHeight;
/*     */   float itemHeight;
/*  54 */   private int alignment = 8;
/*  55 */   int pressedIndex = -1; int overIndex = -1;
/*     */   private InputListener keyListener;
/*     */   boolean typeToSelect;
/*     */   
/*     */   public List(Skin skin) {
/*  60 */     this(skin.<ListStyle>get(ListStyle.class));
/*     */   }
/*     */   
/*     */   public List(Skin skin, String styleName) {
/*  64 */     this(skin.<ListStyle>get(styleName, ListStyle.class));
/*     */   }
/*     */   
/*     */   public List(ListStyle style) {
/*  68 */     this.selection.setActor(this);
/*  69 */     this.selection.setRequired(true);
/*     */     
/*  71 */     setStyle(style);
/*  72 */     setSize(getPrefWidth(), getPrefHeight());
/*     */     
/*  74 */     addListener((EventListener)(this.keyListener = new InputListener() { long typeTimeout;
/*     */           String prefix;
/*     */           
/*     */           public boolean keyDown(InputEvent event, int keycode) {
/*     */             int index;
/*  79 */             if (List.this.items.isEmpty()) return false;
/*     */             
/*  81 */             switch (keycode) {
/*     */               case 29:
/*  83 */                 if (UIUtils.ctrl() && List.this.selection.getMultiple()) {
/*  84 */                   List.this.selection.clear();
/*  85 */                   List.this.selection.addAll(List.this.items);
/*  86 */                   return true;
/*     */                 } 
/*     */                 break;
/*     */               case 3:
/*  90 */                 List.this.setSelectedIndex(0);
/*  91 */                 return true;
/*     */               case 123:
/*  93 */                 List.this.setSelectedIndex(List.this.items.size - 1);
/*  94 */                 return true;
/*     */               case 20:
/*  96 */                 index = List.this.items.indexOf(List.this.getSelected(), false) + 1;
/*  97 */                 if (index >= List.this.items.size) index = 0; 
/*  98 */                 List.this.setSelectedIndex(index);
/*  99 */                 return true;
/*     */               case 19:
/* 101 */                 index = List.this.items.indexOf(List.this.getSelected(), false) - 1;
/* 102 */                 if (index < 0) index = List.this.items.size - 1; 
/* 103 */                 List.this.setSelectedIndex(index);
/* 104 */                 return true;
/*     */               case 111:
/* 106 */                 if (List.this.getStage() != null) List.this.getStage().setKeyboardFocus(null); 
/* 107 */                 return true;
/*     */             } 
/* 109 */             return false;
/*     */           }
/*     */           
/*     */           public boolean keyTyped(InputEvent event, char character) {
/* 113 */             if (!List.this.typeToSelect) return false; 
/* 114 */             long time = System.currentTimeMillis();
/* 115 */             if (time > this.typeTimeout) this.prefix = ""; 
/* 116 */             this.typeTimeout = time + 300L;
/* 117 */             this.prefix += Character.toLowerCase(character);
/* 118 */             for (int i = 0, n = List.this.items.size; i < n; i++) {
/* 119 */               if (List.this.toString(List.this.items.get(i)).toLowerCase().startsWith(this.prefix)) {
/* 120 */                 List.this.setSelectedIndex(i);
/*     */                 break;
/*     */               } 
/*     */             } 
/* 124 */             return false;
/*     */           } }
/*     */         ));
/*     */     
/* 128 */     addListener((EventListener)new InputListener() {
/*     */           public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
/* 130 */             if (pointer != 0 || button != 0) return true; 
/* 131 */             if (List.this.selection.isDisabled()) return true; 
/* 132 */             if (List.this.getStage() != null) List.this.getStage().setKeyboardFocus(List.this); 
/* 133 */             if (List.this.items.size == 0) return true; 
/* 134 */             int index = List.this.getItemIndexAt(y);
/* 135 */             if (index == -1) return true; 
/* 136 */             List.this.selection.choose(List.this.items.get(index));
/* 137 */             List.this.pressedIndex = index;
/* 138 */             return true;
/*     */           }
/*     */           
/*     */           public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
/* 142 */             if (pointer != 0 || button != 0)
/* 143 */               return;  List.this.pressedIndex = -1;
/*     */           }
/*     */           
/*     */           public void touchDragged(InputEvent event, float x, float y, int pointer) {
/* 147 */             List.this.overIndex = List.this.getItemIndexAt(y);
/*     */           }
/*     */           
/*     */           public boolean mouseMoved(InputEvent event, float x, float y) {
/* 151 */             List.this.overIndex = List.this.getItemIndexAt(y);
/* 152 */             return false;
/*     */           }
/*     */           
/*     */           public void exit(InputEvent event, float x, float y, int pointer, Actor toActor) {
/* 156 */             if (pointer == 0) List.this.pressedIndex = -1; 
/* 157 */             if (pointer == -1) List.this.overIndex = -1; 
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public void setStyle(ListStyle style) {
/* 163 */     if (style == null) throw new IllegalArgumentException("style cannot be null."); 
/* 164 */     this.style = style;
/* 165 */     invalidateHierarchy();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ListStyle getStyle() {
/* 171 */     return this.style;
/*     */   }
/*     */   
/*     */   public void layout() {
/* 175 */     BitmapFont font = this.style.font;
/* 176 */     Drawable selectedDrawable = this.style.selection;
/*     */     
/* 178 */     this.itemHeight = font.getCapHeight() - font.getDescent() * 2.0F;
/* 179 */     this.itemHeight += selectedDrawable.getTopHeight() + selectedDrawable.getBottomHeight();
/*     */     
/* 181 */     this.prefWidth = 0.0F;
/* 182 */     Pool<GlyphLayout> layoutPool = Pools.get(GlyphLayout.class);
/* 183 */     GlyphLayout layout = (GlyphLayout)layoutPool.obtain();
/* 184 */     for (int i = 0; i < this.items.size; i++) {
/* 185 */       layout.setText(font, toString((T)this.items.get(i)));
/* 186 */       this.prefWidth = Math.max(layout.width, this.prefWidth);
/*     */     } 
/* 188 */     layoutPool.free(layout);
/* 189 */     this.prefWidth += selectedDrawable.getLeftWidth() + selectedDrawable.getRightWidth();
/* 190 */     this.prefHeight = this.items.size * this.itemHeight;
/*     */     
/* 192 */     Drawable background = this.style.background;
/* 193 */     if (background != null) {
/* 194 */       this.prefWidth = Math.max(this.prefWidth + background.getLeftWidth() + background.getRightWidth(), background.getMinWidth());
/* 195 */       this.prefHeight = Math.max(this.prefHeight + background.getTopHeight() + background.getBottomHeight(), background.getMinHeight());
/*     */     } 
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/* 200 */     validate();
/*     */     
/* 202 */     drawBackground(batch, parentAlpha);
/*     */     
/* 204 */     BitmapFont font = this.style.font;
/* 205 */     Drawable selectedDrawable = this.style.selection;
/* 206 */     Color fontColorSelected = this.style.fontColorSelected;
/* 207 */     Color fontColorUnselected = this.style.fontColorUnselected;
/*     */     
/* 209 */     Color color = getColor();
/* 210 */     batch.setColor(color.r, color.g, color.b, color.a * parentAlpha);
/*     */     
/* 212 */     float x = getX(), y = getY(), width = getWidth(), height = getHeight();
/* 213 */     float itemY = height;
/*     */     
/* 215 */     Drawable background = this.style.background;
/* 216 */     if (background != null) {
/* 217 */       float leftWidth = background.getLeftWidth();
/* 218 */       x += leftWidth;
/* 219 */       itemY -= background.getTopHeight();
/* 220 */       width -= leftWidth + background.getRightWidth();
/*     */     } 
/*     */     
/* 223 */     float textOffsetX = selectedDrawable.getLeftWidth(), textWidth = width - textOffsetX - selectedDrawable.getRightWidth();
/* 224 */     float textOffsetY = selectedDrawable.getTopHeight() - font.getDescent();
/*     */     
/* 226 */     font.setColor(fontColorUnselected.r, fontColorUnselected.g, fontColorUnselected.b, fontColorUnselected.a * parentAlpha);
/* 227 */     for (int i = 0; i < this.items.size; i++) {
/* 228 */       if (this.cullingArea == null || (itemY - this.itemHeight <= this.cullingArea.y + this.cullingArea.height && itemY >= this.cullingArea.y)) {
/* 229 */         T item = (T)this.items.get(i);
/* 230 */         boolean selected = this.selection.contains(item);
/* 231 */         Drawable drawable = null;
/* 232 */         if (this.pressedIndex == i && this.style.down != null) {
/* 233 */           drawable = this.style.down;
/* 234 */         } else if (selected) {
/* 235 */           drawable = selectedDrawable;
/* 236 */           font.setColor(fontColorSelected.r, fontColorSelected.g, fontColorSelected.b, fontColorSelected.a * parentAlpha);
/* 237 */         } else if (this.overIndex == i && this.style.over != null) {
/* 238 */           drawable = this.style.over;
/* 239 */         }  if (drawable != null) drawable.draw(batch, x, y + itemY - this.itemHeight, width, this.itemHeight); 
/* 240 */         drawItem(batch, font, i, item, x + textOffsetX, y + itemY - textOffsetY, textWidth);
/* 241 */         if (selected) {
/* 242 */           font.setColor(fontColorUnselected.r, fontColorUnselected.g, fontColorUnselected.b, fontColorUnselected.a * parentAlpha);
/*     */         }
/*     */       }
/* 245 */       else if (itemY < this.cullingArea.y) {
/*     */         break;
/*     */       } 
/* 248 */       itemY -= this.itemHeight;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawBackground(Batch batch, float parentAlpha) {
/* 254 */     if (this.style.background != null) {
/* 255 */       Color color = getColor();
/* 256 */       batch.setColor(color.r, color.g, color.b, color.a * parentAlpha);
/* 257 */       this.style.background.draw(batch, getX(), getY(), getWidth(), getHeight());
/*     */     } 
/*     */   }
/*     */   
/*     */   protected GlyphLayout drawItem(Batch batch, BitmapFont font, int index, T item, float x, float y, float width) {
/* 262 */     String string = toString(item);
/* 263 */     return font.draw(batch, string, x, y, 0, string.length(), width, this.alignment, false, "...");
/*     */   }
/*     */   
/*     */   public ArraySelection<T> getSelection() {
/* 267 */     return this.selection;
/*     */   }
/*     */   
/*     */   public void setSelection(ArraySelection<T> selection) {
/* 271 */     this.selection = selection;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public T getSelected() {
/* 276 */     return (T)this.selection.first();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSelected(@Null T item) {
/* 282 */     if (this.items.contains(item, false)) {
/* 283 */       this.selection.set(item);
/* 284 */     } else if (this.selection.getRequired() && this.items.size > 0) {
/* 285 */       this.selection.set(this.items.first());
/*     */     } else {
/* 287 */       this.selection.clear();
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getSelectedIndex() {
/* 292 */     OrderedSet orderedSet = this.selection.items();
/* 293 */     return (((ObjectSet)orderedSet).size == 0) ? -1 : this.items.indexOf(orderedSet.first(), false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSelectedIndex(int index) {
/* 299 */     if (index < -1 || index >= this.items.size)
/* 300 */       throw new IllegalArgumentException("index must be >= -1 and < " + this.items.size + ": " + index); 
/* 301 */     if (index == -1) {
/* 302 */       this.selection.clear();
/*     */     } else {
/* 304 */       this.selection.set(this.items.get(index));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public T getOverItem() {
/* 310 */     return (this.overIndex == -1) ? null : (T)this.items.get(this.overIndex);
/*     */   }
/*     */ 
/*     */   
/*     */   public T getPressedItem() {
/* 315 */     return (this.pressedIndex == -1) ? null : (T)this.items.get(this.pressedIndex);
/*     */   }
/*     */   
/*     */   @Null
/*     */   public T getItemAt(float y) {
/* 320 */     int index = getItemIndexAt(y);
/* 321 */     if (index == -1) return null; 
/* 322 */     return (T)this.items.get(index);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getItemIndexAt(float y) {
/* 327 */     float height = getHeight();
/* 328 */     Drawable background = this.style.background;
/* 329 */     if (background != null) {
/* 330 */       height -= background.getTopHeight() + background.getBottomHeight();
/* 331 */       y -= background.getBottomHeight();
/*     */     } 
/* 333 */     int index = (int)((height - y) / this.itemHeight);
/* 334 */     if (index < 0 || index >= this.items.size) return -1; 
/* 335 */     return index;
/*     */   }
/*     */   
/*     */   public void setItems(T... newItems) {
/* 339 */     if (newItems == null) throw new IllegalArgumentException("newItems cannot be null."); 
/* 340 */     float oldPrefWidth = getPrefWidth(), oldPrefHeight = getPrefHeight();
/*     */     
/* 342 */     this.items.clear();
/* 343 */     this.items.addAll((Object[])newItems);
/* 344 */     this.overIndex = -1;
/* 345 */     this.pressedIndex = -1;
/* 346 */     this.selection.validate();
/*     */     
/* 348 */     invalidate();
/* 349 */     if (oldPrefWidth != getPrefWidth() || oldPrefHeight != getPrefHeight()) invalidateHierarchy();
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setItems(Array<T> newItems) {
/* 356 */     if (newItems == null) throw new IllegalArgumentException("newItems cannot be null."); 
/* 357 */     float oldPrefWidth = getPrefWidth(), oldPrefHeight = getPrefHeight();
/*     */     
/* 359 */     if (newItems != this.items) {
/* 360 */       this.items.clear();
/* 361 */       this.items.addAll(newItems);
/*     */     } 
/* 363 */     this.overIndex = -1;
/* 364 */     this.pressedIndex = -1;
/* 365 */     this.selection.validate();
/*     */     
/* 367 */     invalidate();
/* 368 */     if (oldPrefWidth != getPrefWidth() || oldPrefHeight != getPrefHeight()) invalidateHierarchy(); 
/*     */   }
/*     */   
/*     */   public void clearItems() {
/* 372 */     if (this.items.size == 0)
/* 373 */       return;  this.items.clear();
/* 374 */     this.overIndex = -1;
/* 375 */     this.pressedIndex = -1;
/* 376 */     this.selection.clear();
/* 377 */     invalidateHierarchy();
/*     */   }
/*     */ 
/*     */   
/*     */   public Array<T> getItems() {
/* 382 */     return this.items;
/*     */   }
/*     */   
/*     */   public float getItemHeight() {
/* 386 */     return this.itemHeight;
/*     */   }
/*     */   
/*     */   public float getPrefWidth() {
/* 390 */     validate();
/* 391 */     return this.prefWidth;
/*     */   }
/*     */   
/*     */   public float getPrefHeight() {
/* 395 */     validate();
/* 396 */     return this.prefHeight;
/*     */   }
/*     */   
/*     */   public String toString(T object) {
/* 400 */     return object.toString();
/*     */   }
/*     */   
/*     */   public void setCullingArea(@Null Rectangle cullingArea) {
/* 404 */     this.cullingArea = cullingArea;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Rectangle getCullingArea() {
/* 410 */     return this.cullingArea;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAlignment(int alignment) {
/* 416 */     this.alignment = alignment;
/*     */   }
/*     */   
/*     */   public void setTypeToSelect(boolean typeToSelect) {
/* 420 */     this.typeToSelect = typeToSelect;
/*     */   }
/*     */   
/*     */   public InputListener getKeyListener() {
/* 424 */     return this.keyListener;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class ListStyle
/*     */   {
/*     */     public BitmapFont font;
/*     */     
/* 432 */     public Color fontColorSelected = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/* 433 */     public Color fontColorUnselected = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*     */     
/*     */     public Drawable selection;
/*     */     
/*     */     @Null
/*     */     public Drawable down;
/*     */     
/*     */     public ListStyle(BitmapFont font, Color fontColorSelected, Color fontColorUnselected, Drawable selection) {
/* 441 */       this.font = font;
/* 442 */       this.fontColorSelected.set(fontColorSelected);
/* 443 */       this.fontColorUnselected.set(fontColorUnselected);
/* 444 */       this.selection = selection;
/*     */     } @Null
/*     */     public Drawable over; @Null
/*     */     public Drawable background; public ListStyle() {} public ListStyle(ListStyle style) {
/* 448 */       this.font = style.font;
/* 449 */       this.fontColorSelected.set(style.fontColorSelected);
/* 450 */       this.fontColorUnselected.set(style.fontColorUnselected);
/* 451 */       this.selection = style.selection;
/*     */       
/* 453 */       this.down = style.down;
/* 454 */       this.over = style.over;
/* 455 */       this.background = style.background;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\List.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */