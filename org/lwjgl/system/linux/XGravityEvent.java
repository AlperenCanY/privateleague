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
/*     */ public class XGravityEvent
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
/*     */   public static final int X;
/*     */   public static final int Y;
/*     */   
/*     */   static {
/*  62 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  63 */           __member(4), 
/*  64 */           __member(CLONG_SIZE), 
/*  65 */           __member(4), 
/*  66 */           __member(POINTER_SIZE), 
/*  67 */           __member(CLONG_SIZE), 
/*  68 */           __member(CLONG_SIZE), 
/*  69 */           __member(4), 
/*  70 */           __member(4)
/*     */         });
/*     */     
/*  73 */     SIZEOF = layout.getSize();
/*  74 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  76 */     TYPE = layout.offsetof(0);
/*  77 */     SERIAL = layout.offsetof(1);
/*  78 */     SEND_EVENT = layout.offsetof(2);
/*  79 */     DISPLAY = layout.offsetof(3);
/*  80 */     EVENT = layout.offsetof(4);
/*  81 */     WINDOW = layout.offsetof(5);
/*  82 */     X = layout.offsetof(6);
/*  83 */     Y = layout.offsetof(7);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XGravityEvent(ByteBuffer container) {
/*  93 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  97 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 100 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 103 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 106 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 109 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long event() {
/* 112 */     return nevent(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 115 */     return nwindow(address());
/*     */   } public int x() {
/* 117 */     return nx(address());
/*     */   } public int y() {
/* 119 */     return ny(address());
/*     */   }
/*     */   public XGravityEvent type(int value) {
/* 122 */     ntype(address(), value); return this;
/*     */   } public XGravityEvent serial(@NativeType("unsigned long") long value) {
/* 124 */     nserial(address(), value); return this;
/*     */   } public XGravityEvent send_event(@NativeType("Bool") boolean value) {
/* 126 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XGravityEvent display(@NativeType("Display *") long value) {
/* 128 */     ndisplay(address(), value); return this;
/*     */   } public XGravityEvent event(@NativeType("Window") long value) {
/* 130 */     nevent(address(), value); return this;
/*     */   } public XGravityEvent window(@NativeType("Window") long value) {
/* 132 */     nwindow(address(), value); return this;
/*     */   } public XGravityEvent x(int value) {
/* 134 */     nx(address(), value); return this;
/*     */   } public XGravityEvent y(int value) {
/* 136 */     ny(address(), value); return this;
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
/*     */   public XGravityEvent set(int type, long serial, boolean send_event, long display, long event, long window, int x, int y) {
/* 149 */     type(type);
/* 150 */     serial(serial);
/* 151 */     send_event(send_event);
/* 152 */     display(display);
/* 153 */     event(event);
/* 154 */     window(window);
/* 155 */     x(x);
/* 156 */     y(y);
/*     */     
/* 158 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XGravityEvent set(XGravityEvent src) {
/* 169 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 170 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGravityEvent malloc() {
/* 177 */     return (XGravityEvent)wrap(XGravityEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGravityEvent calloc() {
/* 182 */     return (XGravityEvent)wrap(XGravityEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGravityEvent create() {
/* 187 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 188 */     return (XGravityEvent)wrap(XGravityEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGravityEvent create(long address) {
/* 193 */     return (XGravityEvent)wrap(XGravityEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XGravityEvent createSafe(long address) {
/* 199 */     return (address == 0L) ? null : (XGravityEvent)wrap(XGravityEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 208 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 217 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 226 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 227 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 237 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 243 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGravityEvent mallocStack() {
/* 250 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGravityEvent callocStack() {
/* 255 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGravityEvent mallocStack(MemoryStack stack) {
/* 264 */     return (XGravityEvent)wrap(XGravityEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGravityEvent callocStack(MemoryStack stack) {
/* 273 */     return (XGravityEvent)wrap(XGravityEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 282 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 291 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 301 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 311 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 317 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 319 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 321 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 323 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nevent(long struct) {
/* 325 */     return MemoryUtil.memGetCLong(struct + EVENT);
/*     */   } public static long nwindow(long struct) {
/* 327 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static int nx(long struct) {
/* 329 */     return UNSAFE.getInt(null, struct + X);
/*     */   } public static int ny(long struct) {
/* 331 */     return UNSAFE.getInt(null, struct + Y);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 334 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 336 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 338 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 340 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nevent(long struct, long value) {
/* 342 */     MemoryUtil.memPutCLong(struct + EVENT, value);
/*     */   } public static void nwindow(long struct, long value) {
/* 344 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nx(long struct, int value) {
/* 346 */     UNSAFE.putInt(null, struct + X, value);
/*     */   } public static void ny(long struct, int value) {
/* 348 */     UNSAFE.putInt(null, struct + Y, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 356 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 366 */     for (int i = 0; i < count; i++) {
/* 367 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XGravityEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 376 */     private static final XGravityEvent ELEMENT_FACTORY = XGravityEvent.create(-1L);
/*     */ 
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
/* 388 */       super(container, container.remaining() / XGravityEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 392 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 396 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 401 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XGravityEvent getElementFactory() {
/* 406 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 410 */       return XGravityEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 413 */       return XGravityEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 416 */       return (XGravityEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 419 */       return XGravityEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long event() {
/* 422 */       return XGravityEvent.nevent(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 425 */       return XGravityEvent.nwindow(address());
/*     */     } public int x() {
/* 427 */       return XGravityEvent.nx(address());
/*     */     } public int y() {
/* 429 */       return XGravityEvent.ny(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 432 */       XGravityEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 434 */       XGravityEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 436 */       XGravityEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 438 */       XGravityEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer event(@NativeType("Window") long value) {
/* 440 */       XGravityEvent.nevent(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 442 */       XGravityEvent.nwindow(address(), value); return this;
/*     */     } public Buffer x(int value) {
/* 444 */       XGravityEvent.nx(address(), value); return this;
/*     */     } public Buffer y(int value) {
/* 446 */       XGravityEvent.ny(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XGravityEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */