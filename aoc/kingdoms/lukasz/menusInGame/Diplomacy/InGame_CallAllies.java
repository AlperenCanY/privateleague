/*     */ package aoc.kingdoms.lukasz.menusInGame.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_ImageSparks;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Diplomacy;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_FlagCiv_GreenRed;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static_ID;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_CallAllies
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  41 */   public static long lTime = 0L;
/*     */   
/*  43 */   public static int iCivID = 0;
/*     */   
/*  45 */   public static String warKey = "";
/*     */   
/*  47 */   public static List<Integer> callToWar = new ArrayList<>();
/*     */   
/*     */   public InGame_CallAllies(int nCivID) {
/*  50 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  52 */     int paddingLeft = CFG.PADDING + Images.boxTitleBORDERWIDTH;
/*  53 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  55 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  57 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  59 */     int buttonYPadding = CFG.PADDING * 2;
/*  60 */     int buttonY = CFG.PADDING;
/*  61 */     int buttonX = paddingLeft;
/*     */     
/*  63 */     callToWar.clear();
/*  64 */     iCivID = nCivID;
/*     */     
/*  66 */     int maxWidth = ImageManager.getImage(Images.warBig).getWidth() + CFG.PADDING * 4;
/*     */     
/*  68 */     int tempTitlePaddingY = CFG.PADDING;
/*  69 */     int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  70 */     int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*     */ 
/*     */     
/*  73 */     menuElements.add(new ButtonFlag_Diplomacy(Game.player.iCivID, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true));
/*  74 */     menuElements.add(new ButtonFlag_Diplomacy(iCivID, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true));
/*     */     
/*  76 */     menuElements.add(new Text_Static_ID(iCivID, Game.getCiv(iCivID).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/*  77 */     menuElements.add(new Text_Static_ID(Game.player.iCivID, Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*     */     
/*  79 */     menuElements.add(new TextIcon_Diplomacy(Images.warBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*     */         {
/*     */           public Color getColorBar() {
/*  82 */             return DiplomacyManager.COLOR_WAR;
/*     */           }
/*     */         });
/*  85 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*     */     try {
/*  89 */       int buttonH = CFG.BUTTON_HEIGHT3;
/*     */       
/*  91 */       List<Integer> allies = DiplomacyManager.declareWar_AlliesAttacker(Game.player.iCivID, iCivID);
/*     */       
/*  93 */       if (WarManager.lWars.containsKey(warKey)) {
/*  94 */         for (int i = allies.size() - 1; i >= 0; i--) {
/*  95 */           if (((War)WarManager.lWars.get(warKey)).isAggressor(((Integer)allies.get(i)).intValue()) || ((War)WarManager.lWars.get(warKey)).isDefender(((Integer)allies.get(i)).intValue())) {
/*  96 */             allies.remove(i);
/*     */           }
/*     */         } 
/*     */       }
/*     */       
/* 101 */       if (allies.size() == 0) {
/* 102 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH));
/* 103 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } else {
/*     */         
/* 106 */         menuElements.add(new Text_StaticBG_ID_FlagCiv("" + Game.lang.get("CallAllies"), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, Game.player.iCivID)
/*     */             {
/*     */               public void actionElement() {
/* 109 */                 List<Integer> allies = DiplomacyManager.declareWar_AlliesAttacker(Game.player.iCivID, InGame_CallAllies.iCivID);
/*     */                 
/* 111 */                 if (allies.size() > 0) {
/* 112 */                   for (int i = allies.size() - 1; i >= 0; i--) {
/* 113 */                     if (InGame_CallAllies.callToWar.contains(allies.get(i))) {
/* 114 */                       for (int a = InGame_CallAllies.callToWar.size() - 1; a >= 0; a--) {
/* 115 */                         if (((Integer)InGame_CallAllies.callToWar.get(a)).equals(allies.get(i))) {
/* 116 */                           InGame_CallAllies.callToWar.remove(a);
/*     */                           
/*     */                           break;
/*     */                         } 
/*     */                       } 
/*     */                     } else {
/* 122 */                       InGame_CallAllies.callToWar.add(allies.get(i));
/*     */                     } 
/*     */                   } 
/*     */                 }
/*     */               }
/*     */             });
/* 128 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */         
/* 131 */         for (int i = 0; i < allies.size(); i++) {
/* 132 */           menuElements.add(new Text_StaticBG_ID_FlagCiv_GreenRed("" + Game.getCiv(((Integer)allies.get(i)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, paddingLeft, buttonY, menuWidth - paddingLeft * 2, buttonH, ((Integer)allies.get(i)).intValue())
/*     */               {
/*     */                 public void actionElement() {
/* 135 */                   if (InGame_CallAllies.callToWar.contains(Integer.valueOf(getCurrent()))) {
/* 136 */                     for (int i = InGame_CallAllies.callToWar.size() - 1; i >= 0; i--) {
/* 137 */                       if (((Integer)InGame_CallAllies.callToWar.get(i)).intValue() == getCurrent()) {
/* 138 */                         InGame_CallAllies.callToWar.remove(i);
/*     */ 
/*     */                         
/*     */                         break;
/*     */                       } 
/*     */                     } 
/*     */                   } else {
/* 145 */                     InGame_CallAllies.callToWar.add(Integer.valueOf(getCurrent()));
/*     */                   } 
/*     */                 }
/*     */ 
/*     */ 
/*     */                 
/*     */                 public boolean getCheckboxState() {
/* 152 */                   return InGame_CallAllies.callToWar.contains(Integer.valueOf(getCurrent()));
/*     */                 }
/*     */ 
/*     */                 
/*     */                 public void buildElementHover() {
/* 157 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 158 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                   
/* 160 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CallAlly") + ": " + Game.getCiv(getCurrent()).getCivName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 161 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.alliance, CFG.PADDING, 0));
/* 162 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 163 */                   nData.clear();
/*     */                   
/* 165 */                   this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */                 }
/*     */               });
/* 168 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         }
/*     */       
/*     */       }
/*     */     
/* 173 */     } catch (Exception ex) {
/* 174 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 177 */     paddingLeft += CFG.PADDING;
/*     */     
/* 179 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 182 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 185 */     menuElements.add(new ButtonGame_ImageSparks(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true, Images.v)
/*     */         {
/*     */           public void actionElement() {
/* 188 */             InGame_CallAllies.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 193 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 194 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 196 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Confirm"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 197 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.v, CFG.PADDING, 0));
/* 198 */             nElements.add(new MenuElement_HoverElement(nData));
/* 199 */             nData.clear();
/*     */             
/* 201 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */ 
/*     */           
/*     */           public int getSFX() {
/* 206 */             return SoundsManager.DIPLOMACY_CLICK;
/*     */           }
/*     */         });
/* 209 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 214 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 216 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 218 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("CallAllies"), true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 221 */             return InGame_CallAllies.lTime;
/*     */           }
/* 223 */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2), menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 228 */     DiplomacyManager.updateInAnimation();
/* 229 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 230 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 233 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 234 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/* 235 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 241 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 246 */     super.setVisible(visible);
/* 247 */     lTime = CFG.currentTimeMillis;
/* 248 */     DiplomacyManager.updateAnimationTime();
/*     */   }
/*     */   
/*     */   public static final void confirm() {
/* 252 */     if (callToWar.size() > 0 && 
/* 253 */       WarManager.lWars.containsKey(warKey)) {
/* 254 */       if (((War)WarManager.lWars.get(warKey)).isDefender(Game.player.iCivID)) {
/* 255 */         for (int i = 0; i < callToWar.size(); i++) {
/* 256 */           ((War)WarManager.lWars.get(warKey)).addDefender(((Integer)callToWar.get(i)).intValue());
/*     */         }
/*     */       }
/* 259 */       else if (((War)WarManager.lWars.get(warKey)).isAggressor(Game.player.iCivID)) {
/* 260 */         for (int i = 0; i < callToWar.size(); i++) {
/* 261 */           ((War)WarManager.lWars.get(warKey)).addAggressor(((Integer)callToWar.get(i)).intValue());
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 267 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Diplomacy\InGame_CallAllies.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */