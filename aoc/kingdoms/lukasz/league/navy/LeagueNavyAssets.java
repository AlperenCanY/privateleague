/*    */ package aoc.kingdoms.lukasz.league.navy;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ 
/*    */ public final class LeagueNavyAssets {
/*  8 */   private static int shipButtonImage = -1;
/*    */ 
/*    */ 
/*    */   
/*    */   public static int getShipButtonImage() {
/* 13 */     if (shipButtonImage < 0) {
/*    */       try {
/* 15 */         if (!FileManager.loadFile("ui/league/gemi.png").exists()) {
/* 16 */           shipButtonImage = Images.manpower;
/* 17 */           return shipButtonImage;
/*    */         } 
/* 19 */         shipButtonImage = ImageManager.addImage("ui/league/gemi.png");
/* 20 */       } catch (Exception exception) {
/* 21 */         shipButtonImage = Images.manpower;
/*    */       } 
/*    */     }
/*    */     
/* 25 */     return shipButtonImage;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\navy\LeagueNavyAssets.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */