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
/*     */ public class XConfigureRequestEvent
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int TYPE;
/*     */   public static final int SERIAL;
/*     */   public static final int SEND_EVENT;
/*     */   public static final int DISPLAY;
/*     */   public static final int PARENT;
/*     */   public static final int WINDOW;
/*     */   public static final int X;
/*     */   public static final int Y;
/*     */   public static final int WIDTH;
/*     */   public static final int HEIGHT;
/*     */   public static final int BORDER_WIDTH;
/*     */   public static final int ABOVE;
/*     */   public static final int DETAIL;
/*     */   public static final int VALUE_MASK;
/*     */   
/*     */   static {
/*  75 */     Struct.Layout layout = __struct(new Struct.Member[] { 
/*  76 */           __member(4), 
/*  77 */           __member(CLONG_SIZE), 
/*  78 */           __member(4), 
/*  79 */           __member(POINTER_SIZE), 
/*  80 */           __member(CLONG_SIZE), 
/*  81 */           __member(CLONG_SIZE), 
/*  82 */           __member(4), 
/*  83 */           __member(4), 
/*  84 */           __member(4), 
/*  85 */           __member(4), 
/*  86 */           __member(4), 
/*  87 */           __member(CLONG_SIZE), 
/*  88 */           __member(4), 
/*  89 */           __member(CLONG_SIZE) });
/*     */ 
/*     */     
/*  92 */     SIZEOF = layout.getSize();
/*  93 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  95 */     TYPE = layout.offsetof(0);
/*  96 */     SERIAL = layout.offsetof(1);
/*  97 */     SEND_EVENT = layout.offsetof(2);
/*  98 */     DISPLAY = layout.offsetof(3);
/*  99 */     PARENT = layout.offsetof(4);
/* 100 */     WINDOW = layout.offsetof(5);
/* 101 */     X = layout.offsetof(6);
/* 102 */     Y = layout.offsetof(7);
/* 103 */     WIDTH = layout.offsetof(8);
/* 104 */     HEIGHT = layout.offsetof(9);
/* 105 */     BORDER_WIDTH = layout.offsetof(10);
/* 106 */     ABOVE = layout.offsetof(11);
/* 107 */     DETAIL = layout.offsetof(12);
/* 108 */     VALUE_MASK = layout.offsetof(13);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XConfigureRequestEvent(ByteBuffer container) {
/* 118 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 122 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 125 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 128 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 131 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 134 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long parent() {
/* 137 */     return nparent(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 140 */     return nwindow(address());
/*     */   } public int x() {
/* 142 */     return nx(address());
/*     */   } public int y() {
/* 144 */     return ny(address());
/*     */   } public int width() {
/* 146 */     return nwidth(address());
/*     */   } public int height() {
/* 148 */     return nheight(address());
/*     */   } public int border_width() {
/* 150 */     return nborder_width(address());
/*     */   } @NativeType("Window")
/*     */   public long above() {
/* 153 */     return nabove(address());
/*     */   } public int detail() {
/* 155 */     return ndetail(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long value_mask() {
/* 158 */     return nvalue_mask(address());
/*     */   }
/*     */   public XConfigureRequestEvent type(int value) {
/* 161 */     ntype(address(), value); return this;
/*     */   } public XConfigureRequestEvent serial(@NativeType("unsigned long") long value) {
/* 163 */     nserial(address(), value); return this;
/*     */   } public XConfigureRequestEvent send_event(@NativeType("Bool") boolean value) {
/* 165 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XConfigureRequestEvent display(@NativeType("Display *") long value) {
/* 167 */     ndisplay(address(), value); return this;
/*     */   } public XConfigureRequestEvent parent(@NativeType("Window") long value) {
/* 169 */     nparent(address(), value); return this;
/*     */   } public XConfigureRequestEvent window(@NativeType("Window") long value) {
/* 171 */     nwindow(address(), value); return this;
/*     */   } public XConfigureRequestEvent x(int value) {
/* 173 */     nx(address(), value); return this;
/*     */   } public XConfigureRequestEvent y(int value) {
/* 175 */     ny(address(), value); return this;
/*     */   } public XConfigureRequestEvent width(int value) {
/* 177 */     nwidth(address(), value); return this;
/*     */   } public XConfigureRequestEvent height(int value) {
/* 179 */     nheight(address(), value); return this;
/*     */   } public XConfigureRequestEvent border_width(int value) {
/* 181 */     nborder_width(address(), value); return this;
/*     */   } public XConfigureRequestEvent above(@NativeType("Window") long value) {
/* 183 */     nabove(address(), value); return this;
/*     */   } public XConfigureRequestEvent detail(int value) {
/* 185 */     ndetail(address(), value); return this;
/*     */   } public XConfigureRequestEvent value_mask(@NativeType("unsigned long") long value) {
/* 187 */     nvalue_mask(address(), value); return this;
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
/*     */   public XConfigureRequestEvent set(int type, long serial, boolean send_event, long display, long parent, long window, int x, int y, int width, int height, int border_width, long above, int detail, long value_mask) {
/* 206 */     type(type);
/* 207 */     serial(serial);
/* 208 */     send_event(send_event);
/* 209 */     display(display);
/* 210 */     parent(parent);
/* 211 */     window(window);
/* 212 */     x(x);
/* 213 */     y(y);
/* 214 */     width(width);
/* 215 */     height(height);
/* 216 */     border_width(border_width);
/* 217 */     above(above);
/* 218 */     detail(detail);
/* 219 */     value_mask(value_mask);
/*     */     
/* 221 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XConfigureRequestEvent set(XConfigureRequestEvent src) {
/* 232 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 233 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XConfigureRequestEvent malloc() {
/* 240 */     return (XConfigureRequestEvent)wrap(XConfigureRequestEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XConfigureRequestEvent calloc() {
/* 245 */     return (XConfigureRequestEvent)wrap(XConfigureRequestEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XConfigureRequestEvent create() {
/* 250 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 251 */     return (XConfigureRequestEvent)wrap(XConfigureRequestEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XConfigureRequestEvent create(long address) {
/* 256 */     return (XConfigureRequestEvent)wrap(XConfigureRequestEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XConfigureRequestEvent createSafe(long address) {
/* 262 */     return (address == 0L) ? null : (XConfigureRequestEvent)wrap(XConfigureRequestEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 271 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 280 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 289 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 290 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 300 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 306 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XConfigureRequestEvent mallocStack() {
/* 313 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XConfigureRequestEvent callocStack() {
/* 318 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XConfigureRequestEvent mallocStack(MemoryStack stack) {
/* 327 */     return (XConfigureRequestEvent)wrap(XConfigureRequestEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XConfigureRequestEvent callocStack(MemoryStack stack) {
/* 336 */     return (XConfigureRequestEvent)wrap(XConfigureRequestEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 345 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 354 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 364 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 374 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 380 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 382 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 384 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 386 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nparent(long struct) {
/* 388 */     return MemoryUtil.memGetCLong(struct + PARENT);
/*     */   } public static long nwindow(long struct) {
/* 390 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static int nx(long struct) {
/* 392 */     return UNSAFE.getInt(null, struct + X);
/*     */   } public static int ny(long struct) {
/* 394 */     return UNSAFE.getInt(null, struct + Y);
/*     */   } public static int nwidth(long struct) {
/* 396 */     return UNSAFE.getInt(null, struct + WIDTH);
/*     */   } public static int nheight(long struct) {
/* 398 */     return UNSAFE.getInt(null, struct + HEIGHT);
/*     */   } public static int nborder_width(long struct) {
/* 400 */     return UNSAFE.getInt(null, struct + BORDER_WIDTH);
/*     */   } public static long nabove(long struct) {
/* 402 */     return MemoryUtil.memGetCLong(struct + ABOVE);
/*     */   } public static int ndetail(long struct) {
/* 404 */     return UNSAFE.getInt(null, struct + DETAIL);
/*     */   } public static long nvalue_mask(long struct) {
/* 406 */     return MemoryUtil.memGetCLong(struct + VALUE_MASK);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 409 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 411 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 413 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 415 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nparent(long struct, long value) {
/* 417 */     MemoryUtil.memPutCLong(struct + PARENT, value);
/*     */   } public static void nwindow(long struct, long value) {
/* 419 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nx(long struct, int value) {
/* 421 */     UNSAFE.putInt(null, struct + X, value);
/*     */   } public static void ny(long struct, int value) {
/* 423 */     UNSAFE.putInt(null, struct + Y, value);
/*     */   } public static void nwidth(long struct, int value) {
/* 425 */     UNSAFE.putInt(null, struct + WIDTH, value);
/*     */   } public static void nheight(long struct, int value) {
/* 427 */     UNSAFE.putInt(null, struct + HEIGHT, value);
/*     */   } public static void nborder_width(long struct, int value) {
/* 429 */     UNSAFE.putInt(null, struct + BORDER_WIDTH, value);
/*     */   } public static void nabove(long struct, long value) {
/* 431 */     MemoryUtil.memPutCLong(struct + ABOVE, value);
/*     */   } public static void ndetail(long struct, int value) {
/* 433 */     UNSAFE.putInt(null, struct + DETAIL, value);
/*     */   } public static void nvalue_mask(long struct, long value) {
/* 435 */     MemoryUtil.memPutCLong(struct + VALUE_MASK, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 443 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 453 */     for (int i = 0; i < count; i++) {
/* 454 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XConfigureRequestEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 463 */     private static final XConfigureRequestEvent ELEMENT_FACTORY = XConfigureRequestEvent.create(-1L);
/*     */ 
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
/* 475 */       super(container, container.remaining() / XConfigureRequestEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 479 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 483 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 488 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XConfigureRequestEvent getElementFactory() {
/* 493 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 497 */       return XConfigureRequestEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 500 */       return XConfigureRequestEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 503 */       return (XConfigureRequestEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 506 */       return XConfigureRequestEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long parent() {
/* 509 */       return XConfigureRequestEvent.nparent(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 512 */       return XConfigureRequestEvent.nwindow(address());
/*     */     } public int x() {
/* 514 */       return XConfigureRequestEvent.nx(address());
/*     */     } public int y() {
/* 516 */       return XConfigureRequestEvent.ny(address());
/*     */     } public int width() {
/* 518 */       return XConfigureRequestEvent.nwidth(address());
/*     */     } public int height() {
/* 520 */       return XConfigureRequestEvent.nheight(address());
/*     */     } public int border_width() {
/* 522 */       return XConfigureRequestEvent.nborder_width(address());
/*     */     } @NativeType("Window")
/*     */     public long above() {
/* 525 */       return XConfigureRequestEvent.nabove(address());
/*     */     } public int detail() {
/* 527 */       return XConfigureRequestEvent.ndetail(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long value_mask() {
/* 530 */       return XConfigureRequestEvent.nvalue_mask(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 533 */       XConfigureRequestEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 535 */       XConfigureRequestEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 537 */       XConfigureRequestEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 539 */       XConfigureRequestEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer parent(@NativeType("Window") long value) {
/* 541 */       XConfigureRequestEvent.nparent(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 543 */       XConfigureRequestEvent.nwindow(address(), value); return this;
/*     */     } public Buffer x(int value) {
/* 545 */       XConfigureRequestEvent.nx(address(), value); return this;
/*     */     } public Buffer y(int value) {
/* 547 */       XConfigureRequestEvent.ny(address(), value); return this;
/*     */     } public Buffer width(int value) {
/* 549 */       XConfigureRequestEvent.nwidth(address(), value); return this;
/*     */     } public Buffer height(int value) {
/* 551 */       XConfigureRequestEvent.nheight(address(), value); return this;
/*     */     } public Buffer border_width(int value) {
/* 553 */       XConfigureRequestEvent.nborder_width(address(), value); return this;
/*     */     } public Buffer above(@NativeType("Window") long value) {
/* 555 */       XConfigureRequestEvent.nabove(address(), value); return this;
/*     */     } public Buffer detail(int value) {
/* 557 */       XConfigureRequestEvent.ndetail(address(), value); return this;
/*     */     } public Buffer value_mask(@NativeType("unsigned long") long value) {
/* 559 */       XConfigureRequestEvent.nvalue_mask(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XConfigureRequestEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */