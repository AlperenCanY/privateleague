/*      */ package aoc.kingdoms.lukasz.menusInGame.Province;
/*      */ 
/*      */ import aoc.kingdoms.lukasz.jakowski.AA_KeyManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*      */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game;
/*      */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Ages;
/*      */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*      */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*      */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*      */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*      */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*      */ import aoc.kingdoms.lukasz.map.ColonizationManager;
/*      */ import aoc.kingdoms.lukasz.map.ResourcesManager;
/*      */ import aoc.kingdoms.lukasz.map.WondersManager;
/*      */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*      */ import aoc.kingdoms.lukasz.map.province.ProvinceInvest;
/*      */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*      */ import aoc.kingdoms.lukasz.map.terrain.Terrain;
/*      */ import aoc.kingdoms.lukasz.menu.ClickAnimation;
/*      */ import aoc.kingdoms.lukasz.menu.Colors;
/*      */ import aoc.kingdoms.lukasz.menu.HoverManager;
/*      */ import aoc.kingdoms.lukasz.menu.Menu;
/*      */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*      */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_Flag_TextRight;
/*      */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.Status;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses2_Value;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Economy;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Loot;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Manpower;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_ProvinceIncome;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Tax;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonTerrain;
/*      */ import aoc.kingdoms.lukasz.menu_element.button.ButtonWonderProvince;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusReligion;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusResource;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Resource;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*      */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*      */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart;
/*      */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Data;
/*      */ import aoc.kingdoms.lukasz.menu_element.pieChart.PieChart_Value;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBGBot;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextCores;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Devastation;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Economy;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_GrowthRate;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Infrastructure;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Manpower;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Nuke;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Population;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_ProvinceIncome;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Religion;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_RevolutionaryRisk;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Tax;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_Resource;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon_VerticalProductionIncome;
/*      */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc3;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ_Population;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_Goods;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_GoodsMarket;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Goods.InGame_Goods_LargestProducers;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_ConvertReligion;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_MapModes;
/*      */ import aoc.kingdoms.lukasz.menusInGame.InGame_Wonder;
/*      */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*      */ import aoc.kingdoms.lukasz.textures.Image;
/*      */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*      */ import aoc.kingdoms.lukasz.textures.Images;
/*      */ import com.badlogic.gdx.graphics.Color;
/*      */ import com.badlogic.gdx.graphics.Texture;
/*      */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ 
/*      */ 
/*      */ public class InGame_ProvinceInfo
/*      */   extends Menu
/*      */ {
/*      */   public static int nTranslateX;
/*      */   public static int nTranslateY;
/*      */   public static final int ANIMATION_TIME = 60;
/*  105 */   public static long lTime = 0L;
/*  106 */   public static long lTime2 = 0L;
/*      */   
/*  108 */   public static int iProvinceID = 0;
/*  109 */   public int statsElementsID = 0;
/*  110 */   public int pieElementID = 0;
/*      */   
/*  112 */   public int imageOverID = 0;
/*      */   
/*  114 */   public static int menuPosY = 0;
/*  115 */   public static int menuW = 0;
/*      */   
/*  117 */   public static int HOVER_POSX = 0;
/*  118 */   public static int HOVER_POSY = 0;
/*      */   
/*      */   public static boolean atomicOwnOnceTimeInfo = true;
/*      */   
/*  122 */   public static Image provinceIMG = null;
/*  123 */   public static int provinceIMG_ID = -1;
/*  124 */   public static int provinceIMG_ID_Loaded = -1;
/*      */   
/*  126 */   public static String renameProvince = ""; public boolean confirmEditProvinceName;
/*      */   
/*      */   public static void loadProvinceIMG() {
/*      */     try {
/*  130 */       if (provinceIMG_ID >= 0 && (
/*  131 */         provinceIMG == null || provinceIMG_ID != provinceIMG_ID_Loaded)) {
/*  132 */         if (provinceIMG != null) {
/*  133 */           provinceIMG.dispose();
/*  134 */           provinceIMG = null;
/*      */         } 
/*      */         
/*  137 */         provinceIMG = loadProvinceImage();
/*      */       }
/*      */     
/*      */     }
/*  141 */     catch (Exception ex) {
/*  142 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static Image loadProvinceImage() {
/*      */     try {
/*  148 */       if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "provinces/" + provinceIMG_ID + ".png").exists()) {
/*  149 */         provinceIMG_ID_Loaded = provinceIMG_ID;
/*  150 */         return new Image(ImageManager.loadTexture_RGB888("map/" + Game.map.getFile_ActiveMap_Path() + "provinces/" + provinceIMG_ID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*      */       } 
/*  152 */     } catch (Exception ex) {
/*  153 */       provinceIMG_ID_Loaded = -1;
/*  154 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/*      */     try {
/*  158 */       if (provinceIMG != null) {
/*  159 */         provinceIMG.dispose();
/*      */       }
/*  161 */     } catch (Exception exr) {
/*  162 */       CFG.exceptionStack(exr);
/*      */     } 
/*      */     
/*  165 */     return null;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public InGame_ProvinceInfo() {
/* 2029 */     this.confirmEditProvinceName = false; List<MenuElement> menuElements = new ArrayList<>(); if (Game.iActiveProvince >= 0) { if (iProvinceID != Game.iActiveProvince) lTime2 = CFG.currentTimeMillis;  iProvinceID = Game.iActiveProvince; if (Game.getProvince(iProvinceID).getCivID() == 0) { this.imageOverID = Images.provinceInfoNeutralOver; } else if ((Game.getProvince(iProvinceID)).isCapital) { this.imageOverID = Images.provinceInfoOverCapital; } else { switch (iProvinceID % 3) { case 1: this.imageOverID = Images.provinceInfoOver1; break;case 2: this.imageOverID = Images.provinceInfoOver2; break;default: this.imageOverID = Images.provinceInfoOver; break; }  }  } else { iProvinceID = 0; this.imageOverID = Images.provinceInfoOver1; }  Game.addSimpleTask(new Game.SimpleTask("loadProvinceIMG", iProvinceID) { public void update() { InGame_ProvinceInfo.provinceIMG_ID = this.id; InGame_ProvinceInfo.loadProvinceIMG(); } }
/*      */       ); int paddingLeft = CFG.PADDING * 2; int titleHeight = ImageManager.getImage(Images.title580).getHeight(); int menuWidth = ImageManager.getImage(Images.title580).getWidth(); int menuHeight = 240; int menuX = 0; int menuY = CFG.GAME_HEIGHT - menuHeight; int buttonYPadding = CFG.PADDING * 2; int buttonY = buttonYPadding; int textPosX = CFG.PADDING * 4; int statsRightX = ImageManager.getImage(Images.terrainFrame).getWidth() + CFG.PADDING; int statsRightH = ImageManager.getImage(Images.terrainFrame).getHeight(); int statsRightW = (menuWidth - Images.boxTitleBORDERWIDTH - ImageManager.getImage(Images.terrainFrame).getWidth() - CFG.PADDING * 5) / 4; menuElements.add(new ButtonTerrain(iProvinceID, 0, 0) { public void actionElement() { Game.mapCoords.centerToProvinceID(this.iProvinceID); } public void actionElementPPM() { Game.mapModes.setActiveViewID(Game.mapModes.MODE_TERRAIN); } }
/*      */       ); List<Integer> tempCores = new ArrayList<>(); for (int i = 0; i < (Game.getProvince(iProvinceID)).iCoresSize; i++) tempCores.add(Integer.valueOf(Game.getProvince(iProvinceID).getCore(i)));  buttonY = CFG.PADDING; int tempX = paddingLeft; if (Game.getProvince(iProvinceID).getCivID() > 0) { menuElements.add(new TextCores(Game.lang.get("Cores").substring(0, Math.min(8, Game.lang.get("Cores").length())) + ":", tempCores, statsRightX, buttonY, menuWidth - Images.boxTitleBORDERWIDTH - ImageManager.getImage(Images.terrainFrame).getWidth() - CFG.PADDING * 3 - statsRightW, CFG.TEXT_HEIGHT + CFG.PADDING * 2, iProvinceID, !(Game.getProvince(iProvinceID)).haveACore) { public int getSFX() { return SoundsManager.SOUND_CORES; } public void actionElement() { if (Game.getProvince(this.iProvinceID).getCivID() == Game.player.iCivID && Game.getProvince(this.iProvinceID).addCoreCreation()) MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_ProvinceInfo.this.getPosX(), getPosY() + getHeight() / 2 + InGame_ProvinceInfo.this.getPosY(), getWidth(), getHeight()) { public Color getColor() { return Colors.HOVER_POSITIVE; } });  } }
/*      */         ); menuElements.add(new ButtonStatsRectIMG("" + Game.getProvince(iProvinceID).getFortLevel(), Images.fort, ((MenuElement)menuElements.get(menuElements.size() - 1)).getPosX() + ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING, buttonY, statsRightW, CFG.TEXT_HEIGHT + CFG.PADDING * 2, ImageManager.getImage(Images.fort).getWidth()) { public void actionElement() {} public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverFort(InGame_ProvinceInfo.iProvinceID, true); } public void actionElementPPM() { if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_FORTS) this.menuElementHover = null;  } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_FORTS && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_FORTS_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_FORTS && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_FORTS_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING; if (Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID || GameValues.province.PROVINCE_VIEW_USE_SAME_BUTTONS) { statsRightH = statsRightH - ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() - CFG.PADDING * 2; menuElements.add(new TextIcon2_ProvinceIncome(iProvinceID, "" + CFG.getPrecision2(Game.getProvince(iProvinceID).getProvinceIncome() - (Game.getProvince(iProvinceID)).fProvinceMaintenance, 100), Images.gold, statsRightX, buttonY, statsRightW, statsRightH) { public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverProvinceIncome(this.iProvinceID, true); } public void actionElement() { if (Game.menuManager.getVisibleInGame_ProvinceBonuses()) { Game.menuManager.setVisibleInGame_ProvinceBonuses(false, false); } else { InGame_ProvinceBonuses.iProvinceID = this.iProvinceID; Game.menuManager.rebuildInGame_ProvinceBonuses(); Game.menuManager.setVisibleInGame_ProvinceBonuses(true, true); }  } public void actionElementPPM() { if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_PROVINCE_INCOME) this.menuElementHover = null;  } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_PROVINCE_INCOME && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_PROVINCE_INCOME_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_PROVINCE_INCOME && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_PROVINCE_INCOME_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); statsRightX += statsRightW + CFG.PADDING; menuElements.add(new TextIcon2_Tax(iProvinceID, "" + CFG.getPrecision2(Game.getProvince(iProvinceID).getTaxEfficiencyWithBonuses(), 10) + "%", Images.tax, statsRightX, buttonY, statsRightW, statsRightH) { public int getSFX() { return Game.soundsManager.getCoin(); } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverTaxEfficiency(this.iProvinceID, true); } public void actionElement() { if (InGame_ProvinceInfo.actionTax(this.iProvinceID)) MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_ProvinceInfo.this.getPosX(), getPosY() + getHeight() / 2 + InGame_ProvinceInfo.this.getPosY(), getWidth(), getHeight()) { public Color getColor() { return Colors.HOVER_YELLOW; } });  } public void actionElementPPM() { Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_TAX); } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_TAX_EFFICIENCY && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_TAX_EFFICIENCY_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_TAX_EFFICIENCY && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_TAX_EFFICIENCY_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); statsRightX += statsRightW + CFG.PADDING; menuElements.add(new TextIcon2_Economy(iProvinceID, "" + CFG.getPrecision2(Game.getProvince(iProvinceID).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, statsRightX, buttonY, statsRightW, statsRightH) { public int getSFX() { return Game.soundsManager.getEconomy(); } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverEconomy(this.iProvinceID, true); } public void actionElement() { if (InGame_ProvinceInfo.actionEconomy(this.iProvinceID)) MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_ProvinceInfo.this.getPosX(), getPosY() + getHeight() / 2 + InGame_ProvinceInfo.this.getPosY(), getWidth(), getHeight()) { public Color getColor() { return Colors.COLOR_TEXT_ECONOMY; } });  } public void actionElementPPM() { Game.mapModes.setActiveViewID(Game.mapModes.MODE_ECONOMY); } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_ECONOMY && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_ECONOMY_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_ECONOMY && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_ECONOMY_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); statsRightX += statsRightW + CFG.PADDING; menuElements.add(new TextIcon2_Manpower(iProvinceID, "1", Game_Calendar.IMG_MANPOWER, statsRightX, buttonY, statsRightW, statsRightH) { public int getSFX() { return Game.soundsManager.getClickIncreaseManpower(); } public void actionElement() { if (InGame_ProvinceInfo.actionManpower(this.iProvinceID)) MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_ProvinceInfo.this.getPosX(), getPosY() + getHeight() / 2 + InGame_ProvinceInfo.this.getPosY(), getWidth(), getHeight()));  } public int getImageID() { return Game_Calendar.IMG_MANPOWER; } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverManpower(this.iProvinceID, true, true); } public void actionElementPPM() { if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_MANPOWER) this.menuElementHover = null;  } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_MANPOWER && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_MANPOWER_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_MANPOWER && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_MANPOWER_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); statsRightX += statsRightW + CFG.PADDING; } else { statsRightH = (statsRightH - ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() - CFG.PADDING * 3) / 2; int statsRightW2 = (menuWidth - Images.boxTitleBORDERWIDTH - ImageManager.getImage(Images.terrainFrame).getWidth() - CFG.PADDING * 3) / 2; menuElements.add(new ButtonStatsRectIMG_ProvinceIncome(iProvinceID, "" + Game.getProvince(iProvinceID).getFortLevel(), Images.gold, statsRightX, buttonY, statsRightW2, statsRightH, ImageManager.getImage(Images.gold).getWidth()) { public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverProvinceIncome(this.iProvinceID, true); } public void actionElement() { if (Game.menuManager.getVisibleInGame_ProvinceBonuses()) { Game.menuManager.setVisibleInGame_ProvinceBonuses(false, false); } else { InGame_ProvinceBonuses.iProvinceID = this.iProvinceID; Game.menuManager.rebuildInGame_ProvinceBonuses(); Game.menuManager.setVisibleInGame_ProvinceBonuses(true, true); }  } public void actionElementPPM() { if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_PROVINCE_INCOME) this.menuElementHover = null;  } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_PROVINCE_INCOME && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_PROVINCE_INCOME_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_PROVINCE_INCOME && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_PROVINCE_INCOME_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); menuElements.add(new ButtonStatsRectIMG_Tax(iProvinceID, "1", Images.tax, statsRightX, buttonY + statsRightH + CFG.PADDING, statsRightW2, statsRightH, ImageManager.getImage(Images.gold).getWidth()) { public int getSFX() { return Game.soundsManager.getCoin(); } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverTaxEfficiency(this.iProvinceID, true); } public void actionElement() { if (InGame_ProvinceInfo.actionTax(this.iProvinceID)) MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_ProvinceInfo.this.getPosX(), getPosY() + getHeight() / 2 + InGame_ProvinceInfo.this.getPosY(), getWidth(), getHeight()) { public Color getColor() { return Colors.HOVER_YELLOW; } });  } public void actionElementPPM() { Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_TAX); } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_TAX_EFFICIENCY && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_TAX_EFFICIENCY_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_TAX_EFFICIENCY && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_TAX_EFFICIENCY_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); statsRightX += statsRightW2 + CFG.PADDING; menuElements.add(new ButtonStatsRectIMG_Economy(iProvinceID, "1", Game_Calendar.IMG_ECONOMY, statsRightX, buttonY, statsRightW2, statsRightH, ImageManager.getImage(Images.gold).getWidth()) { public int getSFX() { return Game.soundsManager.getEconomy(); } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverEconomy(this.iProvinceID, true); } public void actionElement() { if (InGame_ProvinceInfo.actionEconomy(this.iProvinceID)) MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_ProvinceInfo.this.getPosX(), getPosY() + getHeight() / 2 + InGame_ProvinceInfo.this.getPosY(), getWidth(), getHeight()) { public Color getColor() { return Colors.COLOR_TEXT_ECONOMY; } });  } public void actionElementPPM() { Game.mapModes.setActiveViewID(Game.mapModes.MODE_ECONOMY); } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_ECONOMY && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_ECONOMY_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_ECONOMY && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_ECONOMY_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); menuElements.add(new ButtonStatsRectIMG_Manpower(iProvinceID, "1", Game_Calendar.IMG_MANPOWER, statsRightX, buttonY + statsRightH + CFG.PADDING, statsRightW2, statsRightH, ImageManager.getImage(Images.gold).getWidth()) { public int getSFX() { return Game.soundsManager.getClickIncreaseManpower(); } public void actionElement() { if (InGame_ProvinceInfo.actionManpower(this.iProvinceID)) MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_ProvinceInfo.this.getPosX(), getPosY() + getHeight() / 2 + InGame_ProvinceInfo.this.getPosY(), getWidth(), getHeight()));  } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverManpower(this.iProvinceID, true, true); } public void actionElementPPM() { if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_MANPOWER) this.menuElementHover = null;  } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_MANPOWER && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_MANPOWER_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_MANPOWER && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_MANPOWER_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); }  this.statsElementsID = menuElements.size() - 1; buttonY = ((MenuElement)menuElements.get(0)).getHeight() + CFG.PADDING; PieChart_Data nPieChartData = new PieChart_Data(); for (int k = 0; k < Game.getProvince(iProvinceID).getPopulationSize(); k++) nPieChartData.addPieChartValues(new PieChart_Value(Game.getProvince(iProvinceID).getPopulationCivID(k), Game.getProvince(iProvinceID).getPopulationID(k)));  int pieDim = getSecondLineH(); int buttonX = paddingLeft; menuElements.add(new TextIcon2_Population(iProvinceID, "", Images.population, buttonX, buttonY, statsRightW + statsRightW / 4, pieDim) { protected Color getColor(boolean isActive) { if (isActive) return Colors.COLOR_POPULATION_ACTIVE;  if (getIsHovered()) return Colors.COLOR_POPULATION_HOVER;  return getClickable() ? Colors.COLOR_POPULATION : Colors.BUTTON_TEXT_DISABLED; } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(this.iProvinceID, true); } public void actionElement() { Game.menuManager.setVisibleInGame_ProvinceInfo(false); InGame_Civ_Population.goBackToRank = false; Game.menuManager.rebuildInGame_Civ_Population(); if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_DIPLOMACY) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DIPLOMACY);  } public void actionElementPPM() { Game.mapModes.setActiveViewID(Game.mapModes.MODE_POPULATION); } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_POPULATION && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_POPULATION_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_POPULATION && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_POPULATION_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2; menuElements.add(new PieChart(buttonX, buttonY + CFG.PADDING, pieDim - CFG.PADDING * 2, pieDim - CFG.PADDING * 2, nPieChartData, null) { protected void drawPieChart(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY, int nPosX, int nPosY, int nWidth, int nHeight, int nWidth_LEFT) { oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F)); Renderer.drawBox(oSB, Images.statsRectBG, getPosX() - CFG.PADDING + iTranslateX, getPosY() - CFG.PADDING + iTranslateY, getWidth() + CFG.PADDING * 2, getHeight() + CFG.PADDING * 2, 1.0F); oSB.setColor(Color.WHITE); super.drawPieChart(oSB, iTranslateX, iTranslateY, isActive, scrollableY, nPosX, nPosY, nWidth, nHeight, nWidth_LEFT); } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverPopulation(InGame_ProvinceInfo.iProvinceID, true); } protected float animationPerc() { return Math.min(1.0F, (float)(CFG.currentTimeMillis - InGame_ProvinceInfo.lTime) / 150.0F); } }); this.pieElementID = menuElements.size() - 1; buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2; int tWidthIcons = (ImageManager.getImage(Images.terrainFrame).getWidth() - buttonX - CFG.PADDING) / 2; menuElements.add(new TextIcon2_GrowthRate(iProvinceID, "" + CFG.getPrecision2(Game.getProvince(iProvinceID).getGrowthRateWithBonuses(), 10) + "%", Images.populationGrowth, buttonX, buttonY, tWidthIcons, pieDim) { public int getSFX() { return SoundsManager.getGrowthRate(); } public void actionElement() { if (InGame_ProvinceInfo.actionGrowthRate(this.iProvinceID)) MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_ProvinceInfo.this.getPosX(), getPosY() + getHeight() / 2 + InGame_ProvinceInfo.this.getPosY(), getWidth(), getHeight()) { public Color getColor() { return Colors.COLOR_POPULATION; } });  } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverPopulationGrowth(this.iProvinceID, true, true); } public void actionElementPPM() { if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_GROWTH_RATE) this.menuElementHover = null;  } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_GROWTH_RATE && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_GROWTH_RATE_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_GROWTH_RATE && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_GROWTH_RATE_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING; menuElements.add(new TextIcon2_Religion((Game.religionManager.getReligion(Game.getProvince(iProvinceID).getReligion())).Name, Game.getProvince(iProvinceID).getReligion(), buttonX, buttonY, tWidthIcons, pieDim, iProvinceID) { public void actionElement() { if (Game.getProvince(this.iProvinceID).getCivID() == Game.player.iCivID && Game.getProvince(this.iProvinceID).getReligion() != Game.getCiv(Game.player.iCivID).getReligionID() && (Game.getProvince(this.iProvinceID)).religionConversion == null) { InGame_ConvertReligion.iProvinceID = InGame_ProvinceInfo.iProvinceID; if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 0 && InGame_ConvertReligion.iProvinceID == this.iProvinceID) { Game.menuManager.setVisibleInGame_PopUp(false); } else { Game.menuManager.rebuildInGame_ConvertReligion(); }  }  } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverReligion(this.iProvinceID, true, true); } public void actionElementPPM() { InGame_MapModes.actionReligion(); } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_RELIGION && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_RELIGION_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_RELIGION && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_RELIGION_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING; menuElements.add(new TextIcon2_RevolutionaryRisk(iProvinceID, "", Images.revolutionRisk, buttonX, buttonY, statsRightW, pieDim) { public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_UNREST && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_UNREST_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_UNREST && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_UNREST_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } public void actionElement() { InGame_ProvinceInfo.actionUnrest(this.iProvinceID); } public void actionElementPPM() { InGame_MapModes.actionUnrest(); } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverUnrest(this.iProvinceID, true, true); } }); buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING; menuElements.add(new TextIcon2_Infrastructure(iProvinceID, "", Images.infrastructure, buttonX, buttonY, statsRightW, pieDim) { public int getSFX() { return Game.soundsManager.getInfrastructure(); } public void actionElement() { if (InGame_ProvinceInfo.actionInfrastructure(this.iProvinceID)) MenuManager.addClickAnimation(new ClickAnimation(getPosX() + getWidth() / 2 + InGame_ProvinceInfo.this.getPosX(), getPosY() + getHeight() / 2 + InGame_ProvinceInfo.this.getPosY(), getWidth(), getHeight()) { public Color getColor() { return Colors.HOVER_LEFT; } });  } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverInfrastructure(this.iProvinceID, true); } public void actionElementPPM() { InGame_MapModes.actionInfrastructure(); } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_INFRASTRUCTURE && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_INFRASTRUCTURE_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_INFRASTRUCTURE && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_INFRASTRUCTURE_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING; boolean showPriceIncome = (Game.getProvince(iProvinceID).getResourceID() >= 0 && Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getTechResearched(((ResourcesManager.Resources)ResourcesManager.lResources.get(Game.getProvince(iProvinceID).getResourceID())).RequiredTechID)); menuElements.add(new TextIcon_Resource(ResourcesManager.getResourceName(Game.getProvince(iProvinceID).getResourceID()), Game.getProvince(iProvinceID).getResourceID(), buttonX, buttonY, statsRightW * 2 + CFG.PADDING - (showPriceIncome ? (CFG.TEXT_HEIGHT_SMALL + CFG.PADDING * 3) : 0), pieDim) { public void actionElement() { if (Game.menuManager.getVisibleInGame_GoodsMarket()) { Game.menuManager.setVisibleInGame_GoodsMarket(false); } else { InGame_GoodsMarket.iActiveCivID = (Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCivID() > 0) ? Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCivID() : Game.player.iCivID; Game.menuManager.rebuildInGame_GoodsMarket(); }  } public void actionElementPPM() { InGame_MapModes.actionGoods(); } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverResource(InGame_ProvinceInfo.iProvinceID, this.resourceID, true); } }); buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING; if (showPriceIncome) { float tIncome = ResourcesManager.getMonthlyIncome(iProvinceID, Game.getProvince(iProvinceID).getResourceID()); menuElements.add(new TextIcon_VerticalProductionIncome("" + CFG.getPrecision2(tIncome, (tIncome >= 100.0F) ? 10 : 100), Images.gold, iProvinceID, buttonX, buttonY, CFG.TEXT_HEIGHT_SMALL + CFG.PADDING * 2, pieDim) { public void actionElement() { if (Game.getProvince(this.iProvinceID).getResourceID() >= 0) { InGame_Goods_LargestProducers.RESOURCE_ID = Game.getProvince(this.iProvinceID).getResourceID(); InGame_Goods_LargestProducers.lTime = 0L; InGame_ProvinceInfo.lTime = 0L; Game.menuManager.rebuildInGame_Goods_LargestProducers(); }  } public void actionElementPPM() { InGame_MapModes.actionGoods(); } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); int resourceID = Game.getProvince(this.iProvinceID).getResourceID(); if (resourceID >= 0) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(Game.lang.get("Resource") + ": ", ((ResourcesManager.Resources)ResourcesManager.lResources.get(resourceID)).Name, resourceID, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Resource") + ": ", Game.lang.get("None"), Images.resourceNone, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEGATIVE)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  if (resourceID >= 0) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("MonthlyIncome") + ": ", "+" + CFG.getPrecision2(ResourcesManager.getMonthlyIncome(this.iProvinceID, resourceID), 100), Images.tax, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(" = " + Game.lang.get("Price") + " * " + Game.lang.get("ProductionEfficiency") + " %", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProductionEfficiency") + ": ", CFG.getPrecision2(ResourcesManager.getProductionEfficiency(this.iProvinceID) * 100.0F, 10) + "%", Images.goods, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(" = (" + CFG.getPrecision2(GameValues.production.BASE_PRODUCTION_EFFICIENCY * 100.0F, 100) + " + " + Game.lang.get("Economy") + " * " + CFG.getPrecision2(GameValues.production.PRODUCTION_EFFICIENCY_PER_ECONOMY * 100.0F, 100) + ") * " + Game.lang.get("Bonuses"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); if (Game.getCiv(Game.getProvince(this.iProvinceID).getCivID()).getCorruption() > 0.005F) { nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Corruption") + ": ", "-" + CFG.getPrecision2(Game.getCiv(Game.getProvince(this.iProvinceID).getCivID()).getCorruption() * 100.0F, 10) + "%", Images.corruption, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_NEGATIVE)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  if (!Game.getProvince(this.iProvinceID).haveACore(Game.getProvince(this.iProvinceID).getCivID())) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NonCoreProvince") + ":", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3)); nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(this.iProvinceID).getCivID(), CFG.PADDING, CFG.PADDING)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.core.BASE_INCOME_NON_CORE * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  if (Game.getProvince(this.iProvinceID).getReligion() != Game.getCiv(Game.getProvince(this.iProvinceID).getCivID()).getReligionID()) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DifferentReligion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3)); nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.religion.BASE_INCOME_DIFFERENT_RELIGION * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  }  this.menuElementHover = new MenuElement_Hover(nElements) { public int getMinPosX() { return InGame_ProvinceInfo.HOVER_POSX; } public void draw(SpriteBatch oSB, int nPosX, int nPosY) { nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2; super.draw(oSB, nPosX, nPosY); } }; } }); }  buttonY = 0; for (int m = 0, n = menuElements.size(); m < n; m++) { if (buttonY < ((MenuElement)menuElements.get(m)).getPosY() + ((MenuElement)menuElements.get(m)).getHeight() + CFG.PADDING) buttonY = ((MenuElement)menuElements.get(m)).getPosY() + ((MenuElement)menuElements.get(m)).getHeight() + CFG.PADDING;  }  if (Game.getCiv(Game.player.iCivID).getNukes() > 0) { menuElements.add(new TextIcon2_Nuke(Game.lang.get("Nuke"), Images.nuke, tempX, buttonY, statsRightW, ImageManager.getImage(Images.buildingsFrameSmall).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 4) { public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("DropAtomicBomb"), CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.nuke, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("AtomicBombs") + ": ", CFG.FONT_REGULAR)); nData.add(new MenuElement_HoverElement_Type_TextTitle("" + Game.getCiv(Game.player.iCivID).getNukes(), CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.nuke, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Population") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(Game.getAtomicBombCasualties(InGame_ProvinceInfo.iProvinceID) * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Images.population, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Economy") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(GameValues.atomic.ATOMIC_BOMB_ECONOMY * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Devastation") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.atomic.ATOMIC_BOMB_DEVASTATION * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Images.devastation, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Army") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(GameValues.atomic.ATOMIC_BOMB_ARMY * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if ((Game.getProvince(InGame_ProvinceInfo.iProvinceID)).provBonuses.CasualtiesNuclearAttacks != 0.0F) { nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CasualtiesFromNuclearAttacks") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2((Game.getProvince(InGame_ProvinceInfo.iProvinceID)).provBonuses.CasualtiesNuclearAttacks * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nData.add(new MenuElement_HoverElement_Type_Image(Images.nuke, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  this.menuElementHover = new MenuElement_Hover(nElements); } public void actionElement() { if (Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCivID() == Game.player.iCivID) { if (InGame_ProvinceInfo.atomicOwnOnceTimeInfo) { Game.menuManager.addToastInsufficient(Game.getProvince(InGame_ProvinceInfo.iProvinceID).getProvinceName() + ": ", Game.getCiv(Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCivID()).getCivName(), Images.nuke); InGame_ProvinceInfo.atomicOwnOnceTimeInfo = false; }  } else if (!DiplomacyManager.isAtWar(Game.player.iCivID, Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCivID())) { Game.menuManager.addToast_Error(Game.lang.get("AtPeace"), Images.peace); } else if (Game.getCiv(Game.player.iCivID).getNukes() > 0) { Game.dropAtomicBomb(Game.player.iCivID, InGame_ProvinceInfo.iProvinceID); this.menuElementHover = null; } else { Game.menuManager.addToastInsufficient(Game.lang.get("AtomicBombs") + ": ", "" + Game.getCiv(Game.player.iCivID).getNukes(), Images.nuke); }  } }); tempX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING; }  menuElements.add(new ButtonStatsRectIMG_Loot("", Images.loot, tempX, buttonY + ImageManager.getImage(Images.buildingsFrameSmall).getHeight(), statsRightW * 2 + CFG.PADDING, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ImageManager.getImage(Images.loot).getWidth(), iProvinceID) { public void actionElement() { if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_LOOT) { Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT); } else { Game.mapModes.setActiveViewID(Game.mapModes.MODE_LOOT); }  } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverLoot(InGame_ProvinceInfo.iProvinceID, true); } public void actionElementPPM() { InGame_MapModes.actionLoot(); } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_LOOT && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_LOOT_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_LOOT && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_LOOT_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); menuElements.add(new TextIcon2("" + CFG.getPrecision2((Game.getProvince(iProvinceID)).fProvinceValue, 10), Images.victoryPoints, tempX, buttonY, statsRightW, ImageManager.getImage(Images.buildingsFrameSmall).getHeight() - CFG.PADDING) { public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceValue") + ": ", CFG.getPrecision2((Game.getProvince(InGame_ProvinceInfo.iProvinceID)).fProvinceValue, 10), Images.victoryPoints, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BaseProvinceValue") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.province.PROVINCE_VALUE_BASE, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if ((Game.getProvince(InGame_ProvinceInfo.iProvinceID)).isCapital) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Capital") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.province.PROVINCE_VALUE_CAPITAL, 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Economy") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(Game.getProvince(InGame_ProvinceInfo.iProvinceID).getProvinceValue_Economy(), 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(" = min(" + Game.lang.get("Economy") + " * " + CFG.getPrecision2(GameValues.province.PROVINCE_VALUE_PER_ECONOMY, 1000) + ", " + CFG.getPrecision2(GameValues.province.PROVINCE_VALUE_PER_ECONOMY_MAX, 1000) + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GrowthRate") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(Game.getProvince(InGame_ProvinceInfo.iProvinceID).getProvinceValue_GrowthRate(), 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(" = min(" + Game.lang.get("GrowthRate") + " * " + CFG.getPrecision2(GameValues.province.PROVINCE_VALUE_PER_GROWTH_RATE, 1000) + ", " + CFG.getPrecision2(GameValues.province.PROVINCE_VALUE_PER_GROWTH_RATE_MAX, 1000) + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3)); nElements.add(new MenuElement_HoverElement(nData, false)); nData.clear(); if ((Game.getProvince(InGame_ProvinceInfo.iProvinceID)).wonderID >= 0) { nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Wonder") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(InGame_ProvinceInfo.iProvinceID).getWonderBuilt() ? ("+" + CFG.getPrecision2(GameValues.province.PROVINCE_VALUE_WONDER_BUILT, 10)) : "0", CFG.FONT_BOLD_SMALL, Colors.HOVER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  this.menuElementHover = new MenuElement_Hover(nElements) { public int getMinPosX() { return InGame_ProvinceInfo.HOVER_POSX; } public void draw(SpriteBatch oSB, int nPosX, int nPosY) { nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2; super.draw(oSB, nPosX, nPosY); } }; } public void actionElementPPM() { if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_PROVINCE_VALUE) this.menuElementHover = null;  } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_PROVINCE_VALUE && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_PROVINCE_VALUE_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_PROVINCE_VALUE && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_PROVINCE_VALUE_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); tempX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING; menuElements.add(new TextIcon2_Devastation("" + CFG.getPrecision2(Game.getProvince(iProvinceID).getDevastation() * 100.0F, 100) + "%", Images.devastation, tempX, buttonY, statsRightW, ImageManager.getImage(Images.buildingsFrameSmall).getHeight() - CFG.PADDING, iProvinceID) { public void actionElement() {} public void actionElementPPM() { InGame_MapModes.actionDevastation(); } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Devastation") + ": ", CFG.getPrecision2(Game.getProvince(this.iProvinceID).getDevastation() * 100.0F, 100) + "%", Images.devastation, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); if (Game.getProvince(this.iProvinceID).isOccupied()) { nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MonthlyChange") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getPrecision2(GameValues.siege.DEVASTATION_PER_MONTH_OCCUPIED * 100.0F, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.devastation, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); } else if (Game.getProvince(this.iProvinceID).getDevastation() > 5.0E-5F) { nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MonthlyChange") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getPrecision2(GameValues.siege.DEVASTATION_PER_MONTH_DEFAULT * 100.0F, 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.devastation, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); }  nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Max") + ": ", CFG.FONT_REGULAR_SMALL)); nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.siege.DEVASTATION_MAX * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_Image(Images.devastation, CFG.PADDING, CFG.PADDING)); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Devastation"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); this.menuElementHover = new MenuElement_Hover(nElements) { public int getMinPosX() { return InGame_ProvinceInfo.HOVER_POSX; } public void draw(SpriteBatch oSB, int nPosX, int nPosY) { nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2; super.draw(oSB, nPosX, nPosY); } }; } public void updateHovered() { super.updateHovered(); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_DEVASTATION && HoverManager.hoverTime + GameValues.mapModes.HOVER_TIME <= CFG.currentTimeMillis && getIsHovered() && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_DEFAULT) Game.mapModes.setActiveViewID(Game.mapModes.MODE_PROVINCE_DEVASTATION_HOVER);  } public void setIsHovered(boolean isHovered) { super.setIsHovered(isHovered); if (CFG.isDesktop() && GameValues.mapModes.PROVINCE_INFO_HOVER_DEVASTATION && !isHovered && Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_PROVINCE_DEVASTATION_HOVER) Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT);  } }); tempX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING; if ((Game.getProvince(iProvinceID)).wonderID >= 0) { tempX += CFG.PADDING; menuElements.add(new TextBGBot(((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(iProvinceID)).wonderID)).Name, -1, tempX, buttonY + CFG.PADDING + ImageManager.getImage(Images.wonderFrame).getHeight(), ImageManager.getImage(Images.wonderFrame).getWidth(), CFG.TEXT_HEIGHT + CFG.PADDING * 2) { public void actionElement() { if (Game.menuManager.getVisibleInGame_Wonder()) { Game.menuManager.setVisibleInGame_Wonder(false); } else { InGame_Wonder.iProvinceID = InGame_ProvinceInfo.iProvinceID; Game.menuManager.rebuildInGame_Wonder(); }  } public void buildElementHover() { if ((Game.getProvince(InGame_ProvinceInfo.iProvinceID)).wonderID >= 0) { this.menuElementHover = ButtonWonderProvince.getHoverWonder(InGame_ProvinceInfo.iProvinceID, (Game.getProvince(InGame_ProvinceInfo.iProvinceID)).wonderID, true); } else { this.menuElementHover = null; }  } protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) { try { if (Game.getProvince(InGame_ProvinceInfo.iProvinceID).getWonderBuilt()) { oSB.setColor(new Color(Colors.COLOR_GRADIENT_OVER_BLUE.r, Colors.COLOR_GRADIENT_OVER_BLUE.g, Colors.COLOR_GRADIENT_OVER_BLUE.b, 0.5F)); Renderer.drawBoxBOT(oSB, Images.statsRectBG, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F); oSB.setColor(new Color(Colors.COLOR_TEXT_MODIFIER_POSITIVE.r, Colors.COLOR_TEXT_MODIFIER_POSITIVE.g, Colors.COLOR_TEXT_MODIFIER_POSITIVE.b, 0.45F)); Images.gradientXY.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), false, true); oSB.setColor(Color.WHITE); } else { super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive); }  } catch (Exception ex) { CFG.exceptionStack(ex); }  } }); menuElements.add(new ButtonWonderProvince(tempX, buttonY + CFG.PADDING, (Game.getProvince(iProvinceID)).wonderID, iProvinceID) { public void actionElement() { if (Game.menuManager.getVisibleInGame_Wonder()) { if (InGame_Wonder.iProvinceID != this.iProvinceID) { InGame_Wonder.iProvinceID = this.iProvinceID; Game.menuManager.setVisibleInGame_Wonder(false); Game.menuManager.rebuildInGame_Wonder(); } else { Game.menuManager.setVisibleInGame_Wonder(false); }  } else { InGame_Wonder.iProvinceID = this.iProvinceID; Game.menuManager.rebuildInGame_Wonder(); }  } public void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) { oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 0.5F)); Renderer.drawBox(oSB, Images.statsRectBG, getPosX() - CFG.PADDING + iTranslateX, getPosY() - CFG.PADDING + iTranslateY, getWidth() + CFG.PADDING * 2, getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 4, 1.0F); oSB.setColor(Color.WHITE); super.drawButtonBG(oSB, iTranslateX, iTranslateY, isActive); } }); tempX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING * 2; }  InGame_ProvinceInfoBuildings.mPosX = tempX; InGame_ProvinceInfoBuildings.mPosY = buttonY; InGame_ProvinceInfoBuildings.mWidth = menuWidth - tempX - Images.boxTitleBORDERWIDTH - CFG.PADDING; if (Game.getProvince(iProvinceID).isOccupied() && Game.getProvinceData(iProvinceID).getOccupiedByCivID() < 0) { buttonY += ImageManager.getImage(Images.buildingsFrameSmall).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 4 + CFG.PADDING; int turnsLeft = Game.revolutionManager.declareIndependence_TurnsLeft(iProvinceID); menuElements.add(new ButtonStatsRectIMG_Bonuses2_Value(Game.lang.get("DaysX", turnsLeft) + ": ", Game.lang.get("Liberation"), Images.revolutionRisk, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - Images.boxTitleBORDERWIDTH, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ImageManager.getImage(Images.revolutionRisk).getWidth()) { int TurnID = Game_Calendar.TURN_ID; public String getTextToDraw() { if (this.TurnID != Game_Calendar.TURN_ID) if (Game.getProvince(InGame_ProvinceInfo.iProvinceID).isOccupied() && Game.getProvinceData(InGame_ProvinceInfo.iProvinceID).getOccupiedByCivID() < 0) { int turnsLeft = Game.revolutionManager.declareIndependence_TurnsLeft(InGame_ProvinceInfo.iProvinceID); setText(Game.lang.get("DaysX", turnsLeft) + ": "); this.TurnID = Game_Calendar.TURN_ID; } else { setText("---"); this.sText2 = ""; this.TurnID = Game_Calendar.TURN_ID; }   return super.getTextToDraw(); } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Revolt"), CFG.FONT_BOLD, Colors.HOVER_LEFT)); nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.rebelsFlag, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); this.menuElementHover = new MenuElement_Hover(nElements) { public int getMinPosX() { return InGame_ProvinceInfo.HOVER_POSX; } public void draw(SpriteBatch oSB, int nPosX, int nPosY) { nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2; super.draw(oSB, nPosX, nPosY); } }; } }); buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING; }  if (Game.getProvinceData9(iProvinceID).getColonizationStartedTurnID() >= 0) { buttonY += ImageManager.getImage(Images.buildingsFrameSmall).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 4 + CFG.PADDING; menuElements.add(new ButtonStatsRectIMG_Bonuses2_Value(Game.lang.get("SettlementProgress") + ": ", CFG.getPrecision2(ColonizationManager.getSettlementEstablishmentProgress(iProvinceID) * 100.0F, 10) + "%", Images.population, paddingLeft, buttonY, menuWidth - paddingLeft * 2 - Images.boxTitleBORDERWIDTH, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ImageManager.getImage(Images.population).getWidth()) { public String getTextToDraw() { if (this.iValue != (int)(ColonizationManager.getSettlementEstablishmentProgress(InGame_ProvinceInfo.iProvinceID) * 10000.0F)) { float tProgress = ColonizationManager.getSettlementEstablishmentProgress(InGame_ProvinceInfo.iProvinceID) * 100.0F; this.sText2 = CFG.getPrecision2(tProgress, 10) + "%"; Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD_SMALL), this.sText2); this.iTextBonusW = (int)Renderer.glyphLayout.width; this.iValue = (int)(tProgress * 10000.0F); }  return super.getTextToDraw(); } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SettlementProgress") + ": ", CFG.FONT_BOLD, Colors.HOVER_LEFT)); nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getPrecision2(ColonizationManager.getSettlementEstablishmentProgress(InGame_ProvinceInfo.iProvinceID) * 100.0F, 10) + "%", CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.population, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game_Calendar.getDate_ByTurnID(Math.max(Game.getProvinceData9(InGame_ProvinceInfo.iProvinceID).getColonizationStartedTurnID() + GameValues.colonization.COLONIZATION_TIME, Game_Calendar.TURN_ID + 1)), "", Images.time, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GrowthRate") + ": ", "+" + Game.getProvinceData9(InGame_ProvinceInfo.iProvinceID).getColonizationGrowthRateExtra() + "%", Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_POSITIVE)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); this.menuElementHover = new MenuElement_Hover(nElements) { public int getMinPosX() { return InGame_ProvinceInfo.HOVER_POSX; } public void draw(SpriteBatch oSB, int nPosX, int nPosY) { nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2; super.draw(oSB, nPosX, nPosY); } }; } }); buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING; }  } else { int tWidthIcons = (menuWidth - ImageManager.getImage(Images.terrainFrame).getWidth() - Images.boxTitleBORDERWIDTH - CFG.PADDING * 2 - CFG.PADDING * 4) / 4; int tHeightIcons = ImageManager.getImage(Images.terrainFrame).getHeight() - CFG.PADDING; int buttonX = ImageManager.getImage(Images.terrainFrame).getWidth() + CFG.PADDING; menuElements.add(new TextIcon2_ProvinceIncome(iProvinceID, "" + CFG.getPrecision2(Game.getProvince(iProvinceID).getProvinceIncome() - (Game.getProvince(iProvinceID)).fProvinceMaintenance, 100), Images.gold, buttonX, buttonY, tWidthIcons, tHeightIcons) { public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverProvinceIncome(this.iProvinceID, true); } public void actionElement() { if (Game.menuManager.getVisibleInGame_ProvinceBonuses()) { Game.menuManager.setVisibleInGame_ProvinceBonuses(false, false); } else { InGame_ProvinceBonuses.iProvinceID = this.iProvinceID; Game.menuManager.rebuildInGame_ProvinceBonuses(); Game.menuManager.setVisibleInGame_ProvinceBonuses(true, true); }  } }); buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING; menuElements.add(new TextIcon2_GrowthRate(iProvinceID, "" + CFG.getPrecision2(Game.getProvince(iProvinceID).getGrowthRateWithBonuses(), 10) + "%", Images.populationGrowth, buttonX, CFG.PADDING, tWidthIcons, tHeightIcons) { public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverPopulationGrowth(this.iProvinceID, true, true); } }); buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING; menuElements.add(new TextIcon2_Economy(iProvinceID, "" + CFG.getPrecision2(Game.getProvince(iProvinceID).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, buttonX, buttonY, tWidthIcons, tHeightIcons) { public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverEconomy(this.iProvinceID, true); } }); buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING; menuElements.add(new TextIcon_Resource(ResourcesManager.getResourceName(Game.getProvince(iProvinceID).getResourceID()), Game.getProvince(iProvinceID).getResourceID(), buttonX, buttonY, tWidthIcons, tHeightIcons) { public void actionElement() { if (Game.menuManager.getVisibleInGame_GoodsMarket()) { Game.menuManager.setVisibleInGame_GoodsMarket(false); } else { InGame_GoodsMarket.iActiveCivID = (Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCivID() > 0) ? Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCivID() : Game.player.iCivID; Game.menuManager.rebuildInGame_GoodsMarket(); }  } public void buildElementHover() { this.menuElementHover = InGame_ProvinceInfo.getHoverResource(InGame_ProvinceInfo.iProvinceID, this.resourceID, true); } }); buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING; buttonY = ((MenuElement)menuElements.get(0)).getPosY() + ((MenuElement)menuElements.get(0)).getHeight() + CFG.PADDING; menuElements.add(new Text_Desc3(Game.lang.get("ColonizationTutorialText") + " " + Game.lang.get("ThePopulationOfTheProvinceWillBeEqualToTheNumberOfSettlers"), paddingLeft, buttonY, menuWidth - paddingLeft * 2 - Images.boxTitleBORDERWIDTH, getSecondLineH() + CFG.PADDING + ImageManager.getImage(Images.buildingsFrameSmall).getHeight() + CFG.TEXT_HEIGHT + CFG.PADDING * 4) { public void actionElement() { if (ColonizationManager.establishSettlement(Game.player.iCivID, InGame_ProvinceInfo.iProvinceID, 0)) { InGame_Info.iCivID = Game.player.iCivID; InGame_Info.iCivID2 = 0; Game.menuManager.rebuildInGame_Info(Game.lang.get("SettlementEstablished") + ": " + Game.getProvince(InGame_ProvinceInfo.iProvinceID).getProvinceName(), Game.lang.get("Population") + ": " + CFG.getNumberWithSpaces("" + Game.getProvince(InGame_ProvinceInfo.iProvinceID).getPopulationTotal())); InGame_Info.imgID = Images.infoCrown; Game.menuManager.rebuildInGame_ProvinceInfo(true); }  } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); int numOfSettlers = ColonizationManager.getNumberOfSettlers(Game.player.iCivID, InGame_ProvinceInfo.iProvinceID); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("EstablishSettlement"), CFG.FONT_BOLD, (numOfSettlers > 0) ? Colors.HOVER_GOLD : Colors.COLOR_TEXT_MODIFIER_NEGATIVE)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.populationGrowth, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Settlers") + ": ", CFG.getNumberWithSpaces("" + numOfSettlers), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ThePopulationOfTheProvinceWillBeEqualToTheNumberOfSettlers"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Line()); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumNumberOfSettlers") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT)); nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + (((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE * GameValues.colonization.COLONIZATION_MAX_SETTLERS)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2)); nData.add(new MenuElement_HoverElement_Type_Image(Images.population, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); this.menuElementHover = new MenuElement_Hover(nElements) { public int getMinPosX() { return InGame_ProvinceInfo.HOVER_POSX; } public void draw(SpriteBatch oSB, int nPosX, int nPosY) { nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2; super.draw(oSB, nPosX, nPosY); } }; } }); if (GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD || (GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_PLAYER_TRIBAL && (Game.ideologiesManager.getIdeology(Game.getCiv(Game.player.iCivID).getIdeologyID())).TRIBAL)) { buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING; int c0W = (menuWidth - paddingLeft * 2 - Images.boxTitleBORDERWIDTH - CFG.PADDING) / 2; int buttonH = CFG.isDesktop() ? CFG.BUTTON_HEIGHT3 : CFG.BUTTON_HEIGHT2; menuElements.add(new ButtonStatsRectIMG_Bonuses2_Value(Game.lang.get("Cost") + ": ", "" + CFG.getPrecision2(GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_COST, 100), Images.gold, paddingLeft, buttonY, c0W, buttonH, ImageManager.getImage(Images.population).getWidth()) {  }); menuElements.add(new ButtonGame(Game.lang.get("EstablishSettlement"), CFG.FONT_REGULAR, -1, paddingLeft + c0W + CFG.PADDING, buttonY, c0W, buttonH, true) { public void actionElement() { if ((Game.getCiv(Game.player.iCivID)).fGold < GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_COST) { Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_COST, 100), Images.gold); } else if (ColonizationManager.establishSettlement_Gold(Game.player.iCivID, InGame_ProvinceInfo.iProvinceID)) { Game.menuManager.rebuildInGame_ProvinceInfo(true); }  } public void buildElementHover() { List<MenuElement_HoverElement> nElements = new ArrayList<>(); List<MenuElement_HoverElement_Type> nData = new ArrayList<>(); nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("EstablishSettlement"), CFG.FONT_BOLD, Colors.HOVER_GOLD)); nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.populationGrowth, CFG.PADDING, 0)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Settlers") + ": ", CFG.getNumberWithSpaces("" + GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_SETTLERS), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cost") + ": ", CFG.getPrecision2(GameValues.colonization.ALLOW_COLONIZATION_BY_SPENDING_GOLD_COST, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD)); nElements.add(new MenuElement_HoverElement(nData)); nData.clear(); this.menuElementHover = new MenuElement_Hover(nElements) { public int getMinPosX() { return InGame_ProvinceInfo.HOVER_POSX; } public void draw(SpriteBatch oSB, int nPosX, int nPosY) { nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2; super.draw(oSB, nPosX, nPosY); } }; } }); buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING; }  }  buttonY = 0; for (int j = 0, iSize = menuElements.size(); j < iSize; j++) { if (buttonY < ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING) buttonY = ((MenuElement)menuElements.get(j)).getPosY() + ((MenuElement)menuElements.get(j)).getHeight() + CFG.PADDING;  }  menuHeight = Math.max(menuHeight, buttonY); menuY = CFG.GAME_HEIGHT - menuHeight; InGame_ProvinceInfoBuildings.mPosY += menuY; menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight))); menuPosY = menuY; menuW = menuWidth; HOVER_POSX = menuX + menuWidth + Images.boxTitleBORDERWIDTH + CFG.PADDING; HOVER_POSY = menuY; initMenu((MenuTitle)new MenuTitleIMG_Flag_TextRight(Game.getProvince(iProvinceID).getProvinceName(), (Game.getProvince(iProvinceID).getWasteland() >= 0) ? Game.lang.get("Wasteland") : ((Game.getProvince(iProvinceID).getCivID() == 0) ? Game.lang.get("UncolonizedLand") : (Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCivName() + (Game.getProvince(iProvinceID).isOccupied() ? (" - " + Game.lang.get("OccupiedByX", (Game.getProvinceData(iProvinceID).getOccupiedByCivID() < 0) ? Game.lang.get("Rebels") : Game.getCiv(Game.getProvinceData(iProvinceID).getOccupiedByCivID()).getCivName())) : ""))), false, false, Images.title580, Game.mapCities.getProvinceCityTitle(iProvinceID)) { public int getFlagCivID() { return Game.getProvince(InGame_ProvinceInfo.iProvinceID).getCivID(); } public long getTime() { return InGame_ProvinceInfo.lTime2; } public void onHovered() { Game.menuManager.setOrderOfMenu_InGameProvinceInfo(); } public String getText2() { if (Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_RENAME_PROVINCE) return InGame_ProvinceInfo.renameProvince + Keyboard.getKeyboardVerticalLine();  return Game.getProvince(InGame_ProvinceInfo.iProvinceID).getProvinceName(); } public void action() { if (Keyboard.keyboardActionType != Keyboard.KeyboardActionType.INGAME_RENAME_PROVINCE) { if (!CFG.isDesktop() && !InGame_ProvinceInfo.this.confirmEditProvinceName) { InGame_ProvinceInfo.this.confirmEditProvinceName = true; Game.menuManager.addToastGold(Game.lang.get("Edit") + ": " + Game.lang.get("ProvinceName"), Images.provinces); } else { InGame_ProvinceInfo.renameProvince = Game.getProvince(InGame_ProvinceInfo.iProvinceID).getProvinceName(); Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.INGAME_RENAME_PROVINCE, Game.getProvince(InGame_ProvinceInfo.iProvinceID).getProvinceName()); Game.menuManager.addToastGold(Game.lang.get("ProvinceName") + ": " + Game.getProvince(InGame_ProvinceInfo.iProvinceID).getProvinceName(), Images.provinces); }  } else { Game.keyboard.hideKeyboard(); }  } }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/* 2033 */   } public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) { if (Game.iActiveProvince < 0) {
/* 2034 */       Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*      */       
/*      */       return;
/*      */     } 
/* 2038 */     aoc.kingdoms.lukasz.league.canals.StrategicCanalPopup.maybeOpenForProvince(iProvinceID);
/* 2039 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 2039 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/* 2040 */       iTranslateY += (int)(CFG.BUTTON_HEIGHT / 2.0F - (CFG.BUTTON_HEIGHT / 2) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*      */     } 
/*      */     
/* 2043 */     nTranslateX = iTranslateX;
/* 2044 */     nTranslateY = iTranslateY;
/*      */     
/* 2046 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 2047 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop580, Images.insideBot580);
/* 2048 */     ImageManager.getImage(this.imageOverID).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(this.imageOverID).getHeight()));
/*      */     
/* 2050 */     oSB.setColor(Color.WHITE);
/*      */     
/* 2052 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus); }
/*      */ 
/*      */   
/*      */   public static int getSecondLineH() {
/* 2056 */     return ImageManager.getImage(Images.terrainFrame).getHeight() - CFG.TEXT_HEIGHT - CFG.PADDING * 3;
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateLanguage() {
/* 2061 */     super.updateLanguage();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void actionCloseMenu() {
/* 2068 */     super.actionCloseMenu();
/*      */     
/* 2070 */     Game.gameActiveProvince.resetLastActiveProvince();
/* 2071 */     Game.setActiveProvinceID(-1);
/* 2072 */     Game.menuManager.setVisibleInGame_ProvinceInfo(false);
/*      */     
/* 2074 */     if (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_RENAME_PROVINCE) {
/* 2075 */       Game.keyboard.hideKeyboard();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void setVisible(boolean visible) {
/* 2081 */     if (!getVisible()) {
/* 2082 */       lTime = CFG.currentTimeMillis;
/* 2083 */       lTime2 = lTime;
/*      */     } 
/*      */     
/* 2086 */     if (Keyboard.keyboardMode && Keyboard.keyboardActionType == Keyboard.KeyboardActionType.INGAME_RENAME_PROVINCE) {
/* 2087 */       Game.keyboard.hideKeyboard();
/*      */     }
/*      */     
/* 2090 */     super.setVisible(visible);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean getVisible() {
/* 2095 */     return (super.getVisible() && Game.mapBG.getHideMenuZoomOut());
/*      */   }
/*      */ 
/*      */   
/*      */   public void onHovered() {
/* 2100 */     super.onHovered();
/*      */     
/* 2102 */     Game.menuManager.setOrderOfMenu_InGameProvinceInfo();
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverEconomy(int iProvinceID, boolean inProvinceInfo) {
/* 2106 */     return getHoverEconomy(iProvinceID, inProvinceInfo, true);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverEconomy(int iProvinceID, boolean inProvinceInfo, boolean showInvest) {
/*      */     try {
/* 2111 */       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2112 */       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */       
/* 2114 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(iProvinceID).getEconomyWithBonuses(), 100), Game_Calendar.IMG_ECONOMY, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2115 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2116 */       nData.clear();
/*      */       
/* 2118 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 2119 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2120 */       nData.clear();
/*      */       
/* 2122 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MonthlyIncome") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2123 */       nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(Game.getIncomeFromEconomy(iProvinceID), 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 2124 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2125 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2126 */       nData.clear();
/*      */       
/* 2128 */       nData.add(new MenuElement_HoverElement_Type_Text(" = " + Game.lang.get("Economy") + " * " + CFG.getPrecision2(GameValues.economy.INCOME_ECONOMY_PER_ECONOMY, 1000), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2129 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 2130 */       nData.clear();
/*      */       
/* 2132 */       if (Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCorruption() > 0.005F) {
/* 2133 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Corruption") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2134 */         nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCorruption() * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2135 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.corruption, CFG.PADDING, 0));
/* 2136 */         nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2137 */         nData.clear();
/*      */       } 
/*      */       
/* 2140 */       if (!Game.getProvince(iProvinceID).haveACore(Game.getProvince(iProvinceID).getCivID())) {
/* 2141 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NonCoreProvince") + ":", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2142 */         nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(iProvinceID).getCivID(), CFG.PADDING, CFG.PADDING));
/* 2143 */         nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.core.BASE_INCOME_NON_CORE * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2144 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2145 */         nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2146 */         nData.clear();
/*      */       } 
/*      */       
/* 2149 */       if (Game.getProvince(iProvinceID).getReligion() != Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getReligionID()) {
/* 2150 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DifferentReligion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2151 */         nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.religion.BASE_INCOME_DIFFERENT_RELIGION * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2152 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2153 */         nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2154 */         nData.clear();
/*      */       } 
/*      */       
/* 2157 */       if (Game.getProvince(iProvinceID).getDevastation() > 5.0E-5F) {
/* 2158 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Devastation") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2159 */         nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(iProvinceID).getDevastation() * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2160 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.devastation, CFG.PADDING, CFG.PADDING));
/* 2161 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceIncome") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2162 */         nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(Game.getProvince(iProvinceID).getDevastation() * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2163 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2164 */         nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2165 */         nData.clear();
/*      */       } 
/*      */       
/* 2168 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProductionEfficiency") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2169 */       nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(ResourcesManager.getProductionEfficiency_FromEconomy(iProvinceID) * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 2170 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, 0));
/* 2171 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2172 */       nData.clear();
/*      */       
/* 2174 */       nData.add(new MenuElement_HoverElement_Type_Text(" = " + Game.lang.get("Economy") + " * " + CFG.getPrecision2(GameValues.production.PRODUCTION_EFFICIENCY_PER_ECONOMY * 100.0F, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2175 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 2176 */       nData.clear();
/*      */       
/* 2178 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 2179 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2180 */       nData.clear();
/*      */       
/* 2182 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumEconomy") + ": ", CFG.FONT_REGULAR, !Game.canInvestInEconomy(iProvinceID) ? Colors.HOVER_LEFT : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 2183 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(Game.getMaxEconomy(iProvinceID), 100), CFG.FONT_BOLD, !Game.canInvestInEconomy(iProvinceID) ? Colors.HOVER_GOLD : Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 2184 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, CFG.PADDING));
/* 2185 */       nData.add(new MenuElement_HoverElement_Type_Text("[" + CFG.getPrecision2(Game.getProvince(iProvinceID).getEconomyWithBonuses() / Game.getMaxEconomy(iProvinceID) * 100.0F, 10) + "%]", CFG.FONT_REGULAR, Colors.HOVER_RIGHT3));
/* 2186 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2187 */       nData.clear();
/*      */       
/* 2189 */       nData.add(new MenuElement_HoverElement_Type_Text(" = " + Game.lang.get("GrowthRate") + " * " + CFG.getPrecision2(GameValues.economy.MAX_ECONOMY_GROWTH_RATE, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2190 */       nElements.add(new MenuElement_HoverElement(nData, Game.canInvestInEconomy(iProvinceID)));
/* 2191 */       nData.clear();
/*      */       
/* 2193 */       if ((Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID) && showInvest) {
/* 2194 */         if ((Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID) && (Game.getProvince(iProvinceID)).iProvinceInvestSize > 0) {
/* 2195 */           nData.add(new MenuElement_HoverElement_Type_Line());
/* 2196 */           nElements.add(new MenuElement_HoverElement(nData));
/* 2197 */           nData.clear();
/*      */           
/* 2199 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InvestProgress") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2200 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceInvestDaysLeft.get(0)).daysLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 2201 */           nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 2202 */           nData.add(new MenuElement_HoverElement_Type_Text("[" + CFG.getPrecision2((1.0F - ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceInvestDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceInvestDaysLeft.get(0)).investTime) * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2203 */           nElements.add(new MenuElement_HoverElement(nData));
/* 2204 */           nData.clear();
/*      */           
/* 2206 */           if ((Game.getProvince(iProvinceID)).iProvinceInvestSize > 1) {
/* 2207 */             int tDays = 0;
/*      */             
/* 2209 */             for (int i = 0; i < (Game.getProvince(iProvinceID)).iProvinceInvestSize; i++) {
/* 2210 */               tDays += ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceInvestDaysLeft.get(i)).daysLeft;
/*      */             }
/*      */             
/* 2213 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InQueue") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2214 */             nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game.getProvince(iProvinceID)).iProvinceInvestSize - 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*      */             
/* 2216 */             nData.add(new MenuElement_HoverElement_Type_Text(" [" + Game.lang.get("DaysX", tDays) + "]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2217 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 2218 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2219 */             nData.clear();
/*      */           } 
/*      */         } 
/*      */         
/* 2223 */         if (!Game.canInvestInEconomy(iProvinceID)) {
/*      */ 
/*      */ 
/*      */           
/* 2227 */           nData.add(new MenuElement_HoverElement_Type_Empty());
/* 2228 */           nElements.add(new MenuElement_HoverElement(nData));
/* 2229 */           nData.clear();
/*      */           
/* 2231 */           nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToInvestInEconomy"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2232 */           nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_ECONOMY_UP, CFG.PADDING, 0));
/* 2233 */           nElements.add(new MenuElement_HoverElement(nData));
/* 2234 */           nData.clear();
/*      */           
/* 2236 */           if (Game.getProvince(iProvinceID).getCivID() != Game.player.iCivID) {
/* 2237 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2238 */             nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(iProvinceID).getCivID(), CFG.PADDING, 0));
/* 2239 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.vassal, CFG.PADDING, 0));
/* 2240 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2241 */             nData.clear();
/*      */             
/* 2243 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 2244 */             nElements.add(new MenuElement_HoverElement(nData));
/* 2245 */             nData.clear();
/*      */           } 
/*      */           
/* 2248 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2249 */           nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getInvestCost(iProvinceID), 10), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2250 */           nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2251 */           nElements.add(new MenuElement_HoverElement(nData));
/* 2252 */           nData.clear();
/*      */           
/* 2254 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2255 */           nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getInvestCost_Legacy(iProvinceID), 10), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2256 */           nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 2257 */           nElements.add(new MenuElement_HoverElement(nData));
/* 2258 */           nData.clear();
/*      */           
/* 2260 */           nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(GameValues.economy.INVEST_COST, 10) + " + " + Game.lang.get("Economy") + " * " + CFG.getPrecision2(GameValues.economy.INVEST_COST_PER_ECONOMY, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2261 */           nElements.add(new MenuElement_HoverElement(nData, false));
/* 2262 */           nData.clear();
/*      */           
/* 2264 */           nData.add(new MenuElement_HoverElement_Type_Line());
/* 2265 */           nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2266 */           nData.clear();
/*      */           
/* 2268 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AfterXDays", Game.getInvestTime(Game.player.iCivID)) + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 2269 */           nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2270 */           nData.clear();
/*      */           
/* 2272 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Economy") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2273 */           nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(Game.getInvestEconomyGrowth(iProvinceID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2274 */           nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 2275 */           nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2276 */           nData.clear();
/*      */ 
/*      */ 
/*      */           
/* 2280 */           float tIncomeProduction = (ResourcesManager.getMonthlyIncome(iProvinceID, Game.getProvince(iProvinceID).getResourceID(), ResourcesManager.getProductionEfficiency(iProvinceID) + ResourcesManager.getProductionEfficiency_FromEconomy(Game.getInvestEconomyGrowth(iProvinceID))) - ResourcesManager.getMonthlyIncome(iProvinceID, Game.getProvince(iProvinceID).getResourceID(), ResourcesManager.getProductionEfficiency(iProvinceID))) / 100.0F;
/*      */           
/* 2282 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MonthlyIncome") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2283 */           nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(Game.getIncomeFromEconomy_Invest(iProvinceID) + tIncomeProduction, 1000), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2284 */           nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2285 */           nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2286 */           nData.clear();
/*      */           
/* 2288 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProductionEfficiency") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2289 */           nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(ResourcesManager.getProductionEfficiency_FromEconomy(Game.getInvestEconomyGrowth(iProvinceID)), 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2290 */           nData.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, 0));
/* 2291 */           nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2292 */           nData.clear();
/*      */           
/* 2294 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InvestmentPayoff") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2295 */           nData.add(new MenuElement_HoverElement_Type_Text("" + Game_Calendar.getNumOfDates_ByTurnID(Game_Calendar.TURN_ID + (int)(Game.getInvestCost(iProvinceID) / (Game.getIncomeFromEconomy_Invest(iProvinceID) + tIncomeProduction) * 30.0F)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2296 */           nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 2297 */           nElements.add(new MenuElement_HoverElement(nData));
/* 2298 */           nData.clear();
/*      */           
/* 2300 */           if (CFG.isDesktop()) {
/* 2301 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 2302 */             nElements.add(new MenuElement_HoverElement(nData, false));
/* 2303 */             nData.clear();
/*      */             
/* 2305 */             nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ShiftClickToInvestXTimes", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2306 */             nElements.add(new MenuElement_HoverElement(nData, false));
/* 2307 */             nData.clear();
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/* 2312 */       if (inProvinceInfo) {
/* 2313 */         return new MenuElement_Hover(nElements)
/*      */           {
/*      */             public int getMinPosX() {
/* 2316 */               return InGame_ProvinceInfo.HOVER_POSX;
/*      */             }
/*      */ 
/*      */             
/*      */             public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 2321 */               nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 2322 */               super.draw(oSB, nPosX, nPosY);
/*      */             }
/*      */           };
/*      */       }
/*      */       
/* 2327 */       return new MenuElement_Hover(nElements);
/* 2328 */     } catch (Exception ex) {
/* 2329 */       CFG.exceptionStack(ex);
/*      */ 
/*      */       
/* 2332 */       return null;
/*      */     } 
/*      */   }
/*      */   public static MenuElement_Hover getHoverResource(int iProvinceID, int resourceID, boolean inProvinceInfo) {
/* 2336 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2337 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 2339 */     if (resourceID >= 0) {
/* 2340 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonusResource(Game.lang.get("Resource") + ": ", ((ResourcesManager.Resources)ResourcesManager.lResources.get(resourceID)).Name, resourceID, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2341 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2342 */       nData.clear();
/*      */     } else {
/*      */       
/* 2345 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Resource") + ": ", Game.lang.get("None"), Images.resourceNone, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 2346 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2347 */       nData.clear();
/*      */     } 
/*      */     
/* 2350 */     if (resourceID >= 0)
/*      */     {
/* 2352 */       if (!Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getTechResearched(((ResourcesManager.Resources)ResourcesManager.lResources.get(resourceID)).RequiredTechID)) {
/* 2353 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 2354 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2355 */         nData.clear();
/*      */         
/* 2357 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RequiredTechnology") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2358 */         nData.add(new MenuElement_HoverElement_Type_Text("" + ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(resourceID)).RequiredTechID)).Name, CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 2359 */         nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_TECHNOLOGY, CFG.PADDING, 0));
/* 2360 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2361 */         nData.clear();
/*      */       } else {
/*      */         
/* 2364 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Price") + ": ", "" + CFG.getPrecision2(ResourcesManager.getPrice(resourceID), 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2365 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2366 */         nData.clear();
/*      */         
/* 2368 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 2369 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2370 */         nData.clear();
/*      */         
/* 2372 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MonthlyIncome") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2373 */         nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(ResourcesManager.getMonthlyIncome(iProvinceID, resourceID), 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 2374 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.tax, CFG.PADDING, 0));
/* 2375 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2376 */         nData.clear();
/*      */         
/* 2378 */         nData.add(new MenuElement_HoverElement_Type_Text(" = " + Game.lang.get("Price") + " * " + Game.lang.get("ProductionEfficiency") + " %", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2379 */         nElements.add(new MenuElement_HoverElement(nData, false));
/* 2380 */         nData.clear();
/*      */         
/* 2382 */         if (Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCorruption() > 0.005F) {
/* 2383 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Corruption") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2384 */           nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCorruption() * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2385 */           nData.add(new MenuElement_HoverElement_Type_Image(Images.corruption, CFG.PADDING, 0));
/* 2386 */           nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2387 */           nData.clear();
/*      */         } 
/*      */         
/* 2390 */         if (!Game.getProvince(iProvinceID).haveACore(Game.getProvince(iProvinceID).getCivID())) {
/* 2391 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NonCoreProvince") + ":", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2392 */           nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(iProvinceID).getCivID(), CFG.PADDING, CFG.PADDING));
/* 2393 */           nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.core.BASE_INCOME_NON_CORE * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2394 */           nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2395 */           nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2396 */           nData.clear();
/*      */         } 
/*      */         
/* 2399 */         if (Game.getProvince(iProvinceID).getReligion() != Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getReligionID()) {
/* 2400 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DifferentReligion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2401 */           nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.religion.BASE_INCOME_DIFFERENT_RELIGION * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2402 */           nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2403 */           nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2404 */           nData.clear();
/*      */         } 
/*      */         
/* 2407 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Production") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2408 */         nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(ResourcesManager.getProducedGoods(iProvinceID), 10), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 2409 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2410 */         nData.clear();
/*      */         
/* 2412 */         nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(GameValues.production.BASE_PRODUCTION, 100) + " + " + Game.lang.get("Economy") + " * " + CFG.getPrecision2(GameValues.production.GOODS_PRODUCED_PER_ECONOMY, 100) + " * " + Game.lang.get("ProductionEfficiency") + " %", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2413 */         nElements.add(new MenuElement_HoverElement(nData, false));
/* 2414 */         nData.clear();
/*      */         
/* 2416 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 2417 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2418 */         nData.clear();
/*      */         
/* 2420 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProductionEfficiency") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2421 */         nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(ResourcesManager.getProductionEfficiency(iProvinceID) * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 2422 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, 0));
/* 2423 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2424 */         nData.clear();
/*      */         
/* 2426 */         nData.add(new MenuElement_HoverElement_Type_Text(" = (" + CFG.getPrecision2(GameValues.production.BASE_PRODUCTION_EFFICIENCY * 100.0F, 100) + " + " + Game.lang.get("Economy") + " * " + CFG.getPrecision2(GameValues.production.PRODUCTION_EFFICIENCY_PER_ECONOMY * 100.0F, 100) + ") * " + Game.lang.get("Bonuses"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2427 */         nElements.add(new MenuElement_HoverElement(nData, false));
/* 2428 */         nData.clear();
/*      */         
/* 2430 */         if (((Integer)ResourcesManager.worldResourcesProduced.get(resourceID)).intValue() > 0) {
/* 2431 */           nData.add(new MenuElement_HoverElement_Type_Line());
/* 2432 */           nElements.add(new MenuElement_HoverElement(nData));
/* 2433 */           nData.clear();
/*      */           
/* 2435 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LargestProducer") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 2436 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(((Integer)ResourcesManager.worldResources_LargestProducer.get(resourceID)).intValue()).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2437 */           nData.add(new MenuElement_HoverElement_Type_Flag(((Integer)ResourcesManager.worldResources_LargestProducer.get(resourceID)).intValue(), CFG.PADDING, CFG.PADDING));
/* 2438 */           nElements.add(new MenuElement_HoverElement(nData));
/* 2439 */           nData.clear();
/*      */           
/* 2441 */           InGame_Goods.BonusText bonusText = InGame_Goods.getBonusText(resourceID);
/*      */           
/* 2443 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Bonus") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 2444 */           nData.add(new MenuElement_HoverElement_Type_Text(bonusText.bonusText, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 2445 */           nData.add(new MenuElement_HoverElement_Type_Text(bonusText.bonusText2, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 2446 */           nData.add(new MenuElement_HoverElement_Type_Image(bonusText.bonusIMGID, CFG.PADDING, 0));
/* 2447 */           nElements.add(new MenuElement_HoverElement(nData));
/* 2448 */           nData.clear();
/*      */         } 
/*      */ 
/*      */         
/* 2452 */         if (((ResourcesManager.Resources)ResourcesManager.lResources.get(resourceID)).uniqueBuildingID >= 0) {
/* 2453 */           nData.add(new MenuElement_HoverElement_Type_Line());
/* 2454 */           nElements.add(new MenuElement_HoverElement(nData));
/* 2455 */           nData.clear();
/*      */           
/* 2457 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("UniqueBuilding") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 2458 */           nData.add(new MenuElement_HoverElement_Type_Text("" + ((BuildingsManager.Buildings)BuildingsManager.buildings.get(((ResourcesManager.Resources)ResourcesManager.lResources.get(resourceID)).uniqueBuildingID)).Name[0], CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2459 */           nData.add(new MenuElement_HoverElement_Type_Resource(resourceID, CFG.PADDING, 0));
/* 2460 */           nElements.add(new MenuElement_HoverElement(nData));
/* 2461 */           nData.clear();
/*      */         } 
/*      */         
/* 2464 */         nData.add(new MenuElement_HoverElement_Type_Text(ResourcesManager.getResourceGroupName(((ResourcesManager.Resources)ResourcesManager.lResources.get(resourceID)).GroupID), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2465 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, 0));
/* 2466 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2467 */         nData.clear();
/*      */       } 
/*      */     }
/*      */     
/* 2471 */     if (inProvinceInfo) {
/* 2472 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 2473 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2474 */       nData.clear();
/*      */       
/* 2476 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ProducedGoods"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 2477 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.goods, CFG.PADDING, 0));
/* 2478 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2479 */       nData.clear();
/*      */       
/* 2481 */       return new MenuElement_Hover(nElements, true)
/*      */         {
/*      */           public int getMinPosX() {
/* 2484 */             return InGame_ProvinceInfo.HOVER_POSX;
/*      */           }
/*      */ 
/*      */           
/*      */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 2489 */             nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 2490 */             super.draw(oSB, nPosX, nPosY);
/*      */           }
/*      */         };
/*      */     } 
/*      */     
/* 2495 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverTaxEfficiency(int iProvinceID, boolean inProvinceInfo) {
/* 2499 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2500 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 2502 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxEfficiency") + ": ", CFG.getPrecision2(Game.getProvinceTaxEfficiency(iProvinceID), 100) + "%", Images.tax, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2503 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2504 */     nData.clear();
/*      */     
/* 2506 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getProvince(iProvinceID).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2507 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2508 */     nData.clear();
/*      */     
/* 2510 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 2511 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2512 */     nData.clear();
/*      */     
/* 2514 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MonthlyIncomeTaxation") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2515 */     nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(Game.getIncomePopulationTaxation(iProvinceID), 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 2516 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2517 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2518 */     nData.clear();
/*      */ 
/*      */     
/* 2521 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(" = " + GameValues.tax.BASE_INCOME_POPULATION_INCOME + " + (min(" + Game.lang.get("Population") + ", " + GameValues.tax.TAX_EFFICIENCY_MAX_POPULATION + ") / " + CFG.getPrecision2(GameValues.tax.TAX_EFFICIENCY_POPULATION_DIVIDE, 10) + ") * " + Game.lang.get("TaxEfficiency") + " %", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2522 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 2523 */     nData.clear();
/*      */     
/* 2525 */     if (Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCorruption() > 0.005F) {
/* 2526 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Corruption") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2527 */       nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCorruption() * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2528 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.corruption, CFG.PADDING, 0));
/* 2529 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2530 */       nData.clear();
/*      */     } 
/*      */     
/* 2533 */     if (!Game.getProvince(iProvinceID).haveACore(Game.getProvince(iProvinceID).getCivID())) {
/* 2534 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NonCoreProvince") + ":", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2535 */       nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(iProvinceID).getCivID(), CFG.PADDING, CFG.PADDING));
/* 2536 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.core.BASE_INCOME_NON_CORE * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2537 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2538 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2539 */       nData.clear();
/*      */     } 
/*      */     
/* 2542 */     if (Game.getProvince(iProvinceID).getReligion() != Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getReligionID()) {
/* 2543 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DifferentReligion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2544 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.religion.BASE_INCOME_DIFFERENT_RELIGION * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2545 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2546 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2547 */       nData.clear();
/*      */     } 
/*      */     
/* 2550 */     if (Game.getProvince(iProvinceID).getDevastation() > 1.0E-4F) {
/* 2551 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Devastation") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2552 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(iProvinceID).getDevastation() * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2553 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.devastation, CFG.PADDING, CFG.PADDING));
/* 2554 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceIncome") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2555 */       nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(Game.getProvince(iProvinceID).getDevastation() * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2556 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2557 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2558 */       nData.clear();
/*      */     } 
/*      */     
/* 2561 */     if (Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID) {
/* 2562 */       if ((Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID) && (Game.getProvince(iProvinceID)).iProvinceIncreaseTaxEfficiencySize > 0) {
/* 2563 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 2564 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2565 */         nData.clear();
/*      */         
/* 2567 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Progress") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2568 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceIncreasTaxEfficiencyDaysLeft.get(0)).daysLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 2569 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 2570 */         nData.add(new MenuElement_HoverElement_Type_Text("[" + CFG.getPrecision2((1.0F - ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceIncreasTaxEfficiencyDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceIncreasTaxEfficiencyDaysLeft.get(0)).investTime) * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2571 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2572 */         nData.clear();
/*      */         
/* 2574 */         if ((Game.getProvince(iProvinceID)).iProvinceIncreaseTaxEfficiencySize > 1) {
/* 2575 */           int tDays = 0;
/*      */           
/* 2577 */           for (int i = 0; i < (Game.getProvince(iProvinceID)).iProvinceIncreaseTaxEfficiencySize; i++) {
/* 2578 */             tDays += ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceIncreasTaxEfficiencyDaysLeft.get(i)).daysLeft;
/*      */           }
/*      */           
/* 2581 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InQueue") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2582 */           nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game.getProvince(iProvinceID)).iProvinceIncreaseTaxEfficiencySize - 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*      */           
/* 2584 */           nData.add(new MenuElement_HoverElement_Type_Text(" [" + Game.lang.get("DaysX", tDays) + "]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2585 */           nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 2586 */           nElements.add(new MenuElement_HoverElement(nData));
/* 2587 */           nData.clear();
/*      */         } 
/*      */       } 
/*      */       
/* 2591 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 2592 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2593 */       nData.clear();
/*      */       
/* 2595 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToIncreaseLocalTaxEfficiency"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2596 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.taxUp, CFG.PADDING, 0));
/* 2597 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2598 */       nData.clear();
/*      */       
/* 2600 */       if (Game.getProvince(iProvinceID).getCivID() != Game.player.iCivID) {
/* 2601 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2602 */         nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(iProvinceID).getCivID(), CFG.PADDING, 0));
/* 2603 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.vassal, CFG.PADDING, 0));
/* 2604 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2605 */         nData.clear();
/*      */         
/* 2607 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 2608 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2609 */         nData.clear();
/*      */       } 
/*      */       
/* 2612 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2613 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(iProvinceID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2614 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2615 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2616 */       nData.clear();
/*      */       
/* 2618 */       nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(GameValues.tax.INCREASE_TAX_EFFICIENCY_COST, 10) + " + " + Game.lang.get("TaxEfficiency") + " * " + CFG.getPrecision2(GameValues.tax.INCREASE_TAX_EFFICIENCY_COST_PER_TAX_EFFICIENCY, 10), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2619 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 2620 */       nData.clear();
/*      */       
/* 2622 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2623 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(iProvinceID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2624 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 2625 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2626 */       nData.clear();
/*      */       
/* 2628 */       nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(GameValues.tax.INCREASE_TAX_EFFICIENCY_COST_LEGACY, 10) + " + " + Game.lang.get("TaxEfficiency") + " * " + CFG.getPrecision2(GameValues.tax.INCREASE_TAX_EFFICIENCY_COST_LEGACY_PER_TAX, 10), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2629 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 2630 */       nData.clear();
/*      */       
/* 2632 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 2633 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2634 */       nData.clear();
/*      */       
/* 2636 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AfterXDays", Game.getIncreasTaxEfficiencyTime(Game.player.iCivID)) + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 2637 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2638 */       nData.clear();
/*      */       
/* 2640 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TaxEfficiency") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2641 */       nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.tax.INCREASE_TAX_EFFICIENCY_GROWTH, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2642 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.tax, CFG.PADDING, 0));
/* 2643 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2644 */       nData.clear();
/*      */       
/* 2646 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MonthlyIncomeTaxation") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2647 */       nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(Game.getIncomePopulationTaxation_Invest(iProvinceID), 1000), CFG.FONT_REGULAR_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 2648 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2649 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2650 */       nData.clear();
/*      */       
/* 2652 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InvestmentPayoff") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2653 */       nData.add(new MenuElement_HoverElement_Type_Text("" + Game_Calendar.getNumOfDates_ByTurnID(Game_Calendar.TURN_ID + (int)(Game.getIncreaseTaxEfficiencyCost(iProvinceID) / Game.getIncomePopulationTaxation_Invest(iProvinceID) * 30.0F)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2654 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 2655 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2656 */       nData.clear();
/*      */ 
/*      */       
/* 2659 */       if (CFG.isDesktop()) {
/* 2660 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 2661 */         nElements.add(new MenuElement_HoverElement(nData, false));
/* 2662 */         nData.clear();
/*      */         
/* 2664 */         nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ShiftClickToIncreaseTaxationEfficiencyXTimes", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2665 */         nElements.add(new MenuElement_HoverElement(nData, false));
/* 2666 */         nData.clear();
/*      */       } 
/*      */     } 
/*      */     
/* 2670 */     if (inProvinceInfo) {
/* 2671 */       return new MenuElement_Hover(nElements)
/*      */         {
/*      */           public int getMinPosX() {
/* 2674 */             return InGame_ProvinceInfo.HOVER_POSX;
/*      */           }
/*      */ 
/*      */           
/*      */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 2679 */             nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 2680 */             super.draw(oSB, nPosX, nPosY);
/*      */           }
/*      */         };
/*      */     }
/*      */     
/* 2685 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverPopulation(int iProvinceID, boolean inProvinceInfo) {
/* 2689 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2690 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 2692 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", "" + CFG.getNumberWithSpaces("" + Game.getProvince(iProvinceID).getPopulationTotal()), Images.population, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2693 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2694 */     nData.clear();
/*      */     
/* 2696 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 2697 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2698 */     nData.clear();
/*      */     
/* 2700 */     for (int i = 0; i < Game.getProvince(iProvinceID).getPopulationSize(); i++) {
/* 2701 */       nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(iProvinceID).getPopulationCivID(i), 0, CFG.PADDING));
/* 2702 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + Game.getProvince(iProvinceID).getPopulationID(i)), CFG.FONT_BOLD_SMALL, Colors.COLOR_POPULATION));
/* 2703 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.population, CFG.PADDING, CFG.PADDING));
/* 2704 */       nData.add(new MenuElement_HoverElement_Type_Text("[" + CFG.getPrecision2(Game.getProvince(iProvinceID).getPopulationID(i) / Game.getProvince(iProvinceID).getPopulationTotal() * 100.0F, 100) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2705 */       nData.add(new MenuElement_HoverElement_Type_Text(" " + Game.getCiv(Game.getProvince(iProvinceID).getPopulationCivID(i)).getCivName(), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2706 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2707 */       nData.clear();
/*      */     } 
/*      */     
/* 2710 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 2711 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2712 */     nData.clear();
/*      */     
/* 2714 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PopulationGrowth") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2715 */     nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2((int)Math.max(1.0F, ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).POPULATION_GROWTH_PER_MONTH * Game.getProvince(iProvinceID).getGrowthRateWithBonuses() / 100.0F), 1), CFG.FONT_BOLD_SMALL, Colors.COLOR_POPULATION));
/* 2716 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.population, CFG.PADDING, CFG.PADDING));
/* 2717 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", GameValues.gameUpdate.GAME_UPDATE_POPULATION_STEPS * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).GAME_DAYS_PER_TURN), CFG.FONT_REGULAR_SMALL));
/* 2718 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 2719 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2720 */     nData.clear();
/*      */     
/* 2722 */     nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).POPULATION_GROWTH_PER_MONTH, 10) + " * " + Game.lang.get("GrowthRate") + " %", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2723 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 2724 */     nData.clear();
/*      */     
/* 2726 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("GrowthRate") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2727 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(iProvinceID).getGrowthRateWithBonuses(), 1) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2728 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 2729 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2730 */     nData.clear();
/*      */     
/* 2732 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 2733 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2734 */     nData.clear();
/*      */ 
/*      */     
/* 2737 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ThePopulationWillSlowlyAssimilateIfTheCivilizationHasACore"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2738 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2739 */     nData.clear();
/*      */     
/* 2741 */     if (inProvinceInfo) {
/* 2742 */       return new MenuElement_Hover(nElements)
/*      */         {
/*      */           public int getMinPosX() {
/* 2745 */             return InGame_ProvinceInfo.HOVER_POSX;
/*      */           }
/*      */ 
/*      */           
/*      */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 2750 */             nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 2751 */             super.draw(oSB, nPosX, nPosY);
/*      */           }
/*      */         };
/*      */     }
/*      */     
/* 2756 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverManpower(int iProvinceID, boolean inProvinceInfo, boolean showInvest) {
/* 2760 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2761 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 2763 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("LocalManpowerLevel") + ": ", "" + CFG.getPrecision2(Game.getProvince(iProvinceID).getManpower(), 100), Game_Calendar.IMG_MANPOWER, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2764 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2765 */     nData.clear();
/*      */     
/* 2767 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 2768 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2769 */     nData.clear();
/*      */     
/* 2771 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumManpower") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2772 */     nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(Game.getManpowerMaxFromProvinceManpowerLvl(iProvinceID), 1), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 2773 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 2774 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2775 */     nData.clear();
/*      */     
/* 2777 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(" = " + Game.lang.get("LocalManpowerLevel") + " * " + CFG.getPrecision2(GameValues.manpower.MANPOWER_MAX_PER_PROVINCE_MANPOWER_LVL, 100) + " * min(" + Game.lang.get("GrowthRate") + ", " + GameValues.manpower.MANPOWER_MAX_PER_PROVINCE_MAX_GROWTH_RATE + ") %", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2778 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 2779 */     nData.clear();
/*      */     
/* 2781 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ManpowerPerMonth") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2782 */     nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(Game.getManpowerFromProvincePerMonth_Info(iProvinceID), 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 2783 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 2784 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2785 */     nData.clear();
/*      */     
/* 2787 */     nData.add(new MenuElement_HoverElement_Type_Text(" = " + Game.lang.get("MaximumManpower") + " / " + Game.lang.get("MonthsX", (int)GameValues.manpower.MANPOWER_FULL_RECOVERY_MONTHS), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2788 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 2789 */     nData.clear();
/*      */     
/* 2791 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceDefense") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2792 */     nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(Game.getProvince(iProvinceID).getFortDefense_Manpower(), 100), CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 2793 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_FORT_DEFENSE, CFG.PADDING, 0));
/* 2794 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2795 */     nData.clear();
/*      */     
/* 2797 */     nData.add(new MenuElement_HoverElement_Type_Text(" = " + Game.lang.get("LocalManpowerLevel") + " * " + CFG.getPrecision2(GameValues.siege.SIEGE_FORT_DEFENSE_PER_MANPOWER_LVL, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2798 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 2799 */     nData.clear();
/*      */     
/* 2801 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LocalGrowthRate") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2802 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(iProvinceID).getGrowthRateWithBonuses(), 1) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2803 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 2804 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2805 */     nData.clear();
/*      */     
/* 2807 */     if (!Game.getProvince(iProvinceID).haveACore(Game.getProvince(iProvinceID).getCivID())) {
/* 2808 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NonCoreProvince") + ":", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2809 */       nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(iProvinceID).getCivID(), CFG.PADDING, CFG.PADDING));
/* 2810 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.manpower.MANPOWER_MAX_NON_CORE * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2811 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 2812 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2813 */       nData.clear();
/*      */     } 
/*      */     
/* 2816 */     if (Game.getProvince(iProvinceID).getReligion() != Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getReligionID()) {
/* 2817 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DifferentReligion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2818 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.manpower.MANPOWER_MAX_DIFFERENT_RELIGION * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 2819 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 2820 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2821 */       nData.clear();
/*      */     } 
/*      */     
/* 2824 */     if (showInvest && (Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID)) {
/* 2825 */       if ((Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID) && (Game.getProvince(iProvinceID)).iProvinceIncreaseManpowerSize > 0) {
/* 2826 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 2827 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2828 */         nData.clear();
/*      */         
/* 2830 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Progress") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2831 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceIncreaseManpowerDaysLeft.get(0)).daysLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 2832 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 2833 */         nData.add(new MenuElement_HoverElement_Type_Text("[" + CFG.getPrecision2((1.0F - ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceIncreaseManpowerDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceIncreaseManpowerDaysLeft.get(0)).investTime) * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2834 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2835 */         nData.clear();
/*      */         
/* 2837 */         if ((Game.getProvince(iProvinceID)).iProvinceIncreaseManpowerSize > 1) {
/* 2838 */           int tDays = 0;
/*      */           
/* 2840 */           for (int i = 0; i < (Game.getProvince(iProvinceID)).iProvinceIncreaseManpowerSize; i++) {
/* 2841 */             tDays += ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceIncreaseManpowerDaysLeft.get(i)).daysLeft;
/*      */           }
/*      */           
/* 2844 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InQueue") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2845 */           nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game.getProvince(iProvinceID)).iProvinceIncreaseManpowerSize - 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*      */           
/* 2847 */           nData.add(new MenuElement_HoverElement_Type_Text(" [" + Game.lang.get("DaysX", tDays) + "]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2848 */           nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 2849 */           nElements.add(new MenuElement_HoverElement(nData));
/* 2850 */           nData.clear();
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/* 2855 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 2856 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2857 */       nData.clear();
/*      */       
/* 2859 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToIncreaseManpower"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2860 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 2861 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2862 */       nData.clear();
/*      */       
/* 2864 */       if (Game.getProvince(iProvinceID).getCivID() != Game.player.iCivID) {
/* 2865 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2866 */         nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(iProvinceID).getCivID(), CFG.PADDING, 0));
/* 2867 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.vassal, CFG.PADDING, 0));
/* 2868 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2869 */         nData.clear();
/*      */         
/* 2871 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 2872 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2873 */         nData.clear();
/*      */       } 
/*      */       
/* 2876 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2877 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getIncreaseManpowerCost(iProvinceID), 10), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2878 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 2879 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2880 */       nData.clear();
/*      */       
/* 2882 */       nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(GameValues.manpower.INCREASE_MANPOWER_COST, 10) + " + " + Game.lang.get("Manpower") + " * " + CFG.getPrecision2(GameValues.manpower.INCREASE_MANPOWER_COST_PER_LEVEL, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2883 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 2884 */       nData.clear();
/*      */       
/* 2886 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2887 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(iProvinceID), 10), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2888 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 2889 */       nElements.add(new MenuElement_HoverElement(nData));
/* 2890 */       nData.clear();
/*      */       
/* 2892 */       nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(GameValues.manpower.INCREASE_MANPOWER_COST_LEGACY, 100) + " + " + Game.lang.get("Manpower") + " * " + CFG.getPrecision2(GameValues.manpower.INCREASE_MANPOWER_COST_LEGACY_PER_LEVEL, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2893 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 2894 */       nData.clear();
/*      */       
/* 2896 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 2897 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2898 */       nData.clear();
/*      */       
/* 2900 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AfterXDays", Game.getIncreseManpowerTime(Game.player.iCivID)) + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 2901 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2902 */       nData.clear();
/*      */       
/* 2904 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LocalManpowerLevel") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2905 */       nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.manpower.INCREASE_MANPOWER_GROWTH, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2906 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 2907 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2908 */       nData.clear();
/*      */       
/* 2910 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumManpower") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2911 */       nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(Game.getIncreseManpower_MaximumManpowerInfo(iProvinceID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2912 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 2913 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2914 */       nData.clear();
/*      */       
/* 2916 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ManpowerPerMonth") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2917 */       nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(Game.getIncreseManpower_ManpowerPerMonthInfo(iProvinceID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2918 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 2919 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2920 */       nData.clear();
/*      */       
/* 2922 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceDefense") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 2923 */       nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.siege.SIEGE_FORT_DEFENSE_PER_MANPOWER_LVL, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2924 */       nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_FORT_DEFENSE, CFG.PADDING, 0));
/* 2925 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2926 */       nData.clear();
/*      */       
/* 2928 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 2929 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2930 */       nData.clear();
/*      */       
/* 2932 */       nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("TipForBestResultsIncreaseManpowerInProvincesWithHighestGrowthRateOfPopulation"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 2933 */       nElements.add(new MenuElement_HoverElement(nData, !inProvinceInfo));
/* 2934 */       nData.clear();
/*      */       
/* 2936 */       if (CFG.isDesktop()) {
/* 2937 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 2938 */         nElements.add(new MenuElement_HoverElement(nData, false));
/* 2939 */         nData.clear();
/*      */         
/* 2941 */         nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ShiftClickToIncreaseManpowerXTimes", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 2942 */         nElements.add(new MenuElement_HoverElement(nData, false));
/* 2943 */         nData.clear();
/*      */       } 
/*      */     } 
/*      */     
/* 2947 */     if (inProvinceInfo) {
/* 2948 */       return new MenuElement_Hover(nElements)
/*      */         {
/*      */           public int getMinPosX() {
/* 2951 */             return InGame_ProvinceInfo.HOVER_POSX;
/*      */           }
/*      */ 
/*      */           
/*      */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 2956 */             nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 2957 */             super.draw(oSB, nPosX, nPosY);
/*      */           }
/*      */         };
/*      */     }
/*      */     
/* 2962 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverReligion(int iProvinceID, boolean inProvinceInfo, boolean showInvest) {
/* 2966 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 2967 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 2969 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonusReligion(Game.lang.get("Religion") + ": ", (Game.religionManager.getReligion(Game.getProvince(iProvinceID).getReligion())).Name, Game.getProvince(iProvinceID).getReligion(), CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 2970 */     nElements.add(new MenuElement_HoverElement(nData));
/* 2971 */     nData.clear();
/*      */     
/*      */     try {
/* 2974 */       if ((Game.getProvince(iProvinceID)).religionConversion != null) {
/* 2975 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 2976 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2977 */         nData.clear();
/*      */         
/* 2979 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ReligionConversionProgress") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2980 */         nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2((1.0F - (Game.getProvince(iProvinceID)).religionConversion.daysLeft / (Game.getProvince(iProvinceID)).religionConversion.investTime) * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 2981 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2982 */         nData.clear();
/*      */       
/*      */       }
/* 2985 */       else if (showInvest && Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID && Game.getProvince(iProvinceID).getReligion() != Game.getCiv(Game.player.iCivID).getReligionID()) {
/* 2986 */         nData.add(new MenuElement_HoverElement_Type_Empty());
/* 2987 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2988 */         nData.clear();
/*      */         
/* 2990 */         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ConvertReligion") + ": ", CFG.FONT_BOLD_SMALL));
/* 2991 */         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear((Game.religionManager.getReligion(Game.getCiv(Game.player.iCivID).getReligionID())).Name, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 2992 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2993 */         nData.clear();
/*      */         
/* 2995 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ReligionConversionCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 2996 */         nData.add(new MenuElement_HoverElement_Type_Text("" + Game.religionManager.getReligionConversionCost(iProvinceID), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 2997 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.religion, CFG.PADDING, 0));
/* 2998 */         nElements.add(new MenuElement_HoverElement(nData));
/* 2999 */         nData.clear();
/*      */         
/* 3001 */         nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(GameValues.religion.DEFAULT_CONVERSION_COST, 100) + " + " + Game.lang.get("GrowthRate") + " * " + CFG.getPrecision2(GameValues.religion.CONVERSION_COST_PER_GROWTH_RATE, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3002 */         nElements.add(new MenuElement_HoverElement(nData, false));
/* 3003 */         nData.clear();
/*      */         
/* 3005 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ReligionConversionTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3006 */         nData.add(new MenuElement_HoverElement_Type_Text("" + Game.religionManager.getReligionConversionTime(iProvinceID), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 3007 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 3008 */         nElements.add(new MenuElement_HoverElement(nData));
/* 3009 */         nData.clear();
/*      */         
/* 3011 */         nData.add(new MenuElement_HoverElement_Type_Text(" = " + GameValues.religion.DEFAULT_CONVERSION_TIME + " + min(" + CFG.getPrecision2(GameValues.religion.DEFAULT_CONVERSION_TIME_POPULATION_MIN, 10) + ", " + Game.lang.get("Population") + " / " + CFG.getPrecision2(GameValues.religion.DEFAULT_CONVERSION_TIME_POPULATION, 10) + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3012 */         nElements.add(new MenuElement_HoverElement(nData, false));
/* 3013 */         nData.clear();
/*      */       }
/*      */     
/* 3016 */     } catch (Exception ex) {
/* 3017 */       CFG.exceptionStack(ex);
/*      */     } 
/*      */     
/* 3020 */     if (Game.getProvince(iProvinceID).getReligion() != Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getReligionID()) {
/* 3021 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3022 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3023 */       nData.clear();
/*      */       
/* 3025 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DifferentReligion"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3026 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.religion, CFG.PADDING, 0));
/* 3027 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3028 */       nData.clear();
/*      */       
/* 3030 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceMonthlyIncome") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3031 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.religion.BASE_INCOME_DIFFERENT_RELIGION * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 3032 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3033 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3034 */       nData.clear();
/*      */     } 
/*      */     
/* 3037 */     if (inProvinceInfo) {
/* 3038 */       return new MenuElement_Hover(nElements)
/*      */         {
/*      */           public int getMinPosX() {
/* 3041 */             return InGame_ProvinceInfo.HOVER_POSX;
/*      */           }
/*      */ 
/*      */           
/*      */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 3046 */             nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 3047 */             super.draw(oSB, nPosX, nPosY);
/*      */           }
/*      */         };
/*      */     }
/*      */     
/* 3052 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverCores(int iProvinceID, boolean inProvinceInfo) {
/* 3056 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3057 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 3059 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Cores") + (((Game.getProvince(iProvinceID)).iCoresSize == 0) ? ": " : ""), ((Game.getProvince(iProvinceID)).iCoresSize == 0) ? Game.lang.get("None") : "", Images.core, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3060 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3061 */     nData.clear();
/*      */     
/* 3063 */     if ((Game.getProvince(iProvinceID)).iCoresSize != 0) {
/* 3064 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3065 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3066 */       nData.clear();
/*      */       
/* 3068 */       for (int i = 0; i < (Game.getProvince(iProvinceID)).iCoresSize; i++) {
/* 3069 */         nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(iProvinceID).getCore(i), 0, CFG.PADDING));
/* 3070 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.getProvince(iProvinceID).getCore(i)).getCivName(), CFG.FONT_REGULAR_SMALL));
/* 3071 */         nElements.add(new MenuElement_HoverElement(nData));
/* 3072 */         nData.clear();
/*      */       } 
/*      */     } 
/*      */     
/* 3076 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 3077 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3078 */     nData.clear();
/*      */     
/* 3080 */     nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("CoreIsALegitimatePartOfCivilization"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3081 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3082 */     nData.clear();
/*      */     
/* 3084 */     if (Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID && !Game.getProvince(iProvinceID).haveACore(Game.player.iCivID) && (Game.getProvince(iProvinceID)).coreCreation == null) {
/* 3085 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 3086 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3087 */       nData.clear();
/*      */       
/* 3089 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("AddCore"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 3090 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.core, CFG.PADDING, 0));
/* 3091 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3092 */       nData.clear();
/*      */       
/* 3094 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3095 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getCoreCreationCost(iProvinceID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3096 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3097 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3098 */       nData.clear();
/*      */       
/* 3100 */       nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(GameValues.core.CORE_CREATION_COST_DEFAULT, 100) + " + " + Game.lang.get("Economy") + " * " + CFG.getPrecision2(GameValues.core.CORE_CREATION_COST_PER_ECONOMY, 100) + " + " + Game.lang.get("Infrastructure") + " * " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_CORE_COST_PER_LVL, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3101 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 3102 */       nData.clear();
/*      */       
/* 3104 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3105 */       nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("DaysX", Game.getCoreCreationTime(iProvinceID)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3106 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 3107 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3108 */       nData.clear();
/*      */       
/* 3110 */       nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(GameValues.core.CORE_CREATION_TIME_DEFAULT, 100) + " + " + Game.lang.get("TaxEfficiency") + " * " + CFG.getPrecision2(GameValues.core.CORE_CREATION_TIME_PER_TAX_EFFICIENCY, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3111 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 3112 */       nData.clear();
/*      */     }
/* 3114 */     else if ((Game.getProvince(iProvinceID)).coreCreation != null) {
/*      */       try {
/* 3116 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 3117 */         nElements.add(new MenuElement_HoverElement(nData));
/* 3118 */         nData.clear();
/*      */         
/* 3120 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CoreConstruction") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3121 */         nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2((1.0F - (Game.getProvince(iProvinceID)).coreCreation.daysLeft / (Game.getProvince(iProvinceID)).coreCreation.investTime) * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 3122 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.core, CFG.PADDING, 0));
/* 3123 */         nElements.add(new MenuElement_HoverElement(nData));
/* 3124 */         nData.clear();
/* 3125 */       } catch (Exception ex) {
/* 3126 */         CFG.exceptionStack(ex);
/*      */       } 
/*      */     } 
/*      */     
/* 3130 */     if (!Game.getProvince(iProvinceID).haveACore(Game.getProvince(iProvinceID).getCivID())) {
/* 3131 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3132 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3133 */       nData.clear();
/*      */       
/* 3135 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NonCoreProvince") + ":", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3136 */       nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(iProvinceID).getCivID(), CFG.PADDING, CFG.PADDING));
/* 3137 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceMonthlyIncome") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3138 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.core.BASE_INCOME_NON_CORE * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 3139 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3140 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3141 */       nData.clear();
/*      */     } 
/*      */     
/* 3144 */     if (inProvinceInfo) {
/* 3145 */       return new MenuElement_Hover(nElements)
/*      */         {
/*      */           public int getMinPosX() {
/* 3148 */             return InGame_ProvinceInfo.HOVER_POSX;
/*      */           }
/*      */ 
/*      */           
/*      */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 3153 */             nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 3154 */             super.draw(oSB, nPosX, nPosY);
/*      */           }
/*      */         };
/*      */     }
/*      */     
/* 3159 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static final MenuElement_Hover getHoverPopulationGrowth(int iProvinceID, boolean inProvinceInfo, boolean showInvest) {
/* 3163 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3164 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */ 
/*      */     
/* 3167 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("GrowthRate") + ": ", CFG.getPrecision2(Game.getProvince(iProvinceID).getGrowthRateWithBonuses(), 10) + "%", Images.populationGrowth, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3168 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3169 */     nData.clear();
/*      */     
/* 3171 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 3172 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3173 */     nData.clear();
/*      */     
/* 3175 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BaseValue") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3176 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(iProvinceID).getGrowthRate(), 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 3177 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 3178 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3179 */     nData.clear();
/*      */     
/* 3181 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CivilizationBonuses") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3182 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2((Game.getCiv(Game.getProvince(iProvinceID).getCivID())).civBonuses.GrowthRate, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 3183 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 3184 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3185 */     nData.clear();
/*      */     
/* 3187 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceBonuses") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3188 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2((Game.getProvince(iProvinceID)).provBonuses.LocalGrowthRate + Game.getProvinceData7(iProvinceID).getIncreasedGrowthRate(), 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 3189 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 3190 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3191 */     nData.clear();
/*      */     
/* 3193 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Infrastructure") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3194 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(iProvinceID).getInfrastructure() * GameValues.infrastructure.INFRASTRUCTURE_GROWTH_RATE_PER_LVL, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 3195 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 3196 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3197 */     nData.clear();
/*      */     
/* 3199 */     if (Game.getProvinceData9(iProvinceID).getColonizationGrowthRateExtra() > 0) {
/* 3200 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Colonization") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3201 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvinceData9(iProvinceID).getColonizationGrowthRateExtra(), 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 3202 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 3203 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3204 */       nData.clear();
/*      */     } 
/*      */     
/* 3207 */     nData.add(new MenuElement_HoverElement_Type_Text(((Terrain)Game.terrainManager.terrains.get(Game.getProvince(iProvinceID).getTerrainID())).Name + ": ", CFG.FONT_REGULAR_SMALL));
/* 3208 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(((Terrain)Game.terrainManager.terrains.get(Game.getProvince(iProvinceID).getTerrainID())).PopulationGrowth, 100) + "%", CFG.FONT_BOLD_SMALL, (((Terrain)Game.terrainManager.terrains.get(Game.getProvince(iProvinceID).getTerrainID())).PopulationGrowth < 0) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.HOVER_RIGHT));
/* 3209 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 3210 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3211 */     nData.clear();
/*      */     
/* 3213 */     if ((Game.getProvince(iProvinceID)).isCapital) {
/* 3214 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Capital") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3215 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.capital.CAPITAL_GROWTH_RATE, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3216 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 3217 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3218 */       nData.clear();
/*      */     } 
/*      */     
/* 3221 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 3222 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3223 */     nData.clear();
/*      */     
/* 3225 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PopulationGrowth") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3226 */     nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2((int)Math.max(1.0F, ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).POPULATION_GROWTH_PER_MONTH * Game.getProvince(iProvinceID).getGrowthRateWithBonuses() / 100.0F), 1), CFG.FONT_BOLD_SMALL, Colors.COLOR_POPULATION));
/* 3227 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.population, CFG.PADDING, CFG.PADDING));
/* 3228 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", GameValues.gameUpdate.GAME_UPDATE_POPULATION_STEPS * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).GAME_DAYS_PER_TURN), CFG.FONT_REGULAR_SMALL));
/* 3229 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 3230 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3231 */     nData.clear();
/*      */     
/* 3233 */     nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).POPULATION_GROWTH_PER_MONTH, 10) + " * " + Game.lang.get("GrowthRate") + " %", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3234 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 3235 */     nData.clear();
/*      */     
/* 3237 */     if (showInvest && (Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID)) {
/* 3238 */       if ((Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID) && (Game.getProvince(iProvinceID)).iProvinceIncreaseGrowthRateSize > 0) {
/* 3239 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 3240 */         nElements.add(new MenuElement_HoverElement(nData));
/* 3241 */         nData.clear();
/*      */         
/* 3243 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Progress") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3244 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceIncreaseGrowthRateDaysLeft.get(0)).daysLeft), CFG.FONT_REGULAR_SMALL, Colors.HOVER_GOLD));
/* 3245 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 3246 */         nData.add(new MenuElement_HoverElement_Type_Text("[" + CFG.getPrecision2((1.0F - ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceIncreaseGrowthRateDaysLeft.get(0)).daysLeft / ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceIncreaseGrowthRateDaysLeft.get(0)).investTime) * 100.0F, 10) + "%]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 3247 */         nElements.add(new MenuElement_HoverElement(nData));
/* 3248 */         nData.clear();
/*      */         
/* 3250 */         if ((Game.getProvince(iProvinceID)).iProvinceIncreaseGrowthRateSize > 1) {
/* 3251 */           int tDays = 0;
/*      */           
/* 3253 */           for (int i = 0; i < (Game.getProvince(iProvinceID)).iProvinceIncreaseGrowthRateSize; i++) {
/* 3254 */             tDays += ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceIncreaseGrowthRateDaysLeft.get(i)).daysLeft;
/*      */           }
/*      */           
/* 3257 */           nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InQueue") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3258 */           nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game.getProvince(iProvinceID)).iProvinceIncreaseGrowthRateSize - 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*      */           
/* 3260 */           nData.add(new MenuElement_HoverElement_Type_Text(" [" + Game.lang.get("DaysX", tDays) + "]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 3261 */           nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 3262 */           nElements.add(new MenuElement_HoverElement(nData));
/* 3263 */           nData.clear();
/*      */         } 
/*      */       } 
/*      */ 
/*      */       
/* 3268 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 3269 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3270 */       nData.clear();
/*      */       
/* 3272 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToIncreasePopulationGrowthRate"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 3273 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.populationGrowth, CFG.PADDING, 0));
/* 3274 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3275 */       nData.clear();
/*      */       
/* 3277 */       if (Game.getProvince(iProvinceID).getCivID() != Game.player.iCivID) {
/* 3278 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 3279 */         nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(iProvinceID).getCivID(), CFG.PADDING, 0));
/* 3280 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.vassal, CFG.PADDING, 0));
/* 3281 */         nElements.add(new MenuElement_HoverElement(nData));
/* 3282 */         nData.clear();
/*      */         
/* 3284 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 3285 */         nElements.add(new MenuElement_HoverElement(nData));
/* 3286 */         nData.clear();
/*      */       } 
/*      */       
/* 3289 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3290 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getIncreaseGrowthRateCost(iProvinceID), 10), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3291 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3292 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3293 */       nData.clear();
/*      */       
/* 3295 */       nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(GameValues.growthRate.INCREASE_GROWTH_RATE_COST, 10) + " + " + Game.lang.get("GrowthRate") + " * " + CFG.getPrecision2(GameValues.growthRate.INCREASE_GROWTH_RATE_COST_PER_GROWTH_RATE, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3296 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 3297 */       nData.clear();
/*      */       
/* 3299 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3300 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3301 */       nData.clear();
/*      */       
/* 3303 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AfterXDays", Game.getIncreaseGrowthRateTime(Game.player.iCivID)) + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT2));
/* 3304 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3305 */       nData.clear();
/*      */       
/* 3307 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LocalGrowthRate") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3308 */       nData.add(new MenuElement_HoverElement_Type_Text("+" + CFG.getPrecision2(GameValues.growthRate.INCREASE_GROWTH_RATE_GROWTH, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.COLOR_POPULATION));
/* 3309 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 3310 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3311 */       nData.clear();
/*      */       
/* 3313 */       if (CFG.isDesktop()) {
/* 3314 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 3315 */         nElements.add(new MenuElement_HoverElement(nData, false));
/* 3316 */         nData.clear();
/*      */         
/* 3318 */         nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("ShiftClickToIncreaseGrowthRateXTimes", 5), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3319 */         nElements.add(new MenuElement_HoverElement(nData, false));
/* 3320 */         nData.clear();
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 3325 */     if (inProvinceInfo) {
/* 3326 */       return new MenuElement_Hover(nElements)
/*      */         {
/*      */           public int getMinPosX() {
/* 3329 */             return InGame_ProvinceInfo.HOVER_POSX;
/*      */           }
/*      */ 
/*      */           
/*      */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 3334 */             nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 3335 */             super.draw(oSB, nPosX, nPosY);
/*      */           }
/*      */         };
/*      */     }
/*      */     
/* 3340 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverInfrastructure(int iProvinceID, boolean inProvinceInfo) {
/* 3344 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3345 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 3347 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Infrastructure") + ": ", "" + Game.getProvince(iProvinceID).getInfrastructure() + " / " + (Game.getProvince(iProvinceID)).iInfrastructureMax, Images.infrastructure, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3348 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3349 */     nData.clear();
/*      */     
/* 3351 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 3352 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3353 */     nData.clear();
/*      */     
/* 3355 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TaxEfficiency") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3356 */     nData.add(new MenuElement_HoverElement_Type_Text(((Game.getProvince(iProvinceID).getInfrastructure() > 0) ? "+" : "") + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_TAX_EFFICIENCY_PER_LVL * Game.getProvince(iProvinceID).getInfrastructure(), 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getProvince(iProvinceID).getInfrastructure() > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 3357 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.tax, CFG.PADDING, CFG.PADDING));
/* 3358 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PerLevel") + ": " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_TAX_EFFICIENCY_PER_LVL, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3359 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3360 */     nData.clear();
/*      */     
/* 3362 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3363 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_CONSTRUCTION_COST_PER_LVL * 100.0F * Game.getProvince(iProvinceID).getInfrastructure(), 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getProvince(iProvinceID).getInfrastructure() > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 3364 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, CFG.PADDING));
/* 3365 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PerLevel") + ": " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_CONSTRUCTION_COST_PER_LVL * 100.0F, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3366 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3367 */     nData.clear();
/*      */     
/* 3369 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3370 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_CONSTRUCTION_TIME_PER_LVL * 100.0F * Game.getProvince(iProvinceID).getInfrastructure(), 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getProvince(iProvinceID).getInfrastructure() > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 3371 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.buildTime, CFG.PADDING, CFG.PADDING));
/* 3372 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PerLevel") + ": " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_CONSTRUCTION_TIME_PER_LVL * 100.0F, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3373 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3374 */     nData.clear();
/*      */     
/* 3376 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingSlots") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3377 */     nData.add(new MenuElement_HoverElement_Type_Text("" + (GameValues.infrastructure.INFRASTRUCTURE_BUILDINGS_SLOT_PER_LVL * Game.getProvince(iProvinceID).getInfrastructure()), CFG.FONT_BOLD_SMALL, (Game.getProvince(iProvinceID).getInfrastructure() > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 3378 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.build, CFG.PADDING, CFG.PADDING));
/* 3379 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PerLevel") + ": " + GameValues.infrastructure.INFRASTRUCTURE_BUILDINGS_SLOT_PER_LVL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3380 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3381 */     nData.clear();
/*      */     
/* 3383 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InvestInEconomyCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3384 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_INVEST_COST_PER_LVL * 100.0F * Game.getProvince(iProvinceID).getInfrastructure(), 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getProvince(iProvinceID).getInfrastructure() > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 3385 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, CFG.PADDING));
/* 3386 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PerLevel") + ": " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_INVEST_COST_PER_LVL * 100.0F, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3387 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3388 */     nData.clear();
/*      */     
/* 3390 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProductionEfficiency") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3391 */     nData.add(new MenuElement_HoverElement_Type_Text(((Game.getProvince(iProvinceID).getInfrastructure() > 0) ? "+" : "") + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_PRODUCTION_EFFICIENCY_PER_LVL * 100.0F * Game.getProvince(iProvinceID).getInfrastructure(), 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getProvince(iProvinceID).getInfrastructure() > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 3392 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, CFG.PADDING));
/* 3393 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PerLevel") + ": " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_PRODUCTION_EFFICIENCY_PER_LVL * 100.0F, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3394 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3395 */     nData.clear();
/*      */     
/* 3397 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RecruitmentTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3398 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_RECRUITMENT_TIME_PER_LVL * 100.0F * Game.getProvince(iProvinceID).getInfrastructure(), 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getProvince(iProvinceID).getInfrastructure() > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 3399 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_MANPOWER_TIME, CFG.PADDING, CFG.PADDING));
/* 3400 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PerLevel") + ": " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_RECRUITMENT_TIME_PER_LVL * 100.0F, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3401 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3402 */     nData.clear();
/*      */     
/* 3404 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LocalGrowthRate") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3405 */     nData.add(new MenuElement_HoverElement_Type_Text(((Game.getProvince(iProvinceID).getInfrastructure() > 0) ? "+" : "") + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_GROWTH_RATE_PER_LVL * Game.getProvince(iProvinceID).getInfrastructure(), 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getProvince(iProvinceID).getInfrastructure() > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 3406 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, CFG.PADDING));
/* 3407 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PerLevel") + ": " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_GROWTH_RATE_PER_LVL, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3408 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3409 */     nData.clear();
/*      */     
/* 3411 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ArmyMovementSpeed") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3412 */     nData.add(new MenuElement_HoverElement_Type_Text(((Game.getProvince(iProvinceID).getInfrastructure() > 0) ? "+" : "") + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_ARMY_MOVEMENT_PER_LVL * 100.0F * Game.getProvince(iProvinceID).getInfrastructure(), 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getProvince(iProvinceID).getInfrastructure() > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 3413 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.movementSpeed, CFG.PADDING, CFG.PADDING));
/* 3414 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PerLevel") + ": " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_ARMY_MOVEMENT_PER_LVL * 100.0F, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3415 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3416 */     nData.clear();
/*      */     
/* 3418 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DiseasesDeathRate") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3419 */     nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_DISEASE_DEATH_RATE_PER_LVL * 100.0F * Game.getProvince(iProvinceID).getInfrastructure(), 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getProvince(iProvinceID).getInfrastructure() > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 3420 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.disease, CFG.PADDING, CFG.PADDING));
/* 3421 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PerLevel") + ": " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_DISEASE_DEATH_RATE_PER_LVL * 100.0F, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3422 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3423 */     nData.clear();
/*      */     
/* 3425 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceMaintenance") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3426 */     nData.add(new MenuElement_HoverElement_Type_Text(((Game.getProvince(iProvinceID).getInfrastructure() > 0) ? "+" : "") + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_PROVINCE_MAINTENANCE_PER_LVL * 100.0F * Game.getProvince(iProvinceID).getInfrastructure(), 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getProvince(iProvinceID).getInfrastructure() > 0) ? Colors.COLOR_TEXT_MODIFIER_NEGATIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 3427 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, CFG.PADDING));
/* 3428 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PerLevel") + ": " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_PROVINCE_MAINTENANCE_PER_LVL * 100.0F, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3429 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3430 */     nData.clear();
/*      */     
/* 3432 */     if ((Game.getProvince(iProvinceID)).wonderID >= 0) {
/* 3433 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Wonder") + ", " + Game.lang.get("ConstructionCost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3434 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_WONDER_CONSTRUCTION_COST_PER_LVL * 100.0F * Game.getProvince(iProvinceID).getInfrastructure(), 100) + "%", CFG.FONT_BOLD_SMALL, (Game.getProvince(iProvinceID).getInfrastructure() > 0) ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEUTRAL));
/* 3435 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.mapModesWonders, CFG.PADDING, CFG.PADDING));
/* 3436 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("PerLevel") + ": " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_WONDER_CONSTRUCTION_COST_PER_LVL * 100.0F, 100) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3437 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3438 */       nData.clear();
/*      */     } 
/*      */     
/* 3441 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 3442 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3443 */     nData.clear();
/*      */     
/* 3445 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MaximumInfrastructureLevel") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3446 */     nData.add(new MenuElement_HoverElement_Type_Text("" + (Game.getProvince(iProvinceID)).iInfrastructureMax + " / " + GameValues.infrastructure.INFRASTRUCTURE_MAX_LVL, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 3447 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.infrastructure, CFG.PADDING, 0));
/* 3448 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3449 */     nData.clear();
/*      */     
/* 3451 */     nData.add(new MenuElement_HoverElement_Type_Text(" = min(" + GameValues.infrastructure.INFRASTRUCTURE_MAX_DEFAULT + ((Game.getProvince(iProvinceID)).isCapital ? (" + " + Game.lang.get("Capital") + ": + " + GameValues.infrastructure.INFRASTRUCTURE_MAX_CAPITAL) : "") + " + " + Game.lang.get("Economy") + " / " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_MAX_PER_ECONOMY, 10) + " + " + Game.lang.get("GrowthRate") + " / " + CFG.getPrecision2(GameValues.infrastructure.INFRASTRUCTURE_MAX_PER_GROWTH_RATE, 10) + ", " + GameValues.infrastructure.INFRASTRUCTURE_MAX_LVL + ")", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3452 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 3453 */     nData.clear();
/*      */     
/* 3455 */     if ((Game.getProvince(iProvinceID)).iProvinceDevelopInfrastructureSize > 1) {
/* 3456 */       int tDays = 0;
/*      */       
/* 3458 */       for (int i = 0; i < (Game.getProvince(iProvinceID)).iProvinceDevelopInfrastructureSize; i++) {
/* 3459 */         tDays += ((ProvinceInvest)(Game.getProvince(iProvinceID)).provinceDevelopInfrastructureDaysLeft.get(i)).daysLeft;
/*      */       }
/*      */       
/* 3462 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("InQueue") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3463 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((Game.getProvince(iProvinceID)).iProvinceDevelopInfrastructureSize - 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/*      */       
/* 3465 */       nData.add(new MenuElement_HoverElement_Type_Text(" [" + Game.lang.get("DaysX", tDays) + "]", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 3466 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, CFG.PADDING));
/* 3467 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3468 */       nData.clear();
/*      */     } 
/*      */     
/* 3471 */     if ((Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID || Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getPuppetOfCivID() == Game.player.iCivID) && Game.getProvince(iProvinceID).getInfrastructure() < (Game.getProvince(iProvinceID)).iInfrastructureMax) {
/* 3472 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 3473 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3474 */       nData.clear();
/*      */       
/* 3476 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ClickToDevelopInfrastructure"), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 3477 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.infrastructureUp, CFG.PADDING, 0));
/* 3478 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3479 */       nData.clear();
/*      */       
/* 3481 */       if (Game.getProvince(iProvinceID).getCivID() != Game.player.iCivID) {
/* 3482 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCivName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 3483 */         nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(iProvinceID).getCivID(), CFG.PADDING, 0));
/* 3484 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.vassal, CFG.PADDING, 0));
/* 3485 */         nElements.add(new MenuElement_HoverElement(nData));
/* 3486 */         nData.clear();
/*      */         
/* 3488 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 3489 */         nElements.add(new MenuElement_HoverElement(nData));
/* 3490 */         nData.clear();
/*      */       } 
/*      */       
/* 3493 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3494 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getDevelopInfrastructureCost(iProvinceID), 10), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3495 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3496 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3497 */       nData.clear();
/*      */       
/* 3499 */       nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(GameValues.infrastructure.DEVELOP_INFRASTRUCTURE_COST_GOLD, 10) + " + " + Game.lang.get("Infrastructure") + " * " + CFG.getPrecision2(GameValues.infrastructure.DEVELOP_INFRASTRUCTURE_COST_GOLD_PER_INFRASTRUCTURE, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3500 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 3501 */       nData.clear();
/*      */       
/* 3503 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3504 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getDevelopInfrastructureCostLegacy(iProvinceID), 10), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3505 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 3506 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3507 */       nData.clear();
/*      */       
/* 3509 */       nData.add(new MenuElement_HoverElement_Type_Text(" = " + CFG.getPrecision2(GameValues.infrastructure.DEVELOP_INFRASTRUCTURE_COST_LEGACY, 10) + " + " + Game.lang.get("Infrastructure") + " * " + CFG.getPrecision2(GameValues.infrastructure.DEVELOP_INFRASTRUCTURE_COST_LEGACY_PER_INFRASTRUCTURE, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3510 */       nElements.add(new MenuElement_HoverElement(nData, false));
/* 3511 */       nData.clear();
/*      */       
/* 3513 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3514 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DaysX", Game.getDevelopInfrastructureTime(iProvinceID)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3515 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 3516 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3517 */       nData.clear();
/*      */     } 
/*      */ 
/*      */     
/* 3521 */     if (inProvinceInfo) {
/* 3522 */       return new MenuElement_Hover(nElements)
/*      */         {
/*      */           public int getMinPosX() {
/* 3525 */             return InGame_ProvinceInfo.HOVER_POSX;
/*      */           }
/*      */ 
/*      */           
/*      */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 3530 */             nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 3531 */             super.draw(oSB, nPosX, nPosY);
/*      */           }
/*      */         };
/*      */     }
/*      */     
/* 3536 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static final boolean addDevelopInfrastructureCost(int iProvinceID) {
/* 3540 */     if (Game.getDevelopInfrastructureCost(iProvinceID) > (Game.getCiv(Game.player.iCivID)).fGold) {
/* 3541 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getDevelopInfrastructureCost(iProvinceID), 100), Images.gold);
/* 3542 */       return false;
/*      */     } 
/* 3544 */     if (Game.getDevelopInfrastructureCostLegacy(iProvinceID) > (Game.getCiv(Game.player.iCivID)).fLegacy) {
/* 3545 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getDevelopInfrastructureCostLegacy(iProvinceID), 100), Images.legacy);
/* 3546 */       return false;
/*      */     } 
/* 3548 */     if (Game.getProvince(iProvinceID).getInfrastructure() + (Game.getProvince(iProvinceID)).iProvinceDevelopInfrastructureSize >= (Game.getProvince(iProvinceID)).iInfrastructureMax) {
/* 3549 */       Game.menuManager.addToastInsufficient(Game.lang.get("MaximumInfrastructureLevel") + ": ", (Game.getProvince(iProvinceID).getInfrastructure() + (Game.getProvince(iProvinceID)).iProvinceDevelopInfrastructureSize) + " / " + (Game.getProvince(iProvinceID)).iInfrastructureMax, Images.infrastructure);
/* 3550 */       return false;
/*      */     } 
/*      */     
/* 3553 */     return Game.getProvince(iProvinceID).addDevelopInfrastructure(Game.player.iCivID);
/*      */   }
/*      */ 
/*      */   
/*      */   public static MenuElement_Hover getHoverProvince(int iProvinceID) {
/* 3558 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3559 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 3561 */     nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(Game.getProvince(iProvinceID).getCivID(), Game.getProvince(iProvinceID).getProvinceName()));
/* 3562 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3563 */     nData.clear();
/*      */     
/* 3565 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Population") + ": ", CFG.getNumberWithSpaces("" + Game.getProvince(iProvinceID).getPopulationTotal()), Images.population, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.COLOR_POPULATION));
/* 3566 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3567 */     nData.clear();
/*      */     
/* 3569 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Economy") + ": ", CFG.getPrecision2(Game.getProvince(iProvinceID).getEconomyWithBonuses(), 10), Game_Calendar.IMG_ECONOMY, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3570 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3571 */     nData.clear();
/*      */     
/* 3573 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Income") + ": ", CFG.getPrecision2(Game.getProvince(iProvinceID).getProvinceIncome() - (Game.getProvince(iProvinceID)).fProvinceMaintenance, 100), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3574 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3575 */     nData.clear();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3581 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverProvinceIncome(int iProvinceID, boolean inProvinceInfo) {
/* 3585 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3586 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 3588 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceMonthlyIncome") + ": ", CFG.getPrecision2(Game.getProvince(iProvinceID).getProvinceIncome() - (Game.getProvince(iProvinceID)).fProvinceMaintenance, 100), Images.gold, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3589 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3590 */     nData.clear();
/*      */     
/* 3592 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 3593 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3594 */     nData.clear();
/*      */     
/* 3596 */     float fTotal = 0.0F;
/*      */     
/* 3598 */     float fGold = (Game.getProvince(iProvinceID)).fProvinceIncomeTaxation;
/* 3599 */     fTotal += fGold;
/* 3600 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IncomeTaxation") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3601 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(fGold, 100), CFG.FONT_BOLD_SMALL, (fGold > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEUTRAL));
/* 3602 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.tax, CFG.PADDING, 0));
/* 3603 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3604 */     nData.clear();
/*      */     
/* 3606 */     fGold = (Game.getProvince(iProvinceID)).fProvinceIncomeEconomy;
/* 3607 */     fTotal += fGold;
/* 3608 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Economy") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3609 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(fGold, 100), CFG.FONT_BOLD_SMALL, (fGold > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEUTRAL));
/* 3610 */     nData.add(new MenuElement_HoverElement_Type_Image(Game_Calendar.IMG_ECONOMY, CFG.PADDING, 0));
/* 3611 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3612 */     nData.clear();
/*      */     
/* 3614 */     fGold = (Game.getProvince(iProvinceID)).fProvinceIncomeProduction;
/* 3615 */     fTotal += fGold;
/* 3616 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Production") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3617 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(fGold, 100), CFG.FONT_BOLD_SMALL, (fGold > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEUTRAL));
/* 3618 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.goods, CFG.PADDING, 0));
/* 3619 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3620 */     nData.clear();
/*      */     
/* 3622 */     fGold = (Game.getProvince(iProvinceID)).provBonuses.MonthlyIncome;
/* 3623 */     fTotal += fGold;
/* 3624 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Buildings") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3625 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(fGold, 100), CFG.FONT_BOLD_SMALL, (fGold > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEUTRAL));
/* 3626 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3627 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3628 */     nData.clear();
/*      */     
/* 3630 */     if ((Game.getProvince(iProvinceID)).isCapital) {
/* 3631 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Capital") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3632 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.capital.CAPITAL_MONTHLY_INCOME, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3633 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3634 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3635 */       nData.clear();
/*      */     } 
/*      */     
/* 3638 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TotalIncome") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3639 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(fTotal, 100), CFG.FONT_BOLD_SMALL, (fTotal > 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEUTRAL));
/* 3640 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3641 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3642 */     nData.clear();
/*      */     
/* 3644 */     if (!Game.getProvince(iProvinceID).haveACore(Game.getProvince(iProvinceID).getCivID()) || Game.getProvince(iProvinceID).getReligion() != Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getReligionID() || Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCorruption() > 0.005F) {
/* 3645 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3646 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3647 */       nData.clear();
/*      */     } 
/*      */     
/* 3650 */     if (Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCorruption() > 0.005F) {
/* 3651 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Corruption") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3652 */       nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getCorruption() * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 3653 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.corruption, CFG.PADDING, 0));
/* 3654 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3655 */       nData.clear();
/*      */     } 
/*      */     
/* 3658 */     if (!Game.getProvince(iProvinceID).haveACore(Game.getProvince(iProvinceID).getCivID())) {
/* 3659 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NonCoreProvince") + ":", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3660 */       nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(iProvinceID).getCivID(), CFG.PADDING, CFG.PADDING));
/* 3661 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.core.BASE_INCOME_NON_CORE * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 3662 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3663 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3664 */       nData.clear();
/*      */     } 
/*      */     
/* 3667 */     if (Game.getProvince(iProvinceID).getReligion() != Game.getCiv(Game.getProvince(iProvinceID).getCivID()).getReligionID()) {
/* 3668 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DifferentReligion") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3669 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.religion.BASE_INCOME_DIFFERENT_RELIGION * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 3670 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3671 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3672 */       nData.clear();
/*      */     } 
/*      */     
/* 3675 */     if (Game.getProvince(iProvinceID).getDevastation() > 5.0E-5F) {
/* 3676 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Devastation") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3677 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getProvince(iProvinceID).getDevastation() * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 3678 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.devastation, CFG.PADDING, CFG.PADDING));
/* 3679 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceIncome") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3680 */       nData.add(new MenuElement_HoverElement_Type_Text("-" + CFG.getPrecision2(Game.getProvince(iProvinceID).getDevastation() * 100.0F, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 3681 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3682 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3683 */       nData.clear();
/*      */     } 
/*      */     
/* 3686 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 3687 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3688 */     nData.clear();
/*      */     
/* 3690 */     fTotal = 0.0F;
/*      */     
/* 3692 */     fGold = (Game.getProvince(iProvinceID)).fProvinceMaintenance - Game.getProvince(iProvinceID).getProvinceBuildingsMaintenance();
/* 3693 */     fTotal += fGold;
/* 3694 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvinceMaintenance") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3695 */     nData.add(new MenuElement_HoverElement_Type_Text(((fGold > 0.0F) ? "-" : "") + CFG.getPrecision2(fGold, 100), CFG.FONT_BOLD_SMALL, (fGold > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_NEUTRAL));
/* 3696 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3697 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3698 */     nData.clear();
/*      */     
/* 3700 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(" = " + Game.lang.get("Economy") + " * " + CFG.getPrecision2(GameValues.province.PROVINCE_MAINTENANCE_PER_ECONOMY, 1000) + " + " + Game.lang
/* 3701 */           .get("TaxEfficiency") + " * " + CFG.getPrecision2(GameValues.province.PROVINCE_MAINTENANCE_PER_TAX, 1000) + " + " + Game.lang
/* 3702 */           .get("Manpower") + " * " + CFG.getPrecision2(GameValues.province.PROVINCE_MAINTENANCE_PER_MANPOWER, 1000), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/*      */     
/* 3704 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 3705 */     nData.clear();
/*      */     
/* 3707 */     fGold = Game.getProvince(iProvinceID).getProvinceBuildingsMaintenance();
/* 3708 */     fTotal += fGold;
/* 3709 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("BuildingsMaintenance") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3710 */     nData.add(new MenuElement_HoverElement_Type_Text(((fGold > 0.0F) ? "-" : "") + CFG.getPrecision2(fGold, 100), CFG.FONT_BOLD_SMALL, (fGold > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_NEUTRAL));
/* 3711 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3712 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3713 */     nData.clear();
/*      */     
/* 3715 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TotalExpenses") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3716 */     nData.add(new MenuElement_HoverElement_Type_Text(((fTotal > 0.0F) ? "-" : "") + CFG.getPrecision2(fTotal, 100), CFG.FONT_BOLD_SMALL, (fTotal > 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_NEUTRAL));
/* 3717 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3718 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3719 */     nData.clear();
/*      */ 
/*      */     
/* 3722 */     if (inProvinceInfo) {
/* 3723 */       return new MenuElement_Hover(nElements)
/*      */         {
/*      */           public int getMinPosX() {
/* 3726 */             return InGame_ProvinceInfo.HOVER_POSX;
/*      */           }
/*      */ 
/*      */           
/*      */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 3731 */             nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 3732 */             super.draw(oSB, nPosX, nPosY);
/*      */           }
/*      */         };
/*      */     }
/*      */     
/* 3737 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverUnrest(int iProvinceID, boolean inProvinceInfo, boolean addReduce) {
/* 3741 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3742 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 3744 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Unrest") + ": ", CFG.getPrecision2(Game.getProvince(iProvinceID).getRevulutionaryRisk(), 100) + "%", Images.revolutionRisk, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3745 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3746 */     nData.clear();
/*      */     
/* 3748 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 3749 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3750 */     nData.clear();
/*      */     
/* 3752 */     float value = Game.getProvince(iProvinceID).getRevolutionaryRisk_MonhtlyChange();
/*      */     
/* 3754 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("MonthlyChange") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3755 */     nData.add(new MenuElement_HoverElement_Type_Text(((value > 0.0F) ? "+" : "") + CFG.getPrecision2(value, 1000), CFG.FONT_BOLD_SMALL, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 3756 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3757 */     nData.clear();
/*      */     
/* 3759 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 3760 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3761 */     nData.clear();
/*      */     
/* 3763 */     value = Game.getProvince(iProvinceID).getRevolutionaryRisk_MonhtlyChange_BudgetTaxation();
/* 3764 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("TaxationLevel") + ": ", CFG.getPrecision2(value, 1000), Images.gold, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 3765 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3766 */     nData.clear();
/*      */     
/* 3768 */     value = Game.getProvince(iProvinceID).getRevolutionaryRisk_MonhtlyChange_WarWeariness();
/* 3769 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("WarWeariness") + ": ", CFG.getPrecision2(value, 10000), Images.weariness, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 3770 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3771 */     nData.clear();
/*      */     
/* 3773 */     value = Game.getProvince(iProvinceID).getRevolutionaryRisk_MonhtlyChange_CivStability();
/* 3774 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("CivilizationStability") + ": ", CFG.getPrecision2(value, 10000), Images.civStability, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, (value == 0.0F) ? Colors.HOVER_NEUTRAL : ((value < 0.0F) ? Colors.HOVER_POSITIVE : Colors.HOVER_NEGATIVE)));
/* 3775 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3776 */     nData.clear();
/*      */     
/* 3778 */     if (Game.getProvince(iProvinceID).getRevulutionaryRisk() > 0.0F && addReduce) {
/* 3779 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 3780 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3781 */       nData.clear();
/*      */       
/* 3783 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ReduceRevolutionaryRisk"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 3784 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.revolutionRisk, CFG.PADDING, 0));
/* 3785 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3786 */       nData.clear();
/*      */       
/* 3788 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3789 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.revolutionManager.getDecreaseRevolutionaryRisk_CostGold(iProvinceID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3790 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3791 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3792 */       nData.clear();
/*      */       
/* 3794 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3795 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.revolutionManager.getDecreaseRevolutionaryRisk_CostLegacy(iProvinceID), 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3796 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 3797 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3798 */       nData.clear();
/*      */     } 
/*      */     
/* 3801 */     if (inProvinceInfo) {
/* 3802 */       return new MenuElement_Hover(nElements)
/*      */         {
/*      */           public int getMinPosX() {
/* 3805 */             return InGame_ProvinceInfo.HOVER_POSX;
/*      */           }
/*      */ 
/*      */           
/*      */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 3810 */             nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 3811 */             super.draw(oSB, nPosX, nPosY);
/*      */           }
/*      */         };
/*      */     }
/*      */     
/* 3816 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverLoot(int iProvinceID, boolean inProvinceInfo) {
/* 3820 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3821 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 3823 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("Loot") + ": ", "" + CFG.getPrecision2(Game.getProvince(iProvinceID).getLoot() * 100.0F, 1) + "%", Images.loot, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3824 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3825 */     nData.clear();
/*      */     
/* 3827 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 3828 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3829 */     nData.clear();
/*      */     
/* 3831 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Gold") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3832 */     nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(Game.getLootValue(iProvinceID), 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 3833 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 3834 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3835 */     nData.clear();
/*      */     
/* 3837 */     nData.add(new MenuElement_HoverElement_Type_Text(" = " + Game.lang.get("ProvinceIncome") + " * " + CFG.getPrecision2(GameValues.siege.LOOT_PROVINCE_PER_PROVINCE_INCOME, 100) + " * " + Game.lang.get("Loot"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3838 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 3839 */     nData.clear();
/*      */     
/* 3841 */     if (Game.getProvince(iProvinceID).getLoot() < 0.99F && !Game.getProvince(iProvinceID).isOccupied()) {
/* 3842 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3843 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3844 */       nData.clear();
/*      */       
/* 3846 */       nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("MonthlyChange") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3847 */       nData.add(new MenuElement_HoverElement_Type_TextTitle("+" + CFG.getPrecision2(GameValues.siege.LOOT_PROVINCE_RECOVERY_PER_MONTH * 100.0F, 100) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_POSITIVE));
/* 3848 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.loot, CFG.PADDING, 0));
/* 3849 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3850 */       nData.clear();
/*      */     } 
/*      */     
/* 3853 */     if (GameValues.siege.OCCUPY_PROVINCE_DECREASE_GROWTH_RATE != 0.0F) {
/* 3854 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 3855 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3856 */       nData.clear();
/*      */       
/* 3858 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Occupation") + ", " + Game.lang.get("GrowthRate") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3859 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.siege.OCCUPY_PROVINCE_DECREASE_GROWTH_RATE, 100), CFG.FONT_BOLD_SMALL, (GameValues.siege.OCCUPY_PROVINCE_DECREASE_GROWTH_RATE < 0.0F) ? Colors.HOVER_NEGATIVE : Colors.HOVER_POSITIVE));
/* 3860 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.populationGrowth, CFG.PADDING, 0));
/* 3861 */       nElements.add(new MenuElement_HoverElement(nData));
/* 3862 */       nData.clear();
/*      */     } 
/*      */     
/* 3865 */     if (inProvinceInfo) {
/* 3866 */       return new MenuElement_Hover(nElements)
/*      */         {
/*      */           public int getMinPosX() {
/* 3869 */             return InGame_ProvinceInfo.HOVER_POSX;
/*      */           }
/*      */ 
/*      */           
/*      */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 3874 */             nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 3875 */             super.draw(oSB, nPosX, nPosY);
/*      */           }
/*      */         };
/*      */     }
/*      */     
/* 3880 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static MenuElement_Hover getHoverFort(int iProvinceID, boolean inProvinceInfo) {
/* 3884 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 3885 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*      */     
/* 3887 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("DefenseLevel") + ": ", "" + Game.getProvince(iProvinceID).getFortLevel(), Images.fort, CFG.FONT_BOLD, CFG.FONT_BOLD, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3888 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3889 */     nData.clear();
/*      */     
/* 3891 */     nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.lang.get("ProvinceDefense") + ": ", "" + Game.getProvince(iProvinceID).getFortDefense(), Game_Calendar.IMG_FORT_DEFENSE, CFG.FONT_REGULAR_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_GOLD));
/* 3892 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3893 */     nData.clear();
/*      */     
/* 3895 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(" = " + CFG.getPrecision2(GameValues.siege.SIEGE_FORT_DEFENSE_DEFAULT, 100) + " + " + Game.lang.get("DefenseLevel") + " * " + CFG.getPrecision2(GameValues.siege.SIEGE_FORT_DEFENSE_PER_FORT_LVL, 100) + " + " + Game.lang.get("LocalManpowerLevel") + " * " + CFG.getPrecision2(GameValues.siege.SIEGE_FORT_DEFENSE_PER_MANPOWER_LVL, 100) + " + " + Game.lang.get("GrowthRate") + "*" + CFG.getPrecision2(GameValues.siege.SIEGE_FORT_DEFENSE_PER_GROWTH_RATE_LVL, 100), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT3));
/* 3896 */     nElements.add(new MenuElement_HoverElement(nData, false));
/* 3897 */     nData.clear();
/*      */     
/* 3899 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 3900 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3901 */     nData.clear();
/*      */     
/* 3903 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("AfterASuccessfulSiegeAllNeighboringProvincesWithoutDefensiveBuildingsWillBeOccupied"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3904 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3905 */     nData.clear();
/*      */     
/* 3907 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 3908 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3909 */     nData.clear();
/*      */     
/* 3911 */     nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("MinimumArmyRequiredToSiegeProvinceX", CFG.getPrecision2((GameValues.siege.SIEGE_REGIMENTS_MIN * ((Game_Ages.Data_Ages)Game.gameAges.lAges.get(Game_Calendar.CURRENT_AGEID)).REGIMENT_SIZE), 1)), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 3912 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3913 */     nData.clear();
/*      */     
/* 3915 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 3916 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3917 */     nData.clear();
/*      */     
/* 3919 */     int tNeighboring = 0;
/* 3920 */     for (int i = 0; i < Game.getProvince(iProvinceID).getNeighboringProvincesSize(); i++) {
/* 3921 */       if (Game.getProvince(Game.getProvince(iProvinceID).getNeighboringProvinces(i)).getCivID() == Game.getProvince(iProvinceID).getCivID() && Game.getProvince(Game.getProvince(iProvinceID).getNeighboringProvinces(i)).getFortLevel() == 0) {
/* 3922 */         tNeighboring++;
/*      */       }
/*      */     } 
/*      */     
/* 3926 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NeighboringProvinces") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3927 */     nData.add(new MenuElement_HoverElement_Type_Text("" + Game.getProvince(iProvinceID).getNeighboringProvincesSize(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 3928 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/* 3929 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3930 */     nData.clear();
/*      */     
/* 3932 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ProvincesWithoutForts") + ": ", CFG.FONT_REGULAR_SMALL));
/* 3933 */     nData.add(new MenuElement_HoverElement_Type_Text("" + tNeighboring, CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 3934 */     nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/* 3935 */     nElements.add(new MenuElement_HoverElement(nData));
/* 3936 */     nData.clear();
/*      */ 
/*      */     
/* 3939 */     if (inProvinceInfo) {
/* 3940 */       return new MenuElement_Hover(nElements)
/*      */         {
/*      */           public int getMinPosX() {
/* 3943 */             return InGame_ProvinceInfo.HOVER_POSX;
/*      */           }
/*      */ 
/*      */           
/*      */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 3948 */             nPosY = InGame_ProvinceInfo.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_ProvinceInfo.HOVER_POSY) / 2 - this.iHeight / 2;
/* 3949 */             super.draw(oSB, nPosX, nPosY);
/*      */           }
/*      */         };
/*      */     }
/*      */     
/* 3954 */     return new MenuElement_Hover(nElements);
/*      */   }
/*      */   
/*      */   public static boolean actionTax(int iProvinceID) {
/* 3958 */     boolean out = false;
/*      */     
/* 3960 */     if (Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID) {
/* 3961 */       if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 3962 */         for (int i = 0; i < 5; i++) {
/* 3963 */           if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(iProvinceID)) {
/* 3964 */             Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(iProvinceID), 100), Images.legacy);
/*      */           } else {
/* 3966 */             if (!Game.getProvince(iProvinceID).addIncreaseTaxEfficiencyInProvince(Game.player.iCivID)) {
/* 3967 */               Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(iProvinceID), 100), Images.gold);
/*      */               
/*      */               break;
/*      */             } 
/* 3971 */             ProvinceDraw.addProvinceDot_TaxEfficiency(iProvinceID);
/* 3972 */             out = true;
/*      */           }
/*      */         
/*      */         }
/*      */       
/* 3977 */       } else if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseTaxEfficiencyCostLegacy(iProvinceID)) {
/* 3978 */         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCostLegacy(iProvinceID), 100), Images.legacy);
/*      */       }
/* 3980 */       else if (!Game.getProvince(iProvinceID).addIncreaseTaxEfficiencyInProvince(Game.player.iCivID)) {
/* 3981 */         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseTaxEfficiencyCost(iProvinceID), 100), Images.gold);
/*      */       } else {
/*      */         
/* 3984 */         ProvinceDraw.addProvinceDot_TaxEfficiency(iProvinceID);
/* 3985 */         out = true;
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 3990 */     return out;
/*      */   }
/*      */   
/*      */   public static boolean actionEconomy(int iProvinceID) {
/* 3994 */     boolean out = false;
/*      */     
/* 3996 */     if (Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID) {
/* 3997 */       if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 3998 */         for (int i = 0; i < 5; i++) {
/* 3999 */           if (Game.canInvestInEconomy(iProvinceID)) {
/* 4000 */             Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/* 4001 */             Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(iProvinceID).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getMaxEconomy(iProvinceID), 10), Game_Calendar.IMG_ECONOMY);
/*      */             break;
/*      */           } 
/* 4004 */           if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(iProvinceID)) {
/* 4005 */             Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(iProvinceID), 100), Images.legacy);
/*      */           } else {
/* 4007 */             if (!Game.getProvince(iProvinceID).addInvestInProvince(Game.player.iCivID)) {
/* 4008 */               Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(iProvinceID), 100), Images.gold);
/*      */               
/*      */               break;
/*      */             } 
/* 4012 */             out = true;
/* 4013 */             ProvinceDraw.addProvinceDot_Economy(iProvinceID);
/*      */           }
/*      */         
/*      */         }
/*      */       
/* 4018 */       } else if (Game.canInvestInEconomy(iProvinceID)) {
/* 4019 */         Game.menuManager.addToastGold(Game.lang.get("IncreasePopulationGrowthRate"), Images.populationUp);
/* 4020 */         Game.menuManager.addToastInsufficient(Game.lang.get("MaximumEconomy") + ": ", CFG.getPrecision2(Game.getProvince(iProvinceID).getEconomyWithBonuses(), 10) + " / " + CFG.getPrecision2(Game.getMaxEconomy(iProvinceID), 10), Game_Calendar.IMG_ECONOMY);
/*      */       }
/* 4022 */       else if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getInvestCost_Legacy(iProvinceID)) {
/* 4023 */         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getInvestCost_Legacy(iProvinceID), 100), Images.legacy);
/*      */       }
/* 4025 */       else if (!Game.getProvince(iProvinceID).addInvestInProvince(Game.player.iCivID)) {
/* 4026 */         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getInvestCost(iProvinceID), 100), Images.gold);
/*      */       } else {
/*      */         
/* 4029 */         out = true;
/* 4030 */         ProvinceDraw.addProvinceDot_Economy(iProvinceID);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 4035 */     return out;
/*      */   }
/*      */   
/*      */   public static boolean actionManpower(int iProvinceID) {
/* 4039 */     boolean out = false;
/*      */     
/* 4041 */     if (Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID) {
/* 4042 */       if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 4043 */         for (int i = 0; i < 5; i++) {
/* 4044 */           if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(iProvinceID)) {
/* 4045 */             Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(iProvinceID), 100), Images.legacy);
/*      */             break;
/*      */           } 
/* 4048 */           if (!Game.getProvince(iProvinceID).addIncreaseManpowerInProvince(Game.player.iCivID)) {
/* 4049 */             Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCost(iProvinceID), 100), Images.gold);
/*      */           } else {
/*      */             
/* 4052 */             ProvinceDraw.addProvinceDot_Manpower(iProvinceID);
/* 4053 */             out = true;
/*      */           }
/*      */         
/*      */         }
/*      */       
/* 4058 */       } else if ((Game.getCiv(Game.player.iCivID)).fLegacy < Game.getIncreaseManpowerCostLegacy(iProvinceID)) {
/* 4059 */         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCostLegacy(iProvinceID), 100), Images.legacy);
/*      */       }
/* 4061 */       else if (!Game.getProvince(iProvinceID).addIncreaseManpowerInProvince(Game.player.iCivID)) {
/* 4062 */         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseManpowerCost(iProvinceID), 100), Images.gold);
/*      */       } else {
/*      */         
/* 4065 */         ProvinceDraw.addProvinceDot_Manpower(iProvinceID);
/* 4066 */         out = true;
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 4071 */     return out;
/*      */   }
/*      */   
/*      */   public static boolean actionGrowthRate(int iProvinceID) {
/* 4075 */     boolean out = false;
/*      */     
/* 4077 */     if (Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID) {
/* 4078 */       if (AA_KeyManager.SHIFT_HOLD || AA_KeyManager.CTRL_HOLD) {
/* 4079 */         for (int i = 0; i < 5; i++) {
/* 4080 */           if (!Game.getProvince(iProvinceID).addIncreaseGrowthRateInProvince(Game.player.iCivID)) {
/* 4081 */             Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseGrowthRateCost(iProvinceID), 100), Images.gold);
/*      */             
/*      */             break;
/*      */           } 
/* 4085 */           ProvinceDraw.addProvinceDot_GrowthRate(iProvinceID);
/* 4086 */           out = true;
/*      */         
/*      */         }
/*      */       
/*      */       }
/* 4091 */       else if (!Game.getProvince(iProvinceID).addIncreaseGrowthRateInProvince(Game.player.iCivID)) {
/* 4092 */         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(Game.getIncreaseGrowthRateCost(iProvinceID), 100), Images.gold);
/*      */       } else {
/*      */         
/* 4095 */         ProvinceDraw.addProvinceDot_GrowthRate(iProvinceID);
/* 4096 */         out = true;
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/* 4101 */     return out;
/*      */   }
/*      */   
/*      */   public static boolean actionInfrastructure(int provinceID) {
/* 4105 */     if (Game.getProvince(provinceID).getCivID() == Game.player.iCivID && 
/* 4106 */       addDevelopInfrastructureCost(provinceID)) {
/* 4107 */       ProvinceDraw.addProvinceDot_Infrastructure(provinceID);
/* 4108 */       return true;
/*      */     } 
/*      */ 
/*      */     
/* 4112 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean actionUnrest(int provinceID) {
/* 4117 */     if (Game.getProvince(provinceID).getRevulutionaryRisk() > 0.0F) {
/* 4118 */       if (Game.getProvince(provinceID).getRevulutionaryRisk() <= 0.0F) {
/* 4119 */         return false;
/*      */       }
/*      */       
/* 4122 */       if (Game.getProvince(provinceID).getCivID() != Game.player.iCivID) {
/* 4123 */         return false;
/*      */       }
/*      */       
/* 4126 */       if ((Game.getCiv(Game.player.iCivID)).fGold < GameValues.province.UNREST_DECREASE_COST_GOLD) {
/* 4127 */         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(GameValues.province.UNREST_DECREASE_COST_GOLD, 100), Images.gold);
/* 4128 */         return false;
/*      */       } 
/*      */       
/* 4131 */       if ((Game.getCiv(Game.player.iCivID)).fLegacy < GameValues.province.UNREST_DECREASE_COST_LEGACY) {
/* 4132 */         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(GameValues.province.UNREST_DECREASE_COST_LEGACY, 100), Images.legacy);
/* 4133 */         return false;
/*      */       } 
/*      */       
/* 4136 */       if (Game.revolutionManager.decreaseRevolutionaryRisk(Game.player.iCivID, provinceID)) {
/* 4137 */         InGame_Info.iCivID = Game.player.iCivID;
/* 4138 */         InGame_Info.iCivID2 = Game.player.iCivID;
/*      */         
/* 4140 */         Game.menuManager.rebuildInGame_Info(Game.lang.get("RevolutionaryRiskReduced"), Game.getProvince(provinceID).getProvinceName());
/* 4141 */         InGame_Info.imgID = Images.infoUnrest;
/*      */         
/* 4143 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 4147 */     return false;
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Province\InGame_ProvinceInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
