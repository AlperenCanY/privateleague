/*     */ package aoc.kingdoms.lukasz.menusInGame.Court;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonReligion2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Value;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Religion;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusReligion;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_TitleBlueSort;
/*     */ import aoc.kingdoms.lukasz.menus.Dialog;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceInfo;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Court_Religion
/*     */   extends Menu
/*     */ {
/*  41 */   public static int iSortID = 0;
/*     */   
/*  43 */   public int iNumOfProvinces = 0;
/*     */   
/*     */   public InGame_Court_Religion() {
/*  46 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  48 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  50 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */ 
/*     */     
/*  53 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX();
/*  54 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING;
/*     */     
/*  56 */     int buttonYPadding = CFG.PADDING * 2;
/*  57 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*  58 */     int buttonY = CFG.PADDING;
/*     */     
/*  60 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*     */     
/*  62 */     int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.3F);
/*  63 */     int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2) * 0.2F);
/*     */     
/*  65 */     int tConverted = 0;
/*  66 */     int tConverted_OfAll = 0;
/*     */     
/*  68 */     for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/*  69 */       if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied()) {
/*  70 */         if (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getReligion() == Game.getCiv(Game.player.iCivID).getReligionID()) {
/*  71 */           tConverted++;
/*     */         }
/*     */         
/*  74 */         tConverted_OfAll++;
/*     */       } 
/*     */     } 
/*     */     
/*  78 */     menuElements.add(new ButtonReligion2(Game.getCiv(Game.player.iCivID).getReligionID(), paddingLeft, buttonY, (int)((menuWidth - paddingLeft * 2 - CFG.PADDING) * 0.35F), CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void buildElementHover() {
/*  81 */             this.menuElementHover = Game.religionManager.getHoverReligion(this.religionID, Game.player.iCivID);
/*     */           }
/*     */         });
/*  84 */     menuElements.add(new Text_StaticBG(Game.lang.get("Provinces") + ": " + tConverted + " / " + tConverted_OfAll, CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (int)((menuWidth - paddingLeft * 2 - CFG.PADDING) * 0.35F), buttonY, (int)((menuWidth - paddingLeft * 2 - CFG.PADDING) * 0.65F), CFG.BUTTON_HEIGHT)
/*     */         {
/*     */           public void buildElementHover() {
/*  87 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  88 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  90 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonusReligion(Game.lang.get("Religion") + ": ", (Game.religionManager.getReligion(Game.getCiv(Game.player.iCivID).getReligionID())).Name, Game.getCiv(Game.player.iCivID).getReligionID(), CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  91 */             nElements.add(new MenuElement_HoverElement(nData));
/*  92 */             nData.clear();
/*     */             
/*  94 */             nData.add(new MenuElement_HoverElement_Type_Button_TextBonusReligion(getText(), "", Game.getCiv(Game.player.iCivID).getReligionID(), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  95 */             nElements.add(new MenuElement_HoverElement(nData));
/*  96 */             nData.clear();
/*     */             
/*  98 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 102 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 104 */     menuElements.add(new ButtonGame(Game.lang.get("ConvertReligion") + ": " + Game.lang.get("AllProvinces"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) * 7 / 10, true)
/*     */         {
/*     */           public void actionElement() {
/* 107 */             Dialog.setDialogType(Dialog.DialogType.CONVERT_RELIGION_ALL_PROVINCES);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 112 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 113 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 115 */             float fCost = 0.0F;
/* 116 */             int numOfProvinces = 0;
/*     */             
/* 118 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 119 */               if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied() && (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).religionConversion == null && Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getReligion() != Game.getCiv(Game.player.iCivID).getReligionID()) {
/* 120 */                 numOfProvinces++;
/* 121 */                 fCost += Game.religionManager.getReligionConversionCost(Game.getCiv(Game.player.iCivID).getProvinceID(i));
/*     */               } 
/*     */             } 
/*     */             
/* 125 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ConvertReligion") + ": " + Game.lang.get("AllProvinces"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 126 */             nElements.add(new MenuElement_HoverElement(nData));
/* 127 */             nData.clear();
/*     */             
/* 129 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Provinces") + ": ", CFG.FONT_REGULAR_SMALL));
/* 130 */             nData.add(new MenuElement_HoverElement_Type_Text("" + numOfProvinces, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 131 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/* 132 */             nElements.add(new MenuElement_HoverElement(nData));
/* 133 */             nData.clear();
/*     */             
/* 135 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 136 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(fCost, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 137 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 138 */             nElements.add(new MenuElement_HoverElement(nData));
/* 139 */             nData.clear();
/*     */             
/* 141 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 146 */             return (InGame_Court_Religion.this.iNumOfProvinces > 0);
/*     */           }
/*     */         });
/*     */     
/* 150 */     float tCost = 0.0F;
/*     */     
/* 152 */     for (int j = 0; j < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); j++) {
/* 153 */       if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(j)).isOccupied() && (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(j))).religionConversion == null && Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(j)).getReligion() != Game.getCiv(Game.player.iCivID).getReligionID()) {
/* 154 */         tCost += Game.religionManager.getReligionConversionCost(Game.getCiv(Game.player.iCivID).getProvinceID(j));
/*     */       }
/*     */     } 
/*     */     
/* 158 */     menuElements.add(new ButtonStatsRectIMG_Active_Click("" + CFG.getNumberWithSpaces(CFG.getPrecision2((int)Math.ceil(tCost), 1)), Images.gold, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) * 7 / 10, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) * 3 / 10, CFG.BUTTON_HEIGHT2, ImageManager.getImage(Images.gold).getWidth(), 0)
/*     */         {
/*     */           public void actionElement() {
/* 161 */             Dialog.setDialogType(Dialog.DialogType.CONVERT_RELIGION_ALL_PROVINCES);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 166 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 167 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 169 */             float fCost = 0.0F;
/* 170 */             int numOfProvinces = 0;
/*     */             
/* 172 */             for (int i = 0; i < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); i++) {
/* 173 */               if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).isOccupied() && (Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i))).religionConversion == null && Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(i)).getReligion() != Game.getCiv(Game.player.iCivID).getReligionID()) {
/* 174 */                 numOfProvinces++;
/* 175 */                 fCost += Game.religionManager.getReligionConversionCost(Game.getCiv(Game.player.iCivID).getProvinceID(i));
/*     */               } 
/*     */             } 
/*     */             
/* 179 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ConvertReligion") + ": " + Game.lang.get("AllProvinces"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 180 */             nElements.add(new MenuElement_HoverElement(nData));
/* 181 */             nData.clear();
/*     */             
/* 183 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Provinces") + ": ", CFG.FONT_REGULAR_SMALL));
/* 184 */             nData.add(new MenuElement_HoverElement_Type_Text("" + numOfProvinces, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 185 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/* 186 */             nElements.add(new MenuElement_HoverElement(nData));
/* 187 */             nData.clear();
/*     */             
/* 189 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 190 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(fCost, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 191 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 192 */             nElements.add(new MenuElement_HoverElement(nData));
/* 193 */             nData.clear();
/*     */             
/* 195 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 200 */             return (InGame_Court_Religion.this.iNumOfProvinces > 0);
/*     */           }
/*     */         });
/* 203 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 205 */     menuElements.add(new Text_TitleBlueSort((iSortID == 0 || iSortID == 1), (iSortID == 1), Game.lang.get("Name"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 211 */             if (InGame_Court_Religion.iSortID == 0) {
/* 212 */               InGame_Court_Religion.iSortID = 1;
/*     */             } else {
/* 214 */               InGame_Court_Religion.iSortID = 0;
/*     */             } 
/*     */             
/* 217 */             Game.menuManager.rebuildInGame_Religion();
/* 218 */             Game.menuManager.setVisibleInGame_Court(true);
/* 219 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 224 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 225 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 227 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 228 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Name"), Colors.HOVER_GOLD));
/* 229 */             nElements.add(new MenuElement_HoverElement(nData));
/* 230 */             nData.clear();
/*     */             
/* 232 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 235 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 236 */     menuElements.add(new Text_TitleBlueSort((iSortID == 2 || iSortID == 3), (iSortID == 3), Game.lang.get("Religion"), -1, buttonX, buttonY, r0W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 242 */             if (InGame_Court_Religion.iSortID == 2) {
/* 243 */               InGame_Court_Religion.iSortID = 3;
/*     */             } else {
/* 245 */               InGame_Court_Religion.iSortID = 2;
/*     */             } 
/*     */             
/* 248 */             Game.menuManager.rebuildInGame_Religion();
/* 249 */             Game.menuManager.setVisibleInGame_Court(true);
/* 250 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 255 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 256 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 258 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 259 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Religion"), Colors.HOVER_GOLD));
/* 260 */             nElements.add(new MenuElement_HoverElement(nData));
/* 261 */             nData.clear();
/*     */             
/* 263 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 266 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 267 */     menuElements.add(new Text_TitleBlueSort((iSortID == 4 || iSortID == 5), (iSortID == 5), Game.lang.get("ReligionConversionTime"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 273 */             if (InGame_Court_Religion.iSortID == 4) {
/* 274 */               InGame_Court_Religion.iSortID = 5;
/*     */             } else {
/* 276 */               InGame_Court_Religion.iSortID = 4;
/*     */             } 
/*     */             
/* 279 */             Game.menuManager.rebuildInGame_Religion();
/* 280 */             Game.menuManager.setVisibleInGame_Court(true);
/* 281 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 286 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 287 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 289 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 290 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ReligionConversionTime"), Colors.HOVER_GOLD));
/* 291 */             nElements.add(new MenuElement_HoverElement(nData));
/* 292 */             nData.clear();
/*     */             
/* 294 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 297 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 298 */     menuElements.add(new Text_TitleBlueSort((iSortID == 6 || iSortID == 7), (iSortID == 7), Game.lang.get("Cost"), -1, buttonX, buttonY, r1W, CFG.TEXT_HEIGHT + CFG.PADDING * 6, CFG.FONT_BOLD_SMALL)
/*     */         {
/*     */           public void drawLines(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {}
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 304 */             if (InGame_Court_Religion.iSortID == 6) {
/* 305 */               InGame_Court_Religion.iSortID = 7;
/*     */             } else {
/* 307 */               InGame_Court_Religion.iSortID = 6;
/*     */             } 
/*     */             
/* 310 */             Game.menuManager.rebuildInGame_Religion();
/* 311 */             Game.menuManager.setVisibleInGame_Court(true);
/* 312 */             InGame_Court.lTime = 0L;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 317 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 318 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 320 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SortBy") + ": "));
/* 321 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Cost"), Colors.HOVER_GOLD));
/* 322 */             nElements.add(new MenuElement_HoverElement(nData));
/* 323 */             nData.clear();
/*     */             
/* 325 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 329 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 332 */     r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.3F);
/* 333 */     r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 5) * 0.2F);
/*     */ 
/*     */     
/* 336 */     List<Integer> tProvinces = new ArrayList<>();
/*     */     
/* 338 */     for (int k = 0; k < Game.getCiv(Game.player.iCivID).getNumOfProvinces(); k++) {
/* 339 */       if (!Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(k)).isOccupied() && Game.getCiv(Game.player.iCivID).getReligionID() != Game.getProvince(Game.getCiv(Game.player.iCivID).getProvinceID(k)).getReligion()) {
/* 340 */         tProvinces.add(Integer.valueOf(Game.getCiv(Game.player.iCivID).getProvinceID(k)));
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 345 */     if (tProvinces.size() == 0) {
/* 346 */       menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 347 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } else {
/*     */       
/* 350 */       while (tProvinces.size() > 0) {
/* 351 */         int toAddID = 0;
/*     */         
/* 353 */         if (iSortID == 0) {
/* 354 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 355 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 356 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 360 */         } else if (iSortID == 1) {
/* 361 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 362 */             if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName())) {
/* 363 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 367 */         } else if (iSortID == 2) {
/* 368 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 369 */             if (CFG.compareAlphabetic_TwoString((Game.religionManager.getReligion(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getReligion())).Name, (Game.religionManager.getReligion(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getReligion())).Name)) {
/* 370 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 374 */         } else if (iSortID == 3) {
/* 375 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 376 */             if (CFG.compareAlphabetic_TwoString((Game.religionManager.getReligion(Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getReligion())).Name, (Game.religionManager.getReligion(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getReligion())).Name)) {
/* 377 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 381 */         } else if (iSortID == 4) {
/* 382 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 383 */             if (Game.religionManager.getReligionConversionTime(((Integer)tProvinces.get(toAddID)).intValue()) > Game.religionManager.getReligionConversionTime(((Integer)tProvinces.get(o)).intValue())) {
/* 384 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 388 */         } else if (iSortID == 5) {
/* 389 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 390 */             if (Game.religionManager.getReligionConversionTime(((Integer)tProvinces.get(o)).intValue()) > Game.religionManager.getReligionConversionTime(((Integer)tProvinces.get(toAddID)).intValue())) {
/* 391 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 395 */         } else if (iSortID == 6) {
/* 396 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 397 */             if (Game.religionManager.getReligionConversionCost(((Integer)tProvinces.get(toAddID)).intValue()) > Game.religionManager.getReligionConversionCost(((Integer)tProvinces.get(o)).intValue())) {
/* 398 */               toAddID = o;
/*     */             }
/*     */           }
/*     */         
/* 402 */         } else if (iSortID == 7) {
/* 403 */           for (int o = 1; o < tProvinces.size(); o++) {
/* 404 */             if (Game.religionManager.getReligionConversionCost(((Integer)tProvinces.get(toAddID)).intValue()) < Game.religionManager.getReligionConversionCost(((Integer)tProvinces.get(o)).intValue())) {
/* 405 */               toAddID = o;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 410 */         buttonX = paddingLeft;
/*     */         
/* 412 */         menuElements.add(new Text_StaticBG_ID(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 415 */                 if (Game.iActiveProvince == getCurrent()) {
/* 416 */                   Game.menuManager.hideCourtCiv();
/* 417 */                   Game.menuManager.setVisibleInGame_Civ(false);
/*     */                   
/* 419 */                   Game.setActiveProvinceID(getCurrent());
/* 420 */                   Game.menuManager.rebuildInGame_ProvinceInfo(true);
/* 421 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } else {
/*     */                   
/* 424 */                   Game.mapCoords.centerToProvinceID(getCurrent());
/*     */                   
/* 426 */                   Game.setActiveProvinceID(getCurrent());
/* 427 */                   ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 433 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(getCurrent(), false);
/*     */               }
/*     */             });
/* 436 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 438 */         menuElements.add(new ButtonStatsRectIMG_Religion("" + (Game.religionManager.getReligion(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getReligion())).Name, Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getReligion(), buttonX, buttonY, r0W, buttonH, ImageManager.getImage(Images.religion).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 441 */                 super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive);
/*     */                 
/* 443 */                 if (Game.getProvince(this.id).getReligion() != this.imageID) {
/* 444 */                   Game.addSimpleTask(new Game.SimpleTask("rebuildConvertReligion")
/*     */                       {
/*     */                         public void update() {
/* 447 */                           Game.menuManager.rebuildInGame_ReligionSavePos();
/* 448 */                           Game.menuManager.setVisibleInGame_Court(true);
/*     */                           
/* 450 */                           InGame_Court.lTime = 0L;
/*     */                         }
/*     */                       });
/*     */                 }
/*     */               }
/*     */             });
/* 456 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 458 */         menuElements.add(new Text_StaticBG_ID("" + CFG.getPrecision2(Game.religionManager.getReligionConversionTime(((Integer)tProvinces.get(toAddID)).intValue()), 10), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, r1W, buttonH, ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 461 */                 if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID && 
/* 462 */                   (Game.getProvince(getCurrent())).religionConversion == null) {
/* 463 */                   if (!Game.getProvince(getCurrent()).addReligionConversion()) {
/* 464 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.religionManager.getReligionConversionCost(getCurrent()), 100), Images.gold);
/*     */                   } else {
/*     */                     
/* 467 */                     MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_Religion.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_Religion.this.getMenuPosY(), getWidth(), getHeight()));
/*     */                   } 
/*     */                 }
/*     */               }
/*     */ 
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 475 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverReligion(getCurrent(), false, true);
/*     */               }
/*     */             });
/* 478 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */         
/* 480 */         menuElements.add(new ButtonStatsRectIMG_Active_Value("" + CFG.getPrecision2(Game.religionManager.getReligionConversionCost(((Integer)tProvinces.get(toAddID)).intValue()), 100), Images.gold, buttonX, buttonY, r1W, buttonH, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*     */             {
/*     */               public void actionElement() {
/* 483 */                 if (Game.getProvince(getCurrent()).getCivID() == Game.player.iCivID && 
/* 484 */                   (Game.getProvince(getCurrent())).religionConversion == null) {
/* 485 */                   if (!Game.getProvince(getCurrent()).addReligionConversion()) {
/* 486 */                     Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.religionManager.getReligionConversionCost(getCurrent()), 100), Images.gold);
/*     */                   } else {
/*     */                     
/* 489 */                     MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_Court_Religion.this.getMenuPosX(), getPosY() + getHeight() / 2 + InGame_Court_Religion.this.getMenuPosY(), getWidth(), getHeight()));
/*     */                   } 
/*     */                 }
/*     */               }
/*     */ 
/*     */ 
/*     */               
/*     */               public void buildElementHover() {
/* 497 */                 this.menuElementHover = InGame_ProvinceInfo.getHoverReligion(getCurrent(), false, true);
/*     */               }
/*     */ 
/*     */               
/*     */               public String getTextToDraw() {
/* 502 */                 if (this.lastValue != Game.religionManager.getReligionConversionCost(this.id)) {
/* 503 */                   setText("" + CFG.getPrecision2(Game.religionManager.getReligionConversionCost(this.id), 100));
/* 504 */                   this.lastValue = Game.religionManager.getReligionConversionCost(this.id);
/*     */                 } 
/*     */                 
/* 507 */                 return this.sText;
/*     */               }
/*     */             });
/* 510 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 512 */         if ((Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).religionConversion == null) {
/* 513 */           this.iNumOfProvinces++;
/*     */         }
/*     */         
/* 516 */         tProvinces.remove(toAddID);
/*     */       } 
/*     */     } 
/*     */     
/* 520 */     menuY += InGame_CourtOptions.menuH;
/* 521 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 523 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 525 */     initMenu(null, menuX, menuY, menuWidth, menuHeight, menuElements, false, false);
/*     */     
/* 527 */     this.drawScrollPositionAlways = false;
/*     */     
/* 529 */     Game.menuManager.setInGame_CivOptions_Title(Game.lang.get("ConvertReligion"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 534 */     if (InGame_Court.lTime + 60L >= CFG.currentTimeMillis) {
/* 535 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - InGame_Court.lTime) / 60.0F);
/*     */     }
/*     */     
/* 538 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - InGame_CourtOptions.menuH + iTranslateY, getWidth(), getHeight() + InGame_CourtOptions.menuH + CFG.PADDING);
/* 539 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 540 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 542 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 547 */     super.setVisible(visible);
/* 548 */     InGame_Court.lTime = CFG.currentTimeMillis;
/* 549 */     InGame_Court.lTime2 = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 554 */     super.onHovered();
/* 555 */     Game.menuManager.setOrderOfMenu_InGameCourt();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Court\InGame_Court_Religion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */