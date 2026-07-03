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


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\province\data\ProvinceData_Population.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */