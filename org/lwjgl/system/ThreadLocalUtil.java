/*     */ package org.lwjgl.system;
/*     */ 
/*     */ import java.lang.reflect.Field;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.BufferUtils;
/*     */ import org.lwjgl.PointerBuffer;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ThreadLocalUtil
/*     */ {
/*  94 */   private static final long JNI_NATIVE_INTERFACE = getThreadJNIEnv();
/*     */ 
/*     */   
/*  97 */   private static final long FUNCTION_MISSING_ABORT = getFunctionMissingAbort();
/*     */   
/*     */   private static final long SIZE_OF_JNI_NATIVE_INTERFACE;
/*     */   
/*     */   static {
/* 102 */     int JNI_VERSION = JNINativeInterface.GetVersion();
/*     */ 
/*     */     
/* 105 */     switch (JNI_VERSION) {
/*     */       case 65537:
/* 107 */         reservedCount = 12;
/*     */         break;
/*     */       default:
/* 110 */         reservedCount = 4;
/*     */         break;
/*     */     } 
/*     */     
/* 114 */     switch (JNI_VERSION) {
/*     */       case 65537:
/* 116 */         jniCallCount = 208;
/*     */         break;
/*     */       case 65538:
/* 119 */         jniCallCount = 225;
/*     */         break;
/*     */       case 65540:
/* 122 */         jniCallCount = 228;
/*     */         break;
/*     */       case 65542:
/*     */       case 65544:
/* 126 */         jniCallCount = 229;
/*     */         break;
/*     */       case 589824:
/*     */       case 655360:
/* 130 */         jniCallCount = 230;
/*     */         break;
/*     */       default:
/* 133 */         jniCallCount = 230;
/* 134 */         APIUtil.DEBUG_STREAM
/* 135 */           .println("[LWJGL] [ThreadLocalUtil] Unsupported JNI version detected, this may result in a crash. Please inform LWJGL developers."); break;
/*     */     } 
/* 137 */     SIZE_OF_JNI_NATIVE_INTERFACE = Integer.toUnsignedLong(reservedCount + jniCallCount) * Pointer.POINTER_SIZE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static {
/*     */     int reservedCount, jniCallCount;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setEnv(long capabilities, int index) {
/* 150 */     if (index < 0 || 3 < index) {
/* 151 */       throw new IndexOutOfBoundsException();
/*     */     }
/*     */ 
/*     */     
/* 155 */     long env = getThreadJNIEnv();
/*     */     
/* 157 */     if (capabilities == 0L) {
/* 158 */       if (env != JNI_NATIVE_INTERFACE) {
/* 159 */         setThreadJNIEnv(JNI_NATIVE_INTERFACE);
/* 160 */         MemoryUtil.nmemFree(env);
/*     */       } 
/*     */     } else {
/* 163 */       if (env == JNI_NATIVE_INTERFACE) {
/* 164 */         long newEnv = MemoryUtil.nmemAllocChecked(SIZE_OF_JNI_NATIVE_INTERFACE);
/* 165 */         MemoryUtil.memCopy(env, newEnv, SIZE_OF_JNI_NATIVE_INTERFACE);
/* 166 */         setThreadJNIEnv(env = newEnv);
/*     */       } 
/*     */       
/* 169 */       MemoryUtil.memPutAddress(env + Integer.toUnsignedLong(index) * Pointer.POINTER_SIZE, capabilities);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static List<Field> getFieldsFromCapabilities(Class<?> capabilitiesClass) {
/* 174 */     List<Field> fields = new ArrayList<>();
/* 175 */     for (Field field : capabilitiesClass.getFields()) {
/* 176 */       if (field.getType() == long.class) {
/* 177 */         fields.add(field);
/*     */       }
/*     */     } 
/* 180 */     return fields;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void setFunctionMissingAddresses(@Nullable Class<?> capabilitiesClass, int index) {
/* 185 */     if (capabilitiesClass == null) {
/* 186 */       long missingCaps = MemoryUtil.memGetAddress(JNI_NATIVE_INTERFACE + Integer.toUnsignedLong(index) * Pointer.POINTER_SIZE);
/* 187 */       if (missingCaps != 0L) {
/* 188 */         MemoryUtil.getAllocator().free(missingCaps);
/* 189 */         MemoryUtil.memPutAddress(JNI_NATIVE_INTERFACE + Integer.toUnsignedLong(index) * Pointer.POINTER_SIZE, 0L);
/*     */       } 
/*     */     } else {
/* 192 */       int functionCount = getFieldsFromCapabilities(capabilitiesClass).size();
/*     */       
/* 194 */       long missingCaps = MemoryUtil.getAllocator().malloc(Integer.toUnsignedLong(functionCount) * Pointer.POINTER_SIZE);
/* 195 */       for (int i = 0; i < functionCount; i++) {
/* 196 */         MemoryUtil.memPutAddress(missingCaps + Integer.toUnsignedLong(i) * Pointer.POINTER_SIZE, FUNCTION_MISSING_ABORT);
/*     */       }
/*     */       
/* 199 */       MemoryUtil.memPutAddress(JNI_NATIVE_INTERFACE + Integer.toUnsignedLong(index) * Pointer.POINTER_SIZE, missingCaps);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static PointerBuffer getAddressesFromCapabilities(Object caps) {
/* 204 */     List<Field> fields = getFieldsFromCapabilities(caps.getClass());
/* 205 */     PointerBuffer addresses = BufferUtils.createPointerBuffer(fields.size());
/*     */     
/*     */     try {
/* 208 */       for (int i = 0; i < fields.size(); i++) {
/* 209 */         long a = ((Field)fields.get(i)).getLong(caps);
/* 210 */         addresses.put(i, (a != 0L) ? a : FUNCTION_MISSING_ABORT);
/*     */       } 
/* 212 */     } catch (IllegalAccessException e) {
/* 213 */       throw new RuntimeException(e);
/*     */     } 
/*     */     
/* 216 */     return addresses;
/*     */   }
/*     */   
/*     */   public static boolean areCapabilitiesDifferent(PointerBuffer ref, PointerBuffer caps) {
/* 220 */     for (int i = 0; i < ref.remaining(); i++) {
/* 221 */       if (ref.get(i) != caps.get(i) && caps.get(i) != 0L) {
/* 222 */         return true;
/*     */       }
/*     */     } 
/* 225 */     return false;
/*     */   }
/*     */   
/*     */   private static native long getThreadJNIEnv();
/*     */   
/*     */   private static native void setThreadJNIEnv(long paramLong);
/*     */   
/*     */   private static native long getFunctionMissingAbort();
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\ThreadLocalUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */