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


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\org\lwjgl\system\windows\WindowsUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */