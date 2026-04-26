/*    */ package org.lwjgl;
/*    */ 
/*    */ import org.lwjgl.system.APIUtil;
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
/*    */ public final class Version
/*    */ {
/*    */   public static final int VERSION_MAJOR = 3;
/*    */   public static final int VERSION_MINOR = 2;
/*    */   public static final int VERSION_REVISION = 3;
/* 19 */   public static final BuildType BUILD_TYPE = BuildType.STABLE;
/*    */ 
/*    */   
/* 22 */   private static final String version = String.valueOf(3) + '.' + '\002' + '.' + '\003' + BUILD_TYPE.postfix + ' ' + 
/*    */ 
/*    */     
/* 25 */     (String)APIUtil.apiGetManifestValue("Implementation-Version").orElse("SNAPSHOT");
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void main(String[] args) {
/* 31 */     System.out.println(getVersion());
/*    */   }
/*    */ 
/*    */   
/*    */   public static String getVersion() {
/* 36 */     return version;
/*    */   }
/*    */ 
/*    */   
/*    */   public enum BuildType
/*    */   {
/* 42 */     ALPHA("a"),
/*    */     
/* 44 */     BETA("b"),
/*    */     
/* 46 */     STABLE("");
/*    */     
/*    */     public final String postfix;
/*    */     
/*    */     BuildType(String postfix) {
/* 51 */       this.postfix = postfix;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\Version.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */