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
/*     */ public class XResizeRequestEvent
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
/*     */   public static final int WIDTH;
/*     */   public static final int HEIGHT;
/*     */   
/*     */   static {
/*  61 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  62 */           __member(4), 
/*  63 */           __member(CLONG_SIZE), 
/*  64 */           __member(4), 
/*  65 */           __member(POINTER_SIZE), 
/*  66 */           __member(CLONG_SIZE), 
/*  67 */           __member(4), 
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
/*  78 */     WINDOW = layout.offsetof(4);
/*  79 */     WIDTH = layout.offsetof(5);
/*  80 */     HEIGHT = layout.offsetof(6);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XResizeRequestEvent(ByteBuffer container) {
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
/*     */   public long window() {
/* 109 */     return nwindow(address());
/*     */   } public int width() {
/* 111 */     return nwidth(address());
/*     */   } public int height() {
/* 113 */     return nheight(address());
/*     */   }
/*     */   public XResizeRequestEvent type(int value) {
/* 116 */     ntype(address(), value); return this;
/*     */   } public XResizeRequestEvent serial(@NativeType("unsigned long") long value) {
/* 118 */     nserial(address(), value); return this;
/*     */   } public XResizeRequestEvent send_event(@NativeType("Bool") boolean value) {
/* 120 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XResizeRequestEvent display(@NativeType("Display *") long value) {
/* 122 */     ndisplay(address(), value); return this;
/*     */   } public XResizeRequestEvent window(@NativeType("Window") long value) {
/* 124 */     nwindow(address(), value); return this;
/*     */   } public XResizeRequestEvent width(int value) {
/* 126 */     nwidth(address(), value); return this;
/*     */   } public XResizeRequestEvent height(int value) {
/* 128 */     nheight(address(), value); return this;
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
/*     */   public XResizeRequestEvent set(int type, long serial, boolean send_event, long display, long window, int width, int height) {
/* 140 */     type(type);
/* 141 */     serial(serial);
/* 142 */     send_event(send_event);
/* 143 */     display(display);
/* 144 */     window(window);
/* 145 */     width(width);
/* 146 */     height(height);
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
/*     */   public XResizeRequestEvent set(XResizeRequestEvent src) {
/* 159 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 160 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XResizeRequestEvent malloc() {
/* 167 */     return (XResizeRequestEvent)wrap(XResizeRequestEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XResizeRequestEvent calloc() {
/* 172 */     return (XResizeRequestEvent)wrap(XResizeRequestEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XResizeRequestEvent create() {
/* 177 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 178 */     return (XResizeRequestEvent)wrap(XResizeRequestEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XResizeRequestEvent create(long address) {
/* 183 */     return (XResizeRequestEvent)wrap(XResizeRequestEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XResizeRequestEvent createSafe(long address) {
/* 189 */     return (address == 0L) ? null : (XResizeRequestEvent)wrap(XResizeRequestEvent.class, address);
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
/*     */   public static XResizeRequestEvent mallocStack() {
/* 240 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XResizeRequestEvent callocStack() {
/* 245 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XResizeRequestEvent mallocStack(MemoryStack stack) {
/* 254 */     return (XResizeRequestEvent)wrap(XResizeRequestEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XResizeRequestEvent callocStack(MemoryStack stack) {
/* 263 */     return (XResizeRequestEvent)wrap(XResizeRequestEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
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
/*     */   } public static long nwindow(long struct) {
/* 315 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static int nwidth(long struct) {
/* 317 */     return UNSAFE.getInt(null, struct + WIDTH);
/*     */   } public static int nheight(long struct) {
/* 319 */     return UNSAFE.getInt(null, struct + HEIGHT);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 322 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 324 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 326 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 328 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nwindow(long struct, long value) {
/* 330 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nwidth(long struct, int value) {
/* 332 */     UNSAFE.putInt(null, struct + WIDTH, value);
/*     */   } public static void nheight(long struct, int value) {
/* 334 */     UNSAFE.putInt(null, struct + HEIGHT, value);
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
/*     */     extends StructBuffer<XResizeRequestEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 362 */     private static final XResizeRequestEvent ELEMENT_FACTORY = XResizeRequestEvent.create(-1L);
/*     */ 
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
/* 374 */       super(container, container.remaining() / XResizeRequestEvent.SIZEOF);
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
/*     */     protected XResizeRequestEvent getElementFactory() {
/* 392 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 396 */       return XResizeRequestEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 399 */       return XResizeRequestEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 402 */       return (XResizeRequestEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 405 */       return XResizeRequestEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 408 */       return XResizeRequestEvent.nwindow(address());
/*     */     } public int width() {
/* 410 */       return XResizeRequestEvent.nwidth(address());
/*     */     } public int height() {
/* 412 */       return XResizeRequestEvent.nheight(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 415 */       XResizeRequestEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 417 */       XResizeRequestEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 419 */       XResizeRequestEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 421 */       XResizeRequestEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 423 */       XResizeRequestEvent.nwindow(address(), value); return this;
/*     */     } public Buffer width(int value) {
/* 425 */       XResizeRequestEvent.nwidth(address(), value); return this;
/*     */     } public Buffer height(int value) {
/* 427 */       XResizeRequestEvent.nheight(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XResizeRequestEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */