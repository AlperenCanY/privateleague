/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import java.util.Set;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ARBInstancedArrays
/*    */ {
/*    */   public static final int GL_VERTEX_ATTRIB_ARRAY_DIVISOR_ARB = 35070;
/*    */   
/*    */   static {
/* 37 */     GL.initialize();
/*    */   }
/*    */   protected ARBInstancedArrays() {
/* 40 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps, Set<String> ext) {
/* 44 */     return Checks.checkFunctions(new long[] { caps.glVertexAttribDivisorARB });
/*    */   }
/*    */   
/*    */   public static native void glVertexAttribDivisorARB(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2);
/*    */   
/*    */   public static native void glVertexArrayVertexAttribDivisorEXT(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2, @NativeType("GLuint") int paramInt3);
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\opengl\ARBInstancedArrays.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */