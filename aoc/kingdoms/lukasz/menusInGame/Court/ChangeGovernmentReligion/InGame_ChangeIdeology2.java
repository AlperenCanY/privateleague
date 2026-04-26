/*     */ package aoc.kingdoms.lukasz.menusInGame.Court.ChangeGovernmentReligion;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter2;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonIdeology_Court;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Capital;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_CapitalMove;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_ChangeIdeology2
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  35 */   public static long lTime = 0L;
/*     */   
/*  37 */   public static int toIdeologyID = 0;
/*     */   
/*     */   public InGame_ChangeIdeology2() {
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
/*  50 */     int buttonY = 0;
/*  51 */     int buttonX = paddingLeft;
/*     */     
/*  53 */     int statH = (Button_CapitalMove.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/*  55 */     menuElements.add(new Text_Title_v2Center((Game.ideologiesManager.getIdeology(toIdeologyID)).Name, -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  56 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/*  58 */     int buttonBGY = buttonY - CFG.PADDING;
/*     */     
/*  60 */     buttonX += Button_Capital.getButtonHeight() + CFG.PADDING;
/*     */     
/*  62 */     List<MenuElement> nElementsBonuses = Game.ideologiesManager.getMenuElements(toIdeologyID, buttonX, buttonY, menuWidth - paddingLeft - buttonX, statH);
/*     */     int i;
/*  64 */     for (i = 0; i < nElementsBonuses.size(); i++) {
/*  65 */       if (i > 2) {
/*  66 */         ((MenuElement)nElementsBonuses.get(i)).setPosX(paddingLeft);
/*  67 */         ((MenuElement)nElementsBonuses.get(i)).setWidth(menuWidth - paddingLeft * 2);
/*     */       } 
/*     */       
/*  70 */       menuElements.add(nElementsBonuses.get(i));
/*     */     } 
/*     */     
/*  73 */     menuElements.add(new ButtonIdeology_Court(toIdeologyID, paddingLeft, buttonY, 
/*     */           
/*  75 */           Button_Capital.getButtonHeight(), Button_Capital.getButtonHeight())
/*     */         {
/*     */           public void buildElementHover()
/*     */           {
/*  79 */             this.menuElementHover = Game.ideologiesManager.getHoverIdeology(getCurrent(), false, false);
/*     */           }
/*     */         });
/*     */     
/*  83 */     buttonY = 0; int iSize;
/*  84 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/*  85 */       buttonY = Math.max(buttonY, ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight());
/*     */     }
/*  87 */     buttonY += CFG.PADDING;
/*  88 */     buttonX = paddingLeft;
/*     */     
/*  90 */     menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(CFG.PADDING + Images.boxTitleBORDERWIDTH, buttonBGY, menuWidth - (CFG.PADDING + Images.boxTitleBORDERWIDTH) * 2, buttonY - buttonBGY));
/*  91 */     buttonY += CFG.PADDING;
/*     */     
/*  93 */     int iconWidth = (int)Math.ceil((ImageManager.getImage(Images.gold).getWidth() * 1.5F));
/*  94 */     int costW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*     */     
/*  96 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/*  97 */           CFG.getPrecision2(GameValues.government.CHANGE_GOVERNMENT_COST, 10), Images.gold, paddingLeft, buttonY, costW, CFG.TEXT_HEIGHT + CFG.PADDING * 6, iconWidth));
/*     */ 
/*     */     
/* 100 */     menuElements.add(new TextBonus(Game.lang.get("LegacyPoints") + ": ", "" + 
/* 101 */           CFG.getPrecision2(GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY, 10), Images.legacy, paddingLeft + costW + CFG.PADDING, buttonY, costW, CFG.TEXT_HEIGHT + CFG.PADDING * 6, iconWidth));
/*     */ 
/*     */     
/* 104 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */     
/* 107 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 110 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/*     */     
/* 114 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2 + CFG.PADDING, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 117 */             InGame_ChangeIdeology2.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 122 */             this.menuElementHover = Game.ideologiesManager.getHoverIdeology(InGame_ChangeIdeology2.toIdeologyID, false, true);
/*     */           }
/*     */         });
/* 125 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 129 */     buttonY = 0;
/*     */     
/* 131 */     for (int j = 0, k = menuElements.size(); j < k; j++) {
/* 132 */       if (buttonY < ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING * 2) {
/* 133 */         buttonY = ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 137 */     menuY = CFG.GAME_HEIGHT / 8;
/*     */     
/* 139 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY * 2);
/*     */     
/* 141 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 143 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter2(Game.lang.get("ChangeTypeOfGovernment"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 146 */             return InGame_ChangeIdeology2.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 151 */             return Game.player.iCivID;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 155 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 160 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 161 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 164 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 165 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 166 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 172 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 177 */     super.setVisible(visible);
/* 178 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 182 */     if (Game.getCiv(Game.player.iCivID).getIdeologyID() == toIdeologyID) {
/* 183 */       Game.menuManager.addToast_Error((Game.ideologiesManager.getIdeology(Game.getCiv(Game.player.iCivID).getIdeologyID())).Name + " == " + (Game.ideologiesManager.getIdeology(toIdeologyID)).Name);
/*     */     }
/* 185 */     else if ((Game.getCiv(Game.player.iCivID)).fGold < GameValues.government.CHANGE_GOVERNMENT_COST) {
/* 186 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(GameValues.government.CHANGE_GOVERNMENT_COST, 10), Images.gold);
/*     */     }
/* 188 */     else if ((Game.getCiv(Game.player.iCivID)).fLegacy < GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY) {
/* 189 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(GameValues.government.CHANGE_GOVERNMENT_COST_LEGACY, 10), Images.legacy);
/*     */     }
/* 191 */     else if ((Game.ideologiesManager.getIdeology(toIdeologyID)).REQUIRED_TECHNOLOGY >= 0 && !Game.getCiv(Game.player.iCivID).getTechResearched((Game.ideologiesManager.getIdeology(toIdeologyID)).REQUIRED_TECHNOLOGY)) {
/* 192 */       Game.menuManager.addToastInsufficient(Game.lang.get("RequiredTechnology") + ": ", ((TechnologyTree.Technology)TechnologyTree.lTechnology.get((Game.ideologiesManager.getIdeology(toIdeologyID)).REQUIRED_TECHNOLOGY)).Name, Game_Calendar.IMG_TECHNOLOGY);
/*     */     }
/* 194 */     else if (Game.ideologiesManager.changeGovernmentType(Game.player.iCivID, toIdeologyID, false)) {
/* 195 */       if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.iGovernmentID) {
/* 196 */         Game.menuManager.rebuildInGame_Government();
/* 197 */         Game.menuManager.setVisibleInGame_Court(true);
/*     */         
/* 199 */         InGame_Court.lTime = 0L;
/*     */       } 
/*     */       
/* 202 */       InGame_Info.iCivID = Game.player.iCivID;
/* 203 */       InGame_Info.iCivID2 = 0;
/*     */       
/* 205 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("Government"), (Game.ideologiesManager.getIdeology(toIdeologyID)).Name);
/* 206 */       InGame_Info.imgID = Images.infoCrown;
/*     */       
/* 208 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\ChangeGovernmentReligion\InGame_ChangeIdeology2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */