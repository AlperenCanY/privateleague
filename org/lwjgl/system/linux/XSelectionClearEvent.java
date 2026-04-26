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
/*     */ public class XSelectionClearEvent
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
/*     */   public static final int SELECTION;
/*     */   public static final int TIME;
/*     */   
/*     */   static {
/*  61 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  62 */           __member(4), 
/*  63 */           __member(CLONG_SIZE), 
/*  64 */           __member(4), 
/*  65 */           __member(POINTER_SIZE), 
/*  66 */           __member(CLONG_SIZE), 
/*  67 */           __member(CLONG_SIZE), 
/*  68 */           __member(CLONG_SIZE)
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
/*  79 */     SELECTION = layout.offsetof(5);
/*  80 */     TIME = layout.offsetof(6);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XSelectionClearEvent(ByteBuffer container) {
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
/*     */   } @NativeType("Atom")
/*     */   public long selection() {
/* 112 */     return nselection(address());
/*     */   } @NativeType("Time")
/*     */   public long time() {
/* 115 */     return ntime(address());
/*     */   }
/*     */   public XSelectionClearEvent type(int value) {
/* 118 */     ntype(address(), value); return this;
/*     */   } public XSelectionClearEvent serial(@NativeType("unsigned long") long value) {
/* 120 */     nserial(address(), value); return this;
/*     */   } public XSelectionClearEvent send_event(@NativeType("Bool") boolean value) {
/* 122 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XSelectionClearEvent display(@NativeType("Display *") long value) {
/* 124 */     ndisplay(address(), value); return this;
/*     */   } public XSelectionClearEvent window(@NativeType("Window") long value) {
/* 126 */     nwindow(address(), value); return this;
/*     */   } public XSelectionClearEvent selection(@NativeType("Atom") long value) {
/* 128 */     nselection(address(), value); return this;
/*     */   } public XSelectionClearEvent time(@NativeType("Time") long value) {
/* 130 */     ntime(address(), value); return this;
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
/*     */   public XSelectionClearEvent set(int type, long serial, boolean send_event, long display, long window, long selection, long time) {
/* 142 */     type(type);
/* 143 */     serial(serial);
/* 144 */     send_event(send_event);
/* 145 */     display(display);
/* 146 */     window(window);
/* 147 */     selection(selection);
/* 148 */     time(time);
/*     */     
/* 150 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XSelectionClearEvent set(XSelectionClearEvent src) {
/* 161 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 162 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSelectionClearEvent malloc() {
/* 169 */     return (XSelectionClearEvent)wrap(XSelectionClearEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSelectionClearEvent calloc() {
/* 174 */     return (XSelectionClearEvent)wrap(XSelectionClearEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSelectionClearEvent create() {
/* 179 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 180 */     return (XSelectionClearEvent)wrap(XSelectionClearEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSelectionClearEvent create(long address) {
/* 185 */     return (XSelectionClearEvent)wrap(XSelectionClearEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XSelectionClearEvent createSafe(long address) {
/* 191 */     return (address == 0L) ? null : (XSelectionClearEvent)wrap(XSelectionClearEvent.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 200 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 209 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 218 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 219 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 229 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 235 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSelectionClearEvent mallocStack() {
/* 242 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSelectionClearEvent callocStack() {
/* 247 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSelectionClearEvent mallocStack(MemoryStack stack) {
/* 256 */     return (XSelectionClearEvent)wrap(XSelectionClearEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSelectionClearEvent callocStack(MemoryStack stack) {
/* 265 */     return (XSelectionClearEvent)wrap(XSelectionClearEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 274 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 283 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 293 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 303 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ntype(long struct) {
/* 309 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static long nserial(long struct) {
/* 311 */     return MemoryUtil.memGetCLong(struct + SERIAL);
/*     */   } public static int nsend_event(long struct) {
/* 313 */     return UNSAFE.getInt(null, struct + SEND_EVENT);
/*     */   } public static long ndisplay(long struct) {
/* 315 */     return MemoryUtil.memGetAddress(struct + DISPLAY);
/*     */   } public static long nwindow(long struct) {
/* 317 */     return MemoryUtil.memGetCLong(struct + WINDOW);
/*     */   } public static long nselection(long struct) {
/* 319 */     return MemoryUtil.memGetCLong(struct + SELECTION);
/*     */   } public static long ntime(long struct) {
/* 321 */     return MemoryUtil.memGetCLong(struct + TIME);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 324 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nserial(long struct, long value) {
/* 326 */     MemoryUtil.memPutCLong(struct + SERIAL, value);
/*     */   } public static void nsend_event(long struct, int value) {
/* 328 */     UNSAFE.putInt(null, struct + SEND_EVENT, value);
/*     */   } public static void ndisplay(long struct, long value) {
/* 330 */     MemoryUtil.memPutAddress(struct + DISPLAY, Checks.check(value));
/*     */   } public static void nwindow(long struct, long value) {
/* 332 */     MemoryUtil.memPutCLong(struct + WINDOW, value);
/*     */   } public static void nselection(long struct, long value) {
/* 334 */     MemoryUtil.memPutCLong(struct + SELECTION, value);
/*     */   } public static void ntime(long struct, long value) {
/* 336 */     MemoryUtil.memPutCLong(struct + TIME, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 344 */     Checks.check(MemoryUtil.memGetAddress(struct + DISPLAY));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 354 */     for (int i = 0; i < count; i++) {
/* 355 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XSelectionClearEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 364 */     private static final XSelectionClearEvent ELEMENT_FACTORY = XSelectionClearEvent.create(-1L);
/*     */ 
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
/* 376 */       super(container, container.remaining() / XSelectionClearEvent.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 380 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 384 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 389 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XSelectionClearEvent getElementFactory() {
/* 394 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 398 */       return XSelectionClearEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 401 */       return XSelectionClearEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 404 */       return (XSelectionClearEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 407 */       return XSelectionClearEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 410 */       return XSelectionClearEvent.nwindow(address());
/*     */     } @NativeType("Atom")
/*     */     public long selection() {
/* 413 */       return XSelectionClearEvent.nselection(address());
/*     */     } @NativeType("Time")
/*     */     public long time() {
/* 416 */       return XSelectionClearEvent.ntime(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 419 */       XSelectionClearEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 421 */       XSelectionClearEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 423 */       XSelectionClearEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 425 */       XSelectionClearEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 427 */       XSelectionClearEvent.nwindow(address(), value); return this;
/*     */     } public Buffer selection(@NativeType("Atom") long value) {
/* 429 */       XSelectionClearEvent.nselection(address(), value); return this;
/*     */     } public Buffer time(@NativeType("Time") long value) {
/* 431 */       XSelectionClearEvent.ntime(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XSelectionClearEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */