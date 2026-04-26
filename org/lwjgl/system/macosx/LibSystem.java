/*    */ package org.lwjgl.system.macosx;
/*    */ 
/*    */ import org.lwjgl.system.Library;
/*    */ import org.lwjgl.system.SharedLibrary;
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
/*    */ public final class LibSystem
/*    */ {
/*    */   private LibSystem() {
/* 20 */     throw new UnsupportedOperationException();
/*    */   }
/*    */   
/* 23 */   private static final SharedLibrary SYSTEM = Library.loadNative(LibSystem.class, "org.lwjgl", "System");
/*    */ 
/*    */   
/*    */   public static SharedLibrary getLibrary() {
/* 27 */     return SYSTEM;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\macosx\LibSystem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */