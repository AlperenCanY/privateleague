/*     */ package com.badlogic.gdx.graphics.g2d.freetype;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.GlyphLayout;
/*     */ import com.badlogic.gdx.graphics.g2d.PixmapPacker;
/*     */ import com.badlogic.gdx.graphics.g2d.TextureRegion;
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.Null;
/*     */ import java.nio.ByteBuffer;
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
/*     */ 
/*     */ public class FreeTypeFontGenerator
/*     */   implements Disposable
/*     */ {
/*     */   public static final String DEFAULT_CHARS = "\000ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890\"!`?'.,;:()[]{}<>|/@\\^$€-%+=#_&~* ¡¢£¤¥¦§¨©ª«¬­®¯°±²³´µ¶·¸¹º»¼½¾¿ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚÛÜÝÞßàáâãäåæçèéêëìíîïðñòóôõö÷øùúûüýþÿ";
/*     */   public static final int NO_MAXIMUM = -1;
/*  77 */   private static int maxTextureSize = 1024;
/*     */   
/*     */   final FreeType.Library library;
/*     */   final FreeType.Face face;
/*     */   final String name;
/*     */   boolean bitmapped = false;
/*     */   private int pixelWidth;
/*     */   private int pixelHeight;
/*     */   
/*     */   public FreeTypeFontGenerator(FileHandle fontFile) {
/*  87 */     this(fontFile, 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FreeTypeFontGenerator(FileHandle fontFile, int faceIndex) {
/*  94 */     this.name = fontFile.nameWithoutExtension();
/*  95 */     this.library = FreeType.initFreeType();
/*  96 */     this.face = this.library.newFace(fontFile, faceIndex);
/*  97 */     if (checkForBitmapFont())
/*  98 */       return;  setPixelSizes(0, 15);
/*     */   }
/*     */   
/*     */   private int getLoadingFlags(FreeTypeFontParameter parameter) {
/* 102 */     int loadingFlags = FreeType.FT_LOAD_DEFAULT;
/* 103 */     switch (parameter.hinting) {
/*     */       case None:
/* 105 */         loadingFlags |= FreeType.FT_LOAD_NO_HINTING;
/*     */         break;
/*     */       case Slight:
/* 108 */         loadingFlags |= FreeType.FT_LOAD_TARGET_LIGHT;
/*     */         break;
/*     */       case Medium:
/* 111 */         loadingFlags |= FreeType.FT_LOAD_TARGET_NORMAL;
/*     */         break;
/*     */       case Full:
/* 114 */         loadingFlags |= FreeType.FT_LOAD_TARGET_MONO;
/*     */         break;
/*     */       case AutoSlight:
/* 117 */         loadingFlags |= FreeType.FT_LOAD_FORCE_AUTOHINT | FreeType.FT_LOAD_TARGET_LIGHT;
/*     */         break;
/*     */       case AutoMedium:
/* 120 */         loadingFlags |= FreeType.FT_LOAD_FORCE_AUTOHINT | FreeType.FT_LOAD_TARGET_NORMAL;
/*     */         break;
/*     */       case AutoFull:
/* 123 */         loadingFlags |= FreeType.FT_LOAD_FORCE_AUTOHINT | FreeType.FT_LOAD_TARGET_MONO;
/*     */         break;
/*     */     } 
/* 126 */     return loadingFlags;
/*     */   }
/*     */   
/*     */   private boolean loadChar(int c) {
/* 130 */     return loadChar(c, FreeType.FT_LOAD_DEFAULT | FreeType.FT_LOAD_FORCE_AUTOHINT);
/*     */   }
/*     */   
/*     */   private boolean loadChar(int c, int flags) {
/* 134 */     return this.face.loadChar(c, flags);
/*     */   }
/*     */   
/*     */   private boolean checkForBitmapFont() {
/* 138 */     int faceFlags = this.face.getFaceFlags();
/* 139 */     if ((faceFlags & FreeType.FT_FACE_FLAG_FIXED_SIZES) == FreeType.FT_FACE_FLAG_FIXED_SIZES && (faceFlags & FreeType.FT_FACE_FLAG_HORIZONTAL) == FreeType.FT_FACE_FLAG_HORIZONTAL)
/*     */     {
/* 141 */       if (loadChar(32)) {
/* 142 */         FreeType.GlyphSlot slot = this.face.getGlyph();
/* 143 */         if (slot.getFormat() == 1651078259) {
/* 144 */           this.bitmapped = true;
/*     */         }
/*     */       } 
/*     */     }
/* 148 */     return this.bitmapped;
/*     */   }
/*     */   
/*     */   public BitmapFont generateFont(FreeTypeFontParameter parameter) {
/* 152 */     return generateFont(parameter, new FreeTypeBitmapFontData());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BitmapFont generateFont(FreeTypeFontParameter parameter, FreeTypeBitmapFontData data) {
/* 159 */     boolean updateTextureRegions = (data.regions == null && parameter.packer != null);
/* 160 */     if (updateTextureRegions) data.regions = new Array(); 
/* 161 */     generateData(parameter, data);
/* 162 */     if (updateTextureRegions)
/* 163 */       parameter.packer.updateTextureRegions(data.regions, parameter.minFilter, parameter.magFilter, parameter.genMipMaps); 
/* 164 */     if (data.regions.isEmpty()) throw new GdxRuntimeException("Unable to create a font with no texture regions."); 
/* 165 */     BitmapFont font = newBitmapFont(data, data.regions, true);
/* 166 */     font.setOwnsTexture((parameter.packer == null));
/* 167 */     return font;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected BitmapFont newBitmapFont(BitmapFont.BitmapFontData data, Array<TextureRegion> pageRegions, boolean integer) {
/* 174 */     return new BitmapFont(data, pageRegions, integer);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int scaleForPixelHeight(int height) {
/* 180 */     setPixelSizes(0, height);
/* 181 */     FreeType.SizeMetrics fontMetrics = this.face.getSize().getMetrics();
/* 182 */     int ascent = FreeType.toInt(fontMetrics.getAscender());
/* 183 */     int descent = FreeType.toInt(fontMetrics.getDescender());
/* 184 */     return height * height / (ascent - descent);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int scaleForPixelWidth(int width, int numChars) {
/* 192 */     FreeType.SizeMetrics fontMetrics = this.face.getSize().getMetrics();
/* 193 */     int advance = FreeType.toInt(fontMetrics.getMaxAdvance());
/* 194 */     int ascent = FreeType.toInt(fontMetrics.getAscender());
/* 195 */     int descent = FreeType.toInt(fontMetrics.getDescender());
/* 196 */     int unscaledHeight = ascent - descent;
/* 197 */     int height = unscaledHeight * width / advance * numChars;
/* 198 */     setPixelSizes(0, height);
/* 199 */     return height;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int scaleToFitSquare(int width, int height, int numChars) {
/* 208 */     return Math.min(scaleForPixelHeight(height), scaleForPixelWidth(width, numChars));
/*     */   }
/*     */   
/*     */   public class GlyphAndBitmap {
/*     */     public BitmapFont.Glyph glyph;
/*     */     @Null
/*     */     public FreeType.Bitmap bitmap; }
/*     */   
/*     */   @Null
/*     */   public GlyphAndBitmap generateGlyphAndBitmap(int c, int size, boolean flip) {
/*     */     FreeType.Bitmap bitmap;
/* 219 */     setPixelSizes(0, size);
/*     */     
/* 221 */     FreeType.SizeMetrics fontMetrics = this.face.getSize().getMetrics();
/* 222 */     int baseline = FreeType.toInt(fontMetrics.getAscender());
/*     */ 
/*     */ 
/*     */     
/* 226 */     if (this.face.getCharIndex(c) == 0) {
/* 227 */       return null;
/*     */     }
/*     */ 
/*     */     
/* 231 */     if (!loadChar(c)) {
/* 232 */       throw new GdxRuntimeException("Unable to load character!");
/*     */     }
/*     */     
/* 235 */     FreeType.GlyphSlot slot = this.face.getGlyph();
/*     */ 
/*     */ 
/*     */     
/* 239 */     if (this.bitmapped) {
/* 240 */       bitmap = slot.getBitmap();
/* 241 */     } else if (!slot.renderGlyph(FreeType.FT_RENDER_MODE_NORMAL)) {
/* 242 */       bitmap = null;
/*     */     } else {
/* 244 */       bitmap = slot.getBitmap();
/*     */     } 
/*     */     
/* 247 */     FreeType.GlyphMetrics metrics = slot.getMetrics();
/*     */     
/* 249 */     BitmapFont.Glyph glyph = new BitmapFont.Glyph();
/* 250 */     if (bitmap != null) {
/* 251 */       glyph.width = bitmap.getWidth();
/* 252 */       glyph.height = bitmap.getRows();
/*     */     } else {
/* 254 */       glyph.width = 0;
/* 255 */       glyph.height = 0;
/*     */     } 
/* 257 */     glyph.xoffset = slot.getBitmapLeft();
/* 258 */     glyph.yoffset = flip ? (-slot.getBitmapTop() + baseline) : (-(glyph.height - slot.getBitmapTop()) - baseline);
/* 259 */     glyph.xadvance = FreeType.toInt(metrics.getHoriAdvance());
/* 260 */     glyph.srcX = 0;
/* 261 */     glyph.srcY = 0;
/* 262 */     glyph.id = c;
/*     */     
/* 264 */     GlyphAndBitmap result = new GlyphAndBitmap();
/* 265 */     result.glyph = glyph;
/* 266 */     result.bitmap = bitmap;
/* 267 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public FreeTypeBitmapFontData generateData(int size) {
/* 273 */     FreeTypeFontParameter parameter = new FreeTypeFontParameter();
/* 274 */     parameter.size = size;
/* 275 */     return generateData(parameter);
/*     */   }
/*     */   
/*     */   public FreeTypeBitmapFontData generateData(FreeTypeFontParameter parameter) {
/* 279 */     return generateData(parameter, new FreeTypeBitmapFontData());
/*     */   }
/*     */   
/*     */   void setPixelSizes(int pixelWidth, int pixelHeight) {
/* 283 */     this.pixelWidth = pixelWidth;
/* 284 */     this.pixelHeight = pixelHeight;
/* 285 */     if (!this.bitmapped && !this.face.setPixelSizes(pixelWidth, pixelHeight)) throw new GdxRuntimeException("Couldn't set size for font");
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public FreeTypeBitmapFontData generateData(FreeTypeFontParameter parameter, FreeTypeBitmapFontData data) {
/* 291 */     data.name = this.name + "-" + parameter.size;
/* 292 */     char[] characters = parameter.characters.toCharArray();
/* 293 */     int charactersLength = characters.length;
/* 294 */     boolean incremental = parameter.incremental;
/* 295 */     int flags = getLoadingFlags(parameter);
/*     */     
/* 297 */     setPixelSizes(0, parameter.size);
/*     */ 
/*     */     
/* 300 */     FreeType.SizeMetrics fontMetrics = this.face.getSize().getMetrics();
/* 301 */     data.flipped = parameter.flip;
/* 302 */     data.ascent = FreeType.toInt(fontMetrics.getAscender());
/* 303 */     data.descent = FreeType.toInt(fontMetrics.getDescender());
/* 304 */     data.lineHeight = FreeType.toInt(fontMetrics.getHeight());
/* 305 */     float baseLine = data.ascent;
/*     */ 
/*     */     
/* 308 */     if (this.bitmapped && data.lineHeight == 0.0F) {
/* 309 */       for (int c = 32; c < 32 + this.face.getNumGlyphs(); c++) {
/* 310 */         if (loadChar(c, flags)) {
/* 311 */           int lh = FreeType.toInt(this.face.getGlyph().getMetrics().getHeight());
/* 312 */           data.lineHeight = (lh > data.lineHeight) ? lh : data.lineHeight;
/*     */         } 
/*     */       } 
/*     */     }
/* 316 */     data.lineHeight += parameter.spaceY;
/*     */ 
/*     */     
/* 319 */     if (loadChar(32, flags) || loadChar(108, flags)) {
/* 320 */       data.spaceXadvance = FreeType.toInt(this.face.getGlyph().getMetrics().getHoriAdvance());
/*     */     } else {
/* 322 */       data.spaceXadvance = this.face.getMaxAdvanceWidth();
/*     */     }  char[] arrayOfChar1;
/*     */     int j;
/*     */     byte b;
/* 326 */     for (arrayOfChar1 = data.xChars, j = arrayOfChar1.length, b = 0; b < j; ) { char xChar = arrayOfChar1[b];
/* 327 */       if (!loadChar(xChar, flags)) { b++; continue; }
/* 328 */        data.xHeight = FreeType.toInt(this.face.getGlyph().getMetrics().getHeight()); }
/*     */ 
/*     */     
/* 331 */     if (data.xHeight == 0.0F) throw new GdxRuntimeException("No x-height character found in font");
/*     */ 
/*     */     
/* 334 */     for (arrayOfChar1 = data.capChars, j = arrayOfChar1.length, b = 0; b < j; ) { char capChar = arrayOfChar1[b];
/* 335 */       if (!loadChar(capChar, flags)) { b++; continue; }
/* 336 */        data.capHeight = (FreeType.toInt(this.face.getGlyph().getMetrics().getHeight()) + Math.abs(parameter.shadowOffsetY)); }
/*     */ 
/*     */     
/* 339 */     if (!this.bitmapped && data.capHeight == 1.0F) throw new GdxRuntimeException("No cap character found in font");
/*     */     
/* 341 */     data.ascent -= data.capHeight;
/* 342 */     data.down = -data.lineHeight;
/* 343 */     if (parameter.flip) {
/* 344 */       data.ascent = -data.ascent;
/* 345 */       data.down = -data.down;
/*     */     } 
/*     */     
/* 348 */     boolean ownsAtlas = false;
/*     */     
/* 350 */     PixmapPacker packer = parameter.packer;
/*     */     
/* 352 */     if (packer == null) {
/*     */       int size;
/*     */       
/*     */       PixmapPacker.SkylineStrategy skylineStrategy;
/* 356 */       if (incremental) {
/* 357 */         size = maxTextureSize;
/* 358 */         PixmapPacker.GuillotineStrategy guillotineStrategy = new PixmapPacker.GuillotineStrategy();
/*     */       } else {
/* 360 */         int maxGlyphHeight = (int)Math.ceil(data.lineHeight);
/* 361 */         size = MathUtils.nextPowerOfTwo((int)Math.sqrt((maxGlyphHeight * maxGlyphHeight * charactersLength)));
/* 362 */         if (maxTextureSize > 0) size = Math.min(size, maxTextureSize); 
/* 363 */         skylineStrategy = new PixmapPacker.SkylineStrategy();
/*     */       } 
/* 365 */       ownsAtlas = true;
/* 366 */       packer = new PixmapPacker(size, size, Pixmap.Format.RGBA8888, 1, false, (PixmapPacker.PackStrategy)skylineStrategy);
/* 367 */       packer.setTransparentColor(parameter.color);
/* 368 */       (packer.getTransparentColor()).a = 0.0F;
/* 369 */       if (parameter.borderWidth > 0.0F) {
/* 370 */         packer.setTransparentColor(parameter.borderColor);
/* 371 */         (packer.getTransparentColor()).a = 0.0F;
/*     */       } 
/*     */     } 
/*     */     
/* 375 */     if (incremental) data.glyphs = new Array(charactersLength + 32);
/*     */     
/* 377 */     FreeType.Stroker stroker = null;
/* 378 */     if (parameter.borderWidth > 0.0F) {
/* 379 */       stroker = this.library.createStroker();
/* 380 */       stroker.set((int)(parameter.borderWidth * 64.0F), parameter.borderStraight ? FreeType.FT_STROKER_LINECAP_BUTT : FreeType.FT_STROKER_LINECAP_ROUND, parameter.borderStraight ? FreeType.FT_STROKER_LINEJOIN_MITER_FIXED : FreeType.FT_STROKER_LINEJOIN_ROUND, 0);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 386 */     int[] heights = new int[charactersLength];
/* 387 */     for (int i = 0; i < charactersLength; i++) {
/* 388 */       char c = characters[i];
/*     */       
/* 390 */       int height = loadChar(c, flags) ? FreeType.toInt(this.face.getGlyph().getMetrics().getHeight()) : 0;
/* 391 */       heights[i] = height;
/*     */       
/* 393 */       if (c == '\000') {
/* 394 */         BitmapFont.Glyph missingGlyph = createGlyph(false, data, parameter, stroker, baseLine, packer);
/* 395 */         if (missingGlyph != null && missingGlyph.width != 0 && missingGlyph.height != 0) {
/* 396 */           data.setGlyph(0, missingGlyph);
/* 397 */           data.missingGlyph = missingGlyph;
/* 398 */           if (incremental) data.glyphs.add(missingGlyph); 
/*     */         } 
/*     */       } 
/*     */     } 
/* 402 */     int heightsCount = heights.length;
/* 403 */     while (heightsCount > 0) {
/* 404 */       int best = 0, maxHeight = heights[0];
/* 405 */       for (int k = 1; k < heightsCount; k++) {
/* 406 */         int height = heights[k];
/* 407 */         if (height > maxHeight) {
/* 408 */           maxHeight = height;
/* 409 */           best = k;
/*     */         } 
/*     */       } 
/*     */       
/* 413 */       char c = characters[best];
/* 414 */       if (data.getGlyph(c) == null) {
/* 415 */         BitmapFont.Glyph glyph = createGlyph(c, data, parameter, stroker, baseLine, packer);
/* 416 */         if (glyph != null) {
/* 417 */           data.setGlyph(c, glyph);
/* 418 */           if (incremental) data.glyphs.add(glyph);
/*     */         
/*     */         } 
/*     */       } 
/* 422 */       heightsCount--;
/* 423 */       heights[best] = heights[heightsCount];
/* 424 */       char tmpChar = characters[best];
/* 425 */       characters[best] = characters[heightsCount];
/* 426 */       characters[heightsCount] = tmpChar;
/*     */     } 
/*     */     
/* 429 */     if (stroker != null && !incremental) stroker.dispose();
/*     */     
/* 431 */     if (incremental) {
/* 432 */       data.generator = this;
/* 433 */       data.parameter = parameter;
/* 434 */       data.stroker = stroker;
/* 435 */       data.packer = packer;
/*     */     } 
/*     */ 
/*     */     
/* 439 */     parameter.kerning &= this.face.hasKerning();
/* 440 */     if (parameter.kerning)
/* 441 */       for (int k = 0; k < charactersLength; k++) {
/* 442 */         char firstChar = characters[k];
/* 443 */         BitmapFont.Glyph first = data.getGlyph(firstChar);
/* 444 */         if (first != null) {
/* 445 */           int firstIndex = this.face.getCharIndex(firstChar);
/* 446 */           for (int ii = k; ii < charactersLength; ii++) {
/* 447 */             char secondChar = characters[ii];
/* 448 */             BitmapFont.Glyph second = data.getGlyph(secondChar);
/* 449 */             if (second != null) {
/* 450 */               int secondIndex = this.face.getCharIndex(secondChar);
/*     */               
/* 452 */               int kerning = this.face.getKerning(firstIndex, secondIndex, 0);
/* 453 */               if (kerning != 0) first.setKerning(secondChar, FreeType.toInt(kerning));
/*     */               
/* 455 */               kerning = this.face.getKerning(secondIndex, firstIndex, 0);
/* 456 */               if (kerning != 0) second.setKerning(firstChar, FreeType.toInt(kerning));
/*     */             
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }  
/* 462 */     if (ownsAtlas) {
/* 463 */       data.regions = new Array();
/* 464 */       packer.updateTextureRegions(data.regions, parameter.minFilter, parameter.magFilter, parameter.genMipMaps);
/*     */     } 
/*     */ 
/*     */     
/* 468 */     BitmapFont.Glyph spaceGlyph = data.getGlyph(' ');
/* 469 */     if (spaceGlyph == null) {
/* 470 */       spaceGlyph = new BitmapFont.Glyph();
/* 471 */       spaceGlyph.xadvance = (int)data.spaceXadvance + parameter.spaceX;
/* 472 */       spaceGlyph.id = 32;
/* 473 */       data.setGlyph(32, spaceGlyph);
/*     */     } 
/* 475 */     if (spaceGlyph.width == 0) spaceGlyph.width = (int)(spaceGlyph.xadvance + data.padRight);
/*     */     
/* 477 */     return data;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Null
/*     */   protected BitmapFont.Glyph createGlyph(char c, FreeTypeBitmapFontData data, FreeTypeFontParameter parameter, FreeType.Stroker stroker, float baseLine, PixmapPacker packer) {
/* 484 */     boolean missing = (this.face.getCharIndex(c) == 0 && c != '\000');
/* 485 */     if (missing) return null;
/*     */     
/* 487 */     if (!loadChar(c, getLoadingFlags(parameter))) return null;
/*     */     
/* 489 */     FreeType.GlyphSlot slot = this.face.getGlyph();
/* 490 */     FreeType.Glyph mainGlyph = slot.getGlyph();
/*     */     try {
/* 492 */       mainGlyph.toBitmap(parameter.mono ? FreeType.FT_RENDER_MODE_MONO : FreeType.FT_RENDER_MODE_NORMAL);
/* 493 */     } catch (GdxRuntimeException e) {
/* 494 */       mainGlyph.dispose();
/* 495 */       Gdx.app.log("FreeTypeFontGenerator", "Couldn't render char: " + c);
/* 496 */       return null;
/*     */     } 
/* 498 */     FreeType.Bitmap mainBitmap = mainGlyph.getBitmap();
/* 499 */     Pixmap mainPixmap = mainBitmap.getPixmap(Pixmap.Format.RGBA8888, parameter.color, parameter.gamma);
/*     */     
/* 501 */     if (mainBitmap.getWidth() != 0 && mainBitmap.getRows() != 0) {
/* 502 */       int offsetX = 0, offsetY = 0;
/* 503 */       if (parameter.borderWidth > 0.0F) {
/*     */         
/* 505 */         int top = mainGlyph.getTop(), left = mainGlyph.getLeft();
/* 506 */         FreeType.Glyph borderGlyph = slot.getGlyph();
/* 507 */         borderGlyph.strokeBorder(stroker, false);
/* 508 */         borderGlyph.toBitmap(parameter.mono ? FreeType.FT_RENDER_MODE_MONO : FreeType.FT_RENDER_MODE_NORMAL);
/* 509 */         offsetX = left - borderGlyph.getLeft();
/* 510 */         offsetY = -(top - borderGlyph.getTop());
/*     */ 
/*     */         
/* 513 */         FreeType.Bitmap borderBitmap = borderGlyph.getBitmap();
/* 514 */         Pixmap borderPixmap = borderBitmap.getPixmap(Pixmap.Format.RGBA8888, parameter.borderColor, parameter.borderGamma);
/*     */ 
/*     */         
/* 517 */         for (int i = 0, n = parameter.renderCount; i < n; i++) {
/* 518 */           borderPixmap.drawPixmap(mainPixmap, offsetX, offsetY);
/*     */         }
/* 520 */         mainPixmap.dispose();
/* 521 */         mainGlyph.dispose();
/* 522 */         mainPixmap = borderPixmap;
/* 523 */         mainGlyph = borderGlyph;
/*     */       } 
/*     */       
/* 526 */       if (parameter.shadowOffsetX != 0 || parameter.shadowOffsetY != 0) {
/* 527 */         int mainW = mainPixmap.getWidth(), mainH = mainPixmap.getHeight();
/* 528 */         int shadowOffsetX = Math.max(parameter.shadowOffsetX, 0), shadowOffsetY = Math.max(parameter.shadowOffsetY, 0);
/* 529 */         int shadowW = mainW + Math.abs(parameter.shadowOffsetX), shadowH = mainH + Math.abs(parameter.shadowOffsetY);
/* 530 */         Pixmap shadowPixmap = new Pixmap(shadowW, shadowH, mainPixmap.getFormat());
/*     */         
/* 532 */         Color shadowColor = parameter.shadowColor;
/* 533 */         float a = shadowColor.a;
/* 534 */         if (a != 0.0F) {
/* 535 */           byte r = (byte)(int)(shadowColor.r * 255.0F), g = (byte)(int)(shadowColor.g * 255.0F), b = (byte)(int)(shadowColor.b * 255.0F);
/* 536 */           ByteBuffer mainPixels = mainPixmap.getPixels();
/* 537 */           ByteBuffer shadowPixels = shadowPixmap.getPixels();
/* 538 */           for (int y = 0; y < mainH; y++) {
/* 539 */             int shadowRow = shadowW * (y + shadowOffsetY) + shadowOffsetX;
/* 540 */             for (int x = 0; x < mainW; x++) {
/* 541 */               int mainPixel = (mainW * y + x) * 4;
/* 542 */               byte mainA = mainPixels.get(mainPixel + 3);
/* 543 */               if (mainA != 0) {
/* 544 */                 int shadowPixel = (shadowRow + x) * 4;
/* 545 */                 shadowPixels.put(shadowPixel, r);
/* 546 */                 shadowPixels.put(shadowPixel + 1, g);
/* 547 */                 shadowPixels.put(shadowPixel + 2, b);
/* 548 */                 shadowPixels.put(shadowPixel + 3, (byte)(int)((mainA & 0xFF) * a));
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 554 */         for (int i = 0, n = parameter.renderCount; i < n; i++)
/* 555 */           shadowPixmap.drawPixmap(mainPixmap, Math.max(-parameter.shadowOffsetX, 0), Math.max(-parameter.shadowOffsetY, 0)); 
/* 556 */         mainPixmap.dispose();
/* 557 */         mainPixmap = shadowPixmap;
/* 558 */       } else if (parameter.borderWidth == 0.0F) {
/*     */         
/* 560 */         for (int i = 0, n = parameter.renderCount - 1; i < n; i++) {
/* 561 */           mainPixmap.drawPixmap(mainPixmap, 0, 0);
/*     */         }
/*     */       } 
/* 564 */       if (parameter.padTop > 0 || parameter.padLeft > 0 || parameter.padBottom > 0 || parameter.padRight > 0) {
/*     */         
/* 566 */         Pixmap padPixmap = new Pixmap(mainPixmap.getWidth() + parameter.padLeft + parameter.padRight, mainPixmap.getHeight() + parameter.padTop + parameter.padBottom, mainPixmap.getFormat());
/* 567 */         padPixmap.setBlending(Pixmap.Blending.None);
/* 568 */         padPixmap.drawPixmap(mainPixmap, parameter.padLeft, parameter.padTop);
/* 569 */         mainPixmap.dispose();
/* 570 */         mainPixmap = padPixmap;
/*     */       } 
/*     */     } 
/*     */     
/* 574 */     FreeType.GlyphMetrics metrics = slot.getMetrics();
/* 575 */     BitmapFont.Glyph glyph = new BitmapFont.Glyph();
/* 576 */     glyph.id = c;
/* 577 */     glyph.width = mainPixmap.getWidth();
/* 578 */     glyph.height = mainPixmap.getHeight();
/* 579 */     glyph.xoffset = mainGlyph.getLeft();
/* 580 */     if (parameter.flip) {
/* 581 */       glyph.yoffset = -mainGlyph.getTop() + (int)baseLine;
/*     */     } else {
/* 583 */       glyph.yoffset = -(glyph.height - mainGlyph.getTop()) - (int)baseLine;
/* 584 */     }  glyph.xadvance = FreeType.toInt(metrics.getHoriAdvance()) + (int)parameter.borderWidth + parameter.spaceX;
/*     */     
/* 586 */     if (this.bitmapped) {
/* 587 */       mainPixmap.setColor(Color.CLEAR);
/* 588 */       mainPixmap.fill();
/* 589 */       ByteBuffer buf = mainBitmap.getBuffer();
/* 590 */       int whiteIntBits = Color.WHITE.toIntBits();
/* 591 */       int clearIntBits = Color.CLEAR.toIntBits();
/* 592 */       for (int h = 0; h < glyph.height; h++) {
/* 593 */         int idx = h * mainBitmap.getPitch();
/* 594 */         for (int w = 0; w < glyph.width + glyph.xoffset; w++) {
/* 595 */           int bit = buf.get(idx + w / 8) >>> 7 - w % 8 & 0x1;
/* 596 */           mainPixmap.drawPixel(w, h, (bit == 1) ? whiteIntBits : clearIntBits);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 601 */     Rectangle rect = packer.pack(mainPixmap);
/* 602 */     glyph.page = (packer.getPages()).size - 1;
/* 603 */     glyph.srcX = (int)rect.x;
/* 604 */     glyph.srcY = (int)rect.y;
/*     */ 
/*     */     
/* 607 */     if (parameter.incremental && data.regions != null && data.regions.size <= glyph.page) {
/* 608 */       packer.updateTextureRegions(data.regions, parameter.minFilter, parameter.magFilter, parameter.genMipMaps);
/*     */     }
/* 610 */     mainPixmap.dispose();
/* 611 */     mainGlyph.dispose();
/*     */     
/* 613 */     return glyph;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 617 */     return this.name;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 623 */     this.face.dispose();
/* 624 */     this.library.dispose();
/*     */   }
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
/*     */   public static void setMaxTextureSize(int texSize) {
/* 640 */     maxTextureSize = texSize;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int getMaxTextureSize() {
/* 646 */     return maxTextureSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class FreeTypeBitmapFontData
/*     */     extends BitmapFont.BitmapFontData
/*     */     implements Disposable
/*     */   {
/*     */     public Array<TextureRegion> regions;
/*     */     
/*     */     FreeTypeFontGenerator generator;
/*     */     
/*     */     FreeTypeFontGenerator.FreeTypeFontParameter parameter;
/*     */     
/*     */     FreeType.Stroker stroker;
/*     */     PixmapPacker packer;
/*     */     Array<BitmapFont.Glyph> glyphs;
/*     */     private boolean dirty;
/*     */     
/*     */     public BitmapFont.Glyph getGlyph(char ch) {
/* 666 */       BitmapFont.Glyph glyph = super.getGlyph(ch);
/* 667 */       if (glyph == null && this.generator != null) {
/* 668 */         this.generator.setPixelSizes(0, this.parameter.size);
/* 669 */         float baseline = ((this.flipped ? -this.ascent : this.ascent) + this.capHeight) / this.scaleY;
/* 670 */         glyph = this.generator.createGlyph(ch, this, this.parameter, this.stroker, baseline, this.packer);
/* 671 */         if (glyph == null) return this.missingGlyph;
/*     */         
/* 673 */         setGlyphRegion(glyph, (TextureRegion)this.regions.get(glyph.page));
/* 674 */         setGlyph(ch, glyph);
/* 675 */         this.glyphs.add(glyph);
/* 676 */         this.dirty = true;
/*     */         
/* 678 */         FreeType.Face face = this.generator.face;
/* 679 */         if (this.parameter.kerning) {
/* 680 */           int glyphIndex = face.getCharIndex(ch);
/* 681 */           for (int i = 0, n = this.glyphs.size; i < n; i++) {
/* 682 */             BitmapFont.Glyph other = (BitmapFont.Glyph)this.glyphs.get(i);
/* 683 */             int otherIndex = face.getCharIndex(other.id);
/*     */             
/* 685 */             int kerning = face.getKerning(glyphIndex, otherIndex, 0);
/* 686 */             if (kerning != 0) glyph.setKerning(other.id, FreeType.toInt(kerning));
/*     */             
/* 688 */             kerning = face.getKerning(otherIndex, glyphIndex, 0);
/* 689 */             if (kerning != 0) other.setKerning(ch, FreeType.toInt(kerning)); 
/*     */           } 
/*     */         } 
/*     */       } 
/* 693 */       return glyph;
/*     */     }
/*     */     
/*     */     public void getGlyphs(GlyphLayout.GlyphRun run, CharSequence str, int start, int end, BitmapFont.Glyph lastGlyph) {
/* 697 */       if (this.packer != null) this.packer.setPackToTexture(true); 
/* 698 */       super.getGlyphs(run, str, start, end, lastGlyph);
/* 699 */       if (this.dirty) {
/* 700 */         this.dirty = false;
/* 701 */         this.packer.updateTextureRegions(this.regions, this.parameter.minFilter, this.parameter.magFilter, this.parameter.genMipMaps);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void dispose() {
/* 707 */       if (this.stroker != null) this.stroker.dispose(); 
/* 708 */       if (this.packer != null) this.packer.dispose();
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   public enum Hinting
/*     */   {
/* 715 */     None,
/*     */     
/* 717 */     Slight,
/*     */     
/* 719 */     Medium,
/*     */     
/* 721 */     Full,
/*     */     
/* 723 */     AutoSlight,
/*     */     
/* 725 */     AutoMedium,
/*     */     
/* 727 */     AutoFull;
/*     */   }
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
/*     */   public static class FreeTypeFontParameter
/*     */   {
/* 742 */     public int size = 16;
/*     */     
/*     */     public boolean mono;
/*     */     
/* 746 */     public FreeTypeFontGenerator.Hinting hinting = FreeTypeFontGenerator.Hinting.AutoMedium;
/*     */     
/* 748 */     public Color color = Color.WHITE;
/*     */     
/* 750 */     public float gamma = 1.8F;
/*     */     
/* 752 */     public int renderCount = 2;
/*     */     
/* 754 */     public float borderWidth = 0.0F;
/*     */     
/* 756 */     public Color borderColor = Color.BLACK;
/*     */     
/*     */     public boolean borderStraight = false;
/*     */     
/* 760 */     public float borderGamma = 1.8F;
/*     */     
/* 762 */     public int shadowOffsetX = 0;
/*     */     
/* 764 */     public int shadowOffsetY = 0;
/*     */ 
/*     */     
/* 767 */     public Color shadowColor = new Color(0.0F, 0.0F, 0.0F, 0.75F); public int spaceX;
/*     */     public int spaceY;
/*     */     public int padTop;
/*     */     public int padLeft;
/*     */     public int padBottom;
/*     */     public int padRight;
/* 773 */     public String characters = "\000ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890\"!`?'.,;:()[]{}<>|/@\\^$€-%+=#_&~* ¡¢£¤¥¦§¨©ª«¬­®¯°±²³´µ¶·¸¹º»¼½¾¿ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚÛÜÝÞßàáâãäåæçèéêëìíîïðñòóôõö÷øùúûüýþÿ";
/*     */ 
/*     */     
/*     */     public boolean kerning = true;
/*     */     
/* 778 */     public PixmapPacker packer = null;
/*     */     
/*     */     public boolean flip = false;
/*     */     
/*     */     public boolean genMipMaps = false;
/*     */     
/* 784 */     public Texture.TextureFilter minFilter = Texture.TextureFilter.Nearest;
/*     */     
/* 786 */     public Texture.TextureFilter magFilter = Texture.TextureFilter.Nearest;
/*     */     public boolean incremental;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\freetype\FreeTypeFontGenerator.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */