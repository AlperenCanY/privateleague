/*    */ package aoc.kingdoms.lukasz.jakowski;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class Region
/*    */ {
/*    */   private List<Integer> lProvinces;
/*  9 */   private int iProvincesSize = 0;
/*    */   private int iMinX;
/*    */   private int iMaxX;
/*    */   private int iMinY;
/*    */   private int iMaxY;
/*    */   private boolean belowZero = false;
/*    */   
/*    */   public Region() {
/* 17 */     this.lProvinces = new ArrayList<>();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final void addProvince(int nProvinceID) {
/* 23 */     this.lProvinces.add(Integer.valueOf(nProvinceID));
/*    */   }
/*    */   
/*    */   public final void removeProvince(int i) {
/* 27 */     this.lProvinces.remove(i);
/* 28 */     this.iProvincesSize = this.lProvinces.size();
/*    */   }
/*    */   
/*    */   public final void buildRegionBounds() {
/* 32 */     if (this.lProvinces.size() > 0) {
/* 33 */       this.iMinX = Game.getProvince(((Integer)this.lProvinces.get(0)).intValue()).getMinX();
/* 34 */       this.iMaxX = Game.getProvince(((Integer)this.lProvinces.get(0)).intValue()).getMaxX();
/* 35 */       this.iMinY = Game.getProvince(((Integer)this.lProvinces.get(0)).intValue()).getMinY();
/* 36 */       this.iMaxY = Game.getProvince(((Integer)this.lProvinces.get(0)).intValue()).getMaxY();
/*    */       
/* 38 */       this.iProvincesSize = this.lProvinces.size();
/*    */       
/* 40 */       for (int i = 1; i < this.iProvincesSize; i++) {
/* 41 */         if (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMinX() < this.iMinX) {
/* 42 */           this.iMinX = Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMinX();
/*    */         }
/*    */         
/* 45 */         if (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMaxX() > this.iMaxX) {
/* 46 */           this.iMaxX = Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMaxX();
/*    */         }
/*    */         
/* 49 */         if (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMinY() < this.iMinY) {
/* 50 */           this.iMinY = Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMinY();
/*    */         }
/*    */         
/* 53 */         if (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMaxY() > this.iMaxY) {
/* 54 */           this.iMaxY = Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getMaxY();
/*    */         }
/*    */       } 
/*    */ 
/*    */       
/* 59 */       this.belowZero = (this.iMinX < 0);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final int getProvince(int i) {
/* 66 */     return ((Integer)this.lProvinces.get(i)).intValue();
/*    */   }
/*    */   
/*    */   public final int getProvincesSize() {
/* 70 */     return this.iProvincesSize;
/*    */   }
/*    */   
/*    */   public final int getProvincesSize2() {
/* 74 */     return this.lProvinces.size();
/*    */   }
/*    */   
/*    */   public final int getMinX() {
/* 78 */     return this.iMinX;
/*    */   }
/*    */   
/*    */   public final int getMaxX() {
/* 82 */     return this.iMaxX;
/*    */   }
/*    */   
/*    */   public final int getMinY() {
/* 86 */     return this.iMinY;
/*    */   }
/*    */   
/*    */   public final int getMaxY() {
/* 90 */     return this.iMaxY;
/*    */   }
/*    */   
/*    */   public final boolean getBelowZero() {
/* 94 */     return this.belowZero;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Region.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */