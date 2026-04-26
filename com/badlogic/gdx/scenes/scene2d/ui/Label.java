/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFontCache;
/*     */ import com.badlogic.gdx.graphics.g2d.GlyphLayout;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import com.badlogic.gdx.utils.StringBuilder;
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
/*     */ public class Label
/*     */   extends Widget
/*     */ {
/*  35 */   private static final Color tempColor = new Color();
/*  36 */   private static final GlyphLayout prefSizeLayout = new GlyphLayout();
/*     */   
/*     */   private LabelStyle style;
/*  39 */   private final GlyphLayout layout = new GlyphLayout();
/*  40 */   private final Vector2 prefSize = new Vector2();
/*  41 */   private final StringBuilder text = new StringBuilder();
/*  42 */   private int intValue = Integer.MIN_VALUE;
/*     */   private BitmapFontCache cache;
/*  44 */   private int labelAlign = 8;
/*  45 */   private int lineAlign = 8;
/*     */   private boolean wrap;
/*     */   private float lastPrefHeight;
/*     */   private boolean prefSizeInvalid = true;
/*  49 */   private float fontScaleX = 1.0F; private float fontScaleY = 1.0F; private boolean fontScaleChanged = false;
/*     */   @Null
/*     */   private String ellipsis;
/*     */   
/*     */   public Label(@Null CharSequence text, Skin skin) {
/*  54 */     this(text, skin.<LabelStyle>get(LabelStyle.class));
/*     */   }
/*     */   
/*     */   public Label(@Null CharSequence text, Skin skin, String styleName) {
/*  58 */     this(text, skin.<LabelStyle>get(styleName, LabelStyle.class));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Label(@Null CharSequence text, Skin skin, String fontName, Color color) {
/*  64 */     this(text, new LabelStyle(skin.getFont(fontName), color));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Label(@Null CharSequence text, Skin skin, String fontName, String colorName) {
/*  70 */     this(text, new LabelStyle(skin.getFont(fontName), skin.getColor(colorName)));
/*     */   }
/*     */   
/*     */   public Label(@Null CharSequence text, LabelStyle style) {
/*  74 */     if (text != null) this.text.append(text); 
/*  75 */     setStyle(style);
/*  76 */     if (text != null && text.length() > 0) setSize(getPrefWidth(), getPrefHeight()); 
/*     */   }
/*     */   
/*     */   public void setStyle(LabelStyle style) {
/*  80 */     if (style == null) throw new IllegalArgumentException("style cannot be null."); 
/*  81 */     if (style.font == null) throw new IllegalArgumentException("Missing LabelStyle font."); 
/*  82 */     this.style = style;
/*     */     
/*  84 */     this.cache = style.font.newFontCache();
/*  85 */     invalidateHierarchy();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LabelStyle getStyle() {
/*  91 */     return this.style;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean setText(int value) {
/*  98 */     if (this.intValue == value) return false; 
/*  99 */     this.text.clear();
/* 100 */     this.text.append(value);
/* 101 */     this.intValue = value;
/* 102 */     invalidateHierarchy();
/* 103 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setText(@Null CharSequence newText) {
/* 108 */     if (newText == null) {
/* 109 */       if (this.text.length == 0)
/* 110 */         return;  this.text.clear();
/* 111 */     } else if (newText instanceof StringBuilder) {
/* 112 */       if (this.text.equals(newText))
/* 113 */         return;  this.text.clear();
/* 114 */       this.text.append((StringBuilder)newText);
/*     */     } else {
/* 116 */       if (textEquals(newText))
/* 117 */         return;  this.text.clear();
/* 118 */       this.text.append(newText);
/*     */     } 
/* 120 */     this.intValue = Integer.MIN_VALUE;
/* 121 */     invalidateHierarchy();
/*     */   }
/*     */   
/*     */   public boolean textEquals(CharSequence other) {
/* 125 */     int length = this.text.length;
/* 126 */     char[] chars = this.text.chars;
/* 127 */     if (length != other.length()) return false; 
/* 128 */     for (int i = 0; i < length; i++) {
/* 129 */       if (chars[i] != other.charAt(i)) return false; 
/* 130 */     }  return true;
/*     */   }
/*     */   
/*     */   public StringBuilder getText() {
/* 134 */     return this.text;
/*     */   }
/*     */   
/*     */   public void invalidate() {
/* 138 */     super.invalidate();
/* 139 */     this.prefSizeInvalid = true;
/*     */   }
/*     */   
/*     */   private void scaleAndComputePrefSize() {
/* 143 */     BitmapFont font = this.cache.getFont();
/* 144 */     float oldScaleX = font.getScaleX();
/* 145 */     float oldScaleY = font.getScaleY();
/* 146 */     if (this.fontScaleChanged) font.getData().setScale(this.fontScaleX, this.fontScaleY);
/*     */     
/* 148 */     computePrefSize();
/*     */     
/* 150 */     if (this.fontScaleChanged) font.getData().setScale(oldScaleX, oldScaleY); 
/*     */   }
/*     */   
/*     */   private void computePrefSize() {
/* 154 */     this.prefSizeInvalid = false;
/* 155 */     GlyphLayout prefSizeLayout = Label.prefSizeLayout;
/* 156 */     if (this.wrap && this.ellipsis == null) {
/* 157 */       float width = getWidth();
/* 158 */       if (this.style.background != null)
/*     */       {
/* 160 */         width = Math.max(width, this.style.background.getMinWidth()) - this.style.background.getLeftWidth() - this.style.background.getRightWidth();
/*     */       }
/* 162 */       prefSizeLayout.setText(this.cache.getFont(), (CharSequence)this.text, Color.WHITE, width, 8, true);
/*     */     } else {
/* 164 */       prefSizeLayout.setText(this.cache.getFont(), (CharSequence)this.text);
/* 165 */     }  this.prefSize.set(prefSizeLayout.width, prefSizeLayout.height);
/*     */   }
/*     */   public void layout() {
/*     */     float textWidth, textHeight;
/* 169 */     BitmapFont font = this.cache.getFont();
/* 170 */     float oldScaleX = font.getScaleX();
/* 171 */     float oldScaleY = font.getScaleY();
/* 172 */     if (this.fontScaleChanged) font.getData().setScale(this.fontScaleX, this.fontScaleY);
/*     */     
/* 174 */     boolean wrap = (this.wrap && this.ellipsis == null);
/* 175 */     if (wrap) {
/* 176 */       float prefHeight = getPrefHeight();
/* 177 */       if (prefHeight != this.lastPrefHeight) {
/* 178 */         this.lastPrefHeight = prefHeight;
/* 179 */         invalidateHierarchy();
/*     */       } 
/*     */     } 
/*     */     
/* 183 */     float width = getWidth(), height = getHeight();
/* 184 */     Drawable background = this.style.background;
/* 185 */     float x = 0.0F, y = 0.0F;
/* 186 */     if (background != null) {
/* 187 */       x = background.getLeftWidth();
/* 188 */       y = background.getBottomHeight();
/* 189 */       width -= background.getLeftWidth() + background.getRightWidth();
/* 190 */       height -= background.getBottomHeight() + background.getTopHeight();
/*     */     } 
/*     */     
/* 193 */     GlyphLayout layout = this.layout;
/*     */     
/* 195 */     if (wrap || this.text.indexOf("\n") != -1) {
/*     */       
/* 197 */       layout.setText(font, (CharSequence)this.text, 0, this.text.length, Color.WHITE, width, this.lineAlign, wrap, this.ellipsis);
/* 198 */       textWidth = layout.width;
/* 199 */       textHeight = layout.height;
/*     */       
/* 201 */       if ((this.labelAlign & 0x8) == 0)
/* 202 */         if ((this.labelAlign & 0x10) != 0) {
/* 203 */           x += width - textWidth;
/*     */         } else {
/* 205 */           x += (width - textWidth) / 2.0F;
/*     */         }  
/*     */     } else {
/* 208 */       textWidth = width;
/* 209 */       textHeight = (font.getData()).capHeight;
/*     */     } 
/*     */     
/* 212 */     if ((this.labelAlign & 0x2) != 0) {
/* 213 */       y += this.cache.getFont().isFlipped() ? 0.0F : (height - textHeight);
/* 214 */       y += this.style.font.getDescent();
/* 215 */     } else if ((this.labelAlign & 0x4) != 0) {
/* 216 */       y += this.cache.getFont().isFlipped() ? (height - textHeight) : 0.0F;
/* 217 */       y -= this.style.font.getDescent();
/*     */     } else {
/* 219 */       y += (height - textHeight) / 2.0F;
/*     */     } 
/* 221 */     if (!this.cache.getFont().isFlipped()) y += textHeight;
/*     */     
/* 223 */     layout.setText(font, (CharSequence)this.text, 0, this.text.length, Color.WHITE, textWidth, this.lineAlign, wrap, this.ellipsis);
/* 224 */     this.cache.setText(layout, x, y);
/*     */     
/* 226 */     if (this.fontScaleChanged) font.getData().setScale(oldScaleX, oldScaleY); 
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/* 230 */     validate();
/* 231 */     Color color = tempColor.set(getColor());
/* 232 */     color.a *= parentAlpha;
/* 233 */     if (this.style.background != null) {
/* 234 */       batch.setColor(color.r, color.g, color.b, color.a);
/* 235 */       this.style.background.draw(batch, getX(), getY(), getWidth(), getHeight());
/*     */     } 
/* 237 */     if (this.style.fontColor != null) color.mul(this.style.fontColor); 
/* 238 */     this.cache.tint(color);
/* 239 */     this.cache.setPosition(getX(), getY());
/* 240 */     this.cache.draw(batch);
/*     */   }
/*     */   
/*     */   public float getPrefWidth() {
/* 244 */     if (this.wrap) return 0.0F; 
/* 245 */     if (this.prefSizeInvalid) scaleAndComputePrefSize(); 
/* 246 */     float width = this.prefSize.x;
/* 247 */     Drawable background = this.style.background;
/* 248 */     if (background != null)
/* 249 */       width = Math.max(width + background.getLeftWidth() + background.getRightWidth(), background.getMinWidth()); 
/* 250 */     return width;
/*     */   }
/*     */   
/*     */   public float getPrefHeight() {
/* 254 */     if (this.prefSizeInvalid) scaleAndComputePrefSize(); 
/* 255 */     float descentScaleCorrection = 1.0F;
/* 256 */     if (this.fontScaleChanged) descentScaleCorrection = this.fontScaleY / this.style.font.getScaleY(); 
/* 257 */     float height = this.prefSize.y - this.style.font.getDescent() * descentScaleCorrection * 2.0F;
/* 258 */     Drawable background = this.style.background;
/* 259 */     if (background != null)
/* 260 */       height = Math.max(height + background.getTopHeight() + background.getBottomHeight(), background.getMinHeight()); 
/* 261 */     return height;
/*     */   }
/*     */   
/*     */   public GlyphLayout getGlyphLayout() {
/* 265 */     return this.layout;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWrap(boolean wrap) {
/* 276 */     this.wrap = wrap;
/* 277 */     invalidateHierarchy();
/*     */   }
/*     */   
/*     */   public boolean getWrap() {
/* 281 */     return this.wrap;
/*     */   }
/*     */   
/*     */   public int getLabelAlign() {
/* 285 */     return this.labelAlign;
/*     */   }
/*     */   
/*     */   public int getLineAlign() {
/* 289 */     return this.lineAlign;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAlignment(int alignment) {
/* 296 */     setAlignment(alignment, alignment);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAlignment(int labelAlign, int lineAlign) {
/* 303 */     this.labelAlign = labelAlign;
/*     */     
/* 305 */     if ((lineAlign & 0x8) != 0) {
/* 306 */       this.lineAlign = 8;
/* 307 */     } else if ((lineAlign & 0x10) != 0) {
/* 308 */       this.lineAlign = 16;
/*     */     } else {
/* 310 */       this.lineAlign = 1;
/*     */     } 
/* 312 */     invalidate();
/*     */   }
/*     */   
/*     */   public void setFontScale(float fontScale) {
/* 316 */     setFontScale(fontScale, fontScale);
/*     */   }
/*     */   
/*     */   public void setFontScale(float fontScaleX, float fontScaleY) {
/* 320 */     this.fontScaleChanged = true;
/* 321 */     this.fontScaleX = fontScaleX;
/* 322 */     this.fontScaleY = fontScaleY;
/* 323 */     invalidateHierarchy();
/*     */   }
/*     */   
/*     */   public float getFontScaleX() {
/* 327 */     return this.fontScaleX;
/*     */   }
/*     */   
/*     */   public void setFontScaleX(float fontScaleX) {
/* 331 */     setFontScale(fontScaleX, this.fontScaleY);
/*     */   }
/*     */   
/*     */   public float getFontScaleY() {
/* 335 */     return this.fontScaleY;
/*     */   }
/*     */   
/*     */   public void setFontScaleY(float fontScaleY) {
/* 339 */     setFontScale(this.fontScaleX, fontScaleY);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEllipsis(@Null String ellipsis) {
/* 345 */     this.ellipsis = ellipsis;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEllipsis(boolean ellipsis) {
/* 351 */     if (ellipsis) {
/* 352 */       this.ellipsis = "...";
/*     */     } else {
/* 354 */       this.ellipsis = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected BitmapFontCache getBitmapFontCache() {
/* 359 */     return this.cache;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 363 */     String name = getName();
/* 364 */     if (name != null) return name; 
/* 365 */     String className = getClass().getName();
/* 366 */     int dotIndex = className.lastIndexOf('.');
/* 367 */     if (dotIndex != -1) className = className.substring(dotIndex + 1); 
/* 368 */     return ((className.indexOf('$') != -1) ? "Label " : "") + className + ": " + this.text;
/*     */   }
/*     */   
/*     */   public static class LabelStyle
/*     */   {
/*     */     public BitmapFont font;
/*     */     @Null
/*     */     public Color fontColor;
/*     */     @Null
/*     */     public Drawable background;
/*     */     
/*     */     public LabelStyle() {}
/*     */     
/*     */     public LabelStyle(BitmapFont font, @Null Color fontColor) {
/* 382 */       this.font = font;
/* 383 */       this.fontColor = fontColor;
/*     */     }
/*     */     
/*     */     public LabelStyle(LabelStyle style) {
/* 387 */       this.font = style.font;
/* 388 */       if (style.fontColor != null) this.fontColor = new Color(style.fontColor); 
/* 389 */       this.background = style.background;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\Label.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */