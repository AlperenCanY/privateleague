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
/*     */ public class DISPLAY_DEVICE
/*     */   extends Struct
/*     */   implements NativeResource
/*     */ {
/*     */   public static final int SIZEOF;
/*     */   public static final int ALIGNOF;
/*     */   public static final int CB;
/*     */   public static final int DEVICENAME;
/*     */   public static final int DEVICESTRING;
/*     */   public static final int STATEFLAGS;
/*     */   public static final int DEVICEID;
/*     */   public static final int DEVICEKEY;
/*     */   
/*     */   static {
/*  66 */     Struct.Layout layout = __struct(new Struct.Member[] {
/*  67 */           __member(4), 
/*  68 */           __array(2, 32), 
/*  69 */           __array(2, 128), 
/*  70 */           __member(4), 
/*  71 */           __array(2, 128), 
/*  72 */           __array(2, 128)
/*     */         });
/*     */     
/*  75 */     SIZEOF = layout.getSize();
/*  76 */     ALIGNOF = layout.getAlignment();
/*     */     
/*  78 */     CB = layout.offsetof(0);
/*  79 */     DEVICENAME = layout.offsetof(1);
/*  80 */     DEVICESTRING = layout.offsetof(2);
/*  81 */     STATEFLAGS = layout.offsetof(3);
/*  82 */     DEVICEID = layout.offsetof(4);
/*  83 */     DEVICEKEY = layout.offsetof(5);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DISPLAY_DEVICE(ByteBuffer container) {
/*  93 */     super(MemoryUtil.memAddress(container), __checkContainer(container, SIZEOF));
/*     */   }
/*     */   
/*     */   public int sizeof() {
/*  97 */     return SIZEOF;
/*     */   }
/*     */   @NativeType("DWORD")
/*     */   public int cb() {
/* 101 */     return ncb(address());
/*     */   } @NativeType("TCHAR[32]")
/*     */   public ByteBuffer DeviceName() {
/* 104 */     return nDeviceName(address());
/*     */   } @NativeType("TCHAR[32]")
/*     */   public String DeviceNameString() {
/* 107 */     return nDeviceNameString(address());
/*     */   } @NativeType("TCHAR[128]")
/*     */   public ByteBuffer DeviceString() {
/* 110 */     return nDeviceString(address());
/*     */   } @NativeType("TCHAR[128]")
/*     */   public String DeviceStringString() {
/* 113 */     return nDeviceStringString(address());
/*     */   } @NativeType("DWORD")
/*     */   public int StateFlags() {
/* 116 */     return nStateFlags(address());
/*     */   } @NativeType("TCHAR[128]")
/*     */   public ByteBuffer DeviceID() {
/* 119 */     return nDeviceID(address());
/*     */   } @NativeType("TCHAR[128]")
/*     */   public String DeviceIDString() {
/* 122 */     return nDeviceIDString(address());
/*     */   } @NativeType("TCHAR[128]")
/*     */   public ByteBuffer DeviceKey() {
/* 125 */     return nDeviceKey(address());
/*     */   } @NativeType("TCHAR[128]")
/*     */   public String DeviceKeyString() {
/* 128 */     return nDeviceKeyString(address());
/*     */   }
/*     */   public DISPLAY_DEVICE cb(@NativeType("DWORD") int value) {
/* 131 */     ncb(address(), value); return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DISPLAY_DEVICE set(DISPLAY_DEVICE src) {
/* 141 */     MemoryUtil.memCopy(src.address(), address(), SIZEOF);
/* 142 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DISPLAY_DEVICE malloc() {
/* 149 */     return (DISPLAY_DEVICE)wrap(DISPLAY_DEVICE.class, MemoryUtil.nmemAllocChecked(SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static DISPLAY_DEVICE calloc() {
/* 154 */     return (DISPLAY_DEVICE)wrap(DISPLAY_DEVICE.class, MemoryUtil.nmemCallocChecked(1L, SIZEOF));
/*     */   }
/*     */ 
/*     */   
/*     */   public static DISPLAY_DEVICE create() {
/* 159 */     ByteBuffer container = BufferUtils.createByteBuffer(SIZEOF);
/* 160 */     return (DISPLAY_DEVICE)wrap(DISPLAY_DEVICE.class, MemoryUtil.memAddress(container), container);
/*     */   }
/*     */ 
/*     */   
/*     */   public static DISPLAY_DEVICE create(long address) {
/* 165 */     return (DISPLAY_DEVICE)wrap(DISPLAY_DEVICE.class, address);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static DISPLAY_DEVICE createSafe(long address) {
/* 171 */     return (address == 0L) ? null : (DISPLAY_DEVICE)wrap(DISPLAY_DEVICE.class, address);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer malloc(int capacity) {
/* 180 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemAllocChecked(__checkMalloc(capacity, SIZEOF)), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer calloc(int capacity) {
/* 189 */     return (Buffer)wrap(Buffer.class, MemoryUtil.nmemCallocChecked(capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(int capacity) {
/* 198 */     ByteBuffer container = __create(capacity, SIZEOF);
/* 199 */     return (Buffer)wrap(Buffer.class, MemoryUtil.memAddress(container), capacity, container);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer create(long address, int capacity) {
/* 209 */     return (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Buffer createSafe(long address, int capacity) {
/* 215 */     return (address == 0L) ? null : (Buffer)wrap(Buffer.class, address, capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DISPLAY_DEVICE mallocStack() {
/* 222 */     return mallocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */   
/*     */   public static DISPLAY_DEVICE callocStack() {
/* 227 */     return callocStack(MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DISPLAY_DEVICE mallocStack(MemoryStack stack) {
/* 236 */     return (DISPLAY_DEVICE)wrap(DISPLAY_DEVICE.class, stack.nmalloc(ALIGNOF, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DISPLAY_DEVICE callocStack(MemoryStack stack) {
/* 245 */     return (DISPLAY_DEVICE)wrap(DISPLAY_DEVICE.class, stack.ncalloc(ALIGNOF, 1, SIZEOF));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity) {
/* 254 */     return mallocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity) {
/* 263 */     return callocStack(capacity, MemoryStack.stackGet());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer mallocStack(int capacity, MemoryStack stack) {
/* 273 */     return (Buffer)wrap(Buffer.class, stack.nmalloc(ALIGNOF, capacity * SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Buffer callocStack(int capacity, MemoryStack stack) {
/* 283 */     return (Buffer)wrap(Buffer.class, stack.ncalloc(ALIGNOF, capacity, SIZEOF), capacity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int ncb(long struct) {
/* 289 */     return UNSAFE.getInt(null, struct + CB);
/*     */   } public static ByteBuffer nDeviceName(long struct) {
/* 291 */     return MemoryUtil.memByteBuffer(struct + DEVICENAME, 64);
/*     */   } public static String nDeviceNameString(long struct) {
/* 293 */     return MemoryUtil.memUTF16(struct + DEVICENAME);
/*     */   } public static ByteBuffer nDeviceString(long struct) {
/* 295 */     return MemoryUtil.memByteBuffer(struct + DEVICESTRING, 256);
/*     */   } public static String nDeviceStringString(long struct) {
/* 297 */     return MemoryUtil.memUTF16(struct + DEVICESTRING);
/*     */   } public static int nStateFlags(long struct) {
/* 299 */     return UNSAFE.getInt(null, struct + STATEFLAGS);
/*     */   } public static ByteBuffer nDeviceID(long struct) {
/* 301 */     return MemoryUtil.memByteBuffer(struct + DEVICEID, 256);
/*     */   } public static String nDeviceIDString(long struct) {
/* 303 */     return MemoryUtil.memUTF16(struct + DEVICEID);
/*     */   } public static ByteBuffer nDeviceKey(long struct) {
/* 305 */     return MemoryUtil.memByteBuffer(struct + DEVICEKEY, 256);
/*     */   } public static String nDeviceKeyString(long struct) {
/* 307 */     return MemoryUtil.memUTF16(struct + DEVICEKEY);
/*     */   }
/*     */   public static void ncb(long struct, int value) {
/* 310 */     UNSAFE.putInt(null, struct + CB, value);
/*     */   }
/*     */   
/*     */   public static class Buffer
/*     */     extends StructBuffer<DISPLAY_DEVICE, Buffer>
/*     */     implements NativeResource
/*     */   {
/* 317 */     private static final DISPLAY_DEVICE ELEMENT_FACTORY = DISPLAY_DEVICE.create(-1L);
/*     */ 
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
/* 329 */       super(container, container.remaining() / DISPLAY_DEVICE.SIZEOF);
/*     */     }
/*     */     
/*     */     public Buffer(long address, int cap) {
/* 333 */       super(address, null, -1, 0, cap, cap);
/*     */     }
/*     */     
/*     */     Buffer(long address, @Nullable ByteBuffer container, int mark, int pos, int lim, int cap) {
/* 337 */       super(address, container, mark, pos, lim, cap);
/*     */     }
/*     */ 
/*     */     
/*     */     protected Buffer self() {
/* 342 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     protected DISPLAY_DEVICE getElementFactory() {
/* 347 */       return ELEMENT_FACTORY;
/*     */     }
/*     */     
/*     */     @NativeType("DWORD")
/*     */     public int cb() {
/* 352 */       return DISPLAY_DEVICE.ncb(address());
/*     */     } @NativeType("TCHAR[32]")
/*     */     public ByteBuffer DeviceName() {
/* 355 */       return DISPLAY_DEVICE.nDeviceName(address());
/*     */     } @NativeType("TCHAR[32]")
/*     */     public String DeviceNameString() {
/* 358 */       return DISPLAY_DEVICE.nDeviceNameString(address());
/*     */     } @NativeType("TCHAR[128]")
/*     */     public ByteBuffer DeviceString() {
/* 361 */       return DISPLAY_DEVICE.nDeviceString(address());
/*     */     } @NativeType("TCHAR[128]")
/*     */     public String DeviceStringString() {
/* 364 */       return DISPLAY_DEVICE.nDeviceStringString(address());
/*     */     } @NativeType("DWORD")
/*     */     public int StateFlags() {
/* 367 */       return DISPLAY_DEVICE.nStateFlags(address());
/*     */     } @NativeType("TCHAR[128]")
/*     */     public ByteBuffer DeviceID() {
/* 370 */       return DISPLAY_DEVICE.nDeviceID(address());
/*     */     } @NativeType("TCHAR[128]")
/*     */     public String DeviceIDString() {
/* 373 */       return DISPLAY_DEVICE.nDeviceIDString(address());
/*     */     } @NativeType("TCHAR[128]")
/*     */     public ByteBuffer DeviceKey() {
/* 376 */       return DISPLAY_DEVICE.nDeviceKey(address());
/*     */     } @NativeType("TCHAR[128]")
/*     */     public String DeviceKeyString() {
/* 379 */       return DISPLAY_DEVICE.nDeviceKeyString(address());
/*     */     }
/*     */     public Buffer cb(@NativeType("DWORD") int value) {
/* 382 */       DISPLAY_DEVICE.ncb(address(), value); return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\DISPLAY_DEVICE.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */