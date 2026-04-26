/*    */ package org.lwjgl.system.macosx;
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
/*    */ @FunctionalInterface
/*    */ @NativeType("CGEventRef (*) (CGEventTapProxy, CGEventType, CGEventRef, void *)")
/*    */ public interface CGEventTapCallBackI
/*    */   extends CallbackI.P
/*    */ {
/*    */   public static final String SIGNATURE = "(pipp)p";
/*    */   
/*    */   default String getSignature() {
/* 32 */     return "(pipp)p";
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
/*    */   @NativeType("CGEventRef")
/*    */   long invoke(@NativeType("CGEventTapProxy") long paramLong1, @NativeType("CGEventType") int paramInt, @NativeType("CGEventRef") long paramLong2, @NativeType("void *") long paramLong3);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\macosx\CGEventTapCallBackI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */