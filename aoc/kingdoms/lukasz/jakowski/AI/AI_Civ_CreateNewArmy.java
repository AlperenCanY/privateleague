/*    */ package aoc.kingdoms.lukasz.jakowski.AI;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.AI.Army.AI_CreateNewArmy_Task;
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AI_Civ_CreateNewArmy
/*    */ {
/* 13 */   public List<AI_CreateNewArmy_Task> cNA = new ArrayList<>();
/*    */ 
/*    */ 
/*    */   
/*    */   public final void runCreateNewArmy_Task(int civID) {
/* 18 */     for (int i = 0; i < this.cNA.size(); i++) {
/* 19 */       if (runCreateNewArmy_Task(civID, i)) {
/* 20 */         i--;
/*    */       
/*    */       }
/* 23 */       else if (((AI_CreateNewArmy_Task)this.cNA.get(i)).t < Game_Calendar.TURN_ID) {
/* 24 */         this.cNA.remove(i--);
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public final void runCreateNewArmy_Expired(int civID) {
/* 30 */     for (int i = 0; i < this.cNA.size(); i++) {
/* 31 */       if (((AI_CreateNewArmy_Task)this.cNA.get(i)).t < Game_Calendar.TURN_ID) {
/* 32 */         this.cNA.remove(i--);
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   public final boolean runCreateNewArmy_Task(int civID, int id) {
/*    */     try {
/* 39 */       if (((AI_CreateNewArmy_Task)this.cNA.get(id)).recruitArmy(civID)) {
/* 40 */         this.cNA.remove(id);
/* 41 */         return true;
/*    */       } 
/* 43 */     } catch (Exception ex) {
/* 44 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */     
/* 47 */     return false;
/*    */   }
/*    */   
/*    */   public int createNewArmy_RegimentsLeft() {
/* 51 */     int out = 0;
/*    */     
/* 53 */     for (int i = this.cNA.size() - 1; i >= 0; i--) {
/* 54 */       out += ((AI_CreateNewArmy_Task)this.cNA.get(i)).rL;
/*    */     }
/*    */     
/* 57 */     return out;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getCreateNewArmy_RegimentsInQueue(String armyKey) {
/* 63 */     int out = 0;
/*    */     
/* 65 */     for (int i = this.cNA.size() - 1; i >= 0; i--) {
/* 66 */       if (((AI_CreateNewArmy_Task)this.cNA.get(i)).key.equals(armyKey)) {
/* 67 */         out += ((AI_CreateNewArmy_Task)this.cNA.get(i)).rL;
/*    */       }
/*    */     } 
/*    */     
/* 71 */     return out;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\AI\AI_Civ_CreateNewArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */