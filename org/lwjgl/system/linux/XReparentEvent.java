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
/*     */ public class XReparentEvent
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int TYPE;
/*     */   public static final int SERIAL;
/*     */   public static final int SEND_EVENT;
/*     */   public static final int DISPLAY;
/*     */   public static final int EVENT;
/*     */   public static final int WINDOW;
/*     */   public static final int PARENT;
/*     */   public static final int X;
/*     */   public static final int Y;
/*     */   public static final int OVERRIDE_REDIRECT;
/*     */   
/*     */   static {
/*  66 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  67 */           __member(4), 
/*  68 */           __member(CLONG_SIZE), 
/*  69 */           __member(4), 
/*  70 */           __member(POINTER_SIZE), 
/*  71 */           __member(CLONG_SIZE), 
/*  72 */           __member(CLONG_SIZE), 
/*  73 */           __member(CLONG_SIZE), 
/*  74 */           __member(4), 
/*  75 */           __member(4), 
/*  76 */           __member(4)
/*     */         });
/*     */     
/*  79 */     SIZEOF = layout.getSize();
/*  80 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  82 */     TYPE = layout.offsetof(0);
/*  83 */     SERIAL = layout.offsetof(1);
/*  84 */     SEND_EVENT = layout.offsetof(2);
/*  85 */     DISPLAY = layout.offsetof(3);
/*  86 */     EVENT = layout.offsetof(4);
/*  87 */     WINDOW = layout.offsetof(5);
/*  88 */     PARENT = layout.offsetof(6);
/*  89 */     X = layout.offsetof(7);
/*  90 */     Y = layout.offsetof(8);
/*  91 */     OVERRIDE_REDIRECT = layout.offsetof(9);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XReparentEvent(ByteBuffer container) {
/* 101 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 105 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 108 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 111 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 114 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 117 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long event() {
/* 120 */     return nevent(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 123 */     return nwindow(address());
/*     */   } @NativeType("Window")
/*     */   public long parent() {
/* 126 */     return nparent(address());
/*     */   } public int x() {
/* 128 */     return nx(address());
/*     */   } public int y() {
/* 130 */     return ny(address());
/*     */   } public int override_redirect() {
/* 132 */     return noverride_redirect(address());
/*     */   }
/*     */   public XReparentEvent type(int value) {
/* 135 */     ntype(address(), value); return this;
/*     */   } public XReparentEvent serial(@NativeType("unsigned long") long value) {
/* 137 */     nserial(address(), value); return this;
/*     */   } public XReparentEvent send_event(@NativeType("Bool") boolean value) {
/* 139 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XReparentEvent display(@NativeType("Display *") long value) {
/* 141 */     ndisplay(address(), value); return this;
/*     */   } public XReparentEvent event(@NativeType("Window") long value) {
/* 143 */     nevent(address(), value); return this;
/*     */   } public XReparentEvent window(@NativeType("Window") long value) {
/* 145 */     nwindow(address(), value); return this;
/*     */   } public XReparentEvent parent(@NativeType("Window") long value) {
/* 147 */     nparent(address(), value); return this;
/*     */   } public XReparentEvent x(int value) {
/* 149 */     nx(address(), value); return this;
/*     */   } public XReparentEvent y(int value) {
/* 151 */     ny(address(), value); return this;
/*     */   } public XReparentEvent override_redirect(int value) {
/* 153 */     noverride_redirect(address(), value); return this;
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
/*     */   public XReparentEvent set(int type, long serial, boolean send_event, long display, long event, long window, long parent, int x, int y, int override_redirect) {
/* 168 */     type(type);
/* 169 */     serial(serial);
/* 170 */     send_event(send_event);
/* 171 */     display(display);
/* 172 */     event(event);
/* 173 */     window(window);
/* 174 */     parent(parent);
/* 175 */     x(x);
/* 176 */     y(y);
/* 177 */     override_redirect(override_redirect);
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
/*     */   public XReparentEvent set(XReparentEvent src) {
/* 190 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 191 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XReparentEvent malloc() {
/* 198 */     return (XReparentEvent)wrap(XReparentEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XReparentEvent calloc() {
/* 203 */     return (XReparentEvent)wrap(XReparentEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XReparentEvent create() {
/* 208 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 209 */     return (XReparentEvent)wrap(XReparentEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XReparentEvent create(long address) {
/* 214 */     return (XReparentEvent)wrap(XReparentEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XReparentEvent createSafe(long address) {
/* 220 */     return (address == 0L) ? null : (XReparentEvent)wrap(XReparentEvent.class, address);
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
/*     */   public static XReparentEvent mallocStack() {
/* 271 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XReparentEvent callocStack() {
/* 276 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XReparentEvent mallocStack(MemoryStack stack) {
/* 285 */     return (XReparentEvent)wrap(XReparentEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XReparentEvent callocStack(MemoryStack stack) {
/* 294 */     return (XReparentEvent)wrap(XReparentEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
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
/*     */   } public static long nevent(long struct) {
/* 346 */     return MemoryUtil.memGetCLong(struct + EVENT);
/*     */   } public static long nwindow(long struct) {
/* 348 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static long nparent(long struct) {
/* 350 */     return MemoryUtil.memGetCLong(struct + PARENT);
/*     */   } public static int nx(long struct) {
/* 352 */     return UNSAFE.getInt(null, struct + X);
/*     */   } public static int ny(long struct) {
/* 354 */     return UNSAFE.getInt(null, struct + Y);
/*     */   } public static int noverride_redirect(long struct) {
/* 356 */     return UNSAFE.getInt(null, struct + OVERRIDE_REDIRECT);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 359 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 361 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 363 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 365 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nevent(long struct, long value) {
/* 367 */     MemoryUtil.memPutCLong(struct + EVENT, value);
/*     */   } public static void nwindow(long struct, long value) {
/* 369 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nparent(long struct, long value) {
/* 371 */     MemoryUtil.memPutCLong(struct + PARENT, value);
/*     */   } public static void nx(long struct, int value) {
/* 373 */     UNSAFE.putInt(null, struct + X, value);
/*     */   } public static void ny(long struct, int value) {
/* 375 */     UNSAFE.putInt(null, struct + Y, value);
/*     */   } public static void noverride_redirect(long struct, int value) {
/* 377 */     UNSAFE.putInt(null, struct + OVERRIDE_REDIRECT, value);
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
/*     */     extends StructBuffer<XReparentEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 405 */     private static final XReparentEvent ELEMENT_FACTORY = XReparentEvent.create(-1L);
/*     */ 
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
/* 417 */       super(container, container.remaining() / XReparentEvent.SIZEOF);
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
/*     */     protected XReparentEvent getElementFactory() {
/* 435 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 439 */       return XReparentEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 442 */       return XReparentEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 445 */       return (XReparentEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 448 */       return XReparentEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long event() {
/* 451 */       return XReparentEvent.nevent(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 454 */       return XReparentEvent.nwindow(address());
/*     */     } @NativeType("Window")
/*     */     public long parent() {
/* 457 */       return XReparentEvent.nparent(address());
/*     */     } public int x() {
/* 459 */       return XReparentEvent.nx(address());
/*     */     } public int y() {
/* 461 */       return XReparentEvent.ny(address());
/*     */     } public int override_redirect() {
/* 463 */       return XReparentEvent.noverride_redirect(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 466 */       XReparentEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 468 */       XReparentEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 470 */       XReparentEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 472 */       XReparentEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer event(@NativeType("Window") long value) {
/* 474 */       XReparentEvent.nevent(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 476 */       XReparentEvent.nwindow(address(), value); return this;
/*     */     } public Buffer parent(@NativeType("Window") long value) {
/* 478 */       XReparentEvent.nparent(address(), value); return this;
/*     */     } public Buffer x(int value) {
/* 480 */       XReparentEvent.nx(address(), value); return this;
/*     */     } public Buffer y(int value) {
/* 482 */       XReparentEvent.ny(address(), value); return this;
/*     */     } public Buffer override_redirect(int value) {
/* 484 */       XReparentEvent.noverride_redirect(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XReparentEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */