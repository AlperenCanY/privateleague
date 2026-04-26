/*     */ package org.lwjgl.glfw;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.ShortBuffer;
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
/*     */ @NativeType("struct GLFWgammaramp")
/*     */ public class GLFWGammaRamp
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int RED;
/*     */   public static final int GREEN;
/*     */   public static final int BLUE;
/*     */   public static final int SIZE;
/*     */   
/*     */   static {
/*  60 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  61 */           __member(POINTER_SIZE), 
/*  62 */           __member(POINTER_SIZE), 
/*  63 */           __member(POINTER_SIZE), 
/*  64 */           __member(4)
/*     */         });
/*     */     
/*  67 */     SIZEOF = layout.getSize();
/*  68 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  70 */     RED = layout.offsetof(0);
/*  71 */     GREEN = layout.offsetof(1);
/*  72 */     BLUE = layout.offsetof(2);
/*  73 */     SIZE = layout.offsetof(3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GLFWGammaRamp(ByteBuffer container) {
/*  83 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  87 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("unsigned short *")
/*     */   public ShortBuffer red() {
/*  91 */     return nred(address());
/*     */   } @NativeType("unsigned short *")
/*     */   public ShortBuffer green() {
/*  94 */     return ngreen(address());
/*     */   } @NativeType("unsigned short *")
/*     */   public ShortBuffer blue() {
/*  97 */     return nblue(address());
/*     */   } @NativeType("unsigned int")
/*     */   public int size() {
/* 100 */     return nsize(address());
/*     */   }
/*     */   public GLFWGammaRamp red(@NativeType("unsigned short *") ShortBuffer value) {
/* 103 */     nred(address(), value); return this;
/*     */   } public GLFWGammaRamp green(@NativeType("unsigned short *") ShortBuffer value) {
/* 105 */     ngreen(address(), value); return this;
/*     */   } public GLFWGammaRamp blue(@NativeType("unsigned short *") ShortBuffer value) {
/* 107 */     nblue(address(), value); return this;
/*     */   } public GLFWGammaRamp size(@NativeType("unsigned int") int value) {
/* 109 */     nsize(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GLFWGammaRamp set(ShortBuffer red, ShortBuffer green, ShortBuffer blue, int size) {
/* 118 */     red(red);
/* 119 */     green(green);
/* 120 */     blue(blue);
/* 121 */     size(size);
/*     */     
/* 123 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GLFWGammaRamp set(GLFWGammaRamp src) {
/* 134 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 135 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWGammaRamp malloc() {
/* 142 */     return (GLFWGammaRamp)wrap(GLFWGammaRamp.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static GLFWGammaRamp calloc() {
/* 147 */     return (GLFWGammaRamp)wrap(GLFWGammaRamp.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static GLFWGammaRamp create() {
/* 152 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 153 */     return (GLFWGammaRamp)wrap(GLFWGammaRamp.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static GLFWGammaRamp create(long address) {
/* 158 */     return (GLFWGammaRamp)wrap(GLFWGammaRamp.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static GLFWGammaRamp createSafe(long address) {
/* 164 */     return (address == 0L) ? null : (GLFWGammaRamp)wrap(GLFWGammaRamp.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 173 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 182 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 191 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 192 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 202 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 208 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWGammaRamp mallocStack() {
/* 215 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static GLFWGammaRamp callocStack() {
/* 220 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWGammaRamp mallocStack(MemoryStack stack) {
/* 229 */     return (GLFWGammaRamp)wrap(GLFWGammaRamp.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWGammaRamp callocStack(MemoryStack stack) {
/* 238 */     return (GLFWGammaRamp)wrap(GLFWGammaRamp.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 247 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 256 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 266 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 276 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ShortBuffer nred(long struct) {
/* 282 */     return MemoryUtil.memShortBuffer(MemoryUtil.memGetAddress(struct + RED), nsize(struct));
/*     */   } public static ShortBuffer ngreen(long struct) {
/* 284 */     return MemoryUtil.memShortBuffer(MemoryUtil.memGetAddress(struct + GREEN), nsize(struct));
/*     */   } public static ShortBuffer nblue(long struct) {
/* 286 */     return MemoryUtil.memShortBuffer(MemoryUtil.memGetAddress(struct + BLUE), nsize(struct));
/*     */   } public static int nsize(long struct) {
/* 288 */     return UNSAFE.getInt(null, struct + SIZE);
/*     */   }
/*     */   public static void nred(long struct, ShortBuffer value) {
/* 291 */     MemoryUtil.memPutAddress(struct + RED, MemoryUtil.memAddress(value));
/*     */   } public static void ngreen(long struct, ShortBuffer value) {
/* 293 */     MemoryUtil.memPutAddress(struct + GREEN, MemoryUtil.memAddress(value));
/*     */   } public static void nblue(long struct, ShortBuffer value) {
/* 295 */     MemoryUtil.memPutAddress(struct + BLUE, MemoryUtil.memAddress(value));
/*     */   } public static void nsize(long struct, int value) {
/* 297 */     UNSAFE.putInt(null, struct + SIZE, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 305 */     Checks.check(MemoryUtil.memGetAddress(struct + RED));
/* 306 */     Checks.check(MemoryUtil.memGetAddress(struct + GREEN));
/* 307 */     Checks.check(MemoryUtil.memGetAddress(struct + BLUE));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 317 */     for (int i = 0; i < count; i++) {
/* 318 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<GLFWGammaRamp, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 327 */     private static final GLFWGammaRamp ELEMENT_FACTORY = GLFWGammaRamp.create(-1L);
/*     */ 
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
/* 339 */       super(container, container.remaining() / GLFWGammaRamp.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 343 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 347 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 352 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected GLFWGammaRamp getElementFactory() {
/* 357 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("unsigned short *")
/*     */     public ShortBuffer red() {
/* 362 */       return GLFWGammaRamp.nred(address());
/*     */     } @NativeType("unsigned short *")
/*     */     public ShortBuffer green() {
/* 365 */       return GLFWGammaRamp.ngreen(address());
/*     */     } @NativeType("unsigned short *")
/*     */     public ShortBuffer blue() {
/* 368 */       return GLFWGammaRamp.nblue(address());
/*     */     } @NativeType("unsigned int")
/*     */     public int size() {
/* 371 */       return GLFWGammaRamp.nsize(address());
/*     */     }
/*     */     public Buffer red(@NativeType("unsigned short *") ShortBuffer value) {
/* 374 */       GLFWGammaRamp.nred(address(), value); return this;
/*     */     } public Buffer green(@NativeType("unsigned short *") ShortBuffer value) {
/* 376 */       GLFWGammaRamp.ngreen(address(), value); return this;
/*     */     } public Buffer blue(@NativeType("unsigned short *") ShortBuffer value) {
/* 378 */       GLFWGammaRamp.nblue(address(), value); return this;
/*     */     } public Buffer size(@NativeType("unsigned int") int value) {
/* 380 */       GLFWGammaRamp.nsize(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWGammaRamp.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */