/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.LongBuffer;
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
/*     */ public class NVCommandList
/*     */ {
/*     */   public static final int GL_TERMINATE_SEQUENCE_COMMAND_NV = 0;
/*     */   public static final int GL_NOP_COMMAND_NV = 1;
/*     */   public static final int GL_DRAW_ELEMENTS_COMMAND_NV = 2;
/*     */   public static final int GL_DRAW_ARRAYS_COMMAND_NV = 3;
/*     */   public static final int GL_DRAW_ELEMENTS_STRIP_COMMAND_NV = 4;
/*     */   public static final int GL_DRAW_ARRAYS_STRIP_COMMAND_NV = 5;
/*     */   public static final int GL_DRAW_ELEMENTS_INSTANCED_COMMAND_NV = 6;
/*     */   public static final int GL_DRAW_ARRAYS_INSTANCED_COMMAND_NV = 7;
/*     */   public static final int GL_ELEMENT_ADDRESS_COMMAND_NV = 8;
/*     */   public static final int GL_ATTRIBUTE_ADDRESS_COMMAND_NV = 9;
/*     */   public static final int GL_UNIFORM_ADDRESS_COMMAND_NV = 10;
/*     */   public static final int GL_BLEND_COLOR_COMMAND_NV = 11;
/*     */   public static final int GL_STENCIL_REF_COMMAND_NV = 12;
/*     */   public static final int GL_LINE_WIDTH_COMMAND_NV = 13;
/*     */   public static final int GL_POLYGON_OFFSET_COMMAND_NV = 14;
/*     */   public static final int GL_ALPHA_REF_COMMAND_NV = 15;
/*     */   public static final int GL_VIEWPORT_COMMAND_NV = 16;
/*     */   public static final int GL_SCISSOR_COMMAND_NV = 17;
/*     */   public static final int GL_FRONT_FACE_COMMAND_NV = 18;
/*     */   
/*     */   static {
/* 181 */     GL.initialize();
/*     */   }
/*     */   protected NVCommandList() {
/* 184 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/* 188 */     return Checks.checkFunctions(new long[] { caps.glCreateStatesNV, caps.glDeleteStatesNV, caps.glIsStateNV, caps.glStateCaptureNV, caps.glGetCommandHeaderNV, caps.glGetStageIndexNV, caps.glDrawCommandsNV, caps.glDrawCommandsAddressNV, caps.glDrawCommandsStatesNV, caps.glDrawCommandsStatesAddressNV, caps.glCreateCommandListsNV, caps.glDeleteCommandListsNV, caps.glIsCommandListNV, caps.glListDrawCommandsStatesClientNV, caps.glCommandListSegmentsNV, caps.glCompileCommandListNV, caps.glCallCommandListNV });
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
/*     */   public static void glCreateStatesNV(@NativeType("GLuint *") IntBuffer states) {
/* 211 */     nglCreateStatesNV(states.remaining(), MemoryUtil.memAddress(states));
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glCreateStatesNV() {
/* 217 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 219 */       IntBuffer states = stack.callocInt(1);
/* 220 */       nglCreateStatesNV(1, MemoryUtil.memAddress(states));
/* 221 */       return states.get(0);
/*     */     } finally {
/* 223 */       stack.setPointer(stackPointer);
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
/*     */   public static void glDeleteStatesNV(@NativeType("GLuint const *") IntBuffer states) {
/* 243 */     nglDeleteStatesNV(states.remaining(), MemoryUtil.memAddress(states));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDeleteStatesNV(@NativeType("GLuint const *") int state) {
/* 251 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 253 */       IntBuffer states = stack.ints(state);
/* 254 */       nglDeleteStatesNV(1, MemoryUtil.memAddress(states));
/*     */     } finally {
/* 256 */       stack.setPointer(stackPointer);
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
/*     */   public static void glDrawCommandsNV(@NativeType("GLenum") int primitiveMode, @NativeType("GLuint") int buffer, @NativeType("GLintptr const *") PointerBuffer indirects, @NativeType("GLsizei const *") IntBuffer sizes) {
/* 339 */     if (Checks.CHECKS) {
/* 340 */       Checks.check(sizes, indirects.remaining());
/*     */     }
/* 342 */     nglDrawCommandsNV(primitiveMode, buffer, MemoryUtil.memAddress((CustomBuffer)indirects), MemoryUtil.memAddress(sizes), indirects.remaining());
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
/*     */   public static void glDrawCommandsAddressNV(@NativeType("GLenum") int primitiveMode, @NativeType("GLuint64 const *") LongBuffer indirects, @NativeType("GLsizei const *") IntBuffer sizes) {
/* 363 */     if (Checks.CHECKS) {
/* 364 */       Checks.check(sizes, indirects.remaining());
/*     */     }
/* 366 */     nglDrawCommandsAddressNV(primitiveMode, MemoryUtil.memAddress(indirects), MemoryUtil.memAddress(sizes), indirects.remaining());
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
/*     */   public static void glDrawCommandsStatesNV(@NativeType("GLuint") int buffer, @NativeType("GLintptr const *") PointerBuffer indirects, @NativeType("GLsizei const *") IntBuffer sizes, @NativeType("GLuint const *") IntBuffer states, @NativeType("GLuint const *") IntBuffer fbos) {
/* 391 */     if (Checks.CHECKS) {
/* 392 */       Checks.check(sizes, indirects.remaining());
/* 393 */       Checks.check(states, indirects.remaining());
/* 394 */       Checks.check(fbos, indirects.remaining());
/*     */     } 
/* 396 */     nglDrawCommandsStatesNV(buffer, MemoryUtil.memAddress((CustomBuffer)indirects), MemoryUtil.memAddress(sizes), MemoryUtil.memAddress(states), MemoryUtil.memAddress(fbos), indirects.remaining());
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
/*     */   public static void glDrawCommandsStatesAddressNV(@NativeType("GLuint64 const *") LongBuffer indirects, @NativeType("GLsizei const *") IntBuffer sizes, @NativeType("GLuint const *") IntBuffer states, @NativeType("GLuint const *") IntBuffer fbos) {
/* 420 */     if (Checks.CHECKS) {
/* 421 */       Checks.check(sizes, indirects.remaining());
/* 422 */       Checks.check(states, indirects.remaining());
/* 423 */       Checks.check(fbos, indirects.remaining());
/*     */     } 
/* 425 */     nglDrawCommandsStatesAddressNV(MemoryUtil.memAddress(indirects), MemoryUtil.memAddress(sizes), MemoryUtil.memAddress(states), MemoryUtil.memAddress(fbos), indirects.remaining());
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
/*     */   public static void glCreateCommandListsNV(@NativeType("GLuint *") IntBuffer lists) {
/* 443 */     nglCreateCommandListsNV(lists.remaining(), MemoryUtil.memAddress(lists));
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glCreateCommandListsNV() {
/* 449 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 451 */       IntBuffer lists = stack.callocInt(1);
/* 452 */       nglCreateCommandListsNV(1, MemoryUtil.memAddress(lists));
/* 453 */       return lists.get(0);
/*     */     } finally {
/* 455 */       stack.setPointer(stackPointer);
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
/*     */   public static void glDeleteCommandListsNV(@NativeType("GLuint const *") IntBuffer lists) {
/* 475 */     nglDeleteCommandListsNV(lists.remaining(), MemoryUtil.memAddress(lists));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glDeleteCommandListsNV(@NativeType("GLuint const *") int list) {
/* 483 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 485 */       IntBuffer lists = stack.ints(list);
/* 486 */       nglDeleteCommandListsNV(1, MemoryUtil.memAddress(lists));
/*     */     } finally {
/* 488 */       stack.setPointer(stackPointer);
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
/*     */   public static void glListDrawCommandsStatesClientNV(@NativeType("GLuint") int list, @NativeType("GLuint") int segment, @NativeType("void const **") PointerBuffer indirects, @NativeType("size_t const *") PointerBuffer sizes, @NativeType("GLuint const *") IntBuffer states, @NativeType("GLuint const *") IntBuffer fbos) {
/* 536 */     if (Checks.CHECKS) {
/* 537 */       Checks.check((CustomBuffer)sizes, indirects.remaining());
/* 538 */       Checks.check(states, indirects.remaining());
/* 539 */       Checks.check(fbos, indirects.remaining());
/*     */     } 
/* 541 */     nglListDrawCommandsStatesClientNV(list, segment, MemoryUtil.memAddress((CustomBuffer)indirects), MemoryUtil.memAddress((CustomBuffer)sizes), MemoryUtil.memAddress(states), MemoryUtil.memAddress(fbos), indirects.remaining());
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
/*     */   public static void glCreateStatesNV(@NativeType("GLuint *") int[] states) {
/* 578 */     long __functionAddress = (GL.getICD()).glCreateStatesNV;
/* 579 */     if (Checks.CHECKS) {
/* 580 */       Checks.check(__functionAddress);
/*     */     }
/* 582 */     JNI.callPV(states.length, states, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteStatesNV(@NativeType("GLuint const *") int[] states) {
/* 587 */     long __functionAddress = (GL.getICD()).glDeleteStatesNV;
/* 588 */     if (Checks.CHECKS) {
/* 589 */       Checks.check(__functionAddress);
/*     */     }
/* 591 */     JNI.callPV(states.length, states, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDrawCommandsNV(@NativeType("GLenum") int primitiveMode, @NativeType("GLuint") int buffer, @NativeType("GLintptr const *") PointerBuffer indirects, @NativeType("GLsizei const *") int[] sizes) {
/* 596 */     long __functionAddress = (GL.getICD()).glDrawCommandsNV;
/* 597 */     if (Checks.CHECKS) {
/* 598 */       Checks.check(__functionAddress);
/* 599 */       Checks.check(sizes, indirects.remaining());
/*     */     } 
/* 601 */     JNI.callPPV(primitiveMode, buffer, MemoryUtil.memAddress((CustomBuffer)indirects), sizes, indirects.remaining(), __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDrawCommandsAddressNV(@NativeType("GLenum") int primitiveMode, @NativeType("GLuint64 const *") long[] indirects, @NativeType("GLsizei const *") int[] sizes) {
/* 606 */     long __functionAddress = (GL.getICD()).glDrawCommandsAddressNV;
/* 607 */     if (Checks.CHECKS) {
/* 608 */       Checks.check(__functionAddress);
/* 609 */       Checks.check(sizes, indirects.length);
/*     */     } 
/* 611 */     JNI.callPPV(primitiveMode, indirects, sizes, indirects.length, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDrawCommandsStatesNV(@NativeType("GLuint") int buffer, @NativeType("GLintptr const *") PointerBuffer indirects, @NativeType("GLsizei const *") int[] sizes, @NativeType("GLuint const *") int[] states, @NativeType("GLuint const *") int[] fbos) {
/* 616 */     long __functionAddress = (GL.getICD()).glDrawCommandsStatesNV;
/* 617 */     if (Checks.CHECKS) {
/* 618 */       Checks.check(__functionAddress);
/* 619 */       Checks.check(sizes, indirects.remaining());
/* 620 */       Checks.check(states, indirects.remaining());
/* 621 */       Checks.check(fbos, indirects.remaining());
/*     */     } 
/* 623 */     JNI.callPPPPV(buffer, MemoryUtil.memAddress((CustomBuffer)indirects), sizes, states, fbos, indirects.remaining(), __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDrawCommandsStatesAddressNV(@NativeType("GLuint64 const *") long[] indirects, @NativeType("GLsizei const *") int[] sizes, @NativeType("GLuint const *") int[] states, @NativeType("GLuint const *") int[] fbos) {
/* 628 */     long __functionAddress = (GL.getICD()).glDrawCommandsStatesAddressNV;
/* 629 */     if (Checks.CHECKS) {
/* 630 */       Checks.check(__functionAddress);
/* 631 */       Checks.check(sizes, indirects.length);
/* 632 */       Checks.check(states, indirects.length);
/* 633 */       Checks.check(fbos, indirects.length);
/*     */     } 
/* 635 */     JNI.callPPPPV(indirects, sizes, states, fbos, indirects.length, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glCreateCommandListsNV(@NativeType("GLuint *") int[] lists) {
/* 640 */     long __functionAddress = (GL.getICD()).glCreateCommandListsNV;
/* 641 */     if (Checks.CHECKS) {
/* 642 */       Checks.check(__functionAddress);
/*     */     }
/* 644 */     JNI.callPV(lists.length, lists, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteCommandListsNV(@NativeType("GLuint const *") int[] lists) {
/* 649 */     long __functionAddress = (GL.getICD()).glDeleteCommandListsNV;
/* 650 */     if (Checks.CHECKS) {
/* 651 */       Checks.check(__functionAddress);
/*     */     }
/* 653 */     JNI.callPV(lists.length, lists, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glListDrawCommandsStatesClientNV(@NativeType("GLuint") int list, @NativeType("GLuint") int segment, @NativeType("void const **") PointerBuffer indirects, @NativeType("size_t const *") PointerBuffer sizes, @NativeType("GLuint const *") int[] states, @NativeType("GLuint const *") int[] fbos) {
/* 658 */     long __functionAddress = (GL.getICD()).glListDrawCommandsStatesClientNV;
/* 659 */     if (Checks.CHECKS) {
/* 660 */       Checks.check(__functionAddress);
/* 661 */       Checks.check((CustomBuffer)sizes, indirects.remaining());
/* 662 */       Checks.check(states, indirects.remaining());
/* 663 */       Checks.check(fbos, indirects.remaining());
/*     */     } 
/* 665 */     JNI.callPPPPV(list, segment, MemoryUtil.memAddress((CustomBuffer)indirects), MemoryUtil.memAddress((CustomBuffer)sizes), states, fbos, indirects.remaining(), __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void nglCreateStatesNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglDeleteStatesNV(int paramInt, long paramLong);
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glIsStateNV(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void glStateCaptureNV(@NativeType("GLuint") int paramInt1, @NativeType("GLenum") int paramInt2);
/*     */   
/*     */   @NativeType("GLuint")
/*     */   public static native int glGetCommandHeaderNV(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*     */   
/*     */   @NativeType("GLushort")
/*     */   public static native short glGetStageIndexNV(@NativeType("GLenum") int paramInt);
/*     */   
/*     */   public static native void nglDrawCommandsNV(int paramInt1, int paramInt2, long paramLong1, long paramLong2, int paramInt3);
/*     */   
/*     */   public static native void nglDrawCommandsAddressNV(int paramInt1, long paramLong1, long paramLong2, int paramInt2);
/*     */   
/*     */   public static native void nglDrawCommandsStatesNV(int paramInt1, long paramLong1, long paramLong2, long paramLong3, long paramLong4, int paramInt2);
/*     */   
/*     */   public static native void nglDrawCommandsStatesAddressNV(long paramLong1, long paramLong2, long paramLong3, long paramLong4, int paramInt);
/*     */   
/*     */   public static native void nglCreateCommandListsNV(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglDeleteCommandListsNV(int paramInt, long paramLong);
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glIsCommandListNV(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void nglListDrawCommandsStatesClientNV(int paramInt1, int paramInt2, long paramLong1, long paramLong2, long paramLong3, long paramLong4, int paramInt3);
/*     */   
/*     */   public static native void glCommandListSegmentsNV(@NativeType("GLuint") int paramInt1, @NativeType("GLuint") int paramInt2);
/*     */   
/*     */   public static native void glCompileCommandListNV(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void glCallCommandListNV(@NativeType("GLuint") int paramInt);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\NVCommandList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */