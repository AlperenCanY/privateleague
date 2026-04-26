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
/*     */ public class XConfigureEvent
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
/*     */   public static final int X;
/*     */   public static final int Y;
/*     */   public static final int WIDTH;
/*     */   public static final int HEIGHT;
/*     */   public static final int BORDER_WIDTH;
/*     */   public static final int ABOVE;
/*     */   public static final int OVERRIDE_REDIRECT;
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
/*  84 */           __member(CLONG_SIZE), 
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
/*  95 */     WINDOW = layout.offsetof(4);
/*  96 */     X = layout.offsetof(5);
/*  97 */     Y = layout.offsetof(6);
/*  98 */     WIDTH = layout.offsetof(7);
/*  99 */     HEIGHT = layout.offsetof(8);
/* 100 */     BORDER_WIDTH = layout.offsetof(9);
/* 101 */     ABOVE = layout.offsetof(10);
/* 102 */     OVERRIDE_REDIRECT = layout.offsetof(11);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XConfigureEvent(ByteBuffer container) {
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
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 131 */     return nwindow(address());
/*     */   } public int x() {
/* 133 */     return nx(address());
/*     */   } public int y() {
/* 135 */     return ny(address());
/*     */   } public int width() {
/* 137 */     return nwidth(address());
/*     */   } public int height() {
/* 139 */     return nheight(address());
/*     */   } public int border_width() {
/* 141 */     return nborder_width(address());
/*     */   } @NativeType("Window")
/*     */   public long above() {
/* 144 */     return nabove(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean override_redirect() {
/* 147 */     return (noverride_redirect(address()) != 0);
/*     */   }
/*     */   public XConfigureEvent type(int value) {
/* 150 */     ntype(address(), value); return this;
/*     */   } public XConfigureEvent serial(@NativeType("unsigned long") long value) {
/* 152 */     nserial(address(), value); return this;
/*     */   } public XConfigureEvent send_event(@NativeType("Bool") boolean value) {
/* 154 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XConfigureEvent display(@NativeType("Display *") long value) {
/* 156 */     ndisplay(address(), value); return this;
/*     */   } public XConfigureEvent window(@NativeType("Window") long value) {
/* 158 */     nwindow(address(), value); return this;
/*     */   } public XConfigureEvent x(int value) {
/* 160 */     nx(address(), value); return this;
/*     */   } public XConfigureEvent y(int value) {
/* 162 */     ny(address(), value); return this;
/*     */   } public XConfigureEvent width(int value) {
/* 164 */     nwidth(address(), value); return this;
/*     */   } public XConfigureEvent height(int value) {
/* 166 */     nheight(address(), value); return this;
/*     */   } public XConfigureEvent border_width(int value) {
/* 168 */     nborder_width(address(), value); return this;
/*     */   } public XConfigureEvent above(@NativeType("Window") long value) {
/* 170 */     nabove(address(), value); return this;
/*     */   } public XConfigureEvent override_redirect(@NativeType("Bool") boolean value) {
/* 172 */     noverride_redirect(address(), value ? 1 : 0); return this;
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
/*     */   public XConfigureEvent set(int type, long serial, boolean send_event, long display, long window, int x, int y, int width, int height, int border_width, long above, boolean override_redirect) {
/* 189 */     type(type);
/* 190 */     serial(serial);
/* 191 */     send_event(send_event);
/* 192 */     display(display);
/* 193 */     window(window);
/* 194 */     x(x);
/* 195 */     y(y);
/* 196 */     width(width);
/* 197 */     height(height);
/* 198 */     border_width(border_width);
/* 199 */     above(above);
/* 200 */     override_redirect(override_redirect);
/*     */     
/* 202 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XConfigureEvent set(XConfigureEvent src) {
/* 213 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 214 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XConfigureEvent malloc() {
/* 221 */     return (XConfigureEvent)wrap(XConfigureEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XConfigureEvent calloc() {
/* 226 */     return (XConfigureEvent)wrap(XConfigureEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XConfigureEvent create() {
/* 231 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 232 */     return (XConfigureEvent)wrap(XConfigureEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XConfigureEvent create(long address) {
/* 237 */     return (XConfigureEvent)wrap(XConfigureEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XConfigureEvent createSafe(long address) {
/* 243 */     return (address == 0L) ? null : (XConfigureEvent)wrap(XConfigureEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 252 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 261 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 270 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 271 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 281 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 287 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XConfigureEvent mallocStack() {
/* 294 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XConfigureEvent callocStack() {
/* 299 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XConfigureEvent mallocStack(MemoryStack stack) {
/* 308 */     return (XConfigureEvent)wrap(XConfigureEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XConfigureEvent callocStack(MemoryStack stack) {
/* 317 */     return (XConfigureEvent)wrap(XConfigureEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 326 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 335 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 345 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 355 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 361 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 363 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 365 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 367 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nwindow(long struct) {
/* 369 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static int nx(long struct) {
/* 371 */     return UNSAFE.getInt(null, struct + X);
/*     */   } public static int ny(long struct) {
/* 373 */     return UNSAFE.getInt(null, struct + Y);
/*     */   } public static int nwidth(long struct) {
/* 375 */     return UNSAFE.getInt(null, struct + WIDTH);
/*     */   } public static int nheight(long struct) {
/* 377 */     return UNSAFE.getInt(null, struct + HEIGHT);
/*     */   } public static int nborder_width(long struct) {
/* 379 */     return UNSAFE.getInt(null, struct + BORDER_WIDTH);
/*     */   } public static long nabove(long struct) {
/* 381 */     return MemoryUtil.memGetCLong(struct + ABOVE);
/*     */   } public static int noverride_redirect(long struct) {
/* 383 */     return UNSAFE.getInt(null, struct + OVERRIDE_REDIRECT);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 386 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 388 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 390 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 392 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nwindow(long struct, long value) {
/* 394 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nx(long struct, int value) {
/* 396 */     UNSAFE.putInt(null, struct + X, value);
/*     */   } public static void ny(long struct, int value) {
/* 398 */     UNSAFE.putInt(null, struct + Y, value);
/*     */   } public static void nwidth(long struct, int value) {
/* 400 */     UNSAFE.putInt(null, struct + WIDTH, value);
/*     */   } public static void nheight(long struct, int value) {
/* 402 */     UNSAFE.putInt(null, struct + HEIGHT, value);
/*     */   } public static void nborder_width(long struct, int value) {
/* 404 */     UNSAFE.putInt(null, struct + BORDER_WIDTH, value);
/*     */   } public static void nabove(long struct, long value) {
/* 406 */     MemoryUtil.memPutCLong(struct + ABOVE, value);
/*     */   } public static void noverride_redirect(long struct, int value) {
/* 408 */     UNSAFE.putInt(null, struct + OVERRIDE_REDIRECT, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 416 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 426 */     for (int i = 0; i < count; i++) {
/* 427 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XConfigureEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 436 */     private static final XConfigureEvent ELEMENT_FACTORY = XConfigureEvent.create(-1L);
/*     */ 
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
/* 448 */       super(container, container.remaining() / XConfigureEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 452 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 456 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 461 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XConfigureEvent getElementFactory() {
/* 466 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 470 */       return XConfigureEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 473 */       return XConfigureEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 476 */       return (XConfigureEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 479 */       return XConfigureEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 482 */       return XConfigureEvent.nwindow(address());
/*     */     } public int x() {
/* 484 */       return XConfigureEvent.nx(address());
/*     */     } public int y() {
/* 486 */       return XConfigureEvent.ny(address());
/*     */     } public int width() {
/* 488 */       return XConfigureEvent.nwidth(address());
/*     */     } public int height() {
/* 490 */       return XConfigureEvent.nheight(address());
/*     */     } public int border_width() {
/* 492 */       return XConfigureEvent.nborder_width(address());
/*     */     } @NativeType("Window")
/*     */     public long above() {
/* 495 */       return XConfigureEvent.nabove(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean override_redirect() {
/* 498 */       return (XConfigureEvent.noverride_redirect(address()) != 0);
/*     */     }
/*     */     public Buffer type(int value) {
/* 501 */       XConfigureEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 503 */       XConfigureEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 505 */       XConfigureEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 507 */       XConfigureEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 509 */       XConfigureEvent.nwindow(address(), value); return this;
/*     */     } public Buffer x(int value) {
/* 511 */       XConfigureEvent.nx(address(), value); return this;
/*     */     } public Buffer y(int value) {
/* 513 */       XConfigureEvent.ny(address(), value); return this;
/*     */     } public Buffer width(int value) {
/* 515 */       XConfigureEvent.nwidth(address(), value); return this;
/*     */     } public Buffer height(int value) {
/* 517 */       XConfigureEvent.nheight(address(), value); return this;
/*     */     } public Buffer border_width(int value) {
/* 519 */       XConfigureEvent.nborder_width(address(), value); return this;
/*     */     } public Buffer above(@NativeType("Window") long value) {
/* 521 */       XConfigureEvent.nabove(address(), value); return this;
/*     */     } public Buffer override_redirect(@NativeType("Bool") boolean value) {
/* 523 */       XConfigureEvent.noverride_redirect(address(), value ? 1 : 0); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XConfigureEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */