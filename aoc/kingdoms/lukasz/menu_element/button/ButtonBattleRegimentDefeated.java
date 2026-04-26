/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ 
/*    */ public class ButtonBattleRegimentDefeated
/*    */   extends ButtonBattleRegiment
/*    */ {
/*    */   public ButtonBattleRegimentDefeated(int nCivID, int imageID, int iPosX, int iPosY, int id, int offsetY) {
/* 14 */     super(nCivID, imageID, iPosX, iPosY, id, offsetY, 0, false, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 19 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (getIsHovered() || isActive) ? 0.35F : 0.15F));
/* 20 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + 1 + iTranslateY);
/* 21 */     oSB.setColor(Color.WHITE);
/*    */     
/* 23 */     if (getIsHovered()) {
/* 24 */       oSB.setColor(Colors.HOVER_GOLD);
/* 25 */       Renderer.drawBox2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*    */     } 
/*    */     
/* 28 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonBattleRegimentDefeated.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */