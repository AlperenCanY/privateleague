/*    */ package aoc.kingdoms.lukasz.units;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.zOther.XY;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class Path
/*    */ {
/* 10 */   public List<XY> pathPoints = new ArrayList<>();
/*    */   
/*    */   public int moveToPosX;
/*    */   public int moveToPosY;
/*    */   
/*    */   public Path(int posX, int posY, int toPosX, int toPosY) {
/* 16 */     this.moveToPosX = toPosX;
/* 17 */     this.moveToPosY = toPosY;
/*    */     
/* 19 */     int diffX = toPosX - posX;
/* 20 */     int diffY = toPosY - posY;
/*    */ 
/*    */     
/* 23 */     this.pathPoints.add(new XY(toPosX, toPosY));
/*    */   }
/*    */   
/*    */   public void update(int i) {}
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukas\\units\Path.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */