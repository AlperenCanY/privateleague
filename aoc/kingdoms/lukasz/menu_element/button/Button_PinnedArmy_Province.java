/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.GeneralManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.map.diplomacy.DiplomacyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_BattleArmy;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Province.InGame_ProvinceArmy;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Button_PinnedArmy_Province
/*     */   extends Button
/*     */ {
/*  38 */   public String key = null;
/*     */   
/*  40 */   public int iActiveGeneralIMG_ID = -1;
/*  41 */   public int iArmyNum = -4894584;
/*     */   
/*     */   public int iProvinceID;
/*  44 */   public int iLastTurnID = -975159;
/*     */   
/*     */   public Image generalImage;
/*     */   
/*     */   public int civID;
/*     */   
/*     */   public Button_PinnedArmy_Province(int civID, String key, int iPosX, int iPosY, int iProvinceID) {
/*  51 */     this.civID = civID;
/*     */     
/*  53 */     init("", CFG.FONT_BOLD_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.pinnedGeneralFrame).getWidth(), getButtonHeight(), true, true, false, false);
/*  54 */     this.key = key;
/*  55 */     this.iProvinceID = iProvinceID;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*     */     try {
/*  61 */       if (Game_Calendar.TURN_ID != this.iLastTurnID) {
/*  62 */         this.iLastTurnID = Game_Calendar.TURN_ID;
/*     */         
/*  64 */         Game.ArmyPos nArmyPos = Game.findArmy_FullCheck(this.civID, this.key);
/*     */         
/*  66 */         if (nArmyPos != null && nArmyPos.iProvinceID == this.iProvinceID) {
/*  67 */           if ((Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral == null) {
/*  68 */             this.iActiveGeneralIMG_ID = -1;
/*     */             
/*  70 */             if (this.generalImage != null) {
/*  71 */               this.generalImage.dispose();
/*  72 */               this.generalImage = null;
/*     */             }
/*     */           
/*     */           }
/*  76 */           else if (this.iActiveGeneralIMG_ID != (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.g) {
/*  77 */             this.iActiveGeneralIMG_ID = (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.g;
/*     */             
/*  79 */             if (this.generalImage != null) {
/*  80 */               this.generalImage.dispose();
/*  81 */               this.generalImage = null;
/*     */             } 
/*     */             
/*  84 */             if ((Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.sI != null) {
/*  85 */               if (FileManager.loadFile("game/characters/" + CFG.getRescouresPath_Short() + (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.sI + ".png").exists()) {
/*  86 */                 this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/characters/" + CFG.getRescouresPath_Short() + (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.sI + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */               }
/*  88 */               else if (FileManager.loadFile("game/characters/" + CFG.getRescouresPath_Short_H() + (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.sI + ".png").exists()) {
/*  89 */                 this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/characters/" + CFG.getRescouresPath_Short_H() + (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.sI + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */               } 
/*     */             }
/*     */             
/*  93 */             if (this.generalImage == null) {
/*  94 */               if (FileManager.loadFile("game/generals/" + GeneralManager.getGeneralsImgPath(this.civID) + CFG.getRescouresPath_Short() + (Game.getCiv(this.civID)).iGroupID + "/" + this.iActiveGeneralIMG_ID + ".png").exists()) {
/*  95 */                 this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/generals/" + GeneralManager.getGeneralsImgPath(this.civID) + CFG.getRescouresPath_Short() + (Game.getCiv(this.civID)).iGroupID + "/" + this.iActiveGeneralIMG_ID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */               } else {
/*  97 */                 this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/generals/" + GeneralManager.getGeneralsImgPath(this.civID) + CFG.getRescouresPath_Short() + (Game.getCiv(this.civID)).iGroupID + "/0.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */               } 
/*     */             }
/*     */           } 
/*     */ 
/*     */           
/* 103 */           if (this.iArmyNum != (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).iArmy) {
/* 104 */             this.iArmyNum = (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).iArmy;
/*     */             
/* 106 */             int checkCivID = (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).civID;
/* 107 */             String textUnits = "";
/*     */             
/* 109 */             if (!Game.FOG_OF_WAR || !GameValues.fog.HIDE_ARMIES || checkCivID == Game.player.iCivID || DiplomacyManager.isAlly(checkCivID, Game.player.iCivID)) {
/* 110 */               textUnits = (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).sArmy;
/*     */             } else {
/*     */               
/* 113 */               textUnits = GameValues.fog.TEXT_UNKNOWN_ARMIES;
/*     */             } 
/*     */             
/* 116 */             setText(textUnits);
/*     */           } 
/*     */         } else {
/*     */           
/* 120 */           Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_ProvinceInfo_Army")
/*     */               {
/*     */                 public void update() {
/* 123 */                   Game.menuManager.rebuildInGame_ProvinceInfo_Army();
/*     */                 }
/*     */               });
/*     */         } 
/*     */       } 
/* 128 */     } catch (Exception ex) {
/* 129 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 146 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*     */     try {
/* 149 */       if (this.iActiveGeneralIMG_ID >= 0 && this.generalImage != null) {
/* 150 */         this.generalImage.getTexture().bind(1);
/*     */       } else {
/* 152 */         Game.generalManager.noGeneral.getTexture().bind(1);
/*     */       } 
/* 154 */     } catch (Exception ex) {
/* 155 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 158 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 160 */     ImageManager.getImage(Images.pinnedGeneralMask).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 162 */     oSB.flush();
/* 163 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 165 */     if (getIsHovered() || isActive) {
/* 166 */       ImageManager.getImage(Images.pinnedGeneralFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     }
/* 168 */     ImageManager.getImage(Images.pinnedGeneralFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 170 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 175 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - this.iTextHeight - CFG.PADDING - CFG.PADDING / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*     */     try {
/* 181 */       if (Game.activeArmySize == 1 && 
/* 182 */         ((Game.HoveredArmy)Game.activeArmy.get(0)).key.equals(this.key)) {
/* 183 */         return Colors.HOVER_GOLD;
/*     */       }
/*     */     }
/* 186 */     catch (Exception ex) {
/* 187 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 190 */     return super.getColor(isActive);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/* 195 */     return this.sText;
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 199 */     return ImageManager.getImage(Images.pinnedGeneralFrame).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 204 */     Game.ArmyPos nArmyPos = Game.findArmy_FullCheck(this.civID, this.key);
/*     */     
/* 206 */     if (nArmyPos != null) {
/* 207 */       if (nArmyPos.iProvinceID >= 0 && Game.activeArmySize == 1 && 
/* 208 */         ((Game.HoveredArmy)Game.activeArmy.get(0)).key.equals(this.key)) {
/* 209 */         Game.mapCoords.centerToProvinceID(nArmyPos.iProvinceID);
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 214 */       Game.setActiveArmy(nArmyPos.iProvinceID, this.key);
/*     */       
/* 216 */       InGame_ProvinceArmy.iActiveID = 0;
/* 217 */       InGame_ProvinceArmy.sActiveKEY = this.key;
/* 218 */       Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */       
/* 220 */       Game.menuManager.rebuildInGame_ProvinceArmy_HideMenus();
/*     */       
/* 222 */       Game.gameActiveProvince.resetLastActiveProvince();
/* 223 */       Game.setActiveProvinceID(-1);
/*     */       
/* 225 */       Game.animationHover.resetAnimationData();
/*     */       return;
/*     */     } 
/* 228 */     Game.menuManager.addToast_Error(Game.lang.get("ArmyNotFound"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 233 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 234 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 236 */     Game.ArmyPos nArmyPos = Game.findArmy_FullCheck(this.civID, this.key);
/*     */     
/* 238 */     if (nArmyPos != null) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 257 */       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title(this.civID, ((Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral == null) ? Game.lang.get("NoGeneral") : (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.n));
/* 258 */       nElements.add(new MenuElement_HoverElement(nData));
/* 259 */       nData.clear();
/*     */ 
/*     */       
/* 262 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.getProvince(nArmyPos.iProvinceID).getProvinceName(), "", Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT, Colors.HOVER_RIGHT));
/* 263 */       nElements.add(new MenuElement_HoverElement(nData));
/* 264 */       nData.clear();
/*     */       
/* 266 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 267 */       nElements.add(new MenuElement_HoverElement(nData));
/* 268 */       nData.clear();
/*     */       int i;
/* 270 */       for (i = 0; i < (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).iArmyRegimentSize; i++) {
/* 271 */         if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).uID)).Line < 2) {
/* 272 */           int tUnits = ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).num;
/* 273 */           int numOfRegiments = 1;
/*     */           
/* 275 */           for (int o = i + 1; o < (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).iArmyRegimentSize && 
/* 276 */             ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).uID == ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(o)).uID && 
/* 277 */             ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).aID == ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(o)).aID; o++) {
/* 278 */             i++;
/* 279 */             numOfRegiments++;
/* 280 */             tUnits += ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).num;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 287 */           int checkCivID = (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).civID;
/* 288 */           String textUnits = "";
/*     */           
/* 290 */           if (!Game.FOG_OF_WAR || !GameValues.fog.HIDE_MANPOWER || checkCivID == Game.player.iCivID || DiplomacyManager.isAlly(checkCivID, Game.player.iCivID)) {
/* 291 */             textUnits = "" + tUnits;
/*     */           } else {
/*     */             
/* 294 */             textUnits = GameValues.fog.TEXT_UNKNOWN_MANPOWER;
/*     */           } 
/*     */           
/* 297 */           nData.add(new MenuElement_HoverElement_Type_BattleArmy(textUnits, ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).uID, ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).aID, (i > 0) ? CFG.PADDING : 0));
/*     */         } 
/*     */       } 
/*     */       
/* 301 */       for (i = 0; i < (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).iArmyRegimentSize; i++) {
/* 302 */         if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).uID)).Line >= 2) {
/* 303 */           int tUnits = ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).num;
/* 304 */           int numOfRegiments = 1;
/*     */           
/* 306 */           for (int o = i + 1; o < (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).iArmyRegimentSize && 
/* 307 */             ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).uID == ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(o)).uID && 
/* 308 */             ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).aID == ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(o)).aID; o++) {
/* 309 */             i++;
/* 310 */             numOfRegiments++;
/* 311 */             tUnits += ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).num;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 318 */           int checkCivID = (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).civID;
/* 319 */           String textUnits = "";
/*     */           
/* 321 */           if (!Game.FOG_OF_WAR || !GameValues.fog.HIDE_MANPOWER || checkCivID == Game.player.iCivID || DiplomacyManager.isAlly(checkCivID, Game.player.iCivID)) {
/* 322 */             textUnits = "" + tUnits;
/*     */           } else {
/*     */             
/* 325 */             textUnits = GameValues.fog.TEXT_UNKNOWN_MANPOWER;
/*     */           } 
/*     */           
/* 328 */           nData.add(new MenuElement_HoverElement_Type_BattleArmy(textUnits, ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).uID, ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).aID, (i > 0) ? CFG.PADDING : 0));
/*     */         } 
/*     */       } 
/*     */       
/* 332 */       if (nData.size() > 0) {
/* 333 */         nElements.add(new MenuElement_HoverElement(nData));
/* 334 */         nData.clear();
/*     */       } 
/*     */     } else {
/*     */       
/* 338 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SelectArmy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 339 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 340 */       nElements.add(new MenuElement_HoverElement(nData));
/* 341 */       nData.clear();
/*     */     } 
/*     */     
/* 344 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSFX() {
/* 349 */     return Game.soundsManager.getSelectedArmy();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_PinnedArmy_Province.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */