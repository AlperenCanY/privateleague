/*      */ package aoc.kingdoms.lukasz.menusInGame.Peace;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.AI.AI_PeaceTreaty;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.map.PeaceTreaty;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.Vassal;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceDrawDetails;
/*      */ import aoc.kingdoms.lukasz.map.war.War;
/*      */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*      */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_DoubleText;
/*      */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonCurrentSituation;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonDiplomacy_Cost;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag_Diplomacy;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_ImageSparks;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonIcon;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Value;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRect_Active;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStats_Score;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusIdeology;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusReligion;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Diplomacy;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID_Flag;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static_ID;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ public class InGame_Peace extends Menu {
/*      */   protected static final int ANIMATION_TIME = 60;
/*   65 */   public static long lTime = 0L;
/*      */   
/*   67 */   public int iCivID = 1;
/*   68 */   public int activeMapModeID = 0;
/*      */   
/*   70 */   public int iNumOfProvinces_Prov = 0;
/*   71 */   public int iNumOfProvinces_Pop = 0;
/*   72 */   public float iAggressiveExpansion = 0.0F;
/*   73 */   public float iAggressiveExpansion2 = 0.0F;
/*      */   
/*      */   public static boolean brushModeDemand = false;
/*      */   
/*      */   public boolean enforceDemandsConfirm = false;
/*      */   
/*      */   public InGame_Peace() {
/*   80 */     List<MenuElement> menuElements = new ArrayList<>();
/*      */     
/*   82 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*   83 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*      */     
/*   85 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*      */     
/*   87 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*   88 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*      */     
/*   90 */     int buttonYPadding = CFG.PADDING;
/*   91 */     int buttonY = buttonYPadding;
/*   92 */     int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT2 : CFG.BUTTON_HEIGHT;
/*      */     
/*   94 */     InGame_Civ.updateMaxIconH();
/*      */     
/*   96 */     this.activeMapModeID = 0;
/*   97 */     brushModeDemand = false;
/*      */     
/*   99 */     int maxWidth = ImageManager.getImage(Images.warPeaceBig).getWidth() + CFG.PADDING * 4;
/*      */     
/*  101 */     int tempTitlePaddingY = CFG.PADDING;
/*  102 */     int tempTitleH = ImageManager.getImage(Images.flagDiplomacyOver).getHeight() + tempTitlePaddingY * 2;
/*  103 */     int tempTextW = menuWidth / 2 - paddingLeft - CFG.PADDING * 2 - maxWidth / 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth();
/*      */     
/*  105 */     if (Game.player.peaceTreaty != null && WarManager.lWars.containsKey(Game.player.peaceTreaty.warKey)) {
/*  106 */       if (((War)WarManager.lWars.get(Game.player.peaceTreaty.warKey)).isAggressor(Game.player.iCivID)) {
/*  107 */         this.iCivID = ((WarCivilization)((War)WarManager.lWars.get(Game.player.peaceTreaty.warKey)).lDefenders.get(0)).iCivID;
/*      */       } else {
/*      */         
/*  110 */         this.iCivID = ((WarCivilization)((War)WarManager.lWars.get(Game.player.peaceTreaty.warKey)).lAggressors.get(0)).iCivID;
/*      */       } 
/*      */ 
/*      */       
/*  114 */       menuElements.add(new ButtonFlag_Diplomacy(Game.player.iCivID, menuWidth / 2 - maxWidth / 2 - CFG.PADDING * 2 - ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY + tempTitlePaddingY, true) { public void actionElement() {} });
/*  115 */       menuElements.add(new ButtonFlag_Diplomacy(this.iCivID, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2, buttonY + tempTitlePaddingY, true) { public void actionElement() {} }
/*      */         );
/*  117 */       menuElements.add(new Text_Static_ID(this.iCivID, Game.getCiv(this.iCivID).getCivName(), CFG.FONT_REGULAR, -1, menuWidth / 2 + maxWidth / 2 + CFG.PADDING * 2 + ImageManager.getImage(Images.flagDiplomacyOver).getWidth(), buttonY, tempTextW, tempTitleH));
/*  118 */       menuElements.add(new Text_Static_ID(Game.player.iCivID, Game.getCiv(Game.player.iCivID).getCivName(), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, tempTextW, tempTitleH));
/*      */ 
/*      */       
/*  121 */       menuElements.add(new TextIcon_Diplomacy(Images.warPeaceBig, paddingLeft, buttonY, menuWidth - paddingLeft * 2, tempTitleH, maxWidth)
/*      */           {
/*      */             public Color getColorBar() {
/*  124 */               return Game.getCiv(InGame_Peace.this.iCivID).getColor(1.0F);
/*      */             }
/*      */           });
/*      */       
/*  128 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */       
/*  131 */       int statH = CFG.BUTTON_HEIGHT3;
/*      */       
/*  133 */       int buttonW2 = (menuWidth - paddingLeft * 2 - CFG.PADDING * 3) / 4;
/*  134 */       int buttonH2 = (int)(buttonW2 * 1.1F);
/*  135 */       int buttonX = paddingLeft;
/*      */       
/*  137 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  138 */             .get("Provinces") + ": ", "" + Game.player.peaceTreaty.lProvinces
/*  139 */             .size(), Images.provinces, buttonX, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, statH, 
/*      */             
/*  141 */             ImageManager.getImage(Images.gold).getWidth())
/*      */           {
/*      */             public Color getColorBonus()
/*      */             {
/*  145 */               return Colors.HOVER_GOLD;
/*      */             }
/*      */ 
/*      */             
/*      */             public String getTextToDraw() {
/*  150 */               if (Game.player.peaceTreaty.lProvinces.size() != InGame_Peace.this.iNumOfProvinces_Prov) {
/*  151 */                 this.sText2 = "" + Game.player.peaceTreaty.lProvinces.size();
/*  152 */                 Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID2), this.sText2);
/*  153 */                 this.iTextBonusW = (int)Renderer.glyphLayout.width;
/*      */                 
/*  155 */                 InGame_Peace.this.iNumOfProvinces_Prov = Game.player.peaceTreaty.lProvinces.size();
/*      */               } 
/*      */               
/*  158 */               return super.getTextToDraw();
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  163 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  164 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  166 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Annexation"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  167 */               nElements.add(new MenuElement_HoverElement(nData));
/*  168 */               nData.clear();
/*      */               
/*  170 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(getText(), this.sText2, this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  171 */               nElements.add(new MenuElement_HoverElement(nData));
/*  172 */               nData.clear();
/*      */               
/*  174 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  175 */               nElements.add(new MenuElement_HoverElement(nData));
/*  176 */               nData.clear();
/*      */               
/*  178 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("NonCoreProvince"), CFG.FONT_BOLD, Colors.HOVER_NEGATIVE));
/*  179 */               nElements.add(new MenuElement_HoverElement(nData));
/*  180 */               nData.clear();
/*      */               
/*  182 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", "" + CFG.getPrecision2(Math.ceil(((1.0F - GameValues.peace.PEACE_ANNEX_PROVINCE_ECONOMY_CHANGE) * 100.0F)) * -1.0D, 1) + "%", Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (GameValues.peace.PEACE_ANNEX_PROVINCE_ECONOMY_CHANGE < 1.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE));
/*  183 */               nElements.add(new MenuElement_HoverElement(nData));
/*  184 */               nData.clear();
/*      */               
/*  186 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", "" + CFG.getPrecision2(Math.ceil(((1.0F - GameValues.peace.PEACE_ANNEX_PROVINCE_TAX_CHANGE) * 100.0F)) * -1.0D, 1) + "%", Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (GameValues.peace.PEACE_ANNEX_PROVINCE_TAX_CHANGE < 1.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE));
/*  187 */               nElements.add(new MenuElement_HoverElement(nData));
/*  188 */               nData.clear();
/*      */               
/*  190 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LocalManpower") + ": ", "" + CFG.getPrecision2(((int)((1.0F - GameValues.peace.PEACE_ANNEX_PROVINCE_MANPOWER_CHANGE) * 100.0F) * -1), 1) + "%", Game_Calendar.IMG_MANPOWER, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (GameValues.peace.PEACE_ANNEX_PROVINCE_MANPOWER_CHANGE < 1.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE));
/*  191 */               nElements.add(new MenuElement_HoverElement(nData));
/*  192 */               nData.clear();
/*      */               
/*  194 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GrowthRate") + ": ", "" + CFG.getPrecision2(((int)((1.0F - GameValues.peace.PEACE_ANNEX_PROVINCE_GROWTH_RATE_CHANGE) * 100.0F) * -1), 1) + "%", Images.populationGrowth, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (GameValues.peace.PEACE_ANNEX_PROVINCE_GROWTH_RATE_CHANGE < 1.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE));
/*  195 */               nElements.add(new MenuElement_HoverElement(nData));
/*  196 */               nData.clear();
/*      */               
/*  198 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*      */ 
/*      */       
/*  203 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  204 */             .get("Population") + ": ", "" + 
/*  205 */             CFG.getShortNumber(Game.player.peaceTreaty.getPopulation()), Images.population, buttonX + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, statH, 
/*      */             
/*  207 */             ImageManager.getImage(Images.gold).getWidth())
/*      */           {
/*      */             public String getTextToDraw()
/*      */             {
/*  211 */               if (Game.player.peaceTreaty.lProvinces.size() != InGame_Peace.this.iNumOfProvinces_Pop) {
/*  212 */                 this.sText2 = "" + CFG.getShortNumber(Game.player.peaceTreaty.getPopulation());
/*  213 */                 Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID2), this.sText2);
/*  214 */                 this.iTextBonusW = (int)Renderer.glyphLayout.width;
/*      */                 
/*  216 */                 InGame_Peace.this.iNumOfProvinces_Pop = Game.player.peaceTreaty.lProvinces.size();
/*      */               } 
/*      */               
/*  219 */               return super.getTextToDraw();
/*      */             }
/*      */           });
/*  222 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */       
/*  225 */       int aeWidth = (menuWidth - paddingLeft * 2 - CFG.PADDING) * 3 / 4;
/*  226 */       int aeWidth2 = (menuWidth - paddingLeft * 2 - CFG.PADDING) * 1 / 4;
/*      */ 
/*      */       
/*  229 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  230 */             .get("AggressiveExpansion") + ": ", "" + 
/*  231 */             CFG.getPrecision2(Game.player.peaceTreaty.fAggressiveExpansion, 100), Images.aggressiveExpansion, buttonX, buttonY, aeWidth, statH, 
/*      */             
/*  233 */             ImageManager.getImage(Images.gold).getWidth())
/*      */           {
/*      */             public String getTextToDraw()
/*      */             {
/*  237 */               if (Game.player.peaceTreaty.fAggressiveExpansion != InGame_Peace.this.iAggressiveExpansion) {
/*  238 */                 this.sText2 = ((Game.player.peaceTreaty.fAggressiveExpansion > 0.0F) ? "" : "") + CFG.getPrecision2(Game.player.peaceTreaty.fAggressiveExpansion, 100);
/*  239 */                 Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID2), this.sText2);
/*  240 */                 this.iTextBonusW = (int)Renderer.glyphLayout.width;
/*      */                 
/*  242 */                 InGame_Peace.this.iAggressiveExpansion = Game.player.peaceTreaty.fAggressiveExpansion;
/*      */               } 
/*      */               
/*  245 */               return super.getTextToDraw();
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  250 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  251 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  253 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PeaceTreaty"), CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT));
/*  254 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.peace, CFG.PADDING, 0));
/*  255 */               nElements.add(new MenuElement_HoverElement(nData));
/*  256 */               nData.clear();
/*      */               
/*  258 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  259 */               nElements.add(new MenuElement_HoverElement(nData));
/*  260 */               nData.clear();
/*      */               
/*  262 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(getText(), "min(" + CFG.getPrecision2(Game.player.peaceTreaty.fAggressiveExpansion, 100) + ", " + CFG.getPrecision2(GameValues.aggressiveExpansion.PEACE_TREATY_AE_FROM_WAR_LIMIT, 100) + ")", this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  263 */               nElements.add(new MenuElement_HoverElement(nData));
/*  264 */               nData.clear();
/*      */               
/*  266 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  267 */               nElements.add(new MenuElement_HoverElement(nData));
/*  268 */               nData.clear();
/*      */               
/*  270 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AggressiveExpansion") + " > " + CFG.getPrecision2(GameValues.aggressiveExpansion.START_COALITION_IF_AE_OVER, 10) + " = ", Game.lang.get("Coalition"), Images.alliance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_NEGATIVE));
/*  271 */               nElements.add(new MenuElement_HoverElement(nData));
/*  272 */               nData.clear();
/*      */               
/*  274 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*      */       
/*  278 */       menuElements.add(new ButtonStatsRectIMG_Bonuses("", "" + 
/*      */             
/*  280 */             CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getAggressiveExpansion() + Game.player.peaceTreaty.fAggressiveExpansion, 10), Images.aggressiveExpansion, buttonX + CFG.PADDING + aeWidth, buttonY, aeWidth2, statH, 
/*      */             
/*  282 */             ImageManager.getImage(Images.gold).getWidth())
/*      */           {
/*      */             public String getTextToDraw()
/*      */             {
/*  286 */               if (Game.player.peaceTreaty.fAggressiveExpansion != InGame_Peace.this.iAggressiveExpansion2) {
/*  287 */                 this.sText2 = CFG.getPrecision2(Game.getCiv(Game.player.iCivID).getAggressiveExpansion() + Game.player.peaceTreaty.fAggressiveExpansion, 10);
/*  288 */                 Renderer.glyphLayout.setText(Renderer.fontMain.get(this.fontID2), this.sText2);
/*  289 */                 this.iTextBonusW = (int)Renderer.glyphLayout.width;
/*      */                 
/*  291 */                 InGame_Peace.this.iAggressiveExpansion2 = Game.player.peaceTreaty.fAggressiveExpansion;
/*      */               } 
/*      */               
/*  294 */               return super.getTextToDraw();
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  299 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  300 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  302 */               nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.player.iCivID, Game.lang.get("AggressiveExpansion")));
/*  303 */               nElements.add(new MenuElement_HoverElement(nData));
/*  304 */               nData.clear();
/*      */               
/*  306 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AggressiveExpansion") + ": ", this.sText2, this.imageID, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  307 */               nElements.add(new MenuElement_HoverElement(nData));
/*  308 */               nData.clear();
/*      */               
/*  310 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  311 */               nElements.add(new MenuElement_HoverElement(nData));
/*  312 */               nData.clear();
/*      */               
/*  314 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AggressiveExpansion") + " > " + CFG.getPrecision2(GameValues.aggressiveExpansion.START_COALITION_IF_AE_OVER, 10) + " = ", Game.lang.get("Coalition"), Images.alliance, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_NEGATIVE));
/*  315 */               nElements.add(new MenuElement_HoverElement(nData));
/*  316 */               nData.clear();
/*      */               
/*  318 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  321 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */ 
/*      */       
/*  325 */       menuElements.add(new ButtonGame_ImageSparks(Game.lang.get("EnforceDemands"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2, true, Images.warDemands)
/*      */           {
/*      */             public void actionElement() {
/*  328 */               if (!InGame_Peace.this.enforceDemandsConfirm) {
/*  329 */                 InGame_Peace.this.enforceDemandsConfirm = true;
/*  330 */                 setText(Game.lang.get("EnforceDemands") + ": " + Game.lang.get("Confirm"));
/*      */               } else {
/*      */                 
/*  333 */                 int tCivID = Game.player.peaceTreaty.iCivID;
/*  334 */                 int tCivID2 = Game.player.peaceTreaty.iCivID2;
/*      */                 
/*  336 */                 if (Game.player.peaceTreaty.enforceDemands(true)) {
/*  337 */                   Game.menuManager.setVisibleInGame_Peace(false);
/*  338 */                   Game.menuManager.rebuildInGame_Wars();
/*      */                   
/*  340 */                   InGame_Info.iCivID = tCivID;
/*  341 */                   InGame_Info.iCivID2 = tCivID2;
/*      */                   
/*  343 */                   Game.menuManager.rebuildInGame_Info(Game.lang.get("PeaceTreaty"), Game_Calendar.getCurrentDate());
/*  344 */                   InGame_Info.imgID = Images.infoDiplomacy;
/*      */                 } 
/*      */               } 
/*      */             }
/*      */ 
/*      */             
/*      */             protected Color getColor(boolean isActive) {
/*  351 */               if (InGame_Peace.this.enforceDemandsConfirm) {
/*  352 */                 return Colors.HOVER_GOLD;
/*      */               }
/*      */               
/*  355 */               return super.getColor(isActive);
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean getIsHovered() {
/*  360 */               return (super.getIsHovered() || InGame_Peace.this.enforceDemandsConfirm);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  365 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  366 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  368 */               if (!InGame_Peace.this.enforceDemandsConfirm) {
/*  369 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SignPeaceTreaty"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  370 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.warPeace, CFG.PADDING, 0));
/*  371 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  372 */                 nData.clear();
/*      */               } else {
/*      */                 
/*  375 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SignPeaceTreaty") + ": " + Game.lang.get("Confirm"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  376 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.warPeace, CFG.PADDING, 0));
/*  377 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  378 */                 nData.clear();
/*      */               } 
/*      */               
/*  381 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */           });
/*      */       
/*  385 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  387 */       menuElements.add(new Text_Title_v2(Game.lang.get("MapMode"), CFG.FONT_REGULAR_SMALL, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  388 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */       
/*  391 */       int statsH = ImageManager.getImage(Images.provinces).getHeight() + CFG.PADDING * 4;
/*  392 */       int typeW = (menuWidth - paddingLeft * 2 - CFG.PADDING * 5) / 6;
/*  393 */       int typeX = paddingLeft;
/*      */       
/*  395 */       menuElements.add(new ButtonIcon("", Images.mapModesCivs, typeX, buttonY, typeW, statsH)
/*      */           {
/*      */             public void actionElement() {
/*  398 */               Renderer.drawArmyInProvince = true;
/*      */               
/*  400 */               InGame_Peace.this.activeMapModeID = 0;
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  405 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  406 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  408 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("None"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  409 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.mapModesCivs, CFG.PADDING, 0));
/*  410 */               nElements.add(new MenuElement_HoverElement(nData));
/*  411 */               nData.clear();
/*      */               
/*  413 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean isActive() {
/*  418 */               return (InGame_Peace.this.activeMapModeID == 0);
/*      */             }
/*      */           });
/*  421 */       typeX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*  422 */       menuElements.add(new ButtonIcon("", Images.victoryPoints, typeX, buttonY, typeW, statsH)
/*      */           {
/*      */             public void actionElement() {
/*  425 */               if (InGame_Peace.this.activeMapModeID == 1) {
/*  426 */                 InGame_Peace.this.activeMapModeID = 0;
/*  427 */                 Renderer.drawArmyInProvince = true;
/*      */               } else {
/*      */                 
/*  430 */                 InGame_Peace.this.activeMapModeID = 1;
/*      */                 
/*  432 */                 Renderer.drawArmyInProvince = false;
/*  433 */                 ProvinceDrawDetails.updateDrawProvinceDetails_PeaceVictoryPoints();
/*      */               } 
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  439 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  440 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  442 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("VictoryPoints"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  443 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.victoryPoints, CFG.PADDING, 0));
/*  444 */               nElements.add(new MenuElement_HoverElement(nData));
/*  445 */               nData.clear();
/*      */               
/*  447 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean isActive() {
/*  452 */               return (InGame_Peace.this.activeMapModeID == 1);
/*      */             }
/*      */           });
/*  455 */       typeX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*  456 */       menuElements.add(new ButtonIcon("", Images.population, typeX, buttonY, typeW, statsH)
/*      */           {
/*      */             public void actionElement() {
/*  459 */               if (InGame_Peace.this.activeMapModeID == 2) {
/*  460 */                 InGame_Peace.this.activeMapModeID = 0;
/*  461 */                 Renderer.drawArmyInProvince = true;
/*      */               } else {
/*      */                 
/*  464 */                 InGame_Peace.this.activeMapModeID = 2;
/*      */                 
/*  466 */                 Renderer.drawArmyInProvince = false;
/*  467 */                 ProvinceDrawDetails.updateDrawProvinceDetails_PeacePopulation();
/*      */               } 
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  473 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  474 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  476 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Population"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  477 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.population, CFG.PADDING, 0));
/*  478 */               nElements.add(new MenuElement_HoverElement(nData));
/*  479 */               nData.clear();
/*      */               
/*  481 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean isActive() {
/*  486 */               return (InGame_Peace.this.activeMapModeID == 2);
/*      */             }
/*      */           });
/*  489 */       typeX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*  490 */       menuElements.add(new ButtonIcon("", Game_Calendar.IMG_ECONOMY, typeX, buttonY, typeW, statsH)
/*      */           {
/*      */             public void actionElement() {
/*  493 */               if (InGame_Peace.this.activeMapModeID == 3) {
/*  494 */                 InGame_Peace.this.activeMapModeID = 0;
/*  495 */                 Renderer.drawArmyInProvince = true;
/*      */               } else {
/*      */                 
/*  498 */                 InGame_Peace.this.activeMapModeID = 3;
/*      */                 
/*  500 */                 Renderer.drawArmyInProvince = false;
/*  501 */                 ProvinceDrawDetails.updateDrawProvinceDetails_PeaceEconomy();
/*      */               } 
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  507 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  508 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  510 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Economy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  511 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/*  512 */               nElements.add(new MenuElement_HoverElement(nData));
/*  513 */               nData.clear();
/*      */               
/*  515 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean isActive() {
/*  520 */               return (InGame_Peace.this.activeMapModeID == 3);
/*      */             }
/*      */           });
/*  523 */       typeX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*  524 */       menuElements.add(new ButtonIcon("", Images.goods, typeX, buttonY, typeW, statsH)
/*      */           {
/*      */             public void actionElement() {
/*  527 */               if (InGame_Peace.this.activeMapModeID == 4) {
/*  528 */                 InGame_Peace.this.activeMapModeID = 0;
/*  529 */                 Renderer.drawArmyInProvince = true;
/*      */               } else {
/*      */                 
/*  532 */                 InGame_Peace.this.activeMapModeID = 4;
/*      */                 
/*  534 */                 Renderer.drawArmyInProvince = false;
/*  535 */                 ProvinceDrawDetails.updateDrawProvinceDetails_PeaceGoods();
/*      */               } 
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  541 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  542 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  544 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Resources"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  545 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/*  546 */               nElements.add(new MenuElement_HoverElement(nData));
/*  547 */               nData.clear();
/*      */               
/*  549 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean isActive() {
/*  554 */               return (InGame_Peace.this.activeMapModeID == 4);
/*      */             }
/*      */           });
/*  557 */       typeX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*  558 */       menuElements.add(new ButtonIcon("", Images.religion, typeX, buttonY, typeW, statsH)
/*      */           {
/*      */             public void actionElement() {
/*  561 */               if (InGame_Peace.this.activeMapModeID == 5) {
/*  562 */                 InGame_Peace.this.activeMapModeID = 0;
/*  563 */                 Renderer.drawArmyInProvince = true;
/*      */               } else {
/*      */                 
/*  566 */                 InGame_Peace.this.activeMapModeID = 5;
/*      */                 
/*  568 */                 Renderer.drawArmyInProvince = false;
/*  569 */                 ProvinceDrawDetails.updateDrawProvinceDetails_PeaceReligion();
/*      */               } 
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  575 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  576 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  578 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Religion"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  579 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/*  580 */               nElements.add(new MenuElement_HoverElement(nData));
/*  581 */               nData.clear();
/*      */               
/*  583 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean isActive() {
/*  588 */               return (InGame_Peace.this.activeMapModeID == 5);
/*      */             }
/*      */           });
/*      */       
/*  592 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */       
/*  595 */       menuElements.add(new Text_Title_v2(Game.lang.get("Demands"), CFG.FONT_REGULAR_SMALL, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/*  596 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  598 */       menuElements.add(new ButtonStats_Score(Game.lang.get("Score") + ": ", paddingLeft, buttonY, menuWidth - paddingLeft * 2, statH)
/*      */           {
/*      */             public void buildElementHover() {
/*  601 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  602 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  604 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Score") + ": ", this.sText2, Images.victoryPoints, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  605 */               nElements.add(new MenuElement_HoverElement(nData));
/*  606 */               nData.clear();
/*      */               
/*  608 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  609 */               nElements.add(new MenuElement_HoverElement(nData));
/*  610 */               nData.clear();
/*      */               
/*  612 */               nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("PointsUsedToClaimDemandsInAPeaceTreaty"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  613 */               nElements.add(new MenuElement_HoverElement(nData));
/*  614 */               nData.clear();
/*      */               
/*  616 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  619 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */       
/*  622 */       int c0W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.6F);
/*  623 */       int c1W = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING * 2) * 0.2F);
/*  624 */       int cH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*      */ 
/*      */       
/*  627 */       menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/*  628 */             .get("Gold") + ": ", (
/*  629 */             (Game.player.peaceTreaty.demandGold > 0) ? "+" : "") + CFG.getPrecision2(Game.player.peaceTreaty.getGold_PerDemand(), 100), Images.gold, buttonX, buttonY, c0W, cH, 
/*      */             
/*  631 */             ImageManager.getImage(Images.gold).getWidth())
/*      */           {
/*  633 */             public int lastValue = 0;
/*      */ 
/*      */             
/*      */             public String getTextToDraw() {
/*  637 */               if (this.lastValue != Game.player.peaceTreaty.demandGold) {
/*  638 */                 setText2(((Game.player.peaceTreaty.demandGold > 0) ? "+" : "") + CFG.getPrecision2(Game.player.peaceTreaty.getGold_PerDemand(), 100));
/*  639 */                 this.lastValue = Game.player.peaceTreaty.demandGold;
/*      */               } 
/*      */               
/*  642 */               return this.sText;
/*      */             }
/*      */           });
/*  645 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */       
/*  647 */       menuElements.add(new ButtonStatsRect_Active("-", buttonX, buttonY, c1W, cH, CFG.FONT_BOLD)
/*      */           {
/*      */             public void actionElement() {
/*  650 */               Game.player.peaceTreaty.demandGold_Cancel();
/*      */             }
/*      */           });
/*  653 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */       
/*  655 */       menuElements.add(new ButtonStatsRect_Active("+", buttonX, buttonY, c1W, cH, CFG.FONT_BOLD)
/*      */           {
/*      */             public void actionElement() {
/*  658 */               Game.player.peaceTreaty.demandGold();
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  663 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  664 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  666 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Gold"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  667 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/*  668 */               nElements.add(new MenuElement_HoverElement(nData));
/*  669 */               nData.clear();
/*      */               
/*  671 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2(Game.player.peaceTreaty.getScore_DemandGold(), 100), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  672 */               nElements.add(new MenuElement_HoverElement(nData));
/*  673 */               nData.clear();
/*      */               
/*  675 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Gold") + ": ", CFG.getPrecision2(Game.player.peaceTreaty.getGold_PerDemand_One(), 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  676 */               nElements.add(new MenuElement_HoverElement(nData));
/*  677 */               nData.clear();
/*      */               
/*  679 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  680 */               nElements.add(new MenuElement_HoverElement(nData));
/*  681 */               nData.clear();
/*      */               
/*  683 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(Game.player.peaceTreaty.iCivID2).getCivName(), "", Game.player.peaceTreaty.iCivID2, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  684 */               nElements.add(new MenuElement_HoverElement(nData));
/*  685 */               nData.clear();
/*      */               
/*  687 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*  690 */       buttonX = paddingLeft;
/*  691 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/*  693 */       List<MenuElement> tempElements = new ArrayList<>();
/*      */       
/*  695 */       tempElements.add(new ButtonDiplomacy(Game.lang.get("Brush"), Images.brush, buttonX, buttonY, buttonW2, buttonH2)
/*      */           {
/*      */             protected void drawButtonSparks(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */ 
/*      */             
/*      */             public void actionElement() {
/*  701 */               if (!CFG.brushTool) {
/*  702 */                 CFG.brushTool = true;
/*  703 */                 InGame_Peace.brushModeDemand = true;
/*      */                 
/*  705 */                 setText(Game.lang.get("Brush") + " " + Game.lang.get("DemandProvinces"));
/*      */               
/*      */               }
/*  708 */               else if (InGame_Peace.brushModeDemand) {
/*  709 */                 InGame_Peace.brushModeDemand = false;
/*      */                 
/*  711 */                 setText(Game.lang.get("Brush") + " " + Game.lang.get("Cancel"));
/*      */               } else {
/*      */                 
/*  714 */                 CFG.brushTool = false;
/*      */                 
/*  716 */                 setText(Game.lang.get("Brush"));
/*      */               } 
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*      */             public Color getColorHover1() {
/*  723 */               if (CFG.brushTool) {
/*  724 */                 if (InGame_Peace.brushModeDemand) {
/*  725 */                   return new Color(Colors.COLOR_TEXT_MODIFIER_POSITIVE.r, Colors.COLOR_TEXT_MODIFIER_POSITIVE.g, Colors.COLOR_TEXT_MODIFIER_POSITIVE.b, 0.15F);
/*      */                 }
/*      */                 
/*  728 */                 return new Color(Colors.COLOR_TEXT_MODIFIER_NEGATIVE.r, Colors.COLOR_TEXT_MODIFIER_NEGATIVE.g, Colors.COLOR_TEXT_MODIFIER_NEGATIVE.b, 0.15F);
/*      */               } 
/*      */               
/*  731 */               return new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.15F);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorHover2() {
/*  736 */               if (CFG.brushTool) {
/*  737 */                 if (InGame_Peace.brushModeDemand) {
/*  738 */                   return new Color(Colors.COLOR_TEXT_MODIFIER_POSITIVE.r, Colors.COLOR_TEXT_MODIFIER_POSITIVE.g, Colors.COLOR_TEXT_MODIFIER_POSITIVE.b, 0.5F);
/*      */                 }
/*      */                 
/*  741 */                 return new Color(Colors.COLOR_TEXT_MODIFIER_NEGATIVE.r, Colors.COLOR_TEXT_MODIFIER_NEGATIVE.g, Colors.COLOR_TEXT_MODIFIER_NEGATIVE.b, 0.5F);
/*      */               } 
/*      */               
/*  744 */               return new Color(Colors.HOVER_GOLD.r, Colors.HOVER_GOLD.g, Colors.HOVER_GOLD.b, 0.5F);
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean getIsHovered() {
/*  749 */               return (super.getIsHovered() || CFG.brushTool);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  754 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  755 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  757 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Brush"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  758 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.brush, CFG.PADDING, 0));
/*  759 */               nElements.add(new MenuElement_HoverElement(nData));
/*  760 */               nData.clear();
/*      */               
/*  762 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */           });
/*      */       
/*  766 */       float value = Game.player.peaceTreaty.getScore_DemandWarReparations();
/*  767 */       tempElements.add(new ButtonDiplomacy_Cost(Game.lang.get("WarReparations"), Images.gold, buttonX, buttonY, buttonW2, buttonH2, CFG.getPrecision2(value, (value < 10.0F) ? 100 : ((value < 100.0F) ? 10 : 1)))
/*      */           {
/*      */             protected void drawButtonSparks(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */ 
/*      */             
/*      */             public void actionElement() {
/*  773 */               Game.player.peaceTreaty.demandWarReparations();
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean getIsHovered() {
/*  778 */               return (super.getIsHovered() || Game.player.peaceTreaty.demandWarReparations);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorHover1() {
/*  783 */               return new Color(Colors.COLOR_TEXT_MODIFIER_POSITIVE.r, Colors.COLOR_TEXT_MODIFIER_POSITIVE.g, Colors.COLOR_TEXT_MODIFIER_POSITIVE.b, 0.15F);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorHover2() {
/*  788 */               return new Color(Colors.COLOR_TEXT_MODIFIER_POSITIVE.r, Colors.COLOR_TEXT_MODIFIER_POSITIVE.g, Colors.COLOR_TEXT_MODIFIER_POSITIVE.b, 0.5F);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  793 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  794 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  796 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("WarReparations"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  797 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.gold, CFG.PADDING, 0));
/*  798 */               nElements.add(new MenuElement_HoverElement(nData));
/*  799 */               nData.clear();
/*      */               
/*  801 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2(Game.player.peaceTreaty.getScore_DemandWarReparations(), 100), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  802 */               nElements.add(new MenuElement_HoverElement(nData));
/*  803 */               nData.clear();
/*      */               
/*  805 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  806 */               nElements.add(new MenuElement_HoverElement(nData));
/*  807 */               nData.clear();
/*      */               
/*  809 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(Game.player.peaceTreaty.iCivID2).getCivName(), "", Game.player.peaceTreaty.iCivID2, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  810 */               nElements.add(new MenuElement_HoverElement(nData));
/*  811 */               nData.clear();
/*      */               
/*  813 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  814 */               nElements.add(new MenuElement_HoverElement(nData));
/*  815 */               nData.clear();
/*      */               
/*  817 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", CFG.getPrecision2(PeaceTreaty.getWarReparationsPerMonth(Game.player.peaceTreaty.iCivID2), 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  818 */               nElements.add(new MenuElement_HoverElement(nData));
/*  819 */               nData.clear();
/*      */               
/*  821 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + GameValues.peace.PEACE_WAR_REPARATIONS_TURNS), "", Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  822 */               nElements.add(new MenuElement_HoverElement(nData));
/*  823 */               nData.clear();
/*      */ 
/*      */               
/*  826 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*      */       
/*  830 */       value = Game.player.peaceTreaty.getScore_DemandVassalization();
/*  831 */       tempElements.add(new ButtonDiplomacy_Cost(Game.lang.get(Game_Ages.getDemandVassalization()), Images.vassal, buttonX, buttonY, buttonW2, buttonH2, CFG.getPrecision2(value, (value < 10.0F) ? 100 : ((value < 100.0F) ? 10 : 1)))
/*      */           {
/*      */             protected void drawButtonSparks(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */ 
/*      */             
/*      */             public void actionElement() {
/*  837 */               Game.player.peaceTreaty.demandVassalization();
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean getIsHovered() {
/*  842 */               return (super.getIsHovered() || Game.player.peaceTreaty.demandVassalization);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorHover1() {
/*  847 */               return new Color(Colors.COLOR_TEXT_MODIFIER_POSITIVE.r, Colors.COLOR_TEXT_MODIFIER_POSITIVE.g, Colors.COLOR_TEXT_MODIFIER_POSITIVE.b, 0.15F);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorHover2() {
/*  852 */               return new Color(Colors.COLOR_TEXT_MODIFIER_POSITIVE.r, Colors.COLOR_TEXT_MODIFIER_POSITIVE.g, Colors.COLOR_TEXT_MODIFIER_POSITIVE.b, 0.5F);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  857 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  858 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  860 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get(Game_Ages.getDemandVassalization()), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  861 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.vassal, CFG.PADDING, 0));
/*  862 */               nElements.add(new MenuElement_HoverElement(nData));
/*  863 */               nData.clear();
/*      */               
/*  865 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2(Game.player.peaceTreaty.getScore_DemandVassalization(), 100), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  866 */               nElements.add(new MenuElement_HoverElement(nData));
/*  867 */               nData.clear();
/*      */               
/*  869 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  870 */               nElements.add(new MenuElement_HoverElement(nData));
/*  871 */               nData.clear();
/*      */               
/*  873 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(Game.player.peaceTreaty.iCivID2).getCivName(), "", Game.player.peaceTreaty.iCivID2, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  874 */               nElements.add(new MenuElement_HoverElement(nData));
/*  875 */               nData.clear();
/*      */               
/*  877 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*      */       
/*  881 */       value = Game.player.peaceTreaty.getScore_DemandGovernmentChange();
/*  882 */       tempElements.add(new ButtonDiplomacy_Cost(Game.lang.get("GovernmentChange"), Images.government, buttonX, buttonY, buttonW2, buttonH2, CFG.getPrecision2(value, (value < 10.0F) ? 100 : ((value < 100.0F) ? 10 : 1)))
/*      */           {
/*      */             protected void drawButtonSparks(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */ 
/*      */             
/*      */             public void actionElement() {
/*  888 */               Game.player.peaceTreaty.demandGovernmentChange();
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean getIsHovered() {
/*  893 */               return (super.getIsHovered() || Game.player.peaceTreaty.demandGovernmentChange);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorHover1() {
/*  898 */               return new Color(Colors.COLOR_TEXT_MODIFIER_POSITIVE.r, Colors.COLOR_TEXT_MODIFIER_POSITIVE.g, Colors.COLOR_TEXT_MODIFIER_POSITIVE.b, 0.15F);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorHover2() {
/*  903 */               return new Color(Colors.COLOR_TEXT_MODIFIER_POSITIVE.r, Colors.COLOR_TEXT_MODIFIER_POSITIVE.g, Colors.COLOR_TEXT_MODIFIER_POSITIVE.b, 0.5F);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  908 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  909 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  911 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("GovernmentChange"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  912 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.government, CFG.PADDING, 0));
/*  913 */               nElements.add(new MenuElement_HoverElement(nData));
/*  914 */               nData.clear();
/*      */               
/*  916 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2(Game.player.peaceTreaty.getScore_DemandGovernmentChange(), 100), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  917 */               nElements.add(new MenuElement_HoverElement(nData));
/*  918 */               nData.clear();
/*      */               
/*  920 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  921 */               nElements.add(new MenuElement_HoverElement(nData));
/*  922 */               nData.clear();
/*      */               
/*  924 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(Game.player.peaceTreaty.iCivID2).getCivName(), "", Game.player.peaceTreaty.iCivID2, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  925 */               nElements.add(new MenuElement_HoverElement(nData));
/*  926 */               nData.clear();
/*      */               
/*  928 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusIdeology((Game.ideologiesManager.getIdeology(Game.getCiv(Game.player.peaceTreaty.iCivID2).getIdeologyID())).Name, "", Game.getCiv(Game.player.peaceTreaty.iCivID2).getIdeologyID(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  929 */               nElements.add(new MenuElement_HoverElement(nData));
/*  930 */               nData.clear();
/*      */               
/*  932 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*      */       
/*  936 */       value = Game.player.peaceTreaty.getScore_DemandReligionConversion();
/*  937 */       tempElements.add(new ButtonDiplomacy_Cost(Game.lang.get("DemandReligionConversion"), Images.religion, buttonX, buttonY, buttonW2, buttonH2, CFG.getPrecision2(value, (value < 10.0F) ? 100 : ((value < 100.0F) ? 10 : 1)))
/*      */           {
/*      */             protected void drawButtonSparks(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */ 
/*      */             
/*      */             public void actionElement() {
/*  943 */               Game.player.peaceTreaty.demandReligionConversion();
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean getIsHovered() {
/*  948 */               return (super.getIsHovered() || Game.player.peaceTreaty.demandReligionConversion);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorHover1() {
/*  953 */               return new Color(Colors.COLOR_TEXT_MODIFIER_POSITIVE.r, Colors.COLOR_TEXT_MODIFIER_POSITIVE.g, Colors.COLOR_TEXT_MODIFIER_POSITIVE.b, 0.15F);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorHover2() {
/*  958 */               return new Color(Colors.COLOR_TEXT_MODIFIER_POSITIVE.r, Colors.COLOR_TEXT_MODIFIER_POSITIVE.g, Colors.COLOR_TEXT_MODIFIER_POSITIVE.b, 0.5F);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/*  963 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  964 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  966 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DemandReligionConversion"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/*  967 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.religion, CFG.PADDING, 0));
/*  968 */               nElements.add(new MenuElement_HoverElement(nData));
/*  969 */               nData.clear();
/*      */               
/*  971 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2(Game.player.peaceTreaty.getScore_DemandReligionConversion(), 100), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  972 */               nElements.add(new MenuElement_HoverElement(nData));
/*  973 */               nData.clear();
/*      */               
/*  975 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  976 */               nElements.add(new MenuElement_HoverElement(nData));
/*  977 */               nData.clear();
/*      */               
/*  979 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(Game.player.peaceTreaty.iCivID2).getCivName(), "", Game.player.peaceTreaty.iCivID2, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  980 */               nElements.add(new MenuElement_HoverElement(nData));
/*  981 */               nData.clear();
/*      */               
/*  983 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusReligion((Game.religionManager.getReligion(Game.getCiv(Game.player.peaceTreaty.iCivID2).getReligionID())).Name, "", Game.getCiv(Game.player.peaceTreaty.iCivID2).getReligionID(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  984 */               nElements.add(new MenuElement_HoverElement(nData));
/*  985 */               nData.clear();
/*      */               
/*  987 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*      */       
/*  991 */       value = Game.player.peaceTreaty.getScore_DemandHumiliate();
/*  992 */       tempElements.add(new ButtonDiplomacy_Cost(Game.lang.get("Humiliate"), Images.insult, buttonX, buttonY, buttonW2, buttonH2, CFG.getPrecision2(value, (value < 10.0F) ? 100 : ((value < 100.0F) ? 10 : 1)))
/*      */           {
/*      */             protected void drawButtonSparks(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */ 
/*      */             
/*      */             public void actionElement() {
/*  998 */               Game.player.peaceTreaty.demandHumiliate();
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean getIsHovered() {
/* 1003 */               return (super.getIsHovered() || Game.player.peaceTreaty.demandHumiliate);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorHover1() {
/* 1008 */               return new Color(Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE.r, Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE.g, Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE.b, 0.15F);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorHover2() {
/* 1013 */               return new Color(Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE.r, Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE.g, Colors.COLOR_TEXT_MODIFIER_NEGATIVE_ACTIVE.b, 0.5F);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 1018 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1019 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1021 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Humiliate"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1022 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.insult, CFG.PADDING, 0));
/* 1023 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1024 */               nData.clear();
/*      */               
/* 1026 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2(Game.player.peaceTreaty.getScore_DemandHumiliate(), 100), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1027 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1028 */               nData.clear();
/*      */               
/* 1030 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 1031 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1032 */               nData.clear();
/*      */               
/* 1034 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(Game.player.peaceTreaty.iCivID2).getCivName(), "", Game.player.peaceTreaty.iCivID2, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 1035 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1036 */               nData.clear();
/*      */               
/* 1038 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 1039 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1040 */               nData.clear();
/*      */               
/* 1042 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Legacy") + ": ", ((GameValues.peace.PEACE_HUMILIATE_LEGACY_GAIN > 0.0F) ? "+" : "") + CFG.getPrecision2(GameValues.peace.PEACE_HUMILIATE_LEGACY_GAIN, 100), Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_POSITIVE));
/* 1043 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1044 */               nData.clear();
/*      */               
/* 1046 */               if (GameValues.peace.PEACE_HUMILIATE_AGGRESSIVE_EXPANSION_GAIN != 0.0F) {
/* 1047 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("AggressiveExpansion") + ": ", ((GameValues.peace.PEACE_HUMILIATE_AGGRESSIVE_EXPANSION_GAIN > 0.0F) ? "+" : "") + CFG.getPrecision2(GameValues.peace.PEACE_HUMILIATE_AGGRESSIVE_EXPANSION_GAIN, 100), Images.aggressiveExpansion, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_NEGATIVE));
/* 1048 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1049 */                 nData.clear();
/*      */               } 
/*      */               
/* 1052 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*      */       
/* 1056 */       value = Game.player.peaceTreaty.getScore_DemandMilitaryAccess();
/* 1057 */       tempElements.add(new ButtonDiplomacy_Cost(Game.lang.get("DemandMilitaryAccess"), Images.militaryAccess, buttonX, buttonY, buttonW2, buttonH2, CFG.getPrecision2(value, (value < 10.0F) ? 100 : ((value < 100.0F) ? 10 : 1)))
/*      */           {
/*      */             protected void drawButtonSparks(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*      */ 
/*      */             
/*      */             public void actionElement() {
/* 1063 */               Game.player.peaceTreaty.demandMilitaryAccess();
/*      */             }
/*      */ 
/*      */             
/*      */             public boolean getIsHovered() {
/* 1068 */               return (super.getIsHovered() || Game.player.peaceTreaty.demandMilitaryAccess);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorHover1() {
/* 1073 */               return new Color(Colors.COLOR_TEXT_MODIFIER_POSITIVE.r, Colors.COLOR_TEXT_MODIFIER_POSITIVE.g, Colors.COLOR_TEXT_MODIFIER_POSITIVE.b, 0.15F);
/*      */             }
/*      */ 
/*      */             
/*      */             public Color getColorHover2() {
/* 1078 */               return new Color(Colors.COLOR_TEXT_MODIFIER_POSITIVE.r, Colors.COLOR_TEXT_MODIFIER_POSITIVE.g, Colors.COLOR_TEXT_MODIFIER_POSITIVE.b, 0.5F);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 1083 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1084 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1086 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DemandMilitaryAccess"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1087 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.militaryAccess, CFG.PADDING, 0));
/* 1088 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1089 */               nData.clear();
/*      */               
/* 1091 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2(Game.player.peaceTreaty.getScore_DemandMilitaryAccess(), 100), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1092 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1093 */               nData.clear();
/*      */               
/* 1095 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 1096 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1097 */               nData.clear();
/*      */               
/* 1099 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(Game.player.peaceTreaty.iCivID2).getCivName(), "", Game.player.peaceTreaty.iCivID2, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 1100 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1101 */               nData.clear();
/*      */               
/* 1103 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*      */             }
/*      */           });
/*      */ 
/*      */ 
/*      */       
/* 1109 */       for (int i = 0, iSize = tempElements.size(); i < iSize; i++) {
/* 1110 */         ((MenuElement)tempElements.get(i)).setPosX(buttonX);
/* 1111 */         ((MenuElement)tempElements.get(i)).setPosY(buttonY);
/* 1112 */         buttonX += ((MenuElement)tempElements.get(i)).getWidth() + CFG.PADDING;
/*      */         
/* 1114 */         menuElements.add(tempElements.get(i));
/*      */         
/* 1116 */         if ((i + 1) % 4 == 0 || i == iSize - 1) {
/* 1117 */           buttonY += ((MenuElement)tempElements.get(i)).getHeight() + CFG.PADDING;
/* 1118 */           buttonX = paddingLeft;
/*      */         } 
/*      */       } 
/*      */       
/* 1122 */       tempElements.clear();
/*      */       
/* 1124 */       menuElements.add(new Text_Title_v2(Game.lang.get("DemandProvinces"), CFG.FONT_REGULAR_SMALL, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 1125 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1127 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("Suggest"), Images.provinces, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 1130 */               List<Integer> provinceToTake = new ArrayList<>();
/* 1131 */               List<Integer> aiPeaceCivID = new ArrayList<>();
/* 1132 */               List<Integer> aiPeaceScore = new ArrayList<>();
/*      */               try {
/*      */                 int i;
/* 1135 */                 for (i = 0; i < Game.getProvincesSize(); i++) {
/* 1136 */                   aiPeaceCivID.add(Integer.valueOf(Game.getProvince(i).getCivID()));
/* 1137 */                   aiPeaceScore.add(Integer.valueOf(0));
/*      */                 } 
/*      */                 
/* 1140 */                 for (i = 0; i < Game.getCiv(InGame_Peace.this.iCivID).getNumOfProvinces(); i++) {
/* 1141 */                   provinceToTake.add(Integer.valueOf(Game.getCiv(InGame_Peace.this.iCivID).getProvinceID(i)));
/* 1142 */                   aiPeaceScore.set(Game.getCiv(InGame_Peace.this.iCivID).getProvinceID(i), Integer.valueOf(AI_PeaceTreaty.buildProvinceScore_Player(aiPeaceCivID, Game.player.iCivID, Game.getCiv(InGame_Peace.this.iCivID).getProvinceID(i))));
/*      */                 } 
/*      */                 
/* 1145 */                 while (Game.player.peaceTreaty.fScore > 0.0F && provinceToTake.size() > 0) {
/* 1146 */                   int bestID = 0;
/*      */                   
/* 1148 */                   for (int j = provinceToTake.size() - 1; j >= 0; j--) {
/* 1149 */                     if (((Integer)aiPeaceScore.get(((Integer)provinceToTake.get(bestID)).intValue())).intValue() < ((Integer)aiPeaceScore.get(((Integer)provinceToTake.get(j)).intValue())).intValue()) {
/* 1150 */                       bestID = j;
/*      */                     }
/*      */                   } 
/*      */                   
/* 1154 */                   if (Game.player.peaceTreaty.addProvince(((Integer)provinceToTake.get(bestID)).intValue())) {
/* 1155 */                     aiPeaceCivID.set(((Integer)provinceToTake.get(bestID)).intValue(), Integer.valueOf(Game.player.iCivID));
/* 1156 */                     (Game.getProvince(((Integer)provinceToTake.get(bestID)).intValue())).peaceTreatyIsTaken = true;
/*      */                     
/* 1158 */                     for (int k = 0; k < Game.getProvince(((Integer)provinceToTake.get(bestID)).intValue()).getNeighboringProvincesSize(); k++) {
/* 1159 */                       aiPeaceScore.set(Game.getProvince(((Integer)provinceToTake.get(bestID)).intValue()).getNeighboringProvinces(k), Integer.valueOf(AI_PeaceTreaty.buildProvinceScore_Player(aiPeaceCivID, Game.player.iCivID, Game.getProvince(((Integer)provinceToTake.get(bestID)).intValue()).getNeighboringProvinces(k))));
/*      */                     }
/*      */                     
/* 1162 */                     provinceToTake.remove(bestID);
/*      */                   } 
/*      */                 } 
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/* 1169 */                 Game.player.peaceTreaty.buildAggressiveExpansion();
/* 1170 */               } catch (Exception ex) {
/* 1171 */                 CFG.exceptionStack(ex);
/*      */               } 
/*      */               
/* 1174 */               aiPeaceCivID.clear();
/* 1175 */               aiPeaceScore.clear();
/* 1176 */               provinceToTake.clear();
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 1181 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1182 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1184 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Suggest") + ": " + Game.lang.get("Provinces"), Colors.HOVER_GOLD));
/* 1185 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 1186 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1187 */               nData.clear();
/*      */               
/* 1189 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */           });
/*      */ 
/*      */       
/* 1194 */       menuElements.add(new ButtonCurrentSituation(Game.lang.get("Reset"), Images.provinces, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, CFG.BUTTON_HEIGHT3, ImageManager.getImage(Images.gold).getWidth() + CFG.PADDING * 4, true)
/*      */           {
/*      */             public void actionElement() {
/* 1197 */               Game.player.peaceTreaty.resetProvinces();
/*      */               
/* 1199 */               Game.menuManager.addToastGold(Game.lang.get("Done"), Images.provinces);
/*      */             }
/*      */ 
/*      */             
/*      */             public void buildElementHover() {
/* 1204 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1205 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1207 */               nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Reset") + ": " + Game.lang.get("Provinces"), Colors.HOVER_GOLD));
/* 1208 */               nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 1209 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1210 */               nData.clear();
/*      */               
/* 1212 */               this.menuElementHover = new MenuElement_Hover(nElements, true);
/*      */             }
/*      */           });
/* 1215 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1217 */       int r0W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.75F);
/* 1218 */       int r1W = (int)((menuWidth - Images.boxTitleBORDERWIDTH) * 0.25F);
/*      */       
/* 1220 */       int r0W2 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING) * 0.75F);
/* 1221 */       int r1W2 = (int)((menuWidth - paddingLeft * 2 - CFG.PADDING) * 0.25F);
/*      */       
/* 1223 */       int buttonHProvinces = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2;
/*      */       
/* 1225 */       menuElements.add(new Text_Title_v2(Game.lang.get("DemandSubjectTransfer"), CFG.FONT_REGULAR_SMALL, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 1226 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1228 */       List<Integer> tCivs = new ArrayList<>();
/*      */       
/* 1230 */       for (int j = 0; j < (Game.getCiv(this.iCivID)).diplomacy.iVassalsSize; j++) {
/* 1231 */         if (Game.getCiv(((Vassal)(Game.getCiv(this.iCivID)).diplomacy.lVassals.get(j)).c).getNumOfProvinces() > 0) {
/* 1232 */           tCivs.add(Integer.valueOf(((Vassal)(Game.getCiv(this.iCivID)).diplomacy.lVassals.get(j)).c));
/*      */         }
/*      */       } 
/*      */       
/* 1236 */       if (tCivs.size() > 0) {
/* 1237 */         while (tCivs.size() > 0) {
/* 1238 */           int toAddID = 0;
/*      */           
/* 1240 */           for (int o = 1, oSize = tCivs.size(); o < oSize; o++) {
/* 1241 */             if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName())) {
/* 1242 */               toAddID = o;
/*      */             }
/*      */           } 
/*      */           
/* 1246 */           menuElements.add(new Text_StaticBG_ID_Flag(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonHProvinces, ((Integer)tCivs.get(toAddID)).intValue(), false)
/*      */               {
/*      */                 public void actionElement() {
/* 1249 */                   Game.player.peaceTreaty.demandSubjectTransfer(getCurrent());
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void actionElementPPM() {
/* 1254 */                   if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0) {
/* 1255 */                     Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*      */                   }
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public int getFlagID() {
/* 1261 */                   if (Game.player.peaceTreaty.lSubjectTransfer.contains(Integer.valueOf(getCurrent()))) {
/* 1262 */                     return Game.player.iCivID;
/*      */                   }
/*      */                   
/* 1265 */                   return getCurrent();
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/* 1270 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1271 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1273 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(getCurrent()).getCivName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1274 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.vassal, CFG.PADDING, 0));
/* 1275 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1276 */                   nData.clear();
/*      */                   
/* 1278 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(getCurrent()).getNumOfProvinces()), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1279 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1280 */                   nData.clear();
/*      */                   
/* 1282 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getCiv(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 1283 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1284 */                   nData.clear();
/*      */                   
/* 1286 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getCiv(getCurrent()).getEconomyTotal(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1287 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1288 */                   nData.clear();
/*      */                   
/* 1290 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1291 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1292 */                   nData.clear();
/*      */                   
/* 1294 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2(Game.player.peaceTreaty.getScore_SubjectTransfer(getCurrent()), 10), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1295 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1296 */                   nData.clear();
/*      */                   
/* 1298 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */               });
/* 1301 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */           
/* 1303 */           menuElements.add(new ButtonStatsRectIMG_Active_Value("" + CFG.getPrecision2(Game.player.peaceTreaty.getScore_SubjectTransfer(((Integer)tCivs.get(toAddID)).intValue()), 10), Images.victoryPoints, buttonX, buttonY, r1W, buttonHProvinces, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tCivs.get(toAddID)).intValue())
/*      */               {
/*      */                 public void actionElement() {}
/*      */               });
/*      */ 
/*      */ 
/*      */           
/* 1310 */           buttonX = paddingLeft;
/* 1311 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */           
/* 1314 */           tCivs.remove(toAddID);
/*      */         } 
/*      */       } else {
/*      */         
/* 1318 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 1319 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       } 
/*      */       
/* 1322 */       menuElements.add(new Text_Title_v2(Game.lang.get("LiberateCivilization"), CFG.FONT_REGULAR_SMALL, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 1323 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */ 
/*      */       
/* 1326 */       tCivs = PeaceTreaty.getCivsPossibleToLiberate(this.iCivID);
/*      */       
/* 1328 */       if (tCivs.size() > 0) {
/* 1329 */         while (tCivs.size() > 0) {
/* 1330 */           int toAddID = 0;
/*      */           
/* 1332 */           for (int o = 1, oSize = tCivs.size(); o < oSize; o++) {
/* 1333 */             if (CFG.compareAlphabetic_TwoString(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), Game.getCiv(((Integer)tCivs.get(o)).intValue()).getCivName())) {
/* 1334 */               toAddID = o;
/*      */             }
/*      */           } 
/*      */           
/* 1338 */           menuElements.add(new Text_StaticBG_ID_Flag(Game.getCiv(((Integer)tCivs.get(toAddID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonHProvinces, ((Integer)tCivs.get(toAddID)).intValue(), false)
/*      */               {
/*      */                 public void actionElement() {
/* 1341 */                   Game.player.peaceTreaty.demandLiberateCiv(InGame_Peace.this.iCivID, getCurrent());
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void actionElementPPM() {
/* 1346 */                   if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0) {
/* 1347 */                     Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*      */                   }
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public int getFlagID() {
/* 1353 */                   if (Game.player.peaceTreaty.lLiberateCiv.contains(Integer.valueOf(getCurrent()))) {
/* 1354 */                     return Game.player.iCivID;
/*      */                   }
/*      */                   
/* 1357 */                   return getCurrent();
/*      */                 }
/*      */ 
/*      */                 
/*      */                 public void buildElementHover() {
/* 1362 */                   List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1363 */                   List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                   
/* 1365 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getCiv(getCurrent()).getCivName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1366 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.council, CFG.PADDING, 0));
/* 1367 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1368 */                   nData.clear();
/*      */                   
/* 1370 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", CFG.getNumberWithSpaces("" + PeaceTreaty.getLiberateCivProvinces(InGame_Peace.this.iCivID, getCurrent())), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1371 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1372 */                   nData.clear();
/*      */                   
/* 1374 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + PeaceTreaty.getLiberateCivPopulation(InGame_Peace.this.iCivID, getCurrent())), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 1375 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1376 */                   nData.clear();
/*      */                   
/* 1378 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(PeaceTreaty.getLiberateCivEconomy(InGame_Peace.this.iCivID, getCurrent()), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1379 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1380 */                   nData.clear();
/*      */                   
/* 1382 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1383 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1384 */                   nData.clear();
/*      */                   
/* 1386 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Legacy") + ": ", ((GameValues.peace.PEACE_LIBERATE_CIV_LEGACY > 0.0F) ? "+" : "") + CFG.getPrecision2(GameValues.peace.PEACE_LIBERATE_CIV_LEGACY, 100), Images.legacy, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (GameValues.peace.PEACE_LIBERATE_CIV_LEGACY >= 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE));
/* 1387 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1388 */                   nData.clear();
/*      */                   
/* 1390 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1391 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1392 */                   nData.clear();
/*      */                   
/* 1394 */                   nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2(Game.player.peaceTreaty.getScore_LiberateCiv(InGame_Peace.this.iCivID, getCurrent()), 10), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1395 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1396 */                   nData.clear();
/*      */                   
/* 1398 */                   this.menuElementHover = new MenuElement_Hover(nElements);
/*      */                 }
/*      */               });
/* 1401 */           buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */           
/* 1403 */           menuElements.add(new ButtonStatsRectIMG_Active_Value("" + CFG.getPrecision2(Game.player.peaceTreaty.getScore_LiberateCiv(this.iCivID, ((Integer)tCivs.get(toAddID)).intValue()), 10), Images.victoryPoints, buttonX, buttonY, r1W, buttonHProvinces, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tCivs.get(toAddID)).intValue())
/*      */               {
/*      */                 public void actionElement() {}
/*      */               });
/*      */ 
/*      */ 
/*      */           
/* 1410 */           buttonX = paddingLeft;
/* 1411 */           buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */           
/* 1413 */           tCivs.remove(toAddID);
/*      */         } 
/*      */       } else {
/*      */         
/* 1417 */         menuElements.add(new Text_StaticBG(Game.lang.get("None"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 1418 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       } 
/*      */       
/* 1421 */       menuElements.add(new Text_Title_v2(Game.lang.get("DemandProvinces"), CFG.FONT_REGULAR_SMALL, CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 1422 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */       
/* 1424 */       List<Integer> tProvinces = new ArrayList<>();
/*      */       
/* 1426 */       for (int k = 0; k < Game.getCiv(this.iCivID).getNumOfProvinces(); k++) {
/* 1427 */         tProvinces.add(Integer.valueOf(Game.getCiv(this.iCivID).getProvinceID(k)));
/*      */       }
/*      */ 
/*      */       
/* 1431 */       while (tProvinces.size() > 0) {
/* 1432 */         int toAddID = 0;
/*      */         
/* 1434 */         for (int o = 1, oSize = tProvinces.size(); o < oSize; o++) {
/* 1435 */           if (CFG.compareAlphabetic_TwoString(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), Game.getProvince(((Integer)tProvinces.get(o)).intValue()).getProvinceName())) {
/* 1436 */             toAddID = o;
/*      */           }
/*      */         } 
/*      */ 
/*      */         
/* 1441 */         menuElements.add(new Text_StaticBG_ID_Flag(Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue()).getProvinceName(), CFG.FONT_REGULAR_SMALL, CFG.PADDING * 2, buttonX, buttonY, r0W2, buttonHProvinces, ((Integer)tProvinces.get(toAddID)).intValue(), false)
/*      */             {
/*      */               public void actionElement() {
/* 1444 */                 Game.player.peaceTreaty.takeProvince(getCurrent());
/*      */               }
/*      */ 
/*      */               
/*      */               public int getFlagID() {
/* 1449 */                 if ((Game.getProvince(getCurrent())).peaceTreatyIsTaken) {
/* 1450 */                   return Math.max(1, (Game.getProvince(getCurrent())).aiPeaceCivID);
/*      */                 }
/*      */                 
/* 1453 */                 return super.getFlagID();
/*      */               }
/*      */ 
/*      */               
/*      */               public void buildElementHover() {
/* 1458 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1459 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/* 1461 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.getProvince(getCurrent()).getProvinceName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 1462 */                 nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.provinces, CFG.PADDING, 0));
/* 1463 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1464 */                 nData.clear();
/*      */                 
/* 1466 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(getCurrent()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 1467 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1468 */                 nData.clear();
/*      */                 
/* 1470 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(getCurrent()).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1471 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1472 */                 nData.clear();
/*      */                 
/* 1474 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 1475 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1476 */                 nData.clear();
/*      */                 
/* 1478 */                 nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2((Game.getProvince(getCurrent())).fProvinceValue, 10), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1479 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1480 */                 nData.clear();
/*      */                 
/* 1482 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*      */               }
/*      */             });
/* 1485 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*      */         
/* 1487 */         menuElements.add(new ButtonStatsRectIMG_Active_Value("" + CFG.getPrecision2((Game.getProvince(((Integer)tProvinces.get(toAddID)).intValue())).fProvinceValue, 10), Images.victoryPoints, buttonX, buttonY, r1W, buttonHProvinces, ImageManager.getImage(Images.gold).getWidth(), ((Integer)tProvinces.get(toAddID)).intValue())
/*      */             {
/*      */               public void actionElement() {}
/*      */             });
/*      */ 
/*      */ 
/*      */         
/* 1494 */         buttonX = paddingLeft;
/* 1495 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */         
/* 1497 */         tProvinces.remove(toAddID);
/*      */       } 
/*      */     } else {
/*      */       
/* 1501 */       menuElements.add(new Text_StaticBG(Game.lang.get("Error"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.BUTTON_HEIGHT2));
/* 1502 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*      */     } 
/*      */     
/* 1505 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*      */     
/* 1507 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*      */     
/* 1509 */     initMenu((MenuTitle)new MenuTitleIMG_DoubleText(Game.lang.get("PeaceTreaty"), Game.lang.get("MakeDemands"), false, false, Images.title500)
/*      */         {
/*      */           public long getTime() {
/* 1512 */             return InGame_Peace.lTime;
/*      */           }
/*      */         }, menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 1519 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 1520 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*      */     }
/*      */     
/* 1523 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 1524 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 1525 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*      */     
/* 1527 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVisible(boolean visible) {
/* 1532 */     super.setVisible(visible);
/* 1533 */     lTime = CFG.currentTimeMillis;
/*      */     
/* 1535 */     if (!visible) {
/* 1536 */       CFG.brushTool = false;
/*      */     }
/*      */     
/* 1539 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PEACE_VIEW) {
/* 1540 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void actionCloseMenu() {
/* 1546 */     super.actionCloseMenu();
/*      */     
/* 1548 */     CFG.brushTool = false;
/*      */     
/* 1550 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PEACE_VIEW)
/* 1551 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT); 
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Peace\InGame_Peace.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
