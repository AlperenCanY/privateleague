/*     */ package aoc.kingdoms.lukasz.events.outcome;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.map.civilization.Civilization;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class EventOutcome_Explode
/*     */   extends EventOutcome
/*     */ {
/*     */   public String civTAG;
/*     */   
/*     */   public EventOutcome_Explode(String civTAG) {
/*  18 */     this.civTAG = civTAG;
/*     */   }
/*     */   
/*     */   public class ExplodeProvince {
/*     */     public int civID;
/*     */     public int provinceID;
/*     */     
/*     */     public ExplodeProvince(int civID, int provinceID) {
/*  26 */       this.civID = civID;
/*  27 */       this.provinceID = provinceID;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateCiv(int iCivID, int bonus_duration) {
/*     */     try {
/*  34 */       int civID = Game.getCivID(this.civTAG);
/*     */       
/*  36 */       if (civID > 0) {
/*  37 */         Civilization civ = Game.getCiv(civID);
/*     */         
/*  39 */         if (civ.getNumOfProvinces() > 1) {
/*  40 */           List<ExplodeProvince> explode = new ArrayList<>();
/*     */           int i;
/*  42 */           for (i = 0; i < civ.getNumOfProvinces(); i++) {
/*  43 */             if (civ.getProvinceID(i) != civ.getCapitalProvinceID()) {
/*     */ 
/*     */ 
/*     */               
/*  47 */               int bestID = -1;
/*     */               
/*  49 */               for (int k = 0; k < (Game.getProvince(civ.getProvinceID(i))).iCoresSize; k++) {
/*  50 */                 if (Game.getProvince(civ.getProvinceID(i)).getCore(k) != civID && Game.getCiv(Game.getProvince(civ.getProvinceID(i)).getCore(k)).getNumOfProvinces() == 0) {
/*  51 */                   bestID = Math.max(bestID, Game.getProvince(civ.getProvinceID(i)).getCore(k));
/*     */                 }
/*     */               } 
/*     */               
/*  55 */               if (bestID > 0) {
/*  56 */                 explode.add(new ExplodeProvince(bestID, civ.getProvinceID(i)));
/*     */               }
/*     */             } 
/*     */           } 
/*  60 */           for (i = explode.size() - 1; i >= 0; i--) {
/*  61 */             Game.getProvince(((ExplodeProvince)explode.get(i)).provinceID).setCivID(((ExplodeProvince)explode.get(i)).civID);
/*     */           }
/*     */           
/*  64 */           List<Integer> civs = new ArrayList<>();
/*     */           int j;
/*  66 */           for (j = explode.size() - 1; j >= 0; j--) {
/*  67 */             if (!civs.contains(Integer.valueOf(((ExplodeProvince)explode.get(j)).civID))) {
/*  68 */               civs.add(Integer.valueOf(((ExplodeProvince)explode.get(j)).civID));
/*     */             }
/*     */           } 
/*     */           
/*  72 */           for (j = 0; j < civs.size(); j++) {
/*  73 */             if (Game.getCiv(((Integer)civs.get(j)).intValue()).getPuppetOfCivID() != ((Integer)civs.get(j)).intValue()) {
/*  74 */               Game.getCiv(((Integer)civs.get(j)).intValue()).setPuppetOfCivID(((Integer)civs.get(j)).intValue());
/*     */             }
/*     */             
/*  77 */             if (Game.getProvince(Game.getCiv(((Integer)civs.get(j)).intValue()).getCapitalProvinceID()).getCivID() == ((Integer)civs.get(j)).intValue()) {
/*  78 */               Game.getCiv(((Integer)civs.get(j)).intValue()).setCapitalProvinceID(Game.getCiv(((Integer)civs.get(j)).intValue()).getCapitalProvinceID());
/*     */             }
/*  80 */             else if (Game.getCiv(((Integer)civs.get(j)).intValue()).getCapitalProvinceID() < 0 || Game.getProvince(Game.getCiv(((Integer)civs.get(j)).intValue()).getCapitalProvinceID()).getCivID() != ((Integer)civs.get(j)).intValue()) {
/*  81 */               Game.getCiv(((Integer)civs.get(j)).intValue()).moveCapital_ToLargestProvince();
/*     */             } 
/*     */             
/*  84 */             (Game.getCiv(((Integer)civs.get(j)).intValue())).fGold = Math.max((Game.getCiv(((Integer)civs.get(j)).intValue())).fGold, GameValues.events.EVENT_EXPLODE_MIN_GOLD);
/*  85 */             (Game.getCiv(((Integer)civs.get(j)).intValue())).fLegacy = Math.max((Game.getCiv(((Integer)civs.get(j)).intValue())).fLegacy, GameValues.events.EVENT_EXPLODE_MIN_LEGACY);
/*  86 */             (Game.getCiv(((Integer)civs.get(j)).intValue())).fManpower = Math.max((Game.getCiv(((Integer)civs.get(j)).intValue())).fManpower, GameValues.events.EVENT_EXPLODE_MIN_MANPOWER);
/*     */             
/*  88 */             if (civ.getResearchedTechnologies() > Game.getCiv(((Integer)civs.get(j)).intValue()).getResearchedTechnologies()) {
/*  89 */               for (int a = 0; a < TechnologyTree.iTechnologySize; a++) {
/*  90 */                 if (civ.getTechResearched(a)) {
/*  91 */                   Game.getCiv(((Integer)civs.get(j)).intValue()).addTechnology(a, false);
/*     */                 }
/*     */               } 
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*  98 */     } catch (Exception ex) {
/*  99 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String getStringLeft() {
/* 105 */     return Game.lang.get("RevolutionaryMovements");
/*     */   }
/*     */ 
/*     */   
/*     */   public String getStringRight() {
/* 110 */     return "";
/*     */   }
/*     */ 
/*     */   
/*     */   public int getImage() {
/* 115 */     return Images.revolutionRisk;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\outcome\EventOutcome_Explode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */