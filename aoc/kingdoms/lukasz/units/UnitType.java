/*    */ package aoc.kingdoms.lukasz.units;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class UnitType
/*    */ {
/*  8 */   protected List<Animation_Unit> animations_Idle = new ArrayList<>();
/*  9 */   protected List<Animation_Unit> animations_Walk = new ArrayList<>();
/*    */   
/* 11 */   protected int maxHP = 100;
/* 12 */   protected float unitSpeed = 1.0F;
/*    */ 
/*    */ 
/*    */   
/*    */   public UnitType() {
/* 17 */     initUnit();
/*    */   }
/*    */ 
/*    */   
/*    */   public void initUnit() {}
/*    */ 
/*    */   
/*    */   public Animation_Unit getAnimation_Idle(int i) {
/* 25 */     return this.animations_Idle.get(i);
/*    */   }
/*    */   
/*    */   public Animation_Unit getAnimation_Walk() {
/* 29 */     return this.animations_Walk.get(0);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public final float getUnitSpeed() {
/* 35 */     return this.unitSpeed;
/*    */   }
/*    */   
/*    */   public final int getMaxHP() {
/* 39 */     return this.maxHP;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukas\\units\UnitType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */