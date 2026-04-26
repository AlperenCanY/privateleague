/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.lang.reflect.Method;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.system.dyncall.DynCallback;
/*     */ import org.lwjgl.system.jni.JNINativeInterface;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class Callback
/*     */   implements Pointer, NativeResource
/*     */ {
/*  25 */   private static final boolean DEBUG_ALLOCATOR = ((Boolean)Configuration.DEBUG_MEMORY_ALLOCATOR.get(Boolean.valueOf(false))).booleanValue();
/*     */   
/*     */   private static final long VOID;
/*     */   
/*     */   private static final long BOOLEAN;
/*     */   private static final long BYTE;
/*     */   private static final long SHORT;
/*     */   private static final long INT;
/*     */   private static final long LONG;
/*     */   private static final long CLONG;
/*     */   private static final long FLOAT;
/*     */   private static final long DOUBLE;
/*     */   private static final long PTR;
/*     */   private long address;
/*     */   
/*     */   static {
/*  41 */     try (MemoryStack stack = MemoryStack.stackPush()) {
/*  42 */       Class<?>[] params = new Class[] { long.class };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  54 */       Method[] methods = { CallbackI.V.class.getDeclaredMethod("callback", params), CallbackI.Z.class.getDeclaredMethod("callback", params), CallbackI.B.class.getDeclaredMethod("callback", params), CallbackI.S.class.getDeclaredMethod("callback", params), CallbackI.I.class.getDeclaredMethod("callback", params), CallbackI.J.class.getDeclaredMethod("callback", params), CallbackI.N.class.getDeclaredMethod("callback", params), CallbackI.F.class.getDeclaredMethod("callback", params), CallbackI.D.class.getDeclaredMethod("callback", params), CallbackI.P.class.getDeclaredMethod("callback", params) };
/*     */ 
/*     */       
/*  57 */       PointerBuffer callbacks = stack.mallocPointer(methods.length);
/*     */       
/*  59 */       getNativeCallbacks(methods, MemoryUtil.memAddress((CustomBuffer<?>)callbacks));
/*     */       
/*  61 */       VOID = callbacks.get();
/*  62 */       BOOLEAN = callbacks.get();
/*  63 */       BYTE = callbacks.get();
/*  64 */       SHORT = callbacks.get();
/*  65 */       INT = callbacks.get();
/*  66 */       LONG = callbacks.get();
/*  67 */       CLONG = callbacks.get();
/*  68 */       FLOAT = callbacks.get();
/*  69 */       DOUBLE = callbacks.get();
/*  70 */       PTR = callbacks.get();
/*  71 */     } catch (Exception e) {
/*  72 */       throw new IllegalStateException("Failed to initialize native callbacks.", e);
/*     */     } 
/*     */     
/*  75 */     MemoryUtil.getAllocator();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Callback(String signature) {
/*  86 */     this.address = create(signature, this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Callback(long address) {
/*  95 */     if (Checks.CHECKS) {
/*  96 */       Checks.check(address);
/*     */     }
/*  98 */     this.address = address;
/*     */   }
/*     */ 
/*     */   
/*     */   public long address() {
/* 103 */     return this.address;
/*     */   }
/*     */ 
/*     */   
/*     */   public void free() {
/* 108 */     free(address());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String __stdcall(String signature) {
/* 114 */     return (Platform.get() == Platform.WINDOWS && Pointer.BITS32) ? ("_s" + signature) : signature;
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
/*     */   static long create(String signature, Object instance) {
/* 128 */     long funcptr = getNativeFunction(signature.charAt(signature.length() - 1));
/*     */     
/* 130 */     long handle = DynCallback.dcbNewCallback(signature, funcptr, JNINativeInterface.NewGlobalRef(instance));
/* 131 */     if (handle == 0L) {
/* 132 */       throw new IllegalStateException("Failed to create the DCCallback object");
/*     */     }
/*     */     
/* 135 */     if (DEBUG_ALLOCATOR) {
/* 136 */       MemoryManage.DebugAllocator.track(handle, 2L * POINTER_SIZE);
/*     */     }
/*     */     
/* 139 */     return handle;
/*     */   }
/*     */   
/*     */   private static long getNativeFunction(char type) {
/* 143 */     switch (type) {
/*     */       case 'v':
/* 145 */         return VOID;
/*     */       case 'B':
/* 147 */         return BOOLEAN;
/*     */       case 'c':
/* 149 */         return BYTE;
/*     */       case 's':
/* 151 */         return SHORT;
/*     */       case 'i':
/* 153 */         return INT;
/*     */       case 'l':
/* 155 */         return LONG;
/*     */       case 'j':
/* 157 */         return CLONG;
/*     */       case 'p':
/* 159 */         return PTR;
/*     */       case 'f':
/* 161 */         return FLOAT;
/*     */       case 'd':
/* 163 */         return DOUBLE;
/*     */     } 
/* 165 */     throw new IllegalArgumentException();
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
/*     */   public static <T extends CallbackI> T get(long functionPointer) {
/* 178 */     return (T)MemoryUtil.<CallbackI>memGlobalRefToObject(DynCallback.dcbGetUserData(functionPointer));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static <T extends CallbackI> T getSafe(long functionPointer) {
/* 184 */     return (functionPointer == 0L) ? null : get(functionPointer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void free(long functionPointer) {
/* 193 */     if (DEBUG_ALLOCATOR) {
/* 194 */       MemoryManage.DebugAllocator.untrack(functionPointer);
/*     */     }
/*     */     
/* 197 */     JNINativeInterface.DeleteGlobalRef(DynCallback.dcbGetUserData(functionPointer));
/* 198 */     DynCallback.dcbFreeCallback(functionPointer);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 202 */     if (this == o) {
/* 203 */       return true;
/*     */     }
/* 205 */     if (!(o instanceof Callback)) {
/* 206 */       return false;
/*     */     }
/*     */     
/* 209 */     Callback that = (Callback)o;
/*     */     
/* 211 */     return (this.address == that.address());
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 215 */     return (int)(this.address ^ this.address >>> 32L);
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 220 */     return String.format("%s pointer [0x%X]", new Object[] { getClass().getSimpleName(), Long.valueOf(this.address) });
/*     */   }
/*     */   
/*     */   private static native long getNativeCallbacks(Method[] paramArrayOfMethod, long paramLong);
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\Callback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */