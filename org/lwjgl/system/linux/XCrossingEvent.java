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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class XCrossingEvent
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
/*     */   public static final int ROOT;
/*     */   public static final int SUBWINDOW;
/*     */   public static final int TIME;
/*     */   public static final int X;
/*     */   public static final int Y;
/*     */   public static final int X_ROOT;
/*     */   public static final int Y_ROOT;
/*     */   public static final int MODE;
/*     */   public static final int DETAIL;
/*     */   public static final int SAME_SCREEN;
/*     */   public static final int FOCUS;
/*     */   public static final int STATE;
/*     */   
/*     */   static {
/*  93 */     Struct.Layout layout = __struct(new Struct.Member[] { 
/*  94 */           __member(4), 
/*  95 */           __member(CLONG_SIZE), 
/*  96 */           __member(4), 
/*  97 */           __member(POINTER_SIZE), 
/*  98 */           __member(CLONG_SIZE), 
/*  99 */           __member(CLONG_SIZE), 
/* 100 */           __member(CLONG_SIZE), 
/* 101 */           __member(CLONG_SIZE), 
/* 102 */           __member(4), 
/* 103 */           __member(4), 
/* 104 */           __member(4), 
/* 105 */           __member(4), 
/* 106 */           __member(4), 
/* 107 */           __member(4), 
/* 108 */           __member(4), 
/* 109 */           __member(4), 
/* 110 */           __member(4) });
/*     */ 
/*     */     
/* 113 */     SIZEOF = layout.getSize();
/* 114 */     ALIGNOF = layout.getAlignment();
/*     */     
/* 116 */     TYPE = layout.offsetof(0);
/* 117 */     SERIAL = layout.offsetof(1);
/* 118 */     SEND_EVENT = layout.offsetof(2);
/* 119 */     DISPLAY = layout.offsetof(3);
/* 120 */     WINDOW = layout.offsetof(4);
/* 121 */     ROOT = layout.offsetof(5);
/* 122 */     SUBWINDOW = layout.offsetof(6);
/* 123 */     TIME = layout.offsetof(7);
/* 124 */     X = layout.offsetof(8);
/* 125 */     Y = layout.offsetof(9);
/* 126 */     X_ROOT = layout.offsetof(10);
/* 127 */     Y_ROOT = layout.offsetof(11);
/* 128 */     MODE = layout.offsetof(12);
/* 129 */     DETAIL = layout.offsetof(13);
/* 130 */     SAME_SCREEN = layout.offsetof(14);
/* 131 */     FOCUS = layout.offsetof(15);
/* 132 */     STATE = layout.offsetof(16);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XCrossingEvent(ByteBuffer container) {
/* 142 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 146 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 149 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 152 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 155 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 158 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 161 */     return nwindow(address());
/*     */   } @NativeType("Window")
/*     */   public long root() {
/* 164 */     return nroot(address());
/*     */   } @NativeType("Window")
/*     */   public long subwindow() {
/* 167 */     return nsubwindow(address());
/*     */   } @NativeType("Time")
/*     */   public long time() {
/* 170 */     return ntime(address());
/*     */   } public int x() {
/* 172 */     return nx(address());
/*     */   } public int y() {
/* 174 */     return ny(address());
/*     */   } public int x_root() {
/* 176 */     return nx_root(address());
/*     */   } public int y_root() {
/* 178 */     return ny_root(address());
/*     */   } public int mode() {
/* 180 */     return nmode(address());
/*     */   } public int detail() {
/* 182 */     return ndetail(address());
/*     */   } public int same_screen() {
/* 184 */     return nsame_screen(address());
/*     */   } public int focus() {
/* 186 */     return nfocus(address());
/*     */   } @NativeType("unsigned int")
/*     */   public int state() {
/* 189 */     return nstate(address());
/*     */   }
/*     */   public XCrossingEvent type(int value) {
/* 192 */     ntype(address(), value); return this;
/*     */   } public XCrossingEvent serial(@NativeType("unsigned long") long value) {
/* 194 */     nserial(address(), value); return this;
/*     */   } public XCrossingEvent send_event(@NativeType("Bool") boolean value) {
/* 196 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XCrossingEvent display(@NativeType("Display *") long value) {
/* 198 */     ndisplay(address(), value); return this;
/*     */   } public XCrossingEvent window(@NativeType("Window") long value) {
/* 200 */     nwindow(address(), value); return this;
/*     */   } public XCrossingEvent root(@NativeType("Window") long value) {
/* 202 */     nroot(address(), value); return this;
/*     */   } public XCrossingEvent subwindow(@NativeType("Window") long value) {
/* 204 */     nsubwindow(address(), value); return this;
/*     */   } public XCrossingEvent time(@NativeType("Time") long value) {
/* 206 */     ntime(address(), value); return this;
/*     */   } public XCrossingEvent x(int value) {
/* 208 */     nx(address(), value); return this;
/*     */   } public XCrossingEvent y(int value) {
/* 210 */     ny(address(), value); return this;
/*     */   } public XCrossingEvent x_root(int value) {
/* 212 */     nx_root(address(), value); return this;
/*     */   } public XCrossingEvent y_root(int value) {
/* 214 */     ny_root(address(), value); return this;
/*     */   } public XCrossingEvent mode(int value) {
/* 216 */     nmode(address(), value); return this;
/*     */   } public XCrossingEvent detail(int value) {
/* 218 */     ndetail(address(), value); return this;
/*     */   } public XCrossingEvent same_screen(int value) {
/* 220 */     nsame_screen(address(), value); return this;
/*     */   } public XCrossingEvent focus(int value) {
/* 222 */     nfocus(address(), value); return this;
/*     */   } public XCrossingEvent state(@NativeType("unsigned int") int value) {
/* 224 */     nstate(address(), value); return this;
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
/*     */   public XCrossingEvent set(int type, long serial, boolean send_event, long display, long window, long root, long subwindow, long time, int x, int y, int x_root, int y_root, int mode, int detail, int same_screen, int focus, int state) {
/* 246 */     type(type);
/* 247 */     serial(serial);
/* 248 */     send_event(send_event);
/* 249 */     display(display);
/* 250 */     window(window);
/* 251 */     root(root);
/* 252 */     subwindow(subwindow);
/* 253 */     time(time);
/* 254 */     x(x);
/* 255 */     y(y);
/* 256 */     x_root(x_root);
/* 257 */     y_root(y_root);
/* 258 */     mode(mode);
/* 259 */     detail(detail);
/* 260 */     same_screen(same_screen);
/* 261 */     focus(focus);
/* 262 */     state(state);
/*     */     
/* 264 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XCrossingEvent set(XCrossingEvent src) {
/* 275 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 276 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCrossingEvent malloc() {
/* 283 */     return (XCrossingEvent)wrap(XCrossingEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCrossingEvent calloc() {
/* 288 */     return (XCrossingEvent)wrap(XCrossingEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCrossingEvent create() {
/* 293 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 294 */     return (XCrossingEvent)wrap(XCrossingEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCrossingEvent create(long address) {
/* 299 */     return (XCrossingEvent)wrap(XCrossingEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XCrossingEvent createSafe(long address) {
/* 305 */     return (address == 0L) ? null : (XCrossingEvent)wrap(XCrossingEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 314 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 323 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 332 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 333 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 343 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 349 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCrossingEvent mallocStack() {
/* 356 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCrossingEvent callocStack() {
/* 361 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCrossingEvent mallocStack(MemoryStack stack) {
/* 370 */     return (XCrossingEvent)wrap(XCrossingEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCrossingEvent callocStack(MemoryStack stack) {
/* 379 */     return (XCrossingEvent)wrap(XCrossingEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 388 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 397 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 407 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 417 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 423 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 425 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 427 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 429 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nwindow(long struct) {
/* 431 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static long nroot(long struct) {
/* 433 */     return MemoryUtil.memGetCLong(struct + ROOT);
/*     */   } public static long nsubwindow(long struct) {
/* 435 */     return MemoryUtil.memGetCLong(struct + SUBWINDOW);
/*     */   } public static long ntime(long struct) {
/* 437 */     return MemoryUtil.memGetCLong(struct + TIME);
/*     */   } public static int nx(long struct) {
/* 439 */     return UNSAFE.getInt(null, struct + X);
/*     */   } public static int ny(long struct) {
/* 441 */     return UNSAFE.getInt(null, struct + Y);
/*     */   } public static int nx_root(long struct) {
/* 443 */     return UNSAFE.getInt(null, struct + X_ROOT);
/*     */   } public static int ny_root(long struct) {
/* 445 */     return UNSAFE.getInt(null, struct + Y_ROOT);
/*     */   } public static int nmode(long struct) {
/* 447 */     return UNSAFE.getInt(null, struct + MODE);
/*     */   } public static int ndetail(long struct) {
/* 449 */     return UNSAFE.getInt(null, struct + DETAIL);
/*     */   } public static int nsame_screen(long struct) {
/* 451 */     return UNSAFE.getInt(null, struct + SAME_SCREEN);
/*     */   } public static int nfocus(long struct) {
/* 453 */     return UNSAFE.getInt(null, struct + FOCUS);
/*     */   } public static int nstate(long struct) {
/* 455 */     return UNSAFE.getInt(null, struct + STATE);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 458 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 460 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 462 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 464 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nwindow(long struct, long value) {
/* 466 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nroot(long struct, long value) {
/* 468 */     MemoryUtil.memPutCLong(struct + ROOT, value);
/*     */   } public static void nsubwindow(long struct, long value) {
/* 470 */     MemoryUtil.memPutCLong(struct + SUBWINDOW, value);
/*     */   } public static void ntime(long struct, long value) {
/* 472 */     MemoryUtil.memPutCLong(struct + TIME, value);
/*     */   } public static void nx(long struct, int value) {
/* 474 */     UNSAFE.putInt(null, struct + X, value);
/*     */   } public static void ny(long struct, int value) {
/* 476 */     UNSAFE.putInt(null, struct + Y, value);
/*     */   } public static void nx_root(long struct, int value) {
/* 478 */     UNSAFE.putInt(null, struct + X_ROOT, value);
/*     */   } public static void ny_root(long struct, int value) {
/* 480 */     UNSAFE.putInt(null, struct + Y_ROOT, value);
/*     */   } public static void nmode(long struct, int value) {
/* 482 */     UNSAFE.putInt(null, struct + MODE, value);
/*     */   } public static void ndetail(long struct, int value) {
/* 484 */     UNSAFE.putInt(null, struct + DETAIL, value);
/*     */   } public static void nsame_screen(long struct, int value) {
/* 486 */     UNSAFE.putInt(null, struct + SAME_SCREEN, value);
/*     */   } public static void nfocus(long struct, int value) {
/* 488 */     UNSAFE.putInt(null, struct + FOCUS, value);
/*     */   } public static void nstate(long struct, int value) {
/* 490 */     UNSAFE.putInt(null, struct + STATE, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 498 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 508 */     for (int i = 0; i < count; i++) {
/* 509 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XCrossingEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 518 */     private static final XCrossingEvent ELEMENT_FACTORY = XCrossingEvent.create(-1L);
/*     */ 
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
/* 530 */       super(container, container.remaining() / XCrossingEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 534 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 538 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 543 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XCrossingEvent getElementFactory() {
/* 548 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 552 */       return XCrossingEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 555 */       return XCrossingEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 558 */       return (XCrossingEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 561 */       return XCrossingEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 564 */       return XCrossingEvent.nwindow(address());
/*     */     } @NativeType("Window")
/*     */     public long root() {
/* 567 */       return XCrossingEvent.nroot(address());
/*     */     } @NativeType("Window")
/*     */     public long subwindow() {
/* 570 */       return XCrossingEvent.nsubwindow(address());
/*     */     } @NativeType("Time")
/*     */     public long time() {
/* 573 */       return XCrossingEvent.ntime(address());
/*     */     } public int x() {
/* 575 */       return XCrossingEvent.nx(address());
/*     */     } public int y() {
/* 577 */       return XCrossingEvent.ny(address());
/*     */     } public int x_root() {
/* 579 */       return XCrossingEvent.nx_root(address());
/*     */     } public int y_root() {
/* 581 */       return XCrossingEvent.ny_root(address());
/*     */     } public int mode() {
/* 583 */       return XCrossingEvent.nmode(address());
/*     */     } public int detail() {
/* 585 */       return XCrossingEvent.ndetail(address());
/*     */     } public int same_screen() {
/* 587 */       return XCrossingEvent.nsame_screen(address());
/*     */     } public int focus() {
/* 589 */       return XCrossingEvent.nfocus(address());
/*     */     } @NativeType("unsigned int")
/*     */     public int state() {
/* 592 */       return XCrossingEvent.nstate(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 595 */       XCrossingEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 597 */       XCrossingEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 599 */       XCrossingEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 601 */       XCrossingEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 603 */       XCrossingEvent.nwindow(address(), value); return this;
/*     */     } public Buffer root(@NativeType("Window") long value) {
/* 605 */       XCrossingEvent.nroot(address(), value); return this;
/*     */     } public Buffer subwindow(@NativeType("Window") long value) {
/* 607 */       XCrossingEvent.nsubwindow(address(), value); return this;
/*     */     } public Buffer time(@NativeType("Time") long value) {
/* 609 */       XCrossingEvent.ntime(address(), value); return this;
/*     */     } public Buffer x(int value) {
/* 611 */       XCrossingEvent.nx(address(), value); return this;
/*     */     } public Buffer y(int value) {
/* 613 */       XCrossingEvent.ny(address(), value); return this;
/*     */     } public Buffer x_root(int value) {
/* 615 */       XCrossingEvent.nx_root(address(), value); return this;
/*     */     } public Buffer y_root(int value) {
/* 617 */       XCrossingEvent.ny_root(address(), value); return this;
/*     */     } public Buffer mode(int value) {
/* 619 */       XCrossingEvent.nmode(address(), value); return this;
/*     */     } public Buffer detail(int value) {
/* 621 */       XCrossingEvent.ndetail(address(), value); return this;
/*     */     } public Buffer same_screen(int value) {
/* 623 */       XCrossingEvent.nsame_screen(address(), value); return this;
/*     */     } public Buffer focus(int value) {
/* 625 */       XCrossingEvent.nfocus(address(), value); return this;
/*     */     } public Buffer state(@NativeType("unsigned int") int value) {
/* 627 */       XCrossingEvent.nstate(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XCrossingEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */