/*     */ package org.lwjgl.system.linux;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ShortBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.CLongBuffer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class XClientMessageEvent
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
/*     */   public static final int MESSAGE_TYPE;
/*     */   public static final int FORMAT;
/*     */   public static final int DATA;
/*     */   public static final int DATA_B;
/*     */   public static final int DATA_S;
/*     */   public static final int DATA_L;
/*     */   
/*     */   static {
/*  78 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  79 */           __member(4), 
/*  80 */           __member(CLONG_SIZE), 
/*  81 */           __member(4), 
/*  82 */           __member(POINTER_SIZE), 
/*  83 */           __member(CLONG_SIZE), 
/*  84 */           __member(CLONG_SIZE), 
/*  85 */           __member(4), 
/*  86 */           (Struct.Member)__struct(new Struct.Member[] {
/*  87 */               __array(1, 20), 
/*  88 */               __array(2, 10), 
/*  89 */               __array(CLONG_SIZE, 5)
/*     */             })
/*     */         });
/*     */     
/*  93 */     SIZEOF = layout.getSize();
/*  94 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  96 */     TYPE = layout.offsetof(0);
/*  97 */     SERIAL = layout.offsetof(1);
/*  98 */     SEND_EVENT = layout.offsetof(2);
/*  99 */     DISPLAY = layout.offsetof(3);
/* 100 */     WINDOW = layout.offsetof(4);
/* 101 */     MESSAGE_TYPE = layout.offsetof(5);
/* 102 */     FORMAT = layout.offsetof(6);
/* 103 */     DATA = layout.offsetof(7);
/* 104 */     DATA_B = layout.offsetof(8);
/* 105 */     DATA_S = layout.offsetof(9);
/* 106 */     DATA_L = layout.offsetof(10);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XClientMessageEvent(ByteBuffer container) {
/* 116 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 120 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 123 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 126 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 129 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 132 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 135 */     return nwindow(address());
/*     */   } @NativeType("Atom")
/*     */   public long message_type() {
/* 138 */     return nmessage_type(address());
/*     */   } public int format() {
/* 140 */     return nformat(address());
/*     */   } @NativeType("char[20]")
/*     */   public ByteBuffer data_b() {
/* 143 */     return ndata_b(address());
/*     */   } @NativeType("char")
/*     */   public byte data_b(int index) {
/* 146 */     return ndata_b(address(), index);
/*     */   } @NativeType("short[10]")
/*     */   public ShortBuffer data_s() {
/* 149 */     return ndata_s(address());
/*     */   } public short data_s(int index) {
/* 151 */     return ndata_s(address(), index);
/*     */   } @NativeType("long[5]")
/*     */   public CLongBuffer data_l() {
/* 154 */     return ndata_l(address());
/*     */   } public long data_l(int index) {
/* 156 */     return ndata_l(address(), index);
/*     */   }
/*     */   public XClientMessageEvent type(int value) {
/* 159 */     ntype(address(), value); return this;
/*     */   } public XClientMessageEvent serial(@NativeType("unsigned long") long value) {
/* 161 */     nserial(address(), value); return this;
/*     */   } public XClientMessageEvent send_event(@NativeType("Bool") boolean value) {
/* 163 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XClientMessageEvent display(@NativeType("Display *") long value) {
/* 165 */     ndisplay(address(), value); return this;
/*     */   } public XClientMessageEvent window(@NativeType("Window") long value) {
/* 167 */     nwindow(address(), value); return this;
/*     */   } public XClientMessageEvent message_type(@NativeType("Atom") long value) {
/* 169 */     nmessage_type(address(), value); return this;
/*     */   } public XClientMessageEvent format(int value) {
/* 171 */     nformat(address(), value); return this;
/*     */   } public XClientMessageEvent data_b(@NativeType("char[20]") ByteBuffer value) {
/* 173 */     ndata_b(address(), value); return this;
/*     */   } public XClientMessageEvent data_b(int index, @NativeType("char") byte value) {
/* 175 */     ndata_b(address(), index, value); return this;
/*     */   } public XClientMessageEvent data_s(@NativeType("short[10]") ShortBuffer value) {
/* 177 */     ndata_s(address(), value); return this;
/*     */   } public XClientMessageEvent data_s(int index, short value) {
/* 179 */     ndata_s(address(), index, value); return this;
/*     */   } public XClientMessageEvent data_l(@NativeType("long[5]") CLongBuffer value) {
/* 181 */     ndata_l(address(), value); return this;
/*     */   } public XClientMessageEvent data_l(int index, long value) {
/* 183 */     ndata_l(address(), index, value); return this;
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
/*     */   public XClientMessageEvent set(int type, long serial, boolean send_event, long display, long window, long message_type, int format, ByteBuffer data_b, ShortBuffer data_s, CLongBuffer data_l) {
/* 198 */     type(type);
/* 199 */     serial(serial);
/* 200 */     send_event(send_event);
/* 201 */     display(display);
/* 202 */     window(window);
/* 203 */     message_type(message_type);
/* 204 */     format(format);
/* 205 */     data_b(data_b);
/* 206 */     data_s(data_s);
/* 207 */     data_l(data_l);
/*     */     
/* 209 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XClientMessageEvent set(XClientMessageEvent src) {
/* 220 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 221 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XClientMessageEvent malloc() {
/* 228 */     return (XClientMessageEvent)wrap(XClientMessageEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XClientMessageEvent calloc() {
/* 233 */     return (XClientMessageEvent)wrap(XClientMessageEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XClientMessageEvent create() {
/* 238 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 239 */     return (XClientMessageEvent)wrap(XClientMessageEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XClientMessageEvent create(long address) {
/* 244 */     return (XClientMessageEvent)wrap(XClientMessageEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XClientMessageEvent createSafe(long address) {
/* 250 */     return (address == 0L) ? null : (XClientMessageEvent)wrap(XClientMessageEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 259 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 268 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 277 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 278 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 288 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 294 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XClientMessageEvent mallocStack() {
/* 301 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XClientMessageEvent callocStack() {
/* 306 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XClientMessageEvent mallocStack(MemoryStack stack) {
/* 315 */     return (XClientMessageEvent)wrap(XClientMessageEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XClientMessageEvent callocStack(MemoryStack stack) {
/* 324 */     return (XClientMessageEvent)wrap(XClientMessageEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 333 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 342 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 352 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 362 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 368 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 370 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 372 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 374 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nwindow(long struct) {
/* 376 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static long nmessage_type(long struct) {
/* 378 */     return MemoryUtil.memGetCLong(struct + MESSAGE_TYPE);
/*     */   } public static int nformat(long struct) {
/* 380 */     return UNSAFE.getInt(null, struct + FORMAT);
/*     */   } public static ByteBuffer ndata_b(long struct) {
/* 382 */     return MemoryUtil.memByteBuffer(struct + DATA_B, 20);
/*     */   }
/*     */   public static byte ndata_b(long struct, int index) {
/* 385 */     return UNSAFE.getByte(null, struct + DATA_B + Checks.check(index, 20) * 1L);
/*     */   }
/*     */   public static ShortBuffer ndata_s(long struct) {
/* 388 */     return MemoryUtil.memShortBuffer(struct + DATA_S, 10);
/*     */   }
/*     */   public static short ndata_s(long struct, int index) {
/* 391 */     return UNSAFE.getShort(null, struct + DATA_S + Checks.check(index, 10) * 2L);
/*     */   }
/*     */   public static CLongBuffer ndata_l(long struct) {
/* 394 */     return MemoryUtil.memCLongBuffer(struct + DATA_L, 5);
/*     */   }
/*     */   public static long ndata_l(long struct, int index) {
/* 397 */     return MemoryUtil.memGetCLong(struct + DATA_L + Checks.check(index, 5) * CLONG_SIZE);
/*     */   }
/*     */   
/*     */   public static void ntype(long struct, int value) {
/* 401 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 403 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 405 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 407 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nwindow(long struct, long value) {
/* 409 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nmessage_type(long struct, long value) {
/* 411 */     MemoryUtil.memPutCLong(struct + MESSAGE_TYPE, value);
/*     */   } public static void nformat(long struct, int value) {
/* 413 */     UNSAFE.putInt(null, struct + FORMAT, value);
/*     */   }
/*     */   public static void ndata_b(long struct, ByteBuffer value) {
/* 416 */     if (Checks.CHECKS) Checks.checkGT(value, 20); 
/* 417 */     MemoryUtil.memCopy(MemoryUtil.memAddress(value), struct + DATA_B, (value.remaining() * 1));
/*     */   }
/*     */   
/*     */   public static void ndata_b(long struct, int index, byte value) {
/* 421 */     UNSAFE.putByte(null, struct + DATA_B + Checks.check(index, 20) * 1L, value);
/*     */   }
/*     */   
/*     */   public static void ndata_s(long struct, ShortBuffer value) {
/* 425 */     if (Checks.CHECKS) Checks.checkGT(value, 10); 
/* 426 */     MemoryUtil.memCopy(MemoryUtil.memAddress(value), struct + DATA_S, (value.remaining() * 2));
/*     */   }
/*     */   
/*     */   public static void ndata_s(long struct, int index, short value) {
/* 430 */     UNSAFE.putShort(null, struct + DATA_S + Checks.check(index, 10) * 2L, value);
/*     */   }
/*     */   
/*     */   public static void ndata_l(long struct, CLongBuffer value) {
/* 434 */     if (Checks.CHECKS) Checks.checkGT((CustomBuffer)value, 5); 
/* 435 */     MemoryUtil.memCopy(MemoryUtil.memAddress((CustomBuffer)value), struct + DATA_L, (value.remaining() * CLONG_SIZE));
/*     */   }
/*     */   
/*     */   public static void ndata_l(long struct, int index, long value) {
/* 439 */     MemoryUtil.memPutCLong(struct + DATA_L + Checks.check(index, 5) * CLONG_SIZE, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 448 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 458 */     for (int i = 0; i < count; i++) {
/* 459 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XClientMessageEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 468 */     private static final XClientMessageEvent ELEMENT_FACTORY = XClientMessageEvent.create(-1L);
/*     */ 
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
/* 480 */       super(container, container.remaining() / XClientMessageEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 484 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 488 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 493 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XClientMessageEvent getElementFactory() {
/* 498 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 502 */       return XClientMessageEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 505 */       return XClientMessageEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 508 */       return (XClientMessageEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 511 */       return XClientMessageEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 514 */       return XClientMessageEvent.nwindow(address());
/*     */     } @NativeType("Atom")
/*     */     public long message_type() {
/* 517 */       return XClientMessageEvent.nmessage_type(address());
/*     */     } public int format() {
/* 519 */       return XClientMessageEvent.nformat(address());
/*     */     } @NativeType("char[20]")
/*     */     public ByteBuffer data_b() {
/* 522 */       return XClientMessageEvent.ndata_b(address());
/*     */     } @NativeType("char")
/*     */     public byte data_b(int index) {
/* 525 */       return XClientMessageEvent.ndata_b(address(), index);
/*     */     } @NativeType("short[10]")
/*     */     public ShortBuffer data_s() {
/* 528 */       return XClientMessageEvent.ndata_s(address());
/*     */     } public short data_s(int index) {
/* 530 */       return XClientMessageEvent.ndata_s(address(), index);
/*     */     } @NativeType("long[5]")
/*     */     public CLongBuffer data_l() {
/* 533 */       return XClientMessageEvent.ndata_l(address());
/*     */     } public long data_l(int index) {
/* 535 */       return XClientMessageEvent.ndata_l(address(), index);
/*     */     }
/*     */     public Buffer type(int value) {
/* 538 */       XClientMessageEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 540 */       XClientMessageEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 542 */       XClientMessageEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 544 */       XClientMessageEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 546 */       XClientMessageEvent.nwindow(address(), value); return this;
/*     */     } public Buffer message_type(@NativeType("Atom") long value) {
/* 548 */       XClientMessageEvent.nmessage_type(address(), value); return this;
/*     */     } public Buffer format(int value) {
/* 550 */       XClientMessageEvent.nformat(address(), value); return this;
/*     */     } public Buffer data_b(@NativeType("char[20]") ByteBuffer value) {
/* 552 */       XClientMessageEvent.ndata_b(address(), value); return this;
/*     */     } public Buffer data_b(int index, @NativeType("char") byte value) {
/* 554 */       XClientMessageEvent.ndata_b(address(), index, value); return this;
/*     */     } public Buffer data_s(@NativeType("short[10]") ShortBuffer value) {
/* 556 */       XClientMessageEvent.ndata_s(address(), value); return this;
/*     */     } public Buffer data_s(int index, short value) {
/* 558 */       XClientMessageEvent.ndata_s(address(), index, value); return this;
/*     */     } public Buffer data_l(@NativeType("long[5]") CLongBuffer value) {
/* 560 */       XClientMessageEvent.ndata_l(address(), value); return this;
/*     */     } public Buffer data_l(int index, long value) {
/* 562 */       XClientMessageEvent.ndata_l(address(), index, value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XClientMessageEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */