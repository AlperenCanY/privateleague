/*    */ package aoc.kingdoms.lukasz.jakowski.AI;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AI_Civ
/*    */ {
/* 14 */   public float army_First = 1.1F;
/*    */ 
/*    */   
/* 17 */   public float army_Second = 0.9F;
/*    */ 
/*    */   
/* 20 */   public float army_Third = 0.75F;
/*    */ 
/*    */   
/* 23 */   public float army_Fourth = 0.75F;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 28 */   public float regimentsLimit_UseMax_Perc = 1.25F;
/*    */   
/* 30 */   public float armies_FirstLine_Perc = 0.8F;
/* 31 */   public float armies_FlankLine_Perc = 0.2F;
/*    */   
/* 33 */   public int armies_SiegeWeaponPerSupportUnits = 10;
/* 34 */   public int armies_SiegeWeapon_Max = 1;
/*    */ 
/*    */ 
/*    */   
/*    */   public AI_Civ() {
/* 39 */     buildPersonality();
/*    */   }
/*    */   
/*    */   public final void buildPersonality() {}
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\AI\AI_Civ.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */