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
/*     */ public class MONITORINFOEX
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int CBSIZE;
/*     */   public static final int RCMONITOR;
/*     */   public static final int RCWORK;
/*     */   public static final int DWFLAGS;
/*     */   public static final int SZDEVICE;
/*     */   
/*     */   static {
/*  69 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  70 */           __member(4), 
/*  71 */           __member(RECT.SIZEOF, RECT.ALIGNOF), 
/*  72 */           __member(RECT.SIZEOF, RECT.ALIGNOF), 
/*  73 */           __member(4), 
/*  74 */           __array(2, 32)
/*     */         });
/*     */     
/*  77 */     SIZEOF = layout.getSize();
/*  78 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  80 */     CBSIZE = layout.offsetof(0);
/*  81 */     RCMONITOR = layout.offsetof(1);
/*  82 */     RCWORK = layout.offsetof(2);
/*  83 */     DWFLAGS = layout.offsetof(3);
/*  84 */     SZDEVICE = layout.offsetof(4);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MONITORINFOEX(ByteBuffer container) {
/*  94 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  98 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("DWORD")
/*     */   public int cbSize() {
/* 102 */     return ncbSize(address());
/*     */   } public RECT rcMonitor() {
/* 104 */     return nrcMonitor(address());
/*     */   } public RECT rcWork() {
/* 106 */     return nrcWork(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dwFlags() {
/* 109 */     return ndwFlags(address());
/*     */   } @NativeType("TCHAR[32]")
/*     */   public ByteBuffer szDevice() {
/* 112 */     return nszDevice(address());
/*     */   } @NativeType("TCHAR[32]")
/*     */   public String szDeviceString() {
/* 115 */     return nszDeviceString(address());
/*     */   }
/*     */   public MONITORINFOEX cbSize(@NativeType("DWORD") int value) {
/* 118 */     ncbSize(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MONITORINFOEX set(MONITORINFOEX src) {
/* 128 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 129 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MONITORINFOEX malloc() {
/* 136 */     return (MONITORINFOEX)wrap(MONITORINFOEX.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static MONITORINFOEX calloc() {
/* 141 */     return (MONITORINFOEX)wrap(MONITORINFOEX.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static MONITORINFOEX create() {
/* 146 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 147 */     return (MONITORINFOEX)wrap(MONITORINFOEX.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static MONITORINFOEX create(long address) {
/* 152 */     return (MONITORINFOEX)wrap(MONITORINFOEX.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static MONITORINFOEX createSafe(long address) {
/* 158 */     return (address == 0L) ? null : (MONITORINFOEX)wrap(MONITORINFOEX.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 167 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 176 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 185 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 186 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 196 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 202 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MONITORINFOEX mallocStack() {
/* 209 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static MONITORINFOEX callocStack() {
/* 214 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MONITORINFOEX mallocStack(MemoryStack stack) {
/* 223 */     return (MONITORINFOEX)wrap(MONITORINFOEX.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MONITORINFOEX callocStack(MemoryStack stack) {
/* 232 */     return (MONITORINFOEX)wrap(MONITORINFOEX.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 241 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 250 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 260 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 270 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ncbSize(long struct) {
/* 276 */     return UNSAFE.getInt(null, struct + CBSIZE);
/*     */   } public static RECT nrcMonitor(long struct) {
/* 278 */     return RECT.create(struct + RCMONITOR);
/*     */   } public static RECT nrcWork(long struct) {
/* 280 */     return RECT.create(struct + RCWORK);
/*     */   } public static int ndwFlags(long struct) {
/* 282 */     return UNSAFE.getInt(null, struct + DWFLAGS);
/*     */   } public static ByteBuffer nszDevice(long struct) {
/* 284 */     return MemoryUtil.memByteBuffer(struct + SZDEVICE, 64);
/*     */   } public static String nszDeviceString(long struct) {
/* 286 */     return MemoryUtil.memUTF16(struct + SZDEVICE);
/*     */   }
/*     */   public static void ncbSize(long struct, int value) {
/* 289 */     UNSAFE.putInt(null, struct + CBSIZE, value);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<MONITORINFOEX, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 296 */     private static final MONITORINFOEX ELEMENT_FACTORY = MONITORINFOEX.create(-1L);
/*     */ 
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
/* 308 */       super(container, container.remaining() / MONITORINFOEX.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 312 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 316 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 321 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected MONITORINFOEX getElementFactory() {
/* 326 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("DWORD")
/*     */     public int cbSize() {
/* 331 */       return MONITORINFOEX.ncbSize(address());
/*     */     } public RECT rcMonitor() {
/* 333 */       return MONITORINFOEX.nrcMonitor(address());
/*     */     } public RECT rcWork() {
/* 335 */       return MONITORINFOEX.nrcWork(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dwFlags() {
/* 338 */       return MONITORINFOEX.ndwFlags(address());
/*     */     } @NativeType("TCHAR[32]")
/*     */     public ByteBuffer szDevice() {
/* 341 */       return MONITORINFOEX.nszDevice(address());
/*     */     } @NativeType("TCHAR[32]")
/*     */     public String szDeviceString() {
/* 344 */       return MONITORINFOEX.nszDeviceString(address());
/*     */     }
/*     */     public Buffer cbSize(@NativeType("DWORD") int value) {
/* 347 */       MONITORINFOEX.ncbSize(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\MONITORINFOEX.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */