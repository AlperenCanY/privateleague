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
/*     */ public class XDestroyWindowEvent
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
/*     */   
/*     */   static {
/*  58 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  59 */           __member(4), 
/*  60 */           __member(CLONG_SIZE), 
/*  61 */           __member(4), 
/*  62 */           __member(POINTER_SIZE), 
/*  63 */           __member(CLONG_SIZE), 
/*  64 */           __member(CLONG_SIZE)
/*     */         });
/*     */     
/*  67 */     SIZEOF = layout.getSize();
/*  68 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  70 */     TYPE = layout.offsetof(0);
/*  71 */     SERIAL = layout.offsetof(1);
/*  72 */     SEND_EVENT = layout.offsetof(2);
/*  73 */     DISPLAY = layout.offsetof(3);
/*  74 */     EVENT = layout.offsetof(4);
/*  75 */     WINDOW = layout.offsetof(5);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XDestroyWindowEvent(ByteBuffer container) {
/*  85 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  89 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/*  92 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/*  95 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/*  98 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 101 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long event() {
/* 104 */     return nevent(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 107 */     return nwindow(address());
/*     */   }
/*     */   public XDestroyWindowEvent type(int value) {
/* 110 */     ntype(address(), value); return this;
/*     */   } public XDestroyWindowEvent serial(@NativeType("unsigned long") long value) {
/* 112 */     nserial(address(), value); return this;
/*     */   } public XDestroyWindowEvent send_event(@NativeType("Bool") boolean value) {
/* 114 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XDestroyWindowEvent display(@NativeType("Display *") long value) {
/* 116 */     ndisplay(address(), value); return this;
/*     */   } public XDestroyWindowEvent event(@NativeType("Window") long value) {
/* 118 */     nevent(address(), value); return this;
/*     */   } public XDestroyWindowEvent window(@NativeType("Window") long value) {
/* 120 */     nwindow(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XDestroyWindowEvent set(int type, long serial, boolean send_event, long display, long event, long window) {
/* 131 */     type(type);
/* 132 */     serial(serial);
/* 133 */     send_event(send_event);
/* 134 */     display(display);
/* 135 */     event(event);
/* 136 */     window(window);
/*     */     
/* 138 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XDestroyWindowEvent set(XDestroyWindowEvent src) {
/* 149 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 150 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XDestroyWindowEvent malloc() {
/* 157 */     return (XDestroyWindowEvent)wrap(XDestroyWindowEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XDestroyWindowEvent calloc() {
/* 162 */     return (XDestroyWindowEvent)wrap(XDestroyWindowEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XDestroyWindowEvent create() {
/* 167 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 168 */     return (XDestroyWindowEvent)wrap(XDestroyWindowEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XDestroyWindowEvent create(long address) {
/* 173 */     return (XDestroyWindowEvent)wrap(XDestroyWindowEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XDestroyWindowEvent createSafe(long address) {
/* 179 */     return (address == 0L) ? null : (XDestroyWindowEvent)wrap(XDestroyWindowEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 188 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 197 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 206 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 207 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 217 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 223 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XDestroyWindowEvent mallocStack() {
/* 230 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XDestroyWindowEvent callocStack() {
/* 235 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XDestroyWindowEvent mallocStack(MemoryStack stack) {
/* 244 */     return (XDestroyWindowEvent)wrap(XDestroyWindowEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XDestroyWindowEvent callocStack(MemoryStack stack) {
/* 253 */     return (XDestroyWindowEvent)wrap(XDestroyWindowEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 262 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 271 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 281 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 291 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 297 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 299 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 301 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 303 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nevent(long struct) {
/* 305 */     return MemoryUtil.memGetCLong(struct + EVENT);
/*     */   } public static long nwindow(long struct) {
/* 307 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 310 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 312 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 314 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 316 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nevent(long struct, long value) {
/* 318 */     MemoryUtil.memPutCLong(struct + EVENT, value);
/*     */   } public static void nwindow(long struct, long value) {
/* 320 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 328 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 338 */     for (int i = 0; i < count; i++) {
/* 339 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XDestroyWindowEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 348 */     private static final XDestroyWindowEvent ELEMENT_FACTORY = XDestroyWindowEvent.create(-1L);
/*     */ 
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
/* 360 */       super(container, container.remaining() / XDestroyWindowEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 364 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 368 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 373 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XDestroyWindowEvent getElementFactory() {
/* 378 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 382 */       return XDestroyWindowEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 385 */       return XDestroyWindowEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 388 */       return (XDestroyWindowEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 391 */       return XDestroyWindowEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long event() {
/* 394 */       return XDestroyWindowEvent.nevent(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 397 */       return XDestroyWindowEvent.nwindow(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 400 */       XDestroyWindowEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 402 */       XDestroyWindowEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 404 */       XDestroyWindowEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 406 */       XDestroyWindowEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer event(@NativeType("Window") long value) {
/* 408 */       XDestroyWindowEvent.nevent(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 410 */       XDestroyWindowEvent.nwindow(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XDestroyWindowEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */