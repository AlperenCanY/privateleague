/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeType;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GLXARBGetProcAddress
/*     */ {
/*     */   protected GLXARBGetProcAddress() {
/*  27 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLXCapabilities caps) {
/*  31 */     return Checks.checkFunctions(new long[] { caps.glXGetProcAddressARB });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXGetProcAddressARB(long procName) {
/*  40 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetProcAddressARB;
/*  41 */     if (Checks.CHECKS) {
/*  42 */       Checks.check(__functionAddress);
/*     */     }
/*  44 */     return JNI.callPP(procName, __functionAddress);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long glXGetProcAddressARB(@NativeType("GLchar const *") ByteBuffer procName) {
/*  71 */     if (Checks.CHECKS) {
/*  72 */       Checks.checkNT1(procName);
/*     */     }
/*  74 */     return nglXGetProcAddressARB(MemoryUtil.memAddress(procName));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public static long glXGetProcAddressARB(@NativeType("GLchar const *") CharSequence procName) {
/* 101 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 103 */       stack.nASCII(procName, true);
/* 104 */       long procNameEncoded = stack.getPointerAddress();
/* 105 */       return nglXGetProcAddressARB(procNameEncoded);
/*     */     } finally {
/* 107 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLXARBGetProcAddress.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */