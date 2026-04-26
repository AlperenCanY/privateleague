/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*     */ import com.badlogic.gdx.graphics.g2d.GlyphLayout;
/*     */ import com.badlogic.gdx.math.MathUtils;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*     */ import com.badlogic.gdx.utils.IntArray;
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
/*     */ public class TextArea
/*     */   extends TextField
/*     */ {
/*     */   IntArray linesBreak;
/*     */   private String lastText;
/*     */   int cursorLine;
/*     */   int firstLineShowing;
/*     */   private int linesShowing;
/*     */   float moveOffset;
/*     */   private float prefRows;
/*     */   
/*     */   public TextArea(String text, Skin skin) {
/*  57 */     super(text, skin);
/*     */   }
/*     */   
/*     */   public TextArea(String text, Skin skin, String styleName) {
/*  61 */     super(text, skin, styleName);
/*     */   }
/*     */   
/*     */   public TextArea(String text, TextField.TextFieldStyle style) {
/*  65 */     super(text, style);
/*     */   }
/*     */   
/*     */   protected void initialize() {
/*  69 */     super.initialize();
/*  70 */     this.writeEnters = true;
/*  71 */     this.linesBreak = new IntArray();
/*  72 */     this.cursorLine = 0;
/*  73 */     this.firstLineShowing = 0;
/*  74 */     this.moveOffset = -1.0F;
/*  75 */     this.linesShowing = 0;
/*     */   }
/*     */   
/*     */   protected int letterUnderCursor(float x) {
/*  79 */     if (this.linesBreak.size > 0) {
/*  80 */       if (this.cursorLine * 2 >= this.linesBreak.size) {
/*  81 */         return this.text.length();
/*     */       }
/*  83 */       float[] glyphPositions = this.glyphPositions.items;
/*  84 */       int start = this.linesBreak.items[this.cursorLine * 2];
/*  85 */       x += glyphPositions[start];
/*  86 */       int end = this.linesBreak.items[this.cursorLine * 2 + 1];
/*  87 */       int i = start;
/*  88 */       for (; i < end && 
/*  89 */         glyphPositions[i] <= x; i++);
/*  90 */       if (i > 0 && glyphPositions[i] - x <= x - glyphPositions[i - 1]) return i; 
/*  91 */       return Math.max(0, i - 1);
/*     */     } 
/*     */     
/*  94 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStyle(TextField.TextFieldStyle style) {
/* 100 */     if (style == null) throw new IllegalArgumentException("style cannot be null."); 
/* 101 */     this.style = style;
/*     */ 
/*     */     
/* 104 */     this.textHeight = style.font.getCapHeight() - style.font.getDescent();
/* 105 */     if (this.text != null) updateDisplayText(); 
/* 106 */     invalidateHierarchy();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPrefRows(float prefRows) {
/* 111 */     this.prefRows = prefRows;
/*     */   }
/*     */   
/*     */   public float getPrefHeight() {
/* 115 */     if (this.prefRows <= 0.0F) {
/* 116 */       return super.getPrefHeight();
/*     */     }
/*     */ 
/*     */     
/* 120 */     float prefHeight = MathUtils.ceil(this.style.font.getLineHeight() * this.prefRows);
/* 121 */     if (this.style.background != null) {
/* 122 */       prefHeight = Math.max(prefHeight + this.style.background.getBottomHeight() + this.style.background.getTopHeight(), this.style.background
/* 123 */           .getMinHeight());
/*     */     }
/* 125 */     return prefHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getLines() {
/* 131 */     return this.linesBreak.size / 2 + (newLineAtEnd() ? 1 : 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean newLineAtEnd() {
/* 136 */     return (this.text.length() != 0 && (this.text
/* 137 */       .charAt(this.text.length() - 1) == '\n' || this.text.charAt(this.text.length() - 1) == '\r'));
/*     */   }
/*     */ 
/*     */   
/*     */   public void moveCursorLine(int line) {
/* 142 */     if (line < 0) {
/* 143 */       this.cursorLine = 0;
/* 144 */       this.cursor = 0;
/* 145 */       this.moveOffset = -1.0F;
/* 146 */     } else if (line >= getLines()) {
/* 147 */       int newLine = getLines() - 1;
/* 148 */       this.cursor = this.text.length();
/* 149 */       if (line > getLines() || newLine == this.cursorLine) {
/* 150 */         this.moveOffset = -1.0F;
/*     */       }
/* 152 */       this.cursorLine = newLine;
/* 153 */     } else if (line != this.cursorLine) {
/* 154 */       if (this.moveOffset < 0.0F) {
/* 155 */         this
/* 156 */           .moveOffset = (this.linesBreak.size <= this.cursorLine * 2) ? 0.0F : (this.glyphPositions.get(this.cursor) - this.glyphPositions.get(this.linesBreak.get(this.cursorLine * 2)));
/*     */       }
/* 158 */       this.cursorLine = line;
/* 159 */       this.cursor = (this.cursorLine * 2 >= this.linesBreak.size) ? this.text.length() : this.linesBreak.get(this.cursorLine * 2);
/* 160 */       while (this.cursor < this.text.length() && this.cursor <= this.linesBreak.get(this.cursorLine * 2 + 1) - 1 && this.glyphPositions
/* 161 */         .get(this.cursor) - this.glyphPositions.get(this.linesBreak.get(this.cursorLine * 2)) < this.moveOffset) {
/* 162 */         this.cursor++;
/*     */       }
/* 164 */       showCursor();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   void updateCurrentLine() {
/* 170 */     int index = calculateCurrentLineIndex(this.cursor);
/* 171 */     int line = index / 2;
/*     */ 
/*     */     
/* 174 */     if (index % 2 == 0 || index + 1 >= this.linesBreak.size || this.cursor != this.linesBreak.items[index] || this.linesBreak.items[index + 1] != this.linesBreak.items[index])
/*     */     {
/* 176 */       if (line < this.linesBreak.size / 2 || this.text.length() == 0 || this.text.charAt(this.text.length() - 1) == '\n' || this.text
/* 177 */         .charAt(this.text.length() - 1) == '\r') {
/* 178 */         this.cursorLine = line;
/*     */       }
/*     */     }
/* 181 */     updateFirstLineShowing();
/*     */   }
/*     */ 
/*     */   
/*     */   void showCursor() {
/* 186 */     updateCurrentLine();
/* 187 */     updateFirstLineShowing();
/*     */   }
/*     */   
/*     */   void updateFirstLineShowing() {
/* 191 */     if (this.cursorLine != this.firstLineShowing) {
/* 192 */       int step = (this.cursorLine >= this.firstLineShowing) ? 1 : -1;
/* 193 */       while (this.firstLineShowing > this.cursorLine || this.firstLineShowing + this.linesShowing - 1 < this.cursorLine) {
/* 194 */         this.firstLineShowing += step;
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private int calculateCurrentLineIndex(int cursor) {
/* 201 */     int index = 0;
/* 202 */     while (index < this.linesBreak.size && cursor > this.linesBreak.items[index]) {
/* 203 */       index++;
/*     */     }
/* 205 */     return index;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void sizeChanged() {
/* 211 */     this.lastText = null;
/*     */ 
/*     */     
/* 214 */     BitmapFont font = this.style.font;
/* 215 */     Drawable background = this.style.background;
/* 216 */     float availableHeight = getHeight() - ((background == null) ? 0.0F : (background.getBottomHeight() + background.getTopHeight()));
/* 217 */     this.linesShowing = (int)Math.floor((availableHeight / font.getLineHeight()));
/*     */   }
/*     */   
/*     */   protected float getTextY(BitmapFont font, @Null Drawable background) {
/* 221 */     float textY = getHeight();
/* 222 */     if (background != null) {
/* 223 */       textY -= background.getTopHeight();
/*     */     }
/* 225 */     if (font.usesIntegerPositions()) textY = (int)textY; 
/* 226 */     return textY;
/*     */   }
/*     */   
/*     */   protected void drawSelection(Drawable selection, Batch batch, BitmapFont font, float x, float y) {
/* 230 */     int i = this.firstLineShowing * 2;
/* 231 */     float offsetY = 0.0F;
/* 232 */     int minIndex = Math.min(this.cursor, this.selectionStart);
/* 233 */     int maxIndex = Math.max(this.cursor, this.selectionStart);
/* 234 */     BitmapFont.BitmapFontData fontData = font.getData();
/* 235 */     float lineHeight = this.style.font.getLineHeight();
/* 236 */     while (i + 1 < this.linesBreak.size && i < (this.firstLineShowing + this.linesShowing) * 2) {
/*     */       
/* 238 */       int lineStart = this.linesBreak.get(i);
/* 239 */       int lineEnd = this.linesBreak.get(i + 1);
/*     */       
/* 241 */       if ((minIndex >= lineStart || minIndex >= lineEnd || maxIndex >= lineStart || maxIndex >= lineEnd) && (minIndex <= lineStart || minIndex <= lineEnd || maxIndex <= lineStart || maxIndex <= lineEnd)) {
/*     */ 
/*     */         
/* 244 */         int start = Math.max(lineStart, minIndex);
/* 245 */         int end = Math.min(lineEnd, maxIndex);
/*     */         
/* 247 */         float fontLineOffsetX = 0.0F;
/* 248 */         float fontLineOffsetWidth = 0.0F;
/*     */ 
/*     */         
/* 251 */         BitmapFont.Glyph lineFirst = fontData.getGlyph(this.displayText.charAt(lineStart));
/* 252 */         if (lineFirst != null)
/*     */         {
/*     */           
/* 255 */           if (start == lineStart) {
/* 256 */             fontLineOffsetWidth = lineFirst.fixedWidth ? 0.0F : (-lineFirst.xoffset * fontData.scaleX - fontData.padLeft);
/*     */           } else {
/* 258 */             fontLineOffsetX = lineFirst.fixedWidth ? 0.0F : (-lineFirst.xoffset * fontData.scaleX - fontData.padLeft);
/*     */           } 
/*     */         }
/* 261 */         float selectionX = this.glyphPositions.get(start) - this.glyphPositions.get(lineStart);
/* 262 */         float selectionWidth = this.glyphPositions.get(end) - this.glyphPositions.get(start);
/* 263 */         selection.draw(batch, x + selectionX + fontLineOffsetX, y - lineHeight - offsetY, selectionWidth + fontLineOffsetWidth, font
/* 264 */             .getLineHeight());
/*     */       } 
/*     */       
/* 267 */       offsetY += font.getLineHeight();
/* 268 */       i += 2;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void drawText(Batch batch, BitmapFont font, float x, float y) {
/* 273 */     float offsetY = -(this.style.font.getLineHeight() - this.textHeight) / 2.0F;
/* 274 */     for (int i = this.firstLineShowing * 2; i < (this.firstLineShowing + this.linesShowing) * 2 && i < this.linesBreak.size; i += 2) {
/* 275 */       font.draw(batch, this.displayText, x, y + offsetY, this.linesBreak.items[i], this.linesBreak.items[i + 1], 0.0F, 8, false);
/* 276 */       offsetY -= font.getLineHeight();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void drawCursor(Drawable cursorPatch, Batch batch, BitmapFont font, float x, float y) {
/* 281 */     cursorPatch.draw(batch, x + getCursorX(), y + getCursorY(), cursorPatch.getMinWidth(), font.getLineHeight());
/*     */   }
/*     */   
/*     */   protected void calculateOffsets() {
/* 285 */     super.calculateOffsets();
/* 286 */     if (!this.text.equals(this.lastText)) {
/* 287 */       this.lastText = this.text;
/* 288 */       BitmapFont font = this.style.font;
/*     */       
/* 290 */       float maxWidthLine = getWidth() - ((this.style.background != null) ? (this.style.background.getLeftWidth() + this.style.background.getRightWidth()) : 0.0F);
/* 291 */       this.linesBreak.clear();
/* 292 */       int lineStart = 0;
/* 293 */       int lastSpace = 0;
/*     */       
/* 295 */       Pool<GlyphLayout> layoutPool = Pools.get(GlyphLayout.class);
/* 296 */       GlyphLayout layout = (GlyphLayout)layoutPool.obtain();
/* 297 */       for (int i = 0; i < this.text.length(); i++) {
/* 298 */         char lastCharacter = this.text.charAt(i);
/* 299 */         if (lastCharacter == '\r' || lastCharacter == '\n') {
/* 300 */           this.linesBreak.add(lineStart);
/* 301 */           this.linesBreak.add(i);
/* 302 */           lineStart = i + 1;
/*     */         } else {
/* 304 */           lastSpace = continueCursor(i, 0) ? lastSpace : i;
/* 305 */           layout.setText(font, this.text.subSequence(lineStart, i + 1));
/* 306 */           if (layout.width > maxWidthLine) {
/* 307 */             if (lineStart >= lastSpace) {
/* 308 */               lastSpace = i - 1;
/*     */             }
/* 310 */             this.linesBreak.add(lineStart);
/* 311 */             this.linesBreak.add(lastSpace + 1);
/* 312 */             lineStart = lastSpace + 1;
/* 313 */             lastSpace = lineStart;
/*     */           } 
/*     */         } 
/*     */       } 
/* 317 */       layoutPool.free(layout);
/*     */       
/* 319 */       if (lineStart < this.text.length()) {
/* 320 */         this.linesBreak.add(lineStart);
/* 321 */         this.linesBreak.add(this.text.length());
/*     */       } 
/* 323 */       showCursor();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected InputListener createInputListener() {
/* 328 */     return (InputListener)new TextAreaListener();
/*     */   }
/*     */   
/*     */   public void setSelection(int selectionStart, int selectionEnd) {
/* 332 */     super.setSelection(selectionStart, selectionEnd);
/* 333 */     updateCurrentLine();
/*     */   }
/*     */   
/*     */   protected void moveCursor(boolean forward, boolean jump) {
/* 337 */     int count = forward ? 1 : -1;
/* 338 */     int index = this.cursorLine * 2 + count;
/* 339 */     if (index >= 0 && index + 1 < this.linesBreak.size && this.linesBreak.items[index] == this.cursor && this.linesBreak.items[index + 1] == this.cursor) {
/*     */       
/* 341 */       this.cursorLine += count;
/* 342 */       if (jump) {
/* 343 */         super.moveCursor(forward, jump);
/*     */       }
/* 345 */       showCursor();
/*     */     } else {
/* 347 */       super.moveCursor(forward, jump);
/*     */     } 
/* 349 */     updateCurrentLine();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean continueCursor(int index, int offset) {
/* 354 */     int pos = calculateCurrentLineIndex(index + offset);
/* 355 */     return (super.continueCursor(index, offset) && (pos < 0 || pos >= this.linesBreak.size - 2 || this.linesBreak.items[pos + 1] != index || this.linesBreak.items[pos + 1] == this.linesBreak.items[pos + 2]));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCursorLine() {
/* 360 */     return this.cursorLine;
/*     */   }
/*     */   
/*     */   public int getFirstLineShowing() {
/* 364 */     return this.firstLineShowing;
/*     */   }
/*     */   
/*     */   public int getLinesShowing() {
/* 368 */     return this.linesShowing;
/*     */   }
/*     */   
/*     */   public float getCursorX() {
/* 372 */     float textOffset = 0.0F;
/* 373 */     BitmapFont.BitmapFontData fontData = this.style.font.getData();
/* 374 */     if (this.cursor < this.glyphPositions.size && this.cursorLine * 2 < this.linesBreak.size) {
/* 375 */       int lineStart = this.linesBreak.items[this.cursorLine * 2];
/* 376 */       float glyphOffset = 0.0F;
/* 377 */       BitmapFont.Glyph lineFirst = fontData.getGlyph(this.displayText.charAt(lineStart));
/* 378 */       if (lineFirst != null)
/*     */       {
/* 380 */         glyphOffset = lineFirst.fixedWidth ? 0.0F : (-lineFirst.xoffset * fontData.scaleX - fontData.padLeft);
/*     */       }
/* 382 */       textOffset = this.glyphPositions.get(this.cursor) - this.glyphPositions.get(lineStart) + glyphOffset;
/*     */     } 
/* 384 */     return textOffset + fontData.cursorX;
/*     */   }
/*     */   
/*     */   public float getCursorY() {
/* 388 */     BitmapFont font = this.style.font;
/* 389 */     return -(this.cursorLine - this.firstLineShowing + 1) * font.getLineHeight();
/*     */   }
/*     */   
/*     */   public class TextAreaListener
/*     */     extends TextField.TextFieldClickListener {
/*     */     protected void setCursorPosition(float x, float y) {
/* 395 */       TextArea.this.moveOffset = -1.0F;
/*     */       
/* 397 */       Drawable background = TextArea.this.style.background;
/* 398 */       BitmapFont font = TextArea.this.style.font;
/*     */       
/* 400 */       float height = TextArea.this.getHeight();
/*     */       
/* 402 */       if (background != null) {
/* 403 */         height -= background.getTopHeight();
/* 404 */         x -= background.getLeftWidth();
/*     */       } 
/* 406 */       x = Math.max(0.0F, x);
/* 407 */       if (background != null) {
/* 408 */         y -= background.getTopHeight();
/*     */       }
/*     */       
/* 411 */       TextArea.this.cursorLine = (int)Math.floor(((height - y) / font.getLineHeight())) + TextArea.this.firstLineShowing;
/* 412 */       TextArea.this.cursorLine = Math.max(0, Math.min(TextArea.this.cursorLine, TextArea.this.getLines() - 1));
/*     */       
/* 414 */       super.setCursorPosition(x, y);
/* 415 */       TextArea.this.updateCurrentLine();
/*     */     }
/*     */     
/*     */     public boolean keyDown(InputEvent event, int keycode) {
/* 419 */       boolean result = super.keyDown(event, keycode);
/* 420 */       if (TextArea.this.hasKeyboardFocus()) {
/* 421 */         boolean repeat = false;
/* 422 */         boolean shift = (Gdx.input.isKeyPressed(59) || Gdx.input.isKeyPressed(60));
/* 423 */         if (keycode == 20) {
/* 424 */           if (shift) {
/* 425 */             if (!TextArea.this.hasSelection) {
/* 426 */               TextArea.this.selectionStart = TextArea.this.cursor;
/* 427 */               TextArea.this.hasSelection = true;
/*     */             } 
/*     */           } else {
/* 430 */             TextArea.this.clearSelection();
/*     */           } 
/* 432 */           TextArea.this.moveCursorLine(TextArea.this.cursorLine + 1);
/* 433 */           repeat = true;
/*     */         }
/* 435 */         else if (keycode == 19) {
/* 436 */           if (shift) {
/* 437 */             if (!TextArea.this.hasSelection) {
/* 438 */               TextArea.this.selectionStart = TextArea.this.cursor;
/* 439 */               TextArea.this.hasSelection = true;
/*     */             } 
/*     */           } else {
/* 442 */             TextArea.this.clearSelection();
/*     */           } 
/* 444 */           TextArea.this.moveCursorLine(TextArea.this.cursorLine - 1);
/* 445 */           repeat = true;
/*     */         } else {
/*     */           
/* 448 */           TextArea.this.moveOffset = -1.0F;
/*     */         } 
/* 450 */         if (repeat) {
/* 451 */           scheduleKeyRepeatTask(keycode);
/*     */         }
/* 453 */         TextArea.this.showCursor();
/* 454 */         return true;
/*     */       } 
/* 456 */       return result;
/*     */     }
/*     */     
/*     */     protected boolean checkFocusTraversal(char character) {
/* 460 */       return (TextArea.this.focusTraversal && character == '\t');
/*     */     }
/*     */     
/*     */     public boolean keyTyped(InputEvent event, char character) {
/* 464 */       boolean result = super.keyTyped(event, character);
/* 465 */       TextArea.this.showCursor();
/* 466 */       return result;
/*     */     }
/*     */     
/*     */     protected void goHome(boolean jump) {
/* 470 */       if (jump) {
/* 471 */         TextArea.this.cursor = 0;
/* 472 */       } else if (TextArea.this.cursorLine * 2 < TextArea.this.linesBreak.size) {
/* 473 */         TextArea.this.cursor = TextArea.this.linesBreak.get(TextArea.this.cursorLine * 2);
/*     */       } 
/*     */     }
/*     */     
/*     */     protected void goEnd(boolean jump) {
/* 478 */       if (jump || TextArea.this.cursorLine >= TextArea.this.getLines()) {
/* 479 */         TextArea.this.cursor = TextArea.this.text.length();
/* 480 */       } else if (TextArea.this.cursorLine * 2 + 1 < TextArea.this.linesBreak.size) {
/* 481 */         TextArea.this.cursor = TextArea.this.linesBreak.get(TextArea.this.cursorLine * 2 + 1);
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\TextArea.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */