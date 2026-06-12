/*    */ package aoc.kingdoms.lukasz.league.oil;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*    */ import java.lang.reflect.Field;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public final class LeagueOilHudInjector
/*    */ {
/*    */   public static void ensureHud() {
/*    */     try {
/* 15 */       if (Game.menuManager == null || !Game.menuManager.getInGame()) {
/*    */         return;
/*    */       }
/*    */       
/* 19 */       Menu menu = getInGameMenu();
/* 20 */       if (menu == null) {
/*    */         return;
/*    */       }
/*    */       
/* 24 */       List<MenuElement> list = getMenuElements(menu);
/* 25 */       if (list == null) {
/*    */         return;
/*    */       }
/*    */       
/* 29 */       for (byte b = 0; b < list.size(); b++) {
/* 30 */         if (list.get(b) instanceof TextTop_OilHUD) {
/*    */           return;
/*    */         }
/*    */       } 
/*    */       
/* 35 */       list.add(new TextTop_OilHUD());
/* 36 */       setIntField(menu, "iMenuElementsSize", list.size());
/* 37 */       menu.updateScrollable();
/* 38 */       menu.updateLanguage();
/* 39 */     } catch (Exception exception) {
/* 40 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   private static Menu getInGameMenu() throws Exception {
/* 46 */     Field field = getField(Game.menuManager.getClass(), "menus");
/* 47 */     List<List> list = (List)field.get(Game.menuManager);
/* 48 */     int i = getIntField(Game.menuManager, "IN_GAME");
/* 49 */     if (list == null || i < 0 || i >= list.size()) {
/* 50 */       return null;
/*    */     }
/*    */     
/* 53 */     List<Menu> list1 = list.get(i);
/* 54 */     if (list1 == null || list1.isEmpty()) {
/* 55 */       return null;
/*    */     }
/*    */     
/* 58 */     return list1.get(0);
/*    */   }
/*    */ 
/*    */   
/*    */   private static List<MenuElement> getMenuElements(Menu paramMenu) throws Exception {
/* 63 */     Field field = getField(paramMenu.getClass(), "menuElements");
/* 64 */     return (List<MenuElement>)field.get(paramMenu);
/*    */   }
/*    */   
/*    */   private static int getIntField(Object paramObject, String paramString) throws Exception {
/* 68 */     Field field = getField(paramObject.getClass(), paramString);
/* 69 */     return field.getInt(paramObject);
/*    */   }
/*    */   
/*    */   private static void setIntField(Object paramObject, String paramString, int paramInt) throws Exception {
/* 73 */     Field field = getField(paramObject.getClass(), paramString);
/* 74 */     field.setInt(paramObject, paramInt);
/*    */   }
/*    */   
/*    */   private static Field getField(Class<?> paramClass, String paramString) throws Exception {
/* 78 */     Class<?> clazz = paramClass;
/* 79 */     while (clazz != null) {
/*    */       try {
/* 81 */         Field field = clazz.getDeclaredField(paramString);
/* 82 */         field.setAccessible(true);
/* 83 */         return field;
/* 84 */       } catch (NoSuchFieldException noSuchFieldException) {
/* 85 */         clazz = clazz.getSuperclass();
/*    */       } 
/*    */     } 
/*    */     
/* 89 */     throw new NoSuchFieldException(paramString);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\league\oil\LeagueOilHudInjector.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */