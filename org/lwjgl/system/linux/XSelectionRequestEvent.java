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
/*     */ public class XSelectionRequestEvent
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int TYPE;
/*     */   public static final int SERIAL;
/*     */   public static final int SEND_EVENT;
/*     */   public static final int DISPLAY;
/*     */   public static final int OWNER;
/*     */   public static final int REQUESTOR;
/*     */   public static final int SELECTION;
/*     */   public static final int TARGET;
/*     */   public static final int PROPERTY;
/*     */   public static final int TIME;
/*     */   
/*     */   static {
/*  68 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  69 */           __member(4), 
/*  70 */           __member(CLONG_SIZE), 
/*  71 */           __member(4), 
/*  72 */           __member(POINTER_SIZE), 
/*  73 */           __member(CLONG_SIZE), 
/*  74 */           __member(CLONG_SIZE), 
/*  75 */           __member(CLONG_SIZE), 
/*  76 */           __member(CLONG_SIZE), 
/*  77 */           __member(CLONG_SIZE), 
/*  78 */           __member(CLONG_SIZE)
/*     */         });
/*     */     
/*  81 */     SIZEOF = layout.getSize();
/*  82 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  84 */     TYPE = layout.offsetof(0);
/*  85 */     SERIAL = layout.offsetof(1);
/*  86 */     SEND_EVENT = layout.offsetof(2);
/*  87 */     DISPLAY = layout.offsetof(3);
/*  88 */     OWNER = layout.offsetof(4);
/*  89 */     REQUESTOR = layout.offsetof(5);
/*  90 */     SELECTION = layout.offsetof(6);
/*  91 */     TARGET = layout.offsetof(7);
/*  92 */     PROPERTY = layout.offsetof(8);
/*  93 */     TIME = layout.offsetof(9);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XSelectionRequestEvent(ByteBuffer container) {
/* 103 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 107 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 110 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 113 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 116 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 119 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long owner() {
/* 122 */     return nowner(address());
/*     */   } @NativeType("Window")
/*     */   public long requestor() {
/* 125 */     return nrequestor(address());
/*     */   } @NativeType("Atom")
/*     */   public long selection() {
/* 128 */     return nselection(address());
/*     */   } @NativeType("Atom")
/*     */   public long target() {
/* 131 */     return ntarget(address());
/*     */   } @NativeType("Atom")
/*     */   public long property() {
/* 134 */     return nproperty(address());
/*     */   } @NativeType("Time")
/*     */   public long time() {
/* 137 */     return ntime(address());
/*     */   }
/*     */   public XSelectionRequestEvent type(int value) {
/* 140 */     ntype(address(), value); return this;
/*     */   } public XSelectionRequestEvent serial(@NativeType("unsigned long") long value) {
/* 142 */     nserial(address(), value); return this;
/*     */   } public XSelectionRequestEvent send_event(@NativeType("Bool") boolean value) {
/* 144 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XSelectionRequestEvent display(@NativeType("Display *") long value) {
/* 146 */     ndisplay(address(), value); return this;
/*     */   } public XSelectionRequestEvent owner(@NativeType("Window") long value) {
/* 148 */     nowner(address(), value); return this;
/*     */   } public XSelectionRequestEvent requestor(@NativeType("Window") long value) {
/* 150 */     nrequestor(address(), value); return this;
/*     */   } public XSelectionRequestEvent selection(@NativeType("Atom") long value) {
/* 152 */     nselection(address(), value); return this;
/*     */   } public XSelectionRequestEvent target(@NativeType("Atom") long value) {
/* 154 */     ntarget(address(), value); return this;
/*     */   } public XSelectionRequestEvent property(@NativeType("Atom") long value) {
/* 156 */     nproperty(address(), value); return this;
/*     */   } public XSelectionRequestEvent time(@NativeType("Time") long value) {
/* 158 */     ntime(address(), value); return this;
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
/*     */   
/*     */   public XSelectionRequestEvent set(int type, long serial, boolean send_event, long display, long owner, long requestor, long selection, long target, long property, long time) {
/* 173 */     type(type);
/* 174 */     serial(serial);
/* 175 */     send_event(send_event);
/* 176 */     display(display);
/* 177 */     owner(owner);
/* 178 */     requestor(requestor);
/* 179 */     selection(selection);
/* 180 */     target(target);
/* 181 */     property(property);
/* 182 */     time(time);
/*     */     
/* 184 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XSelectionRequestEvent set(XSelectionRequestEvent src) {
/* 195 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 196 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSelectionRequestEvent malloc() {
/* 203 */     return (XSelectionRequestEvent)wrap(XSelectionRequestEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSelectionRequestEvent calloc() {
/* 208 */     return (XSelectionRequestEvent)wrap(XSelectionRequestEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSelectionRequestEvent create() {
/* 213 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 214 */     return (XSelectionRequestEvent)wrap(XSelectionRequestEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSelectionRequestEvent create(long address) {
/* 219 */     return (XSelectionRequestEvent)wrap(XSelectionRequestEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XSelectionRequestEvent createSafe(long address) {
/* 225 */     return (address == 0L) ? null : (XSelectionRequestEvent)wrap(XSelectionRequestEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 234 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 243 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 252 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 253 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 263 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 269 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSelectionRequestEvent mallocStack() {
/* 276 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSelectionRequestEvent callocStack() {
/* 281 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSelectionRequestEvent mallocStack(MemoryStack stack) {
/* 290 */     return (XSelectionRequestEvent)wrap(XSelectionRequestEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSelectionRequestEvent callocStack(MemoryStack stack) {
/* 299 */     return (XSelectionRequestEvent)wrap(XSelectionRequestEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 308 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 317 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 327 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 337 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 343 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 345 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 347 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 349 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nowner(long struct) {
/* 351 */     return MemoryUtil.memGetCLong(struct + OWNER);
/*     */   } public static long nrequestor(long struct) {
/* 353 */     return MemoryUtil.memGetCLong(struct + REQUESTOR);
/*     */   } public static long nselection(long struct) {
/* 355 */     return MemoryUtil.memGetCLong(struct + SELECTION);
/*     */   } public static long ntarget(long struct) {
/* 357 */     return MemoryUtil.memGetCLong(struct + TARGET);
/*     */   } public static long nproperty(long struct) {
/* 359 */     return MemoryUtil.memGetCLong(struct + PROPERTY);
/*     */   } public static long ntime(long struct) {
/* 361 */     return MemoryUtil.memGetCLong(struct + TIME);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 364 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 366 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 368 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 370 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nowner(long struct, long value) {
/* 372 */     MemoryUtil.memPutCLong(struct + OWNER, value);
/*     */   } public static void nrequestor(long struct, long value) {
/* 374 */     MemoryUtil.memPutCLong(struct + REQUESTOR, value);
/*     */   } public static void nselection(long struct, long value) {
/* 376 */     MemoryUtil.memPutCLong(struct + SELECTION, value);
/*     */   } public static void ntarget(long struct, long value) {
/* 378 */     MemoryUtil.memPutCLong(struct + TARGET, value);
/*     */   } public static void nproperty(long struct, long value) {
/* 380 */     MemoryUtil.memPutCLong(struct + PROPERTY, value);
/*     */   } public static void ntime(long struct, long value) {
/* 382 */     MemoryUtil.memPutCLong(struct + TIME, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 390 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 400 */     for (int i = 0; i < count; i++) {
/* 401 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XSelectionRequestEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 410 */     private static final XSelectionRequestEvent ELEMENT_FACTORY = XSelectionRequestEvent.create(-1L);
/*     */ 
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
/* 422 */       super(container, container.remaining() / XSelectionRequestEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 426 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 430 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 435 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XSelectionRequestEvent getElementFactory() {
/* 440 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 444 */       return XSelectionRequestEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 447 */       return XSelectionRequestEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 450 */       return (XSelectionRequestEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 453 */       return XSelectionRequestEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long owner() {
/* 456 */       return XSelectionRequestEvent.nowner(address());
/*     */     } @NativeType("Window")
/*     */     public long requestor() {
/* 459 */       return XSelectionRequestEvent.nrequestor(address());
/*     */     } @NativeType("Atom")
/*     */     public long selection() {
/* 462 */       return XSelectionRequestEvent.nselection(address());
/*     */     } @NativeType("Atom")
/*     */     public long target() {
/* 465 */       return XSelectionRequestEvent.ntarget(address());
/*     */     } @NativeType("Atom")
/*     */     public long property() {
/* 468 */       return XSelectionRequestEvent.nproperty(address());
/*     */     } @NativeType("Time")
/*     */     public long time() {
/* 471 */       return XSelectionRequestEvent.ntime(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 474 */       XSelectionRequestEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 476 */       XSelectionRequestEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 478 */       XSelectionRequestEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 480 */       XSelectionRequestEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer owner(@NativeType("Window") long value) {
/* 482 */       XSelectionRequestEvent.nowner(address(), value); return this;
/*     */     } public Buffer requestor(@NativeType("Window") long value) {
/* 484 */       XSelectionRequestEvent.nrequestor(address(), value); return this;
/*     */     } public Buffer selection(@NativeType("Atom") long value) {
/* 486 */       XSelectionRequestEvent.nselection(address(), value); return this;
/*     */     } public Buffer target(@NativeType("Atom") long value) {
/* 488 */       XSelectionRequestEvent.ntarget(address(), value); return this;
/*     */     } public Buffer property(@NativeType("Atom") long value) {
/* 490 */       XSelectionRequestEvent.nproperty(address(), value); return this;
/*     */     } public Buffer time(@NativeType("Time") long value) {
/* 492 */       XSelectionRequestEvent.ntime(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XSelectionRequestEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */