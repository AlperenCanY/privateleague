/*     */ package org.lwjgl.system.windows;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.system.Checks;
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
/*     */ public class WNDCLASSEX
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int CBSIZE;
/*     */   public static final int STYLE;
/*     */   public static final int LPFNWNDPROC;
/*     */   public static final int CBCLSEXTRA;
/*     */   public static final int CBWNDEXTRA;
/*     */   public static final int HINSTANCE;
/*     */   public static final int HICON;
/*     */   public static final int HCURSOR;
/*     */   public static final int HBRBACKGROUND;
/*     */   public static final int LPSZMENUNAME;
/*     */   public static final int LPSZCLASSNAME;
/*     */   public static final int HICONSM;
/*     */   
/*     */   static {
/*  89 */     Struct.Layout layout = __struct(new Struct.Member[] { 
/*  90 */           __member(4), 
/*  91 */           __member(4), 
/*  92 */           __member(POINTER_SIZE), 
/*  93 */           __member(4), 
/*  94 */           __member(4), 
/*  95 */           __member(POINTER_SIZE), 
/*  96 */           __member(POINTER_SIZE), 
/*  97 */           __member(POINTER_SIZE), 
/*  98 */           __member(POINTER_SIZE), 
/*  99 */           __member(POINTER_SIZE), 
/* 100 */           __member(POINTER_SIZE), 
/* 101 */           __member(POINTER_SIZE) });
/*     */ 
/*     */     
/* 104 */     SIZEOF = layout.getSize();
/* 105 */     ALIGNOF = layout.getAlignment();
/*     */     
/* 107 */     CBSIZE = layout.offsetof(0);
/* 108 */     STYLE = layout.offsetof(1);
/* 109 */     LPFNWNDPROC = layout.offsetof(2);
/* 110 */     CBCLSEXTRA = layout.offsetof(3);
/* 111 */     CBWNDEXTRA = layout.offsetof(4);
/* 112 */     HINSTANCE = layout.offsetof(5);
/* 113 */     HICON = layout.offsetof(6);
/* 114 */     HCURSOR = layout.offsetof(7);
/* 115 */     HBRBACKGROUND = layout.offsetof(8);
/* 116 */     LPSZMENUNAME = layout.offsetof(9);
/* 117 */     LPSZCLASSNAME = layout.offsetof(10);
/* 118 */     HICONSM = layout.offsetof(11);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public WNDCLASSEX(ByteBuffer container) {
/* 128 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/* 132 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("UINT")
/*     */   public int cbSize() {
/* 136 */     return ncbSize(address());
/*     */   } @NativeType("UINT")
/*     */   public int style() {
/* 139 */     return nstyle(address());
/*     */   } @NativeType("WNDPROC")
/*     */   public WindowProc lpfnWndProc() {
/* 142 */     return nlpfnWndProc(address());
/*     */   } public int cbClsExtra() {
/* 144 */     return ncbClsExtra(address());
/*     */   } public int cbWndExtra() {
/* 146 */     return ncbWndExtra(address());
/*     */   } @NativeType("HINSTANCE")
/*     */   public long hInstance() {
/* 149 */     return nhInstance(address());
/*     */   } @NativeType("HICON")
/*     */   public long hIcon() {
/* 152 */     return nhIcon(address());
/*     */   } @NativeType("HCURSOR")
/*     */   public long hCursor() {
/* 155 */     return nhCursor(address());
/*     */   } @NativeType("HBRUSH")
/*     */   public long hbrBackground() {
/* 158 */     return nhbrBackground(address());
/*     */   } @Nullable
/*     */   @NativeType("LPCTSTR")
/*     */   public ByteBuffer lpszMenuName() {
/* 162 */     return nlpszMenuName(address());
/*     */   } @Nullable
/*     */   @NativeType("LPCTSTR")
/*     */   public String lpszMenuNameString() {
/* 166 */     return nlpszMenuNameString(address());
/*     */   } @NativeType("LPCTSTR")
/*     */   public ByteBuffer lpszClassName() {
/* 169 */     return nlpszClassName(address());
/*     */   } @NativeType("LPCTSTR")
/*     */   public String lpszClassNameString() {
/* 172 */     return nlpszClassNameString(address());
/*     */   } @NativeType("HICON")
/*     */   public long hIconSm() {
/* 175 */     return nhIconSm(address());
/*     */   }
/*     */   public WNDCLASSEX cbSize(@NativeType("UINT") int value) {
/* 178 */     ncbSize(address(), value); return this;
/*     */   } public WNDCLASSEX style(@NativeType("UINT") int value) {
/* 180 */     nstyle(address(), value); return this;
/*     */   } public WNDCLASSEX lpfnWndProc(@NativeType("WNDPROC") WindowProcI value) {
/* 182 */     nlpfnWndProc(address(), value); return this;
/*     */   } public WNDCLASSEX cbClsExtra(int value) {
/* 184 */     ncbClsExtra(address(), value); return this;
/*     */   } public WNDCLASSEX cbWndExtra(int value) {
/* 186 */     ncbWndExtra(address(), value); return this;
/*     */   } public WNDCLASSEX hInstance(@NativeType("HINSTANCE") long value) {
/* 188 */     nhInstance(address(), value); return this;
/*     */   } public WNDCLASSEX hIcon(@NativeType("HICON") long value) {
/* 190 */     nhIcon(address(), value); return this;
/*     */   } public WNDCLASSEX hCursor(@NativeType("HCURSOR") long value) {
/* 192 */     nhCursor(address(), value); return this;
/*     */   } public WNDCLASSEX hbrBackground(@NativeType("HBRUSH") long value) {
/* 194 */     nhbrBackground(address(), value); return this;
/*     */   } public WNDCLASSEX lpszMenuName(@Nullable @NativeType("LPCTSTR") ByteBuffer value) {
/* 196 */     nlpszMenuName(address(), value); return this;
/*     */   } public WNDCLASSEX lpszClassName(@NativeType("LPCTSTR") ByteBuffer value) {
/* 198 */     nlpszClassName(address(), value); return this;
/*     */   } public WNDCLASSEX hIconSm(@NativeType("HICON") long value) {
/* 200 */     nhIconSm(address(), value); return this;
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
/*     */   public WNDCLASSEX set(int cbSize, int style, WindowProcI lpfnWndProc, int cbClsExtra, int cbWndExtra, long hInstance, long hIcon, long hCursor, long hbrBackground, @Nullable ByteBuffer lpszMenuName, ByteBuffer lpszClassName, long hIconSm) {
/* 217 */     cbSize(cbSize);
/* 218 */     style(style);
/* 219 */     lpfnWndProc(lpfnWndProc);
/* 220 */     cbClsExtra(cbClsExtra);
/* 221 */     cbWndExtra(cbWndExtra);
/* 222 */     hInstance(hInstance);
/* 223 */     hIcon(hIcon);
/* 224 */     hCursor(hCursor);
/* 225 */     hbrBackground(hbrBackground);
/* 226 */     lpszMenuName(lpszMenuName);
/* 227 */     lpszClassName(lpszClassName);
/* 228 */     hIconSm(hIconSm);
/*     */     
/* 230 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public WNDCLASSEX set(WNDCLASSEX src) {
/* 241 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 242 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static WNDCLASSEX malloc() {
/* 249 */     return (WNDCLASSEX)wrap(WNDCLASSEX.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static WNDCLASSEX calloc() {
/* 254 */     return (WNDCLASSEX)wrap(WNDCLASSEX.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static WNDCLASSEX create() {
/* 259 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 260 */     return (WNDCLASSEX)wrap(WNDCLASSEX.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static WNDCLASSEX create(long address) {
/* 265 */     return (WNDCLASSEX)wrap(WNDCLASSEX.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static WNDCLASSEX createSafe(long address) {
/* 271 */     return (address == 0L) ? null : (WNDCLASSEX)wrap(WNDCLASSEX.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 280 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 289 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 298 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 299 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 309 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 315 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static WNDCLASSEX mallocStack() {
/* 322 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static WNDCLASSEX callocStack() {
/* 327 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static WNDCLASSEX mallocStack(MemoryStack stack) {
/* 336 */     return (WNDCLASSEX)wrap(WNDCLASSEX.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static WNDCLASSEX callocStack(MemoryStack stack) {
/* 345 */     return (WNDCLASSEX)wrap(WNDCLASSEX.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 354 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 363 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 373 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 383 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ncbSize(long struct) {
/* 389 */     return UNSAFE.getInt(null, struct + CBSIZE);
/*     */   } public static int nstyle(long struct) {
/* 391 */     return UNSAFE.getInt(null, struct + STYLE);
/*     */   } public static WindowProc nlpfnWndProc(long struct) {
/* 393 */     return WindowProc.create(MemoryUtil.memGetAddress(struct + LPFNWNDPROC));
/*     */   } public static int ncbClsExtra(long struct) {
/* 395 */     return UNSAFE.getInt(null, struct + CBCLSEXTRA);
/*     */   } public static int ncbWndExtra(long struct) {
/* 397 */     return UNSAFE.getInt(null, struct + CBWNDEXTRA);
/*     */   } public static long nhInstance(long struct) {
/* 399 */     return MemoryUtil.memGetAddress(struct + HINSTANCE);
/*     */   } public static long nhIcon(long struct) {
/* 401 */     return MemoryUtil.memGetAddress(struct + HICON);
/*     */   } public static long nhCursor(long struct) {
/* 403 */     return MemoryUtil.memGetAddress(struct + HCURSOR);
/*     */   }
/* 405 */   public static long nhbrBackground(long struct) { return MemoryUtil.memGetAddress(struct + HBRBACKGROUND); }
/*     */   @Nullable
/* 407 */   public static ByteBuffer nlpszMenuName(long struct) { return MemoryUtil.memByteBufferNT2Safe(MemoryUtil.memGetAddress(struct + LPSZMENUNAME)); } @Nullable
/*     */   public static String nlpszMenuNameString(long struct) {
/* 409 */     return MemoryUtil.memUTF16Safe(MemoryUtil.memGetAddress(struct + LPSZMENUNAME));
/*     */   } public static ByteBuffer nlpszClassName(long struct) {
/* 411 */     return MemoryUtil.memByteBufferNT2(MemoryUtil.memGetAddress(struct + LPSZCLASSNAME));
/*     */   } public static String nlpszClassNameString(long struct) {
/* 413 */     return MemoryUtil.memUTF16(MemoryUtil.memGetAddress(struct + LPSZCLASSNAME));
/*     */   } public static long nhIconSm(long struct) {
/* 415 */     return MemoryUtil.memGetAddress(struct + HICONSM);
/*     */   }
/*     */   public static void ncbSize(long struct, int value) {
/* 418 */     UNSAFE.putInt(null, struct + CBSIZE, value);
/*     */   } public static void nstyle(long struct, int value) {
/* 420 */     UNSAFE.putInt(null, struct + STYLE, value);
/*     */   } public static void nlpfnWndProc(long struct, WindowProcI value) {
/* 422 */     MemoryUtil.memPutAddress(struct + LPFNWNDPROC, value.address());
/*     */   } public static void ncbClsExtra(long struct, int value) {
/* 424 */     UNSAFE.putInt(null, struct + CBCLSEXTRA, value);
/*     */   } public static void ncbWndExtra(long struct, int value) {
/* 426 */     UNSAFE.putInt(null, struct + CBWNDEXTRA, value);
/*     */   } public static void nhInstance(long struct, long value) {
/* 428 */     MemoryUtil.memPutAddress(struct + HINSTANCE, Checks.check(value));
/*     */   } public static void nhIcon(long struct, long value) {
/* 430 */     MemoryUtil.memPutAddress(struct + HICON, value);
/*     */   } public static void nhCursor(long struct, long value) {
/* 432 */     MemoryUtil.memPutAddress(struct + HCURSOR, value);
/*     */   } public static void nhbrBackground(long struct, long value) {
/* 434 */     MemoryUtil.memPutAddress(struct + HBRBACKGROUND, value);
/*     */   }
/*     */   public static void nlpszMenuName(long struct, @Nullable ByteBuffer value) {
/* 437 */     if (Checks.CHECKS) Checks.checkNT2Safe(value); 
/* 438 */     MemoryUtil.memPutAddress(struct + LPSZMENUNAME, MemoryUtil.memAddressSafe(value));
/*     */   }
/*     */   
/*     */   public static void nlpszClassName(long struct, ByteBuffer value) {
/* 442 */     if (Checks.CHECKS) Checks.checkNT2(value); 
/* 443 */     MemoryUtil.memPutAddress(struct + LPSZCLASSNAME, MemoryUtil.memAddress(value));
/*     */   }
/*     */   public static void nhIconSm(long struct, long value) {
/* 446 */     MemoryUtil.memPutAddress(struct + HICONSM, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 454 */     Checks.check(MemoryUtil.memGetAddress(struct + LPFNWNDPROC));
/* 455 */     Checks.check(MemoryUtil.memGetAddress(struct + HINSTANCE));
/* 456 */     Checks.check(MemoryUtil.memGetAddress(struct + LPSZCLASSNAME));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 466 */     for (int i = 0; i < count; i++) {
/* 467 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<WNDCLASSEX, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 476 */     private static final WNDCLASSEX ELEMENT_FACTORY = WNDCLASSEX.create(-1L);
/*     */ 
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
/* 488 */       super(container, container.remaining() / WNDCLASSEX.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 492 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 496 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 501 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected WNDCLASSEX getElementFactory() {
/* 506 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("UINT")
/*     */     public int cbSize() {
/* 511 */       return WNDCLASSEX.ncbSize(address());
/*     */     } @NativeType("UINT")
/*     */     public int style() {
/* 514 */       return WNDCLASSEX.nstyle(address());
/*     */     } @NativeType("WNDPROC")
/*     */     public WindowProc lpfnWndProc() {
/* 517 */       return WNDCLASSEX.nlpfnWndProc(address());
/*     */     } public int cbClsExtra() {
/* 519 */       return WNDCLASSEX.ncbClsExtra(address());
/*     */     } public int cbWndExtra() {
/* 521 */       return WNDCLASSEX.ncbWndExtra(address());
/*     */     } @NativeType("HINSTANCE")
/*     */     public long hInstance() {
/* 524 */       return WNDCLASSEX.nhInstance(address());
/*     */     } @NativeType("HICON")
/*     */     public long hIcon() {
/* 527 */       return WNDCLASSEX.nhIcon(address());
/*     */     } @NativeType("HCURSOR")
/*     */     public long hCursor() {
/* 530 */       return WNDCLASSEX.nhCursor(address());
/*     */     } @NativeType("HBRUSH")
/*     */     public long hbrBackground() {
/* 533 */       return WNDCLASSEX.nhbrBackground(address());
/*     */     } @Nullable
/*     */     @NativeType("LPCTSTR")
/*     */     public ByteBuffer lpszMenuName() {
/* 537 */       return WNDCLASSEX.nlpszMenuName(address());
/*     */     } @Nullable
/*     */     @NativeType("LPCTSTR")
/*     */     public String lpszMenuNameString() {
/* 541 */       return WNDCLASSEX.nlpszMenuNameString(address());
/*     */     } @NativeType("LPCTSTR")
/*     */     public ByteBuffer lpszClassName() {
/* 544 */       return WNDCLASSEX.nlpszClassName(address());
/*     */     } @NativeType("LPCTSTR")
/*     */     public String lpszClassNameString() {
/* 547 */       return WNDCLASSEX.nlpszClassNameString(address());
/*     */     } @NativeType("HICON")
/*     */     public long hIconSm() {
/* 550 */       return WNDCLASSEX.nhIconSm(address());
/*     */     }
/*     */     public Buffer cbSize(@NativeType("UINT") int value) {
/* 553 */       WNDCLASSEX.ncbSize(address(), value); return this;
/*     */     } public Buffer style(@NativeType("UINT") int value) {
/* 555 */       WNDCLASSEX.nstyle(address(), value); return this;
/*     */     } public Buffer lpfnWndProc(@NativeType("WNDPROC") WindowProcI value) {
/* 557 */       WNDCLASSEX.nlpfnWndProc(address(), value); return this;
/*     */     } public Buffer cbClsExtra(int value) {
/* 559 */       WNDCLASSEX.ncbClsExtra(address(), value); return this;
/*     */     } public Buffer cbWndExtra(int value) {
/* 561 */       WNDCLASSEX.ncbWndExtra(address(), value); return this;
/*     */     } public Buffer hInstance(@NativeType("HINSTANCE") long value) {
/* 563 */       WNDCLASSEX.nhInstance(address(), value); return this;
/*     */     } public Buffer hIcon(@NativeType("HICON") long value) {
/* 565 */       WNDCLASSEX.nhIcon(address(), value); return this;
/*     */     } public Buffer hCursor(@NativeType("HCURSOR") long value) {
/* 567 */       WNDCLASSEX.nhCursor(address(), value); return this;
/*     */     } public Buffer hbrBackground(@NativeType("HBRUSH") long value) {
/* 569 */       WNDCLASSEX.nhbrBackground(address(), value); return this;
/*     */     } public Buffer lpszMenuName(@Nullable @NativeType("LPCTSTR") ByteBuffer value) {
/* 571 */       WNDCLASSEX.nlpszMenuName(address(), value); return this;
/*     */     } public Buffer lpszClassName(@NativeType("LPCTSTR") ByteBuffer value) {
/* 573 */       WNDCLASSEX.nlpszClassName(address(), value); return this;
/*     */     } public Buffer hIconSm(@NativeType("HICON") long value) {
/* 575 */       WNDCLASSEX.nhIconSm(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\WNDCLASSEX.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */