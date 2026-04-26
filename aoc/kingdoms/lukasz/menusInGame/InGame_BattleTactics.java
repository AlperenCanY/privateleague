/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Value;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_BattleTactics
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  37 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_BattleTactics() {
/*  40 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  42 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  43 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  45 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  47 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  48 */     int menuY = CFG.GAME_HEIGHT / 4;
/*     */     
/*  50 */     int buttonY = CFG.PADDING;
/*  51 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */ 
/*     */ 
/*     */     
/*  55 */     for (int i = 0; i < GameValues.battleTactics.BATTLE_TACTICS.length; i++) {
/*  56 */       buttonX = paddingLeft;
/*     */       
/*  58 */       menuElements.add(new ButtonCurrentSituation_Value(Game.lang.get(GameValues.battleTactics.BATTLE_TACTICS[i]), Images.battle, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - CFG.BUTTON_HEIGHT2 * 2 - CFG.PADDING * 2, CFG.BUTTON_HEIGHT, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true, i)
/*     */           {
/*     */             public void actionElement() {
/*  61 */               if (Game.getCiv(Game.player.iCivID).getBattleTacticsID() != getCurrent()) {
/*  62 */                 Game.getCiv(Game.player.iCivID).setBattleTacticsID(getCurrent());
/*     */                 
/*  64 */                 if (Game.menuManager.getVisibleInGame_Court()) {
/*  65 */                   Game.menuManager.rebuildInGame_CourtSavePos();
/*  66 */                   Game.menuManager.setVisibleInGame_Court(true);
/*  67 */                   InGame_Court.lTime = 0L;
/*     */                 } 
/*     */                 
/*  70 */                 InGame_Info.iCivID = Game.player.iCivID;
/*  71 */                 InGame_Info.iCivID2 = Game.player.iCivID;
/*     */                 
/*  73 */                 Game.menuManager.rebuildInGame_Info(Game.lang.get("BattleTactics"), Game.lang.get(GameValues.battleTactics.BATTLE_TACTICS[Game.getCiv(Game.player.iCivID).getBattleTacticsID()]));
/*  74 */                 InGame_Info.imgID = Images.infoCrown;
/*     */               } 
/*     */               
/*  77 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/*  82 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  83 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/*  85 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(getText(), Colors.HOVER_GOLD));
/*  86 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.battle, CFG.PADDING, 0));
/*  87 */               nElements.add(new MenuElement_HoverElement(nData));
/*  88 */               nData.clear();
/*     */               
/*  90 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", (
/*  91 */                     (GameValues.battleTactics.BATTLE_TACTICS_ATTACK[getCurrent()] > 0) ? "+" : "") + GameValues.battleTactics.BATTLE_TACTICS_ATTACK[getCurrent()], Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, 
/*  92 */                     (GameValues.battleTactics.BATTLE_TACTICS_ATTACK[getCurrent()] == 0) ? Colors.HOVER_NEUTRAL : ((GameValues.battleTactics.BATTLE_TACTICS_ATTACK[getCurrent()] > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/*  93 */               nElements.add(new MenuElement_HoverElement(nData));
/*  94 */               nData.clear();
/*     */ 
/*     */               
/*  97 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", (
/*  98 */                     (GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[getCurrent()] > 0) ? "+" : "") + GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[getCurrent()], Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, 
/*  99 */                     (GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[getCurrent()] == 0) ? Colors.HOVER_NEUTRAL : ((GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[getCurrent()] > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 100 */               nElements.add(new MenuElement_HoverElement(nData));
/* 101 */               nData.clear();
/*     */               
/* 103 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */ 
/*     */             
/*     */             protected Color getColor(boolean isActive) {
/* 108 */               if (getCurrent() == Game.getCiv(Game.player.iCivID).getBattleTacticsID()) {
/* 109 */                 return Colors.HOVER_GOLD;
/*     */               }
/*     */               
/* 112 */               return super.getColor(isActive);
/*     */             }
/*     */           });
/* 115 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 117 */       menuElements.add(new TextIcon2_Value(((GameValues.battleTactics.BATTLE_TACTICS_ATTACK[i] > 0) ? "+" : "") + GameValues.battleTactics.BATTLE_TACTICS_ATTACK[i], Images.attack, buttonX, buttonY, CFG.BUTTON_HEIGHT2, CFG.BUTTON_HEIGHT, i)
/*     */           {
/*     */             public void buildElementHover() {
/* 120 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 121 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 123 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsAttack") + ": ", (
/* 124 */                     (GameValues.battleTactics.BATTLE_TACTICS_ATTACK[getCurrent()] > 0) ? "+" : "") + GameValues.battleTactics.BATTLE_TACTICS_ATTACK[getCurrent()], Images.attack, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, 
/* 125 */                     (GameValues.battleTactics.BATTLE_TACTICS_ATTACK[getCurrent()] == 0) ? Colors.HOVER_NEUTRAL : ((GameValues.battleTactics.BATTLE_TACTICS_ATTACK[getCurrent()] > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 126 */               nElements.add(new MenuElement_HoverElement(nData));
/* 127 */               nData.clear();
/*     */               
/* 129 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */ 
/*     */             
/*     */             protected Color getColor(boolean isActive) {
/* 134 */               if (getIsHovered()) {
/* 135 */                 return super.getColor(isActive);
/*     */               }
/*     */               
/* 138 */               return (GameValues.battleTactics.BATTLE_TACTICS_ATTACK[getCurrent()] == 0) ? Colors.HOVER_NEUTRAL : ((GameValues.battleTactics.BATTLE_TACTICS_ATTACK[getCurrent()] > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE);
/*     */             }
/*     */           });
/* 141 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 143 */       menuElements.add(new TextIcon2_Value(((GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[i] > 0) ? "+" : "") + GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[i], Images.defense, buttonX, buttonY, CFG.BUTTON_HEIGHT2, CFG.BUTTON_HEIGHT, i)
/*     */           {
/*     */             public void buildElementHover() {
/* 146 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 147 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 149 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnitsDefense") + ": ", (
/* 150 */                     (GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[getCurrent()] > 0) ? "+" : "") + GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[getCurrent()], Images.defense, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, 
/* 151 */                     (GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[getCurrent()] == 0) ? Colors.HOVER_NEUTRAL : ((GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[getCurrent()] > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)));
/* 152 */               nElements.add(new MenuElement_HoverElement(nData));
/* 153 */               nData.clear();
/*     */               
/* 155 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */ 
/*     */             
/*     */             protected Color getColor(boolean isActive) {
/* 160 */               if (getIsHovered()) {
/* 161 */                 return super.getColor(isActive);
/*     */               }
/*     */               
/* 164 */               return (GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[getCurrent()] == 0) ? Colors.HOVER_NEUTRAL : ((GameValues.battleTactics.BATTLE_TACTICS_DEFENSE[getCurrent()] > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE);
/*     */             }
/*     */           });
/*     */       
/* 168 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 171 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 173 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 175 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("BattleTactics"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 178 */             return InGame_BattleTactics.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 4, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 182 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 187 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 188 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 191 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 192 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 193 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */     
/* 197 */     oSB.setColor(Color.WHITE);
/*     */     
/* 199 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 204 */     super.setVisible(visible);
/* 205 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_BattleTactics.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */