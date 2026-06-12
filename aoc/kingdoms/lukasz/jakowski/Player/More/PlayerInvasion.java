/*     */ package aoc.kingdoms.lukasz.jakowski.Player.More;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyInvasion;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class PlayerInvasion
/*     */ {
/*  12 */   public List<ArmyInvasion> invasions = new ArrayList<>();
/*  13 */   public int invasionsSize = 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean addInvasion(int paramInt) {
/*  20 */     if (Game.invasionArmyProvincesSize == 0) {
/*  21 */       return false;
/*     */     }
/*     */     
/*  24 */     if (InGame_ProvinceArmy.sActiveKEY == null) {
/*  25 */       return false;
/*     */     }
/*     */     
/*  28 */     if (Game.findArmy_FullCheck(paramInt, InGame_ProvinceArmy.sActiveKEY) == null) {
/*  29 */       return false;
/*     */     }
/*     */     
/*  32 */     for (byte b = 0; b < this.invasionsSize; b++) {
/*  33 */       if (((ArmyInvasion)this.invasions.get(b)).armyKey.equals(InGame_ProvinceArmy.sActiveKEY)) {
/*  34 */         ((ArmyInvasion)this.invasions.get(b)).lProvinces = Game.invasionArmyProvinces;
/*  35 */         return false;
/*     */       } 
/*     */     } 
/*     */     
/*  39 */     this.invasions.add(new ArmyInvasion(paramInt, InGame_ProvinceArmy.sActiveKEY, Game.invasionArmyProvinces));
/*  40 */     this.invasionsSize = this.invasions.size();
/*     */ 
/*     */     
/*  43 */     return true;
/*     */   }
/*     */   
/*     */   public final boolean removeInvasion(String paramString) {
/*  47 */     for (byte b = 0; b < this.invasionsSize; b++) {
/*  48 */       if (((ArmyInvasion)this.invasions.get(b)).armyKey.equals(paramString)) {
/*  49 */         this.invasions.remove(b);
/*  50 */         this.invasionsSize = this.invasions.size();
/*  51 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/*  55 */     return false;
/*     */   }
/*     */   
/*     */   public final boolean haveInvasionPlan(String paramString) {
/*  59 */     for (byte b = 0; b < this.invasionsSize; b++) {
/*  60 */       if (((ArmyInvasion)this.invasions.get(b)).armyKey.equals(paramString)) {
/*  61 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  65 */     return false;
/*     */   }
/*     */   
/*     */   public final boolean transferInvasion(String paramString1, String paramString2) {
/*  69 */     if (paramString1 == null || paramString2 == null || paramString1.equals(paramString2)) {
/*  70 */       return false;
/*     */     }
/*     */     
/*  73 */     for (byte b = 0; b < this.invasionsSize; b++) {
/*  74 */       if (((ArmyInvasion)this.invasions.get(b)).armyKey.equals(paramString1)) {
/*  75 */         ((ArmyInvasion)this.invasions.get(b)).armyKey = paramString2;
/*  76 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/*  80 */     return false;
/*     */   }
/*     */   
/*     */   public final int getInvasionPlan_NumOfProvinces(String paramString) {
/*  84 */     for (byte b = 0; b < this.invasionsSize; b++) {
/*  85 */       if (((ArmyInvasion)this.invasions.get(b)).armyKey.equals(paramString)) {
/*  86 */         return ((ArmyInvasion)this.invasions.get(b)).lProvinces.size();
/*     */       }
/*     */     } 
/*     */     
/*  90 */     return 0;
/*     */   }
/*     */   
/*     */   public final boolean moveInvasion(String paramString) {
/*  94 */     for (byte b = 0; b < this.invasionsSize; b++) {
/*  95 */       if (((ArmyInvasion)this.invasions.get(b)).armyKey.equals(paramString)) {
/*  96 */         if (!((ArmyInvasion)this.invasions.get(b)).invasionMoveArmy(Game.player.iCivID)) {
/*  97 */           this.invasions.remove(b);
/*  98 */           this.invasionsSize = this.invasions.size();
/*     */         } 
/* 100 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 104 */     return false;
/*     */   }
/*     */   
/*     */   public final void clearInvasions() {
/* 108 */     this.invasions.clear();
/* 109 */     this.invasionsSize = 0;
/*     */   }
/*     */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\Player\More\PlayerInvasion.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */