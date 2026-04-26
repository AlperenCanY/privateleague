/*      */ package com.badlogic.gdx.scenes.scene2d.ui;
/*      */ 
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.Batch;
/*      */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*      */ import com.badlogic.gdx.graphics.g2d.GlyphLayout;
/*      */ import com.badlogic.gdx.math.MathUtils;
/*      */ import com.badlogic.gdx.math.Vector2;
/*      */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*      */ import com.badlogic.gdx.scenes.scene2d.Event;
/*      */ import com.badlogic.gdx.scenes.scene2d.EventListener;
/*      */ import com.badlogic.gdx.scenes.scene2d.Group;
/*      */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*      */ import com.badlogic.gdx.scenes.scene2d.InputListener;
/*      */ import com.badlogic.gdx.scenes.scene2d.Stage;
/*      */ import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
/*      */ import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
/*      */ import com.badlogic.gdx.scenes.scene2d.utils.Disableable;
/*      */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*      */ import com.badlogic.gdx.scenes.scene2d.utils.UIUtils;
/*      */ import com.badlogic.gdx.utils.Array;
/*      */ import com.badlogic.gdx.utils.Clipboard;
/*      */ import com.badlogic.gdx.utils.FloatArray;
/*      */ import com.badlogic.gdx.utils.Null;
/*      */ import com.badlogic.gdx.utils.Pools;
/*      */ import com.badlogic.gdx.utils.Timer;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class TextField
/*      */   extends Widget
/*      */   implements Disableable
/*      */ {
/*      */   protected static final char BACKSPACE = '\b';
/*      */   protected static final char CARRIAGE_RETURN = '\r';
/*      */   protected static final char NEWLINE = '\n';
/*      */   protected static final char TAB = '\t';
/*      */   protected static final char DELETE = '';
/*      */   protected static final char BULLET = '';
/*   73 */   private static final Vector2 tmp1 = new Vector2();
/*   74 */   private static final Vector2 tmp2 = new Vector2();
/*   75 */   private static final Vector2 tmp3 = new Vector2();
/*      */   
/*   77 */   public static float keyRepeatInitialTime = 0.4F;
/*   78 */   public static float keyRepeatTime = 0.1F;
/*      */   protected String text;
/*      */   protected int cursor;
/*      */   protected int selectionStart;
/*      */   protected boolean hasSelection;
/*      */   protected boolean writeEnters;
/*   84 */   protected final GlyphLayout layout = new GlyphLayout();
/*   85 */   protected final FloatArray glyphPositions = new FloatArray(); TextFieldStyle style;
/*      */   private String messageText;
/*      */   protected CharSequence displayText;
/*      */   Clipboard clipboard;
/*      */   InputListener inputListener;
/*      */   @Null
/*      */   TextFieldListener listener;
/*      */   @Null
/*      */   TextFieldFilter filter;
/*   94 */   OnscreenKeyboard keyboard = new DefaultOnscreenKeyboard(); boolean focusTraversal = true; boolean onlyFontChars = true;
/*      */   boolean disabled;
/*   96 */   private int textHAlign = 8;
/*      */   private float selectionX;
/*      */   private float selectionWidth;
/*   99 */   String undoText = "";
/*      */   
/*      */   long lastChangeTime;
/*      */   boolean passwordMode;
/*      */   private StringBuilder passwordBuffer;
/*  104 */   private char passwordCharacter = ''; protected float fontOffset;
/*      */   protected float textHeight;
/*      */   protected float textOffset;
/*      */   float renderOffset;
/*      */   private int visibleTextStart;
/*      */   private int visibleTextEnd;
/*      */   private int maxLength;
/*      */   boolean focused;
/*      */   boolean cursorOn;
/*  113 */   float blinkTime = 0.32F;
/*  114 */   final Timer.Task blinkTask = new Timer.Task() {
/*      */       public void run() {
/*  116 */         if (TextField.this.getStage() == null) {
/*  117 */           cancel();
/*      */           return;
/*      */         } 
/*  120 */         TextField.this.cursorOn = !TextField.this.cursorOn;
/*  121 */         Gdx.graphics.requestRendering();
/*      */       }
/*      */     };
/*      */   
/*  125 */   final KeyRepeatTask keyRepeatTask = new KeyRepeatTask();
/*      */   boolean programmaticChangeEvents;
/*      */   
/*      */   public TextField(@Null String text, Skin skin) {
/*  129 */     this(text, skin.<TextFieldStyle>get(TextFieldStyle.class));
/*      */   }
/*      */   
/*      */   public TextField(@Null String text, Skin skin, String styleName) {
/*  133 */     this(text, skin.<TextFieldStyle>get(styleName, TextFieldStyle.class));
/*      */   }
/*      */   
/*      */   public TextField(@Null String text, TextFieldStyle style) {
/*  137 */     setStyle(style);
/*  138 */     this.clipboard = Gdx.app.getClipboard();
/*  139 */     initialize();
/*  140 */     setText(text);
/*  141 */     setSize(getPrefWidth(), getPrefHeight());
/*      */   }
/*      */   
/*      */   protected void initialize() {
/*  145 */     addListener((EventListener)(this.inputListener = createInputListener()));
/*      */   }
/*      */   
/*      */   protected InputListener createInputListener() {
/*  149 */     return (InputListener)new TextFieldClickListener();
/*      */   }
/*      */   
/*      */   protected int letterUnderCursor(float x) {
/*  153 */     x -= this.textOffset + this.fontOffset - (this.style.font.getData()).cursorX - this.glyphPositions.get(this.visibleTextStart);
/*  154 */     Drawable background = getBackgroundDrawable();
/*  155 */     if (background != null) x -= this.style.background.getLeftWidth(); 
/*  156 */     int n = this.glyphPositions.size;
/*  157 */     float[] glyphPositions = this.glyphPositions.items;
/*  158 */     for (int i = 1; i < n; i++) {
/*  159 */       if (glyphPositions[i] > x) {
/*  160 */         if (glyphPositions[i] - x <= x - glyphPositions[i - 1]) return i; 
/*  161 */         return i - 1;
/*      */       } 
/*      */     } 
/*  164 */     return n - 1;
/*      */   }
/*      */   
/*      */   protected boolean isWordCharacter(char c) {
/*  168 */     return Character.isLetterOrDigit(c);
/*      */   }
/*      */   
/*      */   protected int[] wordUnderCursor(int at) {
/*  172 */     String text = this.text;
/*  173 */     int start = at, right = text.length(), left = 0, index = start;
/*  174 */     if (at >= text.length()) {
/*  175 */       left = text.length();
/*  176 */       right = 0;
/*      */     } else {
/*  178 */       for (; index < right; index++) {
/*  179 */         if (!isWordCharacter(text.charAt(index))) {
/*  180 */           right = index;
/*      */           break;
/*      */         } 
/*      */       } 
/*  184 */       for (index = start - 1; index > -1; index--) {
/*  185 */         if (!isWordCharacter(text.charAt(index))) {
/*  186 */           left = index + 1;
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/*  191 */     return new int[] { left, right };
/*      */   }
/*      */   
/*      */   int[] wordUnderCursor(float x) {
/*  195 */     return wordUnderCursor(letterUnderCursor(x));
/*      */   }
/*      */   
/*      */   boolean withinMaxLength(int size) {
/*  199 */     return (this.maxLength <= 0 || size < this.maxLength);
/*      */   }
/*      */   
/*      */   public void setMaxLength(int maxLength) {
/*  203 */     this.maxLength = maxLength;
/*      */   }
/*      */   
/*      */   public int getMaxLength() {
/*  207 */     return this.maxLength;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setOnlyFontChars(boolean onlyFontChars) {
/*  214 */     this.onlyFontChars = onlyFontChars;
/*      */   }
/*      */   
/*      */   public void setStyle(TextFieldStyle style) {
/*  218 */     if (style == null) throw new IllegalArgumentException("style cannot be null."); 
/*  219 */     this.style = style;
/*      */     
/*  221 */     this.textHeight = style.font.getCapHeight() - style.font.getDescent() * 2.0F;
/*  222 */     if (this.text != null) updateDisplayText(); 
/*  223 */     invalidateHierarchy();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public TextFieldStyle getStyle() {
/*  229 */     return this.style;
/*      */   }
/*      */   
/*      */   protected void calculateOffsets() {
/*  233 */     float visibleWidth = getWidth();
/*  234 */     Drawable background = getBackgroundDrawable();
/*  235 */     if (background != null) visibleWidth -= background.getLeftWidth() + background.getRightWidth();
/*      */     
/*  237 */     int glyphCount = this.glyphPositions.size;
/*  238 */     float[] glyphPositions = this.glyphPositions.items;
/*      */ 
/*      */     
/*  241 */     float distance = glyphPositions[Math.max(0, this.cursor - 1)] + this.renderOffset;
/*  242 */     if (distance <= 0.0F) {
/*  243 */       this.renderOffset -= distance;
/*      */     } else {
/*  245 */       int index = Math.min(glyphCount - 1, this.cursor + 1);
/*  246 */       float minX = glyphPositions[index] - visibleWidth;
/*  247 */       if (-this.renderOffset < minX) this.renderOffset = -minX;
/*      */     
/*      */     } 
/*      */     
/*  251 */     float maxOffset = 0.0F;
/*  252 */     float width = glyphPositions[glyphCount - 1];
/*  253 */     for (int i = glyphCount - 2; i >= 0; i--) {
/*  254 */       float x = glyphPositions[i];
/*  255 */       if (width - x > visibleWidth)
/*  256 */         break;  maxOffset = x;
/*      */     } 
/*  258 */     if (-this.renderOffset > maxOffset) this.renderOffset = -maxOffset;
/*      */ 
/*      */     
/*  261 */     this.visibleTextStart = 0;
/*  262 */     float startX = 0.0F;
/*  263 */     for (int j = 0; j < glyphCount; j++) {
/*  264 */       if (glyphPositions[j] >= -this.renderOffset) {
/*  265 */         this.visibleTextStart = j;
/*  266 */         startX = glyphPositions[j];
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/*      */     
/*  272 */     int end = this.visibleTextStart + 1;
/*  273 */     float endX = visibleWidth - this.renderOffset;
/*  274 */     for (int n = Math.min(this.displayText.length(), glyphCount); end <= n && 
/*  275 */       glyphPositions[end] <= endX; end++);
/*  276 */     this.visibleTextEnd = Math.max(0, end - 1);
/*      */     
/*  278 */     if ((this.textHAlign & 0x8) == 0) {
/*  279 */       this.textOffset = visibleWidth - glyphPositions[this.visibleTextEnd] - this.fontOffset + startX;
/*  280 */       if ((this.textHAlign & 0x1) != 0) this.textOffset = Math.round(this.textOffset * 0.5F); 
/*      */     } else {
/*  282 */       this.textOffset = startX + this.renderOffset;
/*      */     } 
/*      */     
/*  285 */     if (this.hasSelection) {
/*  286 */       int minIndex = Math.min(this.cursor, this.selectionStart);
/*  287 */       int maxIndex = Math.max(this.cursor, this.selectionStart);
/*  288 */       float minX = Math.max(glyphPositions[minIndex] - glyphPositions[this.visibleTextStart], -this.textOffset);
/*  289 */       float maxX = Math.min(glyphPositions[maxIndex] - glyphPositions[this.visibleTextStart], visibleWidth - this.textOffset);
/*  290 */       this.selectionX = minX;
/*  291 */       this.selectionWidth = maxX - minX - (this.style.font.getData()).cursorX;
/*      */     } 
/*      */   }
/*      */   @Null
/*      */   protected Drawable getBackgroundDrawable() {
/*  296 */     if (this.disabled && this.style.disabledBackground != null) return this.style.disabledBackground; 
/*  297 */     if (this.style.focusedBackground != null && hasKeyboardFocus()) return this.style.focusedBackground; 
/*  298 */     return this.style.background;
/*      */   }
/*      */   
/*      */   public void draw(Batch batch, float parentAlpha) {
/*  302 */     boolean focused = hasKeyboardFocus();
/*  303 */     if (focused != this.focused || (focused && !this.blinkTask.isScheduled())) {
/*  304 */       this.focused = focused;
/*  305 */       this.blinkTask.cancel();
/*  306 */       this.cursorOn = focused;
/*  307 */       if (focused)
/*  308 */       { Timer.schedule(this.blinkTask, this.blinkTime, this.blinkTime); }
/*      */       else
/*  310 */       { this.keyRepeatTask.cancel(); } 
/*  311 */     } else if (!focused) {
/*  312 */       this.cursorOn = false;
/*      */     } 
/*  314 */     BitmapFont font = this.style.font;
/*  315 */     Color fontColor = (this.disabled && this.style.disabledFontColor != null) ? this.style.disabledFontColor : ((focused && this.style.focusedFontColor != null) ? this.style.focusedFontColor : this.style.fontColor);
/*      */     
/*  317 */     Drawable selection = this.style.selection;
/*  318 */     Drawable cursorPatch = this.style.cursor;
/*  319 */     Drawable background = getBackgroundDrawable();
/*      */     
/*  321 */     Color color = getColor();
/*  322 */     float x = getX();
/*  323 */     float y = getY();
/*  324 */     float width = getWidth();
/*  325 */     float height = getHeight();
/*      */     
/*  327 */     batch.setColor(color.r, color.g, color.b, color.a * parentAlpha);
/*  328 */     float bgLeftWidth = 0.0F, bgRightWidth = 0.0F;
/*  329 */     if (background != null) {
/*  330 */       background.draw(batch, x, y, width, height);
/*  331 */       bgLeftWidth = background.getLeftWidth();
/*  332 */       bgRightWidth = background.getRightWidth();
/*      */     } 
/*      */     
/*  335 */     float textY = getTextY(font, background);
/*  336 */     calculateOffsets();
/*      */     
/*  338 */     if (focused && this.hasSelection && selection != null) {
/*  339 */       drawSelection(selection, batch, font, x + bgLeftWidth, y + textY);
/*      */     }
/*      */     
/*  342 */     float yOffset = font.isFlipped() ? -this.textHeight : 0.0F;
/*  343 */     if (this.displayText.length() == 0) {
/*  344 */       if (!focused && this.messageText != null) {
/*  345 */         BitmapFont messageFont = (this.style.messageFont != null) ? this.style.messageFont : font;
/*  346 */         if (this.style.messageFontColor != null) {
/*  347 */           messageFont.setColor(this.style.messageFontColor.r, this.style.messageFontColor.g, this.style.messageFontColor.b, this.style.messageFontColor.a * color.a * parentAlpha);
/*      */         } else {
/*      */           
/*  350 */           messageFont.setColor(0.7F, 0.7F, 0.7F, color.a * parentAlpha);
/*  351 */         }  drawMessageText(batch, messageFont, x + bgLeftWidth, y + textY + yOffset, width - bgLeftWidth - bgRightWidth);
/*      */       } 
/*      */     } else {
/*  354 */       font.setColor(fontColor.r, fontColor.g, fontColor.b, fontColor.a * color.a * parentAlpha);
/*  355 */       drawText(batch, font, x + bgLeftWidth, y + textY + yOffset);
/*      */     } 
/*  357 */     if (!this.disabled && this.cursorOn && cursorPatch != null) {
/*  358 */       drawCursor(cursorPatch, batch, font, x + bgLeftWidth, y + textY);
/*      */     }
/*      */   }
/*      */   
/*      */   protected float getTextY(BitmapFont font, @Null Drawable background) {
/*  363 */     float height = getHeight();
/*  364 */     float textY = this.textHeight / 2.0F + font.getDescent();
/*  365 */     if (background != null) {
/*  366 */       float bottom = background.getBottomHeight();
/*  367 */       textY = textY + (height - background.getTopHeight() - bottom) / 2.0F + bottom;
/*      */     } else {
/*  369 */       textY += height / 2.0F;
/*      */     } 
/*  371 */     if (font.usesIntegerPositions()) textY = (int)textY; 
/*  372 */     return textY;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void drawSelection(Drawable selection, Batch batch, BitmapFont font, float x, float y) {
/*  377 */     selection.draw(batch, x + this.textOffset + this.selectionX + this.fontOffset, y - this.textHeight - font.getDescent(), this.selectionWidth, this.textHeight);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void drawText(Batch batch, BitmapFont font, float x, float y) {
/*  382 */     font.draw(batch, this.displayText, x + this.textOffset, y, this.visibleTextStart, this.visibleTextEnd, 0.0F, 8, false);
/*      */   }
/*      */   
/*      */   protected void drawMessageText(Batch batch, BitmapFont font, float x, float y, float maxWidth) {
/*  386 */     font.draw(batch, this.messageText, x, y, 0, this.messageText.length(), maxWidth, this.textHAlign, false, "...");
/*      */   }
/*      */   
/*      */   protected void drawCursor(Drawable cursorPatch, Batch batch, BitmapFont font, float x, float y) {
/*  390 */     cursorPatch.draw(batch, x + this.textOffset + this.glyphPositions
/*  391 */         .get(this.cursor) - this.glyphPositions.get(this.visibleTextStart) + this.fontOffset + (font.getData()).cursorX, y - this.textHeight - font
/*  392 */         .getDescent(), cursorPatch.getMinWidth(), this.textHeight);
/*      */   }
/*      */   
/*      */   void updateDisplayText() {
/*  396 */     BitmapFont font = this.style.font;
/*  397 */     BitmapFont.BitmapFontData data = font.getData();
/*  398 */     String text = this.text;
/*  399 */     int textLength = text.length();
/*      */     
/*  401 */     StringBuilder buffer = new StringBuilder();
/*  402 */     for (int i = 0; i < textLength; i++) {
/*  403 */       char c = text.charAt(i);
/*  404 */       buffer.append(data.hasGlyph(c) ? c : 32);
/*      */     } 
/*  406 */     String newDisplayText = buffer.toString();
/*      */     
/*  408 */     if (this.passwordMode && data.hasGlyph(this.passwordCharacter)) {
/*  409 */       if (this.passwordBuffer == null) this.passwordBuffer = new StringBuilder(newDisplayText.length()); 
/*  410 */       if (this.passwordBuffer.length() > textLength) {
/*  411 */         this.passwordBuffer.setLength(textLength);
/*      */       } else {
/*  413 */         for (int j = this.passwordBuffer.length(); j < textLength; j++)
/*  414 */           this.passwordBuffer.append(this.passwordCharacter); 
/*      */       } 
/*  416 */       this.displayText = this.passwordBuffer;
/*      */     } else {
/*  418 */       this.displayText = newDisplayText;
/*      */     } 
/*  420 */     this.layout.setText(font, this.displayText.toString().replace('\r', ' ').replace('\n', ' '));
/*  421 */     this.glyphPositions.clear();
/*  422 */     float x = 0.0F;
/*  423 */     if (this.layout.runs.size > 0) {
/*  424 */       GlyphLayout.GlyphRun run = (GlyphLayout.GlyphRun)this.layout.runs.first();
/*  425 */       FloatArray xAdvances = run.xAdvances;
/*  426 */       this.fontOffset = xAdvances.first();
/*  427 */       for (int j = 1, n = xAdvances.size; j < n; j++) {
/*  428 */         this.glyphPositions.add(x);
/*  429 */         x += xAdvances.get(j);
/*      */       } 
/*      */     } else {
/*  432 */       this.fontOffset = 0.0F;
/*  433 */     }  this.glyphPositions.add(x);
/*      */     
/*  435 */     this.visibleTextStart = Math.min(this.visibleTextStart, this.glyphPositions.size - 1);
/*  436 */     this.visibleTextEnd = MathUtils.clamp(this.visibleTextEnd, this.visibleTextStart, this.glyphPositions.size - 1);
/*      */     
/*  438 */     if (this.selectionStart > newDisplayText.length()) this.selectionStart = textLength;
/*      */   
/*      */   }
/*      */   
/*      */   public void copy() {
/*  443 */     if (this.hasSelection && !this.passwordMode) {
/*  444 */       this.clipboard.setContents(this.text.substring(Math.min(this.cursor, this.selectionStart), Math.max(this.cursor, this.selectionStart)));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void cut() {
/*  451 */     cut(this.programmaticChangeEvents);
/*      */   }
/*      */   
/*      */   void cut(boolean fireChangeEvent) {
/*  455 */     if (this.hasSelection && !this.passwordMode) {
/*  456 */       copy();
/*  457 */       this.cursor = delete(fireChangeEvent);
/*  458 */       updateDisplayText();
/*      */     } 
/*      */   }
/*      */   
/*      */   void paste(@Null String content, boolean fireChangeEvent) {
/*  463 */     if (content == null)
/*  464 */       return;  StringBuilder buffer = new StringBuilder();
/*  465 */     int textLength = this.text.length();
/*  466 */     if (this.hasSelection) textLength -= Math.abs(this.cursor - this.selectionStart); 
/*  467 */     BitmapFont.BitmapFontData data = this.style.font.getData();
/*  468 */     for (int i = 0, n = content.length(); i < n && 
/*  469 */       withinMaxLength(textLength + buffer.length()); i++) {
/*  470 */       char c = content.charAt(i);
/*  471 */       if ((this.writeEnters && (c == '\n' || c == '\r')) || (
/*  472 */         c != '\r' && c != '\n' && (
/*  473 */         !this.onlyFontChars || data.hasGlyph(c)) && (
/*  474 */         this.filter == null || this.filter.acceptChar(this, c))))
/*      */       {
/*  476 */         buffer.append(c); } 
/*      */     } 
/*  478 */     content = buffer.toString();
/*      */     
/*  480 */     if (this.hasSelection) this.cursor = delete(fireChangeEvent); 
/*  481 */     if (fireChangeEvent) {
/*  482 */       changeText(this.text, insert(this.cursor, content, this.text));
/*      */     } else {
/*  484 */       this.text = insert(this.cursor, content, this.text);
/*  485 */     }  updateDisplayText();
/*  486 */     this.cursor += content.length();
/*      */   }
/*      */   
/*      */   String insert(int position, CharSequence text, String to) {
/*  490 */     if (to.length() == 0) return text.toString(); 
/*  491 */     return to.substring(0, position) + text + to.substring(position, to.length());
/*      */   }
/*      */   
/*      */   int delete(boolean fireChangeEvent) {
/*  495 */     int from = this.selectionStart;
/*  496 */     int to = this.cursor;
/*  497 */     int minIndex = Math.min(from, to);
/*  498 */     int maxIndex = Math.max(from, to);
/*      */     
/*  500 */     String newText = ((minIndex > 0) ? this.text.substring(0, minIndex) : "") + ((maxIndex < this.text.length()) ? this.text.substring(maxIndex, this.text.length()) : "");
/*  501 */     if (fireChangeEvent) {
/*  502 */       changeText(this.text, newText);
/*      */     } else {
/*  504 */       this.text = newText;
/*  505 */     }  clearSelection();
/*  506 */     return minIndex;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void next(boolean up) {
/*  513 */     Stage stage = getStage();
/*  514 */     if (stage == null)
/*  515 */       return;  TextField current = this;
/*  516 */     Vector2 currentCoords = current.getParent().localToStageCoordinates(tmp2.set(current.getX(), current.getY()));
/*  517 */     Vector2 bestCoords = tmp1;
/*      */     while (true) {
/*  519 */       TextField textField = current.findNextTextField(stage.getActors(), (TextField)null, bestCoords, currentCoords, up);
/*  520 */       if (textField == null) {
/*  521 */         if (up) {
/*  522 */           currentCoords.set(-3.4028235E38F, -3.4028235E38F);
/*      */         } else {
/*  524 */           currentCoords.set(Float.MAX_VALUE, Float.MAX_VALUE);
/*  525 */         }  textField = current.findNextTextField(stage.getActors(), (TextField)null, bestCoords, currentCoords, up);
/*      */       } 
/*  527 */       if (textField == null) {
/*  528 */         Gdx.input.setOnscreenKeyboardVisible(false);
/*      */         break;
/*      */       } 
/*  531 */       if (stage.setKeyboardFocus(textField)) {
/*  532 */         textField.selectAll();
/*      */         break;
/*      */       } 
/*  535 */       current = textField;
/*  536 */       currentCoords.set(bestCoords);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   private TextField findNextTextField(Array<Actor> actors, @Null TextField best, Vector2 bestCoords, Vector2 currentCoords, boolean up) {
/*  543 */     for (int i = 0, n = actors.size; i < n; i++) {
/*  544 */       Actor actor = (Actor)actors.get(i);
/*  545 */       if (actor instanceof TextField) {
/*  546 */         if (actor != this) {
/*  547 */           TextField textField = (TextField)actor;
/*  548 */           if (!textField.isDisabled() && textField.focusTraversal && textField.ascendantsVisible())
/*  549 */           { Vector2 actorCoords = actor.getParent().localToStageCoordinates(tmp3.set(actor.getX(), actor.getY()));
/*  550 */             boolean below = (actorCoords.y != currentCoords.y && (((actorCoords.y < currentCoords.y) ? 1 : 0) ^ up) != 0);
/*  551 */             boolean right = (actorCoords.y == currentCoords.y && (((actorCoords.x > currentCoords.x) ? 1 : 0) ^ up) != 0);
/*  552 */             if (below || right)
/*  553 */             { boolean better = (best == null || (actorCoords.y != bestCoords.y && (((actorCoords.y > bestCoords.y) ? 1 : 0) ^ up) != 0));
/*  554 */               if (!better) better = (actorCoords.y == bestCoords.y && (((actorCoords.x < bestCoords.x) ? 1 : 0) ^ up) != 0); 
/*  555 */               if (better)
/*  556 */               { best = (TextField)actor;
/*  557 */                 bestCoords.set(actorCoords); }  }  } 
/*      */         } 
/*  559 */       } else if (actor instanceof Group) {
/*  560 */         best = findNextTextField((Array<Actor>)((Group)actor).getChildren(), best, bestCoords, currentCoords, up);
/*      */       } 
/*  562 */     }  return best;
/*      */   }
/*      */   
/*      */   public InputListener getDefaultInputListener() {
/*  566 */     return this.inputListener;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setTextFieldListener(@Null TextFieldListener listener) {
/*  571 */     this.listener = listener;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setTextFieldFilter(@Null TextFieldFilter filter) {
/*  576 */     this.filter = filter;
/*      */   }
/*      */   @Null
/*      */   public TextFieldFilter getTextFieldFilter() {
/*  580 */     return this.filter;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setFocusTraversal(boolean focusTraversal) {
/*  585 */     this.focusTraversal = focusTraversal;
/*      */   }
/*      */   
/*      */   @Null
/*      */   public String getMessageText() {
/*  590 */     return this.messageText;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setMessageText(@Null String messageText) {
/*  596 */     this.messageText = messageText;
/*      */   }
/*      */ 
/*      */   
/*      */   public void appendText(@Null String str) {
/*  601 */     if (str == null) str = "";
/*      */     
/*  603 */     clearSelection();
/*  604 */     this.cursor = this.text.length();
/*  605 */     paste(str, this.programmaticChangeEvents);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setText(@Null String str) {
/*  610 */     if (str == null) str = ""; 
/*  611 */     if (str.equals(this.text))
/*      */       return; 
/*  613 */     clearSelection();
/*  614 */     String oldText = this.text;
/*  615 */     this.text = "";
/*  616 */     paste(str, false);
/*  617 */     if (this.programmaticChangeEvents) changeText(oldText, this.text); 
/*  618 */     this.cursor = 0;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getText() {
/*  623 */     return this.text;
/*      */   }
/*      */ 
/*      */   
/*      */   boolean changeText(String oldText, String newText) {
/*  628 */     if (newText.equals(oldText)) return false; 
/*  629 */     this.text = newText;
/*  630 */     ChangeListener.ChangeEvent changeEvent = (ChangeListener.ChangeEvent)Pools.obtain(ChangeListener.ChangeEvent.class);
/*  631 */     boolean cancelled = fire((Event)changeEvent);
/*  632 */     if (cancelled) this.text = oldText; 
/*  633 */     Pools.free(changeEvent);
/*  634 */     return !cancelled;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setProgrammaticChangeEvents(boolean programmaticChangeEvents) {
/*  640 */     this.programmaticChangeEvents = programmaticChangeEvents;
/*      */   }
/*      */   
/*      */   public boolean getProgrammaticChangeEvents() {
/*  644 */     return this.programmaticChangeEvents;
/*      */   }
/*      */   
/*      */   public int getSelectionStart() {
/*  648 */     return this.selectionStart;
/*      */   }
/*      */   
/*      */   public String getSelection() {
/*  652 */     return this.hasSelection ? this.text.substring(Math.min(this.selectionStart, this.cursor), Math.max(this.selectionStart, this.cursor)) : "";
/*      */   }
/*      */ 
/*      */   
/*      */   public void setSelection(int selectionStart, int selectionEnd) {
/*  657 */     if (selectionStart < 0) throw new IllegalArgumentException("selectionStart must be >= 0"); 
/*  658 */     if (selectionEnd < 0) throw new IllegalArgumentException("selectionEnd must be >= 0"); 
/*  659 */     selectionStart = Math.min(this.text.length(), selectionStart);
/*  660 */     selectionEnd = Math.min(this.text.length(), selectionEnd);
/*  661 */     if (selectionEnd == selectionStart) {
/*  662 */       clearSelection();
/*      */       return;
/*      */     } 
/*  665 */     if (selectionEnd < selectionStart) {
/*  666 */       int temp = selectionEnd;
/*  667 */       selectionEnd = selectionStart;
/*  668 */       selectionStart = temp;
/*      */     } 
/*      */     
/*  671 */     this.hasSelection = true;
/*  672 */     this.selectionStart = selectionStart;
/*  673 */     this.cursor = selectionEnd;
/*      */   }
/*      */   
/*      */   public void selectAll() {
/*  677 */     setSelection(0, this.text.length());
/*      */   }
/*      */   
/*      */   public void clearSelection() {
/*  681 */     this.hasSelection = false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setCursorPosition(int cursorPosition) {
/*  686 */     if (cursorPosition < 0) throw new IllegalArgumentException("cursorPosition must be >= 0"); 
/*  687 */     clearSelection();
/*  688 */     this.cursor = Math.min(cursorPosition, this.text.length());
/*      */   }
/*      */   
/*      */   public int getCursorPosition() {
/*  692 */     return this.cursor;
/*      */   }
/*      */ 
/*      */   
/*      */   public OnscreenKeyboard getOnscreenKeyboard() {
/*  697 */     return this.keyboard;
/*      */   }
/*      */   
/*      */   public void setOnscreenKeyboard(OnscreenKeyboard keyboard) {
/*  701 */     this.keyboard = keyboard;
/*      */   }
/*      */   
/*      */   public void setClipboard(Clipboard clipboard) {
/*  705 */     this.clipboard = clipboard;
/*      */   }
/*      */   
/*      */   public float getPrefWidth() {
/*  709 */     return 150.0F;
/*      */   }
/*      */   
/*      */   public float getPrefHeight() {
/*  713 */     float topAndBottom = 0.0F, minHeight = 0.0F;
/*  714 */     if (this.style.background != null) {
/*  715 */       topAndBottom = Math.max(topAndBottom, this.style.background.getBottomHeight() + this.style.background.getTopHeight());
/*  716 */       minHeight = Math.max(minHeight, this.style.background.getMinHeight());
/*      */     } 
/*  718 */     if (this.style.focusedBackground != null) {
/*  719 */       topAndBottom = Math.max(topAndBottom, this.style.focusedBackground
/*  720 */           .getBottomHeight() + this.style.focusedBackground.getTopHeight());
/*  721 */       minHeight = Math.max(minHeight, this.style.focusedBackground.getMinHeight());
/*      */     } 
/*  723 */     if (this.style.disabledBackground != null) {
/*  724 */       topAndBottom = Math.max(topAndBottom, this.style.disabledBackground
/*  725 */           .getBottomHeight() + this.style.disabledBackground.getTopHeight());
/*  726 */       minHeight = Math.max(minHeight, this.style.disabledBackground.getMinHeight());
/*      */     } 
/*  728 */     return Math.max(topAndBottom + this.textHeight, minHeight);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setAlignment(int alignment) {
/*  734 */     this.textHAlign = alignment;
/*      */   }
/*      */   
/*      */   public int getAlignment() {
/*  738 */     return this.textHAlign;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPasswordMode(boolean passwordMode) {
/*  744 */     this.passwordMode = passwordMode;
/*  745 */     updateDisplayText();
/*      */   }
/*      */   
/*      */   public boolean isPasswordMode() {
/*  749 */     return this.passwordMode;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPasswordCharacter(char passwordCharacter) {
/*  755 */     this.passwordCharacter = passwordCharacter;
/*  756 */     if (this.passwordMode) updateDisplayText(); 
/*      */   }
/*      */   
/*      */   public void setBlinkTime(float blinkTime) {
/*  760 */     this.blinkTime = blinkTime;
/*      */   }
/*      */   
/*      */   public void setDisabled(boolean disabled) {
/*  764 */     this.disabled = disabled;
/*      */   }
/*      */   
/*      */   public boolean isDisabled() {
/*  768 */     return this.disabled;
/*      */   }
/*      */   
/*      */   protected void moveCursor(boolean forward, boolean jump) {
/*  772 */     int limit = forward ? this.text.length() : 0;
/*  773 */     int charOffset = forward ? 0 : -1; do {  }
/*  774 */     while ((forward ? (++this.cursor < limit) : (--this.cursor > limit)) && jump && 
/*  775 */       continueCursor(this.cursor, charOffset));
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean continueCursor(int index, int offset) {
/*  780 */     char c = this.text.charAt(index + offset);
/*  781 */     return isWordCharacter(c);
/*      */   }
/*      */   
/*      */   class KeyRepeatTask extends Timer.Task {
/*      */     int keycode;
/*      */     
/*      */     public void run() {
/*  788 */       if (TextField.this.getStage() == null) {
/*  789 */         cancel();
/*      */         return;
/*      */       } 
/*  792 */       TextField.this.inputListener.keyDown(null, this.keycode);
/*      */     }
/*      */   }
/*      */   
/*      */   public static interface TextFieldListener
/*      */   {
/*      */     void keyTyped(TextField param1TextField, char param1Char);
/*      */   }
/*      */   
/*      */   public static interface TextFieldFilter
/*      */   {
/*      */     boolean acceptChar(TextField param1TextField, char param1Char);
/*      */     
/*      */     public static class DigitsOnlyFilter
/*      */       implements TextFieldFilter
/*      */     {
/*      */       public boolean acceptChar(TextField textField, char c) {
/*  809 */         return Character.isDigit(c);
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public static interface OnscreenKeyboard
/*      */   {
/*      */     void show(boolean param1Boolean);
/*      */   }
/*      */ 
/*      */   
/*      */   public static class DefaultOnscreenKeyboard
/*      */     implements OnscreenKeyboard
/*      */   {
/*      */     public void show(boolean visible) {
/*  825 */       Gdx.input.setOnscreenKeyboardVisible(visible);
/*      */     }
/*      */   }
/*      */   
/*      */   public class TextFieldClickListener
/*      */     extends ClickListener {
/*      */     public void clicked(InputEvent event, float x, float y) {
/*  832 */       int count = getTapCount() % 4;
/*  833 */       if (count == 0) TextField.this.clearSelection(); 
/*  834 */       if (count == 2) {
/*  835 */         int[] array = TextField.this.wordUnderCursor(x);
/*  836 */         TextField.this.setSelection(array[0], array[1]);
/*      */       } 
/*  838 */       if (count == 3) TextField.this.selectAll(); 
/*      */     }
/*      */     
/*      */     public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
/*  842 */       if (!super.touchDown(event, x, y, pointer, button)) return false; 
/*  843 */       if (pointer == 0 && button != 0) return false; 
/*  844 */       if (TextField.this.disabled) return true; 
/*  845 */       setCursorPosition(x, y);
/*  846 */       TextField.this.selectionStart = TextField.this.cursor;
/*  847 */       Stage stage = TextField.this.getStage();
/*  848 */       if (stage != null) stage.setKeyboardFocus(TextField.this); 
/*  849 */       TextField.this.keyboard.show(true);
/*  850 */       TextField.this.hasSelection = true;
/*  851 */       return true;
/*      */     }
/*      */     
/*      */     public void touchDragged(InputEvent event, float x, float y, int pointer) {
/*  855 */       super.touchDragged(event, x, y, pointer);
/*  856 */       setCursorPosition(x, y);
/*      */     }
/*      */     
/*      */     public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
/*  860 */       if (TextField.this.selectionStart == TextField.this.cursor) TextField.this.hasSelection = false; 
/*  861 */       super.touchUp(event, x, y, pointer, button);
/*      */     }
/*      */     
/*      */     protected void setCursorPosition(float x, float y) {
/*  865 */       TextField.this.cursor = TextField.this.letterUnderCursor(x);
/*      */       
/*  867 */       TextField.this.cursorOn = TextField.this.focused;
/*  868 */       TextField.this.blinkTask.cancel();
/*  869 */       if (TextField.this.focused) Timer.schedule(TextField.this.blinkTask, TextField.this.blinkTime, TextField.this.blinkTime); 
/*      */     }
/*      */     
/*      */     protected void goHome(boolean jump) {
/*  873 */       TextField.this.cursor = 0;
/*      */     }
/*      */     
/*      */     protected void goEnd(boolean jump) {
/*  877 */       TextField.this.cursor = TextField.this.text.length();
/*      */     }
/*      */     
/*      */     public boolean keyDown(InputEvent event, int keycode) {
/*  881 */       if (TextField.this.disabled) return false;
/*      */       
/*  883 */       TextField.this.cursorOn = TextField.this.focused;
/*  884 */       TextField.this.blinkTask.cancel();
/*  885 */       if (TextField.this.focused) Timer.schedule(TextField.this.blinkTask, TextField.this.blinkTime, TextField.this.blinkTime);
/*      */       
/*  887 */       if (!TextField.this.hasKeyboardFocus()) return false;
/*      */       
/*  889 */       boolean repeat = false;
/*  890 */       boolean ctrl = UIUtils.ctrl();
/*  891 */       boolean jump = (ctrl && !TextField.this.passwordMode);
/*  892 */       boolean handled = true;
/*      */       
/*  894 */       if (ctrl) {
/*  895 */         String oldText; switch (keycode) {
/*      */           case 50:
/*  897 */             TextField.this.paste(TextField.this.clipboard.getContents(), true);
/*  898 */             repeat = true;
/*      */             break;
/*      */           case 31:
/*      */           case 124:
/*  902 */             TextField.this.copy();
/*  903 */             return true;
/*      */           case 52:
/*  905 */             TextField.this.cut(true);
/*  906 */             return true;
/*      */           case 29:
/*  908 */             TextField.this.selectAll();
/*  909 */             return true;
/*      */           case 54:
/*  911 */             oldText = TextField.this.text;
/*  912 */             TextField.this.setText(TextField.this.undoText);
/*  913 */             TextField.this.undoText = oldText;
/*  914 */             TextField.this.updateDisplayText();
/*  915 */             return true;
/*      */           default:
/*  917 */             handled = false;
/*      */             break;
/*      */         } 
/*      */       } 
/*  921 */       if (UIUtils.shift())
/*  922 */       { switch (keycode) {
/*      */           case 124:
/*  924 */             TextField.this.paste(TextField.this.clipboard.getContents(), true);
/*      */             break;
/*      */           case 112:
/*  927 */             TextField.this.cut(true);
/*      */             break;
/*      */         } 
/*      */ 
/*      */ 
/*      */         
/*  933 */         int temp = TextField.this.cursor;
/*      */ 
/*      */         
/*  936 */         switch (keycode)
/*      */         { case 21:
/*  938 */             TextField.this.moveCursor(false, jump);
/*  939 */             repeat = true;
/*  940 */             handled = true;
/*      */             break;
/*      */           case 22:
/*  943 */             TextField.this.moveCursor(true, jump);
/*  944 */             repeat = true;
/*  945 */             handled = true;
/*      */             break;
/*      */           case 3:
/*  948 */             goHome(jump);
/*  949 */             handled = true;
/*      */             break;
/*      */           case 123:
/*  952 */             goEnd(jump);
/*  953 */             handled = true;
/*      */             break;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           default:
/*  991 */             TextField.this.cursor = MathUtils.clamp(TextField.this.cursor, 0, TextField.this.text.length());
/*      */             
/*  993 */             if (repeat) scheduleKeyRepeatTask(keycode); 
/*  994 */             return handled; }  if (!TextField.this.hasSelection) { TextField.this.selectionStart = temp; TextField.this.hasSelection = true; }  }  switch (keycode) { case 21: TextField.this.moveCursor(false, jump); TextField.this.clearSelection(); repeat = true; handled = true;
/*      */         case 22: TextField.this.moveCursor(true, jump); TextField.this.clearSelection(); repeat = true; handled = true;
/*      */         case 3: goHome(jump); TextField.this.clearSelection(); handled = true;
/*      */         case 123:
/*  998 */           goEnd(jump); TextField.this.clearSelection(); handled = true; }  } protected void scheduleKeyRepeatTask(int keycode) { if (!TextField.this.keyRepeatTask.isScheduled() || TextField.this.keyRepeatTask.keycode != keycode) {
/*  999 */         TextField.this.keyRepeatTask.keycode = keycode;
/* 1000 */         TextField.this.keyRepeatTask.cancel();
/* 1001 */         Timer.schedule(TextField.this.keyRepeatTask, TextField.keyRepeatInitialTime, TextField.keyRepeatTime);
/*      */       }  }
/*      */ 
/*      */     
/*      */     public boolean keyUp(InputEvent event, int keycode) {
/* 1006 */       if (TextField.this.disabled) return false; 
/* 1007 */       TextField.this.keyRepeatTask.cancel();
/* 1008 */       return true;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     protected boolean checkFocusTraversal(char character) {
/* 1016 */       return (TextField.this.focusTraversal && (character == '\t' || ((character == '\r' || character == '\n') && (UIUtils.isAndroid || UIUtils.isIos))));
/*      */     }
/*      */ 
/*      */     
/*      */     public boolean keyTyped(InputEvent event, char character) {
/* 1021 */       if (TextField.this.disabled) return false;
/*      */ 
/*      */       
/* 1024 */       switch (character) {
/*      */         case '\b':
/*      */         case '\t':
/*      */         case '\n':
/*      */         case '\r':
/*      */           break;
/*      */         default:
/* 1031 */           if (character < ' ') return false; 
/*      */           break;
/*      */       } 
/* 1034 */       if (!TextField.this.hasKeyboardFocus()) return false;
/*      */       
/* 1036 */       if (UIUtils.isMac && Gdx.input.isKeyPressed(63)) return true;
/*      */       
/* 1038 */       if (checkFocusTraversal(character)) {
/* 1039 */         TextField.this.next(UIUtils.shift());
/*      */       } else {
/* 1041 */         boolean enter = (character == '\r' || character == '\n');
/* 1042 */         boolean delete = (character == '');
/* 1043 */         boolean backspace = (character == '\b');
/* 1044 */         boolean add = enter ? TextField.this.writeEnters : ((!TextField.this.onlyFontChars || TextField.this.style.font.getData().hasGlyph(character)));
/* 1045 */         boolean remove = (backspace || delete);
/* 1046 */         if (add || remove) {
/* 1047 */           String oldText = TextField.this.text;
/* 1048 */           int oldCursor = TextField.this.cursor;
/* 1049 */           if (remove) {
/* 1050 */             if (TextField.this.hasSelection) {
/* 1051 */               TextField.this.cursor = TextField.this.delete(false);
/*      */             } else {
/* 1053 */               if (backspace && TextField.this.cursor > 0) {
/* 1054 */                 TextField.this.text = TextField.this.text.substring(0, TextField.this.cursor - 1) + TextField.this.text.substring(TextField.this.cursor--);
/* 1055 */                 TextField.this.renderOffset = 0.0F;
/*      */               } 
/* 1057 */               if (delete && TextField.this.cursor < TextField.this.text.length()) {
/* 1058 */                 TextField.this.text = TextField.this.text.substring(0, TextField.this.cursor) + TextField.this.text.substring(TextField.this.cursor + 1);
/*      */               }
/*      */             } 
/*      */           }
/* 1062 */           if (add && !remove) {
/*      */             
/* 1064 */             if (!enter && TextField.this.filter != null && !TextField.this.filter.acceptChar(TextField.this, character)) return true; 
/* 1065 */             if (!TextField.this.withinMaxLength(TextField.this.text.length() - (TextField.this.hasSelection ? Math.abs(TextField.this.cursor - TextField.this.selectionStart) : 0))) return true; 
/* 1066 */             if (TextField.this.hasSelection) TextField.this.cursor = TextField.this.delete(false); 
/* 1067 */             String insertion = enter ? "\n" : String.valueOf(character);
/* 1068 */             TextField.this.text = TextField.this.insert(TextField.this.cursor++, insertion, TextField.this.text);
/*      */           } 
/* 1070 */           String tempUndoText = TextField.this.undoText;
/* 1071 */           if (TextField.this.changeText(oldText, TextField.this.text)) {
/* 1072 */             long time = System.currentTimeMillis();
/* 1073 */             if (time - 750L > TextField.this.lastChangeTime) TextField.this.undoText = oldText; 
/* 1074 */             TextField.this.lastChangeTime = time;
/* 1075 */             TextField.this.updateDisplayText();
/*      */           } else {
/* 1077 */             TextField.this.cursor = oldCursor;
/*      */           } 
/*      */         } 
/* 1080 */       }  if (TextField.this.listener != null) TextField.this.listener.keyTyped(TextField.this, character); 
/* 1081 */       return true;
/*      */     } }
/*      */   public static class TextFieldStyle { public BitmapFont font; public Color fontColor; @Null
/*      */     public Color focusedFontColor; @Null
/*      */     public Color disabledFontColor; @Null
/*      */     public Drawable background; @Null
/*      */     public Drawable focusedBackground; @Null
/*      */     public Drawable disabledBackground;
/*      */     @Null
/*      */     public Drawable cursor;
/*      */     @Null
/*      */     public Drawable selection;
/*      */     @Null
/*      */     public BitmapFont messageFont;
/*      */     @Null
/*      */     public Color messageFontColor;
/*      */     
/*      */     public TextFieldStyle() {}
/*      */     
/*      */     public TextFieldStyle(BitmapFont font, Color fontColor, @Null Drawable cursor, @Null Drawable selection, @Null Drawable background) {
/* 1101 */       this.font = font;
/* 1102 */       this.fontColor = fontColor;
/* 1103 */       this.cursor = cursor;
/* 1104 */       this.selection = selection;
/* 1105 */       this.background = background;
/*      */     }
/*      */     
/*      */     public TextFieldStyle(TextFieldStyle style) {
/* 1109 */       this.font = style.font;
/* 1110 */       if (style.fontColor != null) this.fontColor = new Color(style.fontColor); 
/* 1111 */       if (style.focusedFontColor != null) this.focusedFontColor = new Color(style.focusedFontColor); 
/* 1112 */       if (style.disabledFontColor != null) this.disabledFontColor = new Color(style.disabledFontColor);
/*      */       
/* 1114 */       this.background = style.background;
/* 1115 */       this.focusedBackground = style.focusedBackground;
/* 1116 */       this.disabledBackground = style.disabledBackground;
/* 1117 */       this.cursor = style.cursor;
/* 1118 */       this.selection = style.selection;
/*      */       
/* 1120 */       this.messageFont = style.messageFont;
/* 1121 */       if (style.messageFontColor != null) this.messageFontColor = new Color(style.messageFontColor); 
/*      */     } }
/*      */ 
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\TextField.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */