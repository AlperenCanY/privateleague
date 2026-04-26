/*    */ package org.lwjgl.system.jemalloc;
/*    */ 
/*    */ import org.lwjgl.system.CallbackI;
/*    */ import org.lwjgl.system.NativeType;
/*    */ import org.lwjgl.system.dyncall.DynCallback;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @FunctionalInterface
/*    */ @NativeType("extent_destroy_t")
/*    */ public interface ExtentDestroyI
/*    */   extends CallbackI.Z
/*    */ {
/*    */   public static final String SIGNATURE = "(pppBi)B";
/*    */   
/*    */   default String getSignature() {
/* 33 */     return "(pppBi)B";
/*    */   }
/*    */   
/*    */   default boolean callback(long args) {
/* 37 */     return invoke(
/* 38 */         DynCallback.dcbArgPointer(args), 
/* 39 */         DynCallback.dcbArgPointer(args), 
/* 40 */         DynCallback.dcbArgPointer(args), 
/* 41 */         DynCallback.dcbArgBool(args), 
/* 42 */         DynCallback.dcbArgInt(args));
/*    */   }
/*    */   
/*    */   @NativeType("bool")
/*    */   boolean invoke(@NativeType("extent_hooks_t *") long paramLong1, @NativeType("void *") long paramLong2, @NativeType("size_t") long paramLong3, @NativeType("bool") boolean paramBoolean, @NativeType("unsigned int") int paramInt);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jemalloc\ExtentDestroyI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */