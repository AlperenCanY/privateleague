/*    */ package aoc.kingdoms.lukasz.units;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UnitType_Sheep
/*    */   extends UnitType
/*    */ {
/*    */   public void initUnit() {
/*  9 */     this.animations_Walk.add(new Animation_Unit("gfx/units/Sheep/walk.png", 30, 30, new Hitbox(3, 7, 28, 36), 64));
/* 10 */     this.animations_Idle.add(new Animation_Unit("gfx/units/Sheep/die.png", 30, 30, new Hitbox(3, 7, 28, 36), 64));
/*    */     
/* 12 */     this.unitSpeed = 0.48F;
/* 13 */     this.maxHP = 65;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukas\\units\UnitType_Sheep.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */