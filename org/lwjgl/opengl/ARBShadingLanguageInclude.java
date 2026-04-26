/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.CustomBuffer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ARBShadingLanguageInclude
/*     */ {
/*     */   public static final int GL_SHADER_INCLUDE_ARB = 36270;
/*     */   public static final int GL_NAMED_STRING_LENGTH_ARB = 36329;
/*     */   public static final int GL_NAMED_STRING_TYPE_ARB = 36330;
/*     */   
/*     */   static {
/*  85 */     GL.initialize();
/*     */   }
/*     */   protected ARBShadingLanguageInclude() {
/*  88 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/*  92 */     return Checks.checkFunctions(new long[] { caps.glNamedStringARB, caps.glDeleteNamedStringARB, caps.glCompileShaderIncludeARB, caps.glIsNamedStringARB, caps.glGetNamedStringARB, caps.glGetNamedStringivARB });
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
/*     */   
/*     */   public static void glNamedStringARB(@NativeType("GLenum") int type, @NativeType("GLchar const *") ByteBuffer name, @NativeType("GLchar const *") ByteBuffer string) {
/* 119 */     nglNamedStringARB(type, name.remaining(), MemoryUtil.memAddress(name), string.remaining(), MemoryUtil.memAddress(string));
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
/*     */   public static void glNamedStringARB(@NativeType("GLenum") int type, @NativeType("GLchar const *") CharSequence name, @NativeType("GLchar const *") CharSequence string) {
/* 133 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 135 */       int nameEncodedLength = stack.nASCII(name, false);
/* 136 */       long nameEncoded = stack.getPointerAddress();
/* 137 */       int stringEncodedLength = stack.nUTF8(string, false);
/* 138 */       long stringEncoded = stack.getPointerAddress();
/* 139 */       nglNamedStringARB(type, nameEncodedLength, nameEncoded, stringEncodedLength, stringEncoded);
/*     */     } finally {
/* 141 */       stack.setPointer(stackPointer);
/*     */     } 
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
/*     */   public static void glDeleteNamedStringARB(@NativeType("GLchar const *") ByteBuffer name) {
/* 160 */     nglDeleteNamedStringARB(name.remaining(), MemoryUtil.memAddress(name));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDeleteNamedStringARB(@NativeType("GLchar const *") CharSequence name) {
/* 169 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 171 */       int nameEncodedLength = stack.nASCII(name, false);
/* 172 */       long nameEncoded = stack.getPointerAddress();
/* 173 */       nglDeleteNamedStringARB(nameEncodedLength, nameEncoded);
/*     */     } finally {
/* 175 */       stack.setPointer(stackPointer);
/*     */     } 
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
/*     */   public static void glCompileShaderIncludeARB(@NativeType("GLuint") int shader, @NativeType("GLchar const * const *") PointerBuffer path, @Nullable @NativeType("GLint const *") IntBuffer length) {
/* 196 */     if (Checks.CHECKS) {
/* 197 */       Checks.checkSafe(length, path.remaining());
/*     */     }
/* 199 */     nglCompileShaderIncludeARB(shader, path.remaining(), MemoryUtil.memAddress((CustomBuffer)path), MemoryUtil.memAddressSafe(length));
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
/*     */   @NativeType("GLboolean")
/*     */   public static boolean glIsNamedStringARB(@NativeType("GLchar const *") ByteBuffer name) {
/* 219 */     return nglIsNamedStringARB(name.remaining(), MemoryUtil.memAddress(name));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static boolean glIsNamedStringARB(@NativeType("GLchar const *") CharSequence name) {
/* 230 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 232 */       int nameEncodedLength = stack.nASCII(name, false);
/* 233 */       long nameEncoded = stack.getPointerAddress();
/* 234 */       return nglIsNamedStringARB(nameEncodedLength, nameEncoded);
/*     */     } finally {
/* 236 */       stack.setPointer(stackPointer);
/*     */     } 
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
/*     */   public static void glGetNamedStringARB(@NativeType("GLchar const *") ByteBuffer name, @Nullable @NativeType("GLint *") IntBuffer stringlen, @NativeType("GLchar *") ByteBuffer string) {
/* 259 */     if (Checks.CHECKS) {
/* 260 */       Checks.checkSafe(stringlen, 1);
/*     */     }
/* 262 */     nglGetNamedStringARB(name.remaining(), MemoryUtil.memAddress(name), string.remaining(), MemoryUtil.memAddressSafe(stringlen), MemoryUtil.memAddress(string));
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
/*     */   public static void glGetNamedStringARB(@NativeType("GLchar const *") CharSequence name, @Nullable @NativeType("GLint *") IntBuffer stringlen, @NativeType("GLchar *") ByteBuffer string) {
/* 274 */     if (Checks.CHECKS) {
/* 275 */       Checks.checkSafe(stringlen, 1);
/*     */     }
/* 277 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 279 */       int nameEncodedLength = stack.nASCII(name, false);
/* 280 */       long nameEncoded = stack.getPointerAddress();
/* 281 */       nglGetNamedStringARB(nameEncodedLength, nameEncoded, string.remaining(), MemoryUtil.memAddressSafe(stringlen), MemoryUtil.memAddress(string));
/*     */     } finally {
/* 283 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static String glGetNamedStringARB(@NativeType("GLchar const *") CharSequence name, @NativeType("GLsizei") int bufSize) {
/* 295 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 297 */       int nameEncodedLength = stack.nASCII(name, false);
/* 298 */       long nameEncoded = stack.getPointerAddress();
/* 299 */       IntBuffer stringlen = stack.ints(0);
/* 300 */       ByteBuffer string = stack.malloc(bufSize);
/* 301 */       nglGetNamedStringARB(nameEncodedLength, nameEncoded, bufSize, MemoryUtil.memAddress(stringlen), MemoryUtil.memAddress(string));
/* 302 */       return MemoryUtil.memUTF8(string, stringlen.get(0));
/*     */     } finally {
/* 304 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static String glGetNamedStringARB(@NativeType("GLchar const *") CharSequence name) {
/* 315 */     return glGetNamedStringARB(name, glGetNamedStringiARB(name, 36329));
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
/*     */   public static void glGetNamedStringivARB(@NativeType("GLchar const *") ByteBuffer name, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 335 */     if (Checks.CHECKS) {
/* 336 */       Checks.check(params, 1);
/*     */     }
/* 338 */     nglGetNamedStringivARB(name.remaining(), MemoryUtil.memAddress(name), pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetNamedStringivARB(@NativeType("GLchar const *") CharSequence name, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 349 */     if (Checks.CHECKS) {
/* 350 */       Checks.check(params, 1);
/*     */     }
/* 352 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 354 */       int nameEncodedLength = stack.nASCII(name, false);
/* 355 */       long nameEncoded = stack.getPointerAddress();
/* 356 */       nglGetNamedStringivARB(nameEncodedLength, nameEncoded, pname, MemoryUtil.memAddress(params));
/*     */     } finally {
/* 358 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetNamedStringiARB(@NativeType("GLchar const *") CharSequence name, @NativeType("GLenum") int pname) {
/* 370 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 372 */       int nameEncodedLength = stack.nASCII(name, false);
/* 373 */       long nameEncoded = stack.getPointerAddress();
/* 374 */       IntBuffer params = stack.callocInt(1);
/* 375 */       nglGetNamedStringivARB(nameEncodedLength, nameEncoded, pname, MemoryUtil.memAddress(params));
/* 376 */       return params.get(0);
/*     */     } finally {
/* 378 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glCompileShaderIncludeARB(@NativeType("GLuint") int shader, @NativeType("GLchar const * const *") PointerBuffer path, @Nullable @NativeType("GLint const *") int[] length) {
/* 384 */     long __functionAddress = (GL.getICD()).glCompileShaderIncludeARB;
/* 385 */     if (Checks.CHECKS) {
/* 386 */       Checks.check(__functionAddress);
/* 387 */       Checks.checkSafe(length, path.remaining());
/*     */     } 
/* 389 */     JNI.callPPV(shader, path.remaining(), MemoryUtil.memAddress((CustomBuffer)path), length, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetNamedStringARB(@NativeType("GLchar const *") ByteBuffer name, @Nullable @NativeType("GLint *") int[] stringlen, @NativeType("GLchar *") ByteBuffer string) {
/* 394 */     long __functionAddress = (GL.getICD()).glGetNamedStringARB;
/* 395 */     if (Checks.CHECKS) {
/* 396 */       Checks.check(__functionAddress);
/* 397 */       Checks.checkSafe(stringlen, 1);
/*     */     } 
/* 399 */     JNI.callPPPV(name.remaining(), MemoryUtil.memAddress(name), string.remaining(), stringlen, MemoryUtil.memAddress(string), __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetNamedStringARB(@NativeType("GLchar const *") CharSequence name, @Nullable @NativeType("GLint *") int[] stringlen, @NativeType("GLchar *") ByteBuffer string) {
/* 404 */     long __functionAddress = (GL.getICD()).glGetNamedStringARB;
/* 405 */     if (Checks.CHECKS) {
/* 406 */       Checks.check(__functionAddress);
/* 407 */       Checks.checkSafe(stringlen, 1);
/*     */     } 
/* 409 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 411 */       int nameEncodedLength = stack.nASCII(name, false);
/* 412 */       long nameEncoded = stack.getPointerAddress();
/* 413 */       JNI.callPPPV(nameEncodedLength, nameEncoded, string.remaining(), stringlen, MemoryUtil.memAddress(string), __functionAddress);
/*     */     } finally {
/* 415 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetNamedStringivARB(@NativeType("GLchar const *") ByteBuffer name, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 421 */     long __functionAddress = (GL.getICD()).glGetNamedStringivARB;
/* 422 */     if (Checks.CHECKS) {
/* 423 */       Checks.check(__functionAddress);
/* 424 */       Checks.check(params, 1);
/*     */     } 
/* 426 */     JNI.callPPV(name.remaining(), MemoryUtil.memAddress(name), pname, params, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetNamedStringivARB(@NativeType("GLchar const *") CharSequence name, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 431 */     long __functionAddress = (GL.getICD()).glGetNamedStringivARB;
/* 432 */     if (Checks.CHECKS) {
/* 433 */       Checks.check(__functionAddress);
/* 434 */       Checks.check(params, 1);
/*     */     } 
/* 436 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 438 */       int nameEncodedLength = stack.nASCII(name, false);
/* 439 */       long nameEncoded = stack.getPointerAddress();
/* 440 */       JNI.callPPV(nameEncodedLength, nameEncoded, pname, params, __functionAddress);
/*     */     } finally {
/* 442 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static native void nglNamedStringARB(int paramInt1, int paramInt2, long paramLong1, int paramInt3, long paramLong2);
/*     */   
/*     */   public static native void nglDeleteNamedStringARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglCompileShaderIncludeARB(int paramInt1, int paramInt2, long paramLong1, long paramLong2);
/*     */   
/*     */   public static native boolean nglIsNamedStringARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglGetNamedStringARB(int paramInt1, long paramLong1, int paramInt2, long paramLong2, long paramLong3);
/*     */   
/*     */   public static native void nglGetNamedStringivARB(int paramInt1, long paramLong1, int paramInt2, long paramLong2);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBShadingLanguageInclude.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */