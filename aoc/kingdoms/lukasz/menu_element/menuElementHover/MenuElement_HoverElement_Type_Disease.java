/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.map.plague.PlagueManager;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_Disease
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/*    */   private int iImageID;
/*    */   private int offsetLeft;
/*    */   private int offsetRight;
/*    */   private int iWidth;
/*    */   private int iHeight;
/*    */   
/*    */   public MenuElement_HoverElement_Type_Disease(int iImageID) {
/* 21 */     init(iImageID, 0, CFG.PADDING);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_Disease(int iImageID, int offsetLeft) {
/* 25 */     init(iImageID, offsetLeft, CFG.PADDING);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_Disease(int iImageID, int offsetLeft, int offsetRight) {
/* 29 */     init(iImageID, offsetLeft, offsetRight);
/*    */   }
/*    */   
/*    */   private final void init(int iImageID, int offsetLeft, int offsetRight) {
/* 33 */     this.iImageID = iImageID;
/* 34 */     this.offsetLeft = offsetLeft;
/* 35 */     this.offsetRight = offsetRight;
/*    */     
/* 37 */     this.iWidth = (int)(((Image)PlagueManager.plagueImages.get(iImageID)).getWidth() * getImageScale());
/* 38 */     this.iHeight = (int)(((Image)PlagueManager.plagueImages.get(iImageID)).getHeight() * getImageScale());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 45 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/* 46 */     ((Image)PlagueManager.plagueImages.get(this.iImageID)).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING + CFG.PADDING / 2 + CFG.TEXT_HEIGHT / 2 - this.iHeight / 2, this.iWidth, this.iHeight);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 51 */     return this.offsetLeft + this.offsetRight + this.iWidth;
/*    */   }
/*    */   
/*    */   private final float getImageScale() {
/* 55 */     return CFG.TEXT_HEIGHT * 0.9F / ((Image)PlagueManager.plagueImages.get(this.iImageID)).getHeight();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 60 */     return CFG.TEXT_HEIGHT + CFG.PADDING;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Disease.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */