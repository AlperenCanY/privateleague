/*     */ package aoc.kingdoms.lukasz.events.outcome;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.List;
/*     */ 
/*     */ public class EventOutcome_AnnexedProvincesByCivFromCiv
/*     */   extends EventOutcome
/*     */ {
/*     */   public String sFromCivTAG;
/*     */   public String byCivTAG;
/*     */   public List<Integer> lProvinces;
/*     */   
/*     */   public EventOutcome_AnnexedProvincesByCivFromCiv(String byCivTAG, String sFromCivTAG, List<Integer> nProvinces) {
/*  19 */     this.byCivTAG = byCivTAG;
/*  20 */     this.sFromCivTAG = sFromCivTAG;
/*  21 */     this.lProvinces = nProvinces;
/*     */     
/*  23 */     for (int i = this.lProvinces.size() - 1; i >= 0; i--) {
/*  24 */       if (((Integer)this.lProvinces.get(i)).intValue() < 0 || ((Integer)this.lProvinces.get(i)).intValue() >= Game.getProvincesSize()) {
/*  25 */         this.lProvinces.remove(i);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateCiv(int iCivID, int bonus_duration) {
/*     */     try {
/*  33 */       int annexByCivID = Game.getCivID(this.byCivTAG);
/*  34 */       int annexFromCivID = Game.getCivID(this.sFromCivTAG);
/*     */       
/*  36 */       if (annexByCivID > 0 && annexFromCivID > 0) {
/*  37 */         int i; for (i = this.lProvinces.size() - 1; i >= 0; i--) {
/*  38 */           if (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getCivID() == annexFromCivID) {
/*  39 */             Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).setCivID(annexByCivID);
/*  40 */             Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).addCore(annexByCivID);
/*     */           } 
/*     */         } 
/*     */         
/*  44 */         for (i = this.lProvinces.size() - 1; i >= 0; i--) {
/*  45 */           if (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getCivID() == annexByCivID) {
/*  46 */             for (int j = Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getArmySize() - 1; j >= 0; j--) {
/*  47 */               if (!DiplomacyManager.isAlly(annexByCivID, (Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getArmy(j)).civID)) {
/*  48 */                 ArmyDivision tArmy = Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getArmy(j);
/*     */                 
/*  50 */                 Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).removeArmy(j);
/*     */                 
/*  52 */                 if (tArmy.civID > 0 && Game.getCiv(tArmy.civID).getCapitalProvinceID() >= 0 && Game.getProvince(Game.getCiv(tArmy.civID).getCapitalProvinceID()).getCivID() == tArmy.civID) {
/*  53 */                   Game.getProvince(Game.getCiv(tArmy.civID).getCapitalProvinceID()).addArmy(tArmy);
/*     */                 }
/*     */               } 
/*     */             } 
/*     */           }
/*     */         } 
/*     */         
/*  60 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(annexByCivID);
/*  61 */         Game.gameThread.addCivUpdateTotalIncomePerMonth(annexFromCivID);
/*     */         
/*  63 */         if (annexByCivID == Game.player.iCivID) {
/*  64 */           InGame_Info.iCivID = annexByCivID;
/*  65 */           InGame_Info.iCivID2 = annexFromCivID;
/*     */           
/*  67 */           Game.menuManager.rebuildInGame_Info(Game.lang.get("AcceptedOurUltimatum"), Game.getCiv(annexByCivID).getCivName() + " - " + Game.getCiv(annexFromCivID).getCivName());
/*  68 */           InGame_Info.imgID = Images.infoDiplomacy;
/*     */         } 
/*     */       } 
/*  71 */     } catch (Exception ex) {
/*  72 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getStringLeft() {
/*  80 */     return Game.lang.getCiv(this.byCivTAG) + ", " + Game.lang.get("Annexation") + ": ";
/*     */   }
/*     */ 
/*     */   
/*     */   public String getStringRight() {
/*  85 */     String out = "";
/*     */     
/*  87 */     int annexCivID = Game.getCivID(this.sFromCivTAG);
/*     */     
/*  89 */     for (int i = 0; i < this.lProvinces.size(); i++) {
/*  90 */       if (((Integer)this.lProvinces.get(i)).intValue() >= 0 && ((Integer)this.lProvinces.get(i)).intValue() < Game.getProvincesSize() && 
/*  91 */         Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getCivID() == annexCivID) {
/*  92 */         out = out + Game.getProvince(((Integer)this.lProvinces.get(i)).intValue()).getProvinceName() + ((i == this.lProvinces.size() - 1) ? "" : ", ");
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  97 */     if (out.length() > 0) {
/*  98 */       return out;
/*     */     }
/*     */     
/* 101 */     return Game.lang.get("None");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getImage() {
/* 107 */     return Images.provinces;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_AnnexedProvincesByCivFromCiv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */