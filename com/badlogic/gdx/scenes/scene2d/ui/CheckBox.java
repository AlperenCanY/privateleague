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
/*     */ public class CheckBox
/*     */   extends TextButton
/*     */ {
/*     */   private Image image;
/*     */   private Cell imageCell;
/*     */   private CheckBoxStyle style;
/*     */   
/*     */   public CheckBox(@Null String text, Skin skin) {
/*  35 */     this(text, skin.<CheckBoxStyle>get(CheckBoxStyle.class));
/*     */   }
/*     */   
/*     */   public CheckBox(@Null String text, Skin skin, String styleName) {
/*  39 */     this(text, skin.<CheckBoxStyle>get(styleName, CheckBoxStyle.class));
/*     */   }
/*     */   
/*     */   public CheckBox(@Null String text, CheckBoxStyle style) {
/*  43 */     super(text, style);
/*  44 */     clearChildren();
/*  45 */     Label label = getLabel();
/*  46 */     this.imageCell = add(this.image = new Image(style.checkboxOff, Scaling.none));
/*  47 */     add(label);
/*  48 */     label.setAlignment(8);
/*  49 */     setSize(getPrefWidth(), getPrefHeight());
/*     */   }
/*     */   
/*     */   public void setStyle(Button.ButtonStyle style) {
/*  53 */     if (!(style instanceof CheckBoxStyle)) throw new IllegalArgumentException("style must be a CheckBoxStyle."); 
/*  54 */     this.style = (CheckBoxStyle)style;
/*  55 */     super.setStyle(style);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public CheckBoxStyle getStyle() {
/*  61 */     return this.style;
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/*  65 */     Drawable checkbox = null;
/*  66 */     if (isDisabled())
/*  67 */       if (this.isChecked && this.style.checkboxOnDisabled != null) {
/*  68 */         checkbox = this.style.checkboxOnDisabled;
/*     */       } else {
/*  70 */         checkbox = this.style.checkboxOffDisabled;
/*     */       }  
/*  72 */     if (checkbox == null) {
/*  73 */       boolean over = (isOver() && !isDisabled());
/*  74 */       if (this.isChecked && this.style.checkboxOn != null) {
/*  75 */         checkbox = (over && this.style.checkboxOnOver != null) ? this.style.checkboxOnOver : this.style.checkboxOn;
/*  76 */       } else if (over && this.style.checkboxOver != null) {
/*  77 */         checkbox = this.style.checkboxOver;
/*     */       } else {
/*  79 */         checkbox = this.style.checkboxOff;
/*     */       } 
/*  81 */     }  this.image.setDrawable(checkbox);
/*  82 */     super.draw(batch, parentAlpha);
/*     */   }
/*     */   
/*     */   public Image getImage() {
/*  86 */     return this.image;
/*     */   }
/*     */   
/*     */   public Cell getImageCell() {
/*  90 */     return this.imageCell;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class CheckBoxStyle
/*     */     extends TextButton.TextButtonStyle
/*     */   {
/*     */     public Drawable checkboxOn;
/*     */     public Drawable checkboxOff;
/*     */     @Null
/*     */     public Drawable checkboxOnOver;
/*     */     
/*     */     public CheckBoxStyle(Drawable checkboxOff, Drawable checkboxOn, BitmapFont font, @Null Color fontColor) {
/* 103 */       this.checkboxOff = checkboxOff;
/* 104 */       this.checkboxOn = checkboxOn;
/* 105 */       this.font = font;
/* 106 */       this.fontColor = fontColor; } @Null
/*     */     public Drawable checkboxOver; @Null
/*     */     public Drawable checkboxOnDisabled; @Null
/*     */     public Drawable checkboxOffDisabled; public CheckBoxStyle() {} public CheckBoxStyle(CheckBoxStyle style) {
/* 110 */       super(style);
/* 111 */       this.checkboxOff = style.checkboxOff;
/* 112 */       this.checkboxOn = style.checkboxOn;
/*     */       
/* 114 */       this.checkboxOnOver = style.checkboxOnOver;
/* 115 */       this.checkboxOver = style.checkboxOver;
/* 116 */       this.checkboxOnDisabled = style.checkboxOnDisabled;
/* 117 */       this.checkboxOffDisabled = style.checkboxOffDisabled;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\CheckBox.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */