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
/*    */ public class EXTDebugMarker
/*    */ {
/*    */   static {
/* 29 */     GL.initialize();
/*    */   }
/*    */   protected EXTDebugMarker() {
/* 32 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 36 */     return Checks.checkFunctions(new long[] { caps.glInsertEventMarkerEXT, caps.glPushGroupMarkerEXT, caps.glPopGroupMarkerEXT });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void glInsertEventMarkerEXT(@NativeType("GLchar const *") ByteBuffer marker) {
/* 46 */     nglInsertEventMarkerEXT(marker.remaining(), MemoryUtil.memAddress(marker));
/*    */   }
/*    */   
/*    */   public static void glInsertEventMarkerEXT(@NativeType("GLchar const *") CharSequence marker) {
/* 50 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*    */     try {
/* 52 */       int markerEncodedLength = stack.nUTF8(marker, false);
/* 53 */       long markerEncoded = stack.getPointerAddress();
/* 54 */       nglInsertEventMarkerEXT(markerEncodedLength, markerEncoded);
/*    */     } finally {
/* 56 */       stack.setPointer(stackPointer);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void glPushGroupMarkerEXT(@NativeType("GLchar const *") ByteBuffer marker) {
/* 65 */     nglPushGroupMarkerEXT(marker.remaining(), MemoryUtil.memAddress(marker));
/*    */   }
/*    */   
/*    */   public static void glPushGroupMarkerEXT(@NativeType("GLchar const *") CharSequence marker) {
/* 69 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*    */     try {
/* 71 */       int markerEncodedLength = stack.nUTF8(marker, false);
/* 72 */       long markerEncoded = stack.getPointerAddress();
/* 73 */       nglPushGroupMarkerEXT(markerEncodedLength, markerEncoded);
/*    */     } finally {
/* 75 */       stack.setPointer(stackPointer);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static native void nglInsertEventMarkerEXT(int paramInt, long paramLong);
/*    */   
/*    */   public static native void nglPushGroupMarkerEXT(int paramInt, long paramLong);
/*    */   
/*    */   public static native void glPopGroupMarkerEXT();
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\EXTDebugMarker.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */