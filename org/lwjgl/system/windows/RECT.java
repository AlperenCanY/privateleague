/*     */ package org.lwjgl.system.windows;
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
/*     */ public class RECT
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int LEFT;
/*     */   public static final int TOP;
/*     */   public static final int RIGHT;
/*     */   public static final int BOTTOM;
/*     */   
/*     */   static {
/*  56 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  57 */           __member(4), 
/*  58 */           __member(4), 
/*  59 */           __member(4), 
/*  60 */           __member(4)
/*     */         });
/*     */     
/*  63 */     SIZEOF = layout.getSize();
/*  64 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  66 */     LEFT = layout.offsetof(0);
/*  67 */     TOP = layout.offsetof(1);
/*  68 */     RIGHT = layout.offsetof(2);
/*  69 */     BOTTOM = layout.offsetof(3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RECT(ByteBuffer container) {
/*  79 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  83 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("LONG")
/*     */   public int left() {
/*  87 */     return nleft(address());
/*     */   } @NativeType("LONG")
/*     */   public int top() {
/*  90 */     return ntop(address());
/*     */   } @NativeType("LONG")
/*     */   public int right() {
/*  93 */     return nright(address());
/*     */   } @NativeType("LONG")
/*     */   public int bottom() {
/*  96 */     return nbottom(address());
/*     */   }
/*     */   public RECT left(@NativeType("LONG") int value) {
/*  99 */     nleft(address(), value); return this;
/*     */   } public RECT top(@NativeType("LONG") int value) {
/* 101 */     ntop(address(), value); return this;
/*     */   } public RECT right(@NativeType("LONG") int value) {
/* 103 */     nright(address(), value); return this;
/*     */   } public RECT bottom(@NativeType("LONG") int value) {
/* 105 */     nbottom(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RECT set(int left, int top, int right, int bottom) {
/* 114 */     left(left);
/* 115 */     top(top);
/* 116 */     right(right);
/* 117 */     bottom(bottom);
/*     */     
/* 119 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RECT set(RECT src) {
/* 130 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 131 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static RECT malloc() {
/* 138 */     return (RECT)wrap(RECT.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static RECT calloc() {
/* 143 */     return (RECT)wrap(RECT.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static RECT create() {
/* 148 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 149 */     return (RECT)wrap(RECT.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static RECT create(long address) {
/* 154 */     return (RECT)wrap(RECT.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static RECT createSafe(long address) {
/* 160 */     return (address == 0L) ? null : (RECT)wrap(RECT.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 169 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 178 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 187 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 188 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 198 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 204 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static RECT mallocStack() {
/* 211 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static RECT callocStack() {
/* 216 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static RECT mallocStack(MemoryStack stack) {
/* 225 */     return (RECT)wrap(RECT.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static RECT callocStack(MemoryStack stack) {
/* 234 */     return (RECT)wrap(RECT.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 243 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 252 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 262 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 272 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nleft(long struct) {
/* 278 */     return UNSAFE.getInt(null, struct + LEFT);
/*     */   } public static int ntop(long struct) {
/* 280 */     return UNSAFE.getInt(null, struct + TOP);
/*     */   } public static int nright(long struct) {
/* 282 */     return UNSAFE.getInt(null, struct + RIGHT);
/*     */   } public static int nbottom(long struct) {
/* 284 */     return UNSAFE.getInt(null, struct + BOTTOM);
/*     */   }
/*     */   public static void nleft(long struct, int value) {
/* 287 */     UNSAFE.putInt(null, struct + LEFT, value);
/*     */   } public static void ntop(long struct, int value) {
/* 289 */     UNSAFE.putInt(null, struct + TOP, value);
/*     */   } public static void nright(long struct, int value) {
/* 291 */     UNSAFE.putInt(null, struct + RIGHT, value);
/*     */   } public static void nbottom(long struct, int value) {
/* 293 */     UNSAFE.putInt(null, struct + BOTTOM, value);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<RECT, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 300 */     private static final RECT ELEMENT_FACTORY = RECT.create(-1L);
/*     */ 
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
/* 312 */       super(container, container.remaining() / RECT.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 316 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 320 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 325 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected RECT getElementFactory() {
/* 330 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("LONG")
/*     */     public int left() {
/* 335 */       return RECT.nleft(address());
/*     */     } @NativeType("LONG")
/*     */     public int top() {
/* 338 */       return RECT.ntop(address());
/*     */     } @NativeType("LONG")
/*     */     public int right() {
/* 341 */       return RECT.nright(address());
/*     */     } @NativeType("LONG")
/*     */     public int bottom() {
/* 344 */       return RECT.nbottom(address());
/*     */     }
/*     */     public Buffer left(@NativeType("LONG") int value) {
/* 347 */       RECT.nleft(address(), value); return this;
/*     */     } public Buffer top(@NativeType("LONG") int value) {
/* 349 */       RECT.ntop(address(), value); return this;
/*     */     } public Buffer right(@NativeType("LONG") int value) {
/* 351 */       RECT.nright(address(), value); return this;
/*     */     } public Buffer bottom(@NativeType("LONG") int value) {
/* 353 */       RECT.nbottom(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\RECT.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */