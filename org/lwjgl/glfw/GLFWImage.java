/*     */ package org.lwjgl.glfw;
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
/*     */ @NativeType("struct GLFWimage")
/*     */ public class GLFWImage
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int WIDTH;
/*     */   public static final int HEIGHT;
/*     */   public static final int PIXELS;
/*     */   
/*     */   static {
/*  59 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  60 */           __member(4), 
/*  61 */           __member(4), 
/*  62 */           __member(POINTER_SIZE)
/*     */         });
/*     */     
/*  65 */     SIZEOF = layout.getSize();
/*  66 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  68 */     WIDTH = layout.offsetof(0);
/*  69 */     HEIGHT = layout.offsetof(1);
/*  70 */     PIXELS = layout.offsetof(2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GLFWImage(ByteBuffer container) {
/*  80 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  84 */     return SIZEOF;
/*     */   }
/*     */   public int width() {
/*  87 */     return nwidth(address());
/*     */   } public int height() {
/*  89 */     return nheight(address());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("unsigned char *")
/*     */   public ByteBuffer pixels(int capacity) {
/*  96 */     return npixels(address(), capacity);
/*     */   }
/*     */   public GLFWImage width(int value) {
/*  99 */     nwidth(address(), value); return this;
/*     */   } public GLFWImage height(int value) {
/* 101 */     nheight(address(), value); return this;
/*     */   } public GLFWImage pixels(@NativeType("unsigned char *") ByteBuffer value) {
/* 103 */     npixels(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GLFWImage set(int width, int height, ByteBuffer pixels) {
/* 111 */     width(width);
/* 112 */     height(height);
/* 113 */     pixels(pixels);
/*     */     
/* 115 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GLFWImage set(GLFWImage src) {
/* 126 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 127 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWImage malloc() {
/* 134 */     return (GLFWImage)wrap(GLFWImage.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static GLFWImage calloc() {
/* 139 */     return (GLFWImage)wrap(GLFWImage.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static GLFWImage create() {
/* 144 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 145 */     return (GLFWImage)wrap(GLFWImage.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static GLFWImage create(long address) {
/* 150 */     return (GLFWImage)wrap(GLFWImage.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static GLFWImage createSafe(long address) {
/* 156 */     return (address == 0L) ? null : (GLFWImage)wrap(GLFWImage.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 165 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 174 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 183 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 184 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 194 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 200 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWImage mallocStack() {
/* 207 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static GLFWImage callocStack() {
/* 212 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWImage mallocStack(MemoryStack stack) {
/* 221 */     return (GLFWImage)wrap(GLFWImage.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWImage callocStack(MemoryStack stack) {
/* 230 */     return (GLFWImage)wrap(GLFWImage.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 239 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 248 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 258 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 268 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nwidth(long struct) {
/* 274 */     return UNSAFE.getInt(null, struct + WIDTH);
/*     */   } public static int nheight(long struct) {
/* 276 */     return UNSAFE.getInt(null, struct + HEIGHT);
/*     */   } public static ByteBuffer npixels(long struct, int capacity) {
/* 278 */     return MemoryUtil.memByteBuffer(MemoryUtil.memGetAddress(struct + PIXELS), capacity);
/*     */   }
/*     */   public static void nwidth(long struct, int value) {
/* 281 */     UNSAFE.putInt(null, struct + WIDTH, value);
/*     */   } public static void nheight(long struct, int value) {
/* 283 */     UNSAFE.putInt(null, struct + HEIGHT, value);
/*     */   } public static void npixels(long struct, ByteBuffer value) {
/* 285 */     MemoryUtil.memPutAddress(struct + PIXELS, MemoryUtil.memAddress(value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long struct) {
/* 293 */     Checks.check(MemoryUtil.memGetAddress(struct + PIXELS));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void validate(long array, int count) {
/* 303 */     for (int i = 0; i < count; i++) {
/* 304 */       validate(array + Integer.toUnsignedLong(i) * SIZEOF);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<GLFWImage, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 313 */     private static final GLFWImage ELEMENT_FACTORY = GLFWImage.create(-1L);
/*     */ 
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
/* 325 */       super(container, container.remaining() / GLFWImage.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 329 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 333 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 338 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected GLFWImage getElementFactory() {
/* 343 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     public int width() {
/* 347 */       return GLFWImage.nwidth(address());
/*     */     } public int height() {
/* 349 */       return GLFWImage.nheight(address());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     @NativeType("unsigned char *")
/*     */     public ByteBuffer pixels(int capacity) {
/* 356 */       return GLFWImage.npixels(address(), capacity);
/*     */     }
/*     */     public Buffer width(int value) {
/* 359 */       GLFWImage.nwidth(address(), value); return this;
/*     */     } public Buffer height(int value) {
/* 361 */       GLFWImage.nheight(address(), value); return this;
/*     */     } public Buffer pixels(@NativeType("unsigned char *") ByteBuffer value) {
/* 363 */       GLFWImage.npixels(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWImage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */