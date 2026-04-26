/*    */ package org.lwjgl.system.linux;
/*    */ 
/*    */ import java.nio.ByteBuffer;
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
/*    */ public class LinuxLibrary
/*    */   extends SharedLibrary.Default
/*    */ {
/*    */   public LinuxLibrary(String name) {
/* 19 */     this(name, loadLibrary(name));
/*    */   }
/*    */   
/*    */   public LinuxLibrary(String name, long handle) {
/* 23 */     super(name, handle);
/*    */   }
/*    */   
/*    */   private static long loadLibrary(String name) {
/*    */     long handle;
/* 28 */     try (MemoryStack stack = MemoryStack.stackPush()) {
/* 29 */       handle = DynamicLinkLoader.dlopen(stack.ASCII(name), 1);
/*    */     } 
/* 31 */     if (handle == 0L) {
/* 32 */       throw new UnsatisfiedLinkError("Failed to dynamically load library: " + name + "(error = " + DynamicLinkLoader.dlerror() + ")");
/*    */     }
/* 34 */     return handle;
/*    */   }
/*    */ 
/*    */   
/*    */   public long getFunctionAddress(ByteBuffer functionName) {
/* 39 */     return DynamicLinkLoader.dlsym(address(), functionName);
/*    */   }
/*    */ 
/*    */   
/*    */   public void free() {
/* 44 */     DynamicLinkLoader.dlclose(address());
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\LinuxLibrary.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */