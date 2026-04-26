/*    */ package org.lwjgl.system.windows;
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
/*    */ public final class WindowsUtil
/*    */ {
/*    */   public static void windowsThrowException(String msg) {
/* 15 */     throw new RuntimeException(msg + " (error code = " + WinBase.getLastError() + ")");
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\windows\WindowsUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */