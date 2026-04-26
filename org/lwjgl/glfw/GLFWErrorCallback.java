/*     */ package org.lwjgl.glfw;
/*     */ 
/*     */ import java.io.PrintStream;
/*     */ import java.lang.reflect.Field;
/*     */ import java.util.Map;
/*     */ import javax.annotation.Nullable;
/*     */ import org.lwjgl.system.APIUtil;
/*     */ import org.lwjgl.system.Callback;
/*     */ import org.lwjgl.system.MemoryUtil;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class GLFWErrorCallback
/*     */   extends Callback
/*     */   implements GLFWErrorCallbackI
/*     */ {
/*     */   public static GLFWErrorCallback create(long functionPointer) {
/*  40 */     GLFWErrorCallbackI instance = (GLFWErrorCallbackI)Callback.get(functionPointer);
/*  41 */     return (instance instanceof GLFWErrorCallback) ? (GLFWErrorCallback)instance : new Container(functionPointer, instance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static GLFWErrorCallback createSafe(long functionPointer) {
/*  49 */     return (functionPointer == 0L) ? null : create(functionPointer);
/*     */   }
/*     */ 
/*     */   
/*     */   public static GLFWErrorCallback create(GLFWErrorCallbackI instance) {
/*  54 */     return (instance instanceof GLFWErrorCallback) ? (GLFWErrorCallback)instance : new Container(instance
/*     */         
/*  56 */         .address(), instance);
/*     */   }
/*     */   
/*     */   protected GLFWErrorCallback() {
/*  60 */     super("(ip)v");
/*     */   }
/*     */   
/*     */   GLFWErrorCallback(long functionPointer) {
/*  64 */     super(functionPointer);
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
/*     */   public static String getDescription(long description) {
/*  77 */     return MemoryUtil.memUTF8(description);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWErrorCallback createPrint() {
/*  86 */     return createPrint(APIUtil.DEBUG_STREAM);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWErrorCallback createPrint(final PrintStream stream) {
/*  97 */     return new GLFWErrorCallback()
/*     */       {
/*     */         private Map<Integer, String> ERROR_CODES;
/*     */         
/*     */         public void invoke(int error, long description) {
/* 102 */           String msg = getDescription(description);
/*     */           
/* 104 */           stream.printf("[LWJGL] %s error\n", new Object[] { this.ERROR_CODES.get(Integer.valueOf(error)) });
/* 105 */           stream.println("\tDescription : " + msg);
/* 106 */           stream.println("\tStacktrace  :");
/* 107 */           StackTraceElement[] stack = Thread.currentThread().getStackTrace();
/* 108 */           for (int i = 4; i < stack.length; i++) {
/* 109 */             stream.print("\t\t");
/* 110 */             stream.println(stack[i].toString());
/*     */           } 
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static GLFWErrorCallback createThrow() {
/* 122 */     return new GLFWErrorCallback()
/*     */       {
/*     */         public void invoke(int error, long description) {
/* 125 */           throw new IllegalStateException(String.format("GLFW error [0x%X]: %s", new Object[] { Integer.valueOf(error), getDescription(description) }));
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public GLFWErrorCallback set() {
/* 132 */     GLFW.glfwSetErrorCallback(this);
/* 133 */     return this;
/*     */   }
/*     */   
/*     */   private static final class Container
/*     */     extends GLFWErrorCallback {
/*     */     private final GLFWErrorCallbackI delegate;
/*     */     
/*     */     Container(long functionPointer, GLFWErrorCallbackI delegate) {
/* 141 */       super(functionPointer);
/* 142 */       this.delegate = delegate;
/*     */     }
/*     */ 
/*     */     
/*     */     public void invoke(int error, long description) {
/* 147 */       this.delegate.invoke(error, description);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\glfw\GLFWErrorCallback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */