/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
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
/*     */ public class TextButton
/*     */   extends Button
/*     */ {
/*     */   private Label label;
/*     */   private TextButtonStyle style;
/*     */   
/*     */   public TextButton(@Null String text, Skin skin) {
/*  34 */     this(text, skin.<TextButtonStyle>get(TextButtonStyle.class));
/*  35 */     setSkin(skin);
/*     */   }
/*     */   
/*     */   public TextButton(@Null String text, Skin skin, String styleName) {
/*  39 */     this(text, skin.<TextButtonStyle>get(styleName, TextButtonStyle.class));
/*  40 */     setSkin(skin);
/*     */   }
/*     */ 
/*     */   
/*     */   public TextButton(@Null String text, TextButtonStyle style) {
/*  45 */     setStyle(style);
/*  46 */     this.label = new Label(text, new Label.LabelStyle(style.font, style.fontColor));
/*  47 */     this.label.setAlignment(1);
/*  48 */     add(this.label).expand().fill();
/*  49 */     setSize(getPrefWidth(), getPrefHeight());
/*     */   }
/*     */   
/*     */   public void setStyle(Button.ButtonStyle style) {
/*  53 */     if (style == null) throw new NullPointerException("style cannot be null"); 
/*  54 */     if (!(style instanceof TextButtonStyle)) throw new IllegalArgumentException("style must be a TextButtonStyle."); 
/*  55 */     this.style = (TextButtonStyle)style;
/*  56 */     super.setStyle(style);
/*     */     
/*  58 */     if (this.label != null) {
/*  59 */       TextButtonStyle textButtonStyle = (TextButtonStyle)style;
/*  60 */       Label.LabelStyle labelStyle = this.label.getStyle();
/*  61 */       labelStyle.font = textButtonStyle.font;
/*  62 */       labelStyle.fontColor = textButtonStyle.fontColor;
/*  63 */       this.label.setStyle(labelStyle);
/*     */     } 
/*     */   }
/*     */   
/*     */   public TextButtonStyle getStyle() {
/*  68 */     return this.style;
/*     */   }
/*     */   
/*     */   @Null
/*     */   protected Color getFontColor() {
/*  73 */     if (isDisabled() && this.style.disabledFontColor != null) return this.style.disabledFontColor; 
/*  74 */     if (isPressed()) {
/*  75 */       if (isChecked() && this.style.checkedDownFontColor != null) return this.style.checkedDownFontColor; 
/*  76 */       if (this.style.downFontColor != null) return this.style.downFontColor; 
/*     */     } 
/*  78 */     if (isOver()) {
/*  79 */       if (isChecked())
/*  80 */       { if (this.style.checkedOverFontColor != null) return this.style.checkedOverFontColor;
/*     */          }
/*  82 */       else if (this.style.overFontColor != null) { return this.style.overFontColor; }
/*     */     
/*     */     }
/*  85 */     boolean focused = hasKeyboardFocus();
/*  86 */     if (isChecked()) {
/*  87 */       if (focused && this.style.checkedFocusedFontColor != null) return this.style.checkedFocusedFontColor; 
/*  88 */       if (this.style.checkedFontColor != null) return this.style.checkedFontColor; 
/*  89 */       if (isOver() && this.style.overFontColor != null) return this.style.overFontColor; 
/*     */     } 
/*  91 */     if (focused && this.style.focusedFontColor != null) return this.style.focusedFontColor; 
/*  92 */     return this.style.fontColor;
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/*  96 */     (this.label.getStyle()).fontColor = getFontColor();
/*  97 */     super.draw(batch, parentAlpha);
/*     */   }
/*     */   
/*     */   public void setLabel(Label label) {
/* 101 */     if (label == null) throw new IllegalArgumentException("label cannot be null."); 
/* 102 */     getLabelCell().setActor(label);
/* 103 */     this.label = label;
/*     */   }
/*     */   
/*     */   public Label getLabel() {
/* 107 */     return this.label;
/*     */   }
/*     */   
/*     */   public Cell<Label> getLabelCell() {
/* 111 */     return getCell(this.label);
/*     */   }
/*     */   
/*     */   public void setText(@Null String text) {
/* 115 */     this.label.setText(text);
/*     */   }
/*     */   
/*     */   public CharSequence getText() {
/* 119 */     return (CharSequence)this.label.getText();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 123 */     String name = getName();
/* 124 */     if (name != null) return name; 
/* 125 */     String className = getClass().getName();
/* 126 */     int dotIndex = className.lastIndexOf('.');
/* 127 */     if (dotIndex != -1) className = className.substring(dotIndex + 1); 
/* 128 */     return ((className.indexOf('$') != -1) ? "TextButton " : "") + className + ": " + this.label.getText();
/*     */   }
/*     */   
/*     */   public static class TextButtonStyle extends Button.ButtonStyle {
/*     */     public BitmapFont font;
/*     */     @Null
/*     */     public Color fontColor;
/*     */     @Null
/*     */     public Color downFontColor;
/*     */     @Null
/*     */     public Color overFontColor;
/*     */     @Null
/*     */     public Color focusedFontColor;
/*     */     
/* 142 */     public TextButtonStyle(@Null Drawable up, @Null Drawable down, @Null Drawable checked, @Null BitmapFont font) { super(up, down, checked);
/* 143 */       this.font = font; } @Null public Color disabledFontColor; @Null
/*     */     public Color checkedFontColor; @Null
/*     */     public Color checkedDownFontColor; @Null
/*     */     public Color checkedOverFontColor; @Null
/* 147 */     public Color checkedFocusedFontColor; public TextButtonStyle() {} public TextButtonStyle(TextButtonStyle style) { super(style);
/* 148 */       this.font = style.font;
/*     */       
/* 150 */       if (style.fontColor != null) this.fontColor = new Color(style.fontColor); 
/* 151 */       if (style.downFontColor != null) this.downFontColor = new Color(style.downFontColor); 
/* 152 */       if (style.overFontColor != null) this.overFontColor = new Color(style.overFontColor); 
/* 153 */       if (style.focusedFontColor != null) this.focusedFontColor = new Color(style.focusedFontColor); 
/* 154 */       if (style.disabledFontColor != null) this.disabledFontColor = new Color(style.disabledFontColor);
/*     */       
/* 156 */       if (style.checkedFontColor != null) this.checkedFontColor = new Color(style.checkedFontColor); 
/* 157 */       if (style.checkedDownFontColor != null) this.checkedDownFontColor = new Color(style.checkedDownFontColor); 
/* 158 */       if (style.checkedOverFontColor != null) this.checkedOverFontColor = new Color(style.checkedOverFontColor); 
/* 159 */       if (style.checkedFocusedFontColor != null) this.checkedFocusedFontColor = new Color(style.checkedFocusedFontColor);  }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\TextButton.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */