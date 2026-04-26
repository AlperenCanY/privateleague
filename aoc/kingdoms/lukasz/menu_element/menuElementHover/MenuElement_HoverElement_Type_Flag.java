/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_Flag
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/*    */   private int iCivID;
/* 14 */   private int offsetLeft = 0;
/* 15 */   private int offsetRight = 0;
/*    */ 
/*    */ 
/*    */   
/*    */   public MenuElement_HoverElement_Type_Flag(int iCivID) {
/* 20 */     this.iCivID = iCivID;
/* 21 */     this.offsetLeft = 0;
/* 22 */     this.offsetRight = CFG.PADDING;
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_Flag(int iCivID, int offsetLeft) {
/* 26 */     this.iCivID = iCivID;
/* 27 */     this.offsetLeft = offsetLeft;
/* 28 */     this.offsetRight = CFG.PADDING;
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_Flag(int iCivID, int offsetLeft, int offsetRight) {
/* 32 */     this.iCivID = iCivID;
/* 33 */     this.offsetLeft = offsetLeft;
/* 34 */     this.offsetRight = offsetRight;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 41 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/*    */     try {
/* 43 */       if (this.iCivID >= 0) {
/* 44 */         Game.getCiv(this.iCivID).getFlag().draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING + CFG.PADDING / 2 + CFG.TEXT_HEIGHT / 2 - (int)(CFG.CIV_FLAG_HEIGHT * getImageScale() / 2.0F), (int)(CFG.CIV_FLAG_WIDTH * getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * getImageScale()));
/*    */       } else {
/*    */         
/* 47 */         ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING + CFG.PADDING / 2 + CFG.TEXT_HEIGHT / 2 - (int)(CFG.CIV_FLAG_HEIGHT * getImageScale() / 2.0F), (int)(CFG.CIV_FLAG_WIDTH * getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * getImageScale()));
/*    */       } 
/* 49 */     } catch (IndexOutOfBoundsException e) {
/* 50 */       ImageManager.getImage(Images.randomCivilizationFlag).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING + CFG.PADDING / 2 + CFG.TEXT_HEIGHT / 2 - (int)(CFG.CIV_FLAG_HEIGHT * getImageScale() / 2.0F), (int)(CFG.CIV_FLAG_WIDTH * getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * getImageScale()));
/*    */     } 
/* 52 */     ImageManager.getImage(Images.flag_rect).draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING + CFG.PADDING / 2 + CFG.TEXT_HEIGHT / 2 - (int)(CFG.CIV_FLAG_HEIGHT * getImageScale() / 2.0F), (int)(CFG.CIV_FLAG_WIDTH * getImageScale()), (int)(CFG.CIV_FLAG_HEIGHT * getImageScale()));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 57 */     return this.offsetRight + this.offsetLeft + (int)(CFG.CIV_FLAG_WIDTH * getImageScale());
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 62 */     return CFG.TEXT_HEIGHT + CFG.PADDING;
/*    */   }
/*    */   
/*    */   private final float getImageScale() {
/* 66 */     return CFG.TEXT_HEIGHT / CFG.CIV_FLAG_HEIGHT * 1.2F;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Flag.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */