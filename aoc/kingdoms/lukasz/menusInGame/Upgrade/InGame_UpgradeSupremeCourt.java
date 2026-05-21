/*     */ package aoc.kingdoms.lukasz.menusInGame.Upgrade;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_SupremeCourt;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_IncreaseTaxEfficiency;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_UpgradeSupremeCourt
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  40 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_UpgradeSupremeCourt() {
/*  43 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  45 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  46 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  48 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  50 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  51 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  53 */     int buttonY = CFG.PADDING;
/*  54 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  56 */     int statsY = buttonY;
/*     */     
/*  58 */     menuElements.add(new Button_SupremeCourt(paddingLeft, buttonY));
/*  59 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 3;
/*  60 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  62 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*  63 */     int statW = menuWidth - buttonX - paddingLeft;
/*  64 */     int statH = (Button_SupremeCourt.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/*  66 */     menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.get("Level") + ": " + Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() + " / " + Game.getSupremeCourt_MaxLvl(Game.player.iCivID), buttonX, statsY, statW, statH));
/*  67 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  69 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  70 */           .get("CorruptionPerLevel") + ": ", 
/*  71 */           CFG.getPrecision2(GameValues.supremeCourt.SUPREME_COURT_CORRUPTION_REDUCTION_PER_LVL * 100.0F, 100) + "%", Images.corruption, buttonX, statsY, statW, statH, maxIconW));
/*     */ 
/*     */     
/*  74 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  76 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  77 */           .get("Corruption") + ": ", "" + 
/*  78 */           CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getCorruption() * 100.0F, 100) + "%", Images.corruption, buttonX, statsY, statW, statH, maxIconW)
/*     */         {
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/*  83 */             return (Game.getCiv(Game.player.iCivID).getCorruption() > 0.0F) ? Colors.COLOR_TEXT_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_POSITIVE;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  88 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  89 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  91 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Corruption") + ": ", CFG.FONT_BOLD));
/*  92 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getCorruption() * 100.0F, 100) + "%", CFG.FONT_BOLD, (Game.getCiv(Game.player.iCivID).getCorruption() > 0.005F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/*  93 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.corruption, CFG.PADDING, 0));
/*  94 */             nElements.add(new MenuElement_HoverElement(nData));
/*  95 */             nData.clear();
/*     */             
/*  97 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  98 */             nElements.add(new MenuElement_HoverElement(nData));
/*  99 */             nData.clear();
/*     */             
/* 101 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceIncome") + ": ", CFG.FONT_REGULAR_SMALL));
/* 102 */             nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getCorruption() * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getCiv(Game.player.iCivID).getCorruption() > 0.005F) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 103 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.gold, CFG.PADDING, 0));
/* 104 */             nElements.add(new MenuElement_HoverElement(nData));
/* 105 */             nData.clear();
/*     */             
/* 107 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */ 
/*     */     
/* 112 */     menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/* 113 */           CFG.getPrecision2(Game.getSupremeCourt_Cost(Game.player.iCivID), 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, 
/* 114 */           ImageManager.getImage(Images.gold).getWidth()));
/* 115 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 120 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 123 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 126 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 129 */             InGame_UpgradeSupremeCourt.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 134 */             this.menuElementHover = InGame_Court_IncreaseTaxEfficiency.getHoverSupremeCourt();
/*     */           }
/*     */         });
/*     */     
/* 138 */     menuElements.add(new ButtonGame("+", CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING * 2 + menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2, buttonY, CFG.BUTTON_HEIGHT2, true)
/*     */         {
/*     */           public void actionElement() {
/* 141 */             InGame_Court_IncreaseTaxEfficiency.upgradeSupremeCourt();
/*     */             
/* 143 */             if (Game.getCiv(Game.player.iCivID).getSupremeCourtLevel() >= Game.getSupremeCourt_MaxLvl(Game.player.iCivID)) {
/* 144 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             } else {
/* 146 */               Game.menuManager.rebuildInGame_UpgradeSupremeCourt();
/*     */             } 
/*     */             
/* 149 */             if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.iGovernmentID) {
/* 150 */               Game.menuManager.rebuildInGame_Government_SavePos();
/* 151 */               Game.menuManager.setVisibleInGame_Court(true);
/*     */               
/* 153 */               InGame_Court.lTime = 0L;
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 159 */             this.menuElementHover = InGame_Court_IncreaseTaxEfficiency.getHoverSupremeCourt();
/*     */           }
/*     */         });
/*     */     
/* 163 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 166 */     buttonY = 0;
/*     */     
/* 168 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 169 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 170 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 174 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 176 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 178 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("UpgradeSupremeCourt"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 181 */             return InGame_UpgradeSupremeCourt.lTime;
/*     */           }
/*     */         }, CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 4, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 185 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 190 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 191 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 194 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 195 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/*     */ 
/*     */     
/* 198 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 199 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 200 */     oSB.setColor(Color.WHITE);
/*     */     
/* 202 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 207 */     super.setVisible(visible);
/* 208 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 212 */     int upgradeCount = aoc.kingdoms.lukasz.jakowski.AA_KeyManager.CTRL_HOLD ? Math.max(1, Game.getSupremeCourt_MaxLvl(Game.player.iCivID) - Game.getCiv(Game.player.iCivID).getSupremeCourtLevel()) : 1;
/*     */     for (int i = 0; i < upgradeCount; i++) {
/*     */       InGame_Court_IncreaseTaxEfficiency.upgradeSupremeCourt();
/*     */     }
/*     */     
/* 214 */     if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.iGovernmentID) {
/* 215 */       Game.menuManager.rebuildInGame_Government_SavePos();
/* 216 */       Game.menuManager.setVisibleInGame_Court(true);
/*     */       
/* 218 */       InGame_Court.lTime = 0L;
/*     */     } 
/*     */     
/* 221 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */   }
/*     */ }


/* Location:              C:\Users\PC\Downloads\multi-hotjoin-client-consent-async2.jar!\aoc\kingdoms\lukasz\menusInGame\Upgrade\InGame_UpgradeSupremeCourt.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
