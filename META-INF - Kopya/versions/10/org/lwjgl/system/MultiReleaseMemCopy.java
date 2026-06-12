/*    */ package META-INF.versions.10.org.lwjgl.system;
/*    */ 
/*    */ import org.lwjgl.system.APIUtil;
/*    */ import org.lwjgl.system.MemoryUtil;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class MultiReleaseMemCopy
/*    */ {
/*    */   static {
/* 13 */     APIUtil.apiLog("Java 10 memcpy enabled");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static void copy(long src, long dst, long bytes) {
/* 21 */     if (bytes < 64L && ((int)src & 0x7) == 0 && ((int)dst & 0x7) == 0) {
/* 22 */       MemoryUtil.memCopyAligned(src, dst, (int)bytes & 0x3F);
/*    */     } else {
/*    */       
/* 25 */       MemoryUtil.UNSAFE.copyMemory(src, dst, bytes);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\META-INF\versions\10\org\lwjgl\system\MultiReleaseMemCopy.class
 * Java compiler version: 10 (54.0)
 * JD-Core Version:       1.1.3
 */