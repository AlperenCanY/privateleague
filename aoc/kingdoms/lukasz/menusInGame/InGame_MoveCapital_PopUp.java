/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter2;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_CapitalMove;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_MoveCapital_PopUp
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  44 */   public static long lTime = 0L;
/*     */   
/*  46 */   public static int toProvinceID = 0;
/*     */   
/*     */   public InGame_MoveCapital_PopUp() {
/*  49 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  51 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  52 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  54 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  56 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  57 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  59 */     int buttonY = CFG.PADDING;
/*  60 */     int buttonX = Images.boxTitleBORDERWIDTH;
/*     */     
/*  62 */     int statsY = buttonY;
/*     */     
/*  64 */     menuElements.add(new Button_CapitalMove(paddingLeft, buttonY));
/*  65 */     buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 3;
/*  66 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  68 */     int maxIconW = ImageManager.getImage(Images.gold).getWidth();
/*  69 */     int statW = menuWidth - buttonX - paddingLeft;
/*  70 */     int statH = (Button_CapitalMove.getButtonHeight() - CFG.PADDING * 2) / 3;
/*     */     
/*  72 */     menuElements.add(new Text_StaticBG_RulerTitle(Game.lang.get("MoveCapital"), buttonX, statsY, statW, statH)
/*     */         {
/*     */           public void actionElement() {
/*  75 */             if (InGame_MoveCapital_PopUp.toProvinceID >= 0) {
/*  76 */               Game.mapCoords.centerToProvinceID(InGame_MoveCapital_PopUp.toProvinceID);
/*     */               
/*  78 */               Game.setActiveProvinceID(InGame_MoveCapital_PopUp.toProvinceID);
/*  79 */               ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  85 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  86 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  88 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MoveCapitalTo") + ": "));
/*  89 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(InGame_MoveCapital_PopUp.toProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  90 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.capital, CFG.PADDING, 0));
/*  91 */             nElements.add(new MenuElement_HoverElement(nData));
/*  92 */             nData.clear();
/*     */             
/*  94 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*  97 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  99 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(
/* 100 */           Game.getProvince(Math.max(0, toProvinceID)).getProvinceName(), "", Images.capital, buttonX, statsY, statW, statH, maxIconW)
/*     */         {
/*     */ 
/*     */           
/*     */           public void actionElement()
/*     */           {
/* 106 */             if (InGame_MoveCapital_PopUp.toProvinceID >= 0) {
/* 107 */               Game.mapCoords.centerToProvinceID(InGame_MoveCapital_PopUp.toProvinceID);
/*     */               
/* 109 */               Game.setActiveProvinceID(InGame_MoveCapital_PopUp.toProvinceID);
/* 110 */               ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 116 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 117 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 119 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MoveCapitalTo") + ": "));
/* 120 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(InGame_MoveCapital_PopUp.toProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 121 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.capital, CFG.PADDING, 0));
/* 122 */             nElements.add(new MenuElement_HoverElement(nData));
/* 123 */             nData.clear();
/*     */             
/* 125 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 128 */     statsY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 130 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 131 */           .get("Cost") + ": ", "" + 
/* 132 */           CFG.getPrecision2(GameValues.capital.MOVE_CAPITAL_COST, 100), Images.gold, buttonX, statsY, statW, statH, maxIconW)
/*     */         {
/*     */           
/*     */           public Color getColorBonus()
/*     */           {
/* 137 */             return Colors.HOVER_RIGHT;
/*     */           }
/*     */         });
/*     */ 
/*     */ 
/*     */     
/* 143 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 146 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 149 */     menuElements.add(new ButtonGame(Game.lang.get("Confirm"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 152 */             InGame_MoveCapital_PopUp.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 157 */             return ((Game.getCiv(Game.player.iCivID)).fGold >= GameValues.capital.MOVE_CAPITAL_COST);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 162 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 163 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 165 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("MoveCapitalTo") + ": "));
/* 166 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(Game.getProvince(InGame_MoveCapital_PopUp.toProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 167 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.capital, CFG.PADDING, 0));
/* 168 */             nElements.add(new MenuElement_HoverElement(nData));
/* 169 */             nData.clear();
/*     */             
/* 171 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 172 */             nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.capital.MOVE_CAPITAL_COST, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 173 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 174 */             nElements.add(new MenuElement_HoverElement(nData));
/* 175 */             nData.clear();
/*     */             
/* 177 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 178 */             nElements.add(new MenuElement_HoverElement(nData));
/* 179 */             nData.clear();
/*     */             
/* 181 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("AllUniqueBuildingsInTheCapitalWillBeDestroyed"), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 182 */             nElements.add(new MenuElement_HoverElement(nData));
/* 183 */             nData.clear();
/*     */             
/* 185 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 188 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 191 */     buttonY = 0;
/*     */     
/* 193 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 194 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 195 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 199 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 201 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 203 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter2(Game.lang.get("Capital"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 206 */             return InGame_MoveCapital_PopUp.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 211 */             return Game.player.iCivID;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, CFG.GAME_HEIGHT / 4, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 215 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 220 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 221 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 224 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 225 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/*     */ 
/*     */     
/* 228 */     oSB.setColor(Colors.COLOR_GRADIENT);
/* 229 */     Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true);
/* 230 */     oSB.setColor(Color.WHITE);
/*     */     
/* 232 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 237 */     super.setVisible(visible);
/* 238 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static final void confirm() {
/* 242 */     if (Game.getCiv(Game.player.iCivID).moveCapital(toProvinceID)) {
/* 243 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*     */       
/* 245 */       if (Game.menuManager.getVisibleInGame_Court() && InGame_CourtOptions.iActiveID == InGame_CourtOptions.iGovernmentID) {
/* 246 */         Game.menuManager.rebuildInGame_Government_SavePos();
/* 247 */         Game.menuManager.setVisibleInGame_Court(true);
/*     */         
/* 249 */         InGame_Court.lTime = 0L;
/*     */       } 
/*     */       
/* 252 */       InGame_Info.iCivID = Game.player.iCivID;
/* 253 */       InGame_Info.iCivID2 = 0;
/*     */       
/* 255 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("CapitalMoved"), Game.getProvince(Game.getCiv(Game.player.iCivID).getCapitalProvinceID()).getProvinceName());
/* 256 */       InGame_Info.imgID = Images.infoCrown;
/*     */     } 
/*     */     
/* 259 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_MoveCapital_PopUp.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */