/*      */ package aoc.kingdoms.lukasz.map.province;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.GlyphLayout_Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*      */ import aoc.kingdoms.lukasz.map.WondersManager;
/*      */ import aoc.kingdoms.lukasz.map.map.Continents;
/*      */ import aoc.kingdoms.lukasz.map.map.GeographicalRegions;
/*      */ import aoc.kingdoms.lukasz.map.map.MapScenarios;
/*      */ import aoc.kingdoms.lukasz.map.plague.Plague;
/*      */ import aoc.kingdoms.lukasz.map.plague.PlagueManager;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*      */ import aoc.kingdoms.lukasz.map.terrain.TerrainManager;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.View;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Disease;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Religion;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Resource;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightGoods;
/*      */ import aoc.kingdoms.lukasz.menusScenarioEditor.Diplomacy.ScenarioDiplomacy;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.Gdx;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ public class ProvinceDrawDetails {
/*   46 */   public static final Color COLOR_DETAILS_YELLOW = new Color(0.8627451F, 0.78431374F, 0.27450982F, 1.0F);
/*   47 */   public static final Color COLOR_DETAILS = new Color(0.75686276F, 0.7372549F, 0.7176471F, 1.0F);
/*      */   
/*   49 */   public static int fontDetailsID = 0;
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void defaultDrawDetails(SpriteBatch oSB, int nProvinceID) {
/*   54 */     int nPosX = ProvinceDrawArmy.getDetailsPosX(nProvinceID);
/*   55 */     int nPosY = ProvinceDrawArmy.getDetailsPosY(nProvinceID);
/*      */     
/*   57 */     Renderer.drawBox(oSB, Images.boxDetails, nPosX, nPosY, (Game.getProvince(nProvinceID)).drawDetails.iWidth, (Game.getProvince(nProvinceID)).drawDetails.iHeight, 1.0F);
/*      */     
/*   59 */     Renderer.drawText(oSB, fontDetailsID, (Game.getProvince(nProvinceID)).drawDetails.sText, nPosX + CFG.PADDING * 2, nPosY + CFG.PADDING, COLOR_DETAILS_YELLOW);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void defaultDrawDetailsActive(SpriteBatch oSB, int nProvinceID) {
/*   66 */     int nPosX = ProvinceDrawArmy.getDetailsPosX(nProvinceID);
/*   67 */     int nPosY = ProvinceDrawArmy.getDetailsPosY(nProvinceID);
/*      */     
/*   69 */     Renderer.drawBox(oSB, Images.boxDetails, nPosX, nPosY, (Game.getProvince(nProvinceID)).drawDetails.iWidth, (Game.getProvince(nProvinceID)).drawDetails.iHeight, 1.0F);
/*      */     
/*   71 */     Renderer.drawText(oSB, fontDetailsID, (Game.getProvince(nProvinceID)).drawDetails.sText, nPosX + CFG.PADDING * 2, nPosY + CFG.PADDING, COLOR_DETAILS);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void defaultUpdateDrawDetails_Text(int i) {
/*   79 */     GlyphLayout_Game glyphLayout = new GlyphLayout_Game();
/*      */     
/*   81 */     glyphLayout.setText(Renderer.fontMain.get(fontDetailsID), (Game.getProvince(i)).drawDetails.sText);
/*   82 */     (Game.getProvince(i)).drawDetails.iTextWidth = (int)glyphLayout.width;
/*      */     
/*   84 */     (Game.getProvince(i)).drawDetails.iWidth = (Game.getProvince(i)).drawDetails.iTextWidth + CFG.PADDING * 4;
/*   85 */     (Game.getProvince(i)).drawDetails.iHeight = CFG.TEXT_HEIGHT + CFG.PADDING * 2;
/*      */     
/*   87 */     (Game.getProvince(i)).drawDetails.iShiftX = -(Game.getProvince(i)).drawDetails.iWidth / 2;
/*   88 */     (Game.getProvince(i)).drawDetails.iShiftY = -(Game.getProvince(i)).drawDetails.iHeight / 2;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_GrowthRate() {
/*   94 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*   95 */       updateDrawProvinceDetails_GrowthRate(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_GrowthRate(int i) {
/*  100 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/*  103 */           ProvinceDrawDetails.defaultDrawDetails(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/*  108 */           if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  109 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  110 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  112 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/*  113 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName()));
/*  114 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*  116 */             nData.clear();
/*  117 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  118 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*  120 */             nData.clear();
/*  121 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GrowthRate") + ": ", CFG.FONT_BOLD_SMALL));
/*  122 */             nData.add(new MenuElement_HoverElement_Type_Text("" + (int)Game.getProvince(Game.iHoveredProvinceID).getGrowthRate() + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/*  123 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*  125 */             nData.clear();
/*  126 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BaseEconomy") + ": ", CFG.FONT_BOLD_SMALL));
/*  127 */             nData.add(new MenuElement_HoverElement_Type_Text("" + (int)(Game.getProvince(Game.iHoveredProvinceID)).BaseDevelopment, CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/*  128 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*  130 */             return new MenuElement_Hover(nElements);
/*      */           } 
/*      */           
/*  133 */           return null;
/*      */         }
/*      */       };
/*      */ 
/*      */     
/*  138 */     (Game.getProvince(i)).drawDetails.sText = (int)Game.getProvince(i).getGrowthRate() + "%";
/*  139 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Economy() {
/*  145 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  146 */       updateDrawProvinceDetails_Economy(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Economy(int i) {
/*  151 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/*  154 */           ProvinceDrawDetails.defaultDrawDetails(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/*  159 */           if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  160 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  161 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  163 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/*  164 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName()));
/*  165 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*  167 */             nData.clear();
/*  168 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  169 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*  171 */             nData.clear();
/*  172 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GrowthRate") + ": ", CFG.FONT_BOLD_SMALL));
/*  173 */             nData.add(new MenuElement_HoverElement_Type_Text("" + (int)Game.getProvince(Game.iHoveredProvinceID).getGrowthRate() + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/*  174 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*  176 */             nData.clear();
/*  177 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BaseEconomy") + ": ", CFG.FONT_BOLD_SMALL));
/*  178 */             nData.add(new MenuElement_HoverElement_Type_Text("" + (int)(Game.getProvince(Game.iHoveredProvinceID)).BaseDevelopment, CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/*  179 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*  181 */             return new MenuElement_Hover(nElements);
/*      */           } 
/*      */           
/*  184 */           return null;
/*      */         }
/*      */       };
/*      */ 
/*      */     
/*  189 */     (Game.getProvince(i)).drawDetails.sText = "" + (int)(Game.getProvince(i)).BaseDevelopment;
/*  190 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_ProvinceID() {
/*  196 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  197 */       updateDrawProvinceDetails_ProvinceID(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_ProvinceID(int i) {
/*  202 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/*  205 */           ProvinceDrawDetails.defaultDrawDetails(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {
/*  210 */           ProvinceDrawDetails.defaultDrawDetails(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/*  215 */           if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  216 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  217 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  219 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/*  220 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName()));
/*  221 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*  223 */             nData.clear();
/*  224 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  225 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*  227 */             nData.clear();
/*  228 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Province") + ": ", CFG.FONT_BOLD_SMALL));
/*  229 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(Game.iHoveredProvinceID).getProvinceID(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/*  230 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */ 
/*      */             
/*  233 */             return new MenuElement_Hover(nElements);
/*      */           } 
/*      */           
/*  236 */           return null;
/*      */         }
/*      */       };
/*      */ 
/*      */     
/*  241 */     (Game.getProvince(i)).drawDetails.sText = "" + Game.getProvince(i).getProvinceID();
/*  242 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_ProvinceID_Active(int i) {
/*  246 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/*  249 */           ProvinceDrawDetails.defaultDrawDetailsActive(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {
/*  254 */           ProvinceDrawDetails.defaultDrawDetails(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/*  259 */           if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  260 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  261 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  263 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/*  264 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName()));
/*  265 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*  267 */             nData.clear();
/*  268 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  269 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*  271 */             nData.clear();
/*  272 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Province") + ": ", CFG.FONT_BOLD_SMALL));
/*  273 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(Game.iHoveredProvinceID).getProvinceID(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/*  274 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*  276 */             return new MenuElement_Hover(nElements);
/*      */           } 
/*      */           
/*  279 */           return null;
/*      */         }
/*      */       };
/*      */ 
/*      */     
/*  284 */     (Game.getProvince(i)).drawDetails.sText = "" + Game.getProvince(i).getProvinceID();
/*  285 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Technology() {
/*  291 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  292 */       updateDrawProvinceDetails_Technology(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Technology(int i) {
/*  297 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/*  300 */           if ((Game.getProvince(nProvinceID)).isCapital) {
/*  301 */             ProvinceDrawDetails.defaultDrawDetails(oSB, nProvinceID);
/*      */           }
/*      */         }
/*      */ 
/*      */         
/*      */         public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {
/*  307 */           if ((Game.getProvince(nProvinceID)).isCapital) {
/*  308 */             ProvinceDrawDetails.defaultDrawDetails(oSB, nProvinceID);
/*      */           }
/*      */         }
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/*  314 */           if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  315 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  316 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/*  318 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/*  319 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getCivName()));
/*  320 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/*  322 */             nData.clear();
/*  323 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  324 */             nElements.add(new MenuElement_HoverElement(nData));
/*  325 */             nData.clear();
/*      */             
/*      */             try {
/*  328 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Technology") + ": ", CFG.FONT_BOLD_SMALL));
/*  329 */               nData.add(new MenuElement_HoverElement_Type_Text("" + (((Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).scenarioEditorData.TechnologyID == MapScenarios.DEFAULT_VALUE) ? Game.lang.get("Default") : (
/*  330 */                     ((Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).scenarioEditorData.TechnologyID == -1) ? Game.lang.get("None") : ((TechnologyTree.Technology)TechnologyTree.lTechnology.get((Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID())).scenarioEditorData.TechnologyID)).Name)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/*  331 */               nElements.add(new MenuElement_HoverElement(nData));
/*  332 */               nData.clear();
/*  333 */             } catch (Exception ex) {
/*  334 */               CFG.exceptionStack(ex);
/*      */             } 
/*      */             
/*  337 */             return new MenuElement_Hover(nElements);
/*      */           } 
/*      */           
/*  340 */           return null;
/*      */         }
/*      */       };
/*      */ 
/*      */     
/*      */     try {
/*  346 */       (Game.getProvince(i)).drawDetails
/*  347 */         .sText = "" + (((Game.getCiv(Game.getProvince(i).getCivID())).scenarioEditorData.TechnologyID == MapScenarios.DEFAULT_VALUE) ? (Game.lang.get("Default") + " " + MapScenarios.scenarioEditorDetails.CivDefault_Technology) : (((Game.getCiv(Game.getProvince(i).getCivID())).scenarioEditorData.TechnologyID == -1) ? Game.lang.get("None") : (((TechnologyTree.Technology)TechnologyTree.lTechnology.get((Game.getCiv(Game.getProvince(i).getCivID())).scenarioEditorData.TechnologyID)).Name + " " + (Game.getCiv(Game.getProvince(i).getCivID())).scenarioEditorData.TechnologyID)));
/*      */     }
/*  349 */     catch (Exception ex) {
/*  350 */       CFG.exceptionStack(ex);
/*      */     } 
/*  352 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*  357 */   public static int detailsImageID = 0;
/*      */   
/*  359 */   public static int detailsImageWidth = 0;
/*  360 */   public static int detailsImageHeight = 0;
/*      */   
/*      */   public static final void setDetailsImageID(int nImageID) {
/*  363 */     detailsImageID = nImageID;
/*      */     
/*  365 */     float tImageScale = CFG.TEXT_HEIGHT / ImageManager.getImage(detailsImageID).getHeight() * 1.25F;
/*      */     
/*  367 */     detailsImageWidth = (int)(ImageManager.getImage(detailsImageID).getWidth() * tImageScale);
/*  368 */     detailsImageHeight = (int)(ImageManager.getImage(detailsImageID).getHeight() * tImageScale);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void defaultDrawDetails_Image(SpriteBatch oSB, int nProvinceID) {
/*  374 */     int nPosX = ProvinceDrawArmy.getDetailsPosX(nProvinceID);
/*  375 */     int nPosY = ProvinceDrawArmy.getDetailsPosY(nProvinceID);
/*      */     
/*  377 */     Renderer.drawBox(oSB, Images.boxDetails, nPosX - (detailsImageWidth + CFG.PADDING) / 2, nPosY, (Game.getProvince(nProvinceID)).drawDetails.iWidth + detailsImageWidth + CFG.PADDING, (Game.getProvince(nProvinceID)).drawDetails.iHeight, 1.0F);
/*      */     
/*  379 */     Renderer.drawText(oSB, fontDetailsID, (Game.getProvince(nProvinceID)).drawDetails.sText, nPosX + CFG.PADDING * 2 - (detailsImageWidth + CFG.PADDING) / 2, nPosY + CFG.PADDING, COLOR_DETAILS_YELLOW);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  384 */     ImageManager.getImage(detailsImageID).draw(oSB, nPosX + CFG.PADDING * 2 - (detailsImageWidth + CFG.PADDING) / 2 + CFG.PADDING + 
/*  385 */         (Game.getProvince(nProvinceID)).drawDetails.iTextWidth, nPosY + 
/*  386 */         (Game.getProvince(nProvinceID)).drawDetails.iHeight / 2 - detailsImageHeight / 2, detailsImageWidth, detailsImageHeight);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_PeaceVictoryPoints() {
/*  393 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  394 */       updateDrawProvinceDetails_PeaceVictoryPoints(i);
/*      */     }
/*      */     
/*  397 */     setDetailsImageID(Images.victoryPoints);
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_PeaceVictoryPoints(int i) {
/*  401 */     if ((Game.getCiv(Game.getProvince(i).getCivID())).warView_ParticipatesInWar && !(Game.getCiv(Game.getProvince(i).getCivID())).warView_IsAggressor) {
/*  402 */       (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */         {
/*      */           public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/*  405 */             ProvinceDrawDetails.defaultDrawDetails_Image(oSB, nProvinceID);
/*      */           }
/*      */ 
/*      */ 
/*      */           
/*      */           public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */           
/*      */           public MenuElement_Hover buildHover(int nProvinceID) {
/*  415 */             if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  416 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  417 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  419 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  420 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  421 */               nElements.add(new MenuElement_HoverElement(nData));
/*  422 */               nData.clear();
/*      */               
/*  424 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  425 */               nElements.add(new MenuElement_HoverElement(nData));
/*  426 */               nData.clear();
/*      */               
/*  428 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2((Game.getProvince(Game.iHoveredProvinceID)).fProvinceValue, 10), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  429 */               nElements.add(new MenuElement_HoverElement(nData));
/*  430 */               nData.clear();
/*      */               
/*  432 */               return new MenuElement_Hover(nElements);
/*      */             } 
/*      */             
/*  435 */             return null;
/*      */           }
/*      */         };
/*      */     }
/*      */     else {
/*      */       
/*  441 */       (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */         {
/*      */           public void drawDetails(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public MenuElement_Hover buildHover(int nProvinceID) {
/*  454 */             if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  455 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  456 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  458 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  459 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  460 */               nElements.add(new MenuElement_HoverElement(nData));
/*  461 */               nData.clear();
/*      */               
/*  463 */               return new MenuElement_Hover(nElements);
/*      */             } 
/*      */             
/*  466 */             return null;
/*      */           }
/*      */         };
/*      */     } 
/*      */ 
/*      */     
/*  472 */     (Game.getProvince(i)).drawDetails.sText = "" + CFG.getPrecision2((Game.getProvince(i)).fProvinceValue, 10);
/*  473 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_ScenarioCores() {
/*  479 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  480 */       updateDrawProvinceDetails_ScenarioCores(i);
/*      */     }
/*      */     
/*  483 */     setDetailsImageID(Images.core);
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_ScenarioCores(int i) {
/*  487 */     if (((Game.getProvince(i)).iCoresSize > 1 || (Game.getProvince(i)).iCoresSize == 0 || !(Game.getProvince(i)).haveACore) && !Game.getProvince(i).getSeaProvince()) {
/*  488 */       (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */         {
/*      */           public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/*  491 */             ProvinceDrawDetails.defaultDrawDetails_Image(oSB, nProvinceID);
/*      */           }
/*      */ 
/*      */ 
/*      */           
/*      */           public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */           
/*      */           public MenuElement_Hover buildHover(int nProvinceID) {
/*  501 */             if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  502 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  503 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  505 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  506 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  507 */               nElements.add(new MenuElement_HoverElement(nData));
/*  508 */               nData.clear();
/*      */               
/*  510 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  511 */               nElements.add(new MenuElement_HoverElement(nData));
/*  512 */               nData.clear();
/*      */               
/*  514 */               for (int i = 0; i < (Game.getProvince(Game.iHoveredProvinceID)).iCoresSize; i++) {
/*  515 */                 nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCore(i), 0, CFG.PADDING));
/*  516 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCore(i)).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT));
/*  517 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  518 */                 nData.clear();
/*      */               } 
/*      */               
/*  521 */               return new MenuElement_Hover(nElements);
/*      */             } 
/*      */             
/*  524 */             return null;
/*      */           }
/*      */         };
/*      */     }
/*      */     else {
/*      */       
/*  530 */       (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */         {
/*      */           public void drawDetails(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public MenuElement_Hover buildHover(int nProvinceID) {
/*  543 */             if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  544 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  545 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  547 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  548 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  549 */               nElements.add(new MenuElement_HoverElement(nData));
/*  550 */               nData.clear();
/*      */               
/*  552 */               return new MenuElement_Hover(nElements);
/*      */             } 
/*      */             
/*  555 */             return null;
/*      */           }
/*      */         };
/*      */     } 
/*      */ 
/*      */     
/*  561 */     (Game.getProvince(i)).drawDetails.sText = "" + CFG.getPrecision2((Game.getProvince(i)).iCoresSize, 1);
/*  562 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_ScenarioReligion() {
/*  568 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  569 */       updateDrawProvinceDetails_ScenarioReligion(i);
/*      */     }
/*      */     
/*  572 */     setDetailsImageID(Images.religion);
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_ScenarioReligion(int i) {
/*  576 */     if (ScenarioDiplomacy.goBackTo == View.IN_GAME) {
/*  577 */       if (!Game.getProvince(i).getSeaProvince() && Game.getProvince(i).getReligion() != Game.getCiv(Game.getProvince(i).getCivID()).getReligionID()) {
/*  578 */         (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */           {
/*      */             public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/*  581 */               ProvinceDrawDetails.defaultDrawDetails_Image(oSB, nProvinceID);
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*      */             public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */             
/*      */             public MenuElement_Hover buildHover(int nProvinceID) {
/*  591 */               if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  592 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  593 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/*  595 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  596 */                 nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  597 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  598 */                 nData.clear();
/*      */                 
/*  600 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/*  601 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  602 */                 nData.clear();
/*      */                 
/*  604 */                 nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(Game.getProvince(Game.iHoveredProvinceID).getReligion())).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT));
/*  605 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  606 */                 nData.clear();
/*      */                 
/*  608 */                 return new MenuElement_Hover(nElements);
/*      */               } 
/*      */               
/*  611 */               return null;
/*      */             }
/*      */           };
/*      */       }
/*      */       else {
/*      */         
/*  617 */         (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */           {
/*      */             public void drawDetails(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public MenuElement_Hover buildHover(int nProvinceID) {
/*  630 */               if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  631 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  632 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/*  634 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  635 */                 nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  636 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  637 */                 nData.clear();
/*      */                 
/*  639 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/*  640 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  641 */                 nData.clear();
/*      */                 
/*  643 */                 nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(Game.getProvince(Game.iHoveredProvinceID).getReligion())).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT));
/*  644 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  645 */                 nData.clear();
/*      */                 
/*  647 */                 return new MenuElement_Hover(nElements);
/*      */               } 
/*      */               
/*  650 */               return null;
/*      */             }
/*      */           };
/*      */       } 
/*      */ 
/*      */       
/*  656 */       (Game.getProvince(i)).drawDetails.sText = "" + (Game.religionManager.getReligion(Game.getProvince(i).getReligion())).Name;
/*      */       
/*  658 */       defaultUpdateDrawDetails_Text(i);
/*      */     } else {
/*      */       
/*  661 */       if (!Game.getProvince(i).getSeaProvince() && ((Integer)Game.mapScenarios.editorProvinceReligion.get(i)).intValue() >= 0 && ((Integer)Game.mapScenarios.editorProvinceReligion.get(i)).intValue() != Game.getCiv(Game.getProvince(i).getCivID()).getReligionID()) {
/*  662 */         (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */           {
/*      */             public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/*  665 */               ProvinceDrawDetails.defaultDrawDetails_Image(oSB, nProvinceID);
/*      */             }
/*      */ 
/*      */ 
/*      */             
/*      */             public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */             
/*      */             public MenuElement_Hover buildHover(int nProvinceID) {
/*  675 */               if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  676 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  677 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/*  679 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  680 */                 nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  681 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  682 */                 nData.clear();
/*      */                 
/*  684 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/*  685 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  686 */                 nData.clear();
/*      */                 
/*  688 */                 if (((Integer)Game.mapScenarios.editorProvinceReligion.get(Game.iHoveredProvinceID)).intValue() < 0) {
/*  689 */                   nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getReligionID())).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT));
/*      */                 } else {
/*      */                   
/*  692 */                   nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(((Integer)Game.mapScenarios.editorProvinceReligion.get(Game.iHoveredProvinceID)).intValue())).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT));
/*      */                 } 
/*      */                 
/*  695 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  696 */                 nData.clear();
/*      */                 
/*  698 */                 return new MenuElement_Hover(nElements);
/*      */               } 
/*      */               
/*  701 */               return null;
/*      */             }
/*      */           };
/*      */       }
/*      */       else {
/*      */         
/*  707 */         (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */           {
/*      */             public void drawDetails(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*      */             public MenuElement_Hover buildHover(int nProvinceID) {
/*  720 */               if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  721 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  722 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */                 
/*  724 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  725 */                 nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  726 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  727 */                 nData.clear();
/*      */                 
/*  729 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/*  730 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  731 */                 nData.clear();
/*      */                 
/*  733 */                 if (((Integer)Game.mapScenarios.editorProvinceReligion.get(Game.iHoveredProvinceID)).intValue() < 0) {
/*  734 */                   nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(Game.getCiv(Game.getProvince(Game.iHoveredProvinceID).getCivID()).getReligionID())).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT));
/*      */                 } else {
/*      */                   
/*  737 */                   nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(((Integer)Game.mapScenarios.editorProvinceReligion.get(Game.iHoveredProvinceID)).intValue())).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT));
/*      */                 } 
/*  739 */                 nElements.add(new MenuElement_HoverElement(nData));
/*  740 */                 nData.clear();
/*      */                 
/*  742 */                 return new MenuElement_Hover(nElements);
/*      */               } 
/*      */               
/*  745 */               return null;
/*      */             }
/*      */           };
/*      */       } 
/*      */ 
/*      */       
/*  751 */       if (((Integer)Game.mapScenarios.editorProvinceReligion.get(i)).intValue() < 0) {
/*  752 */         (Game.getProvince(i)).drawDetails.sText = "" + (Game.religionManager.getReligion(Game.getProvince(i).getReligion())).Name;
/*      */       } else {
/*      */         
/*  755 */         (Game.getProvince(i)).drawDetails.sText = "" + (Game.religionManager.getReligion(((Integer)Game.mapScenarios.editorProvinceReligion.get(i)).intValue())).Name;
/*      */       } 
/*      */       
/*  758 */       defaultUpdateDrawDetails_Text(i);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_PeacePopulation() {
/*  763 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  764 */       updateDrawProvinceDetails_PeacePopulation(i);
/*      */     }
/*      */     
/*  767 */     setDetailsImageID(Images.population);
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_PeacePopulation(int i) {
/*  771 */     if ((Game.getCiv(Game.getProvince(i).getCivID())).warView_ParticipatesInWar && !(Game.getCiv(Game.getProvince(i).getCivID())).warView_IsAggressor) {
/*  772 */       (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */         {
/*      */           public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/*  775 */             ProvinceDrawDetails.defaultDrawDetails_Image(oSB, nProvinceID);
/*      */           }
/*      */ 
/*      */ 
/*      */           
/*      */           public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */           
/*      */           public MenuElement_Hover buildHover(int nProvinceID) {
/*  785 */             if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  786 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  787 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  789 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  790 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  791 */               nElements.add(new MenuElement_HoverElement(nData));
/*  792 */               nData.clear();
/*      */               
/*  794 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  795 */               nElements.add(new MenuElement_HoverElement(nData));
/*  796 */               nData.clear();
/*      */               
/*  798 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(Game.iHoveredProvinceID).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/*  799 */               nElements.add(new MenuElement_HoverElement(nData));
/*  800 */               nData.clear();
/*      */               
/*  802 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  803 */               nElements.add(new MenuElement_HoverElement(nData));
/*  804 */               nData.clear();
/*      */               
/*  806 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2((Game.getProvince(Game.iHoveredProvinceID)).fProvinceValue, 10), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  807 */               nElements.add(new MenuElement_HoverElement(nData));
/*  808 */               nData.clear();
/*      */               
/*  810 */               return new MenuElement_Hover(nElements);
/*      */             } 
/*      */             
/*  813 */             return null;
/*      */           }
/*      */         };
/*      */     }
/*      */     else {
/*      */       
/*  819 */       (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */         {
/*      */           public void drawDetails(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public MenuElement_Hover buildHover(int nProvinceID) {
/*  832 */             if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  833 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  834 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  836 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  837 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  838 */               nElements.add(new MenuElement_HoverElement(nData));
/*  839 */               nData.clear();
/*      */               
/*  841 */               return new MenuElement_Hover(nElements);
/*      */             } 
/*      */             
/*  844 */             return null;
/*      */           }
/*      */         };
/*      */     } 
/*      */ 
/*      */     
/*  850 */     (Game.getProvince(i)).drawDetails.sText = "" + CFG.getShortNumber(Game.getProvince(i).getPopulationTotal());
/*  851 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_PeaceEconomy() {
/*  855 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  856 */       updateDrawProvinceDetails_PeaceEconomy(i);
/*      */     }
/*      */     
/*  859 */     setDetailsImageID(Game_Calendar.IMG_ECONOMY);
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_PeaceEconomy(final int i) {
/*  863 */     if ((Game.getCiv(Game.getProvince(i).getCivID())).warView_ParticipatesInWar && !(Game.getCiv(Game.getProvince(i).getCivID())).warView_IsAggressor) {
/*  864 */       (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */         {
/*      */           public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/*  867 */             ProvinceDrawDetails.defaultDrawDetails_Image(oSB, nProvinceID);
/*      */           }
/*      */ 
/*      */ 
/*      */           
/*      */           public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */           
/*      */           public MenuElement_Hover buildHover(int nProvinceID) {
/*  877 */             if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  878 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  879 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  881 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  882 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  883 */               nElements.add(new MenuElement_HoverElement(nData));
/*  884 */               nData.clear();
/*      */               
/*  886 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  887 */               nElements.add(new MenuElement_HoverElement(nData));
/*  888 */               nData.clear();
/*      */               
/*  890 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(i).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  891 */               nElements.add(new MenuElement_HoverElement(nData));
/*  892 */               nData.clear();
/*      */               
/*  894 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  895 */               nElements.add(new MenuElement_HoverElement(nData));
/*  896 */               nData.clear();
/*      */               
/*  898 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2((Game.getProvince(Game.iHoveredProvinceID)).fProvinceValue, 10), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  899 */               nElements.add(new MenuElement_HoverElement(nData));
/*  900 */               nData.clear();
/*      */               
/*  902 */               return new MenuElement_Hover(nElements);
/*      */             } 
/*      */             
/*  905 */             return null;
/*      */           }
/*      */         };
/*      */     }
/*      */     else {
/*      */       
/*  911 */       (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */         {
/*      */           public void drawDetails(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public MenuElement_Hover buildHover(int nProvinceID) {
/*  924 */             if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  925 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  926 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  928 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  929 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  930 */               nElements.add(new MenuElement_HoverElement(nData));
/*  931 */               nData.clear();
/*      */               
/*  933 */               return new MenuElement_Hover(nElements);
/*      */             } 
/*      */             
/*  936 */             return null;
/*      */           }
/*      */         };
/*      */     } 
/*      */ 
/*      */     
/*  942 */     (Game.getProvince(i)).drawDetails.sText = "" + CFG.getPrecision2(Game.getProvince(i).getEconomyWithBonuses(), 10);
/*  943 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawDetailsReligion(SpriteBatch oSB, int nProvinceID) {
/*  949 */     int nPosX = ProvinceDrawArmy.getDetailsPosX_2(nProvinceID);
/*  950 */     int nPosY = ProvinceDrawArmy.getDetailsPosY(nProvinceID);
/*      */     
/*  952 */     ((Image)Game.religionManager.religionImages.get(Game.getProvince(nProvinceID).getReligion())).draw(oSB, nPosX - ((Image)Game.religionManager.religionImages.get(Game.getProvince(nProvinceID).getReligion())).getWidth() / 2, nPosY - ((Image)Game.religionManager.religionImages.get(Game.getProvince(nProvinceID).getReligion())).getHeight() / 2);
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_PeaceReligion() {
/*  957 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/*  958 */       updateDrawProvinceDetails_PeaceReligion(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_PeaceReligion(int i) {
/*  963 */     if ((Game.getCiv(Game.getProvince(i).getCivID())).warView_ParticipatesInWar) {
/*  964 */       (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */         {
/*      */           public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/*  967 */             ProvinceDrawDetails.drawDetailsReligion(oSB, nProvinceID);
/*      */           }
/*      */ 
/*      */ 
/*      */           
/*      */           public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */           
/*      */           public MenuElement_Hover buildHover(int nProvinceID) {
/*  977 */             if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/*  978 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  979 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/*  981 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/*  982 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/*  983 */               nElements.add(new MenuElement_HoverElement(nData));
/*  984 */               nData.clear();
/*      */               
/*  986 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  987 */               nElements.add(new MenuElement_HoverElement(nData));
/*  988 */               nData.clear();
/*      */               
/*  990 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": "));
/*  991 */               nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(Game.getProvince(Game.iHoveredProvinceID).getReligion())).Name, Colors.HOVER_GOLD));
/*  992 */               nData.add(new MenuElement_HoverElement_Type_Religion(Game.getProvince(Game.iHoveredProvinceID).getReligion(), CFG.PADDING, 0));
/*  993 */               nElements.add(new MenuElement_HoverElement(nData));
/*  994 */               nData.clear();
/*      */               
/*  996 */               nData.add(new MenuElement_HoverElement_Type_Line());
/*  997 */               nElements.add(new MenuElement_HoverElement(nData));
/*  998 */               nData.clear();
/*      */               
/* 1000 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2((Game.getProvince(Game.iHoveredProvinceID)).fProvinceValue, 10), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1001 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1002 */               nData.clear();
/*      */               
/* 1004 */               return new MenuElement_Hover(nElements);
/*      */             } 
/*      */             
/* 1007 */             return null;
/*      */           }
/*      */         };
/*      */     }
/*      */     else {
/*      */       
/* 1013 */       (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */         {
/*      */           public void drawDetails(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public MenuElement_Hover buildHover(int nProvinceID) {
/* 1026 */             if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/* 1027 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1028 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1030 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1031 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 1032 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1033 */               nData.clear();
/*      */               
/* 1035 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 1036 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1037 */               nData.clear();
/*      */               
/* 1039 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Religion") + ": "));
/* 1040 */               nData.add(new MenuElement_HoverElement_Type_Text((Game.religionManager.getReligion(Game.getProvince(Game.iHoveredProvinceID).getReligion())).Name, Colors.HOVER_GOLD));
/* 1041 */               nData.add(new MenuElement_HoverElement_Type_Religion(Game.getProvince(Game.iHoveredProvinceID).getReligion(), CFG.PADDING, 0));
/* 1042 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1043 */               nData.clear();
/*      */               
/* 1045 */               return new MenuElement_Hover(nElements);
/*      */             } 
/*      */             
/* 1048 */             return null;
/*      */           }
/*      */         };
/*      */     } 
/*      */ 
/*      */     
/* 1054 */     (Game.getProvince(i)).drawDetails.sText = "";
/* 1055 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawDetailsGoods(SpriteBatch oSB, int nProvinceID) {
/* 1061 */     int nPosX = ProvinceDrawArmy.getDetailsPosX_2(nProvinceID);
/* 1062 */     int nPosY = ProvinceDrawArmy.getDetailsPosY(nProvinceID);
/*      */ 
/*      */     
/* 1065 */     if (InGame_RightGoods.iActiveResID >= 0) {
/* 1066 */       int resID = InGame_RightGoods.iActiveResID;
/*      */       
/* 1068 */       if (Game.getProvince(nProvinceID).getResourceID() == resID) {
/* 1069 */         ((Image)ResourcesManager.resourceImages.get(Game.getProvince(nProvinceID).getResourceID())).draw(oSB, nPosX - ((Image)ResourcesManager.resourceImages.get(Game.getProvince(nProvinceID).getResourceID())).getWidth() / 2, nPosY - ((Image)ResourcesManager.resourceImages.get(Game.getProvince(nProvinceID).getResourceID())).getHeight() / 2);
/*      */       
/*      */       }
/*      */     }
/* 1073 */     else if (Game.getProvince(nProvinceID).getResourceID() >= 0) {
/* 1074 */       ((Image)ResourcesManager.resourceImages.get(Game.getProvince(nProvinceID).getResourceID())).draw(oSB, nPosX - ((Image)ResourcesManager.resourceImages.get(Game.getProvince(nProvinceID).getResourceID())).getWidth() / 2, nPosY - ((Image)ResourcesManager.resourceImages.get(Game.getProvince(nProvinceID).getResourceID())).getHeight() / 2);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Goods() {
/* 1080 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1081 */       updateDrawProvinceDetails_Goods(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Goods(int i) {
/* 1086 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/* 1089 */           ProvinceDrawDetails.drawDetailsGoods(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {
/* 1094 */           ProvinceDrawDetails.drawDetailsGoods(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/* 1099 */           if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/* 1100 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1101 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1103 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1104 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 1105 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1106 */             nData.clear();
/*      */             
/* 1108 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 1109 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1110 */             nData.clear();
/*      */             
/* 1112 */             if (Game.getProvince(Game.iHoveredProvinceID).getResourceID() >= 0) {
/* 1113 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Resource") + ": "));
/* 1114 */               nData.add(new MenuElement_HoverElement_Type_Text(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.iHoveredProvinceID).getResourceID())).Name, Colors.HOVER_GOLD));
/* 1115 */               nData.add(new MenuElement_HoverElement_Type_Resource(Game.getProvince(Game.iHoveredProvinceID).getResourceID(), CFG.PADDING, 0));
/* 1116 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1117 */               nData.clear();
/*      */             } else {
/*      */               
/* 1120 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Resource") + ": "));
/* 1121 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("None"), Colors.HOVER_GOLD));
/* 1122 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.resourceNone, CFG.PADDING, 0));
/* 1123 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1124 */               nData.clear();
/*      */             } 
/*      */             
/* 1127 */             return new MenuElement_Hover(nElements);
/*      */           } 
/*      */           
/* 1130 */           return null;
/*      */         }
/*      */       };
/*      */ 
/*      */     
/* 1135 */     (Game.getProvince(i)).drawDetails.sText = "";
/* 1136 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Goods_InvestInEconomy() {
/* 1142 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1143 */       updateDrawProvinceDetails_Goods_InvestInEconomy(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Goods_InvestInEconomy(int i) {
/* 1148 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID)
/*      */         {
/* 1157 */           ProvinceDrawDetails.drawDetailsGoods(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {
/* 1168 */           ProvinceDrawDetails.drawDetailsGoods(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/*      */           try {
/* 1174 */             if (Game.iHoveredProvinceID >= 0) {
/* 1175 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1176 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1178 */               if (Game.getProvince(Game.iHoveredProvinceID).getCivID() == Game.player.iCivID) {
/* 1179 */                 if ((Game.getCiv(Game.player.iCivID)).fGold >= Game.getInvestCost(Game.iHoveredProvinceID) && (Game.getCiv(Game.player.iCivID)).fLegacy >= Game.getInvestCost_Legacy(Game.iHoveredProvinceID)) {
/* 1180 */                   nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToInvestInEconomy"), Colors.HOVER_GOLD));
/* 1181 */                   nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 1182 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1183 */                   nData.clear();
/*      */                 } 
/*      */                 
/* 1186 */                 if ((Game.getCiv(Game.player.iCivID)).fGold < Game.getInvestCost(Game.iHoveredProvinceID)) {
/* 1187 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientGold") + ": ", Colors.HOVER_NEGATIVE));
/* 1188 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getInvestCost(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD));
/* 1189 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 1190 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1191 */                   nData.clear();
/*      */                 } 
/*      */                 
/* 1194 */                 if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(Game.iHoveredProvinceID)) {
/* 1195 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InsufficientLegacy") + ": ", Colors.HOVER_NEGATIVE));
/* 1196 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getInvestCost_Legacy(Game.iHoveredProvinceID), 100), Colors.COLOR_TEXT_GOLD));
/* 1197 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 1198 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1199 */                   nData.clear();
/*      */                 } 
/*      */                 
/* 1202 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1203 */                 nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 1204 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1205 */                 nData.clear();
/*      */                 
/* 1207 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Economy") + ": "));
/* 1208 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(Game.iHoveredProvinceID).getEconomyWithBonuses(), 100), Colors.HOVER_GOLD));
/* 1209 */                 nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 1210 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1211 */                 nData.clear();
/*      */                 
/* 1213 */                 if (Game.canInvestInEconomy(Game.iHoveredProvinceID)) {
/* 1214 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumEconomy") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1215 */                   nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getMaxEconomy(Game.iHoveredProvinceID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 1216 */                   nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 1217 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1218 */                   nData.clear();
/*      */                 } 
/*      */                 
/* 1221 */                 if (Game.getProvince(Game.iHoveredProvinceID).getResourceID() >= 0) {
/* 1222 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Resource") + ": "));
/* 1223 */                   nData.add(new MenuElement_HoverElement_Type_Text(ResourcesManager.getResourceName(Game.getProvince(Game.iHoveredProvinceID).getResourceID()), Colors.HOVER_GOLD));
/* 1224 */                   nData.add(new MenuElement_HoverElement_Type_Resource(Game.getProvince(Game.iHoveredProvinceID).getResourceID(), CFG.PADDING, 0));
/* 1225 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1226 */                   nData.clear();
/*      */                 } 
/*      */                 
/* 1229 */                 if ((Game.getProvince(Game.iHoveredProvinceID)).iProvinceInvestSize > 1) {
/* 1230 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1231 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1232 */                   nData.clear();
/*      */                   
/* 1234 */                   int tDays = 0;
/*      */                   
/* 1236 */                   for (int i = 0; i < (Game.getProvince(Game.iHoveredProvinceID)).iProvinceInvestSize; i++) {
/* 1237 */                     tDays += ((ProvinceInvest)(Game.getProvince(Game.iHoveredProvinceID)).provinceInvestDaysLeft.get(i)).daysLeft;
/*      */                   }
/*      */                   
/* 1240 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InQueue") + ": ", CFG.FONT_REGULAR_SMALL));
/* 1241 */                   nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game.getProvince(Game.iHoveredProvinceID)).iProvinceInvestSize - 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*      */                   
/* 1243 */                   nData.add(new MenuElement_HoverElement_Type_Text(" [" + Game.lang.get("DaysX", tDays) + "]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 1244 */                   nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 1245 */                   nElements.add(new MenuElement_HoverElement(nData));
/* 1246 */                   nData.clear();
/*      */                 } 
/*      */                 
/* 1249 */                 if (CFG.isDesktop()) {
/* 1250 */                   nData.add(new MenuElement_HoverElement_Type_Line());
/* 1251 */                   nElements.add(new MenuElement_HoverElement(nData, false));
/* 1252 */                   nData.clear();
/*      */                   
/* 1254 */                   nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ShiftClickToInvestXTimes", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 1255 */                   nElements.add(new MenuElement_HoverElement(nData, false));
/* 1256 */                   nData.clear();
/*      */                 } 
/*      */                 
/* 1259 */                 Game.setCursorEconomy();
/*      */               } else {
/*      */                 
/* 1262 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1263 */                 nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 1264 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1265 */                 nData.clear();
/*      */                 
/* 1267 */                 Game.setCursorX();
/*      */               } 
/*      */               
/* 1270 */               return new MenuElement_Hover(nElements);
/*      */             } 
/*      */             
/* 1273 */             Game.setCursorX();
/*      */           }
/* 1275 */           catch (Exception exception) {}
/*      */ 
/*      */ 
/*      */           
/* 1279 */           return null;
/*      */         }
/*      */       };
/*      */     
/* 1283 */     (Game.getProvince(i)).drawDetails.sText = "";
/* 1284 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_PeaceGoods() {
/* 1290 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1291 */       updateDrawProvinceDetails_PeaceGoods(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_PeaceGoods(int i) {
/* 1296 */     if ((Game.getCiv(Game.getProvince(i).getCivID())).warView_ParticipatesInWar) {
/* 1297 */       (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */         {
/*      */           public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/* 1300 */             ProvinceDrawDetails.drawDetailsGoods(oSB, nProvinceID);
/*      */           }
/*      */ 
/*      */ 
/*      */           
/*      */           public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */           
/*      */           public MenuElement_Hover buildHover(int nProvinceID) {
/* 1310 */             if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/* 1311 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1312 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1314 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1315 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 1316 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1317 */               nData.clear();
/*      */               
/* 1319 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 1320 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1321 */               nData.clear();
/*      */               
/* 1323 */               if (Game.getProvince(Game.iHoveredProvinceID).getResourceID() >= 0) {
/* 1324 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Resource") + ": "));
/* 1325 */                 nData.add(new MenuElement_HoverElement_Type_Text(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.iHoveredProvinceID).getResourceID())).Name, Colors.HOVER_GOLD));
/* 1326 */                 nData.add(new MenuElement_HoverElement_Type_Resource(Game.getProvince(Game.iHoveredProvinceID).getResourceID(), CFG.PADDING, 0));
/* 1327 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1328 */                 nData.clear();
/*      */               } else {
/*      */                 
/* 1331 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Resource") + ": "));
/* 1332 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("None"), Colors.HOVER_GOLD));
/* 1333 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.resourceNone, CFG.PADDING, 0));
/* 1334 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1335 */                 nData.clear();
/*      */               } 
/*      */               
/* 1338 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 1339 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1340 */               nData.clear();
/*      */               
/* 1342 */               nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2((Game.getProvince(Game.iHoveredProvinceID)).fProvinceValue, 10), Images.victoryPoints, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1343 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1344 */               nData.clear();
/*      */               
/* 1346 */               return new MenuElement_Hover(nElements);
/*      */             } 
/*      */             
/* 1349 */             return null;
/*      */           }
/*      */         };
/*      */     }
/*      */     else {
/*      */       
/* 1355 */       (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */         {
/*      */           public void drawDetails(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*      */           public MenuElement_Hover buildHover(int nProvinceID) {
/* 1368 */             if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/* 1369 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1370 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1372 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1373 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID(), CFG.PADDING, 0));
/* 1374 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1375 */               nData.clear();
/*      */               
/* 1377 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 1378 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1379 */               nData.clear();
/*      */               
/* 1381 */               if (Game.getProvince(Game.iHoveredProvinceID).getResourceID() >= 0) {
/* 1382 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Resource") + ": "));
/* 1383 */                 nData.add(new MenuElement_HoverElement_Type_Text(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.iHoveredProvinceID).getResourceID())).Name, Colors.HOVER_GOLD));
/* 1384 */                 nData.add(new MenuElement_HoverElement_Type_Resource(Game.getProvince(Game.iHoveredProvinceID).getResourceID(), CFG.PADDING, 0));
/* 1385 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1386 */                 nData.clear();
/*      */               } else {
/*      */                 
/* 1389 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Resource") + ": "));
/* 1390 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("None"), Colors.HOVER_GOLD));
/* 1391 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.resourceNone, CFG.PADDING, 0));
/* 1392 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1393 */                 nData.clear();
/*      */               } 
/*      */               
/* 1396 */               return new MenuElement_Hover(nElements);
/*      */             } 
/*      */             
/* 1399 */             return null;
/*      */           }
/*      */         };
/*      */     } 
/*      */ 
/*      */     
/* 1405 */     (Game.getProvince(i)).drawDetails.sText = "";
/* 1406 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void drawDetailsWonders(SpriteBatch oSB, int nProvinceID) {
/*      */     try {
/* 1413 */       int nPosX = ProvinceDrawArmy.getDetailsPosX_2(nProvinceID);
/* 1414 */       int nPosY = ProvinceDrawArmy.getDetailsPosY(nProvinceID);
/*      */       
/* 1416 */       if ((Game.getProvince(nProvinceID)).wonderID >= 0) {
/* 1417 */         oSB.setShader(Renderer.shaderAlpha);
/*      */         
/* 1419 */         ((Image)WondersManager.wonderImages.get(((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(nProvinceID)).wonderID)).ImageID)).getTexture().bind(1);
/* 1420 */         Gdx.gl.glActiveTexture(33984);
/*      */         
/* 1422 */         ImageManager.getImage(Images.unitsFrameMapMask).draw(oSB, nPosX - 
/* 1423 */             ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2, nPosY - 
/* 1424 */             ImageManager.getImage(Images.unitsFrameMap).getHeight() / 2);
/*      */         
/* 1426 */         oSB.flush();
/* 1427 */         oSB.setShader(Renderer.shaderDefault);
/*      */         
/* 1429 */         ImageManager.getImage(Images.unitsFrameMap).draw(oSB, nPosX - 
/* 1430 */             ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2, nPosY - 
/* 1431 */             ImageManager.getImage(Images.unitsFrameMap).getHeight() / 2);
/*      */ 
/*      */         
/* 1434 */         if ((Game.getProvince(nProvinceID)).wonderConstruction != null) {
/* 1435 */           int tCenterX = (ImageManager.getImage(Images.progressBarFrame).getWidth() - ImageManager.getImage(Images.progressBarFrameMask).getWidth()) / 2;
/* 1436 */           int tCenterY = (ImageManager.getImage(Images.progressBarFrame).getHeight() - ImageManager.getImage(Images.progressBarFrameMask).getHeight()) / 2;
/*      */           
/* 1438 */           oSB.setColor(new Color(ProvinceDraw.progressBarBG));
/* 1439 */           ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, tCenterX + nPosX - 
/* 1440 */               ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2, tCenterY + nPosY - 
/* 1441 */               ImageManager.getImage(Images.unitsFrameMap).getHeight() / 2 + ImageManager.getImage(Images.unitsFrameMap).getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight());
/*      */           
/* 1443 */           oSB.setColor(ProvinceDraw.progressBar);
/* 1444 */           ImageManager.getImage(Images.progressBarFrameMask).draw(oSB, tCenterX + nPosX - 
/* 1445 */               ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2, tCenterY + nPosY - 
/* 1446 */               ImageManager.getImage(Images.unitsFrameMap).getHeight() / 2 + ImageManager.getImage(Images.unitsFrameMap).getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight(), 
/* 1447 */               (int)(ImageManager.getImage(Images.progressBarFrameMask).getWidth() * (1.0F - (Game.getProvince(nProvinceID)).wonderConstruction.daysLeft / (Game.getProvince(nProvinceID)).wonderConstruction.investTime)), 
/* 1448 */               ImageManager.getImage(Images.progressBarFrameMask).getHeight());
/*      */           
/* 1450 */           oSB.setColor(Color.WHITE);
/*      */           
/* 1452 */           ImageManager.getImage(Images.progressBarFrame).draw(oSB, nPosX - 
/* 1453 */               ImageManager.getImage(Images.unitsFrameMap).getWidth() / 2, nPosY - 
/* 1454 */               ImageManager.getImage(Images.unitsFrameMap).getHeight() / 2 + ImageManager.getImage(Images.unitsFrameMap).getHeight() - ImageManager.getImage(Images.progressBarFrame).getHeight());
/*      */         } 
/*      */       } 
/* 1457 */     } catch (Exception ex) {
/* 1458 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void drawDetailsDiseases(SpriteBatch oSB, int nProvinceID) {
/*      */     try {
/* 1464 */       int nPosX = ProvinceDrawArmy.getDetailsPosX_2(nProvinceID);
/* 1465 */       int nPosY = ProvinceDrawArmy.getDetailsPosY(nProvinceID);
/*      */       
/* 1467 */       if ((Game.getProvince(nProvinceID)).provincePlague != null)
/*      */       {
/* 1469 */         ((Image)PlagueManager.plagueImagesBig.get(((Plague)PlagueManager.activePlagues.get((Game.getProvince(nProvinceID)).provincePlague.id)).iImageID)).draw(oSB, nPosX - ((Image)PlagueManager.plagueImagesBig
/* 1470 */             .get(((Plague)PlagueManager.activePlagues.get((Game.getProvince(nProvinceID)).provincePlague.id)).iImageID)).getWidth() / 2, nPosY - ((Image)PlagueManager.plagueImagesBig
/* 1471 */             .get(((Plague)PlagueManager.activePlagues.get((Game.getProvince(nProvinceID)).provincePlague.id)).iImageID)).getHeight() / 2);
/*      */       }
/* 1473 */     } catch (Exception ex) {
/* 1474 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Wonders() {
/* 1479 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1480 */       updateDrawProvinceDetails_Wonders(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Wonders(int i) {
/* 1485 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/* 1488 */           ProvinceDrawDetails.drawDetailsWonders(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {
/* 1493 */           ProvinceDrawDetails.drawDetailsWonders(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/* 1498 */           if ((Game.getProvince(Game.iHoveredProvinceID)).wonderID >= 0) {
/* 1499 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1500 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1502 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 1503 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1504 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1505 */             nData.clear();
/*      */             
/* 1507 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 1508 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1509 */             nData.clear();
/*      */             
/* 1511 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Wonder") + ": "));
/* 1512 */             nData.add(new MenuElement_HoverElement_Type_Text(((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(Game.iHoveredProvinceID)).wonderID)).Name, Colors.COLOR_TEXT_GOLD));
/* 1513 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1514 */             nData.clear();
/*      */             
/* 1516 */             return new MenuElement_Hover(nElements);
/*      */           } 
/*      */           
/* 1519 */           return null;
/*      */         }
/*      */       };
/*      */ 
/*      */     
/* 1524 */     (Game.getProvince(i)).drawDetails.sText = "";
/* 1525 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Diseases() {
/* 1531 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1532 */       updateDrawProvinceDetails_Diseases(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Diseases(int i) {
/* 1537 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/* 1540 */           ProvinceDrawDetails.drawDetailsDiseases(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {
/* 1545 */           ProvinceDrawDetails.drawDetailsDiseases(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/*      */           try {
/* 1551 */             if ((Game.getProvince(Game.iHoveredProvinceID)).provincePlague != null) {
/* 1552 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1553 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */               
/* 1555 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 1556 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 1557 */               nElements.add(new MenuElement_HoverElement(nData));
/* 1558 */               nData.clear();
/*      */               
/* 1560 */               if ((Game.getProvince(Game.iHoveredProvinceID)).provincePlague != null) {
/* 1561 */                 nData.add(new MenuElement_HoverElement_Type_Line());
/* 1562 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1563 */                 nData.clear();
/*      */                 
/* 1565 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Disease") + ": "));
/* 1566 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + ((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.iHoveredProvinceID)).provincePlague.id)).sName, Colors.HOVER_GOLD));
/* 1567 */                 nData.add(new MenuElement_HoverElement_Type_Disease(((Plague)PlagueManager.activePlagues.get((Game.getProvince(Game.iHoveredProvinceID)).provincePlague.id)).iImageID, CFG.PADDING, 0));
/* 1568 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1569 */                 nData.clear();
/*      */                 
/* 1571 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Deaths") + ": "));
/* 1572 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getNumberWithSpaces("" + (Game.getProvince(Game.iHoveredProvinceID)).provincePlague.deaths), Colors.HOVER_GOLD));
/* 1573 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.skull, CFG.PADDING, 0));
/* 1574 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 1575 */                 nData.clear();
/*      */               } 
/*      */               
/* 1578 */               return new MenuElement_Hover(nElements);
/*      */             } 
/*      */             
/* 1581 */             return null;
/*      */           }
/* 1583 */           catch (Exception ex) {
/* 1584 */             CFG.exceptionStack(ex);
/*      */ 
/*      */             
/* 1587 */             return null;
/*      */           } 
/*      */         }
/*      */       };
/* 1591 */     (Game.getProvince(i)).drawDetails.sText = "";
/* 1592 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_SeaProvinces() {
/* 1598 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1599 */       updateDrawProvinceDetails_SeaProvinces(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_SeaProvinces(int i) {
/* 1604 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/* 1607 */           ProvinceDrawDetails.defaultDrawDetails(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {
/* 1612 */           ProvinceDrawDetails.defaultDrawDetails(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/* 1617 */           List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1618 */           List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */           
/* 1620 */           if (Game.getProvince(Game.iHoveredProvinceID).getProvinceName().length() > 0) {
/* 1621 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), CFG.FONT_BOLD_SMALL));
/* 1622 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/* 1624 */             nData.clear();
/* 1625 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 1626 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */           } 
/*      */           
/* 1629 */           if (Game.getProvince(Game.iHoveredProvinceID).getLevelOfPort() >= -1) {
/* 1630 */             nData.clear();
/* 1631 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LandProvince") + ": ", CFG.FONT_BOLD_SMALL));
/* 1632 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(Game.iHoveredProvinceID).getLevelOfPort(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/* 1633 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1634 */           } else if (Game.getProvince(Game.iHoveredProvinceID).getLevelOfPort() == -2) {
/* 1635 */             nData.clear();
/* 1636 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SeaProvince") + ": ", CFG.FONT_BOLD_SMALL));
/* 1637 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(Game.iHoveredProvinceID).getLevelOfPort(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/* 1638 */             nElements.add(new MenuElement_HoverElement(nData));
/* 1639 */           } else if (Game.getProvince(Game.iHoveredProvinceID).getLevelOfPort() == -3) {
/* 1640 */             nData.clear();
/* 1641 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ClosedSeaLake") + ": ", CFG.FONT_BOLD_SMALL));
/* 1642 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(Game.iHoveredProvinceID).getLevelOfPort(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/* 1643 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */           } 
/*      */           
/* 1646 */           return new MenuElement_Hover(nElements);
/*      */         }
/*      */       };
/*      */     
/* 1650 */     (Game.getProvince(i)).drawDetails.sText = "" + Game.getProvince(i).getLevelOfPort();
/* 1651 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Terrain() {
/* 1657 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1658 */       updateDrawProvinceDetails_Terrain(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Terrain(int i) {
/* 1663 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/* 1666 */           int nPosX = ProvinceDrawArmy.getDetailsPosX(nProvinceID);
/* 1667 */           int nPosY = ProvinceDrawArmy.getDetailsPosY(nProvinceID);
/*      */           
/* 1669 */           Renderer.clipView_Start(oSB, nPosX - ImageManager.getImage(Images.terrainSmall).getWidth() / 2, CFG.GAME_HEIGHT - nPosY - 
/* 1670 */               ImageManager.getImage(Images.terrainSmall).getHeight() / 2, 
/* 1671 */               ImageManager.getImage(Images.terrainSmall).getWidth(), -ImageManager.getImage(Images.terrainSmall).getHeight());
/*      */           
/* 1673 */           ((Image)((List<Image>)Game.terrainManager.terrainImages.get(Game.getProvince(nProvinceID).getTerrainID())).get(nProvinceID % ((List)Game.terrainManager.terrainImages.get(Game.getProvince(nProvinceID).getTerrainID())).size())).draw(oSB, nPosX - TerrainManager.terrainSmallWidth / 2, nPosY - TerrainManager.terrainSmallHeight / 2, TerrainManager.terrainSmallWidth, TerrainManager.terrainSmallHeight);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1679 */           Renderer.clipView_End(oSB);
/*      */           
/* 1681 */           ImageManager.getImage(Images.terrainSmall).draw(oSB, nPosX - ImageManager.getImage(Images.terrainSmall).getWidth() / 2, nPosY - ImageManager.getImage(Images.terrainSmall).getHeight() / 2);
/*      */         }
/*      */ 
/*      */ 
/*      */         
/*      */         public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/* 1691 */           List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1692 */           List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */           
/* 1694 */           if (Game.getProvince(Game.iHoveredProvinceID).getProvinceName().length() > 0) {
/* 1695 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), CFG.FONT_BOLD_SMALL));
/* 1696 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/* 1698 */             nData.clear();
/* 1699 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 1700 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */           } 
/*      */           
/* 1703 */           nData.clear();
/* 1704 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Terrain") + ": ", CFG.FONT_BOLD_SMALL));
/* 1705 */           nData.add(new MenuElement_HoverElement_Type_Text("" + ((Terrain)Game.terrainManager.terrains.get(Game.getProvince(Game.iHoveredProvinceID).getTerrainID())).Name, CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/* 1706 */           nElements.add(new MenuElement_HoverElement(nData));
/*      */           
/* 1708 */           return new MenuElement_Hover(nElements);
/*      */         }
/*      */       };
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Resource() {
/* 1716 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1717 */       updateDrawProvinceDetails_Resource(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Resource(int i) {
/* 1722 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/* 1725 */           if (Game.getProvince(nProvinceID).getResourceID() >= 0) {
/* 1726 */             int nPosX = ProvinceDrawArmy.getDetailsPosX_2(nProvinceID);
/* 1727 */             int nPosY = ProvinceDrawArmy.getDetailsPosY(nProvinceID);
/*      */             
/* 1729 */             ((Image)ResourcesManager.resourceImages.get(Game.getProvince(nProvinceID).getResourceID())).draw(oSB, nPosX - ((Image)ResourcesManager.resourceImages
/* 1730 */                 .get(Game.getProvince(nProvinceID).getResourceID())).getWidth() / 2, nPosY - ((Image)ResourcesManager.resourceImages
/* 1731 */                 .get(Game.getProvince(nProvinceID).getResourceID())).getHeight() / 2);
/*      */           } 
/*      */         }
/*      */ 
/*      */ 
/*      */         
/*      */         public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/* 1742 */           List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1743 */           List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */           
/* 1745 */           if (Game.getProvince(Game.iHoveredProvinceID).getProvinceName().length() > 0) {
/* 1746 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), CFG.FONT_BOLD_SMALL));
/* 1747 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/* 1749 */             nData.clear();
/* 1750 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 1751 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */           } 
/*      */           
/* 1754 */           nData.clear();
/* 1755 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Resource") + ": ", CFG.FONT_BOLD_SMALL));
/* 1756 */           nData.add(new MenuElement_HoverElement_Type_Text("" + ((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(Game.iHoveredProvinceID).getResourceID())).Name, CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/* 1757 */           nElements.add(new MenuElement_HoverElement(nData));
/*      */           
/* 1759 */           return new MenuElement_Hover(nElements);
/*      */         }
/*      */       };
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Continent() {
/* 1768 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1769 */       updateDrawProvinceDetails_Continent(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_Continent(int i) {
/* 1774 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/* 1787 */           List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1788 */           List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */           
/* 1790 */           if (Game.getProvince(Game.iHoveredProvinceID).getProvinceName().length() > 0) {
/* 1791 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), CFG.FONT_BOLD_SMALL));
/* 1792 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/* 1794 */             nData.clear();
/* 1795 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 1796 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */           } 
/*      */           
/* 1799 */           nData.clear();
/* 1800 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Continent") + ": ", CFG.FONT_BOLD_SMALL));
/* 1801 */           nData.add(new MenuElement_HoverElement_Type_Text("" + ((Continents.Continent)Game.continents.lContinents.get(Game.getProvince(Game.iHoveredProvinceID).getContinent())).sName, CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/* 1802 */           nElements.add(new MenuElement_HoverElement(nData));
/*      */           
/* 1804 */           return new MenuElement_Hover(nElements);
/*      */         }
/*      */       };
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_GeoRegion() {
/* 1812 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1813 */       updateDrawProvinceDetails_GeoRegion(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_GeoRegion(int i) {
/* 1818 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {}
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/* 1831 */           List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1832 */           List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */           
/* 1834 */           if (Game.getProvince(Game.iHoveredProvinceID).getProvinceName().length() > 0) {
/* 1835 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.iHoveredProvinceID).getProvinceName(), CFG.FONT_BOLD_SMALL));
/* 1836 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/* 1838 */             nData.clear();
/* 1839 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 1840 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */           } 
/*      */           
/* 1843 */           nData.clear();
/* 1844 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Region") + ": ", CFG.FONT_BOLD_SMALL));
/* 1845 */           nData.add(new MenuElement_HoverElement_Type_Text("" + ((GeographicalRegions.GeographicalRegion)Game.geographicalRegions.lGeographicalRegions.get(Game.getProvince(Game.iHoveredProvinceID).getGeoRegion())).sName, CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/* 1846 */           nElements.add(new MenuElement_HoverElement(nData));
/*      */           
/* 1848 */           return new MenuElement_Hover(nElements);
/*      */         }
/*      */       };
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static final void updateDrawProvinceDetails_OptimizationRegions() {
/* 1856 */     for (int i = 0; i < Game.getProvincesSize(); i++) {
/* 1857 */       updateDrawProvinceDetails_OptimizationRegions(i);
/*      */     }
/*      */   }
/*      */   
/*      */   public static final void updateDrawProvinceDetails_OptimizationRegions(int i) {
/* 1862 */     (Game.getProvince(i)).drawDetails = new ProvinceDrawArmy.ProvinceDrawDetailsINT()
/*      */       {
/*      */         public void drawDetails(SpriteBatch oSB, int nProvinceID) {
/* 1865 */           ProvinceDrawDetails.defaultDrawDetails(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public void drawDetailsSea(SpriteBatch oSB, int nProvinceID) {
/* 1870 */           ProvinceDrawDetails.defaultDrawDetails(oSB, nProvinceID);
/*      */         }
/*      */ 
/*      */         
/*      */         public MenuElement_Hover buildHover(int nProvinceID) {
/* 1875 */           if (!Game.getProvince(Game.iHoveredProvinceID).getSeaProvince()) {
/* 1876 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1877 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */             
/* 1879 */             if (Game.getProvince(Game.iHoveredProvinceID).getProvinceName().length() > 0) {
/* 1880 */               nData.add(new MenuElement_HoverElement_Type_FlagTitle(Game.getProvince(Game.iHoveredProvinceID).getCivID()));
/* 1881 */               nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getProvince(Game.iHoveredProvinceID).getProvinceName()));
/* 1882 */               nElements.add(new MenuElement_HoverElement(nData));
/*      */               
/* 1884 */               nData.clear();
/* 1885 */               nData.add(new MenuElement_HoverElement_Type_Line());
/* 1886 */               nElements.add(new MenuElement_HoverElement(nData));
/*      */             } 
/*      */             
/* 1889 */             nData.clear();
/* 1890 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Region") + ": ", CFG.FONT_BOLD_SMALL));
/* 1891 */             nData.add(new MenuElement_HoverElement_Type_Text("" + Game.regions.getRegionID(Game.iHoveredProvinceID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_IMPORTANT));
/* 1892 */             nElements.add(new MenuElement_HoverElement(nData));
/*      */             
/* 1894 */             return new MenuElement_Hover(nElements);
/*      */           } 
/*      */           
/* 1897 */           return null;
/*      */         }
/*      */       };
/*      */ 
/*      */     
/* 1902 */     (Game.getProvince(i)).drawDetails.sText = "" + Game.regions.getRegionID(i);
/* 1903 */     defaultUpdateDrawDetails_Text(i);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\province\ProvinceDrawDetails.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */