/*    */ package aoc.kingdoms.lukasz.jakowski.AI.Army;
/*    */ 
/*    */ import java.util.Objects;
/*    */ 
/*    */ public class AI_MoveNoConnectionData
/*    */ {
/*    */   public int fromProvince;
/*    */   public int toProvince;
/*    */   
/*    */   public AI_MoveNoConnectionData(int fromProvince, int toProvince) {
/* 11 */     this.fromProvince = fromProvince;
/* 12 */     this.toProvince = toProvince;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 17 */     if (this == o) return true; 
/* 18 */     if (o == null || getClass() != o.getClass()) return false; 
/* 19 */     AI_MoveNoConnectionData that = (AI_MoveNoConnectionData)o;
/* 20 */     return (this.fromProvince == that.fromProvince && this.toProvince == that.toProvince);
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 25 */     return Objects.hash(new Object[] { Integer.valueOf(this.fromProvince), Integer.valueOf(this.toProvince) });
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\Army\AI_MoveNoConnectionData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */