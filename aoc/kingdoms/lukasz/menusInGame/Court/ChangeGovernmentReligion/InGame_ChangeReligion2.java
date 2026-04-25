/*     */ package aoc.kingdoms.lukasz.menusInGame.Court.ChangeGovernmentReligion;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter2;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonReligion2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_Capital;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_CapitalMove;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_SpecialEmpty;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_ChangeReligion2
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  37 */   public static long lTime = 0L;
/*     */   
/*  39 */   public static int toReligionID = 0;
/*     */   
/*     */   public InGame_ChangeReligion2() {
/*  42 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  44 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  45 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  47 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  49 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  50 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  52 */     int buttonY = CFG.PADDING;
/*  53 */     int buttonX = paddingLeft;
/*     */     
/*  55 */     int statH = (Button_CapitalMove.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  60 */     buttonX += Button_Capital.getButtonHeight() + CFG.PADDING;
/*     */     
/*  62 */     buttonY += CFG.PADDING;
/*  63 */     int buttonBGY = buttonY - CFG.PADDING;
/*  64 */     List<MenuElement> nElementsBonuses = Game.religionManager.getMenuElements(toReligionID, buttonX, buttonY, menuWidth - paddingLeft - buttonX, statH);
/*     */     
/*  66 */     if (nElementsBonuses.isEmpty()) {
/*  67 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, buttonX, buttonY, menuWidth - paddingLeft - buttonX, Button_Capital.getButtonHeight() * 3 / 5));
/*     */     }
/*  69 */     else if (nElementsBonuses.size() == 1) {
/*  70 */       ((MenuElement)nElementsBonuses.get(0)).setHeight(Button_Capital.getButtonHeight() * 3 / 5);
/*  71 */       menuElements.add(nElementsBonuses.get(0));
/*     */     } else {
/*     */       
/*  74 */       for (int m = 0; m < nElementsBonuses.size(); m++) {
/*  75 */         if (m > 2) {
/*  76 */           ((MenuElement)nElementsBonuses.get(m)).setPosX(paddingLeft);
/*  77 */           ((MenuElement)nElementsBonuses.get(m)).setWidth(menuWidth - paddingLeft * 2);
/*     */         } 
/*     */         
/*  80 */         menuElements.add(nElementsBonuses.get(m));
/*     */       } 
/*     */     } 
/*     */     
/*  84 */     menuElements.add(new ButtonReligion2(toReligionID, paddingLeft, buttonY, 
/*     */           
/*  86 */           Button_Capital.getButtonHeight(), Button_Capital.getButtonHeight() * 3 / 5)
/*     */         {
/*     */           public void buildElementHover() {
/*  89 */             this.menuElementHover = Game.religionManager.getHoverReligion(this.religionID, Game.player.iCivID);
/*     */           }
/*     */         });
/*     */     
/*  93 */     buttonY = 0;
/*  94 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/*  95 */       buttonY = Math.max(buttonY, ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight());
/*     */     }
/*  97 */     buttonY += CFG.PADDING;
/*  98 */     buttonX = paddingLeft;
/*     */     
/* 100 */     menuElements.add(new Text_StaticBG_ID_FlagCiv_SpecialEmpty(CFG.PADDING + Images.boxTitleBORDERWIDTH, buttonBGY, menuWidth - (CFG.PADDING + Images.boxTitleBORDERWIDTH) * 2, buttonY - buttonBGY));
/* 101 */     buttonY += CFG.PADDING;
/*     */ 
/*     */     
/* 104 */     int iconWidth = (int)Math.ceil((ImageManager.getImage(Images.gold).getWidth() * 1.5F));
/* 105 */     int costW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*     */     
/* 107 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/* 108 */           CFG.getPrecision2(GameValues.religion.CHANGE_RELIGION_COST, 10), Images.gold, paddingLeft, buttonY, costW, CFG.TEXT_HEIGHT + CFG.PADDING * 6, iconWidth));
/*     */ 
/*     */     
/* 111 */     menuElements.add(new TextBonus(Game.lang.get("LegacyPoints") + ": ", "" + 
/* 112 */           CFG.getPrecision2(GameValues.religion.CHANGE_RELIGION_COST_LEGACY, 10), Images.legacy, paddingLeft + costW + CFG.PADDING, buttonY, costW, CFG.TEXT_HEIGHT + CFG.PADDING * 6, iconWidth));
/*     */ 
/*     */     
/* 115 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */     
/* 118 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 121 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/*     */     
/* 125 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2 + CFG.PADDING, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 128 */             InGame_ChangeReligion2.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 133 */             this.menuElementHover = Game.religionManager.getHoverReligion(InGame_ChangeReligion2.toReligionID, Game.player.iCivID);
/*     */           }
/*     */         });
/* 136 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */     
/* 140 */     buttonY = 0;
/*     */     
/* 142 */     for (int j = 0, k = menuElements.size(); j < k; j++) {
/* 143 */       if (buttonY < ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING * 2) {
/* 144 */         buttonY = ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 148 */     menuY = CFG.GAME_HEIGHT / 8;
/*     */     
/* 150 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY * 2);
/*     */     
/* 152 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 154 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter2(Game.getCiv(Game.player.iCivID).getCivName() + ": " + (Game.religionManager.getReligion(toReligionID)).Name, true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 157 */             return InGame_ChangeReligion2.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 162 */             return Game.player.iCivID;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 166 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 171 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 172 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 175 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 176 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 177 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 179 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 184 */     super.setVisible(visible);
/* 185 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 189 */     if (Game.getCiv(Game.player.iCivID).getReligionID() == toReligionID) {
/* 190 */       Game.menuManager.addToast_Error((Game.religionManager.getReligion(Game.getCiv(Game.player.iCivID).getReligionID())).Name + " == " + (Game.religionManager.getReligion(toReligionID)).Name);
/*     */     }
/* 192 */     else if ((Game.getCiv(Game.player.iCivID)).fGold < GameValues.religion.CHANGE_RELIGION_COST) {
/* 193 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(GameValues.religion.CHANGE_RELIGION_COST, 10), Images.gold);
/*     */     }
/* 195 */     else if ((Game.getCiv(Game.player.iCivID)).fLegacy < GameValues.religion.CHANGE_RELIGION_COST_LEGACY) {
/* 196 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(GameValues.religion.CHANGE_RELIGION_COST_LEGACY, 10), Images.legacy);
/*     */     } else {
/*     */       
/* 199 */       (Game.getCiv(Game.player.iCivID)).fGold -= GameValues.religion.CHANGE_RELIGION_COST;
/* 200 */       (Game.getCiv(Game.player.iCivID)).fLegacy -= GameValues.religion.CHANGE_RELIGION_COST_LEGACY;
/*     */       
/* 202 */       Game.getCiv(Game.player.iCivID).setReligionID_UpdateBonuses(toReligionID);
/*     */       
/* 204 */       Game.getCiv(Game.player.iCivID).updateCivStability();
/*     */       
/* 206 */       Game.gameThread.addCivUpdateTotalIncomePerMonth(Game.player.iCivID);
/*     */       
/* 208 */       if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.iGovernmentID) {
/* 209 */         Game.menuManager.rebuildInGame_Government();
/* 210 */         Game.menuManager.setVisibleInGame_Court(true);
/*     */         
/* 212 */         InGame_Court.lTime = 0L;
/*     */       } 
/*     */       
/* 215 */       InGame_Info.iCivID = Game.player.iCivID;
/* 216 */       InGame_Info.iCivID2 = Game.player.iCivID;
/*     */       
/* 218 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("Religion"), (Game.religionManager.getReligion(toReligionID)).Name);
/* 219 */       InGame_Info.imgID = Images.infoCrown;
/*     */       
/* 221 */       Game.menuManager.setVisibleInGame_PopUp(false);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\menusInGame\Court\ChangeGovernmentReligion\InGame_ChangeReligion2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */