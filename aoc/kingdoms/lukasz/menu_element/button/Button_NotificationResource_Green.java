/*    */ package aoc.kingdoms.lukasz.menu_element.button;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*    */ 
/*    */ public class Button_NotificationResource_Green
/*    */   extends Button_Notification_Green {
/*    */   public Button_NotificationResource_Green(String sText, String sText2, int nPosX, int nPosY, int nWidth, int nHeight, int imageID, int notificationID, long lTime) {
/* 12 */     super(sText, sText2, nPosX, nPosY, nWidth, nHeight, imageID, notificationID, lTime);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void drawIcon(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 17 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, this.fAlpha));
/* 18 */     ((Image)ResourcesManager.resourceImages.get(this.imageID)).draw(oSB, getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iconHeight / 2 + iTranslateY, this.iconWidth, this.iconHeight);
/* 19 */     oSB.setColor(Color.WHITE);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateIcon() {
/* 25 */     float iconScale = getImageScale(this.imageID) * 1.2F;
/* 26 */     this.iconWidth = (int)(((Image)ResourcesManager.resourceImages.get(this.imageID)).getWidth() * iconScale);
/* 27 */     this.iconHeight = (int)(((Image)ResourcesManager.resourceImages.get(this.imageID)).getHeight() * iconScale);
/*    */   }
/*    */ 
/*    */   
/*    */   public float getImageScale(int iImageID) {
/* 32 */     return CFG.TEXT_HEIGHT / ((Image)ResourcesManager.resourceImages.get(iImageID)).getHeight();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_NotificationResource_Green.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */