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
/*     */ public class XVisibilityEvent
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
/*     */   public static final int STATE;
/*     */   
/*     */   static {
/*  60 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  61 */           __member(4), 
/*  62 */           __member(CLONG_SIZE), 
/*  63 */           __member(4), 
/*  64 */           __member(POINTER_SIZE), 
/*  65 */           __member(CLONG_SIZE), 
/*  66 */           __member(4)
/*     */         });
/*     */     
/*  69 */     SIZEOF = layout.getSize();
/*  70 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  72 */     TYPE = layout.offsetof(0);
/*  73 */     SERIAL = layout.offsetof(1);
/*  74 */     SEND_EVENT = layout.offsetof(2);
/*  75 */     DISPLAY = layout.offsetof(3);
/*  76 */     WINDOW = layout.offsetof(4);
/*  77 */     STATE = layout.offsetof(5);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XVisibilityEvent(ByteBuffer container) {
/*  87 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  91 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/*  94 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/*  97 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 100 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 103 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 106 */     return nwindow(address());
/*     */   } public int state() {
/* 108 */     return nstate(address());
/*     */   }
/*     */   public XVisibilityEvent type(int value) {
/* 111 */     ntype(address(), value); return this;
/*     */   } public XVisibilityEvent serial(@NativeType("unsigned long") long value) {
/* 113 */     nserial(address(), value); return this;
/*     */   } public XVisibilityEvent send_event(@NativeType("Bool") boolean value) {
/* 115 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XVisibilityEvent display(@NativeType("Display *") long value) {
/* 117 */     ndisplay(address(), value); return this;
/*     */   } public XVisibilityEvent window(@NativeType("Window") long value) {
/* 119 */     nwindow(address(), value); return this;
/*     */   } public XVisibilityEvent state(int value) {
/* 121 */     nstate(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XVisibilityEvent set(int type, long serial, boolean send_event, long display, long window, int state) {
/* 132 */     type(type);
/* 133 */     serial(serial);
/* 134 */     send_event(send_event);
/* 135 */     display(display);
/* 136 */     window(window);
/* 137 */     state(state);
/*     */     
/* 139 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XVisibilityEvent set(XVisibilityEvent src) {
/* 150 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 151 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XVisibilityEvent malloc() {
/* 158 */     return (XVisibilityEvent)wrap(XVisibilityEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XVisibilityEvent calloc() {
/* 163 */     return (XVisibilityEvent)wrap(XVisibilityEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XVisibilityEvent create() {
/* 168 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 169 */     return (XVisibilityEvent)wrap(XVisibilityEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XVisibilityEvent create(long address) {
/* 174 */     return (XVisibilityEvent)wrap(XVisibilityEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XVisibilityEvent createSafe(long address) {
/* 180 */     return (address == 0L) ? null : (XVisibilityEvent)wrap(XVisibilityEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 189 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 198 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 207 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 208 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 218 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 224 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XVisibilityEvent mallocStack() {
/* 231 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XVisibilityEvent callocStack() {
/* 236 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XVisibilityEvent mallocStack(MemoryStack stack) {
/* 245 */     return (XVisibilityEvent)wrap(XVisibilityEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XVisibilityEvent callocStack(MemoryStack stack) {
/* 254 */     return (XVisibilityEvent)wrap(XVisibilityEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 263 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 272 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 282 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 292 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 298 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 300 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 302 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 304 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nwindow(long struct) {
/* 306 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static int nstate(long struct) {
/* 308 */     return UNSAFE.getInt(null, struct + STATE);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 311 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 313 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 315 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 317 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nwindow(long struct, long value) {
/* 319 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nstate(long struct, int value) {
/* 321 */     UNSAFE.putInt(null, struct + STATE, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 329 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 339 */     for (int i = 0; i < count; i++) {
/* 340 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XVisibilityEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 349 */     private static final XVisibilityEvent ELEMENT_FACTORY = XVisibilityEvent.create(-1L);
/*     */ 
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
/* 361 */       super(container, container.remaining() / XVisibilityEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 365 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 369 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 374 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XVisibilityEvent getElementFactory() {
/* 379 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 383 */       return XVisibilityEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 386 */       return XVisibilityEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 389 */       return (XVisibilityEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 392 */       return XVisibilityEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 395 */       return XVisibilityEvent.nwindow(address());
/*     */     } public int state() {
/* 397 */       return XVisibilityEvent.nstate(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 400 */       XVisibilityEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 402 */       XVisibilityEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 404 */       XVisibilityEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 406 */       XVisibilityEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 408 */       XVisibilityEvent.nwindow(address(), value); return this;
/*     */     } public Buffer state(int value) {
/* 410 */       XVisibilityEvent.nstate(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XVisibilityEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */