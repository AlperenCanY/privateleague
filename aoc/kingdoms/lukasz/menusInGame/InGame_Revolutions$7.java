/*    */ package aoc.kingdoms.lukasz.menusInGame;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect_Active;
/*    */ import java.util.List;
/*    */ 
/*    */ class InGame_Revolutions$7 extends ButtonStatsRect_Active {
/*    */   final InGame_Revolutions this$0;
/*    */   
/*    */   InGame_Revolutions$7(InGame_Revolutions paramInGame_Revolutions, String paramString, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5) {
/* 11 */     super(paramString, paramInt1, paramInt2, paramInt3, paramInt4, paramInt5);
/* 12 */     this.this$0 = paramInGame_Revolutions;
/*    */   }
/*    */   
/*    */   public void actionElement() {
/* 16 */     List<Integer> list = Game.getCiv(Game.player.iCivID).getProvinces();
/* 17 */     boolean bool = false;
/* 18 */     for (byte b = 0; b < list.size(); b++) {
/* 19 */       int i = ((Integer)list.get(b)).intValue();
/* 20 */       int j = Game.getProvince(i).getCivID();
/* 21 */       if (Game.getProvince(i).getRevulutionaryRisk() > 0.0F) {
/* 22 */         bool |= Game.revolutionManager.decreaseRevolutionaryRisk(j, i);
/*    */       }
/*    */     } 
/* 25 */     if (bool)
/* 26 */       Game.menuManager.rebuildInGame_Revolutions_SavePos(); 
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Revolutions$7.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */