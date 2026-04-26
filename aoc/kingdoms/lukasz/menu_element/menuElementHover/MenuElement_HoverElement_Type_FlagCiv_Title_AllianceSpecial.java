/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_FlagCiv_Title_AllianceSpecial
/*    */   implements MenuElement_HoverElement_Type {
/* 17 */   private static final int fontID = CFG.FONT_BOLD;
/* 18 */   private static final int fontID2 = CFG.FONT_REGULAR_SMALL;
/*    */   
/*    */   private int iAllianceID;
/* 21 */   private int iTextWidthMAX = 0;
/*    */   
/*    */   private String sTextName;
/*    */   private String sText2;
/*    */   
/*    */   public MenuElement_HoverElement_Type_FlagCiv_Title_AllianceSpecial(int iAllianceID, String nText2) {
/* 27 */     this.iAllianceID = iAllianceID;
/* 28 */     this.sText2 = nText2;
/*    */     
/* 30 */     this.sTextName = Game.lang.get(((Alliance)Game.alliancesSpecial.get(iAllianceID)).Name_Alliance);
/* 31 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID), this.sTextName);
/* 32 */     this.iTextWidthMAX = (int)Renderer.glyphLayout.width;
/*    */     
/* 34 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(fontID2), this.sText2);
/* 35 */     this.iTextWidthMAX = Math.max(this.iTextWidthMAX, (int)Renderer.glyphLayout.width);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 40 */     oSB.setColor(Game.getCiv(((Alliance)Game.alliancesSpecial.get(this.iAllianceID)).iLeaderCivID).getRGB(0.65F * nAlpha));
/*    */     
/* 42 */     Images.gradientXY.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY - CFG.PADDING, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, getHeight() + CFG.PADDING);
/*    */     
/* 44 */     oSB.setColor(new Color(Colors.HOVER_LINE1.r, Colors.HOVER_LINE1.g, Colors.HOVER_LINE1.b, Colors.HOVER_LINE1.a * nAlpha));
/* 45 */     Images.pix.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight() - 1, iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*    */     
/* 47 */     oSB.setColor(new Color(Colors.HOVER_LINE2.r, Colors.HOVER_LINE2.g, Colors.HOVER_LINE2.b, Colors.HOVER_LINE2.a * nAlpha));
/* 48 */     Images.pix.draw(oSB, nPosX - MenuElement_Hover.getDrawExtraXPos(), nPosY + getHeight(), iMaxWidth + MenuElement_Hover.getDrawExtraXPos() * 2, 1);
/*    */ 
/*    */     
/* 51 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/*    */     
/* 53 */     oSB.setShader(Renderer.shaderAlpha);
/*    */     
/* 55 */     ((Image)Game.alliancesSpecial_Flag.get(this.iAllianceID)).getTexture().bind(1);
/* 56 */     Gdx.gl.glActiveTexture(33984);
/*    */     
/* 58 */     ImageManager.getImage(Images.flagMaskDefault).draw(oSB, nPosX + (
/* 59 */         ImageManager.getImage(Images.flagOverDefault).getWidth() - ImageManager.getImage(Images.flagMaskDefault).getWidth()) / 2, nPosY + (
/* 60 */         ImageManager.getImage(Images.flagOverDefault).getHeight() - ImageManager.getImage(Images.flagMaskDefault).getHeight()) / 2, 
/* 61 */         ImageManager.getImage(Images.flagMaskDefault).getWidth(), ImageManager.getImage(Images.flagMaskDefault).getHeight());
/*    */     
/* 63 */     oSB.flush();
/* 64 */     oSB.setShader(Renderer.shaderDefault);
/*    */     
/* 66 */     ImageManager.getImage(Images.flagOverDefault).draw(oSB, nPosX, nPosY);
/*    */     
/* 68 */     Renderer.drawText(oSB, fontID, this.sTextName, nPosX + CFG.PADDING + ImageManager.getImage(Images.flagOverDefault).getWidth(), nPosY + ImageManager.getImage(Images.flagOverDefault).getHeight() / 2 - (int)Math.floor((CFG.PADDING / 2.0F)) - CFG.TEXT_HEIGHT, new Color(Colors.HOVER_TITLE.r, Colors.HOVER_TITLE.g, Colors.HOVER_TITLE.b, Colors.HOVER_TITLE.a * nAlpha));
/*    */     
/* 70 */     Renderer.drawText(oSB, fontID2, this.sText2, nPosX + CFG.PADDING + ImageManager.getImage(Images.flagOverDefault).getWidth(), nPosY + ImageManager.getImage(Images.flagOverDefault).getHeight() / 2 + (int)Math.ceil((CFG.PADDING / 2.0F)), new Color(Colors.HOVER_TITLE_2.r, Colors.HOVER_TITLE_2.g, Colors.HOVER_TITLE_2.b, Colors.HOVER_TITLE_2.a * nAlpha));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 75 */     return CFG.PADDING + ImageManager.getImage(Images.flagOverDefault).getWidth() + this.iTextWidthMAX + CFG.PADDING * 2;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 80 */     return ImageManager.getImage(Images.flagOverDefault).getHeight() + CFG.PADDING + CFG.PADDING / 2;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_FlagCiv_Title_AllianceSpecial.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */