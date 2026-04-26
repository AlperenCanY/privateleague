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
/*     */ public class XPropertyEvent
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
/*     */   public static final int ATOM;
/*     */   public static final int TIME;
/*     */   public static final int STATE;
/*     */   
/*     */   static {
/*  66 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  67 */           __member(4), 
/*  68 */           __member(CLONG_SIZE), 
/*  69 */           __member(4), 
/*  70 */           __member(POINTER_SIZE), 
/*  71 */           __member(CLONG_SIZE), 
/*  72 */           __member(CLONG_SIZE), 
/*  73 */           __member(CLONG_SIZE), 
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
/*  85 */     ATOM = layout.offsetof(5);
/*  86 */     TIME = layout.offsetof(6);
/*  87 */     STATE = layout.offsetof(7);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XPropertyEvent(ByteBuffer container) {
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
/*     */   } @NativeType("Atom")
/*     */   public long atom() {
/* 119 */     return natom(address());
/*     */   } @NativeType("Time")
/*     */   public long time() {
/* 122 */     return ntime(address());
/*     */   } public int state() {
/* 124 */     return nstate(address());
/*     */   }
/*     */   public XPropertyEvent type(int value) {
/* 127 */     ntype(address(), value); return this;
/*     */   } public XPropertyEvent serial(@NativeType("unsigned long") long value) {
/* 129 */     nserial(address(), value); return this;
/*     */   } public XPropertyEvent send_event(@NativeType("Bool") boolean value) {
/* 131 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XPropertyEvent display(@NativeType("Display *") long value) {
/* 133 */     ndisplay(address(), value); return this;
/*     */   } public XPropertyEvent window(@NativeType("Window") long value) {
/* 135 */     nwindow(address(), value); return this;
/*     */   } public XPropertyEvent atom(@NativeType("Atom") long value) {
/* 137 */     natom(address(), value); return this;
/*     */   } public XPropertyEvent time(@NativeType("Time") long value) {
/* 139 */     ntime(address(), value); return this;
/*     */   } public XPropertyEvent state(int value) {
/* 141 */     nstate(address(), value); return this;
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
/*     */   public XPropertyEvent set(int type, long serial, boolean send_event, long display, long window, long atom, long time, int state) {
/* 154 */     type(type);
/* 155 */     serial(serial);
/* 156 */     send_event(send_event);
/* 157 */     display(display);
/* 158 */     window(window);
/* 159 */     atom(atom);
/* 160 */     time(time);
/* 161 */     state(state);
/*     */     
/* 163 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XPropertyEvent set(XPropertyEvent src) {
/* 174 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 175 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XPropertyEvent malloc() {
/* 182 */     return (XPropertyEvent)wrap(XPropertyEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XPropertyEvent calloc() {
/* 187 */     return (XPropertyEvent)wrap(XPropertyEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XPropertyEvent create() {
/* 192 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 193 */     return (XPropertyEvent)wrap(XPropertyEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XPropertyEvent create(long address) {
/* 198 */     return (XPropertyEvent)wrap(XPropertyEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XPropertyEvent createSafe(long address) {
/* 204 */     return (address == 0L) ? null : (XPropertyEvent)wrap(XPropertyEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 213 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 222 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 231 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 232 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 242 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 248 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XPropertyEvent mallocStack() {
/* 255 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XPropertyEvent callocStack() {
/* 260 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XPropertyEvent mallocStack(MemoryStack stack) {
/* 269 */     return (XPropertyEvent)wrap(XPropertyEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XPropertyEvent callocStack(MemoryStack stack) {
/* 278 */     return (XPropertyEvent)wrap(XPropertyEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 287 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 296 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 306 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 316 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 322 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 324 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 326 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 328 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nwindow(long struct) {
/* 330 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static long natom(long struct) {
/* 332 */     return MemoryUtil.memGetCLong(struct + ATOM);
/*     */   } public static long ntime(long struct) {
/* 334 */     return MemoryUtil.memGetCLong(struct + TIME);
/*     */   } public static int nstate(long struct) {
/* 336 */     return UNSAFE.getInt(null, struct + STATE);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 339 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 341 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 343 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 345 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nwindow(long struct, long value) {
/* 347 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void natom(long struct, long value) {
/* 349 */     MemoryUtil.memPutCLong(struct + ATOM, value);
/*     */   } public static void ntime(long struct, long value) {
/* 351 */     MemoryUtil.memPutCLong(struct + TIME, value);
/*     */   } public static void nstate(long struct, int value) {
/* 353 */     UNSAFE.putInt(null, struct + STATE, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 361 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 371 */     for (int i = 0; i < count; i++) {
/* 372 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XPropertyEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 381 */     private static final XPropertyEvent ELEMENT_FACTORY = XPropertyEvent.create(-1L);
/*     */ 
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
/* 393 */       super(container, container.remaining() / XPropertyEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 397 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 401 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 406 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XPropertyEvent getElementFactory() {
/* 411 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 415 */       return XPropertyEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 418 */       return XPropertyEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 421 */       return (XPropertyEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 424 */       return XPropertyEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 427 */       return XPropertyEvent.nwindow(address());
/*     */     } @NativeType("Atom")
/*     */     public long atom() {
/* 430 */       return XPropertyEvent.natom(address());
/*     */     } @NativeType("Time")
/*     */     public long time() {
/* 433 */       return XPropertyEvent.ntime(address());
/*     */     } public int state() {
/* 435 */       return XPropertyEvent.nstate(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 438 */       XPropertyEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 440 */       XPropertyEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 442 */       XPropertyEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 444 */       XPropertyEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 446 */       XPropertyEvent.nwindow(address(), value); return this;
/*     */     } public Buffer atom(@NativeType("Atom") long value) {
/* 448 */       XPropertyEvent.natom(address(), value); return this;
/*     */     } public Buffer time(@NativeType("Time") long value) {
/* 450 */       XPropertyEvent.ntime(address(), value); return this;
/*     */     } public Buffer state(int value) {
/* 452 */       XPropertyEvent.nstate(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XPropertyEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */