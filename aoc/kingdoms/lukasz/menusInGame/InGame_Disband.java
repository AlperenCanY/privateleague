/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonReorganize;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Disband
/*     */   extends Menu
/*     */ {
/*     */   public static boolean restartAnimation = true;
/*     */   protected static final int ANIMATION_TIME = 60;
/*  40 */   public static long lTime = 0L;
/*     */   
/*  42 */   public static ArmyDivision armyLeft = new ArmyDivision(0, 0, new ArrayList());
/*  43 */   public static ArmyDivision armyRight = new ArmyDivision(0, 0, new ArrayList());
/*     */   
/*     */   public InGame_Disband() {
/*  46 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  48 */     int paddingLeft = CFG.PADDING * 4;
/*  49 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  51 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/*  53 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  54 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  56 */     int buttonYPadding = CFG.PADDING * 2;
/*  57 */     int buttonY = buttonYPadding;
/*     */     
/*  59 */     int buttonX = menuWidth / 4 - ButtonArmy.getButtonWidth() / 2;
/*     */     
/*  61 */     int numOfUnits = 0;
/*     */     int i;
/*  63 */     for (i = 0; i < armyLeft.iArmyRegimentSize; i++) {
/*  64 */       numOfUnits += ((ArmyRegiment)armyLeft.lArmyRegiment.get(i)).num;
/*     */     }
/*     */     
/*  67 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  70 */             InGame_Disband.this.setVisible(false);
/*     */           }
/*     */         });
/*  73 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  75 */     menuElements.add(new ButtonReorganize(Game.lang.get("Army"), "" + numOfUnits, 0, buttonY, menuWidth / 2)
/*     */         {
/*     */           public void actionElement() {
/*  78 */             for (int i = InGame_Disband.armyLeft.iArmyRegimentSize - 1; i >= 0; i--) {
/*  79 */               InGame_Disband.armyRight.addRegiment(InGame_Disband.armyLeft.lArmyRegiment.get(i));
/*  80 */               InGame_Disband.armyLeft.removeRegiment(i);
/*     */             } 
/*     */             
/*  83 */             Game.menuManager.rebuildInGame_DisbandUnits();
/*  84 */             InGame_Disband.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  89 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  90 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  92 */             int numOfUnits = 0;
/*     */             
/*  94 */             for (int i = 0; i < InGame_Disband.armyLeft.iArmyRegimentSize; i++) {
/*  95 */               numOfUnits += ((ArmyRegiment)InGame_Disband.armyLeft.lArmyRegiment.get(i)).num;
/*     */             }
/*     */             
/*  98 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("DisbandUnits") + ": "));
/*  99 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + numOfUnits, Colors.HOVER_GOLD));
/* 100 */             nElements.add(new MenuElement_HoverElement(nData));
/* 101 */             nData.clear();
/*     */             
/* 103 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 104 */             nElements.add(new MenuElement_HoverElement(nData));
/* 105 */             nData.clear();
/*     */             
/* 107 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ManpowerRecoveryFromADisbandedArmy") + ": ", CFG.FONT_REGULAR_SMALL));
/* 108 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getManpowerRecoveryFromADisbandedArmy(Game.player.iCivID) * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 109 */             nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_DISBAND, CFG.PADDING, 0));
/* 110 */             nElements.add(new MenuElement_HoverElement(nData));
/* 111 */             nData.clear();
/*     */             
/* 113 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 116 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 118 */     for (i = 0; i < armyLeft.iArmyRegimentSize; i++) {
/* 119 */       menuElements.add(new ButtonArmy("" + ((ArmyRegiment)armyLeft.lArmyRegiment.get(i)).num, 1, armyLeft.civID, buttonX, buttonY, ((ArmyRegiment)armyLeft.lArmyRegiment.get(i)).uID, ((ArmyRegiment)armyLeft.lArmyRegiment.get(i)).aID, i, -1)
/*     */           {
/*     */             public void actionElement() {
/* 122 */               InGame_Disband.armyRight.addRegiment(InGame_Disband.armyLeft.lArmyRegiment.get(getCurrent()));
/* 123 */               InGame_Disband.armyLeft.removeRegiment(getCurrent());
/* 124 */               Game.menuManager.rebuildInGame_DisbandUnits();
/* 125 */               InGame_Disband.lTime = 0L;
/*     */             }
/*     */           });
/* 128 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */     
/* 131 */     buttonX = menuWidth / 2 + menuWidth / 4 - ButtonArmy.getButtonWidth() / 2;
/* 132 */     buttonY = buttonYPadding;
/*     */     
/* 134 */     numOfUnits = 0;
/* 135 */     for (i = 0; i < armyRight.iArmyRegimentSize; i++) {
/* 136 */       numOfUnits += ((ArmyRegiment)armyRight.lArmyRegiment.get(i)).num;
/*     */     }
/*     */     
/* 139 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2 + CFG.PADDING, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 142 */             if (InGame_Disband.armyRight.iArmyRegimentSize > 0) {
/* 143 */               if (!Game.getProvince(InGame_Disband.armyLeft.provinceID).disbandRegiment(InGame_Disband.armyLeft.key, InGame_Disband.armyRight.lArmyRegiment)) {
/* 144 */                 Game.menuManager.addToast_Error("ArmyNotFound");
/*     */               }
/* 146 */               else if (InGame_Disband.armyLeft.key != null) {
/* 147 */                 Game.setActiveArmy(InGame_Disband.armyLeft.provinceID, InGame_Disband.armyLeft.key);
/*     */               } else {
/* 149 */                 Game.clearActiveArmy();
/*     */               } 
/*     */ 
/*     */               
/* 153 */               InGame_Disband.this.setVisible(false);
/*     */               
/* 155 */               if (Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/* 156 */                 Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */               }
/*     */               
/* 159 */               if (Game.menuManager.getVisibleInGame_Generals()) {
/* 160 */                 Game.menuManager.rebuildInGame_Generals();
/* 161 */                 Game.menuManager.setVisibleInGame_Generals(true);
/* 162 */                 InGame_Generals.lTime = 0L;
/*     */               } 
/*     */               
/* 165 */               if (Game.menuManager.getVisibleInGame_Armies()) {
/* 166 */                 Game.menuManager.rebuildInGame_Armies(false, false);
/* 167 */                 Game.menuManager.setVisibleInGame_Armies(true);
/* 168 */                 InGame_Armies.lTime = 0L;
/*     */               } 
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 175 */             return (super.getClickable() && InGame_Disband.armyRight.iArmyRegimentSize > 0);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 180 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 181 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 183 */             int numOfUnits = 0;
/*     */             
/* 185 */             for (int i = 0; i < InGame_Disband.armyLeft.iArmyRegimentSize; i++) {
/* 186 */               numOfUnits += ((ArmyRegiment)InGame_Disband.armyLeft.lArmyRegiment.get(i)).num;
/*     */             }
/*     */             
/* 189 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ManpowerRecoveryFromADisbandedArmy") + ": ", CFG.FONT_BOLD));
/* 190 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + CFG.getPrecision2(Game.getManpowerRecoveryFromADisbandedArmy(Game.player.iCivID) * 100.0F, 10) + "%", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 191 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Game_Calendar.IMG_MANPOWER_DISBAND, CFG.PADDING, 0));
/* 192 */             nElements.add(new MenuElement_HoverElement(nData));
/* 193 */             nData.clear();
/*     */             
/* 195 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 198 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 200 */     menuElements.add(new ButtonReorganize(Game.lang.get("Disband"), "" + numOfUnits, menuWidth / 2, buttonY, menuWidth / 2)
/*     */         {
/*     */           protected Color getColor(boolean isActive) {
/* 203 */             return Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 208 */             for (int i = InGame_Disband.armyRight.iArmyRegimentSize - 1; i >= 0; i--) {
/* 209 */               InGame_Disband.armyLeft.addRegiment(InGame_Disband.armyRight.lArmyRegiment.get(i));
/* 210 */               InGame_Disband.armyRight.removeRegiment(i);
/*     */             } 
/*     */             
/* 213 */             Game.menuManager.rebuildInGame_DisbandUnits();
/* 214 */             InGame_Disband.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 219 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 220 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 222 */             int numOfUnits = 0;
/*     */             
/* 224 */             for (int i = 0; i < InGame_Disband.armyRight.iArmyRegimentSize; i++) {
/* 225 */               numOfUnits += ((ArmyRegiment)InGame_Disband.armyRight.lArmyRegiment.get(i)).num;
/*     */             }
/*     */             
/* 228 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Cancel") + ": "));
/* 229 */             nData.add(new MenuElement_HoverElement_Type_TextTitle("" + numOfUnits, Colors.HOVER_GOLD));
/* 230 */             nElements.add(new MenuElement_HoverElement(nData));
/* 231 */             nData.clear();
/*     */             
/* 233 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 236 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 238 */     for (i = 0; i < armyRight.iArmyRegimentSize; i++) {
/* 239 */       menuElements.add(new ButtonArmy("" + ((ArmyRegiment)armyRight.lArmyRegiment.get(i)).num, 1, armyRight.civID, buttonX, buttonY, ((ArmyRegiment)armyRight.lArmyRegiment.get(i)).uID, ((ArmyRegiment)armyRight.lArmyRegiment.get(i)).aID, i, -1)
/*     */           {
/*     */             public void actionElement() {
/* 242 */               InGame_Disband.armyLeft.addRegiment(InGame_Disband.armyRight.lArmyRegiment.get(getCurrent()));
/* 243 */               InGame_Disband.armyRight.removeRegiment(getCurrent());
/* 244 */               Game.menuManager.rebuildInGame_DisbandUnits();
/* 245 */               InGame_Disband.lTime = 0L;
/*     */             }
/*     */           });
/* 248 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */     
/* 251 */     buttonY = 0;
/*     */     int iSize;
/* 253 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 254 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 255 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 259 */     buttonY += buttonYPadding;
/*     */     
/* 261 */     int menuHeight = Math.min(Math.max(ImageManager.getImage(Images.recruitArmyOver).getHeight(), buttonY), CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 263 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 265 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter("", Game.getProvince(armyLeft.provinceID).getProvinceName(), false, false, Images.title1Red)
/*     */         {
/*     */           public int getFlagCivID() {
/* 268 */             return InGame_Disband.armyLeft.civID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 273 */             return InGame_Disband.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 280 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 281 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)((CFG.BUTTON_WIDTH * 4 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 284 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 285 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 286 */     ImageManager.getImage(Images.recruitArmyOver).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.recruitArmyOver).getHeight()));
/*     */     
/* 288 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 289 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth() / 2, getHeight());
/* 290 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getWidth() / 2 - getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth() / 2, getHeight(), true, false);
/* 291 */     oSB.setColor(Color.WHITE);
/*     */     
/* 293 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 298 */     super.updateLanguage();
/*     */     
/* 300 */     getTitle().setText(Game.lang.get("DisbandUnits"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 305 */     super.setVisible(visible);
/*     */     
/* 307 */     if (restartAnimation) {
/* 308 */       lTime = CFG.currentTimeMillis;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void setArmyLeft(ArmyDivision nArmyLeft) {
/* 313 */     armyLeft = null;
/* 314 */     armyRight = null;
/*     */     
/* 316 */     List<ArmyRegiment> tempArmyRegiment = new ArrayList<>();
/* 317 */     for (int i = 0, iSize = nArmyLeft.lArmyRegiment.size(); i < iSize; i++) {
/* 318 */       tempArmyRegiment.add(nArmyLeft.lArmyRegiment.get(i));
/*     */     }
/* 320 */     armyLeft = new ArmyDivision(nArmyLeft.civID, nArmyLeft.provinceID, tempArmyRegiment);
/* 321 */     armyLeft.key = nArmyLeft.key;
/* 322 */     armyRight = new ArmyDivision(nArmyLeft.civID, nArmyLeft.provinceID, new ArrayList());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Disband.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */