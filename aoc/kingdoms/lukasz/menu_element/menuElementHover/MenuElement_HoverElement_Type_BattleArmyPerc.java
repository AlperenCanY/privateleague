/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ import java.util.ArrayList;
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_BattleArmyPerc extends MenuElement_HoverElement_Type_BattleArmy {
/*    */   public float fPerc;
/*    */   
/*    */   public MenuElement_HoverElement_Type_BattleArmyPerc(String nArmy, int niUnitTypeID, int nArmyID, int offsetLeft, float fPerc) {
/* 18 */     super(nArmy, niUnitTypeID, nArmyID, offsetLeft);
/*    */     
/* 20 */     this.fPerc = Math.min(fPerc, 1.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 25 */     nPosX += this.offsetLeft;
/* 26 */     nPosY += CFG.PADDING;
/*    */     
/* 28 */     Renderer.clipView_Start(oSB, nPosX, CFG.GAME_HEIGHT - nPosY, ImageManager.getImage(Images.unitsFrameBattle).getWidth(), -ImageManager.getImage(Images.unitsFrameBattle).getHeight());
/* 29 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/* 30 */     ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).ImageID)).draw(oSB, nPosX - this.unitImgWidth / 2 + ImageManager.getImage(Images.unitsFrameBattle).getWidth() / 2, nPosY, this.unitImgWidth, ImageManager.getImage(Images.unitsFrameBattle).getHeight());
/* 31 */     Renderer.clipView_End(oSB);
/*    */     
/* 33 */     ImageManager.getImage(Images.unitsFrameBattle).draw(oSB, nPosX, nPosY);
/*    */     
/* 35 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 36 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY + ImageManager.getImage(Images.unitsFrameBattle).getHeight(), ImageManager.getImage(Images.unitsFrameBattle).getWidth(), getStatsHeight());
/*    */     
/* 38 */     if (this.fPerc >= 0.0F) {
/*    */ 
/*    */ 
/*    */       
/* 42 */       oSB.setColor(new Color(Colors.HOVER_POSITIVE.r, Colors.HOVER_POSITIVE.g, Colors.HOVER_POSITIVE.b, 0.8F));
/* 43 */       Images.pix.draw(oSB, nPosX + 1, nPosY - 1 + ImageManager.getImage(Images.unitsFrameBattle).getHeight(), (int)((ImageManager.getImage(Images.unitsFrameBattle).getWidth() - 2) * this.fPerc), CFG.PADDING / 2);
/*    */       
/* 45 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 46 */       ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + 1, nPosY - 1 + ImageManager.getImage(Images.unitsFrameBattle).getHeight(), ImageManager.getImage(Images.unitsFrameBattle).getWidth() - 2, CFG.PADDING / 2);
/*    */     } 
/*    */     
/* 49 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 50 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY + ImageManager.getImage(Images.unitsFrameBattle).getHeight(), 1, getStatsHeight());
/* 51 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + ImageManager.getImage(Images.unitsFrameBattle).getWidth() - 1, nPosY + ImageManager.getImage(Images.unitsFrameBattle).getHeight(), 1, getStatsHeight());
/*    */ 
/*    */ 
/*    */     
/* 55 */     oSB.setColor(Color.WHITE);
/*    */     
/* 57 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.sText, nPosX + ImageManager.getImage(Images.unitsFrameBattle).getWidth() / 2 - this.iTextWidth / 2, nPosY + ImageManager.getImage(Images.unitsFrameBattle).getHeight() + CFG.PADDING, Colors.BUTTON_TEXT);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_BattleArmyPerc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */