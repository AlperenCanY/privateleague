/*    */ package aoc.kingdoms.lukasz.league.resources;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public final class LeagueResourceMarketAssets {
/*  8 */   private static int marketButtonImage = -1;
/*    */ 
/*    */ 
/*    */   
/*    */   public static int getMarketButtonImage() {
/* 13 */     if (marketButtonImage < 0) {
/*    */       try {
/* 15 */         if (!FileManager.loadFile("ui/league/kaynaklar.png").exists()) {
/* 16 */           marketButtonImage = Images.goods;
/* 17 */           return marketButtonImage;
/*    */         } 
/* 19 */         marketButtonImage = ImageManager.addImage("ui/league/kaynaklar.png");
/* 20 */       } catch (Exception exception) {
/* 21 */         marketButtonImage = Images.goods;
/*    */       } 
/*    */     }
/*    */     
/* 25 */     return marketButtonImage;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\resources\LeagueResourceMarketAssets.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */