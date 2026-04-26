/*      */ package aoc.kingdoms.lukasz.menu_element.graph;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*      */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*      */ import aoc.kingdoms.lukasz.map.map.Continents;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Government;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Religion;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_Goods_LargestProducers;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightGovernment;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Right.InGame_RightReligion;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.g2d.BitmapFont;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ public class Graph_Vertical extends MenuElement {
/*   33 */   public static List<Integer> graphCivs = new ArrayList<>();
/*      */ 
/*      */ 
/*      */   
/*   37 */   private List<Graph_Vertical_Data> lValues = new ArrayList<>();
/*   38 */   private int iValuesSize = 0;
/*      */ 
/*      */   
/*   41 */   private int iValuesTotal = 0;
/*      */ 
/*      */   
/*   44 */   private int iDataWidth = 0;
/*      */   
/*      */   private Graph_Vertical_Info verticalInfo;
/*      */   
/*      */   private Graph_Vertical_Data_Type GRAPH_DATA_TYPE;
/*      */   
/*      */   public boolean splitBy100 = false;
/*      */   
/*      */   public boolean drawShort = false;
/*      */   
/*      */   private boolean statisticsMode = false;
/*      */   
/*      */   private String sTextX;
/*      */   
/*      */   private String sTextY;
/*      */   
/*      */   private int iWidthTextY;
/*      */   
/*      */   private int iMinPoint;
/*      */   
/*      */   private int iMaxPoint;
/*      */   
/*      */   private float fAvaragePoint;
/*      */   
/*      */   private int iAvaragePosY;
/*      */   
/*   70 */   private byte bDecimal = 0;
/*      */   
/*      */   private boolean lessThanTen = false;
/*   73 */   private String sTotal = "";
/*      */   
/*      */   private boolean moveable = false;
/*      */   
/*      */   private int iButtonsPosX;
/*      */   
/*      */   private int iButtonsPosY;
/*      */   
/*   81 */   private int iHoveredID = -1;
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean scrollModeY = false;
/*      */ 
/*      */   
/*   88 */   private int iScrollPosX = -1; private int iScrollPosX2 = -1;
/*      */   
/*   90 */   private float fScrollNewMenuPosY = 0.0F;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private DrawStatisticsData drawStatisticsData;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean allowStatisticsMode;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static interface DrawStatisticsData
/*      */   {
/*      */     void draw(SpriteBatch param1SpriteBatch, int param1Int1, int param1Int2, int param1Int3, int param1Int4);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     String getTotal();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     String getStatsLP(int param1Int);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     int getStatsLPCivFlagID(int param1Int);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void buildData() {
/*  694 */     if (this.lValues.size() == 0) {
/*      */       return;
/*      */     }
/*      */     
/*  698 */     List<String> nTexts = new ArrayList<>();
/*  699 */     List<Color> nColors = new ArrayList<>();
/*      */     
/*  701 */     if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.NUM_OF_PROVINCES_BY_CONTINENT) {
/*  702 */       int k; for (k = 0; k < this.iValuesSize; k++) {
/*  703 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData();
/*      */       }
/*      */       
/*  706 */       for (k = 1; k < Game.continents.iContinentsSize; k++) {
/*  707 */         nTexts.add(((Continents.Continent)Game.continents.lContinents.get(k)).sName);
/*  708 */         nColors.add(new Color(((Continents.Continent)Game.continents.lContinents.get(k)).iR / 255.0F, ((Continents.Continent)Game.continents.lContinents.get(k)).iG / 255.0F, ((Continents.Continent)Game.continents.lContinents.get(k)).iB / 255.0F, 1.0F));
/*      */       }
/*      */     
/*  711 */     } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_POPULATION) {
/*  712 */       int k; for (k = 0; k < this.iValuesSize; k++) {
/*  713 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData_Population();
/*      */       }
/*      */       
/*  716 */       for (k = 1; k < Game.continents.iContinentsSize; k++) {
/*  717 */         nTexts.add(((Continents.Continent)Game.continents.lContinents.get(k)).sName);
/*  718 */         nColors.add(new Color(((Continents.Continent)Game.continents.lContinents.get(k)).iR / 255.0F, ((Continents.Continent)Game.continents.lContinents.get(k)).iG / 255.0F, ((Continents.Continent)Game.continents.lContinents.get(k)).iB / 255.0F, 1.0F));
/*      */       }
/*      */     
/*  721 */     } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_LIST_PROVINCES) {
/*  722 */       for (int k = 0; k < this.iValuesSize; k++) {
/*  723 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData_CivsProvinces();
/*      */       }
/*      */       
/*  726 */       nTexts.add(Game.lang.get("Provinces"));
/*  727 */       nColors.add(Colors.HOVER_GOLD);
/*      */     }
/*  729 */     else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_LIST_POPULATION) {
/*  730 */       for (int k = 0; k < this.iValuesSize; k++) {
/*  731 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData_CivsPopulation();
/*      */       }
/*      */       
/*  734 */       nTexts.add(Game.lang.get("Population"));
/*  735 */       nColors.add(Colors.COLOR_POPULATION);
/*      */     }
/*  737 */     else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.GOVERNMENTS_CIVS) {
/*  738 */       for (int k = 0; k < this.iValuesSize; k++) {
/*  739 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData_GovernmentCivs();
/*      */       }
/*      */       
/*  742 */       nTexts.add(Game.lang.get("Population"));
/*  743 */       nColors.add(new Color((Game.ideologiesManager.getIdeology(InGame_Civ_Government.iGovID)).Color[0], (Game.ideologiesManager.getIdeology(InGame_Civ_Government.iGovID)).Color[1], (Game.ideologiesManager.getIdeology(InGame_Civ_Government.iGovID)).Color[2], 1.0F));
/*      */     }
/*  745 */     else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.GOVERNMENTS_CIVS_RIGHT) {
/*  746 */       for (int k = 0; k < this.iValuesSize; k++) {
/*  747 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData_GovernmentCivs();
/*      */       }
/*      */       
/*  750 */       nTexts.add(Game.lang.get("Population"));
/*  751 */       nColors.add(new Color((Game.ideologiesManager.getIdeology(InGame_RightGovernment.iGovID)).Color[0], (Game.ideologiesManager.getIdeology(InGame_RightGovernment.iGovID)).Color[1], (Game.ideologiesManager.getIdeology(InGame_RightGovernment.iGovID)).Color[2], 1.0F));
/*      */     }
/*  753 */     else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.RELIGION_CIVS) {
/*  754 */       for (int k = 0; k < this.iValuesSize; k++) {
/*  755 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData_ReligionCivs();
/*      */       }
/*      */       
/*  758 */       nTexts.add(Game.lang.get("Population"));
/*  759 */       nColors.add(new Color((Game.religionManager.getReligion(InGame_Civ_Religion.iReligionID)).Color[0], (Game.religionManager.getReligion(InGame_Civ_Religion.iReligionID)).Color[1], (Game.religionManager.getReligion(InGame_Civ_Religion.iReligionID)).Color[2], 1.0F));
/*      */     }
/*  761 */     else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.RELIGION_CIVS_RIGHT) {
/*  762 */       for (int k = 0; k < this.iValuesSize; k++) {
/*  763 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData_ReligionCivs_Right();
/*      */       }
/*      */       
/*  766 */       nTexts.add(Game.lang.get("Population"));
/*  767 */       nColors.add(new Color((Game.religionManager.getReligion(InGame_RightReligion.iReligionID)).Color[0], (Game.religionManager.getReligion(InGame_RightReligion.iReligionID)).Color[1], (Game.religionManager.getReligion(InGame_RightReligion.iReligionID)).Color[2], 1.0F));
/*      */     }
/*  769 */     else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_CONSTRUCTED_BUILDINGS) {
/*  770 */       int k; for (k = 0; k < this.iValuesSize; k++) {
/*  771 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData_ConstructedBuildings();
/*      */       }
/*      */       
/*  774 */       for (k = 1; k < Game.continents.iContinentsSize; k++) {
/*  775 */         nTexts.add(((Continents.Continent)Game.continents.lContinents.get(k)).sName);
/*  776 */         nColors.add(new Color(((Continents.Continent)Game.continents.lContinents.get(k)).iR / 255.0F, ((Continents.Continent)Game.continents.lContinents.get(k)).iG / 255.0F, ((Continents.Continent)Game.continents.lContinents.get(k)).iB / 255.0F, 1.0F));
/*      */       }
/*      */     
/*  779 */     } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_INFRASTRUCTURE) {
/*  780 */       int k; for (k = 0; k < this.iValuesSize; k++) {
/*  781 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData_Infrastructure();
/*      */       }
/*      */       
/*  784 */       for (k = 1; k < Game.continents.iContinentsSize; k++) {
/*  785 */         nTexts.add(((Continents.Continent)Game.continents.lContinents.get(k)).sName);
/*  786 */         nColors.add(new Color(((Continents.Continent)Game.continents.lContinents.get(k)).iR / 255.0F, ((Continents.Continent)Game.continents.lContinents.get(k)).iG / 255.0F, ((Continents.Continent)Game.continents.lContinents.get(k)).iB / 255.0F, 1.0F));
/*      */       }
/*      */     
/*  789 */     } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_ECONOMY) {
/*  790 */       int k; for (k = 0; k < this.iValuesSize; k++) {
/*  791 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData_Economy();
/*      */       }
/*      */       
/*  794 */       for (k = 1; k < Game.continents.iContinentsSize; k++) {
/*  795 */         nTexts.add(((Continents.Continent)Game.continents.lContinents.get(k)).sName);
/*  796 */         nColors.add(new Color(((Continents.Continent)Game.continents.lContinents.get(k)).iR / 255.0F, ((Continents.Continent)Game.continents.lContinents.get(k)).iG / 255.0F, ((Continents.Continent)Game.continents.lContinents.get(k)).iB / 255.0F, 1.0F));
/*      */       }
/*      */     
/*  799 */     } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_UNLOCKED_TECHS) {
/*  800 */       for (int k = 0; k < this.iValuesSize; k++) {
/*  801 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData_UnlockedTechnologies();
/*      */       }
/*      */       
/*  804 */       nTexts.add(Game.lang.get("UnlockedTechnologies"));
/*  805 */       nColors.add(Colors.HOVER_GOLD);
/*      */     }
/*  807 */     else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_PRESTIGE) {
/*  808 */       for (int k = 0; k < this.iValuesSize; k++) {
/*  809 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData_Prestige();
/*      */       }
/*      */       
/*  812 */       nTexts.add(Game.lang.get("Prestige"));
/*  813 */       nColors.add(Colors.TECH_BLUE2);
/*      */     }
/*  815 */     else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.RESOURCE_PRODUCTION) {
/*  816 */       for (int k = 0; k < this.iValuesSize; k++) {
/*  817 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData_ResourceProduction();
/*      */       }
/*      */       
/*  820 */       nTexts.add(Game.lang.get("Production"));
/*  821 */       nColors.add(Colors.TECH_BLUE2);
/*      */     }
/*  823 */     else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_REGIMENTS_LIMIT) {
/*  824 */       for (int k = 0; k < this.iValuesSize; k++) {
/*  825 */         ((Graph_Vertical_Data)this.lValues.get(k)).buildContinentData_RegimentsLimit();
/*      */       }
/*      */       
/*  828 */       nTexts.add(Game.lang.get("RegimentsLimit"));
/*  829 */       nColors.add(Colors.TECH_BLUE);
/*      */     } 
/*      */     
/*  832 */     this.verticalInfo = new Graph_Vertical_Info(nTexts, nColors, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2, true);
/*      */     
/*  834 */     List<Graph_Vertical_Data> tempData = new ArrayList<>();
/*      */     
/*  836 */     for (int i = 0; i < this.iValuesSize; i++) {
/*  837 */       tempData.add(this.lValues.get(i));
/*      */     }
/*  839 */     this.lValues.clear();
/*      */     
/*  841 */     while (tempData.size() > 0) {
/*  842 */       int tempMaxID = 0;
/*      */       
/*  844 */       for (int k = 1; k < tempData.size(); k++) {
/*  845 */         if (((Graph_Vertical_Data)tempData.get(k)).getValue() > ((Graph_Vertical_Data)tempData.get(tempMaxID)).getValue()) {
/*  846 */           tempMaxID = k;
/*      */         }
/*      */       } 
/*      */       
/*  850 */       this.lValues.add(tempData.get(tempMaxID));
/*  851 */       tempData.remove(tempMaxID);
/*      */     } 
/*      */     
/*      */     try {
/*  855 */       this.iMinPoint = this.iMaxPoint = ((Graph_Vertical_Data)this.lValues.get(0)).getValue();
/*  856 */     } catch (IndexOutOfBoundsException ex) {
/*  857 */       this.iMinPoint = 0;
/*      */     } 
/*  859 */     this.fAvaragePoint = 0.0F;
/*      */     
/*  861 */     long tempAvarage = 0L;
/*  862 */     int tempAvarageSize = 0;
/*      */     
/*  864 */     for (int j = 0; j < this.iValuesSize; j++) {
/*  865 */       if (this.iMaxPoint < ((Graph_Vertical_Data)this.lValues.get(j)).getValue()) {
/*  866 */         this.iMaxPoint = ((Graph_Vertical_Data)this.lValues.get(j)).getValue();
/*      */       }
/*      */       
/*  869 */       if (this.iMinPoint > ((Graph_Vertical_Data)this.lValues.get(j)).getValue()) {
/*  870 */         this.iMinPoint = ((Graph_Vertical_Data)this.lValues.get(j)).getValue();
/*      */       }
/*      */       
/*  873 */       if (((Graph_Vertical_Data)this.lValues.get(j)).getValue() > 0) {
/*  874 */         tempAvarageSize++;
/*  875 */         tempAvarage += ((Graph_Vertical_Data)this.lValues.get(j)).getValue();
/*      */       } 
/*      */     } 
/*      */     
/*  879 */     this.fAvaragePoint = (float)tempAvarage / tempAvarageSize;
/*      */     
/*  881 */     this.iAvaragePosY = (int)((getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2) - (getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2) * 100.0F * this.fAvaragePoint / (this.iMaxPoint - this.iMinPoint) / 100.0F);
/*  882 */     roundAverage();
/*      */     
/*  884 */     updateMoveable();
/*  885 */     updateInView();
/*      */     
/*  887 */     countValuesTotal();
/*      */   }
/*      */   
/*      */   public final void countValuesTotal() {
/*  891 */     this.iValuesTotal = 0;
/*      */     
/*  893 */     for (int i = 0; i < this.iValuesSize; i++) {
/*  894 */       this.iValuesTotal += ((Graph_Vertical_Data)this.lValues.get(i)).getValue();
/*      */     }
/*      */   }
/*      */   
/*      */   public final void buildValuesHeights() {
/*  899 */     for (int i = 0; i < this.iValuesSize; i++) {
/*  900 */       ((Graph_Vertical_Data)this.lValues.get(i)).buildHeights(getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2 - CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 2, this.iMaxPoint);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateHover(int nPosX, int nPosY, int menuPosX, int menuPosY) {
/*  908 */     if (!this.statisticsMode) {
/*  909 */       if (nPosX >= menuPosX + getPosX() && nPosX <= menuPosX + getPosX() + getWidth() && nPosY >= menuPosY + getPosY() && nPosY <= menuPosY + getPosY() + getHeight()) {
/*  910 */         for (int i = 0; i < this.iValuesSize; i++) {
/*  911 */           if (nPosX >= menuPosX + getPosX() + getWidth() - CFG.PADDING * (i + 1) - CFG.PADDING * i - this.iDataWidth * (i + 1) + this.iButtonsPosX && nPosX <= menuPosX + getPosX() + getWidth() - CFG.PADDING * (i + 1) - CFG.PADDING * i - this.iDataWidth * (i + 1) + this.iButtonsPosX + this.iDataWidth) {
/*  912 */             setHoveredID(i);
/*      */             
/*      */             return;
/*      */           } 
/*      */         } 
/*      */       }
/*  918 */       setHoveredID(-1);
/*      */     } else {
/*      */       
/*  921 */       if (nPosX >= menuPosX + getPosX() && nPosX <= menuPosX + getPosX() + getWidth() && nPosY >= menuPosY + getPosY() && nPosY <= menuPosY + getPosY() + getHeight()) {
/*  922 */         for (int i = 0; i < this.iValuesSize; i++) {
/*  923 */           if (nPosY >= menuPosY + getPosY() + this.iButtonsPosY + (int)(CFG.TEXT_HEIGHT * 0.7F + (CFG.PADDING * 2)) * i && nPosY <= menuPosY + getPosY() + this.iButtonsPosY + (int)(CFG.TEXT_HEIGHT * 0.7F + (CFG.PADDING * 2)) * i + (int)(CFG.TEXT_HEIGHT * 0.7F + (CFG.PADDING * 2))) {
/*  924 */             setHoveredID(i);
/*      */             
/*      */             return;
/*      */           } 
/*      */         } 
/*      */       }
/*  930 */       setHoveredID(-1);
/*      */     } 
/*      */   }
/*      */   
/*      */   private final void setHoveredID(int nHoveredID) {
/*  935 */     if (this.iHoveredID != nHoveredID) {
/*  936 */       this.iHoveredID = nHoveredID;
/*  937 */       buildElementHover();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void buildElementHover() {
/*  943 */     if (this.iHoveredID >= 0 && !this.statisticsMode) {
/*  944 */       if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.NUM_OF_PROVINCES_BY_CONTINENT) {
/*  945 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  946 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */         
/*  948 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getCivName()));
/*  949 */         nData.add(new MenuElement_HoverElement_Type_FlagTitle(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID(), CFG.PADDING, 0));
/*  950 */         nElements.add(new MenuElement_HoverElement(nData));
/*  951 */         nData.clear();
/*      */         
/*  953 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getNumOfProvinces()), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  954 */         nElements.add(new MenuElement_HoverElement(nData));
/*  955 */         nData.clear();
/*      */         
/*  957 */         this.menuElementHover = new MenuElement_Hover(nElements);
/*      */       }
/*  959 */       else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_POPULATION) {
/*  960 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  961 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */         
/*  963 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getCivName()));
/*  964 */         nData.add(new MenuElement_HoverElement_Type_FlagTitle(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID(), CFG.PADDING, 0));
/*  965 */         nElements.add(new MenuElement_HoverElement(nData));
/*  966 */         nData.clear();
/*      */         
/*  968 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  969 */         nElements.add(new MenuElement_HoverElement(nData));
/*  970 */         nData.clear();
/*      */         
/*  972 */         this.menuElementHover = new MenuElement_Hover(nElements);
/*      */       }
/*  974 */       else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_LIST_PROVINCES) {
/*  975 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  976 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */         
/*  978 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getCivName()));
/*  979 */         nData.add(new MenuElement_HoverElement_Type_FlagTitle(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID(), CFG.PADDING, 0));
/*  980 */         nElements.add(new MenuElement_HoverElement(nData));
/*  981 */         nData.clear();
/*      */         
/*  983 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Provinces") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getNumOfProvinces()), Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  984 */         nElements.add(new MenuElement_HoverElement(nData));
/*  985 */         nData.clear();
/*      */         
/*  987 */         this.menuElementHover = new MenuElement_Hover(nElements);
/*      */       }
/*  989 */       else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_LIST_POPULATION) {
/*  990 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  991 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */         
/*  993 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getCivName()));
/*  994 */         nData.add(new MenuElement_HoverElement_Type_FlagTitle(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID(), CFG.PADDING, 0));
/*  995 */         nElements.add(new MenuElement_HoverElement(nData));
/*  996 */         nData.clear();
/*      */         
/*  998 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/*  999 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1000 */         nData.clear();
/*      */         
/* 1002 */         this.menuElementHover = new MenuElement_Hover(nElements);
/*      */       }
/* 1004 */       else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.GOVERNMENTS_CIVS || this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.GOVERNMENTS_CIVS_RIGHT) {
/* 1005 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1006 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */         
/* 1008 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getCivName()));
/* 1009 */         nData.add(new MenuElement_HoverElement_Type_FlagTitle(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID(), CFG.PADDING, 0));
/* 1010 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1011 */         nData.clear();
/*      */         
/* 1013 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1014 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1015 */         nData.clear();
/*      */         
/* 1017 */         this.menuElementHover = new MenuElement_Hover(nElements);
/*      */       }
/* 1019 */       else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.RELIGION_CIVS || this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.RELIGION_CIVS_RIGHT) {
/* 1020 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1021 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */         
/* 1023 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getCivName()));
/* 1024 */         nData.add(new MenuElement_HoverElement_Type_FlagTitle(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID(), CFG.PADDING, 0));
/* 1025 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1026 */         nData.clear();
/*      */         
/* 1028 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1029 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1030 */         nData.clear();
/*      */         
/* 1032 */         this.menuElementHover = new MenuElement_Hover(nElements);
/*      */       }
/* 1034 */       else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_CONSTRUCTED_BUILDINGS) {
/* 1035 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1036 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */         
/* 1038 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getCivName()));
/* 1039 */         nData.add(new MenuElement_HoverElement_Type_FlagTitle(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID(), CFG.PADDING, 0));
/* 1040 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1041 */         nData.clear();
/*      */         
/* 1043 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ConstructedBuildings") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getConstructedBuildings()), Images.buildings, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1044 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1045 */         nData.clear();
/*      */         
/* 1047 */         this.menuElementHover = new MenuElement_Hover(nElements);
/*      */       }
/* 1049 */       else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_INFRASTRUCTURE) {
/* 1050 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1051 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */         
/* 1053 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getCivName()));
/* 1054 */         nData.add(new MenuElement_HoverElement_Type_FlagTitle(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID(), CFG.PADDING, 0));
/* 1055 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1056 */         nData.clear();
/*      */         
/* 1058 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Infrastructure") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getInfrastructure()), Images.infrastructure, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1059 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1060 */         nData.clear();
/*      */         
/* 1062 */         this.menuElementHover = new MenuElement_Hover(nElements);
/*      */       }
/* 1064 */       else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_UNLOCKED_TECHS) {
/* 1065 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1066 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */         
/* 1068 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getCivName()));
/* 1069 */         nData.add(new MenuElement_HoverElement_Type_FlagTitle(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID(), CFG.PADDING, 0));
/* 1070 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1071 */         nData.clear();
/*      */         
/* 1073 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("UnlockedTechnologies") + ": ", "" + Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getResearchedTechnologies(), Game_Calendar.IMG_TECHNOLOGY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1074 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1075 */         nData.clear();
/*      */         
/* 1077 */         this.menuElementHover = new MenuElement_Hover(nElements);
/*      */       }
/* 1079 */       else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_PRESTIGE) {
/* 1080 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1081 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */         
/* 1083 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getCivName()));
/* 1084 */         nData.add(new MenuElement_HoverElement_Type_FlagTitle(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID(), CFG.PADDING, 0));
/* 1085 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1086 */         nData.clear();
/*      */         
/* 1088 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Prestige") + ": ", "" + CFG.getNumberWithSpaces("" + (int)(Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID())).iCivRankScore), CivilizationRanking.getCivilizationRanking_IMG_STAR_CIVID(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()), CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1089 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1090 */         nData.clear();
/*      */         
/* 1092 */         this.menuElementHover = new MenuElement_Hover(nElements);
/*      */       }
/* 1094 */       else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.RESOURCE_PRODUCTION) {
/* 1095 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1096 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */         
/* 1098 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getCivName()));
/* 1099 */         nData.add(new MenuElement_HoverElement_Type_FlagTitle(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID(), CFG.PADDING, 0));
/* 1100 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1101 */         nData.clear();
/*      */         
/* 1103 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Production") + ": ", "" + CFG.getNumberWithSpaces("" + (int)ResourcesManager.getProducedGoods_ResourceCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID(), InGame_Goods_LargestProducers.RESOURCE_ID)), Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1104 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1105 */         nData.clear();
/*      */         
/* 1107 */         this.menuElementHover = new MenuElement_Hover(nElements);
/*      */       }
/* 1109 */       else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_REGIMENTS_LIMIT) {
/* 1110 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1111 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */         
/* 1113 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getCivName()));
/* 1114 */         nData.add(new MenuElement_HoverElement_Type_FlagTitle(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID(), CFG.PADDING, 0));
/* 1115 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1116 */         nData.clear();
/*      */         
/* 1118 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("RegimentsLimit") + ": ", "" + CFG.getNumberWithSpaces("" + (Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID())).iRegimentsLimit), Images.regimentsLimit, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1119 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1120 */         nData.clear();
/*      */         
/* 1122 */         this.menuElementHover = new MenuElement_Hover(nElements);
/*      */       }
/* 1124 */       else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_ECONOMY) {
/* 1125 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 1126 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */         
/* 1128 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getCivName()));
/* 1129 */         nData.add(new MenuElement_HoverElement_Type_FlagTitle(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID(), CFG.PADDING, 0));
/* 1130 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1131 */         nData.clear();
/*      */         
/* 1133 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", "" + CFG.getNumberWithSpaces("" + (int)Game.getCiv(((Graph_Vertical_Data)this.lValues.get(this.iHoveredID)).getCivID()).getEconomyTotal()), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 1134 */         nElements.add(new MenuElement_HoverElement(nData));
/* 1135 */         nData.clear();
/*      */         
/* 1137 */         this.menuElementHover = new MenuElement_Hover(nElements);
/*      */       } else {
/*      */         
/* 1140 */         this.menuElementHover = null;
/*      */       } 
/*      */     } else {
/*      */       
/* 1144 */       this.menuElementHover = null;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCheckboxState(boolean checkboxState) {
/* 1152 */     buildValuesHeights();
/* 1153 */     updateInView();
/*      */     
/* 1155 */     this.verticalInfo.updateMoveable(getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2);
/* 1156 */     updateMoveable();
/*      */   }
/*      */ 
/*      */   
/*      */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 1161 */     if (this.scrollModeY) {
/* 1162 */       if (this.statisticsMode) {
/* 1163 */         if (Math.abs(this.fScrollNewMenuPosY) > 1.0F) {
/* 1164 */           setCurrent(this.iButtonsPosY + (int)this.fScrollNewMenuPosY);
/* 1165 */           this.fScrollNewMenuPosY *= 0.97F;
/*      */         } else {
/* 1167 */           this.scrollModeY = false;
/*      */         }
/*      */       
/*      */       }
/* 1171 */       else if (Math.abs(this.fScrollNewMenuPosY) > 1.0F) {
/* 1172 */         setCurrent(this.iButtonsPosX + (int)this.fScrollNewMenuPosY);
/* 1173 */         this.fScrollNewMenuPosY *= 0.97F;
/*      */       } else {
/* 1175 */         this.scrollModeY = false;
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1183 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.9F));
/* 1184 */     ImageManager.getImage(Images.graphBG).draw2(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2);
/*      */     
/* 1186 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.3F));
/* 1187 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2, false, true);
/* 1188 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT.r, Colors.COLOR_GRADIENT.g, Colors.COLOR_GRADIENT.b, 0.3F));
/* 1189 */     Images.gradientXY.draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2, false, true);
/*      */ 
/*      */     
/* 1192 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.065F));
/* 1193 */     ImageManager.getImage(Images.noise).draw2(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + 1 + iTranslateY, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2);
/*      */     
/* 1195 */     ((BitmapFont)Renderer.fontMain.get(0)).getData().setScale(0.7F);
/*      */     
/* 1197 */     Renderer.drawTextRotated(oSB, this.sTextY, getPosX() + CFG.PADDING + iTranslateX, getPosY() + getHeight() / 2 + this.iWidthTextY / 2 + iTranslateY, Graph.TEXT_COLOR, 90.0F);
/*      */     
/* 1199 */     this.verticalInfo.draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() - CFG.PADDING - (int)(CFG.TEXT_HEIGHT * 0.7F) + iTranslateY, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2);
/*      */     
/* 1201 */     ((BitmapFont)Renderer.fontMain.get(0)).getData().setScale(1.0F);
/*      */ 
/*      */     
/* 1204 */     if (this.statisticsMode) {
/* 1205 */       drawStatisticsBegan(oSB, 1 + iTranslateX, iTranslateY, isActive, scrollableY);
/*      */     } else {
/*      */       
/* 1208 */       Images.pix.draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + 1 + iTranslateX, getPosY() + (getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 - CFG.CIV_FLAG_HEIGHT - CFG.PADDING * 2) / 2 + CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 2 + 1 + iTranslateY, CFG.PADDING - 1);
/*      */ 
/*      */       
/* 1211 */       oSB.setColor(Graph.GRAPH_LINES_DESC);
/* 1212 */       ImageManager.getImage(Images.line_33).draw2(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 2 + 1 + iTranslateY, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2);
/* 1213 */       ImageManager.getImage(Images.line_33).draw2(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + this.iAvaragePosY + iTranslateY, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2, 1, 0, -this.iButtonsPosX);
/*      */       
/* 1215 */       Renderer.clipView_Start(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + 1 + iTranslateX, CFG.GAME_HEIGHT - getPosY() - iTranslateY, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 - 1, -getHeight());
/*      */       
/* 1217 */       if (getIsHovered() && this.iHoveredID >= 0) {
/* 1218 */         oSB.setColor(Graph.GRAPH_LINES_DESC);
/* 1219 */         ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + getWidth() - 1 - CFG.PADDING * (this.iHoveredID + 1) - CFG.PADDING * this.iHoveredID - this.iDataWidth * (this.iHoveredID + 1) + this.iButtonsPosX + iTranslateX, getPosY() + iTranslateY, this.iDataWidth + 2, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2, false, true);
/* 1220 */         oSB.setColor(new Color(Graph.GRAPH_LINES_DESC.r, Graph.GRAPH_LINES_DESC.g, Graph.GRAPH_LINES_DESC.b, 0.025F));
/* 1221 */         ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getWidth() - 1 - CFG.PADDING * (this.iHoveredID + 1) - CFG.PADDING * this.iHoveredID - this.iDataWidth * (this.iHoveredID + 1) + this.iButtonsPosX + iTranslateX, getPosY() + iTranslateY, (this.iDataWidth + 2) / 4, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2, false, false);
/* 1222 */         ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getWidth() + this.iDataWidth + 2 - (this.iDataWidth + 2) / 4 - 1 - CFG.PADDING * (this.iHoveredID + 1) - CFG.PADDING * this.iHoveredID - this.iDataWidth * (this.iHoveredID + 1) + this.iButtonsPosX + iTranslateX, getPosY() + iTranslateY, (this.iDataWidth + 2) / 4, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2, true, false);
/* 1223 */         oSB.setColor(Color.WHITE);
/*      */       } 
/*      */ 
/*      */       
/* 1227 */       if (this.drawShort) {
/* 1228 */         for (int i = 0; i < this.iValuesSize; i++) {
/* 1229 */           if (((Graph_Vertical_Data)this.lValues.get(i)).getInView()) {
/* 1230 */             ((Graph_Vertical_Data)this.lValues.get(i)).drawData(oSB, getPosX() + getWidth() - CFG.PADDING * (i + 1) - CFG.PADDING * i - this.iDataWidth * (i + 1) + this.iButtonsPosX + iTranslateX, getPosY() + iTranslateY, this.iDataWidth, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2, this.verticalInfo.getColors(), this.verticalInfo.getSorted());
/* 1231 */             ((Graph_Vertical_Data)this.lValues.get(i)).drawDataTextValue_Short(oSB, getPosX() + getWidth() - CFG.PADDING * (i + 1) - CFG.PADDING * i - this.iDataWidth * (i + 1) + this.iButtonsPosX + iTranslateX, getPosY() + iTranslateY, this.iDataWidth, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2);
/*      */           }
/*      */         
/*      */         } 
/* 1235 */       } else if (this.splitBy100) {
/* 1236 */         for (int i = 0; i < this.iValuesSize; i++) {
/* 1237 */           if (((Graph_Vertical_Data)this.lValues.get(i)).getInView()) {
/* 1238 */             ((Graph_Vertical_Data)this.lValues.get(i)).drawData(oSB, getPosX() + getWidth() - CFG.PADDING * (i + 1) - CFG.PADDING * i - this.iDataWidth * (i + 1) + this.iButtonsPosX + iTranslateX, getPosY() + iTranslateY, this.iDataWidth, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2, this.verticalInfo.getColors(), this.verticalInfo.getSorted());
/* 1239 */             ((Graph_Vertical_Data)this.lValues.get(i)).drawDataTextValue_Splitted(oSB, getPosX() + getWidth() - CFG.PADDING * (i + 1) - CFG.PADDING * i - this.iDataWidth * (i + 1) + this.iButtonsPosX + iTranslateX, getPosY() + iTranslateY, this.iDataWidth, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2);
/*      */           } 
/*      */         } 
/*      */       } else {
/*      */         
/* 1244 */         for (int i = 0; i < this.iValuesSize; i++) {
/* 1245 */           if (((Graph_Vertical_Data)this.lValues.get(i)).getInView()) {
/* 1246 */             ((Graph_Vertical_Data)this.lValues.get(i)).drawData(oSB, getPosX() + getWidth() - CFG.PADDING * (i + 1) - CFG.PADDING * i - this.iDataWidth * (i + 1) + this.iButtonsPosX + iTranslateX, getPosY() + iTranslateY, this.iDataWidth, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2, this.verticalInfo.getColors(), this.verticalInfo.getSorted());
/* 1247 */             ((Graph_Vertical_Data)this.lValues.get(i)).drawDataTextValue(oSB, getPosX() + getWidth() - CFG.PADDING * (i + 1) - CFG.PADDING * i - this.iDataWidth * (i + 1) + this.iButtonsPosX + iTranslateX, getPosY() + iTranslateY, this.iDataWidth, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/* 1253 */       Renderer.clipView_End(oSB);
/*      */ 
/*      */       
/* 1256 */       ((BitmapFont)Renderer.fontMain.get(0)).getData().setScale(Graph.POINTS_TEXT_SCALE);
/*      */       
/* 1258 */       Renderer.drawText(oSB, "" + CFG.getNumberWithSpaces("" + this.iMaxPoint), getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + 1 + (int)(2.0F * CFG.GUI_SCALE) + iTranslateX, 
/* 1259 */           getPosY() + CFG.CIV_FLAG_HEIGHT + CFG.PADDING * 2 + 1 + iTranslateY - (int)(2.0F * CFG.GUI_SCALE + Graph.POINTS_TEXT_SCALE * CFG.TEXT_HEIGHT), Graph.DATA_COLOR);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1266 */       ((BitmapFont)Renderer.fontMain.get(0)).getData().setScale(1.0F);
/*      */     } 
/*      */     
/* 1269 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
/*      */     
/* 1271 */     Images.pix.draw(oSB, getPosX() - 1 + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, 1, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2 + CFG.PADDING);
/* 1272 */     Images.pix.draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 - CFG.PADDING + iTranslateX, getPosY() + getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2 + iTranslateY, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2 + CFG.PADDING, 1);
/*      */     
/* 1274 */     oSB.setColor(Graph.GRAPH_BORDERS_COLOR);
/*      */     
/* 1276 */     Images.pix.draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, 1, getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2 + CFG.PADDING);
/* 1277 */     Images.pix.draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 - CFG.PADDING + iTranslateX, getPosY() + getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2 + iTranslateY, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2 + CFG.PADDING, 1);
/*      */     
/* 1279 */     Images.pix.draw(oSB, getPosX() + getWidth() - CFG.PADDING + iTranslateX, getPosY() + iTranslateY, CFG.PADDING);
/* 1280 */     Images.pix.draw(oSB, getPosX() - 1 + getWidth() + iTranslateX, getPosY() + iTranslateY, 1, CFG.PADDING - 1);
/*      */     
/* 1282 */     Images.pix.draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, CFG.PADDING - 1);
/* 1283 */     Images.pix.draw(oSB, getPosX() + getWidth() - 1 + iTranslateX, getPosY() + getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 - CFG.PADDING + iTranslateY, 1, CFG.PADDING - 1);
/* 1284 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private final void drawStatisticsBegan(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/* 1290 */     ((BitmapFont)Renderer.fontMain.get(0)).getData().setScale(0.7F);
/*      */     
/* 1292 */     int tempOffsetX = 0;
/*      */     
/* 1294 */     drawStatisticsBoxTitle(oSB, this.sTextX, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + iTranslateY, getStatisticsWidth() * 2);
/* 1295 */     tempOffsetX += getStatisticsWidth() * 2;
/*      */     int i;
/* 1297 */     for (i = 0; i < this.verticalInfo.getTextSize(); i++) {
/* 1298 */       drawStatisticsBoxTitle(oSB, this.verticalInfo.getText(i), getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, getPosY() + iTranslateY, getStatisticsWidth());
/* 1299 */       tempOffsetX += getStatisticsWidth();
/*      */     } 
/*      */     
/* 1302 */     drawStatisticsBoxTitle(oSB, this.drawStatisticsData.getTotal(), getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, getPosY() + iTranslateY, getWidth() - tempOffsetX - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2);
/*      */     
/* 1304 */     Renderer.clipView_Start(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + 1 + iTranslateX, CFG.GAME_HEIGHT - getPosY() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 - 2 - iTranslateY, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 - 1, -getHeight() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * 2 + 1);
/*      */     
/* 1306 */     drawStatisticsEnd(oSB, iTranslateX, this.iButtonsPosY + iTranslateY, isActive, scrollableY, tempOffsetX);
/*      */     
/* 1308 */     Renderer.clipView_End(oSB);
/*      */ 
/*      */     
/* 1311 */     oSB.setColor(Graph.GRAPH_LINES_COLOR);
/* 1312 */     for (i = -1; i < this.verticalInfo.getTextSize() - 1; i++) {
/* 1313 */       ImageManager.getImage(Images.line_32_vertical).draw2(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + getStatisticsWidth() * 2 + getStatisticsWidth() * (i + 1) - 1 + iTranslateX, getPosY() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateY, 1, getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * 2, false, true);
/*      */     }
/*      */     
/* 1316 */     Images.pix.draw(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + getStatisticsWidth() * 2 + getStatisticsWidth() * (this.verticalInfo.getTextSize() - 1 + 1) - 1 + iTranslateX, getPosY() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateY, 1, getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * 2, false, true);
/*      */     
/* 1318 */     oSB.setColor(Color.WHITE);
/*      */   }
/*      */   
/*      */   private final void drawStatisticsEnd(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int tempOffsetX) {
/* 1322 */     float tempFlagScale = CFG.TEXT_HEIGHT * 0.7F / CFG.CIV_FLAG_HEIGHT;
/*      */     
/* 1324 */     for (int i = 0; i < this.iValuesSize; i++) {
/* 1325 */       if (((Graph_Vertical_Data)this.lValues.get(i)).getInView()) {
/*      */ 
/*      */ 
/*      */         
/* 1329 */         if (i % 2 == 0) {
/* 1330 */           drawStatisticsRowBG(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2);
/*      */         }
/*      */         
/* 1333 */         if (getIsHovered() && i == this.iHoveredID - 1) {
/* 1334 */           drawStatisticsRowHoverBG(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2);
/*      */         }
/*      */         
/* 1337 */         drawStatisticsRowLine(oSB, getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY, getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2);
/*      */         
/* 1339 */         oSB.setColor(Color.WHITE);
/* 1340 */         Game.getCiv(this.drawStatisticsData.getStatsLPCivFlagID(i)).getFlag().draw(oSB, 
/* 1341 */             getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F + CFG.CIV_COLOR_WIDTH) + CFG.PADDING * 2 + iTranslateX, 
/* 1342 */             getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + CFG.PADDING + iTranslateY, 
/* 1343 */             (int)Math.ceil((CFG.CIV_FLAG_WIDTH * tempFlagScale)), 
/* 1344 */             (int)Math.ceil((CFG.CIV_FLAG_HEIGHT * tempFlagScale)));
/*      */         
/* 1346 */         drawStatisticsValue2(oSB, this.drawStatisticsData.getStatsLP(i), getPosX() + (int)(CFG.CIV_FLAG_WIDTH * tempFlagScale + CFG.CIV_COLOR_WIDTH) + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + iTranslateX, getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY, getStatisticsWidth() * 2 - (int)(CFG.CIV_FLAG_WIDTH * tempFlagScale + CFG.CIV_COLOR_WIDTH));
/*      */         
/* 1348 */         this.drawStatisticsData.draw(oSB, i, tempOffsetX, iTranslateX, iTranslateY);
/*      */       } 
/*      */     } 
/* 1351 */     ((BitmapFont)Renderer.fontMain.get(0)).getData().setScale(1.0F);
/*      */   }
/*      */   
/*      */   private final void drawStatisticsRowLine(SpriteBatch oSB, int nPosX, int nPosY, int nWidth) {
/* 1355 */     oSB.setColor(Graph.GRAPH_LINES_COLOR);
/* 1356 */     Images.line_32_off1.draw(oSB, nPosX, nPosY + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2, nWidth, 1);
/*      */   }
/*      */   
/*      */   private final void drawStatisticsRowBG(SpriteBatch oSB, int nPosX, int nPosY, int nWidth) {
/* 1360 */     oSB.setColor(new Color(0.05F, 0.05F, 0.05F, 0.7F));
/* 1361 */     Images.pix.draw(oSB, nPosX, nPosY, nWidth - 1, (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2);
/*      */   }
/*      */   
/*      */   private final void drawStatisticsRowHoverBG(SpriteBatch oSB, int nPosX, int nPosY, int nWidth) {
/* 1365 */     oSB.setColor(new Color(Graph.GRAPH_LINES_DESC.r, Graph.GRAPH_LINES_DESC.g, Graph.GRAPH_LINES_DESC.b, 0.1F));
/* 1366 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, nPosX, nPosY, nWidth - 1, (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2);
/*      */   }
/*      */   
/*      */   private final void drawStatisticsBoxTitle(SpriteBatch oSB, String nText, int nPosX, int nPosY, int nWidth) {
/* 1370 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_BG.r, Colors.COLOR_GRADIENT_BG.g, Colors.COLOR_GRADIENT_BG.b, 0.7F));
/* 1371 */     Images.pix.draw(oSB, nPosX, nPosY, nWidth, (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2);
/*      */     
/* 1373 */     oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.6F));
/* 1374 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 - ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) / 2, nWidth, ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) / 2, false, true);
/*      */     
/* 1376 */     oSB.setColor(Graph.GRAPH_BORDERS_COLOR);
/* 1377 */     Images.pix.draw(oSB, nPosX, nPosY + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2, nWidth, 1);
/* 1378 */     oSB.setColor(Graph.GRAPH_LINES_COLOR);
/* 1379 */     ImageManager.getImage(Images.line_32_vertical).draw2(oSB, nPosX - 1 + nWidth, nPosY, 1, (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2);
/*      */     
/* 1381 */     Renderer.clipView_Start(oSB, nPosX, CFG.GAME_HEIGHT - nPosY, nWidth - CFG.PADDING, -((int)(CFG.TEXT_HEIGHT * 0.7F)) - CFG.PADDING * 2);
/*      */     
/* 1383 */     Renderer.drawText(oSB, nText, nPosX + CFG.PADDING, nPosY + CFG.PADDING, Graph.TEXT_COLOR);
/*      */ 
/*      */     
/* 1386 */     Renderer.clipView_End(oSB);
/*      */   }
/*      */   
/*      */   private final void drawStatisticsValue(SpriteBatch oSB, String nText, int nPosX, int nPosY) {
/* 1390 */     Renderer.drawText(oSB, nText, nPosX + CFG.PADDING, nPosY + CFG.PADDING, new Color(1.0F, 1.0F, 1.0F, 0.45F));
/*      */   }
/*      */   
/*      */   private final void drawStatisticsValueWithFlag(SpriteBatch oSB, String nText, int nCivID, int nPosX, int nPosY) {
/* 1394 */     float tempFlagScale = CFG.TEXT_HEIGHT * 0.7F / CFG.CIV_FLAG_HEIGHT;
/*      */     
/* 1396 */     oSB.setColor(Color.WHITE);
/* 1397 */     Game.getCiv(nCivID).getFlag().draw(oSB, nPosX + CFG.PADDING, nPosY + CFG.PADDING, 
/*      */ 
/*      */         
/* 1400 */         (int)Math.ceil((CFG.CIV_FLAG_WIDTH * tempFlagScale)), 
/* 1401 */         (int)Math.ceil((CFG.CIV_FLAG_HEIGHT * tempFlagScale)));
/*      */     
/* 1403 */     Renderer.drawText(oSB, nText, nPosX + CFG.PADDING * 2 + (int)(CFG.CIV_FLAG_WIDTH * tempFlagScale), nPosY + CFG.PADDING, new Color(1.0F, 1.0F, 1.0F, 0.45F));
/*      */   }
/*      */   
/*      */   private final void drawStatisticsValue2(SpriteBatch oSB, String nText, int nPosX, int nPosY, int nWidth) {
/* 1407 */     Renderer.clipView_Start(oSB, nPosX, CFG.GAME_HEIGHT - nPosY, nWidth - CFG.PADDING, -getHeight());
/*      */     
/* 1409 */     Renderer.drawText(oSB, nText, nPosX + CFG.CIV_COLOR_WIDTH, nPosY + CFG.PADDING, Graph.DATA_COLOR);
/*      */ 
/*      */     
/* 1412 */     Renderer.clipView_End(oSB);
/*      */   }
/*      */   
/*      */   private final int getStatisticsWidth() {
/* 1416 */     return (getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) / (this.verticalInfo.getTextSize() + 3);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void updateInView() {
/* 1422 */     if (this.statisticsMode) {
/* 1423 */       for (int i = 0; i < this.iValuesSize; i++) {
/* 1424 */         if (getButtonsPosY(i) + this.iButtonsPosY >= (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 && getButtonsPosY(i) + this.iButtonsPosY <= getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * 2) {
/* 1425 */           ((Graph_Vertical_Data)this.lValues.get(i)).setInView(true);
/*      */         }
/* 1427 */         else if (getButtonsPosY(i) + this.iButtonsPosY + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 >= 0 && getButtonsPosY(i) + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + this.iButtonsPosY <= getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * 2) {
/* 1428 */           ((Graph_Vertical_Data)this.lValues.get(i)).setInView(true);
/*      */         } else {
/*      */           
/* 1431 */           ((Graph_Vertical_Data)this.lValues.get(i)).setInView(false);
/*      */         } 
/*      */       } 
/*      */     } else {
/*      */       
/* 1436 */       for (int i = 0; i < this.iValuesSize; i++) {
/* 1437 */         if (getButtonsPosX(i) + this.iButtonsPosX >= (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 && getButtonsPosX(i) + this.iButtonsPosX <= getWidth()) {
/* 1438 */           ((Graph_Vertical_Data)this.lValues.get(i)).setInView(true);
/*      */         }
/* 1440 */         else if (getButtonsPosX(i) - this.iDataWidth + this.iButtonsPosX >= (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 && getButtonsPosX(i) - this.iDataWidth + this.iButtonsPosX <= getWidth()) {
/* 1441 */           ((Graph_Vertical_Data)this.lValues.get(i)).setInView(true);
/*      */         } else {
/*      */           
/* 1444 */           ((Graph_Vertical_Data)this.lValues.get(i)).setInView(false);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private final int getButtonsPosX(int i) {
/* 1451 */     return getWidth() - this.iDataWidth * i - CFG.PADDING - CFG.PADDING * 2 * i;
/*      */   }
/*      */   
/*      */   private final int getButtonsPosY(int i) {
/* 1455 */     return (int)(CFG.TEXT_HEIGHT * 0.7F + (CFG.PADDING * 2)) * i;
/*      */   }
/*      */   
/*      */   private final void updateMoveable() {
/* 1459 */     if (this.statisticsMode) {
/* 1460 */       if (getButtonsPosY(this.iValuesSize) > getHeight() - (int)(CFG.TEXT_HEIGHT * 0.7F + (CFG.PADDING * 2)) * 2) {
/* 1461 */         this.moveable = true;
/*      */       } else {
/*      */         
/* 1464 */         this.moveable = false;
/* 1465 */         this.iButtonsPosY = 0;
/*      */       }
/*      */     
/*      */     }
/* 1469 */     else if (getButtonsWidth() > getWidth() - (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) {
/* 1470 */       this.moveable = true;
/*      */     } else {
/* 1472 */       this.moveable = false;
/* 1473 */       this.iButtonsPosX = 0;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean getScrollable() {
/* 1480 */     return this.moveable;
/*      */   }
/*      */ 
/*      */   
/*      */   public void scrollByWheel(int nScoll) {
/* 1485 */     this.scrollModeY = false;
/*      */     
/* 1487 */     setCurrent(getCurrent() + nScoll);
/*      */   }
/*      */   
/*      */   private final int getButtonsWidth() {
/* 1491 */     return this.iDataWidth * this.iValuesSize + CFG.PADDING * 2 * (this.iValuesSize - 1);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private final void roundAverage() {
/* 1497 */     if (this.fAvaragePoint - (int)this.fAvaragePoint != 0.0F) {
/* 1498 */       this.bDecimal = (byte)Math.round((this.fAvaragePoint - (int)this.fAvaragePoint) * 100.0F);
/* 1499 */       this.fAvaragePoint -= this.fAvaragePoint - (int)this.fAvaragePoint;
/* 1500 */       this.lessThanTen = false;
/* 1501 */       if (this.bDecimal % 10 == 0) {
/* 1502 */         this.bDecimal = (byte)(this.bDecimal / 10);
/* 1503 */       } else if (this.bDecimal < 10) {
/* 1504 */         this.lessThanTen = true;
/*      */       } 
/*      */     } else {
/* 1507 */       this.bDecimal = 0;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getMoveable() {
/* 1513 */     return this.moveable;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getCurrent() {
/* 1518 */     if (this.statisticsMode) {
/* 1519 */       return this.iButtonsPosY;
/*      */     }
/*      */     
/* 1522 */     return this.iButtonsPosX;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCurrent(int nButtonsPosX) {
/* 1528 */     if (this.statisticsMode) {
/* 1529 */       if (nButtonsPosX > 0) {
/* 1530 */         nButtonsPosX = 0;
/* 1531 */         Game.menuManager.setUpdateSliderMenuPosY(true);
/* 1532 */         this.scrollModeY = false;
/* 1533 */       } else if (nButtonsPosX < -((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * this.iValuesSize + getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * 2) {
/* 1534 */         nButtonsPosX = -((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * this.iValuesSize + getHeight() - ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * 2;
/* 1535 */         Game.menuManager.setUpdateSliderMenuPosY(true);
/* 1536 */         this.scrollModeY = false;
/*      */       } 
/*      */       
/* 1539 */       if (this.iButtonsPosY != nButtonsPosX) {
/* 1540 */         this.iButtonsPosY = nButtonsPosX;
/* 1541 */         updateInView();
/*      */       } 
/*      */     } else {
/*      */       
/* 1545 */       if (nButtonsPosX < 0) {
/* 1546 */         nButtonsPosX = 0;
/* 1547 */         Game.menuManager.setUpdateSliderMenuPosX(true);
/* 1548 */         this.scrollModeY = false;
/* 1549 */       } else if (nButtonsPosX > getButtonsWidth() - getWidth() + this.iDataWidth + CFG.PADDING - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2) {
/* 1550 */         nButtonsPosX = getButtonsWidth() - getWidth() + this.iDataWidth + CFG.PADDING - (int)(CFG.TEXT_HEIGHT * 0.7F) - CFG.PADDING * 2;
/* 1551 */         Game.menuManager.setUpdateSliderMenuPosX(true);
/* 1552 */         this.scrollModeY = false;
/*      */       } 
/*      */       
/* 1555 */       if (this.iButtonsPosX != nButtonsPosX) {
/* 1556 */         this.iButtonsPosX = nButtonsPosX;
/* 1557 */         updateInView();
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public final void scrollTheMenu() {
/* 1564 */     if (this.moveable && 
/* 1565 */       this.iScrollPosX > 0 && this.iScrollPosX2 > 0 && 
/* 1566 */       Math.abs(this.iScrollPosX - this.iScrollPosX2) > 3.0F * CFG.DENSITY) {
/* 1567 */       this.fScrollNewMenuPosY = (this.iScrollPosX - this.iScrollPosX2) * 1.25F;
/* 1568 */       this.scrollModeY = true;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setScrollPosY(int iScrollPosX) {
/* 1575 */     this.iScrollPosX2 = this.iScrollPosX;
/* 1576 */     this.iScrollPosX = iScrollPosX;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void stopScrolling() {
/* 1582 */     this.iScrollPosX = this.iScrollPosX2 = -1;
/* 1583 */     this.scrollModeY = false;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getInStatisticsMode() {
/* 1588 */     return this.statisticsMode;
/*      */   }
/*      */   
/* 1591 */   public Graph_Vertical(Graph_Vertical_Data_Type nType, String sTextX, String sTextY, int iPosX, int iPosY, int iWidth, int iHeight, boolean visible) { this.allowStatisticsMode = true; this.GRAPH_DATA_TYPE = nType; this.sTotal = Game.lang.get("Total"); if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.NUM_OF_PROVINCES_BY_CONTINENT) { for (int i = 1; i < Game.getCivsSize(); i++) { if (Game.getCiv(i).getNumOfProvinces() > 0) this.lValues.add(new Graph_Vertical_Data(i));  }  this.iValuesSize = this.lValues.size(); this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue() + " [" + CFG.getPercentage(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.iValuesTotal, 4) + "%]", Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + Graph_Vertical.this.iValuesTotal + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }
/*      */         ; } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_LIST_PROVINCES) { for (int i = graphCivs.size() - 1; i >= 0; i--) { if (((Integer)graphCivs.get(i)).intValue() > 0 && ((Integer)graphCivs.get(i)).intValue() < Game.getCivsSize() && Game.getCiv(((Integer)graphCivs.get(i)).intValue()).getNumOfProvinces() > 0) this.lValues.add(new Graph_Vertical_Data(((Integer)graphCivs.get(i)).intValue()));  }  this.iValuesSize = this.lValues.size(); this.drawShort = true; this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + CFG.getNumberWithSpaces("" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j)), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + CFG.getShortNumber(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue()) + " [" + CFG.getPercentage(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.iValuesTotal, 3) + "%]", Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + CFG.getShortNumber(Math.max(1, Graph_Vertical.this.iValuesTotal)) + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }
/*      */         ; } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_LIST_POPULATION) { for (int i = graphCivs.size() - 1; i >= 0; i--) { if (((Integer)graphCivs.get(i)).intValue() > 0 && ((Integer)graphCivs.get(i)).intValue() < Game.getCivsSize() && Game.getCiv(((Integer)graphCivs.get(i)).intValue()).getNumOfProvinces() > 0) this.lValues.add(new Graph_Vertical_Data(((Integer)graphCivs.get(i)).intValue()));  }  this.iValuesSize = this.lValues.size(); this.drawShort = true; this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + CFG.getNumberWithSpaces("" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j)), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + CFG.getShortNumber(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue()) + " [" + CFG.getPercentage(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.iValuesTotal, 3) + "%]", Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + CFG.getShortNumber(Math.max(1, Graph_Vertical.this.iValuesTotal)) + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }
/*      */         ; } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_POPULATION) { for (int i = 1; i < Game.getCivsSize(); i++) { if (Game.getCiv(i).getNumOfProvinces() > 0) this.lValues.add(new Graph_Vertical_Data(i));  }  this.iValuesSize = this.lValues.size(); this.drawShort = true; this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + CFG.getNumberWithSpaces("" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j)), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + CFG.getShortNumber(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue()) + " [" + CFG.getPercentage(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.iValuesTotal, 3) + "%]", Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + CFG.getShortNumber(Math.max(1, Graph_Vertical.this.iValuesTotal)) + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }
/* 1595 */         ; } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.GOVERNMENTS_CIVS) { for (int i = 1; i < Game.getCivsSize(); i++) { if (Game.getCiv(i).getNumOfProvinces() > 0 && Game.getCiv(i).getIdeologyID() == InGame_Civ_Government.iGovID) this.lValues.add(new Graph_Vertical_Data(i));  }  this.iValuesSize = this.lValues.size(); this.drawShort = true; this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + CFG.getNumberWithSpaces("" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j)), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + CFG.getShortNumber(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue()) + " [" + CFG.getPercentage(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.iValuesTotal, 3) + "%]", Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + CFG.getShortNumber(Math.max(1, Graph_Vertical.this.iValuesTotal)) + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }; } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.GOVERNMENTS_CIVS_RIGHT) { for (int i = 1; i < Game.getCivsSize(); i++) { if (Game.getCiv(i).getNumOfProvinces() > 0 && Game.getCiv(i).getIdeologyID() == InGame_RightGovernment.iGovID) this.lValues.add(new Graph_Vertical_Data(i));  }  this.iValuesSize = this.lValues.size(); this.drawShort = true; this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + CFG.getNumberWithSpaces("" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j)), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + CFG.getShortNumber(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue()) + " [" + CFG.getPercentage(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.iValuesTotal, 3) + "%]", Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + CFG.getShortNumber(Math.max(1, Graph_Vertical.this.iValuesTotal)) + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }; } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.RELIGION_CIVS) { for (int i = 1; i < Game.getCivsSize(); i++) { for (int j = 0; j < Game.getCiv(i).getNumOfProvinces(); j++) { if (Game.getProvince(Game.getCiv(i).getProvinceID(j)).getReligion() == InGame_Civ_Religion.iReligionID) { this.lValues.add(new Graph_Vertical_Data(i)); break; }  }  }  this.iValuesSize = this.lValues.size(); this.drawShort = true; this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + CFG.getNumberWithSpaces("" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j)), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + CFG.getShortNumber(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue()) + " [" + CFG.getPercentage(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.iValuesTotal, 3) + "%]", Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + CFG.getShortNumber(Math.max(1, Graph_Vertical.this.iValuesTotal)) + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }; } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.RELIGION_CIVS_RIGHT) { for (int i = 1; i < Game.getCivsSize(); i++) { for (int j = 0; j < Game.getCiv(i).getNumOfProvinces(); j++) { if (Game.getProvince(Game.getCiv(i).getProvinceID(j)).getReligion() == InGame_RightReligion.iReligionID) { this.lValues.add(new Graph_Vertical_Data(i)); break; }  }  }  this.iValuesSize = this.lValues.size(); this.drawShort = true; this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + CFG.getNumberWithSpaces("" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j)), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + CFG.getShortNumber(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue()) + " [" + CFG.getPercentage(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.iValuesTotal, 3) + "%]", Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + CFG.getShortNumber(Math.max(1, Graph_Vertical.this.iValuesTotal)) + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }; } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_INFRASTRUCTURE) { for (int i = 1; i < Game.getCivsSize(); i++) { if (Game.getCiv(i).getNumOfProvinces() > 0) this.lValues.add(new Graph_Vertical_Data(i));  }  this.iValuesSize = this.lValues.size(); this.drawShort = true; this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue() + " [" + CFG.getPercentage(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.iValuesTotal, 3) + "%]", Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + Graph_Vertical.this.iValuesTotal + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }; } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_CONSTRUCTED_BUILDINGS) { for (int i = 1; i < Game.getCivsSize(); i++) { if (Game.getCiv(i).getNumOfProvinces() > 0) this.lValues.add(new Graph_Vertical_Data(i));  }  this.iValuesSize = this.lValues.size(); this.drawShort = true; this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue() + " [" + CFG.getPercentage(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.iValuesTotal, 3) + "%]", Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + Graph_Vertical.this.iValuesTotal + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }; } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_ECONOMY) { for (int i = 1; i < Game.getCivsSize(); i++) { if (Game.getCiv(i).getNumOfProvinces() > 0) this.lValues.add(new Graph_Vertical_Data(i));  }  this.iValuesSize = this.lValues.size(); this.drawShort = true; this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue() + " [" + CFG.getPercentage(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.iValuesTotal, 3) + "%]", Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + Graph_Vertical.this.iValuesTotal + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }; } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_UNLOCKED_TECHS) { for (int i = 1; i < Game.getCivsSize(); i++) { if (Game.getCiv(i).getNumOfProvinces() > 0) this.lValues.add(new Graph_Vertical_Data(i));  }  this.iValuesSize = this.lValues.size(); this.drawShort = true; this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + Graph_Vertical.this.iValuesTotal + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }; } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_PRESTIGE) { for (int i = 1; i < Game.getCivsSize(); i++) { if (Game.getCiv(i).getNumOfProvinces() > 0) this.lValues.add(new Graph_Vertical_Data(i));  }  this.iValuesSize = this.lValues.size(); this.drawShort = true; this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + Graph_Vertical.this.iValuesTotal + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }; } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.RESOURCE_PRODUCTION) { for (int i = 1; i < Game.getCivsSize(); i++) { if (Game.getCiv(i).getNumOfProvinces() > 0) this.lValues.add(new Graph_Vertical_Data(i));  }  this.iValuesSize = this.lValues.size(); this.drawShort = true; this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + Graph_Vertical.this.iValuesTotal + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }; } else if (this.GRAPH_DATA_TYPE == Graph_Vertical_Data_Type.CIVS_REGIMENTS_LIMIT) { for (int i = 1; i < Game.getCivsSize(); i++) { if (Game.getCiv(i).getNumOfProvinces() > 0) this.lValues.add(new Graph_Vertical_Data(i));  }  this.iValuesSize = this.lValues.size(); this.drawShort = true; this.drawStatisticsData = new DrawStatisticsData() { public void draw(SpriteBatch oSB, int i, int tempOffsetX, int iTranslateX, int iTranslateY) { for (int j = 0; j < ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValuesSize(); j++) Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(j), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + Graph_Vertical.this.getStatisticsWidth() * 2 + Graph_Vertical.this.getStatisticsWidth() * Graph_Vertical.this.verticalInfo.getSortedID(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValueDataTypeID(j)) + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY);  Graph_Vertical.this.drawStatisticsValue(oSB, "" + ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getValue(), Graph_Vertical.this.getPosX() + (int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2 + tempOffsetX + iTranslateX, Graph_Vertical.this.getPosY() + ((int)(CFG.TEXT_HEIGHT * 0.7F) + CFG.PADDING * 2) * (i + 1) + iTranslateY); } public String getTotal() { return Graph_Vertical.this.sTotal + " [" + Graph_Vertical.this.iValuesTotal + "]"; } public String getStatsLP(int i) { return Game.getCiv(((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID()).getCivName(); } public int getStatsLPCivFlagID(int i) { return ((Graph_Vertical_Data)Graph_Vertical.this.lValues.get(i)).getCivID(); } }; }  this.iDataWidth = CFG.CIV_FLAG_WIDTH; setPosX(iPosX); setPosY(iPosY); setWidth(iWidth); setHeight(iHeight); setVisible(visible); this.sTextX = sTextX; this.sTextY = sTextY; ((BitmapFont)Renderer.fontMain.get(0)).getData().setScale(0.7F); Renderer.glyphLayout.setText(Renderer.fontMain.get(0), sTextY); this.iWidthTextY = (int)Renderer.glyphLayout.width; ((BitmapFont)Renderer.fontMain.get(0)).getData().setScale(1.0F); buildData(); buildValuesHeights(); this.typeOfElement = MenuElement_Type.GRAPH_VERTICAL; } public void setInStatisticsMode(boolean inStatisticsMode) { if (this.allowStatisticsMode) {
/* 1596 */       this.statisticsMode = inStatisticsMode;
/*      */       
/* 1598 */       this.scrollModeY = false;
/* 1599 */       this.iButtonsPosX = this.iButtonsPosY = 0;
/*      */       
/* 1601 */       if (!this.statisticsMode) {
/* 1602 */         for (int i = 0; i < this.iValuesSize; i++) {
/* 1603 */           ((Graph_Vertical_Data)this.lValues.get(i)).resetAnimation();
/*      */         }
/*      */       }
/*      */       
/* 1607 */       updateMoveable();
/* 1608 */       updateInView();
/*      */       
/* 1610 */       setHoveredID(-1);
/*      */     }  }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setVisible(boolean isVisible) {
/* 1616 */     super.setVisible(isVisible);
/* 1617 */     setHoveredID(-1);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\graph\Graph_Vertical.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */