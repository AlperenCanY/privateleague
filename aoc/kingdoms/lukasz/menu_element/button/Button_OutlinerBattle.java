/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.SparksAnimation;
/*     */ import aoc.kingdoms.lukasz.map.battles.Battle;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battle;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Button_OutlinerBattle
/*     */   extends Button_Outliner
/*     */ {
/*  36 */   public SparksAnimation sparksAnimation = new SparksAnimation();
/*     */   
/*     */   public String battleKey;
/*     */   
/*  40 */   public int lastTurnID = -999645;
/*     */   
/*     */   public int civIDLeft;
/*     */   
/*     */   public int civIDRight;
/*     */   public int leftIconMaxW;
/*     */   
/*     */   public Button_OutlinerBattle(String battleKey, int nPosX, int nPosY, int nWidth, int nHeight) {
/*  48 */     super("", nPosX, nPosY, nWidth, nHeight, 0);
/*     */     
/*  50 */     this.typeOfElement = MenuElement_Type.BUTTON_FLAG;
/*  51 */     this.battleKey = battleKey;
/*     */     
/*  53 */     this.leftIconMaxW = Math.max(ImageManager.getImage(Images.relationsUp).getWidth(), ImageManager.getImage(Images.battle).getWidth());
/*     */     
/*  55 */     updateBattle();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  60 */     updateBattle();
/*     */     
/*  62 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.5F));
/*  63 */     this.sparksAnimation.draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
/*  64 */     oSB.setColor(Color.WHITE);
/*     */     
/*  66 */     ImageManager.getImage(Images.battle).draw(oSB, getPosX() + CFG.PADDING * 2 + (this.leftIconMaxW - ImageManager.getImage(Images.battle).getWidth()) / 2 + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.battle).getHeight() / 2 + iTranslateY);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  75 */     oSB.setShader(Renderer.shaderAlpha);
/*  76 */     if (this.civIDLeft >= 0) {
/*  77 */       Game.getCiv(this.civIDLeft).getFlag().getTexture().bind(1);
/*     */     } else {
/*  79 */       ImageManager.getImage(Images.rebelsFlag).getTexture().bind(1);
/*     */     } 
/*  81 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/*  83 */     ImageManager.getImage(Images.flagRect2Mask).draw(oSB, 
/*  84 */         getPosX() + CFG.PADDING * 4 + this.leftIconMaxW + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flagRect2).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight());
/*     */     
/*  86 */     oSB.flush();
/*  87 */     oSB.setShader(Renderer.shaderDefault);
/*  88 */     ImageManager.getImage(Images.flagRect2).draw(oSB, getPosX() + CFG.PADDING * 4 + this.leftIconMaxW + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flagRect2).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  98 */     oSB.setShader(Renderer.shaderAlpha);
/*  99 */     if (this.civIDRight >= 0) {
/* 100 */       Game.getCiv(this.civIDRight).getFlag().getTexture().bind(1);
/*     */     } else {
/* 102 */       ImageManager.getImage(Images.rebelsFlag).getTexture().bind(1);
/*     */     } 
/* 104 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/* 106 */     ImageManager.getImage(Images.flagRect2Mask).draw(oSB, 
/* 107 */         getPosX() + getWidth() - CFG.PADDING * 2 - ImageManager.getImage(Images.flagRect2).getWidth() + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flagRect2).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight());
/*     */     
/* 109 */     oSB.flush();
/* 110 */     oSB.setShader(Renderer.shaderDefault);
/* 111 */     ImageManager.getImage(Images.flagRect2).draw(oSB, getPosX() + getWidth() - CFG.PADDING * 2 - ImageManager.getImage(Images.flagRect2).getWidth() + iTranslateX, getPosY() + getHeight() / 2 - ImageManager.getImage(Images.flagRect2).getHeight() / 2 + iTranslateY, ImageManager.getImage(Images.flagRect2).getWidth(), ImageManager.getImage(Images.flagRect2).getHeight());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 118 */     Renderer.drawText(oSB, this.fontID, getTextToDraw(), getPosX() + this.leftIconMaxW + ImageManager.getImage(Images.flagRect2).getWidth() + CFG.PADDING * 4 + (getWidth() - this.leftIconMaxW + ImageManager.getImage(Images.flagRect2).getWidth() * 2 + CFG.PADDING * 6) / 2 - getTextWidth() / 2 + iTranslateX, getPosY() + getHeight() / 2 - getTextHeight() / 2 + iTranslateY, getColor(isActive));
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 123 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 124 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*     */     try {
/* 127 */       Battle battle = Game.battleManager.getBattle(this.battleKey);
/*     */       
/* 129 */       if (battle == null) {
/* 130 */         this.menuElementHover = null;
/*     */         
/*     */         return;
/*     */       } 
/* 134 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("BattleOf", Game.getProvince(battle.provinceID).getProvinceName()), Colors.HOVER_GOLD));
/* 135 */       nData.add(new MenuElement_HoverElement_Type_ImageTitle_BG(Images.battle, CFG.PADDING, 0));
/* 136 */       nElements.add(new MenuElement_HoverElement(nData));
/* 137 */       nData.clear();
/*     */       
/* 139 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Soldiers") + ":", CFG.FONT_REGULAR_SMALL));
/* 140 */       if (battle.attackingArmy.iCivID < 0) {
/* 141 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.rebelsFlag, CFG.PADDING, CFG.PADDING));
/*     */       } else {
/* 143 */         nData.add(new MenuElement_HoverElement_Type_Flag(battle.attackingArmy.iCivID, CFG.PADDING, CFG.PADDING));
/*     */       } 
/* 145 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getNumberWithSpaces("" + battle.attackingArmy.numOfUnits) + GameValues.battle.RIGHT_BATTLE_TEXT + CFG.getNumberWithSpaces("" + battle.defendingArmy.numOfUnits), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 146 */       if (battle.defendingArmy.iCivID < 0) {
/* 147 */         nData.add(new MenuElement_HoverElement_Type_Image(Images.rebelsFlag, CFG.PADDING, 0));
/*     */       } else {
/* 149 */         nData.add(new MenuElement_HoverElement_Type_Flag(battle.defendingArmy.iCivID, CFG.PADDING, 0));
/*     */       } 
/*     */       
/* 152 */       nElements.add(new MenuElement_HoverElement(nData));
/* 153 */       nData.clear();
/*     */       
/* 155 */       this.menuElementHover = new MenuElement_Hover(nElements);
/*     */       return;
/* 157 */     } catch (Exception exception) {
/*     */ 
/*     */ 
/*     */       
/* 161 */       this.menuElementHover = null;
/*     */       return;
/*     */     } 
/*     */   } public final void updateBattle() {
/*     */     try {
/* 166 */       if (this.lastTurnID != Game_Calendar.TURN_ID) {
/* 167 */         this.lastTurnID = Game_Calendar.TURN_ID;
/*     */         
/* 169 */         Battle battle = Game.battleManager.getBattle(this.battleKey);
/*     */         
/* 171 */         if (battle != null) {
/* 172 */           this.civIDLeft = battle.attackingArmy.iCivID;
/* 173 */           this.civIDRight = battle.defendingArmy.iCivID;
/*     */           
/* 175 */           setText(CFG.getNumberWithSpaces("" + battle.attackingArmy.numOfUnits) + " vs " + CFG.getNumberWithSpaces("" + battle.defendingArmy.numOfUnits));
/*     */           
/* 177 */           this.iCurrent = (this.civIDLeft == Game.player.iCivID) ? this.civIDRight : this.civIDLeft;
/*     */         } else {
/*     */           
/* 180 */           Game.addSimpleTask(new Game.SimpleTask("rebuildInGame_Right")
/*     */               {
/*     */                 public void update() {
/* 183 */                   Game.menuManager.rebuildInGame_Right();
/*     */                 }
/*     */               });
/*     */         } 
/*     */       } 
/* 188 */     } catch (Exception ex) {
/* 189 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIsHovered(boolean isHovered) {
/* 195 */     super.setIsHovered(isHovered);
/*     */     
/* 197 */     if (isHovered) {
/* 198 */       ProvinceDraw.drawProvincesCiv_HoveredFlagID = this.iCurrent;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement() {
/* 204 */     if (Game.menuManager.getVisibleInGame_Battle() && InGame_Battle.key.equals(this.battleKey)) {
/* 205 */       Game.menuManager.setVisibleInGame_Battle(false);
/*     */     } else {
/*     */       
/* 208 */       InGame_Battle.key = this.battleKey;
/* 209 */       Game.menuManager.rebuildInGame_Battle();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/* 215 */     Battle battle = Game.battleManager.getBattle(this.battleKey);
/*     */     
/* 217 */     if (battle != null)
/* 218 */       Game.mapCoords.centerToProvinceID(battle.provinceID); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_OutlinerBattle.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */