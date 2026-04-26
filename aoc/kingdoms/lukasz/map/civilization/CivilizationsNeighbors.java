/*     */ package aoc.kingdoms.lukasz.map.civilization;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.province.Province;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class CivilizationsNeighbors
/*     */ {
/*  12 */   public List<CivNeighbor> civs = new ArrayList<>();
/*  13 */   public int civsSize = 0;
/*     */   
/*     */   public class CivNeighbor {
/*     */     public int civID;
/*     */     public boolean byLand;
/*     */     
/*     */     public CivNeighbor() {}
/*     */     
/*     */     public CivNeighbor(int civID, boolean byLand) {
/*  22 */       this.civID = civID;
/*  23 */       this.byLand = byLand;
/*     */     }
/*     */   }
/*     */   
/*     */   public final void buildNeighbors(int civID) {
/*  28 */     this.civs.clear();
/*  29 */     this.civsSize = 0;
/*     */     
/*  31 */     (Game.getCiv(civID)).haveAccessSea = false;
/*     */     
/*     */     try {
/*  34 */       for (int i = 0; i < Game.getCiv(civID).getNumOfProvinces(); i++) {
/*  35 */         int provinceID = Game.getCiv(civID).getProvinceID(i);
/*     */         
/*  37 */         if (provinceID >= 0) {
/*  38 */           addLandNeighbors(Game.getProvince(provinceID), civID);
/*  39 */           addSeaNeighbors(Game.getProvince(provinceID), civID);
/*     */         } 
/*     */       } 
/*  42 */     } catch (Exception ex) {
/*  43 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/*  46 */     this.civsSize = this.civs.size();
/*     */   }
/*     */   
/*     */   private void addLandNeighbors(Province province, int civID) {
/*  50 */     int numNeighbors = province.getNeighboringProvincesSize();
/*     */     
/*  52 */     for (int j = 0; j < numNeighbors; j++) {
/*  53 */       int neighborCivID = Game.getProvince(province.getNeighboringProvinces(j)).getCivID();
/*     */       
/*  55 */       if (neighborCivID > 0 && neighborCivID != civID) {
/*  56 */         addCiv(neighborCivID, true);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private void addSeaNeighbors(Province province, int civID) {
/*  62 */     int numSeaNeighbors = province.getNeighboringSeaProvincesSize();
/*     */     
/*  64 */     for (int j = 0; j < numSeaNeighbors; j++) {
/*  65 */       int seaNeighborID = province.getNeighboringSeaProvinces(j);
/*  66 */       Province seaProvince = Game.getProvince(seaNeighborID);
/*     */       
/*  68 */       if (seaProvince.getLevelOfPort() == -2) {
/*  69 */         (Game.getCiv(civID)).haveAccessSea = true;
/*     */       }
/*     */       
/*  72 */       int numLandNeighbors = seaProvince.getNeighboringProvincesSize();
/*  73 */       for (int k = 0; k < numLandNeighbors; k++) {
/*  74 */         int landNeighborID = seaProvince.getNeighboringProvinces(k);
/*  75 */         int landNeighborCivID = Game.getProvince(landNeighborID).getCivID();
/*     */         
/*  77 */         if (landNeighborCivID > 0 && landNeighborCivID != civID && !Game.getProvince(landNeighborID).getSeaProvince()) {
/*  78 */           addCiv(landNeighborCivID, false);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isNeighbor(int civID) {
/*  85 */     return this.civs.contains(Integer.valueOf(civID));
/*     */   }
/*     */   
/*     */   public void addCiv(int civID, boolean byLand) {
/*  89 */     for (int i = this.civs.size() - 1; i >= 0; i--) {
/*  90 */       if (((CivNeighbor)this.civs.get(i)).civID == civID) {
/*  91 */         ((CivNeighbor)this.civs.get(i)).byLand = (((CivNeighbor)this.civs.get(i)).byLand || byLand);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/*  96 */     this.civs.add(new CivNeighbor(civID, byLand));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void logCivNeighbors(int civID) {
/* 102 */     CFG.LOG("CivNeighbors: " + Game.getCiv(civID).getCivName() + " -> " + this.civsSize);
/*     */     
/* 104 */     for (int i = 0; i < this.civsSize; i++)
/* 105 */       CFG.LOG("Neighbor: " + Game.getCiv(((CivNeighbor)this.civs.get(i)).civID).getCivName()); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\civilization\CivilizationsNeighbors.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */