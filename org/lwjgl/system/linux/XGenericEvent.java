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
/*     */ public class XGenericEvent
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
/*     */   
/*     */   static {
/*  63 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  64 */           __member(4), 
/*  65 */           __member(CLONG_SIZE), 
/*  66 */           __member(4), 
/*  67 */           __member(POINTER_SIZE), 
/*  68 */           __member(4), 
/*  69 */           __member(4)
/*     */         });
/*     */     
/*  72 */     SIZEOF = layout.getSize();
/*  73 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  75 */     TYPE = layout.offsetof(0);
/*  76 */     SERIAL = layout.offsetof(1);
/*  77 */     SEND_EVENT = layout.offsetof(2);
/*  78 */     DISPLAY = layout.offsetof(3);
/*  79 */     EXTENSION = layout.offsetof(4);
/*  80 */     EVTYPE = layout.offsetof(5);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XGenericEvent(ByteBuffer container) {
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
/*     */   } public int extension() {
/* 108 */     return nextension(address());
/*     */   } public int evtype() {
/* 110 */     return nevtype(address());
/*     */   }
/*     */   public XGenericEvent type(int value) {
/* 113 */     ntype(address(), value); return this;
/*     */   } public XGenericEvent serial(@NativeType("unsigned long") long value) {
/* 115 */     nserial(address(), value); return this;
/*     */   } public XGenericEvent send_event(@NativeType("Bool") boolean value) {
/* 117 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XGenericEvent display(@NativeType("Display *") long value) {
/* 119 */     ndisplay(address(), value); return this;
/*     */   } public XGenericEvent extension(int value) {
/* 121 */     nextension(address(), value); return this;
/*     */   } public XGenericEvent evtype(int value) {
/* 123 */     nevtype(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XGenericEvent set(int type, long serial, boolean send_event, long display, int extension, int evtype) {
/* 134 */     type(type);
/* 135 */     serial(serial);
/* 136 */     send_event(send_event);
/* 137 */     display(display);
/* 138 */     extension(extension);
/* 139 */     evtype(evtype);
/*     */     
/* 141 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XGenericEvent set(XGenericEvent src) {
/* 152 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 153 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGenericEvent malloc() {
/* 160 */     return (XGenericEvent)wrap(XGenericEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGenericEvent calloc() {
/* 165 */     return (XGenericEvent)wrap(XGenericEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGenericEvent create() {
/* 170 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 171 */     return (XGenericEvent)wrap(XGenericEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGenericEvent create(long address) {
/* 176 */     return (XGenericEvent)wrap(XGenericEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XGenericEvent createSafe(long address) {
/* 182 */     return (address == 0L) ? null : (XGenericEvent)wrap(XGenericEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 191 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 200 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 209 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 210 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 220 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 226 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGenericEvent mallocStack() {
/* 233 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XGenericEvent callocStack() {
/* 238 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGenericEvent mallocStack(MemoryStack stack) {
/* 247 */     return (XGenericEvent)wrap(XGenericEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XGenericEvent callocStack(MemoryStack stack) {
/* 256 */     return (XGenericEvent)wrap(XGenericEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 265 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 274 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 284 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 294 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 300 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 302 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 304 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 306 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static int nextension(long struct) {
/* 308 */     return UNSAFE.getInt(null, struct + EXTENSION);
/*     */   } public static int nevtype(long struct) {
/* 310 */     return UNSAFE.getInt(null, struct + EVTYPE);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 313 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 315 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 317 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 319 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nextension(long struct, int value) {
/* 321 */     UNSAFE.putInt(null, struct + EXTENSION, value);
/*     */   } public static void nevtype(long struct, int value) {
/* 323 */     UNSAFE.putInt(null, struct + EVTYPE, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 331 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 341 */     for (int i = 0; i < count; i++) {
/* 342 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XGenericEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 351 */     private static final XGenericEvent ELEMENT_FACTORY = XGenericEvent.create(-1L);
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
/* 363 */       super(container, container.remaining() / XGenericEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 367 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 371 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 376 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XGenericEvent getElementFactory() {
/* 381 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 385 */       return XGenericEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 388 */       return XGenericEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 391 */       return (XGenericEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 394 */       return XGenericEvent.ndisplay(address());
/*     */     } public int extension() {
/* 396 */       return XGenericEvent.nextension(address());
/*     */     } public int evtype() {
/* 398 */       return XGenericEvent.nevtype(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 401 */       XGenericEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 403 */       XGenericEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 405 */       XGenericEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 407 */       XGenericEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer extension(int value) {
/* 409 */       XGenericEvent.nextension(address(), value); return this;
/*     */     } public Buffer evtype(int value) {
/* 411 */       XGenericEvent.nevtype(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XGenericEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */