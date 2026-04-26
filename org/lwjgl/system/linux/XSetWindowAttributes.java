/*     */ package org.lwjgl.system.linux;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.BufferUtils;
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
/*     */ public class XSetWindowAttributes
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int BACKGROUND_PIXMAP;
/*     */   public static final int BACKGROUND_PIXEL;
/*     */   public static final int BORDER_PIXMAP;
/*     */   public static final int BORDER_PIXEL;
/*     */   public static final int BIT_GRAVITY;
/*     */   public static final int WIN_GRAVITY;
/*     */   public static final int BACKING_STORE;
/*     */   public static final int BACKING_PLANES;
/*     */   public static final int BACKING_PIXEL;
/*     */   public static final int SAVE_UNDER;
/*     */   public static final int EVENT_MASK;
/*     */   public static final int DO_NOT_PROPAGATE_MASK;
/*     */   public static final int OVERRIDE_REDIRECT;
/*     */   public static final int COLORMAP;
/*     */   public static final int CURSOR;
/*     */   
/*     */   static {
/*  69 */     Struct.Layout layout = __struct(new Struct.Member[] { 
/*  70 */           __member(CLONG_SIZE), 
/*  71 */           __member(CLONG_SIZE), 
/*  72 */           __member(CLONG_SIZE), 
/*  73 */           __member(CLONG_SIZE), 
/*  74 */           __member(4), 
/*  75 */           __member(4), 
/*  76 */           __member(4), 
/*  77 */           __member(CLONG_SIZE), 
/*  78 */           __member(CLONG_SIZE), 
/*  79 */           __member(4), 
/*  80 */           __member(CLONG_SIZE), 
/*  81 */           __member(CLONG_SIZE), 
/*  82 */           __member(4), 
/*  83 */           __member(CLONG_SIZE), 
/*  84 */           __member(CLONG_SIZE) });
/*     */ 
/*     */     
/*  87 */     SIZEOF = layout.getSize();
/*  88 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  90 */     BACKGROUND_PIXMAP = layout.offsetof(0);
/*  91 */     BACKGROUND_PIXEL = layout.offsetof(1);
/*  92 */     BORDER_PIXMAP = layout.offsetof(2);
/*  93 */     BORDER_PIXEL = layout.offsetof(3);
/*  94 */     BIT_GRAVITY = layout.offsetof(4);
/*  95 */     WIN_GRAVITY = layout.offsetof(5);
/*  96 */     BACKING_STORE = layout.offsetof(6);
/*  97 */     BACKING_PLANES = layout.offsetof(7);
/*  98 */     BACKING_PIXEL = layout.offsetof(8);
/*  99 */     SAVE_UNDER = layout.offsetof(9);
/* 100 */     EVENT_MASK = layout.offsetof(10);
/* 101 */     DO_NOT_PROPAGATE_MASK = layout.offsetof(11);
/* 102 */     OVERRIDE_REDIRECT = layout.offsetof(12);
/* 103 */     COLORMAP = layout.offsetof(13);
/* 104 */     CURSOR = layout.offsetof(14);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XSetWindowAttributes(ByteBuffer container) {
/* 114 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 118 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("Pixmap")
/*     */   public long background_pixmap() {
/* 122 */     return nbackground_pixmap(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long background_pixel() {
/* 125 */     return nbackground_pixel(address());
/*     */   } @NativeType("Pixmap")
/*     */   public long border_pixmap() {
/* 128 */     return nborder_pixmap(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long border_pixel() {
/* 131 */     return nborder_pixel(address());
/*     */   } public int bit_gravity() {
/* 133 */     return nbit_gravity(address());
/*     */   } public int win_gravity() {
/* 135 */     return nwin_gravity(address());
/*     */   } public int backing_store() {
/* 137 */     return nbacking_store(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long backing_planes() {
/* 140 */     return nbacking_planes(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long backing_pixel() {
/* 143 */     return nbacking_pixel(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean save_under() {
/* 146 */     return (nsave_under(address()) != 0);
/*     */   } public long event_mask() {
/* 148 */     return nevent_mask(address());
/*     */   } public long do_not_propagate_mask() {
/* 150 */     return ndo_not_propagate_mask(address());
/*     */   } @NativeType("Bool")
/*     */   public boolean override_redirect() {
/* 153 */     return (noverride_redirect(address()) != 0);
/*     */   } @NativeType("Colormap")
/*     */   public long colormap() {
/* 156 */     return ncolormap(address());
/*     */   } @NativeType("Cursor")
/*     */   public long cursor() {
/* 159 */     return ncursor(address());
/*     */   }
/*     */   public XSetWindowAttributes background_pixmap(@NativeType("Pixmap") long value) {
/* 162 */     nbackground_pixmap(address(), value); return this;
/*     */   } public XSetWindowAttributes background_pixel(@NativeType("unsigned long") long value) {
/* 164 */     nbackground_pixel(address(), value); return this;
/*     */   } public XSetWindowAttributes border_pixmap(@NativeType("Pixmap") long value) {
/* 166 */     nborder_pixmap(address(), value); return this;
/*     */   } public XSetWindowAttributes border_pixel(@NativeType("unsigned long") long value) {
/* 168 */     nborder_pixel(address(), value); return this;
/*     */   } public XSetWindowAttributes bit_gravity(int value) {
/* 170 */     nbit_gravity(address(), value); return this;
/*     */   } public XSetWindowAttributes win_gravity(int value) {
/* 172 */     nwin_gravity(address(), value); return this;
/*     */   } public XSetWindowAttributes backing_store(int value) {
/* 174 */     nbacking_store(address(), value); return this;
/*     */   } public XSetWindowAttributes backing_planes(@NativeType("unsigned long") long value) {
/* 176 */     nbacking_planes(address(), value); return this;
/*     */   } public XSetWindowAttributes backing_pixel(@NativeType("unsigned long") long value) {
/* 178 */     nbacking_pixel(address(), value); return this;
/*     */   } public XSetWindowAttributes save_under(@NativeType("Bool") boolean value) {
/* 180 */     nsave_under(address(), value ? 1 : 0); return this;
/*     */   } public XSetWindowAttributes event_mask(long value) {
/* 182 */     nevent_mask(address(), value); return this;
/*     */   } public XSetWindowAttributes do_not_propagate_mask(long value) {
/* 184 */     ndo_not_propagate_mask(address(), value); return this;
/*     */   } public XSetWindowAttributes override_redirect(@NativeType("Bool") boolean value) {
/* 186 */     noverride_redirect(address(), value ? 1 : 0); return this;
/*     */   } public XSetWindowAttributes colormap(@NativeType("Colormap") long value) {
/* 188 */     ncolormap(address(), value); return this;
/*     */   } public XSetWindowAttributes cursor(@NativeType("Cursor") long value) {
/* 190 */     ncursor(address(), value); return this;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XSetWindowAttributes set(long background_pixmap, long background_pixel, long border_pixmap, long border_pixel, int bit_gravity, int win_gravity, int backing_store, long backing_planes, long backing_pixel, boolean save_under, long event_mask, long do_not_propagate_mask, boolean override_redirect, long colormap, long cursor) {
/* 210 */     background_pixmap(background_pixmap);
/* 211 */     background_pixel(background_pixel);
/* 212 */     border_pixmap(border_pixmap);
/* 213 */     border_pixel(border_pixel);
/* 214 */     bit_gravity(bit_gravity);
/* 215 */     win_gravity(win_gravity);
/* 216 */     backing_store(backing_store);
/* 217 */     backing_planes(backing_planes);
/* 218 */     backing_pixel(backing_pixel);
/* 219 */     save_under(save_under);
/* 220 */     event_mask(event_mask);
/* 221 */     do_not_propagate_mask(do_not_propagate_mask);
/* 222 */     override_redirect(override_redirect);
/* 223 */     colormap(colormap);
/* 224 */     cursor(cursor);
/*     */     
/* 226 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XSetWindowAttributes set(XSetWindowAttributes src) {
/* 237 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 238 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSetWindowAttributes malloc() {
/* 245 */     return (XSetWindowAttributes)wrap(XSetWindowAttributes.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSetWindowAttributes calloc() {
/* 250 */     return (XSetWindowAttributes)wrap(XSetWindowAttributes.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSetWindowAttributes create() {
/* 255 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 256 */     return (XSetWindowAttributes)wrap(XSetWindowAttributes.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSetWindowAttributes create(long address) {
/* 261 */     return (XSetWindowAttributes)wrap(XSetWindowAttributes.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XSetWindowAttributes createSafe(long address) {
/* 267 */     return (address == 0L) ? null : (XSetWindowAttributes)wrap(XSetWindowAttributes.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 276 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 285 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 294 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 295 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 305 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 311 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSetWindowAttributes mallocStack() {
/* 318 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XSetWindowAttributes callocStack() {
/* 323 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSetWindowAttributes mallocStack(MemoryStack stack) {
/* 332 */     return (XSetWindowAttributes)wrap(XSetWindowAttributes.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XSetWindowAttributes callocStack(MemoryStack stack) {
/* 341 */     return (XSetWindowAttributes)wrap(XSetWindowAttributes.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 350 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 359 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 369 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 379 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nbackground_pixmap(long struct) {
/* 385 */     return MemoryUtil.memGetCLong(struct + BACKGROUND_PIXMAP);
/*     */   } public static long nbackground_pixel(long struct) {
/* 387 */     return MemoryUtil.memGetCLong(struct + BACKGROUND_PIXEL);
/*     */   } public static long nborder_pixmap(long struct) {
/* 389 */     return MemoryUtil.memGetCLong(struct + BORDER_PIXMAP);
/*     */   } public static long nborder_pixel(long struct) {
/* 391 */     return MemoryUtil.memGetCLong(struct + BORDER_PIXEL);
/*     */   } public static int nbit_gravity(long struct) {
/* 393 */     return UNSAFE.getInt(null, struct + BIT_GRAVITY);
/*     */   } public static int nwin_gravity(long struct) {
/* 395 */     return UNSAFE.getInt(null, struct + WIN_GRAVITY);
/*     */   } public static int nbacking_store(long struct) {
/* 397 */     return UNSAFE.getInt(null, struct + BACKING_STORE);
/*     */   } public static long nbacking_planes(long struct) {
/* 399 */     return MemoryUtil.memGetCLong(struct + BACKING_PLANES);
/*     */   } public static long nbacking_pixel(long struct) {
/* 401 */     return MemoryUtil.memGetCLong(struct + BACKING_PIXEL);
/*     */   } public static int nsave_under(long struct) {
/* 403 */     return UNSAFE.getInt(null, struct + SAVE_UNDER);
/*     */   } public static long nevent_mask(long struct) {
/* 405 */     return MemoryUtil.memGetCLong(struct + EVENT_MASK);
/*     */   } public static long ndo_not_propagate_mask(long struct) {
/* 407 */     return MemoryUtil.memGetCLong(struct + DO_NOT_PROPAGATE_MASK);
/*     */   } public static int noverride_redirect(long struct) {
/* 409 */     return UNSAFE.getInt(null, struct + OVERRIDE_REDIRECT);
/*     */   } public static long ncolormap(long struct) {
/* 411 */     return MemoryUtil.memGetCLong(struct + COLORMAP);
/*     */   } public static long ncursor(long struct) {
/* 413 */     return MemoryUtil.memGetCLong(struct + CURSOR);
/*     */   }
/*     */   public static void nbackground_pixmap(long struct, long value) {
/* 416 */     MemoryUtil.memPutCLong(struct + BACKGROUND_PIXMAP, value);
/*     */   } public static void nbackground_pixel(long struct, long value) {
/* 418 */     MemoryUtil.memPutCLong(struct + BACKGROUND_PIXEL, value);
/*     */   } public static void nborder_pixmap(long struct, long value) {
/* 420 */     MemoryUtil.memPutCLong(struct + BORDER_PIXMAP, value);
/*     */   } public static void nborder_pixel(long struct, long value) {
/* 422 */     MemoryUtil.memPutCLong(struct + BORDER_PIXEL, value);
/*     */   } public static void nbit_gravity(long struct, int value) {
/* 424 */     UNSAFE.putInt(null, struct + BIT_GRAVITY, value);
/*     */   } public static void nwin_gravity(long struct, int value) {
/* 426 */     UNSAFE.putInt(null, struct + WIN_GRAVITY, value);
/*     */   } public static void nbacking_store(long struct, int value) {
/* 428 */     UNSAFE.putInt(null, struct + BACKING_STORE, value);
/*     */   } public static void nbacking_planes(long struct, long value) {
/* 430 */     MemoryUtil.memPutCLong(struct + BACKING_PLANES, value);
/*     */   } public static void nbacking_pixel(long struct, long value) {
/* 432 */     MemoryUtil.memPutCLong(struct + BACKING_PIXEL, value);
/*     */   } public static void nsave_under(long struct, int value) {
/* 434 */     UNSAFE.putInt(null, struct + SAVE_UNDER, value);
/*     */   } public static void nevent_mask(long struct, long value) {
/* 436 */     MemoryUtil.memPutCLong(struct + EVENT_MASK, value);
/*     */   } public static void ndo_not_propagate_mask(long struct, long value) {
/* 438 */     MemoryUtil.memPutCLong(struct + DO_NOT_PROPAGATE_MASK, value);
/*     */   } public static void noverride_redirect(long struct, int value) {
/* 440 */     UNSAFE.putInt(null, struct + OVERRIDE_REDIRECT, value);
/*     */   } public static void ncolormap(long struct, long value) {
/* 442 */     MemoryUtil.memPutCLong(struct + COLORMAP, value);
/*     */   } public static void ncursor(long struct, long value) {
/* 444 */     MemoryUtil.memPutCLong(struct + CURSOR, value);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XSetWindowAttributes, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 451 */     private static final XSetWindowAttributes ELEMENT_FACTORY = XSetWindowAttributes.create(-1L);
/*     */ 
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
/* 463 */       super(container, container.remaining() / XSetWindowAttributes.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 467 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 471 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 476 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XSetWindowAttributes getElementFactory() {
/* 481 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("Pixmap")
/*     */     public long background_pixmap() {
/* 486 */       return XSetWindowAttributes.nbackground_pixmap(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long background_pixel() {
/* 489 */       return XSetWindowAttributes.nbackground_pixel(address());
/*     */     } @NativeType("Pixmap")
/*     */     public long border_pixmap() {
/* 492 */       return XSetWindowAttributes.nborder_pixmap(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long border_pixel() {
/* 495 */       return XSetWindowAttributes.nborder_pixel(address());
/*     */     } public int bit_gravity() {
/* 497 */       return XSetWindowAttributes.nbit_gravity(address());
/*     */     } public int win_gravity() {
/* 499 */       return XSetWindowAttributes.nwin_gravity(address());
/*     */     } public int backing_store() {
/* 501 */       return XSetWindowAttributes.nbacking_store(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long backing_planes() {
/* 504 */       return XSetWindowAttributes.nbacking_planes(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long backing_pixel() {
/* 507 */       return XSetWindowAttributes.nbacking_pixel(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean save_under() {
/* 510 */       return (XSetWindowAttributes.nsave_under(address()) != 0);
/*     */     } public long event_mask() {
/* 512 */       return XSetWindowAttributes.nevent_mask(address());
/*     */     } public long do_not_propagate_mask() {
/* 514 */       return XSetWindowAttributes.ndo_not_propagate_mask(address());
/*     */     } @NativeType("Bool")
/*     */     public boolean override_redirect() {
/* 517 */       return (XSetWindowAttributes.noverride_redirect(address()) != 0);
/*     */     } @NativeType("Colormap")
/*     */     public long colormap() {
/* 520 */       return XSetWindowAttributes.ncolormap(address());
/*     */     } @NativeType("Cursor")
/*     */     public long cursor() {
/* 523 */       return XSetWindowAttributes.ncursor(address());
/*     */     }
/*     */     public Buffer background_pixmap(@NativeType("Pixmap") long value) {
/* 526 */       XSetWindowAttributes.nbackground_pixmap(address(), value); return this;
/*     */     } public Buffer background_pixel(@NativeType("unsigned long") long value) {
/* 528 */       XSetWindowAttributes.nbackground_pixel(address(), value); return this;
/*     */     } public Buffer border_pixmap(@NativeType("Pixmap") long value) {
/* 530 */       XSetWindowAttributes.nborder_pixmap(address(), value); return this;
/*     */     } public Buffer border_pixel(@NativeType("unsigned long") long value) {
/* 532 */       XSetWindowAttributes.nborder_pixel(address(), value); return this;
/*     */     } public Buffer bit_gravity(int value) {
/* 534 */       XSetWindowAttributes.nbit_gravity(address(), value); return this;
/*     */     } public Buffer win_gravity(int value) {
/* 536 */       XSetWindowAttributes.nwin_gravity(address(), value); return this;
/*     */     } public Buffer backing_store(int value) {
/* 538 */       XSetWindowAttributes.nbacking_store(address(), value); return this;
/*     */     } public Buffer backing_planes(@NativeType("unsigned long") long value) {
/* 540 */       XSetWindowAttributes.nbacking_planes(address(), value); return this;
/*     */     } public Buffer backing_pixel(@NativeType("unsigned long") long value) {
/* 542 */       XSetWindowAttributes.nbacking_pixel(address(), value); return this;
/*     */     } public Buffer save_under(@NativeType("Bool") boolean value) {
/* 544 */       XSetWindowAttributes.nsave_under(address(), value ? 1 : 0); return this;
/*     */     } public Buffer event_mask(long value) {
/* 546 */       XSetWindowAttributes.nevent_mask(address(), value); return this;
/*     */     } public Buffer do_not_propagate_mask(long value) {
/* 548 */       XSetWindowAttributes.ndo_not_propagate_mask(address(), value); return this;
/*     */     } public Buffer override_redirect(@NativeType("Bool") boolean value) {
/* 550 */       XSetWindowAttributes.noverride_redirect(address(), value ? 1 : 0); return this;
/*     */     } public Buffer colormap(@NativeType("Colormap") long value) {
/* 552 */       XSetWindowAttributes.ncolormap(address(), value); return this;
/*     */     } public Buffer cursor(@NativeType("Cursor") long value) {
/* 554 */       XSetWindowAttributes.ncursor(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XSetWindowAttributes.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */