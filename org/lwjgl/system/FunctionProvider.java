/*    */ package org.lwjgl.system;
/*    */ 
/*    */ import java.nio.ByteBuffer;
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
/*    */ public interface FunctionProvider
/*    */ {
/*    */   default long getFunctionAddress(CharSequence functionName) {
/* 17 */     try (MemoryStack stack = MemoryStack.stackPush()) {
/* 18 */       return getFunctionAddress(stack.ASCII(functionName));
/*    */     } 
/*    */   }
/*    */   
/*    */   long getFunctionAddress(ByteBuffer paramByteBuffer);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\system\FunctionProvider.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */