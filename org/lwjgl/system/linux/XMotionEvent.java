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
/*     */ public class XMotionEvent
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
/*     */   public static final int STATE;
/*     */   public static final int IS_HINT;
/*     */   public static final int SAME_SCREEN;
/*     */   
/*     */   static {
/*  90 */     Struct.Layout layout = __struct(new Struct.Member[] { 
/*  91 */           __member(4), 
/*  92 */           __member(CLONG_SIZE), 
/*  93 */           __member(4), 
/*  94 */           __member(POINTER_SIZE), 
/*  95 */           __member(CLONG_SIZE), 
/*  96 */           __member(CLONG_SIZE), 
/*  97 */           __member(CLONG_SIZE), 
/*  98 */           __member(CLONG_SIZE), 
/*  99 */           __member(4), 
/* 100 */           __member(4), 
/* 101 */           __member(4), 
/* 102 */           __member(4), 
/* 103 */           __member(4), 
/* 104 */           __member(1), 
/* 105 */           __member(4) });
/*     */ 
/*     */     
/* 108 */     SIZEOF = layout.getSize();
/* 109 */     ALIGNOF = layout.getAlignment();
/*     */     
/* 111 */     TYPE = layout.offsetof(0);
/* 112 */     SERIAL = layout.offsetof(1);
/* 113 */     SEND_EVENT = layout.offsetof(2);
/* 114 */     DISPLAY = layout.offsetof(3);
/* 115 */     WINDOW = layout.offsetof(4);
/* 116 */     ROOT = layout.offsetof(5);
/* 117 */     SUBWINDOW = layout.offsetof(6);
/* 118 */     TIME = layout.offsetof(7);
/* 119 */     X = layout.offsetof(8);
/* 120 */     Y = layout.offsetof(9);
/* 121 */     X_ROOT = layout.offsetof(10);
/* 122 */     Y_ROOT = layout.offsetof(11);
/* 123 */     STATE = layout.offsetof(12);
/* 124 */     IS_HINT = layout.offsetof(13);
/* 125 */     SAME_SCREEN = layout.offsetof(14);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XMotionEvent(ByteBuffer container) {
/* 135 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 139 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 142 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 145 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 148 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 151 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 154 */     return nwindow(address());
/*     */   } @NativeType("Window")
/*     */   public long root() {
/* 157 */     return nroot(address());
/*     */   } @NativeType("Window")
/*     */   public long subwindow() {
/* 160 */     return nsubwindow(address());
/*     */   } @NativeType("Time")
/*     */   public long time() {
/* 163 */     return ntime(address());
/*     */   } public int x() {
/* 165 */     return nx(address());
/*     */   } public int y() {
/* 167 */     return ny(address());
/*     */   } public int x_root() {
/* 169 */     return nx_root(address());
/*     */   } public int y_root() {
/* 171 */     return ny_root(address());
/*     */   } @NativeType("unsigned int")
/*     */   public int state() {
/* 174 */     return nstate(address());
/*     */   } @NativeType("char")
/*     */   public byte is_hint() {
/* 177 */     return nis_hint(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean same_screen() {
/* 180 */     return (nsame_screen(address()) != 0);
/*     */   }
/*     */   public XMotionEvent type(int value) {
/* 183 */     ntype(address(), value); return this;
/*     */   } public XMotionEvent serial(@NativeType("unsigned long") long value) {
/* 185 */     nserial(address(), value); return this;
/*     */   } public XMotionEvent send_event(@NativeType("Bool") boolean value) {
/* 187 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XMotionEvent display(@NativeType("Display *") long value) {
/* 189 */     ndisplay(address(), value); return this;
/*     */   } public XMotionEvent window(@NativeType("Window") long value) {
/* 191 */     nwindow(address(), value); return this;
/*     */   } public XMotionEvent root(@NativeType("Window") long value) {
/* 193 */     nroot(address(), value); return this;
/*     */   } public XMotionEvent subwindow(@NativeType("Window") long value) {
/* 195 */     nsubwindow(address(), value); return this;
/*     */   } public XMotionEvent time(@NativeType("Time") long value) {
/* 197 */     ntime(address(), value); return this;
/*     */   } public XMotionEvent x(int value) {
/* 199 */     nx(address(), value); return this;
/*     */   } public XMotionEvent y(int value) {
/* 201 */     ny(address(), value); return this;
/*     */   } public XMotionEvent x_root(int value) {
/* 203 */     nx_root(address(), value); return this;
/*     */   } public XMotionEvent y_root(int value) {
/* 205 */     ny_root(address(), value); return this;
/*     */   } public XMotionEvent state(@NativeType("unsigned int") int value) {
/* 207 */     nstate(address(), value); return this;
/*     */   } public XMotionEvent is_hint(@NativeType("char") byte value) {
/* 209 */     nis_hint(address(), value); return this;
/*     */   } public XMotionEvent same_screen(@NativeType("Bool") boolean value) {
/* 211 */     nsame_screen(address(), value ? 1 : 0); return this;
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
/*     */   public XMotionEvent set(int type, long serial, boolean send_event, long display, long window, long root, long subwindow, long time, int x, int y, int x_root, int y_root, int state, byte is_hint, boolean same_screen) {
/* 231 */     type(type);
/* 232 */     serial(serial);
/* 233 */     send_event(send_event);
/* 234 */     display(display);
/* 235 */     window(window);
/* 236 */     root(root);
/* 237 */     subwindow(subwindow);
/* 238 */     time(time);
/* 239 */     x(x);
/* 240 */     y(y);
/* 241 */     x_root(x_root);
/* 242 */     y_root(y_root);
/* 243 */     state(state);
/* 244 */     is_hint(is_hint);
/* 245 */     same_screen(same_screen);
/*     */     
/* 247 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XMotionEvent set(XMotionEvent src) {
/* 258 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 259 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XMotionEvent malloc() {
/* 266 */     return (XMotionEvent)wrap(XMotionEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XMotionEvent calloc() {
/* 271 */     return (XMotionEvent)wrap(XMotionEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XMotionEvent create() {
/* 276 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 277 */     return (XMotionEvent)wrap(XMotionEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XMotionEvent create(long address) {
/* 282 */     return (XMotionEvent)wrap(XMotionEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XMotionEvent createSafe(long address) {
/* 288 */     return (address == 0L) ? null : (XMotionEvent)wrap(XMotionEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 297 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 306 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 315 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 316 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 326 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 332 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XMotionEvent mallocStack() {
/* 339 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XMotionEvent callocStack() {
/* 344 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XMotionEvent mallocStack(MemoryStack stack) {
/* 353 */     return (XMotionEvent)wrap(XMotionEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XMotionEvent callocStack(MemoryStack stack) {
/* 362 */     return (XMotionEvent)wrap(XMotionEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 371 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 380 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 390 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 400 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 406 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 408 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 410 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 412 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nwindow(long struct) {
/* 414 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static long nroot(long struct) {
/* 416 */     return MemoryUtil.memGetCLong(struct + ROOT);
/*     */   } public static long nsubwindow(long struct) {
/* 418 */     return MemoryUtil.memGetCLong(struct + SUBWINDOW);
/*     */   } public static long ntime(long struct) {
/* 420 */     return MemoryUtil.memGetCLong(struct + TIME);
/*     */   } public static int nx(long struct) {
/* 422 */     return UNSAFE.getInt(null, struct + X);
/*     */   } public static int ny(long struct) {
/* 424 */     return UNSAFE.getInt(null, struct + Y);
/*     */   } public static int nx_root(long struct) {
/* 426 */     return UNSAFE.getInt(null, struct + X_ROOT);
/*     */   } public static int ny_root(long struct) {
/* 428 */     return UNSAFE.getInt(null, struct + Y_ROOT);
/*     */   } public static int nstate(long struct) {
/* 430 */     return UNSAFE.getInt(null, struct + STATE);
/*     */   } public static byte nis_hint(long struct) {
/* 432 */     return UNSAFE.getByte(null, struct + IS_HINT);
/*     */   } public static int nsame_screen(long struct) {
/* 434 */     return UNSAFE.getInt(null, struct + SAME_SCREEN);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 437 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 439 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 441 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 443 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nwindow(long struct, long value) {
/* 445 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nroot(long struct, long value) {
/* 447 */     MemoryUtil.memPutCLong(struct + ROOT, value);
/*     */   } public static void nsubwindow(long struct, long value) {
/* 449 */     MemoryUtil.memPutCLong(struct + SUBWINDOW, value);
/*     */   } public static void ntime(long struct, long value) {
/* 451 */     MemoryUtil.memPutCLong(struct + TIME, value);
/*     */   } public static void nx(long struct, int value) {
/* 453 */     UNSAFE.putInt(null, struct + X, value);
/*     */   } public static void ny(long struct, int value) {
/* 455 */     UNSAFE.putInt(null, struct + Y, value);
/*     */   } public static void nx_root(long struct, int value) {
/* 457 */     UNSAFE.putInt(null, struct + X_ROOT, value);
/*     */   } public static void ny_root(long struct, int value) {
/* 459 */     UNSAFE.putInt(null, struct + Y_ROOT, value);
/*     */   } public static void nstate(long struct, int value) {
/* 461 */     UNSAFE.putInt(null, struct + STATE, value);
/*     */   } public static void nis_hint(long struct, byte value) {
/* 463 */     UNSAFE.putByte(null, struct + IS_HINT, value);
/*     */   } public static void nsame_screen(long struct, int value) {
/* 465 */     UNSAFE.putInt(null, struct + SAME_SCREEN, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 473 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 483 */     for (int i = 0; i < count; i++) {
/* 484 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XMotionEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 493 */     private static final XMotionEvent ELEMENT_FACTORY = XMotionEvent.create(-1L);
/*     */ 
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
/* 505 */       super(container, container.remaining() / XMotionEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 509 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 513 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 518 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XMotionEvent getElementFactory() {
/* 523 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 527 */       return XMotionEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 530 */       return XMotionEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 533 */       return (XMotionEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 536 */       return XMotionEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 539 */       return XMotionEvent.nwindow(address());
/*     */     } @NativeType("Window")
/*     */     public long root() {
/* 542 */       return XMotionEvent.nroot(address());
/*     */     } @NativeType("Window")
/*     */     public long subwindow() {
/* 545 */       return XMotionEvent.nsubwindow(address());
/*     */     } @NativeType("Time")
/*     */     public long time() {
/* 548 */       return XMotionEvent.ntime(address());
/*     */     } public int x() {
/* 550 */       return XMotionEvent.nx(address());
/*     */     } public int y() {
/* 552 */       return XMotionEvent.ny(address());
/*     */     } public int x_root() {
/* 554 */       return XMotionEvent.nx_root(address());
/*     */     } public int y_root() {
/* 556 */       return XMotionEvent.ny_root(address());
/*     */     } @NativeType("unsigned int")
/*     */     public int state() {
/* 559 */       return XMotionEvent.nstate(address());
/*     */     } @NativeType("char")
/*     */     public byte is_hint() {
/* 562 */       return XMotionEvent.nis_hint(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean same_screen() {
/* 565 */       return (XMotionEvent.nsame_screen(address()) != 0);
/*     */     }
/*     */     public Buffer type(int value) {
/* 568 */       XMotionEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 570 */       XMotionEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 572 */       XMotionEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 574 */       XMotionEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 576 */       XMotionEvent.nwindow(address(), value); return this;
/*     */     } public Buffer root(@NativeType("Window") long value) {
/* 578 */       XMotionEvent.nroot(address(), value); return this;
/*     */     } public Buffer subwindow(@NativeType("Window") long value) {
/* 580 */       XMotionEvent.nsubwindow(address(), value); return this;
/*     */     } public Buffer time(@NativeType("Time") long value) {
/* 582 */       XMotionEvent.ntime(address(), value); return this;
/*     */     } public Buffer x(int value) {
/* 584 */       XMotionEvent.nx(address(), value); return this;
/*     */     } public Buffer y(int value) {
/* 586 */       XMotionEvent.ny(address(), value); return this;
/*     */     } public Buffer x_root(int value) {
/* 588 */       XMotionEvent.nx_root(address(), value); return this;
/*     */     } public Buffer y_root(int value) {
/* 590 */       XMotionEvent.ny_root(address(), value); return this;
/*     */     } public Buffer state(@NativeType("unsigned int") int value) {
/* 592 */       XMotionEvent.nstate(address(), value); return this;
/*     */     } public Buffer is_hint(@NativeType("char") byte value) {
/* 594 */       XMotionEvent.nis_hint(address(), value); return this;
/*     */     } public Buffer same_screen(@NativeType("Bool") boolean value) {
/* 596 */       XMotionEvent.nsame_screen(address(), value ? 1 : 0); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XMotionEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */