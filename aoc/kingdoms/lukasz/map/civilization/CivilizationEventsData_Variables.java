/*    */ package aoc.kingdoms.lukasz.map.civilization;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CivilizationEventsData_Variables
/*    */ {
/* 14 */   public List<String> v = new ArrayList<>();
/*    */ 
/*    */ 
/*    */   
/*    */   public void addVariable(String sVariable) {
/* 19 */     for (int i = this.v.size() - 1; i >= 0; i--) {
/* 20 */       if (((String)this.v.get(i)).equals(sVariable)) {
/*    */         return;
/*    */       }
/*    */     } 
/*    */     
/* 25 */     this.v.add(sVariable);
/*    */   }
/*    */   
/*    */   public boolean hasVariable(String sVariable) {
/* 29 */     for (int i = this.v.size() - 1; i >= 0; i--) {
/* 30 */       if (((String)this.v.get(i)).equals(sVariable)) {
/* 31 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 35 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\CivilizationEventsData_Variables.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */