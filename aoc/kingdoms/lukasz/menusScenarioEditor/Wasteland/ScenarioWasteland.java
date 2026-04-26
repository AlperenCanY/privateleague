/*     */ package aoc.kingdoms.lukasz.menusScenarioEditor.Wasteland;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRegionsManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Minimap;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Static;
/*     */ import aoc.kingdoms.lukasz.menusEditor.GameCivs;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class ScenarioWasteland
/*     */   extends Menu
/*     */ {
/*     */   public ScenarioWasteland() {
/*  33 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  35 */     menuElements.add(new Minimap(0, 0)
/*     */         {
/*     */           public int getPosX() {
/*  38 */             return CFG.GAME_WIDTH - getWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  43 */             return CFG.GAME_HEIGHT - getHeight();
/*     */           }
/*     */         });
/*     */     
/*  47 */     menuElements.add(new Text_Static(Game.lang.get("CustomizeWasteland"), CFG.PADDING, CFG.BUTTON_HEIGHT + CFG.PADDING * 3)
/*     */         {
/*     */           public int getPosX() {
/*  50 */             return CFG.GAME_WIDTH - CFG.PADDING * 4 - getTextWidth();
/*     */           }
/*     */ 
/*     */           
/*     */           public int getPosY() {
/*  55 */             return ScenarioWasteland.this.getMenuElement(0).getPosY() - CFG.PADDING - getHeight();
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  60 */             Images.statsBG.draw2(oSB, getPosX() - CFG.PADDING * 3 + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4);
/*  61 */             Images.statsBG2.draw2(oSB, getPosX() - CFG.PADDING * 3 + Images.statsBG.getWidth() + iTranslateX, getPosY() - CFG.PADDING * 2 + iTranslateY, getWidth() + CFG.PADDING * 6 - Images.statsBG.getWidth(), getHeight() + CFG.PADDING * 4, true, false);
/*  62 */             super.draw(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  67 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  68 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  70 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Help")));
/*  71 */             nElements.add(new MenuElement_HoverElement(nData));
/*  72 */             nData.clear();
/*     */             
/*  74 */             nData.add(new MenuElement_HoverElement_Type_Line());
/*  75 */             nElements.add(new MenuElement_HoverElement(nData));
/*  76 */             nData.clear();
/*     */             
/*  78 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CustomizeWasteland"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/*  79 */             nElements.add(new MenuElement_HoverElement(nData));
/*  80 */             nData.clear();
/*     */             
/*  82 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SetWhichProvincesOfTheWorldAreWasteland"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/*  83 */             nElements.add(new MenuElement_HoverElement(nData));
/*  84 */             nData.clear();
/*     */             
/*  86 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/*  90 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  93 */             setText(Game.lang.get("Back"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/*  98 */             CFG.brushTool = false;
/*  99 */             Game.menuManager.setViewID(View.SCENARIO_WASTELAND_CONTINENTS);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 104 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 105 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 107 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("SelectRegions"), Colors.HOVER_GOLD));
/* 108 */             nElements.add(new MenuElement_HoverElement(nData));
/* 109 */             nData.clear();
/*     */             
/* 111 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 115 */     menuElements.add(new ButtonMain("", 1, -1, CFG.PADDING * 2 + CFG.BUTTON_WIDTH * 2, CFG.PADDING, CFG.BUTTON_WIDTH, true)
/*     */         {
/*     */           protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 118 */             oSB.setColor(Colors.getColorTopStats(isActive, getIsHovered()));
/* 119 */             ImageManager.getImage(Images.information).draw(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.information).getWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.information).getHeight() / 2 + iTranslateY);
/* 120 */             oSB.setColor(Color.WHITE);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 125 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 126 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 128 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("Help")));
/* 129 */             nElements.add(new MenuElement_HoverElement(nData));
/* 130 */             nData.clear();
/*     */             
/* 132 */             nData.add(new MenuElement_HoverElement_Type_Line());
/* 133 */             nElements.add(new MenuElement_HoverElement(nData));
/* 134 */             nData.clear();
/*     */             
/* 136 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CustomizeWasteland"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 137 */             nElements.add(new MenuElement_HoverElement(nData));
/* 138 */             nData.clear();
/*     */             
/* 140 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SetWhichProvincesOfTheWorldAreWasteland"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 141 */             nElements.add(new MenuElement_HoverElement(nData));
/* 142 */             nData.clear();
/*     */             
/* 144 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 148 */     menuElements.add(new ButtonMain(null, 1, -1, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING, CFG.PADDING, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/* 151 */             setText(Game.lang.get("Next"));
/*     */           }
/*     */ 
/*     */           
/*     */           public void actionElement() {
/* 156 */             GameCivs.sSearch = "";
/* 157 */             ScenarioWasteland.lUndo.clear();
/* 158 */             Game.iActiveProvince = -1;
/* 159 */             CFG.brushTool = false;
/* 160 */             Game.menuManager.setViewID(View.SCENARIO_CIVILIZATIONS);
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 165 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 166 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 168 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("ManageCivilizations"), Colors.HOVER_GOLD));
/* 169 */             nElements.add(new MenuElement_HoverElement(nData));
/* 170 */             nData.clear();
/*     */             
/* 172 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 176 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 181 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 3 + CFG.PADDING * 3 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, true, true);
/* 182 */     ImageManager.getImage(Images.boxBIG).draw2(oSB, CFG.GAME_WIDTH - CFG.BUTTON_WIDTH * 2 - CFG.PADDING * 2 - Images.boxTitleBORDERWIDTH + iTranslateX, iTranslateY, CFG.BUTTON_WIDTH * 2 + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH, false, true);
/*     */     
/* 184 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void actionUpdateData(boolean addUndo) {
/* 190 */     if (Game.iActiveProvince >= 0 && !Game.getProvince(Game.iActiveProvince).getSeaProvince()) {
/* 191 */       if ((Game.getProvince(Game.iActiveProvince)).isCapital && bSetWasteland_AvailableProvinces) {
/*     */         return;
/*     */       }
/*     */       
/* 195 */       if (addUndo) {
/* 196 */         addUndo(Game.iActiveProvince);
/*     */       }
/*     */       
/* 199 */       if (bSetWasteland_AvailableProvinces && Game.getProvince(Game.iActiveProvince).getCivID() > 0) {
/* 200 */         int tCivID = Game.getProvince(Game.iActiveProvince).getCivID();
/*     */         
/* 202 */         Game.getCiv(Game.getProvince(Game.iActiveProvince).getCivID()).removeProvince(Game.iActiveProvince);
/* 203 */         Game.getProvince(Game.iActiveProvince).setCivID_Just(0);
/* 204 */         CivilizationRegionsManager.buildCivilizationsRegion(tCivID);
/*     */       } 
/*     */       
/* 207 */       Game.getProvince(Game.iActiveProvince).setWasteland(bSetWasteland_AvailableProvinces ? 1 : -1);
/*     */       
/* 209 */       Game.updateProvincesInView = true;
/* 210 */       CivilizationRegionsManager.updateRegionsInView = true;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean bSetWasteland_AvailableProvinces = true;
/* 215 */   public static List<Undo> lUndo = new ArrayList<>();
/*     */   
/*     */   public static class Undo {
/*     */     public int iProvinceID;
/*     */     public int iState;
/*     */     
/*     */     public Undo(int iProvinceID, int iState) {
/* 222 */       this.iProvinceID = iProvinceID;
/* 223 */       this.iState = iState;
/*     */     }
/*     */   }
/*     */   
/*     */   private static final void addUndo(int nProvinceID) {
/* 228 */     if (nProvinceID < 0) {
/*     */       return;
/*     */     }
/*     */     
/* 232 */     if (((Game.getProvince(nProvinceID).getWasteland() >= 0)) != bSetWasteland_AvailableProvinces) {
/* 233 */       if (lUndo.size() > 50) {
/* 234 */         lUndo.remove(0);
/*     */       }
/*     */       
/* 237 */       lUndo.add(new Undo(nProvinceID, Game.getProvince(nProvinceID).getWasteland()));
/*     */     } 
/*     */   }
/*     */   
/*     */   protected static void popUndo() {
/* 242 */     if (lUndo.size() > 0) {
/* 243 */       Game.iActiveProvince = ((Undo)lUndo.get(lUndo.size() - 1)).iProvinceID;
/* 244 */       bSetWasteland_AvailableProvinces = (((Undo)lUndo.get(lUndo.size() - 1)).iState >= 0);
/* 245 */       actionUpdateData(false);
/*     */       
/* 247 */       if (!Game.getProvince(Game.iActiveProvince).getDrawProvince()) {
/* 248 */         Game.mapCoords.centerToProvinceID(Game.iActiveProvince);
/*     */       }
/*     */       
/* 251 */       lUndo.remove(lUndo.size() - 1);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusScenarioEditor\Wasteland\ScenarioWasteland.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */