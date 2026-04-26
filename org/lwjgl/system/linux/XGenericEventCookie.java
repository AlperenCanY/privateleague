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
/*     */ public class XGenericEventCookie
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int TYPE;
/*     */   public static final int SERIAL;
/*     */   public static final int SEND_EVENT;
/*     */   public static final int DISPLAY;
/*     */   public static final int EXTENSION;
/*     */   public static final int EVTYPE;
/*     */   public static final int COOKIE;
/*     */   public static final int DATA;
/*     */   
/*     */   static {
/*  67 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  68 */           __member(4), 
/*  69 */           __member(CLONG_SIZE), 
/*  70 */           __member(4), 
/*  71 */           __member(POINTER_SIZE), 
/*  72 */           __member(4), 
/*  73 */           __member(4), 
/*  74 */           __member(4), 
/*  75 */           __member(POINTER_SIZE)
/*     */         });
/*     */     
/*  78 */     SIZEOF = layout.getSize();
/*  79 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  81 */     TYPE = layout.offsetof(0);
/*  82 */     SERIAL = layout.offsetof(1);
/*  83 */     SEND_EVENT = layout.offsetof(2);
/*  84 */     DISPLAY = layout.offsetof(3);
/*  85 */     EXTENSION = layout.offsetof(4);
/*  86 */     EVTYPE = layout.offsetof(5);
/*  87 */     COOKIE = layout.offsetof(6);
/*  88 */     DATA = layout.offsetof(7);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XGenericEventCookie(ByteBuffer container) {
/*  98 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 102 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 105 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 108 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 111 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 114 */     return ndisplay(address());
/*     */   } public int extension() {
/* 116 */     return nextension(address());
/*     */   } public int evtype() {
/* 118 */     return nevtype(address());
/*     */   } @NativeType("unsigned int")
/*     */   public int cookie() {
/* 121 */     return ncookie(address());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("void *")
/*     */   public ByteBuffer data(int capacity) {
/* 128 */     return ndata(address(), capacity);
/*     */   }
/*     */   public XGenericEventCookie type(int value) {
/* 131 */     ntype(address(), value); return this;
/*     */   } public XGenericEventCookie serial(@NativeType("unsigned long") long value) {
/* 133 */     nserial(address(), value); return this;
/*     */   } public XGenericEventCookie send_event(@NativeType("Bool") boolean value) {
/* 135 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XGenericEventCookie display(@NativeType("Display *") long value) {
/* 137 */     ndisplay(address(), value); return this;
/*     */   } public XGenericEventCookie extension(int value) {
/* 139 */     nextension(address(), value); return this;
/*     */   } public XGenericEventCookie evtype(int value) {
/* 141 */     nevtype(address(), value); return this;
/*     */   } public XGenericEventCookie cookie(@NativeType("unsigned int") int value) {
/* 143 */     ncookie(address(), value); return this;
/*     */   } public XGenericEventCookie data(@NativeType("void *") ByteBuffer value) {
/* 145 */     ndata(address(), value); return this;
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
/*     */   public XGenericEventCookie set(int type, long serial, boolean send_event, long display, int extension, int evtype, int cookie, ByteBuffer data) {
/* 158 */     type(type);
/* 159 */     serial(serial);
/* 160 */     send_event(send_event);
/* 161 */     display(display);
/* 162 */     extension(extension);
/* 163 */     evtype(evtype);
/* 164 */     cookie(cookie);
/* 165 */     data(data);
/*     */     
/* 167 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XGenericEventCookie set(XGenericEventCookie src) {
/* 178 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 179 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGenericEventCookie malloc() {
/* 186 */     return (XGenericEventCookie)wrap(XGenericEventCookie.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGenericEventCookie calloc() {
/* 191 */     return (XGenericEventCookie)wrap(XGenericEventCookie.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGenericEventCookie create() {
/* 196 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 197 */     return (XGenericEventCookie)wrap(XGenericEventCookie.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGenericEventCookie create(long address) {
/* 202 */     return (XGenericEventCookie)wrap(XGenericEventCookie.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XGenericEventCookie createSafe(long address) {
/* 208 */     return (address == 0L) ? null : (XGenericEventCookie)wrap(XGenericEventCookie.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 217 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 226 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 235 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 236 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 246 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 252 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGenericEventCookie mallocStack() {
/* 259 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGenericEventCookie callocStack() {
/* 264 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGenericEventCookie mallocStack(MemoryStack stack) {
/* 273 */     return (XGenericEventCookie)wrap(XGenericEventCookie.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGenericEventCookie callocStack(MemoryStack stack) {
/* 282 */     return (XGenericEventCookie)wrap(XGenericEventCookie.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 291 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 300 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 310 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 320 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 326 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 328 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 330 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 332 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static int nextension(long struct) {
/* 334 */     return UNSAFE.getInt(null, struct + EXTENSION);
/*     */   } public static int nevtype(long struct) {
/* 336 */     return UNSAFE.getInt(null, struct + EVTYPE);
/*     */   } public static int ncookie(long struct) {
/* 338 */     return UNSAFE.getInt(null, struct + COOKIE);
/*     */   } public static ByteBuffer ndata(long struct, int capacity) {
/* 340 */     return MemoryUtil.memByteBuffer(MemoryUtil.memGetAddress(struct + DATA), capacity);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 343 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 345 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 347 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 349 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nextension(long struct, int value) {
/* 351 */     UNSAFE.putInt(null, struct + EXTENSION, value);
/*     */   } public static void nevtype(long struct, int value) {
/* 353 */     UNSAFE.putInt(null, struct + EVTYPE, value);
/*     */   } public static void ncookie(long struct, int value) {
/* 355 */     UNSAFE.putInt(null, struct + COOKIE, value);
/*     */   } public static void ndata(long struct, ByteBuffer value) {
/* 357 */     MemoryUtil.memPutAddress(struct + DATA, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 365 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/* 366 */     Checks.check(MemoryUtil.memGetAddress(struct + DATA));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 376 */     for (int i = 0; i < count; i++) {
/* 377 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XGenericEventCookie, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 386 */     private static final XGenericEventCookie ELEMENT_FACTORY = XGenericEventCookie.create(-1L);
/*     */ 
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
/* 398 */       super(container, container.remaining() / XGenericEventCookie.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 402 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 406 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 411 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XGenericEventCookie getElementFactory() {
/* 416 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 420 */       return XGenericEventCookie.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 423 */       return XGenericEventCookie.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 426 */       return (XGenericEventCookie.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 429 */       return XGenericEventCookie.ndisplay(address());
/*     */     } public int extension() {
/* 431 */       return XGenericEventCookie.nextension(address());
/*     */     } public int evtype() {
/* 433 */       return XGenericEventCookie.nevtype(address());
/*     */     } @NativeType("unsigned int")
/*     */     public int cookie() {
/* 436 */       return XGenericEventCookie.ncookie(address());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     @NativeType("void *")
/*     */     public ByteBuffer data(int capacity) {
/* 443 */       return XGenericEventCookie.ndata(address(), capacity);
/*     */     }
/*     */     public Buffer type(int value) {
/* 446 */       XGenericEventCookie.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 448 */       XGenericEventCookie.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 450 */       XGenericEventCookie.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 452 */       XGenericEventCookie.ndisplay(address(), value); return this;
/*     */     } public Buffer extension(int value) {
/* 454 */       XGenericEventCookie.nextension(address(), value); return this;
/*     */     } public Buffer evtype(int value) {
/* 456 */       XGenericEventCookie.nevtype(address(), value); return this;
/*     */     } public Buffer cookie(@NativeType("unsigned int") int value) {
/* 458 */       XGenericEventCookie.ncookie(address(), value); return this;
/*     */     } public Buffer data(@NativeType("void *") ByteBuffer value) {
/* 460 */       XGenericEventCookie.ndata(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XGenericEventCookie.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */