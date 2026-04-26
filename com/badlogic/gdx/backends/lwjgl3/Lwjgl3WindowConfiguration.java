/*     */ package com.badlogic.gdx.backends.lwjgl3;
/*     */ 
/*     */ import com.badlogic.gdx.Files;
/*     */ import com.badlogic.gdx.Graphics;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import java.util.Arrays;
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
/*     */ public class Lwjgl3WindowConfiguration
/*     */ {
/*  28 */   int windowX = -1;
/*  29 */   int windowY = -1;
/*  30 */   int windowWidth = 640;
/*  31 */   int windowHeight = 480;
/*  32 */   int windowMinWidth = -1; int windowMinHeight = -1; int windowMaxWidth = -1; int windowMaxHeight = -1;
/*     */   boolean windowResizable = true;
/*     */   boolean windowDecorated = true;
/*     */   boolean windowMaximized = false;
/*     */   Lwjgl3Graphics.Lwjgl3Monitor maximizedMonitor;
/*     */   boolean autoIconify = true;
/*     */   Files.FileType windowIconFileType;
/*     */   String[] windowIconPaths;
/*     */   Lwjgl3WindowListener windowListener;
/*     */   Lwjgl3Graphics.Lwjgl3DisplayMode fullscreenMode;
/*     */   String title;
/*  43 */   Color initialBackgroundColor = Color.BLACK;
/*     */   boolean initialVisible = true;
/*     */   boolean vSyncEnabled = true;
/*     */   
/*     */   void setWindowConfiguration(Lwjgl3WindowConfiguration config) {
/*  48 */     this.windowX = config.windowX;
/*  49 */     this.windowY = config.windowY;
/*  50 */     this.windowWidth = config.windowWidth;
/*  51 */     this.windowHeight = config.windowHeight;
/*  52 */     this.windowMinWidth = config.windowMinWidth;
/*  53 */     this.windowMinHeight = config.windowMinHeight;
/*  54 */     this.windowMaxWidth = config.windowMaxWidth;
/*  55 */     this.windowMaxHeight = config.windowMaxHeight;
/*  56 */     this.windowResizable = config.windowResizable;
/*  57 */     this.windowDecorated = config.windowDecorated;
/*  58 */     this.windowMaximized = config.windowMaximized;
/*  59 */     this.maximizedMonitor = config.maximizedMonitor;
/*  60 */     this.autoIconify = config.autoIconify;
/*  61 */     this.windowIconFileType = config.windowIconFileType;
/*  62 */     if (config.windowIconPaths != null)
/*  63 */       this.windowIconPaths = Arrays.<String>copyOf(config.windowIconPaths, config.windowIconPaths.length); 
/*  64 */     this.windowListener = config.windowListener;
/*  65 */     this.fullscreenMode = config.fullscreenMode;
/*  66 */     this.title = config.title;
/*  67 */     this.initialBackgroundColor = config.initialBackgroundColor;
/*  68 */     this.initialVisible = config.initialVisible;
/*  69 */     this.vSyncEnabled = config.vSyncEnabled;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInitialVisible(boolean visibility) {
/*  76 */     this.initialVisible = visibility;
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
/*     */   public void setWindowedMode(int width, int height) {
/*  88 */     this.windowWidth = width;
/*  89 */     this.windowHeight = height;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setResizable(boolean resizable) {
/*  96 */     this.windowResizable = resizable;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setDecorated(boolean decorated) {
/* 103 */     this.windowDecorated = decorated;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaximized(boolean maximized) {
/* 110 */     this.windowMaximized = maximized;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setMaximizedMonitor(Graphics.Monitor monitor) {
/* 117 */     this.maximizedMonitor = (Lwjgl3Graphics.Lwjgl3Monitor)monitor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAutoIconify(boolean autoIconify) {
/* 125 */     this.autoIconify = autoIconify;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWindowPosition(int x, int y) {
/* 133 */     this.windowX = x;
/* 134 */     this.windowY = y;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWindowSizeLimits(int minWidth, int minHeight, int maxWidth, int maxHeight) {
/* 142 */     this.windowMinWidth = minWidth;
/* 143 */     this.windowMinHeight = minHeight;
/* 144 */     this.windowMaxWidth = maxWidth;
/* 145 */     this.windowMaxHeight = maxHeight;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWindowIcon(String... filePaths) {
/* 154 */     setWindowIcon(Files.FileType.Internal, filePaths);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWindowIcon(Files.FileType fileType, String... filePaths) {
/* 164 */     this.windowIconFileType = fileType;
/* 165 */     this.windowIconPaths = filePaths;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setWindowListener(Lwjgl3WindowListener windowListener) {
/* 173 */     this.windowListener = windowListener;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setFullscreenMode(Graphics.DisplayMode mode) {
/* 182 */     this.fullscreenMode = (Lwjgl3Graphics.Lwjgl3DisplayMode)mode;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setTitle(String title) {
/* 189 */     this.title = title;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInitialBackgroundColor(Color color) {
/* 196 */     this.initialBackgroundColor = color;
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
/*     */   public void useVsync(boolean vsync) {
/* 208 */     this.vSyncEnabled = vsync;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\Lwjgl3WindowConfiguration.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */