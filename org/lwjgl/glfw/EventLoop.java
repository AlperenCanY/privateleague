/*    */ package org.lwjgl.glfw;
/*    */ 
/*    */ import org.lwjgl.system.APIUtil;
/*    */ import org.lwjgl.system.Configuration;
/*    */ import org.lwjgl.system.JNI;
/*    */ import org.lwjgl.system.MemoryUtil;
/*    */ import org.lwjgl.system.Platform;
/*    */ import org.lwjgl.system.macosx.LibC;
/*    */ import org.lwjgl.system.macosx.MacOSXLibrary;
/*    */ import org.lwjgl.system.macosx.ObjCRuntime;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class EventLoop
/*    */ {
/*    */   static final class OffScreen
/*    */   {
/*    */     static {
/* 30 */       if (Platform.get() == Platform.MACOSX && !EventLoop.isMainThread()) {
/*    */         
/* 32 */         MacOSXLibrary macOSXLibrary = MacOSXLibrary.getWithIdentifier("com.apple.AppKit");
/*    */         try {
/* 34 */           long NSApp = macOSXLibrary.getFunctionAddress("NSApp");
/* 35 */           if (MemoryUtil.memGetAddress(NSApp) == 0L) {
/* 36 */             throw new IllegalStateException(
/* 37 */                 EventLoop.isJavaStartedOnFirstThread() ? "GLFW windows may only be created on the main thread." : "GLFW windows may only be created on the main thread and that thread must be the first thread in the process. Please run the JVM with -XstartOnFirstThread. For offscreen rendering, make sure another window toolkit (e.g. AWT or JavaFX) is initialized before GLFW.");
/*    */           }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 45 */           APIUtil.apiLog("GLFW can only be used for offscreen rendering.");
/*    */         } finally {
/* 47 */           macOSXLibrary.free();
/*    */         } 
/*    */       } 
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     static void check() {}
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   static final class OnScreen
/*    */   {
/*    */     static {
/* 62 */       if (Platform.get() == Platform.MACOSX && !EventLoop.isMainThread()) {
/* 63 */         throw new IllegalStateException("Please run the JVM with -XstartOnFirstThread and make sure a window toolkit other than GLFW (e.g. AWT or JavaFX) is not initialized.");
/*    */       }
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     static void check() {}
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static boolean isMainThread() {
/* 81 */     if (!((Boolean)Configuration.GLFW_CHECK_THREAD0.get(Boolean.valueOf(true))).booleanValue()) {
/* 82 */       return true;
/*    */     }
/*    */     
/* 85 */     long objc_msgSend = ObjCRuntime.getLibrary().getFunctionAddress("objc_msgSend");
/*    */     
/* 87 */     long NSThread = ObjCRuntime.objc_getClass("NSThread");
/* 88 */     long currentThread = JNI.invokePPP(NSThread, ObjCRuntime.sel_getUid("currentThread"), objc_msgSend);
/*    */     
/* 90 */     return JNI.invokePPZ(currentThread, ObjCRuntime.sel_getUid("isMainThread"), objc_msgSend);
/*    */   }
/*    */   
/*    */   private static boolean isJavaStartedOnFirstThread() {
/* 94 */     return "1".equals(System.getenv().get("JAVA_STARTED_ON_FIRST_THREAD_" + LibC.getpid()));
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\EventLoop.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */