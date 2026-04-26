/*    */ package aoc.kingdoms.lukasz.menus;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class EmptyMenu
/*    */   extends Menu
/*    */ {
/*    */   public EmptyMenu() {
/* 13 */     List<MenuElement> menuElements = new ArrayList<>();
/*    */     
/* 15 */     menuElements.add(new Empty(0, 0, 1, 1));
/*    */     
/* 17 */     initMenu(null, 0, 0, 2, 2, menuElements, false);
/*    */     
/* 19 */     getMenuElement(0).setVisible(false);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\EmptyMenu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */