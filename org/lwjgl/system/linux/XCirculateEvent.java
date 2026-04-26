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
/*     */ public class XCirculateEvent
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
/*     */   public static final int PLACE;
/*     */   
/*     */   static {
/*  61 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  62 */           __member(4), 
/*  63 */           __member(CLONG_SIZE), 
/*  64 */           __member(4), 
/*  65 */           __member(POINTER_SIZE), 
/*  66 */           __member(CLONG_SIZE), 
/*  67 */           __member(CLONG_SIZE), 
/*  68 */           __member(4)
/*     */         });
/*     */     
/*  71 */     SIZEOF = layout.getSize();
/*  72 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  74 */     TYPE = layout.offsetof(0);
/*  75 */     SERIAL = layout.offsetof(1);
/*  76 */     SEND_EVENT = layout.offsetof(2);
/*  77 */     DISPLAY = layout.offsetof(3);
/*  78 */     EVENT = layout.offsetof(4);
/*  79 */     WINDOW = layout.offsetof(5);
/*  80 */     PLACE = layout.offsetof(6);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XCirculateEvent(ByteBuffer container) {
/*  90 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  94 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/*  97 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 100 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 103 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 106 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long event() {
/* 109 */     return nevent(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 112 */     return nwindow(address());
/*     */   } public int place() {
/* 114 */     return nplace(address());
/*     */   }
/*     */   public XCirculateEvent type(int value) {
/* 117 */     ntype(address(), value); return this;
/*     */   } public XCirculateEvent serial(@NativeType("unsigned long") long value) {
/* 119 */     nserial(address(), value); return this;
/*     */   } public XCirculateEvent send_event(@NativeType("Bool") boolean value) {
/* 121 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XCirculateEvent display(@NativeType("Display *") long value) {
/* 123 */     ndisplay(address(), value); return this;
/*     */   } public XCirculateEvent event(@NativeType("Window") long value) {
/* 125 */     nevent(address(), value); return this;
/*     */   } public XCirculateEvent window(@NativeType("Window") long value) {
/* 127 */     nwindow(address(), value); return this;
/*     */   } public XCirculateEvent place(int value) {
/* 129 */     nplace(address(), value); return this;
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
/*     */   public XCirculateEvent set(int type, long serial, boolean send_event, long display, long event, long window, int place) {
/* 141 */     type(type);
/* 142 */     serial(serial);
/* 143 */     send_event(send_event);
/* 144 */     display(display);
/* 145 */     event(event);
/* 146 */     window(window);
/* 147 */     place(place);
/*     */     
/* 149 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XCirculateEvent set(XCirculateEvent src) {
/* 160 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 161 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCirculateEvent malloc() {
/* 168 */     return (XCirculateEvent)wrap(XCirculateEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCirculateEvent calloc() {
/* 173 */     return (XCirculateEvent)wrap(XCirculateEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCirculateEvent create() {
/* 178 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 179 */     return (XCirculateEvent)wrap(XCirculateEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCirculateEvent create(long address) {
/* 184 */     return (XCirculateEvent)wrap(XCirculateEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XCirculateEvent createSafe(long address) {
/* 190 */     return (address == 0L) ? null : (XCirculateEvent)wrap(XCirculateEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 199 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 208 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 217 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 218 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 228 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 234 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCirculateEvent mallocStack() {
/* 241 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCirculateEvent callocStack() {
/* 246 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCirculateEvent mallocStack(MemoryStack stack) {
/* 255 */     return (XCirculateEvent)wrap(XCirculateEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCirculateEvent callocStack(MemoryStack stack) {
/* 264 */     return (XCirculateEvent)wrap(XCirculateEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 273 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 282 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 292 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 302 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 308 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 310 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 312 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 314 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nevent(long struct) {
/* 316 */     return MemoryUtil.memGetCLong(struct + EVENT);
/*     */   } public static long nwindow(long struct) {
/* 318 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static int nplace(long struct) {
/* 320 */     return UNSAFE.getInt(null, struct + PLACE);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 323 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 325 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 327 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 329 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nevent(long struct, long value) {
/* 331 */     MemoryUtil.memPutCLong(struct + EVENT, value);
/*     */   } public static void nwindow(long struct, long value) {
/* 333 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nplace(long struct, int value) {
/* 335 */     UNSAFE.putInt(null, struct + PLACE, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 343 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 353 */     for (int i = 0; i < count; i++) {
/* 354 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XCirculateEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 363 */     private static final XCirculateEvent ELEMENT_FACTORY = XCirculateEvent.create(-1L);
/*     */ 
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
/* 375 */       super(container, container.remaining() / XCirculateEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 379 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 383 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 388 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XCirculateEvent getElementFactory() {
/* 393 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 397 */       return XCirculateEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 400 */       return XCirculateEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 403 */       return (XCirculateEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 406 */       return XCirculateEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long event() {
/* 409 */       return XCirculateEvent.nevent(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 412 */       return XCirculateEvent.nwindow(address());
/*     */     } public int place() {
/* 414 */       return XCirculateEvent.nplace(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 417 */       XCirculateEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 419 */       XCirculateEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 421 */       XCirculateEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 423 */       XCirculateEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer event(@NativeType("Window") long value) {
/* 425 */       XCirculateEvent.nevent(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 427 */       XCirculateEvent.nwindow(address(), value); return this;
/*     */     } public Buffer place(int value) {
/* 429 */       XCirculateEvent.nplace(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XCirculateEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */