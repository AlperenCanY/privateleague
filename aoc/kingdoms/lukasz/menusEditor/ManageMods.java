/*     */ package aoc.kingdoms.lukasz.menusEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation_Value_Mods;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.codedisaster.steamworks.SteamUGC;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ManageMods
/*     */   extends Menu
/*     */ {
/*     */   public ManageMods() {
/*  36 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  38 */     int paddingLeft = CFG.PADDING * 2;
/*  39 */     int titleHeight = CFG.BUTTON_HEIGHT + CFG.BUTTON_HEIGHT / 2;
/*     */     
/*  41 */     int menuX = CFG.GAME_WIDTH / 10;
/*  42 */     int menuY = CFG.GAME_HEIGHT / 10;
/*     */     
/*  44 */     int buttonYPadding = CFG.PADDING * 2;
/*  45 */     int buttonY = buttonYPadding;
/*     */     
/*  47 */     menuElements.add(new ButtonMain(Game.lang.get("Back"), 1, -1, paddingLeft, CFG.PADDING, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  50 */             Renderer.drawArmyInProvince = true;
/*  51 */             Game.menuManager.setViewID(View.EDITOR);
/*     */           }
/*     */         });
/*  54 */     buttonY += ((MenuElement)menuElements.get(0)).getHeight() + buttonYPadding;
/*     */     int i;
/*  56 */     for (i = 0; i < SteamManager.itemsInstalledAll.size(); i++) {
/*  57 */       menuElements.add(new ButtonCurrentSituation_Value_Mods(SteamManager.modsFoldersAll_ModName.get(i), Images.technology2, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true, i, SteamManager.isTurnedOn(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalledAll.get(i)).getFolder()))
/*     */           {
/*     */             public void actionElement() {
/*  60 */               SteamManager.addModsTurnedOff(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalledAll.get(getCurrent())).getFolder());
/*     */               
/*  62 */               setCheckboxState(SteamManager.isTurnedOn(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalledAll.get(getCurrent())).getFolder()));
/*     */               
/*  64 */               Game.menuManager.addToastGold(Game.lang.get("GameNeedsToBeRestartedToApplyTheChanges"), Images.settings);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/*  69 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  70 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/*  72 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("On") + " / " + Game.lang.get("Off"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  73 */               nElements.add(new MenuElement_HoverElement(nData));
/*  74 */               nData.clear();
/*     */               
/*  76 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/*  79 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */     
/*  82 */     for (i = 0; i < SteamManager.modsFoldersAll.size(); i++) {
/*  83 */       menuElements.add(new ButtonCurrentSituation_Value_Mods(SteamManager.modsFoldersAll.get(i), Images.technology2, paddingLeft, buttonY, CFG.LEFT_MENU_WIDTH2 - paddingLeft * 2, CFG.BUTTON_HEIGHT, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true, i, SteamManager.isTurnedOn(SteamManager.modsFoldersAll.get(i)))
/*     */           {
/*     */             public void actionElement() {
/*  86 */               SteamManager.addModsTurnedOff(SteamManager.modsFoldersAll.get(getCurrent()));
/*     */               
/*  88 */               setCheckboxState(SteamManager.isTurnedOn(SteamManager.modsFoldersAll.get(getCurrent())));
/*     */               
/*  90 */               Game.menuManager.addToastGold(Game.lang.get("GameNeedsToBeRestartedToApplyTheChanges"), Images.settings);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/*  95 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  96 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/*  98 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("On") + " / " + Game.lang.get("Off"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  99 */               nElements.add(new MenuElement_HoverElement(nData));
/* 100 */               nData.clear();
/*     */               
/* 102 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */             }
/*     */           });
/* 105 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */ 
/*     */     
/* 109 */     initMenu(new MenuTitle(Game.lang.get("InstalledMods"), 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, CFG.LEFT_MENU_WIDTH2, CFG.GAME_HEIGHT - titleHeight - menuY - CFG.PADDING * 2, menuElements, true, false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 114 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 115 */     Renderer.drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight() + CFG.PADDING, iTranslateX, iTranslateY);
/* 116 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusEditor\ManageMods.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */