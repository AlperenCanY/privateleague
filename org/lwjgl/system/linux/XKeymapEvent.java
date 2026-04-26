/*     */ package org.lwjgl.system.linux;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.CustomBuffer;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeResource;
/*     */ import org.lwjgl.system.NativeType;
/*     */ import org.lwjgl.system.Struct;
/*     */ import org.lwjgl.system.StructBuffer;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class XKeymapEvent
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int TYPE;
/*     */   public static final int SERIAL;
/*     */   public static final int SEND_EVENT;
/*     */   public static final int DISPLAY;
/*     */   public static final int WINDOW;
/*     */   public static final int KEY_VECTOR;
/*     */   
/*     */   static {
/*  61 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  62 */           __member(4), 
/*  63 */           __member(CLONG_SIZE), 
/*  64 */           __member(4), 
/*  65 */           __member(POINTER_SIZE), 
/*  66 */           __member(CLONG_SIZE), 
/*  67 */           __array(1, 32)
/*     */         });
/*     */     
/*  70 */     SIZEOF = layout.getSize();
/*  71 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  73 */     TYPE = layout.offsetof(0);
/*  74 */     SERIAL = layout.offsetof(1);
/*  75 */     SEND_EVENT = layout.offsetof(2);
/*  76 */     DISPLAY = layout.offsetof(3);
/*  77 */     WINDOW = layout.offsetof(4);
/*  78 */     KEY_VECTOR = layout.offsetof(5);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XKeymapEvent(ByteBuffer container) {
/*  88 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  92 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/*  95 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/*  98 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 101 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 104 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 107 */     return nwindow(address());
/*     */   } @NativeType("char[32]")
/*     */   public ByteBuffer key_vector() {
/* 110 */     return nkey_vector(address());
/*     */   } @NativeType("char")
/*     */   public byte key_vector(int index) {
/* 113 */     return nkey_vector(address(), index);
/*     */   }
/*     */   public XKeymapEvent type(int value) {
/* 116 */     ntype(address(), value); return this;
/*     */   } public XKeymapEvent serial(@NativeType("unsigned long") long value) {
/* 118 */     nserial(address(), value); return this;
/*     */   } public XKeymapEvent send_event(@NativeType("Bool") boolean value) {
/* 120 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XKeymapEvent display(@NativeType("Display *") long value) {
/* 122 */     ndisplay(address(), value); return this;
/*     */   } public XKeymapEvent window(@NativeType("Window") long value) {
/* 124 */     nwindow(address(), value); return this;
/*     */   } public XKeymapEvent key_vector(@NativeType("char[32]") ByteBuffer value) {
/* 126 */     nkey_vector(address(), value); return this;
/*     */   } public XKeymapEvent key_vector(int index, @NativeType("char") byte value) {
/* 128 */     nkey_vector(address(), index, value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XKeymapEvent set(int type, long serial, boolean send_event, long display, long window, ByteBuffer key_vector) {
/* 139 */     type(type);
/* 140 */     serial(serial);
/* 141 */     send_event(send_event);
/* 142 */     display(display);
/* 143 */     window(window);
/* 144 */     key_vector(key_vector);
/*     */     
/* 146 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XKeymapEvent set(XKeymapEvent src) {
/* 157 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 158 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XKeymapEvent malloc() {
/* 165 */     return (XKeymapEvent)wrap(XKeymapEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XKeymapEvent calloc() {
/* 170 */     return (XKeymapEvent)wrap(XKeymapEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XKeymapEvent create() {
/* 175 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 176 */     return (XKeymapEvent)wrap(XKeymapEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XKeymapEvent create(long address) {
/* 181 */     return (XKeymapEvent)wrap(XKeymapEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XKeymapEvent createSafe(long address) {
/* 187 */     return (address == 0L) ? null : (XKeymapEvent)wrap(XKeymapEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 196 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 205 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 214 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 215 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 225 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 231 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XKeymapEvent mallocStack() {
/* 238 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XKeymapEvent callocStack() {
/* 243 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XKeymapEvent mallocStack(MemoryStack stack) {
/* 252 */     return (XKeymapEvent)wrap(XKeymapEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XKeymapEvent callocStack(MemoryStack stack) {
/* 261 */     return (XKeymapEvent)wrap(XKeymapEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 270 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 279 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 289 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 299 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 305 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 307 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 309 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 311 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nwindow(long struct) {
/* 313 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static ByteBuffer nkey_vector(long struct) {
/* 315 */     return MemoryUtil.memByteBuffer(struct + KEY_VECTOR, 32);
/*     */   }
/*     */   public static byte nkey_vector(long struct, int index) {
/* 318 */     return UNSAFE.getByte(null, struct + KEY_VECTOR + Checks.check(index, 32) * 1L);
/*     */   }
/*     */   
/*     */   public static void ntype(long struct, int value) {
/* 322 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 324 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 326 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 328 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nwindow(long struct, long value) {
/* 330 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   }
/*     */   public static void nkey_vector(long struct, ByteBuffer value) {
/* 333 */     if (Checks.CHECKS) Checks.checkGT(value, 32); 
/* 334 */     MemoryUtil.memCopy(MemoryUtil.memAddress(value), struct + KEY_VECTOR, (value.remaining() * 1));
/*     */   }
/*     */   
/*     */   public static void nkey_vector(long struct, int index, byte value) {
/* 338 */     UNSAFE.putByte(null, struct + KEY_VECTOR + Checks.check(index, 32) * 1L, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 347 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 357 */     for (int i = 0; i < count; i++) {
/* 358 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XKeymapEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 367 */     private static final XKeymapEvent ELEMENT_FACTORY = XKeymapEvent.create(-1L);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Buffer(ByteBuffer container) {
/* 379 */       super(container, container.remaining() / XKeymapEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 383 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 387 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 392 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XKeymapEvent getElementFactory() {
/* 397 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 401 */       return XKeymapEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 404 */       return XKeymapEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 407 */       return (XKeymapEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 410 */       return XKeymapEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 413 */       return XKeymapEvent.nwindow(address());
/*     */     } @NativeType("char[32]")
/*     */     public ByteBuffer key_vector() {
/* 416 */       return XKeymapEvent.nkey_vector(address());
/*     */     } @NativeType("char")
/*     */     public byte key_vector(int index) {
/* 419 */       return XKeymapEvent.nkey_vector(address(), index);
/*     */     }
/*     */     public Buffer type(int value) {
/* 422 */       XKeymapEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 424 */       XKeymapEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 426 */       XKeymapEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 428 */       XKeymapEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 430 */       XKeymapEvent.nwindow(address(), value); return this;
/*     */     } public Buffer key_vector(@NativeType("char[32]") ByteBuffer value) {
/* 432 */       XKeymapEvent.nkey_vector(address(), value); return this;
/*     */     } public Buffer key_vector(int index, @NativeType("char") byte value) {
/* 434 */       XKeymapEvent.nkey_vector(address(), index, value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XKeymapEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */