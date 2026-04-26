/*     */ package com.badlogic.gdx.backends.lwjgl3;
/*     */ 
/*     */ import com.badlogic.gdx.AbstractInput;
/*     */ import com.badlogic.gdx.Input;
/*     */ import com.badlogic.gdx.InputEventQueue;
/*     */ import com.badlogic.gdx.InputProcessor;
/*     */ import com.badlogic.gdx.graphics.glutils.HdpiMode;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ import org.lwjgl.glfw.GLFWCharCallback;
/*     */ import org.lwjgl.glfw.GLFWCharCallbackI;
/*     */ import org.lwjgl.glfw.GLFWCursorPosCallback;
/*     */ import org.lwjgl.glfw.GLFWCursorPosCallbackI;
/*     */ import org.lwjgl.glfw.GLFWKeyCallback;
/*     */ import org.lwjgl.glfw.GLFWKeyCallbackI;
/*     */ import org.lwjgl.glfw.GLFWMouseButtonCallback;
/*     */ import org.lwjgl.glfw.GLFWMouseButtonCallbackI;
/*     */ import org.lwjgl.glfw.GLFWScrollCallback;
/*     */ import org.lwjgl.glfw.GLFWScrollCallbackI;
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
/*     */ public class DefaultLwjgl3Input
/*     */   extends AbstractInput
/*     */   implements Lwjgl3Input
/*     */ {
/*     */   final Lwjgl3Window window;
/*     */   private InputProcessor inputProcessor;
/*  35 */   final InputEventQueue eventQueue = new InputEventQueue();
/*     */   
/*     */   int mouseX;
/*     */   
/*     */   int mouseY;
/*     */   int mousePressed;
/*  41 */   final boolean[] justPressedButtons = new boolean[5]; int deltaX; int deltaY; boolean justTouched;
/*     */   char lastCharacter;
/*     */   
/*  44 */   private GLFWKeyCallback keyCallback = new GLFWKeyCallback()
/*     */     {
/*     */       public void invoke(long window, int key, int scancode, int action, int mods) {
/*  47 */         DefaultLwjgl3Input.this.keyCallback(window, key, scancode, action, mods);
/*     */       }
/*     */     };
/*     */   
/*  51 */   GLFWCharCallback charCallback = new GLFWCharCallback()
/*     */     {
/*     */       public void invoke(long window, int codepoint) {
/*  54 */         if ((codepoint & 0xFF00) == 63232)
/*  55 */           return;  DefaultLwjgl3Input.this.lastCharacter = (char)codepoint;
/*  56 */         DefaultLwjgl3Input.this.window.getGraphics().requestRendering();
/*  57 */         DefaultLwjgl3Input.this.eventQueue.keyTyped((char)codepoint, System.nanoTime());
/*     */       }
/*     */     };
/*     */   
/*  61 */   private GLFWScrollCallback scrollCallback = new GLFWScrollCallback()
/*     */     {
/*     */       public void invoke(long window, double scrollX, double scrollY) {
/*  64 */         DefaultLwjgl3Input.this.window.getGraphics().requestRendering();
/*  65 */         DefaultLwjgl3Input.this.eventQueue.scrolled(-((float)scrollX), -((float)scrollY), System.nanoTime());
/*     */       }
/*     */     };
/*     */   
/*  69 */   private GLFWCursorPosCallback cursorPosCallback = new GLFWCursorPosCallback()
/*     */     {
/*     */       private int logicalMouseY;
/*     */       private int logicalMouseX;
/*     */       
/*     */       public void invoke(long windowHandle, double x, double y) {
/*  75 */         DefaultLwjgl3Input.this.deltaX = (int)x - this.logicalMouseX;
/*  76 */         DefaultLwjgl3Input.this.deltaY = (int)y - this.logicalMouseY;
/*  77 */         DefaultLwjgl3Input.this.mouseX = this.logicalMouseX = (int)x;
/*  78 */         DefaultLwjgl3Input.this.mouseY = this.logicalMouseY = (int)y;
/*     */         
/*  80 */         if ((DefaultLwjgl3Input.this.window.getConfig()).hdpiMode == HdpiMode.Pixels) {
/*  81 */           float xScale = DefaultLwjgl3Input.this.window.getGraphics().getBackBufferWidth() / DefaultLwjgl3Input.this.window.getGraphics().getLogicalWidth();
/*  82 */           float yScale = DefaultLwjgl3Input.this.window.getGraphics().getBackBufferHeight() / DefaultLwjgl3Input.this.window.getGraphics().getLogicalHeight();
/*  83 */           DefaultLwjgl3Input.this.deltaX = (int)(DefaultLwjgl3Input.this.deltaX * xScale);
/*  84 */           DefaultLwjgl3Input.this.deltaY = (int)(DefaultLwjgl3Input.this.deltaY * yScale);
/*  85 */           DefaultLwjgl3Input.this.mouseX = (int)(DefaultLwjgl3Input.this.mouseX * xScale);
/*  86 */           DefaultLwjgl3Input.this.mouseY = (int)(DefaultLwjgl3Input.this.mouseY * yScale);
/*     */         } 
/*     */         
/*  89 */         DefaultLwjgl3Input.this.window.getGraphics().requestRendering();
/*  90 */         long time = System.nanoTime();
/*  91 */         if (DefaultLwjgl3Input.this.mousePressed > 0) {
/*  92 */           DefaultLwjgl3Input.this.eventQueue.touchDragged(DefaultLwjgl3Input.this.mouseX, DefaultLwjgl3Input.this.mouseY, 0, time);
/*     */         } else {
/*  94 */           DefaultLwjgl3Input.this.eventQueue.mouseMoved(DefaultLwjgl3Input.this.mouseX, DefaultLwjgl3Input.this.mouseY, time);
/*     */         } 
/*     */       }
/*     */     };
/*     */   
/*  99 */   private GLFWMouseButtonCallback mouseButtonCallback = new GLFWMouseButtonCallback()
/*     */     {
/*     */       public void invoke(long window, int button, int action, int mods) {
/* 102 */         int gdxButton = toGdxButton(button);
/* 103 */         if (button != -1 && gdxButton == -1)
/*     */           return; 
/* 105 */         long time = System.nanoTime();
/* 106 */         if (action == 1) {
/* 107 */           DefaultLwjgl3Input.this.mousePressed++;
/* 108 */           DefaultLwjgl3Input.this.justTouched = true;
/* 109 */           DefaultLwjgl3Input.this.justPressedButtons[gdxButton] = true;
/* 110 */           DefaultLwjgl3Input.this.window.getGraphics().requestRendering();
/* 111 */           DefaultLwjgl3Input.this.eventQueue.touchDown(DefaultLwjgl3Input.this.mouseX, DefaultLwjgl3Input.this.mouseY, 0, gdxButton, time);
/*     */         } else {
/* 113 */           DefaultLwjgl3Input.this.mousePressed = Math.max(0, DefaultLwjgl3Input.this.mousePressed - 1);
/* 114 */           DefaultLwjgl3Input.this.window.getGraphics().requestRendering();
/* 115 */           DefaultLwjgl3Input.this.eventQueue.touchUp(DefaultLwjgl3Input.this.mouseX, DefaultLwjgl3Input.this.mouseY, 0, gdxButton, time);
/*     */         } 
/*     */       }
/*     */       
/*     */       private int toGdxButton(int button) {
/* 120 */         if (button == 0) return 0; 
/* 121 */         if (button == 1) return 1; 
/* 122 */         if (button == 2) return 2; 
/* 123 */         if (button == 3) return 3; 
/* 124 */         if (button == 4) return 4; 
/* 125 */         return -1;
/*     */       }
/*     */     };
/*     */   
/*     */   public DefaultLwjgl3Input(Lwjgl3Window window) {
/* 130 */     this.window = window;
/* 131 */     windowHandleChanged(window.getWindowHandle());
/*     */   }
/*     */   void keyCallback(long window, int key, int scancode, int action, int mods) {
/*     */     char character;
/* 135 */     switch (action) {
/*     */       case 1:
/* 137 */         key = getGdxKeyCode(key);
/* 138 */         this.eventQueue.keyDown(key, System.nanoTime());
/* 139 */         this.pressedKeyCount++;
/* 140 */         this.keyJustPressed = true;
/* 141 */         this.pressedKeys[key] = true;
/* 142 */         this.justPressedKeys[key] = true;
/* 143 */         this.window.getGraphics().requestRendering();
/* 144 */         this.lastCharacter = Character.MIN_VALUE;
/* 145 */         character = characterForKeyCode(key);
/* 146 */         if (character != '\000') this.charCallback.invoke(window, character); 
/*     */         break;
/*     */       case 0:
/* 149 */         key = getGdxKeyCode(key);
/* 150 */         this.pressedKeyCount--;
/* 151 */         this.pressedKeys[key] = false;
/* 152 */         this.window.getGraphics().requestRendering();
/* 153 */         this.eventQueue.keyUp(key, System.nanoTime());
/*     */         break;
/*     */       case 2:
/* 156 */         if (this.lastCharacter != '\000') {
/* 157 */           this.window.getGraphics().requestRendering();
/* 158 */           this.eventQueue.keyTyped(this.lastCharacter, System.nanoTime());
/*     */         } 
/*     */         break;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void resetPollingStates() {
/* 166 */     this.justTouched = false;
/* 167 */     this.keyJustPressed = false; int i;
/* 168 */     for (i = 0; i < this.justPressedKeys.length; i++) {
/* 169 */       this.justPressedKeys[i] = false;
/*     */     }
/* 171 */     for (i = 0; i < this.justPressedButtons.length; i++) {
/* 172 */       this.justPressedButtons[i] = false;
/*     */     }
/* 174 */     this.eventQueue.drain(null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void windowHandleChanged(long windowHandle) {
/* 179 */     resetPollingStates();
/* 180 */     GLFW.glfwSetKeyCallback(this.window.getWindowHandle(), (GLFWKeyCallbackI)this.keyCallback);
/* 181 */     GLFW.glfwSetCharCallback(this.window.getWindowHandle(), (GLFWCharCallbackI)this.charCallback);
/* 182 */     GLFW.glfwSetScrollCallback(this.window.getWindowHandle(), (GLFWScrollCallbackI)this.scrollCallback);
/* 183 */     GLFW.glfwSetCursorPosCallback(this.window.getWindowHandle(), (GLFWCursorPosCallbackI)this.cursorPosCallback);
/* 184 */     GLFW.glfwSetMouseButtonCallback(this.window.getWindowHandle(), (GLFWMouseButtonCallbackI)this.mouseButtonCallback);
/*     */   }
/*     */ 
/*     */   
/*     */   public void update() {
/* 189 */     this.eventQueue.drain(this.inputProcessor);
/*     */   }
/*     */ 
/*     */   
/*     */   public void prepareNext() {
/* 194 */     if (this.justTouched) {
/* 195 */       this.justTouched = false;
/* 196 */       for (int i = 0; i < this.justPressedButtons.length; i++) {
/* 197 */         this.justPressedButtons[i] = false;
/*     */       }
/*     */     } 
/*     */     
/* 201 */     if (this.keyJustPressed) {
/* 202 */       this.keyJustPressed = false;
/* 203 */       for (int i = 0; i < this.justPressedKeys.length; i++) {
/* 204 */         this.justPressedKeys[i] = false;
/*     */       }
/*     */     } 
/* 207 */     this.deltaX = 0;
/* 208 */     this.deltaY = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxPointers() {
/* 213 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getX() {
/* 218 */     return this.mouseX;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getX(int pointer) {
/* 223 */     return (pointer == 0) ? this.mouseX : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDeltaX() {
/* 228 */     return this.deltaX;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDeltaX(int pointer) {
/* 233 */     return (pointer == 0) ? this.deltaX : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getY() {
/* 238 */     return this.mouseY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getY(int pointer) {
/* 243 */     return (pointer == 0) ? this.mouseY : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDeltaY() {
/* 248 */     return this.deltaY;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDeltaY(int pointer) {
/* 253 */     return (pointer == 0) ? this.deltaY : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTouched() {
/* 258 */     return (GLFW.glfwGetMouseButton(this.window.getWindowHandle(), 0) == 1 || 
/* 259 */       GLFW.glfwGetMouseButton(this.window.getWindowHandle(), 1) == 1 || 
/* 260 */       GLFW.glfwGetMouseButton(this.window.getWindowHandle(), 2) == 1 || 
/* 261 */       GLFW.glfwGetMouseButton(this.window.getWindowHandle(), 3) == 1 || 
/* 262 */       GLFW.glfwGetMouseButton(this.window.getWindowHandle(), 4) == 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean justTouched() {
/* 267 */     return this.justTouched;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTouched(int pointer) {
/* 272 */     return (pointer == 0) ? isTouched() : false;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPressure() {
/* 277 */     return getPressure(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPressure(int pointer) {
/* 282 */     return isTouched(pointer) ? 1.0F : 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isButtonPressed(int button) {
/* 287 */     return (GLFW.glfwGetMouseButton(this.window.getWindowHandle(), button) == 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isButtonJustPressed(int button) {
/* 292 */     if (button < 0 || button >= this.justPressedButtons.length) {
/* 293 */       return false;
/*     */     }
/* 295 */     return this.justPressedButtons[button];
/*     */   }
/*     */ 
/*     */   
/*     */   public void getTextInput(Input.TextInputListener listener, String title, String text, String hint) {
/* 300 */     getTextInput(listener, title, text, hint, Input.OnscreenKeyboardType.Default);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void getTextInput(Input.TextInputListener listener, String title, String text, String hint, Input.OnscreenKeyboardType type) {
/* 306 */     listener.canceled();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long getCurrentEventTime() {
/* 312 */     return this.eventQueue.getCurrentEventTime();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setInputProcessor(InputProcessor processor) {
/* 317 */     this.inputProcessor = processor;
/*     */   }
/*     */ 
/*     */   
/*     */   public InputProcessor getInputProcessor() {
/* 322 */     return this.inputProcessor;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCursorCatched(boolean catched) {
/* 327 */     GLFW.glfwSetInputMode(this.window.getWindowHandle(), 208897, catched ? 212995 : 212993);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCursorCatched() {
/* 333 */     return (GLFW.glfwGetInputMode(this.window.getWindowHandle(), 208897) == 212995);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCursorPosition(int x, int y) {
/* 338 */     if ((this.window.getConfig()).hdpiMode == HdpiMode.Pixels) {
/* 339 */       float xScale = this.window.getGraphics().getLogicalWidth() / this.window.getGraphics().getBackBufferWidth();
/* 340 */       float yScale = this.window.getGraphics().getLogicalHeight() / this.window.getGraphics().getBackBufferHeight();
/* 341 */       x = (int)(x * xScale);
/* 342 */       y = (int)(y * yScale);
/*     */     } 
/* 344 */     GLFW.glfwSetCursorPos(this.window.getWindowHandle(), x, y);
/*     */   }
/*     */ 
/*     */   
/*     */   protected char characterForKeyCode(int key) {
/* 349 */     switch (key) {
/*     */       case 67:
/* 351 */         return '\b';
/*     */       case 61:
/* 353 */         return '\t';
/*     */       case 112:
/* 355 */         return '';
/*     */       case 66:
/*     */       case 160:
/* 358 */         return '\n';
/*     */     } 
/* 360 */     return Character.MIN_VALUE;
/*     */   }
/*     */   
/*     */   public int getGdxKeyCode(int lwjglKeyCode) {
/* 364 */     switch (lwjglKeyCode) {
/*     */       case 32:
/* 366 */         return 62;
/*     */       case 39:
/* 368 */         return 75;
/*     */       case 44:
/* 370 */         return 55;
/*     */       case 45:
/* 372 */         return 69;
/*     */       case 46:
/* 374 */         return 56;
/*     */       case 47:
/* 376 */         return 76;
/*     */       case 48:
/* 378 */         return 7;
/*     */       case 49:
/* 380 */         return 8;
/*     */       case 50:
/* 382 */         return 9;
/*     */       case 51:
/* 384 */         return 10;
/*     */       case 52:
/* 386 */         return 11;
/*     */       case 53:
/* 388 */         return 12;
/*     */       case 54:
/* 390 */         return 13;
/*     */       case 55:
/* 392 */         return 14;
/*     */       case 56:
/* 394 */         return 15;
/*     */       case 57:
/* 396 */         return 16;
/*     */       case 59:
/* 398 */         return 74;
/*     */       case 61:
/* 400 */         return 70;
/*     */       case 65:
/* 402 */         return 29;
/*     */       case 66:
/* 404 */         return 30;
/*     */       case 67:
/* 406 */         return 31;
/*     */       case 68:
/* 408 */         return 32;
/*     */       case 69:
/* 410 */         return 33;
/*     */       case 70:
/* 412 */         return 34;
/*     */       case 71:
/* 414 */         return 35;
/*     */       case 72:
/* 416 */         return 36;
/*     */       case 73:
/* 418 */         return 37;
/*     */       case 74:
/* 420 */         return 38;
/*     */       case 75:
/* 422 */         return 39;
/*     */       case 76:
/* 424 */         return 40;
/*     */       case 77:
/* 426 */         return 41;
/*     */       case 78:
/* 428 */         return 42;
/*     */       case 79:
/* 430 */         return 43;
/*     */       case 80:
/* 432 */         return 44;
/*     */       case 81:
/* 434 */         return 45;
/*     */       case 82:
/* 436 */         return 46;
/*     */       case 83:
/* 438 */         return 47;
/*     */       case 84:
/* 440 */         return 48;
/*     */       case 85:
/* 442 */         return 49;
/*     */       case 86:
/* 444 */         return 50;
/*     */       case 87:
/* 446 */         return 51;
/*     */       case 88:
/* 448 */         return 52;
/*     */       case 89:
/* 450 */         return 53;
/*     */       case 90:
/* 452 */         return 54;
/*     */       case 91:
/* 454 */         return 71;
/*     */       case 92:
/* 456 */         return 73;
/*     */       case 93:
/* 458 */         return 72;
/*     */       case 96:
/* 460 */         return 68;
/*     */       case 161:
/*     */       case 162:
/* 463 */         return 0;
/*     */       case 256:
/* 465 */         return 111;
/*     */       case 257:
/* 467 */         return 66;
/*     */       case 258:
/* 469 */         return 61;
/*     */       case 259:
/* 471 */         return 67;
/*     */       case 260:
/* 473 */         return 124;
/*     */       case 261:
/* 475 */         return 112;
/*     */       case 262:
/* 477 */         return 22;
/*     */       case 263:
/* 479 */         return 21;
/*     */       case 264:
/* 481 */         return 20;
/*     */       case 265:
/* 483 */         return 19;
/*     */       case 266:
/* 485 */         return 92;
/*     */       case 267:
/* 487 */         return 93;
/*     */       case 268:
/* 489 */         return 3;
/*     */       case 269:
/* 491 */         return 123;
/*     */       case 280:
/* 493 */         return 115;
/*     */       case 281:
/* 495 */         return 116;
/*     */       case 283:
/* 497 */         return 120;
/*     */       case 284:
/* 499 */         return 121;
/*     */       case 290:
/* 501 */         return 131;
/*     */       case 291:
/* 503 */         return 132;
/*     */       case 292:
/* 505 */         return 133;
/*     */       case 293:
/* 507 */         return 134;
/*     */       case 294:
/* 509 */         return 135;
/*     */       case 295:
/* 511 */         return 136;
/*     */       case 296:
/* 513 */         return 137;
/*     */       case 297:
/* 515 */         return 138;
/*     */       case 298:
/* 517 */         return 139;
/*     */       case 299:
/* 519 */         return 140;
/*     */       case 300:
/* 521 */         return 141;
/*     */       case 301:
/* 523 */         return 142;
/*     */       case 302:
/* 525 */         return 183;
/*     */       case 303:
/* 527 */         return 184;
/*     */       case 304:
/* 529 */         return 185;
/*     */       case 305:
/* 531 */         return 186;
/*     */       case 306:
/* 533 */         return 187;
/*     */       case 307:
/* 535 */         return 188;
/*     */       case 308:
/* 537 */         return 189;
/*     */       case 309:
/* 539 */         return 190;
/*     */       case 310:
/* 541 */         return 191;
/*     */       case 311:
/* 543 */         return 192;
/*     */       case 312:
/* 545 */         return 193;
/*     */       case 313:
/* 547 */         return 194;
/*     */       case 314:
/* 549 */         return 0;
/*     */       case 282:
/* 551 */         return 143;
/*     */       case 320:
/* 553 */         return 144;
/*     */       case 321:
/* 555 */         return 145;
/*     */       case 322:
/* 557 */         return 146;
/*     */       case 323:
/* 559 */         return 147;
/*     */       case 324:
/* 561 */         return 148;
/*     */       case 325:
/* 563 */         return 149;
/*     */       case 326:
/* 565 */         return 150;
/*     */       case 327:
/* 567 */         return 151;
/*     */       case 328:
/* 569 */         return 152;
/*     */       case 329:
/* 571 */         return 153;
/*     */       case 330:
/* 573 */         return 158;
/*     */       case 331:
/* 575 */         return 154;
/*     */       case 332:
/* 577 */         return 155;
/*     */       case 333:
/* 579 */         return 156;
/*     */       case 334:
/* 581 */         return 157;
/*     */       case 335:
/* 583 */         return 160;
/*     */       case 336:
/* 585 */         return 161;
/*     */       case 340:
/* 587 */         return 59;
/*     */       case 341:
/* 589 */         return 129;
/*     */       case 342:
/* 591 */         return 57;
/*     */       case 343:
/* 593 */         return 63;
/*     */       case 344:
/* 595 */         return 60;
/*     */       case 345:
/* 597 */         return 130;
/*     */       case 346:
/* 599 */         return 58;
/*     */       case 347:
/* 601 */         return 63;
/*     */       case 348:
/* 603 */         return 82;
/*     */     } 
/* 605 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 611 */     this.keyCallback.free();
/* 612 */     this.charCallback.free();
/* 613 */     this.scrollCallback.free();
/* 614 */     this.cursorPosCallback.free();
/* 615 */     this.mouseButtonCallback.free();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public float getAccelerometerX() {
/* 624 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getAccelerometerY() {
/* 629 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getAccelerometerZ() {
/* 634 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPeripheralAvailable(Input.Peripheral peripheral) {
/* 639 */     return (peripheral == Input.Peripheral.HardwareKeyboard);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRotation() {
/* 644 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public Input.Orientation getNativeOrientation() {
/* 649 */     return Input.Orientation.Landscape;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOnscreenKeyboardVisible(boolean visible) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOnscreenKeyboardVisible(boolean visible, Input.OnscreenKeyboardType type) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void vibrate(int milliseconds) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void vibrate(long[] pattern, int repeat) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancelVibrate() {}
/*     */ 
/*     */   
/*     */   public float getAzimuth() {
/* 674 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPitch() {
/* 679 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRoll() {
/* 684 */     return 0.0F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void getRotationMatrix(float[] matrix) {}
/*     */ 
/*     */   
/*     */   public float getGyroscopeX() {
/* 693 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getGyroscopeY() {
/* 698 */     return 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getGyroscopeZ() {
/* 703 */     return 0.0F;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\DefaultLwjgl3Input.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */