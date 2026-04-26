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
/*     */ public class MOUSEINPUT
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int DX;
/*     */   public static final int DY;
/*     */   public static final int MOUSEDATA;
/*     */   public static final int DWFLAGS;
/*     */   public static final int TIME;
/*     */   public static final int DWEXTRAINFO;
/*     */   
/*     */   static {
/*  88 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  89 */           __member(4), 
/*  90 */           __member(4), 
/*  91 */           __member(4), 
/*  92 */           __member(4), 
/*  93 */           __member(4), 
/*  94 */           __member(POINTER_SIZE)
/*     */         });
/*     */     
/*  97 */     SIZEOF = layout.getSize();
/*  98 */     ALIGNOF = layout.getAlignment();
/*     */     
/* 100 */     DX = layout.offsetof(0);
/* 101 */     DY = layout.offsetof(1);
/* 102 */     MOUSEDATA = layout.offsetof(2);
/* 103 */     DWFLAGS = layout.offsetof(3);
/* 104 */     TIME = layout.offsetof(4);
/* 105 */     DWEXTRAINFO = layout.offsetof(5);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MOUSEINPUT(ByteBuffer container) {
/* 115 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 119 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("LONG")
/*     */   public int dx() {
/* 123 */     return ndx(address());
/*     */   } @NativeType("LONG")
/*     */   public int dy() {
/* 126 */     return ndy(address());
/*     */   } @NativeType("DWORD")
/*     */   public int mouseData() {
/* 129 */     return nmouseData(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dwFlags() {
/* 132 */     return ndwFlags(address());
/*     */   } @NativeType("DWORD")
/*     */   public int time() {
/* 135 */     return ntime(address());
/*     */   } @NativeType("ULONG_PTR")
/*     */   public long dwExtraInfo() {
/* 138 */     return ndwExtraInfo(address());
/*     */   }
/*     */   public MOUSEINPUT dx(@NativeType("LONG") int value) {
/* 141 */     ndx(address(), value); return this;
/*     */   } public MOUSEINPUT dy(@NativeType("LONG") int value) {
/* 143 */     ndy(address(), value); return this;
/*     */   } public MOUSEINPUT mouseData(@NativeType("DWORD") int value) {
/* 145 */     nmouseData(address(), value); return this;
/*     */   } public MOUSEINPUT dwFlags(@NativeType("DWORD") int value) {
/* 147 */     ndwFlags(address(), value); return this;
/*     */   } public MOUSEINPUT time(@NativeType("DWORD") int value) {
/* 149 */     ntime(address(), value); return this;
/*     */   } public MOUSEINPUT dwExtraInfo(@NativeType("ULONG_PTR") long value) {
/* 151 */     ndwExtraInfo(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MOUSEINPUT set(int dx, int dy, int mouseData, int dwFlags, int time, long dwExtraInfo) {
/* 162 */     dx(dx);
/* 163 */     dy(dy);
/* 164 */     mouseData(mouseData);
/* 165 */     dwFlags(dwFlags);
/* 166 */     time(time);
/* 167 */     dwExtraInfo(dwExtraInfo);
/*     */     
/* 169 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MOUSEINPUT set(MOUSEINPUT src) {
/* 180 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 181 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MOUSEINPUT malloc() {
/* 188 */     return (MOUSEINPUT)wrap(MOUSEINPUT.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static MOUSEINPUT calloc() {
/* 193 */     return (MOUSEINPUT)wrap(MOUSEINPUT.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static MOUSEINPUT create() {
/* 198 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 199 */     return (MOUSEINPUT)wrap(MOUSEINPUT.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static MOUSEINPUT create(long address) {
/* 204 */     return (MOUSEINPUT)wrap(MOUSEINPUT.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static MOUSEINPUT createSafe(long address) {
/* 210 */     return (address == 0L) ? null : (MOUSEINPUT)wrap(MOUSEINPUT.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 219 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 228 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 237 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 238 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 248 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 254 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MOUSEINPUT mallocStack() {
/* 261 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static MOUSEINPUT callocStack() {
/* 266 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MOUSEINPUT mallocStack(MemoryStack stack) {
/* 275 */     return (MOUSEINPUT)wrap(MOUSEINPUT.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MOUSEINPUT callocStack(MemoryStack stack) {
/* 284 */     return (MOUSEINPUT)wrap(MOUSEINPUT.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 293 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 302 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 312 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 322 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ndx(long struct) {
/* 328 */     return UNSAFE.getInt(null, struct + DX);
/*     */   } public static int ndy(long struct) {
/* 330 */     return UNSAFE.getInt(null, struct + DY);
/*     */   } public static int nmouseData(long struct) {
/* 332 */     return UNSAFE.getInt(null, struct + MOUSEDATA);
/*     */   } public static int ndwFlags(long struct) {
/* 334 */     return UNSAFE.getInt(null, struct + DWFLAGS);
/*     */   } public static int ntime(long struct) {
/* 336 */     return UNSAFE.getInt(null, struct + TIME);
/*     */   } public static long ndwExtraInfo(long struct) {
/* 338 */     return MemoryUtil.memGetAddress(struct + DWEXTRAINFO);
/*     */   }
/*     */   public static void ndx(long struct, int value) {
/* 341 */     UNSAFE.putInt(null, struct + DX, value);
/*     */   } public static void ndy(long struct, int value) {
/* 343 */     UNSAFE.putInt(null, struct + DY, value);
/*     */   } public static void nmouseData(long struct, int value) {
/* 345 */     UNSAFE.putInt(null, struct + MOUSEDATA, value);
/*     */   } public static void ndwFlags(long struct, int value) {
/* 347 */     UNSAFE.putInt(null, struct + DWFLAGS, value);
/*     */   } public static void ntime(long struct, int value) {
/* 349 */     UNSAFE.putInt(null, struct + TIME, value);
/*     */   } public static void ndwExtraInfo(long struct, long value) {
/* 351 */     MemoryUtil.memPutAddress(struct + DWEXTRAINFO, value);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<MOUSEINPUT, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 358 */     private static final MOUSEINPUT ELEMENT_FACTORY = MOUSEINPUT.create(-1L);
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
/* 370 */       super(container, container.remaining() / MOUSEINPUT.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 374 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 378 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 383 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected MOUSEINPUT getElementFactory() {
/* 388 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("LONG")
/*     */     public int dx() {
/* 393 */       return MOUSEINPUT.ndx(address());
/*     */     } @NativeType("LONG")
/*     */     public int dy() {
/* 396 */       return MOUSEINPUT.ndy(address());
/*     */     } @NativeType("DWORD")
/*     */     public int mouseData() {
/* 399 */       return MOUSEINPUT.nmouseData(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dwFlags() {
/* 402 */       return MOUSEINPUT.ndwFlags(address());
/*     */     } @NativeType("DWORD")
/*     */     public int time() {
/* 405 */       return MOUSEINPUT.ntime(address());
/*     */     } @NativeType("ULONG_PTR")
/*     */     public long dwExtraInfo() {
/* 408 */       return MOUSEINPUT.ndwExtraInfo(address());
/*     */     }
/*     */     public Buffer dx(@NativeType("LONG") int value) {
/* 411 */       MOUSEINPUT.ndx(address(), value); return this;
/*     */     } public Buffer dy(@NativeType("LONG") int value) {
/* 413 */       MOUSEINPUT.ndy(address(), value); return this;
/*     */     } public Buffer mouseData(@NativeType("DWORD") int value) {
/* 415 */       MOUSEINPUT.nmouseData(address(), value); return this;
/*     */     } public Buffer dwFlags(@NativeType("DWORD") int value) {
/* 417 */       MOUSEINPUT.ndwFlags(address(), value); return this;
/*     */     } public Buffer time(@NativeType("DWORD") int value) {
/* 419 */       MOUSEINPUT.ntime(address(), value); return this;
/*     */     } public Buffer dwExtraInfo(@NativeType("ULONG_PTR") long value) {
/* 421 */       MOUSEINPUT.ndwExtraInfo(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\MOUSEINPUT.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */