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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class XCreateWindowEvent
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
/*     */   public static final int OVERRIDE_REDIRECT;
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
/*  86 */           __member(4), 
/*  87 */           __member(4), 
/*  88 */           __member(4), 
/*  89 */           __member(4), 
/*  90 */           __member(4) });
/*     */ 
/*     */     
/*  93 */     SIZEOF = layout.getSize();
/*  94 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  96 */     TYPE = layout.offsetof(0);
/*  97 */     SERIAL = layout.offsetof(1);
/*  98 */     SEND_EVENT = layout.offsetof(2);
/*  99 */     DISPLAY = layout.offsetof(3);
/* 100 */     PARENT = layout.offsetof(4);
/* 101 */     WINDOW = layout.offsetof(5);
/* 102 */     X = layout.offsetof(6);
/* 103 */     Y = layout.offsetof(7);
/* 104 */     WIDTH = layout.offsetof(8);
/* 105 */     HEIGHT = layout.offsetof(9);
/* 106 */     BORDER_WIDTH = layout.offsetof(10);
/* 107 */     OVERRIDE_REDIRECT = layout.offsetof(11);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XCreateWindowEvent(ByteBuffer container) {
/* 117 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 121 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 124 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 127 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 130 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 133 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long parent() {
/* 136 */     return nparent(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 139 */     return nwindow(address());
/*     */   } public int x() {
/* 141 */     return nx(address());
/*     */   } public int y() {
/* 143 */     return ny(address());
/*     */   } public int width() {
/* 145 */     return nwidth(address());
/*     */   } public int height() {
/* 147 */     return nheight(address());
/*     */   } public int border_width() {
/* 149 */     return nborder_width(address());
/*     */   } public int override_redirect() {
/* 151 */     return noverride_redirect(address());
/*     */   }
/*     */   public XCreateWindowEvent type(int value) {
/* 154 */     ntype(address(), value); return this;
/*     */   } public XCreateWindowEvent serial(@NativeType("unsigned long") long value) {
/* 156 */     nserial(address(), value); return this;
/*     */   } public XCreateWindowEvent send_event(@NativeType("Bool") boolean value) {
/* 158 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XCreateWindowEvent display(@NativeType("Display *") long value) {
/* 160 */     ndisplay(address(), value); return this;
/*     */   } public XCreateWindowEvent parent(@NativeType("Window") long value) {
/* 162 */     nparent(address(), value); return this;
/*     */   } public XCreateWindowEvent window(@NativeType("Window") long value) {
/* 164 */     nwindow(address(), value); return this;
/*     */   } public XCreateWindowEvent x(int value) {
/* 166 */     nx(address(), value); return this;
/*     */   } public XCreateWindowEvent y(int value) {
/* 168 */     ny(address(), value); return this;
/*     */   } public XCreateWindowEvent width(int value) {
/* 170 */     nwidth(address(), value); return this;
/*     */   } public XCreateWindowEvent height(int value) {
/* 172 */     nheight(address(), value); return this;
/*     */   } public XCreateWindowEvent border_width(int value) {
/* 174 */     nborder_width(address(), value); return this;
/*     */   } public XCreateWindowEvent override_redirect(int value) {
/* 176 */     noverride_redirect(address(), value); return this;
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
/*     */   public XCreateWindowEvent set(int type, long serial, boolean send_event, long display, long parent, long window, int x, int y, int width, int height, int border_width, int override_redirect) {
/* 193 */     type(type);
/* 194 */     serial(serial);
/* 195 */     send_event(send_event);
/* 196 */     display(display);
/* 197 */     parent(parent);
/* 198 */     window(window);
/* 199 */     x(x);
/* 200 */     y(y);
/* 201 */     width(width);
/* 202 */     height(height);
/* 203 */     border_width(border_width);
/* 204 */     override_redirect(override_redirect);
/*     */     
/* 206 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XCreateWindowEvent set(XCreateWindowEvent src) {
/* 217 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 218 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCreateWindowEvent malloc() {
/* 225 */     return (XCreateWindowEvent)wrap(XCreateWindowEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCreateWindowEvent calloc() {
/* 230 */     return (XCreateWindowEvent)wrap(XCreateWindowEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCreateWindowEvent create() {
/* 235 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 236 */     return (XCreateWindowEvent)wrap(XCreateWindowEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCreateWindowEvent create(long address) {
/* 241 */     return (XCreateWindowEvent)wrap(XCreateWindowEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XCreateWindowEvent createSafe(long address) {
/* 247 */     return (address == 0L) ? null : (XCreateWindowEvent)wrap(XCreateWindowEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 256 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 265 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 274 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 275 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 285 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 291 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCreateWindowEvent mallocStack() {
/* 298 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCreateWindowEvent callocStack() {
/* 303 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCreateWindowEvent mallocStack(MemoryStack stack) {
/* 312 */     return (XCreateWindowEvent)wrap(XCreateWindowEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCreateWindowEvent callocStack(MemoryStack stack) {
/* 321 */     return (XCreateWindowEvent)wrap(XCreateWindowEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 330 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 339 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 349 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 359 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 365 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 367 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 369 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 371 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nparent(long struct) {
/* 373 */     return MemoryUtil.memGetCLong(struct + PARENT);
/*     */   } public static long nwindow(long struct) {
/* 375 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static int nx(long struct) {
/* 377 */     return UNSAFE.getInt(null, struct + X);
/*     */   } public static int ny(long struct) {
/* 379 */     return UNSAFE.getInt(null, struct + Y);
/*     */   } public static int nwidth(long struct) {
/* 381 */     return UNSAFE.getInt(null, struct + WIDTH);
/*     */   } public static int nheight(long struct) {
/* 383 */     return UNSAFE.getInt(null, struct + HEIGHT);
/*     */   } public static int nborder_width(long struct) {
/* 385 */     return UNSAFE.getInt(null, struct + BORDER_WIDTH);
/*     */   } public static int noverride_redirect(long struct) {
/* 387 */     return UNSAFE.getInt(null, struct + OVERRIDE_REDIRECT);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 390 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 392 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 394 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 396 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nparent(long struct, long value) {
/* 398 */     MemoryUtil.memPutCLong(struct + PARENT, value);
/*     */   } public static void nwindow(long struct, long value) {
/* 400 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nx(long struct, int value) {
/* 402 */     UNSAFE.putInt(null, struct + X, value);
/*     */   } public static void ny(long struct, int value) {
/* 404 */     UNSAFE.putInt(null, struct + Y, value);
/*     */   } public static void nwidth(long struct, int value) {
/* 406 */     UNSAFE.putInt(null, struct + WIDTH, value);
/*     */   } public static void nheight(long struct, int value) {
/* 408 */     UNSAFE.putInt(null, struct + HEIGHT, value);
/*     */   } public static void nborder_width(long struct, int value) {
/* 410 */     UNSAFE.putInt(null, struct + BORDER_WIDTH, value);
/*     */   } public static void noverride_redirect(long struct, int value) {
/* 412 */     UNSAFE.putInt(null, struct + OVERRIDE_REDIRECT, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 420 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 430 */     for (int i = 0; i < count; i++) {
/* 431 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XCreateWindowEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 440 */     private static final XCreateWindowEvent ELEMENT_FACTORY = XCreateWindowEvent.create(-1L);
/*     */ 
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
/* 452 */       super(container, container.remaining() / XCreateWindowEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 456 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 460 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 465 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XCreateWindowEvent getElementFactory() {
/* 470 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 474 */       return XCreateWindowEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 477 */       return XCreateWindowEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 480 */       return (XCreateWindowEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 483 */       return XCreateWindowEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long parent() {
/* 486 */       return XCreateWindowEvent.nparent(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 489 */       return XCreateWindowEvent.nwindow(address());
/*     */     } public int x() {
/* 491 */       return XCreateWindowEvent.nx(address());
/*     */     } public int y() {
/* 493 */       return XCreateWindowEvent.ny(address());
/*     */     } public int width() {
/* 495 */       return XCreateWindowEvent.nwidth(address());
/*     */     } public int height() {
/* 497 */       return XCreateWindowEvent.nheight(address());
/*     */     } public int border_width() {
/* 499 */       return XCreateWindowEvent.nborder_width(address());
/*     */     } public int override_redirect() {
/* 501 */       return XCreateWindowEvent.noverride_redirect(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 504 */       XCreateWindowEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 506 */       XCreateWindowEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 508 */       XCreateWindowEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 510 */       XCreateWindowEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer parent(@NativeType("Window") long value) {
/* 512 */       XCreateWindowEvent.nparent(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 514 */       XCreateWindowEvent.nwindow(address(), value); return this;
/*     */     } public Buffer x(int value) {
/* 516 */       XCreateWindowEvent.nx(address(), value); return this;
/*     */     } public Buffer y(int value) {
/* 518 */       XCreateWindowEvent.ny(address(), value); return this;
/*     */     } public Buffer width(int value) {
/* 520 */       XCreateWindowEvent.nwidth(address(), value); return this;
/*     */     } public Buffer height(int value) {
/* 522 */       XCreateWindowEvent.nheight(address(), value); return this;
/*     */     } public Buffer border_width(int value) {
/* 524 */       XCreateWindowEvent.nborder_width(address(), value); return this;
/*     */     } public Buffer override_redirect(int value) {
/* 526 */       XCreateWindowEvent.noverride_redirect(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XCreateWindowEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */