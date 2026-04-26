/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsBudget_Right2;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Loan
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  39 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_Loan() {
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
/*  52 */     int buttonY = CFG.PADDING * 2;
/*  53 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  55 */     int tIconMaxW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  56 */     int tButtonH = CFG.TEXT_HEIGHT + CFG.PADDING * 4;
/*     */     
/*  58 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "+999 999");
/*  59 */     int tButtonRightW = (int)Renderer.glyphLayout.width + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  60 */     int tButtonW = menuWidth - paddingLeft * 2 - CFG.PADDING - tButtonRightW;
/*     */ 
/*     */     
/*  63 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Loan"), Images.loan, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, true));
/*  64 */     menuElements.add(new ButtonStatsBudget_Right2("+" + CFG.getPrecision2(Game.getLoanValue(Game.player.iCivID), 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH));
/*  65 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  67 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Interest") + ": " + CFG.getPrecision2(Game.getLoanInterest(Game.player.iCivID), 100) + "%", Images.gold, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, false)
/*     */         {
/*     */           public void buildElementHover() {
/*  70 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  71 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  73 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Interest") + ": ", CFG.FONT_BOLD));
/*  74 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(Game.getLoanInterest(Game.player.iCivID), 100) + "%", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  75 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.loan, CFG.PADDING, 0));
/*  76 */             nElements.add(new MenuElement_HoverElement(nData));
/*  77 */             nData.clear();
/*     */             
/*  79 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  80 */             nElements.add(new MenuElement_HoverElement(nData));
/*  81 */             nData.clear();
/*     */             
/*  83 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("BaseValue") + ": ", CFG.FONT_REGULAR_SMALL));
/*  84 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(GameValues.loan.LOAN_DEFAULT_INTEREST, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*  85 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.loan, CFG.PADDING, 0));
/*  86 */             nElements.add(new MenuElement_HoverElement(nData));
/*  87 */             nData.clear();
/*     */             
/*  89 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*  92 */     menuElements.add(new ButtonStatsBudget_Right2("+" + CFG.getPrecision2(Game.getLoanInterestValue(Game.player.iCivID), 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*     */         {
/*     */           public void setText(String sText) {
/*  95 */             super.setText(sText);
/*     */             
/*  97 */             this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  98 */             this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  99 */             this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */           }
/*     */         });
/* 102 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 105 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("MonthlyExpenses"), Images.goldNegative, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, true));
/* 106 */     menuElements.add(new ButtonStatsBudget_Right2("-" + CFG.getPrecision2(Game.getLoanMonthlyExpenses(Game.getLoanValue(Game.player.iCivID) + Game.getLoanInterestValue(Game.player.iCivID)), 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*     */         {
/*     */           public void setText(String sText) {
/* 109 */             super.setText(sText);
/*     */             
/* 111 */             this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 112 */             this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 113 */             this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */           }
/*     */         });
/* 116 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 118 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Inflation"), Images.inflation, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, true));
/* 119 */     menuElements.add(new ButtonStatsBudget_Right2("+" + CFG.getPrecision2(GameValues.loan.LOAN_INFLATION * 100.0F, 100) + "%", paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH)
/*     */         {
/*     */           public void setText(String sText) {
/* 122 */             super.setText(sText);
/*     */             
/* 124 */             this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/* 125 */             this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/* 126 */             this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 131 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 132 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 134 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Inflation") + ": ", "+" + CFG.getPrecision2(GameValues.loan.LOAN_INFLATION * 100.0F, 100) + "%", Images.inflation, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 135 */             nElements.add(new MenuElement_HoverElement(nData));
/* 136 */             nData.clear();
/*     */             
/* 138 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 141 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 143 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("Expires") + ": " + Game_Calendar.getNumOfDates_ByTurnID(Game_Calendar.TURN_ID + Game.getLoanExpires()), Images.time, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tButtonH, tIconMaxW, false));
/* 144 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 146 */     menuElements.add(new ButtonStatsBudget(Game.lang.get("MaximumNumberOfLoans") + ": " + (Game.getCiv(Game.player.iCivID)).iLoansSize + " / " + Game.getLoanMaxNumber(Game.player.iCivID), Images.loan, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tButtonH, tIconMaxW, false));
/*     */     
/* 148 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */     
/* 150 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 153 */             Game.menuManager.setVisibleInGame_TakeLoan(false);
/*     */           }
/*     */         });
/* 156 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.BUTTON_HEIGHT2) / 2, true)
/*     */         {
/*     */           public int getSFX() {
/* 159 */             return SoundsManager.SOUND_LOAN;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 164 */             return ((Game.getCiv(Game.player.iCivID)).iLoansSize < Game.getLoanMaxNumber(Game.player.iCivID));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 169 */             if (Game.getCiv(Game.player.iCivID).takeLoan()) {
/* 170 */               InGame_Info.iCivID = Game.player.iCivID;
/* 171 */               InGame_Info.iCivID2 = 0;
/*     */               
/* 173 */               Game.menuManager.rebuildInGame_Info(Game.lang.get("ALoanHasBeenTaken"), Game.lang.get("Loans") + ": " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).iLoansSize, 100) + " / " + Game.getLoanMaxNumber(Game.player.iCivID));
/* 174 */               InGame_Info.imgID = Images.infoCrown;
/*     */               
/* 176 */               Game.player.currSituation.updateCurrentSituation();
/*     */             } 
/*     */             
/* 179 */             Game.menuManager.setVisibleInGame_TakeLoan(false);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 184 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 185 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 187 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("TakeLoan"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 188 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.loan, CFG.PADDING, 0));
/* 189 */             nElements.add(new MenuElement_HoverElement(nData));
/* 190 */             nData.clear();
/*     */             
/* 192 */             float fVal = Game.getLoanValue(Game.player.iCivID);
/* 193 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Gold") + ": ", CFG.FONT_BOLD));
/* 194 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("+" + CFG.getPrecision2(fVal, 100), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 195 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.gold, CFG.PADDING, 0));
/* 196 */             nElements.add(new MenuElement_HoverElement(nData));
/* 197 */             nData.clear();
/*     */ 
/*     */             
/* 200 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Interest") + ": ", CFG.FONT_BOLD));
/* 201 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("+" + CFG.getPrecision2(Game.getLoanInterestValue(Game.player.iCivID), 100), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 202 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.goldNegative, CFG.PADDING, 0));
/* 203 */             nElements.add(new MenuElement_HoverElement(nData));
/* 204 */             nData.clear();
/*     */             
/* 206 */             if ((Game.getCiv(Game.player.iCivID)).iLoansSize >= Game.getLoanMaxNumber(Game.player.iCivID)) {
/* 207 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 208 */               nElements.add(new MenuElement_HoverElement(nData));
/* 209 */               nData.clear();
/*     */               
/* 211 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MaximumNumberOfLoans") + ": ", CFG.FONT_BOLD));
/* 212 */               nData.add(new MenuElement_HoverElement_Type_TextTitle("" + (Game.getCiv(Game.player.iCivID)).iLoansSize + " / " + Game.getLoanMaxNumber(Game.player.iCivID), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 213 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.gold, CFG.PADDING, 0));
/* 214 */               nElements.add(new MenuElement_HoverElement(nData));
/* 215 */               nData.clear();
/*     */             } 
/*     */             
/* 218 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 222 */     menuElements.add(new ButtonGame("+", CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING * 2 + menuWidth - paddingLeft * 2 - CFG.PADDING - CFG.PADDING - CFG.BUTTON_HEIGHT2, buttonY, CFG.BUTTON_HEIGHT2, true)
/*     */         {
/*     */           public int getSFX() {
/* 225 */             return SoundsManager.SOUND_LOAN;
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 230 */             return ((Game.getCiv(Game.player.iCivID)).iLoansSize < Game.getLoanMaxNumber(Game.player.iCivID));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 235 */             if (Game.getCiv(Game.player.iCivID).takeLoan()) {
/* 236 */               InGame_Info.iCivID = Game.player.iCivID;
/* 237 */               InGame_Info.iCivID2 = 0;
/*     */               
/* 239 */               Game.menuManager.rebuildInGame_Info(Game.lang.get("ALoanHasBeenTaken"), Game.lang.get("Loans") + ": " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).iLoansSize, 100) + " / " + Game.getLoanMaxNumber(Game.player.iCivID));
/* 240 */               InGame_Info.imgID = Images.infoCrown;
/*     */               
/* 242 */               Game.player.currSituation.updateCurrentSituation();
/*     */             } 
/*     */             
/* 245 */             if ((Game.getCiv(Game.player.iCivID)).iLoansSize >= Game.getLoanMaxNumber(Game.player.iCivID)) {
/* 246 */               Game.menuManager.setVisibleInGame_TakeLoan(false);
/*     */             }
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 252 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 253 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 255 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("TakeLoan"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 256 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.loan, CFG.PADDING, 0));
/* 257 */             nElements.add(new MenuElement_HoverElement(nData));
/* 258 */             nData.clear();
/*     */             
/* 260 */             float fVal = Game.getLoanValue(Game.player.iCivID);
/* 261 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Gold") + ": ", CFG.FONT_BOLD));
/* 262 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("+" + CFG.getPrecision2(fVal, 100), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 263 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.gold, CFG.PADDING, 0));
/* 264 */             nElements.add(new MenuElement_HoverElement(nData));
/* 265 */             nData.clear();
/*     */ 
/*     */             
/* 268 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Interest") + ": ", CFG.FONT_BOLD));
/* 269 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("+" + CFG.getPrecision2(Game.getLoanInterestValue(Game.player.iCivID), 100), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 270 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.goldNegative, CFG.PADDING, 0));
/* 271 */             nElements.add(new MenuElement_HoverElement(nData));
/* 272 */             nData.clear();
/*     */             
/* 274 */             if ((Game.getCiv(Game.player.iCivID)).iLoansSize >= Game.getLoanMaxNumber(Game.player.iCivID)) {
/* 275 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 276 */               nElements.add(new MenuElement_HoverElement(nData));
/* 277 */               nData.clear();
/*     */               
/* 279 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MaximumNumberOfLoans") + ": ", CFG.FONT_BOLD));
/* 280 */               nData.add(new MenuElement_HoverElement_Type_TextTitle("" + (Game.getCiv(Game.player.iCivID)).iLoansSize + " / " + Game.getLoanMaxNumber(Game.player.iCivID), CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 281 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.gold, CFG.PADDING, 0));
/* 282 */               nElements.add(new MenuElement_HoverElement(nData));
/* 283 */               nData.clear();
/*     */             } 
/*     */             
/* 286 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 289 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 292 */     buttonY = 0;
/*     */     
/* 294 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 295 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 296 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 300 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 302 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 304 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("TakeLoan"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 307 */             return InGame_Loan.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 4, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 311 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 316 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 317 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 320 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 321 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 322 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 328 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 333 */     super.setVisible(visible);
/* 334 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Loan.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */