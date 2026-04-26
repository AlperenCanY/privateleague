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
/*     */ public class XColormapEvent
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
/*     */   public static final int COLORMAP;
/*     */   public static final int NEW;
/*     */   public static final int STATE;
/*     */   
/*     */   static {
/*  65 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  66 */           __member(4), 
/*  67 */           __member(CLONG_SIZE), 
/*  68 */           __member(4), 
/*  69 */           __member(POINTER_SIZE), 
/*  70 */           __member(CLONG_SIZE), 
/*  71 */           __member(CLONG_SIZE), 
/*  72 */           __member(4), 
/*  73 */           __member(4)
/*     */         });
/*     */     
/*  76 */     SIZEOF = layout.getSize();
/*  77 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  79 */     TYPE = layout.offsetof(0);
/*  80 */     SERIAL = layout.offsetof(1);
/*  81 */     SEND_EVENT = layout.offsetof(2);
/*  82 */     DISPLAY = layout.offsetof(3);
/*  83 */     WINDOW = layout.offsetof(4);
/*  84 */     COLORMAP = layout.offsetof(5);
/*  85 */     NEW = layout.offsetof(6);
/*  86 */     STATE = layout.offsetof(7);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XColormapEvent(ByteBuffer container) {
/*  96 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 100 */     return SIZEOF;
/*     */   }
/*     */   public int type() {
/* 103 */     return ntype(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long serial() {
/* 106 */     return nserial(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean send_event() {
/* 109 */     return (nsend_event(address()) != 0);
/*     */   } @NativeType("Display *")
/*     */   public long display() {
/* 112 */     return ndisplay(address());
/*     */   } @NativeType("Window")
/*     */   public long window() {
/* 115 */     return nwindow(address());
/*     */   } @NativeType("Colormap")
/*     */   public long colormap() {
/* 118 */     return ncolormap(address());
/*     */   } public int new$() {
/* 120 */     return nnew$(address());
/*     */   } public int state() {
/* 122 */     return nstate(address());
/*     */   }
/*     */   public XColormapEvent type(int value) {
/* 125 */     ntype(address(), value); return this;
/*     */   } public XColormapEvent serial(@NativeType("unsigned long") long value) {
/* 127 */     nserial(address(), value); return this;
/*     */   } public XColormapEvent send_event(@NativeType("Bool") boolean value) {
/* 129 */     nsend_event(address(), value ? 1 : 0); return this;
/*     */   } public XColormapEvent display(@NativeType("Display *") long value) {
/* 131 */     ndisplay(address(), value); return this;
/*     */   } public XColormapEvent window(@NativeType("Window") long value) {
/* 133 */     nwindow(address(), value); return this;
/*     */   } public XColormapEvent colormap(@NativeType("Colormap") long value) {
/* 135 */     ncolormap(address(), value); return this;
/*     */   } public XColormapEvent new$(int value) {
/* 137 */     nnew$(address(), value); return this;
/*     */   } public XColormapEvent state(int value) {
/* 139 */     nstate(address(), value); return this;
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
/*     */   public XColormapEvent set(int type, long serial, boolean send_event, long display, long window, long colormap, int new$, int state) {
/* 152 */     type(type);
/* 153 */     serial(serial);
/* 154 */     send_event(send_event);
/* 155 */     display(display);
/* 156 */     window(window);
/* 157 */     colormap(colormap);
/* 158 */     new$(new$);
/* 159 */     state(state);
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
/*     */   public XColormapEvent set(XColormapEvent src) {
/* 172 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 173 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XColormapEvent malloc() {
/* 180 */     return (XColormapEvent)wrap(XColormapEvent.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XColormapEvent calloc() {
/* 185 */     return (XColormapEvent)wrap(XColormapEvent.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XColormapEvent create() {
/* 190 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 191 */     return (XColormapEvent)wrap(XColormapEvent.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XColormapEvent create(long address) {
/* 196 */     return (XColormapEvent)wrap(XColormapEvent.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XColormapEvent createSafe(long address) {
/* 202 */     return (address == 0L) ? null : (XColormapEvent)wrap(XColormapEvent.class, address);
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
/*     */   public static XColormapEvent mallocStack() {
/* 253 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XColormapEvent callocStack() {
/* 258 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XColormapEvent mallocStack(MemoryStack stack) {
/* 267 */     return (XColormapEvent)wrap(XColormapEvent.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XColormapEvent callocStack(MemoryStack stack) {
/* 276 */     return (XColormapEvent)wrap(XColormapEvent.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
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
/*     */   } public static long ncolormap(long struct) {
/* 330 */     return MemoryUtil.memGetCLong(struct + COLORMAP);
/*     */   } public static int nnew$(long struct) {
/* 332 */     return UNSAFE.getInt(null, struct + NEW);
/*     */   } public static int nstate(long struct) {
/* 334 */     return UNSAFE.getInt(null, struct + STATE);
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
/*     */   } public static void ncolormap(long struct, long value) {
/* 347 */     MemoryUtil.memPutCLong(struct + COLORMAP, value);
/*     */   } public static void nnew$(long struct, int value) {
/* 349 */     UNSAFE.putInt(null, struct + NEW, value);
/*     */   } public static void nstate(long struct, int value) {
/* 351 */     UNSAFE.putInt(null, struct + STATE, value);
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
/*     */     extends StructBuffer<XColormapEvent, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 379 */     private static final XColormapEvent ELEMENT_FACTORY = XColormapEvent.create(-1L);
/*     */ 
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
/* 391 */       super(container, container.remaining() / XColormapEvent.SIZEOF);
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
/*     */     protected XColormapEvent getElementFactory() {
/* 409 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int type() {
/* 413 */       return XColormapEvent.ntype(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long serial() {
/* 416 */       return XColormapEvent.nserial(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean send_event() {
/* 419 */       return (XColormapEvent.nsend_event(address()) != 0);
/*     */     } @NativeType("Display *")
/*     */     public long display() {
/* 422 */       return XColormapEvent.ndisplay(address());
/*     */     } @NativeType("Window")
/*     */     public long window() {
/* 425 */       return XColormapEvent.nwindow(address());
/*     */     } @NativeType("Colormap")
/*     */     public long colormap() {
/* 428 */       return XColormapEvent.ncolormap(address());
/*     */     } public int new$() {
/* 430 */       return XColormapEvent.nnew$(address());
/*     */     } public int state() {
/* 432 */       return XColormapEvent.nstate(address());
/*     */     }
/*     */     public Buffer type(int value) {
/* 435 */       XColormapEvent.ntype(address(), value); return this;
/*     */     } public Buffer serial(@NativeType("unsigned long") long value) {
/* 437 */       XColormapEvent.nserial(address(), value); return this;
/*     */     } public Buffer send_event(@NativeType("Bool") boolean value) {
/* 439 */       XColormapEvent.nsend_event(address(), value ? 1 : 0); return this;
/*     */     } public Buffer display(@NativeType("Display *") long value) {
/* 441 */       XColormapEvent.ndisplay(address(), value); return this;
/*     */     } public Buffer window(@NativeType("Window") long value) {
/* 443 */       XColormapEvent.nwindow(address(), value); return this;
/*     */     } public Buffer colormap(@NativeType("Colormap") long value) {
/* 445 */       XColormapEvent.ncolormap(address(), value); return this;
/*     */     } public Buffer new$(int value) {
/* 447 */       XColormapEvent.nnew$(address(), value); return this;
/*     */     } public Buffer state(int value) {
/* 449 */       XColormapEvent.nstate(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XColormapEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */