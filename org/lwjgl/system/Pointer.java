/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import sun.misc.Unsafe;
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
/*     */ public interface Pointer
/*     */ {
/*  28 */   public static final int POINTER_SIZE = MemoryAccessJNI.getPointerSize();
/*     */ 
/*     */   
/*  31 */   public static final int POINTER_SHIFT = (POINTER_SIZE == 8) ? 3 : 2;
/*     */ 
/*     */   
/*  34 */   public static final int CLONG_SIZE = (POINTER_SIZE == 8 && Platform.get() == Platform.WINDOWS) ? 4 : POINTER_SIZE;
/*     */ 
/*     */   
/*  37 */   public static final int CLONG_SHIFT = (CLONG_SIZE == 8) ? 3 : 2;
/*     */ 
/*     */   
/*  40 */   public static final boolean BITS32 = (POINTER_SIZE * 8 == 32);
/*     */ 
/*     */   
/*  43 */   public static final boolean BITS64 = (POINTER_SIZE * 8 == 64);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   long address();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static abstract class Default
/*     */     implements Pointer
/*     */   {
/*     */     protected static final long ADDRESS;
/*     */ 
/*     */ 
/*     */     
/*     */     protected static final long BUFFER_CONTAINER;
/*     */ 
/*     */ 
/*     */     
/*     */     protected static final long BUFFER_MARK;
/*     */ 
/*     */     
/*  67 */     protected static final Unsafe UNSAFE = MemoryUtil.UNSAFE;
/*     */     static {
/*     */       try {
/*  70 */         ADDRESS = UNSAFE.objectFieldOffset(Default.class.getDeclaredField("address"));
/*     */         
/*  72 */         BUFFER_CONTAINER = UNSAFE.objectFieldOffset(CustomBuffer.class.getDeclaredField("container"));
/*     */         
/*  74 */         BUFFER_MARK = UNSAFE.objectFieldOffset(CustomBuffer.class.getDeclaredField("mark"));
/*  75 */         BUFFER_POSITION = UNSAFE.objectFieldOffset(CustomBuffer.class.getDeclaredField("position"));
/*  76 */         BUFFER_LIMIT = UNSAFE.objectFieldOffset(CustomBuffer.class.getDeclaredField("limit"));
/*  77 */         BUFFER_CAPACITY = UNSAFE.objectFieldOffset(CustomBuffer.class.getDeclaredField("capacity"));
/*  78 */       } catch (Throwable t) {
/*  79 */         throw new UnsupportedOperationException(t);
/*     */       } 
/*     */     }
/*     */     
/*     */     protected static final long BUFFER_POSITION;
/*     */     protected static final long BUFFER_LIMIT;
/*     */     
/*     */     protected Default(long address) {
/*  87 */       if (Checks.CHECKS && address == 0L) {
/*  88 */         throw new NullPointerException();
/*     */       }
/*  90 */       this.address = address;
/*     */     }
/*     */     protected static final long BUFFER_CAPACITY; protected long address;
/*     */     
/*     */     public long address() {
/*  95 */       return this.address;
/*     */     }
/*     */     
/*     */     public boolean equals(@Nullable Object o) {
/*  99 */       if (this == o) {
/* 100 */         return true;
/*     */       }
/* 102 */       if (!(o instanceof Pointer)) {
/* 103 */         return false;
/*     */       }
/*     */       
/* 106 */       Pointer that = (Pointer)o;
/*     */       
/* 108 */       return (this.address == that.address());
/*     */     }
/*     */     
/*     */     public int hashCode() {
/* 112 */       return (int)(this.address ^ this.address >>> 32L);
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/* 117 */       return String.format("%s pointer [0x%X]", new Object[] { getClass().getSimpleName(), Long.valueOf(this.address) });
/*     */     }
/*     */ 
/*     */     
/*     */     protected static <T extends CustomBuffer<?>> T wrap(Class<? extends T> clazz, long address, int capacity) {
/*     */       CustomBuffer customBuffer;
/*     */       try {
/* 124 */         customBuffer = (CustomBuffer)UNSAFE.allocateInstance(clazz);
/* 125 */       } catch (InstantiationException e) {
/* 126 */         throw new UnsupportedOperationException(e);
/*     */       } 
/*     */       
/* 129 */       UNSAFE.putLong(customBuffer, ADDRESS, address);
/* 130 */       UNSAFE.putInt(customBuffer, BUFFER_MARK, -1);
/* 131 */       UNSAFE.putInt(customBuffer, BUFFER_LIMIT, capacity);
/* 132 */       UNSAFE.putInt(customBuffer, BUFFER_CAPACITY, capacity);
/*     */       
/* 134 */       return (T)customBuffer;
/*     */     }
/*     */ 
/*     */     
/*     */     protected static <T extends CustomBuffer<?>> T wrap(Class<? extends T> clazz, long address, int capacity, ByteBuffer container) {
/*     */       CustomBuffer customBuffer;
/*     */       try {
/* 141 */         customBuffer = (CustomBuffer)UNSAFE.allocateInstance(clazz);
/* 142 */       } catch (InstantiationException e) {
/* 143 */         throw new UnsupportedOperationException(e);
/*     */       } 
/*     */       
/* 146 */       UNSAFE.putLong(customBuffer, ADDRESS, address);
/* 147 */       UNSAFE.putInt(customBuffer, BUFFER_MARK, -1);
/* 148 */       UNSAFE.putInt(customBuffer, BUFFER_LIMIT, capacity);
/* 149 */       UNSAFE.putInt(customBuffer, BUFFER_CAPACITY, capacity);
/* 150 */       UNSAFE.putObject(customBuffer, BUFFER_CONTAINER, container);
/*     */       
/* 152 */       return (T)customBuffer;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\Pointer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */