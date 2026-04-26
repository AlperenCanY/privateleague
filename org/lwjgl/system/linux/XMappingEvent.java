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
/*     */ public class XMappingEvent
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
/*     */   public static final int REQUEST;
/*     */   public static final int FIRST_KEYCODE;
/*     */   public static final int COUNT;
/*     */   
/*     */   static {
/*  66 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  67 */           __member(4), 
/*  68 */           __member(CLONG_SIZE), 
/*  69 */           __member(4), 
/*  70 */           __member(POINTER_SIZE), 
/*  71 */           __member(CLONG_SIZE), 
/*  72 */           __member(4), 
/*  73 */           __member(4), 
/*  74 */           __member(4)
/*     */         });
/*     */     
/*  77 */     SIZEOF = layout.getSize();
/*  78 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  80 */     TYPE = layout.offsetof(0);
/*  81 */     SERIAL = layout.offsetof(1);
/*  82 */     SEND_EVENT = layout.offsetof(2);
/*  83 */     DISPLAY = layout.offsetof(3);
/*  84 */     WINDOW = layout.offsetof(4);
/*  85 */     REQUEST = layout.offsetof(5);
/*  86 */     FIRST_KEYCODE = layout.offsetof(6);
/*  87 */     COUNT = layout.offsetof(7);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XMappingEvent(ByteBuffer container) {
/*  97 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 101 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 104 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 107 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 110 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 113 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 116 */     return nwindow(address());
/*     */   } public int request() {
/* 118 */     return nrequest(address());
/*     */   } public int first_keycode() {
/* 120 */     return nfirst_keycode(address());
/*     */   } public int count() {
/* 122 */     return ncount(address());
/*     */   }
/*     */   public XMappingEvent type(int value) {
/* 125 */     ntype(address(), value); return this;
/*     */   } public XMappingEvent serial(@NativeType("unsigned long") long value) {
/* 127 */     nserial(address(), value); return this;
/*     */   } public XMappingEvent send_event(@NativeType("Bool") boolean value) {
/* 129 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XMappingEvent display(@NativeType("Display *") long value) {
/* 131 */     ndisplay(address(), value); return this;
/*     */   } public XMappingEvent window(@NativeType("Window") long value) {
/* 133 */     nwindow(address(), value); return this;
/*     */   } public XMappingEvent request(int value) {
/* 135 */     nrequest(address(), value); return this;
/*     */   } public XMappingEvent first_keycode(int value) {
/* 137 */     nfirst_keycode(address(), value); return this;
/*     */   } public XMappingEvent count(int value) {
/* 139 */     ncount(address(), value); return this;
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
/*     */   public XMappingEvent set(int type, long serial, boolean send_event, long display, long window, int request, int first_keycode, int count) {
/* 152 */     type(type);
/* 153 */     serial(serial);
/* 154 */     send_event(send_event);
/* 155 */     display(display);
/* 156 */     window(window);
/* 157 */     request(request);
/* 158 */     first_keycode(first_keycode);
/* 159 */     count(count);
/*     */     
/* 161 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XMappingEvent set(XMappingEvent src) {
/* 172 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 173 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XMappingEvent malloc() {
/* 180 */     return (XMappingEvent)wrap(XMappingEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XMappingEvent calloc() {
/* 185 */     return (XMappingEvent)wrap(XMappingEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XMappingEvent create() {
/* 190 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 191 */     return (XMappingEvent)wrap(XMappingEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XMappingEvent create(long address) {
/* 196 */     return (XMappingEvent)wrap(XMappingEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XMappingEvent createSafe(long address) {
/* 202 */     return (address == 0L) ? null : (XMappingEvent)wrap(XMappingEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 211 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 220 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 229 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 230 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 240 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 246 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XMappingEvent mallocStack() {
/* 253 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XMappingEvent callocStack() {
/* 258 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XMappingEvent mallocStack(MemoryStack stack) {
/* 267 */     return (XMappingEvent)wrap(XMappingEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XMappingEvent callocStack(MemoryStack stack) {
/* 276 */     return (XMappingEvent)wrap(XMappingEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 285 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 294 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 304 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 314 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 320 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 322 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 324 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 326 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nwindow(long struct) {
/* 328 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static int nrequest(long struct) {
/* 330 */     return UNSAFE.getInt(null, struct + REQUEST);
/*     */   } public static int nfirst_keycode(long struct) {
/* 332 */     return UNSAFE.getInt(null, struct + FIRST_KEYCODE);
/*     */   } public static int ncount(long struct) {
/* 334 */     return UNSAFE.getInt(null, struct + COUNT);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 337 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 339 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 341 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 343 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nwindow(long struct, long value) {
/* 345 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nrequest(long struct, int value) {
/* 347 */     UNSAFE.putInt(null, struct + REQUEST, value);
/*     */   } public static void nfirst_keycode(long struct, int value) {
/* 349 */     UNSAFE.putInt(null, struct + FIRST_KEYCODE, value);
/*     */   } public static void ncount(long struct, int value) {
/* 351 */     UNSAFE.putInt(null, struct + COUNT, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 359 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 369 */     for (int i = 0; i < count; i++) {
/* 370 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XMappingEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 379 */     private static final XMappingEvent ELEMENT_FACTORY = XMappingEvent.create(-1L);
/*     */ 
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
/* 391 */       super(container, container.remaining() / XMappingEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 395 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 399 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 404 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XMappingEvent getElementFactory() {
/* 409 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 413 */       return XMappingEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 416 */       return XMappingEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 419 */       return (XMappingEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 422 */       return XMappingEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 425 */       return XMappingEvent.nwindow(address());
/*     */     } public int request() {
/* 427 */       return XMappingEvent.nrequest(address());
/*     */     } public int first_keycode() {
/* 429 */       return XMappingEvent.nfirst_keycode(address());
/*     */     } public int count() {
/* 431 */       return XMappingEvent.ncount(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 434 */       XMappingEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 436 */       XMappingEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 438 */       XMappingEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 440 */       XMappingEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 442 */       XMappingEvent.nwindow(address(), value); return this;
/*     */     } public Buffer request(int value) {
/* 444 */       XMappingEvent.nrequest(address(), value); return this;
/*     */     } public Buffer first_keycode(int value) {
/* 446 */       XMappingEvent.nfirst_keycode(address(), value); return this;
/*     */     } public Buffer count(int value) {
/* 448 */       XMappingEvent.ncount(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XMappingEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */