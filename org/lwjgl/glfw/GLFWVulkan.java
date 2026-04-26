/*     */ package org.lwjgl.glfw;
/*     */ 
/*     */ import java.nio.ByteBuffer;
/*     */ import java.nio.IntBuffer;
/*     */ import java.nio.LongBuffer;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.PointerBuffer;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.Checks;
/*     */ import org.lwjgl.system.FunctionProvider;
/*     */ import org.lwjgl.system.JNI;
/*     */ import org.lwjgl.system.MemoryStack;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ import org.lwjgl.system.NativeType;
/*     */ import org.lwjgl.system.Platform;
/*     */ import org.lwjgl.system.Pointer;
/*     */ import org.lwjgl.system.SharedLibrary;
/*     */ import org.lwjgl.vulkan.VK;
/*     */ import org.lwjgl.vulkan.VkAllocationCallbacks;
/*     */ import org.lwjgl.vulkan.VkInstance;
/*     */ import org.lwjgl.vulkan.VkPhysicalDevice;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GLFWVulkan
/*     */ {
/*     */   protected GLFWVulkan() {
/*  28 */     throw new UnsupportedOperationException();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Functions
/*     */   {
/*  38 */     public static final long VulkanSupported = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwVulkanSupported");
/*  39 */     public static final long GetRequiredInstanceExtensions = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetRequiredInstanceExtensions");
/*  40 */     public static final long GetInstanceProcAddress = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetInstanceProcAddress");
/*  41 */     public static final long GetPhysicalDevicePresentationSupport = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwGetPhysicalDevicePresentationSupport");
/*  42 */     public static final long CreateWindowSurface = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "glfwCreateWindowSurface");
/*     */   }
/*     */ 
/*     */   
/*     */   static {
/*  47 */     if (Platform.get() == Platform.MACOSX) {
/*     */       
/*  49 */       FunctionProvider fp = VK.getFunctionProvider();
/*  50 */       if (fp instanceof SharedLibrary) {
/*  51 */         String path = ((SharedLibrary)fp).getPath();
/*  52 */         if (path != null) {
/*  53 */           try (MemoryStack stack = MemoryStack.stackPush()) {
/*  54 */             long _glfw_vulkan_library = APIUtil.apiGetFunctionAddress((FunctionProvider)GLFW.getLibrary(), "_glfw_vulkan_library");
/*     */             
/*  56 */             MemoryUtil.memPutAddress(_glfw_vulkan_library, MemoryUtil.memAddress(stack.UTF8(path)));
/*  57 */             glfwVulkanSupported();
/*  58 */             MemoryUtil.memPutAddress(_glfw_vulkan_library, 0L);
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("int")
/*     */   public static boolean glfwVulkanSupported() {
/*  84 */     long __functionAddress = Functions.VulkanSupported;
/*  85 */     return (JNI.invokeI(__functionAddress) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglfwGetRequiredInstanceExtensions(long count) {
/*  96 */     long __functionAddress = Functions.GetRequiredInstanceExtensions;
/*  97 */     return JNI.invokePP(count, __functionAddress);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @NativeType("char const **")
/*     */   public static PointerBuffer glfwGetRequiredInstanceExtensions() {
/* 127 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/* 128 */     IntBuffer count = stack.callocInt(1);
/*     */     try {
/* 130 */       long __result = nglfwGetRequiredInstanceExtensions(MemoryUtil.memAddress(count));
/* 131 */       return MemoryUtil.memPointerBufferSafe(__result, count.get(0));
/*     */     } finally {
/* 133 */       stack.setPointer(stackPointer);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static long nglfwGetInstanceProcAddress(long instance, long procname) {
/* 141 */     long __functionAddress = Functions.GetInstanceProcAddress;
/* 142 */     return JNI.invokePPP(instance, procname, __functionAddress);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLFWvkproc")
/*     */   public static long glfwGetInstanceProcAddress(@Nullable VkInstance instance, @NativeType("char const *") ByteBuffer procname) {
/* 176 */     if (Checks.CHECKS) {
/* 177 */       Checks.checkNT1(procname);
/*     */     }
/* 179 */     return nglfwGetInstanceProcAddress(MemoryUtil.memAddressSafe((Pointer)instance), MemoryUtil.memAddress(procname));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("GLFWvkproc")
/*     */   public static long glfwGetInstanceProcAddress(@Nullable VkInstance instance, @NativeType("char const *") CharSequence procname) {
/* 213 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*     */     try {
/* 215 */       stack.nASCII(procname, true);
/* 216 */       long procnameEncoded = stack.getPointerAddress();
/* 217 */       return nglfwGetInstanceProcAddress(MemoryUtil.memAddressSafe((Pointer)instance), procnameEncoded);
/*     */     } finally {
/* 219 */       stack.setPointer(stackPointer);
/*     */     } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("int")
/*     */   public static boolean glfwGetPhysicalDevicePresentationSupport(VkInstance instance, VkPhysicalDevice device, @NativeType("uint32_t") int queuefamily) {
/* 246 */     long __functionAddress = Functions.GetPhysicalDevicePresentationSupport;
/* 247 */     return (JNI.invokePPI(instance.address(), device.address(), queuefamily, __functionAddress) != 0);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int nglfwCreateWindowSurface(long instance, long window, long allocator, long surface) {
/* 254 */     long __functionAddress = Functions.CreateWindowSurface;
/* 255 */     if (Checks.CHECKS) {
/* 256 */       Checks.check(window);
/* 257 */       if (allocator != 0L) VkAllocationCallbacks.validate(allocator); 
/*     */     } 
/* 259 */     return JNI.invokePPPPI(instance, window, allocator, surface, __functionAddress);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NativeType("VkResult")
/*     */   public static int glfwCreateWindowSurface(VkInstance instance, @NativeType("GLFWwindow *") long window, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks allocator, @NativeType("VkSurfaceKHR *") LongBuffer surface) {
/* 296 */     if (Checks.CHECKS) {
/* 297 */       Checks.check(surface, 1);
/*     */     }
/* 299 */     return nglfwCreateWindowSurface(instance.address(), window, MemoryUtil.memAddressSafe((Pointer)allocator), MemoryUtil.memAddress(surface));
/*     */   }
/*     */ 
/*     */   
/*     */   @NativeType("VkResult")
/*     */   public static int glfwCreateWindowSurface(VkInstance instance, @NativeType("GLFWwindow *") long window, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks allocator, @NativeType("VkSurfaceKHR *") long[] surface) {
/* 305 */     long __functionAddress = Functions.CreateWindowSurface;
/* 306 */     if (Checks.CHECKS) {
/* 307 */       Checks.check(window);
/* 308 */       Checks.check(surface, 1);
/* 309 */       if (allocator != null) VkAllocationCallbacks.validate(allocator.address()); 
/*     */     } 
/* 311 */     return JNI.invokePPPPI(instance.address(), window, MemoryUtil.memAddressSafe((Pointer)allocator), surface, __functionAddress);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWVulkan.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */