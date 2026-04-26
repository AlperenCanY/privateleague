/*     */ package aoc.kingdoms.lukasz.menusInGame.Laws;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.LawsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Law3;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Law3_Green;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Law3_Red;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Laws
/*     */   extends Menu
/*     */ {
/*  27 */   public static int lawID = 0;
/*     */   
/*     */   protected static final int ANIMATION_TIME = 60;
/*  30 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_Laws(int nLawID) {
/*  33 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  35 */     this; lawID = nLawID;
/*     */     
/*  37 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  38 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  40 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  42 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  43 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  45 */     int buttonY = CFG.PADDING * 2;
/*  46 */     int buttonX = paddingLeft;
/*     */     int i;
/*  48 */     for (i = 0; i < ((LawsManager.Law)LawsManager.laws.get(lawID)).Law.length; i++) {
/*  49 */       int tempY = buttonY;
/*     */       
/*  51 */       if (((Integer)(Game.getCiv(Game.player.iCivID)).laws.get(lawID)).intValue() == i) {
/*  52 */         menuElements.add(new Button_Law3_Green(Game.lang.get(((LawsManager.Law)LawsManager.laws.get(lawID)).Law[i]), Game.lang.get((((LawsManager.Law)LawsManager.laws.get(lawID)).LawDesc != null) ? ((LawsManager.Law)LawsManager.laws.get(lawID)).LawDesc[i] : (((LawsManager.Law)LawsManager.laws.get(lawID)).Law[i] + ".d")), paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, ((LawsManager.Law)LawsManager.laws.get(lawID)).ImageID[i], lawID, i));
/*     */       }
/*  54 */       else if (((LawsManager.Law)LawsManager.laws.get(lawID)).RequiredTechID[i] >= 0 && !Game.getCiv(Game.player.iCivID).getTechResearched(((LawsManager.Law)LawsManager.laws.get(lawID)).RequiredTechID[i])) {
/*  55 */         menuElements.add(new Button_Law3_Red(Game.lang.get(((LawsManager.Law)LawsManager.laws.get(lawID)).Law[i]), Game.lang.get((((LawsManager.Law)LawsManager.laws.get(lawID)).LawDesc != null) ? ((LawsManager.Law)LawsManager.laws.get(lawID)).LawDesc[i] : (((LawsManager.Law)LawsManager.laws.get(lawID)).Law[i] + ".d")), paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, ((LawsManager.Law)LawsManager.laws.get(lawID)).ImageID[i], lawID, i)
/*     */             {
/*     */               public void actionElement() {
/*  58 */                 if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/*  59 */                   Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*     */                 } else {
/*     */                   
/*  62 */                   Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/*  63 */                   InGame_TechnologyTree.centerToTechID = ((LawsManager.Law)LawsManager.laws.get(getValue1())).RequiredTechID[getValue2()];
/*  64 */                   Game.menuManager.rebuildInGame_TechnologyTree(false, true);
/*     */                 }
/*     */               
/*     */               }
/*     */             });
/*  69 */       } else if (((LawsManager.Law)LawsManager.laws.get(lawID)).RequiredGovernmentID != null && ((LawsManager.Law)LawsManager.laws.get(lawID)).RequiredGovernmentID[i] >= 0 && ((LawsManager.Law)LawsManager.laws.get(lawID)).RequiredGovernmentID[i] != Game.getCiv(Game.player.iCivID).getIdeologyID()) {
/*  70 */         menuElements.add(new Button_Law3_Red(Game.lang.get(((LawsManager.Law)LawsManager.laws.get(lawID)).Law[i]), Game.lang.get((((LawsManager.Law)LawsManager.laws.get(lawID)).LawDesc != null) ? ((LawsManager.Law)LawsManager.laws.get(lawID)).LawDesc[i] : (((LawsManager.Law)LawsManager.laws.get(lawID)).Law[i] + ".d")), paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, ((LawsManager.Law)LawsManager.laws.get(lawID)).ImageID[i], lawID, i)
/*     */             {
/*     */               public void actionElement() {
/*  73 */                 Game.menuManager.addToastNegative(Game.lang.get("Government") + ": ", (Game.ideologiesManager.getIdeology(((LawsManager.Law)LawsManager.laws.get(getValue1())).RequiredGovernmentID[getValue2()])).Name, Images.government);
/*     */               }
/*     */             });
/*     */       } else {
/*     */         
/*  78 */         menuElements.add(new Button_Law3(Game.lang.get(((LawsManager.Law)LawsManager.laws.get(lawID)).Law[i]), Game.lang.get((((LawsManager.Law)LawsManager.laws.get(lawID)).LawDesc != null) ? ((LawsManager.Law)LawsManager.laws.get(lawID)).LawDesc[i] : (((LawsManager.Law)LawsManager.laws.get(lawID)).Law[i] + ".d")), paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, ((LawsManager.Law)LawsManager.laws.get(lawID)).ImageID[i], lawID, i)
/*     */             {
/*     */               public void actionElement() {
/*  81 */                 Game.menuManager.rebuildInGame_LawReform(getValue1(), getValue2());
/*     */               }
/*     */             });
/*     */       } 
/*  85 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       
/*  87 */       List<MenuElement> bonuses = LawsManager.getLawBonuses(lawID, i, paddingLeft + CFG.PADDING, menuWidth);
/*     */       
/*  89 */       if (!bonuses.isEmpty()) {
/*  90 */         for (int a = 0; a < bonuses.size(); a++) {
/*  91 */           ((MenuElement)bonuses.get(a)).setPosY(buttonY);
/*  92 */           menuElements.add(bonuses.get(a));
/*     */           
/*  94 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         } 
/*     */         
/*  97 */         tempY = buttonY - tempY;
/*  98 */         menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(paddingLeft, buttonY - tempY, menuWidth - paddingLeft * 2, tempY));
/*  99 */         buttonY += CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 105 */     buttonY = 0;
/*     */     int iSize;
/* 107 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 108 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 109 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 113 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY * 2);
/*     */     
/* 115 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 117 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get(((LawsManager.Law)LawsManager.laws.get(lawID)).Title), Game.lang.get("Law"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 120 */             return InGame_Laws.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 125 */             return Game.player.iCivID;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 129 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 134 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 135 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 138 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 139 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 140 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 142 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 147 */     super.setVisible(visible);
/* 148 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Laws\InGame_Laws.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */