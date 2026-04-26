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
/*     */ public class HARDWAREINPUT
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int UMSG;
/*     */   public static final int WPARAML;
/*     */   public static final int WPARAMH;
/*     */   
/*     */   static {
/*  53 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  54 */           __member(4), 
/*  55 */           __member(2), 
/*  56 */           __member(2)
/*     */         });
/*     */     
/*  59 */     SIZEOF = layout.getSize();
/*  60 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  62 */     UMSG = layout.offsetof(0);
/*  63 */     WPARAML = layout.offsetof(1);
/*  64 */     WPARAMH = layout.offsetof(2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HARDWAREINPUT(ByteBuffer container) {
/*  74 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  78 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("DWORD")
/*     */   public int uMsg() {
/*  82 */     return nuMsg(address());
/*     */   } @NativeType("WORD")
/*     */   public short wParamL() {
/*  85 */     return nwParamL(address());
/*     */   } @NativeType("WORD")
/*     */   public short wParamH() {
/*  88 */     return nwParamH(address());
/*     */   }
/*     */   public HARDWAREINPUT uMsg(@NativeType("DWORD") int value) {
/*  91 */     nuMsg(address(), value); return this;
/*     */   } public HARDWAREINPUT wParamL(@NativeType("WORD") short value) {
/*  93 */     nwParamL(address(), value); return this;
/*     */   } public HARDWAREINPUT wParamH(@NativeType("WORD") short value) {
/*  95 */     nwParamH(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HARDWAREINPUT set(int uMsg, short wParamL, short wParamH) {
/* 103 */     uMsg(uMsg);
/* 104 */     wParamL(wParamL);
/* 105 */     wParamH(wParamH);
/*     */     
/* 107 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HARDWAREINPUT set(HARDWAREINPUT src) {
/* 118 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 119 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static HARDWAREINPUT malloc() {
/* 126 */     return (HARDWAREINPUT)wrap(HARDWAREINPUT.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static HARDWAREINPUT calloc() {
/* 131 */     return (HARDWAREINPUT)wrap(HARDWAREINPUT.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static HARDWAREINPUT create() {
/* 136 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 137 */     return (HARDWAREINPUT)wrap(HARDWAREINPUT.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static HARDWAREINPUT create(long address) {
/* 142 */     return (HARDWAREINPUT)wrap(HARDWAREINPUT.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static HARDWAREINPUT createSafe(long address) {
/* 148 */     return (address == 0L) ? null : (HARDWAREINPUT)wrap(HARDWAREINPUT.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 157 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 166 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 175 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 176 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 186 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 192 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static HARDWAREINPUT mallocStack() {
/* 199 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static HARDWAREINPUT callocStack() {
/* 204 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static HARDWAREINPUT mallocStack(MemoryStack stack) {
/* 213 */     return (HARDWAREINPUT)wrap(HARDWAREINPUT.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static HARDWAREINPUT callocStack(MemoryStack stack) {
/* 222 */     return (HARDWAREINPUT)wrap(HARDWAREINPUT.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 231 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 240 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 250 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 260 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nuMsg(long struct) {
/* 266 */     return UNSAFE.getInt(null, struct + UMSG);
/*     */   } public static short nwParamL(long struct) {
/* 268 */     return UNSAFE.getShort(null, struct + WPARAML);
/*     */   } public static short nwParamH(long struct) {
/* 270 */     return UNSAFE.getShort(null, struct + WPARAMH);
/*     */   }
/*     */   public static void nuMsg(long struct, int value) {
/* 273 */     UNSAFE.putInt(null, struct + UMSG, value);
/*     */   } public static void nwParamL(long struct, short value) {
/* 275 */     UNSAFE.putShort(null, struct + WPARAML, value);
/*     */   } public static void nwParamH(long struct, short value) {
/* 277 */     UNSAFE.putShort(null, struct + WPARAMH, value);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<HARDWAREINPUT, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 284 */     private static final HARDWAREINPUT ELEMENT_FACTORY = HARDWAREINPUT.create(-1L);
/*     */ 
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
/* 296 */       super(container, container.remaining() / HARDWAREINPUT.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 300 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 304 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 309 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected HARDWAREINPUT getElementFactory() {
/* 314 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("DWORD")
/*     */     public int uMsg() {
/* 319 */       return HARDWAREINPUT.nuMsg(address());
/*     */     } @NativeType("WORD")
/*     */     public short wParamL() {
/* 322 */       return HARDWAREINPUT.nwParamL(address());
/*     */     } @NativeType("WORD")
/*     */     public short wParamH() {
/* 325 */       return HARDWAREINPUT.nwParamH(address());
/*     */     }
/*     */     public Buffer uMsg(@NativeType("DWORD") int value) {
/* 328 */       HARDWAREINPUT.nuMsg(address(), value); return this;
/*     */     } public Buffer wParamL(@NativeType("WORD") short value) {
/* 330 */       HARDWAREINPUT.nwParamL(address(), value); return this;
/*     */     } public Buffer wParamH(@NativeType("WORD") short value) {
/* 332 */       HARDWAREINPUT.nwParamH(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\HARDWAREINPUT.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */