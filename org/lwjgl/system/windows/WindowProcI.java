/*    */ package org.lwjgl.system.windows;
/*    */ 
/*    */ import org.lwjgl.system.Callback;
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
/*    */ @FunctionalInterface
/*    */ @NativeType("WNDPROC")
/*    */ public interface WindowProcI
/*    */   extends CallbackI.P
/*    */ {
/* 29 */   public static final String SIGNATURE = Callback.__stdcall("(pipp)p");
/*    */   
/*    */   default String getSignature() {
/* 32 */     return SIGNATURE;
/*    */   }
/*    */   
/*    */   default long callback(long args) {
/* 36 */     return invoke(
/* 37 */         DynCallback.dcbArgPointer(args), 
/* 38 */         DynCallback.dcbArgInt(args), 
/* 39 */         DynCallback.dcbArgPointer(args), 
/* 40 */         DynCallback.dcbArgPointer(args));
/*    */   }
/*    */   
/*    */   @NativeType("LRESULT")
/*    */   long invoke(@NativeType("HWND") long paramLong1, @NativeType("UINT") int paramInt, @NativeType("WPARAM") long paramLong2, @NativeType("LPARAM") long paramLong3);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\WindowProcI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */