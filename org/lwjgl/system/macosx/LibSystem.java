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


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\org\lwjgl\system\macosx\LibSystem.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */