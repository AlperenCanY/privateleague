/*    */ package aoc.kingdoms.lukasz.map.moveUnits.other;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import com.badlogic.gdx.math.CatmullRomSpline;
/*    */ import com.badlogic.gdx.math.Vector;
/*    */ import com.badlogic.gdx.math.Vector2;
/*    */ 
/*    */ public class MoveUnits_BiggestCities_Siege
/*    */   extends MoveUnits_BiggestCities {
/*    */   public MoveUnits_BiggestCities_Siege(int nCivID, int iFromProvinceID, int iToProvinceID) {
/* 11 */     super(nCivID, iFromProvinceID, iToProvinceID);
/*    */   }
/*    */ 
/*    */   
/*    */   public void buildMoveUnitsLine(boolean updateAnimation) {
/* 16 */     buildAnimation(updateAnimation);
/*    */     
/* 18 */     this.iPrecision = 15 * this.iRouteSize;
/* 19 */     this.vPoints = new Vector2[this.iPrecision];
/* 20 */     Vector2[] dataSet = new Vector2[this.iRouteSize + 2];
/*    */     
/* 22 */     for (int i = 0; i < this.iRouteSize; i++) {
/* 23 */       dataSet[i + 1] = new Vector2(
/* 24 */           (Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftX, 
/* 25 */           -(Game.getProvince(((Integer)this.lRoute.get(i)).intValue())).iCenterShiftY);
/*    */     }
/*    */     
/* 28 */     dataSet[0] = new Vector2((
/* 29 */         (Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftX + getShiftPosXY()), 
/* 30 */         -((Game.getProvince(((Integer)this.lRoute.get(0)).intValue())).iCenterShiftY + getShiftPosXY()));
/*    */     
/* 32 */     dataSet[this.iRouteSize + 1] = new Vector2(
/* 33 */         (Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue())).iCenterShiftX, 
/* 34 */         -(Game.getProvince(((Integer)this.lRoute.get(this.iRouteSize - 1)).intValue())).iCenterShiftY);
/*    */     
/* 36 */     CatmullRomSpline<Vector2> oCatmull = new CatmullRomSpline((Vector[])dataSet, false);
/*    */     
/* 38 */     for (int j = 0; j < this.iPrecision; j++) {
/* 39 */       this.vPoints[j] = new Vector2();
/* 40 */       oCatmull.valueAt((Vector)this.vPoints[j], j / (this.iPrecision - 1.0F));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\moveUnits\other\MoveUnits_BiggestCities_Siege.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */