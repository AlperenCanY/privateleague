/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.Event;
/*     */ import com.badlogic.gdx.scenes.scene2d.EventListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*     */ import com.badlogic.gdx.scenes.scene2d.Stage;
/*     */ import com.badlogic.gdx.scenes.scene2d.Touchable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Disableable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.Pools;
/*     */ import com.badlogic.gdx.utils.SnapshotArray;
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
/*     */ public class Button
/*     */   extends Table
/*     */   implements Disableable
/*     */ {
/*     */   private ButtonStyle style;
/*     */   boolean isChecked;
/*     */   boolean isDisabled;
/*     */   ButtonGroup buttonGroup;
/*     */   private ClickListener clickListener;
/*     */   private boolean programmaticChangeEvents = true;
/*     */   
/*     */   public Button(Skin skin) {
/*  52 */     super(skin);
/*  53 */     initialize();
/*  54 */     setStyle(skin.<ButtonStyle>get(ButtonStyle.class));
/*  55 */     setSize(getPrefWidth(), getPrefHeight());
/*     */   }
/*     */   
/*     */   public Button(Skin skin, String styleName) {
/*  59 */     super(skin);
/*  60 */     initialize();
/*  61 */     setStyle(skin.<ButtonStyle>get(styleName, ButtonStyle.class));
/*  62 */     setSize(getPrefWidth(), getPrefHeight());
/*     */   }
/*     */   
/*     */   public Button(Actor child, Skin skin, String styleName) {
/*  66 */     this(child, skin.<ButtonStyle>get(styleName, ButtonStyle.class));
/*  67 */     setSkin(skin);
/*     */   }
/*     */   
/*     */   public Button(Actor child, ButtonStyle style) {
/*  71 */     initialize();
/*  72 */     add(child);
/*  73 */     setStyle(style);
/*  74 */     setSize(getPrefWidth(), getPrefHeight());
/*     */   }
/*     */   
/*     */   public Button(ButtonStyle style) {
/*  78 */     initialize();
/*  79 */     setStyle(style);
/*  80 */     setSize(getPrefWidth(), getPrefHeight());
/*     */   }
/*     */ 
/*     */   
/*     */   public Button() {
/*  85 */     initialize();
/*     */   }
/*     */   
/*     */   private void initialize() {
/*  89 */     setTouchable(Touchable.enabled);
/*  90 */     addListener((EventListener)(this.clickListener = new ClickListener() {
/*     */           public void clicked(InputEvent event, float x, float y) {
/*  92 */             if (Button.this.isDisabled())
/*  93 */               return;  Button.this.setChecked(!Button.this.isChecked, true);
/*     */           }
/*     */         }));
/*     */   }
/*     */   
/*     */   public Button(@Null Drawable up) {
/*  99 */     this(new ButtonStyle(up, null, null));
/*     */   }
/*     */   
/*     */   public Button(@Null Drawable up, @Null Drawable down) {
/* 103 */     this(new ButtonStyle(up, down, null));
/*     */   }
/*     */   
/*     */   public Button(@Null Drawable up, @Null Drawable down, @Null Drawable checked) {
/* 107 */     this(new ButtonStyle(up, down, checked));
/*     */   }
/*     */   
/*     */   public Button(Actor child, Skin skin) {
/* 111 */     this(child, skin.<ButtonStyle>get(ButtonStyle.class));
/*     */   }
/*     */   
/*     */   public void setChecked(boolean isChecked) {
/* 115 */     setChecked(isChecked, this.programmaticChangeEvents);
/*     */   }
/*     */   
/*     */   void setChecked(boolean isChecked, boolean fireEvent) {
/* 119 */     if (this.isChecked == isChecked)
/* 120 */       return;  if (this.buttonGroup != null && !this.buttonGroup.canCheck(this, isChecked))
/* 121 */       return;  this.isChecked = isChecked;
/*     */     
/* 123 */     if (fireEvent) {
/* 124 */       ChangeListener.ChangeEvent changeEvent = (ChangeListener.ChangeEvent)Pools.obtain(ChangeListener.ChangeEvent.class);
/* 125 */       if (fire((Event)changeEvent)) this.isChecked = !isChecked; 
/* 126 */       Pools.free(changeEvent);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void toggle() {
/* 133 */     setChecked(!this.isChecked);
/*     */   }
/*     */   
/*     */   public boolean isChecked() {
/* 137 */     return this.isChecked;
/*     */   }
/*     */   
/*     */   public boolean isPressed() {
/* 141 */     return this.clickListener.isVisualPressed();
/*     */   }
/*     */   
/*     */   public boolean isOver() {
/* 145 */     return this.clickListener.isOver();
/*     */   }
/*     */   
/*     */   public ClickListener getClickListener() {
/* 149 */     return this.clickListener;
/*     */   }
/*     */   
/*     */   public boolean isDisabled() {
/* 153 */     return this.isDisabled;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDisabled(boolean isDisabled) {
/* 158 */     this.isDisabled = isDisabled;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setProgrammaticChangeEvents(boolean programmaticChangeEvents) {
/* 164 */     this.programmaticChangeEvents = programmaticChangeEvents;
/*     */   }
/*     */   
/*     */   public void setStyle(ButtonStyle style) {
/* 168 */     if (style == null) throw new IllegalArgumentException("style cannot be null."); 
/* 169 */     this.style = style;
/*     */     
/* 171 */     setBackground(getBackgroundDrawable());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ButtonStyle getStyle() {
/* 177 */     return this.style;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public ButtonGroup getButtonGroup() {
/* 182 */     return this.buttonGroup;
/*     */   }
/*     */   
/*     */   @Null
/*     */   protected Drawable getBackgroundDrawable() {
/* 187 */     if (isDisabled() && this.style.disabled != null) return this.style.disabled; 
/* 188 */     if (isPressed()) {
/* 189 */       if (isChecked() && this.style.checkedDown != null) return this.style.checkedDown; 
/* 190 */       if (this.style.down != null) return this.style.down; 
/*     */     } 
/* 192 */     if (isOver()) {
/* 193 */       if (isChecked())
/* 194 */       { if (this.style.checkedOver != null) return this.style.checkedOver;
/*     */          }
/* 196 */       else if (this.style.over != null) { return this.style.over; }
/*     */     
/*     */     }
/* 199 */     boolean focused = hasKeyboardFocus();
/* 200 */     if (isChecked()) {
/* 201 */       if (focused && this.style.checkedFocused != null) return this.style.checkedFocused; 
/* 202 */       if (this.style.checked != null) return this.style.checked; 
/* 203 */       if (isOver() && this.style.over != null) return this.style.over; 
/*     */     } 
/* 205 */     if (focused && this.style.focused != null) return this.style.focused; 
/* 206 */     return this.style.up;
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/* 210 */     validate();
/*     */     
/* 212 */     setBackground(getBackgroundDrawable());
/*     */     
/* 214 */     float offsetX = 0.0F, offsetY = 0.0F;
/* 215 */     if (isPressed() && !isDisabled()) {
/* 216 */       offsetX = this.style.pressedOffsetX;
/* 217 */       offsetY = this.style.pressedOffsetY;
/* 218 */     } else if (isChecked() && !isDisabled()) {
/* 219 */       offsetX = this.style.checkedOffsetX;
/* 220 */       offsetY = this.style.checkedOffsetY;
/*     */     } else {
/* 222 */       offsetX = this.style.unpressedOffsetX;
/* 223 */       offsetY = this.style.unpressedOffsetY;
/*     */     } 
/* 225 */     boolean offset = (offsetX != 0.0F || offsetY != 0.0F);
/*     */     
/* 227 */     SnapshotArray snapshotArray = getChildren();
/* 228 */     if (offset)
/* 229 */       for (int i = 0; i < ((Array)snapshotArray).size; i++) {
/* 230 */         ((Actor)snapshotArray.get(i)).moveBy(offsetX, offsetY);
/*     */       } 
/* 232 */     super.draw(batch, parentAlpha);
/* 233 */     if (offset) {
/* 234 */       for (int i = 0; i < ((Array)snapshotArray).size; i++) {
/* 235 */         ((Actor)snapshotArray.get(i)).moveBy(-offsetX, -offsetY);
/*     */       }
/*     */     }
/* 238 */     Stage stage = getStage();
/* 239 */     if (stage != null && stage.getActionsRequestRendering() && isPressed() != this.clickListener.isPressed())
/* 240 */       Gdx.graphics.requestRendering(); 
/*     */   }
/*     */   
/*     */   public float getPrefWidth() {
/* 244 */     float width = super.getPrefWidth();
/* 245 */     if (this.style.up != null) width = Math.max(width, this.style.up.getMinWidth()); 
/* 246 */     if (this.style.down != null) width = Math.max(width, this.style.down.getMinWidth()); 
/* 247 */     if (this.style.checked != null) width = Math.max(width, this.style.checked.getMinWidth()); 
/* 248 */     return width;
/*     */   }
/*     */   
/*     */   public float getPrefHeight() {
/* 252 */     float height = super.getPrefHeight();
/* 253 */     if (this.style.up != null) height = Math.max(height, this.style.up.getMinHeight()); 
/* 254 */     if (this.style.down != null) height = Math.max(height, this.style.down.getMinHeight()); 
/* 255 */     if (this.style.checked != null) height = Math.max(height, this.style.checked.getMinHeight()); 
/* 256 */     return height;
/*     */   }
/*     */   
/*     */   public float getMinWidth() {
/* 260 */     return getPrefWidth();
/*     */   }
/*     */   
/*     */   public float getMinHeight() {
/* 264 */     return getPrefHeight();
/*     */   }
/*     */   public static class ButtonStyle { @Null
/*     */     public Drawable up; @Null
/*     */     public Drawable down; @Null
/*     */     public Drawable over; @Null
/*     */     public Drawable focused; @Null
/*     */     public Drawable disabled; @Null
/*     */     public Drawable checked; @Null
/*     */     public Drawable checkedOver;
/*     */     @Null
/*     */     public Drawable checkedDown;
/*     */     
/*     */     public ButtonStyle(@Null Drawable up, @Null Drawable down, @Null Drawable checked) {
/* 278 */       this.up = up;
/* 279 */       this.down = down;
/* 280 */       this.checked = checked;
/*     */     } @Null
/*     */     public Drawable checkedFocused; public float pressedOffsetX; public float pressedOffsetY; public float unpressedOffsetX; public float unpressedOffsetY; public float checkedOffsetX; public float checkedOffsetY; public ButtonStyle() {}
/*     */     public ButtonStyle(ButtonStyle style) {
/* 284 */       this.up = style.up;
/* 285 */       this.down = style.down;
/* 286 */       this.over = style.over;
/* 287 */       this.focused = style.focused;
/* 288 */       this.disabled = style.disabled;
/*     */       
/* 290 */       this.checked = style.checked;
/* 291 */       this.checkedOver = style.checkedOver;
/* 292 */       this.checkedDown = style.checkedDown;
/* 293 */       this.checkedFocused = style.checkedFocused;
/*     */       
/* 295 */       this.pressedOffsetX = style.pressedOffsetX;
/* 296 */       this.pressedOffsetY = style.pressedOffsetY;
/* 297 */       this.unpressedOffsetX = style.unpressedOffsetX;
/* 298 */       this.unpressedOffsetY = style.unpressedOffsetY;
/* 299 */       this.checkedOffsetX = style.checkedOffsetX;
/* 300 */       this.checkedOffsetY = style.checkedOffsetY;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\Button.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */