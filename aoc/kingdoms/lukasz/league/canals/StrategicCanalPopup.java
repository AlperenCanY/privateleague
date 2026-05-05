/*    */ package aoc.kingdoms.lukasz.league.canals;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.menu.Menu;
/*    */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_StrategicCanalBlockedCountries;
/*    */ import aoc.kingdoms.lukasz.menusInGame.Diplomacy.InGame_StrategicCanals;
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import java.lang.reflect.Field;
/*    */ import java.util.List;
/*    */ 
/*    */ public final class StrategicCanalPopup {
/* 14 */   private static int lastProvinceId = -1; public static final int MENU_ID = 903;
/* 15 */   private static String lastCanalId = null;
/*    */ 
/*    */ 
/*    */   
/*    */   public static void open(Menu paramMenu) {
/*    */     try {
/* 21 */       Field field = Game.menuManager.getClass().getDeclaredField("menus");
/* 22 */       field.setAccessible(true);
/* 23 */       List<List> list = (List)field.get(Game.menuManager);
/* 24 */       List<Menu> list1 = list.get(Game.menuManager.IN_GAME);
/* 25 */       list1.set(Game.menuManager.IN_GAME_POP_UP, paramMenu);
/* 26 */       ((Menu)list1.get(Game.menuManager.IN_GAME_POP_UP)).setVisible(true);
/* 27 */       Game.menuManager.setOrderOfMenu(Game.menuManager.IN_GAME_POP_UP);
/* 28 */       MenuManager.IN_GAME_POP_UP_MENU_ID = 903;
/* 29 */     } catch (Exception exception) {
/* 30 */       CFG.exceptionStack(exception);
/* 31 */       Game.menuManager.addToast_Error("Stratejik kanal penceresi acilamadi.");
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void close() {
/* 36 */     lastProvinceId = -1;
/* 37 */     lastCanalId = null;
/* 38 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*    */   }
/*    */   
/*    */   public static void refreshCurrent() {
/*    */     try {
/* 43 */       if (MenuManager.IN_GAME_POP_UP_MENU_ID != 903 || lastCanalId == null || lastCanalId.length() == 0) {
/*    */         return;
/*    */       }
/* 46 */       Field field = Game.menuManager.getClass().getDeclaredField("menus");
/* 47 */       field.setAccessible(true);
/* 48 */       List<List> list = (List)field.get(Game.menuManager);
/* 49 */       List<Menu> list1 = list.get(Game.menuManager.IN_GAME);
/* 50 */       Menu menu = list1.get(Game.menuManager.IN_GAME_POP_UP);
/* 51 */       InGame_StrategicCanals.preferredCanalId = lastCanalId;
/* 52 */       if (menu instanceof InGame_StrategicCanalBlockedCountries) {
/* 53 */         open((Menu)new InGame_StrategicCanalBlockedCountries(lastCanalId));
/*    */       } else {
/* 55 */         open((Menu)new InGame_StrategicCanals());
/*    */       } 
/* 57 */     } catch (Exception exception) {
/* 58 */       CFG.exceptionStack(exception);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void maybeOpenForProvince(int paramInt) {
/* 63 */     int i = paramInt;
/* 64 */     int j = Game.player.iCivID;
/* 65 */     StrategicCanalManager.UpdateCanalControllers();
/* 66 */     StrategicCanal strategicCanal = StrategicCanalManager.getCanalByProvince(i);
/* 67 */     int k = -1;
/*    */     try {
/* 69 */       if (i >= 0 && i < Game.getProvincesSize() && Game.getProvince(i) != null) {
/* 70 */         k = Game.getProvince(i).getCivID();
/*    */       }
/* 72 */     } catch (Exception exception) {
/* 73 */       CFG.exceptionStack(exception);
/*    */     } 
/* 75 */     boolean bool = (strategicCanal != null && (strategicCanal.controllerCountryId == j || k == j)) ? true : false;
/* 76 */     if (!bool) {
/* 77 */       if (MenuManager.IN_GAME_POP_UP_MENU_ID == 903) {
/* 78 */         close();
/*    */       }
/*    */       return;
/*    */     } 
/* 82 */     if (MenuManager.IN_GAME_POP_UP_MENU_ID == 903 && paramInt == lastProvinceId && strategicCanal.id.equals(lastCanalId)) {
/*    */       return;
/*    */     }
/* 85 */     String str = strategicCanal.id;
/* 86 */     lastProvinceId = i;
/* 87 */     lastCanalId = str;
/* 88 */     InGame_StrategicCanals.preferredCanalId = str;
/* 89 */     open((Menu)new InGame_StrategicCanals());
/* 90 */     Gdx.app.postRunnable(() -> {
/*    */           StrategicCanal strategicCanal = StrategicCanalManager.getCanalByProvince(paramInt);
/*    */           if (strategicCanal == null || !paramString.equals(strategicCanal.id))
/*    */             return; 
/*    */           lastProvinceId = paramInt;
/*    */           lastCanalId = paramString;
/*    */           InGame_StrategicCanals.preferredCanalId = paramString;
/*    */           open((Menu)new InGame_StrategicCanals());
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\canals\StrategicCanalPopup.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */