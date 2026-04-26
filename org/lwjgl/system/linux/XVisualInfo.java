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
/*     */ public class XVisualInfo
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int VISUAL;
/*     */   public static final int VISUALID;
/*     */   public static final int SCREEN;
/*     */   public static final int DEPTH;
/*     */   public static final int CLASS;
/*     */   public static final int RED_MASK;
/*     */   public static final int GREEN_MASK;
/*     */   public static final int BLUE_MASK;
/*     */   public static final int COLORMAP_SIZE;
/*     */   public static final int BITS_PER_RGB;
/*     */   
/*     */   static {
/*  60 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  61 */           __member(POINTER_SIZE), 
/*  62 */           __member(CLONG_SIZE), 
/*  63 */           __member(4), 
/*  64 */           __member(4), 
/*  65 */           __member(4), 
/*  66 */           __member(CLONG_SIZE), 
/*  67 */           __member(CLONG_SIZE), 
/*  68 */           __member(CLONG_SIZE), 
/*  69 */           __member(4), 
/*  70 */           __member(4)
/*     */         });
/*     */     
/*  73 */     SIZEOF = layout.getSize();
/*  74 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  76 */     VISUAL = layout.offsetof(0);
/*  77 */     VISUALID = layout.offsetof(1);
/*  78 */     SCREEN = layout.offsetof(2);
/*  79 */     DEPTH = layout.offsetof(3);
/*  80 */     CLASS = layout.offsetof(4);
/*  81 */     RED_MASK = layout.offsetof(5);
/*  82 */     GREEN_MASK = layout.offsetof(6);
/*  83 */     BLUE_MASK = layout.offsetof(7);
/*  84 */     COLORMAP_SIZE = layout.offsetof(8);
/*  85 */     BITS_PER_RGB = layout.offsetof(9);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XVisualInfo(ByteBuffer container) {
/*  95 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  99 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("Visual *")
/*     */   public Visual visual() {
/* 103 */     return nvisual(address());
/*     */   } @NativeType("VisualID")
/*     */   public long visualid() {
/* 106 */     return nvisualid(address());
/*     */   } public int screen() {
/* 108 */     return nscreen(address());
/*     */   } public int depth() {
/* 110 */     return ndepth(address());
/*     */   } public int class$() {
/* 112 */     return nclass$(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long red_mask() {
/* 115 */     return nred_mask(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long green_mask() {
/* 118 */     return ngreen_mask(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long blue_mask() {
/* 121 */     return nblue_mask(address());
/*     */   } public int colormap_size() {
/* 123 */     return ncolormap_size(address());
/*     */   } public int bits_per_rgb() {
/* 125 */     return nbits_per_rgb(address());
/*     */   }
/*     */   public XVisualInfo visual(@NativeType("Visual *") Visual value) {
/* 128 */     nvisual(address(), value); return this;
/*     */   } public XVisualInfo visualid(@NativeType("VisualID") long value) {
/* 130 */     nvisualid(address(), value); return this;
/*     */   } public XVisualInfo screen(int value) {
/* 132 */     nscreen(address(), value); return this;
/*     */   } public XVisualInfo depth(int value) {
/* 134 */     ndepth(address(), value); return this;
/*     */   } public XVisualInfo class$(int value) {
/* 136 */     nclass$(address(), value); return this;
/*     */   } public XVisualInfo red_mask(@NativeType("unsigned long") long value) {
/* 138 */     nred_mask(address(), value); return this;
/*     */   } public XVisualInfo green_mask(@NativeType("unsigned long") long value) {
/* 140 */     ngreen_mask(address(), value); return this;
/*     */   } public XVisualInfo blue_mask(@NativeType("unsigned long") long value) {
/* 142 */     nblue_mask(address(), value); return this;
/*     */   } public XVisualInfo colormap_size(int value) {
/* 144 */     ncolormap_size(address(), value); return this;
/*     */   } public XVisualInfo bits_per_rgb(int value) {
/* 146 */     nbits_per_rgb(address(), value); return this;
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
/*     */   public XVisualInfo set(Visual visual, long visualid, int screen, int depth, int class$, long red_mask, long green_mask, long blue_mask, int colormap_size, int bits_per_rgb) {
/* 161 */     visual(visual);
/* 162 */     visualid(visualid);
/* 163 */     screen(screen);
/* 164 */     depth(depth);
/* 165 */     class$(class$);
/* 166 */     red_mask(red_mask);
/* 167 */     green_mask(green_mask);
/* 168 */     blue_mask(blue_mask);
/* 169 */     colormap_size(colormap_size);
/* 170 */     bits_per_rgb(bits_per_rgb);
/*     */     
/* 172 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public XVisualInfo set(XVisualInfo src) {
/* 183 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 184 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XVisualInfo malloc() {
/* 191 */     return (XVisualInfo)wrap(XVisualInfo.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XVisualInfo calloc() {
/* 196 */     return (XVisualInfo)wrap(XVisualInfo.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static XVisualInfo create() {
/* 201 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 202 */     return (XVisualInfo)wrap(XVisualInfo.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static XVisualInfo create(long address) {
/* 207 */     return (XVisualInfo)wrap(XVisualInfo.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static XVisualInfo createSafe(long address) {
/* 213 */     return (address == 0L) ? null : (XVisualInfo)wrap(XVisualInfo.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 222 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 231 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 240 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 241 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 251 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 257 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XVisualInfo mallocStack() {
/* 264 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static XVisualInfo callocStack() {
/* 269 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XVisualInfo mallocStack(MemoryStack stack) {
/* 278 */     return (XVisualInfo)wrap(XVisualInfo.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static XVisualInfo callocStack(MemoryStack stack) {
/* 287 */     return (XVisualInfo)wrap(XVisualInfo.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 296 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 305 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 315 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 325 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Visual nvisual(long struct) {
/* 331 */     return Visual.create(MemoryUtil.memGetAddress(struct + VISUAL));
/*     */   } public static long nvisualid(long struct) {
/* 333 */     return MemoryUtil.memGetCLong(struct + VISUALID);
/*     */   } public static int nscreen(long struct) {
/* 335 */     return UNSAFE.getInt(null, struct + SCREEN);
/*     */   } public static int ndepth(long struct) {
/* 337 */     return UNSAFE.getInt(null, struct + DEPTH);
/*     */   } public static int nclass$(long struct) {
/* 339 */     return UNSAFE.getInt(null, struct + CLASS);
/*     */   } public static long nred_mask(long struct) {
/* 341 */     return MemoryUtil.memGetCLong(struct + RED_MASK);
/*     */   } public static long ngreen_mask(long struct) {
/* 343 */     return MemoryUtil.memGetCLong(struct + GREEN_MASK);
/*     */   } public static long nblue_mask(long struct) {
/* 345 */     return MemoryUtil.memGetCLong(struct + BLUE_MASK);
/*     */   } public static int ncolormap_size(long struct) {
/* 347 */     return UNSAFE.getInt(null, struct + COLORMAP_SIZE);
/*     */   } public static int nbits_per_rgb(long struct) {
/* 349 */     return UNSAFE.getInt(null, struct + BITS_PER_RGB);
/*     */   }
/*     */   public static void nvisual(long struct, Visual value) {
/* 352 */     MemoryUtil.memPutAddress(struct + VISUAL, value.address());
/*     */   } public static void nvisualid(long struct, long value) {
/* 354 */     MemoryUtil.memPutCLong(struct + VISUALID, value);
/*     */   } public static void nscreen(long struct, int value) {
/* 356 */     UNSAFE.putInt(null, struct + SCREEN, value);
/*     */   } public static void ndepth(long struct, int value) {
/* 358 */     UNSAFE.putInt(null, struct + DEPTH, value);
/*     */   } public static void nclass$(long struct, int value) {
/* 360 */     UNSAFE.putInt(null, struct + CLASS, value);
/*     */   } public static void nred_mask(long struct, long value) {
/* 362 */     MemoryUtil.memPutCLong(struct + RED_MASK, value);
/*     */   } public static void ngreen_mask(long struct, long value) {
/* 364 */     MemoryUtil.memPutCLong(struct + GREEN_MASK, value);
/*     */   } public static void nblue_mask(long struct, long value) {
/* 366 */     MemoryUtil.memPutCLong(struct + BLUE_MASK, value);
/*     */   } public static void ncolormap_size(long struct, int value) {
/* 368 */     UNSAFE.putInt(null, struct + COLORMAP_SIZE, value);
/*     */   } public static void nbits_per_rgb(long struct, int value) {
/* 370 */     UNSAFE.putInt(null, struct + BITS_PER_RGB, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 378 */     Checks.check(MemoryUtil.memGetAddress(struct + VISUAL));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 388 */     for (int i = 0; i < count; i++) {
/* 389 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<XVisualInfo, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 398 */     private static final XVisualInfo ELEMENT_FACTORY = XVisualInfo.create(-1L);
/*     */ 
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
/* 410 */       super(container, container.remaining() / XVisualInfo.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 414 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 418 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 423 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected XVisualInfo getElementFactory() {
/* 428 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("Visual *")
/*     */     public Visual visual() {
/* 433 */       return XVisualInfo.nvisual(address());
/*     */     } @NativeType("VisualID")
/*     */     public long visualid() {
/* 436 */       return XVisualInfo.nvisualid(address());
/*     */     } public int screen() {
/* 438 */       return XVisualInfo.nscreen(address());
/*     */     } public int depth() {
/* 440 */       return XVisualInfo.ndepth(address());
/*     */     } public int class$() {
/* 442 */       return XVisualInfo.nclass$(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long red_mask() {
/* 445 */       return XVisualInfo.nred_mask(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long green_mask() {
/* 448 */       return XVisualInfo.ngreen_mask(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long blue_mask() {
/* 451 */       return XVisualInfo.nblue_mask(address());
/*     */     } public int colormap_size() {
/* 453 */       return XVisualInfo.ncolormap_size(address());
/*     */     } public int bits_per_rgb() {
/* 455 */       return XVisualInfo.nbits_per_rgb(address());
/*     */     }
/*     */     public Buffer visual(@NativeType("Visual *") Visual value) {
/* 458 */       XVisualInfo.nvisual(address(), value); return this;
/*     */     } public Buffer visualid(@NativeType("VisualID") long value) {
/* 460 */       XVisualInfo.nvisualid(address(), value); return this;
/*     */     } public Buffer screen(int value) {
/* 462 */       XVisualInfo.nscreen(address(), value); return this;
/*     */     } public Buffer depth(int value) {
/* 464 */       XVisualInfo.ndepth(address(), value); return this;
/*     */     } public Buffer class$(int value) {
/* 466 */       XVisualInfo.nclass$(address(), value); return this;
/*     */     } public Buffer red_mask(@NativeType("unsigned long") long value) {
/* 468 */       XVisualInfo.nred_mask(address(), value); return this;
/*     */     } public Buffer green_mask(@NativeType("unsigned long") long value) {
/* 470 */       XVisualInfo.ngreen_mask(address(), value); return this;
/*     */     } public Buffer blue_mask(@NativeType("unsigned long") long value) {
/* 472 */       XVisualInfo.nblue_mask(address(), value); return this;
/*     */     } public Buffer colormap_size(int value) {
/* 474 */       XVisualInfo.ncolormap_size(address(), value); return this;
/*     */     } public Buffer bits_per_rgb(int value) {
/* 476 */       XVisualInfo.nbits_per_rgb(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\XVisualInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */