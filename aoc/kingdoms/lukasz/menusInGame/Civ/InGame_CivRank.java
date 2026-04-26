/*     */ package aoc.kingdoms.lukasz.menusInGame.Civ;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.civilization.CivilizationRanking;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag2;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Active_Click;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextIcon2_Horizontal;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_ID;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2Center;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_CivRank
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  41 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_CivRank() {
/*  44 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  46 */     int paddingLeft = Images.boxTitleBORDERWIDTH + CFG.PADDING;
/*     */     
/*  48 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  50 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  51 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  53 */     int buttonX = paddingLeft;
/*  54 */     int buttonY = CFG.PADDING * 2;
/*     */     
/*  56 */     int buttonH = ImageManager.getImage(Images.flagOverDefault).getHeight();
/*     */     
/*  58 */     int buttonW = (int)((menuWidth - paddingLeft * 2 - ImageManager.getImage(Images.flagOverDefault).getWidth() - CFG.PADDING * 2) * 0.65F);
/*  59 */     int buttonW2 = (int)((menuWidth - paddingLeft * 2 - ImageManager.getImage(Images.flagOverDefault).getWidth() - CFG.PADDING * 2) * 0.35F);
/*     */ 
/*     */     
/*  62 */     int paddingLeft2 = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*  63 */     int c0W = menuWidth - paddingLeft2 * 2;
/*     */     
/*  65 */     menuElements.add(new ButtonStatsRectIMG_Active_Click(Game.lang.get("Civilizations") + ": " + CFG.getNumberWithSpaces("" + Game.getCivilizationsInGame()), Images.council, paddingLeft2, buttonY, c0W, buttonH, ImageManager.getImage(Images.council).getWidth(), 0)
/*     */         {
/*     */           public void actionElement() {
/*  68 */             Game.menuManager.rebuildInGame_Civ();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  73 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  74 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  76 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("OpenTheDiplomacyView"), Colors.HOVER_GOLD));
/*  77 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.diplomacy, CFG.PADDING, 0));
/*  78 */             nElements.add(new MenuElement_HoverElement(nData));
/*  79 */             nData.clear();
/*     */             
/*  81 */             this.menuElementHover = new MenuElement_Hover(nElements, true);
/*     */           }
/*     */         });
/*  84 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/*  86 */     int maxIconWidth = ImageManager.getImage(Images.council).getWidth() + CFG.PADDING * 2;
/*  87 */     int buttonW_Rank = (menuWidth - paddingLeft2 * 2 - CFG.PADDING) / 2;
/*     */     int i;
/*  89 */     for (i = 0; i < GameValues.civRank.CIV_RANK_MANPOWER_MAX.length; ) {
/*  90 */       if (i % 2 == 0) {
/*  91 */         buttonX = paddingLeft;
/*     */       } else {
/*     */         
/*  94 */         buttonX = paddingLeft + CFG.PADDING + buttonW_Rank;
/*     */       } 
/*     */       
/*  97 */       menuElements.add(new TextIcon2_Horizontal(
/*  98 */             CivilizationRanking.getCivilizationRank_Name(i), 
/*  99 */             CivilizationRanking.getCivilizationRank_IMG(i), buttonX, buttonY, buttonW_Rank, CFG.BUTTON_HEIGHT3, maxIconWidth)
/*     */           {
/*     */             int id;
/*     */             
/*     */             public void buildElementHover() {
/* 104 */               this.menuElementHover = CivilizationRanking.buildElementHover(this.id, this.id);
/*     */             }
/*     */ 
/*     */             
/*     */             public void setCurrent(int nCurrent) {
/* 109 */               this.id = nCurrent;
/*     */             }
/*     */           });
/* 112 */       ((MenuElement)menuElements.get(menuElements.size() - 1)).setCurrent(i);
/*     */       
/* 114 */       i++;
/* 115 */       if (i % 2 == 0) {
/* 116 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     int iSize;
/* 120 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 121 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 122 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 126 */     buttonX = paddingLeft;
/*     */ 
/*     */     
/* 129 */     List<Integer> tCivs = new ArrayList<>();
/*     */     
/* 131 */     for (int j = 1; j < Game.getCivsSize(); j++) {
/* 132 */       if (Game.getCiv(j).getNumOfProvinces() > 0) {
/* 133 */         tCivs.add(Integer.valueOf(j));
/*     */       }
/*     */     } 
/*     */     
/* 137 */     int currentRankID = 5;
/*     */     
/* 139 */     while (tCivs.size() > 0) {
/* 140 */       int bestID = 0;
/*     */       
/* 142 */       for (int n = 0, i1 = tCivs.size(); n < i1; n++) {
/* 143 */         if (Game.getCiv(((Integer)tCivs.get(bestID)).intValue()).getNumOfProvinces() < Game.getCiv(((Integer)tCivs.get(n)).intValue()).getNumOfProvinces()) {
/* 144 */           bestID = n;
/*     */         }
/*     */       } 
/*     */       
/* 148 */       if ((Game.getCiv(((Integer)tCivs.get(bestID)).intValue())).iCivRankID != currentRankID) {
/* 149 */         currentRankID = (Game.getCiv(((Integer)tCivs.get(bestID)).intValue())).iCivRankID;
/*     */         
/* 151 */         menuElements.add(new Text_Title_v2Center(Game.lang.get("CivilizationRank") + ": " + CivilizationRanking.getCivilizationRank_Name(currentRankID), -1, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 6));
/* 152 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight();
/*     */         
/* 154 */         buttonX = Images.boxTitleBORDERWIDTH;
/* 155 */         menuElements.add(new Text_Title_v2Center(Game.lang.get("Civilization"), -1, CFG.FONT_REGULAR_SMALL, buttonX, buttonY, menuWidth - buttonW2 - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4));
/* 156 */         buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/* 157 */         menuElements.add(new Text_Title_v2Center(Game.lang.get("Provinces"), -1, CFG.FONT_REGULAR_SMALL, buttonX, buttonY, menuWidth - buttonX - Images.boxTitleBORDERWIDTH, CFG.TEXT_HEIGHT + CFG.PADDING * 4));
/* 158 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */ 
/*     */       
/* 162 */       buttonX = paddingLeft;
/*     */       
/* 164 */       menuElements.add(new ButtonFlag2(((Integer)tCivs.get(bestID)).intValue(), buttonX, buttonY, true)
/*     */           {
/*     */             public void actionElement() {
/* 167 */               if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0) {
/* 168 */                 if (!Game.getProvince(Game.getCiv(getCurrent()).getCapitalProvinceID()).getDrawProvince()) {
/* 169 */                   Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */                 }
/*     */                 
/* 172 */                 Game.setActiveProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/* 173 */                 ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */                 
/* 175 */                 Game.menuManager.rebuildInGame_Civ();
/*     */               } 
/*     */             }
/*     */           });
/* 179 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 181 */       menuElements.add(new Text_StaticBG_ID(Game.getCiv(((Integer)tCivs.get(bestID)).intValue()).getCivName(), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, buttonW, buttonH, ((Integer)tCivs.get(bestID)).intValue())
/*     */           {
/*     */             public void actionElement() {
/* 184 */               if (Game.getCiv(getCurrent()).getCapitalProvinceID() >= 0) {
/* 185 */                 Game.mapCoords.centerToProvinceID(Game.getCiv(getCurrent()).getCapitalProvinceID());
/*     */               }
/*     */             }
/*     */           });
/* 189 */       buttonX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth() + CFG.PADDING;
/*     */       
/* 191 */       menuElements.add(new Text_StaticBG("" + Game.getCiv(((Integer)tCivs.get(bestID)).intValue()).getNumOfProvinces(), CFG.FONT_REGULAR_SMALL, -1, buttonX, buttonY, buttonW2, buttonH)
/*     */           {
/*     */             public void buildElementHover() {
/* 194 */               List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 195 */               List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */               
/* 197 */               nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("NumberOfProvinces") + ": "));
/* 198 */               nData.add(new MenuElement_HoverElement_Type_Text(getText(), Colors.HOVER_GOLD));
/* 199 */               nData.add(new MenuElement_HoverElement_Type_Image(Images.provinces, CFG.PADDING, 0));
/* 200 */               nElements.add(new MenuElement_HoverElement(nData));
/* 201 */               nData.clear();
/*     */               
/* 203 */               this.menuElementHover = new MenuElement_Hover(nElements);
/*     */             }
/*     */           });
/* 206 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */ 
/*     */       
/* 210 */       tCivs.remove(bestID);
/*     */     } 
/*     */ 
/*     */     
/* 214 */     buttonY = 0;
/*     */     
/* 216 */     for (int k = 0, m = menuElements.size(); k < m; k++) {
/* 217 */       if (buttonY < ((MenuElement)menuElements.get(k)).getPosY() + ((MenuElement)menuElements.get(k)).getHeight() + CFG.PADDING) {
/* 218 */         buttonY = ((MenuElement)menuElements.get(k)).getPosY() + ((MenuElement)menuElements.get(k)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 222 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 224 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 226 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("CivilizationRank"), false, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 229 */             return InGame_CivRank.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 236 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 237 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)(CFG.BUTTON_WIDTH * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 240 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 241 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth() + Images.boxTitleBORDERWIDTH, getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 242 */     ImageManager.getImage(Images.rulerOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.rulerOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.rulerOver).getHeight()));
/*     */     
/* 244 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 249 */     super.updateLanguage();
/*     */     
/* 251 */     getTitle().setText(Game.lang.get("Civilizations"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 256 */     super.setVisible(visible);
/* 257 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Civ\InGame_CivRank.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */