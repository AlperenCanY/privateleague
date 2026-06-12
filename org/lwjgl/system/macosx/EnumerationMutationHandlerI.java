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
/*    */ @FunctionalInterface
/*    */ @NativeType("EnumerationMutationHandler")
/*    */ public interface EnumerationMutationHandlerI
/*    */   extends CallbackI.V
/*    */ {
/*    */   public static final String SIGNATURE = "(p)v";
/*    */   
/*    */   default String getSignature() {
/* 29 */     return "(p)v";
/*    */   }
/*    */   
/*    */   default void callback(long args) {
/* 33 */     invoke(
/* 34 */         DynCallback.dcbArgPointer(args));
/*    */   }
/*    */   
/*    */   void invoke(@NativeType("id") long paramLong);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\system\macosx\EnumerationMutationHandlerI.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */