/*     */ package org.lwjgl.glfw;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.FloatBuffer;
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
/*     */ @NativeType("struct GLFWgamepadstate")
/*     */ public class GLFWGamepadState
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int BUTTONS;
/*     */   public static final int AXES;
/*     */   
/*     */   static {
/*  54 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  55 */           __array(1, 15), 
/*  56 */           __array(4, 6)
/*     */         });
/*     */     
/*  59 */     SIZEOF = layout.getSize();
/*  60 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  62 */     BUTTONS = layout.offsetof(0);
/*  63 */     AXES = layout.offsetof(1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GLFWGamepadState(ByteBuffer container) {
/*  73 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  77 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("unsigned char[15]")
/*     */   public ByteBuffer buttons() {
/*  81 */     return nbuttons(address());
/*     */   } @NativeType("unsigned char")
/*     */   public byte buttons(int index) {
/*  84 */     return nbuttons(address(), index);
/*     */   } @NativeType("float[6]")
/*     */   public FloatBuffer axes() {
/*  87 */     return naxes(address());
/*     */   } public float axes(int index) {
/*  89 */     return naxes(address(), index);
/*     */   }
/*     */   public GLFWGamepadState buttons(@NativeType("unsigned char[15]") ByteBuffer value) {
/*  92 */     nbuttons(address(), value); return this;
/*     */   } public GLFWGamepadState buttons(int index, @NativeType("unsigned char") byte value) {
/*  94 */     nbuttons(address(), index, value); return this;
/*     */   } public GLFWGamepadState axes(@NativeType("float[6]") FloatBuffer value) {
/*  96 */     naxes(address(), value); return this;
/*     */   } public GLFWGamepadState axes(int index, float value) {
/*  98 */     naxes(address(), index, value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GLFWGamepadState set(ByteBuffer buttons, FloatBuffer axes) {
/* 105 */     buttons(buttons);
/* 106 */     axes(axes);
/*     */     
/* 108 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GLFWGamepadState set(GLFWGamepadState src) {
/* 119 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 120 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWGamepadState malloc() {
/* 127 */     return (GLFWGamepadState)wrap(GLFWGamepadState.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static GLFWGamepadState calloc() {
/* 132 */     return (GLFWGamepadState)wrap(GLFWGamepadState.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static GLFWGamepadState create() {
/* 137 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 138 */     return (GLFWGamepadState)wrap(GLFWGamepadState.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static GLFWGamepadState create(long address) {
/* 143 */     return (GLFWGamepadState)wrap(GLFWGamepadState.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static GLFWGamepadState createSafe(long address) {
/* 149 */     return (address == 0L) ? null : (GLFWGamepadState)wrap(GLFWGamepadState.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 158 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 167 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 176 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 177 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 187 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 193 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWGamepadState mallocStack() {
/* 200 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static GLFWGamepadState callocStack() {
/* 205 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWGamepadState mallocStack(MemoryStack stack) {
/* 214 */     return (GLFWGamepadState)wrap(GLFWGamepadState.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWGamepadState callocStack(MemoryStack stack) {
/* 223 */     return (GLFWGamepadState)wrap(GLFWGamepadState.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 232 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 241 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 251 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 261 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ByteBuffer nbuttons(long struct) {
/* 267 */     return MemoryUtil.memByteBuffer(struct + BUTTONS, 15);
/*     */   }
/*     */   public static byte nbuttons(long struct, int index) {
/* 270 */     return UNSAFE.getByte(null, struct + BUTTONS + Checks.check(index, 15) * 1L);
/*     */   }
/*     */   public static FloatBuffer naxes(long struct) {
/* 273 */     return MemoryUtil.memFloatBuffer(struct + AXES, 6);
/*     */   }
/*     */   public static float naxes(long struct, int index) {
/* 276 */     return UNSAFE.getFloat(null, struct + AXES + Checks.check(index, 6) * 4L);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void nbuttons(long struct, ByteBuffer value) {
/* 281 */     if (Checks.CHECKS) Checks.checkGT(value, 15); 
/* 282 */     MemoryUtil.memCopy(MemoryUtil.memAddress(value), struct + BUTTONS, (value.remaining() * 1));
/*     */   }
/*     */   
/*     */   public static void nbuttons(long struct, int index, byte value) {
/* 286 */     UNSAFE.putByte(null, struct + BUTTONS + Checks.check(index, 15) * 1L, value);
/*     */   }
/*     */   
/*     */   public static void naxes(long struct, FloatBuffer value) {
/* 290 */     if (Checks.CHECKS) Checks.checkGT(value, 6); 
/* 291 */     MemoryUtil.memCopy(MemoryUtil.memAddress(value), struct + AXES, (value.remaining() * 4));
/*     */   }
/*     */   
/*     */   public static void naxes(long struct, int index, float value) {
/* 295 */     UNSAFE.putFloat(null, struct + AXES + Checks.check(index, 6) * 4L, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<GLFWGamepadState, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 303 */     private static final GLFWGamepadState ELEMENT_FACTORY = GLFWGamepadState.create(-1L);
/*     */ 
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
/* 315 */       super(container, container.remaining() / GLFWGamepadState.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 319 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 323 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 328 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected GLFWGamepadState getElementFactory() {
/* 333 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("unsigned char[15]")
/*     */     public ByteBuffer buttons() {
/* 338 */       return GLFWGamepadState.nbuttons(address());
/*     */     } @NativeType("unsigned char")
/*     */     public byte buttons(int index) {
/* 341 */       return GLFWGamepadState.nbuttons(address(), index);
/*     */     } @NativeType("float[6]")
/*     */     public FloatBuffer axes() {
/* 344 */       return GLFWGamepadState.naxes(address());
/*     */     } public float axes(int index) {
/* 346 */       return GLFWGamepadState.naxes(address(), index);
/*     */     }
/*     */     public Buffer buttons(@NativeType("unsigned char[15]") ByteBuffer value) {
/* 349 */       GLFWGamepadState.nbuttons(address(), value); return this;
/*     */     } public Buffer buttons(int index, @NativeType("unsigned char") byte value) {
/* 351 */       GLFWGamepadState.nbuttons(address(), index, value); return this;
/*     */     } public Buffer axes(@NativeType("float[6]") FloatBuffer value) {
/* 353 */       GLFWGamepadState.naxes(address(), value); return this;
/*     */     } public Buffer axes(int index, float value) {
/* 355 */       GLFWGamepadState.naxes(address(), index, value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWGamepadState.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */