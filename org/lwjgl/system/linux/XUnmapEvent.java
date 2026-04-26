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
/*     */ public class XUnmapEvent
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
/*     */   public static final int FROM_CONFIGURE;
/*     */   
/*     */   static {
/*  60 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  61 */           __member(4), 
/*  62 */           __member(CLONG_SIZE), 
/*  63 */           __member(4), 
/*  64 */           __member(POINTER_SIZE), 
/*  65 */           __member(CLONG_SIZE), 
/*  66 */           __member(CLONG_SIZE), 
/*  67 */           __member(4)
/*     */         });
/*     */     
/*  70 */     SIZEOF = layout.getSize();
/*  71 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  73 */     TYPE = layout.offsetof(0);
/*  74 */     SERIAL = layout.offsetof(1);
/*  75 */     SEND_EVENT = layout.offsetof(2);
/*  76 */     DISPLAY = layout.offsetof(3);
/*  77 */     EVENT = layout.offsetof(4);
/*  78 */     WINDOW = layout.offsetof(5);
/*  79 */     FROM_CONFIGURE = layout.offsetof(6);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XUnmapEvent(ByteBuffer container) {
/*  89 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  93 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/*  96 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/*  99 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 102 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 105 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long event() {
/* 108 */     return nevent(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 111 */     return nwindow(address());
/*     */   } public int from_configure() {
/* 113 */     return nfrom_configure(address());
/*     */   }
/*     */   public XUnmapEvent type(int value) {
/* 116 */     ntype(address(), value); return this;
/*     */   } public XUnmapEvent serial(@NativeType("unsigned long") long value) {
/* 118 */     nserial(address(), value); return this;
/*     */   } public XUnmapEvent send_event(@NativeType("Bool") boolean value) {
/* 120 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XUnmapEvent display(@NativeType("Display *") long value) {
/* 122 */     ndisplay(address(), value); return this;
/*     */   } public XUnmapEvent event(@NativeType("Window") long value) {
/* 124 */     nevent(address(), value); return this;
/*     */   } public XUnmapEvent window(@NativeType("Window") long value) {
/* 126 */     nwindow(address(), value); return this;
/*     */   } public XUnmapEvent from_configure(int value) {
/* 128 */     nfrom_configure(address(), value); return this;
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
/*     */   public XUnmapEvent set(int type, long serial, boolean send_event, long display, long event, long window, int from_configure) {
/* 140 */     type(type);
/* 141 */     serial(serial);
/* 142 */     send_event(send_event);
/* 143 */     display(display);
/* 144 */     event(event);
/* 145 */     window(window);
/* 146 */     from_configure(from_configure);
/*     */     
/* 148 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XUnmapEvent set(XUnmapEvent src) {
/* 159 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 160 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XUnmapEvent malloc() {
/* 167 */     return (XUnmapEvent)wrap(XUnmapEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XUnmapEvent calloc() {
/* 172 */     return (XUnmapEvent)wrap(XUnmapEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XUnmapEvent create() {
/* 177 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 178 */     return (XUnmapEvent)wrap(XUnmapEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XUnmapEvent create(long address) {
/* 183 */     return (XUnmapEvent)wrap(XUnmapEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XUnmapEvent createSafe(long address) {
/* 189 */     return (address == 0L) ? null : (XUnmapEvent)wrap(XUnmapEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 198 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 207 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 216 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 217 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 227 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 233 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XUnmapEvent mallocStack() {
/* 240 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XUnmapEvent callocStack() {
/* 245 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XUnmapEvent mallocStack(MemoryStack stack) {
/* 254 */     return (XUnmapEvent)wrap(XUnmapEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XUnmapEvent callocStack(MemoryStack stack) {
/* 263 */     return (XUnmapEvent)wrap(XUnmapEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 272 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 281 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 291 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 301 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 307 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 309 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 311 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 313 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nevent(long struct) {
/* 315 */     return MemoryUtil.memGetCLong(struct + EVENT);
/*     */   } public static long nwindow(long struct) {
/* 317 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static int nfrom_configure(long struct) {
/* 319 */     return UNSAFE.getInt(null, struct + FROM_CONFIGURE);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 322 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 324 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 326 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 328 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nevent(long struct, long value) {
/* 330 */     MemoryUtil.memPutCLong(struct + EVENT, value);
/*     */   } public static void nwindow(long struct, long value) {
/* 332 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nfrom_configure(long struct, int value) {
/* 334 */     UNSAFE.putInt(null, struct + FROM_CONFIGURE, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 342 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 352 */     for (int i = 0; i < count; i++) {
/* 353 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XUnmapEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 362 */     private static final XUnmapEvent ELEMENT_FACTORY = XUnmapEvent.create(-1L);
/*     */ 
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
/* 374 */       super(container, container.remaining() / XUnmapEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 378 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 382 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 387 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XUnmapEvent getElementFactory() {
/* 392 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 396 */       return XUnmapEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 399 */       return XUnmapEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 402 */       return (XUnmapEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 405 */       return XUnmapEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long event() {
/* 408 */       return XUnmapEvent.nevent(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 411 */       return XUnmapEvent.nwindow(address());
/*     */     } public int from_configure() {
/* 413 */       return XUnmapEvent.nfrom_configure(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 416 */       XUnmapEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 418 */       XUnmapEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 420 */       XUnmapEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 422 */       XUnmapEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer event(@NativeType("Window") long value) {
/* 424 */       XUnmapEvent.nevent(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 426 */       XUnmapEvent.nwindow(address(), value); return this;
/*     */     } public Buffer from_configure(int value) {
/* 428 */       XUnmapEvent.nfrom_configure(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XUnmapEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */