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
/*     */ public class WINDOWPLACEMENT
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int LENGTH;
/*     */   public static final int FLAGS;
/*     */   public static final int SHOWCMD;
/*     */   public static final int PTMINPOSITION;
/*     */   public static final int PTMAXPOSITION;
/*     */   public static final int RCNORMALPOSITION;
/*     */   
/*     */   static {
/*  64 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  65 */           __member(4), 
/*  66 */           __member(4), 
/*  67 */           __member(4), 
/*  68 */           __member(POINT.SIZEOF, POINT.ALIGNOF), 
/*  69 */           __member(POINT.SIZEOF, POINT.ALIGNOF), 
/*  70 */           __member(RECT.SIZEOF, RECT.ALIGNOF)
/*     */         });
/*     */     
/*  73 */     SIZEOF = layout.getSize();
/*  74 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  76 */     LENGTH = layout.offsetof(0);
/*  77 */     FLAGS = layout.offsetof(1);
/*  78 */     SHOWCMD = layout.offsetof(2);
/*  79 */     PTMINPOSITION = layout.offsetof(3);
/*  80 */     PTMAXPOSITION = layout.offsetof(4);
/*  81 */     RCNORMALPOSITION = layout.offsetof(5);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public WINDOWPLACEMENT(ByteBuffer container) {
/*  91 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  95 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("UINT")
/*     */   public int length() {
/*  99 */     return nlength(address());
/*     */   } @NativeType("UINT")
/*     */   public int flags() {
/* 102 */     return nflags(address());
/*     */   } @NativeType("UINT")
/*     */   public int showCmd() {
/* 105 */     return nshowCmd(address());
/*     */   } public POINT ptMinPosition() {
/* 107 */     return nptMinPosition(address());
/*     */   } public POINT ptMaxPosition() {
/* 109 */     return nptMaxPosition(address());
/*     */   } public RECT rcNormalPosition() {
/* 111 */     return nrcNormalPosition(address());
/*     */   }
/*     */   public WINDOWPLACEMENT length(@NativeType("UINT") int value) {
/* 114 */     nlength(address(), value); return this;
/*     */   } public WINDOWPLACEMENT flags(@NativeType("UINT") int value) {
/* 116 */     nflags(address(), value); return this;
/*     */   } public WINDOWPLACEMENT showCmd(@NativeType("UINT") int value) {
/* 118 */     nshowCmd(address(), value); return this;
/*     */   } public WINDOWPLACEMENT ptMinPosition(POINT value) {
/* 120 */     nptMinPosition(address(), value); return this;
/*     */   } public WINDOWPLACEMENT ptMinPosition(Consumer<POINT> consumer) {
/* 122 */     consumer.accept(ptMinPosition()); return this;
/*     */   } public WINDOWPLACEMENT ptMaxPosition(POINT value) {
/* 124 */     nptMaxPosition(address(), value); return this;
/*     */   } public WINDOWPLACEMENT ptMaxPosition(Consumer<POINT> consumer) {
/* 126 */     consumer.accept(ptMaxPosition()); return this;
/*     */   } public WINDOWPLACEMENT rcNormalPosition(RECT value) {
/* 128 */     nrcNormalPosition(address(), value); return this;
/*     */   } public WINDOWPLACEMENT rcNormalPosition(Consumer<RECT> consumer) {
/* 130 */     consumer.accept(rcNormalPosition()); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public WINDOWPLACEMENT set(int length, int flags, int showCmd, POINT ptMinPosition, POINT ptMaxPosition, RECT rcNormalPosition) {
/* 141 */     length(length);
/* 142 */     flags(flags);
/* 143 */     showCmd(showCmd);
/* 144 */     ptMinPosition(ptMinPosition);
/* 145 */     ptMaxPosition(ptMaxPosition);
/* 146 */     rcNormalPosition(rcNormalPosition);
/*     */     
/* 148 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public WINDOWPLACEMENT set(WINDOWPLACEMENT src) {
/* 159 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 160 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static WINDOWPLACEMENT malloc() {
/* 167 */     return (WINDOWPLACEMENT)wrap(WINDOWPLACEMENT.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static WINDOWPLACEMENT calloc() {
/* 172 */     return (WINDOWPLACEMENT)wrap(WINDOWPLACEMENT.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static WINDOWPLACEMENT create() {
/* 177 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 178 */     return (WINDOWPLACEMENT)wrap(WINDOWPLACEMENT.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static WINDOWPLACEMENT create(long address) {
/* 183 */     return (WINDOWPLACEMENT)wrap(WINDOWPLACEMENT.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static WINDOWPLACEMENT createSafe(long address) {
/* 189 */     return (address == 0L) ? null : (WINDOWPLACEMENT)wrap(WINDOWPLACEMENT.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 198 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 207 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 216 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 217 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 227 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 233 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static WINDOWPLACEMENT mallocStack() {
/* 240 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static WINDOWPLACEMENT callocStack() {
/* 245 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static WINDOWPLACEMENT mallocStack(MemoryStack stack) {
/* 254 */     return (WINDOWPLACEMENT)wrap(WINDOWPLACEMENT.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static WINDOWPLACEMENT callocStack(MemoryStack stack) {
/* 263 */     return (WINDOWPLACEMENT)wrap(WINDOWPLACEMENT.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 272 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 281 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 291 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 301 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nlength(long struct) {
/* 307 */     return UNSAFE.getInt(null, struct + LENGTH);
/*     */   } public static int nflags(long struct) {
/* 309 */     return UNSAFE.getInt(null, struct + FLAGS);
/*     */   } public static int nshowCmd(long struct) {
/* 311 */     return UNSAFE.getInt(null, struct + SHOWCMD);
/*     */   } public static POINT nptMinPosition(long struct) {
/* 313 */     return POINT.create(struct + PTMINPOSITION);
/*     */   } public static POINT nptMaxPosition(long struct) {
/* 315 */     return POINT.create(struct + PTMAXPOSITION);
/*     */   } public static RECT nrcNormalPosition(long struct) {
/* 317 */     return RECT.create(struct + RCNORMALPOSITION);
/*     */   }
/*     */   public static void nlength(long struct, int value) {
/* 320 */     UNSAFE.putInt(null, struct + LENGTH, value);
/*     */   } public static void nflags(long struct, int value) {
/* 322 */     UNSAFE.putInt(null, struct + FLAGS, value);
/*     */   } public static void nshowCmd(long struct, int value) {
/* 324 */     UNSAFE.putInt(null, struct + SHOWCMD, value);
/*     */   } public static void nptMinPosition(long struct, POINT value) {
/* 326 */     MemoryUtil.memCopy(value.address(), struct + PTMINPOSITION, POINT.SIZEOF);
/*     */   } public static void nptMaxPosition(long struct, POINT value) {
/* 328 */     MemoryUtil.memCopy(value.address(), struct + PTMAXPOSITION, POINT.SIZEOF);
/*     */   } public static void nrcNormalPosition(long struct, RECT value) {
/* 330 */     MemoryUtil.memCopy(value.address(), struct + RCNORMALPOSITION, RECT.SIZEOF);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<WINDOWPLACEMENT, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 337 */     private static final WINDOWPLACEMENT ELEMENT_FACTORY = WINDOWPLACEMENT.create(-1L);
/*     */ 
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
/* 349 */       super(container, container.remaining() / WINDOWPLACEMENT.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 353 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 357 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 362 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected WINDOWPLACEMENT getElementFactory() {
/* 367 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("UINT")
/*     */     public int length() {
/* 372 */       return WINDOWPLACEMENT.nlength(address());
/*     */     } @NativeType("UINT")
/*     */     public int flags() {
/* 375 */       return WINDOWPLACEMENT.nflags(address());
/*     */     } @NativeType("UINT")
/*     */     public int showCmd() {
/* 378 */       return WINDOWPLACEMENT.nshowCmd(address());
/*     */     } public POINT ptMinPosition() {
/* 380 */       return WINDOWPLACEMENT.nptMinPosition(address());
/*     */     } public POINT ptMaxPosition() {
/* 382 */       return WINDOWPLACEMENT.nptMaxPosition(address());
/*     */     } public RECT rcNormalPosition() {
/* 384 */       return WINDOWPLACEMENT.nrcNormalPosition(address());
/*     */     }
/*     */     public Buffer length(@NativeType("UINT") int value) {
/* 387 */       WINDOWPLACEMENT.nlength(address(), value); return this;
/*     */     } public Buffer flags(@NativeType("UINT") int value) {
/* 389 */       WINDOWPLACEMENT.nflags(address(), value); return this;
/*     */     } public Buffer showCmd(@NativeType("UINT") int value) {
/* 391 */       WINDOWPLACEMENT.nshowCmd(address(), value); return this;
/*     */     } public Buffer ptMinPosition(POINT value) {
/* 393 */       WINDOWPLACEMENT.nptMinPosition(address(), value); return this;
/*     */     } public Buffer ptMinPosition(Consumer<POINT> consumer) {
/* 395 */       consumer.accept(ptMinPosition()); return this;
/*     */     } public Buffer ptMaxPosition(POINT value) {
/* 397 */       WINDOWPLACEMENT.nptMaxPosition(address(), value); return this;
/*     */     } public Buffer ptMaxPosition(Consumer<POINT> consumer) {
/* 399 */       consumer.accept(ptMaxPosition()); return this;
/*     */     } public Buffer rcNormalPosition(RECT value) {
/* 401 */       WINDOWPLACEMENT.nrcNormalPosition(address(), value); return this;
/*     */     } public Buffer rcNormalPosition(Consumer<RECT> consumer) {
/* 403 */       consumer.accept(rcNormalPosition()); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\WINDOWPLACEMENT.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */