/*     */ package org.lwjgl.system.windows;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.util.function.Consumer;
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
/*     */ public class INPUT
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int TYPE;
/*     */   public static final int DUMMYUNIONNAME;
/*     */   public static final int DUMMYUNIONNAME_MI;
/*     */   public static final int DUMMYUNIONNAME_KI;
/*     */   public static final int DUMMYUNIONNAME_HI;
/*     */   
/*     */   static {
/*  63 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  64 */           __member(4), 
/*  65 */           (Struct.Member)__union(new Struct.Member[] {
/*  66 */               __member(MOUSEINPUT.SIZEOF, MOUSEINPUT.ALIGNOF), 
/*  67 */               __member(KEYBDINPUT.SIZEOF, KEYBDINPUT.ALIGNOF), 
/*  68 */               __member(HARDWAREINPUT.SIZEOF, HARDWAREINPUT.ALIGNOF)
/*     */             })
/*     */         });
/*     */     
/*  72 */     SIZEOF = layout.getSize();
/*  73 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  75 */     TYPE = layout.offsetof(0);
/*  76 */     DUMMYUNIONNAME = layout.offsetof(1);
/*  77 */     DUMMYUNIONNAME_MI = layout.offsetof(2);
/*  78 */     DUMMYUNIONNAME_KI = layout.offsetof(3);
/*  79 */     DUMMYUNIONNAME_HI = layout.offsetof(4);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public INPUT(ByteBuffer container) {
/*  89 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  93 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("DWORD")
/*     */   public int type() {
/*  97 */     return ntype(address());
/*     */   } public MOUSEINPUT DUMMYUNIONNAME_mi() {
/*  99 */     return nDUMMYUNIONNAME_mi(address());
/*     */   } public KEYBDINPUT DUMMYUNIONNAME_ki() {
/* 101 */     return nDUMMYUNIONNAME_ki(address());
/*     */   } public HARDWAREINPUT DUMMYUNIONNAME_hi() {
/* 103 */     return nDUMMYUNIONNAME_hi(address());
/*     */   }
/*     */   public INPUT type(@NativeType("DWORD") int value) {
/* 106 */     ntype(address(), value); return this;
/*     */   } public INPUT DUMMYUNIONNAME_mi(MOUSEINPUT value) {
/* 108 */     nDUMMYUNIONNAME_mi(address(), value); return this;
/*     */   } public INPUT DUMMYUNIONNAME_mi(Consumer<MOUSEINPUT> consumer) {
/* 110 */     consumer.accept(DUMMYUNIONNAME_mi()); return this;
/*     */   } public INPUT DUMMYUNIONNAME_ki(KEYBDINPUT value) {
/* 112 */     nDUMMYUNIONNAME_ki(address(), value); return this;
/*     */   } public INPUT DUMMYUNIONNAME_ki(Consumer<KEYBDINPUT> consumer) {
/* 114 */     consumer.accept(DUMMYUNIONNAME_ki()); return this;
/*     */   } public INPUT DUMMYUNIONNAME_hi(HARDWAREINPUT value) {
/* 116 */     nDUMMYUNIONNAME_hi(address(), value); return this;
/*     */   } public INPUT DUMMYUNIONNAME_hi(Consumer<HARDWAREINPUT> consumer) {
/* 118 */     consumer.accept(DUMMYUNIONNAME_hi()); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public INPUT set(INPUT src) {
/* 128 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 129 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static INPUT malloc() {
/* 136 */     return (INPUT)wrap(INPUT.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static INPUT calloc() {
/* 141 */     return (INPUT)wrap(INPUT.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static INPUT create() {
/* 146 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 147 */     return (INPUT)wrap(INPUT.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static INPUT create(long address) {
/* 152 */     return (INPUT)wrap(INPUT.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static INPUT createSafe(long address) {
/* 158 */     return (address == 0L) ? null : (INPUT)wrap(INPUT.class, address);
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
/*     */   public static INPUT mallocStack() {
/* 209 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static INPUT callocStack() {
/* 214 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static INPUT mallocStack(MemoryStack stack) {
/* 223 */     return (INPUT)wrap(INPUT.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static INPUT callocStack(MemoryStack stack) {
/* 232 */     return (INPUT)wrap(INPUT.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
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
/*     */   public static int ntype(long struct) {
/* 276 */     return UNSAFE.getInt(null, struct + TYPE);
/*     */   } public static MOUSEINPUT nDUMMYUNIONNAME_mi(long struct) {
/* 278 */     return MOUSEINPUT.create(struct + DUMMYUNIONNAME_MI);
/*     */   } public static KEYBDINPUT nDUMMYUNIONNAME_ki(long struct) {
/* 280 */     return KEYBDINPUT.create(struct + DUMMYUNIONNAME_KI);
/*     */   } public static HARDWAREINPUT nDUMMYUNIONNAME_hi(long struct) {
/* 282 */     return HARDWAREINPUT.create(struct + DUMMYUNIONNAME_HI);
/*     */   }
/*     */   public static void ntype(long struct, int value) {
/* 285 */     UNSAFE.putInt(null, struct + TYPE, value);
/*     */   } public static void nDUMMYUNIONNAME_mi(long struct, MOUSEINPUT value) {
/* 287 */     MemoryUtil.memCopy(value.address(), struct + DUMMYUNIONNAME_MI, MOUSEINPUT.SIZEOF);
/*     */   } public static void nDUMMYUNIONNAME_ki(long struct, KEYBDINPUT value) {
/* 289 */     MemoryUtil.memCopy(value.address(), struct + DUMMYUNIONNAME_KI, KEYBDINPUT.SIZEOF);
/*     */   } public static void nDUMMYUNIONNAME_hi(long struct, HARDWAREINPUT value) {
/* 291 */     MemoryUtil.memCopy(value.address(), struct + DUMMYUNIONNAME_HI, HARDWAREINPUT.SIZEOF);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<INPUT, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 298 */     private static final INPUT ELEMENT_FACTORY = INPUT.create(-1L);
/*     */ 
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
/* 310 */       super(container, container.remaining() / INPUT.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 314 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 318 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 323 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected INPUT getElementFactory() {
/* 328 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("DWORD")
/*     */     public int type() {
/* 333 */       return INPUT.ntype(address());
/*     */     } public MOUSEINPUT DUMMYUNIONNAME_mi() {
/* 335 */       return INPUT.nDUMMYUNIONNAME_mi(address());
/*     */     } public KEYBDINPUT DUMMYUNIONNAME_ki() {
/* 337 */       return INPUT.nDUMMYUNIONNAME_ki(address());
/*     */     } public HARDWAREINPUT DUMMYUNIONNAME_hi() {
/* 339 */       return INPUT.nDUMMYUNIONNAME_hi(address());
/*     */     }
/*     */     public Buffer type(@NativeType("DWORD") int value) {
/* 342 */       INPUT.ntype(address(), value); return this;
/*     */     } public Buffer DUMMYUNIONNAME_mi(MOUSEINPUT value) {
/* 344 */       INPUT.nDUMMYUNIONNAME_mi(address(), value); return this;
/*     */     } public Buffer DUMMYUNIONNAME_mi(Consumer<MOUSEINPUT> consumer) {
/* 346 */       consumer.accept(DUMMYUNIONNAME_mi()); return this;
/*     */     } public Buffer DUMMYUNIONNAME_ki(KEYBDINPUT value) {
/* 348 */       INPUT.nDUMMYUNIONNAME_ki(address(), value); return this;
/*     */     } public Buffer DUMMYUNIONNAME_ki(Consumer<KEYBDINPUT> consumer) {
/* 350 */       consumer.accept(DUMMYUNIONNAME_ki()); return this;
/*     */     } public Buffer DUMMYUNIONNAME_hi(HARDWAREINPUT value) {
/* 352 */       INPUT.nDUMMYUNIONNAME_hi(address(), value); return this;
/*     */     } public Buffer DUMMYUNIONNAME_hi(Consumer<HARDWAREINPUT> consumer) {
/* 354 */       consumer.accept(DUMMYUNIONNAME_hi()); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\INPUT.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */