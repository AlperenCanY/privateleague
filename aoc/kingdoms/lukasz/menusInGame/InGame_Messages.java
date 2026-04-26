/*    */ package aoc.kingdoms.lukasz.menusInGame;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.Player.MessageTypes.PMessage;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*    */ import aoc.kingdoms.lukasz.menu.Colors;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import aoc.kingdoms.lukasz.menu_element.MessageButton;
/*    */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*    */ import aoc.kingdoms.lukasz.textures.Images;
/*    */ import com.badlogic.gdx.graphics.Color;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class InGame_Messages
/*    */   extends Menu
/*    */ {
/*    */   public InGame_Messages() {
/* 23 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 25 */     int buttonX = 0;
/* 26 */     int buttonY = CFG.PADDING / 2;
/*    */     
/*    */     try {
/* 29 */       for (int i = Game.player.iMessagesSize - 1; i >= 0; i--) {
/* 30 */         menuElements.add(new MessageButton(((PMessage)Game.player.messages.get(i)).key, ((PMessage)Game.player.messages
/* 31 */               .get(i)).fromCivID, ((PMessage)Game.player.messages
/* 32 */               .get(i)).getImageID(), ((PMessage)Game.player.messages
/* 33 */               .get(i)).expiresTurnID, ((PMessage)Game.player.messages
/* 34 */               .get(i)).time, buttonX, buttonY, true)
/*    */             {
/*    */               
/*    */               public void actionElement()
/*    */               {
/* 39 */                 super.actionElement();
/*    */                 
/* 41 */                 MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Messages.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Messages.this.getMenuPosY(), getWidth(), getHeight())
/*    */                     {
/*    */                       public Color getColor() {
/* 44 */                         return Colors.HOVER_GOLD;
/*    */                       }
/*    */                     });
/*    */               }
/*    */             });
/* 49 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*    */       } 
/* 51 */     } catch (Exception ex) {
/* 52 */       CFG.exceptionStack(ex);
/*    */     } 
/*    */ 
/*    */     
/* 56 */     initMenu(null, InGame.rankPosXW, ImageManager.getImage(Images.topStats).getHeight(), CFG.GAME_WIDTH - InGame.rankPosXW, 
/*    */         
/* 58 */         ImageManager.getImage(Images.messageBG).getHeight() + CFG.PADDING * 3, menuElements, true);
/*    */   }
/*    */ 
/*    */   
/*    */   public void actionElement(int nMenuElementID) {
/* 63 */     super.actionElement(nMenuElementID);
/*    */     
/* 65 */     ProvinceDraw.drawProvincesCiv_HoveredFlagID = 0;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Messages.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */