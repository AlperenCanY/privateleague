/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import org.lwjgl.system.Checks;
/*    */ import org.lwjgl.system.NativeType;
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
/*    */ public class ARBTransformFeedbackInstanced
/*    */ {
/*    */   static {
/* 26 */     GL.initialize();
/*    */   }
/*    */   protected ARBTransformFeedbackInstanced() {
/* 29 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 33 */     return Checks.checkFunctions(new long[] { caps.glDrawTransformFeedbackInstanced, caps.glDrawTransformFeedbackStreamInstanced });
/*    */   }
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
/*    */   public static void glDrawTransformFeedbackInstanced(@NativeType("GLenum") int mode, @NativeType("GLuint") int id, @NativeType("GLsizei") int primcount) {
/* 48 */     GL42C.glDrawTransformFeedbackInstanced(mode, id, primcount);
/*    */   }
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
/*    */   public static void glDrawTransformFeedbackStreamInstanced(@NativeType("GLenum") int mode, @NativeType("GLuint") int id, @NativeType("GLuint") int stream, @NativeType("GLsizei") int primcount) {
/* 62 */     GL42C.glDrawTransformFeedbackStreamInstanced(mode, id, stream, primcount);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\ARBTransformFeedbackInstanced.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */