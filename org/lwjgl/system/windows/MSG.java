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
/*     */ public class MSG
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int HWND;
/*     */   public static final int MESSAGE;
/*     */   public static final int WPARAM;
/*     */   public static final int LPARAM;
/*     */   public static final int TIME;
/*     */   public static final int PT;
/*     */   
/*     */   static {
/*  62 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  63 */           __member(POINTER_SIZE), 
/*  64 */           __member(4), 
/*  65 */           __member(POINTER_SIZE), 
/*  66 */           __member(POINTER_SIZE), 
/*  67 */           __member(4), 
/*  68 */           __member(POINT.SIZEOF, POINT.ALIGNOF)
/*     */         });
/*     */     
/*  71 */     SIZEOF = layout.getSize();
/*  72 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  74 */     HWND = layout.offsetof(0);
/*  75 */     MESSAGE = layout.offsetof(1);
/*  76 */     WPARAM = layout.offsetof(2);
/*  77 */     LPARAM = layout.offsetof(3);
/*  78 */     TIME = layout.offsetof(4);
/*  79 */     PT = layout.offsetof(5);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MSG(ByteBuffer container) {
/*  89 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  93 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("HWND")
/*     */   public long hwnd() {
/*  97 */     return nhwnd(address());
/*     */   } @NativeType("UINT")
/*     */   public int message() {
/* 100 */     return nmessage(address());
/*     */   } @NativeType("WPARAM")
/*     */   public long wParam() {
/* 103 */     return nwParam(address());
/*     */   } @NativeType("LPARAM")
/*     */   public long lParam() {
/* 106 */     return nlParam(address());
/*     */   } @NativeType("DWORD")
/*     */   public int time() {
/* 109 */     return ntime(address());
/*     */   } public POINT pt() {
/* 111 */     return npt(address());
/*     */   }
/*     */   public MSG hwnd(@NativeType("HWND") long value) {
/* 114 */     nhwnd(address(), value); return this;
/*     */   } public MSG message(@NativeType("UINT") int value) {
/* 116 */     nmessage(address(), value); return this;
/*     */   } public MSG wParam(@NativeType("WPARAM") long value) {
/* 118 */     nwParam(address(), value); return this;
/*     */   } public MSG lParam(@NativeType("LPARAM") long value) {
/* 120 */     nlParam(address(), value); return this;
/*     */   } public MSG time(@NativeType("DWORD") int value) {
/* 122 */     ntime(address(), value); return this;
/*     */   } public MSG pt(POINT value) {
/* 124 */     npt(address(), value); return this;
/*     */   } public MSG pt(Consumer<POINT> consumer) {
/* 126 */     consumer.accept(pt()); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MSG set(long hwnd, int message, long wParam, long lParam, int time, POINT pt) {
/* 137 */     hwnd(hwnd);
/* 138 */     message(message);
/* 139 */     wParam(wParam);
/* 140 */     lParam(lParam);
/* 141 */     time(time);
/* 142 */     pt(pt);
/*     */     
/* 144 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MSG set(MSG src) {
/* 155 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 156 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MSG malloc() {
/* 163 */     return (MSG)wrap(MSG.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static MSG calloc() {
/* 168 */     return (MSG)wrap(MSG.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static MSG create() {
/* 173 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 174 */     return (MSG)wrap(MSG.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static MSG create(long address) {
/* 179 */     return (MSG)wrap(MSG.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static MSG createSafe(long address) {
/* 185 */     return (address == 0L) ? null : (MSG)wrap(MSG.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 194 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 203 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 212 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 213 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 223 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 229 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MSG mallocStack() {
/* 236 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static MSG callocStack() {
/* 241 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MSG mallocStack(MemoryStack stack) {
/* 250 */     return (MSG)wrap(MSG.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MSG callocStack(MemoryStack stack) {
/* 259 */     return (MSG)wrap(MSG.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 268 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 277 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 287 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 297 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nhwnd(long struct) {
/* 303 */     return MemoryUtil.memGetAddress(struct + HWND);
/*     */   } public static int nmessage(long struct) {
/* 305 */     return UNSAFE.getInt(null, struct + MESSAGE);
/*     */   } public static long nwParam(long struct) {
/* 307 */     return MemoryUtil.memGetAddress(struct + WPARAM);
/*     */   } public static long nlParam(long struct) {
/* 309 */     return MemoryUtil.memGetAddress(struct + LPARAM);
/*     */   } public static int ntime(long struct) {
/* 311 */     return UNSAFE.getInt(null, struct + TIME);
/*     */   } public static POINT npt(long struct) {
/* 313 */     return POINT.create(struct + PT);
/*     */   }
/*     */   public static void nhwnd(long struct, long value) {
/* 316 */     MemoryUtil.memPutAddress(struct + HWND, value);
/*     */   } public static void nmessage(long struct, int value) {
/* 318 */     UNSAFE.putInt(null, struct + MESSAGE, value);
/*     */   } public static void nwParam(long struct, long value) {
/* 320 */     MemoryUtil.memPutAddress(struct + WPARAM, value);
/*     */   } public static void nlParam(long struct, long value) {
/* 322 */     MemoryUtil.memPutAddress(struct + LPARAM, value);
/*     */   } public static void ntime(long struct, int value) {
/* 324 */     UNSAFE.putInt(null, struct + TIME, value);
/*     */   } public static void npt(long struct, POINT value) {
/* 326 */     MemoryUtil.memCopy(value.address(), struct + PT, POINT.SIZEOF);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<MSG, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 333 */     private static final MSG ELEMENT_FACTORY = MSG.create(-1L);
/*     */ 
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
/* 345 */       super(container, container.remaining() / MSG.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 349 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 353 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 358 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected MSG getElementFactory() {
/* 363 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("HWND")
/*     */     public long hwnd() {
/* 368 */       return MSG.nhwnd(address());
/*     */     } @NativeType("UINT")
/*     */     public int message() {
/* 371 */       return MSG.nmessage(address());
/*     */     } @NativeType("WPARAM")
/*     */     public long wParam() {
/* 374 */       return MSG.nwParam(address());
/*     */     } @NativeType("LPARAM")
/*     */     public long lParam() {
/* 377 */       return MSG.nlParam(address());
/*     */     } @NativeType("DWORD")
/*     */     public int time() {
/* 380 */       return MSG.ntime(address());
/*     */     } public POINT pt() {
/* 382 */       return MSG.npt(address());
/*     */     }
/*     */     public Buffer hwnd(@NativeType("HWND") long value) {
/* 385 */       MSG.nhwnd(address(), value); return this;
/*     */     } public Buffer message(@NativeType("UINT") int value) {
/* 387 */       MSG.nmessage(address(), value); return this;
/*     */     } public Buffer wParam(@NativeType("WPARAM") long value) {
/* 389 */       MSG.nwParam(address(), value); return this;
/*     */     } public Buffer lParam(@NativeType("LPARAM") long value) {
/* 391 */       MSG.nlParam(address(), value); return this;
/*     */     } public Buffer time(@NativeType("DWORD") int value) {
/* 393 */       MSG.ntime(address(), value); return this;
/*     */     } public Buffer pt(POINT value) {
/* 395 */       MSG.npt(address(), value); return this;
/*     */     } public Buffer pt(Consumer<POINT> consumer) {
/* 397 */       consumer.accept(pt()); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\MSG.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */