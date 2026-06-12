/*    */ package aoc.kingdoms.lukasz.units;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UnitsManager
/*    */ {
/*    */   public UnitType templar;
/*    */   public UnitType unitSheep;
/*    */   private List<MoveUnitInDirection> moveUnit;
/*    */   
/*    */   public UnitsManager() {
/* 69 */     this.moveUnit = new ArrayList<>();
/*    */     initMoveUnit();
/*    */     loadUnits();
/*    */   }
/*    */   
/*    */   public final void initTestUnits() {}
/*    */   
/*    */   public final void loadUnits() {
/*    */     this.templar = new UnitType_Templar();
/*    */     this.unitSheep = new UnitType_Sheep();
/*    */   }
/*    */   
/*    */   public final void tempUpdateUnits() {}
/*    */   
/*    */   public final void tempDrawUnits(SpriteBatch oSB) {}
/*    */   
/*    */   public final void initMoveUnit() {}
/*    */   
/*    */   public static interface MoveUnitInDirection {
/*    */     void moveUnit(int param1Int);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukas\\units\UnitsManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */