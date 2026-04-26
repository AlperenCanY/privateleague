/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_BattleRegimentEmpty
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/*    */   public int iCivID;
/*    */   public int iImageID;
/*    */   public int offsetLeft;
/*    */   public int offsetRight;
/*    */   
/*    */   public MenuElement_HoverElement_Type_BattleRegimentEmpty(int iCivID, int iImageID) {
/* 19 */     init(iCivID, iImageID, 0, CFG.PADDING / 2);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_BattleRegimentEmpty(int iCivID, int iImageID, int offsetLeft) {
/* 23 */     init(iCivID, iImageID, offsetLeft, CFG.PADDING / 2);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_BattleRegimentEmpty(int iCivID, int iImageID, int offsetLeft, int offsetRight) {
/* 27 */     init(iCivID, iImageID, offsetLeft, offsetRight);
/*    */   }
/*    */   
/*    */   private final void init(int iCivID, int iImageID, int offsetLeft, int offsetRight) {
/* 31 */     this.iCivID = iCivID;
/* 32 */     this.iImageID = iImageID;
/* 33 */     this.offsetLeft = offsetLeft;
/* 34 */     this.offsetRight = offsetRight;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 41 */     oSB.setColor(new Color(Game.getCiv(this.iCivID).getR(), Game.getCiv(this.iCivID).getG(), Game.getCiv(this.iCivID).getB(), 0.225F * nAlpha));
/* 42 */     Images.pix.draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING / 2, ImageManager.getImage(this.iImageID).getWidth(), ImageManager.getImage(this.iImageID).getHeight());
/*    */     
/* 44 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.4F * nAlpha));
/* 45 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING / 2, ImageManager.getImage(this.iImageID).getWidth(), ImageManager.getImage(this.iImageID).getHeight());
/*    */     
/* 47 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.4F * nAlpha));
/* 48 */     ImageManager.getImage(this.iImageID).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING / 2);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 53 */     return this.offsetLeft + this.offsetRight + ImageManager.getImage(this.iImageID).getWidth();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 58 */     return ImageManager.getImage(this.iImageID).getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_BattleRegimentEmpty.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */