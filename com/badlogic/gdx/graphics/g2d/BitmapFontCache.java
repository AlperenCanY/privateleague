/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.FloatArray;
/*     */ import com.badlogic.gdx.utils.IntArray;
/*     */ import com.badlogic.gdx.utils.NumberUtils;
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
/*     */ public class BitmapFontCache
/*     */ {
/*  36 */   private static final Color tempColor = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*     */   
/*     */   private final BitmapFont font;
/*     */   private boolean integer;
/*  40 */   private final Array<GlyphLayout> layouts = new Array();
/*  41 */   private final Array<GlyphLayout> pooledLayouts = new Array();
/*     */   
/*     */   private int glyphCount;
/*  44 */   private final Color color = new Color(1.0F, 1.0F, 1.0F, 1.0F);
/*     */   
/*     */   private float x;
/*     */   
/*     */   private float y;
/*     */   
/*     */   private float currentTint;
/*     */   
/*     */   private float[][] pageVertices;
/*     */   private int[] idx;
/*     */   private IntArray[] pageGlyphIndices;
/*     */   private int[] tempGlyphCount;
/*     */   
/*     */   public BitmapFontCache(BitmapFont font) {
/*  58 */     this(font, font.usesIntegerPositions());
/*     */   }
/*     */ 
/*     */   
/*     */   public BitmapFontCache(BitmapFont font, boolean integer) {
/*  63 */     this.font = font;
/*  64 */     this.integer = integer;
/*     */     
/*  66 */     int pageCount = font.regions.size;
/*  67 */     if (pageCount == 0) throw new IllegalArgumentException("The specified font must contain at least one texture page.");
/*     */     
/*  69 */     this.pageVertices = new float[pageCount][];
/*  70 */     this.idx = new int[pageCount];
/*  71 */     if (pageCount > 1) {
/*     */       
/*  73 */       this.pageGlyphIndices = new IntArray[pageCount];
/*  74 */       for (int i = 0, n = this.pageGlyphIndices.length; i < n; i++)
/*  75 */         this.pageGlyphIndices[i] = new IntArray(); 
/*     */     } 
/*  77 */     this.tempGlyphCount = new int[pageCount];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPosition(float x, float y) {
/*  84 */     translate(x - this.x, y - this.y);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void translate(float xAmount, float yAmount) {
/*  91 */     if (xAmount == 0.0F && yAmount == 0.0F)
/*  92 */       return;  if (this.integer) {
/*  93 */       xAmount = Math.round(xAmount);
/*  94 */       yAmount = Math.round(yAmount);
/*     */     } 
/*  96 */     this.x += xAmount;
/*  97 */     this.y += yAmount;
/*     */     
/*  99 */     float[][] pageVertices = this.pageVertices;
/* 100 */     for (int i = 0, n = pageVertices.length; i < n; i++) {
/* 101 */       float[] vertices = pageVertices[i];
/* 102 */       for (int ii = 0, nn = this.idx[i]; ii < nn; ii += 5) {
/* 103 */         vertices[ii] = vertices[ii] + xAmount;
/* 104 */         vertices[ii + 1] = vertices[ii + 1] + yAmount;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void tint(Color tint) {
/* 111 */     float newTint = tint.toFloatBits();
/* 112 */     if (this.currentTint == newTint)
/* 113 */       return;  this.currentTint = newTint;
/*     */     
/* 115 */     int[] tempGlyphCount = this.tempGlyphCount; int i, n;
/* 116 */     for (i = 0, n = tempGlyphCount.length; i < n; i++) {
/* 117 */       tempGlyphCount[i] = 0;
/*     */     }
/* 119 */     for (i = 0, n = this.layouts.size; i < n; i++) {
/* 120 */       GlyphLayout layout = (GlyphLayout)this.layouts.get(i);
/* 121 */       for (int ii = 0, nn = layout.runs.size; ii < nn; ii++) {
/* 122 */         GlyphLayout.GlyphRun run = (GlyphLayout.GlyphRun)layout.runs.get(ii);
/* 123 */         Array<BitmapFont.Glyph> glyphs = run.glyphs;
/* 124 */         float colorFloat = tempColor.set(run.color).mul(tint).toFloatBits();
/* 125 */         for (int iii = 0, nnn = glyphs.size; iii < nnn; iii++) {
/* 126 */           BitmapFont.Glyph glyph = (BitmapFont.Glyph)glyphs.get(iii);
/* 127 */           int page = glyph.page;
/* 128 */           int offset = tempGlyphCount[page] * 20 + 2;
/* 129 */           tempGlyphCount[page] = tempGlyphCount[page] + 1;
/* 130 */           float[] vertices = this.pageVertices[page];
/* 131 */           for (int v = 0; v < 20; v += 5) {
/* 132 */             vertices[offset + v] = colorFloat;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setAlphas(float alpha) {
/* 140 */     int alphaBits = (int)(254.0F * alpha) << 24;
/* 141 */     float prev = 0.0F, newColor = 0.0F;
/* 142 */     for (int j = 0, length = this.pageVertices.length; j < length; j++) {
/* 143 */       float[] vertices = this.pageVertices[j];
/* 144 */       for (int i = 2, n = this.idx[j]; i < n; i += 5) {
/* 145 */         float c = vertices[i];
/* 146 */         if (c == prev && i != 2) {
/* 147 */           vertices[i] = newColor;
/*     */         } else {
/* 149 */           prev = c;
/* 150 */           int rgba = NumberUtils.floatToIntColor(c);
/* 151 */           rgba = rgba & 0xFFFFFF | alphaBits;
/* 152 */           newColor = NumberUtils.intToFloatColor(rgba);
/* 153 */           vertices[i] = newColor;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColors(float color) {
/* 161 */     for (int j = 0, length = this.pageVertices.length; j < length; j++) {
/* 162 */       float[] vertices = this.pageVertices[j];
/* 163 */       for (int i = 2, n = this.idx[j]; i < n; i += 5) {
/* 164 */         vertices[i] = color;
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setColors(Color tint) {
/* 170 */     setColors(tint.toFloatBits());
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColors(float r, float g, float b, float a) {
/* 175 */     int intBits = (int)(255.0F * a) << 24 | (int)(255.0F * b) << 16 | (int)(255.0F * g) << 8 | (int)(255.0F * r);
/* 176 */     setColors(NumberUtils.intToFloatColor(intBits));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColors(Color tint, int start, int end) {
/* 182 */     setColors(tint.toFloatBits(), start, end);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColors(float color, int start, int end) {
/* 188 */     if (this.pageVertices.length == 1) {
/* 189 */       float[] vertices = this.pageVertices[0];
/* 190 */       for (int j = start * 20 + 2, n = Math.min(end * 20, this.idx[0]); j < n; j += 5) {
/* 191 */         vertices[j] = color;
/*     */       }
/*     */       return;
/*     */     } 
/* 195 */     int pageCount = this.pageVertices.length;
/* 196 */     for (int i = 0; i < pageCount; i++) {
/* 197 */       float[] vertices = this.pageVertices[i];
/* 198 */       IntArray glyphIndices = this.pageGlyphIndices[i];
/*     */       
/* 200 */       for (int j = 0, n = glyphIndices.size; j < n; j++) {
/* 201 */         int glyphIndex = glyphIndices.items[j];
/*     */ 
/*     */         
/* 204 */         if (glyphIndex >= end) {
/*     */           break;
/*     */         }
/* 207 */         if (glyphIndex >= start) {
/* 208 */           for (int off = 0; off < 20; off += 5) {
/* 209 */             vertices[off + j * 20 + 2] = color;
/*     */           }
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Color getColor() {
/* 218 */     return this.color;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColor(Color color) {
/* 223 */     this.color.set(color);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setColor(float r, float g, float b, float a) {
/* 228 */     this.color.set(r, g, b, a);
/*     */   }
/*     */   
/*     */   public void draw(Batch spriteBatch) {
/* 232 */     Array<TextureRegion> regions = this.font.getRegions();
/* 233 */     for (int j = 0, n = this.pageVertices.length; j < n; j++) {
/* 234 */       if (this.idx[j] > 0) {
/* 235 */         float[] vertices = this.pageVertices[j];
/* 236 */         spriteBatch.draw(((TextureRegion)regions.get(j)).getTexture(), vertices, 0, this.idx[j]);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void draw(Batch spriteBatch, int start, int end) {
/* 242 */     if (this.pageVertices.length == 1) {
/* 243 */       spriteBatch.draw(this.font.getRegion().getTexture(), this.pageVertices[0], start * 20, (end - start) * 20);
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/* 248 */     Array<TextureRegion> regions = this.font.getRegions();
/* 249 */     for (int i = 0, pageCount = this.pageVertices.length; i < pageCount; i++) {
/* 250 */       int offset = -1, count = 0;
/*     */ 
/*     */       
/* 253 */       IntArray glyphIndices = this.pageGlyphIndices[i];
/* 254 */       for (int ii = 0, n = glyphIndices.size; ii < n; ii++) {
/* 255 */         int glyphIndex = glyphIndices.get(ii);
/*     */ 
/*     */         
/* 258 */         if (glyphIndex >= end) {
/*     */           break;
/*     */         }
/* 261 */         if (offset == -1 && glyphIndex >= start) offset = ii;
/*     */ 
/*     */         
/* 264 */         if (glyphIndex >= start) {
/* 265 */           count++;
/*     */         }
/*     */       } 
/*     */       
/* 269 */       if (offset != -1 && count != 0)
/*     */       {
/*     */         
/* 272 */         spriteBatch.draw(((TextureRegion)regions.get(i)).getTexture(), this.pageVertices[i], offset * 20, count * 20); } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void draw(Batch spriteBatch, float alphaModulation) {
/* 277 */     if (alphaModulation == 1.0F) {
/* 278 */       draw(spriteBatch);
/*     */       return;
/*     */     } 
/* 281 */     Color color = getColor();
/* 282 */     float oldAlpha = color.a;
/* 283 */     color.a *= alphaModulation;
/* 284 */     setColors(color);
/* 285 */     draw(spriteBatch);
/* 286 */     color.a = oldAlpha;
/* 287 */     setColors(color);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 292 */     this.x = 0.0F;
/* 293 */     this.y = 0.0F;
/* 294 */     Pools.freeAll(this.pooledLayouts, true);
/* 295 */     this.pooledLayouts.clear();
/* 296 */     this.layouts.clear();
/* 297 */     for (int i = 0, n = this.idx.length; i < n; i++) {
/* 298 */       if (this.pageGlyphIndices != null) this.pageGlyphIndices[i].clear(); 
/* 299 */       this.idx[i] = 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void requireGlyphs(GlyphLayout layout) {
/* 304 */     if (this.pageVertices.length == 1) {
/*     */       
/* 306 */       int newGlyphCount = 0;
/* 307 */       for (int i = 0, n = layout.runs.size; i < n; i++)
/* 308 */         newGlyphCount += ((GlyphLayout.GlyphRun)layout.runs.get(i)).glyphs.size; 
/* 309 */       requirePageGlyphs(0, newGlyphCount);
/*     */     } else {
/* 311 */       int[] tempGlyphCount = this.tempGlyphCount; int i, n;
/* 312 */       for (i = 0, n = tempGlyphCount.length; i < n; i++) {
/* 313 */         tempGlyphCount[i] = 0;
/*     */       }
/* 315 */       for (i = 0, n = layout.runs.size; i < n; i++) {
/* 316 */         Array<BitmapFont.Glyph> glyphs = ((GlyphLayout.GlyphRun)layout.runs.get(i)).glyphs;
/* 317 */         for (int ii = 0, nn = glyphs.size; ii < nn; ii++) {
/* 318 */           tempGlyphCount[((BitmapFont.Glyph)glyphs.get(ii)).page] = tempGlyphCount[((BitmapFont.Glyph)glyphs.get(ii)).page] + 1;
/*     */         }
/*     */       } 
/* 321 */       for (i = 0, n = tempGlyphCount.length; i < n; i++)
/* 322 */         requirePageGlyphs(i, tempGlyphCount[i]); 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void requirePageGlyphs(int page, int glyphCount) {
/* 327 */     if (this.pageGlyphIndices != null && 
/* 328 */       glyphCount > (this.pageGlyphIndices[page]).items.length) {
/* 329 */       this.pageGlyphIndices[page].ensureCapacity(glyphCount - (this.pageGlyphIndices[page]).size);
/*     */     }
/*     */     
/* 332 */     int vertexCount = this.idx[page] + glyphCount * 20;
/* 333 */     float[] vertices = this.pageVertices[page];
/* 334 */     if (vertices == null) {
/* 335 */       this.pageVertices[page] = new float[vertexCount];
/* 336 */     } else if (vertices.length < vertexCount) {
/* 337 */       float[] newVertices = new float[vertexCount];
/* 338 */       System.arraycopy(vertices, 0, newVertices, 0, this.idx[page]);
/* 339 */       this.pageVertices[page] = newVertices;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void addToCache(GlyphLayout layout, float x, float y) {
/* 345 */     int pageCount = this.font.regions.size;
/* 346 */     if (this.pageVertices.length < pageCount) {
/* 347 */       float[][] newPageVertices = new float[pageCount][];
/* 348 */       System.arraycopy(this.pageVertices, 0, newPageVertices, 0, this.pageVertices.length);
/* 349 */       this.pageVertices = newPageVertices;
/*     */       
/* 351 */       int[] newIdx = new int[pageCount];
/* 352 */       System.arraycopy(this.idx, 0, newIdx, 0, this.idx.length);
/* 353 */       this.idx = newIdx;
/*     */       
/* 355 */       IntArray[] newPageGlyphIndices = new IntArray[pageCount];
/* 356 */       int pageGlyphIndicesLength = 0;
/* 357 */       if (this.pageGlyphIndices != null) {
/* 358 */         pageGlyphIndicesLength = this.pageGlyphIndices.length;
/* 359 */         System.arraycopy(this.pageGlyphIndices, 0, newPageGlyphIndices, 0, this.pageGlyphIndices.length);
/*     */       } 
/* 361 */       for (int j = pageGlyphIndicesLength; j < pageCount; j++)
/* 362 */         newPageGlyphIndices[j] = new IntArray(); 
/* 363 */       this.pageGlyphIndices = newPageGlyphIndices;
/*     */       
/* 365 */       this.tempGlyphCount = new int[pageCount];
/*     */     } 
/*     */     
/* 368 */     this.layouts.add(layout);
/* 369 */     requireGlyphs(layout);
/* 370 */     for (int i = 0, n = layout.runs.size; i < n; i++) {
/* 371 */       GlyphLayout.GlyphRun run = (GlyphLayout.GlyphRun)layout.runs.get(i);
/* 372 */       Array<BitmapFont.Glyph> glyphs = run.glyphs;
/* 373 */       FloatArray xAdvances = run.xAdvances;
/* 374 */       float color = run.color.toFloatBits();
/* 375 */       float gx = x + run.x, gy = y + run.y;
/* 376 */       for (int ii = 0, nn = glyphs.size; ii < nn; ii++) {
/* 377 */         BitmapFont.Glyph glyph = (BitmapFont.Glyph)glyphs.get(ii);
/* 378 */         gx += xAdvances.get(ii);
/* 379 */         addGlyph(glyph, gx, gy, color);
/*     */       } 
/*     */     } 
/*     */     
/* 383 */     this.currentTint = Color.WHITE_FLOAT_BITS;
/*     */   }
/*     */   
/*     */   private void addGlyph(BitmapFont.Glyph glyph, float x, float y, float color) {
/* 387 */     float scaleX = this.font.data.scaleX, scaleY = this.font.data.scaleY;
/* 388 */     x += glyph.xoffset * scaleX;
/* 389 */     y += glyph.yoffset * scaleY;
/* 390 */     float width = glyph.width * scaleX, height = glyph.height * scaleY;
/* 391 */     float u = glyph.u, u2 = glyph.u2, v = glyph.v, v2 = glyph.v2;
/*     */     
/* 393 */     if (this.integer) {
/* 394 */       x = Math.round(x);
/* 395 */       y = Math.round(y);
/* 396 */       width = Math.round(width);
/* 397 */       height = Math.round(height);
/*     */     } 
/* 399 */     float x2 = x + width, y2 = y + height;
/*     */     
/* 401 */     int page = glyph.page;
/* 402 */     int idx = this.idx[page];
/* 403 */     this.idx[page] = this.idx[page] + 20;
/*     */     
/* 405 */     if (this.pageGlyphIndices != null) this.pageGlyphIndices[page].add(this.glyphCount++);
/*     */     
/* 407 */     float[] vertices = this.pageVertices[page];
/* 408 */     vertices[idx++] = x;
/* 409 */     vertices[idx++] = y;
/* 410 */     vertices[idx++] = color;
/* 411 */     vertices[idx++] = u;
/* 412 */     vertices[idx++] = v;
/*     */     
/* 414 */     vertices[idx++] = x;
/* 415 */     vertices[idx++] = y2;
/* 416 */     vertices[idx++] = color;
/* 417 */     vertices[idx++] = u;
/* 418 */     vertices[idx++] = v2;
/*     */     
/* 420 */     vertices[idx++] = x2;
/* 421 */     vertices[idx++] = y2;
/* 422 */     vertices[idx++] = color;
/* 423 */     vertices[idx++] = u2;
/* 424 */     vertices[idx++] = v2;
/*     */     
/* 426 */     vertices[idx++] = x2;
/* 427 */     vertices[idx++] = y;
/* 428 */     vertices[idx++] = color;
/* 429 */     vertices[idx++] = u2;
/* 430 */     vertices[idx] = v;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public GlyphLayout setText(CharSequence str, float x, float y) {
/* 436 */     clear();
/* 437 */     return addText(str, x, y, 0, str.length(), 0.0F, 8, false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public GlyphLayout setText(CharSequence str, float x, float y, float targetWidth, int halign, boolean wrap) {
/* 443 */     clear();
/* 444 */     return addText(str, x, y, 0, str.length(), targetWidth, halign, wrap);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GlyphLayout setText(CharSequence str, float x, float y, int start, int end, float targetWidth, int halign, boolean wrap) {
/* 451 */     clear();
/* 452 */     return addText(str, x, y, start, end, targetWidth, halign, wrap);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GlyphLayout setText(CharSequence str, float x, float y, int start, int end, float targetWidth, int halign, boolean wrap, String truncate) {
/* 459 */     clear();
/* 460 */     return addText(str, x, y, start, end, targetWidth, halign, wrap, truncate);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setText(GlyphLayout layout, float x, float y) {
/* 466 */     clear();
/* 467 */     addText(layout, x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public GlyphLayout addText(CharSequence str, float x, float y) {
/* 473 */     return addText(str, x, y, 0, str.length(), 0.0F, 8, false, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public GlyphLayout addText(CharSequence str, float x, float y, float targetWidth, int halign, boolean wrap) {
/* 479 */     return addText(str, x, y, 0, str.length(), targetWidth, halign, wrap, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GlyphLayout addText(CharSequence str, float x, float y, int start, int end, float targetWidth, int halign, boolean wrap) {
/* 486 */     return addText(str, x, y, start, end, targetWidth, halign, wrap, null);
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
/*     */   public GlyphLayout addText(CharSequence str, float x, float y, int start, int end, float targetWidth, int halign, boolean wrap, String truncate) {
/* 502 */     GlyphLayout layout = (GlyphLayout)Pools.obtain(GlyphLayout.class);
/* 503 */     this.pooledLayouts.add(layout);
/* 504 */     layout.setText(this.font, str, start, end, this.color, targetWidth, halign, wrap, truncate);
/* 505 */     addText(layout, x, y);
/* 506 */     return layout;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addText(GlyphLayout layout, float x, float y) {
/* 511 */     addToCache(layout, x, y + this.font.data.ascent);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getX() {
/* 516 */     return this.x;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getY() {
/* 521 */     return this.y;
/*     */   }
/*     */   
/*     */   public BitmapFont getFont() {
/* 525 */     return this.font;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setUseIntegerPositions(boolean use) {
/* 531 */     this.integer = use;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean usesIntegerPositions() {
/* 536 */     return this.integer;
/*     */   }
/*     */   
/*     */   public float[] getVertices() {
/* 540 */     return getVertices(0);
/*     */   }
/*     */   
/*     */   public float[] getVertices(int page) {
/* 544 */     return this.pageVertices[page];
/*     */   }
/*     */   
/*     */   public int getVertexCount(int page) {
/* 548 */     return this.idx[page];
/*     */   }
/*     */   
/*     */   public Array<GlyphLayout> getLayouts() {
/* 552 */     return this.layouts;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\BitmapFontCache.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */