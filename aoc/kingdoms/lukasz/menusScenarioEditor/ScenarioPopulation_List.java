/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ScenarioPopulation_List
/*     */   extends Menu
/*     */ {
/*  22 */   public static String sPopulation = "";
/*  23 */   public static int iCivID = -1;
/*     */   
/*     */   public String sDefault;
/*     */   
/*     */   public ScenarioPopulation_List() {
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
/*  39 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  41 */     int textPosX = CFG.PADDING * 4;
/*     */     
/*  43 */     iCivID = -1;
/*  44 */     this.sDefault = Game.lang.get("Default");
/*     */     
/*  46 */     List<Integer> tCivs = new ArrayList<>();
/*     */     
/*  48 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/*  49 */       tCivs.add(Integer.valueOf(i));
/*     */     }
/*     */     
/*  52 */     while (tCivs.size() > 0) {
/*  53 */       int toAddID = 0;
/*     */       
/*  55 */       for (int j = 1, iSize = tCivs.size(); j < iSize; j++) {
/*  56 */         for (int k = 0; k < Math.min(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName().length(), Game.getCiv(((Integer)tCivs.get(j)).intValue()).getCivName().length()); k++) {
/*  57 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName().charAt(k) > Game.getCiv(((Integer)tCivs.get(j)).intValue()).getCivName().charAt(k)) {
/*  58 */             toAddID = j;
/*     */             break;
/*     */           } 
/*  61 */           if (Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName().charAt(k) < Game.getCiv(((Integer)tCivs.get(j)).intValue()).getCivName().charAt(k)) {
/*     */             break;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/*  67 */       menuElements.add(new ButtonMain(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), 1, CFG.PADDING * 2 + CFG.CIV_FLAG_WIDTH, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */           {
/*     */             public void actionElement() {
/*  70 */               ScenarioPopulation_List.iCivID = getCurrent();
/*  71 */               ScenarioPopulation_List.sPopulation = "" + (Game.getCiv(getCurrent())).scenarioEditorData.Population;
/*     */               
/*  73 */               Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SCENARIO_CIV_POPULATION, ScenarioPopulation_List.sPopulation);
/*     */             }
/*     */ 
/*     */             
/*     */             public String getTextToDraw() {
/*  78 */               return super.getTextToDraw() + ": " + (((Game.getCiv(getCurrent())).scenarioEditorData.Population == 0) ? ScenarioPopulation_List.this.sDefault : (String)Integer.valueOf((Game.getCiv(getCurrent())).scenarioEditorData.Population));
/*     */             }
/*     */ 
/*     */             
/*     */             public boolean getIsHovered() {
/*  83 */               return (super.getIsHovered() || ScenarioPopulation_List.iCivID == getCurrent());
/*     */             }
/*     */           });
/*  86 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(((Integer)tCivs.get(toAddID)).intValue());
/*  87 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       
/*  89 */       tCivs.remove(toAddID);
/*     */     } 
/*     */     
/*  92 */     initMenu(new MenuTitle("", 1.0F, titleHeight, true, true), menuX, titleHeight + menuY, menuWidth, Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY * 2), menuElements, true);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void drawEditorMenuBG(SpriteBatch oSB, int iX, int iY, int iWidth, int iHeight, int iTranslateX, int iTranslateY) {
/*  98 */     Renderer.drawBoxCorner(oSB, iX + iTranslateX, iY - getTitle().getHeight() + iTranslateY, iWidth, iHeight + getTitle().getHeight() + CFG.PADDING);
/*  99 */     Renderer.drawBox_EDGE_TOP_LR(oSB, Images.mainBox, iX + iTranslateX, iY + iTranslateY, iWidth, iHeight + CFG.PADDING, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 104 */     drawEditorMenuBG(oSB, getPosX(), getPosY(), getWidth(), getHeight(), iTranslateX, iTranslateY);
/* 105 */     beginClip(oSB, iTranslateX, iTranslateY, menuIsActive);
/* 106 */     drawMenu(oSB, iTranslateX, iTranslateY, menuIsActive);
/*     */     
/*     */     try {
/* 109 */       for (int i = 0; i < getMenuElementsSize(); i++) {
/* 110 */         if (getMenuElement(i).getIsInView()) {
/* 111 */           Game.getCiv(getMenuElement(i).getCurrent()).getFlag().draw(oSB, getPosX() + getMenuElement(i).getPosX() + CFG.PADDING + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY, CFG.CIV_FLAG_WIDTH, CFG.CIV_FLAG_HEIGHT);
/* 112 */           ImageManager.getImage(Images.flag_rect).draw(oSB, getPosX() + getMenuElement(i).getPosX() + getMenuElement(i).getTextPos() / 2 - CFG.CIV_FLAG_WIDTH / 2 + iTranslateX, getMenuElement(i).getPosY() + getMenuPosY() + getMenuElement(i).getHeight() / 2 - CFG.CIV_FLAG_HEIGHT / 2 + iTranslateY);
/*     */         } 
/*     */       } 
/* 115 */     } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
/*     */     
/* 117 */     } catch (NullPointerException nullPointerException) {}
/*     */ 
/*     */ 
/*     */     
/* 121 */     endClip(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 128 */     super.updateLanguage();
/* 129 */     getTitle().setText(Game.lang.get("Default") + ": 0");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\ScenarioPopulation_List.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */