/*     */ package org.lwjgl.system.jni;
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
/*     */ public class JNINativeMethod
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int NAME;
/*     */   public static final int SIGNATURE;
/*     */   public static final int FNPTR;
/*     */   
/*     */   static {
/*  44 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  45 */           __member(POINTER_SIZE), 
/*  46 */           __member(POINTER_SIZE), 
/*  47 */           __member(POINTER_SIZE)
/*     */         });
/*     */     
/*  50 */     SIZEOF = layout.getSize();
/*  51 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  53 */     NAME = layout.offsetof(0);
/*  54 */     SIGNATURE = layout.offsetof(1);
/*  55 */     FNPTR = layout.offsetof(2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JNINativeMethod(ByteBuffer container) {
/*  65 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  69 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("char *")
/*     */   public ByteBuffer name() {
/*  73 */     return nname(address());
/*     */   } @NativeType("char *")
/*     */   public String nameString() {
/*  76 */     return nnameString(address());
/*     */   } @NativeType("char *")
/*     */   public ByteBuffer signature() {
/*  79 */     return nsignature(address());
/*     */   } @NativeType("char *")
/*     */   public String signatureString() {
/*  82 */     return nsignatureString(address());
/*     */   } @NativeType("void *")
/*     */   public long fnPtr() {
/*  85 */     return nfnPtr(address());
/*     */   }
/*     */   public JNINativeMethod name(@NativeType("char *") ByteBuffer value) {
/*  88 */     nname(address(), value); return this;
/*     */   } public JNINativeMethod signature(@NativeType("char *") ByteBuffer value) {
/*  90 */     nsignature(address(), value); return this;
/*     */   } public JNINativeMethod fnPtr(@NativeType("void *") long value) {
/*  92 */     nfnPtr(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JNINativeMethod set(ByteBuffer name, ByteBuffer signature, long fnPtr) {
/* 100 */     name(name);
/* 101 */     signature(signature);
/* 102 */     fnPtr(fnPtr);
/*     */     
/* 104 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public JNINativeMethod set(JNINativeMethod src) {
/* 115 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 116 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static JNINativeMethod malloc() {
/* 123 */     return (JNINativeMethod)wrap(JNINativeMethod.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static JNINativeMethod calloc() {
/* 128 */     return (JNINativeMethod)wrap(JNINativeMethod.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static JNINativeMethod create() {
/* 133 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 134 */     return (JNINativeMethod)wrap(JNINativeMethod.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static JNINativeMethod create(long address) {
/* 139 */     return (JNINativeMethod)wrap(JNINativeMethod.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static JNINativeMethod createSafe(long address) {
/* 145 */     return (address == 0L) ? null : (JNINativeMethod)wrap(JNINativeMethod.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 154 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 163 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 172 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 173 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 183 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 189 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static JNINativeMethod mallocStack() {
/* 196 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static JNINativeMethod callocStack() {
/* 201 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static JNINativeMethod mallocStack(MemoryStack stack) {
/* 210 */     return (JNINativeMethod)wrap(JNINativeMethod.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static JNINativeMethod callocStack(MemoryStack stack) {
/* 219 */     return (JNINativeMethod)wrap(JNINativeMethod.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 228 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 237 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 247 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 257 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ByteBuffer nname(long struct) {
/* 263 */     return MemoryUtil.memByteBufferNT1(MemoryUtil.memGetAddress(struct + NAME));
/*     */   } public static String nnameString(long struct) {
/* 265 */     return MemoryUtil.memUTF8(MemoryUtil.memGetAddress(struct + NAME));
/*     */   } public static ByteBuffer nsignature(long struct) {
/* 267 */     return MemoryUtil.memByteBufferNT1(MemoryUtil.memGetAddress(struct + SIGNATURE));
/*     */   } public static String nsignatureString(long struct) {
/* 269 */     return MemoryUtil.memUTF8(MemoryUtil.memGetAddress(struct + SIGNATURE));
/*     */   } public static long nfnPtr(long struct) {
/* 271 */     return MemoryUtil.memGetAddress(struct + FNPTR);
/*     */   }
/*     */   
/*     */   public static void nname(long struct, ByteBuffer value) {
/* 275 */     if (Checks.CHECKS) Checks.checkNT1(value); 
/* 276 */     MemoryUtil.memPutAddress(struct + NAME, MemoryUtil.memAddress(value));
/*     */   }
/*     */   
/*     */   public static void nsignature(long struct, ByteBuffer value) {
/* 280 */     if (Checks.CHECKS) Checks.checkNT1(value); 
/* 281 */     MemoryUtil.memPutAddress(struct + SIGNATURE, MemoryUtil.memAddress(value));
/*     */   }
/*     */   public static void nfnPtr(long struct, long value) {
/* 284 */     MemoryUtil.memPutAddress(struct + FNPTR, Checks.check(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 292 */     Checks.check(MemoryUtil.memGetAddress(struct + NAME));
/* 293 */     Checks.check(MemoryUtil.memGetAddress(struct + SIGNATURE));
/* 294 */     Checks.check(MemoryUtil.memGetAddress(struct + FNPTR));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 304 */     for (int i = 0; i < count; i++) {
/* 305 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<JNINativeMethod, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 314 */     private static final JNINativeMethod ELEMENT_FACTORY = JNINativeMethod.create(-1L);
/*     */ 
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
/* 326 */       super(container, container.remaining() / JNINativeMethod.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 330 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 334 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 339 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected JNINativeMethod getElementFactory() {
/* 344 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("char *")
/*     */     public ByteBuffer name() {
/* 349 */       return JNINativeMethod.nname(address());
/*     */     } @NativeType("char *")
/*     */     public String nameString() {
/* 352 */       return JNINativeMethod.nnameString(address());
/*     */     } @NativeType("char *")
/*     */     public ByteBuffer signature() {
/* 355 */       return JNINativeMethod.nsignature(address());
/*     */     } @NativeType("char *")
/*     */     public String signatureString() {
/* 358 */       return JNINativeMethod.nsignatureString(address());
/*     */     } @NativeType("void *")
/*     */     public long fnPtr() {
/* 361 */       return JNINativeMethod.nfnPtr(address());
/*     */     }
/*     */     public Buffer name(@NativeType("char *") ByteBuffer value) {
/* 364 */       JNINativeMethod.nname(address(), value); return this;
/*     */     } public Buffer signature(@NativeType("char *") ByteBuffer value) {
/* 366 */       JNINativeMethod.nsignature(address(), value); return this;
/*     */     } public Buffer fnPtr(@NativeType("void *") long value) {
/* 368 */       JNINativeMethod.nfnPtr(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\jni\JNINativeMethod.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */