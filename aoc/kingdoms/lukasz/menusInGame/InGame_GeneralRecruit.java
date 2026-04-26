/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.GeneralManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyGeneral;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmyGeneral_Assign;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_GeneralRecruit
/*     */   extends Menu {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  36 */   private long lTime = 0L;
/*     */   
/*     */   public InGame_GeneralRecruit() {
/*  39 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  41 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  42 */     int titleHeight = ImageManager.getImage(Images.title600).getHeight();
/*     */     
/*  44 */     int menuWidth = ImageManager.getImage(Images.insideTop600).getWidth();
/*     */     
/*  46 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  47 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  49 */     int buttonYPadding = CFG.PADDING * 2;
/*  50 */     int buttonY = buttonYPadding;
/*  51 */     int buttonX = paddingLeft;
/*     */     
/*  53 */     int buttonGeneralWidth = (menuWidth - paddingLeft * 2 - CFG.PADDING * 2) / 3;
/*     */     
/*  55 */     Game.player.civilizationGeneralsPool.updatePoolOfGenerals(Game.player.iCivID);
/*     */     
/*  57 */     for (int i = 0; i < Game.player.civilizationGeneralsPool.lGenerals.size(); i++) {
/*  58 */       menuElements.add(new ButtonArmyGeneral_Assign(buttonX, buttonY, buttonGeneralWidth, ((ArmyGeneral)Game.player.civilizationGeneralsPool.lGenerals
/*     */             
/*  60 */             .get(i)).n, Game.player.iCivID, ((ArmyGeneral)Game.player.civilizationGeneralsPool.lGenerals
/*     */             
/*  62 */             .get(i)).getAttack(), ((ArmyGeneral)Game.player.civilizationGeneralsPool.lGenerals
/*  63 */             .get(i)).getDefense(), ((ArmyGeneral)Game.player.civilizationGeneralsPool.lGenerals
/*  64 */             .get(i)).g, ((ArmyGeneral)Game.player.civilizationGeneralsPool.lGenerals
/*  65 */             .get(i)).d, ((ArmyGeneral)Game.player.civilizationGeneralsPool.lGenerals
/*  66 */             .get(i)).m, ((ArmyGeneral)Game.player.civilizationGeneralsPool.lGenerals
/*  67 */             .get(i)).y, true, null, ((ArmyGeneral)Game.player.civilizationGeneralsPool.lGenerals
/*  68 */             .get(i)).sI, ((ArmyGeneral)Game.player.civilizationGeneralsPool.lGenerals
/*  69 */             .get(i)).getCombatExperience()));
/*     */       
/*  71 */       menuElements.add(new ButtonGame(Game.lang.get("Recruit"), CFG.FONT_REGULAR, -1, buttonX, buttonY + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING, buttonGeneralWidth, true)
/*     */           {
/*     */             public void actionElement() {
/*  74 */               if ((Game.getCiv(Game.player.iCivID)).fGold < GeneralManager.getRecruitGoldCost(Game.player.iCivID)) {
/*  75 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(GeneralManager.getRecruitGoldCost(Game.player.iCivID), 100), Images.gold);
/*     */               }
/*  77 */               else if ((Game.getCiv(Game.player.iCivID)).fLegacy < GeneralManager.getRecruitLegacyCost(Game.player.iCivID)) {
/*  78 */                 Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(GeneralManager.getRecruitLegacyCost(Game.player.iCivID), 100), Images.legacy);
/*     */               } else {
/*     */                 
/*  81 */                 String tName = ((ArmyGeneral)Game.player.civilizationGeneralsPool.lGenerals.get(getCurrent())).n;
/*     */                 
/*  83 */                 if (Game.player.civilizationGeneralsPool.recruitGeneralID(Game.player.iCivID, getCurrent(), true)) {
/*  84 */                   InGame_Info.iCivID = Game.player.iCivID;
/*  85 */                   InGame_Info.iCivID2 = 0;
/*     */                   
/*  87 */                   Game.menuManager.rebuildInGame_Info(Game.lang.get("General"), Game.lang.get("Hired") + ": " + tName);
/*  88 */                   InGame_Info.imgID = Images.infoGeneral;
/*     */                 } 
/*     */                 
/*  91 */                 Game.menuManager.setVisibleInGame_GeneralRecruit(false);
/*     */                 
/*  93 */                 if (Game.menuManager.getVisibleInGame_Generals()) {
/*  94 */                   Game.menuManager.rebuildInGame_Generals();
/*  95 */                   Game.menuManager.setVisibleInGame_Generals(true);
/*  96 */                   InGame_Generals.lTime = 0L;
/*     */                 } 
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 103 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 104 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 106 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("RecruitGeneral"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 107 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.general, CFG.PADDING, 0));
/* 108 */               nElements.add(new MenuElement_HoverElement(nData));
/* 109 */               nData.clear();
/*     */               
/* 111 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 112 */               nData.add(new MenuElement_HoverElement_Type_Text("" + GeneralManager.getRecruitGoldCost(Game.player.iCivID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 113 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 114 */               nElements.add(new MenuElement_HoverElement(nData));
/* 115 */               nData.clear();
/*     */               
/* 117 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 118 */               nData.add(new MenuElement_HoverElement_Type_Text("" + GeneralManager.getRecruitLegacyCost(Game.player.iCivID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 119 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 120 */               nElements.add(new MenuElement_HoverElement(nData));
/* 121 */               nData.clear();
/*     */               
/* 123 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 126 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/*     */       
/* 128 */       if (i % 3 == 2) {
/* 129 */         buttonX = paddingLeft;
/* 130 */         buttonY = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } else {
/*     */         
/* 133 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */     
/* 137 */     if (menuElements.size() > 0) {
/* 138 */       buttonY = ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosY() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     }
/*     */     
/* 141 */     int iconWidth = (int)Math.ceil((ImageManager.getImage(Images.gold).getWidth() * 1.5F));
/* 142 */     int costW = (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2;
/*     */     
/* 144 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/* 145 */           GeneralManager.getRecruitGoldCost(Game.player.iCivID), Images.gold, paddingLeft, buttonY, costW, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth));
/*     */ 
/*     */     
/* 148 */     menuElements.add(new TextBonus(Game.lang.get("LegacyPoints") + ": ", "" + 
/* 149 */           GeneralManager.getRecruitLegacyCost(Game.player.iCivID), Images.legacy, paddingLeft + costW + CFG.PADDING, buttonY, costW, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth));
/*     */ 
/*     */     
/* 152 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/* 154 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 156 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 158 */     initMenu((MenuTitle)new MenuTitleIMG("", true, false, Images.title600)
/*     */         {
/*     */           public long getTime() {
/* 161 */             return InGame_GeneralRecruit.this.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 168 */     if (this.lTime + 60L >= CFG.currentTimeMillis) {
/* 169 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 2 / 5 + (int)((CFG.BUTTON_HEIGHT * 2 / 5) * (float)(CFG.currentTimeMillis - this.lTime) / 60.0F);
/*     */     }
/*     */     
/* 172 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 173 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop600, Images.insideBot600);
/*     */     
/* 175 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 176 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 177 */     oSB.setColor(Color.WHITE);
/*     */     
/* 179 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 184 */     super.updateLanguage();
/*     */     
/* 186 */     getTitle().setText(Game.lang.get("SelectGeneralToRecruit"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 191 */     super.setVisible(visible);
/* 192 */     this.lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_GeneralRecruit.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */