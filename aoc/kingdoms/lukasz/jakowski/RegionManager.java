/*    */ package aoc.kingdoms.lukasz.jakowski;
/*    */ 
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import com.badlogic.gdx.files.FileHandle;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class RegionManager
/*    */ {
/* 11 */   public List<Region> lRegions = new ArrayList<>();
/* 12 */   public int iRegionsSize = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public final void loadRegions() {
/* 17 */     this.lRegions.clear();
/* 18 */     this.iRegionsSize = 0;
/*    */     
/* 20 */     if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "ProvinceOptimizationRegions.txt").exists()) {
/* 21 */       FileHandle file = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "data/" + "ProvinceOptimizationRegions.txt");
/* 22 */       String text = file.readString();
/*    */       
/* 24 */       String[] sAllRegions = text.split("\n");
/*    */       
/* 26 */       List<Boolean> tempAdded = new ArrayList<>(); int i;
/* 27 */       for (i = 0; i < Game.getProvincesSize(); i++) {
/* 28 */         tempAdded.add(Boolean.valueOf(false));
/*    */       }
/*    */       
/* 31 */       for (i = 0; i < sAllRegions.length; i++) {
/* 32 */         String[] sRegion = sAllRegions[i].split(";");
/*    */         
/* 34 */         Region newRegion = new Region();
/*    */         int k;
/* 36 */         for (k = 0; k < sRegion.length; k++) {
/* 37 */           newRegion.addProvince(Integer.parseInt(sRegion[k]));
/*    */         }
/*    */         
/* 40 */         for (k = 0; k < sRegion.length; k++) {
/* 41 */           tempAdded.set(newRegion.getProvince(k), Boolean.valueOf(true));
/*    */         }
/*    */         
/* 44 */         this.lRegions.add(newRegion);
/* 45 */         ((Region)this.lRegions.get(i)).buildRegionBounds();
/*    */       } 
/*    */       
/* 48 */       Region tempRegionOfProvincesWithoutIDs = new Region();
/* 49 */       for (int j = 0; j < Game.getProvincesSize(); j++) {
/* 50 */         if (!((Boolean)tempAdded.get(j)).booleanValue()) {
/* 51 */           tempRegionOfProvincesWithoutIDs.addProvince(j);
/*    */         }
/*    */       } 
/* 54 */       if (tempRegionOfProvincesWithoutIDs.getProvincesSize2() > 0) {
/* 55 */         this.lRegions.add(tempRegionOfProvincesWithoutIDs);
/* 56 */         ((Region)this.lRegions.get(this.lRegions.size() - 1)).buildRegionBounds();
/*    */       } 
/*    */       
/* 59 */       this.iRegionsSize = this.lRegions.size();
/*    */     } else {
/*    */       
/* 62 */       Region newRegion = new Region();
/*    */       
/* 64 */       for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 65 */         newRegion.addProvince(i);
/*    */       }
/*    */       
/* 68 */       this.lRegions.add(newRegion);
/* 69 */       ((Region)this.lRegions.get(0)).buildRegionBounds();
/*    */       
/* 71 */       this.iRegionsSize = this.lRegions.size();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final int getRegionID(int nProvinceID) {
/* 78 */     for (int i = 0; i < this.iRegionsSize; i++) {
/* 79 */       for (int j = 0; j < ((Region)this.lRegions.get(i)).getProvincesSize(); j++) {
/* 80 */         if (((Region)this.lRegions.get(i)).getProvince(j) == nProvinceID) {
/* 81 */           return i;
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 86 */     Gdx.app.log("AoC", "REGION ERROR: " + nProvinceID);
/*    */     
/* 88 */     return 0;
/*    */   }
/*    */   
/*    */   public final void updateRegionsSize() {
/* 92 */     this.iRegionsSize = this.lRegions.size();
/*    */   }
/*    */   
/*    */   public final void disposeRegions() {
/* 96 */     this.lRegions.clear();
/* 97 */     this.iRegionsSize = 0;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\RegionManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */