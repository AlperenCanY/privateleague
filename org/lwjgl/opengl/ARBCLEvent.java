/*    */ package org.lwjgl.opengl;
/*    */ 
/*    */ import org.lwjgl.system.Checks;
/*    */ import org.lwjgl.system.NativeType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ARBCLEvent
/*    */ {
/*    */   public static final int GL_SYNC_CL_EVENT_ARB = 33344;
/*    */   public static final int GL_SYNC_CL_EVENT_COMPLETE_ARB = 33345;
/*    */   
/*    */   static {
/* 29 */     GL.initialize();
/*    */   }
/*    */   protected ARBCLEvent() {
/* 32 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/*    */   static boolean isAvailable(GLCapabilities caps) {
/* 36 */     return Checks.checkFunctions(new long[] { caps.glCreateSyncFromCLeventARB });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @NativeType("GLsync")
/*    */   public static long glCreateSyncFromCLeventARB(@NativeType("cl_context") long context, @NativeType("cl_event") long event, @NativeType("GLbitfield") int flags) {
/* 64 */     if (Checks.CHECKS) {
/* 65 */       Checks.check(context);
/* 66 */       Checks.check(event);
/*    */     } 
/* 68 */     return nglCreateSyncFromCLeventARB(context, event, flags);
/*    */   }
/*    */   
/*    */   public static native long nglCreateSyncFromCLeventARB(long paramLong1, long paramLong2, int paramInt);
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\opengl\ARBCLEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */