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
/*     */ public class XErrorEvent
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int TYPE;
/*     */   public static final int DISPLAY;
/*     */   public static final int RESOURCEID;
/*     */   public static final int SERIAL;
/*     */   public static final int ERROR_CODE;
/*     */   public static final int REQUEST_CODE;
/*     */   public static final int MINOR_CODE;
/*     */   
/*     */   static {
/*  65 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  66 */           __member(4), 
/*  67 */           __member(POINTER_SIZE), 
/*  68 */           __member(CLONG_SIZE), 
/*  69 */           __member(CLONG_SIZE), 
/*  70 */           __member(1), 
/*  71 */           __member(1), 
/*  72 */           __member(1)
/*     */         });
/*     */     
/*  75 */     SIZEOF = layout.getSize();
/*  76 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  78 */     TYPE = layout.offsetof(0);
/*  79 */     DISPLAY = layout.offsetof(1);
/*  80 */     RESOURCEID = layout.offsetof(2);
/*  81 */     SERIAL = layout.offsetof(3);
/*  82 */     ERROR_CODE = layout.offsetof(4);
/*  83 */     REQUEST_CODE = layout.offsetof(5);
/*  84 */     MINOR_CODE = layout.offsetof(6);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XErrorEvent(ByteBuffer container) {
/*  94 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  98 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 101 */     return ntype(address());
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 104 */     return ndisplay(address());
/*     */   } @NativeType("XID")
/*     */   public long resourceid() {
/* 107 */     return nresourceid(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 110 */     return nserial(address());
/*     */   } @NativeType("unsigned char")
/*     */   public byte error_code() {
/* 113 */     return nerror_code(address());
/*     */   } @NativeType("unsigned char")
/*     */   public byte request_code() {
/* 116 */     return nrequest_code(address());
/*     */   } @NativeType("unsigned char")
/*     */   public byte minor_code() {
/* 119 */     return nminor_code(address());
/*     */   }
/*     */   public XErrorEvent type(int value) {
/* 122 */     ntype(address(), value); return this;
/*     */   } public XErrorEvent display(@NativeType("Display *") long value) {
/* 124 */     ndisplay(address(), value); return this;
/*     */   } public XErrorEvent resourceid(@NativeType("XID") long value) {
/* 126 */     nresourceid(address(), value); return this;
/*     */   } public XErrorEvent serial(@NativeType("unsigned long") long value) {
/* 128 */     nserial(address(), value); return this;
/*     */   } public XErrorEvent error_code(@NativeType("unsigned char") byte value) {
/* 130 */     nerror_code(address(), value); return this;
/*     */   } public XErrorEvent request_code(@NativeType("unsigned char") byte value) {
/* 132 */     nrequest_code(address(), value); return this;
/*     */   } public XErrorEvent minor_code(@NativeType("unsigned char") byte value) {
/* 134 */     nminor_code(address(), value); return this;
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
/*     */   public XErrorEvent set(int type, long display, long resourceid, long serial, byte error_code, byte request_code, byte minor_code) {
/* 146 */     type(type);
/* 147 */     display(display);
/* 148 */     resourceid(resourceid);
/* 149 */     serial(serial);
/* 150 */     error_code(error_code);
/* 151 */     request_code(request_code);
/* 152 */     minor_code(minor_code);
/*     */     
/* 154 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XErrorEvent set(XErrorEvent src) {
/* 165 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 166 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XErrorEvent malloc() {
/* 173 */     return (XErrorEvent)wrap(XErrorEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XErrorEvent calloc() {
/* 178 */     return (XErrorEvent)wrap(XErrorEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XErrorEvent create() {
/* 183 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 184 */     return (XErrorEvent)wrap(XErrorEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XErrorEvent create(long address) {
/* 189 */     return (XErrorEvent)wrap(XErrorEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XErrorEvent createSafe(long address) {
/* 195 */     return (address == 0L) ? null : (XErrorEvent)wrap(XErrorEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 204 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 213 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 222 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 223 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 233 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 239 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XErrorEvent mallocStack() {
/* 246 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XErrorEvent callocStack() {
/* 251 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XErrorEvent mallocStack(MemoryStack stack) {
/* 260 */     return (XErrorEvent)wrap(XErrorEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XErrorEvent callocStack(MemoryStack stack) {
/* 269 */     return (XErrorEvent)wrap(XErrorEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 278 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 287 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 297 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 307 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 313 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long ndisplay(long struct) {
/* 315 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nresourceid(long struct) {
/* 317 */     return MemoryUtil.memGetCLong(struct + RESOURCEID);
/*     */   } public static long nserial(long struct) {
/* 319 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static byte nerror_code(long struct) {
/* 321 */     return UNSAFE.getByte(null, struct + ERROR_CODE);
/*     */   } public static byte nrequest_code(long struct) {
/* 323 */     return UNSAFE.getByte(null, struct + REQUEST_CODE);
/*     */   } public static byte nminor_code(long struct) {
/* 325 */     return UNSAFE.getByte(null, struct + MINOR_CODE);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 328 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 330 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nresourceid(long struct, long value) {
/* 332 */     MemoryUtil.memPutCLong(struct + RESOURCEID, value);
/*     */   } public static void nserial(long struct, long value) {
/* 334 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nerror_code(long struct, byte value) {
/* 336 */     UNSAFE.putByte(null, struct + ERROR_CODE, value);
/*     */   } public static void nrequest_code(long struct, byte value) {
/* 338 */     UNSAFE.putByte(null, struct + REQUEST_CODE, value);
/*     */   } public static void nminor_code(long struct, byte value) {
/* 340 */     UNSAFE.putByte(null, struct + MINOR_CODE, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 348 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 358 */     for (int i = 0; i < count; i++) {
/* 359 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XErrorEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 368 */     private static final XErrorEvent ELEMENT_FACTORY = XErrorEvent.create(-1L);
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
/* 380 */       super(container, container.remaining() / XErrorEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 384 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 388 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 393 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XErrorEvent getElementFactory() {
/* 398 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 402 */       return XErrorEvent.ntype(address());
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 405 */       return XErrorEvent.ndisplay(address());
/*     */     } @NativeType("XID")
/*     */     public long resourceid() {
/* 408 */       return XErrorEvent.nresourceid(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 411 */       return XErrorEvent.nserial(address());
/*     */     } @NativeType("unsigned char")
/*     */     public byte error_code() {
/* 414 */       return XErrorEvent.nerror_code(address());
/*     */     } @NativeType("unsigned char")
/*     */     public byte request_code() {
/* 417 */       return XErrorEvent.nrequest_code(address());
/*     */     } @NativeType("unsigned char")
/*     */     public byte minor_code() {
/* 420 */       return XErrorEvent.nminor_code(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 423 */       XErrorEvent.ntype(address(), value); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 425 */       XErrorEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer resourceid(@NativeType("XID") long value) {
/* 427 */       XErrorEvent.nresourceid(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 429 */       XErrorEvent.nserial(address(), value); return this;
/*     */     } public Buffer error_code(@NativeType("unsigned char") byte value) {
/* 431 */       XErrorEvent.nerror_code(address(), value); return this;
/*     */     } public Buffer request_code(@NativeType("unsigned char") byte value) {
/* 433 */       XErrorEvent.nrequest_code(address(), value); return this;
/*     */     } public Buffer minor_code(@NativeType("unsigned char") byte value) {
/* 435 */       XErrorEvent.nminor_code(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XErrorEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */