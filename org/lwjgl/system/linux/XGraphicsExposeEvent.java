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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class XGraphicsExposeEvent
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int TYPE;
/*     */   public static final int SERIAL;
/*     */   public static final int SEND_EVENT;
/*     */   public static final int DISPLAY;
/*     */   public static final int DRAWABLE;
/*     */   public static final int X;
/*     */   public static final int Y;
/*     */   public static final int WIDTH;
/*     */   public static final int HEIGHT;
/*     */   public static final int COUNT;
/*     */   public static final int MAJOR_CODE;
/*     */   public static final int MINOR_CODE;
/*     */   
/*     */   static {
/*  73 */     Struct.Layout layout = __struct(new Struct.Member[] { 
/*  74 */           __member(4), 
/*  75 */           __member(CLONG_SIZE), 
/*  76 */           __member(4), 
/*  77 */           __member(POINTER_SIZE), 
/*  78 */           __member(CLONG_SIZE), 
/*  79 */           __member(4), 
/*  80 */           __member(4), 
/*  81 */           __member(4), 
/*  82 */           __member(4), 
/*  83 */           __member(4), 
/*  84 */           __member(4), 
/*  85 */           __member(4) });
/*     */ 
/*     */     
/*  88 */     SIZEOF = layout.getSize();
/*  89 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  91 */     TYPE = layout.offsetof(0);
/*  92 */     SERIAL = layout.offsetof(1);
/*  93 */     SEND_EVENT = layout.offsetof(2);
/*  94 */     DISPLAY = layout.offsetof(3);
/*  95 */     DRAWABLE = layout.offsetof(4);
/*  96 */     X = layout.offsetof(5);
/*  97 */     Y = layout.offsetof(6);
/*  98 */     WIDTH = layout.offsetof(7);
/*  99 */     HEIGHT = layout.offsetof(8);
/* 100 */     COUNT = layout.offsetof(9);
/* 101 */     MAJOR_CODE = layout.offsetof(10);
/* 102 */     MINOR_CODE = layout.offsetof(11);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XGraphicsExposeEvent(ByteBuffer container) {
/* 112 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 116 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 119 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 122 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 125 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 128 */     return ndisplay(address());
/*     */   } @NativeType("Drawable")
/*     */   public long drawable() {
/* 131 */     return ndrawable(address());
/*     */   } public int x() {
/* 133 */     return nx(address());
/*     */   } public int y() {
/* 135 */     return ny(address());
/*     */   } public int width() {
/* 137 */     return nwidth(address());
/*     */   } public int height() {
/* 139 */     return nheight(address());
/*     */   } public int count() {
/* 141 */     return ncount(address());
/*     */   } public int major_code() {
/* 143 */     return nmajor_code(address());
/*     */   } public int minor_code() {
/* 145 */     return nminor_code(address());
/*     */   }
/*     */   public XGraphicsExposeEvent type(int value) {
/* 148 */     ntype(address(), value); return this;
/*     */   } public XGraphicsExposeEvent serial(@NativeType("unsigned long") long value) {
/* 150 */     nserial(address(), value); return this;
/*     */   } public XGraphicsExposeEvent send_event(@NativeType("Bool") boolean value) {
/* 152 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XGraphicsExposeEvent display(@NativeType("Display *") long value) {
/* 154 */     ndisplay(address(), value); return this;
/*     */   } public XGraphicsExposeEvent drawable(@NativeType("Drawable") long value) {
/* 156 */     ndrawable(address(), value); return this;
/*     */   } public XGraphicsExposeEvent x(int value) {
/* 158 */     nx(address(), value); return this;
/*     */   } public XGraphicsExposeEvent y(int value) {
/* 160 */     ny(address(), value); return this;
/*     */   } public XGraphicsExposeEvent width(int value) {
/* 162 */     nwidth(address(), value); return this;
/*     */   } public XGraphicsExposeEvent height(int value) {
/* 164 */     nheight(address(), value); return this;
/*     */   } public XGraphicsExposeEvent count(int value) {
/* 166 */     ncount(address(), value); return this;
/*     */   } public XGraphicsExposeEvent major_code(int value) {
/* 168 */     nmajor_code(address(), value); return this;
/*     */   } public XGraphicsExposeEvent minor_code(int value) {
/* 170 */     nminor_code(address(), value); return this;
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
/*     */   public XGraphicsExposeEvent set(int type, long serial, boolean send_event, long display, long drawable, int x, int y, int width, int height, int count, int major_code, int minor_code) {
/* 187 */     type(type);
/* 188 */     serial(serial);
/* 189 */     send_event(send_event);
/* 190 */     display(display);
/* 191 */     drawable(drawable);
/* 192 */     x(x);
/* 193 */     y(y);
/* 194 */     width(width);
/* 195 */     height(height);
/* 196 */     count(count);
/* 197 */     major_code(major_code);
/* 198 */     minor_code(minor_code);
/*     */     
/* 200 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XGraphicsExposeEvent set(XGraphicsExposeEvent src) {
/* 211 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 212 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGraphicsExposeEvent malloc() {
/* 219 */     return (XGraphicsExposeEvent)wrap(XGraphicsExposeEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGraphicsExposeEvent calloc() {
/* 224 */     return (XGraphicsExposeEvent)wrap(XGraphicsExposeEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGraphicsExposeEvent create() {
/* 229 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 230 */     return (XGraphicsExposeEvent)wrap(XGraphicsExposeEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGraphicsExposeEvent create(long address) {
/* 235 */     return (XGraphicsExposeEvent)wrap(XGraphicsExposeEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XGraphicsExposeEvent createSafe(long address) {
/* 241 */     return (address == 0L) ? null : (XGraphicsExposeEvent)wrap(XGraphicsExposeEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 250 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 259 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 268 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 269 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 279 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 285 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGraphicsExposeEvent mallocStack() {
/* 292 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGraphicsExposeEvent callocStack() {
/* 297 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGraphicsExposeEvent mallocStack(MemoryStack stack) {
/* 306 */     return (XGraphicsExposeEvent)wrap(XGraphicsExposeEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGraphicsExposeEvent callocStack(MemoryStack stack) {
/* 315 */     return (XGraphicsExposeEvent)wrap(XGraphicsExposeEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 324 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 333 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 343 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 353 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 359 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 361 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 363 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 365 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long ndrawable(long struct) {
/* 367 */     return MemoryUtil.memGetCLong(struct + DRAWABLE);
/*     */   } public static int nx(long struct) {
/* 369 */     return UNSAFE.getInt(null, struct + X);
/*     */   } public static int ny(long struct) {
/* 371 */     return UNSAFE.getInt(null, struct + Y);
/*     */   } public static int nwidth(long struct) {
/* 373 */     return UNSAFE.getInt(null, struct + WIDTH);
/*     */   } public static int nheight(long struct) {
/* 375 */     return UNSAFE.getInt(null, struct + HEIGHT);
/*     */   } public static int ncount(long struct) {
/* 377 */     return UNSAFE.getInt(null, struct + COUNT);
/*     */   } public static int nmajor_code(long struct) {
/* 379 */     return UNSAFE.getInt(null, struct + MAJOR_CODE);
/*     */   } public static int nminor_code(long struct) {
/* 381 */     return UNSAFE.getInt(null, struct + MINOR_CODE);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 384 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 386 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 388 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 390 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void ndrawable(long struct, long value) {
/* 392 */     MemoryUtil.memPutCLong(struct + DRAWABLE, value);
/*     */   } public static void nx(long struct, int value) {
/* 394 */     UNSAFE.putInt(null, struct + X, value);
/*     */   } public static void ny(long struct, int value) {
/* 396 */     UNSAFE.putInt(null, struct + Y, value);
/*     */   } public static void nwidth(long struct, int value) {
/* 398 */     UNSAFE.putInt(null, struct + WIDTH, value);
/*     */   } public static void nheight(long struct, int value) {
/* 400 */     UNSAFE.putInt(null, struct + HEIGHT, value);
/*     */   } public static void ncount(long struct, int value) {
/* 402 */     UNSAFE.putInt(null, struct + COUNT, value);
/*     */   } public static void nmajor_code(long struct, int value) {
/* 404 */     UNSAFE.putInt(null, struct + MAJOR_CODE, value);
/*     */   } public static void nminor_code(long struct, int value) {
/* 406 */     UNSAFE.putInt(null, struct + MINOR_CODE, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 414 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 424 */     for (int i = 0; i < count; i++) {
/* 425 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XGraphicsExposeEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 434 */     private static final XGraphicsExposeEvent ELEMENT_FACTORY = XGraphicsExposeEvent.create(-1L);
/*     */ 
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
/* 446 */       super(container, container.remaining() / XGraphicsExposeEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 450 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 454 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 459 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XGraphicsExposeEvent getElementFactory() {
/* 464 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 468 */       return XGraphicsExposeEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 471 */       return XGraphicsExposeEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 474 */       return (XGraphicsExposeEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 477 */       return XGraphicsExposeEvent.ndisplay(address());
/*     */     } @NativeType("Drawable")
/*     */     public long drawable() {
/* 480 */       return XGraphicsExposeEvent.ndrawable(address());
/*     */     } public int x() {
/* 482 */       return XGraphicsExposeEvent.nx(address());
/*     */     } public int y() {
/* 484 */       return XGraphicsExposeEvent.ny(address());
/*     */     } public int width() {
/* 486 */       return XGraphicsExposeEvent.nwidth(address());
/*     */     } public int height() {
/* 488 */       return XGraphicsExposeEvent.nheight(address());
/*     */     } public int count() {
/* 490 */       return XGraphicsExposeEvent.ncount(address());
/*     */     } public int major_code() {
/* 492 */       return XGraphicsExposeEvent.nmajor_code(address());
/*     */     } public int minor_code() {
/* 494 */       return XGraphicsExposeEvent.nminor_code(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 497 */       XGraphicsExposeEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 499 */       XGraphicsExposeEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 501 */       XGraphicsExposeEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 503 */       XGraphicsExposeEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer drawable(@NativeType("Drawable") long value) {
/* 505 */       XGraphicsExposeEvent.ndrawable(address(), value); return this;
/*     */     } public Buffer x(int value) {
/* 507 */       XGraphicsExposeEvent.nx(address(), value); return this;
/*     */     } public Buffer y(int value) {
/* 509 */       XGraphicsExposeEvent.ny(address(), value); return this;
/*     */     } public Buffer width(int value) {
/* 511 */       XGraphicsExposeEvent.nwidth(address(), value); return this;
/*     */     } public Buffer height(int value) {
/* 513 */       XGraphicsExposeEvent.nheight(address(), value); return this;
/*     */     } public Buffer count(int value) {
/* 515 */       XGraphicsExposeEvent.ncount(address(), value); return this;
/*     */     } public Buffer major_code(int value) {
/* 517 */       XGraphicsExposeEvent.nmajor_code(address(), value); return this;
/*     */     } public Buffer minor_code(int value) {
/* 519 */       XGraphicsExposeEvent.nminor_code(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XGraphicsExposeEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */