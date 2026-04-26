/*     */ package com.badlogic.gdx.input;
/*     */ 
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.Input;
/*     */ import com.badlogic.gdx.InputProcessor;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.IOException;
/*     */ import java.net.InetAddress;
/*     */ import java.net.ServerSocket;
/*     */ import java.net.Socket;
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
/*     */ public class RemoteInput
/*     */   implements Runnable, Input
/*     */ {
/*     */   private static final int MAX_TOUCHES = 20;
/*     */   
/*     */   public static interface RemoteInputListener
/*     */   {
/*     */     void onConnected();
/*     */     
/*     */     void onDisconnected();
/*     */   }
/*     */   
/*     */   class KeyEvent
/*     */   {
/*     */     static final int KEY_DOWN = 0;
/*     */     static final int KEY_UP = 1;
/*     */     static final int KEY_TYPED = 2;
/*     */     long timeStamp;
/*     */     int type;
/*     */     int keyCode;
/*     */     char keyChar;
/*     */   }
/*     */   
/*     */   class TouchEvent
/*     */   {
/*     */     static final int TOUCH_DOWN = 0;
/*     */     static final int TOUCH_UP = 1;
/*     */     static final int TOUCH_DRAGGED = 2;
/*     */     long timeStamp;
/*     */     int type;
/*     */     int x;
/*     */     int y;
/*     */     int pointer;
/*     */   }
/*     */   
/*     */   class EventTrigger
/*     */     implements Runnable
/*     */   {
/*     */     RemoteInput.TouchEvent touchEvent;
/*     */     RemoteInput.KeyEvent keyEvent;
/*     */     
/*     */     public EventTrigger(RemoteInput.TouchEvent touchEvent, RemoteInput.KeyEvent keyEvent) {
/*  82 */       this.touchEvent = touchEvent;
/*  83 */       this.keyEvent = keyEvent;
/*     */     }
/*     */ 
/*     */     
/*     */     public void run() {
/*  88 */       RemoteInput.this.justTouched = false;
/*  89 */       if (RemoteInput.this.keyJustPressed) {
/*  90 */         RemoteInput.this.keyJustPressed = false;
/*  91 */         for (int i = 0; i < RemoteInput.this.justPressedKeys.length; i++) {
/*  92 */           RemoteInput.this.justPressedKeys[i] = false;
/*     */         }
/*     */       } 
/*     */       
/*  96 */       if (RemoteInput.this.processor != null) {
/*  97 */         if (this.touchEvent != null) {
/*  98 */           switch (this.touchEvent.type) {
/*     */             case 0:
/* 100 */               RemoteInput.this.deltaX[this.touchEvent.pointer] = 0;
/* 101 */               RemoteInput.this.deltaY[this.touchEvent.pointer] = 0;
/* 102 */               RemoteInput.this.processor.touchDown(this.touchEvent.x, this.touchEvent.y, this.touchEvent.pointer, 0);
/* 103 */               RemoteInput.this.isTouched[this.touchEvent.pointer] = true;
/* 104 */               RemoteInput.this.justTouched = true;
/*     */               break;
/*     */             case 1:
/* 107 */               RemoteInput.this.deltaX[this.touchEvent.pointer] = 0;
/* 108 */               RemoteInput.this.deltaY[this.touchEvent.pointer] = 0;
/* 109 */               RemoteInput.this.processor.touchUp(this.touchEvent.x, this.touchEvent.y, this.touchEvent.pointer, 0);
/* 110 */               RemoteInput.this.isTouched[this.touchEvent.pointer] = false;
/*     */               break;
/*     */             case 2:
/* 113 */               RemoteInput.this.deltaX[this.touchEvent.pointer] = this.touchEvent.x - RemoteInput.this.touchX[this.touchEvent.pointer];
/* 114 */               RemoteInput.this.deltaY[this.touchEvent.pointer] = this.touchEvent.y - RemoteInput.this.touchY[this.touchEvent.pointer];
/* 115 */               RemoteInput.this.processor.touchDragged(this.touchEvent.x, this.touchEvent.y, this.touchEvent.pointer);
/*     */               break;
/*     */           } 
/* 118 */           RemoteInput.this.touchX[this.touchEvent.pointer] = this.touchEvent.x;
/* 119 */           RemoteInput.this.touchY[this.touchEvent.pointer] = this.touchEvent.y;
/*     */         } 
/* 121 */         if (this.keyEvent != null) {
/* 122 */           switch (this.keyEvent.type) {
/*     */             case 0:
/* 124 */               RemoteInput.this.processor.keyDown(this.keyEvent.keyCode);
/* 125 */               if (!RemoteInput.this.keys[this.keyEvent.keyCode]) {
/* 126 */                 RemoteInput.this.keyCount++;
/* 127 */                 RemoteInput.this.keys[this.keyEvent.keyCode] = true;
/*     */               } 
/* 129 */               RemoteInput.this.keyJustPressed = true;
/* 130 */               RemoteInput.this.justPressedKeys[this.keyEvent.keyCode] = true;
/*     */               break;
/*     */             case 1:
/* 133 */               RemoteInput.this.processor.keyUp(this.keyEvent.keyCode);
/* 134 */               if (RemoteInput.this.keys[this.keyEvent.keyCode]) {
/* 135 */                 RemoteInput.this.keyCount--;
/* 136 */                 RemoteInput.this.keys[this.keyEvent.keyCode] = false;
/*     */               } 
/*     */               break;
/*     */             case 2:
/* 140 */               RemoteInput.this.processor.keyTyped(this.keyEvent.keyChar);
/*     */               break;
/*     */           } 
/*     */         }
/*     */       } else {
/* 145 */         if (this.touchEvent != null) {
/* 146 */           switch (this.touchEvent.type) {
/*     */             case 0:
/* 148 */               RemoteInput.this.deltaX[this.touchEvent.pointer] = 0;
/* 149 */               RemoteInput.this.deltaY[this.touchEvent.pointer] = 0;
/* 150 */               RemoteInput.this.isTouched[this.touchEvent.pointer] = true;
/* 151 */               RemoteInput.this.justTouched = true;
/*     */               break;
/*     */             case 1:
/* 154 */               RemoteInput.this.deltaX[this.touchEvent.pointer] = 0;
/* 155 */               RemoteInput.this.deltaY[this.touchEvent.pointer] = 0;
/* 156 */               RemoteInput.this.isTouched[this.touchEvent.pointer] = false;
/*     */               break;
/*     */             case 2:
/* 159 */               RemoteInput.this.deltaX[this.touchEvent.pointer] = this.touchEvent.x - RemoteInput.this.touchX[this.touchEvent.pointer];
/* 160 */               RemoteInput.this.deltaY[this.touchEvent.pointer] = this.touchEvent.y - RemoteInput.this.touchY[this.touchEvent.pointer];
/*     */               break;
/*     */           } 
/* 163 */           RemoteInput.this.touchX[this.touchEvent.pointer] = this.touchEvent.x;
/* 164 */           RemoteInput.this.touchY[this.touchEvent.pointer] = this.touchEvent.y;
/*     */         } 
/* 166 */         if (this.keyEvent != null) {
/* 167 */           if (this.keyEvent.type == 0) {
/* 168 */             if (!RemoteInput.this.keys[this.keyEvent.keyCode]) {
/* 169 */               RemoteInput.this.keyCount++;
/* 170 */               RemoteInput.this.keys[this.keyEvent.keyCode] = true;
/*     */             } 
/* 172 */             RemoteInput.this.keyJustPressed = true;
/* 173 */             RemoteInput.this.justPressedKeys[this.keyEvent.keyCode] = true;
/*     */           } 
/* 175 */           if (this.keyEvent.type == 1 && 
/* 176 */             RemoteInput.this.keys[this.keyEvent.keyCode]) {
/* 177 */             RemoteInput.this.keyCount--;
/* 178 */             RemoteInput.this.keys[this.keyEvent.keyCode] = false;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 188 */   public static int DEFAULT_PORT = 8190;
/*     */   private ServerSocket serverSocket;
/* 190 */   private float[] accel = new float[3];
/* 191 */   private float[] gyrate = new float[3];
/* 192 */   private float[] compass = new float[3];
/*     */   private boolean multiTouch = false;
/* 194 */   private float remoteWidth = 0.0F;
/* 195 */   private float remoteHeight = 0.0F;
/*     */   private boolean connected = false;
/*     */   private RemoteInputListener listener;
/* 198 */   int keyCount = 0;
/* 199 */   boolean[] keys = new boolean[256];
/*     */   boolean keyJustPressed = false;
/* 201 */   boolean[] justPressedKeys = new boolean[256];
/* 202 */   int[] deltaX = new int[20];
/* 203 */   int[] deltaY = new int[20];
/* 204 */   int[] touchX = new int[20];
/* 205 */   int[] touchY = new int[20];
/* 206 */   boolean[] isTouched = new boolean[20];
/*     */   boolean justTouched = false;
/* 208 */   InputProcessor processor = null;
/*     */   private final int port;
/*     */   public final String[] ips;
/*     */   
/*     */   public RemoteInput() {
/* 213 */     this(DEFAULT_PORT);
/*     */   }
/*     */   
/*     */   public RemoteInput(RemoteInputListener listener) {
/* 217 */     this(DEFAULT_PORT, listener);
/*     */   }
/*     */   
/*     */   public RemoteInput(int port) {
/* 221 */     this(port, null);
/*     */   }
/*     */   
/*     */   public RemoteInput(int port, RemoteInputListener listener) {
/* 225 */     this.listener = listener;
/*     */     try {
/* 227 */       this.port = port;
/* 228 */       this.serverSocket = new ServerSocket(port);
/* 229 */       Thread thread = new Thread(this);
/* 230 */       thread.setDaemon(true);
/* 231 */       thread.start();
/* 232 */       InetAddress[] allByName = InetAddress.getAllByName(InetAddress.getLocalHost().getHostName());
/* 233 */       this.ips = new String[allByName.length];
/* 234 */       for (int i = 0; i < allByName.length; i++) {
/* 235 */         this.ips[i] = allByName[i].getHostAddress();
/*     */       }
/* 237 */     } catch (Exception e) {
/* 238 */       throw new GdxRuntimeException("Couldn't open listening socket at port '" + port + "'", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void run() {
/*     */     while (true) {
/*     */       try {
/* 246 */         this.connected = false;
/* 247 */         if (this.listener != null) this.listener.onDisconnected();
/*     */         
/* 249 */         System.out.println("listening, port " + this.port);
/* 250 */         Socket socket = null;
/*     */         
/* 252 */         socket = this.serverSocket.accept();
/* 253 */         socket.setTcpNoDelay(true);
/* 254 */         socket.setSoTimeout(3000);
/* 255 */         this.connected = true;
/* 256 */         if (this.listener != null) this.listener.onConnected();
/*     */         
/* 258 */         DataInputStream in = new DataInputStream(socket.getInputStream());
/* 259 */         this.multiTouch = in.readBoolean();
/*     */         while (true) {
/* 261 */           int event = in.readInt();
/* 262 */           KeyEvent keyEvent = null;
/* 263 */           TouchEvent touchEvent = null;
/* 264 */           switch (event) {
/*     */             case 6:
/* 266 */               this.accel[0] = in.readFloat();
/* 267 */               this.accel[1] = in.readFloat();
/* 268 */               this.accel[2] = in.readFloat();
/*     */               break;
/*     */             case 7:
/* 271 */               this.compass[0] = in.readFloat();
/* 272 */               this.compass[1] = in.readFloat();
/* 273 */               this.compass[2] = in.readFloat();
/*     */               break;
/*     */             case 8:
/* 276 */               this.remoteWidth = in.readFloat();
/* 277 */               this.remoteHeight = in.readFloat();
/*     */               break;
/*     */             case 9:
/* 280 */               this.gyrate[0] = in.readFloat();
/* 281 */               this.gyrate[1] = in.readFloat();
/* 282 */               this.gyrate[2] = in.readFloat();
/*     */               break;
/*     */             case 0:
/* 285 */               keyEvent = new KeyEvent();
/* 286 */               keyEvent.keyCode = in.readInt();
/* 287 */               keyEvent.type = 0;
/*     */               break;
/*     */             case 1:
/* 290 */               keyEvent = new KeyEvent();
/* 291 */               keyEvent.keyCode = in.readInt();
/* 292 */               keyEvent.type = 1;
/*     */               break;
/*     */             case 2:
/* 295 */               keyEvent = new KeyEvent();
/* 296 */               keyEvent.keyChar = in.readChar();
/* 297 */               keyEvent.type = 2;
/*     */               break;
/*     */             case 3:
/* 300 */               touchEvent = new TouchEvent();
/* 301 */               touchEvent.x = (int)(in.readInt() / this.remoteWidth * Gdx.graphics.getWidth());
/* 302 */               touchEvent.y = (int)(in.readInt() / this.remoteHeight * Gdx.graphics.getHeight());
/* 303 */               touchEvent.pointer = in.readInt();
/* 304 */               touchEvent.type = 0;
/*     */               break;
/*     */             case 4:
/* 307 */               touchEvent = new TouchEvent();
/* 308 */               touchEvent.x = (int)(in.readInt() / this.remoteWidth * Gdx.graphics.getWidth());
/* 309 */               touchEvent.y = (int)(in.readInt() / this.remoteHeight * Gdx.graphics.getHeight());
/* 310 */               touchEvent.pointer = in.readInt();
/* 311 */               touchEvent.type = 1;
/*     */               break;
/*     */             case 5:
/* 314 */               touchEvent = new TouchEvent();
/* 315 */               touchEvent.x = (int)(in.readInt() / this.remoteWidth * Gdx.graphics.getWidth());
/* 316 */               touchEvent.y = (int)(in.readInt() / this.remoteHeight * Gdx.graphics.getHeight());
/* 317 */               touchEvent.pointer = in.readInt();
/* 318 */               touchEvent.type = 2;
/*     */               break;
/*     */           } 
/*     */           
/* 322 */           Gdx.app.postRunnable(new EventTrigger(touchEvent, keyEvent));
/*     */         }  break;
/* 324 */       } catch (IOException e) {
/* 325 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isConnected() {
/* 331 */     return this.connected;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getAccelerometerX() {
/* 336 */     return this.accel[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public float getAccelerometerY() {
/* 341 */     return this.accel[1];
/*     */   }
/*     */ 
/*     */   
/*     */   public float getAccelerometerZ() {
/* 346 */     return this.accel[2];
/*     */   }
/*     */ 
/*     */   
/*     */   public float getGyroscopeX() {
/* 351 */     return this.gyrate[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public float getGyroscopeY() {
/* 356 */     return this.gyrate[1];
/*     */   }
/*     */ 
/*     */   
/*     */   public float getGyroscopeZ() {
/* 361 */     return this.gyrate[2];
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxPointers() {
/* 366 */     return 20;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getX() {
/* 371 */     return this.touchX[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public int getX(int pointer) {
/* 376 */     return this.touchX[pointer];
/*     */   }
/*     */ 
/*     */   
/*     */   public int getY() {
/* 381 */     return this.touchY[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public int getY(int pointer) {
/* 386 */     return this.touchY[pointer];
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTouched() {
/* 391 */     return this.isTouched[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean justTouched() {
/* 396 */     return this.justTouched;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isTouched(int pointer) {
/* 401 */     return this.isTouched[pointer];
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPressure() {
/* 406 */     return getPressure(0);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPressure(int pointer) {
/* 411 */     return isTouched(pointer) ? 1.0F : 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isButtonPressed(int button) {
/* 416 */     if (button != 0) return false; 
/* 417 */     for (int i = 0; i < this.isTouched.length; i++) {
/* 418 */       if (this.isTouched[i]) return true; 
/* 419 */     }  return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isButtonJustPressed(int button) {
/* 424 */     return (button == 0 && this.justTouched);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isKeyPressed(int key) {
/* 429 */     if (key == -1) {
/* 430 */       return (this.keyCount > 0);
/*     */     }
/* 432 */     if (key < 0 || key > 255) {
/* 433 */       return false;
/*     */     }
/* 435 */     return this.keys[key];
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isKeyJustPressed(int key) {
/* 440 */     if (key == -1) {
/* 441 */       return this.keyJustPressed;
/*     */     }
/* 443 */     if (key < 0 || key > 255) {
/* 444 */       return false;
/*     */     }
/* 446 */     return this.justPressedKeys[key];
/*     */   }
/*     */ 
/*     */   
/*     */   public void getTextInput(Input.TextInputListener listener, String title, String text, String hint) {
/* 451 */     Gdx.app.getInput().getTextInput(listener, title, text, hint);
/*     */   }
/*     */ 
/*     */   
/*     */   public void getTextInput(Input.TextInputListener listener, String title, String text, String hint, Input.OnscreenKeyboardType type) {
/* 456 */     Gdx.app.getInput().getTextInput(listener, title, text, hint, type);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOnscreenKeyboardVisible(boolean visible) {}
/*     */ 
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
/*     */   
/*     */   public float getAzimuth() {
/* 484 */     return this.compass[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPitch() {
/* 489 */     return this.compass[1];
/*     */   }
/*     */ 
/*     */   
/*     */   public float getRoll() {
/* 494 */     return this.compass[2];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCatchBackKey(boolean catchBack) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCatchBackKey() {
/* 504 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCatchMenuKey(boolean catchMenu) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCatchMenuKey() {
/* 514 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCatchKey(int keycode, boolean catchKey) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCatchKey(int keycode) {
/* 524 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setInputProcessor(InputProcessor processor) {
/* 529 */     this.processor = processor;
/*     */   }
/*     */ 
/*     */   
/*     */   public InputProcessor getInputProcessor() {
/* 534 */     return this.processor;
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] getIPs() {
/* 539 */     return this.ips;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPeripheralAvailable(Input.Peripheral peripheral) {
/* 544 */     if (peripheral == Input.Peripheral.Accelerometer) return true; 
/* 545 */     if (peripheral == Input.Peripheral.Compass) return true; 
/* 546 */     if (peripheral == Input.Peripheral.MultitouchScreen) return this.multiTouch; 
/* 547 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRotation() {
/* 552 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public Input.Orientation getNativeOrientation() {
/* 557 */     return Input.Orientation.Landscape;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCursorCatched(boolean catched) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isCursorCatched() {
/* 567 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDeltaX() {
/* 572 */     return this.deltaX[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDeltaX(int pointer) {
/* 577 */     return this.deltaX[pointer];
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDeltaY() {
/* 582 */     return this.deltaY[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDeltaY(int pointer) {
/* 587 */     return this.deltaY[pointer];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setCursorPosition(int x, int y) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public long getCurrentEventTime() {
/* 597 */     return 0L;
/*     */   }
/*     */   
/*     */   public void getRotationMatrix(float[] matrix) {}
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\input\RemoteInput.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */