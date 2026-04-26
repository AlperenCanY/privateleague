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
/*    */ 
/*    */ 
/*    */ @FunctionalInterface
/*    */ @NativeType("extent_merge_t")
/*    */ public interface ExtentMergeI
/*    */   extends CallbackI.Z
/*    */ {
/*    */   public static final String SIGNATURE = "(pppppBi)B";
/*    */   
/*    */   default String getSignature() {
/* 35 */     return "(pppppBi)B";
/*    */   }
/*    */   
/*    */   default boolean callback(long args) {
/* 39 */     return invoke(
/* 40 */         DynCallback.dcbArgPointer(args), 
/* 41 */         DynCallback.dcbArgPointer(args), 
/* 42 */         DynCallback.dcbArgPointer(args), 
/* 43 */         DynCallback.dcbArgPointer(args), 
/* 44 */         DynCallback.dcbArgPointer(args), 
/* 45 */         DynCallback.dcbArgBool(args), 
/* 46 */         DynCallback.dcbArgInt(args));
/*    */   }
/*    */   
/*    */   @NativeType("bool")
/*    */   boolean invoke(@NativeType("extent_hooks_t *") long paramLong1, @NativeType("void *") long paramLong2, @NativeType("size_t") long paramLong3, @NativeType("void *") long paramLong4, @NativeType("size_t") long paramLong5, @NativeType("bool") boolean paramBoolean, @NativeType("unsigned int") int paramInt);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jemalloc\ExtentMergeI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */