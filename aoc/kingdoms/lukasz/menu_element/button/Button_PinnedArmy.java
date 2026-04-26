/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.GeneralManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_BattleArmy;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Button_TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Empty;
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
/*     */ public class Button_PinnedArmy
/*     */   extends Button
/*     */ {
/*  35 */   public String key = null;
/*     */   
/*  37 */   public int iActiveGeneralIMG_ID = -1;
/*  38 */   public int iArmyNum = -4894584;
/*     */   
/*     */   public int iProvinceID;
/*  41 */   public int iLastTurnID = -975159;
/*     */   
/*     */   public Image generalImage;
/*     */   
/*     */   public Button_PinnedArmy(String key, int iPosX, int iPosY) {
/*  46 */     init("", CFG.FONT_BOLD_SMALL, this.iTextPositionX, iPosX, iPosY, ImageManager.getImage(Images.pinnedGeneralFrame).getWidth(), getButtonHeight(), true, true, false, false);
/*  47 */     this.key = key;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*     */     try {
/*  53 */       if (Game_Calendar.TURN_ID != this.iLastTurnID) {
/*  54 */         this.iLastTurnID = Game_Calendar.TURN_ID;
/*     */         
/*  56 */         Game.ArmyPos nArmyPos = Game.findArmy_FullCheck(Game.player.iCivID, this.key);
/*     */         
/*  58 */         if (nArmyPos != null) {
/*  59 */           if ((Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral == null) {
/*  60 */             this.iActiveGeneralIMG_ID = -1;
/*     */             
/*  62 */             if (this.generalImage != null) {
/*  63 */               this.generalImage.dispose();
/*  64 */               this.generalImage = null;
/*     */             }
/*     */           
/*     */           }
/*  68 */           else if (this.iActiveGeneralIMG_ID != (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.g) {
/*  69 */             this.iActiveGeneralIMG_ID = (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.g;
/*     */             
/*  71 */             if (this.generalImage != null) {
/*  72 */               this.generalImage.dispose();
/*  73 */               this.generalImage = null;
/*     */             } 
/*     */             
/*  76 */             if ((Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.sI != null) {
/*  77 */               if (FileManager.loadFile("game/characters/" + CFG.getRescouresPath_Short() + (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.sI + ".png").exists()) {
/*  78 */                 this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/characters/" + CFG.getRescouresPath_Short() + (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.sI + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */               }
/*  80 */               else if (FileManager.loadFile("game/characters/" + CFG.getRescouresPath_Short_H() + (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.sI + ".png").exists()) {
/*  81 */                 this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/characters/" + CFG.getRescouresPath_Short_H() + (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.sI + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */               } 
/*     */             }
/*     */             
/*  85 */             if (this.generalImage == null) {
/*  86 */               if (FileManager.loadFile("game/generals/" + GeneralManager.getGeneralsImgPath(Game.player.iCivID) + CFG.getRescouresPath_Short() + (Game.getCiv(Game.player.iCivID)).iGroupID + "/" + this.iActiveGeneralIMG_ID + ".png").exists()) {
/*  87 */                 this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/generals/" + GeneralManager.getGeneralsImgPath(Game.player.iCivID) + CFG.getRescouresPath_Short() + (Game.getCiv(Game.player.iCivID)).iGroupID + "/" + this.iActiveGeneralIMG_ID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */               } else {
/*  89 */                 this.generalImage = new Image(ImageManager.loadTexture_RGB888("game/generals/" + GeneralManager.getGeneralsImgPath(Game.player.iCivID) + CFG.getRescouresPath_Short() + (Game.getCiv(Game.player.iCivID)).iGroupID + "/0.png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */               } 
/*     */             }
/*     */           } 
/*     */ 
/*     */           
/*  95 */           if (this.iArmyNum != (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).iArmy) {
/*  96 */             this.iArmyNum = (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).iArmy;
/*  97 */             setText((Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).sArmy);
/*     */           } 
/*     */         } else {
/*     */           
/* 101 */           Game.player.removePinArmy(this.key);
/*     */         } 
/*     */       } 
/* 104 */     } catch (Exception ex) {
/* 105 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 108 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*     */     try {
/* 111 */       if (this.iActiveGeneralIMG_ID >= 0 && this.generalImage != null) {
/* 112 */         this.generalImage.getTexture().bind(1);
/*     */       } else {
/* 114 */         Game.generalManager.noGeneral.getTexture().bind(1);
/*     */       } 
/* 116 */     } catch (Exception ex) {
/* 117 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 120 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 122 */     ImageManager.getImage(Images.pinnedGeneralMask).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 124 */     oSB.flush();
/* 125 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/* 127 */     if (getIsHovered() || isActive) {
/* 128 */       ImageManager.getImage(Images.pinnedGeneralFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     }
/* 130 */     ImageManager.getImage(Images.pinnedGeneralFrame).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/* 132 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/* 137 */     Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + getWidth() / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() - this.iTextHeight - CFG.PADDING - CFG.PADDING / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   protected Color getColor(boolean isActive) {
/*     */     try {
/* 143 */       if (Game.activeArmySize == 1 && 
/* 144 */         ((Game.HoveredArmy)Game.activeArmy.get(0)).key.equals(this.key)) {
/* 145 */         return Colors.HOVER_GOLD;
/*     */       }
/*     */     }
/* 148 */     catch (Exception ex) {
/* 149 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 152 */     return super.getColor(isActive);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTextToDraw() {
/* 157 */     return this.sText;
/*     */   }
/*     */   
/*     */   public static int getButtonHeight() {
/* 161 */     return ImageManager.getImage(Images.pinnedGeneralFrame).getHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 166 */     Game.ArmyPos nArmyPos = Game.findArmy_FullCheck(Game.player.iCivID, this.key);
/*     */     
/* 168 */     if (nArmyPos != null) {
/* 169 */       if (nArmyPos.iProvinceID >= 0 && Game.activeArmySize == 1 && 
/* 170 */         ((Game.HoveredArmy)Game.activeArmy.get(0)).key.equals(this.key)) {
/* 171 */         Game.mapCoords.centerToProvinceID(nArmyPos.iProvinceID);
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 176 */       Game.setActiveArmy(nArmyPos.iProvinceID, this.key);
/*     */       
/* 178 */       InGame_ProvinceArmy.iActiveID = 0;
/* 179 */       InGame_ProvinceArmy.sActiveKEY = this.key;
/* 180 */       Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */       
/* 182 */       Game.menuManager.rebuildInGame_ProvinceArmy_HideMenus();
/*     */       
/* 184 */       Game.gameActiveProvince.resetLastActiveProvince();
/* 185 */       Game.setActiveProvinceID(-1);
/*     */       
/* 187 */       Game.animationHover.resetAnimationData();
/*     */       return;
/*     */     } 
/* 190 */     Game.menuManager.addToast_Error(Game.lang.get("ArmyNotFound"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 195 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 196 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/* 198 */     Game.ArmyPos nArmyPos = Game.findArmy_FullCheck(Game.player.iCivID, this.key);
/*     */     
/* 200 */     if (nArmyPos != null) {
/* 201 */       if (nArmyPos.iProvinceID >= 0 && Game.activeArmySize == 1 && ((Game.HoveredArmy)Game.activeArmy.get(0)).key.equals(this.key)) {
/* 202 */         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("CenterToProvince"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 203 */         nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.center, CFG.PADDING, 0));
/* 204 */         nElements.add(new MenuElement_HoverElement(nData));
/* 205 */         nData.clear();
/*     */       } else {
/* 207 */         nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SelectArmy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 208 */         nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 209 */         nElements.add(new MenuElement_HoverElement(nData));
/* 210 */         nData.clear();
/*     */       } 
/*     */       
/* 213 */       if ((Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral != null) {
/* 214 */         nData.add(new MenuElement_HoverElement_Type_Button_TextBonus((Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).armyGeneral.n, "", Images.general, CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_LEFT, Colors.HOVER_LEFT));
/* 215 */         nElements.add(new MenuElement_HoverElement(nData));
/* 216 */         nData.clear();
/*     */       } 
/*     */       
/* 219 */       nData.add(new MenuElement_HoverElement_Type_Button_TextBonus(Game.getProvince(nArmyPos.iProvinceID).getProvinceName(), "", Images.provinces, CFG.FONT_REGULAR_SMALL, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT, Colors.HOVER_RIGHT));
/* 220 */       nElements.add(new MenuElement_HoverElement(nData));
/* 221 */       nData.clear();
/*     */       
/* 223 */       nData.add(new MenuElement_HoverElement_Type_Empty());
/* 224 */       nElements.add(new MenuElement_HoverElement(nData));
/* 225 */       nData.clear();
/*     */       int i;
/* 227 */       for (i = 0; i < (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).iArmyRegimentSize; i++) {
/* 228 */         if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).uID)).Line < 2) {
/* 229 */           int tUnits = ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).num;
/* 230 */           int numOfRegiments = 1;
/*     */           
/* 232 */           for (int o = i + 1; o < (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).iArmyRegimentSize && 
/* 233 */             ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).uID == ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(o)).uID && 
/* 234 */             ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).aID == ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(o)).aID; o++) {
/* 235 */             i++;
/* 236 */             numOfRegiments++;
/* 237 */             tUnits += ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).num;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 243 */           nData.add(new MenuElement_HoverElement_Type_BattleArmy("" + tUnits, ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).uID, ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).aID, (i > 0) ? CFG.PADDING : 0));
/*     */         } 
/*     */       } 
/*     */       
/* 247 */       for (i = 0; i < (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).iArmyRegimentSize; i++) {
/* 248 */         if (((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).uID)).Line >= 2) {
/* 249 */           int tUnits = ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).num;
/* 250 */           int numOfRegiments = 1;
/*     */           
/* 252 */           for (int o = i + 1; o < (Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).iArmyRegimentSize && 
/* 253 */             ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).uID == ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(o)).uID && 
/* 254 */             ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).aID == ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(o)).aID; o++) {
/* 255 */             i++;
/* 256 */             numOfRegiments++;
/* 257 */             tUnits += ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).num;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 263 */           nData.add(new MenuElement_HoverElement_Type_BattleArmy("" + tUnits, ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).uID, ((ArmyRegiment)(Game.getProvince(nArmyPos.iProvinceID).getArmy(nArmyPos.iID)).lArmyRegiment.get(i)).aID, (i > 0) ? CFG.PADDING : 0));
/*     */         } 
/*     */       } 
/*     */       
/* 267 */       if (nData.size() > 0) {
/* 268 */         nElements.add(new MenuElement_HoverElement(nData));
/* 269 */         nData.clear();
/*     */       } 
/*     */     } else {
/*     */       
/* 273 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("SelectArmy"), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 274 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Game_Calendar.IMG_MANPOWER, CFG.PADDING, 0));
/* 275 */       nElements.add(new MenuElement_HoverElement(nData));
/* 276 */       nData.clear();
/*     */     } 
/*     */     
/* 279 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSFX() {
/* 284 */     return Game.soundsManager.getSelectedArmy();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_PinnedArmy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */