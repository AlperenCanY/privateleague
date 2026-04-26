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
/*     */ public class XSelectionEvent
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int TYPE;
/*     */   public static final int SERIAL;
/*     */   public static final int SEND_EVENT;
/*     */   public static final int DISPLAY;
/*     */   public static final int REQUESTOR;
/*     */   public static final int SELECTION;
/*     */   public static final int TARGET;
/*     */   public static final int PROPERTY;
/*     */   public static final int TIME;
/*     */   
/*     */   static {
/*  67 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  68 */           __member(4), 
/*  69 */           __member(CLONG_SIZE), 
/*  70 */           __member(4), 
/*  71 */           __member(POINTER_SIZE), 
/*  72 */           __member(CLONG_SIZE), 
/*  73 */           __member(CLONG_SIZE), 
/*  74 */           __member(CLONG_SIZE), 
/*  75 */           __member(CLONG_SIZE), 
/*  76 */           __member(CLONG_SIZE)
/*     */         });
/*     */     
/*  79 */     SIZEOF = layout.getSize();
/*  80 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  82 */     TYPE = layout.offsetof(0);
/*  83 */     SERIAL = layout.offsetof(1);
/*  84 */     SEND_EVENT = layout.offsetof(2);
/*  85 */     DISPLAY = layout.offsetof(3);
/*  86 */     REQUESTOR = layout.offsetof(4);
/*  87 */     SELECTION = layout.offsetof(5);
/*  88 */     TARGET = layout.offsetof(6);
/*  89 */     PROPERTY = layout.offsetof(7);
/*  90 */     TIME = layout.offsetof(8);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XSelectionEvent(ByteBuffer container) {
/* 100 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 104 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 107 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 110 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 113 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 116 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long requestor() {
/* 119 */     return nrequestor(address());
/*     */   } @NativeType("Atom")
/*     */   public long selection() {
/* 122 */     return nselection(address());
/*     */   } @NativeType("Atom")
/*     */   public long target() {
/* 125 */     return ntarget(address());
/*     */   } @NativeType("Atom")
/*     */   public long property() {
/* 128 */     return nproperty(address());
/*     */   } @NativeType("Time")
/*     */   public long time() {
/* 131 */     return ntime(address());
/*     */   }
/*     */   public XSelectionEvent type(int value) {
/* 134 */     ntype(address(), value); return this;
/*     */   } public XSelectionEvent serial(@NativeType("unsigned long") long value) {
/* 136 */     nserial(address(), value); return this;
/*     */   } public XSelectionEvent send_event(@NativeType("Bool") boolean value) {
/* 138 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XSelectionEvent display(@NativeType("Display *") long value) {
/* 140 */     ndisplay(address(), value); return this;
/*     */   } public XSelectionEvent requestor(@NativeType("Window") long value) {
/* 142 */     nrequestor(address(), value); return this;
/*     */   } public XSelectionEvent selection(@NativeType("Atom") long value) {
/* 144 */     nselection(address(), value); return this;
/*     */   } public XSelectionEvent target(@NativeType("Atom") long value) {
/* 146 */     ntarget(address(), value); return this;
/*     */   } public XSelectionEvent property(@NativeType("Atom") long value) {
/* 148 */     nproperty(address(), value); return this;
/*     */   } public XSelectionEvent time(@NativeType("Time") long value) {
/* 150 */     ntime(address(), value); return this;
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
/*     */   
/*     */   public XSelectionEvent set(int type, long serial, boolean send_event, long display, long requestor, long selection, long target, long property, long time) {
/* 164 */     type(type);
/* 165 */     serial(serial);
/* 166 */     send_event(send_event);
/* 167 */     display(display);
/* 168 */     requestor(requestor);
/* 169 */     selection(selection);
/* 170 */     target(target);
/* 171 */     property(property);
/* 172 */     time(time);
/*     */     
/* 174 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XSelectionEvent set(XSelectionEvent src) {
/* 185 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 186 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSelectionEvent malloc() {
/* 193 */     return (XSelectionEvent)wrap(XSelectionEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSelectionEvent calloc() {
/* 198 */     return (XSelectionEvent)wrap(XSelectionEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSelectionEvent create() {
/* 203 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 204 */     return (XSelectionEvent)wrap(XSelectionEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSelectionEvent create(long address) {
/* 209 */     return (XSelectionEvent)wrap(XSelectionEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XSelectionEvent createSafe(long address) {
/* 215 */     return (address == 0L) ? null : (XSelectionEvent)wrap(XSelectionEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 224 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 233 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 242 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 243 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 253 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 259 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSelectionEvent mallocStack() {
/* 266 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSelectionEvent callocStack() {
/* 271 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSelectionEvent mallocStack(MemoryStack stack) {
/* 280 */     return (XSelectionEvent)wrap(XSelectionEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSelectionEvent callocStack(MemoryStack stack) {
/* 289 */     return (XSelectionEvent)wrap(XSelectionEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 298 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 307 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 317 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 327 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 333 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 335 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 337 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 339 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nrequestor(long struct) {
/* 341 */     return MemoryUtil.memGetCLong(struct + REQUESTOR);
/*     */   } public static long nselection(long struct) {
/* 343 */     return MemoryUtil.memGetCLong(struct + SELECTION);
/*     */   } public static long ntarget(long struct) {
/* 345 */     return MemoryUtil.memGetCLong(struct + TARGET);
/*     */   } public static long nproperty(long struct) {
/* 347 */     return MemoryUtil.memGetCLong(struct + PROPERTY);
/*     */   } public static long ntime(long struct) {
/* 349 */     return MemoryUtil.memGetCLong(struct + TIME);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 352 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 354 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 356 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 358 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nrequestor(long struct, long value) {
/* 360 */     MemoryUtil.memPutCLong(struct + REQUESTOR, value);
/*     */   } public static void nselection(long struct, long value) {
/* 362 */     MemoryUtil.memPutCLong(struct + SELECTION, value);
/*     */   } public static void ntarget(long struct, long value) {
/* 364 */     MemoryUtil.memPutCLong(struct + TARGET, value);
/*     */   } public static void nproperty(long struct, long value) {
/* 366 */     MemoryUtil.memPutCLong(struct + PROPERTY, value);
/*     */   } public static void ntime(long struct, long value) {
/* 368 */     MemoryUtil.memPutCLong(struct + TIME, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 376 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 386 */     for (int i = 0; i < count; i++) {
/* 387 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XSelectionEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 396 */     private static final XSelectionEvent ELEMENT_FACTORY = XSelectionEvent.create(-1L);
/*     */ 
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
/* 408 */       super(container, container.remaining() / XSelectionEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 412 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 416 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 421 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XSelectionEvent getElementFactory() {
/* 426 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 430 */       return XSelectionEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 433 */       return XSelectionEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 436 */       return (XSelectionEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 439 */       return XSelectionEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long requestor() {
/* 442 */       return XSelectionEvent.nrequestor(address());
/*     */     } @NativeType("Atom")
/*     */     public long selection() {
/* 445 */       return XSelectionEvent.nselection(address());
/*     */     } @NativeType("Atom")
/*     */     public long target() {
/* 448 */       return XSelectionEvent.ntarget(address());
/*     */     } @NativeType("Atom")
/*     */     public long property() {
/* 451 */       return XSelectionEvent.nproperty(address());
/*     */     } @NativeType("Time")
/*     */     public long time() {
/* 454 */       return XSelectionEvent.ntime(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 457 */       XSelectionEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 459 */       XSelectionEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 461 */       XSelectionEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 463 */       XSelectionEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer requestor(@NativeType("Window") long value) {
/* 465 */       XSelectionEvent.nrequestor(address(), value); return this;
/*     */     } public Buffer selection(@NativeType("Atom") long value) {
/* 467 */       XSelectionEvent.nselection(address(), value); return this;
/*     */     } public Buffer target(@NativeType("Atom") long value) {
/* 469 */       XSelectionEvent.ntarget(address(), value); return this;
/*     */     } public Buffer property(@NativeType("Atom") long value) {
/* 471 */       XSelectionEvent.nproperty(address(), value); return this;
/*     */     } public Buffer time(@NativeType("Time") long value) {
/* 473 */       XSelectionEvent.ntime(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XSelectionEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */