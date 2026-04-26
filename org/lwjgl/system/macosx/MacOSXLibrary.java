/*    */ package org.lwjgl.system.macosx;
/*    */ 
/*    */ import org.lwjgl.system.APIUtil;
/*    */ import org.lwjgl.system.SharedLibrary;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class MacOSXLibrary
/*    */   extends SharedLibrary.Default
/*    */ {
/*    */   protected MacOSXLibrary(String name, long handle) {
/* 15 */     super(name, handle);
/*    */   }
/*    */   
/*    */   public static MacOSXLibrary getWithIdentifier(String bundleID) {
/* 19 */     APIUtil.apiLog("Loading library: " + bundleID);
/* 20 */     MacOSXLibraryBundle lib = MacOSXLibraryBundle.getWithIdentifier(bundleID);
/* 21 */     APIUtil.apiLog("\tSuccess");
/* 22 */     return lib;
/*    */   }
/*    */   
/*    */   public static MacOSXLibrary create(String name) {
/* 26 */     return name.endsWith(".framework") ? 
/* 27 */       MacOSXLibraryBundle.create(name) : new MacOSXLibraryDL(name);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\system\macosx\MacOSXLibrary.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */