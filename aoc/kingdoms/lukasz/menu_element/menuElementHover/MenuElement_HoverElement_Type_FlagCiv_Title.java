/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_FlagCiv_Title
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/* 17 */   private static final int fontID = CFG.FONT_BOLD;
/* 18 */   private static final int fontID2 = CFG.FONT_REGULAR_SMALL;
/*    */   
/*    */   private int iCivID;
/* 21 */   private int iTextWidthMAX = 0;
/*    */   
/*    */   private String sText2;
/*    */   
/*    */   private String civName;
/*    */   
/*    */   public MenuElement_HoverElement_Type_FlagCiv_Title(int iCivID, String nText2) {
/* 28 */     this.iCivID = iCivID;
/* 29 */     this.sText2 = nText2;
/*    */     
/* 31 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID), Game.getCiv(iCivID).getCivName());
/* 32 */     this.iTextWidthMAX = (int)Renderer.glyphLayout.width;
/*    */     
/* 34 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID2), this.sText2);
/* 35 */     this.iTextWidthMAX = Math.max(this.iTextWidthMAX, (int)Renderer.glyphLayout.width);
/*    */     
/* 37 */     if (iCivID < 0) {
/* 38 */       this.civName = Game.lang.get("Rebels");
/*    */     } else {
/*    */       
/* 41 */       this.civName = Game.getCiv(iCivID).getCivName();
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 47 */     oSB.setColor(Game.getCiv(this.iCivID).getRGB(0.65F * nAlpha));
/*    */     
/* 49 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY - CFG.PADDING, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight() + CFG.PADDING);
/*    */     
/* 51 */     oSB.setColor(new Color(Colors.HOVER_LINE1.r, Colors.HOVER_LINE1.g, Colors.HOVER_LINE1.b, Colors.HOVER_LINE1.a * nAlpha));
/* 52 */     Images.pix.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight() - 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*    */     
/* 54 */     oSB.setColor(new Color(Colors.HOVER_LINE2.r, Colors.HOVER_LINE2.g, Colors.HOVER_LINE2.b, Colors.HOVER_LINE2.a * nAlpha));
/* 55 */     Images.pix.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight(), iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*    */ 
/*    */     
/* 58 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/*    */     
/* 60 */     oSB.setShader(Renderer.shaderAlpha);
/*    */     
/* 62 */     if (this.iCivID < 0) {
/* 63 */       ImageManager.getImage(Images.rebelsFlag).getTexture().bind(1);
/*    */     } else {
/*    */       
/* 66 */       Game.getCiv(this.iCivID).getFlag().getTexture().bind(1);
/*    */     } 
/* 68 */     Gdx.gl.glActiveTexture(33984);
/*    */     
/* 70 */     ImageManager.getImage(Images.flagMaskDefault).draw(oSB, nPosX + (
/* 71 */         ImageManager.getImage(Images.flagOverDefault).getWidth() - ImageManager.getImage(Images.flagMaskDefault).getWidth()) / 2, nPosY + (
/* 72 */         ImageManager.getImage(Images.flagOverDefault).getHeight() - ImageManager.getImage(Images.flagMaskDefault).getHeight()) / 2, 
/* 73 */         ImageManager.getImage(Images.flagMaskDefault).getWidth(), ImageManager.getImage(Images.flagMaskDefault).getHeight());
/*    */     
/* 75 */     oSB.flush();
/* 76 */     oSB.setShader(Renderer.shaderDefault);
/*    */     
/* 78 */     ImageManager.getImage(Images.flagOverDefault).draw(oSB, nPosX, nPosY);
/*    */     
/* 80 */     Renderer.drawText(oSB, fontID, this.civName, nPosX + CFG.PADDING + ImageManager.getImage(Images.flagOverDefault).getWidth(), nPosY + ImageManager.getImage(Images.flagOverDefault).getHeight() / 2 - (int)Math.floor((CFG.PADDING / 2.0F)) - CFG.TEXT_HEIGHT, new Color(Colors.HOVER_TITLE.r, Colors.HOVER_TITLE.g, Colors.HOVER_TITLE.b, Colors.HOVER_TITLE.a * nAlpha));
/*    */     
/* 82 */     Renderer.drawText(oSB, fontID2, this.sText2, nPosX + CFG.PADDING + ImageManager.getImage(Images.flagOverDefault).getWidth(), nPosY + ImageManager.getImage(Images.flagOverDefault).getHeight() / 2 + (int)Math.ceil((CFG.PADDING / 2.0F)), new Color(Colors.HOVER_TITLE_2.r, Colors.HOVER_TITLE_2.g, Colors.HOVER_TITLE_2.b, Colors.HOVER_TITLE_2.a * nAlpha));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 87 */     return CFG.PADDING + ImageManager.getImage(Images.flagOverDefault).getWidth() + this.iTextWidthMAX + CFG.PADDING * 2;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 92 */     return ImageManager.getImage(Images.flagOverDefault).getHeight() + CFG.PADDING + CFG.PADDING / 2;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_FlagCiv_Title.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */