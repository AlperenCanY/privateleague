/*    */ package aoc.kingdoms.lukasz.units;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UnitType_Templar
/*    */   extends UnitType
/*    */ {
/*    */   public void initUnit() {
/* 11 */     this.animations_Idle.add(new Animation_Unit("gfx/units/Templar/idle.png", 42, 42, new Hitbox(7, 3, 28, 36), 64));
/* 12 */     this.animations_Idle.add(new Animation_Unit("gfx/units/Templar/idle1.png", 42, 42, new Hitbox(7, 3, 28, 36), 64));
/* 13 */     this.animations_Idle.add(new Animation_Unit("gfx/units/Templar/idle2.png", 42, 42, new Hitbox(7, 3, 28, 36), 64));
/*    */     
/* 15 */     this.animations_Walk.add(new Animation_Unit("gfx/units/Templar/walk.png", 44, 44, new Hitbox(8, 4, 28, 36), 48));
/*    */     
/* 17 */     this.unitSpeed = 1.14F;
/* 18 */     this.maxHP = 100;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukas\\units\UnitType_Templar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */