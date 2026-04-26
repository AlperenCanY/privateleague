/*     */ package org.lwjgl.opengl;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.DoubleBuffer;
/*     */ import java.nio.FloatBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.system.APIUtil;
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
/*     */ public class ARBVertexBufferObject
/*     */ {
/*     */   public static final int GL_ARRAY_BUFFER_ARB = 34962;
/*     */   public static final int GL_ELEMENT_ARRAY_BUFFER_ARB = 34963;
/*     */   public static final int GL_ARRAY_BUFFER_BINDING_ARB = 34964;
/*     */   public static final int GL_ELEMENT_ARRAY_BUFFER_BINDING_ARB = 34965;
/*     */   public static final int GL_VERTEX_ARRAY_BUFFER_BINDING_ARB = 34966;
/*     */   public static final int GL_NORMAL_ARRAY_BUFFER_BINDING_ARB = 34967;
/*     */   public static final int GL_COLOR_ARRAY_BUFFER_BINDING_ARB = 34968;
/*     */   public static final int GL_INDEX_ARRAY_BUFFER_BINDING_ARB = 34969;
/*     */   public static final int GL_TEXTURE_COORD_ARRAY_BUFFER_BINDING_ARB = 34970;
/*     */   public static final int GL_EDGE_FLAG_ARRAY_BUFFER_BINDING_ARB = 34971;
/*     */   public static final int GL_SECONDARY_COLOR_ARRAY_BUFFER_BINDING_ARB = 34972;
/*     */   public static final int GL_FOG_COORDINATE_ARRAY_BUFFER_BINDING_ARB = 34973;
/*     */   public static final int GL_WEIGHT_ARRAY_BUFFER_BINDING_ARB = 34974;
/*     */   public static final int GL_VERTEX_ATTRIB_ARRAY_BUFFER_BINDING_ARB = 34975;
/*     */   public static final int GL_STREAM_DRAW_ARB = 35040;
/*     */   public static final int GL_STREAM_READ_ARB = 35041;
/*     */   public static final int GL_STREAM_COPY_ARB = 35042;
/*     */   public static final int GL_STATIC_DRAW_ARB = 35044;
/*     */   public static final int GL_STATIC_READ_ARB = 35045;
/*     */   public static final int GL_STATIC_COPY_ARB = 35046;
/*     */   public static final int GL_DYNAMIC_DRAW_ARB = 35048;
/*     */   public static final int GL_DYNAMIC_READ_ARB = 35049;
/*     */   public static final int GL_DYNAMIC_COPY_ARB = 35050;
/*     */   public static final int GL_READ_ONLY_ARB = 35000;
/*     */   public static final int GL_WRITE_ONLY_ARB = 35001;
/*     */   public static final int GL_READ_WRITE_ARB = 35002;
/*     */   public static final int GL_BUFFER_SIZE_ARB = 34660;
/*     */   public static final int GL_BUFFER_USAGE_ARB = 34661;
/*     */   public static final int GL_BUFFER_ACCESS_ARB = 35003;
/*     */   public static final int GL_BUFFER_MAPPED_ARB = 35004;
/*     */   public static final int GL_BUFFER_MAP_POINTER_ARB = 35005;
/*     */   
/*     */   static {
/* 114 */     GL.initialize();
/*     */   }
/*     */   protected ARBVertexBufferObject() {
/* 117 */     throw new UnsupportedOperationException();
/*     */   }
/*     */   
/*     */   static boolean isAvailable(GLCapabilities caps) {
/* 121 */     return Checks.checkFunctions(new long[] { caps.glBindBufferARB, caps.glDeleteBuffersARB, caps.glGenBuffersARB, caps.glIsBufferARB, caps.glBufferDataARB, caps.glBufferSubDataARB, caps.glGetBufferSubDataARB, caps.glMapBufferARB, caps.glUnmapBufferARB, caps.glGetBufferParameterivARB, caps.glGetBufferPointervARB });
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
/*     */   public static void glDeleteBuffersARB(@NativeType("GLuint const *") IntBuffer buffers) {
/* 152 */     nglDeleteBuffersARB(buffers.remaining(), MemoryUtil.memAddress(buffers));
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteBuffersARB(@NativeType("GLuint const *") int buffer) {
/* 157 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 159 */       IntBuffer buffers = stack.ints(buffer);
/* 160 */       nglDeleteBuffersARB(1, MemoryUtil.memAddress(buffers));
/*     */     } finally {
/* 162 */       stack.setPointer(stackPointer);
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
/*     */   public static void glGenBuffersARB(@NativeType("GLuint *") IntBuffer buffers) {
/* 181 */     nglGenBuffersARB(buffers.remaining(), MemoryUtil.memAddress(buffers));
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGenBuffersARB() {
/* 187 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 189 */       IntBuffer buffers = stack.callocInt(1);
/* 190 */       nglGenBuffersARB(1, MemoryUtil.memAddress(buffers));
/* 191 */       return buffers.get(0);
/*     */     } finally {
/* 193 */       stack.setPointer(stackPointer);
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
/*     */   public static void glBufferDataARB(@NativeType("GLenum") int target, @NativeType("GLsizeiptrARB") long size, @NativeType("GLenum") int usage) {
/* 243 */     nglBufferDataARB(target, size, 0L, usage);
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
/*     */   public static void glBufferDataARB(@NativeType("GLenum") int target, @NativeType("void const *") ByteBuffer data, @NativeType("GLenum") int usage) {
/* 273 */     nglBufferDataARB(target, data.remaining(), MemoryUtil.memAddress(data), usage);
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
/*     */   public static void glBufferDataARB(@NativeType("GLenum") int target, @NativeType("void const *") ShortBuffer data, @NativeType("GLenum") int usage) {
/* 303 */     nglBufferDataARB(target, Integer.toUnsignedLong(data.remaining()) << 1L, MemoryUtil.memAddress(data), usage);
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
/*     */   public static void glBufferDataARB(@NativeType("GLenum") int target, @NativeType("void const *") IntBuffer data, @NativeType("GLenum") int usage) {
/* 333 */     nglBufferDataARB(target, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data), usage);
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
/*     */   public static void glBufferDataARB(@NativeType("GLenum") int target, @NativeType("void const *") FloatBuffer data, @NativeType("GLenum") int usage) {
/* 363 */     nglBufferDataARB(target, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data), usage);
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
/*     */   public static void glBufferDataARB(@NativeType("GLenum") int target, @NativeType("void const *") DoubleBuffer data, @NativeType("GLenum") int usage) {
/* 393 */     nglBufferDataARB(target, Integer.toUnsignedLong(data.remaining()) << 3L, MemoryUtil.memAddress(data), usage);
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
/*     */   public static void glBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void const *") ByteBuffer data) {
/* 413 */     nglBufferSubDataARB(target, offset, data.remaining(), MemoryUtil.memAddress(data));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void const *") ShortBuffer data) {
/* 424 */     nglBufferSubDataARB(target, offset, Integer.toUnsignedLong(data.remaining()) << 1L, MemoryUtil.memAddress(data));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void const *") IntBuffer data) {
/* 435 */     nglBufferSubDataARB(target, offset, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void const *") FloatBuffer data) {
/* 446 */     nglBufferSubDataARB(target, offset, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void const *") DoubleBuffer data) {
/* 457 */     nglBufferSubDataARB(target, offset, Integer.toUnsignedLong(data.remaining()) << 3L, MemoryUtil.memAddress(data));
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
/*     */   public static void glGetBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void *") ByteBuffer data) {
/* 477 */     nglGetBufferSubDataARB(target, offset, data.remaining(), MemoryUtil.memAddress(data));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void *") ShortBuffer data) {
/* 488 */     nglGetBufferSubDataARB(target, offset, Integer.toUnsignedLong(data.remaining()) << 1L, MemoryUtil.memAddress(data));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void *") IntBuffer data) {
/* 499 */     nglGetBufferSubDataARB(target, offset, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void *") FloatBuffer data) {
/* 510 */     nglGetBufferSubDataARB(target, offset, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void glGetBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void *") DoubleBuffer data) {
/* 521 */     nglGetBufferSubDataARB(target, offset, Integer.toUnsignedLong(data.remaining()) << 3L, MemoryUtil.memAddress(data));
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
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer glMapBufferARB(@NativeType("GLenum") int target, @NativeType("GLenum") int access) {
/* 546 */     long __result = nglMapBufferARB(target, access);
/* 547 */     return MemoryUtil.memByteBufferSafe(__result, glGetBufferParameteriARB(target, 34660));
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
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer glMapBufferARB(@NativeType("GLenum") int target, @NativeType("GLenum") int access, @Nullable ByteBuffer old_buffer) {
/* 567 */     long __result = nglMapBufferARB(target, access);
/* 568 */     int length = glGetBufferParameteriARB(target, 34660);
/* 569 */     return APIUtil.apiGetMappedBuffer(old_buffer, __result, length);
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
/*     */   @Nullable
/*     */   @NativeType("void *")
/*     */   public static ByteBuffer glMapBufferARB(@NativeType("GLenum") int target, @NativeType("GLenum") int access, long length, @Nullable ByteBuffer old_buffer) {
/* 589 */     long __result = nglMapBufferARB(target, access);
/* 590 */     return APIUtil.apiGetMappedBuffer(old_buffer, __result, (int)length);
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
/*     */   public static void glGetBufferParameterivARB(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/* 621 */     if (Checks.CHECKS) {
/* 622 */       Checks.check(params, 1);
/*     */     }
/* 624 */     nglGetBufferParameterivARB(target, pname, MemoryUtil.memAddress(params));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static int glGetBufferParameteriARB(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/* 635 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 637 */       IntBuffer params = stack.callocInt(1);
/* 638 */       nglGetBufferParameterivARB(target, pname, MemoryUtil.memAddress(params));
/* 639 */       return params.get(0);
/*     */     } finally {
/* 641 */       stack.setPointer(stackPointer);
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
/*     */   public static void glGetBufferPointervARB(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("void **") PointerBuffer params) {
/* 658 */     if (Checks.CHECKS) {
/* 659 */       Checks.check((CustomBuffer)params, 1);
/*     */     }
/* 661 */     nglGetBufferPointervARB(target, pname, MemoryUtil.memAddress((CustomBuffer)params));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void")
/*     */   public static long glGetBufferPointerARB(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/* 672 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 674 */       PointerBuffer params = stack.callocPointer(1);
/* 675 */       nglGetBufferPointervARB(target, pname, MemoryUtil.memAddress((CustomBuffer)params));
/* 676 */       return params.get(0);
/*     */     } finally {
/* 678 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glDeleteBuffersARB(@NativeType("GLuint const *") int[] buffers) {
/* 684 */     long __functionAddress = (GL.getICD()).glDeleteBuffersARB;
/* 685 */     if (Checks.CHECKS) {
/* 686 */       Checks.check(__functionAddress);
/*     */     }
/* 688 */     JNI.callPV(buffers.length, buffers, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGenBuffersARB(@NativeType("GLuint *") int[] buffers) {
/* 693 */     long __functionAddress = (GL.getICD()).glGenBuffersARB;
/* 694 */     if (Checks.CHECKS) {
/* 695 */       Checks.check(__functionAddress);
/*     */     }
/* 697 */     JNI.callPV(buffers.length, buffers, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glBufferDataARB(@NativeType("GLenum") int target, @NativeType("void const *") short[] data, @NativeType("GLenum") int usage) {
/* 702 */     long __functionAddress = (GL.getICD()).glBufferDataARB;
/* 703 */     if (Checks.CHECKS) {
/* 704 */       Checks.check(__functionAddress);
/*     */     }
/* 706 */     JNI.callPPV(target, Integer.toUnsignedLong(data.length) << 1L, data, usage, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glBufferDataARB(@NativeType("GLenum") int target, @NativeType("void const *") int[] data, @NativeType("GLenum") int usage) {
/* 711 */     long __functionAddress = (GL.getICD()).glBufferDataARB;
/* 712 */     if (Checks.CHECKS) {
/* 713 */       Checks.check(__functionAddress);
/*     */     }
/* 715 */     JNI.callPPV(target, Integer.toUnsignedLong(data.length) << 2L, data, usage, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glBufferDataARB(@NativeType("GLenum") int target, @NativeType("void const *") float[] data, @NativeType("GLenum") int usage) {
/* 720 */     long __functionAddress = (GL.getICD()).glBufferDataARB;
/* 721 */     if (Checks.CHECKS) {
/* 722 */       Checks.check(__functionAddress);
/*     */     }
/* 724 */     JNI.callPPV(target, Integer.toUnsignedLong(data.length) << 2L, data, usage, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glBufferDataARB(@NativeType("GLenum") int target, @NativeType("void const *") double[] data, @NativeType("GLenum") int usage) {
/* 729 */     long __functionAddress = (GL.getICD()).glBufferDataARB;
/* 730 */     if (Checks.CHECKS) {
/* 731 */       Checks.check(__functionAddress);
/*     */     }
/* 733 */     JNI.callPPV(target, Integer.toUnsignedLong(data.length) << 3L, data, usage, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void const *") short[] data) {
/* 738 */     long __functionAddress = (GL.getICD()).glBufferSubDataARB;
/* 739 */     if (Checks.CHECKS) {
/* 740 */       Checks.check(__functionAddress);
/*     */     }
/* 742 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 1L, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void const *") int[] data) {
/* 747 */     long __functionAddress = (GL.getICD()).glBufferSubDataARB;
/* 748 */     if (Checks.CHECKS) {
/* 749 */       Checks.check(__functionAddress);
/*     */     }
/* 751 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 2L, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void const *") float[] data) {
/* 756 */     long __functionAddress = (GL.getICD()).glBufferSubDataARB;
/* 757 */     if (Checks.CHECKS) {
/* 758 */       Checks.check(__functionAddress);
/*     */     }
/* 760 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 2L, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void const *") double[] data) {
/* 765 */     long __functionAddress = (GL.getICD()).glBufferSubDataARB;
/* 766 */     if (Checks.CHECKS) {
/* 767 */       Checks.check(__functionAddress);
/*     */     }
/* 769 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 3L, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void *") short[] data) {
/* 774 */     long __functionAddress = (GL.getICD()).glGetBufferSubDataARB;
/* 775 */     if (Checks.CHECKS) {
/* 776 */       Checks.check(__functionAddress);
/*     */     }
/* 778 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 1L, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void *") int[] data) {
/* 783 */     long __functionAddress = (GL.getICD()).glGetBufferSubDataARB;
/* 784 */     if (Checks.CHECKS) {
/* 785 */       Checks.check(__functionAddress);
/*     */     }
/* 787 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 2L, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void *") float[] data) {
/* 792 */     long __functionAddress = (GL.getICD()).glGetBufferSubDataARB;
/* 793 */     if (Checks.CHECKS) {
/* 794 */       Checks.check(__functionAddress);
/*     */     }
/* 796 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 2L, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetBufferSubDataARB(@NativeType("GLenum") int target, @NativeType("GLintptrARB") long offset, @NativeType("void *") double[] data) {
/* 801 */     long __functionAddress = (GL.getICD()).glGetBufferSubDataARB;
/* 802 */     if (Checks.CHECKS) {
/* 803 */       Checks.check(__functionAddress);
/*     */     }
/* 805 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 3L, data, __functionAddress);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void glGetBufferParameterivARB(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 810 */     long __functionAddress = (GL.getICD()).glGetBufferParameterivARB;
/* 811 */     if (Checks.CHECKS) {
/* 812 */       Checks.check(__functionAddress);
/* 813 */       Checks.check(params, 1);
/*     */     } 
/* 815 */     JNI.callPV(target, pname, params, __functionAddress);
/*     */   }
/*     */   
/*     */   public static native void glBindBufferARB(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*     */   
/*     */   public static native void nglDeleteBuffersARB(int paramInt, long paramLong);
/*     */   
/*     */   public static native void nglGenBuffersARB(int paramInt, long paramLong);
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glIsBufferARB(@NativeType("GLuint") int paramInt);
/*     */   
/*     */   public static native void nglBufferDataARB(int paramInt1, long paramLong1, long paramLong2, int paramInt2);
/*     */   
/*     */   public static native void nglBufferSubDataARB(int paramInt, long paramLong1, long paramLong2, long paramLong3);
/*     */   
/*     */   public static native void nglGetBufferSubDataARB(int paramInt, long paramLong1, long paramLong2, long paramLong3);
/*     */   
/*     */   public static native long nglMapBufferARB(int paramInt1, int paramInt2);
/*     */   
/*     */   @NativeType("GLboolean")
/*     */   public static native boolean glUnmapBufferARB(@NativeType("GLenum") int paramInt);
/*     */   
/*     */   public static native void nglGetBufferParameterivARB(int paramInt1, int paramInt2, long paramLong);
/*     */   
/*     */   public static native void nglGetBufferPointervARB(int paramInt1, int paramInt2, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBVertexBufferObject.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */