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
/*     */ public class XCirculateRequestEvent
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
/*  78 */     PARENT = layout.offsetof(4);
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
/*     */   public XCirculateRequestEvent(ByteBuffer container) {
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
/*     */   public long parent() {
/* 109 */     return nparent(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 112 */     return nwindow(address());
/*     */   } public int place() {
/* 114 */     return nplace(address());
/*     */   }
/*     */   public XCirculateRequestEvent type(int value) {
/* 117 */     ntype(address(), value); return this;
/*     */   } public XCirculateRequestEvent serial(@NativeType("unsigned long") long value) {
/* 119 */     nserial(address(), value); return this;
/*     */   } public XCirculateRequestEvent send_event(@NativeType("Bool") boolean value) {
/* 121 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XCirculateRequestEvent display(@NativeType("Display *") long value) {
/* 123 */     ndisplay(address(), value); return this;
/*     */   } public XCirculateRequestEvent parent(@NativeType("Window") long value) {
/* 125 */     nparent(address(), value); return this;
/*     */   } public XCirculateRequestEvent window(@NativeType("Window") long value) {
/* 127 */     nwindow(address(), value); return this;
/*     */   } public XCirculateRequestEvent place(int value) {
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
/*     */   public XCirculateRequestEvent set(int type, long serial, boolean send_event, long display, long parent, long window, int place) {
/* 141 */     type(type);
/* 142 */     serial(serial);
/* 143 */     send_event(send_event);
/* 144 */     display(display);
/* 145 */     parent(parent);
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
/*     */   public XCirculateRequestEvent set(XCirculateRequestEvent src) {
/* 160 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 161 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCirculateRequestEvent malloc() {
/* 168 */     return (XCirculateRequestEvent)wrap(XCirculateRequestEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCirculateRequestEvent calloc() {
/* 173 */     return (XCirculateRequestEvent)wrap(XCirculateRequestEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCirculateRequestEvent create() {
/* 178 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 179 */     return (XCirculateRequestEvent)wrap(XCirculateRequestEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCirculateRequestEvent create(long address) {
/* 184 */     return (XCirculateRequestEvent)wrap(XCirculateRequestEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XCirculateRequestEvent createSafe(long address) {
/* 190 */     return (address == 0L) ? null : (XCirculateRequestEvent)wrap(XCirculateRequestEvent.class, address);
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
/*     */   public static XCirculateRequestEvent mallocStack() {
/* 241 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XCirculateRequestEvent callocStack() {
/* 246 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCirculateRequestEvent mallocStack(MemoryStack stack) {
/* 255 */     return (XCirculateRequestEvent)wrap(XCirculateRequestEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XCirculateRequestEvent callocStack(MemoryStack stack) {
/* 264 */     return (XCirculateRequestEvent)wrap(XCirculateRequestEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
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
/*     */   } public static long nparent(long struct) {
/* 316 */     return MemoryUtil.memGetCLong(struct + PARENT);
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
/*     */   } public static void nparent(long struct, long value) {
/* 331 */     MemoryUtil.memPutCLong(struct + PARENT, value);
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
/*     */     extends StructBuffer<XCirculateRequestEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 363 */     private static final XCirculateRequestEvent ELEMENT_FACTORY = XCirculateRequestEvent.create(-1L);
/*     */ 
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
/* 375 */       super(container, container.remaining() / XCirculateRequestEvent.SIZEOF);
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
/*     */     protected XCirculateRequestEvent getElementFactory() {
/* 393 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 397 */       return XCirculateRequestEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 400 */       return XCirculateRequestEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 403 */       return (XCirculateRequestEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 406 */       return XCirculateRequestEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long parent() {
/* 409 */       return XCirculateRequestEvent.nparent(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 412 */       return XCirculateRequestEvent.nwindow(address());
/*     */     } public int place() {
/* 414 */       return XCirculateRequestEvent.nplace(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 417 */       XCirculateRequestEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 419 */       XCirculateRequestEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 421 */       XCirculateRequestEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 423 */       XCirculateRequestEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer parent(@NativeType("Window") long value) {
/* 425 */       XCirculateRequestEvent.nparent(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 427 */       XCirculateRequestEvent.nwindow(address(), value); return this;
/*     */     } public Buffer place(int value) {
/* 429 */       XCirculateRequestEvent.nplace(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XCirculateRequestEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */