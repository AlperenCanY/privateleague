/*     */ package org.lwjgl.opengl;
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
/*     */ import org.lwjgl.system.windows.RECT;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GPU_DEVICE
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int CB;
/*     */   public static final int DEVICENAME;
/*     */   public static final int DEVICESTRING;
/*     */   public static final int FLAGS;
/*     */   public static final int RCVIRTUALSCREEN;
/*     */   
/*     */   static {
/*  68 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  69 */           __member(4), 
/*  70 */           __array(1, 32), 
/*  71 */           __array(1, 128), 
/*  72 */           __member(4), 
/*  73 */           __member(RECT.SIZEOF, RECT.ALIGNOF)
/*     */         });
/*     */     
/*  76 */     SIZEOF = layout.getSize();
/*  77 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  79 */     CB = layout.offsetof(0);
/*  80 */     DEVICENAME = layout.offsetof(1);
/*  81 */     DEVICESTRING = layout.offsetof(2);
/*  82 */     FLAGS = layout.offsetof(3);
/*  83 */     RCVIRTUALSCREEN = layout.offsetof(4);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GPU_DEVICE(ByteBuffer container) {
/*  93 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  97 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("DWORD")
/*     */   public int cb() {
/* 101 */     return ncb(address());
/*     */   } @NativeType("CHAR[32]")
/*     */   public ByteBuffer DeviceName() {
/* 104 */     return nDeviceName(address());
/*     */   } @NativeType("CHAR[32]")
/*     */   public String DeviceNameString() {
/* 107 */     return nDeviceNameString(address());
/*     */   } @NativeType("CHAR[128]")
/*     */   public ByteBuffer DeviceString() {
/* 110 */     return nDeviceString(address());
/*     */   } @NativeType("CHAR[128]")
/*     */   public String DeviceStringString() {
/* 113 */     return nDeviceStringString(address());
/*     */   } @NativeType("DWORD")
/*     */   public int Flags() {
/* 116 */     return nFlags(address());
/*     */   } public RECT rcVirtualScreen() {
/* 118 */     return nrcVirtualScreen(address());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static GPU_DEVICE malloc() {
/* 124 */     return (GPU_DEVICE)wrap(GPU_DEVICE.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static GPU_DEVICE calloc() {
/* 129 */     return (GPU_DEVICE)wrap(GPU_DEVICE.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static GPU_DEVICE create() {
/* 134 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 135 */     return (GPU_DEVICE)wrap(GPU_DEVICE.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static GPU_DEVICE create(long address) {
/* 140 */     return (GPU_DEVICE)wrap(GPU_DEVICE.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static GPU_DEVICE createSafe(long address) {
/* 146 */     return (address == 0L) ? null : (GPU_DEVICE)wrap(GPU_DEVICE.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 155 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 164 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 173 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 174 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 184 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 190 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GPU_DEVICE mallocStack() {
/* 197 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static GPU_DEVICE callocStack() {
/* 202 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GPU_DEVICE mallocStack(MemoryStack stack) {
/* 211 */     return (GPU_DEVICE)wrap(GPU_DEVICE.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GPU_DEVICE callocStack(MemoryStack stack) {
/* 220 */     return (GPU_DEVICE)wrap(GPU_DEVICE.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 229 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 238 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 248 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 258 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ncb(long struct) {
/* 264 */     return UNSAFE.getInt(null, struct + CB);
/*     */   } public static ByteBuffer nDeviceName(long struct) {
/* 266 */     return MemoryUtil.memByteBuffer(struct + DEVICENAME, 32);
/*     */   } public static String nDeviceNameString(long struct) {
/* 268 */     return MemoryUtil.memASCII(struct + DEVICENAME);
/*     */   } public static ByteBuffer nDeviceString(long struct) {
/* 270 */     return MemoryUtil.memByteBuffer(struct + DEVICESTRING, 128);
/*     */   } public static String nDeviceStringString(long struct) {
/* 272 */     return MemoryUtil.memASCII(struct + DEVICESTRING);
/*     */   } public static int nFlags(long struct) {
/* 274 */     return UNSAFE.getInt(null, struct + FLAGS);
/*     */   } public static RECT nrcVirtualScreen(long struct) {
/* 276 */     return RECT.create(struct + RCVIRTUALSCREEN);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<GPU_DEVICE, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 283 */     private static final GPU_DEVICE ELEMENT_FACTORY = GPU_DEVICE.create(-1L);
/*     */ 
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
/* 295 */       super(container, container.remaining() / GPU_DEVICE.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 299 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 303 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 308 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected GPU_DEVICE getElementFactory() {
/* 313 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("DWORD")
/*     */     public int cb() {
/* 318 */       return GPU_DEVICE.ncb(address());
/*     */     } @NativeType("CHAR[32]")
/*     */     public ByteBuffer DeviceName() {
/* 321 */       return GPU_DEVICE.nDeviceName(address());
/*     */     } @NativeType("CHAR[32]")
/*     */     public String DeviceNameString() {
/* 324 */       return GPU_DEVICE.nDeviceNameString(address());
/*     */     } @NativeType("CHAR[128]")
/*     */     public ByteBuffer DeviceString() {
/* 327 */       return GPU_DEVICE.nDeviceString(address());
/*     */     } @NativeType("CHAR[128]")
/*     */     public String DeviceStringString() {
/* 330 */       return GPU_DEVICE.nDeviceStringString(address());
/*     */     } @NativeType("DWORD")
/*     */     public int Flags() {
/* 333 */       return GPU_DEVICE.nFlags(address());
/*     */     } public RECT rcVirtualScreen() {
/* 335 */       return GPU_DEVICE.nrcVirtualScreen(address());
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\GPU_DEVICE.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */