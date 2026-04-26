/*    */ package aoc.kingdoms.lukasz.map.civilization.data;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class Civilization_Cores
/*    */ {
/* 10 */   public List<Integer> provinces = new ArrayList<>();
/* 11 */   public int provincesSize = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public final void buildProvincesNonCore(int civID) {
/* 16 */     this.provinces.clear();
/* 17 */     this.provincesSize = 0;
/*    */     
/* 19 */     for (int i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/* 20 */       if (!(Game.getProvince(Game.getCiv(civID).getProvinceID(i))).haveACore && (Game.getProvince(Game.getCiv(civID).getProvinceID(i))).coreCreation == null) {
/* 21 */         this.provinces.add(Integer.valueOf(Game.getCiv(civID).getProvinceID(i)));
/*    */       }
/*    */     } 
/*    */     
/* 25 */     this.provincesSize = this.provinces.size();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void addProvince(int provinceID) {
/* 31 */     if (this.provinces.contains(Integer.valueOf(provinceID))) {
/*    */       return;
/*    */     }
/*    */     
/* 35 */     this.provinces.add(Integer.valueOf(provinceID));
/* 36 */     this.provincesSize = this.provinces.size();
/*    */   }
/*    */   
/*    */   public final void removeProvince(int provinceID) {
/* 40 */     for (int i = 0; i < this.provincesSize; i++) {
/* 41 */       if (((Integer)this.provinces.get(i)).intValue() == provinceID) {
/* 42 */         this.provinces.remove(i);
/* 43 */         this.provincesSize = this.provinces.size();
/*    */         return;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void checkProvince(int provinceID, int civID) {
/* 52 */     if (Game.getProvince(provinceID).getCivID() != civID) {
/* 53 */       removeProvince(provinceID);
/*    */       
/*    */       return;
/*    */     } 
/* 57 */     if (!(Game.getProvince(provinceID)).haveACore) {
/* 58 */       if (this.provinces.contains(Integer.valueOf(provinceID))) {
/*    */         return;
/*    */       }
/*    */       
/* 62 */       this.provinces.add(Integer.valueOf(provinceID));
/* 63 */       this.provincesSize = this.provinces.size();
/*    */     } else {
/*    */       
/* 66 */       removeProvince(provinceID);
/*    */     } 
/*    */   }
/*    */   
/*    */   public final void checkProvince_Full(int provinceID, int civID) {
/* 71 */     if (Game.getProvince(provinceID).getCivID() != civID) {
/* 72 */       removeProvince(provinceID);
/*    */       
/*    */       return;
/*    */     } 
/* 76 */     if (!Game.getProvince(provinceID).haveACore(civID)) {
/* 77 */       if (this.provinces.contains(Integer.valueOf(provinceID))) {
/*    */         return;
/*    */       }
/*    */       
/* 81 */       this.provinces.add(Integer.valueOf(provinceID));
/* 82 */       this.provincesSize = this.provinces.size();
/*    */     } else {
/*    */       
/* 85 */       removeProvince(provinceID);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\data\Civilization_Cores.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */