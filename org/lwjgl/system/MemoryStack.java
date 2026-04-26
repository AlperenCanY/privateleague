/*      */ package org.lwjgl.system;
/*      */ 
/*      */ import java.nio.Buffer;
/*      */ import java.nio.ByteBuffer;
/*      */ import java.nio.DoubleBuffer;
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import java.nio.LongBuffer;
/*      */ import java.nio.ShortBuffer;
/*      */ import java.util.Arrays;
/*      */ import javax.annotation.Nullable;
/*      */ import org.lwjgl.BufferUtils;
/*      */ import org.lwjgl.CLongBuffer;
/*      */ import org.lwjgl.PointerBuffer;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class MemoryStack
/*      */   extends Pointer.Default
/*      */   implements AutoCloseable
/*      */ {
/*   28 */   private static final int DEFAULT_STACK_SIZE = ((Integer)Configuration.STACK_SIZE.get(Integer.valueOf(64))).intValue() * 1024;
/*      */   
/*      */   private static final int DEFAULT_STACK_FRAMES = 8;
/*   31 */   private static final ThreadLocal<MemoryStack> TLS = ThreadLocal.withInitial(MemoryStack::create);
/*      */   
/*      */   static {
/*   34 */     if (DEFAULT_STACK_SIZE < 0) {
/*   35 */       throw new IllegalStateException("Invalid stack size.");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   private final ByteBuffer container;
/*      */ 
/*      */   
/*      */   private final int size;
/*      */ 
/*      */   
/*      */   private int pointer;
/*      */ 
/*      */   
/*      */   private int[] frames;
/*      */ 
/*      */   
/*      */   protected int frameIndex;
/*      */ 
/*      */ 
/*      */   
/*      */   protected MemoryStack(@Nullable ByteBuffer container, long address, int size) {
/*   60 */     super(address);
/*   61 */     this.container = container;
/*      */     
/*   63 */     this.size = size;
/*   64 */     this.pointer = size;
/*      */     
/*   66 */     this.frames = new int[8];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static MemoryStack create() {
/*   75 */     return create(DEFAULT_STACK_SIZE);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static MemoryStack create(int capacity) {
/*   86 */     return create(BufferUtils.createByteBuffer(capacity));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static MemoryStack create(ByteBuffer buffer) {
/*   97 */     long address = MemoryUtil.memAddress(buffer);
/*   98 */     int size = buffer.remaining();
/*   99 */     return ((Boolean)Configuration.DEBUG_STACK.get(Boolean.valueOf(false))).booleanValue() ? new DebugMemoryStack(buffer, address, size) : new MemoryStack(buffer, address, size);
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
/*      */   public static MemoryStack ncreate(long address, int size) {
/*  113 */     return ((Boolean)Configuration.DEBUG_STACK.get(Boolean.valueOf(false))).booleanValue() ? new DebugMemoryStack(null, address, size) : new MemoryStack(null, address, size);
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
/*      */   public MemoryStack push() {
/*  134 */     if (this.frameIndex == this.frames.length) {
/*  135 */       frameOverflow();
/*      */     }
/*      */     
/*  138 */     this.frames[this.frameIndex++] = this.pointer;
/*  139 */     return this;
/*      */   }
/*      */   
/*      */   private void frameOverflow() {
/*  143 */     if (Checks.DEBUG) {
/*  144 */       APIUtil.apiLog("[WARNING] Out of frame stack space (" + this.frames.length + ") in thread: " + Thread.currentThread());
/*      */     }
/*  146 */     this.frames = Arrays.copyOf(this.frames, this.frames.length * 3 / 2);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public MemoryStack pop() {
/*  155 */     this.pointer = this.frames[--this.frameIndex];
/*  156 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void close() {
/*  167 */     pop();
/*      */   }
/*      */   
/*      */   private static class DebugMemoryStack
/*      */     extends MemoryStack
/*      */   {
/*      */     private Object[] debugFrames;
/*      */     
/*      */     DebugMemoryStack(@Nullable ByteBuffer buffer, long address, int size) {
/*  176 */       super(buffer, address, size);
/*  177 */       this.debugFrames = new Object[8];
/*      */     }
/*      */ 
/*      */     
/*      */     public MemoryStack push() {
/*  182 */       if (this.frameIndex == this.debugFrames.length) {
/*  183 */         frameOverflow();
/*      */       }
/*      */       
/*  186 */       this.debugFrames[this.frameIndex] = StackWalkUtil.stackWalkGetMethod(MemoryStack.class);
/*      */       
/*  188 */       return super.push();
/*      */     }
/*      */     
/*      */     private void frameOverflow() {
/*  192 */       this.debugFrames = Arrays.copyOf(this.debugFrames, this.debugFrames.length * 3 / 2);
/*      */     }
/*      */ 
/*      */     
/*      */     public MemoryStack pop() {
/*  197 */       Object pushed = this.debugFrames[this.frameIndex - 1];
/*  198 */       Object popped = StackWalkUtil.stackWalkCheckPop(MemoryStack.class, pushed);
/*  199 */       if (popped != null) {
/*  200 */         reportAsymmetricPop(pushed, popped);
/*      */       }
/*  202 */       this.debugFrames[this.frameIndex - 1] = null;
/*      */       
/*  204 */       return super.pop();
/*      */     }
/*      */     
/*      */     private static void reportAsymmetricPop(Object pushed, Object popped) {
/*  208 */       APIUtil.DEBUG_STREAM.format("[LWJGL] Asymmetric pop detected:\n\tPUSHED: %s\n\tPOPPED: %s\n\tTHREAD: %s\n", new Object[] { pushed
/*      */             
/*  210 */             .toString(), popped
/*  211 */             .toString(), 
/*  212 */             Thread.currentThread() });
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
/*      */   public long getAddress() {
/*  224 */     return this.address;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getSize() {
/*  233 */     return this.size;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getFrameIndex() {
/*  242 */     return this.frameIndex;
/*      */   }
/*      */ 
/*      */   
/*      */   public long getPointerAddress() {
/*  247 */     return this.address + (this.pointer & 0xFFFFFFFFL);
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
/*      */   public int getPointer() {
/*  259 */     return this.pointer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPointer(int pointer) {
/*  269 */     if (Checks.CHECKS) {
/*  270 */       checkPointer(pointer);
/*      */     }
/*      */     
/*  273 */     this.pointer = pointer;
/*      */   }
/*      */   
/*      */   private void checkPointer(int pointer) {
/*  277 */     if (pointer < 0 || this.size < pointer) {
/*  278 */       throw new IndexOutOfBoundsException("Invalid stack pointer");
/*      */     }
/*      */   }
/*      */   
/*      */   private static void checkAlignment(int alignment) {
/*  283 */     if (Integer.bitCount(alignment) != 1) {
/*  284 */       throw new IllegalArgumentException("Alignment must be a power-of-two value.");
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
/*      */   public long nmalloc(int size) {
/*  296 */     return nmalloc(1, size);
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
/*      */   public long nmalloc(int alignment, int size) {
/*  310 */     long address = this.address + this.pointer - size & (Integer.toUnsignedLong(alignment - 1) ^ 0xFFFFFFFFFFFFFFFFL);
/*      */     
/*  312 */     this.pointer = (int)(address - this.address);
/*  313 */     if (Checks.CHECKS && this.pointer < 0) {
/*  314 */       throw new OutOfMemoryError("Out of stack space.");
/*      */     }
/*      */     
/*  317 */     return address;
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
/*      */   public long ncalloc(int alignment, int num, int size) {
/*  331 */     int bytes = num * size;
/*  332 */     long address = nmalloc(alignment, bytes);
/*  333 */     MemoryUtil.memSet(address, 0, bytes);
/*  334 */     return address;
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
/*      */   public ByteBuffer malloc(int alignment, int size) {
/*  348 */     if (Checks.DEBUG) {
/*  349 */       checkAlignment(alignment);
/*      */     }
/*  351 */     return ((ByteBuffer)MemoryUtil.<ByteBuffer>wrap(MemoryUtil.BUFFER_BYTE, nmalloc(alignment, size), size)).order(MemoryUtil.NATIVE_ORDER);
/*      */   }
/*      */   
/*      */   public ByteBuffer calloc(int alignment, int size) {
/*  355 */     if (Checks.DEBUG) {
/*  356 */       checkAlignment(alignment);
/*      */     }
/*  358 */     return ((ByteBuffer)MemoryUtil.<ByteBuffer>wrap(MemoryUtil.BUFFER_BYTE, ncalloc(alignment, size, 1), size)).order(MemoryUtil.NATIVE_ORDER);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ByteBuffer malloc(int size) {
/*  368 */     return malloc(1, size);
/*      */   } public ByteBuffer calloc(int size) {
/*  370 */     return calloc(1, size);
/*      */   }
/*      */   public ByteBuffer bytes(byte x) {
/*  373 */     return malloc(1, 1).put(0, x);
/*      */   } public ByteBuffer bytes(byte x, byte y) {
/*  375 */     return malloc(1, 2).put(0, x).put(1, y);
/*      */   } public ByteBuffer bytes(byte x, byte y, byte z) {
/*  377 */     return malloc(1, 3).put(0, x).put(1, y).put(2, z);
/*      */   } public ByteBuffer bytes(byte x, byte y, byte z, byte w) {
/*  379 */     return malloc(1, 4).put(0, x).put(1, y).put(2, z).put(3, w);
/*      */   }
/*      */   public ByteBuffer bytes(byte... values) {
/*  382 */     ByteBuffer buffer = malloc(1, values.length).put(values);
/*  383 */     buffer.flip();
/*  384 */     return buffer;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ShortBuffer mallocShort(int size) {
/*  390 */     return MemoryUtil.<ShortBuffer>wrap(MemoryUtil.BUFFER_SHORT, nmalloc(2, size << 1), size);
/*      */   }
/*      */   public ShortBuffer callocShort(int size) {
/*  393 */     int bytes = size * 2;
/*  394 */     long address = nmalloc(2, bytes);
/*  395 */     MemoryUtil.memSet(address, 0, bytes);
/*  396 */     return MemoryUtil.<ShortBuffer>wrap(MemoryUtil.BUFFER_SHORT, address, size);
/*      */   }
/*      */   
/*      */   public ShortBuffer shorts(short x) {
/*  400 */     return mallocShort(1).put(0, x);
/*      */   } public ShortBuffer shorts(short x, short y) {
/*  402 */     return mallocShort(2).put(0, x).put(1, y);
/*      */   } public ShortBuffer shorts(short x, short y, short z) {
/*  404 */     return mallocShort(3).put(0, x).put(1, y).put(2, z);
/*      */   } public ShortBuffer shorts(short x, short y, short z, short w) {
/*  406 */     return mallocShort(4).put(0, x).put(1, y).put(2, z).put(3, w);
/*      */   }
/*      */   public ShortBuffer shorts(short... values) {
/*  409 */     ShortBuffer buffer = mallocShort(values.length).put(values);
/*  410 */     buffer.flip();
/*  411 */     return buffer;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public IntBuffer mallocInt(int size) {
/*  417 */     return MemoryUtil.<IntBuffer>wrap(MemoryUtil.BUFFER_INT, nmalloc(4, size << 2), size);
/*      */   }
/*      */   public IntBuffer callocInt(int size) {
/*  420 */     int bytes = size * 4;
/*  421 */     long address = nmalloc(4, bytes);
/*  422 */     MemoryUtil.memSet(address, 0, bytes);
/*  423 */     return MemoryUtil.<IntBuffer>wrap(MemoryUtil.BUFFER_INT, address, size);
/*      */   }
/*      */   
/*      */   public IntBuffer ints(int x) {
/*  427 */     return mallocInt(1).put(0, x);
/*      */   } public IntBuffer ints(int x, int y) {
/*  429 */     return mallocInt(2).put(0, x).put(1, y);
/*      */   } public IntBuffer ints(int x, int y, int z) {
/*  431 */     return mallocInt(3).put(0, x).put(1, y).put(2, z);
/*      */   } public IntBuffer ints(int x, int y, int z, int w) {
/*  433 */     return mallocInt(4).put(0, x).put(1, y).put(2, z).put(3, w);
/*      */   }
/*      */   public IntBuffer ints(int... values) {
/*  436 */     IntBuffer buffer = mallocInt(values.length).put(values);
/*  437 */     buffer.flip();
/*  438 */     return buffer;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public LongBuffer mallocLong(int size) {
/*  444 */     return MemoryUtil.<LongBuffer>wrap(MemoryUtil.BUFFER_LONG, nmalloc(8, size << 3), size);
/*      */   }
/*      */   public LongBuffer callocLong(int size) {
/*  447 */     int bytes = size * 8;
/*  448 */     long address = nmalloc(8, bytes);
/*  449 */     MemoryUtil.memSet(address, 0, bytes);
/*  450 */     return MemoryUtil.<LongBuffer>wrap(MemoryUtil.BUFFER_LONG, address, size);
/*      */   }
/*      */   
/*      */   public LongBuffer longs(long x) {
/*  454 */     return mallocLong(1).put(0, x);
/*      */   } public LongBuffer longs(long x, long y) {
/*  456 */     return mallocLong(2).put(0, x).put(1, y);
/*      */   } public LongBuffer longs(long x, long y, long z) {
/*  458 */     return mallocLong(3).put(0, x).put(1, y).put(2, z);
/*      */   } public LongBuffer longs(long x, long y, long z, long w) {
/*  460 */     return mallocLong(4).put(0, x).put(1, y).put(2, z).put(3, w);
/*      */   }
/*      */   public LongBuffer longs(long... more) {
/*  463 */     LongBuffer buffer = mallocLong(more.length).put(more);
/*  464 */     buffer.flip();
/*  465 */     return buffer;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public CLongBuffer mallocCLong(int size) {
/*  471 */     return wrap(CLongBuffer.class, nmalloc(CLONG_SIZE, size << CLONG_SHIFT), size);
/*      */   }
/*      */   public CLongBuffer callocCLong(int size) {
/*  474 */     int bytes = size * CLONG_SIZE;
/*  475 */     long address = nmalloc(CLONG_SIZE, bytes);
/*  476 */     MemoryUtil.memSet(address, 0, bytes);
/*  477 */     return wrap(CLongBuffer.class, address, size);
/*      */   }
/*      */   
/*      */   public CLongBuffer clongs(long x) {
/*  481 */     return mallocCLong(1).put(0, x);
/*      */   } public CLongBuffer clongs(long x, long y) {
/*  483 */     return mallocCLong(2).put(0, x).put(1, y);
/*      */   } public CLongBuffer clongs(long x, long y, long z) {
/*  485 */     return mallocCLong(3).put(0, x).put(1, y).put(2, z);
/*      */   } public CLongBuffer clongs(long x, long y, long z, long w) {
/*  487 */     return mallocCLong(4).put(0, x).put(1, y).put(2, z).put(3, w);
/*      */   }
/*      */   public CLongBuffer clongs(long... values) {
/*  490 */     CLongBuffer buffer = mallocCLong(values.length).put(values);
/*  491 */     buffer.flip();
/*  492 */     return buffer;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public FloatBuffer mallocFloat(int size) {
/*  498 */     return MemoryUtil.<FloatBuffer>wrap(MemoryUtil.BUFFER_FLOAT, nmalloc(4, size << 2), size);
/*      */   }
/*      */   public FloatBuffer callocFloat(int size) {
/*  501 */     int bytes = size * 4;
/*  502 */     long address = nmalloc(4, bytes);
/*  503 */     MemoryUtil.memSet(address, 0, bytes);
/*  504 */     return MemoryUtil.<FloatBuffer>wrap(MemoryUtil.BUFFER_FLOAT, address, size);
/*      */   }
/*      */   
/*      */   public FloatBuffer floats(float x) {
/*  508 */     return mallocFloat(1).put(0, x);
/*      */   } public FloatBuffer floats(float x, float y) {
/*  510 */     return mallocFloat(2).put(0, x).put(1, y);
/*      */   } public FloatBuffer floats(float x, float y, float z) {
/*  512 */     return mallocFloat(3).put(0, x).put(1, y).put(2, z);
/*      */   } public FloatBuffer floats(float x, float y, float z, float w) {
/*  514 */     return mallocFloat(4).put(0, x).put(1, y).put(2, z).put(3, w);
/*      */   }
/*      */   public FloatBuffer floats(float... values) {
/*  517 */     FloatBuffer buffer = mallocFloat(values.length).put(values);
/*  518 */     buffer.flip();
/*  519 */     return buffer;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public DoubleBuffer mallocDouble(int size) {
/*  525 */     return MemoryUtil.<DoubleBuffer>wrap(MemoryUtil.BUFFER_DOUBLE, nmalloc(8, size << 3), size);
/*      */   }
/*      */   public DoubleBuffer callocDouble(int size) {
/*  528 */     int bytes = size * 8;
/*  529 */     long address = nmalloc(8, bytes);
/*  530 */     MemoryUtil.memSet(address, 0, bytes);
/*  531 */     return MemoryUtil.<DoubleBuffer>wrap(MemoryUtil.BUFFER_DOUBLE, address, size);
/*      */   }
/*      */   
/*      */   public DoubleBuffer doubles(double x) {
/*  535 */     return mallocDouble(1).put(0, x);
/*      */   } public DoubleBuffer doubles(double x, double y) {
/*  537 */     return mallocDouble(2).put(0, x).put(1, y);
/*      */   } public DoubleBuffer doubles(double x, double y, double z) {
/*  539 */     return mallocDouble(3).put(0, x).put(1, y).put(2, z);
/*      */   } public DoubleBuffer doubles(double x, double y, double z, double w) {
/*  541 */     return mallocDouble(4).put(0, x).put(1, y).put(2, z).put(3, w);
/*      */   }
/*      */   public DoubleBuffer doubles(double... values) {
/*  544 */     DoubleBuffer buffer = mallocDouble(values.length).put(values);
/*  545 */     buffer.flip();
/*  546 */     return buffer;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public PointerBuffer mallocPointer(int size) {
/*  552 */     return wrap(PointerBuffer.class, nmalloc(POINTER_SIZE, size << POINTER_SHIFT), size);
/*      */   }
/*      */   public PointerBuffer callocPointer(int size) {
/*  555 */     int bytes = size * POINTER_SIZE;
/*  556 */     long address = nmalloc(POINTER_SIZE, bytes);
/*  557 */     MemoryUtil.memSet(address, 0, bytes);
/*  558 */     return wrap(PointerBuffer.class, address, size);
/*      */   }
/*      */   
/*      */   public PointerBuffer pointers(long x) {
/*  562 */     return mallocPointer(1).put(0, x);
/*      */   } public PointerBuffer pointers(long x, long y) {
/*  564 */     return mallocPointer(2).put(0, x).put(1, y);
/*      */   } public PointerBuffer pointers(long x, long y, long z) {
/*  566 */     return mallocPointer(3).put(0, x).put(1, y).put(2, z);
/*      */   } public PointerBuffer pointers(long x, long y, long z, long w) {
/*  568 */     return mallocPointer(4).put(0, x).put(1, y).put(2, z).put(3, w);
/*      */   }
/*      */   public PointerBuffer pointers(long... values) {
/*  571 */     PointerBuffer buffer = mallocPointer(values.length).put(values);
/*  572 */     buffer.flip();
/*  573 */     return buffer;
/*      */   }
/*      */   
/*      */   public PointerBuffer pointers(Pointer x) {
/*  577 */     return mallocPointer(1).put(0, x);
/*      */   } public PointerBuffer pointers(Pointer x, Pointer y) {
/*  579 */     return mallocPointer(2).put(0, x).put(1, y);
/*      */   } public PointerBuffer pointers(Pointer x, Pointer y, Pointer z) {
/*  581 */     return mallocPointer(3).put(0, x).put(1, y).put(2, z);
/*      */   } public PointerBuffer pointers(Pointer x, Pointer y, Pointer z, Pointer w) {
/*  583 */     return mallocPointer(4).put(0, x).put(1, y).put(2, z).put(3, w);
/*      */   }
/*      */   public PointerBuffer pointers(Pointer... values) {
/*  586 */     PointerBuffer buffer = mallocPointer(values.length);
/*  587 */     for (int i = 0; i < values.length; i++) {
/*  588 */       buffer.put(i, values[i]);
/*      */     }
/*  590 */     return buffer;
/*      */   }
/*      */ 
/*      */   
/*      */   public PointerBuffer pointers(Buffer x) {
/*  595 */     return mallocPointer(1)
/*  596 */       .put(0, MemoryUtil.memAddress(x));
/*      */   }
/*      */   
/*      */   public PointerBuffer pointers(Buffer x, Buffer y) {
/*  600 */     return mallocPointer(2)
/*  601 */       .put(0, MemoryUtil.memAddress(x))
/*  602 */       .put(1, MemoryUtil.memAddress(y));
/*      */   }
/*      */   
/*      */   public PointerBuffer pointers(Buffer x, Buffer y, Buffer z) {
/*  606 */     return mallocPointer(3)
/*  607 */       .put(0, MemoryUtil.memAddress(x))
/*  608 */       .put(1, MemoryUtil.memAddress(y))
/*  609 */       .put(2, MemoryUtil.memAddress(z));
/*      */   }
/*      */   
/*      */   public PointerBuffer pointers(Buffer x, Buffer y, Buffer z, Buffer w) {
/*  613 */     return mallocPointer(4)
/*  614 */       .put(0, MemoryUtil.memAddress(x))
/*  615 */       .put(1, MemoryUtil.memAddress(y))
/*  616 */       .put(2, MemoryUtil.memAddress(z))
/*  617 */       .put(3, MemoryUtil.memAddress(w));
/*      */   }
/*      */   
/*      */   public PointerBuffer pointers(Buffer... values) {
/*  621 */     PointerBuffer buffer = mallocPointer(values.length);
/*  622 */     for (int i = 0; i < values.length; i++) {
/*  623 */       buffer.put(i, MemoryUtil.memAddress(values[i]));
/*      */     }
/*  625 */     return buffer;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ByteBuffer ASCII(CharSequence text) {
/*  636 */     return ASCII(text, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ByteBuffer ASCII(CharSequence text, boolean nullTerminated) {
/*  646 */     int length = MemoryUtil.memLengthASCII(text, nullTerminated);
/*  647 */     long target = nmalloc(1, length);
/*  648 */     MemoryUtil.encodeASCII(text, nullTerminated, target);
/*      */     
/*  650 */     return ((ByteBuffer)MemoryUtil.<ByteBuffer>wrap(MemoryUtil.BUFFER_BYTE, target, length)).order(MemoryUtil.NATIVE_ORDER);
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
/*      */   public int nASCII(CharSequence text, boolean nullTerminated) {
/*  662 */     return MemoryUtil.encodeASCII(text, nullTerminated, nmalloc(1, MemoryUtil.memLengthASCII(text, nullTerminated)));
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public ByteBuffer ASCIISafe(@Nullable CharSequence text) {
/*  668 */     return ASCIISafe(text, true);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public ByteBuffer ASCIISafe(@Nullable CharSequence text, boolean nullTerminated) {
/*  674 */     return (text == null) ? null : ASCII(text, nullTerminated);
/*      */   }
/*      */ 
/*      */   
/*      */   public int nASCIISafe(@Nullable CharSequence text, boolean nullTerminated) {
/*  679 */     return (text == null) ? 0 : nASCII(text, nullTerminated);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ByteBuffer UTF8(CharSequence text) {
/*  688 */     return UTF8(text, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ByteBuffer UTF8(CharSequence text, boolean nullTerminated) {
/*  698 */     int length = MemoryUtil.memLengthUTF8(text, nullTerminated);
/*  699 */     long target = nmalloc(1, length);
/*  700 */     MemoryUtil.encodeUTF8(text, nullTerminated, target);
/*  701 */     return ((ByteBuffer)MemoryUtil.<ByteBuffer>wrap(MemoryUtil.BUFFER_BYTE, target, length)).order(MemoryUtil.NATIVE_ORDER);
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
/*      */   public int nUTF8(CharSequence text, boolean nullTerminated) {
/*  713 */     return MemoryUtil.encodeUTF8(text, nullTerminated, nmalloc(1, MemoryUtil.memLengthUTF8(text, nullTerminated)));
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public ByteBuffer UTF8Safe(@Nullable CharSequence text) {
/*  719 */     return UTF8Safe(text, true);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public ByteBuffer UTF8Safe(@Nullable CharSequence text, boolean nullTerminated) {
/*  725 */     return (text == null) ? null : UTF8(text, nullTerminated);
/*      */   }
/*      */ 
/*      */   
/*      */   public int nUTF8Safe(@Nullable CharSequence text, boolean nullTerminated) {
/*  730 */     return (text == null) ? 0 : nUTF8(text, nullTerminated);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ByteBuffer UTF16(CharSequence text) {
/*  739 */     return UTF16(text, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ByteBuffer UTF16(CharSequence text, boolean nullTerminated) {
/*  749 */     int length = MemoryUtil.memLengthUTF16(text, nullTerminated);
/*  750 */     long target = nmalloc(2, length);
/*  751 */     MemoryUtil.encodeUTF16(text, nullTerminated, target);
/*  752 */     return ((ByteBuffer)MemoryUtil.<ByteBuffer>wrap(MemoryUtil.BUFFER_BYTE, target, length)).order(MemoryUtil.NATIVE_ORDER);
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
/*      */   public int nUTF16(CharSequence text, boolean nullTerminated) {
/*  764 */     return MemoryUtil.encodeUTF16(text, nullTerminated, nmalloc(2, MemoryUtil.memLengthUTF16(text, nullTerminated)));
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public ByteBuffer UTF16Safe(@Nullable CharSequence text) {
/*  770 */     return UTF16Safe(text, true);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public ByteBuffer UTF16Safe(@Nullable CharSequence text, boolean nullTerminated) {
/*  776 */     return (text == null) ? null : UTF16(text, nullTerminated);
/*      */   }
/*      */ 
/*      */   
/*      */   public int nUTF16Safe(@Nullable CharSequence text, boolean nullTerminated) {
/*  781 */     return (text == null) ? 0 : nUTF16(text, nullTerminated);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static MemoryStack stackGet() {
/*  790 */     return TLS.get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static MemoryStack stackPush() {
/*  799 */     return stackGet().push();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static MemoryStack stackPop() {
/*  808 */     return stackGet().pop();
/*      */   }
/*      */   
/*      */   public static long nstackMalloc(int size) {
/*  812 */     return stackGet().nmalloc(size);
/*      */   } public static long nstackMalloc(int alignment, int size) {
/*  814 */     return stackGet().nmalloc(alignment, size);
/*      */   } public static long nstackCalloc(int alignment, int num, int size) {
/*  816 */     return stackGet().ncalloc(alignment, num, size);
/*      */   }
/*      */ 
/*      */   
/*      */   public static ByteBuffer stackMalloc(int size) {
/*  821 */     return stackGet().malloc(size);
/*      */   } public static ByteBuffer stackCalloc(int size) {
/*  823 */     return stackGet().calloc(size);
/*      */   }
/*      */   public static ByteBuffer stackBytes(byte x) {
/*  826 */     return stackGet().bytes(x);
/*      */   } public static ByteBuffer stackBytes(byte x, byte y) {
/*  828 */     return stackGet().bytes(x, y);
/*      */   } public static ByteBuffer stackBytes(byte x, byte y, byte z) {
/*  830 */     return stackGet().bytes(x, y, z);
/*      */   } public static ByteBuffer stackBytes(byte x, byte y, byte z, byte w) {
/*  832 */     return stackGet().bytes(x, y, z, w);
/*      */   } public static ByteBuffer stackBytes(byte... values) {
/*  834 */     return stackGet().bytes(values);
/*      */   }
/*      */ 
/*      */   
/*      */   public static ShortBuffer stackMallocShort(int size) {
/*  839 */     return stackGet().mallocShort(size);
/*      */   } public static ShortBuffer stackCallocShort(int size) {
/*  841 */     return stackGet().callocShort(size);
/*      */   }
/*      */   public static ShortBuffer stackShorts(short x) {
/*  844 */     return stackGet().shorts(x);
/*      */   } public static ShortBuffer stackShorts(short x, short y) {
/*  846 */     return stackGet().shorts(x, y);
/*      */   } public static ShortBuffer stackShorts(short x, short y, short z) {
/*  848 */     return stackGet().shorts(x, y, z);
/*      */   } public static ShortBuffer stackShorts(short x, short y, short z, short w) {
/*  850 */     return stackGet().shorts(x, y, z, w);
/*      */   } public static ShortBuffer stackShorts(short... values) {
/*  852 */     return stackGet().shorts(values);
/*      */   }
/*      */ 
/*      */   
/*      */   public static IntBuffer stackMallocInt(int size) {
/*  857 */     return stackGet().mallocInt(size);
/*      */   } public static IntBuffer stackCallocInt(int size) {
/*  859 */     return stackGet().callocInt(size);
/*      */   }
/*      */   public static IntBuffer stackInts(int x) {
/*  862 */     return stackGet().ints(x);
/*      */   } public static IntBuffer stackInts(int x, int y) {
/*  864 */     return stackGet().ints(x, y);
/*      */   } public static IntBuffer stackInts(int x, int y, int z) {
/*  866 */     return stackGet().ints(x, y, z);
/*      */   } public static IntBuffer stackInts(int x, int y, int z, int w) {
/*  868 */     return stackGet().ints(x, y, z, w);
/*      */   } public static IntBuffer stackInts(int... values) {
/*  870 */     return stackGet().ints(values);
/*      */   }
/*      */ 
/*      */   
/*      */   public static LongBuffer stackMallocLong(int size) {
/*  875 */     return stackGet().mallocLong(size);
/*      */   } public static LongBuffer stackCallocLong(int size) {
/*  877 */     return stackGet().callocLong(size);
/*      */   }
/*      */   public static LongBuffer stackLongs(long x) {
/*  880 */     return stackGet().longs(x);
/*      */   } public static LongBuffer stackLongs(long x, long y) {
/*  882 */     return stackGet().longs(x, y);
/*      */   } public static LongBuffer stackLongs(long x, long y, long z) {
/*  884 */     return stackGet().longs(x, y, z);
/*      */   } public static LongBuffer stackLongs(long x, long y, long z, long w) {
/*  886 */     return stackGet().longs(x, y, z, w);
/*      */   } public static LongBuffer stackLongs(long... values) {
/*  888 */     return stackGet().longs(values);
/*      */   }
/*      */ 
/*      */   
/*      */   public static CLongBuffer stackMallocCLong(int size) {
/*  893 */     return stackGet().mallocCLong(size);
/*      */   } public static CLongBuffer stackCallocCLong(int size) {
/*  895 */     return stackGet().callocCLong(size);
/*      */   }
/*      */   public static CLongBuffer stackCLongs(long x) {
/*  898 */     return stackGet().clongs(x);
/*      */   } public static CLongBuffer stackCLongs(long x, long y) {
/*  900 */     return stackGet().clongs(x, y);
/*      */   } public static CLongBuffer stackCLongs(long x, long y, long z) {
/*  902 */     return stackGet().clongs(x, y, z);
/*      */   } public static CLongBuffer stackCLongs(long x, long y, long z, long w) {
/*  904 */     return stackGet().clongs(x, y, z, w);
/*      */   } public static CLongBuffer stackCLongs(long... values) {
/*  906 */     return stackGet().clongs(values);
/*      */   }
/*      */ 
/*      */   
/*      */   public static FloatBuffer stackMallocFloat(int size) {
/*  911 */     return stackGet().mallocFloat(size);
/*      */   } public static FloatBuffer stackCallocFloat(int size) {
/*  913 */     return stackGet().callocFloat(size);
/*      */   }
/*      */   public static FloatBuffer stackFloats(float x) {
/*  916 */     return stackGet().floats(x);
/*      */   } public static FloatBuffer stackFloats(float x, float y) {
/*  918 */     return stackGet().floats(x, y);
/*      */   } public static FloatBuffer stackFloats(float x, float y, float z) {
/*  920 */     return stackGet().floats(x, y, z);
/*      */   } public static FloatBuffer stackFloats(float x, float y, float z, float w) {
/*  922 */     return stackGet().floats(x, y, z, w);
/*      */   } public static FloatBuffer stackFloats(float... values) {
/*  924 */     return stackGet().floats(values);
/*      */   }
/*      */ 
/*      */   
/*      */   public static DoubleBuffer stackMallocDouble(int size) {
/*  929 */     return stackGet().mallocDouble(size);
/*      */   } public static DoubleBuffer stackCallocDouble(int size) {
/*  931 */     return stackGet().callocDouble(size);
/*      */   }
/*      */   public static DoubleBuffer stackDoubles(double x) {
/*  934 */     return stackGet().doubles(x);
/*      */   } public static DoubleBuffer stackDoubles(double x, double y) {
/*  936 */     return stackGet().doubles(x, y);
/*      */   } public static DoubleBuffer stackDoubles(double x, double y, double z) {
/*  938 */     return stackGet().doubles(x, y, z);
/*      */   } public static DoubleBuffer stackDoubles(double x, double y, double z, double w) {
/*  940 */     return stackGet().doubles(x, y, z, w);
/*      */   } public static DoubleBuffer stackDoubles(double... values) {
/*  942 */     return stackGet().doubles(values);
/*      */   }
/*      */ 
/*      */   
/*      */   public static PointerBuffer stackMallocPointer(int size) {
/*  947 */     return stackGet().mallocPointer(size);
/*      */   } public static PointerBuffer stackCallocPointer(int size) {
/*  949 */     return stackGet().callocPointer(size);
/*      */   }
/*      */   public static PointerBuffer stackPointers(long x) {
/*  952 */     return stackGet().pointers(x);
/*      */   } public static PointerBuffer stackPointers(long x, long y) {
/*  954 */     return stackGet().pointers(x, y);
/*      */   } public static PointerBuffer stackPointers(long x, long y, long z) {
/*  956 */     return stackGet().pointers(x, y, z);
/*      */   } public static PointerBuffer stackPointers(long x, long y, long z, long w) {
/*  958 */     return stackGet().pointers(x, y, z, w);
/*      */   } public static PointerBuffer stackPointers(long... values) {
/*  960 */     return stackGet().pointers(values);
/*      */   }
/*      */   public static PointerBuffer stackPointers(Pointer x) {
/*  963 */     return stackGet().pointers(x);
/*      */   } public static PointerBuffer stackPointers(Pointer x, Pointer y) {
/*  965 */     return stackGet().pointers(x, y);
/*      */   } public static PointerBuffer stackPointers(Pointer x, Pointer y, Pointer z) {
/*  967 */     return stackGet().pointers(x, y, z);
/*      */   } public static PointerBuffer stackPointers(Pointer x, Pointer y, Pointer z, Pointer w) {
/*  969 */     return stackGet().pointers(x, y, z, w);
/*      */   } public static PointerBuffer stackPointers(Pointer... values) {
/*  971 */     return stackGet().pointers(values);
/*      */   }
/*      */ 
/*      */   
/*      */   public static ByteBuffer stackASCII(CharSequence text) {
/*  976 */     return stackGet().ASCII(text);
/*      */   }
/*      */   public static ByteBuffer stackASCII(CharSequence text, boolean nullTerminated) {
/*  979 */     return stackGet().ASCII(text, nullTerminated);
/*      */   }
/*      */   public static ByteBuffer stackUTF8(CharSequence text) {
/*  982 */     return stackGet().UTF8(text);
/*      */   }
/*      */   public static ByteBuffer stackUTF8(CharSequence text, boolean nullTerminated) {
/*  985 */     return stackGet().UTF8(text, nullTerminated);
/*      */   }
/*      */   public static ByteBuffer stackUTF16(CharSequence text) {
/*  988 */     return stackGet().UTF16(text);
/*      */   }
/*      */   public static ByteBuffer stackUTF16(CharSequence text, boolean nullTerminated) {
/*  991 */     return stackGet().UTF16(text, nullTerminated);
/*      */   } @Nullable
/*      */   public static ByteBuffer stackASCIISafe(@Nullable CharSequence text) {
/*  994 */     return stackGet().ASCIISafe(text);
/*      */   } @Nullable
/*      */   public static ByteBuffer stackASCIISafe(@Nullable CharSequence text, boolean nullTerminated) {
/*  997 */     return stackGet().ASCIISafe(text, nullTerminated);
/*      */   } @Nullable
/*      */   public static ByteBuffer stackUTF8Safe(@Nullable CharSequence text) {
/* 1000 */     return stackGet().UTF8Safe(text);
/*      */   } @Nullable
/*      */   public static ByteBuffer stackUTF8Safe(@Nullable CharSequence text, boolean nullTerminated) {
/* 1003 */     return stackGet().UTF8Safe(text, nullTerminated);
/*      */   } @Nullable
/*      */   public static ByteBuffer stackUTF16Safe(@Nullable CharSequence text) {
/* 1006 */     return stackGet().UTF16Safe(text);
/*      */   } @Nullable
/*      */   public static ByteBuffer stackUTF16Safe(@Nullable CharSequence text, boolean nullTerminated) {
/* 1009 */     return stackGet().UTF16Safe(text, nullTerminated);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\MemoryStack.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */