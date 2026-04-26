/*    */ package aoc.kingdoms.lukasz.map.province.data;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.map.province.ProvincePopulation;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProvinceData_Population
/*    */ {
/* 11 */   private List<ProvincePopulation> p = new ArrayList<>();
/*    */ 
/*    */ 
/*    */   
/*    */   public List<ProvincePopulation> getPopulation() {
/* 16 */     return this.p;
/*    */   }
/*    */   
/*    */   public ProvincePopulation getPopulation(int i) {
/* 20 */     return this.p.get(i);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\data\ProvinceData_Population.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */