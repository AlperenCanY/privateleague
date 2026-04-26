/*    */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MenuElement_HoverElement_Type_ImageTemporaryLoad
/*    */   implements MenuElement_HoverElement_Type
/*    */ {
/*    */   private int iHoverLoadedTemporaryImagesID;
/*    */   private int offsetLeft;
/*    */   private int offsetRight;
/*    */   private int iWidth;
/*    */   private int iHeight;
/*    */   
/*    */   public MenuElement_HoverElement_Type_ImageTemporaryLoad(String sFile) {
/* 24 */     init(sFile, 0, CFG.PADDING);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_ImageTemporaryLoad(String sFile, int offsetLeft) {
/* 28 */     init(sFile, offsetLeft, CFG.PADDING);
/*    */   }
/*    */   
/*    */   public MenuElement_HoverElement_Type_ImageTemporaryLoad(String sFile, int offsetLeft, int offsetRight) {
/* 32 */     init(sFile, offsetLeft, offsetRight);
/*    */   }
/*    */   
/*    */   private final void init(String sFile, int offsetLeft, int offsetRight) {
/* 36 */     this.iHoverLoadedTemporaryImagesID = Game.hoverManager.loadHoverLoadedTemporaryImage(sFile);
/* 37 */     this.offsetLeft = offsetLeft;
/* 38 */     this.offsetRight = offsetRight;
/*    */     
/* 40 */     this.iWidth = (int)(getImage().getWidth() * getImageScale());
/* 41 */     this.iHeight = (int)(getImage().getHeight() * getImageScale());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/* 48 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/*    */     
/* 50 */     getImage().draw(oSB, nPosX + this.offsetLeft, nPosY + CFG.PADDING, this.iWidth, this.iHeight);
/*    */   }
/*    */   
/*    */   private final Image getImage() {
/*    */     try {
/* 55 */       return Game.hoverManager.lHoverLoadedTemporaryImages.get(this.iHoverLoadedTemporaryImagesID);
/* 56 */     } catch (Exception ex) {
/* 57 */       return ImageManager.getImage(Images.imageNotFound);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public int getWidth() {
/* 63 */     return this.offsetLeft + this.offsetRight + this.iWidth;
/*    */   }
/*    */   
/*    */   private final float getImageScale() {
/* 67 */     return 1.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 72 */     return getImage().getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_ImageTemporaryLoad.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */