/*    */ package META-INF.versions.9.org.lwjgl.system;
/*    */ 
/*    */ import java.nio.charset.StandardCharsets;
/*    */ import org.lwjgl.system.APIUtil;
/*    */ import org.lwjgl.system.MemoryUtil;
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
/*    */ final class MultiReleaseTextDecoding
/*    */ {
/*    */   static {
/* 23 */     APIUtil.apiLog("Java 9 text decoding enabled");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static String decodeUTF8(long source, int length) {
/* 31 */     if (length <= 0) {
/* 32 */       return "";
/*    */     }
/*    */     
/* 35 */     byte[] bytes = (length <= MemoryUtil.ARRAY_TLC_SIZE) ? MemoryUtil.ARRAY_TLC_BYTE.get() : new byte[length];
/* 36 */     MemoryUtil.memByteBuffer(source, length).get(bytes, 0, length);
/* 37 */     return new String(bytes, 0, length, StandardCharsets.UTF_8);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\META-INF\versions\9\org\lwjgl\system\MultiReleaseTextDecoding.class
 * Java compiler version: 9 (53.0)
 * JD-Core Version:       1.1.3
 */