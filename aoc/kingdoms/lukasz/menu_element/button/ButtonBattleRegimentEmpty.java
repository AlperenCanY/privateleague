/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class ButtonBattleRegimentEmpty
/*    */   extends MenuElement
/*    */ {
/*    */   public int imageID;
/*    */   
/*    */   public ButtonBattleRegimentEmpty(int imageID, int iPosX, int iPosY) {
/* 18 */     this.typeOfElement = MenuElement_Type.BUTTON;
/*    */     
/* 20 */     this.imageID = imageID;
/*    */     
/* 22 */     setPosX(iPosX);
/* 23 */     setPosY(iPosY);
/* 24 */     setWidth(ImageManager.getImage(imageID).getWidth() + 2);
/* 25 */     setHeight(ImageManager.getImage(imageID).getHeight() + 2);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 30 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, getImageAlpha(isActive)));
/* 31 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + 1 + iTranslateY);
/* 32 */     oSB.setColor(Color.WHITE);
/*    */     
/* 34 */     if (getIsHovered()) {
/* 35 */       oSB.setColor(Colors.HOVER_GOLD);
/* 36 */       Renderer.drawBox2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */     } 
/*    */     
/* 39 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */   
/*    */   public float getImageAlpha(boolean isActive) {
/* 43 */     return (getIsHovered() || isActive) ? 0.35F : 0.15F;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonBattleRegimentEmpty.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */