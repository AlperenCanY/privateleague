/*    */ package aoc.kingdoms.lukasz.menu_element;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*    */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class IconCourt_Notification
/*    */   extends IconCourt
/*    */ {
/*    */   public int value;
/* 17 */   public String number = "";
/*    */   
/*    */   public int numW;
/*    */   
/*    */   public int numH;
/* 22 */   public int boxW = 0;
/* 23 */   public int boxH = 0;
/*    */   
/*    */   public IconCourt_Notification(String sText, int imageID, int nPosX, int nPosY, int nWidth, int nHeight, int id, int widthDraw) {
/* 26 */     super(sText, imageID, nPosX, nPosY, nWidth, nHeight, id, widthDraw);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 32 */     super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*    */     
/* 34 */     updateValue();
/*    */     
/* 36 */     if (this.value > 0) {
/* 37 */       oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, (getIsHovered() || isActive) ? 0.6F : 0.5F));
/* 38 */       Renderer.drawBox(oSB, Images.statsRectBG, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() - CFG.PADDING - this.boxH + iTranslateY, this.boxW, this.boxH, 1.0F);
/* 39 */       oSB.setColor(Color.WHITE);
/*    */       
/* 41 */       Renderer.drawText(oSB, this.fontID, this.number, getPosX() + CFG.PADDING + this.boxW / 2 - this.numW / 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - this.boxH / 2 - this.numH / 2 + iTranslateY, getColor(isActive));
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateValue() {}
/*    */ 
/*    */   
/*    */   public void setNumber(int iNum) {
/* 50 */     this.value = iNum;
/*    */     
/* 52 */     if (this.value <= 0) {
/* 53 */       this.boxW = this.boxH = 0;
/*    */       
/*    */       return;
/*    */     } 
/* 57 */     this.number = "" + Math.min(GameValues.court.SIDEBAR_MAX_NUMBER, this.value);
/*    */     
/*    */     try {
/* 60 */       if (this.number != null) {
/* 61 */         GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*    */         
/* 63 */         glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.number);
/*    */         
/* 65 */         this.numW = (int)glyphLayout.width;
/* 66 */         this.numH = (int)glyphLayout.height;
/*    */       } else {
/* 68 */         this.numW = this.numH = 0;
/*    */       } 
/* 70 */     } catch (Exception exception) {}
/*    */ 
/*    */ 
/*    */     
/* 74 */     this.boxW = this.numW + CFG.PADDING * 2;
/* 75 */     this.boxH = this.numH + CFG.PADDING * 2;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\IconCourt_Notification.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */