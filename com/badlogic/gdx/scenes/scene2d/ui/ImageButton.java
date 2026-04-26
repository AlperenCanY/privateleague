/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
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
/*     */ public class ImageButton
/*     */   extends Button
/*     */ {
/*     */   private final Image image;
/*     */   private ImageButtonStyle style;
/*     */   
/*     */   public ImageButton(Skin skin) {
/*  34 */     this(skin.<ImageButtonStyle>get(ImageButtonStyle.class));
/*  35 */     setSkin(skin);
/*     */   }
/*     */   
/*     */   public ImageButton(Skin skin, String styleName) {
/*  39 */     this(skin.<ImageButtonStyle>get(styleName, ImageButtonStyle.class));
/*  40 */     setSkin(skin);
/*     */   }
/*     */   
/*     */   public ImageButton(ImageButtonStyle style) {
/*  44 */     super(style);
/*  45 */     this.image = new Image();
/*  46 */     this.image.setScaling(Scaling.fit);
/*  47 */     add(this.image);
/*  48 */     setStyle(style);
/*  49 */     setSize(getPrefWidth(), getPrefHeight());
/*     */   }
/*     */   
/*     */   public ImageButton(@Null Drawable imageUp) {
/*  53 */     this(new ImageButtonStyle(null, null, null, imageUp, null, null));
/*     */   }
/*     */   
/*     */   public ImageButton(@Null Drawable imageUp, @Null Drawable imageDown) {
/*  57 */     this(new ImageButtonStyle(null, null, null, imageUp, imageDown, null));
/*     */   }
/*     */   
/*     */   public ImageButton(@Null Drawable imageUp, @Null Drawable imageDown, @Null Drawable imageChecked) {
/*  61 */     this(new ImageButtonStyle(null, null, null, imageUp, imageDown, imageChecked));
/*     */   }
/*     */   
/*     */   public void setStyle(Button.ButtonStyle style) {
/*  65 */     if (!(style instanceof ImageButtonStyle)) throw new IllegalArgumentException("style must be an ImageButtonStyle."); 
/*  66 */     this.style = (ImageButtonStyle)style;
/*  67 */     super.setStyle(style);
/*     */     
/*  69 */     if (this.image != null) updateImage(); 
/*     */   }
/*     */   
/*     */   public ImageButtonStyle getStyle() {
/*  73 */     return this.style;
/*     */   }
/*     */   
/*     */   @Null
/*     */   protected Drawable getImageDrawable() {
/*  78 */     if (isDisabled() && this.style.imageDisabled != null) return this.style.imageDisabled; 
/*  79 */     if (isPressed()) {
/*  80 */       if (isChecked() && this.style.imageCheckedDown != null) return this.style.imageCheckedDown; 
/*  81 */       if (this.style.imageDown != null) return this.style.imageDown; 
/*     */     } 
/*  83 */     if (isOver()) {
/*  84 */       if (isChecked())
/*  85 */       { if (this.style.imageCheckedOver != null) return this.style.imageCheckedOver;
/*     */          }
/*  87 */       else if (this.style.imageOver != null) { return this.style.imageOver; }
/*     */     
/*     */     }
/*  90 */     if (isChecked()) {
/*  91 */       if (this.style.imageChecked != null) return this.style.imageChecked; 
/*  92 */       if (isOver() && this.style.imageOver != null) return this.style.imageOver; 
/*     */     } 
/*  94 */     return this.style.imageUp;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void updateImage() {
/* 100 */     this.image.setDrawable(getImageDrawable());
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/* 104 */     updateImage();
/* 105 */     super.draw(batch, parentAlpha);
/*     */   }
/*     */   
/*     */   public Image getImage() {
/* 109 */     return this.image;
/*     */   }
/*     */   
/*     */   public Cell getImageCell() {
/* 113 */     return getCell(this.image);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 117 */     String name = getName();
/* 118 */     if (name != null) return name; 
/* 119 */     String className = getClass().getName();
/* 120 */     int dotIndex = className.lastIndexOf('.');
/* 121 */     if (dotIndex != -1) className = className.substring(dotIndex + 1); 
/* 122 */     return ((className.indexOf('$') != -1) ? "ImageButton " : "") + className + ": " + this.image.getDrawable();
/*     */   }
/*     */   
/*     */   public static class ImageButtonStyle extends Button.ButtonStyle {
/*     */     @Null
/*     */     public Drawable imageUp;
/*     */     @Null
/*     */     public Drawable imageDown;
/*     */     @Null
/*     */     public Drawable imageOver;
/*     */     @Null
/*     */     public Drawable imageDisabled;
/*     */     
/*     */     public ImageButtonStyle(@Null Drawable up, @Null Drawable down, @Null Drawable checked, @Null Drawable imageUp, @Null Drawable imageDown, @Null Drawable imageChecked) {
/* 136 */       super(up, down, checked);
/* 137 */       this.imageUp = imageUp;
/* 138 */       this.imageDown = imageDown;
/* 139 */       this.imageChecked = imageChecked; } @Null
/*     */     public Drawable imageChecked; @Null
/*     */     public Drawable imageCheckedDown; @Null
/*     */     public Drawable imageCheckedOver; public ImageButtonStyle() {} public ImageButtonStyle(ImageButtonStyle style) {
/* 143 */       super(style);
/* 144 */       this.imageUp = style.imageUp;
/* 145 */       this.imageDown = style.imageDown;
/* 146 */       this.imageOver = style.imageOver;
/* 147 */       this.imageDisabled = style.imageDisabled;
/*     */       
/* 149 */       this.imageChecked = style.imageChecked;
/* 150 */       this.imageCheckedDown = style.imageCheckedDown;
/* 151 */       this.imageCheckedOver = style.imageCheckedOver;
/*     */     }
/*     */     
/*     */     public ImageButtonStyle(Button.ButtonStyle style) {
/* 155 */       super(style);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\ImageButton.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */