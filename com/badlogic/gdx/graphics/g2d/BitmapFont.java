/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.FloatArray;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.StreamUtils;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.InputStreamReader;
/*     */ import java.util.StringTokenizer;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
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
/*     */ public class BitmapFont
/*     */   implements Disposable
/*     */ {
/*     */   private static final int LOG2_PAGE_SIZE = 9;
/*     */   private static final int PAGE_SIZE = 512;
/*     */   private static final int PAGES = 128;
/*     */   final BitmapFontData data;
/*     */   Array<TextureRegion> regions;
/*     */   private final BitmapFontCache cache;
/*     */   private boolean flipped;
/*     */   boolean integer;
/*     */   private boolean ownsTexture;
/*     */   
/*     */   public BitmapFont() {
/*  72 */     this(Gdx.files.classpath("com/badlogic/gdx/utils/arial-15.fnt"), Gdx.files.classpath("com/badlogic/gdx/utils/arial-15.png"), false, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BitmapFont(boolean flip) {
/*  80 */     this(Gdx.files.classpath("com/badlogic/gdx/utils/arial-15.fnt"), Gdx.files.classpath("com/badlogic/gdx/utils/arial-15.png"), flip, true);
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
/*     */   public BitmapFont(FileHandle fontFile, TextureRegion region) {
/*  93 */     this(fontFile, region, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BitmapFont(FileHandle fontFile, TextureRegion region, boolean flip) {
/* 103 */     this(new BitmapFontData(fontFile, flip), region, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BitmapFont(FileHandle fontFile) {
/* 109 */     this(fontFile, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BitmapFont(FileHandle fontFile, boolean flip) {
/* 116 */     this(new BitmapFontData(fontFile, flip), (TextureRegion)null, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BitmapFont(FileHandle fontFile, FileHandle imageFile, boolean flip) {
/* 123 */     this(fontFile, imageFile, flip, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BitmapFont(FileHandle fontFile, FileHandle imageFile, boolean flip, boolean integer) {
/* 131 */     this(new BitmapFontData(fontFile, flip), new TextureRegion(new Texture(imageFile, false)), integer);
/* 132 */     this.ownsTexture = true;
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
/*     */   public BitmapFont(BitmapFontData data, TextureRegion region, boolean integer) {
/* 144 */     this(data, (region != null) ? Array.with((Object[])new TextureRegion[] { region }, ) : null, integer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BitmapFont(BitmapFontData data, Array<TextureRegion> pageRegions, boolean integer) {
/* 152 */     this.flipped = data.flipped;
/* 153 */     this.data = data;
/* 154 */     this.integer = integer;
/*     */     
/* 156 */     if (pageRegions == null || pageRegions.size == 0) {
/* 157 */       if (data.imagePaths == null) {
/* 158 */         throw new IllegalArgumentException("If no regions are specified, the font data must have an images path.");
/*     */       }
/*     */       
/* 161 */       int n = data.imagePaths.length;
/* 162 */       this.regions = new Array(n);
/* 163 */       for (int i = 0; i < n; i++) {
/*     */         FileHandle file;
/* 165 */         if (data.fontFile == null) {
/* 166 */           file = Gdx.files.internal(data.imagePaths[i]);
/*     */         } else {
/* 168 */           file = Gdx.files.getFileHandle(data.imagePaths[i], data.fontFile.type());
/* 169 */         }  this.regions.add(new TextureRegion(new Texture(file, false)));
/*     */       } 
/* 171 */       this.ownsTexture = true;
/*     */     } else {
/* 173 */       this.regions = pageRegions;
/* 174 */       this.ownsTexture = false;
/*     */     } 
/*     */     
/* 177 */     this.cache = newFontCache();
/*     */     
/* 179 */     load(data);
/*     */   }
/*     */   
/*     */   protected void load(BitmapFontData data) {
/* 183 */     for (Glyph[] page : data.glyphs) {
/* 184 */       if (page != null)
/* 185 */         for (Glyph glyph : page) {
/* 186 */           if (glyph != null) data.setGlyphRegion(glyph, (TextureRegion)this.regions.get(glyph.page)); 
/*     */         }  
/* 188 */     }  if (data.missingGlyph != null) data.setGlyphRegion(data.missingGlyph, (TextureRegion)this.regions.get(data.missingGlyph.page));
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public GlyphLayout draw(Batch batch, CharSequence str, float x, float y) {
/* 194 */     this.cache.clear();
/* 195 */     GlyphLayout layout = this.cache.addText(str, x, y);
/* 196 */     this.cache.draw(batch);
/* 197 */     return layout;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public GlyphLayout draw(Batch batch, CharSequence str, float x, float y, float targetWidth, int halign, boolean wrap) {
/* 203 */     this.cache.clear();
/* 204 */     GlyphLayout layout = this.cache.addText(str, x, y, targetWidth, halign, wrap);
/* 205 */     this.cache.draw(batch);
/* 206 */     return layout;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GlyphLayout draw(Batch batch, CharSequence str, float x, float y, int start, int end, float targetWidth, int halign, boolean wrap) {
/* 213 */     this.cache.clear();
/* 214 */     GlyphLayout layout = this.cache.addText(str, x, y, start, end, targetWidth, halign, wrap);
/* 215 */     this.cache.draw(batch);
/* 216 */     return layout;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GlyphLayout draw(Batch batch, CharSequence str, float x, float y, int start, int end, float targetWidth, int halign, boolean wrap, String truncate) {
/* 223 */     this.cache.clear();
/* 224 */     GlyphLayout layout = this.cache.addText(str, x, y, start, end, targetWidth, halign, wrap, truncate);
/* 225 */     this.cache.draw(batch);
/* 226 */     return layout;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(Batch batch, GlyphLayout layout, float x, float y) {
/* 232 */     this.cache.clear();
/* 233 */     this.cache.addText(layout, x, y);
/* 234 */     this.cache.draw(batch);
/*     */   }
/*     */ 
/*     */   
/*     */   public Color getColor() {
/* 239 */     return this.cache.getColor();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColor(Color color) {
/* 244 */     this.cache.getColor().set(color);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColor(float r, float g, float b, float a) {
/* 249 */     this.cache.getColor().set(r, g, b, a);
/*     */   }
/*     */   
/*     */   public float getScaleX() {
/* 253 */     return this.data.scaleX;
/*     */   }
/*     */   
/*     */   public float getScaleY() {
/* 257 */     return this.data.scaleY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureRegion getRegion() {
/* 264 */     return (TextureRegion)this.regions.first();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Array<TextureRegion> getRegions() {
/* 270 */     return this.regions;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public TextureRegion getRegion(int index) {
/* 276 */     return (TextureRegion)this.regions.get(index);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getLineHeight() {
/* 281 */     return this.data.lineHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getSpaceXadvance() {
/* 286 */     return this.data.spaceXadvance;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getXHeight() {
/* 291 */     return this.data.xHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getCapHeight() {
/* 297 */     return this.data.capHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getAscent() {
/* 302 */     return this.data.ascent;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getDescent() {
/* 308 */     return this.data.descent;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFlipped() {
/* 313 */     return this.flipped;
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 318 */     if (this.ownsTexture) {
/* 319 */       for (int i = 0; i < this.regions.size; i++) {
/* 320 */         ((TextureRegion)this.regions.get(i)).getTexture().dispose();
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void setFixedWidthGlyphs(CharSequence glyphs) {
/* 327 */     BitmapFontData data = this.data;
/* 328 */     int maxAdvance = 0; int index, end;
/* 329 */     for (index = 0, end = glyphs.length(); index < end; index++) {
/* 330 */       Glyph g = data.getGlyph(glyphs.charAt(index));
/* 331 */       if (g != null && g.xadvance > maxAdvance) maxAdvance = g.xadvance; 
/*     */     } 
/* 333 */     for (index = 0, end = glyphs.length(); index < end; index++) {
/* 334 */       Glyph g = data.getGlyph(glyphs.charAt(index));
/* 335 */       if (g != null) {
/* 336 */         g.xoffset += (maxAdvance - g.xadvance) / 2;
/* 337 */         g.xadvance = maxAdvance;
/* 338 */         g.kerning = (byte[][])null;
/* 339 */         g.fixedWidth = true;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setUseIntegerPositions(boolean integer) {
/* 345 */     this.integer = integer;
/* 346 */     this.cache.setUseIntegerPositions(integer);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean usesIntegerPositions() {
/* 351 */     return this.integer;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BitmapFontCache getCache() {
/* 358 */     return this.cache;
/*     */   }
/*     */ 
/*     */   
/*     */   public BitmapFontData getData() {
/* 363 */     return this.data;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean ownsTexture() {
/* 368 */     return this.ownsTexture;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOwnsTexture(boolean ownsTexture) {
/* 375 */     this.ownsTexture = ownsTexture;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BitmapFontCache newFontCache() {
/* 384 */     return new BitmapFontCache(this, this.integer);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 388 */     return (this.data.name != null) ? this.data.name : super.toString();
/*     */   }
/*     */   public static class Glyph { public int id;
/*     */     public int srcX;
/*     */     public int srcY;
/*     */     public int width;
/*     */     public int height;
/*     */     public float u;
/*     */     public float v;
/*     */     public float u2;
/*     */     public float v2;
/*     */     public int xoffset;
/*     */     public int yoffset;
/*     */     public int xadvance;
/*     */     public byte[][] kerning;
/*     */     public boolean fixedWidth;
/* 404 */     public int page = 0;
/*     */     
/*     */     public int getKerning(char ch) {
/* 407 */       if (this.kerning != null) {
/* 408 */         byte[] page = this.kerning[ch >>> 9];
/* 409 */         if (page != null) return page[ch & 0x1FF]; 
/*     */       } 
/* 411 */       return 0;
/*     */     }
/*     */     
/*     */     public void setKerning(int ch, int value) {
/* 415 */       if (this.kerning == null) this.kerning = new byte[128][]; 
/* 416 */       byte[] page = this.kerning[ch >>> 9];
/* 417 */       if (page == null) this.kerning[ch >>> 9] = page = new byte[512]; 
/* 418 */       page[ch & 0x1FF] = (byte)value;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 422 */       return Character.toString((char)this.id);
/*     */     } }
/*     */ 
/*     */   
/*     */   static int indexOf(CharSequence text, char ch, int start) {
/* 427 */     int n = text.length();
/* 428 */     for (; start < n; start++) {
/* 429 */       if (text.charAt(start) == ch) return start; 
/* 430 */     }  return n;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class BitmapFontData
/*     */   {
/*     */     public String name;
/*     */     
/*     */     public String[] imagePaths;
/*     */     public FileHandle fontFile;
/*     */     public boolean flipped;
/*     */     public float padTop;
/*     */     public float padRight;
/*     */     public float padBottom;
/*     */     public float padLeft;
/*     */     public float lineHeight;
/* 446 */     public float capHeight = 1.0F;
/*     */ 
/*     */     
/*     */     public float ascent;
/*     */     
/*     */     public float descent;
/*     */     
/*     */     public float down;
/*     */     
/* 455 */     public float blankLineScale = 1.0F;
/* 456 */     public float scaleX = 1.0F; public float scaleY = 1.0F;
/*     */     
/*     */     public boolean markupEnabled;
/*     */     
/*     */     public float cursorX;
/*     */     
/* 462 */     public final BitmapFont.Glyph[][] glyphs = new BitmapFont.Glyph[128][];
/*     */ 
/*     */     
/*     */     public BitmapFont.Glyph missingGlyph;
/*     */     
/*     */     public float spaceXadvance;
/*     */     
/* 469 */     public float xHeight = 1.0F;
/*     */     
/*     */     public char[] breakChars;
/*     */     
/* 473 */     public char[] xChars = new char[] { 'x', 'e', 'a', 'o', 'n', 's', 'r', 'c', 'u', 'm', 'v', 'w', 'z' };
/* 474 */     public char[] capChars = new char[] { 'M', 'N', 'B', 'D', 'C', 'E', 'F', 'K', 'A', 'G', 'H', 'I', 'J', 'L', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z' };
/*     */ 
/*     */ 
/*     */     
/*     */     public BitmapFontData() {}
/*     */ 
/*     */ 
/*     */     
/*     */     public BitmapFontData(FileHandle fontFile, boolean flip) {
/* 483 */       this.fontFile = fontFile;
/* 484 */       this.flipped = flip;
/* 485 */       load(fontFile, flip);
/*     */     }
/*     */     
/*     */     public void load(FileHandle fontFile, boolean flip) {
/* 489 */       if (this.imagePaths != null) throw new IllegalStateException("Already loaded.");
/*     */       
/* 491 */       this.name = fontFile.nameWithoutExtension();
/*     */       
/* 493 */       BufferedReader reader = new BufferedReader(new InputStreamReader(fontFile.read()), 512);
/*     */       try {
/* 495 */         String line = reader.readLine();
/* 496 */         if (line == null) throw new GdxRuntimeException("File is empty.");
/*     */         
/* 498 */         line = line.substring(line.indexOf("padding=") + 8);
/* 499 */         String[] padding = line.substring(0, line.indexOf(' ')).split(",", 4);
/* 500 */         if (padding.length != 4) throw new GdxRuntimeException("Invalid padding."); 
/* 501 */         this.padTop = Integer.parseInt(padding[0]);
/* 502 */         this.padRight = Integer.parseInt(padding[1]);
/* 503 */         this.padBottom = Integer.parseInt(padding[2]);
/* 504 */         this.padLeft = Integer.parseInt(padding[3]);
/* 505 */         float padY = this.padTop + this.padBottom;
/*     */         
/* 507 */         line = reader.readLine();
/* 508 */         if (line == null) throw new GdxRuntimeException("Missing common header."); 
/* 509 */         String[] common = line.split(" ", 9);
/*     */ 
/*     */         
/* 512 */         if (common.length < 3) throw new GdxRuntimeException("Invalid common header.");
/*     */         
/* 514 */         if (!common[1].startsWith("lineHeight=")) throw new GdxRuntimeException("Missing: lineHeight"); 
/* 515 */         this.lineHeight = Integer.parseInt(common[1].substring(11));
/*     */         
/* 517 */         if (!common[2].startsWith("base=")) throw new GdxRuntimeException("Missing: base"); 
/* 518 */         float baseLine = Integer.parseInt(common[2].substring(5));
/*     */         
/* 520 */         int pageCount = 1;
/* 521 */         if (common.length >= 6 && common[5] != null && common[5].startsWith("pages=")) {
/*     */           try {
/* 523 */             pageCount = Math.max(1, Integer.parseInt(common[5].substring(6)));
/* 524 */           } catch (NumberFormatException numberFormatException) {}
/*     */         }
/*     */ 
/*     */         
/* 528 */         this.imagePaths = new String[pageCount];
/*     */ 
/*     */         
/* 531 */         for (int p = 0; p < pageCount; p++) {
/*     */           
/* 533 */           line = reader.readLine();
/* 534 */           if (line == null) throw new GdxRuntimeException("Missing additional page definitions.");
/*     */ 
/*     */           
/* 537 */           Matcher matcher = Pattern.compile(".*id=(\\d+)").matcher(line);
/* 538 */           if (matcher.find()) {
/* 539 */             String id = matcher.group(1);
/*     */             try {
/* 541 */               int pageID = Integer.parseInt(id);
/* 542 */               if (pageID != p) throw new GdxRuntimeException("Page IDs must be indices starting at 0: " + id); 
/* 543 */             } catch (NumberFormatException ex) {
/* 544 */               throw new GdxRuntimeException("Invalid page id: " + id, ex);
/*     */             } 
/*     */           } 
/*     */           
/* 548 */           matcher = Pattern.compile(".*file=\"?([^\"]+)\"?").matcher(line);
/* 549 */           if (!matcher.find()) throw new GdxRuntimeException("Missing: file"); 
/* 550 */           String fileName = matcher.group(1);
/*     */           
/* 552 */           this.imagePaths[p] = fontFile.parent().child(fileName).path().replaceAll("\\\\", "/");
/*     */         } 
/* 554 */         this.descent = 0.0F;
/*     */         
/*     */         while (true) {
/* 557 */           line = reader.readLine();
/* 558 */           if (line == null || 
/* 559 */             line.startsWith("kernings ") || 
/* 560 */             line.startsWith("metrics "))
/* 561 */             break;  if (!line.startsWith("char "))
/*     */             continue; 
/* 563 */           BitmapFont.Glyph glyph = new BitmapFont.Glyph();
/*     */           
/* 565 */           StringTokenizer tokens = new StringTokenizer(line, " =");
/* 566 */           tokens.nextToken();
/* 567 */           tokens.nextToken();
/* 568 */           int ch = Integer.parseInt(tokens.nextToken());
/* 569 */           if (ch <= 0) {
/* 570 */             this.missingGlyph = glyph;
/* 571 */           } else if (ch <= 65535) {
/* 572 */             setGlyph(ch, glyph);
/*     */           } else {
/*     */             continue;
/* 575 */           }  glyph.id = ch;
/* 576 */           tokens.nextToken();
/* 577 */           glyph.srcX = Integer.parseInt(tokens.nextToken());
/* 578 */           tokens.nextToken();
/* 579 */           glyph.srcY = Integer.parseInt(tokens.nextToken());
/* 580 */           tokens.nextToken();
/* 581 */           glyph.width = Integer.parseInt(tokens.nextToken());
/* 582 */           tokens.nextToken();
/* 583 */           glyph.height = Integer.parseInt(tokens.nextToken());
/* 584 */           tokens.nextToken();
/* 585 */           glyph.xoffset = Integer.parseInt(tokens.nextToken());
/* 586 */           tokens.nextToken();
/* 587 */           if (flip) {
/* 588 */             glyph.yoffset = Integer.parseInt(tokens.nextToken());
/*     */           } else {
/* 590 */             glyph.yoffset = -(glyph.height + Integer.parseInt(tokens.nextToken()));
/* 591 */           }  tokens.nextToken();
/* 592 */           glyph.xadvance = Integer.parseInt(tokens.nextToken());
/*     */ 
/*     */           
/* 595 */           if (tokens.hasMoreTokens()) tokens.nextToken(); 
/* 596 */           if (tokens.hasMoreTokens()) {
/*     */             try {
/* 598 */               glyph.page = Integer.parseInt(tokens.nextToken());
/* 599 */             } catch (NumberFormatException numberFormatException) {}
/*     */           }
/*     */ 
/*     */           
/* 603 */           if (glyph.width > 0 && glyph.height > 0) this.descent = Math.min(baseLine + glyph.yoffset, this.descent); 
/*     */         } 
/* 605 */         this.descent += this.padBottom;
/*     */         
/*     */         while (true) {
/* 608 */           line = reader.readLine();
/* 609 */           if (line == null || 
/* 610 */             !line.startsWith("kerning "))
/*     */             break; 
/* 612 */           StringTokenizer tokens = new StringTokenizer(line, " =");
/* 613 */           tokens.nextToken();
/* 614 */           tokens.nextToken();
/* 615 */           int first = Integer.parseInt(tokens.nextToken());
/* 616 */           tokens.nextToken();
/* 617 */           int second = Integer.parseInt(tokens.nextToken());
/* 618 */           if (first < 0 || first > 65535 || second < 0 || second > 65535)
/* 619 */             continue;  BitmapFont.Glyph glyph = getGlyph((char)first);
/* 620 */           tokens.nextToken();
/* 621 */           int amount = Integer.parseInt(tokens.nextToken());
/* 622 */           if (glyph != null) {
/* 623 */             glyph.setKerning(second, amount);
/*     */           }
/*     */         } 
/*     */         
/* 627 */         boolean hasMetricsOverride = false;
/* 628 */         float overrideAscent = 0.0F;
/* 629 */         float overrideDescent = 0.0F;
/* 630 */         float overrideDown = 0.0F;
/* 631 */         float overrideCapHeight = 0.0F;
/* 632 */         float overrideLineHeight = 0.0F;
/* 633 */         float overrideSpaceXAdvance = 0.0F;
/* 634 */         float overrideXHeight = 0.0F;
/*     */ 
/*     */         
/* 637 */         if (line != null && line.startsWith("metrics ")) {
/*     */           
/* 639 */           hasMetricsOverride = true;
/*     */           
/* 641 */           StringTokenizer tokens = new StringTokenizer(line, " =");
/* 642 */           tokens.nextToken();
/* 643 */           tokens.nextToken();
/* 644 */           overrideAscent = Float.parseFloat(tokens.nextToken());
/* 645 */           tokens.nextToken();
/* 646 */           overrideDescent = Float.parseFloat(tokens.nextToken());
/* 647 */           tokens.nextToken();
/* 648 */           overrideDown = Float.parseFloat(tokens.nextToken());
/* 649 */           tokens.nextToken();
/* 650 */           overrideCapHeight = Float.parseFloat(tokens.nextToken());
/* 651 */           tokens.nextToken();
/* 652 */           overrideLineHeight = Float.parseFloat(tokens.nextToken());
/* 653 */           tokens.nextToken();
/* 654 */           overrideSpaceXAdvance = Float.parseFloat(tokens.nextToken());
/* 655 */           tokens.nextToken();
/* 656 */           overrideXHeight = Float.parseFloat(tokens.nextToken());
/*     */         } 
/*     */         
/* 659 */         BitmapFont.Glyph spaceGlyph = getGlyph(' ');
/* 660 */         if (spaceGlyph == null) {
/* 661 */           spaceGlyph = new BitmapFont.Glyph();
/* 662 */           spaceGlyph.id = 32;
/* 663 */           BitmapFont.Glyph xadvanceGlyph = getGlyph('l');
/* 664 */           if (xadvanceGlyph == null) xadvanceGlyph = getFirstGlyph(); 
/* 665 */           spaceGlyph.xadvance = xadvanceGlyph.xadvance;
/* 666 */           setGlyph(32, spaceGlyph);
/*     */         } 
/* 668 */         if (spaceGlyph.width == 0) {
/* 669 */           spaceGlyph.width = (int)(this.padLeft + spaceGlyph.xadvance + this.padRight);
/* 670 */           spaceGlyph.xoffset = (int)-this.padLeft;
/*     */         } 
/* 672 */         this.spaceXadvance = spaceGlyph.xadvance;
/*     */         
/* 674 */         BitmapFont.Glyph xGlyph = null;
/* 675 */         for (char xChar : this.xChars) {
/* 676 */           xGlyph = getGlyph(xChar);
/* 677 */           if (xGlyph != null)
/*     */             break; 
/* 679 */         }  if (xGlyph == null) xGlyph = getFirstGlyph(); 
/* 680 */         this.xHeight = xGlyph.height - padY;
/*     */         
/* 682 */         BitmapFont.Glyph capGlyph = null;
/* 683 */         for (char capChar : this.capChars) {
/* 684 */           capGlyph = getGlyph(capChar);
/* 685 */           if (capGlyph != null)
/*     */             break; 
/* 687 */         }  if (capGlyph == null) {
/* 688 */           for (BitmapFont.Glyph[] page : this.glyphs) {
/* 689 */             if (page != null)
/* 690 */               for (BitmapFont.Glyph glyph : page) {
/* 691 */                 if (glyph != null && glyph.height != 0 && glyph.width != 0)
/* 692 */                   this.capHeight = Math.max(this.capHeight, glyph.height); 
/*     */               }  
/*     */           } 
/*     */         } else {
/* 696 */           this.capHeight = capGlyph.height;
/* 697 */         }  this.capHeight -= padY;
/*     */         
/* 699 */         this.ascent = baseLine - this.capHeight;
/* 700 */         this.down = -this.lineHeight;
/* 701 */         if (flip) {
/* 702 */           this.ascent = -this.ascent;
/* 703 */           this.down = -this.down;
/*     */         } 
/*     */         
/* 706 */         if (hasMetricsOverride) {
/* 707 */           this.ascent = overrideAscent;
/* 708 */           this.descent = overrideDescent;
/* 709 */           this.down = overrideDown;
/* 710 */           this.capHeight = overrideCapHeight;
/* 711 */           this.lineHeight = overrideLineHeight;
/* 712 */           this.spaceXadvance = overrideSpaceXAdvance;
/* 713 */           this.xHeight = overrideXHeight;
/*     */         }
/*     */       
/* 716 */       } catch (Exception ex) {
/* 717 */         throw new GdxRuntimeException("Error loading font file: " + fontFile, ex);
/*     */       } finally {
/* 719 */         StreamUtils.closeQuietly(reader);
/*     */       } 
/*     */     }
/*     */     
/*     */     public void setGlyphRegion(BitmapFont.Glyph glyph, TextureRegion region) {
/* 724 */       Texture texture = region.getTexture();
/* 725 */       float invTexWidth = 1.0F / texture.getWidth();
/* 726 */       float invTexHeight = 1.0F / texture.getHeight();
/*     */       
/* 728 */       float offsetX = 0.0F, offsetY = 0.0F;
/* 729 */       float u = region.u;
/* 730 */       float v = region.v;
/* 731 */       float regionWidth = region.getRegionWidth();
/* 732 */       float regionHeight = region.getRegionHeight();
/* 733 */       if (region instanceof TextureAtlas.AtlasRegion) {
/*     */         
/* 735 */         TextureAtlas.AtlasRegion atlasRegion = (TextureAtlas.AtlasRegion)region;
/* 736 */         offsetX = atlasRegion.offsetX;
/* 737 */         offsetY = (atlasRegion.originalHeight - atlasRegion.packedHeight) - atlasRegion.offsetY;
/*     */       } 
/*     */       
/* 740 */       float x = glyph.srcX;
/* 741 */       float x2 = (glyph.srcX + glyph.width);
/* 742 */       float y = glyph.srcY;
/* 743 */       float y2 = (glyph.srcY + glyph.height);
/*     */ 
/*     */ 
/*     */       
/* 747 */       if (offsetX > 0.0F) {
/* 748 */         x -= offsetX;
/* 749 */         if (x < 0.0F) {
/* 750 */           glyph.width = (int)(glyph.width + x);
/* 751 */           glyph.xoffset = (int)(glyph.xoffset - x);
/* 752 */           x = 0.0F;
/*     */         } 
/* 754 */         x2 -= offsetX;
/* 755 */         if (x2 > regionWidth) {
/* 756 */           glyph.width = (int)(glyph.width - x2 - regionWidth);
/* 757 */           x2 = regionWidth;
/*     */         } 
/*     */       } 
/* 760 */       if (offsetY > 0.0F) {
/* 761 */         y -= offsetY;
/* 762 */         if (y < 0.0F) {
/* 763 */           glyph.height = (int)(glyph.height + y);
/* 764 */           if (glyph.height < 0) glyph.height = 0; 
/* 765 */           y = 0.0F;
/*     */         } 
/* 767 */         y2 -= offsetY;
/* 768 */         if (y2 > regionHeight) {
/* 769 */           float amount = y2 - regionHeight;
/* 770 */           glyph.height = (int)(glyph.height - amount);
/* 771 */           glyph.yoffset = (int)(glyph.yoffset + amount);
/* 772 */           y2 = regionHeight;
/*     */         } 
/*     */       } 
/*     */       
/* 776 */       glyph.u = u + x * invTexWidth;
/* 777 */       glyph.u2 = u + x2 * invTexWidth;
/* 778 */       if (this.flipped) {
/* 779 */         glyph.v = v + y * invTexHeight;
/* 780 */         glyph.v2 = v + y2 * invTexHeight;
/*     */       } else {
/* 782 */         glyph.v2 = v + y * invTexHeight;
/* 783 */         glyph.v = v + y2 * invTexHeight;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void setLineHeight(float height) {
/* 789 */       this.lineHeight = height * this.scaleY;
/* 790 */       this.down = this.flipped ? this.lineHeight : -this.lineHeight;
/*     */     }
/*     */     
/*     */     public void setGlyph(int ch, BitmapFont.Glyph glyph) {
/* 794 */       BitmapFont.Glyph[] page = this.glyphs[ch / 512];
/* 795 */       if (page == null) this.glyphs[ch / 512] = page = new BitmapFont.Glyph[512]; 
/* 796 */       page[ch & 0x1FF] = glyph;
/*     */     }
/*     */     
/*     */     public BitmapFont.Glyph getFirstGlyph() {
/* 800 */       for (BitmapFont.Glyph[] page : this.glyphs) {
/* 801 */         if (page != null) {
/* 802 */           BitmapFont.Glyph[] arrayOfGlyph; int i; byte b; for (arrayOfGlyph = page, i = arrayOfGlyph.length, b = 0; b < i; ) { BitmapFont.Glyph glyph = arrayOfGlyph[b];
/* 803 */             if (glyph == null || glyph.height == 0 || glyph.width == 0) { b++; continue; }
/* 804 */              return glyph; }
/*     */         
/*     */         } 
/* 807 */       }  throw new GdxRuntimeException("No glyphs found.");
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean hasGlyph(char ch) {
/* 812 */       if (this.missingGlyph != null) return true; 
/* 813 */       return (getGlyph(ch) != null);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public BitmapFont.Glyph getGlyph(char ch) {
/* 820 */       BitmapFont.Glyph[] page = this.glyphs[ch / 512];
/* 821 */       if (page != null) return page[ch & 0x1FF]; 
/* 822 */       return null;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void getGlyphs(GlyphLayout.GlyphRun run, CharSequence str, int start, int end, BitmapFont.Glyph lastGlyph) {
/* 830 */       int max = end - start;
/* 831 */       if (max == 0)
/* 832 */         return;  boolean markupEnabled = this.markupEnabled;
/* 833 */       float scaleX = this.scaleX;
/* 834 */       Array<BitmapFont.Glyph> glyphs = run.glyphs;
/* 835 */       FloatArray xAdvances = run.xAdvances;
/*     */ 
/*     */       
/* 838 */       glyphs.ensureCapacity(max);
/* 839 */       run.xAdvances.ensureCapacity(max + 1);
/*     */       while (true) {
/*     */         while (true) {
/* 842 */           char ch = str.charAt(start++);
/* 843 */           if (ch == '\r')
/* 844 */             break;  BitmapFont.Glyph glyph = getGlyph(ch);
/* 845 */           if (glyph == null) {
/* 846 */             if (this.missingGlyph == null)
/* 847 */               break;  glyph = this.missingGlyph;
/*     */           } 
/* 849 */           glyphs.add(glyph);
/* 850 */           xAdvances.add((lastGlyph == null) ? (glyph.fixedWidth ? 0.0F : (-glyph.xoffset * scaleX - this.padLeft)) : ((lastGlyph.xadvance + lastGlyph
/*     */               
/* 852 */               .getKerning(ch)) * scaleX));
/* 853 */           lastGlyph = glyph;
/*     */ 
/*     */           
/* 856 */           if (markupEnabled && ch == '[' && start < end && str.charAt(start) == '[') start++;  break;
/* 857 */         }  if (start >= end) {
/* 858 */           if (lastGlyph != null) {
/* 859 */             float lastGlyphWidth = lastGlyph.fixedWidth ? (lastGlyph.xadvance * scaleX) : ((lastGlyph.width + lastGlyph.xoffset) * scaleX - this.padRight);
/*     */             
/* 861 */             xAdvances.add(lastGlyphWidth);
/*     */           } 
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     }
/*     */     public int getWrapIndex(Array<BitmapFont.Glyph> glyphs, int start) {
/* 868 */       int i = start - 1;
/* 869 */       Object[] glyphsItems = glyphs.items;
/* 870 */       char ch = (char)((BitmapFont.Glyph)glyphsItems[i]).id;
/* 871 */       if (isWhitespace(ch)) return i; 
/* 872 */       if (isBreakChar(ch)) i--; 
/* 873 */       for (; i > 0; i--) {
/* 874 */         ch = (char)((BitmapFont.Glyph)glyphsItems[i]).id;
/* 875 */         if (isWhitespace(ch) || isBreakChar(ch)) return i + 1; 
/*     */       } 
/* 877 */       return 0;
/*     */     }
/*     */     
/*     */     public boolean isBreakChar(char c) {
/* 881 */       if (this.breakChars == null) return false; 
/* 882 */       for (char br : this.breakChars) {
/* 883 */         if (c == br) return true; 
/* 884 */       }  return false;
/*     */     }
/*     */     
/*     */     public boolean isWhitespace(char c) {
/* 888 */       switch (c) {
/*     */         case '\t':
/*     */         case '\n':
/*     */         case '\r':
/*     */         case ' ':
/* 893 */           return true;
/*     */       } 
/* 895 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public String getImagePath(int index) {
/* 901 */       return this.imagePaths[index];
/*     */     }
/*     */     
/*     */     public String[] getImagePaths() {
/* 905 */       return this.imagePaths;
/*     */     }
/*     */     
/*     */     public FileHandle getFontFile() {
/* 909 */       return this.fontFile;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void setScale(float scaleX, float scaleY) {
/* 918 */       if (scaleX == 0.0F) throw new IllegalArgumentException("scaleX cannot be 0."); 
/* 919 */       if (scaleY == 0.0F) throw new IllegalArgumentException("scaleY cannot be 0."); 
/* 920 */       float x = scaleX / this.scaleX;
/* 921 */       float y = scaleY / this.scaleY;
/* 922 */       this.lineHeight *= y;
/* 923 */       this.spaceXadvance *= x;
/* 924 */       this.xHeight *= y;
/* 925 */       this.capHeight *= y;
/* 926 */       this.ascent *= y;
/* 927 */       this.descent *= y;
/* 928 */       this.down *= y;
/* 929 */       this.padLeft *= x;
/* 930 */       this.padRight *= x;
/* 931 */       this.padTop *= y;
/* 932 */       this.padBottom *= y;
/* 933 */       this.scaleX = scaleX;
/* 934 */       this.scaleY = scaleY;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void setScale(float scaleXY) {
/* 941 */       setScale(scaleXY, scaleXY);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void scale(float amount) {
/* 948 */       setScale(this.scaleX + amount, this.scaleY + amount);
/*     */     }
/*     */     
/*     */     public String toString() {
/* 952 */       return (this.name != null) ? this.name : super.toString();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\BitmapFont.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */