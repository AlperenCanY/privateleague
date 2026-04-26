/*    */ package org.lwjgl.system.windows;
/*    */ 
/*    */ import java.nio.ByteBuffer;
/*    */ import org.lwjgl.system.Library;
/*    */ import org.lwjgl.system.MemoryStack;
/*    */ import org.lwjgl.system.SharedLibrary;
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
/*    */ public class WindowsLibrary
/*    */   extends SharedLibrary.Default
/*    */ {
/*    */   public static final long HINSTANCE;
/*    */   
/*    */   static {
/* 23 */     try (MemoryStack stack = MemoryStack.stackPush()) {
/* 24 */       HINSTANCE = WinBase.GetModuleHandle(stack.UTF16(Library.JNI_LIBRARY_NAME));
/* 25 */       if (HINSTANCE == 0L) {
/* 26 */         throw new RuntimeException("Failed to retrieve LWJGL module handle.");
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   public WindowsLibrary(String name) {
/* 32 */     this(name, loadLibrary(name));
/*    */   }
/*    */   
/*    */   public WindowsLibrary(String name, long handle) {
/* 36 */     super(name, handle);
/*    */   }
/*    */   
/*    */   private static long loadLibrary(String name) {
/*    */     long handle;
/* 41 */     try (MemoryStack stack = MemoryStack.stackPush()) {
/* 42 */       handle = WinBase.LoadLibrary(stack.UTF16(name));
/*    */     } 
/* 44 */     if (handle == 0L) {
/* 45 */       throw new UnsatisfiedLinkError("Failed to load library: " + name + " (error code = " + WinBase.getLastError() + ")");
/*    */     }
/* 47 */     return handle;
/*    */   }
/*    */ 
/*    */   
/*    */   public long getFunctionAddress(ByteBuffer functionName) {
/* 52 */     return WinBase.GetProcAddress(address(), functionName);
/*    */   }
/*    */ 
/*    */   
/*    */   public void free() {
/* 57 */     if (!WinBase.FreeLibrary(address()))
/* 58 */       WindowsUtil.windowsThrowException("Failed to unload library: " + getName()); 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\WindowsLibrary.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */