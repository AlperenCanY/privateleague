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
/*     */ public class Visual
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int EXT_DATA;
/*     */   public static final int VISUALID;
/*     */   public static final int CLASS;
/*     */   public static final int RED_MASK;
/*     */   public static final int GREEN_MASK;
/*     */   public static final int BLUE_MASK;
/*     */   public static final int BITS_PER_RGB;
/*     */   public static final int MAP_ENTRIES;
/*     */   
/*     */   static {
/*  55 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  56 */           __member(POINTER_SIZE), 
/*  57 */           __member(CLONG_SIZE), 
/*  58 */           __member(4), 
/*  59 */           __member(CLONG_SIZE), 
/*  60 */           __member(CLONG_SIZE), 
/*  61 */           __member(CLONG_SIZE), 
/*  62 */           __member(4), 
/*  63 */           __member(4)
/*     */         });
/*     */     
/*  66 */     SIZEOF = layout.getSize();
/*  67 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  69 */     EXT_DATA = layout.offsetof(0);
/*  70 */     VISUALID = layout.offsetof(1);
/*  71 */     CLASS = layout.offsetof(2);
/*  72 */     RED_MASK = layout.offsetof(3);
/*  73 */     GREEN_MASK = layout.offsetof(4);
/*  74 */     BLUE_MASK = layout.offsetof(5);
/*  75 */     BITS_PER_RGB = layout.offsetof(6);
/*  76 */     MAP_ENTRIES = layout.offsetof(7);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Visual(ByteBuffer container) {
/*  86 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  90 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("void *")
/*     */   public long ext_data() {
/*  94 */     return next_data(address());
/*     */   } @NativeType("VisualID")
/*     */   public long visualid() {
/*  97 */     return nvisualid(address());
/*     */   } public int class$() {
/*  99 */     return nclass$(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long red_mask() {
/* 102 */     return nred_mask(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long green_mask() {
/* 105 */     return ngreen_mask(address());
/*     */   } @NativeType("unsigned long")
/*     */   public long blue_mask() {
/* 108 */     return nblue_mask(address());
/*     */   } public int bits_per_rgb() {
/* 110 */     return nbits_per_rgb(address());
/*     */   } public int map_entries() {
/* 112 */     return nmap_entries(address());
/*     */   }
/*     */   public Visual ext_data(@NativeType("void *") long value) {
/* 115 */     next_data(address(), value); return this;
/*     */   } public Visual visualid(@NativeType("VisualID") long value) {
/* 117 */     nvisualid(address(), value); return this;
/*     */   } public Visual class$(int value) {
/* 119 */     nclass$(address(), value); return this;
/*     */   } public Visual red_mask(@NativeType("unsigned long") long value) {
/* 121 */     nred_mask(address(), value); return this;
/*     */   } public Visual green_mask(@NativeType("unsigned long") long value) {
/* 123 */     ngreen_mask(address(), value); return this;
/*     */   } public Visual blue_mask(@NativeType("unsigned long") long value) {
/* 125 */     nblue_mask(address(), value); return this;
/*     */   } public Visual bits_per_rgb(int value) {
/* 127 */     nbits_per_rgb(address(), value); return this;
/*     */   } public Visual map_entries(int value) {
/* 129 */     nmap_entries(address(), value); return this;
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
/*     */   public Visual set(long ext_data, long visualid, int class$, long red_mask, long green_mask, long blue_mask, int bits_per_rgb, int map_entries) {
/* 142 */     ext_data(ext_data);
/* 143 */     visualid(visualid);
/* 144 */     class$(class$);
/* 145 */     red_mask(red_mask);
/* 146 */     green_mask(green_mask);
/* 147 */     blue_mask(blue_mask);
/* 148 */     bits_per_rgb(bits_per_rgb);
/* 149 */     map_entries(map_entries);
/*     */     
/* 151 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Visual set(Visual src) {
/* 162 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 163 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Visual malloc() {
/* 170 */     return (Visual)wrap(Visual.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static Visual calloc() {
/* 175 */     return (Visual)wrap(Visual.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static Visual create() {
/* 180 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 181 */     return (Visual)wrap(Visual.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static Visual create(long address) {
/* 186 */     return (Visual)wrap(Visual.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Visual createSafe(long address) {
/* 192 */     return (address == 0L) ? null : (Visual)wrap(Visual.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 201 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 210 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 219 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 220 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 230 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 236 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Visual mallocStack() {
/* 243 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static Visual callocStack() {
/* 248 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Visual mallocStack(MemoryStack stack) {
/* 257 */     return (Visual)wrap(Visual.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Visual callocStack(MemoryStack stack) {
/* 266 */     return (Visual)wrap(Visual.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 275 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 284 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 294 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 304 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static long next_data(long struct) {
/* 310 */     return MemoryUtil.memGetAddress(struct + EXT_DATA);
/*     */   } public static long nvisualid(long struct) {
/* 312 */     return MemoryUtil.memGetCLong(struct + VISUALID);
/*     */   } public static int nclass$(long struct) {
/* 314 */     return UNSAFE.getInt(null, struct + CLASS);
/*     */   } public static long nred_mask(long struct) {
/* 316 */     return MemoryUtil.memGetCLong(struct + RED_MASK);
/*     */   } public static long ngreen_mask(long struct) {
/* 318 */     return MemoryUtil.memGetCLong(struct + GREEN_MASK);
/*     */   } public static long nblue_mask(long struct) {
/* 320 */     return MemoryUtil.memGetCLong(struct + BLUE_MASK);
/*     */   } public static int nbits_per_rgb(long struct) {
/* 322 */     return UNSAFE.getInt(null, struct + BITS_PER_RGB);
/*     */   } public static int nmap_entries(long struct) {
/* 324 */     return UNSAFE.getInt(null, struct + MAP_ENTRIES);
/*     */   }
/*     */   public static void next_data(long struct, long value) {
/* 327 */     MemoryUtil.memPutAddress(struct + EXT_DATA, value);
/*     */   } public static void nvisualid(long struct, long value) {
/* 329 */     MemoryUtil.memPutCLong(struct + VISUALID, value);
/*     */   } public static void nclass$(long struct, int value) {
/* 331 */     UNSAFE.putInt(null, struct + CLASS, value);
/*     */   } public static void nred_mask(long struct, long value) {
/* 333 */     MemoryUtil.memPutCLong(struct + RED_MASK, value);
/*     */   } public static void ngreen_mask(long struct, long value) {
/* 335 */     MemoryUtil.memPutCLong(struct + GREEN_MASK, value);
/*     */   } public static void nblue_mask(long struct, long value) {
/* 337 */     MemoryUtil.memPutCLong(struct + BLUE_MASK, value);
/*     */   } public static void nbits_per_rgb(long struct, int value) {
/* 339 */     UNSAFE.putInt(null, struct + BITS_PER_RGB, value);
/*     */   } public static void nmap_entries(long struct, int value) {
/* 341 */     UNSAFE.putInt(null, struct + MAP_ENTRIES, value);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<Visual, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 348 */     private static final Visual ELEMENT_FACTORY = Visual.create(-1L);
/*     */ 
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
/* 360 */       super(container, container.remaining() / Visual.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 364 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 368 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 373 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected Visual getElementFactory() {
/* 378 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("void *")
/*     */     public long ext_data() {
/* 383 */       return Visual.next_data(address());
/*     */     } @NativeType("VisualID")
/*     */     public long visualid() {
/* 386 */       return Visual.nvisualid(address());
/*     */     } public int class$() {
/* 388 */       return Visual.nclass$(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long red_mask() {
/* 391 */       return Visual.nred_mask(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long green_mask() {
/* 394 */       return Visual.ngreen_mask(address());
/*     */     } @NativeType("unsigned long")
/*     */     public long blue_mask() {
/* 397 */       return Visual.nblue_mask(address());
/*     */     } public int bits_per_rgb() {
/* 399 */       return Visual.nbits_per_rgb(address());
/*     */     } public int map_entries() {
/* 401 */       return Visual.nmap_entries(address());
/*     */     }
/*     */     public Buffer ext_data(@NativeType("void *") long value) {
/* 404 */       Visual.next_data(address(), value); return this;
/*     */     } public Buffer visualid(@NativeType("VisualID") long value) {
/* 406 */       Visual.nvisualid(address(), value); return this;
/*     */     } public Buffer class$(int value) {
/* 408 */       Visual.nclass$(address(), value); return this;
/*     */     } public Buffer red_mask(@NativeType("unsigned long") long value) {
/* 410 */       Visual.nred_mask(address(), value); return this;
/*     */     } public Buffer green_mask(@NativeType("unsigned long") long value) {
/* 412 */       Visual.ngreen_mask(address(), value); return this;
/*     */     } public Buffer blue_mask(@NativeType("unsigned long") long value) {
/* 414 */       Visual.nblue_mask(address(), value); return this;
/*     */     } public Buffer bits_per_rgb(int value) {
/* 416 */       Visual.nbits_per_rgb(address(), value); return this;
/*     */     } public Buffer map_entries(int value) {
/* 418 */       Visual.nmap_entries(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\linux\Visual.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */