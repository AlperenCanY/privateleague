/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import java.nio.ByteBuffer;
/*    */ import org.lwjgl.system.Checks;
/*    */ import org.lwjgl.system.MemoryStack;
/*    */ import org.lwjgl.system.MemoryUtil;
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
/*    */ public class GREMEDYStringMarker
/*    */ {
/*    */   static {
/* 34 */     GL.initialize();
/*    */   }
/*    */   protected GREMEDYStringMarker() {
/* 37 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 41 */     return Checks.checkFunctions(new long[] { caps.glStringMarkerGREMEDY });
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void glStringMarkerGREMEDY(@NativeType("GLchar const *") ByteBuffer string) {
/* 63 */     nglStringMarkerGREMEDY(string.remaining(), MemoryUtil.memAddress(string));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void glStringMarkerGREMEDY(@NativeType("GLchar const *") CharSequence string) {
/* 73 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*    */     try {
/* 75 */       int stringEncodedLength = stack.nUTF8(string, false);
/* 76 */       long stringEncoded = stack.getPointerAddress();
/* 77 */       nglStringMarkerGREMEDY(stringEncodedLength, stringEncoded);
/*    */     } finally {
/* 79 */       stack.setPointer(stackPointer);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static native void nglStringMarkerGREMEDY(int paramInt, long paramLong);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GREMEDYStringMarker.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */