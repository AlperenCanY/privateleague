/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_ReligionTitle
/*    */   implements MenuElement_HoverElement_Type {
/*    */   private int iReligionID;
/* 12 */   private int offsetLeft = 0;
/* 13 */   private int offsetRight = 0;
/*    */   
/* 15 */   private int iWidth = 0;
/* 16 */   private int iHeight = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public MenuElement_HoverElement_Type_ReligionTitle(int iReligionID, int offsetLeft, int offsetRight) {
/* 21 */     this.iReligionID = iReligionID;
/* 22 */     this.offsetLeft = offsetLeft;
/* 23 */     this.offsetRight = offsetRight;
/*    */     
/* 25 */     this.iWidth = (int)(((Image)Game.religionManager.religionImages.get(iReligionID)).getWidth() * getImageScale());
/* 26 */     this.iHeight = (int)(((Image)Game.religionManager.religionImages.get(iReligionID)).getHeight() * getImageScale());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 33 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/* 34 */     ((Image)Game.religionManager.religionImages.get(this.iReligionID)).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING * 2 + (CFG.TEXT_HEIGHT - this.iHeight) / 2, this.iWidth, this.iHeight);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 40 */     return this.offsetRight + this.offsetLeft + this.iWidth;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 45 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 3 / 4;
/*    */   }
/*    */   
/*    */   private final float getImageScale() {
/* 49 */     return getHeight() / ((Image)Game.religionManager.religionImages.get(this.iReligionID)).getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_ReligionTitle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */