/*    */ package META-INF.versions.9.org.lwjgl.system;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import org.lwjgl.system.APIUtil;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class CheckIntrinsics
/*    */ {
/*    */   static {
/* 15 */     APIUtil.apiLog("Java 9 check intrinsics enabled");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static int checkIndex(int index, int length) {
/* 22 */     return Objects.checkIndex(index, length);
/*    */   }
/*    */   
/*    */   public static int checkFromToIndex(int fromIndex, int toIndex, int length) {
/* 26 */     return Objects.checkFromToIndex(fromIndex, toIndex, length);
/*    */   }
/*    */   
/*    */   public static int checkFromIndexSize(int fromIndex, int size, int length) {
/* 30 */     return Objects.checkFromIndexSize(fromIndex, size, length);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\META-INF\versions\9\org\lwjgl\system\CheckIntrinsics.class
 * Java compiler version: 9 (53.0)
 * JD-Core Version:       1.1.3
 */