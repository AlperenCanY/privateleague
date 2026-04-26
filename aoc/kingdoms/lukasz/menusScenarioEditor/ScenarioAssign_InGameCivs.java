/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ScenarioAssign_InGameCivs
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioAssign_InGameCivs() {
/*  28 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  30 */     int paddingLeft = CFG.PADDING * 2;
/*  31 */     int titleHeight = CFG.BUTTON_HEIGHT;
/*     */     
/*  33 */     int menuX = CFG.PADDING * 4;
/*  34 */     int menuY = CFG.BUTTON_HEIGHT + CFG.PADDING * 4 + Images.boxTitleBORDERWIDTH;
/*     */     
/*  36 */     int buttonYPadding = CFG.PADDING * 2;
/*  37 */     int buttonY = buttonYPadding;
/*     */     
/*  39 */     int menuWidth = CFG.LEFT_MENU_WIDTH * 3 / 5;
/*     */     
/*  41 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  43 */     List<Integer> tCivs = new ArrayList<>();
/*     */     
/*  45 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/*  46 */       tCivs.add(Integer.valueOf(i));
/*     */     }
/*     */     
/*  49 */     while (tCivs.size() > 0) {
/*  50 */       int toAddID = 0;
/*     */       
/*  52 */       for (int j = 1, iSize = tCivs.size(); j < iSize; j++) {
/*  53 */         for (int k = 0; k < Math.min(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName().length(), Game.getCiv(((Integer)tCivs.get(j)).intValue()).getCivName().length()); k++) {
/*  54 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName().charAt(k) > Game.getCiv(((Integer)tCivs.get(j)).intValue()).getCivName().charAt(k)) {
/*  55 */             toAddID = j;
/*     */             break;
/*     */           } 
/*  58 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName().charAt(k) < Game.getCiv(((Integer)tCivs.get(j)).intValue()).getCivName().charAt(k)) {
/*     */             break;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/*  64 */       menuElements.add(new ButtonMain(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), 1, CFG.PADDING * 2 + CFG.CIV_FLAG_WIDTH, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */           {
/*     */             public void buildElementHover() {
/*  67 */               if (CFG.isDesktop()) {
/*  68 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  69 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/*  71 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus("CTRL + " + Game.lang.get("ChooseAProvince"), "", Images.council, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD, Colors.HOVER_GOLD));
/*  72 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  73 */                 nData.clear();
/*     */                 
/*  75 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               } else {
/*     */                 
/*  78 */                 this.menuElementHover = null;
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/*  84 */               CFG.iCreateScenario_AssignProvinces_Civ = getCurrent();
/*     */             }
/*     */ 
/*     */             
/*     */             protected Color getColor(boolean isActive) {
/*  89 */               if (getCurrent() == CFG.iCreateScenario_AssignProvinces_Civ) {
/*  90 */                 return Colors.HOVER_GOLD;
/*     */               }
/*     */               
/*  93 */               return super.getColor(isActive);
/*     */             }
/*     */           });
/*  96 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)tCivs.get(toAddID)).intValue());
/*  97 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       
/*  99 */       tCivs.remove(toAddID);
/*     */     } 
/*     */     
/* 102 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/* 108 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/* 109 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 114 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 115 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 116 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/*     */     
/*     */     try {
/* 119 */       for (int i = 0; i < getMenuElementsSize(); i++) {
/* 120 */         if (getMenuElement(i).getIsInView()) {
/* 121 */           Game.getCiv(getMenuElement(i).getCurrent()).getFlag().draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 122 */           ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + getMenuElement(i).getPosX() + getMenuElement(i).getTextPos() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
/*     */         } 
/*     */       } 
/* 125 */     } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/*     */     
/* 127 */     } catch (NullPointerException nullPointerException) {}
/*     */ 
/*     */ 
/*     */     
/* 131 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 138 */     super.updateLanguage();
/* 139 */     getTitle().setText(Game.lang.get("Civilizations"));
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioAssign_InGameCivs.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */