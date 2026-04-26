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
/*     */ public class SECURITY_ATTRIBUTES
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int NLENGTH;
/*     */   public static final int LPSECURITYDESCRIPTOR;
/*     */   public static final int BINHERITHANDLE;
/*     */   
/*     */   static {
/*  60 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  61 */           __member(4), 
/*  62 */           __member(POINTER_SIZE), 
/*  63 */           __member(4)
/*     */         });
/*     */     
/*  66 */     SIZEOF = layout.getSize();
/*  67 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  69 */     NLENGTH = layout.offsetof(0);
/*  70 */     LPSECURITYDESCRIPTOR = layout.offsetof(1);
/*  71 */     BINHERITHANDLE = layout.offsetof(2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SECURITY_ATTRIBUTES(ByteBuffer container) {
/*  81 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  85 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("DWORD")
/*     */   public int nLength() {
/*  89 */     return nnLength(address());
/*     */   } @NativeType("LPVOID")
/*     */   public long lpSecurityDescriptor() {
/*  92 */     return nlpSecurityDescriptor(address());
/*     */   } @NativeType("BOOL")
/*     */   public boolean bInheritHandle() {
/*  95 */     return (nbInheritHandle(address()) != 0);
/*     */   }
/*     */   public SECURITY_ATTRIBUTES nLength(@NativeType("DWORD") int value) {
/*  98 */     nnLength(address(), value); return this;
/*     */   } public SECURITY_ATTRIBUTES lpSecurityDescriptor(@NativeType("LPVOID") long value) {
/* 100 */     nlpSecurityDescriptor(address(), value); return this;
/*     */   } public SECURITY_ATTRIBUTES bInheritHandle(@NativeType("BOOL") boolean value) {
/* 102 */     nbInheritHandle(address(), value ? 1 : 0); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SECURITY_ATTRIBUTES set(int nLength, long lpSecurityDescriptor, boolean bInheritHandle) {
/* 110 */     nLength(nLength);
/* 111 */     lpSecurityDescriptor(lpSecurityDescriptor);
/* 112 */     bInheritHandle(bInheritHandle);
/*     */     
/* 114 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SECURITY_ATTRIBUTES set(SECURITY_ATTRIBUTES src) {
/* 125 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 126 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static SECURITY_ATTRIBUTES malloc() {
/* 133 */     return (SECURITY_ATTRIBUTES)wrap(SECURITY_ATTRIBUTES.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static SECURITY_ATTRIBUTES calloc() {
/* 138 */     return (SECURITY_ATTRIBUTES)wrap(SECURITY_ATTRIBUTES.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static SECURITY_ATTRIBUTES create() {
/* 143 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 144 */     return (SECURITY_ATTRIBUTES)wrap(SECURITY_ATTRIBUTES.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static SECURITY_ATTRIBUTES create(long address) {
/* 149 */     return (SECURITY_ATTRIBUTES)wrap(SECURITY_ATTRIBUTES.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static SECURITY_ATTRIBUTES createSafe(long address) {
/* 155 */     return (address == 0L) ? null : (SECURITY_ATTRIBUTES)wrap(SECURITY_ATTRIBUTES.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 164 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 173 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 182 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 183 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 193 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 199 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static SECURITY_ATTRIBUTES mallocStack() {
/* 206 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static SECURITY_ATTRIBUTES callocStack() {
/* 211 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static SECURITY_ATTRIBUTES mallocStack(MemoryStack stack) {
/* 220 */     return (SECURITY_ATTRIBUTES)wrap(SECURITY_ATTRIBUTES.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static SECURITY_ATTRIBUTES callocStack(MemoryStack stack) {
/* 229 */     return (SECURITY_ATTRIBUTES)wrap(SECURITY_ATTRIBUTES.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 238 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 247 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 257 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 267 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nnLength(long struct) {
/* 273 */     return UNSAFE.getInt(null, struct + NLENGTH);
/*     */   } public static long nlpSecurityDescriptor(long struct) {
/* 275 */     return MemoryUtil.memGetAddress(struct + LPSECURITYDESCRIPTOR);
/*     */   } public static int nbInheritHandle(long struct) {
/* 277 */     return UNSAFE.getInt(null, struct + BINHERITHANDLE);
/*     */   }
/*     */   public static void nnLength(long struct, int value) {
/* 280 */     UNSAFE.putInt(null, struct + NLENGTH, value);
/*     */   } public static void nlpSecurityDescriptor(long struct, long value) {
/* 282 */     MemoryUtil.memPutAddress(struct + LPSECURITYDESCRIPTOR, Checks.check(value));
/*     */   } public static void nbInheritHandle(long struct, int value) {
/* 284 */     UNSAFE.putInt(null, struct + BINHERITHANDLE, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 292 */     Checks.check(MemoryUtil.memGetAddress(struct + LPSECURITYDESCRIPTOR));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 302 */     for (int i = 0; i < count; i++) {
/* 303 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<SECURITY_ATTRIBUTES, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 312 */     private static final SECURITY_ATTRIBUTES ELEMENT_FACTORY = SECURITY_ATTRIBUTES.create(-1L);
/*     */ 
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
/* 324 */       super(container, container.remaining() / SECURITY_ATTRIBUTES.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 328 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 332 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 337 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected SECURITY_ATTRIBUTES getElementFactory() {
/* 342 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("DWORD")
/*     */     public int nLength() {
/* 347 */       return SECURITY_ATTRIBUTES.nnLength(address());
/*     */     } @NativeType("LPVOID")
/*     */     public long lpSecurityDescriptor() {
/* 350 */       return SECURITY_ATTRIBUTES.nlpSecurityDescriptor(address());
/*     */     } @NativeType("BOOL")
/*     */     public boolean bInheritHandle() {
/* 353 */       return (SECURITY_ATTRIBUTES.nbInheritHandle(address()) != 0);
/*     */     }
/*     */     public Buffer nLength(@NativeType("DWORD") int value) {
/* 356 */       SECURITY_ATTRIBUTES.nnLength(address(), value); return this;
/*     */     } public Buffer lpSecurityDescriptor(@NativeType("LPVOID") long value) {
/* 358 */       SECURITY_ATTRIBUTES.nlpSecurityDescriptor(address(), value); return this;
/*     */     } public Buffer bInheritHandle(@NativeType("BOOL") boolean value) {
/* 360 */       SECURITY_ATTRIBUTES.nbInheritHandle(address(), value ? 1 : 0); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\SECURITY_ATTRIBUTES.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */