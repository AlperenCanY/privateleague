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
/*     */ public class XFocusChangeEvent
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
/*     */   public static final int MODE;
/*     */   public static final int DETAIL;
/*     */   
/*     */   static {
/*  64 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  65 */           __member(4), 
/*  66 */           __member(CLONG_SIZE), 
/*  67 */           __member(4), 
/*  68 */           __member(POINTER_SIZE), 
/*  69 */           __member(CLONG_SIZE), 
/*  70 */           __member(4), 
/*  71 */           __member(4)
/*     */         });
/*     */     
/*  74 */     SIZEOF = layout.getSize();
/*  75 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  77 */     TYPE = layout.offsetof(0);
/*  78 */     SERIAL = layout.offsetof(1);
/*  79 */     SEND_EVENT = layout.offsetof(2);
/*  80 */     DISPLAY = layout.offsetof(3);
/*  81 */     WINDOW = layout.offsetof(4);
/*  82 */     MODE = layout.offsetof(5);
/*  83 */     DETAIL = layout.offsetof(6);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XFocusChangeEvent(ByteBuffer container) {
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
/*     */   public long window() {
/* 112 */     return nwindow(address());
/*     */   } public int mode() {
/* 114 */     return nmode(address());
/*     */   } public int detail() {
/* 116 */     return ndetail(address());
/*     */   }
/*     */   public XFocusChangeEvent type(int value) {
/* 119 */     ntype(address(), value); return this;
/*     */   } public XFocusChangeEvent serial(@NativeType("unsigned long") long value) {
/* 121 */     nserial(address(), value); return this;
/*     */   } public XFocusChangeEvent send_event(@NativeType("Bool") boolean value) {
/* 123 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XFocusChangeEvent display(@NativeType("Display *") long value) {
/* 125 */     ndisplay(address(), value); return this;
/*     */   } public XFocusChangeEvent window(@NativeType("Window") long value) {
/* 127 */     nwindow(address(), value); return this;
/*     */   } public XFocusChangeEvent mode(int value) {
/* 129 */     nmode(address(), value); return this;
/*     */   } public XFocusChangeEvent detail(int value) {
/* 131 */     ndetail(address(), value); return this;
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
/*     */   public XFocusChangeEvent set(int type, long serial, boolean send_event, long display, long window, int mode, int detail) {
/* 143 */     type(type);
/* 144 */     serial(serial);
/* 145 */     send_event(send_event);
/* 146 */     display(display);
/* 147 */     window(window);
/* 148 */     mode(mode);
/* 149 */     detail(detail);
/*     */     
/* 151 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XFocusChangeEvent set(XFocusChangeEvent src) {
/* 162 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 163 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XFocusChangeEvent malloc() {
/* 170 */     return (XFocusChangeEvent)wrap(XFocusChangeEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XFocusChangeEvent calloc() {
/* 175 */     return (XFocusChangeEvent)wrap(XFocusChangeEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XFocusChangeEvent create() {
/* 180 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 181 */     return (XFocusChangeEvent)wrap(XFocusChangeEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XFocusChangeEvent create(long address) {
/* 186 */     return (XFocusChangeEvent)wrap(XFocusChangeEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XFocusChangeEvent createSafe(long address) {
/* 192 */     return (address == 0L) ? null : (XFocusChangeEvent)wrap(XFocusChangeEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 201 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 210 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 219 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 220 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 230 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 236 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XFocusChangeEvent mallocStack() {
/* 243 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XFocusChangeEvent callocStack() {
/* 248 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XFocusChangeEvent mallocStack(MemoryStack stack) {
/* 257 */     return (XFocusChangeEvent)wrap(XFocusChangeEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XFocusChangeEvent callocStack(MemoryStack stack) {
/* 266 */     return (XFocusChangeEvent)wrap(XFocusChangeEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 275 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 284 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 294 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 304 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 310 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 312 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 314 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 316 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nwindow(long struct) {
/* 318 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static int nmode(long struct) {
/* 320 */     return UNSAFE.getInt(null, struct + MODE);
/*     */   } public static int ndetail(long struct) {
/* 322 */     return UNSAFE.getInt(null, struct + DETAIL);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 325 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 327 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 329 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 331 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nwindow(long struct, long value) {
/* 333 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nmode(long struct, int value) {
/* 335 */     UNSAFE.putInt(null, struct + MODE, value);
/*     */   } public static void ndetail(long struct, int value) {
/* 337 */     UNSAFE.putInt(null, struct + DETAIL, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 345 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 355 */     for (int i = 0; i < count; i++) {
/* 356 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XFocusChangeEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 365 */     private static final XFocusChangeEvent ELEMENT_FACTORY = XFocusChangeEvent.create(-1L);
/*     */ 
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
/* 377 */       super(container, container.remaining() / XFocusChangeEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 381 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 385 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 390 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XFocusChangeEvent getElementFactory() {
/* 395 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 399 */       return XFocusChangeEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 402 */       return XFocusChangeEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 405 */       return (XFocusChangeEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 408 */       return XFocusChangeEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 411 */       return XFocusChangeEvent.nwindow(address());
/*     */     } public int mode() {
/* 413 */       return XFocusChangeEvent.nmode(address());
/*     */     } public int detail() {
/* 415 */       return XFocusChangeEvent.ndetail(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 418 */       XFocusChangeEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 420 */       XFocusChangeEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 422 */       XFocusChangeEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 424 */       XFocusChangeEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 426 */       XFocusChangeEvent.nwindow(address(), value); return this;
/*     */     } public Buffer mode(int value) {
/* 428 */       XFocusChangeEvent.nmode(address(), value); return this;
/*     */     } public Buffer detail(int value) {
/* 430 */       XFocusChangeEvent.ndetail(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XFocusChangeEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */