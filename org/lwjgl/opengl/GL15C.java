/*      */ package org.lwjgl.opengl;
/*      */ 
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.DoubleBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.nio.LongBuffer;
/*      */ import java.nio.ShortBuffer;
/*      */ import javax.annotation.Nullable;
/*      */ import org.lwjgl.PointerBuffer;
/*      */ import org.lwjgl.system.APIUtil;
/*      */ import org.lwjgl.system.Checks;
/*      */ import org.lwjgl.system.CustomBuffer;
/*      */ import org.lwjgl.system.JNI;
/*      */ import org.lwjgl.system.MemoryStack;
/*      */ import org.lwjgl.system.MemoryUtil;
/*      */ import org.lwjgl.system.NativeType;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class GL15C
/*      */   extends GL14C
/*      */ {
/*      */   public static final int GL_SRC1_ALPHA = 34185;
/*      */   public static final int GL_ARRAY_BUFFER = 34962;
/*      */   public static final int GL_ELEMENT_ARRAY_BUFFER = 34963;
/*      */   public static final int GL_ARRAY_BUFFER_BINDING = 34964;
/*      */   public static final int GL_ELEMENT_ARRAY_BUFFER_BINDING = 34965;
/*      */   public static final int GL_VERTEX_ATTRIB_ARRAY_BUFFER_BINDING = 34975;
/*      */   public static final int GL_STREAM_DRAW = 35040;
/*      */   public static final int GL_STREAM_READ = 35041;
/*      */   public static final int GL_STREAM_COPY = 35042;
/*      */   public static final int GL_STATIC_DRAW = 35044;
/*      */   public static final int GL_STATIC_READ = 35045;
/*      */   public static final int GL_STATIC_COPY = 35046;
/*      */   public static final int GL_DYNAMIC_DRAW = 35048;
/*      */   public static final int GL_DYNAMIC_READ = 35049;
/*      */   public static final int GL_DYNAMIC_COPY = 35050;
/*      */   public static final int GL_READ_ONLY = 35000;
/*      */   public static final int GL_WRITE_ONLY = 35001;
/*      */   public static final int GL_READ_WRITE = 35002;
/*      */   public static final int GL_BUFFER_SIZE = 34660;
/*      */   public static final int GL_BUFFER_USAGE = 34661;
/*      */   public static final int GL_BUFFER_ACCESS = 35003;
/*      */   public static final int GL_BUFFER_MAPPED = 35004;
/*      */   public static final int GL_BUFFER_MAP_POINTER = 35005;
/*      */   public static final int GL_SAMPLES_PASSED = 35092;
/*      */   public static final int GL_QUERY_COUNTER_BITS = 34916;
/*      */   public static final int GL_CURRENT_QUERY = 34917;
/*      */   public static final int GL_QUERY_RESULT = 34918;
/*      */   public static final int GL_QUERY_RESULT_AVAILABLE = 34919;
/*      */   
/*      */   static {
/*   95 */     GL.initialize();
/*      */   }
/*      */   protected GL15C() {
/*   98 */     throw new UnsupportedOperationException();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteBuffers(@NativeType("GLuint const *") IntBuffer buffers) {
/*  130 */     nglDeleteBuffers(buffers.remaining(), MemoryUtil.memAddress(buffers));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteBuffers(@NativeType("GLuint const *") int buffer) {
/*  139 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  141 */       IntBuffer buffers = stack.ints(buffer);
/*  142 */       nglDeleteBuffers(1, MemoryUtil.memAddress(buffers));
/*      */     } finally {
/*  144 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGenBuffers(@NativeType("GLuint *") IntBuffer buffers) {
/*  165 */     nglGenBuffers(buffers.remaining(), MemoryUtil.memAddress(buffers));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGenBuffers() {
/*  175 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  177 */       IntBuffer buffers = stack.callocInt(1);
/*  178 */       nglGenBuffers(1, MemoryUtil.memAddress(buffers));
/*  179 */       return buffers.get(0);
/*      */     } finally {
/*  181 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferData(@NativeType("GLenum") int target, @NativeType("GLsizeiptr") long size, @NativeType("GLenum") int usage) {
/*  235 */     nglBufferData(target, size, 0L, usage);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") ByteBuffer data, @NativeType("GLenum") int usage) {
/*  267 */     nglBufferData(target, data.remaining(), MemoryUtil.memAddress(data), usage);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") ShortBuffer data, @NativeType("GLenum") int usage) {
/*  299 */     nglBufferData(target, Integer.toUnsignedLong(data.remaining()) << 1L, MemoryUtil.memAddress(data), usage);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") IntBuffer data, @NativeType("GLenum") int usage) {
/*  331 */     nglBufferData(target, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data), usage);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") LongBuffer data, @NativeType("GLenum") int usage) {
/*  363 */     nglBufferData(target, Integer.toUnsignedLong(data.remaining()) << 3L, MemoryUtil.memAddress(data), usage);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") FloatBuffer data, @NativeType("GLenum") int usage) {
/*  395 */     nglBufferData(target, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data), usage);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") DoubleBuffer data, @NativeType("GLenum") int usage) {
/*  427 */     nglBufferData(target, Integer.toUnsignedLong(data.remaining()) << 3L, MemoryUtil.memAddress(data), usage);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") ByteBuffer data) {
/*  449 */     nglBufferSubData(target, offset, data.remaining(), MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") ShortBuffer data) {
/*  462 */     nglBufferSubData(target, offset, Integer.toUnsignedLong(data.remaining()) << 1L, MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") IntBuffer data) {
/*  475 */     nglBufferSubData(target, offset, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") LongBuffer data) {
/*  488 */     nglBufferSubData(target, offset, Integer.toUnsignedLong(data.remaining()) << 3L, MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") FloatBuffer data) {
/*  501 */     nglBufferSubData(target, offset, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") DoubleBuffer data) {
/*  514 */     nglBufferSubData(target, offset, Integer.toUnsignedLong(data.remaining()) << 3L, MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void *") ByteBuffer data) {
/*  536 */     nglGetBufferSubData(target, offset, data.remaining(), MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void *") ShortBuffer data) {
/*  549 */     nglGetBufferSubData(target, offset, Integer.toUnsignedLong(data.remaining()) << 1L, MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void *") IntBuffer data) {
/*  562 */     nglGetBufferSubData(target, offset, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void *") LongBuffer data) {
/*  575 */     nglGetBufferSubData(target, offset, Integer.toUnsignedLong(data.remaining()) << 3L, MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void *") FloatBuffer data) {
/*  588 */     nglGetBufferSubData(target, offset, Integer.toUnsignedLong(data.remaining()) << 2L, MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void *") DoubleBuffer data) {
/*  601 */     nglGetBufferSubData(target, offset, Integer.toUnsignedLong(data.remaining()) << 3L, MemoryUtil.memAddress(data));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("void *")
/*      */   public static ByteBuffer glMapBuffer(@NativeType("GLenum") int target, @NativeType("GLenum") int access) {
/*  628 */     long __result = nglMapBuffer(target, access);
/*  629 */     return MemoryUtil.memByteBufferSafe(__result, glGetBufferParameteri(target, 34660));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("void *")
/*      */   public static ByteBuffer glMapBuffer(@NativeType("GLenum") int target, @NativeType("GLenum") int access, @Nullable ByteBuffer old_buffer) {
/*  651 */     long __result = nglMapBuffer(target, access);
/*  652 */     int length = glGetBufferParameteri(target, 34660);
/*  653 */     return APIUtil.apiGetMappedBuffer(old_buffer, __result, length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @NativeType("void *")
/*      */   public static ByteBuffer glMapBuffer(@NativeType("GLenum") int target, @NativeType("GLenum") int access, long length, @Nullable ByteBuffer old_buffer) {
/*  675 */     long __result = nglMapBuffer(target, access);
/*  676 */     return APIUtil.apiGetMappedBuffer(old_buffer, __result, (int)length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetBufferParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  711 */     if (Checks.CHECKS) {
/*  712 */       Checks.check(params, 1);
/*      */     }
/*  714 */     nglGetBufferParameteriv(target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetBufferParameteri(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/*  727 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  729 */       IntBuffer params = stack.callocInt(1);
/*  730 */       nglGetBufferParameteriv(target, pname, MemoryUtil.memAddress(params));
/*  731 */       return params.get(0);
/*      */     } finally {
/*  733 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetBufferPointerv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("void **") PointerBuffer params) {
/*  752 */     if (Checks.CHECKS) {
/*  753 */       Checks.check((CustomBuffer)params, 1);
/*      */     }
/*  755 */     nglGetBufferPointerv(target, pname, MemoryUtil.memAddress((CustomBuffer)params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static long glGetBufferPointer(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/*  768 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  770 */       PointerBuffer params = stack.callocPointer(1);
/*  771 */       nglGetBufferPointerv(target, pname, MemoryUtil.memAddress((CustomBuffer)params));
/*  772 */       return params.get(0);
/*      */     } finally {
/*  774 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGenQueries(@NativeType("GLuint *") IntBuffer ids) {
/*  795 */     nglGenQueries(ids.remaining(), MemoryUtil.memAddress(ids));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGenQueries() {
/*  805 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  807 */       IntBuffer ids = stack.callocInt(1);
/*  808 */       nglGenQueries(1, MemoryUtil.memAddress(ids));
/*  809 */       return ids.get(0);
/*      */     } finally {
/*  811 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteQueries(@NativeType("GLuint const *") IntBuffer ids) {
/*  832 */     nglDeleteQueries(ids.remaining(), MemoryUtil.memAddress(ids));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteQueries(@NativeType("GLuint const *") int id) {
/*  841 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  843 */       IntBuffer ids = stack.ints(id);
/*  844 */       nglDeleteQueries(1, MemoryUtil.memAddress(ids));
/*      */     } finally {
/*  846 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetQueryiv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  900 */     if (Checks.CHECKS) {
/*  901 */       Checks.check(params, 1);
/*      */     }
/*  903 */     nglGetQueryiv(target, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetQueryi(@NativeType("GLenum") int target, @NativeType("GLenum") int pname) {
/*  916 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  918 */       IntBuffer params = stack.callocInt(1);
/*  919 */       nglGetQueryiv(target, pname, MemoryUtil.memAddress(params));
/*  920 */       return params.get(0);
/*      */     } finally {
/*  922 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetQueryObjectiv(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
/*  941 */     if (Checks.CHECKS) {
/*  942 */       Checks.check(params, 1);
/*      */     }
/*  944 */     nglGetQueryObjectiv(id, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetQueryObjecti(@NativeType("GLuint") int id, @NativeType("GLenum") int pname) {
/*  957 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  959 */       IntBuffer params = stack.callocInt(1);
/*  960 */       nglGetQueryObjectiv(id, pname, MemoryUtil.memAddress(params));
/*  961 */       return params.get(0);
/*      */     } finally {
/*  963 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetQueryObjectuiv(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint *") IntBuffer params) {
/*  982 */     if (Checks.CHECKS) {
/*  983 */       Checks.check(params, 1);
/*      */     }
/*  985 */     nglGetQueryObjectuiv(id, pname, MemoryUtil.memAddress(params));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("void")
/*      */   public static int glGetQueryObjectui(@NativeType("GLuint") int id, @NativeType("GLenum") int pname) {
/*  998 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1000 */       IntBuffer params = stack.callocInt(1);
/* 1001 */       nglGetQueryObjectuiv(id, pname, MemoryUtil.memAddress(params));
/* 1002 */       return params.get(0);
/*      */     } finally {
/* 1004 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteBuffers(@NativeType("GLuint const *") int[] buffers) {
/* 1014 */     long __functionAddress = (GL.getICD()).glDeleteBuffers;
/* 1015 */     if (Checks.CHECKS) {
/* 1016 */       Checks.check(__functionAddress);
/*      */     }
/* 1018 */     JNI.callPV(buffers.length, buffers, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGenBuffers(@NativeType("GLuint *") int[] buffers) {
/* 1027 */     long __functionAddress = (GL.getICD()).glGenBuffers;
/* 1028 */     if (Checks.CHECKS) {
/* 1029 */       Checks.check(__functionAddress);
/*      */     }
/* 1031 */     JNI.callPV(buffers.length, buffers, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") short[] data, @NativeType("GLenum") int usage) {
/* 1040 */     long __functionAddress = (GL.getICD()).glBufferData;
/* 1041 */     if (Checks.CHECKS) {
/* 1042 */       Checks.check(__functionAddress);
/*      */     }
/* 1044 */     JNI.callPPV(target, Integer.toUnsignedLong(data.length) << 1L, data, usage, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") int[] data, @NativeType("GLenum") int usage) {
/* 1053 */     long __functionAddress = (GL.getICD()).glBufferData;
/* 1054 */     if (Checks.CHECKS) {
/* 1055 */       Checks.check(__functionAddress);
/*      */     }
/* 1057 */     JNI.callPPV(target, Integer.toUnsignedLong(data.length) << 2L, data, usage, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") long[] data, @NativeType("GLenum") int usage) {
/* 1066 */     long __functionAddress = (GL.getICD()).glBufferData;
/* 1067 */     if (Checks.CHECKS) {
/* 1068 */       Checks.check(__functionAddress);
/*      */     }
/* 1070 */     JNI.callPPV(target, Integer.toUnsignedLong(data.length) << 3L, data, usage, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") float[] data, @NativeType("GLenum") int usage) {
/* 1079 */     long __functionAddress = (GL.getICD()).glBufferData;
/* 1080 */     if (Checks.CHECKS) {
/* 1081 */       Checks.check(__functionAddress);
/*      */     }
/* 1083 */     JNI.callPPV(target, Integer.toUnsignedLong(data.length) << 2L, data, usage, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferData(@NativeType("GLenum") int target, @NativeType("void const *") double[] data, @NativeType("GLenum") int usage) {
/* 1092 */     long __functionAddress = (GL.getICD()).glBufferData;
/* 1093 */     if (Checks.CHECKS) {
/* 1094 */       Checks.check(__functionAddress);
/*      */     }
/* 1096 */     JNI.callPPV(target, Integer.toUnsignedLong(data.length) << 3L, data, usage, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") short[] data) {
/* 1105 */     long __functionAddress = (GL.getICD()).glBufferSubData;
/* 1106 */     if (Checks.CHECKS) {
/* 1107 */       Checks.check(__functionAddress);
/*      */     }
/* 1109 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 1L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") int[] data) {
/* 1118 */     long __functionAddress = (GL.getICD()).glBufferSubData;
/* 1119 */     if (Checks.CHECKS) {
/* 1120 */       Checks.check(__functionAddress);
/*      */     }
/* 1122 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 2L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") long[] data) {
/* 1131 */     long __functionAddress = (GL.getICD()).glBufferSubData;
/* 1132 */     if (Checks.CHECKS) {
/* 1133 */       Checks.check(__functionAddress);
/*      */     }
/* 1135 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 3L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") float[] data) {
/* 1144 */     long __functionAddress = (GL.getICD()).glBufferSubData;
/* 1145 */     if (Checks.CHECKS) {
/* 1146 */       Checks.check(__functionAddress);
/*      */     }
/* 1148 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 2L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void const *") double[] data) {
/* 1157 */     long __functionAddress = (GL.getICD()).glBufferSubData;
/* 1158 */     if (Checks.CHECKS) {
/* 1159 */       Checks.check(__functionAddress);
/*      */     }
/* 1161 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 3L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void *") short[] data) {
/* 1170 */     long __functionAddress = (GL.getICD()).glGetBufferSubData;
/* 1171 */     if (Checks.CHECKS) {
/* 1172 */       Checks.check(__functionAddress);
/*      */     }
/* 1174 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 1L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void *") int[] data) {
/* 1183 */     long __functionAddress = (GL.getICD()).glGetBufferSubData;
/* 1184 */     if (Checks.CHECKS) {
/* 1185 */       Checks.check(__functionAddress);
/*      */     }
/* 1187 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 2L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void *") long[] data) {
/* 1196 */     long __functionAddress = (GL.getICD()).glGetBufferSubData;
/* 1197 */     if (Checks.CHECKS) {
/* 1198 */       Checks.check(__functionAddress);
/*      */     }
/* 1200 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 3L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void *") float[] data) {
/* 1209 */     long __functionAddress = (GL.getICD()).glGetBufferSubData;
/* 1210 */     if (Checks.CHECKS) {
/* 1211 */       Checks.check(__functionAddress);
/*      */     }
/* 1213 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 2L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetBufferSubData(@NativeType("GLenum") int target, @NativeType("GLintptr") long offset, @NativeType("void *") double[] data) {
/* 1222 */     long __functionAddress = (GL.getICD()).glGetBufferSubData;
/* 1223 */     if (Checks.CHECKS) {
/* 1224 */       Checks.check(__functionAddress);
/*      */     }
/* 1226 */     JNI.callPPPV(target, offset, Integer.toUnsignedLong(data.length) << 3L, data, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetBufferParameteriv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 1235 */     long __functionAddress = (GL.getICD()).glGetBufferParameteriv;
/* 1236 */     if (Checks.CHECKS) {
/* 1237 */       Checks.check(__functionAddress);
/* 1238 */       Checks.check(params, 1);
/*      */     } 
/* 1240 */     JNI.callPV(target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGenQueries(@NativeType("GLuint *") int[] ids) {
/* 1249 */     long __functionAddress = (GL.getICD()).glGenQueries;
/* 1250 */     if (Checks.CHECKS) {
/* 1251 */       Checks.check(__functionAddress);
/*      */     }
/* 1253 */     JNI.callPV(ids.length, ids, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glDeleteQueries(@NativeType("GLuint const *") int[] ids) {
/* 1262 */     long __functionAddress = (GL.getICD()).glDeleteQueries;
/* 1263 */     if (Checks.CHECKS) {
/* 1264 */       Checks.check(__functionAddress);
/*      */     }
/* 1266 */     JNI.callPV(ids.length, ids, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetQueryiv(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 1275 */     long __functionAddress = (GL.getICD()).glGetQueryiv;
/* 1276 */     if (Checks.CHECKS) {
/* 1277 */       Checks.check(__functionAddress);
/* 1278 */       Checks.check(params, 1);
/*      */     } 
/* 1280 */     JNI.callPV(target, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetQueryObjectiv(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
/* 1289 */     long __functionAddress = (GL.getICD()).glGetQueryObjectiv;
/* 1290 */     if (Checks.CHECKS) {
/* 1291 */       Checks.check(__functionAddress);
/* 1292 */       Checks.check(params, 1);
/*      */     } 
/* 1294 */     JNI.callPV(id, pname, params, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void glGetQueryObjectuiv(@NativeType("GLuint") int id, @NativeType("GLenum") int pname, @NativeType("GLuint *") int[] params) {
/* 1303 */     long __functionAddress = (GL.getICD()).glGetQueryObjectuiv;
/* 1304 */     if (Checks.CHECKS) {
/* 1305 */       Checks.check(__functionAddress);
/* 1306 */       Checks.check(params, 1);
/*      */     } 
/* 1308 */     JNI.callPV(id, pname, params, __functionAddress);
/*      */   }
/*      */   
/*      */   public static native void glBindBuffer(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void nglDeleteBuffers(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglGenBuffers(int paramInt, long paramLong);
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static native boolean glIsBuffer(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void nglBufferData(int paramInt1, long paramLong1, long paramLong2, int paramInt2);
/*      */   
/*      */   public static native void nglBufferSubData(int paramInt, long paramLong1, long paramLong2, long paramLong3);
/*      */   
/*      */   public static native void nglGetBufferSubData(int paramInt, long paramLong1, long paramLong2, long paramLong3);
/*      */   
/*      */   public static native long nglMapBuffer(int paramInt1, int paramInt2);
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static native boolean glUnmapBuffer(@NativeType("GLenum") int paramInt);
/*      */   
/*      */   public static native void nglGetBufferParameteriv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetBufferPointerv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGenQueries(int paramInt, long paramLong);
/*      */   
/*      */   public static native void nglDeleteQueries(int paramInt, long paramLong);
/*      */   
/*      */   @NativeType("GLboolean")
/*      */   public static native boolean glIsQuery(@NativeType("GLuint") int paramInt);
/*      */   
/*      */   public static native void glBeginQuery(@NativeType("GLenum") int paramInt1, @NativeType("GLuint") int paramInt2);
/*      */   
/*      */   public static native void glEndQuery(@NativeType("GLenum") int paramInt);
/*      */   
/*      */   public static native void nglGetQueryiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetQueryObjectiv(int paramInt1, int paramInt2, long paramLong);
/*      */   
/*      */   public static native void nglGetQueryObjectuiv(int paramInt1, int paramInt2, long paramLong);
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GL15C.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */