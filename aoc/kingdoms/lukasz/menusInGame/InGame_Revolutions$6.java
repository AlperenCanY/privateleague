/*    */ package aoc.kingdoms.lukasz.menusInGame;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect_Active;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ 
/*    */ class InGame_Revolutions$6 extends ButtonStatsRect_Active {
/*    */   int id;
/*    */   float lastValue;
/*    */   final InGame_Revolutions this$0;
/*    */   
/*    */   InGame_Revolutions$6(InGame_Revolutions paramInGame_Revolutions, String paramString, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
/* 15 */     super(paramString, paramInt1, paramInt2, paramInt3, paramInt4, paramInt5);
/* 16 */     this.this$0 = paramInGame_Revolutions;
/* 17 */     this.lastValue = -1.0F;
/*    */   }
/*    */   
/*    */   public String getTextToDraw() {
/* 21 */     float f = Game.revolutionManager.getDecreaseRevolutionaryRisk_CostGold(this.id);
/* 22 */     if (f != this.lastValue) {
/* 23 */       this.lastValue = f;
/* 24 */       setText(CFG.getPrecision2(f, 100));
/*    */     } 
/* 26 */     return super.getTextToDraw();
/*    */   }
/*    */   
/*    */   public void setCurrent(int paramInt) {
/* 30 */     this.id = paramInt;
/*    */   }
/*    */   
/*    */   public void actionElement() {
/* 34 */     int i = Game.getProvince(this.id).getCivID();
/* 35 */     if (Game.revolutionManager.decreaseRevolutionaryRisk(i, this.id)) {
/* 36 */       Game.menuManager.rebuildInGame_Revolutions_SavePos();
/*    */     }
/*    */   }
/*    */   
/*    */   protected Color getColor(boolean paramBoolean) {
/* 41 */     return Colors.getColorTopStatsRight(paramBoolean, getIsHovered());
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Revolutions$6.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */