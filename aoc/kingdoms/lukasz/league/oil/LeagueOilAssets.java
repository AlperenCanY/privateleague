/*    */ package aoc.kingdoms.lukasz.league.oil;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public final class LeagueOilAssets {
/*  8 */   private static int oilBarImage = -1;
/*    */ 
/*    */ 
/*    */   
/*    */   public static int getOilBarImage() {
/* 13 */     if (oilBarImage < 0) {
/*    */       try {
/* 15 */         if (!FileManager.loadFile("ui/league/oil_bar.png").exists()) {
/* 16 */           oilBarImage = Images.goods;
/* 17 */           return oilBarImage;
/*    */         } 
/* 19 */         oilBarImage = ImageManager.addImage("ui/league/oil_bar.png");
/* 20 */       } catch (Exception exception) {
/* 21 */         oilBarImage = Images.goods;
/*    */       } 
/*    */     }
/*    */     
/* 25 */     return oilBarImage;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\oil\LeagueOilAssets.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */