/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.Scaling;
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
/*     */ public class ImageTextButton
/*     */   extends Button
/*     */ {
/*     */   private final Image image;
/*     */   private Label label;
/*     */   private ImageTextButtonStyle style;
/*     */   
/*     */   public ImageTextButton(@Null String text, Skin skin) {
/*  40 */     this(text, skin.<ImageTextButtonStyle>get(ImageTextButtonStyle.class));
/*  41 */     setSkin(skin);
/*     */   }
/*     */   
/*     */   public ImageTextButton(@Null String text, Skin skin, String styleName) {
/*  45 */     this(text, skin.<ImageTextButtonStyle>get(styleName, ImageTextButtonStyle.class));
/*  46 */     setSkin(skin);
/*     */   }
/*     */   
/*     */   public ImageTextButton(@Null String text, ImageTextButtonStyle style) {
/*  50 */     super(style);
/*  51 */     this.style = style;
/*     */     
/*  53 */     defaults().space(3.0F);
/*     */     
/*  55 */     this.image = new Image();
/*  56 */     this.image.setScaling(Scaling.fit);
/*     */     
/*  58 */     this.label = new Label(text, new Label.LabelStyle(style.font, style.fontColor));
/*  59 */     this.label.setAlignment(1);
/*     */     
/*  61 */     add(this.image);
/*  62 */     add(this.label);
/*     */     
/*  64 */     setStyle(style);
/*     */     
/*  66 */     setSize(getPrefWidth(), getPrefHeight());
/*     */   }
/*     */   
/*     */   public void setStyle(Button.ButtonStyle style) {
/*  70 */     if (!(style instanceof ImageTextButtonStyle)) throw new IllegalArgumentException("style must be a ImageTextButtonStyle."); 
/*  71 */     this.style = (ImageTextButtonStyle)style;
/*  72 */     super.setStyle(style);
/*     */     
/*  74 */     if (this.image != null) updateImage();
/*     */     
/*  76 */     if (this.label != null) {
/*  77 */       ImageTextButtonStyle textButtonStyle = (ImageTextButtonStyle)style;
/*  78 */       Label.LabelStyle labelStyle = this.label.getStyle();
/*  79 */       labelStyle.font = textButtonStyle.font;
/*  80 */       labelStyle.fontColor = getFontColor();
/*  81 */       this.label.setStyle(labelStyle);
/*     */     } 
/*     */   }
/*     */   
/*     */   public ImageTextButtonStyle getStyle() {
/*  86 */     return this.style;
/*     */   }
/*     */   
/*     */   @Null
/*     */   protected Drawable getImageDrawable() {
/*  91 */     if (isDisabled() && this.style.imageDisabled != null) return this.style.imageDisabled; 
/*  92 */     if (isPressed()) {
/*  93 */       if (isChecked() && this.style.imageCheckedDown != null) return this.style.imageCheckedDown; 
/*  94 */       if (this.style.imageDown != null) return this.style.imageDown; 
/*     */     } 
/*  96 */     if (isOver()) {
/*  97 */       if (isChecked())
/*  98 */       { if (this.style.imageCheckedOver != null) return this.style.imageCheckedOver;
/*     */          }
/* 100 */       else if (this.style.imageOver != null) { return this.style.imageOver; }
/*     */     
/*     */     }
/* 103 */     if (isChecked()) {
/* 104 */       if (this.style.imageChecked != null) return this.style.imageChecked; 
/* 105 */       if (isOver() && this.style.imageOver != null) return this.style.imageOver; 
/*     */     } 
/* 107 */     return this.style.imageUp;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void updateImage() {
/* 113 */     this.image.setDrawable(getImageDrawable());
/*     */   }
/*     */   
/*     */   @Null
/*     */   protected Color getFontColor() {
/* 118 */     if (isDisabled() && this.style.disabledFontColor != null) return this.style.disabledFontColor; 
/* 119 */     if (isPressed()) {
/* 120 */       if (isChecked() && this.style.checkedDownFontColor != null) return this.style.checkedDownFontColor; 
/* 121 */       if (this.style.downFontColor != null) return this.style.downFontColor; 
/*     */     } 
/* 123 */     if (isOver()) {
/* 124 */       if (isChecked())
/* 125 */       { if (this.style.checkedOverFontColor != null) return this.style.checkedOverFontColor;
/*     */          }
/* 127 */       else if (this.style.overFontColor != null) { return this.style.overFontColor; }
/*     */     
/*     */     }
/* 130 */     boolean focused = hasKeyboardFocus();
/* 131 */     if (isChecked()) {
/* 132 */       if (focused && this.style.checkedFocusedFontColor != null) return this.style.checkedFocusedFontColor; 
/* 133 */       if (this.style.checkedFontColor != null) return this.style.checkedFontColor; 
/* 134 */       if (isOver() && this.style.overFontColor != null) return this.style.overFontColor; 
/*     */     } 
/* 136 */     if (focused && this.style.focusedFontColor != null) return this.style.focusedFontColor; 
/* 137 */     return this.style.fontColor;
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/* 141 */     updateImage();
/* 142 */     (this.label.getStyle()).fontColor = getFontColor();
/* 143 */     super.draw(batch, parentAlpha);
/*     */   }
/*     */   
/*     */   public Image getImage() {
/* 147 */     return this.image;
/*     */   }
/*     */   
/*     */   public Cell getImageCell() {
/* 151 */     return getCell(this.image);
/*     */   }
/*     */   
/*     */   public void setLabel(Label label) {
/* 155 */     getLabelCell().setActor(label);
/* 156 */     this.label = label;
/*     */   }
/*     */   
/*     */   public Label getLabel() {
/* 160 */     return this.label;
/*     */   }
/*     */   
/*     */   public Cell getLabelCell() {
/* 164 */     return getCell(this.label);
/*     */   }
/*     */   
/*     */   public void setText(CharSequence text) {
/* 168 */     this.label.setText(text);
/*     */   }
/*     */   
/*     */   public CharSequence getText() {
/* 172 */     return (CharSequence)this.label.getText();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 176 */     String name = getName();
/* 177 */     if (name != null) return name; 
/* 178 */     String className = getClass().getName();
/* 179 */     int dotIndex = className.lastIndexOf('.');
/* 180 */     if (dotIndex != -1) className = className.substring(dotIndex + 1); 
/* 181 */     return ((className.indexOf('$') != -1) ? "ImageTextButton " : "") + className + ": " + this.image.getDrawable() + " " + this.label
/* 182 */       .getText();
/*     */   }
/*     */   
/*     */   public static class ImageTextButtonStyle extends TextButton.TextButtonStyle {
/*     */     @Null
/*     */     public Drawable imageUp;
/*     */     @Null
/*     */     public Drawable imageDown;
/*     */     @Null
/*     */     public Drawable imageOver;
/*     */     @Null
/*     */     public Drawable imageDisabled;
/*     */     
/* 195 */     public ImageTextButtonStyle(@Null Drawable up, @Null Drawable down, @Null Drawable checked, BitmapFont font) { super(up, down, checked, font); } @Null
/*     */     public Drawable imageChecked; @Null
/*     */     public Drawable imageCheckedDown; @Null
/*     */     public Drawable imageCheckedOver; public ImageTextButtonStyle() {} public ImageTextButtonStyle(ImageTextButtonStyle style) {
/* 199 */       super(style);
/* 200 */       this.imageUp = style.imageUp;
/* 201 */       this.imageDown = style.imageDown;
/* 202 */       this.imageOver = style.imageOver;
/* 203 */       this.imageDisabled = style.imageDisabled;
/*     */       
/* 205 */       this.imageChecked = style.imageChecked;
/* 206 */       this.imageCheckedDown = style.imageCheckedDown;
/* 207 */       this.imageCheckedOver = style.imageCheckedOver;
/*     */     }
/*     */     
/*     */     public ImageTextButtonStyle(TextButton.TextButtonStyle style) {
/* 211 */       super(style);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\ImageTextButton.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */