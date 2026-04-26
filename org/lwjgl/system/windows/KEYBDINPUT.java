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
/*     */ public class KEYBDINPUT
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int WVK;
/*     */   public static final int WSCAN;
/*     */   public static final int DWFLAGS;
/*     */   public static final int TIME;
/*     */   public static final int DWEXTRAINFO;
/*     */   
/*     */   static {
/*  65 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  66 */           __member(2), 
/*  67 */           __member(2), 
/*  68 */           __member(4), 
/*  69 */           __member(4), 
/*  70 */           __member(POINTER_SIZE)
/*     */         });
/*     */     
/*  73 */     SIZEOF = layout.getSize();
/*  74 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  76 */     WVK = layout.offsetof(0);
/*  77 */     WSCAN = layout.offsetof(1);
/*  78 */     DWFLAGS = layout.offsetof(2);
/*  79 */     TIME = layout.offsetof(3);
/*  80 */     DWEXTRAINFO = layout.offsetof(4);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KEYBDINPUT(ByteBuffer container) {
/*  90 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  94 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("WORD")
/*     */   public short wVk() {
/*  98 */     return nwVk(address());
/*     */   } @NativeType("WORD")
/*     */   public short wScan() {
/* 101 */     return nwScan(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dwFlags() {
/* 104 */     return ndwFlags(address());
/*     */   } @NativeType("DWORD")
/*     */   public int time() {
/* 107 */     return ntime(address());
/*     */   } @NativeType("ULONG_PTR")
/*     */   public long dwExtraInfo() {
/* 110 */     return ndwExtraInfo(address());
/*     */   }
/*     */   public KEYBDINPUT wVk(@NativeType("WORD") short value) {
/* 113 */     nwVk(address(), value); return this;
/*     */   } public KEYBDINPUT wScan(@NativeType("WORD") short value) {
/* 115 */     nwScan(address(), value); return this;
/*     */   } public KEYBDINPUT dwFlags(@NativeType("DWORD") int value) {
/* 117 */     ndwFlags(address(), value); return this;
/*     */   } public KEYBDINPUT time(@NativeType("DWORD") int value) {
/* 119 */     ntime(address(), value); return this;
/*     */   } public KEYBDINPUT dwExtraInfo(@NativeType("ULONG_PTR") long value) {
/* 121 */     ndwExtraInfo(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KEYBDINPUT set(short wVk, short wScan, int dwFlags, int time, long dwExtraInfo) {
/* 131 */     wVk(wVk);
/* 132 */     wScan(wScan);
/* 133 */     dwFlags(dwFlags);
/* 134 */     time(time);
/* 135 */     dwExtraInfo(dwExtraInfo);
/*     */     
/* 137 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KEYBDINPUT set(KEYBDINPUT src) {
/* 148 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 149 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static KEYBDINPUT malloc() {
/* 156 */     return (KEYBDINPUT)wrap(KEYBDINPUT.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static KEYBDINPUT calloc() {
/* 161 */     return (KEYBDINPUT)wrap(KEYBDINPUT.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static KEYBDINPUT create() {
/* 166 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 167 */     return (KEYBDINPUT)wrap(KEYBDINPUT.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static KEYBDINPUT create(long address) {
/* 172 */     return (KEYBDINPUT)wrap(KEYBDINPUT.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static KEYBDINPUT createSafe(long address) {
/* 178 */     return (address == 0L) ? null : (KEYBDINPUT)wrap(KEYBDINPUT.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 187 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 196 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 205 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 206 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 216 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 222 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static KEYBDINPUT mallocStack() {
/* 229 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static KEYBDINPUT callocStack() {
/* 234 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static KEYBDINPUT mallocStack(MemoryStack stack) {
/* 243 */     return (KEYBDINPUT)wrap(KEYBDINPUT.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static KEYBDINPUT callocStack(MemoryStack stack) {
/* 252 */     return (KEYBDINPUT)wrap(KEYBDINPUT.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 261 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 270 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 280 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 290 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static short nwVk(long struct) {
/* 296 */     return UNSAFE.getShort(null, struct + WVK);
/*     */   } public static short nwScan(long struct) {
/* 298 */     return UNSAFE.getShort(null, struct + WSCAN);
/*     */   } public static int ndwFlags(long struct) {
/* 300 */     return UNSAFE.getInt(null, struct + DWFLAGS);
/*     */   } public static int ntime(long struct) {
/* 302 */     return UNSAFE.getInt(null, struct + TIME);
/*     */   } public static long ndwExtraInfo(long struct) {
/* 304 */     return MemoryUtil.memGetAddress(struct + DWEXTRAINFO);
/*     */   }
/*     */   public static void nwVk(long struct, short value) {
/* 307 */     UNSAFE.putShort(null, struct + WVK, value);
/*     */   } public static void nwScan(long struct, short value) {
/* 309 */     UNSAFE.putShort(null, struct + WSCAN, value);
/*     */   } public static void ndwFlags(long struct, int value) {
/* 311 */     UNSAFE.putInt(null, struct + DWFLAGS, value);
/*     */   } public static void ntime(long struct, int value) {
/* 313 */     UNSAFE.putInt(null, struct + TIME, value);
/*     */   } public static void ndwExtraInfo(long struct, long value) {
/* 315 */     MemoryUtil.memPutAddress(struct + DWEXTRAINFO, value);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<KEYBDINPUT, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 322 */     private static final KEYBDINPUT ELEMENT_FACTORY = KEYBDINPUT.create(-1L);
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
/* 334 */       super(container, container.remaining() / KEYBDINPUT.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 338 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 342 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 347 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected KEYBDINPUT getElementFactory() {
/* 352 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("WORD")
/*     */     public short wVk() {
/* 357 */       return KEYBDINPUT.nwVk(address());
/*     */     } @NativeType("WORD")
/*     */     public short wScan() {
/* 360 */       return KEYBDINPUT.nwScan(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dwFlags() {
/* 363 */       return KEYBDINPUT.ndwFlags(address());
/*     */     } @NativeType("DWORD")
/*     */     public int time() {
/* 366 */       return KEYBDINPUT.ntime(address());
/*     */     } @NativeType("ULONG_PTR")
/*     */     public long dwExtraInfo() {
/* 369 */       return KEYBDINPUT.ndwExtraInfo(address());
/*     */     }
/*     */     public Buffer wVk(@NativeType("WORD") short value) {
/* 372 */       KEYBDINPUT.nwVk(address(), value); return this;
/*     */     } public Buffer wScan(@NativeType("WORD") short value) {
/* 374 */       KEYBDINPUT.nwScan(address(), value); return this;
/*     */     } public Buffer dwFlags(@NativeType("DWORD") int value) {
/* 376 */       KEYBDINPUT.ndwFlags(address(), value); return this;
/*     */     } public Buffer time(@NativeType("DWORD") int value) {
/* 378 */       KEYBDINPUT.ntime(address(), value); return this;
/*     */     } public Buffer dwExtraInfo(@NativeType("ULONG_PTR") long value) {
/* 380 */       KEYBDINPUT.ndwExtraInfo(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\KEYBDINPUT.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */