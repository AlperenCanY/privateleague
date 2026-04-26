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
/*     */ public class POINT
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int X;
/*     */   public static final int Y;
/*     */   
/*     */   static {
/*  50 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  51 */           __member(4), 
/*  52 */           __member(4)
/*     */         });
/*     */     
/*  55 */     SIZEOF = layout.getSize();
/*  56 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  58 */     X = layout.offsetof(0);
/*  59 */     Y = layout.offsetof(1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public POINT(ByteBuffer container) {
/*  69 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  73 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("LONG")
/*     */   public int x() {
/*  77 */     return nx(address());
/*     */   } @NativeType("LONG")
/*     */   public int y() {
/*  80 */     return ny(address());
/*     */   }
/*     */   public POINT x(@NativeType("LONG") int value) {
/*  83 */     nx(address(), value); return this;
/*     */   } public POINT y(@NativeType("LONG") int value) {
/*  85 */     ny(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public POINT set(int x, int y) {
/*  92 */     x(x);
/*  93 */     y(y);
/*     */     
/*  95 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public POINT set(POINT src) {
/* 106 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 107 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static POINT malloc() {
/* 114 */     return (POINT)wrap(POINT.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static POINT calloc() {
/* 119 */     return (POINT)wrap(POINT.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static POINT create() {
/* 124 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 125 */     return (POINT)wrap(POINT.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static POINT create(long address) {
/* 130 */     return (POINT)wrap(POINT.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static POINT createSafe(long address) {
/* 136 */     return (address == 0L) ? null : (POINT)wrap(POINT.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 145 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 154 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 163 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 164 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 174 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 180 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static POINT mallocStack() {
/* 187 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static POINT callocStack() {
/* 192 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static POINT mallocStack(MemoryStack stack) {
/* 201 */     return (POINT)wrap(POINT.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static POINT callocStack(MemoryStack stack) {
/* 210 */     return (POINT)wrap(POINT.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 219 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 228 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 238 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 248 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nx(long struct) {
/* 254 */     return UNSAFE.getInt(null, struct + X);
/*     */   } public static int ny(long struct) {
/* 256 */     return UNSAFE.getInt(null, struct + Y);
/*     */   }
/*     */   public static void nx(long struct, int value) {
/* 259 */     UNSAFE.putInt(null, struct + X, value);
/*     */   } public static void ny(long struct, int value) {
/* 261 */     UNSAFE.putInt(null, struct + Y, value);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<POINT, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 268 */     private static final POINT ELEMENT_FACTORY = POINT.create(-1L);
/*     */ 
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
/* 280 */       super(container, container.remaining() / POINT.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 284 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 288 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 293 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected POINT getElementFactory() {
/* 298 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("LONG")
/*     */     public int x() {
/* 303 */       return POINT.nx(address());
/*     */     } @NativeType("LONG")
/*     */     public int y() {
/* 306 */       return POINT.ny(address());
/*     */     }
/*     */     public Buffer x(@NativeType("LONG") int value) {
/* 309 */       POINT.nx(address(), value); return this;
/*     */     } public Buffer y(@NativeType("LONG") int value) {
/* 311 */       POINT.ny(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\POINT.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */