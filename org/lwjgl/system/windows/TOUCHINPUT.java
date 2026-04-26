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
/*     */ public class TOUCHINPUT
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int X;
/*     */   public static final int Y;
/*     */   public static final int HSOURCE;
/*     */   public static final int DWID;
/*     */   public static final int DWFLAGS;
/*     */   public static final int DWMASK;
/*     */   public static final int DWTIME;
/*     */   public static final int DWEXTRAINFO;
/*     */   public static final int CXCONTACT;
/*     */   public static final int CYCONTACT;
/*     */   
/*     */   static {
/*  88 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  89 */           __member(4), 
/*  90 */           __member(4), 
/*  91 */           __member(POINTER_SIZE), 
/*  92 */           __member(4), 
/*  93 */           __member(4), 
/*  94 */           __member(4), 
/*  95 */           __member(4), 
/*  96 */           __member(POINTER_SIZE), 
/*  97 */           __member(4), 
/*  98 */           __member(4)
/*     */         });
/*     */     
/* 101 */     SIZEOF = layout.getSize();
/* 102 */     ALIGNOF = layout.getAlignment();
/*     */     
/* 104 */     X = layout.offsetof(0);
/* 105 */     Y = layout.offsetof(1);
/* 106 */     HSOURCE = layout.offsetof(2);
/* 107 */     DWID = layout.offsetof(3);
/* 108 */     DWFLAGS = layout.offsetof(4);
/* 109 */     DWMASK = layout.offsetof(5);
/* 110 */     DWTIME = layout.offsetof(6);
/* 111 */     DWEXTRAINFO = layout.offsetof(7);
/* 112 */     CXCONTACT = layout.offsetof(8);
/* 113 */     CYCONTACT = layout.offsetof(9);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TOUCHINPUT(ByteBuffer container) {
/* 123 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 127 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("LONG")
/*     */   public int x() {
/* 131 */     return nx(address());
/*     */   } @NativeType("LONG")
/*     */   public int y() {
/* 134 */     return ny(address());
/*     */   } @NativeType("HANDLE")
/*     */   public long hSource() {
/* 137 */     return nhSource(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dwID() {
/* 140 */     return ndwID(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dwFlags() {
/* 143 */     return ndwFlags(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dwMask() {
/* 146 */     return ndwMask(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dwTime() {
/* 149 */     return ndwTime(address());
/*     */   } @NativeType("ULONG_PTR")
/*     */   public long dwExtraInfo() {
/* 152 */     return ndwExtraInfo(address());
/*     */   } @NativeType("DWORD")
/*     */   public int cxContact() {
/* 155 */     return ncxContact(address());
/*     */   } @NativeType("DWORD")
/*     */   public int cyContact() {
/* 158 */     return ncyContact(address());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static TOUCHINPUT malloc() {
/* 164 */     return (TOUCHINPUT)wrap(TOUCHINPUT.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static TOUCHINPUT calloc() {
/* 169 */     return (TOUCHINPUT)wrap(TOUCHINPUT.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static TOUCHINPUT create() {
/* 174 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 175 */     return (TOUCHINPUT)wrap(TOUCHINPUT.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static TOUCHINPUT create(long address) {
/* 180 */     return (TOUCHINPUT)wrap(TOUCHINPUT.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static TOUCHINPUT createSafe(long address) {
/* 186 */     return (address == 0L) ? null : (TOUCHINPUT)wrap(TOUCHINPUT.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 195 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 204 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 213 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 214 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 224 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 230 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static TOUCHINPUT mallocStack() {
/* 237 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static TOUCHINPUT callocStack() {
/* 242 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static TOUCHINPUT mallocStack(MemoryStack stack) {
/* 251 */     return (TOUCHINPUT)wrap(TOUCHINPUT.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static TOUCHINPUT callocStack(MemoryStack stack) {
/* 260 */     return (TOUCHINPUT)wrap(TOUCHINPUT.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 269 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 278 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 288 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 298 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nx(long struct) {
/* 304 */     return UNSAFE.getInt(null, struct + X);
/*     */   } public static int ny(long struct) {
/* 306 */     return UNSAFE.getInt(null, struct + Y);
/*     */   } public static long nhSource(long struct) {
/* 308 */     return MemoryUtil.memGetAddress(struct + HSOURCE);
/*     */   } public static int ndwID(long struct) {
/* 310 */     return UNSAFE.getInt(null, struct + DWID);
/*     */   } public static int ndwFlags(long struct) {
/* 312 */     return UNSAFE.getInt(null, struct + DWFLAGS);
/*     */   } public static int ndwMask(long struct) {
/* 314 */     return UNSAFE.getInt(null, struct + DWMASK);
/*     */   } public static int ndwTime(long struct) {
/* 316 */     return UNSAFE.getInt(null, struct + DWTIME);
/*     */   } public static long ndwExtraInfo(long struct) {
/* 318 */     return MemoryUtil.memGetAddress(struct + DWEXTRAINFO);
/*     */   } public static int ncxContact(long struct) {
/* 320 */     return UNSAFE.getInt(null, struct + CXCONTACT);
/*     */   } public static int ncyContact(long struct) {
/* 322 */     return UNSAFE.getInt(null, struct + CYCONTACT);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<TOUCHINPUT, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 329 */     private static final TOUCHINPUT ELEMENT_FACTORY = TOUCHINPUT.create(-1L);
/*     */ 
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
/* 341 */       super(container, container.remaining() / TOUCHINPUT.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 345 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 349 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 354 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected TOUCHINPUT getElementFactory() {
/* 359 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("LONG")
/*     */     public int x() {
/* 364 */       return TOUCHINPUT.nx(address());
/*     */     } @NativeType("LONG")
/*     */     public int y() {
/* 367 */       return TOUCHINPUT.ny(address());
/*     */     } @NativeType("HANDLE")
/*     */     public long hSource() {
/* 370 */       return TOUCHINPUT.nhSource(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dwID() {
/* 373 */       return TOUCHINPUT.ndwID(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dwFlags() {
/* 376 */       return TOUCHINPUT.ndwFlags(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dwMask() {
/* 379 */       return TOUCHINPUT.ndwMask(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dwTime() {
/* 382 */       return TOUCHINPUT.ndwTime(address());
/*     */     } @NativeType("ULONG_PTR")
/*     */     public long dwExtraInfo() {
/* 385 */       return TOUCHINPUT.ndwExtraInfo(address());
/*     */     } @NativeType("DWORD")
/*     */     public int cxContact() {
/* 388 */       return TOUCHINPUT.ncxContact(address());
/*     */     } @NativeType("DWORD")
/*     */     public int cyContact() {
/* 391 */       return TOUCHINPUT.ncyContact(address());
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\TOUCHINPUT.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */