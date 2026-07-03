/*    */ package aoc.kingdoms.lukasz.jakowski;
/*    */ 
/*    */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*    */ import com.badlogic.gdx.graphics.g2d.GlyphLayout;
/*    */ 
/*    */ public class GlyphLayout_Game
/*    */ {
/*  8 */   public float width = 1.0F;
/*  9 */   public float height = 1.0F;
/*    */   
/*    */   public boolean setText(BitmapFont font, CharSequence str) {
/*    */     try {
/* 13 */       if (str != null && str.length() > 0) {
/* 14 */         GlyphLayout glyphLayout = new GlyphLayout();
/*    */         
/* 16 */         glyphLayout.setText(font, str);
/* 17 */         this.width = glyphLayout.width;
/* 18 */         this.height = glyphLayout.height;
/*    */       } else {
/*    */         
/* 21 */         this.width = 1.0F;
/* 22 */         this.height = CFG.TEXT_HEIGHT;
/* 23 */         return false;
/*    */       } 
/*    */       
/* 26 */       return true;
/* 27 */     } catch (Exception exception) {
/*    */ 
/*    */ 
/*    */       
/* 31 */       return false;
/*    */     } 
/*    */   }
/*    */   public float getWidth() {
/* 35 */     return this.width;
/*    */   }
/*    */   
/*    */   public float getHeight() {
/* 39 */     return this.height;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\GlyphLayout_Game.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */