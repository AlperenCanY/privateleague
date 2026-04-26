/*      */ package org.lwjgl.system;
/*      */ 
/*      */ import java.lang.reflect.Field;
/*      */ import java.lang.reflect.Modifier;
/*      */ import java.nio.Buffer;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.ByteOrder;
/*      */ import java.nio.CharBuffer;
/*      */ import java.nio.DoubleBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.nio.LongBuffer;
/*      */ import java.nio.ShortBuffer;
/*      */ import java.nio.charset.Charset;
/*      */ import java.nio.charset.StandardCharsets;
/*      */ import java.util.Objects;
/*      */ import javax.annotation.Nullable;
/*      */ import org.lwjgl.CLongBuffer;
/*      */ import org.lwjgl.PointerBuffer;
/*      */ import org.lwjgl.system.jni.JNINativeInterface;
/*      */ import org.lwjgl.system.libc.LibCString;
/*      */ import sun.misc.Unsafe;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class MemoryUtil
/*      */ {
/*      */   public static final long NULL = 0L;
/*      */   public static final int PAGE_SIZE;
/*      */   public static final int CACHE_LINE_SIZE;
/*   60 */   static final int ARRAY_TLC_SIZE = ((Integer)Configuration.ARRAY_TLC_SIZE.get(Integer.valueOf(8192))).intValue();
/*      */   
/*   62 */   static final ThreadLocal<byte[]> ARRAY_TLC_BYTE = (ThreadLocal)ThreadLocal.withInitial(() -> new byte[ARRAY_TLC_SIZE]);
/*   63 */   static final ThreadLocal<char[]> ARRAY_TLC_CHAR = (ThreadLocal)ThreadLocal.withInitial(() -> new char[ARRAY_TLC_SIZE]);
/*      */   
/*      */   static final Unsafe UNSAFE;
/*      */   
/*   67 */   static final ByteOrder NATIVE_ORDER = ByteOrder.nativeOrder();
/*      */   
/*   69 */   private static final Charset UTF16 = (NATIVE_ORDER == ByteOrder.LITTLE_ENDIAN) ? StandardCharsets.UTF_16LE : StandardCharsets.UTF_16BE; static final Class<? extends ByteBuffer> BUFFER_BYTE; static final Class<? extends ShortBuffer> BUFFER_SHORT; static final Class<? extends CharBuffer> BUFFER_CHAR; static final Class<? extends IntBuffer> BUFFER_INT; static final Class<? extends LongBuffer> BUFFER_LONG; static final Class<? extends FloatBuffer> BUFFER_FLOAT; static final Class<? extends DoubleBuffer> BUFFER_DOUBLE; private static final long MARK; private static final long POSITION; private static final long LIMIT; private static final long CAPACITY; private static final long ADDRESS; private static final long PARENT_BYTE; private static final long PARENT_SHORT; private static final long PARENT_CHAR; private static final long PARENT_INT; private static final long PARENT_LONG; private static final long PARENT_FLOAT; private static final long PARENT_DOUBLE; private static final NativeShift SHIFT; private static final long FILL_PATTERN; private static final int MAGIC_CAPACITY = 219540062; private static final int MAGIC_POSITION = 16435934; static final class LazyInit {
/*      */     static final MemoryUtil.MemoryAllocator ALLOCATOR_IMPL = MemoryManage.getInstance(); static final MemoryUtil.MemoryAllocator ALLOCATOR = ((Boolean)Configuration.DEBUG_MEMORY_ALLOCATOR.get(Boolean.valueOf(false))).booleanValue() ? new MemoryManage.DebugAllocator(ALLOCATOR_IMPL) : ALLOCATOR_IMPL; static { APIUtil.apiLog("MemoryUtil allocator: " + ALLOCATOR.getClass().getSimpleName()); } } public static MemoryAllocator getAllocator() { return getAllocator(false); } public static MemoryAllocator getAllocator(boolean tracked) { return tracked ? LazyInit.ALLOCATOR : LazyInit.ALLOCATOR_IMPL; } public static long nmemAlloc(long size) { return LazyInit.ALLOCATOR.malloc(size); } public static long nmemAllocChecked(long size) { long address = nmemAlloc((size != 0L) ? size : 1L); if (Checks.CHECKS && address == 0L) throw new OutOfMemoryError();  return address; } private static long getAllocationSize(int elements, int elementShift) { return APIUtil.apiCheckAllocation(elements, Integer.toUnsignedLong(elements) << elementShift, Pointer.BITS64 ? Long.MAX_VALUE : 4294967295L); } public static ByteBuffer memAlloc(int size) { return ((ByteBuffer)wrap(BUFFER_BYTE, nmemAllocChecked(size), size)).order(NATIVE_ORDER); } public static ShortBuffer memAllocShort(int size) { return wrap(BUFFER_SHORT, nmemAllocChecked(getAllocationSize(size, 1)), size); } public static IntBuffer memAllocInt(int size) { return wrap(BUFFER_INT, nmemAllocChecked(getAllocationSize(size, 2)), size); }
/*      */   public static FloatBuffer memAllocFloat(int size) { return wrap(BUFFER_FLOAT, nmemAllocChecked(getAllocationSize(size, 2)), size); }
/*      */   public static LongBuffer memAllocLong(int size) { return wrap(BUFFER_LONG, nmemAllocChecked(getAllocationSize(size, 3)), size); }
/*      */   public static CLongBuffer memAllocCLong(int size) { return Pointer.Default.<CLongBuffer>wrap(CLongBuffer.class, nmemAllocChecked(getAllocationSize(size, Pointer.CLONG_SHIFT)), size); }
/*      */   public static DoubleBuffer memAllocDouble(int size) { return wrap(BUFFER_DOUBLE, nmemAllocChecked(getAllocationSize(size, 3)), size); }
/*      */   public static PointerBuffer memAllocPointer(int size) { return Pointer.Default.<PointerBuffer>wrap(PointerBuffer.class, nmemAllocChecked(getAllocationSize(size, Pointer.POINTER_SHIFT)), size); }
/*      */   public static void nmemFree(long ptr) { LazyInit.ALLOCATOR.free(ptr); }
/*      */   public static void memFree(@Nullable Buffer ptr) { if (ptr != null) nmemFree(UNSAFE.getLong(ptr, ADDRESS));  }
/*      */   public static void memFree(@Nullable CustomBuffer ptr) { if (ptr != null) nmemFree(ptr.address);  }
/*      */   public static long nmemCalloc(long num, long size) { return LazyInit.ALLOCATOR.calloc(num, size); }
/*      */   public static long nmemCallocChecked(long num, long size) { if (num == 0L || size == 0L) { num = 1L; size = 1L; }  long address = nmemCalloc(num, size); if (Checks.CHECKS && address == 0L) throw new OutOfMemoryError();  return address; }
/*      */   public static ByteBuffer memCalloc(int num, int size) { return ((ByteBuffer)wrap(BUFFER_BYTE, nmemCallocChecked(num, size), num * size)).order(NATIVE_ORDER); }
/*      */   public static ByteBuffer memCalloc(int num) { return ((ByteBuffer)wrap(BUFFER_BYTE, nmemCallocChecked(num, 1L), num)).order(NATIVE_ORDER); }
/*      */   public static ShortBuffer memCallocShort(int num) { return wrap(BUFFER_SHORT, nmemCallocChecked(num, 2L), num); }
/*      */   public static IntBuffer memCallocInt(int num) { return wrap(BUFFER_INT, nmemCallocChecked(num, 4L), num); }
/*      */   public static FloatBuffer memCallocFloat(int num) { return wrap(BUFFER_FLOAT, nmemCallocChecked(num, 4L), num); }
/*      */   public static LongBuffer memCallocLong(int num) { return wrap(BUFFER_LONG, nmemCallocChecked(num, 8L), num); }
/*      */   public static CLongBuffer memCallocCLong(int num) { return Pointer.Default.<CLongBuffer>wrap(CLongBuffer.class, nmemCallocChecked(num, Pointer.CLONG_SIZE), num); }
/*      */   public static DoubleBuffer memCallocDouble(int num) { return wrap(BUFFER_DOUBLE, nmemCallocChecked(num, 8L), num); }
/*      */   public static PointerBuffer memCallocPointer(int num) { return Pointer.Default.<PointerBuffer>wrap(PointerBuffer.class, nmemCallocChecked(num, Pointer.POINTER_SIZE), num); }
/*      */   public static long nmemRealloc(long ptr, long size) { return LazyInit.ALLOCATOR.realloc(ptr, size); }
/*      */   public static long nmemReallocChecked(long ptr, long size) { long address = nmemRealloc(ptr, (size != 0L) ? size : 1L); if (Checks.CHECKS && address == 0L) throw new OutOfMemoryError();  return address; }
/*      */   private static <T extends Buffer> T realloc(@Nullable T old_p, T new_p, int size) { if (old_p != null) new_p.position(Math.min(old_p.position(), size));  return new_p; }
/*      */   public static ByteBuffer memRealloc(@Nullable ByteBuffer ptr, int size) { return realloc(ptr, memByteBuffer(nmemReallocChecked((ptr == null) ? 0L : UNSAFE.getLong(ptr, ADDRESS), size), size), size); }
/*      */   public static ShortBuffer memRealloc(@Nullable ShortBuffer ptr, int size) { return realloc(ptr, memShortBuffer(nmemReallocChecked((ptr == null) ? 0L : UNSAFE.getLong(ptr, ADDRESS), getAllocationSize(size, 1)), size), size); }
/*      */   public static IntBuffer memRealloc(@Nullable IntBuffer ptr, int size) { return realloc(ptr, memIntBuffer(nmemReallocChecked((ptr == null) ? 0L : UNSAFE.getLong(ptr, ADDRESS), getAllocationSize(size, 2)), size), size); }
/*      */   public static LongBuffer memRealloc(@Nullable LongBuffer ptr, int size) { return realloc(ptr, memLongBuffer(nmemReallocChecked((ptr == null) ? 0L : UNSAFE.getLong(ptr, ADDRESS), getAllocationSize(size, 3)), size), size); }
/*   97 */   static { Library.initialize();
/*      */ 
/*      */     
/*  100 */     ByteBuffer bb = ByteBuffer.allocateDirect(0).order(NATIVE_ORDER);
/*      */     
/*  102 */     BUFFER_BYTE = (Class)bb.getClass();
/*  103 */     BUFFER_SHORT = (Class)bb.asShortBuffer().getClass();
/*  104 */     BUFFER_CHAR = (Class)bb.asCharBuffer().getClass();
/*  105 */     BUFFER_INT = (Class)bb.asIntBuffer().getClass();
/*  106 */     BUFFER_LONG = (Class)bb.asLongBuffer().getClass();
/*  107 */     BUFFER_FLOAT = (Class)bb.asFloatBuffer().getClass();
/*  108 */     BUFFER_DOUBLE = (Class)bb.asDoubleBuffer().getClass();
/*      */     
/*  110 */     UNSAFE = getUnsafeInstance();
/*      */     
/*      */     try {
/*  113 */       MARK = getMarkOffset();
/*  114 */       POSITION = getPositionOffset();
/*  115 */       LIMIT = getLimitOffset();
/*  116 */       CAPACITY = getCapacityOffset();
/*      */       
/*  118 */       ADDRESS = getAddressOffset();
/*      */       
/*  120 */       int oopSize = UNSAFE.arrayIndexScale(Object[].class);
/*      */       
/*  122 */       long offset = Math.max(Math.max(Math.max(MARK, POSITION), LIMIT), CAPACITY) + 4L + (oopSize - 1) & (Integer.toUnsignedLong(oopSize - 1) ^ 0xFFFFFFFFFFFFFFFFL);
/*  123 */       long a = memAddress(bb);
/*      */       
/*  125 */       PARENT_BYTE = getParentOffset(offset, oopSize, bb, bb.duplicate().order(bb.order()));
/*  126 */       PARENT_SHORT = getParentOffset(offset, oopSize, memShortBuffer(a, 0), bb.asShortBuffer());
/*  127 */       PARENT_CHAR = getParentOffset(offset, oopSize, memCharBuffer(a, 0), bb.asCharBuffer());
/*  128 */       PARENT_INT = getParentOffset(offset, oopSize, memIntBuffer(a, 0), bb.asIntBuffer());
/*  129 */       PARENT_LONG = getParentOffset(offset, oopSize, memLongBuffer(a, 0), bb.asLongBuffer());
/*  130 */       PARENT_FLOAT = getParentOffset(offset, oopSize, memFloatBuffer(a, 0), bb.asFloatBuffer());
/*  131 */       PARENT_DOUBLE = getParentOffset(offset, oopSize, memDoubleBuffer(a, 0), bb.asDoubleBuffer());
/*  132 */     } catch (Throwable t) {
/*  133 */       throw new UnsupportedOperationException(t);
/*      */     } 
/*      */     
/*  136 */     PAGE_SIZE = UNSAFE.pageSize();
/*  137 */     CACHE_LINE_SIZE = 64;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1758 */     SHIFT = (NATIVE_ORDER == ByteOrder.BIG_ENDIAN) ? new NativeShift() {
/*      */         public long left(long value, int bytes) {
/* 1760 */           return value << bytes << 3; } public long right(long value, int bytes) {
/* 1761 */           return value >>> bytes << 3;
/*      */         }
/*      */       } : new NativeShift() {
/* 1764 */         public long left(long value, int bytes) { return value >>> bytes << 3; } public long right(long value, int bytes) {
/* 1765 */           return value << bytes << 3;
/*      */         }
/*      */       };
/* 1768 */     FILL_PATTERN = Long.divideUnsigned(-1L, 255L); }
/*      */   public static CLongBuffer memRealloc(@Nullable CLongBuffer ptr, int size) { CLongBuffer buffer = memCLongBuffer(nmemReallocChecked((ptr == null) ? 0L : ptr.address, getAllocationSize(size, Pointer.CLONG_SIZE)), size); if (ptr != null) buffer.position(Math.min(ptr.position(), size));  return buffer; }
/*      */   public static FloatBuffer memRealloc(@Nullable FloatBuffer ptr, int size) { return realloc(ptr, memFloatBuffer(nmemReallocChecked((ptr == null) ? 0L : UNSAFE.getLong(ptr, ADDRESS), getAllocationSize(size, 2)), size), size); }
/*      */   public static DoubleBuffer memRealloc(@Nullable DoubleBuffer ptr, int size) { return realloc(ptr, memDoubleBuffer(nmemReallocChecked((ptr == null) ? 0L : UNSAFE.getLong(ptr, ADDRESS), getAllocationSize(size, 3)), size), size); }
/*      */   public static PointerBuffer memRealloc(@Nullable PointerBuffer ptr, int size) { PointerBuffer buffer = memPointerBuffer(nmemReallocChecked((ptr == null) ? 0L : ptr.address, getAllocationSize(size, Pointer.POINTER_SHIFT)), size); if (ptr != null) buffer.position(Math.min(ptr.position(), size));  return buffer; }
/*      */   public static long nmemAlignedAlloc(long alignment, long size) { return LazyInit.ALLOCATOR.aligned_alloc(alignment, size); }
/*      */   public static long nmemAlignedAllocChecked(long alignment, long size) { long address = nmemAlignedAlloc(alignment, (size != 0L) ? size : 1L); if (Checks.CHECKS && address == 0L) throw new OutOfMemoryError();  return address; }
/*      */   public static ByteBuffer memAlignedAlloc(int alignment, int size) { return ((ByteBuffer)wrap(BUFFER_BYTE, nmemAlignedAllocChecked(alignment, size), size)).order(NATIVE_ORDER); } public static void nmemAlignedFree(long ptr) { LazyInit.ALLOCATOR.aligned_free(ptr); } public static void memAlignedFree(@Nullable ByteBuffer ptr) { if (ptr != null) nmemAlignedFree(UNSAFE.getLong(ptr, ADDRESS));  } public static interface MemoryAllocationReport {
/*      */     void invoke(long param1Long1, long param1Long2, long param1Long3, @Nullable String param1String, @Nullable StackTraceElement... param1VarArgs); public enum Aggregate {
/*      */       ALL, GROUP_BY_METHOD, GROUP_BY_STACKTRACE; } } public enum Aggregate {
/* 1778 */     ALL, GROUP_BY_METHOD, GROUP_BY_STACKTRACE; } public static void memReport(MemoryAllocationReport report) { MemoryManage.DebugAllocator.report(report); } public static void memReport(MemoryAllocationReport report, MemoryAllocationReport.Aggregate groupByStackTrace, boolean groupByThread) { MemoryManage.DebugAllocator.report(report, groupByStackTrace, groupByThread); } public static long memAddress0(Buffer buffer) { return UNSAFE.getLong(buffer, ADDRESS); } public static long memAddress(ByteBuffer buffer) { return buffer.position() + memAddress0(buffer); } public static long memAddress(ByteBuffer buffer, int position) { Objects.requireNonNull(buffer); return memAddress0(buffer) + Integer.toUnsignedLong(position); } private static long address(int position, int elementShift, long address) { return address + ((position & 0xFFFFFFFFL) << elementShift); } public static long memAddress(ShortBuffer buffer) { return address(buffer.position(), 1, memAddress0(buffer)); } public static long memAddress(ShortBuffer buffer, int position) { Objects.requireNonNull(buffer); return address(position, 1, memAddress0(buffer)); } public static long memAddress(CharBuffer buffer) { return address(buffer.position(), 1, memAddress0(buffer)); } public static long memAddress(CharBuffer buffer, int position) { Objects.requireNonNull(buffer); return address(position, 1, memAddress0(buffer)); } public static long memAddress(IntBuffer buffer) { return address(buffer.position(), 2, memAddress0(buffer)); } public static long memAddress(IntBuffer buffer, int position) { Objects.requireNonNull(buffer); return address(position, 2, memAddress0(buffer)); } public static long memAddress(FloatBuffer buffer) { return address(buffer.position(), 2, memAddress0(buffer)); } public static long memAddress(FloatBuffer buffer, int position) { Objects.requireNonNull(buffer); return address(position, 2, memAddress0(buffer)); } public static long memAddress(LongBuffer buffer) { return address(buffer.position(), 3, memAddress0(buffer)); } public static long memAddress(LongBuffer buffer, int position) { Objects.requireNonNull(buffer); return address(position, 3, memAddress0(buffer)); } public static long memAddress(DoubleBuffer buffer) { return address(buffer.position(), 3, memAddress0(buffer)); } public static long memAddress(DoubleBuffer buffer, int position) { Objects.requireNonNull(buffer); return address(position, 3, memAddress0(buffer)); } public static long memAddress(Buffer buffer) { int elementShift; if (buffer instanceof ByteBuffer) { elementShift = 0; } else if (buffer instanceof ShortBuffer || buffer instanceof CharBuffer) { elementShift = 1; } else if (buffer instanceof IntBuffer || buffer instanceof FloatBuffer) { elementShift = 2; } else { elementShift = 3; }  return address(buffer.position(), elementShift, memAddress0(buffer)); } public static long memAddress(CustomBuffer<?> buffer) { return buffer.address(); } public static long memAddress(CustomBuffer<?> buffer, int position) { return buffer.address(position); } public static long memAddressSafe(@Nullable ByteBuffer buffer) { return (buffer == null) ? 0L : (memAddress0(buffer) + buffer.position()); } public static long memAddressSafe(@Nullable ShortBuffer buffer) { return (buffer == null) ? 0L : address(buffer.position(), 1, memAddress0(buffer)); } public static long memAddressSafe(@Nullable CharBuffer buffer) { return (buffer == null) ? 0L : address(buffer.position(), 1, memAddress0(buffer)); } public static long memAddressSafe(@Nullable IntBuffer buffer) { return (buffer == null) ? 0L : address(buffer.position(), 2, memAddress0(buffer)); } public static long memAddressSafe(@Nullable FloatBuffer buffer) { return (buffer == null) ? 0L : address(buffer.position(), 2, memAddress0(buffer)); } public static long memAddressSafe(@Nullable LongBuffer buffer) { return (buffer == null) ? 0L : address(buffer.position(), 3, memAddress0(buffer)); } public static long memAddressSafe(@Nullable DoubleBuffer buffer) { return (buffer == null) ? 0L : address(buffer.position(), 3, memAddress0(buffer)); } public static long memAddressSafe(@Nullable Pointer pointer) { return (pointer == null) ? 0L : pointer.address(); } public static ByteBuffer memByteBuffer(long address, int capacity) { if (Checks.CHECKS) Checks.check(address);  return ((ByteBuffer)wrap(BUFFER_BYTE, address, capacity)).order(NATIVE_ORDER); } @Nullable public static ByteBuffer memByteBufferSafe(long address, int capacity) { return (address == 0L) ? null : ((ByteBuffer)wrap(BUFFER_BYTE, address, capacity)).order(NATIVE_ORDER); } public static ByteBuffer memByteBuffer(ShortBuffer buffer) { if (Checks.CHECKS && 1073741823 < buffer.remaining()) throw new IllegalArgumentException("The source buffer range is too wide");  return ((ByteBuffer)wrap(BUFFER_BYTE, memAddress(buffer), buffer.remaining() << 1)).order(NATIVE_ORDER); } public static ByteBuffer memByteBuffer(CharBuffer buffer) { if (Checks.CHECKS && 1073741823 < buffer.remaining()) throw new IllegalArgumentException("The source buffer range is too wide");  return ((ByteBuffer)wrap(BUFFER_BYTE, memAddress(buffer), buffer.remaining() << 1)).order(NATIVE_ORDER); } public static ByteBuffer memByteBuffer(IntBuffer buffer) { if (Checks.CHECKS && 536870911 < buffer.remaining()) throw new IllegalArgumentException("The source buffer range is too wide");  return ((ByteBuffer)wrap(BUFFER_BYTE, memAddress(buffer), buffer.remaining() << 2)).order(NATIVE_ORDER); } public static ByteBuffer memByteBuffer(LongBuffer buffer) { if (Checks.CHECKS && 268435455 < buffer.remaining()) throw new IllegalArgumentException("The source buffer range is too wide");  return ((ByteBuffer)wrap(BUFFER_BYTE, memAddress(buffer), buffer.remaining() << 3)).order(NATIVE_ORDER); } public static ByteBuffer memByteBuffer(FloatBuffer buffer) { if (Checks.CHECKS && 536870911 < buffer.remaining()) throw new IllegalArgumentException("The source buffer range is too wide");  return ((ByteBuffer)wrap(BUFFER_BYTE, memAddress(buffer), buffer.remaining() << 2)).order(NATIVE_ORDER); } public static ByteBuffer memByteBuffer(DoubleBuffer buffer) { if (Checks.CHECKS && 268435455 < buffer.remaining()) throw new IllegalArgumentException("The source buffer range is too wide");  return ((ByteBuffer)wrap(BUFFER_BYTE, memAddress(buffer), buffer.remaining() << 3)).order(NATIVE_ORDER); } public static ByteBuffer memByteBuffer(CustomBuffer<?> buffer) { if (Checks.CHECKS && Integer.MAX_VALUE / buffer.sizeof() < buffer.remaining()) throw new IllegalArgumentException("The source buffer range is too wide");  return ((ByteBuffer)wrap(BUFFER_BYTE, memAddress(buffer), buffer.remaining() * buffer.sizeof())).order(NATIVE_ORDER); } public static ShortBuffer memShortBuffer(long address, int capacity) { if (Checks.CHECKS) Checks.check(address);  return wrap(BUFFER_SHORT, address, capacity); } @Nullable public static ShortBuffer memShortBufferSafe(long address, int capacity) { return (address == 0L) ? null : wrap(BUFFER_SHORT, address, capacity); } public static CharBuffer memCharBuffer(long address, int capacity) { if (Checks.CHECKS) Checks.check(address);  return wrap(BUFFER_CHAR, address, capacity); } @Nullable public static CharBuffer memCharBufferSafe(long address, int capacity) { return (address == 0L) ? null : wrap(BUFFER_CHAR, address, capacity); } public static void memSet(long ptr, int value, long bytes) { if (Checks.DEBUG && (ptr == 0L || bytes < 0L)) {
/* 1779 */       throw new IllegalArgumentException();
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1789 */     if (256L <= bytes) {
/* 1790 */       LibCString.nmemset(ptr, value, bytes);
/*      */       
/*      */       return;
/*      */     } 
/* 1794 */     long fill = (value & 0xFF) * FILL_PATTERN;
/*      */     
/* 1796 */     int i = 0;
/* 1797 */     int length = (int)bytes & 0xFF;
/*      */     
/* 1799 */     if (length != 0) {
/* 1800 */       int misalignment = (int)ptr & 0x7;
/* 1801 */       if (misalignment != 0) {
/* 1802 */         long aligned = ptr - misalignment;
/* 1803 */         UNSAFE.putLong(null, aligned, merge(UNSAFE
/* 1804 */               .getLong(null, aligned), fill, SHIFT
/*      */               
/* 1806 */               .right(SHIFT.left(-1L, Math.max(0, 8 - length)), misalignment)));
/*      */         
/* 1808 */         i += 8 - misalignment;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1813 */     for (; i <= length - 8; i += 8) {
/* 1814 */       UNSAFE.putLong(null, ptr + i, fill);
/*      */     }
/*      */     
/* 1817 */     int tail = length - i;
/* 1818 */     if (0 < tail)
/*      */     {
/* 1820 */       UNSAFE.putLong(null, ptr + i, merge(fill, UNSAFE
/*      */             
/* 1822 */             .getLong(null, ptr + i), SHIFT
/* 1823 */             .right(-1L, tail))); }  }
/*      */   public static IntBuffer memIntBuffer(long address, int capacity) { if (Checks.CHECKS) Checks.check(address);  return wrap(BUFFER_INT, address, capacity); }
/*      */   @Nullable public static IntBuffer memIntBufferSafe(long address, int capacity) { return (address == 0L) ? null : wrap(BUFFER_INT, address, capacity); }
/*      */   public static LongBuffer memLongBuffer(long address, int capacity) { if (Checks.CHECKS) Checks.check(address);  return wrap(BUFFER_LONG, address, capacity); }
/*      */   @Nullable public static LongBuffer memLongBufferSafe(long address, int capacity) { return (address == 0L) ? null : wrap(BUFFER_LONG, address, capacity); }
/*      */   public static CLongBuffer memCLongBuffer(long address, int capacity) { if (Checks.CHECKS) Checks.check(address);  return Pointer.Default.<CLongBuffer>wrap(CLongBuffer.class, address, capacity); }
/*      */   @Nullable public static CLongBuffer memCLongBufferSafe(long address, int capacity) { return (address == 0L) ? null : Pointer.Default.<CLongBuffer>wrap(CLongBuffer.class, address, capacity); }
/* 1830 */   public static FloatBuffer memFloatBuffer(long address, int capacity) { if (Checks.CHECKS) Checks.check(address);  return wrap(BUFFER_FLOAT, address, capacity); } @Nullable public static FloatBuffer memFloatBufferSafe(long address, int capacity) { return (address == 0L) ? null : wrap(BUFFER_FLOAT, address, capacity); } public static DoubleBuffer memDoubleBuffer(long address, int capacity) { if (Checks.CHECKS) Checks.check(address);  return wrap(BUFFER_DOUBLE, address, capacity); } @Nullable public static DoubleBuffer memDoubleBufferSafe(long address, int capacity) { return (address == 0L) ? null : wrap(BUFFER_DOUBLE, address, capacity); } public static PointerBuffer memPointerBuffer(long address, int capacity) { if (Checks.CHECKS) Checks.check(address);  return Pointer.Default.<PointerBuffer>wrap(PointerBuffer.class, address, capacity); } @Nullable public static PointerBuffer memPointerBufferSafe(long address, int capacity) { return (address == 0L) ? null : Pointer.Default.<PointerBuffer>wrap(PointerBuffer.class, address, capacity); } public static ByteBuffer memDuplicate(ByteBuffer buffer) { ByteBuffer target; try { target = (ByteBuffer)UNSAFE.allocateInstance(BUFFER_BYTE); } catch (InstantiationException e) { throw new UnsupportedOperationException(e); }  UNSAFE.putLong(target, ADDRESS, UNSAFE.getLong(buffer, ADDRESS)); UNSAFE.putInt(target, MARK, UNSAFE.getInt(buffer, MARK)); UNSAFE.putInt(target, POSITION, UNSAFE.getInt(buffer, POSITION)); UNSAFE.putInt(target, LIMIT, UNSAFE.getInt(buffer, LIMIT)); UNSAFE.putInt(target, CAPACITY, UNSAFE.getInt(buffer, CAPACITY)); Object attachment = UNSAFE.getObject(buffer, PARENT_BYTE); UNSAFE.putObject(target, PARENT_BYTE, (attachment == null) ? buffer : attachment); return target.order(buffer.order()); } public static ShortBuffer memDuplicate(ShortBuffer buffer) { return duplicate(BUFFER_SHORT, buffer, PARENT_SHORT); } public static CharBuffer memDuplicate(CharBuffer buffer) { return duplicate(BUFFER_CHAR, buffer, PARENT_CHAR); } public static IntBuffer memDuplicate(IntBuffer buffer) { return duplicate(BUFFER_INT, buffer, PARENT_INT); } public static LongBuffer memDuplicate(LongBuffer buffer) { return duplicate(BUFFER_LONG, buffer, PARENT_LONG); } static long merge(long a, long b, long mask) { return a ^ (a ^ b) & mask; } public static FloatBuffer memDuplicate(FloatBuffer buffer) { return duplicate(BUFFER_FLOAT, buffer, PARENT_FLOAT); } public static DoubleBuffer memDuplicate(DoubleBuffer buffer) { return duplicate(BUFFER_DOUBLE, buffer, PARENT_DOUBLE); } public static ByteBuffer memSlice(ByteBuffer buffer) { return slice(buffer, memAddress0(buffer) + buffer.position(), buffer.remaining()); } public static ShortBuffer memSlice(ShortBuffer buffer) { return slice(BUFFER_SHORT, buffer, address(buffer.position(), 1, memAddress0(buffer)), buffer.remaining(), PARENT_SHORT); } public static CharBuffer memSlice(CharBuffer buffer) { return slice(BUFFER_CHAR, buffer, address(buffer.position(), 1, memAddress0(buffer)), buffer.remaining(), PARENT_CHAR); } public static IntBuffer memSlice(IntBuffer buffer) { return slice(BUFFER_INT, buffer, address(buffer.position(), 2, memAddress0(buffer)), buffer.remaining(), PARENT_INT); } public static LongBuffer memSlice(LongBuffer buffer) { return slice(BUFFER_LONG, buffer, address(buffer.position(), 3, memAddress0(buffer)), buffer.remaining(), PARENT_LONG); } public static FloatBuffer memSlice(FloatBuffer buffer) { return slice(BUFFER_FLOAT, buffer, address(buffer.position(), 2, memAddress0(buffer)), buffer.remaining(), PARENT_FLOAT); } public static DoubleBuffer memSlice(DoubleBuffer buffer) { return slice(BUFFER_DOUBLE, buffer, address(buffer.position(), 3, memAddress0(buffer)), buffer.remaining(), PARENT_DOUBLE); } public static ByteBuffer memSlice(ByteBuffer buffer, int offset, int capacity) { int position = buffer.position() + offset; if (offset < 0 || buffer.limit() < position) throw new IllegalArgumentException();  if (capacity < 0 || buffer.capacity() - position < capacity) throw new IllegalArgumentException();  return slice(buffer, memAddress0(buffer) + position, capacity); } public static ShortBuffer memSlice(ShortBuffer buffer, int offset, int capacity) { int position = buffer.position() + offset; if (offset < 0 || buffer.limit() < position) throw new IllegalArgumentException();  if (capacity < 0 || buffer.capacity() - position < capacity) throw new IllegalArgumentException();  return slice(BUFFER_SHORT, buffer, address(position, 1, memAddress0(buffer)), capacity, PARENT_SHORT); } public static CharBuffer memSlice(CharBuffer buffer, int offset, int capacity) { int position = buffer.position() + offset; if (offset < 0 || buffer.limit() < position) throw new IllegalArgumentException();  if (capacity < 0 || buffer.capacity() - position < capacity) throw new IllegalArgumentException();  return slice(BUFFER_CHAR, buffer, address(position, 1, memAddress0(buffer)), capacity, PARENT_CHAR); } public static IntBuffer memSlice(IntBuffer buffer, int offset, int capacity) { int position = buffer.position() + offset; if (offset < 0 || buffer.limit() < position) throw new IllegalArgumentException();  if (capacity < 0 || buffer.capacity() - position < capacity) throw new IllegalArgumentException();  return slice(BUFFER_INT, buffer, address(position, 2, memAddress0(buffer)), capacity, PARENT_INT); } public static LongBuffer memSlice(LongBuffer buffer, int offset, int capacity) { int position = buffer.position() + offset; if (offset < 0 || buffer.limit() < position) throw new IllegalArgumentException();  if (capacity < 0 || buffer.capacity() - position < capacity) throw new IllegalArgumentException();  return slice(BUFFER_LONG, buffer, address(position, 3, memAddress0(buffer)), capacity, PARENT_LONG); } public static FloatBuffer memSlice(FloatBuffer buffer, int offset, int capacity) { int position = buffer.position() + offset; if (offset < 0 || buffer.limit() < position) throw new IllegalArgumentException();  if (capacity < 0 || buffer.capacity() - position < capacity) throw new IllegalArgumentException();  return slice(BUFFER_FLOAT, buffer, address(position, 2, memAddress0(buffer)), capacity, PARENT_FLOAT); } public static DoubleBuffer memSlice(DoubleBuffer buffer, int offset, int capacity) { int position = buffer.position() + offset; if (offset < 0 || buffer.limit() < position) throw new IllegalArgumentException();  if (capacity < 0 || buffer.capacity() - position < capacity) throw new IllegalArgumentException();  return slice(BUFFER_DOUBLE, buffer, address(position, 3, memAddress0(buffer)), capacity, PARENT_DOUBLE); } public static <T extends CustomBuffer<T>> T memSlice(T buffer, int offset, int capacity) { return buffer.slice(offset, capacity); } public static void memSet(ByteBuffer ptr, int value) { memSet(memAddress(ptr), value, ptr.remaining()); } public static void memSet(ShortBuffer ptr, int value) { memSet(memAddress(ptr), value, APIUtil.apiGetBytes(ptr.remaining(), 1)); } public static void memSet(CharBuffer ptr, int value) { memSet(memAddress(ptr), value, APIUtil.apiGetBytes(ptr.remaining(), 1)); } public static void memSet(IntBuffer ptr, int value) { memSet(memAddress(ptr), value, APIUtil.apiGetBytes(ptr.remaining(), 2)); } public static void memSet(LongBuffer ptr, int value) { memSet(memAddress(ptr), value, APIUtil.apiGetBytes(ptr.remaining(), 3)); } public static void memSet(FloatBuffer ptr, int value) { memSet(memAddress(ptr), value, APIUtil.apiGetBytes(ptr.remaining(), 2)); } public static void memSet(DoubleBuffer ptr, int value) { memSet(memAddress(ptr), value, APIUtil.apiGetBytes(ptr.remaining(), 3)); } public static <T extends CustomBuffer<T>> void memSet(T ptr, int value) { memSet(memAddress((CustomBuffer<?>)ptr), value, Integer.toUnsignedLong(ptr.remaining()) * ptr.sizeof()); }
/*      */   public static <T extends Struct> void memSet(T ptr, int value) { memSet(((Struct)ptr).address, value, ptr.sizeof()); }
/*      */   public static void memCopy(ByteBuffer src, ByteBuffer dst) { if (Checks.CHECKS) Checks.check(dst, src.remaining());  MultiReleaseMemCopy.copy(memAddress(src), memAddress(dst), src.remaining()); }
/*      */   public static void memCopy(ShortBuffer src, ShortBuffer dst) { if (Checks.CHECKS) Checks.check(dst, src.remaining());  MultiReleaseMemCopy.copy(memAddress(src), memAddress(dst), APIUtil.apiGetBytes(src.remaining(), 1)); }
/*      */   public static void memCopy(CharBuffer src, CharBuffer dst) { if (Checks.CHECKS) Checks.check(dst, src.remaining());  MultiReleaseMemCopy.copy(memAddress(src), memAddress(dst), APIUtil.apiGetBytes(src.remaining(), 1)); }
/*      */   public static void memCopy(IntBuffer src, IntBuffer dst) { if (Checks.CHECKS) Checks.check(dst, src.remaining());  MultiReleaseMemCopy.copy(memAddress(src), memAddress(dst), APIUtil.apiGetBytes(src.remaining(), 2)); }
/*      */   public static void memCopy(LongBuffer src, LongBuffer dst) { if (Checks.CHECKS) Checks.check(dst, src.remaining());  MultiReleaseMemCopy.copy(memAddress(src), memAddress(dst), APIUtil.apiGetBytes(src.remaining(), 3)); }
/*      */   public static void memCopy(FloatBuffer src, FloatBuffer dst) { if (Checks.CHECKS) Checks.check(dst, src.remaining());  MultiReleaseMemCopy.copy(memAddress(src), memAddress(dst), APIUtil.apiGetBytes(src.remaining(), 2)); }
/*      */   public static void memCopy(DoubleBuffer src, DoubleBuffer dst) { if (Checks.CHECKS) Checks.check(dst, src.remaining());  MultiReleaseMemCopy.copy(memAddress(src), memAddress(dst), APIUtil.apiGetBytes(src.remaining(), 3)); }
/*      */   public static <T extends CustomBuffer<T>> void memCopy(T src, T dst) { if (Checks.CHECKS) Checks.check((CustomBuffer<?>)dst, src.remaining());  MultiReleaseMemCopy.copy(memAddress((CustomBuffer<?>)src), memAddress((CustomBuffer<?>)dst), Integer.toUnsignedLong(src.remaining()) * src.sizeof()); }
/*      */   public static <T extends Struct> void memCopy(T src, T dst) { MultiReleaseMemCopy.copy(((Struct)src).address, ((Struct)dst).address, src.sizeof()); }
/* 1841 */   public static void memCopy(long src, long dst, long bytes) { if (Checks.DEBUG && (src == 0L || dst == 0L || bytes < 0L)) {
/* 1842 */       throw new IllegalArgumentException();
/*      */     }
/*      */     
/* 1845 */     MultiReleaseMemCopy.copy(src, dst, bytes); }
/*      */ 
/*      */   
/*      */   static void memCopyAligned(long src, long dst, int bytes) {
/* 1849 */     int i = 0;
/*      */ 
/*      */     
/* 1852 */     for (; i <= bytes - 8; i += 8) {
/* 1853 */       UNSAFE.putLong(null, dst + i, UNSAFE.getLong(null, src + i));
/*      */     }
/*      */ 
/*      */     
/* 1857 */     if (i < bytes) {
/* 1858 */       UNSAFE.putLong(null, dst + i, merge(UNSAFE
/* 1859 */             .getLong(null, src + i), UNSAFE
/* 1860 */             .getLong(null, dst + i), SHIFT
/* 1861 */             .right(-1L, bytes - i)));
/*      */     }
/*      */   }
/*      */   
/*      */   public static boolean memGetBoolean(long ptr) {
/* 1866 */     return (UNSAFE.getByte(null, ptr) != 0); }
/* 1867 */   public static byte memGetByte(long ptr) { return UNSAFE.getByte(null, ptr); }
/* 1868 */   public static short memGetShort(long ptr) { return UNSAFE.getShort(null, ptr); }
/* 1869 */   public static int memGetInt(long ptr) { return UNSAFE.getInt(null, ptr); }
/* 1870 */   public static long memGetLong(long ptr) { return UNSAFE.getLong(null, ptr); }
/* 1871 */   public static float memGetFloat(long ptr) { return UNSAFE.getFloat(null, ptr); } public static double memGetDouble(long ptr) {
/* 1872 */     return UNSAFE.getDouble(null, ptr);
/*      */   } public static long memGetCLong(long ptr) {
/* 1874 */     return (Pointer.CLONG_SIZE == 8) ? UNSAFE
/* 1875 */       .getLong(null, ptr) : UNSAFE
/* 1876 */       .getInt(null, ptr);
/*      */   }
/*      */   
/*      */   public static long memGetAddress(long ptr) {
/* 1880 */     return Pointer.BITS64 ? UNSAFE
/* 1881 */       .getLong(null, ptr) : (UNSAFE
/* 1882 */       .getInt(null, ptr) & 0xFFFFFFFFL);
/*      */   }
/*      */   
/* 1885 */   public static void memPutByte(long ptr, byte value) { UNSAFE.putByte(null, ptr, value); }
/* 1886 */   public static void memPutShort(long ptr, short value) { UNSAFE.putShort(null, ptr, value); }
/* 1887 */   public static void memPutInt(long ptr, int value) { UNSAFE.putInt(null, ptr, value); }
/* 1888 */   public static void memPutLong(long ptr, long value) { UNSAFE.putLong(null, ptr, value); }
/* 1889 */   public static void memPutFloat(long ptr, float value) { UNSAFE.putFloat(null, ptr, value); } public static void memPutDouble(long ptr, double value) {
/* 1890 */     UNSAFE.putDouble(null, ptr, value);
/*      */   } public static void memPutCLong(long ptr, long value) {
/* 1892 */     if (Pointer.CLONG_SIZE == 8) {
/* 1893 */       UNSAFE.putLong(null, ptr, value);
/*      */     } else {
/* 1895 */       UNSAFE.putInt(null, ptr, (int)value);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void memPutAddress(long ptr, long value) {
/* 1900 */     if (Pointer.BITS64) {
/* 1901 */       UNSAFE.putLong(null, ptr, value);
/*      */     } else {
/* 1903 */       UNSAFE.putInt(null, ptr, (int)value);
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
/*      */   @Deprecated
/*      */   public static long memNewGlobalRef(Object obj) {
/* 1924 */     return JNINativeInterface.NewGlobalRef(obj);
/*      */   } @Deprecated
/*      */   public static void memDeleteGlobalRef(long globalRef) {
/* 1927 */     JNINativeInterface.DeleteGlobalRef(globalRef);
/*      */   } @Deprecated
/*      */   public static long memNewWeakGlobalRef(Object obj) {
/* 1930 */     return JNINativeInterface.NewWeakGlobalRef(obj);
/*      */   } @Deprecated
/*      */   public static void memDeleteWeakGlobalRef(long globalRef) {
/* 1933 */     JNINativeInterface.DeleteWeakGlobalRef(globalRef);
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
/*      */   public static ByteBuffer memASCII(CharSequence text) {
/* 1949 */     return memASCII(text, true);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static ByteBuffer memASCIISafe(@Nullable CharSequence text) {
/* 1955 */     return (text == null) ? null : memASCII(text, true);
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
/*      */   public static ByteBuffer memASCII(CharSequence text, boolean nullTerminated) {
/* 1967 */     int length = memLengthASCII(text, nullTerminated);
/* 1968 */     long target = nmemAlloc(length);
/* 1969 */     encodeASCII(text, nullTerminated, target);
/* 1970 */     return ((ByteBuffer)wrap(BUFFER_BYTE, target, length)).order(NATIVE_ORDER);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static ByteBuffer memASCIISafe(@Nullable CharSequence text, boolean nullTerminated) {
/* 1976 */     return (text == null) ? null : memASCII(text, nullTerminated);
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
/*      */   public static int memASCII(CharSequence text, boolean nullTerminated, ByteBuffer target) {
/* 1990 */     return encodeASCII(text, nullTerminated, memAddress(target));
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
/*      */   public static int memASCII(CharSequence text, boolean nullTerminated, ByteBuffer target, int offset) {
/* 2005 */     return encodeASCII(text, nullTerminated, memAddress(target, offset));
/*      */   }
/*      */   
/*      */   static int encodeASCII(CharSequence text, boolean nullTerminated, long target) {
/* 2009 */     int len = text.length();
/* 2010 */     for (int p = 0; p < len; p++) {
/* 2011 */       UNSAFE.putByte(target + p, (byte)text.charAt(p));
/*      */     }
/* 2013 */     if (nullTerminated) {
/* 2014 */       UNSAFE.putByte(target + len++, (byte)0);
/*      */     }
/* 2016 */     return len;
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
/*      */   public static int memLengthASCII(CharSequence value, boolean nullTerminated) {
/* 2028 */     return value.length() + (nullTerminated ? 1 : 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ByteBuffer memUTF8(CharSequence text) {
/* 2039 */     return memUTF8(text, true);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static ByteBuffer memUTF8Safe(@Nullable CharSequence text) {
/* 2045 */     return (text == null) ? null : memUTF8(text, true);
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
/*      */   public static ByteBuffer memUTF8(CharSequence text, boolean nullTerminated) {
/* 2057 */     int length = memLengthUTF8(text, nullTerminated);
/* 2058 */     long target = nmemAlloc(length);
/* 2059 */     encodeUTF8(text, nullTerminated, target);
/* 2060 */     return ((ByteBuffer)wrap(BUFFER_BYTE, target, length)).order(NATIVE_ORDER);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static ByteBuffer memUTF8Safe(@Nullable CharSequence text, boolean nullTerminated) {
/* 2066 */     return (text == null) ? null : memUTF8(text, nullTerminated);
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
/*      */   public static int memUTF8(CharSequence text, boolean nullTerminated, ByteBuffer target) {
/* 2081 */     return encodeUTF8(text, nullTerminated, memAddress(target));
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
/*      */   public static int memUTF8(CharSequence text, boolean nullTerminated, ByteBuffer target, int offset) {
/* 2097 */     return encodeUTF8(text, nullTerminated, memAddress(target, offset));
/*      */   }
/*      */   
/*      */   static int encodeUTF8(CharSequence text, boolean nullTerminated, long target) {
/* 2101 */     int i = 0, len = text.length(), p = 0;
/*      */ 
/*      */     
/*      */     char c;
/*      */     
/* 2106 */     while (i < len && (c = text.charAt(i)) < '') {
/* 2107 */       UNSAFE.putByte(target + p++, (byte)c);
/* 2108 */       i++;
/*      */     } 
/*      */ 
/*      */     
/* 2112 */     while (i < len) {
/* 2113 */       c = text.charAt(i++);
/* 2114 */       if (c < '') {
/* 2115 */         UNSAFE.putByte(target + p++, (byte)c); continue;
/*      */       } 
/* 2117 */       int cp = c;
/* 2118 */       if (c < 'ࠀ') {
/* 2119 */         UNSAFE.putByte(target + p++, (byte)(0xC0 | cp >> 6));
/*      */       } else {
/* 2121 */         if (!Character.isHighSurrogate(c)) {
/* 2122 */           UNSAFE.putByte(target + p++, (byte)(0xE0 | cp >> 12));
/*      */         } else {
/* 2124 */           cp = Character.toCodePoint(c, text.charAt(i++));
/*      */           
/* 2126 */           UNSAFE.putByte(target + p++, (byte)(0xF0 | cp >> 18));
/* 2127 */           UNSAFE.putByte(target + p++, (byte)(0x80 | cp >> 12 & 0x3F));
/*      */         } 
/* 2129 */         UNSAFE.putByte(target + p++, (byte)(0x80 | cp >> 6 & 0x3F));
/*      */       } 
/* 2131 */       UNSAFE.putByte(target + p++, (byte)(0x80 | cp & 0x3F));
/*      */     } 
/*      */ 
/*      */     
/* 2135 */     if (nullTerminated) {
/* 2136 */       UNSAFE.putByte(target + p++, (byte)0);
/*      */     }
/*      */     
/* 2139 */     return p;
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
/*      */   public static int memLengthUTF8(CharSequence value, boolean nullTerminated) {
/* 2151 */     int len = value.length(), bytes = len;
/*      */     
/*      */     int i;
/* 2154 */     for (i = 0; i < len && 
/* 2155 */       '' > value.charAt(i); i++);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2161 */     for (; i < len; i++) {
/* 2162 */       char c = value.charAt(i);
/*      */ 
/*      */       
/* 2165 */       if ('ࠀ' <= c) {
/* 2166 */         bytes += encodeUTF8LengthSlow(value, i, len);
/*      */ 
/*      */         
/*      */         break;
/*      */       } 
/*      */       
/* 2172 */       bytes += 127 - c >>> 31;
/*      */     } 
/*      */     
/* 2175 */     return bytes + (nullTerminated ? 1 : 0);
/*      */   }
/*      */   
/*      */   private static int encodeUTF8LengthSlow(CharSequence value, int offset, int len) {
/* 2179 */     int bytes = 0;
/*      */     
/* 2181 */     for (int i = offset; i < len; i++) {
/* 2182 */       char c = value.charAt(i);
/* 2183 */       if (c < 'ࠀ') {
/* 2184 */         bytes += 127 - c >>> 31;
/* 2185 */       } else if (c < '?' || '?' < c) {
/* 2186 */         bytes += 2;
/*      */       } else {
/* 2188 */         bytes += 2;
/* 2189 */         i++;
/*      */       } 
/*      */     } 
/*      */     
/* 2193 */     return bytes;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static ByteBuffer memUTF16(CharSequence text) {
/* 2204 */     return memUTF16(text, true);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static ByteBuffer memUTF16Safe(@Nullable CharSequence text) {
/* 2210 */     return (text == null) ? null : memUTF16(text, true);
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
/*      */   public static ByteBuffer memUTF16(CharSequence text, boolean nullTerminated) {
/* 2222 */     int length = memLengthUTF16(text, nullTerminated);
/* 2223 */     long target = nmemAlloc(length);
/* 2224 */     encodeUTF16(text, nullTerminated, target);
/* 2225 */     return ((ByteBuffer)wrap(BUFFER_BYTE, target, length)).order(NATIVE_ORDER);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static ByteBuffer memUTF16Safe(@Nullable CharSequence text, boolean nullTerminated) {
/* 2231 */     return (text == null) ? null : memUTF16(text, nullTerminated);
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
/*      */   public static int memUTF16(CharSequence text, boolean nullTerminated, ByteBuffer target) {
/* 2246 */     return encodeUTF16(text, nullTerminated, memAddress(target));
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
/*      */   public static int memUTF16(CharSequence text, boolean nullTerminated, ByteBuffer target, int offset) {
/* 2262 */     return encodeUTF16(text, nullTerminated, memAddress(target, offset));
/*      */   }
/*      */   
/*      */   static int encodeUTF16(CharSequence text, boolean nullTerminated, long target) {
/* 2266 */     int len = text.length();
/* 2267 */     for (int i = 0; i < len; i++) {
/* 2268 */       UNSAFE.putShort(target + Integer.toUnsignedLong(i) * 2L, (short)text.charAt(i));
/*      */     }
/* 2270 */     if (nullTerminated) {
/* 2271 */       UNSAFE.putShort(target + Integer.toUnsignedLong(len++) * 2L, (short)0);
/*      */     }
/* 2273 */     return 2 * len;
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
/*      */   public static int memLengthUTF16(CharSequence value, boolean nullTerminated) {
/* 2285 */     return value.length() + (nullTerminated ? 1 : 0) << 1;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static int memLengthNT1(long address, int maxLength) {
/* 2295 */     if (Checks.CHECKS) {
/* 2296 */       Checks.check(address);
/*      */     }
/* 2298 */     return Pointer.BITS64 ? 
/* 2299 */       strlen64NT1(address, maxLength) : 
/* 2300 */       strlen32NT1(address, maxLength);
/*      */   }
/*      */   
/*      */   private static int strlen64NT1(long address, int maxLength) {
/* 2304 */     int i = 0;
/*      */     
/* 2306 */     if (8 <= maxLength) {
/* 2307 */       int misalignment = (int)address & 0x7;
/* 2308 */       if (misalignment != 0)
/*      */       {
/* 2310 */         for (int len = 8 - misalignment; i < len; i++) {
/* 2311 */           if (UNSAFE.getByte(null, address + i) == 0) {
/* 2312 */             return i;
/*      */           }
/*      */         } 
/*      */       }
/*      */ 
/*      */       
/* 2318 */       while (i <= maxLength - 8 && 
/* 2319 */         !MathUtil.mathHasZeroByte(UNSAFE.getLong(null, address + i)))
/*      */       {
/*      */         
/* 2322 */         i += 8;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 2327 */     for (; i < maxLength && 
/* 2328 */       UNSAFE.getByte(null, address + i) != 0; i++);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2333 */     return i;
/*      */   }
/*      */   
/*      */   private static int strlen32NT1(long address, int maxLength) {
/* 2337 */     int i = 0;
/*      */     
/* 2339 */     if (4 <= maxLength) {
/* 2340 */       int misalignment = (int)address & 0x3;
/* 2341 */       if (misalignment != 0)
/*      */       {
/* 2343 */         for (int len = 4 - misalignment; i < len; i++) {
/* 2344 */           if (UNSAFE.getByte(null, address + i) == 0) {
/* 2345 */             return i;
/*      */           }
/*      */         } 
/*      */       }
/*      */ 
/*      */       
/* 2351 */       while (i <= maxLength - 4 && 
/* 2352 */         !MathUtil.mathHasZeroByte(UNSAFE.getInt(null, address + i)))
/*      */       {
/*      */         
/* 2355 */         i += 4;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 2360 */     for (; i < maxLength && 
/* 2361 */       UNSAFE.getByte(null, address + i) != 0; i++);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2366 */     return i;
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
/*      */   public static int memLengthNT1(ByteBuffer buffer) {
/* 2380 */     return memLengthNT1(memAddress(buffer), buffer.remaining());
/*      */   }
/*      */   
/*      */   private static int memLengthNT2(long address, int maxLength) {
/* 2384 */     if (Checks.CHECKS) {
/* 2385 */       Checks.check(address);
/*      */     }
/* 2387 */     return Pointer.BITS64 ? 
/* 2388 */       strlen64NT2(address, maxLength) : 
/* 2389 */       strlen32NT2(address, maxLength);
/*      */   }
/*      */   
/*      */   private static int strlen64NT2(long address, int maxLength) {
/* 2393 */     int i = 0;
/*      */     
/* 2395 */     if (8 <= maxLength) {
/* 2396 */       int misalignment = (int)address & 0x7;
/* 2397 */       if (misalignment != 0)
/*      */       {
/* 2399 */         for (int len = 8 - misalignment; i < len; i += 2) {
/* 2400 */           if (UNSAFE.getShort(null, address + i) == 0) {
/* 2401 */             return i;
/*      */           }
/*      */         } 
/*      */       }
/*      */ 
/*      */       
/* 2407 */       while (i <= maxLength - 8 && 
/* 2408 */         !MathUtil.mathHasZeroShort(UNSAFE.getLong(null, address + i)))
/*      */       {
/*      */         
/* 2411 */         i += 8;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 2416 */     for (; i < maxLength && 
/* 2417 */       UNSAFE.getShort(null, address + i) != 0; i += 2);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2422 */     return i;
/*      */   }
/*      */   
/*      */   private static int strlen32NT2(long address, int maxLength) {
/* 2426 */     int i = 0;
/*      */     
/* 2428 */     if (4 <= maxLength) {
/* 2429 */       int misalignment = (int)address & 0x3;
/* 2430 */       if (misalignment != 0)
/*      */       {
/* 2432 */         for (int len = 4 - misalignment; i < len; i += 2) {
/* 2433 */           if (UNSAFE.getShort(null, address + i) == 0) {
/* 2434 */             return i;
/*      */           }
/*      */         } 
/*      */       }
/*      */ 
/*      */       
/* 2440 */       while (i <= maxLength - 4 && 
/* 2441 */         !MathUtil.mathHasZeroShort(UNSAFE.getInt(null, address + i)))
/*      */       {
/*      */         
/* 2444 */         i += 4;
/*      */       }
/*      */     } 
/*      */ 
/*      */     
/* 2449 */     for (; i < maxLength && 
/* 2450 */       UNSAFE.getShort(null, address + i) != 0; i += 2);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2455 */     return i;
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
/*      */   public static int memLengthNT2(ByteBuffer buffer) {
/* 2469 */     return memLengthNT2(memAddress(buffer), buffer.remaining());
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
/*      */   public static ByteBuffer memByteBufferNT1(long address) {
/* 2483 */     return memByteBuffer(address, memLengthNT1(address, 2147483647));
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
/*      */   public static ByteBuffer memByteBufferNT1(long address, int maxLength) {
/* 2498 */     return memByteBuffer(address, memLengthNT1(address, maxLength));
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static ByteBuffer memByteBufferNT1Safe(long address) {
/* 2504 */     return (address == 0L) ? null : memByteBuffer(address, memLengthNT1(address, 2147483647));
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static ByteBuffer memByteBufferNT1Safe(long address, int maxLength) {
/* 2510 */     return (address == 0L) ? null : memByteBuffer(address, memLengthNT1(address, maxLength));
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
/*      */   public static ByteBuffer memByteBufferNT2(long address) {
/* 2524 */     return memByteBufferNT2(address, 2147483646);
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
/*      */   public static ByteBuffer memByteBufferNT2(long address, int maxLength) {
/* 2538 */     if (Checks.DEBUG && (
/* 2539 */       maxLength & 0x1) != 0) {
/* 2540 */       throw new IllegalArgumentException("The maximum length must be an even number.");
/*      */     }
/*      */     
/* 2543 */     return memByteBuffer(address, memLengthNT2(address, maxLength));
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static ByteBuffer memByteBufferNT2Safe(long address) {
/* 2549 */     return (address == 0L) ? null : memByteBufferNT2(address, 2147483646);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static ByteBuffer memByteBufferNT2Safe(long address, int maxLength) {
/* 2555 */     return (address == 0L) ? null : memByteBufferNT2(address, maxLength);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String memASCII(long address) {
/* 2566 */     return memASCII(address, memLengthNT1(address, 2147483647));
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
/*      */   public static String memASCII(long address, int length) {
/* 2579 */     if (length <= 0) {
/* 2580 */       return "";
/*      */     }
/*      */     
/* 2583 */     byte[] ascii = (length <= ARRAY_TLC_SIZE) ? ARRAY_TLC_BYTE.get() : new byte[length];
/* 2584 */     memByteBuffer(address, length).get(ascii, 0, length);
/* 2585 */     return new String(ascii, 0, 0, length);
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
/*      */   public static String memASCII(ByteBuffer buffer) {
/* 2598 */     return memASCII(memAddress(buffer), buffer.remaining());
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static String memASCIISafe(long address) {
/* 2604 */     return (address == 0L) ? null : memASCII(address, memLengthNT1(address, 2147483647));
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static String memASCIISafe(long address, int length) {
/* 2610 */     return (address == 0L) ? null : memASCII(address, length);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static String memASCIISafe(@Nullable ByteBuffer buffer) {
/* 2616 */     return (buffer == null) ? null : memASCII(memAddress(buffer), buffer.remaining());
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
/*      */   public static String memASCII(ByteBuffer buffer, int length) {
/* 2630 */     return memASCII(memAddress(buffer), length);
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
/*      */   public static String memASCII(ByteBuffer buffer, int length, int offset) {
/* 2645 */     return memASCII(memAddress(buffer, offset), length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String memUTF8(long address) {
/* 2656 */     return MultiReleaseTextDecoding.decodeUTF8(address, memLengthNT1(address, 2147483647));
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
/*      */   public static String memUTF8(long address, int length) {
/* 2668 */     return MultiReleaseTextDecoding.decodeUTF8(address, length);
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
/*      */   public static String memUTF8(ByteBuffer buffer) {
/* 2681 */     return MultiReleaseTextDecoding.decodeUTF8(memAddress(buffer), buffer.remaining());
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static String memUTF8Safe(long address) {
/* 2687 */     return (address == 0L) ? null : MultiReleaseTextDecoding.decodeUTF8(address, memLengthNT1(address, 2147483647));
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static String memUTF8Safe(long address, int length) {
/* 2693 */     return (address == 0L) ? null : MultiReleaseTextDecoding.decodeUTF8(address, length);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static String memUTF8Safe(@Nullable ByteBuffer buffer) {
/* 2699 */     return (buffer == null) ? null : MultiReleaseTextDecoding.decodeUTF8(memAddress(buffer), buffer.remaining());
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
/*      */   public static String memUTF8(ByteBuffer buffer, int length) {
/* 2713 */     return MultiReleaseTextDecoding.decodeUTF8(memAddress(buffer), length);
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
/*      */   public static String memUTF8(ByteBuffer buffer, int length, int offset) {
/* 2728 */     return MultiReleaseTextDecoding.decodeUTF8(memAddress(buffer, offset), length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String memUTF16(long address) {
/* 2739 */     return memUTF16(address, memLengthNT2(address, 2147483646) >> 1);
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
/*      */   public static String memUTF16(long address, int length) {
/* 2751 */     if (length <= 0) {
/* 2752 */       return "";
/*      */     }
/*      */     
/* 2755 */     if (Checks.DEBUG) {
/*      */       
/* 2757 */       int len = length << 1;
/* 2758 */       byte[] bytes = (len <= ARRAY_TLC_SIZE) ? ARRAY_TLC_BYTE.get() : new byte[len];
/* 2759 */       memByteBuffer(address, len).get(bytes, 0, len);
/* 2760 */       return new String(bytes, 0, len, UTF16);
/*      */     } 
/*      */     
/* 2763 */     char[] chars = (length <= ARRAY_TLC_SIZE) ? ARRAY_TLC_CHAR.get() : new char[length];
/* 2764 */     memCharBuffer(address, length).get(chars, 0, length);
/* 2765 */     return new String(chars, 0, length);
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
/*      */   public static String memUTF16(ByteBuffer buffer) {
/* 2778 */     return memUTF16(memAddress(buffer), buffer.remaining() >> 1);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static String memUTF16Safe(long address) {
/* 2784 */     return (address == 0L) ? null : memUTF16(address, memLengthNT2(address, 2147483646) >> 1);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static String memUTF16Safe(long address, int length) {
/* 2790 */     return (address == 0L) ? null : memUTF16(address, length);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public static String memUTF16Safe(@Nullable ByteBuffer buffer) {
/* 2796 */     return (buffer == null) ? null : memUTF16(memAddress(buffer), buffer.remaining() >> 1);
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
/*      */   public static String memUTF16(ByteBuffer buffer, int length) {
/* 2810 */     return memUTF16(memAddress(buffer), length);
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
/*      */   public static String memUTF16(ByteBuffer buffer, int length, int offset) {
/* 2825 */     return memUTF16(memAddress(buffer, offset), length);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static Unsafe getUnsafeInstance() {
/* 2833 */     Field[] fields = Unsafe.class.getDeclaredFields();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 2843 */     for (Field field : fields) {
/* 2844 */       if (field.getType().equals(Unsafe.class)) {
/*      */ 
/*      */ 
/*      */         
/* 2848 */         int modifiers = field.getModifiers();
/* 2849 */         if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers))
/*      */           
/*      */           try {
/*      */ 
/*      */             
/* 2854 */             field.setAccessible(true);
/* 2855 */             return (Unsafe)field.get(null);
/* 2856 */           } catch (Exception exception) {
/*      */             break;
/*      */           }  
/*      */       } 
/*      */     } 
/* 2861 */     throw new UnsupportedOperationException("LWJGL requires sun.misc.Unsafe to be available.");
/*      */   }
/*      */   
/*      */   private static long getAddressOffset() {
/* 2865 */     long MAGIC_ADDRESS = -2401053090268712947L;
/* 2866 */     if (Pointer.BITS32) {
/* 2867 */       MAGIC_ADDRESS &= 0xFFFFFFFFL;
/*      */     }
/*      */     
/* 2870 */     ByteBuffer bb = Objects.<ByteBuffer>requireNonNull(JNINativeInterface.NewDirectByteBuffer(MAGIC_ADDRESS, 0L));
/*      */     
/* 2872 */     long offset = 8L;
/*      */     while (true) {
/* 2874 */       if (UNSAFE.getLong(bb, offset) == MAGIC_ADDRESS) {
/* 2875 */         return offset;
/*      */       }
/* 2877 */       offset += 8L;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static long getIntFieldOffset(ByteBuffer bb, int magicValue) {
/* 2885 */     long offset = 4L;
/*      */     while (true) {
/* 2887 */       if (UNSAFE.getInt(bb, offset) == magicValue) {
/* 2888 */         return offset;
/*      */       }
/* 2890 */       offset += 4L;
/*      */     } 
/*      */   }
/*      */   
/*      */   private static long getMarkOffset() {
/* 2895 */     ByteBuffer bb = Objects.<ByteBuffer>requireNonNull(JNINativeInterface.NewDirectByteBuffer(1L, 0L));
/* 2896 */     return getIntFieldOffset(bb, -1);
/*      */   }
/*      */   
/*      */   private static long getPositionOffset() {
/* 2900 */     ByteBuffer bb = Objects.<ByteBuffer>requireNonNull(JNINativeInterface.NewDirectByteBuffer(-1L, 219540062L));
/* 2901 */     bb.position(16435934);
/* 2902 */     return getIntFieldOffset(bb, 16435934);
/*      */   }
/*      */   
/*      */   private static long getLimitOffset() {
/* 2906 */     ByteBuffer bb = Objects.<ByteBuffer>requireNonNull(JNINativeInterface.NewDirectByteBuffer(-1L, 219540062L));
/* 2907 */     bb.limit(16435934);
/* 2908 */     return getIntFieldOffset(bb, 16435934);
/*      */   }
/*      */   
/*      */   private static long getCapacityOffset() {
/* 2912 */     ByteBuffer bb = Objects.<ByteBuffer>requireNonNull(JNINativeInterface.NewDirectByteBuffer(-1L, 219540062L));
/* 2913 */     bb.limit(0);
/* 2914 */     return getIntFieldOffset(bb, 219540062);
/*      */   }
/*      */   
/*      */   private static <T extends Buffer> long getParentOffset(long offset, int oopSize, T buffer, T bufferWithAttachment) {
/* 2918 */     switch (oopSize) {
/*      */       case 4:
/*      */         while (true) {
/* 2921 */           if (UNSAFE.getInt(buffer, offset) != UNSAFE.getInt(bufferWithAttachment, offset)) {
/* 2922 */             return offset;
/*      */           }
/* 2924 */           offset += oopSize;
/*      */         } 
/*      */       case 8:
/*      */         while (true) {
/* 2928 */           if (UNSAFE.getLong(buffer, offset) != UNSAFE.getLong(bufferWithAttachment, offset)) {
/* 2929 */             return offset;
/*      */           }
/* 2931 */           offset += oopSize;
/*      */         } 
/*      */     } 
/* 2934 */     throw new IllegalStateException();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   static <T extends Buffer> T wrap(Class<? extends T> clazz, long address, int capacity) {
/*      */     Buffer buffer;
/*      */     try {
/* 2942 */       buffer = (Buffer)UNSAFE.allocateInstance(clazz);
/* 2943 */     } catch (InstantiationException e) {
/* 2944 */       throw new UnsupportedOperationException(e);
/*      */     } 
/*      */     
/* 2947 */     UNSAFE.putLong(buffer, ADDRESS, address);
/* 2948 */     UNSAFE.putInt(buffer, MARK, -1);
/* 2949 */     UNSAFE.putInt(buffer, LIMIT, capacity);
/* 2950 */     UNSAFE.putInt(buffer, CAPACITY, capacity);
/*      */     
/* 2952 */     return (T)buffer;
/*      */   }
/*      */   
/*      */   static ByteBuffer slice(ByteBuffer source, long address, int capacity) {
/*      */     ByteBuffer target;
/*      */     try {
/* 2958 */       target = (ByteBuffer)UNSAFE.allocateInstance(BUFFER_BYTE);
/* 2959 */     } catch (InstantiationException e) {
/* 2960 */       throw new UnsupportedOperationException(e);
/*      */     } 
/*      */     
/* 2963 */     UNSAFE.putLong(target, ADDRESS, address);
/* 2964 */     UNSAFE.putInt(target, MARK, -1);
/* 2965 */     UNSAFE.putInt(target, LIMIT, capacity);
/* 2966 */     UNSAFE.putInt(target, CAPACITY, capacity);
/*      */     
/* 2968 */     Object attachment = UNSAFE.getObject(source, PARENT_BYTE);
/* 2969 */     UNSAFE.putObject(target, PARENT_BYTE, (attachment == null) ? source : attachment);
/*      */     
/* 2971 */     return target.order(source.order());
/*      */   }
/*      */ 
/*      */   
/*      */   static <T extends Buffer> T slice(Class<? extends T> clazz, T source, long address, int capacity, long attachmentOffset) {
/*      */     Buffer buffer;
/*      */     try {
/* 2978 */       buffer = (Buffer)UNSAFE.allocateInstance(clazz);
/* 2979 */     } catch (InstantiationException e) {
/* 2980 */       throw new UnsupportedOperationException(e);
/*      */     } 
/*      */     
/* 2983 */     UNSAFE.putLong(buffer, ADDRESS, address);
/* 2984 */     UNSAFE.putInt(buffer, MARK, -1);
/* 2985 */     UNSAFE.putInt(buffer, LIMIT, capacity);
/* 2986 */     UNSAFE.putInt(buffer, CAPACITY, capacity);
/*      */     
/* 2988 */     UNSAFE.putObject(buffer, attachmentOffset, UNSAFE.getObject(source, attachmentOffset));
/*      */     
/* 2990 */     return (T)buffer;
/*      */   }
/*      */ 
/*      */   
/*      */   static <T extends Buffer> T duplicate(Class<? extends T> clazz, T source, long attachmentOffset) {
/*      */     Buffer buffer;
/*      */     try {
/* 2997 */       buffer = (Buffer)UNSAFE.allocateInstance(clazz);
/* 2998 */     } catch (InstantiationException e) {
/* 2999 */       throw new UnsupportedOperationException(e);
/*      */     } 
/*      */     
/* 3002 */     UNSAFE.putLong(buffer, ADDRESS, UNSAFE.getLong(source, ADDRESS));
/* 3003 */     UNSAFE.putInt(buffer, MARK, UNSAFE.getInt(source, MARK));
/* 3004 */     UNSAFE.putInt(buffer, POSITION, UNSAFE.getInt(source, POSITION));
/* 3005 */     UNSAFE.putInt(buffer, LIMIT, UNSAFE.getInt(source, LIMIT));
/* 3006 */     UNSAFE.putInt(buffer, CAPACITY, UNSAFE.getInt(source, CAPACITY));
/*      */     
/* 3008 */     UNSAFE.putObject(buffer, attachmentOffset, UNSAFE.getObject(source, attachmentOffset));
/*      */     
/* 3010 */     return (T)buffer;
/*      */   }
/*      */   
/*      */   public static native <T> T memGlobalRefToObject(long paramLong);
/*      */   
/*      */   private static interface NativeShift {
/*      */     long left(long param1Long, int param1Int);
/*      */     
/*      */     long right(long param1Long, int param1Int);
/*      */   }
/*      */   
/*      */   public static interface MemoryAllocator {
/*      */     long getMalloc();
/*      */     
/*      */     long getCalloc();
/*      */     
/*      */     long getRealloc();
/*      */     
/*      */     long getFree();
/*      */     
/*      */     long getAlignedAlloc();
/*      */     
/*      */     long getAlignedFree();
/*      */     
/*      */     long malloc(long param1Long);
/*      */     
/*      */     long calloc(long param1Long1, long param1Long2);
/*      */     
/*      */     long realloc(long param1Long1, long param1Long2);
/*      */     
/*      */     void free(long param1Long);
/*      */     
/*      */     long aligned_alloc(long param1Long1, long param1Long2);
/*      */     
/*      */     void aligned_free(long param1Long);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\MemoryUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */