/*     */ package org.lwjgl.system.macosx;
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
/*     */ public class CGPoint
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
/*  51 */           __member(8), 
/*  52 */           __member(8)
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
/*     */   public CGPoint(ByteBuffer container) {
/*  69 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  73 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("CGFloat")
/*     */   public double x() {
/*  77 */     return nx(address());
/*     */   } @NativeType("CGFloat")
/*     */   public double y() {
/*  80 */     return ny(address());
/*     */   }
/*     */   public CGPoint x(@NativeType("CGFloat") double value) {
/*  83 */     nx(address(), value); return this;
/*     */   } public CGPoint y(@NativeType("CGFloat") double value) {
/*  85 */     ny(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CGPoint set(double x, double y) {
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
/*     */   public CGPoint set(CGPoint src) {
/* 106 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 107 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static CGPoint malloc() {
/* 114 */     return (CGPoint)wrap(CGPoint.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static CGPoint calloc() {
/* 119 */     return (CGPoint)wrap(CGPoint.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static CGPoint create() {
/* 124 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 125 */     return (CGPoint)wrap(CGPoint.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static CGPoint create(long address) {
/* 130 */     return (CGPoint)wrap(CGPoint.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static CGPoint createSafe(long address) {
/* 136 */     return (address == 0L) ? null : (CGPoint)wrap(CGPoint.class, address);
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
/*     */   public static CGPoint mallocStack() {
/* 187 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static CGPoint callocStack() {
/* 192 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static CGPoint mallocStack(MemoryStack stack) {
/* 201 */     return (CGPoint)wrap(CGPoint.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static CGPoint callocStack(MemoryStack stack) {
/* 210 */     return (CGPoint)wrap(CGPoint.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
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
/*     */   public static double nx(long struct) {
/* 254 */     return UNSAFE.getDouble(null, struct + X);
/*     */   } public static double ny(long struct) {
/* 256 */     return UNSAFE.getDouble(null, struct + Y);
/*     */   }
/*     */   public static void nx(long struct, double value) {
/* 259 */     UNSAFE.putDouble(null, struct + X, value);
/*     */   } public static void ny(long struct, double value) {
/* 261 */     UNSAFE.putDouble(null, struct + Y, value);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<CGPoint, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 268 */     private static final CGPoint ELEMENT_FACTORY = CGPoint.create(-1L);
/*     */ 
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
/* 280 */       super(container, container.remaining() / CGPoint.SIZEOF);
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
/*     */     protected CGPoint getElementFactory() {
/* 298 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("CGFloat")
/*     */     public double x() {
/* 303 */       return CGPoint.nx(address());
/*     */     } @NativeType("CGFloat")
/*     */     public double y() {
/* 306 */       return CGPoint.ny(address());
/*     */     }
/*     */     public Buffer x(@NativeType("CGFloat") double value) {
/* 309 */       CGPoint.nx(address(), value); return this;
/*     */     } public Buffer y(@NativeType("CGFloat") double value) {
/* 311 */       CGPoint.ny(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\macosx\CGPoint.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */