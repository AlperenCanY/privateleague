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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PIXELFORMATDESCRIPTOR
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int NSIZE;
/*     */   public static final int NVERSION;
/*     */   public static final int DWFLAGS;
/*     */   public static final int IPIXELTYPE;
/*     */   public static final int CCOLORBITS;
/*     */   public static final int CREDBITS;
/*     */   public static final int CREDSHIFT;
/*     */   public static final int CGREENBITS;
/*     */   public static final int CGREENSHIFT;
/*     */   public static final int CBLUEBITS;
/*     */   public static final int CBLUESHIFT;
/*     */   public static final int CALPHABITS;
/*     */   public static final int CALPHASHIFT;
/*     */   public static final int CACCUMBITS;
/*     */   public static final int CACCUMREDBITS;
/*     */   public static final int CACCUMGREENBITS;
/*     */   public static final int CACCUMBLUEBITS;
/*     */   public static final int CACCUMALPHABITS;
/*     */   public static final int CDEPTHBITS;
/*     */   public static final int CSTENCILBITS;
/*     */   public static final int CAUXBUFFERS;
/*     */   public static final int ILAYERTYPE;
/*     */   public static final int BRESERVED;
/*     */   public static final int DWLAYERMASK;
/*     */   public static final int DWVISIBLEMASK;
/*     */   public static final int DWDAMAGEMASK;
/*     */   
/*     */   static {
/* 128 */     Struct.Layout layout = __struct(new Struct.Member[] { 
/* 129 */           __member(2), 
/* 130 */           __member(2), 
/* 131 */           __member(4), 
/* 132 */           __member(1), 
/* 133 */           __member(1), 
/* 134 */           __member(1), 
/* 135 */           __member(1), 
/* 136 */           __member(1), 
/* 137 */           __member(1), 
/* 138 */           __member(1), 
/* 139 */           __member(1), 
/* 140 */           __member(1), 
/* 141 */           __member(1), 
/* 142 */           __member(1), 
/* 143 */           __member(1), 
/* 144 */           __member(1), 
/* 145 */           __member(1), 
/* 146 */           __member(1), 
/* 147 */           __member(1), 
/* 148 */           __member(1), 
/* 149 */           __member(1), 
/* 150 */           __member(1), 
/* 151 */           __member(1), 
/* 152 */           __member(4), 
/* 153 */           __member(4), 
/* 154 */           __member(4) });
/*     */ 
/*     */     
/* 157 */     SIZEOF = layout.getSize();
/* 158 */     ALIGNOF = layout.getAlignment();
/*     */     
/* 160 */     NSIZE = layout.offsetof(0);
/* 161 */     NVERSION = layout.offsetof(1);
/* 162 */     DWFLAGS = layout.offsetof(2);
/* 163 */     IPIXELTYPE = layout.offsetof(3);
/* 164 */     CCOLORBITS = layout.offsetof(4);
/* 165 */     CREDBITS = layout.offsetof(5);
/* 166 */     CREDSHIFT = layout.offsetof(6);
/* 167 */     CGREENBITS = layout.offsetof(7);
/* 168 */     CGREENSHIFT = layout.offsetof(8);
/* 169 */     CBLUEBITS = layout.offsetof(9);
/* 170 */     CBLUESHIFT = layout.offsetof(10);
/* 171 */     CALPHABITS = layout.offsetof(11);
/* 172 */     CALPHASHIFT = layout.offsetof(12);
/* 173 */     CACCUMBITS = layout.offsetof(13);
/* 174 */     CACCUMREDBITS = layout.offsetof(14);
/* 175 */     CACCUMGREENBITS = layout.offsetof(15);
/* 176 */     CACCUMBLUEBITS = layout.offsetof(16);
/* 177 */     CACCUMALPHABITS = layout.offsetof(17);
/* 178 */     CDEPTHBITS = layout.offsetof(18);
/* 179 */     CSTENCILBITS = layout.offsetof(19);
/* 180 */     CAUXBUFFERS = layout.offsetof(20);
/* 181 */     ILAYERTYPE = layout.offsetof(21);
/* 182 */     BRESERVED = layout.offsetof(22);
/* 183 */     DWLAYERMASK = layout.offsetof(23);
/* 184 */     DWVISIBLEMASK = layout.offsetof(24);
/* 185 */     DWDAMAGEMASK = layout.offsetof(25);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PIXELFORMATDESCRIPTOR(ByteBuffer container) {
/* 195 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 199 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("WORD")
/*     */   public short nSize() {
/* 203 */     return nnSize(address());
/*     */   } @NativeType("WORD")
/*     */   public short nVersion() {
/* 206 */     return nnVersion(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dwFlags() {
/* 209 */     return ndwFlags(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte iPixelType() {
/* 212 */     return niPixelType(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cColorBits() {
/* 215 */     return ncColorBits(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cRedBits() {
/* 218 */     return ncRedBits(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cRedShift() {
/* 221 */     return ncRedShift(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cGreenBits() {
/* 224 */     return ncGreenBits(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cGreenShift() {
/* 227 */     return ncGreenShift(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cBlueBits() {
/* 230 */     return ncBlueBits(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cBlueShift() {
/* 233 */     return ncBlueShift(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cAlphaBits() {
/* 236 */     return ncAlphaBits(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cAlphaShift() {
/* 239 */     return ncAlphaShift(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cAccumBits() {
/* 242 */     return ncAccumBits(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cAccumRedBits() {
/* 245 */     return ncAccumRedBits(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cAccumGreenBits() {
/* 248 */     return ncAccumGreenBits(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cAccumBlueBits() {
/* 251 */     return ncAccumBlueBits(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cAccumAlphaBits() {
/* 254 */     return ncAccumAlphaBits(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cDepthBits() {
/* 257 */     return ncDepthBits(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cStencilBits() {
/* 260 */     return ncStencilBits(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte cAuxBuffers() {
/* 263 */     return ncAuxBuffers(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte iLayerType() {
/* 266 */     return niLayerType(address());
/*     */   } @NativeType("BYTE")
/*     */   public byte bReserved() {
/* 269 */     return nbReserved(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dwLayerMask() {
/* 272 */     return ndwLayerMask(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dwVisibleMask() {
/* 275 */     return ndwVisibleMask(address());
/*     */   } @NativeType("DWORD")
/*     */   public int dwDamageMask() {
/* 278 */     return ndwDamageMask(address());
/*     */   }
/*     */   public PIXELFORMATDESCRIPTOR nSize(@NativeType("WORD") short value) {
/* 281 */     nnSize(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR nVersion(@NativeType("WORD") short value) {
/* 283 */     nnVersion(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR dwFlags(@NativeType("DWORD") int value) {
/* 285 */     ndwFlags(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR iPixelType(@NativeType("BYTE") byte value) {
/* 287 */     niPixelType(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cColorBits(@NativeType("BYTE") byte value) {
/* 289 */     ncColorBits(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cRedBits(@NativeType("BYTE") byte value) {
/* 291 */     ncRedBits(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cRedShift(@NativeType("BYTE") byte value) {
/* 293 */     ncRedShift(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cGreenBits(@NativeType("BYTE") byte value) {
/* 295 */     ncGreenBits(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cGreenShift(@NativeType("BYTE") byte value) {
/* 297 */     ncGreenShift(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cBlueBits(@NativeType("BYTE") byte value) {
/* 299 */     ncBlueBits(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cBlueShift(@NativeType("BYTE") byte value) {
/* 301 */     ncBlueShift(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cAlphaBits(@NativeType("BYTE") byte value) {
/* 303 */     ncAlphaBits(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cAlphaShift(@NativeType("BYTE") byte value) {
/* 305 */     ncAlphaShift(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cAccumBits(@NativeType("BYTE") byte value) {
/* 307 */     ncAccumBits(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cAccumRedBits(@NativeType("BYTE") byte value) {
/* 309 */     ncAccumRedBits(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cAccumGreenBits(@NativeType("BYTE") byte value) {
/* 311 */     ncAccumGreenBits(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cAccumBlueBits(@NativeType("BYTE") byte value) {
/* 313 */     ncAccumBlueBits(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cAccumAlphaBits(@NativeType("BYTE") byte value) {
/* 315 */     ncAccumAlphaBits(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cDepthBits(@NativeType("BYTE") byte value) {
/* 317 */     ncDepthBits(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cStencilBits(@NativeType("BYTE") byte value) {
/* 319 */     ncStencilBits(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR cAuxBuffers(@NativeType("BYTE") byte value) {
/* 321 */     ncAuxBuffers(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR iLayerType(@NativeType("BYTE") byte value) {
/* 323 */     niLayerType(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR bReserved(@NativeType("BYTE") byte value) {
/* 325 */     nbReserved(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR dwLayerMask(@NativeType("DWORD") int value) {
/* 327 */     ndwLayerMask(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR dwVisibleMask(@NativeType("DWORD") int value) {
/* 329 */     ndwVisibleMask(address(), value); return this;
/*     */   } public PIXELFORMATDESCRIPTOR dwDamageMask(@NativeType("DWORD") int value) {
/* 331 */     ndwDamageMask(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PIXELFORMATDESCRIPTOR set(short nSize, short nVersion, int dwFlags, byte iPixelType, byte cColorBits, byte cRedBits, byte cRedShift, byte cGreenBits, byte cGreenShift, byte cBlueBits, byte cBlueShift, byte cAlphaBits, byte cAlphaShift, byte cAccumBits, byte cAccumRedBits, byte cAccumGreenBits, byte cAccumBlueBits, byte cAccumAlphaBits, byte cDepthBits, byte cStencilBits, byte cAuxBuffers, byte iLayerType, byte bReserved, int dwLayerMask, int dwVisibleMask, int dwDamageMask) {
/* 362 */     nSize(nSize);
/* 363 */     nVersion(nVersion);
/* 364 */     dwFlags(dwFlags);
/* 365 */     iPixelType(iPixelType);
/* 366 */     cColorBits(cColorBits);
/* 367 */     cRedBits(cRedBits);
/* 368 */     cRedShift(cRedShift);
/* 369 */     cGreenBits(cGreenBits);
/* 370 */     cGreenShift(cGreenShift);
/* 371 */     cBlueBits(cBlueBits);
/* 372 */     cBlueShift(cBlueShift);
/* 373 */     cAlphaBits(cAlphaBits);
/* 374 */     cAlphaShift(cAlphaShift);
/* 375 */     cAccumBits(cAccumBits);
/* 376 */     cAccumRedBits(cAccumRedBits);
/* 377 */     cAccumGreenBits(cAccumGreenBits);
/* 378 */     cAccumBlueBits(cAccumBlueBits);
/* 379 */     cAccumAlphaBits(cAccumAlphaBits);
/* 380 */     cDepthBits(cDepthBits);
/* 381 */     cStencilBits(cStencilBits);
/* 382 */     cAuxBuffers(cAuxBuffers);
/* 383 */     iLayerType(iLayerType);
/* 384 */     bReserved(bReserved);
/* 385 */     dwLayerMask(dwLayerMask);
/* 386 */     dwVisibleMask(dwVisibleMask);
/* 387 */     dwDamageMask(dwDamageMask);
/*     */     
/* 389 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PIXELFORMATDESCRIPTOR set(PIXELFORMATDESCRIPTOR src) {
/* 400 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 401 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PIXELFORMATDESCRIPTOR malloc() {
/* 408 */     return (PIXELFORMATDESCRIPTOR)wrap(PIXELFORMATDESCRIPTOR.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static PIXELFORMATDESCRIPTOR calloc() {
/* 413 */     return (PIXELFORMATDESCRIPTOR)wrap(PIXELFORMATDESCRIPTOR.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static PIXELFORMATDESCRIPTOR create() {
/* 418 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 419 */     return (PIXELFORMATDESCRIPTOR)wrap(PIXELFORMATDESCRIPTOR.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static PIXELFORMATDESCRIPTOR create(long address) {
/* 424 */     return (PIXELFORMATDESCRIPTOR)wrap(PIXELFORMATDESCRIPTOR.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static PIXELFORMATDESCRIPTOR createSafe(long address) {
/* 430 */     return (address == 0L) ? null : (PIXELFORMATDESCRIPTOR)wrap(PIXELFORMATDESCRIPTOR.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 439 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 448 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 457 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 458 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 468 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 474 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PIXELFORMATDESCRIPTOR mallocStack() {
/* 481 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static PIXELFORMATDESCRIPTOR callocStack() {
/* 486 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PIXELFORMATDESCRIPTOR mallocStack(MemoryStack stack) {
/* 495 */     return (PIXELFORMATDESCRIPTOR)wrap(PIXELFORMATDESCRIPTOR.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PIXELFORMATDESCRIPTOR callocStack(MemoryStack stack) {
/* 504 */     return (PIXELFORMATDESCRIPTOR)wrap(PIXELFORMATDESCRIPTOR.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 513 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 522 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 532 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 542 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static short nnSize(long struct) {
/* 548 */     return UNSAFE.getShort(null, struct + NSIZE);
/*     */   } public static short nnVersion(long struct) {
/* 550 */     return UNSAFE.getShort(null, struct + NVERSION);
/*     */   } public static int ndwFlags(long struct) {
/* 552 */     return UNSAFE.getInt(null, struct + DWFLAGS);
/*     */   } public static byte niPixelType(long struct) {
/* 554 */     return UNSAFE.getByte(null, struct + IPIXELTYPE);
/*     */   } public static byte ncColorBits(long struct) {
/* 556 */     return UNSAFE.getByte(null, struct + CCOLORBITS);
/*     */   } public static byte ncRedBits(long struct) {
/* 558 */     return UNSAFE.getByte(null, struct + CREDBITS);
/*     */   } public static byte ncRedShift(long struct) {
/* 560 */     return UNSAFE.getByte(null, struct + CREDSHIFT);
/*     */   } public static byte ncGreenBits(long struct) {
/* 562 */     return UNSAFE.getByte(null, struct + CGREENBITS);
/*     */   } public static byte ncGreenShift(long struct) {
/* 564 */     return UNSAFE.getByte(null, struct + CGREENSHIFT);
/*     */   } public static byte ncBlueBits(long struct) {
/* 566 */     return UNSAFE.getByte(null, struct + CBLUEBITS);
/*     */   } public static byte ncBlueShift(long struct) {
/* 568 */     return UNSAFE.getByte(null, struct + CBLUESHIFT);
/*     */   } public static byte ncAlphaBits(long struct) {
/* 570 */     return UNSAFE.getByte(null, struct + CALPHABITS);
/*     */   } public static byte ncAlphaShift(long struct) {
/* 572 */     return UNSAFE.getByte(null, struct + CALPHASHIFT);
/*     */   } public static byte ncAccumBits(long struct) {
/* 574 */     return UNSAFE.getByte(null, struct + CACCUMBITS);
/*     */   } public static byte ncAccumRedBits(long struct) {
/* 576 */     return UNSAFE.getByte(null, struct + CACCUMREDBITS);
/*     */   } public static byte ncAccumGreenBits(long struct) {
/* 578 */     return UNSAFE.getByte(null, struct + CACCUMGREENBITS);
/*     */   } public static byte ncAccumBlueBits(long struct) {
/* 580 */     return UNSAFE.getByte(null, struct + CACCUMBLUEBITS);
/*     */   } public static byte ncAccumAlphaBits(long struct) {
/* 582 */     return UNSAFE.getByte(null, struct + CACCUMALPHABITS);
/*     */   } public static byte ncDepthBits(long struct) {
/* 584 */     return UNSAFE.getByte(null, struct + CDEPTHBITS);
/*     */   } public static byte ncStencilBits(long struct) {
/* 586 */     return UNSAFE.getByte(null, struct + CSTENCILBITS);
/*     */   } public static byte ncAuxBuffers(long struct) {
/* 588 */     return UNSAFE.getByte(null, struct + CAUXBUFFERS);
/*     */   } public static byte niLayerType(long struct) {
/* 590 */     return UNSAFE.getByte(null, struct + ILAYERTYPE);
/*     */   } public static byte nbReserved(long struct) {
/* 592 */     return UNSAFE.getByte(null, struct + BRESERVED);
/*     */   } public static int ndwLayerMask(long struct) {
/* 594 */     return UNSAFE.getInt(null, struct + DWLAYERMASK);
/*     */   } public static int ndwVisibleMask(long struct) {
/* 596 */     return UNSAFE.getInt(null, struct + DWVISIBLEMASK);
/*     */   } public static int ndwDamageMask(long struct) {
/* 598 */     return UNSAFE.getInt(null, struct + DWDAMAGEMASK);
/*     */   }
/*     */   public static void nnSize(long struct, short value) {
/* 601 */     UNSAFE.putShort(null, struct + NSIZE, value);
/*     */   } public static void nnVersion(long struct, short value) {
/* 603 */     UNSAFE.putShort(null, struct + NVERSION, value);
/*     */   } public static void ndwFlags(long struct, int value) {
/* 605 */     UNSAFE.putInt(null, struct + DWFLAGS, value);
/*     */   } public static void niPixelType(long struct, byte value) {
/* 607 */     UNSAFE.putByte(null, struct + IPIXELTYPE, value);
/*     */   } public static void ncColorBits(long struct, byte value) {
/* 609 */     UNSAFE.putByte(null, struct + CCOLORBITS, value);
/*     */   } public static void ncRedBits(long struct, byte value) {
/* 611 */     UNSAFE.putByte(null, struct + CREDBITS, value);
/*     */   } public static void ncRedShift(long struct, byte value) {
/* 613 */     UNSAFE.putByte(null, struct + CREDSHIFT, value);
/*     */   } public static void ncGreenBits(long struct, byte value) {
/* 615 */     UNSAFE.putByte(null, struct + CGREENBITS, value);
/*     */   } public static void ncGreenShift(long struct, byte value) {
/* 617 */     UNSAFE.putByte(null, struct + CGREENSHIFT, value);
/*     */   } public static void ncBlueBits(long struct, byte value) {
/* 619 */     UNSAFE.putByte(null, struct + CBLUEBITS, value);
/*     */   } public static void ncBlueShift(long struct, byte value) {
/* 621 */     UNSAFE.putByte(null, struct + CBLUESHIFT, value);
/*     */   } public static void ncAlphaBits(long struct, byte value) {
/* 623 */     UNSAFE.putByte(null, struct + CALPHABITS, value);
/*     */   } public static void ncAlphaShift(long struct, byte value) {
/* 625 */     UNSAFE.putByte(null, struct + CALPHASHIFT, value);
/*     */   } public static void ncAccumBits(long struct, byte value) {
/* 627 */     UNSAFE.putByte(null, struct + CACCUMBITS, value);
/*     */   } public static void ncAccumRedBits(long struct, byte value) {
/* 629 */     UNSAFE.putByte(null, struct + CACCUMREDBITS, value);
/*     */   } public static void ncAccumGreenBits(long struct, byte value) {
/* 631 */     UNSAFE.putByte(null, struct + CACCUMGREENBITS, value);
/*     */   } public static void ncAccumBlueBits(long struct, byte value) {
/* 633 */     UNSAFE.putByte(null, struct + CACCUMBLUEBITS, value);
/*     */   } public static void ncAccumAlphaBits(long struct, byte value) {
/* 635 */     UNSAFE.putByte(null, struct + CACCUMALPHABITS, value);
/*     */   } public static void ncDepthBits(long struct, byte value) {
/* 637 */     UNSAFE.putByte(null, struct + CDEPTHBITS, value);
/*     */   } public static void ncStencilBits(long struct, byte value) {
/* 639 */     UNSAFE.putByte(null, struct + CSTENCILBITS, value);
/*     */   } public static void ncAuxBuffers(long struct, byte value) {
/* 641 */     UNSAFE.putByte(null, struct + CAUXBUFFERS, value);
/*     */   } public static void niLayerType(long struct, byte value) {
/* 643 */     UNSAFE.putByte(null, struct + ILAYERTYPE, value);
/*     */   } public static void nbReserved(long struct, byte value) {
/* 645 */     UNSAFE.putByte(null, struct + BRESERVED, value);
/*     */   } public static void ndwLayerMask(long struct, int value) {
/* 647 */     UNSAFE.putInt(null, struct + DWLAYERMASK, value);
/*     */   } public static void ndwVisibleMask(long struct, int value) {
/* 649 */     UNSAFE.putInt(null, struct + DWVISIBLEMASK, value);
/*     */   } public static void ndwDamageMask(long struct, int value) {
/* 651 */     UNSAFE.putInt(null, struct + DWDAMAGEMASK, value);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<PIXELFORMATDESCRIPTOR, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 658 */     private static final PIXELFORMATDESCRIPTOR ELEMENT_FACTORY = PIXELFORMATDESCRIPTOR.create(-1L);
/*     */ 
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
/* 670 */       super(container, container.remaining() / PIXELFORMATDESCRIPTOR.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 674 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 678 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 683 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected PIXELFORMATDESCRIPTOR getElementFactory() {
/* 688 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("WORD")
/*     */     public short nSize() {
/* 693 */       return PIXELFORMATDESCRIPTOR.nnSize(address());
/*     */     } @NativeType("WORD")
/*     */     public short nVersion() {
/* 696 */       return PIXELFORMATDESCRIPTOR.nnVersion(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dwFlags() {
/* 699 */       return PIXELFORMATDESCRIPTOR.ndwFlags(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte iPixelType() {
/* 702 */       return PIXELFORMATDESCRIPTOR.niPixelType(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cColorBits() {
/* 705 */       return PIXELFORMATDESCRIPTOR.ncColorBits(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cRedBits() {
/* 708 */       return PIXELFORMATDESCRIPTOR.ncRedBits(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cRedShift() {
/* 711 */       return PIXELFORMATDESCRIPTOR.ncRedShift(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cGreenBits() {
/* 714 */       return PIXELFORMATDESCRIPTOR.ncGreenBits(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cGreenShift() {
/* 717 */       return PIXELFORMATDESCRIPTOR.ncGreenShift(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cBlueBits() {
/* 720 */       return PIXELFORMATDESCRIPTOR.ncBlueBits(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cBlueShift() {
/* 723 */       return PIXELFORMATDESCRIPTOR.ncBlueShift(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cAlphaBits() {
/* 726 */       return PIXELFORMATDESCRIPTOR.ncAlphaBits(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cAlphaShift() {
/* 729 */       return PIXELFORMATDESCRIPTOR.ncAlphaShift(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cAccumBits() {
/* 732 */       return PIXELFORMATDESCRIPTOR.ncAccumBits(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cAccumRedBits() {
/* 735 */       return PIXELFORMATDESCRIPTOR.ncAccumRedBits(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cAccumGreenBits() {
/* 738 */       return PIXELFORMATDESCRIPTOR.ncAccumGreenBits(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cAccumBlueBits() {
/* 741 */       return PIXELFORMATDESCRIPTOR.ncAccumBlueBits(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cAccumAlphaBits() {
/* 744 */       return PIXELFORMATDESCRIPTOR.ncAccumAlphaBits(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cDepthBits() {
/* 747 */       return PIXELFORMATDESCRIPTOR.ncDepthBits(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cStencilBits() {
/* 750 */       return PIXELFORMATDESCRIPTOR.ncStencilBits(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte cAuxBuffers() {
/* 753 */       return PIXELFORMATDESCRIPTOR.ncAuxBuffers(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte iLayerType() {
/* 756 */       return PIXELFORMATDESCRIPTOR.niLayerType(address());
/*     */     } @NativeType("BYTE")
/*     */     public byte bReserved() {
/* 759 */       return PIXELFORMATDESCRIPTOR.nbReserved(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dwLayerMask() {
/* 762 */       return PIXELFORMATDESCRIPTOR.ndwLayerMask(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dwVisibleMask() {
/* 765 */       return PIXELFORMATDESCRIPTOR.ndwVisibleMask(address());
/*     */     } @NativeType("DWORD")
/*     */     public int dwDamageMask() {
/* 768 */       return PIXELFORMATDESCRIPTOR.ndwDamageMask(address());
/*     */     }
/*     */     public Buffer nSize(@NativeType("WORD") short value) {
/* 771 */       PIXELFORMATDESCRIPTOR.nnSize(address(), value); return this;
/*     */     } public Buffer nVersion(@NativeType("WORD") short value) {
/* 773 */       PIXELFORMATDESCRIPTOR.nnVersion(address(), value); return this;
/*     */     } public Buffer dwFlags(@NativeType("DWORD") int value) {
/* 775 */       PIXELFORMATDESCRIPTOR.ndwFlags(address(), value); return this;
/*     */     } public Buffer iPixelType(@NativeType("BYTE") byte value) {
/* 777 */       PIXELFORMATDESCRIPTOR.niPixelType(address(), value); return this;
/*     */     } public Buffer cColorBits(@NativeType("BYTE") byte value) {
/* 779 */       PIXELFORMATDESCRIPTOR.ncColorBits(address(), value); return this;
/*     */     } public Buffer cRedBits(@NativeType("BYTE") byte value) {
/* 781 */       PIXELFORMATDESCRIPTOR.ncRedBits(address(), value); return this;
/*     */     } public Buffer cRedShift(@NativeType("BYTE") byte value) {
/* 783 */       PIXELFORMATDESCRIPTOR.ncRedShift(address(), value); return this;
/*     */     } public Buffer cGreenBits(@NativeType("BYTE") byte value) {
/* 785 */       PIXELFORMATDESCRIPTOR.ncGreenBits(address(), value); return this;
/*     */     } public Buffer cGreenShift(@NativeType("BYTE") byte value) {
/* 787 */       PIXELFORMATDESCRIPTOR.ncGreenShift(address(), value); return this;
/*     */     } public Buffer cBlueBits(@NativeType("BYTE") byte value) {
/* 789 */       PIXELFORMATDESCRIPTOR.ncBlueBits(address(), value); return this;
/*     */     } public Buffer cBlueShift(@NativeType("BYTE") byte value) {
/* 791 */       PIXELFORMATDESCRIPTOR.ncBlueShift(address(), value); return this;
/*     */     } public Buffer cAlphaBits(@NativeType("BYTE") byte value) {
/* 793 */       PIXELFORMATDESCRIPTOR.ncAlphaBits(address(), value); return this;
/*     */     } public Buffer cAlphaShift(@NativeType("BYTE") byte value) {
/* 795 */       PIXELFORMATDESCRIPTOR.ncAlphaShift(address(), value); return this;
/*     */     } public Buffer cAccumBits(@NativeType("BYTE") byte value) {
/* 797 */       PIXELFORMATDESCRIPTOR.ncAccumBits(address(), value); return this;
/*     */     } public Buffer cAccumRedBits(@NativeType("BYTE") byte value) {
/* 799 */       PIXELFORMATDESCRIPTOR.ncAccumRedBits(address(), value); return this;
/*     */     } public Buffer cAccumGreenBits(@NativeType("BYTE") byte value) {
/* 801 */       PIXELFORMATDESCRIPTOR.ncAccumGreenBits(address(), value); return this;
/*     */     } public Buffer cAccumBlueBits(@NativeType("BYTE") byte value) {
/* 803 */       PIXELFORMATDESCRIPTOR.ncAccumBlueBits(address(), value); return this;
/*     */     } public Buffer cAccumAlphaBits(@NativeType("BYTE") byte value) {
/* 805 */       PIXELFORMATDESCRIPTOR.ncAccumAlphaBits(address(), value); return this;
/*     */     } public Buffer cDepthBits(@NativeType("BYTE") byte value) {
/* 807 */       PIXELFORMATDESCRIPTOR.ncDepthBits(address(), value); return this;
/*     */     } public Buffer cStencilBits(@NativeType("BYTE") byte value) {
/* 809 */       PIXELFORMATDESCRIPTOR.ncStencilBits(address(), value); return this;
/*     */     } public Buffer cAuxBuffers(@NativeType("BYTE") byte value) {
/* 811 */       PIXELFORMATDESCRIPTOR.ncAuxBuffers(address(), value); return this;
/*     */     } public Buffer iLayerType(@NativeType("BYTE") byte value) {
/* 813 */       PIXELFORMATDESCRIPTOR.niLayerType(address(), value); return this;
/*     */     } public Buffer bReserved(@NativeType("BYTE") byte value) {
/* 815 */       PIXELFORMATDESCRIPTOR.nbReserved(address(), value); return this;
/*     */     } public Buffer dwLayerMask(@NativeType("DWORD") int value) {
/* 817 */       PIXELFORMATDESCRIPTOR.ndwLayerMask(address(), value); return this;
/*     */     } public Buffer dwVisibleMask(@NativeType("DWORD") int value) {
/* 819 */       PIXELFORMATDESCRIPTOR.ndwVisibleMask(address(), value); return this;
/*     */     } public Buffer dwDamageMask(@NativeType("DWORD") int value) {
/* 821 */       PIXELFORMATDESCRIPTOR.ndwDamageMask(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\PIXELFORMATDESCRIPTOR.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */