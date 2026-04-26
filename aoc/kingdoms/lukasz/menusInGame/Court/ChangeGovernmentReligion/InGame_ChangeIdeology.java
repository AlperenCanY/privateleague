/*     */ package aoc.kingdoms.lukasz.menusInGame.Court.ChangeGovernmentReligion;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter2;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonIdeology_Court;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Capital;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_CapitalMove;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc2;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_ChangeIdeology
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  37 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_ChangeIdeology() {
/*  40 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  42 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  43 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  45 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  47 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  48 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  50 */     int buttonY = CFG.PADDING;
/*  51 */     int buttonX = paddingLeft;
/*     */     
/*  53 */     int statH = (Button_CapitalMove.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/*  55 */     int iconWidth = (int)Math.ceil((ImageManager.getImage(Images.gold).getWidth() * 1.5F));
/*  56 */     int costW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*     */     
/*  58 */     menuElements.add(new ButtonGame(Game.lang.get("Close"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  61 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/*  64 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  66 */     menuElements.add(new Text_Desc2(Game.lang.get("EachGovernmentUnlocksSpecialBonusesThatBoostSpecificAreas"), paddingLeft, buttonY, menuWidth - paddingLeft * 2));
/*  67 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  69 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/*  70 */           CFG.getPrecision2(GameValues.government.CHANGE_GOVERNMENT_COST, 10), Images.gold, paddingLeft, buttonY, costW, CFG.TEXT_HEIGHT + CFG.PADDING * 6, iconWidth));
/*     */ 
/*     */     
/*  73 */     menuElements.add(new TextBonus(Game.lang.get("LegacyPoints") + ": ", "" + 
/*  74 */           CFG.getPrecision2(GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY, 10), Images.legacy, paddingLeft + costW + CFG.PADDING, buttonY, costW, CFG.TEXT_HEIGHT + CFG.PADDING * 6, iconWidth));
/*     */ 
/*     */     
/*  77 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/*  81 */     for (int o = 0; o < Game.ideologiesManager.getIdeologiesSize(); o++) {
/*  82 */       menuElements.add(new Text_Title_v2Center((Game.ideologiesManager.getIdeology(o)).Name, -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  83 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */       
/*  85 */       int buttonBGY = buttonY - CFG.PADDING;
/*     */       
/*  87 */       buttonX += Button_Capital.getButtonHeight() + CFG.PADDING;
/*     */       
/*  89 */       List<MenuElement> nElementsBonuses = Game.ideologiesManager.getMenuElements(o, buttonX, buttonY, menuWidth - paddingLeft - buttonX, statH);
/*     */       int j;
/*  91 */       for (j = 0; j < nElementsBonuses.size(); j++) {
/*  92 */         if (j > 2) {
/*  93 */           ((MenuElement)nElementsBonuses.get(j)).setPosX(paddingLeft);
/*  94 */           ((MenuElement)nElementsBonuses.get(j)).setWidth(menuWidth - paddingLeft * 2);
/*     */         } 
/*     */         
/*  97 */         menuElements.add(nElementsBonuses.get(j));
/*     */       } 
/*     */       
/* 100 */       menuElements.add(new ButtonIdeology_Court(o, paddingLeft, buttonY, 
/*     */             
/* 102 */             Button_Capital.getButtonHeight(), Button_Capital.getButtonHeight())
/*     */           {
/*     */             public void buildElementHover()
/*     */             {
/* 106 */               this.menuElementHover = Game.ideologiesManager.getHoverIdeology(getCurrent(), false, true);
/*     */             }
/*     */ 
/*     */             
/*     */             public void actionElement() {
/* 111 */               if (Game.getCiv(Game.player.iCivID).getIdeologyID() == getCurrent()) {
/* 112 */                 Game.menuManager.addToast_Error((Game.ideologiesManager.getIdeology(Game.getCiv(Game.player.iCivID).getIdeologyID())).Name + " == " + (Game.ideologiesManager.getIdeology(getCurrent())).Name);
/*     */               }
/* 114 */               else if ((Game.getCiv(Game.player.iCivID)).fGold < GameValues.government.CHANGE_GOVERNMENT_COST) {
/* 115 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(GameValues.government.CHANGE_GOVERNMENT_COST, 10), Images.gold);
/*     */               }
/* 117 */               else if ((Game.getCiv(Game.player.iCivID)).fLegacy < GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY) {
/* 118 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY, 10), Images.legacy);
/*     */               }
/* 120 */               else if ((Game.ideologiesManager.getIdeology(getCurrent())).REQUIRED_TECHNOLOGY >= 0 && !Game.getCiv(Game.player.iCivID).getTechResearched((Game.ideologiesManager.getIdeology(getCurrent())).REQUIRED_TECHNOLOGY)) {
/* 121 */                 Game.menuManager.addToastInsufficient(Game.lang.get("RequiredTechnology") + ": ", ((TechnologyTree.Technology)TechnologyTree.lTechnology.get((Game.ideologiesManager.getIdeology(getCurrent())).REQUIRED_TECHNOLOGY)).Name, Game_Calendar.IMG_TECHNOLOGY);
/*     */               } else {
/*     */                 
/* 124 */                 InGame_ChangeIdeology2.toIdeologyID = getCurrent();
/* 125 */                 Game.menuManager.rebuildInGame_ChangeIdeology2();
/*     */               } 
/*     */             }
/*     */           });
/*     */       
/* 130 */       buttonY = 0; int k;
/* 131 */       for (j = 0, k = menuElements.size(); j < k; j++) {
/* 132 */         buttonY = Math.max(buttonY, ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight());
/*     */       }
/* 134 */       buttonY += CFG.PADDING;
/* 135 */       buttonX = paddingLeft;
/*     */       
/* 137 */       if ((Game.ideologiesManager.getIdeology(o)).REQUIRED_TECHNOLOGY >= 0 && !Game.getCiv(Game.player.iCivID).getTechResearched((Game.ideologiesManager.getIdeology(o)).REQUIRED_TECHNOLOGY)) {
/* 138 */         menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 139 */               .get("RequiredTechnology") + ": ", ((TechnologyTree.Technology)TechnologyTree.lTechnology
/* 140 */               .get((Game.ideologiesManager.getIdeology(o)).REQUIRED_TECHNOLOGY)).Name, Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, statH, 
/*     */               
/* 142 */               ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 2)
/*     */             {
/*     */               public Color getColorBonus()
/*     */               {
/* 146 */                 return Colors.HOVER_NEGATIVE;
/*     */               }
/*     */             });
/* 149 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 152 */       menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(CFG.PADDING + Images.boxTitleBORDERWIDTH, buttonBGY, menuWidth - (CFG.PADDING + Images.boxTitleBORDERWIDTH) * 2, buttonY - buttonBGY));
/* 153 */       buttonY += CFG.PADDING;
/*     */     } 
/*     */ 
/*     */     
/* 157 */     buttonY = 0;
/*     */     
/* 159 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 160 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 161 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 165 */     menuY = CFG.GAME_HEIGHT / 8;
/*     */     
/* 167 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY * 2);
/*     */     
/* 169 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 171 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter2(Game.lang.get("ChangeTypeOfGovernment"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 174 */             return InGame_ChangeIdeology.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 179 */             return Game.player.iCivID;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 183 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 188 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 189 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 192 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 193 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 194 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 200 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 205 */     super.setVisible(visible);
/* 206 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\ChangeGovernmentReligion\InGame_ChangeIdeology.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */