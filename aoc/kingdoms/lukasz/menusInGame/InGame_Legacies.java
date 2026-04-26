/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
/*     */ import aoc.kingdoms.lukasz.map.LegacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.Toast;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonLegacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleLegacy;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_Legacies
/*     */   extends Menu
/*     */ {
/*  42 */   public static int UNLOCK_LEGACY_ID = 0;
/*     */   
/*     */   protected static final int ANIMATION_TIME = 60;
/*  45 */   public static long lTime = 0L;
/*     */   
/*  47 */   public static int iActiveCivID = 0;
/*     */   
/*  49 */   public static float bgAlpha = 0.0F;
/*     */   public static long bgTIME;
/*     */   public static long bgTIME_CHANGE;
/*     */   
/*     */   public InGame_Legacies() {
/*  54 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  56 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  57 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  59 */     int menuWidth = ImageManager.getImage(Images.title928).getWidth();
/*     */     
/*  61 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  62 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title928).getHeight();
/*     */     
/*  64 */     int buttonY = 0;
/*  65 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  67 */     List<Integer> tMaxLvlLegacies_Group = new ArrayList<>();
/*  68 */     List<Integer> tCivLvlLegacies_Group = new ArrayList<>();
/*     */     int i;
/*  70 */     for (i = 0; i < LegacyManager.iLegacyGroupsSize; i++) {
/*  71 */       tMaxLvlLegacies_Group.add(Integer.valueOf(0));
/*  72 */       tCivLvlLegacies_Group.add(Integer.valueOf(0));
/*     */     } 
/*     */     
/*  75 */     for (i = 0; i < LegacyManager.iLegaciesSize; i++) {
/*  76 */       tMaxLvlLegacies_Group.set(((LegacyManager.Legacy)LegacyManager.legacies.get(i)).GroupID, Integer.valueOf(((Integer)tMaxLvlLegacies_Group.get(((LegacyManager.Legacy)LegacyManager.legacies.get(i)).GroupID)).intValue() + ((LegacyManager.Legacy)LegacyManager.legacies.get(i)).CostLegacy.length));
/*     */     }
/*     */     
/*  79 */     for (i = 0; i < Game.getCiv(iActiveCivID).getLegaciesSize(); i++) {
/*  80 */       tCivLvlLegacies_Group.set(((LegacyManager.Legacy)LegacyManager.legacies.get((Game.getCiv(iActiveCivID).getCivLegacy(i)).id)).GroupID, Integer.valueOf(((Integer)tCivLvlLegacies_Group.get(((LegacyManager.Legacy)LegacyManager.legacies.get((Game.getCiv(iActiveCivID).getCivLegacy(i)).id)).GroupID)).intValue() + (Game.getCiv(iActiveCivID).getCivLegacy(i)).lvl + 1));
/*     */     }
/*     */     
/*  83 */     menuElements.add(new Text_TitleLegacy(LegacyManager.legacyGroups.get(0), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6, "[" + Game.lang.get("Unlocked") + ": " + tCivLvlLegacies_Group.get(0) + "/" + tMaxLvlLegacies_Group.get(0) + "]"));
/*  84 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */     int currentGroupID;
/*  86 */     for (i = 0, currentGroupID = ((LegacyManager.Legacy)LegacyManager.legacies.get(0)).GroupID; i < LegacyManager.iLegaciesSize; i++) {
/*  87 */       if (((LegacyManager.Legacy)LegacyManager.legacies.get(i)).GroupID != currentGroupID) {
/*  88 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*  89 */         buttonX = Images.boxTitleBORDERWIDTH;
/*     */         
/*  91 */         currentGroupID = ((LegacyManager.Legacy)LegacyManager.legacies.get(i)).GroupID;
/*     */         
/*  93 */         menuElements.add(new Text_TitleLegacy(LegacyManager.legacyGroups.get(currentGroupID), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6, "[" + Game.lang.get("Unlocked") + ": " + tCivLvlLegacies_Group.get(currentGroupID) + "/" + tMaxLvlLegacies_Group.get(currentGroupID) + "]"));
/*  94 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */       } 
/*     */       
/*  97 */       menuElements.add(new ButtonLegacy(buttonX, buttonY, i, Game.getCiv(iActiveCivID).getLegacyLevel(i))
/*     */           {
/*     */             public void actionElement() {
/* 100 */               if (InGame_Legacies.iActiveCivID == Game.player.iCivID) {
/* 101 */                 if (this.currentLvl + 1 < ((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).CostLegacy.length) {
/* 102 */                   InGame_Legacies.UNLOCK_LEGACY_ID = getCurrent();
/*     */ 
/*     */                   
/* 105 */                   InGame_Legacies.unlockLegacy();
/*     */                 } else {
/*     */                   
/* 108 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 109 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 111 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Max") + ": "));
/* 112 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get(((LegacyManager.Legacy)LegacyManager.legacies.get(this.legacyID)).Name), Colors.HOVER_GOLD));
/* 113 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 114 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 115 */                   nData.clear();
/*     */                   
/* 117 */                   Game.menuManager.addToast(new Toast(nElements, 0, 6000));
/*     */                 } 
/*     */               }
/*     */             }
/*     */           });
/* 122 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     } 
/*     */     
/* 125 */     buttonY = 0;
/*     */     int iSize;
/* 127 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 128 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 129 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 133 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 135 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 141 */     if (iActiveCivID == Game.player.iCivID) {
/* 142 */       initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get("CivilizationLegacy"), Game.lang.get("Legacy") + ": " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).fLegacy, 1), false, false, Images.title928)
/*     */           {
/*     */             public long getTime() {
/* 145 */               return InGame_Legacies.lTime;
/*     */             }
/*     */           }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, tMenuHeight, menuElements, true, true);
/*     */     } else {
/*     */       
/* 150 */       initMenu((MenuTitle)new MenuTitleIMG_FlagCenter(Game.lang.get("CivilizationLegacy"), Game.getCiv(iActiveCivID).getCivName(), false, false, Images.title928)
/*     */           {
/*     */             public long getTime() {
/* 153 */               return InGame_Legacies.lTime;
/*     */             }
/*     */ 
/*     */             
/*     */             public int getFlagCivID() {
/* 158 */               return InGame_Legacies.iActiveCivID;
/*     */             }
/*     */           }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, tMenuHeight, menuElements, true, true);
/*     */     } 
/*     */     
/* 163 */     this.drawScrollPositionAlways = false;
/* 164 */     lTime = CFG.currentTimeMillis;
/*     */     
/* 166 */     bgTIME = System.currentTimeMillis();
/* 167 */     bgTIME_CHANGE = System.currentTimeMillis();
/* 168 */     bgAlpha = 0.0F;
/*     */   }
/*     */   
/*     */   public int getInnerTitleHeight() {
/* 172 */     return CFG.TEXT_HEIGHT + CFG.PADDING * 6;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 177 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 178 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 181 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 182 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop928, Images.insideBot928);
/*     */     
/* 184 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 189 */     super.setVisible(visible);
/* 190 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 195 */     super.onHovered();
/* 196 */     Game.menuManager.setOrderOfMenu_InGameLegacies();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 201 */     super.actionCloseMenu();
/* 202 */     Game.menuManager.setViewIDWithoutAnimation(View.IN_GAME);
/*     */   }
/*     */   
/*     */   public static final void unlockLegacy() {
/* 206 */     if (Game.getCiv(Game.player.iCivID).unlockLegacy(UNLOCK_LEGACY_ID)) {
/* 207 */       unlockLegacy_Player();
/*     */     } else {
/*     */       
/* 210 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy"), "", Images.legacy);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void unlockLegacy_Player() {
/*     */     try {
/* 216 */       if (Game.menuManager.getInGameLegacies()) {
/* 217 */         Game.menuManager.rebuildInGame_Legacies();
/* 218 */         Game.menuManager.setOrderOfMenu_InGameLegacies();
/* 219 */         lTime = 0L;
/*     */       } 
/*     */       
/* 222 */       InGame_Info.iCivID = Game.player.iCivID;
/* 223 */       InGame_Info.iCivID2 = 0;
/*     */       
/* 225 */       Game.soundsManager.stopLegacySound();
/*     */       
/* 227 */       switch (Game.getCiv(Game.player.iCivID).getLegacyLevel(UNLOCK_LEGACY_ID)) {
/*     */         case 0:
/* 229 */           Game.soundsManager.playSound(SoundsManager.LEGACY_0);
/*     */           break;
/*     */         case 1:
/* 232 */           Game.soundsManager.playSound(SoundsManager.LEGACY_1);
/*     */           break;
/*     */         default:
/* 235 */           Game.soundsManager.playSound(SoundsManager.LEGACY_2);
/*     */           break;
/*     */       } 
/*     */       
/* 239 */       Game.menuManager.rebuildInGameLegacies_Info(Game.lang.get(((LegacyManager.Legacy)LegacyManager.legacies.get(UNLOCK_LEGACY_ID)).Name), Game.lang.get("Unlocked") + " " + (Game.getCiv(Game.player.iCivID).getLegacyLevel(UNLOCK_LEGACY_ID) + 1) + "/" + ((LegacyManager.Legacy)LegacyManager.legacies.get(UNLOCK_LEGACY_ID)).CostLegacy.length);
/*     */       
/* 241 */       SteamAchievementsManager.unlockAchievement(SteamAchievementsManager.UNLOCK_LEGACY);
/*     */       
/* 243 */       Game.player.currSituation.buildPlayerLegaciesLVL();
/*     */       
/* 245 */       if (Game.menuManager.getVisibleInGame_CivBonuses()) {
/* 246 */         Game.menuManager.rebuildInGame_CivBonuses();
/* 247 */         Game.menuManager.setVisibleInGame_CivBonuses(true);
/* 248 */         InGame_CivBonuses.lTime = 0L;
/*     */       } 
/* 250 */     } catch (Exception ex) {
/* 251 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Legacies.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */