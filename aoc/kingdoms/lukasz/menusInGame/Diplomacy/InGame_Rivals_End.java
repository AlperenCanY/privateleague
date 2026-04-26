/*     */ package aoc.kingdoms.lukasz.menusInGame.Diplomacy;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Diplomacy.M_RivalsEnd_Player;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_ImageSparks;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_StaticBG_RulerTitle;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Rivals_End
/*     */   extends Menu
/*     */ {
/*     */   public static final int ANIMATION_TIME = 60;
/*  42 */   public static long lTime = 0L;
/*     */   
/*     */   public static int endRivalryWithCivID;
/*     */   
/*     */   public InGame_Rivals_End() {
/*  47 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  49 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  50 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  52 */     int menuWidth = ImageManager.getImage(Images.insideTop500).getWidth();
/*     */     
/*  54 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  56 */     int buttonYPadding = CFG.PADDING * 2;
/*  57 */     int buttonY = buttonYPadding;
/*  58 */     int buttonX = paddingLeft;
/*     */     
/*  60 */     int rightW = menuWidth - paddingLeft * 2 - ButtonFlag.getButtonWidth() - CFG.PADDING * 2;
/*  61 */     int rightH = (ButtonFlag.getButtonHeight() - CFG.PADDING) / 2;
/*     */     
/*  63 */     menuElements.add(new ButtonFlag(endRivalryWithCivID, buttonX, buttonY, true)
/*     */         {
/*     */           public int getFlagCivID() {
/*  66 */             return this.iCivID;
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  71 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  72 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  74 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.iCivID, Game.lang.get("Provinces") + ": " + Game.getCiv(this.iCivID).getNumOfProvinces()));
/*  75 */             nElements.add(new MenuElement_HoverElement(nData));
/*  76 */             nData.clear();
/*     */             
/*  78 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Population") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*  79 */             nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + Game.getCiv(this.iCivID).getPopulationTotal()), CFG.FONT_BOLD_SMALL, Colors.COLOR_POPULATION));
/*  80 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.population, CFG.PADDING, 0));
/*  81 */             nElements.add(new MenuElement_HoverElement(nData));
/*  82 */             nData.clear();
/*     */             
/*  84 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/*  88 */     menuElements.add(new Text_StaticBG_RulerTitle(Game.getCiv(endRivalryWithCivID).getCivName(), buttonX + ButtonFlag.getButtonWidth() + CFG.PADDING * 2, buttonY, rightW, rightH)
/*     */         {
/*     */           public void actionElement() {
/*  91 */             Game.mapCoords.centerToProvinceID(Game.getCiv(InGame_Rivals_End.endRivalryWithCivID).getCapitalProvinceID());
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/*  96 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  97 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/*  99 */             nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(InGame_Rivals_End.endRivalryWithCivID, Game.lang.get("Provinces") + ": " + Game.getCiv(InGame_Rivals_End.endRivalryWithCivID).getNumOfProvinces()));
/* 100 */             nElements.add(new MenuElement_HoverElement(nData));
/* 101 */             nData.clear();
/*     */             
/* 103 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Capital") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 104 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(Game.getCiv(InGame_Rivals_End.endRivalryWithCivID).getCapitalProvinceID()).getProvinceName(), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 105 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.capital, CFG.PADDING, 0));
/* 106 */             nElements.add(new MenuElement_HoverElement(nData));
/* 107 */             nData.clear();
/*     */             
/* 109 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 113 */     menuElements.add(new ButtonStatsRectIMG_Bonuses(Game.lang
/* 114 */           .get("Legacy") + ": ", "" + 
/* 115 */           CFG.getPrecision2(GameValues.rivals.END_RIVALRY_COST_LEGACY, 100), Images.legacy, buttonX + 
/*     */           
/* 117 */           ButtonFlag.getButtonWidth() + CFG.PADDING * 2, buttonY + rightH + CFG.PADDING, rightW, rightH, ImageManager.getImage(Images.gold).getWidth())
/*     */         {
/*     */           public Color getColorBonus()
/*     */           {
/* 121 */             return Colors.getColorNegative(false, getIsHovered());
/*     */           }
/*     */         });
/* 124 */     buttonY += ButtonFlag.getButtonHeight() + buttonYPadding;
/*     */     
/* 126 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 129 */             Game.menuManager.setVisibleInGame_PopUp(false);
/*     */           }
/*     */         });
/* 132 */     menuElements.add(new ButtonGame_ImageSparks(Game.lang.get("EndRivalry"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true, Images.rivals)
/*     */         {
/*     */           public void actionElement() {
/* 135 */             InGame_Rivals_End.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 140 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 141 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 143 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("EndRivalry") + ": ", CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 144 */             nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear("" + Game.getCiv(InGame_Rivals_End.endRivalryWithCivID).getCivName(), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 145 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.rivals, CFG.PADDING, 0));
/* 146 */             nElements.add(new MenuElement_HoverElement(nData));
/* 147 */             nData.clear();
/*     */             
/* 149 */             nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Legacy") + ": ", CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 150 */             nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(GameValues.rivals.END_RIVALRY_COST_LEGACY, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_NEGATIVE));
/* 151 */             nData.add(new MenuElement_HoverElement_Type_Image(Images.legacy, CFG.PADDING, 0));
/* 152 */             nElements.add(new MenuElement_HoverElement(nData));
/* 153 */             nData.clear();
/*     */             
/* 155 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/* 158 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 160 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - titleHeight - menuY);
/*     */     
/* 162 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, buttonY)));
/*     */     
/* 164 */     initMenu((MenuTitle)new MenuTitleIMG(Game.lang.get("EndRivalry"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 167 */             return InGame_Rivals_End.lTime;
/*     */           }
/* 169 */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, Math.min((int)(CFG.GAME_HEIGHT * 0.2F), CFG.GAME_HEIGHT / 2 - (menuHeight + titleHeight) / 2), menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 174 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 175 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT * 3 / 5 + (int)((CFG.BUTTON_HEIGHT * 3 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 178 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 179 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 180 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 182 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 187 */     super.setVisible(visible);
/* 188 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 192 */     if ((Game.getCiv(Game.player.iCivID)).fLegacy < Math.abs(GameValues.rivals.END_RIVALRY_COST_LEGACY)) {
/* 193 */       Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(GameValues.rivals.END_RIVALRY_COST_LEGACY, 100), Images.legacy);
/*     */       
/*     */       return;
/*     */     } 
/* 197 */     if ((Game.getCiv(Game.player.iCivID)).diplomacy.isRival(endRivalryWithCivID)) {
/* 198 */       endRivalry(Game.player.iCivID, endRivalryWithCivID);
/*     */       
/* 200 */       M_RivalsEnd_Player.serializeCommand(Game.player.iCivID, endRivalryWithCivID);
/*     */       
/* 202 */       InGame_Info.iCivID = Game.player.iCivID;
/* 203 */       InGame_Info.iCivID2 = endRivalryWithCivID;
/*     */       
/* 205 */       Game.menuManager.rebuildInGame_Info(Game.lang.get("EndOfRivalry"), Game.getCiv(Game.player.iCivID).getCivName() + " - " + Game.getCiv(endRivalryWithCivID).getCivName());
/* 206 */       InGame_Info.imgID = Images.infoDiplomacy;
/*     */       
/* 208 */       if (Game.menuManager.getVisibleInGame_Civ()) {
/* 209 */         Game.menuManager.rebuildInGame_Civ(true);
/* 210 */         InGame_Civ.lTime = 0L;
/*     */       } 
/*     */     } else {
/*     */       
/* 214 */       Game.menuManager.addToast_Error(Game.lang.get("NotFound"), Images.rivals);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 219 */     Game.menuManager.setVisibleInGame_PopUp(false);
/*     */   }
/*     */   
/*     */   public static final void endRivalry(int fromCivID, int toCivID) {
/* 223 */     (Game.getCiv(fromCivID)).diplomacy.removeRival(toCivID);
/*     */     
/* 225 */     (Game.getCiv(fromCivID)).fLegacy += GameValues.rivals.END_RIVALRY_COST_LEGACY;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Diplomacy\InGame_Rivals_End.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */