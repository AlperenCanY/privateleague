/*    */ package aoc.kingdoms.lukasz.jakowski.AI;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.AI.Diplomacy.AI_PrepareForWar_Data;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AI_CivDiplomacy
/*    */ {
/* 13 */   public List<AI_PrepareForWar_Data> w = new ArrayList<>();
/*    */ 
/*    */   
/* 16 */   public List<AI_PrepareForWar_Data> p = new ArrayList<>();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean addPrepareForWar(int onCivID) {
/* 26 */     for (int i = this.w.size() - 1; i >= 0; i--) {
/* 27 */       if (((AI_PrepareForWar_Data)this.w.get(i)).c == onCivID) {
/* 28 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 32 */     this.w.add(new AI_PrepareForWar_Data(onCivID, Game_Calendar.TURN_ID + Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_TURNS_MIN + Game.oR.nextInt(Game.aiValuesDiplomacy.AI_PREPARE_FOR_WAR_TURNS_RANDOM)));
/*    */     
/* 34 */     return true;
/*    */   }
/*    */   
/*    */   public boolean isPreparingForWarWithCivID(int onCivID) {
/* 38 */     for (int i = this.w.size() - 1; i >= 0; i--) {
/* 39 */       if (((AI_PrepareForWar_Data)this.w.get(i)).c == onCivID) {
/* 40 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 44 */     return false;
/*    */   }
/*    */   
/*    */   public void clearPrepareForWar() {
/* 48 */     this.w.clear();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean addPrepareForAlliance(int onCivID) {
/* 54 */     for (int i = this.p.size() - 1; i >= 0; i--) {
/* 55 */       if (((AI_PrepareForWar_Data)this.p.get(i)).c == onCivID) {
/* 56 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 60 */     this.p.add(new AI_PrepareForWar_Data(onCivID, Game_Calendar.TURN_ID + Game.aiValuesDiplomacy.AI_FIND_ALLY_EXPIRE));
/*    */     
/* 62 */     return true;
/*    */   }
/*    */   
/*    */   public void removePreparingForAllianceWithCivID(int onCivID) {
/* 66 */     for (int i = this.p.size() - 1; i >= 0; i--) {
/* 67 */       if (((AI_PrepareForWar_Data)this.p.get(i)).c == onCivID) {
/* 68 */         this.p.remove(i);
/*    */         return;
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public boolean isPreparingForAllianceWithCivID(int onCivID) {
/* 75 */     for (int i = this.p.size() - 1; i >= 0; i--) {
/* 76 */       if (((AI_PrepareForWar_Data)this.p.get(i)).c == onCivID) {
/* 77 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 81 */     return false;
/*    */   }
/*    */   
/*    */   public void clearPrepareForAlliance() {
/* 85 */     this.p.clear();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\AI_CivDiplomacy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */