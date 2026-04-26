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
/*    */ @NativeType("extent_alloc_t")
/*    */ public interface ExtentAllocI
/*    */   extends CallbackI.P
/*    */ {
/*    */   public static final String SIGNATURE = "(ppppppi)p";
/*    */   
/*    */   default String getSignature() {
/* 35 */     return "(ppppppi)p";
/*    */   }
/*    */   
/*    */   default long callback(long args) {
/* 39 */     return invoke(
/* 40 */         DynCallback.dcbArgPointer(args), 
/* 41 */         DynCallback.dcbArgPointer(args), 
/* 42 */         DynCallback.dcbArgPointer(args), 
/* 43 */         DynCallback.dcbArgPointer(args), 
/* 44 */         DynCallback.dcbArgPointer(args), 
/* 45 */         DynCallback.dcbArgPointer(args), 
/* 46 */         DynCallback.dcbArgInt(args));
/*    */   }
/*    */   
/*    */   @NativeType("void *")
/*    */   long invoke(@NativeType("extent_hooks_t *") long paramLong1, @NativeType("void *") long paramLong2, @NativeType("size_t") long paramLong3, @NativeType("size_t") long paramLong4, @NativeType("bool *") long paramLong5, @NativeType("bool *") long paramLong6, @NativeType("unsigned int") int paramInt);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jemalloc\ExtentAllocI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */