/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.Loan;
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
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_LoanRepay
/*     */   extends Menu {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  37 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_LoanRepay() {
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
/*  51 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  53 */     int tIconMaxW = ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  54 */     int tButtonH = CFG.BUTTON_HEIGHT2;
/*     */     
/*  56 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD), "+999 999");
/*  57 */     int tButtonRightW = (int)Renderer.glyphLayout.width + CFG.PADDING * 4 + CFG.PADDING / 2;
/*  58 */     int tButtonW = menuWidth - paddingLeft * 2 - CFG.PADDING - tButtonRightW;
/*     */ 
/*     */     
/*  61 */     menuElements.add(new ButtonGame(Game.lang.get("Close"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  64 */             Game.menuManager.setVisibleInGame_TakeLoanRepay(false);
/*     */           }
/*     */         });
/*  67 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/*  70 */     if ((Game.getCiv(Game.player.iCivID)).iLoansSize == 0) {
/*  71 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT));
/*     */     } else {
/*     */       
/*  74 */       for (int j = 0; j < (Game.getCiv(Game.player.iCivID)).iLoansSize; j++) {
/*  75 */         menuElements.add(new ButtonStatsBudget((j + 1) + ". " + Game.lang.get("Loan") + ", " + Game.lang.get("Expires") + ": " + Game_Calendar.getNumOfDates_ByTurnID(((Loan)(Game.getCiv(Game.player.iCivID)).loans.get(j)).iExpires_TurnID), Images.loan, paddingLeft, buttonY, tButtonW, tButtonH, tIconMaxW, true));
/*     */ 
/*     */         
/*  78 */         menuElements.add(new ButtonStatsBudget_Right2("" + CFG.getPrecision2(((Loan)(Game.getCiv(Game.player.iCivID)).loans.get(j)).fLoanValue - ((Loan)(Game.getCiv(Game.player.iCivID)).loans.get(j)).getLoanValueLeft(), 100), paddingLeft + tButtonW + CFG.PADDING, buttonY, tButtonRightW, tButtonH, j)
/*     */             {
/*     */               public int getSFX() {
/*  81 */                 return SoundsManager.SOUND_LOAN_REPAY;
/*     */               }
/*     */ 
/*     */               
/*     */               public String getTextToDraw() {
/*     */                 try {
/*  87 */                   if (this.lastValue != ((Loan)(Game.getCiv(Game.player.iCivID)).loans.get(this.id)).fLoanValue - ((Loan)(Game.getCiv(Game.player.iCivID)).loans.get(this.id)).getLoanValueLeft()) {
/*  88 */                     float fVal = ((Loan)(Game.getCiv(Game.player.iCivID)).loans.get(this.id)).fLoanValue - ((Loan)(Game.getCiv(Game.player.iCivID)).loans.get(this.id)).getLoanValueLeft();
/*  89 */                     setText(CFG.getPrecision2(fVal, 100));
/*  90 */                     this.lastValue = fVal;
/*     */                     
/*  92 */                     this.nColor = Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*  93 */                     this.nColorH = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_HOVER;
/*  94 */                     this.nColorA = Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE;
/*     */                   } 
/*  96 */                 } catch (IndexOutOfBoundsException ex) {
/*  97 */                   Game.menuManager.rebuildInGame_TakeLoanRepay();
/*  98 */                   InGame_LoanRepay.lTime = 0L;
/*     */                 } 
/*     */                 
/* 101 */                 return super.getTextToDraw();
/*     */               }
/*     */ 
/*     */               
/*     */               public void actionElement() {
/* 106 */                 if (Game.getCiv(Game.player.iCivID).repayLoan(this.id)) {
/* 107 */                   InGame_Info.iCivID = Game.player.iCivID;
/* 108 */                   InGame_Info.iCivID2 = 0;
/*     */                   
/* 110 */                   Game.menuManager.rebuildInGame_Info(Game.lang.get("LoanRepaid"), Game.lang.get("Loans") + ": " + CFG.getPrecision2((Game.getCiv(Game.player.iCivID)).iLoansSize, 100) + " / " + Game.getLoanMaxNumber(Game.player.iCivID));
/* 111 */                   InGame_Info.imgID = Images.infoCrown;
/*     */                   
/* 113 */                   Game.getCiv(Game.player.iCivID).updateTotalIncomePerMonth();
/*     */                 } 
/*     */                 
/* 116 */                 if ((Game.getCiv(Game.player.iCivID)).iLoansSize == 0) {
/* 117 */                   Game.menuManager.setVisibleInGame_TakeLoanRepay(false);
/*     */                 } else {
/*     */                   
/* 120 */                   Game.menuManager.rebuildInGame_TakeLoanRepay();
/* 121 */                   InGame_LoanRepay.lTime = 0L;
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 127 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 128 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 130 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Repay"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 131 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.loan, CFG.PADDING, 0));
/* 132 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 133 */                 nData.clear();
/*     */                 
/* 135 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Gold") + ": ", CFG.FONT_REGULAR_SMALL));
/* 136 */                 nData.add(new MenuElement_HoverElement_Type_Text(getText(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 137 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 138 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 139 */                 nData.clear();
/*     */                 
/* 141 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               }
/*     */             });
/* 144 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */     
/* 148 */     buttonY = 0;
/*     */     
/* 150 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 151 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 152 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 156 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 158 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 160 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("RepayLoans"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 163 */             return InGame_LoanRepay.lTime;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 4, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 167 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 172 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 173 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 176 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 177 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 178 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 184 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 189 */     super.setVisible(visible);
/* 190 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_LoanRepay.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */