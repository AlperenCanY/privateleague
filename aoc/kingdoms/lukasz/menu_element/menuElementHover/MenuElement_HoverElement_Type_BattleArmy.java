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
/*    */ public class MenuElement_HoverElement_Type_BattleArmy
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/*    */   public String sText;
/*    */   public int iTextWidth;
/*    */   public int iUnitTypeID;
/*    */   public int iArmyID;
/* 21 */   public int unitImgWidth = 0;
/*    */   
/*    */   public int offsetLeft;
/*    */   
/*    */   public MenuElement_HoverElement_Type_BattleArmy(String nArmy, int niUnitTypeID, int nArmyID, int offsetLeft) {
/* 26 */     this.sText = CFG.getNumberWithSpaces(nArmy);
/*    */     
/* 28 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sText);
/* 29 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/*    */     
/* 31 */     this.iUnitTypeID = niUnitTypeID;
/* 32 */     this.iArmyID = nArmyID;
/*    */     
/* 34 */     this.offsetLeft = offsetLeft;
/*    */     
/* 36 */     this.unitImgWidth = (int)(((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).ImageID)).getWidth() * ImageManager.getImage(Images.unitsFrameBattle).getHeight() / ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).ImageID)).getHeight());
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 41 */     nPosX += this.offsetLeft;
/* 42 */     nPosY += CFG.PADDING;
/*    */     
/* 44 */     Renderer.clipView_Start(oSB, nPosX, CFG.GAME_HEIGHT - nPosY, ImageManager.getImage(Images.unitsFrameBattle).getWidth(), -ImageManager.getImage(Images.unitsFrameBattle).getHeight());
/* 45 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/* 46 */     ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).ImageID)).draw(oSB, nPosX - this.unitImgWidth / 2 + ImageManager.getImage(Images.unitsFrameBattle).getWidth() / 2, nPosY, this.unitImgWidth, ImageManager.getImage(Images.unitsFrameBattle).getHeight());
/* 47 */     Renderer.clipView_End(oSB);
/*    */     
/* 49 */     ImageManager.getImage(Images.unitsFrameBattle).draw(oSB, nPosX, nPosY);
/*    */     
/* 51 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/* 52 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY + ImageManager.getImage(Images.unitsFrameBattle).getHeight(), ImageManager.getImage(Images.unitsFrameBattle).getWidth(), getStatsHeight());
/* 53 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY + ImageManager.getImage(Images.unitsFrameBattle).getHeight(), 1, getStatsHeight());
/* 54 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + ImageManager.getImage(Images.unitsFrameBattle).getWidth() - 1, nPosY + ImageManager.getImage(Images.unitsFrameBattle).getHeight(), 1, getStatsHeight());
/*    */     
/* 56 */     oSB.setColor(Color.WHITE);
/*    */     
/* 58 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.sText, nPosX + ImageManager.getImage(Images.unitsFrameBattle).getWidth() / 2 - this.iTextWidth / 2, nPosY + ImageManager.getImage(Images.unitsFrameBattle).getHeight() + CFG.PADDING, Colors.BUTTON_TEXT);
/*    */   }
/*    */   
/*    */   public static int getStatsHeight() {
/* 62 */     return CFG.TEXT_HEIGHT_SMALL + CFG.PADDING * 2;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 67 */     return ImageManager.getImage(Images.unitsFrameBattle).getWidth() + this.offsetLeft;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 72 */     return ImageManager.getImage(Images.unitsFrameBattle).getHeight() + getStatsHeight();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_BattleArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */