/*     */ package aoc.kingdoms.lukasz.menu_element;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.map.war.War;
/*     */ import aoc.kingdoms.lukasz.map.war.WarCivilization;
/*     */ import aoc.kingdoms.lukasz.map.war.WarManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonusFlag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Center;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text_Desc;
/*     */ import aoc.kingdoms.lukasz.menusInGame.InGame_War;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class MessageWar
/*     */   extends Button
/*     */ {
/*  43 */   public static int warMaskY = 0;
/*     */   
/*     */   public String key;
/*  46 */   private int iCivID = 1;
/*     */   
/*  48 */   public int lastValue = -9415629;
/*     */   
/*  50 */   public Color colorText = Color.WHITE;
/*     */ 
/*     */ 
/*     */   
/*     */   public MessageWar(int iPosX, int iPosY, boolean isClickable, int iCivID, String key) {
/*  55 */     this.iCivID = iCivID;
/*  56 */     this.key = key;
/*     */     
/*  58 */     init("", CFG.FONT_BOLD_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.warBG).getWidth(), ImageManager.getImage(Images.warBG).getHeight(), isClickable, true, false, false);
/*     */     
/*  60 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*  61 */     getTextToDraw();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  66 */     ImageManager.getImage(Images.warBG).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/*  68 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*  70 */     Game.getCiv(this.iCivID).getFlag().getTexture().bind(1);
/*  71 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/*  73 */     ImageManager.getImage(Images.warMask).draw(oSB, getPosX() + ImageManager.getImage(Images.warBG).getWidth() / 2 - ImageManager.getImage(Images.warMask).getWidth() / 2 + iTranslateX, 
/*  74 */         getPosY() + warMaskY + 
/*  75 */         ImageManager.getImage(Images.warBG).getHeight() / 2 - ImageManager.getImage(Images.warMask).getHeight() / 2 + iTranslateY);
/*     */     
/*  77 */     oSB.flush();
/*  78 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/*  80 */     ImageManager.getImage(Images.warOver).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/*  82 */     if (getIsHovered()) {
/*  83 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.5F));
/*  84 */       ImageManager.getImage(Images.warOver).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     } 
/*  86 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  91 */     oSB.setColor(new Color(Colors.COLOR_STATS_RECT_BG.r, Colors.COLOR_STATS_RECT_BG.g, Colors.COLOR_STATS_RECT_BG.b, 1.0F));
/*     */     
/*  93 */     Images.gradientXY.draw(oSB, getPosX() + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() - this.iTextHeight + iTranslateY, getWidth() - CFG.PADDING * 4, this.iTextHeight + CFG.PADDING / 2, false, true);
/*  94 */     oSB.setColor(Color.WHITE);
/*     */     
/*  96 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - this.iTextWidth / 2 + iTranslateX, getPosY() + getHeight() - this.iTextHeight + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/*     */     try {
/* 102 */       if (WarManager.lWars.containsKey(this.key) && 
/* 103 */         this.lastValue != (int)((War)WarManager.lWars.get(this.key)).warScore) {
/* 104 */         boolean playSound = (Math.abs(this.lastValue) < GameValues.peace.WAR_MAKE_DEMANDS_MIN_WAR_SCORE);
/*     */         
/* 106 */         this.lastValue = (int)((War)WarManager.lWars.get(this.key)).warScore;
/* 107 */         int lastValue2 = this.lastValue * ((War)WarManager.lWars.get(this.key)).getWarScore_Side(this.iCivID);
/*     */         
/* 109 */         if (playSound && Math.abs(this.lastValue) >= GameValues.peace.WAR_MAKE_DEMANDS_MIN_WAR_SCORE) {
/* 110 */           Game.soundsManager.playSound(SoundsManager.SOUND_WAR_END);
/*     */         }
/*     */         
/* 113 */         if (lastValue2 == 0) {
/* 114 */           this.colorText = Colors.COLOR_TOP_STATS3;
/*     */         }
/* 116 */         else if (lastValue2 < 0) {
/* 117 */           this.colorText = Colors.HOVER_NEGATIVE;
/*     */         }
/* 119 */         else if (lastValue2 >= GameValues.peace.WAR_MAKE_DEMANDS_MIN_WAR_SCORE) {
/* 120 */           this.colorText = Colors.HOVER_GOLD;
/*     */         } else {
/*     */           
/* 123 */           this.colorText = Colors.HOVER_POSITIVE;
/*     */         } 
/*     */ 
/*     */         
/* 127 */         setText(((lastValue2 > 0) ? "+" : "") + Math.min(100, Math.max(-100, lastValue2)) + "%");
/*     */       }
/*     */     
/* 130 */     } catch (Exception ex) {
/* 131 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 134 */     return super.getTextToDraw();
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/* 139 */     if (getIsHovered()) {
/* 140 */       return Colors.getColorTopStats3(isActive, getIsHovered());
/*     */     }
/*     */     
/* 143 */     return this.colorText;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 149 */     if (Game.menuManager.getVisibleInGame_War() && InGame_War.key.equals(this.key)) {
/* 150 */       Game.menuManager.setVisibleInGame_War(false);
/*     */     } else {
/*     */       
/* 153 */       Game.gameActiveProvince.resetLastActiveProvince();
/* 154 */       Game.setActiveProvinceID(-1);
/*     */       
/* 156 */       Game.clearActiveArmy();
/*     */       
/* 158 */       Game.menuManager.showInGame_Battle_HideMenus();
/*     */       
/* 160 */       InGame_War.key = this.key;
/* 161 */       Game.menuManager.rebuildInGame_War();
/*     */       
/* 163 */       if (Game.mapModes.iActiveMapModeID != Game.mapModes.MODE_WAR_VIEW) {
/* 164 */         Game.mapModes.setActiveViewID(Game.mapModes.MODE_WAR_VIEW);
/*     */       } else {
/* 166 */         Game.mapModes.updateWarView(InGame_War.key);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 173 */     super.setIsHovered(isHovered);
/*     */     
/* 175 */     if (isHovered) {
/* 176 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = this.iCivID;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 182 */     this.menuElementHover = getHoverWar(this.key, this.iCivID);
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHoverWar(String key, int iCivID) {
/*     */     try {
/* 187 */       if (key == null) {
/* 188 */         return null;
/*     */       }
/*     */       
/* 191 */       if (WarManager.lWars.containsKey(key)) {
/* 192 */         List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 193 */         List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */         
/* 195 */         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Attackers"), CFG.FONT_BOLD, Colors.HOVER_NEGATIVE));
/* 196 */         nElements.add(new MenuElement_HoverElement(nData));
/* 197 */         nData.clear();
/*     */         
/* 199 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(0)).iCivID).getCivName(), "", ((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(0)).iCivID, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 200 */         nElements.add(new MenuElement_HoverElement(nData));
/* 201 */         nData.clear();
/*     */         
/* 203 */         if (((War)WarManager.lWars.get(key)).lAggressors.size() > 1) {
/* 204 */           for (int i = 1; i < ((War)WarManager.lWars.get(key)).lAggressors.size() && i < 9; i++) {
/* 205 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(i)).iCivID, 0, CFG.PADDING));
/*     */           }
/* 207 */           nElements.add(new MenuElement_HoverElement(nData));
/* 208 */           nData.clear();
/*     */           
/* 210 */           nData.add(new MenuElement_HoverElement_Type_Empty());
/* 211 */           nElements.add(new MenuElement_HoverElement(nData));
/* 212 */           nData.clear();
/*     */         } 
/*     */         
/* 215 */         nData.add(new MenuElement_HoverElement_Type_Empty());
/* 216 */         nElements.add(new MenuElement_HoverElement(nData));
/* 217 */         nData.clear();
/*     */         
/* 219 */         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Center(Game.lang.get("Defenders"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 220 */         nElements.add(new MenuElement_HoverElement(nData));
/* 221 */         nData.clear();
/*     */         
/* 223 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonusFlag(Game.getCiv(((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(0)).iCivID).getCivName(), "", ((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(0)).iCivID, CFG.FONT_BOLD_SMALL, CFG.FONT_BOLD_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 224 */         nElements.add(new MenuElement_HoverElement(nData));
/* 225 */         nData.clear();
/*     */         
/* 227 */         if (((War)WarManager.lWars.get(key)).lDefenders.size() > 1) {
/* 228 */           for (int i = 1; i < ((War)WarManager.lWars.get(key)).lDefenders.size() && i < 9; i++) {
/* 229 */             nData.add(new MenuElement_HoverElement_Type_FlagTitle(((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(i)).iCivID, 0, CFG.PADDING));
/*     */           }
/* 231 */           nElements.add(new MenuElement_HoverElement(nData));
/* 232 */           nData.clear();
/*     */           
/* 234 */           nData.add(new MenuElement_HoverElement_Type_Empty());
/* 235 */           nElements.add(new MenuElement_HoverElement(nData));
/* 236 */           nData.clear();
/*     */         } 
/*     */ 
/*     */         
/* 240 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 241 */         nElements.add(new MenuElement_HoverElement(nData));
/* 242 */         nData.clear();
/*     */         
/* 244 */         float lastValue2 = ((War)WarManager.lWars.get(key)).getWarScore_Side(iCivID);
/*     */         
/* 246 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("WarScore") + ": ", CFG.FONT_BOLD));
/* 247 */         nData.add(new MenuElement_HoverElement_Type_TextTitle(CFG.getPrecision2(Math.min(Math.max(((War)WarManager.lWars.get(key)).warScore * lastValue2, -100.0F), 100.0F), 1) + "%", CFG.FONT_BOLD, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 248 */         nData.add(new MenuElement_HoverElement_Type_ImageTitle(Images.victoryPoints, CFG.PADDING, 0));
/* 249 */         nElements.add(new MenuElement_HoverElement(nData));
/* 250 */         nData.clear();
/*     */         
/* 252 */         if (Math.abs(((War)WarManager.lWars.get(key)).warScore) >= 1.0F) {
/* 253 */           nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("InFavorOf") + ": ", CFG.FONT_REGULAR));
/* 254 */           nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.getCiv((((War)WarManager.lWars.get(key)).warScore > 0.0F) ? ((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(0)).iCivID : ((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(0)).iCivID).getCivName(), CFG.FONT_BOLD, Colors.HOVER_POSITIVE));
/* 255 */           nData.add(new MenuElement_HoverElement_Type_FlagTitle((((War)WarManager.lWars.get(key)).warScore > 0.0F) ? ((WarCivilization)((War)WarManager.lWars.get(key)).lAggressors.get(0)).iCivID : ((WarCivilization)((War)WarManager.lWars.get(key)).lDefenders.get(0)).iCivID, CFG.PADDING, 0));
/* 256 */           nElements.add(new MenuElement_HoverElement(nData));
/* 257 */           nData.clear();
/*     */         } 
/*     */         
/* 260 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 261 */         nElements.add(new MenuElement_HoverElement(nData));
/* 262 */         nData.clear();
/*     */         
/* 264 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("OccupiedProvinces") + ": ", CFG.FONT_REGULAR_SMALL));
/* 265 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(((War)WarManager.lWars.get(key)).warScoreFromOccupiedProvinces * lastValue2, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 266 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.victoryPoints, CFG.PADDING, 0));
/* 267 */         nElements.add(new MenuElement_HoverElement(nData));
/* 268 */         nData.clear();
/*     */         
/* 270 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("WarScoreFromBattles") + ": ", CFG.FONT_REGULAR_SMALL));
/* 271 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(((War)WarManager.lWars.get(key)).warScoreFromBattles * lastValue2, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 272 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.victoryPoints, CFG.PADDING, 0));
/* 273 */         nElements.add(new MenuElement_HoverElement(nData));
/* 274 */         nData.clear();
/*     */         
/* 276 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("TickingWarScore") + ": ", CFG.FONT_REGULAR_SMALL));
/* 277 */         nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(((War)WarManager.lWars.get(key)).tickingWarScore * lastValue2, 10) + "%", CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 278 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.victoryPoints, CFG.PADDING, 0));
/* 279 */         nElements.add(new MenuElement_HoverElement(nData));
/* 280 */         nData.clear();
/*     */         
/* 282 */         nData.add(new MenuElement_HoverElement_Type_Line());
/* 283 */         nElements.add(new MenuElement_HoverElement(nData));
/* 284 */         nData.clear();
/*     */         
/* 286 */         nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("WarStarted") + ": ", CFG.FONT_REGULAR_SMALL));
/* 287 */         nData.add(new MenuElement_HoverElement_Type_Text(Game_Calendar.getDate_ByTurnID(((War)WarManager.lWars.get(key)).iWarTurnID), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 288 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.time, CFG.PADDING, 0));
/* 289 */         nElements.add(new MenuElement_HoverElement(nData));
/* 290 */         nData.clear();
/*     */ 
/*     */         
/* 293 */         if (Math.abs(((War)WarManager.lWars.get(key)).warScore) < GameValues.war.WAR_AUTO_WHITE_PEACE_IF_WARSCORE_BELOW) {
/* 294 */           nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("AWhitePeaceWillBeAutomaticallySignedIfThereIsNoActivityForACertainPeriodAndTheWarscoreRemainsLow"), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/* 295 */           nElements.add(new MenuElement_HoverElement(nData, false));
/* 296 */           nData.clear();
/*     */           
/* 298 */           nData.add(new MenuElement_HoverElement_Type_Text_Desc(Game.lang.get("WhitePeace") + ": " + 
/* 299 */                 Game_Calendar.getDate_ByTurnID(((War)WarManager.lWars.get(key)).lastFight_TurnID + GameValues.war.WAR_AUTO_WHITE_PEACE_IF_NOTHING_HAPPENS_IN_WAR_DAYS) + ",  |" + Game.lang
/*     */                 
/* 301 */                 .get("WarScore") + "| < " + CFG.getPrecision2(GameValues.war.WAR_AUTO_WHITE_PEACE_IF_WARSCORE_BELOW, 10), CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT));
/*     */           
/* 303 */           nElements.add(new MenuElement_HoverElement(nData, false));
/* 304 */           nData.clear();
/*     */         } 
/*     */         
/* 307 */         nData.add(new MenuElement_HoverElement_Type_Empty());
/* 308 */         nElements.add(new MenuElement_HoverElement(nData));
/* 309 */         nData.clear();
/*     */         
/* 311 */         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("WarOverview"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 312 */         nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.war, CFG.PADDING, 0));
/* 313 */         nElements.add(new MenuElement_HoverElement(nData));
/* 314 */         nData.clear();
/*     */         
/* 316 */         return new MenuElement_Hover(nElements, true);
/*     */       } 
/* 318 */     } catch (Exception ex) {
/* 319 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 322 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSFX() {
/* 327 */     return SoundsManager.SOUND_CLICK_WAR;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\MessageWar.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */