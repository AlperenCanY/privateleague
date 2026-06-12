/*    */ package org.lwjgl.system;
/*    */ 
/*    */ import org.lwjgl.system.libc.LibCString;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class MultiReleaseMemCopy
/*    */ {
/*    */   static void copy(long src, long dst, long bytes) {
/* 16 */     if (bytes < 384L) {
/*    */       
/* 18 */       if (((int)src & 0x7) == 0 && ((int)dst & 0x7) == 0) {
/* 19 */         MemoryUtil.memCopyAligned(src, dst, (int)bytes & 0x1FF);
/*    */       } else {
/*    */         
/* 22 */         MemoryUtil.UNSAFE.copyMemory(src, dst, bytes);
/*    */       } 
/*    */     } else {
/*    */       
/* 26 */       LibCString.nmemcpy(dst, src, bytes);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\system\MultiReleaseMemCopy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */