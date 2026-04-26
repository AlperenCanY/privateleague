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
/*     */ public class XExposeEvent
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
/*     */   public static final int COUNT;
/*     */   
/*     */   static {
/*  68 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  69 */           __member(4), 
/*  70 */           __member(CLONG_SIZE), 
/*  71 */           __member(4), 
/*  72 */           __member(POINTER_SIZE), 
/*  73 */           __member(CLONG_SIZE), 
/*  74 */           __member(4), 
/*  75 */           __member(4), 
/*  76 */           __member(4), 
/*  77 */           __member(4), 
/*  78 */           __member(4)
/*     */         });
/*     */     
/*  81 */     SIZEOF = layout.getSize();
/*  82 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  84 */     TYPE = layout.offsetof(0);
/*  85 */     SERIAL = layout.offsetof(1);
/*  86 */     SEND_EVENT = layout.offsetof(2);
/*  87 */     DISPLAY = layout.offsetof(3);
/*  88 */     WINDOW = layout.offsetof(4);
/*  89 */     X = layout.offsetof(5);
/*  90 */     Y = layout.offsetof(6);
/*  91 */     WIDTH = layout.offsetof(7);
/*  92 */     HEIGHT = layout.offsetof(8);
/*  93 */     COUNT = layout.offsetof(9);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XExposeEvent(ByteBuffer container) {
/* 103 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 107 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 110 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 113 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 116 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 119 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 122 */     return nwindow(address());
/*     */   } public int x() {
/* 124 */     return nx(address());
/*     */   } public int y() {
/* 126 */     return ny(address());
/*     */   } public int width() {
/* 128 */     return nwidth(address());
/*     */   } public int height() {
/* 130 */     return nheight(address());
/*     */   } public int count() {
/* 132 */     return ncount(address());
/*     */   }
/*     */   public XExposeEvent type(int value) {
/* 135 */     ntype(address(), value); return this;
/*     */   } public XExposeEvent serial(@NativeType("unsigned long") long value) {
/* 137 */     nserial(address(), value); return this;
/*     */   } public XExposeEvent send_event(@NativeType("Bool") boolean value) {
/* 139 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XExposeEvent display(@NativeType("Display *") long value) {
/* 141 */     ndisplay(address(), value); return this;
/*     */   } public XExposeEvent window(@NativeType("Window") long value) {
/* 143 */     nwindow(address(), value); return this;
/*     */   } public XExposeEvent x(int value) {
/* 145 */     nx(address(), value); return this;
/*     */   } public XExposeEvent y(int value) {
/* 147 */     ny(address(), value); return this;
/*     */   } public XExposeEvent width(int value) {
/* 149 */     nwidth(address(), value); return this;
/*     */   } public XExposeEvent height(int value) {
/* 151 */     nheight(address(), value); return this;
/*     */   } public XExposeEvent count(int value) {
/* 153 */     ncount(address(), value); return this;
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
/*     */   public XExposeEvent set(int type, long serial, boolean send_event, long display, long window, int x, int y, int width, int height, int count) {
/* 168 */     type(type);
/* 169 */     serial(serial);
/* 170 */     send_event(send_event);
/* 171 */     display(display);
/* 172 */     window(window);
/* 173 */     x(x);
/* 174 */     y(y);
/* 175 */     width(width);
/* 176 */     height(height);
/* 177 */     count(count);
/*     */     
/* 179 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XExposeEvent set(XExposeEvent src) {
/* 190 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 191 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XExposeEvent malloc() {
/* 198 */     return (XExposeEvent)wrap(XExposeEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XExposeEvent calloc() {
/* 203 */     return (XExposeEvent)wrap(XExposeEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XExposeEvent create() {
/* 208 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 209 */     return (XExposeEvent)wrap(XExposeEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XExposeEvent create(long address) {
/* 214 */     return (XExposeEvent)wrap(XExposeEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XExposeEvent createSafe(long address) {
/* 220 */     return (address == 0L) ? null : (XExposeEvent)wrap(XExposeEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 229 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 238 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 247 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 248 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 258 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 264 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XExposeEvent mallocStack() {
/* 271 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XExposeEvent callocStack() {
/* 276 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XExposeEvent mallocStack(MemoryStack stack) {
/* 285 */     return (XExposeEvent)wrap(XExposeEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XExposeEvent callocStack(MemoryStack stack) {
/* 294 */     return (XExposeEvent)wrap(XExposeEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 303 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 312 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 322 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 332 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 338 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 340 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 342 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 344 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nwindow(long struct) {
/* 346 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static int nx(long struct) {
/* 348 */     return UNSAFE.getInt(null, struct + X);
/*     */   } public static int ny(long struct) {
/* 350 */     return UNSAFE.getInt(null, struct + Y);
/*     */   } public static int nwidth(long struct) {
/* 352 */     return UNSAFE.getInt(null, struct + WIDTH);
/*     */   } public static int nheight(long struct) {
/* 354 */     return UNSAFE.getInt(null, struct + HEIGHT);
/*     */   } public static int ncount(long struct) {
/* 356 */     return UNSAFE.getInt(null, struct + COUNT);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 359 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 361 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 363 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 365 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nwindow(long struct, long value) {
/* 367 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nx(long struct, int value) {
/* 369 */     UNSAFE.putInt(null, struct + X, value);
/*     */   } public static void ny(long struct, int value) {
/* 371 */     UNSAFE.putInt(null, struct + Y, value);
/*     */   } public static void nwidth(long struct, int value) {
/* 373 */     UNSAFE.putInt(null, struct + WIDTH, value);
/*     */   } public static void nheight(long struct, int value) {
/* 375 */     UNSAFE.putInt(null, struct + HEIGHT, value);
/*     */   } public static void ncount(long struct, int value) {
/* 377 */     UNSAFE.putInt(null, struct + COUNT, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 385 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 395 */     for (int i = 0; i < count; i++) {
/* 396 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XExposeEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 405 */     private static final XExposeEvent ELEMENT_FACTORY = XExposeEvent.create(-1L);
/*     */ 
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
/* 417 */       super(container, container.remaining() / XExposeEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 421 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 425 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 430 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XExposeEvent getElementFactory() {
/* 435 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 439 */       return XExposeEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 442 */       return XExposeEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 445 */       return (XExposeEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 448 */       return XExposeEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 451 */       return XExposeEvent.nwindow(address());
/*     */     } public int x() {
/* 453 */       return XExposeEvent.nx(address());
/*     */     } public int y() {
/* 455 */       return XExposeEvent.ny(address());
/*     */     } public int width() {
/* 457 */       return XExposeEvent.nwidth(address());
/*     */     } public int height() {
/* 459 */       return XExposeEvent.nheight(address());
/*     */     } public int count() {
/* 461 */       return XExposeEvent.ncount(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 464 */       XExposeEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 466 */       XExposeEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 468 */       XExposeEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 470 */       XExposeEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 472 */       XExposeEvent.nwindow(address(), value); return this;
/*     */     } public Buffer x(int value) {
/* 474 */       XExposeEvent.nx(address(), value); return this;
/*     */     } public Buffer y(int value) {
/* 476 */       XExposeEvent.ny(address(), value); return this;
/*     */     } public Buffer width(int value) {
/* 478 */       XExposeEvent.nwidth(address(), value); return this;
/*     */     } public Buffer height(int value) {
/* 480 */       XExposeEvent.nheight(address(), value); return this;
/*     */     } public Buffer count(int value) {
/* 482 */       XExposeEvent.ncount(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XExposeEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */