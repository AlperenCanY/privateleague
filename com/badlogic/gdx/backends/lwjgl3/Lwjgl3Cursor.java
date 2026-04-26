/*     */ package com.badlogic.gdx.backends.lwjgl3;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Cursor;
/*     */ import com.badlogic.gdx.graphics.Pixmap;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Map;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ import org.lwjgl.glfw.GLFWImage;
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
/*     */ public class Lwjgl3Cursor
/*     */   implements Cursor
/*     */ {
/*  32 */   static final Array<Lwjgl3Cursor> cursors = new Array();
/*  33 */   static final Map<Cursor.SystemCursor, Long> systemCursors = new HashMap<>();
/*     */   
/*     */   final Lwjgl3Window window;
/*     */   Pixmap pixmapCopy;
/*     */   GLFWImage glfwImage;
/*     */   final long glfwCursor;
/*     */   
/*     */   Lwjgl3Cursor(Lwjgl3Window window, Pixmap pixmap, int xHotspot, int yHotspot) {
/*  41 */     this.window = window;
/*  42 */     if (pixmap.getFormat() != Pixmap.Format.RGBA8888) {
/*  43 */       throw new GdxRuntimeException("Cursor image pixmap is not in RGBA8888 format.");
/*     */     }
/*     */     
/*  46 */     if ((pixmap.getWidth() & pixmap.getWidth() - 1) != 0) {
/*  47 */       throw new GdxRuntimeException("Cursor image pixmap width of " + pixmap
/*  48 */           .getWidth() + " is not a power-of-two greater than zero.");
/*     */     }
/*     */     
/*  51 */     if ((pixmap.getHeight() & pixmap.getHeight() - 1) != 0) {
/*  52 */       throw new GdxRuntimeException("Cursor image pixmap height of " + pixmap.getHeight() + " is not a power-of-two greater than zero.");
/*     */     }
/*     */ 
/*     */     
/*  56 */     if (xHotspot < 0 || xHotspot >= pixmap.getWidth()) {
/*  57 */       throw new GdxRuntimeException("xHotspot coordinate of " + xHotspot + " is not within image width bounds: [0, " + pixmap
/*  58 */           .getWidth() + ").");
/*     */     }
/*     */     
/*  61 */     if (yHotspot < 0 || yHotspot >= pixmap.getHeight()) {
/*  62 */       throw new GdxRuntimeException("yHotspot coordinate of " + yHotspot + " is not within image height bounds: [0, " + pixmap
/*  63 */           .getHeight() + ").");
/*     */     }
/*     */     
/*  66 */     this.pixmapCopy = new Pixmap(pixmap.getWidth(), pixmap.getHeight(), Pixmap.Format.RGBA8888);
/*  67 */     this.pixmapCopy.setBlending(Pixmap.Blending.None);
/*  68 */     this.pixmapCopy.drawPixmap(pixmap, 0, 0);
/*     */     
/*  70 */     this.glfwImage = GLFWImage.malloc();
/*  71 */     this.glfwImage.width(this.pixmapCopy.getWidth());
/*  72 */     this.glfwImage.height(this.pixmapCopy.getHeight());
/*  73 */     this.glfwImage.pixels(this.pixmapCopy.getPixels());
/*  74 */     this.glfwCursor = GLFW.glfwCreateCursor(this.glfwImage, xHotspot, yHotspot);
/*  75 */     cursors.add(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/*  80 */     if (this.pixmapCopy == null) {
/*  81 */       throw new GdxRuntimeException("Cursor already disposed");
/*     */     }
/*  83 */     cursors.removeValue(this, true);
/*  84 */     this.pixmapCopy.dispose();
/*  85 */     this.pixmapCopy = null;
/*  86 */     this.glfwImage.free();
/*  87 */     GLFW.glfwDestroyCursor(this.glfwCursor);
/*     */   }
/*     */   
/*     */   static void dispose(Lwjgl3Window window) {
/*  91 */     for (int i = cursors.size - 1; i >= 0; i--) {
/*  92 */       Lwjgl3Cursor cursor = (Lwjgl3Cursor)cursors.get(i);
/*  93 */       if (cursor.window.equals(window)) {
/*  94 */         ((Lwjgl3Cursor)cursors.removeIndex(i)).dispose();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   static void disposeSystemCursors() {
/* 100 */     for (Iterator<Long> iterator = systemCursors.values().iterator(); iterator.hasNext(); ) { long systemCursor = ((Long)iterator.next()).longValue();
/* 101 */       GLFW.glfwDestroyCursor(systemCursor); }
/*     */     
/* 103 */     systemCursors.clear();
/*     */   }
/*     */   
/*     */   static void setSystemCursor(long windowHandle, Cursor.SystemCursor systemCursor) {
/* 107 */     Long glfwCursor = systemCursors.get(systemCursor);
/* 108 */     if (glfwCursor == null) {
/* 109 */       long handle = 0L;
/* 110 */       if (systemCursor == Cursor.SystemCursor.Arrow) {
/* 111 */         handle = GLFW.glfwCreateStandardCursor(221185);
/* 112 */       } else if (systemCursor == Cursor.SystemCursor.Crosshair) {
/* 113 */         handle = GLFW.glfwCreateStandardCursor(221187);
/* 114 */       } else if (systemCursor == Cursor.SystemCursor.Hand) {
/* 115 */         handle = GLFW.glfwCreateStandardCursor(221188);
/* 116 */       } else if (systemCursor == Cursor.SystemCursor.HorizontalResize) {
/* 117 */         handle = GLFW.glfwCreateStandardCursor(221189);
/* 118 */       } else if (systemCursor == Cursor.SystemCursor.VerticalResize) {
/* 119 */         handle = GLFW.glfwCreateStandardCursor(221190);
/* 120 */       } else if (systemCursor == Cursor.SystemCursor.Ibeam) {
/* 121 */         handle = GLFW.glfwCreateStandardCursor(221186);
/*     */       } else {
/* 123 */         throw new GdxRuntimeException("Unknown system cursor " + systemCursor);
/*     */       } 
/*     */       
/* 126 */       if (handle == 0L) {
/*     */         return;
/*     */       }
/* 129 */       glfwCursor = Long.valueOf(handle);
/* 130 */       systemCursors.put(systemCursor, glfwCursor);
/*     */     } 
/* 132 */     GLFW.glfwSetCursor(windowHandle, glfwCursor.longValue());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\backends\lwjgl3\Lwjgl3Cursor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */