/*    */ package org.lwjgl.system;
/*    */ 
/*    */ import javax.annotation.Nullable;
/*    */ import org.lwjgl.system.dyncall.DynLoad;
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
/*    */ public interface SharedLibrary
/*    */   extends FunctionProvider, NativeResource, Pointer
/*    */ {
/*    */   String getName();
/*    */   
/*    */   @Nullable
/*    */   String getPath();
/*    */   
/*    */   public static abstract class Default
/*    */     extends Pointer.Default
/*    */     implements SharedLibrary
/*    */   {
/*    */     private final String name;
/*    */     
/*    */     protected Default(String name, long handle) {
/* 30 */       super(handle);
/* 31 */       this.name = name;
/*    */     }
/*    */ 
/*    */     
/*    */     public String getName() {
/* 36 */       return this.name;
/*    */     }
/*    */     
/*    */     @Nullable
/*    */     public String getPath() {
/* 41 */       String path = DynLoad.dlGetLibraryPath(address(), 256);
/* 42 */       return path.isEmpty() ? null : path;
/*    */     }
/*    */   }
/*    */   
/*    */   public static abstract class Delegate
/*    */     implements SharedLibrary {
/*    */     protected final SharedLibrary library;
/*    */     
/*    */     protected Delegate(SharedLibrary library) {
/* 51 */       this.library = library;
/*    */     }
/*    */ 
/*    */     
/*    */     public String getName() {
/* 56 */       return this.library.getName();
/*    */     }
/*    */     
/*    */     @Nullable
/*    */     public String getPath() {
/* 61 */       return this.library.getPath();
/*    */     }
/*    */ 
/*    */     
/*    */     public long address() {
/* 66 */       return this.library.address();
/*    */     }
/*    */ 
/*    */     
/*    */     public void free() {
/* 71 */       this.library.free();
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\SharedLibrary.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */