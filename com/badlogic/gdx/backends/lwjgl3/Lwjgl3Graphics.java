/*     */ package com.badlogic.gdx.backends.lwjgl3;
/*     */ 
/*     */ import com.badlogic.gdx.AbstractGraphics;
/*     */ import com.badlogic.gdx.Application;
/*     */ import com.badlogic.gdx.Graphics;
/*     */ import com.badlogic.gdx.graphics.Cursor;
/*     */ import com.badlogic.gdx.graphics.GL20;
/*     */ import com.badlogic.gdx.graphics.GL30;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.graphics.glutils.GLVersion;
/*     */ import com.badlogic.gdx.graphics.glutils.HdpiMode;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ import org.lwjgl.glfw.GLFWFramebufferSizeCallback;
/*     */ import org.lwjgl.glfw.GLFWFramebufferSizeCallbackI;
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
/*     */ public class Lwjgl3Graphics
/*     */   extends AbstractGraphics
/*     */   implements Disposable
/*     */ {
/*     */   final Lwjgl3Window window;
/*     */   GL20 gl20;
/*     */   private GL30 gl30;
/*     */   private GLVersion glVersion;
/*     */   private volatile int backBufferWidth;
/*     */   private volatile int backBufferHeight;
/*     */   private volatile int logicalWidth;
/*     */   private volatile int logicalHeight;
/*     */   private volatile boolean isContinuous = true;
/*     */   private Graphics.BufferFormat bufferFormat;
/*  50 */   private long lastFrameTime = -1L;
/*     */   private float deltaTime;
/*     */   private long frameId;
/*  53 */   private long frameCounterStart = 0L;
/*     */   private int frames;
/*     */   private int fps;
/*     */   private int windowPosXBeforeFullscreen;
/*     */   private int windowPosYBeforeFullscreen;
/*     */   private int windowWidthBeforeFullscreen;
/*     */   private int windowHeightBeforeFullscreen;
/*  60 */   private Graphics.DisplayMode displayModeBeforeFullscreen = null;
/*     */   
/*  62 */   IntBuffer tmpBuffer = BufferUtils.createIntBuffer(1);
/*  63 */   IntBuffer tmpBuffer2 = BufferUtils.createIntBuffer(1);
/*  64 */   IntBuffer tmpBuffer3 = BufferUtils.createIntBuffer(1);
/*  65 */   IntBuffer tmpBuffer4 = BufferUtils.createIntBuffer(1);
/*     */   
/*  67 */   private GLFWFramebufferSizeCallback resizeCallback = new GLFWFramebufferSizeCallback()
/*     */     {
/*     */       public void invoke(long windowHandle, int width, int height) {
/*  70 */         Lwjgl3Graphics.this.updateFramebufferInfo();
/*  71 */         if (!Lwjgl3Graphics.this.window.isListenerInitialized()) {
/*     */           return;
/*     */         }
/*  74 */         Lwjgl3Graphics.this.window.makeCurrent();
/*  75 */         Lwjgl3Graphics.this.gl20.glViewport(0, 0, width, height);
/*  76 */         Lwjgl3Graphics.this.window.getListener().resize(Lwjgl3Graphics.this.getWidth(), Lwjgl3Graphics.this.getHeight());
/*  77 */         Lwjgl3Graphics.this.window.getListener().render();
/*  78 */         GLFW.glfwSwapBuffers(windowHandle);
/*     */       }
/*     */     };
/*     */   
/*     */   public Lwjgl3Graphics(Lwjgl3Window window) {
/*  83 */     this.window = window;
/*  84 */     if ((window.getConfig()).useGL30) {
/*  85 */       this.gl30 = new Lwjgl3GL30();
/*  86 */       this.gl20 = (GL20)this.gl30;
/*     */     } else {
/*  88 */       this.gl20 = new Lwjgl3GL20();
/*  89 */       this.gl30 = null;
/*     */     } 
/*  91 */     updateFramebufferInfo();
/*  92 */     initiateGL();
/*  93 */     GLFW.glfwSetFramebufferSizeCallback(window.getWindowHandle(), (GLFWFramebufferSizeCallbackI)this.resizeCallback);
/*     */   }
/*     */   
/*     */   private void initiateGL() {
/*  97 */     String versionString = this.gl20.glGetString(7938);
/*  98 */     String vendorString = this.gl20.glGetString(7936);
/*  99 */     String rendererString = this.gl20.glGetString(7937);
/* 100 */     this.glVersion = new GLVersion(Application.ApplicationType.Desktop, versionString, vendorString, rendererString);
/* 101 */     if (supportsCubeMapSeamless()) {
/* 102 */       enableCubeMapSeamless(true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean supportsCubeMapSeamless() {
/* 108 */     return (this.glVersion.isVersionEqualToOrHigher(3, 2) || supportsExtension("GL_ARB_seamless_cube_map"));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void enableCubeMapSeamless(boolean enable) {
/* 115 */     if (enable) {
/* 116 */       this.gl20.glEnable(34895);
/*     */     } else {
/* 118 */       this.gl20.glDisable(34895);
/*     */     } 
/*     */   }
/*     */   
/*     */   public Lwjgl3Window getWindow() {
/* 123 */     return this.window;
/*     */   }
/*     */   
/*     */   void updateFramebufferInfo() {
/* 127 */     GLFW.glfwGetFramebufferSize(this.window.getWindowHandle(), this.tmpBuffer, this.tmpBuffer2);
/* 128 */     this.backBufferWidth = this.tmpBuffer.get(0);
/* 129 */     this.backBufferHeight = this.tmpBuffer2.get(0);
/* 130 */     GLFW.glfwGetWindowSize(this.window.getWindowHandle(), this.tmpBuffer, this.tmpBuffer2);
/* 131 */     this.logicalWidth = this.tmpBuffer.get(0);
/* 132 */     this.logicalHeight = this.tmpBuffer2.get(0);
/* 133 */     Lwjgl3ApplicationConfiguration config = this.window.getConfig();
/* 134 */     this.bufferFormat = new Graphics.BufferFormat(config.r, config.g, config.b, config.a, config.depth, config.stencil, config.samples, false);
/*     */   }
/*     */ 
/*     */   
/*     */   void update() {
/* 139 */     long time = System.nanoTime();
/* 140 */     if (this.lastFrameTime == -1L)
/* 141 */       this.lastFrameTime = time; 
/* 142 */     this.deltaTime = (float)(time - this.lastFrameTime) / 1.0E9F;
/* 143 */     this.lastFrameTime = time;
/*     */     
/* 145 */     if (time - this.frameCounterStart >= 1000000000L) {
/* 146 */       this.fps = this.frames;
/* 147 */       this.frames = 0;
/* 148 */       this.frameCounterStart = time;
/*     */     } 
/* 150 */     this.frames++;
/* 151 */     this.frameId++;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isGL30Available() {
/* 156 */     return (this.gl30 != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public GL20 getGL20() {
/* 161 */     return this.gl20;
/*     */   }
/*     */ 
/*     */   
/*     */   public GL30 getGL30() {
/* 166 */     return this.gl30;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setGL20(GL20 gl20) {
/* 171 */     this.gl20 = gl20;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setGL30(GL30 gl30) {
/* 176 */     this.gl30 = gl30;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/* 181 */     if ((this.window.getConfig()).hdpiMode == HdpiMode.Pixels) {
/* 182 */       return this.backBufferWidth;
/*     */     }
/* 184 */     return this.logicalWidth;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 190 */     if ((this.window.getConfig()).hdpiMode == HdpiMode.Pixels) {
/* 191 */       return this.backBufferHeight;
/*     */     }
/* 193 */     return this.logicalHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getBackBufferWidth() {
/* 199 */     return this.backBufferWidth;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getBackBufferHeight() {
/* 204 */     return this.backBufferHeight;
/*     */   }
/*     */   
/*     */   public int getLogicalWidth() {
/* 208 */     return this.logicalWidth;
/*     */   }
/*     */   
/*     */   public int getLogicalHeight() {
/* 212 */     return this.logicalHeight;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getFrameId() {
/* 217 */     return this.frameId;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getDeltaTime() {
/* 222 */     return this.deltaTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getFramesPerSecond() {
/* 227 */     return this.fps;
/*     */   }
/*     */ 
/*     */   
/*     */   public Graphics.GraphicsType getType() {
/* 232 */     return Graphics.GraphicsType.LWJGL3;
/*     */   }
/*     */ 
/*     */   
/*     */   public GLVersion getGLVersion() {
/* 237 */     return this.glVersion;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPpiX() {
/* 242 */     return getPpcX() * 2.54F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPpiY() {
/* 247 */     return getPpcY() * 2.54F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPpcX() {
/* 252 */     Lwjgl3Monitor monitor = (Lwjgl3Monitor)getMonitor();
/* 253 */     GLFW.glfwGetMonitorPhysicalSize(monitor.monitorHandle, this.tmpBuffer, this.tmpBuffer2);
/* 254 */     int sizeX = this.tmpBuffer.get(0);
/* 255 */     Graphics.DisplayMode mode = getDisplayMode();
/* 256 */     return mode.width / sizeX * 10.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPpcY() {
/* 261 */     Lwjgl3Monitor monitor = (Lwjgl3Monitor)getMonitor();
/* 262 */     GLFW.glfwGetMonitorPhysicalSize(monitor.monitorHandle, this.tmpBuffer, this.tmpBuffer2);
/* 263 */     int sizeY = this.tmpBuffer2.get(0);
/* 264 */     Graphics.DisplayMode mode = getDisplayMode();
/* 265 */     return mode.height / sizeY * 10.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean supportsDisplayModeChange() {
/* 270 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Graphics.Monitor getPrimaryMonitor() {
/* 275 */     return Lwjgl3ApplicationConfiguration.toLwjgl3Monitor(GLFW.glfwGetPrimaryMonitor());
/*     */   }
/*     */ 
/*     */   
/*     */   public Graphics.Monitor getMonitor() {
/* 280 */     Graphics.Monitor[] monitors = getMonitors();
/* 281 */     Graphics.Monitor result = monitors[0];
/*     */     
/* 283 */     GLFW.glfwGetWindowPos(this.window.getWindowHandle(), this.tmpBuffer, this.tmpBuffer2);
/* 284 */     int windowX = this.tmpBuffer.get(0);
/* 285 */     int windowY = this.tmpBuffer2.get(0);
/* 286 */     GLFW.glfwGetWindowSize(this.window.getWindowHandle(), this.tmpBuffer, this.tmpBuffer2);
/* 287 */     int windowWidth = this.tmpBuffer.get(0);
/* 288 */     int windowHeight = this.tmpBuffer2.get(0);
/*     */     
/* 290 */     int bestOverlap = 0;
/*     */     
/* 292 */     for (Graphics.Monitor monitor : monitors) {
/* 293 */       Graphics.DisplayMode mode = getDisplayMode(monitor);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 298 */       int overlap = Math.max(0, Math.min(windowX + windowWidth, monitor.virtualX + mode.width) - Math.max(windowX, monitor.virtualX)) * Math.max(0, Math.min(windowY + windowHeight, monitor.virtualY + mode.height) - 
/* 299 */           Math.max(windowY, monitor.virtualY));
/*     */       
/* 301 */       if (bestOverlap < overlap) {
/* 302 */         bestOverlap = overlap;
/* 303 */         result = monitor;
/*     */       } 
/*     */     } 
/* 306 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public Graphics.Monitor[] getMonitors() {
/* 311 */     PointerBuffer glfwMonitors = GLFW.glfwGetMonitors();
/* 312 */     Graphics.Monitor[] monitors = new Graphics.Monitor[glfwMonitors.limit()];
/* 313 */     for (int i = 0; i < glfwMonitors.limit(); i++) {
/* 314 */       monitors[i] = Lwjgl3ApplicationConfiguration.toLwjgl3Monitor(glfwMonitors.get(i));
/*     */     }
/* 316 */     return monitors;
/*     */   }
/*     */ 
/*     */   
/*     */   public Graphics.DisplayMode[] getDisplayModes() {
/* 321 */     return Lwjgl3ApplicationConfiguration.getDisplayModes(getMonitor());
/*     */   }
/*     */ 
/*     */   
/*     */   public Graphics.DisplayMode[] getDisplayModes(Graphics.Monitor monitor) {
/* 326 */     return Lwjgl3ApplicationConfiguration.getDisplayModes(monitor);
/*     */   }
/*     */ 
/*     */   
/*     */   public Graphics.DisplayMode getDisplayMode() {
/* 331 */     return Lwjgl3ApplicationConfiguration.getDisplayMode(getMonitor());
/*     */   }
/*     */ 
/*     */   
/*     */   public Graphics.DisplayMode getDisplayMode(Graphics.Monitor monitor) {
/* 336 */     return Lwjgl3ApplicationConfiguration.getDisplayMode(monitor);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSafeInsetLeft() {
/* 341 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSafeInsetTop() {
/* 346 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSafeInsetBottom() {
/* 351 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSafeInsetRight() {
/* 356 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setFullscreenMode(Graphics.DisplayMode displayMode) {
/* 361 */     this.window.getInput().resetPollingStates();
/* 362 */     Lwjgl3DisplayMode newMode = (Lwjgl3DisplayMode)displayMode;
/* 363 */     if (isFullscreen()) {
/* 364 */       Lwjgl3DisplayMode currentMode = (Lwjgl3DisplayMode)getDisplayMode();
/* 365 */       if (currentMode.getMonitor() == newMode.getMonitor() && currentMode.refreshRate == newMode.refreshRate) {
/*     */         
/* 367 */         GLFW.glfwSetWindowSize(this.window.getWindowHandle(), newMode.width, newMode.height);
/*     */       } else {
/*     */         
/* 370 */         GLFW.glfwSetWindowMonitor(this.window.getWindowHandle(), newMode.getMonitor(), 0, 0, newMode.width, newMode.height, newMode.refreshRate);
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 375 */       storeCurrentWindowPositionAndDisplayMode();
/*     */ 
/*     */       
/* 378 */       GLFW.glfwSetWindowMonitor(this.window.getWindowHandle(), newMode.getMonitor(), 0, 0, newMode.width, newMode.height, newMode.refreshRate);
/*     */     } 
/*     */     
/* 381 */     updateFramebufferInfo();
/*     */     
/* 383 */     setVSync((this.window.getConfig()).vSyncEnabled);
/*     */     
/* 385 */     return true;
/*     */   }
/*     */   
/*     */   private void storeCurrentWindowPositionAndDisplayMode() {
/* 389 */     this.windowPosXBeforeFullscreen = this.window.getPositionX();
/* 390 */     this.windowPosYBeforeFullscreen = this.window.getPositionY();
/* 391 */     this.windowWidthBeforeFullscreen = this.logicalWidth;
/* 392 */     this.windowHeightBeforeFullscreen = this.logicalHeight;
/* 393 */     this.displayModeBeforeFullscreen = getDisplayMode();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setWindowedMode(int width, int height) {
/* 398 */     this.window.getInput().resetPollingStates();
/* 399 */     if (!isFullscreen()) {
/* 400 */       if (width != this.logicalWidth || height != this.logicalHeight) {
/*     */         
/* 402 */         Lwjgl3Monitor monitor = (Lwjgl3Monitor)getMonitor();
/* 403 */         GLFW.glfwGetMonitorWorkarea(monitor.monitorHandle, this.tmpBuffer, this.tmpBuffer2, this.tmpBuffer3, this.tmpBuffer4);
/* 404 */         this.window.setPosition(this.tmpBuffer.get(0) + (this.tmpBuffer3.get(0) - width) / 2, this.tmpBuffer2.get(0) + (this.tmpBuffer4.get(0) - height) / 2);
/*     */       } 
/* 406 */       GLFW.glfwSetWindowSize(this.window.getWindowHandle(), width, height);
/*     */     } else {
/* 408 */       if (this.displayModeBeforeFullscreen == null) {
/* 409 */         storeCurrentWindowPositionAndDisplayMode();
/*     */       }
/* 411 */       if (width != this.windowWidthBeforeFullscreen || height != this.windowHeightBeforeFullscreen) {
/* 412 */         Lwjgl3Monitor monitor = (Lwjgl3Monitor)getMonitor();
/* 413 */         GLFW.glfwGetMonitorWorkarea(monitor.monitorHandle, this.tmpBuffer, this.tmpBuffer2, this.tmpBuffer3, this.tmpBuffer4);
/* 414 */         GLFW.glfwSetWindowMonitor(this.window.getWindowHandle(), 0L, this.tmpBuffer
/* 415 */             .get(0) + (this.tmpBuffer3.get(0) - width) / 2, this.tmpBuffer2.get(0) + (this.tmpBuffer4.get(0) - height) / 2, width, height, this.displayModeBeforeFullscreen.refreshRate);
/*     */       } else {
/*     */         
/* 418 */         GLFW.glfwSetWindowMonitor(this.window.getWindowHandle(), 0L, this.windowPosXBeforeFullscreen, this.windowPosYBeforeFullscreen, width, height, this.displayModeBeforeFullscreen.refreshRate);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 423 */     updateFramebufferInfo();
/* 424 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTitle(String title) {
/* 429 */     if (title == null) {
/* 430 */       title = "";
/*     */     }
/* 432 */     GLFW.glfwSetWindowTitle(this.window.getWindowHandle(), title);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setUndecorated(boolean undecorated) {
/* 437 */     getWindow().getConfig().setDecorated(!undecorated);
/* 438 */     GLFW.glfwSetWindowAttrib(this.window.getWindowHandle(), 131077, undecorated ? 0 : 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setResizable(boolean resizable) {
/* 443 */     getWindow().getConfig().setResizable(resizable);
/* 444 */     GLFW.glfwSetWindowAttrib(this.window.getWindowHandle(), 131075, resizable ? 1 : 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVSync(boolean vsync) {
/* 449 */     (getWindow().getConfig()).vSyncEnabled = vsync;
/* 450 */     GLFW.glfwSwapInterval(vsync ? 1 : 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setForegroundFPS(int fps) {
/* 459 */     (getWindow().getConfig()).foregroundFPS = fps;
/*     */   }
/*     */ 
/*     */   
/*     */   public Graphics.BufferFormat getBufferFormat() {
/* 464 */     return this.bufferFormat;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean supportsExtension(String extension) {
/* 469 */     return GLFW.glfwExtensionSupported(extension);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setContinuousRendering(boolean isContinuous) {
/* 474 */     this.isContinuous = isContinuous;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isContinuousRendering() {
/* 479 */     return this.isContinuous;
/*     */   }
/*     */ 
/*     */   
/*     */   public void requestRendering() {
/* 484 */     this.window.requestRendering();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFullscreen() {
/* 489 */     return (GLFW.glfwGetWindowMonitor(this.window.getWindowHandle()) != 0L);
/*     */   }
/*     */ 
/*     */   
/*     */   public Cursor newCursor(Pixmap pixmap, int xHotspot, int yHotspot) {
/* 494 */     return new Lwjgl3Cursor(getWindow(), pixmap, xHotspot, yHotspot);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCursor(Cursor cursor) {
/* 499 */     GLFW.glfwSetCursor(getWindow().getWindowHandle(), ((Lwjgl3Cursor)cursor).glfwCursor);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSystemCursor(Cursor.SystemCursor systemCursor) {
/* 504 */     Lwjgl3Cursor.setSystemCursor(getWindow().getWindowHandle(), systemCursor);
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 509 */     this.resizeCallback.free();
/*     */   }
/*     */   
/*     */   public static class Lwjgl3DisplayMode extends Graphics.DisplayMode {
/*     */     final long monitorHandle;
/*     */     
/*     */     Lwjgl3DisplayMode(long monitor, int width, int height, int refreshRate, int bitsPerPixel) {
/* 516 */       super(width, height, refreshRate, bitsPerPixel);
/* 517 */       this.monitorHandle = monitor;
/*     */     }
/*     */     
/*     */     public long getMonitor() {
/* 521 */       return this.monitorHandle;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class Lwjgl3Monitor extends Graphics.Monitor {
/*     */     final long monitorHandle;
/*     */     
/*     */     Lwjgl3Monitor(long monitor, int virtualX, int virtualY, String name) {
/* 529 */       super(virtualX, virtualY, name);
/* 530 */       this.monitorHandle = monitor;
/*     */     }
/*     */     
/*     */     public long getMonitorHandle() {
/* 534 */       return this.monitorHandle;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\Lwjgl3Graphics.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */