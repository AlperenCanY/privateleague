/*    */ package aoc.kingdoms.lukasz.menu.menuTitle;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.Status;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class MenuTitleTechTree
/*    */   extends MenuTitle
/*    */ {
/*    */   public MenuTitleTechTree(String sText, int iHeight, boolean moveable, boolean resizable) {
/* 15 */     super(sText, iHeight, moveable, resizable);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 22 */     ImageManager.getImage(Images.titleTechTree).draw2(oSB, nPosX, nPosY - getHeight(), nWidth - ImageManager.getImage(Images.titleTechTree).getWidth(), getHeight());
/* 23 */     ImageManager.getImage(Images.titleTechTree).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.titleTechTree).getWidth(), nPosY - getHeight(), ImageManager.getImage(Images.titleTechTree).getWidth(), getHeight(), true, false);
/*    */     
/* 25 */     ImageManager.getImage(Images.titleTechTreeOver).draw2(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*    */     
/* 27 */     drawGradient(oSB, nPosX, nPosY, nWidth, titleStatus);
/*    */     
/* 29 */     oSB.setColor(new Color(0.57254905F, 0.49411765F, 0.29411766F, 1.0F));
/* 30 */     Images.gradientFull.draw(oSB, nPosX, nPosY - 1, nWidth, 1);
/* 31 */     oSB.setColor(Color.WHITE);
/*    */     
/* 33 */     oSB.setColor(new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.45F));
/* 34 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX, nPosY - getHeight() / 2, nWidth / 2 - getTextWidth() / 2 - CFG.PADDING * 2, 1, true, false);
/* 35 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + nWidth / 2 + getTextWidth() / 2 + CFG.PADDING * 2, nPosY - getHeight() / 2, nWidth / 2 - getTextWidth() / 2 - CFG.PADDING * 2, 1);
/*    */     
/* 37 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.3F));
/* 38 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX, nPosY - 1 - getHeight() / 2, nWidth / 2 - getTextWidth() / 2 - CFG.PADDING * 2, 1, true, false);
/* 39 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + nWidth / 2 + getTextWidth() / 2 + CFG.PADDING * 2, nPosY - 1 - getHeight() / 2, nWidth / 2 - getTextWidth() / 2 - CFG.PADDING * 2, 1);
/* 40 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX, nPosY + 1 - getHeight() / 2, nWidth / 2 - getTextWidth() / 2 - CFG.PADDING * 2, 1, true, false);
/* 41 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX + nWidth / 2 + getTextWidth() / 2 + CFG.PADDING * 2, nPosY + 1 - getHeight() / 2, nWidth / 2 - getTextWidth() / 2 - CFG.PADDING * 2, 1);
/* 42 */     oSB.setColor(Color.WHITE);
/*    */     
/* 44 */     drawText(oSB, nPosX, nPosY, nWidth, titleStatus);
/*    */   }
/*    */   
/*    */   public void draw2(SpriteBatch oSB, int nPosX, int nPosY, int nWidth, Status titleStatus) {
/* 48 */     ImageManager.getImage(Images.titleTechTree).draw2(oSB, nPosX, nPosY - getHeight(), nWidth - ImageManager.getImage(Images.titleTechTree).getWidth(), getHeight());
/* 49 */     ImageManager.getImage(Images.titleTechTree).draw2(oSB, nPosX + nWidth - ImageManager.getImage(Images.titleTechTree).getWidth(), nPosY - getHeight(), ImageManager.getImage(Images.titleTechTree).getWidth(), getHeight(), true, false);
/*    */     
/* 51 */     ImageManager.getImage(Images.titleTechTreeOver).draw2(oSB, nPosX, nPosY - getHeight(), nWidth, getHeight());
/*    */     
/* 53 */     drawGradient(oSB, nPosX, nPosY, nWidth, titleStatus);
/*    */     
/* 55 */     oSB.setColor(Color.WHITE);
/*    */     
/* 57 */     drawText(oSB, nPosX, nPosY, nWidth, titleStatus);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu\menuTitle\MenuTitleTechTree.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */