/*     */ package com.badlogic.gdx.backends.lwjgl3;
/*     */ 
/*     */ import com.badlogic.gdx.ApplicationListener;
/*     */ import com.badlogic.gdx.Files;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.Graphics;
/*     */ import com.badlogic.gdx.graphics.GL20;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.SharedLibraryLoader;
/*     */ import java.nio.IntBuffer;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ import org.lwjgl.glfw.GLFWDropCallback;
/*     */ import org.lwjgl.glfw.GLFWDropCallbackI;
/*     */ import org.lwjgl.glfw.GLFWImage;
/*     */ import org.lwjgl.glfw.GLFWWindowCloseCallback;
/*     */ import org.lwjgl.glfw.GLFWWindowCloseCallbackI;
/*     */ import org.lwjgl.glfw.GLFWWindowFocusCallback;
/*     */ import org.lwjgl.glfw.GLFWWindowFocusCallbackI;
/*     */ import org.lwjgl.glfw.GLFWWindowIconifyCallback;
/*     */ import org.lwjgl.glfw.GLFWWindowIconifyCallbackI;
/*     */ import org.lwjgl.glfw.GLFWWindowMaximizeCallback;
/*     */ import org.lwjgl.glfw.GLFWWindowMaximizeCallbackI;
/*     */ import org.lwjgl.glfw.GLFWWindowRefreshCallback;
/*     */ import org.lwjgl.glfw.GLFWWindowRefreshCallbackI;
/*     */ import org.lwjgl.system.Struct;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Lwjgl3Window
/*     */   implements Disposable
/*     */ {
/*     */   private long windowHandle;
/*     */   final ApplicationListener listener;
/*     */   final Lwjgl3ApplicationBase application;
/*     */   private boolean listenerInitialized = false;
/*     */   Lwjgl3WindowListener windowListener;
/*     */   private Lwjgl3Graphics graphics;
/*     */   private Lwjgl3Input input;
/*     */   private final Lwjgl3ApplicationConfiguration config;
/*  49 */   private final Array<Runnable> runnables = new Array();
/*  50 */   private final Array<Runnable> executedRunnables = new Array();
/*     */   private final IntBuffer tmpBuffer;
/*     */   private final IntBuffer tmpBuffer2;
/*     */   boolean iconified = false;
/*     */   private boolean requestRendering = false;
/*     */   
/*  56 */   private final GLFWWindowFocusCallback focusCallback = new GLFWWindowFocusCallback()
/*     */     {
/*     */       public void invoke(long windowHandle, final boolean focused) {
/*  59 */         Lwjgl3Window.this.postRunnable(new Runnable()
/*     */             {
/*     */               public void run() {
/*  62 */                 if (Lwjgl3Window.this.windowListener != null) {
/*  63 */                   if (focused) {
/*  64 */                     Lwjgl3Window.this.windowListener.focusGained();
/*     */                   } else {
/*  66 */                     Lwjgl3Window.this.windowListener.focusLost();
/*     */                   } 
/*     */                 }
/*     */               }
/*     */             });
/*     */       }
/*     */     };
/*     */   
/*  74 */   private final GLFWWindowIconifyCallback iconifyCallback = new GLFWWindowIconifyCallback()
/*     */     {
/*     */       public void invoke(long windowHandle, final boolean iconified) {
/*  77 */         Lwjgl3Window.this.postRunnable(new Runnable()
/*     */             {
/*     */               public void run() {
/*  80 */                 if (Lwjgl3Window.this.windowListener != null) {
/*  81 */                   Lwjgl3Window.this.windowListener.iconified(iconified);
/*     */                 }
/*  83 */                 Lwjgl3Window.this.iconified = iconified;
/*  84 */                 if (iconified) {
/*  85 */                   Lwjgl3Window.this.listener.pause();
/*     */                 } else {
/*  87 */                   Lwjgl3Window.this.listener.resume();
/*     */                 } 
/*     */               }
/*     */             });
/*     */       }
/*     */     };
/*     */   
/*  94 */   private final GLFWWindowMaximizeCallback maximizeCallback = new GLFWWindowMaximizeCallback()
/*     */     {
/*     */       public void invoke(long windowHandle, final boolean maximized) {
/*  97 */         Lwjgl3Window.this.postRunnable(new Runnable()
/*     */             {
/*     */               public void run() {
/* 100 */                 if (Lwjgl3Window.this.windowListener != null) {
/* 101 */                   Lwjgl3Window.this.windowListener.maximized(maximized);
/*     */                 }
/*     */               }
/*     */             });
/*     */       }
/*     */     };
/*     */ 
/*     */   
/* 109 */   private final GLFWWindowCloseCallback closeCallback = new GLFWWindowCloseCallback()
/*     */     {
/*     */       public void invoke(final long windowHandle) {
/* 112 */         Lwjgl3Window.this.postRunnable(new Runnable()
/*     */             {
/*     */               public void run() {
/* 115 */                 if (Lwjgl3Window.this.windowListener != null && 
/* 116 */                   !Lwjgl3Window.this.windowListener.closeRequested()) {
/* 117 */                   GLFW.glfwSetWindowShouldClose(windowHandle, false);
/*     */                 }
/*     */               }
/*     */             });
/*     */       }
/*     */     };
/*     */ 
/*     */   
/* 125 */   private final GLFWDropCallback dropCallback = new GLFWDropCallback()
/*     */     {
/*     */       public void invoke(long windowHandle, int count, long names) {
/* 128 */         final String[] files = new String[count];
/* 129 */         for (int i = 0; i < count; i++) {
/* 130 */           files[i] = getName(names, i);
/*     */         }
/* 132 */         Lwjgl3Window.this.postRunnable(new Runnable()
/*     */             {
/*     */               public void run() {
/* 135 */                 if (Lwjgl3Window.this.windowListener != null) {
/* 136 */                   Lwjgl3Window.this.windowListener.filesDropped(files);
/*     */                 }
/*     */               }
/*     */             });
/*     */       }
/*     */     };
/*     */   
/* 143 */   private final GLFWWindowRefreshCallback refreshCallback = new GLFWWindowRefreshCallback()
/*     */     {
/*     */       public void invoke(long windowHandle) {
/* 146 */         Lwjgl3Window.this.postRunnable(new Runnable()
/*     */             {
/*     */               public void run() {
/* 149 */                 if (Lwjgl3Window.this.windowListener != null) {
/* 150 */                   Lwjgl3Window.this.windowListener.refreshRequested();
/*     */                 }
/*     */               }
/*     */             });
/*     */       }
/*     */     };
/*     */   
/*     */   Lwjgl3Window(ApplicationListener listener, Lwjgl3ApplicationConfiguration config, Lwjgl3ApplicationBase application) {
/* 158 */     this.listener = listener;
/* 159 */     this.windowListener = config.windowListener;
/* 160 */     this.config = config;
/* 161 */     this.application = application;
/* 162 */     this.tmpBuffer = BufferUtils.createIntBuffer(1);
/* 163 */     this.tmpBuffer2 = BufferUtils.createIntBuffer(1);
/*     */   }
/*     */   
/*     */   void create(long windowHandle) {
/* 167 */     this.windowHandle = windowHandle;
/* 168 */     this.input = this.application.createInput(this);
/* 169 */     this.graphics = new Lwjgl3Graphics(this);
/*     */     
/* 171 */     GLFW.glfwSetWindowFocusCallback(windowHandle, (GLFWWindowFocusCallbackI)this.focusCallback);
/* 172 */     GLFW.glfwSetWindowIconifyCallback(windowHandle, (GLFWWindowIconifyCallbackI)this.iconifyCallback);
/* 173 */     GLFW.glfwSetWindowMaximizeCallback(windowHandle, (GLFWWindowMaximizeCallbackI)this.maximizeCallback);
/* 174 */     GLFW.glfwSetWindowCloseCallback(windowHandle, (GLFWWindowCloseCallbackI)this.closeCallback);
/* 175 */     GLFW.glfwSetDropCallback(windowHandle, (GLFWDropCallbackI)this.dropCallback);
/* 176 */     GLFW.glfwSetWindowRefreshCallback(windowHandle, (GLFWWindowRefreshCallbackI)this.refreshCallback);
/*     */     
/* 178 */     if (this.windowListener != null) {
/* 179 */       this.windowListener.created(this);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public ApplicationListener getListener() {
/* 185 */     return this.listener;
/*     */   }
/*     */ 
/*     */   
/*     */   public Lwjgl3WindowListener getWindowListener() {
/* 190 */     return this.windowListener;
/*     */   }
/*     */   
/*     */   public void setWindowListener(Lwjgl3WindowListener listener) {
/* 194 */     this.windowListener = listener;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void postRunnable(Runnable runnable) {
/* 203 */     synchronized (this.runnables) {
/* 204 */       this.runnables.add(runnable);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setPosition(int x, int y) {
/* 212 */     GLFW.glfwSetWindowPos(this.windowHandle, x, y);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPositionX() {
/* 219 */     GLFW.glfwGetWindowPos(this.windowHandle, this.tmpBuffer, this.tmpBuffer2);
/* 220 */     return this.tmpBuffer.get(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getPositionY() {
/* 227 */     GLFW.glfwGetWindowPos(this.windowHandle, this.tmpBuffer, this.tmpBuffer2);
/* 228 */     return this.tmpBuffer2.get(0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 236 */     if (visible) {
/* 237 */       GLFW.glfwShowWindow(this.windowHandle);
/*     */     } else {
/* 239 */       GLFW.glfwHideWindow(this.windowHandle);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void closeWindow() {
/* 248 */     GLFW.glfwSetWindowShouldClose(this.windowHandle, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void iconifyWindow() {
/* 256 */     GLFW.glfwIconifyWindow(this.windowHandle);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void restoreWindow() {
/* 263 */     GLFW.glfwRestoreWindow(this.windowHandle);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void maximizeWindow() {
/* 270 */     GLFW.glfwMaximizeWindow(this.windowHandle);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void focusWindow() {
/* 277 */     GLFW.glfwFocusWindow(this.windowHandle);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIcon(Pixmap... image) {
/* 288 */     setIcon(this.windowHandle, image);
/*     */   }
/*     */   
/*     */   static void setIcon(long windowHandle, String[] imagePaths, Files.FileType imageFileType) {
/* 292 */     if (SharedLibraryLoader.isMac) {
/*     */       return;
/*     */     }
/* 295 */     Pixmap[] pixmaps = new Pixmap[imagePaths.length];
/* 296 */     for (int i = 0; i < imagePaths.length; i++) {
/* 297 */       pixmaps[i] = new Pixmap(Gdx.files.getFileHandle(imagePaths[i], imageFileType));
/*     */     }
/*     */     
/* 300 */     setIcon(windowHandle, pixmaps);
/*     */     
/* 302 */     for (Pixmap pixmap : pixmaps) {
/* 303 */       pixmap.dispose();
/*     */     }
/*     */   }
/*     */   
/*     */   static void setIcon(long windowHandle, Pixmap[] images) {
/* 308 */     if (SharedLibraryLoader.isMac) {
/*     */       return;
/*     */     }
/* 311 */     GLFWImage.Buffer buffer = GLFWImage.malloc(images.length);
/* 312 */     Pixmap[] tmpPixmaps = new Pixmap[images.length];
/*     */     
/* 314 */     for (int i = 0; i < images.length; i++) {
/* 315 */       Pixmap pixmap = images[i];
/*     */       
/* 317 */       if (pixmap.getFormat() != Pixmap.Format.RGBA8888) {
/* 318 */         Pixmap rgba = new Pixmap(pixmap.getWidth(), pixmap.getHeight(), Pixmap.Format.RGBA8888);
/* 319 */         rgba.setBlending(Pixmap.Blending.None);
/* 320 */         rgba.drawPixmap(pixmap, 0, 0);
/* 321 */         tmpPixmaps[i] = rgba;
/* 322 */         pixmap = rgba;
/*     */       } 
/*     */       
/* 325 */       GLFWImage icon = GLFWImage.malloc();
/* 326 */       icon.set(pixmap.getWidth(), pixmap.getHeight(), pixmap.getPixels());
/* 327 */       buffer.put((Struct)icon);
/*     */       
/* 329 */       icon.free();
/*     */     } 
/*     */     
/* 332 */     buffer.position(0);
/* 333 */     GLFW.glfwSetWindowIcon(windowHandle, buffer);
/*     */     
/* 335 */     buffer.free();
/* 336 */     for (Pixmap pixmap : tmpPixmaps) {
/* 337 */       if (pixmap != null) {
/* 338 */         pixmap.dispose();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTitle(CharSequence title) {
/* 345 */     GLFW.glfwSetWindowTitle(this.windowHandle, title);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSizeLimits(int minWidth, int minHeight, int maxWidth, int maxHeight) {
/* 351 */     setSizeLimits(this.windowHandle, minWidth, minHeight, maxWidth, maxHeight);
/*     */   }
/*     */   
/*     */   static void setSizeLimits(long windowHandle, int minWidth, int minHeight, int maxWidth, int maxHeight) {
/* 355 */     GLFW.glfwSetWindowSizeLimits(windowHandle, (minWidth > -1) ? minWidth : -1, (minHeight > -1) ? minHeight : -1, (maxWidth > -1) ? maxWidth : -1, (maxHeight > -1) ? maxHeight : -1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   Lwjgl3Graphics getGraphics() {
/* 363 */     return this.graphics;
/*     */   }
/*     */   
/*     */   Lwjgl3Input getInput() {
/* 367 */     return this.input;
/*     */   }
/*     */   
/*     */   public long getWindowHandle() {
/* 371 */     return this.windowHandle;
/*     */   }
/*     */   
/*     */   void windowHandleChanged(long windowHandle) {
/* 375 */     this.windowHandle = windowHandle;
/* 376 */     this.input.windowHandleChanged(windowHandle);
/*     */   }
/*     */   boolean update() {
/*     */     int i;
/* 380 */     if (!this.listenerInitialized) {
/* 381 */       initializeListener();
/*     */     }
/* 383 */     synchronized (this.runnables) {
/* 384 */       this.executedRunnables.addAll(this.runnables);
/* 385 */       this.runnables.clear();
/*     */     } 
/* 387 */     for (Array.ArrayIterator<Runnable> arrayIterator = this.executedRunnables.iterator(); arrayIterator.hasNext(); ) { Runnable runnable = arrayIterator.next();
/* 388 */       runnable.run(); }
/*     */     
/* 390 */     boolean shouldRender = (this.executedRunnables.size > 0 || this.graphics.isContinuousRendering());
/* 391 */     this.executedRunnables.clear();
/*     */     
/* 393 */     if (!this.iconified) {
/* 394 */       this.input.update();
/*     */     }
/* 396 */     synchronized (this) {
/* 397 */       i = shouldRender | ((this.requestRendering && !this.iconified) ? 1 : 0);
/* 398 */       this.requestRendering = false;
/*     */     } 
/*     */     
/* 401 */     if (i != 0) {
/* 402 */       this.graphics.update();
/* 403 */       this.listener.render();
/* 404 */       GLFW.glfwSwapBuffers(this.windowHandle);
/*     */     } 
/*     */     
/* 407 */     if (!this.iconified) {
/* 408 */       this.input.prepareNext();
/*     */     }
/* 410 */     return i;
/*     */   }
/*     */   
/*     */   void requestRendering() {
/* 414 */     synchronized (this) {
/* 415 */       this.requestRendering = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   boolean shouldClose() {
/* 420 */     return GLFW.glfwWindowShouldClose(this.windowHandle);
/*     */   }
/*     */   
/*     */   Lwjgl3ApplicationConfiguration getConfig() {
/* 424 */     return this.config;
/*     */   }
/*     */   
/*     */   boolean isListenerInitialized() {
/* 428 */     return this.listenerInitialized;
/*     */   }
/*     */   
/*     */   void initializeListener() {
/* 432 */     if (!this.listenerInitialized) {
/* 433 */       this.listener.create();
/* 434 */       this.listener.resize(this.graphics.getWidth(), this.graphics.getHeight());
/* 435 */       this.listenerInitialized = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   void makeCurrent() {
/* 440 */     Gdx.graphics = (Graphics)this.graphics;
/* 441 */     Gdx.gl30 = this.graphics.getGL30();
/* 442 */     Gdx.gl20 = (Gdx.gl30 != null) ? (GL20)Gdx.gl30 : this.graphics.getGL20();
/* 443 */     Gdx.gl = (Gdx.gl30 != null) ? (GL20)Gdx.gl30 : Gdx.gl20;
/* 444 */     Gdx.input = this.input;
/*     */     
/* 446 */     GLFW.glfwMakeContextCurrent(this.windowHandle);
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 451 */     this.listener.pause();
/* 452 */     this.listener.dispose();
/* 453 */     Lwjgl3Cursor.dispose(this);
/* 454 */     this.graphics.dispose();
/* 455 */     this.input.dispose();
/* 456 */     GLFW.glfwSetWindowFocusCallback(this.windowHandle, null);
/* 457 */     GLFW.glfwSetWindowIconifyCallback(this.windowHandle, null);
/* 458 */     GLFW.glfwSetWindowCloseCallback(this.windowHandle, null);
/* 459 */     GLFW.glfwSetDropCallback(this.windowHandle, null);
/* 460 */     GLFW.glfwDestroyWindow(this.windowHandle);
/*     */     
/* 462 */     this.focusCallback.free();
/* 463 */     this.iconifyCallback.free();
/* 464 */     this.maximizeCallback.free();
/* 465 */     this.closeCallback.free();
/* 466 */     this.dropCallback.free();
/* 467 */     this.refreshCallback.free();
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 472 */     int prime = 31;
/* 473 */     int result = 1;
/* 474 */     result = 31 * result + (int)(this.windowHandle ^ this.windowHandle >>> 32L);
/* 475 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object obj) {
/* 480 */     if (this == obj)
/* 481 */       return true; 
/* 482 */     if (obj == null)
/* 483 */       return false; 
/* 484 */     if (getClass() != obj.getClass())
/* 485 */       return false; 
/* 486 */     Lwjgl3Window other = (Lwjgl3Window)obj;
/* 487 */     if (this.windowHandle != other.windowHandle)
/* 488 */       return false; 
/* 489 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\Lwjgl3Window.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */