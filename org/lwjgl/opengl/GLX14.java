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
/*     */ public class GLX14
/*     */   extends GLX13
/*     */ {
/*     */   public static final int GLX_SAMPLE_BUFFERS = 100000;
/*     */   public static final int GLX_SAMPLES = 100001;
/*     */   
/*     */   protected GLX14() {
/*  26 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLXCapabilities caps) {
/*  30 */     return Checks.checkFunctions(new long[] { caps.glXGetProcAddress });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglXGetProcAddress(long procName) {
/*  39 */     long __functionAddress = (GL.getCapabilitiesGLXClient()).glXGetProcAddress;
/*  40 */     if (Checks.CHECKS) {
/*  41 */       Checks.check(__functionAddress);
/*     */     }
/*  43 */     return JNI.callPP(procName, __functionAddress);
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
/*     */   @NativeType("void *")
/*     */   public static long glXGetProcAddress(@NativeType("GLchar const *") ByteBuffer procName) {
/*  69 */     if (Checks.CHECKS) {
/*  70 */       Checks.checkNT1(procName);
/*     */     }
/*  72 */     return nglXGetProcAddress(MemoryUtil.memAddress(procName));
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
/*     */   @NativeType("void *")
/*     */   public static long glXGetProcAddress(@NativeType("GLchar const *") CharSequence procName) {
/*  98 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 100 */       stack.nASCII(procName, true);
/* 101 */       long procNameEncoded = stack.getPointerAddress();
/* 102 */       return nglXGetProcAddress(procNameEncoded);
/*     */     } finally {
/* 104 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GLX14.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */