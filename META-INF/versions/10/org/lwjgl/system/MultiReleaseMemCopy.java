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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\META-INF\versions\10\org\lwjgl\system\MultiReleaseMemCopy.class
 * Java compiler version: 10 (54.0)
 * JD-Core Version:       1.1.3
 */