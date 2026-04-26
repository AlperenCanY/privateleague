/*     */ package com.badlogic.gdx.graphics.g2d;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Colors;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.FloatArray;
/*     */ import com.badlogic.gdx.utils.Null;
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
/*     */ public class GlyphLayout
/*     */   implements Pool.Poolable
/*     */ {
/*  46 */   private static final Pool<GlyphRun> glyphRunPool = Pools.get(GlyphRun.class);
/*  47 */   private static final Pool<Color> colorPool = Pools.get(Color.class);
/*  48 */   private static final Array<Color> colorStack = new Array(4);
/*     */   
/*     */   private static final float epsilon = 1.0E-4F;
/*  51 */   public final Array<GlyphRun> runs = new Array(1);
/*     */   
/*     */   public float width;
/*     */   
/*     */   public float height;
/*     */   
/*     */   public GlyphLayout() {}
/*     */   
/*     */   public GlyphLayout(BitmapFont font, CharSequence str) {
/*  60 */     setText(font, str);
/*     */   }
/*     */ 
/*     */   
/*     */   public GlyphLayout(BitmapFont font, CharSequence str, Color color, float targetWidth, int halign, boolean wrap) {
/*  65 */     setText(font, str, color, targetWidth, halign, wrap);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public GlyphLayout(BitmapFont font, CharSequence str, int start, int end, Color color, float targetWidth, int halign, boolean wrap, String truncate) {
/*  71 */     setText(font, str, start, end, color, targetWidth, halign, wrap, truncate);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setText(BitmapFont font, CharSequence str) {
/*  77 */     setText(font, str, 0, str.length(), font.getColor(), 0.0F, 8, false, null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setText(BitmapFont font, CharSequence str, Color color, float targetWidth, int halign, boolean wrap) {
/*  83 */     setText(font, str, 0, str.length(), color, targetWidth, halign, wrap, null);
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
/*     */   public void setText(BitmapFont font, CharSequence str, int start, int end, Color color, float targetWidth, int halign, boolean wrap, @Null String truncate) {
/*  97 */     Array<GlyphRun> runs = this.runs;
/*  98 */     glyphRunPool.freeAll(runs);
/*  99 */     runs.clear();
/*     */     
/* 101 */     BitmapFont.BitmapFontData fontData = font.data;
/* 102 */     if (start == end) {
/* 103 */       this.width = 0.0F;
/* 104 */       this.height = fontData.capHeight;
/*     */       
/*     */       return;
/*     */     } 
/* 108 */     if (truncate != null) {
/* 109 */       wrap = true;
/* 110 */     } else if (targetWidth <= fontData.spaceXadvance * 3.0F) {
/* 111 */       wrap = false;
/*     */     } 
/* 113 */     Color nextColor = color;
/* 114 */     boolean markupEnabled = fontData.markupEnabled;
/* 115 */     if (markupEnabled) {
/* 116 */       for (int j = 1, n = colorStack.size; j < n; j++)
/* 117 */         colorPool.free(colorStack.get(j)); 
/* 118 */       colorStack.clear();
/* 119 */       colorStack.add(color);
/*     */     } 
/*     */     
/* 122 */     float x = 0.0F, y = 0.0F, down = fontData.down;
/* 123 */     BitmapFont.Glyph lastGlyph = null;
/* 124 */     int runStart = start;
/*     */ 
/*     */     
/*     */     label161: while (true) {
/* 128 */       int runEnd = -1;
/* 129 */       boolean newline = false;
/* 130 */       if (start == end) {
/* 131 */         if (runStart == end)
/* 132 */           break;  runEnd = end;
/*     */       } else {
/* 134 */         switch (str.charAt(start++)) {
/*     */           
/*     */           case '\n':
/* 137 */             runEnd = start - 1;
/* 138 */             newline = true;
/*     */             break;
/*     */           
/*     */           case '[':
/* 142 */             if (markupEnabled) {
/* 143 */               int length = parseColorMarkup(str, start, end, colorPool);
/* 144 */               if (length >= 0) {
/* 145 */                 runEnd = start - 1;
/* 146 */                 start += length + 1;
/* 147 */                 nextColor = (Color)colorStack.peek(); break;
/* 148 */               }  if (length == -2) {
/* 149 */                 start++;
/*     */                 continue;
/*     */               } 
/*     */             } 
/*     */             break;
/*     */         } 
/*     */       
/*     */       } 
/* 157 */       if (runEnd != -1) {
/*     */         
/* 159 */         if (runEnd != runStart) {
/*     */           
/* 161 */           GlyphRun run = (GlyphRun)glyphRunPool.obtain();
/* 162 */           run.color.set(color);
/* 163 */           fontData.getGlyphs(run, str, runStart, runEnd, lastGlyph);
/* 164 */           if (run.glyphs.size == 0) {
/* 165 */             glyphRunPool.free(run);
/*     */           } else {
/*     */             
/* 168 */             if (lastGlyph != null) {
/* 169 */               x -= lastGlyph.fixedWidth ? (lastGlyph.xadvance * fontData.scaleX) : ((lastGlyph.width + lastGlyph.xoffset) * fontData.scaleX - fontData.padRight);
/*     */             }
/*     */             
/* 172 */             lastGlyph = (BitmapFont.Glyph)run.glyphs.peek();
/* 173 */             run.x = x;
/* 174 */             run.y = y;
/* 175 */             if (newline || runEnd == end) adjustLastGlyph(fontData, run); 
/* 176 */             runs.add(run);
/*     */             
/* 178 */             int n = run.xAdvances.size;
/* 179 */             float[] xAdvances = run.xAdvances.items;
/* 180 */             if (!wrap || n == 0) {
/* 181 */               if (markupEnabled) {
/* 182 */                 for (int j = 0; j < n; j++) {
/* 183 */                   x += xAdvances[j];
/*     */                 }
/*     */               }
/*     */             }
/*     */             else {
/*     */               
/* 189 */               x += xAdvances[0] + xAdvances[1];
/* 190 */               for (int j = 2; j < n; j++) {
/* 191 */                 BitmapFont.Glyph glyph = (BitmapFont.Glyph)run.glyphs.get(j - 1);
/* 192 */                 float glyphWidth = (glyph.width + glyph.xoffset) * fontData.scaleX - fontData.padRight;
/* 193 */                 if (x + glyphWidth - 1.0E-4F <= targetWidth)
/*     */                 
/* 195 */                 { x += xAdvances[j]; }
/*     */                 else
/*     */                 { GlyphRun next;
/*     */                   
/* 199 */                   if (truncate != null) {
/*     */                     
/* 201 */                     truncate(fontData, run, targetWidth, truncate, j, glyphRunPool);
/*     */                     
/*     */                     break label161;
/*     */                   } 
/*     */                   
/* 206 */                   y += down;
/* 207 */                   lastGlyph = null;
/* 208 */                   int wrapIndex = fontData.getWrapIndex(run.glyphs, j);
/* 209 */                   if ((wrapIndex == 0 && run.x == 0.0F) || wrapIndex >= run.glyphs.size)
/*     */                   {
/* 211 */                     wrapIndex = j - 1;
/*     */                   }
/*     */                   
/* 214 */                   if (wrapIndex == 0) {
/* 215 */                     next = run;
/*     */ 
/*     */                     
/* 218 */                     for (int glyphCount = run.glyphs.size; wrapIndex < glyphCount && 
/* 219 */                       fontData.isWhitespace((char)((BitmapFont.Glyph)run.glyphs.get(wrapIndex)).id); wrapIndex++);
/* 220 */                     if (wrapIndex > 0) {
/* 221 */                       run.glyphs.removeRange(0, wrapIndex - 1);
/* 222 */                       run.xAdvances.removeRange(1, wrapIndex);
/*     */                     } 
/* 224 */                     xAdvances[0] = -((BitmapFont.Glyph)run.glyphs.first()).xoffset * fontData.scaleX - fontData.padLeft;
/*     */                     
/* 226 */                     if (runs.size > 1) {
/*     */                       
/* 228 */                       GlyphRun previous = (GlyphRun)runs.get(runs.size - 2);
/* 229 */                       int lastIndex = previous.glyphs.size - 1;
/* 230 */                       for (; lastIndex > 0 && 
/* 231 */                         fontData.isWhitespace((char)((BitmapFont.Glyph)previous.glyphs.get(lastIndex)).id); lastIndex--);
/* 232 */                       previous.glyphs.truncate(lastIndex + 1);
/* 233 */                       previous.xAdvances.truncate(lastIndex + 2);
/* 234 */                       adjustLastGlyph(fontData, previous);
/*     */                     } 
/*     */                   } else {
/* 237 */                     next = wrap(fontData, run, wrapIndex, j);
/* 238 */                     if (next == null) {
/* 239 */                       x = 0.0F;
/*     */                       break;
/*     */                     } 
/* 242 */                     runs.add(next);
/*     */                   } 
/*     */ 
/*     */                   
/* 246 */                   n = next.xAdvances.size;
/* 247 */                   xAdvances = next.xAdvances.items;
/* 248 */                   x = xAdvances[0];
/* 249 */                   if (n > 1) x += xAdvances[1]; 
/* 250 */                   next.x = 0.0F;
/* 251 */                   next.y = y;
/* 252 */                   j = 1;
/* 253 */                   run = next; } 
/*     */               } 
/*     */             } 
/*     */           } 
/* 257 */         }  if (newline) {
/*     */           
/* 259 */           x = 0.0F;
/* 260 */           if (runEnd == runStart) {
/* 261 */             y += down * fontData.blankLineScale;
/*     */           } else {
/* 263 */             y += down;
/* 264 */           }  lastGlyph = null;
/*     */         } 
/*     */         
/* 267 */         runStart = start;
/* 268 */         color = nextColor;
/*     */       } 
/*     */     } 
/* 271 */     this.height = fontData.capHeight + Math.abs(y);
/*     */ 
/*     */     
/* 274 */     float width = 0.0F;
/* 275 */     Object[] runsItems = runs.items;
/* 276 */     int runsSize = runs.size;
/* 277 */     for (int i = 0; i < runsSize; i++) {
/* 278 */       GlyphRun run = (GlyphRun)runsItems[i];
/* 279 */       float[] xAdvances = run.xAdvances.items;
/* 280 */       float runWidth = xAdvances[0], max = 0.0F;
/* 281 */       Object[] glyphs = run.glyphs.items;
/* 282 */       for (int ii = 0, nn = run.glyphs.size; ii < nn; ) {
/* 283 */         BitmapFont.Glyph glyph = (BitmapFont.Glyph)glyphs[ii];
/* 284 */         float glyphWidth = (glyph.width + glyph.xoffset) * fontData.scaleX - fontData.padRight;
/* 285 */         max = Math.max(max, runWidth + glyphWidth);
/* 286 */         ii++;
/* 287 */         runWidth += xAdvances[ii];
/*     */       } 
/* 289 */       run.width = Math.max(runWidth, max);
/* 290 */       width = Math.max(width, run.x + run.width);
/*     */     } 
/* 292 */     this.width = width;
/*     */ 
/*     */     
/* 295 */     if ((halign & 0x8) == 0) {
/* 296 */       boolean center = ((halign & 0x1) != 0);
/* 297 */       float lineWidth = 0.0F, lineY = -2.1474836E9F;
/* 298 */       int lineStart = 0;
/* 299 */       for (int j = 0; j < runsSize; j++) {
/* 300 */         GlyphRun run = (GlyphRun)runsItems[j];
/* 301 */         if (run.y != lineY) {
/* 302 */           lineY = run.y;
/* 303 */           float f = targetWidth - lineWidth;
/* 304 */           if (center) f /= 2.0F; 
/* 305 */           while (lineStart < j)
/* 306 */             ((GlyphRun)runsItems[lineStart++]).x += f; 
/* 307 */           lineWidth = run.x + run.width;
/*     */         } else {
/* 309 */           lineWidth = Math.max(lineWidth, run.x + run.width);
/*     */         } 
/* 311 */       }  float shift = targetWidth - lineWidth;
/* 312 */       if (center) shift /= 2.0F; 
/* 313 */       while (lineStart < runsSize) {
/* 314 */         ((GlyphRun)runsItems[lineStart++]).x += shift;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void truncate(BitmapFont.BitmapFontData fontData, GlyphRun run, float targetWidth, String truncate, int widthIndex, Pool<GlyphRun> glyphRunPool) {
/* 323 */     GlyphRun truncateRun = (GlyphRun)glyphRunPool.obtain();
/* 324 */     fontData.getGlyphs(truncateRun, truncate, 0, truncate.length(), null);
/* 325 */     float truncateWidth = 0.0F;
/* 326 */     if (truncateRun.xAdvances.size > 0) {
/* 327 */       adjustLastGlyph(fontData, truncateRun);
/* 328 */       float[] arrayOfFloat = truncateRun.xAdvances.items;
/* 329 */       for (int i = 1, n = truncateRun.xAdvances.size; i < n; i++)
/* 330 */         truncateWidth += arrayOfFloat[i]; 
/*     */     } 
/* 332 */     targetWidth -= truncateWidth;
/*     */ 
/*     */     
/* 335 */     int count = 0;
/* 336 */     float width = run.x;
/* 337 */     float[] xAdvances = run.xAdvances.items;
/* 338 */     while (count < run.xAdvances.size) {
/* 339 */       float xAdvance = xAdvances[count];
/* 340 */       width += xAdvance;
/* 341 */       if (width > targetWidth)
/* 342 */         break;  count++;
/*     */     } 
/*     */     
/* 345 */     if (count > 1) {
/*     */       
/* 347 */       run.glyphs.truncate(count - 1);
/* 348 */       run.xAdvances.truncate(count);
/* 349 */       adjustLastGlyph(fontData, run);
/* 350 */       if (truncateRun.xAdvances.size > 0) run.xAdvances.addAll(truncateRun.xAdvances, 1, truncateRun.xAdvances.size - 1);
/*     */     
/*     */     } else {
/* 353 */       run.glyphs.clear();
/* 354 */       run.xAdvances.clear();
/* 355 */       run.xAdvances.addAll(truncateRun.xAdvances);
/*     */     } 
/* 357 */     run.glyphs.addAll(truncateRun.glyphs);
/*     */     
/* 359 */     glyphRunPool.free(truncateRun);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private GlyphRun wrap(BitmapFont.BitmapFontData fontData, GlyphRun first, int wrapIndex, int widthIndex) {
/* 365 */     Array<BitmapFont.Glyph> glyphs2 = first.glyphs;
/* 366 */     int glyphCount = first.glyphs.size;
/* 367 */     FloatArray xAdvances2 = first.xAdvances;
/*     */ 
/*     */     
/* 370 */     int firstEnd = wrapIndex;
/* 371 */     for (; firstEnd > 0 && 
/* 372 */       fontData.isWhitespace((char)((BitmapFont.Glyph)glyphs2.get(firstEnd - 1)).id); firstEnd--);
/*     */ 
/*     */     
/* 375 */     int secondStart = wrapIndex;
/* 376 */     for (; secondStart < glyphCount && 
/* 377 */       fontData.isWhitespace((char)((BitmapFont.Glyph)glyphs2.get(secondStart)).id); secondStart++);
/*     */ 
/*     */ 
/*     */     
/* 381 */     GlyphRun second = null;
/* 382 */     if (secondStart < glyphCount) {
/* 383 */       second = (GlyphRun)glyphRunPool.obtain();
/* 384 */       second.color.set(first.color);
/*     */       
/* 386 */       Array<BitmapFont.Glyph> glyphs1 = second.glyphs;
/* 387 */       glyphs1.addAll(glyphs2, 0, firstEnd);
/* 388 */       glyphs2.removeRange(0, secondStart - 1);
/* 389 */       first.glyphs = glyphs1;
/* 390 */       second.glyphs = glyphs2;
/*     */       
/* 392 */       FloatArray xAdvances1 = second.xAdvances;
/* 393 */       xAdvances1.addAll(xAdvances2, 0, firstEnd + 1);
/* 394 */       xAdvances2.removeRange(1, secondStart);
/* 395 */       xAdvances2.items[0] = -((BitmapFont.Glyph)glyphs2.first()).xoffset * fontData.scaleX - fontData.padLeft;
/* 396 */       first.xAdvances = xAdvances1;
/* 397 */       second.xAdvances = xAdvances2;
/*     */     } else {
/*     */       
/* 400 */       glyphs2.truncate(firstEnd);
/* 401 */       xAdvances2.truncate(firstEnd + 1);
/*     */     } 
/*     */     
/* 404 */     if (firstEnd == 0) {
/*     */       
/* 406 */       glyphRunPool.free(first);
/* 407 */       this.runs.pop();
/*     */     } else {
/* 409 */       adjustLastGlyph(fontData, first);
/*     */     } 
/* 411 */     return second;
/*     */   }
/*     */ 
/*     */   
/*     */   private void adjustLastGlyph(BitmapFont.BitmapFontData fontData, GlyphRun run) {
/* 416 */     BitmapFont.Glyph last = (BitmapFont.Glyph)run.glyphs.peek();
/* 417 */     if (last.fixedWidth)
/* 418 */       return;  float width = (last.width + last.xoffset) * fontData.scaleX - fontData.padRight;
/* 419 */     run.xAdvances.items[run.xAdvances.size - 1] = width;
/*     */   }
/*     */   private int parseColorMarkup(CharSequence str, int start, int end, Pool<Color> colorPool) {
/*     */     int colorInt;
/* 423 */     if (start == end) return -1; 
/* 424 */     switch (str.charAt(start)) {
/*     */       
/*     */       case '#':
/* 427 */         colorInt = 0;
/* 428 */         for (i = start + 1; i < end; i++) {
/* 429 */           char ch = str.charAt(i);
/* 430 */           if (ch == ']') {
/* 431 */             if (i < start + 2 || i > start + 9)
/* 432 */               break;  if (i - start <= 7) {
/* 433 */               for (int ii = 0, nn = 9 - i - start; ii < nn; ii++)
/* 434 */                 colorInt <<= 4; 
/* 435 */               colorInt |= 0xFF;
/*     */             } 
/* 437 */             Color color = (Color)colorPool.obtain();
/* 438 */             colorStack.add(color);
/* 439 */             Color.rgba8888ToColor(color, colorInt);
/* 440 */             return i - start;
/*     */           } 
/* 442 */           if (ch >= '0' && ch <= '9') {
/* 443 */             colorInt = colorInt * 16 + ch - 48;
/* 444 */           } else if (ch >= 'a' && ch <= 'f') {
/* 445 */             colorInt = colorInt * 16 + ch - 87;
/* 446 */           } else if (ch >= 'A' && ch <= 'F') {
/* 447 */             colorInt = colorInt * 16 + ch - 55;
/*     */           } else {
/*     */             break;
/*     */           } 
/* 451 */         }  return -1;
/*     */       case '[':
/* 453 */         return -2;
/*     */       case ']':
/* 455 */         if (colorStack.size > 1) colorPool.free(colorStack.pop()); 
/* 456 */         return 0;
/*     */     } 
/*     */     
/* 459 */     int colorStart = start;
/* 460 */     for (int i = start + 1; i < end; ) {
/* 461 */       char ch = str.charAt(i);
/* 462 */       if (ch != ']') { i++; continue; }
/* 463 */        Color namedColor = Colors.get(str.subSequence(colorStart, i).toString());
/* 464 */       if (namedColor == null) return -1; 
/* 465 */       Color color = (Color)colorPool.obtain();
/* 466 */       colorStack.add(color);
/* 467 */       color.set(namedColor);
/* 468 */       return i - start;
/*     */     } 
/* 470 */     return -1;
/*     */   }
/*     */   
/*     */   public void reset() {
/* 474 */     Pools.get(GlyphRun.class).freeAll(this.runs);
/* 475 */     this.runs.clear();
/*     */     
/* 477 */     this.width = 0.0F;
/* 478 */     this.height = 0.0F;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 482 */     if (this.runs.size == 0) return ""; 
/* 483 */     StringBuilder buffer = new StringBuilder(128);
/* 484 */     buffer.append(this.width);
/* 485 */     buffer.append('x');
/* 486 */     buffer.append(this.height);
/* 487 */     buffer.append('\n');
/* 488 */     for (int i = 0, n = this.runs.size; i < n; i++) {
/* 489 */       buffer.append(((GlyphRun)this.runs.get(i)).toString());
/* 490 */       buffer.append('\n');
/*     */     } 
/* 492 */     buffer.setLength(buffer.length() - 1);
/* 493 */     return buffer.toString();
/*     */   }
/*     */   
/*     */   public static class GlyphRun
/*     */     implements Pool.Poolable
/*     */   {
/* 499 */     public Array<BitmapFont.Glyph> glyphs = new Array();
/*     */ 
/*     */     
/* 502 */     public FloatArray xAdvances = new FloatArray(); public float x; public float y;
/*     */     public float width;
/* 504 */     public final Color color = new Color();
/*     */     
/*     */     public void reset() {
/* 507 */       this.glyphs.clear();
/* 508 */       this.xAdvances.clear();
/* 509 */       this.width = 0.0F;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 513 */       StringBuilder buffer = new StringBuilder(this.glyphs.size + 32);
/* 514 */       Array<BitmapFont.Glyph> glyphs = this.glyphs;
/* 515 */       for (int i = 0, n = glyphs.size; i < n; i++) {
/* 516 */         BitmapFont.Glyph g = (BitmapFont.Glyph)glyphs.get(i);
/* 517 */         buffer.append((char)g.id);
/*     */       } 
/* 519 */       buffer.append(", #");
/* 520 */       buffer.append(this.color);
/* 521 */       buffer.append(", ");
/* 522 */       buffer.append(this.x);
/* 523 */       buffer.append(", ");
/* 524 */       buffer.append(this.y);
/* 525 */       buffer.append(", ");
/* 526 */       buffer.append(this.width);
/* 527 */       return buffer.toString();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g2d\GlyphLayout.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */