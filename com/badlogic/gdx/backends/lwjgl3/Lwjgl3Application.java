/*     */ package com.badlogic.gdx.backends.lwjgl3;
/*     */ 
/*     */ import com.badlogic.gdx.Application;
/*     */ import com.badlogic.gdx.ApplicationListener;
/*     */ import com.badlogic.gdx.ApplicationLogger;
/*     */ import com.badlogic.gdx.Audio;
/*     */ import com.badlogic.gdx.Files;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.Graphics;
/*     */ import com.badlogic.gdx.Input;
/*     */ import com.badlogic.gdx.LifecycleListener;
/*     */ import com.badlogic.gdx.Net;
/*     */ import com.badlogic.gdx.Preferences;
/*     */ import com.badlogic.gdx.backends.lwjgl3.audio.Lwjgl3Audio;
/*     */ import com.badlogic.gdx.backends.lwjgl3.audio.OpenALLwjgl3Audio;
/*     */ import com.badlogic.gdx.backends.lwjgl3.audio.mock.MockAudio;
/*     */ import com.badlogic.gdx.graphics.glutils.GLVersion;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Clipboard;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.ObjectMap;
/*     */ import com.badlogic.gdx.utils.SharedLibraryLoader;
/*     */ import java.io.File;
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ import org.lwjgl.glfw.GLFWErrorCallback;
/*     */ import org.lwjgl.glfw.GLFWErrorCallbackI;
/*     */ import org.lwjgl.opengl.AMDDebugOutput;
/*     */ import org.lwjgl.opengl.ARBDebugOutput;
/*     */ import org.lwjgl.opengl.GL;
/*     */ import org.lwjgl.opengl.GL11;
/*     */ import org.lwjgl.opengl.GL43;
/*     */ import org.lwjgl.opengl.GLCapabilities;
/*     */ import org.lwjgl.opengl.GLUtil;
/*     */ import org.lwjgl.opengl.KHRDebug;
/*     */ import org.lwjgl.system.Callback;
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
/*     */ public class Lwjgl3Application
/*     */   implements Lwjgl3ApplicationBase
/*     */ {
/*     */   private final Lwjgl3ApplicationConfiguration config;
/*  60 */   final Array<Lwjgl3Window> windows = new Array();
/*     */   private volatile Lwjgl3Window currentWindow;
/*     */   private Lwjgl3Audio audio;
/*     */   private final Files files;
/*     */   private final Net net;
/*  65 */   private final ObjectMap<String, Preferences> preferences = new ObjectMap();
/*     */   private final Lwjgl3Clipboard clipboard;
/*  67 */   private int logLevel = 2;
/*     */   private ApplicationLogger applicationLogger;
/*     */   private volatile boolean running = true;
/*  70 */   private final Array<Runnable> runnables = new Array();
/*  71 */   private final Array<Runnable> executedRunnables = new Array();
/*  72 */   private final Array<LifecycleListener> lifecycleListeners = new Array();
/*     */   private static GLFWErrorCallback errorCallback;
/*     */   private static GLVersion glVersion;
/*     */   private static Callback glDebugCallback;
/*     */   private final Sync sync;
/*     */   
/*     */   static void initializeGlfw() {
/*  79 */     if (errorCallback == null) {
/*  80 */       Lwjgl3NativesLoader.load();
/*  81 */       errorCallback = GLFWErrorCallback.createPrint(System.err);
/*  82 */       GLFW.glfwSetErrorCallback((GLFWErrorCallbackI)errorCallback);
/*  83 */       GLFW.glfwInitHint(327681, 0);
/*  84 */       if (!GLFW.glfwInit()) {
/*  85 */         throw new GdxRuntimeException("Unable to initialize GLFW");
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public Lwjgl3Application(ApplicationListener listener, Lwjgl3ApplicationConfiguration config) {
/*  91 */     initializeGlfw();
/*  92 */     setApplicationLogger(new Lwjgl3ApplicationLogger());
/*  93 */     if (config.title == null) config.title = listener.getClass().getSimpleName(); 
/*  94 */     this.config = config = Lwjgl3ApplicationConfiguration.copy(config);
/*  95 */     Gdx.app = this;
/*  96 */     if (!config.disableAudio) {
/*     */       try {
/*  98 */         this.audio = createAudio(config);
/*  99 */       } catch (Throwable t) {
/* 100 */         log("Lwjgl3Application", "Couldn't initialize audio, disabling audio", t);
/* 101 */         this.audio = (Lwjgl3Audio)new MockAudio();
/*     */       } 
/*     */     } else {
/* 104 */       this.audio = (Lwjgl3Audio)new MockAudio();
/*     */     } 
/* 106 */     Gdx.audio = (Audio)this.audio;
/* 107 */     this.files = Gdx.files = createFiles();
/* 108 */     this.net = Gdx.net = new Lwjgl3Net(config);
/* 109 */     this.clipboard = new Lwjgl3Clipboard();
/*     */     
/* 111 */     this.sync = new Sync();
/*     */     
/* 113 */     Lwjgl3Window window = createWindow(config, listener, 0L);
/* 114 */     this.windows.add(window);
/*     */     try {
/* 116 */       loop();
/* 117 */       cleanupWindows();
/* 118 */     } catch (Throwable t) {
/* 119 */       if (t instanceof RuntimeException) {
/* 120 */         throw (RuntimeException)t;
/*     */       }
/* 122 */       throw new GdxRuntimeException(t);
/*     */     } finally {
/* 124 */       cleanup();
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void loop() {
/* 129 */     Array<Lwjgl3Window> closedWindows = new Array();
/* 130 */     while (this.running && this.windows.size > 0) {
/*     */       boolean shouldRequestRendering;
/* 132 */       this.audio.update();
/*     */       
/* 134 */       boolean haveWindowsRendered = false;
/* 135 */       closedWindows.clear();
/* 136 */       int targetFramerate = -2;
/* 137 */       for (Array.ArrayIterator<Lwjgl3Window> arrayIterator = this.windows.iterator(); arrayIterator.hasNext(); ) { Lwjgl3Window window = arrayIterator.next();
/* 138 */         window.makeCurrent();
/* 139 */         this.currentWindow = window;
/* 140 */         if (targetFramerate == -2)
/* 141 */           targetFramerate = (window.getConfig()).foregroundFPS; 
/* 142 */         synchronized (this.lifecycleListeners) {
/* 143 */           haveWindowsRendered |= window.update();
/*     */         } 
/* 145 */         if (window.shouldClose()) {
/* 146 */           closedWindows.add(window);
/*     */         } }
/*     */       
/* 149 */       GLFW.glfwPollEvents();
/*     */ 
/*     */       
/* 152 */       synchronized (this.runnables) {
/* 153 */         shouldRequestRendering = (this.runnables.size > 0);
/* 154 */         this.executedRunnables.clear();
/* 155 */         this.executedRunnables.addAll(this.runnables);
/* 156 */         this.runnables.clear();
/*     */       }  Array.ArrayIterator<Runnable> arrayIterator1;
/* 158 */       for (arrayIterator1 = this.executedRunnables.iterator(); arrayIterator1.hasNext(); ) { Runnable runnable = arrayIterator1.next();
/* 159 */         runnable.run(); }
/*     */       
/* 161 */       if (shouldRequestRendering)
/*     */       {
/*     */         
/* 164 */         for (arrayIterator1 = this.windows.iterator(); arrayIterator1.hasNext(); ) { Lwjgl3Window window = (Lwjgl3Window)arrayIterator1.next();
/* 165 */           if (!window.getGraphics().isContinuousRendering()) {
/* 166 */             window.requestRendering();
/*     */           } }
/*     */       
/*     */       }
/* 170 */       for (arrayIterator1 = closedWindows.iterator(); arrayIterator1.hasNext(); ) { Lwjgl3Window closedWindow = (Lwjgl3Window)arrayIterator1.next();
/* 171 */         if (this.windows.size == 1) {
/*     */ 
/*     */ 
/*     */           
/* 175 */           for (int i = this.lifecycleListeners.size - 1; i >= 0; i--) {
/* 176 */             LifecycleListener l = (LifecycleListener)this.lifecycleListeners.get(i);
/* 177 */             l.pause();
/* 178 */             l.dispose();
/*     */           } 
/* 180 */           this.lifecycleListeners.clear();
/*     */         } 
/* 182 */         closedWindow.dispose();
/*     */         
/* 184 */         this.windows.removeValue(closedWindow, false); }
/*     */ 
/*     */       
/* 187 */       if (!haveWindowsRendered) {
/*     */ 
/*     */         
/*     */         try {
/* 191 */           Thread.sleep((1000 / this.config.idleFPS));
/* 192 */         } catch (InterruptedException interruptedException) {}
/*     */         continue;
/*     */       } 
/* 195 */       if (targetFramerate > 0) {
/* 196 */         this.sync.sync(targetFramerate);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void cleanupWindows() {
/* 202 */     synchronized (this.lifecycleListeners) {
/* 203 */       for (Array.ArrayIterator<LifecycleListener> arrayIterator1 = this.lifecycleListeners.iterator(); arrayIterator1.hasNext(); ) { LifecycleListener lifecycleListener = arrayIterator1.next();
/* 204 */         lifecycleListener.pause();
/* 205 */         lifecycleListener.dispose(); }
/*     */     
/*     */     } 
/* 208 */     for (Array.ArrayIterator<Lwjgl3Window> arrayIterator = this.windows.iterator(); arrayIterator.hasNext(); ) { Lwjgl3Window window = arrayIterator.next();
/* 209 */       window.dispose(); }
/*     */     
/* 211 */     this.windows.clear();
/*     */   }
/*     */   
/*     */   protected void cleanup() {
/* 215 */     Lwjgl3Cursor.disposeSystemCursors();
/* 216 */     this.audio.dispose();
/* 217 */     errorCallback.free();
/* 218 */     errorCallback = null;
/* 219 */     if (glDebugCallback != null) {
/* 220 */       glDebugCallback.free();
/* 221 */       glDebugCallback = null;
/*     */     } 
/* 223 */     GLFW.glfwTerminate();
/*     */   }
/*     */ 
/*     */   
/*     */   public ApplicationListener getApplicationListener() {
/* 228 */     return this.currentWindow.getListener();
/*     */   }
/*     */ 
/*     */   
/*     */   public Graphics getGraphics() {
/* 233 */     return (Graphics)this.currentWindow.getGraphics();
/*     */   }
/*     */ 
/*     */   
/*     */   public Audio getAudio() {
/* 238 */     return (Audio)this.audio;
/*     */   }
/*     */ 
/*     */   
/*     */   public Input getInput() {
/* 243 */     return this.currentWindow.getInput();
/*     */   }
/*     */ 
/*     */   
/*     */   public Files getFiles() {
/* 248 */     return this.files;
/*     */   }
/*     */ 
/*     */   
/*     */   public Net getNet() {
/* 253 */     return this.net;
/*     */   }
/*     */ 
/*     */   
/*     */   public void debug(String tag, String message) {
/* 258 */     if (this.logLevel >= 3) getApplicationLogger().debug(tag, message);
/*     */   
/*     */   }
/*     */   
/*     */   public void debug(String tag, String message, Throwable exception) {
/* 263 */     if (this.logLevel >= 3) getApplicationLogger().debug(tag, message, exception);
/*     */   
/*     */   }
/*     */   
/*     */   public void log(String tag, String message) {
/* 268 */     if (this.logLevel >= 2) getApplicationLogger().log(tag, message);
/*     */   
/*     */   }
/*     */   
/*     */   public void log(String tag, String message, Throwable exception) {
/* 273 */     if (this.logLevel >= 2) getApplicationLogger().log(tag, message, exception);
/*     */   
/*     */   }
/*     */   
/*     */   public void error(String tag, String message) {
/* 278 */     if (this.logLevel >= 1) getApplicationLogger().error(tag, message);
/*     */   
/*     */   }
/*     */   
/*     */   public void error(String tag, String message, Throwable exception) {
/* 283 */     if (this.logLevel >= 1) getApplicationLogger().error(tag, message, exception);
/*     */   
/*     */   }
/*     */   
/*     */   public void setLogLevel(int logLevel) {
/* 288 */     this.logLevel = logLevel;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLogLevel() {
/* 293 */     return this.logLevel;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setApplicationLogger(ApplicationLogger applicationLogger) {
/* 298 */     this.applicationLogger = applicationLogger;
/*     */   }
/*     */ 
/*     */   
/*     */   public ApplicationLogger getApplicationLogger() {
/* 303 */     return this.applicationLogger;
/*     */   }
/*     */ 
/*     */   
/*     */   public Application.ApplicationType getType() {
/* 308 */     return Application.ApplicationType.Desktop;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getVersion() {
/* 313 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getJavaHeap() {
/* 318 */     return Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
/*     */   }
/*     */ 
/*     */   
/*     */   public long getNativeHeap() {
/* 323 */     return getJavaHeap();
/*     */   }
/*     */ 
/*     */   
/*     */   public Preferences getPreferences(String name) {
/* 328 */     if (this.preferences.containsKey(name)) {
/* 329 */       return (Preferences)this.preferences.get(name);
/*     */     }
/* 331 */     Preferences prefs = new Lwjgl3Preferences(new Lwjgl3FileHandle(new File(this.config.preferencesDirectory, name), this.config.preferencesFileType));
/*     */     
/* 333 */     this.preferences.put(name, prefs);
/* 334 */     return prefs;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Clipboard getClipboard() {
/* 340 */     return this.clipboard;
/*     */   }
/*     */ 
/*     */   
/*     */   public void postRunnable(Runnable runnable) {
/* 345 */     synchronized (this.runnables) {
/* 346 */       this.runnables.add(runnable);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void exit() {
/* 352 */     this.running = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addLifecycleListener(LifecycleListener listener) {
/* 357 */     synchronized (this.lifecycleListeners) {
/* 358 */       this.lifecycleListeners.add(listener);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeLifecycleListener(LifecycleListener listener) {
/* 364 */     synchronized (this.lifecycleListeners) {
/* 365 */       this.lifecycleListeners.removeValue(listener, true);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Lwjgl3Audio createAudio(Lwjgl3ApplicationConfiguration config) {
/* 371 */     return (Lwjgl3Audio)new OpenALLwjgl3Audio(config.audioDeviceSimultaneousSources, config.audioDeviceBufferCount, config.audioDeviceBufferSize);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Lwjgl3Input createInput(Lwjgl3Window window) {
/* 377 */     return new DefaultLwjgl3Input(window);
/*     */   }
/*     */   
/*     */   protected Files createFiles() {
/* 381 */     return new Lwjgl3Files();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Lwjgl3Window newWindow(ApplicationListener listener, Lwjgl3WindowConfiguration config) {
/* 391 */     Lwjgl3ApplicationConfiguration appConfig = Lwjgl3ApplicationConfiguration.copy(this.config);
/* 392 */     appConfig.setWindowConfiguration(config);
/* 393 */     return createWindow(appConfig, listener, ((Lwjgl3Window)this.windows.get(0)).getWindowHandle());
/*     */   }
/*     */ 
/*     */   
/*     */   private Lwjgl3Window createWindow(final Lwjgl3ApplicationConfiguration config, ApplicationListener listener, final long sharedContext) {
/* 398 */     final Lwjgl3Window window = new Lwjgl3Window(listener, config, this);
/* 399 */     if (sharedContext == 0L) {
/*     */       
/* 401 */       createWindow(window, config, sharedContext);
/*     */     } else {
/*     */       
/* 404 */       postRunnable(new Runnable() {
/*     */             public void run() {
/* 406 */               Lwjgl3Application.this.createWindow(window, config, sharedContext);
/* 407 */               Lwjgl3Application.this.windows.add(window);
/*     */             }
/*     */           });
/*     */     } 
/* 411 */     return window;
/*     */   }
/*     */   
/*     */   void createWindow(Lwjgl3Window window, Lwjgl3ApplicationConfiguration config, long sharedContext) {
/* 415 */     long windowHandle = createGlfwWindow(config, sharedContext);
/* 416 */     window.create(windowHandle);
/* 417 */     window.setVisible(config.initialVisible);
/*     */     
/* 419 */     for (int i = 0; i < 2; i++) {
/* 420 */       GL11.glClearColor(config.initialBackgroundColor.r, config.initialBackgroundColor.g, config.initialBackgroundColor.b, config.initialBackgroundColor.a);
/*     */       
/* 422 */       GL11.glClear(16384);
/* 423 */       GLFW.glfwSwapBuffers(windowHandle);
/*     */     } 
/*     */   }
/*     */   
/*     */   static long createGlfwWindow(Lwjgl3ApplicationConfiguration config, long sharedContextWindow) {
/* 428 */     GLFW.glfwDefaultWindowHints();
/* 429 */     GLFW.glfwWindowHint(131076, 0);
/* 430 */     GLFW.glfwWindowHint(131075, config.windowResizable ? 1 : 0);
/* 431 */     GLFW.glfwWindowHint(131080, config.windowMaximized ? 1 : 0);
/* 432 */     GLFW.glfwWindowHint(131078, config.autoIconify ? 1 : 0);
/*     */     
/* 434 */     GLFW.glfwWindowHint(135169, config.r);
/* 435 */     GLFW.glfwWindowHint(135170, config.g);
/* 436 */     GLFW.glfwWindowHint(135171, config.b);
/* 437 */     GLFW.glfwWindowHint(135172, config.a);
/* 438 */     GLFW.glfwWindowHint(135174, config.stencil);
/* 439 */     GLFW.glfwWindowHint(135173, config.depth);
/* 440 */     GLFW.glfwWindowHint(135181, config.samples);
/*     */     
/* 442 */     if (config.useGL30) {
/* 443 */       GLFW.glfwWindowHint(139266, config.gles30ContextMajorVersion);
/* 444 */       GLFW.glfwWindowHint(139267, config.gles30ContextMinorVersion);
/* 445 */       if (SharedLibraryLoader.isMac) {
/*     */ 
/*     */ 
/*     */         
/* 449 */         GLFW.glfwWindowHint(139270, 1);
/* 450 */         GLFW.glfwWindowHint(139272, 204801);
/*     */       } 
/*     */     } 
/*     */     
/* 454 */     if (config.transparentFramebuffer) {
/* 455 */       GLFW.glfwWindowHint(131082, 1);
/*     */     }
/*     */     
/* 458 */     if (config.debug) {
/* 459 */       GLFW.glfwWindowHint(139271, 1);
/*     */     }
/*     */     
/* 462 */     long windowHandle = 0L;
/*     */     
/* 464 */     if (config.fullscreenMode != null) {
/* 465 */       GLFW.glfwWindowHint(135183, config.fullscreenMode.refreshRate);
/* 466 */       windowHandle = GLFW.glfwCreateWindow(config.fullscreenMode.width, config.fullscreenMode.height, config.title, config.fullscreenMode.getMonitor(), sharedContextWindow);
/*     */     } else {
/* 468 */       GLFW.glfwWindowHint(131077, config.windowDecorated ? 1 : 0);
/* 469 */       windowHandle = GLFW.glfwCreateWindow(config.windowWidth, config.windowHeight, config.title, 0L, sharedContextWindow);
/*     */     } 
/* 471 */     if (windowHandle == 0L) {
/* 472 */       throw new GdxRuntimeException("Couldn't create window");
/*     */     }
/* 474 */     Lwjgl3Window.setSizeLimits(windowHandle, config.windowMinWidth, config.windowMinHeight, config.windowMaxWidth, config.windowMaxHeight);
/* 475 */     if (config.fullscreenMode == null) {
/* 476 */       if (config.windowX == -1 && config.windowY == -1) {
/* 477 */         int windowWidth = Math.max(config.windowWidth, config.windowMinWidth);
/* 478 */         int windowHeight = Math.max(config.windowHeight, config.windowMinHeight);
/* 479 */         if (config.windowMaxWidth > -1) windowWidth = Math.min(windowWidth, config.windowMaxWidth); 
/* 480 */         if (config.windowMaxHeight > -1) windowHeight = Math.min(windowHeight, config.windowMaxHeight);
/*     */         
/* 482 */         long monitorHandle = GLFW.glfwGetPrimaryMonitor();
/* 483 */         if (config.windowMaximized && config.maximizedMonitor != null) {
/* 484 */           monitorHandle = config.maximizedMonitor.monitorHandle;
/*     */         }
/*     */         
/* 487 */         IntBuffer areaXPos = BufferUtils.createIntBuffer(1);
/* 488 */         IntBuffer areaYPos = BufferUtils.createIntBuffer(1);
/* 489 */         IntBuffer areaWidth = BufferUtils.createIntBuffer(1);
/* 490 */         IntBuffer areaHeight = BufferUtils.createIntBuffer(1);
/* 491 */         GLFW.glfwGetMonitorWorkarea(monitorHandle, areaXPos, areaYPos, areaWidth, areaHeight);
/*     */         
/* 493 */         GLFW.glfwSetWindowPos(windowHandle, areaXPos
/* 494 */             .get(0) + areaWidth.get(0) / 2 - windowWidth / 2, areaYPos
/* 495 */             .get(0) + areaHeight.get(0) / 2 - windowHeight / 2);
/*     */       } else {
/* 497 */         GLFW.glfwSetWindowPos(windowHandle, config.windowX, config.windowY);
/*     */       } 
/*     */       
/* 500 */       if (config.windowMaximized) {
/* 501 */         GLFW.glfwMaximizeWindow(windowHandle);
/*     */       }
/*     */     } 
/* 504 */     if (config.windowIconPaths != null) {
/* 505 */       Lwjgl3Window.setIcon(windowHandle, config.windowIconPaths, config.windowIconFileType);
/*     */     }
/* 507 */     GLFW.glfwMakeContextCurrent(windowHandle);
/* 508 */     GLFW.glfwSwapInterval(config.vSyncEnabled ? 1 : 0);
/* 509 */     GL.createCapabilities();
/*     */     
/* 511 */     initiateGL();
/* 512 */     if (!glVersion.isVersionEqualToOrHigher(2, 0)) {
/* 513 */       throw new GdxRuntimeException("OpenGL 2.0 or higher with the FBO extension is required. OpenGL version: " + 
/* 514 */           GL11.glGetString(7938) + "\n" + glVersion.getDebugVersionString());
/*     */     }
/* 516 */     if (!supportsFBO()) {
/* 517 */       throw new GdxRuntimeException("OpenGL 2.0 or higher with the FBO extension is required. OpenGL version: " + 
/* 518 */           GL11.glGetString(7938) + ", FBO extension: false\n" + glVersion.getDebugVersionString());
/*     */     }
/*     */     
/* 521 */     if (config.debug) {
/* 522 */       glDebugCallback = GLUtil.setupDebugMessageCallback(config.debugStream);
/* 523 */       setGLDebugMessageControl(GLDebugMessageSeverity.NOTIFICATION, false);
/*     */     } 
/*     */     
/* 526 */     return windowHandle;
/*     */   }
/*     */   
/*     */   private static void initiateGL() {
/* 530 */     String versionString = GL11.glGetString(7938);
/* 531 */     String vendorString = GL11.glGetString(7936);
/* 532 */     String rendererString = GL11.glGetString(7937);
/* 533 */     glVersion = new GLVersion(Application.ApplicationType.Desktop, versionString, vendorString, rendererString);
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean supportsFBO() {
/* 538 */     return (glVersion.isVersionEqualToOrHigher(3, 0) || GLFW.glfwExtensionSupported("GL_EXT_framebuffer_object") || 
/* 539 */       GLFW.glfwExtensionSupported("GL_ARB_framebuffer_object"));
/*     */   }
/*     */   
/*     */   public enum GLDebugMessageSeverity {
/* 543 */     HIGH(37190, 37190, 37190, 37190),
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 548 */     MEDIUM(37191, 37191, 37191, 37191),
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 553 */     LOW(37192, 37192, 37192, 37192),
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 558 */     NOTIFICATION(33387, 33387, -1, -1);
/*     */     
/*     */     final int gl43;
/*     */     
/*     */     final int khr;
/*     */     final int arb;
/*     */     final int amd;
/*     */     
/*     */     GLDebugMessageSeverity(int gl43, int khr, int arb, int amd) {
/* 567 */       this.gl43 = gl43;
/* 568 */       this.khr = khr;
/* 569 */       this.arb = arb;
/* 570 */       this.amd = amd;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean setGLDebugMessageControl(GLDebugMessageSeverity severity, boolean enabled) {
/* 581 */     GLCapabilities caps = GL.getCapabilities();
/* 582 */     int GL_DONT_CARE = 4352;
/*     */     
/* 584 */     if (caps.OpenGL43) {
/* 585 */       GL43.glDebugMessageControl(4352, 4352, severity.gl43, (IntBuffer)null, enabled);
/* 586 */       return true;
/*     */     } 
/*     */     
/* 589 */     if (caps.GL_KHR_debug) {
/* 590 */       KHRDebug.glDebugMessageControl(4352, 4352, severity.khr, (IntBuffer)null, enabled);
/* 591 */       return true;
/*     */     } 
/*     */     
/* 594 */     if (caps.GL_ARB_debug_output && severity.arb != -1) {
/* 595 */       ARBDebugOutput.glDebugMessageControlARB(4352, 4352, severity.arb, (IntBuffer)null, enabled);
/* 596 */       return true;
/*     */     } 
/*     */     
/* 599 */     if (caps.GL_AMD_debug_output && severity.amd != -1) {
/* 600 */       AMDDebugOutput.glDebugMessageEnableAMD(4352, severity.amd, (IntBuffer)null, enabled);
/* 601 */       return true;
/*     */     } 
/*     */     
/* 604 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\Lwjgl3Application.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */