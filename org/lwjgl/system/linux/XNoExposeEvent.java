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
/*     */ public class XNoExposeEvent
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int TYPE;
/*     */   public static final int SERIAL;
/*     */   public static final int SEND_EVENT;
/*     */   public static final int DISPLAY;
/*     */   public static final int DRAWABLE;
/*     */   public static final int MAJOR_CODE;
/*     */   public static final int MINOR_CODE;
/*     */   
/*     */   static {
/*  62 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  63 */           __member(4), 
/*  64 */           __member(CLONG_SIZE), 
/*  65 */           __member(4), 
/*  66 */           __member(POINTER_SIZE), 
/*  67 */           __member(CLONG_SIZE), 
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
/*  79 */     DRAWABLE = layout.offsetof(4);
/*  80 */     MAJOR_CODE = layout.offsetof(5);
/*  81 */     MINOR_CODE = layout.offsetof(6);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XNoExposeEvent(ByteBuffer container) {
/*  91 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  95 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/*  98 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 101 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 104 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 107 */     return ndisplay(address());
/*     */   } @NativeType("Drawable")
/*     */   public long drawable() {
/* 110 */     return ndrawable(address());
/*     */   } public int major_code() {
/* 112 */     return nmajor_code(address());
/*     */   } public int minor_code() {
/* 114 */     return nminor_code(address());
/*     */   }
/*     */   public XNoExposeEvent type(int value) {
/* 117 */     ntype(address(), value); return this;
/*     */   } public XNoExposeEvent serial(@NativeType("unsigned long") long value) {
/* 119 */     nserial(address(), value); return this;
/*     */   } public XNoExposeEvent send_event(@NativeType("Bool") boolean value) {
/* 121 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XNoExposeEvent display(@NativeType("Display *") long value) {
/* 123 */     ndisplay(address(), value); return this;
/*     */   } public XNoExposeEvent drawable(@NativeType("Drawable") long value) {
/* 125 */     ndrawable(address(), value); return this;
/*     */   } public XNoExposeEvent major_code(int value) {
/* 127 */     nmajor_code(address(), value); return this;
/*     */   } public XNoExposeEvent minor_code(int value) {
/* 129 */     nminor_code(address(), value); return this;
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
/*     */   public XNoExposeEvent set(int type, long serial, boolean send_event, long display, long drawable, int major_code, int minor_code) {
/* 141 */     type(type);
/* 142 */     serial(serial);
/* 143 */     send_event(send_event);
/* 144 */     display(display);
/* 145 */     drawable(drawable);
/* 146 */     major_code(major_code);
/* 147 */     minor_code(minor_code);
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
/*     */   public XNoExposeEvent set(XNoExposeEvent src) {
/* 160 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 161 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XNoExposeEvent malloc() {
/* 168 */     return (XNoExposeEvent)wrap(XNoExposeEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XNoExposeEvent calloc() {
/* 173 */     return (XNoExposeEvent)wrap(XNoExposeEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XNoExposeEvent create() {
/* 178 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 179 */     return (XNoExposeEvent)wrap(XNoExposeEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XNoExposeEvent create(long address) {
/* 184 */     return (XNoExposeEvent)wrap(XNoExposeEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XNoExposeEvent createSafe(long address) {
/* 190 */     return (address == 0L) ? null : (XNoExposeEvent)wrap(XNoExposeEvent.class, address);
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
/*     */   public static XNoExposeEvent mallocStack() {
/* 241 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XNoExposeEvent callocStack() {
/* 246 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XNoExposeEvent mallocStack(MemoryStack stack) {
/* 255 */     return (XNoExposeEvent)wrap(XNoExposeEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XNoExposeEvent callocStack(MemoryStack stack) {
/* 264 */     return (XNoExposeEvent)wrap(XNoExposeEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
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
/*     */   } public static long ndrawable(long struct) {
/* 316 */     return MemoryUtil.memGetCLong(struct + DRAWABLE);
/*     */   } public static int nmajor_code(long struct) {
/* 318 */     return UNSAFE.getInt(null, struct + MAJOR_CODE);
/*     */   } public static int nminor_code(long struct) {
/* 320 */     return UNSAFE.getInt(null, struct + MINOR_CODE);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 323 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 325 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 327 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 329 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void ndrawable(long struct, long value) {
/* 331 */     MemoryUtil.memPutCLong(struct + DRAWABLE, value);
/*     */   } public static void nmajor_code(long struct, int value) {
/* 333 */     UNSAFE.putInt(null, struct + MAJOR_CODE, value);
/*     */   } public static void nminor_code(long struct, int value) {
/* 335 */     UNSAFE.putInt(null, struct + MINOR_CODE, value);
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
/*     */     extends StructBuffer<XNoExposeEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 363 */     private static final XNoExposeEvent ELEMENT_FACTORY = XNoExposeEvent.create(-1L);
/*     */ 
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
/* 375 */       super(container, container.remaining() / XNoExposeEvent.SIZEOF);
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
/*     */     protected XNoExposeEvent getElementFactory() {
/* 393 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 397 */       return XNoExposeEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 400 */       return XNoExposeEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 403 */       return (XNoExposeEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 406 */       return XNoExposeEvent.ndisplay(address());
/*     */     } @NativeType("Drawable")
/*     */     public long drawable() {
/* 409 */       return XNoExposeEvent.ndrawable(address());
/*     */     } public int major_code() {
/* 411 */       return XNoExposeEvent.nmajor_code(address());
/*     */     } public int minor_code() {
/* 413 */       return XNoExposeEvent.nminor_code(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 416 */       XNoExposeEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 418 */       XNoExposeEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 420 */       XNoExposeEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 422 */       XNoExposeEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer drawable(@NativeType("Drawable") long value) {
/* 424 */       XNoExposeEvent.ndrawable(address(), value); return this;
/*     */     } public Buffer major_code(int value) {
/* 426 */       XNoExposeEvent.nmajor_code(address(), value); return this;
/*     */     } public Buffer minor_code(int value) {
/* 428 */       XNoExposeEvent.nminor_code(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XNoExposeEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */