/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.RomanNumber;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleRegiment;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Army;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_FlagCiv_Title;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Battle.InGame_Battle;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ButtonBattleRegiment
/*     */   extends MenuElement
/*     */ {
/*     */   public int imageID;
/*     */   public int iCivID;
/*     */   public int id;
/*  38 */   public int offsetY = 0;
/*     */   
/*     */   public int attackRange;
/*     */   
/*     */   public boolean secondLine;
/*     */   public boolean defenders;
/*     */   
/*     */   public ButtonBattleRegiment(int nCivID, int imageID, int iPosX, int iPosY, int id, int offsetY, int attackRange, boolean secondLine, boolean defenders) {
/*  46 */     this.typeOfElement = MenuElement_Type.BUTTON;
/*     */     
/*  48 */     this.iCivID = nCivID;
/*  49 */     this.imageID = imageID;
/*  50 */     this.id = id;
/*     */     
/*  52 */     this.secondLine = secondLine;
/*  53 */     this.defenders = defenders;
/*     */     
/*  55 */     this.attackRange = attackRange * 2 + 1;
/*     */     
/*  57 */     this.offsetY = offsetY;
/*     */     
/*  59 */     setPosX(iPosX);
/*  60 */     setPosY(iPosY);
/*  61 */     setWidth(ImageManager.getImage(imageID).getWidth() + 2);
/*  62 */     setHeight(ImageManager.getImage(imageID).getHeight() + 2);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  67 */     oSB.setColor(Game.getCiv(this.iCivID).getRGB(1.0F));
/*  68 */     Images.pix.draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + 1 + iTranslateY, ImageManager.getImage(this.imageID).getWidth(), ImageManager.getImage(this.imageID).getHeight());
/*     */     
/*  70 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, getIsHovered() ? 0.65F : 0.4F));
/*  71 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + 1 + iTranslateY, ImageManager.getImage(this.imageID).getWidth(), ImageManager.getImage(this.imageID).getHeight());
/*  72 */     oSB.setColor(Color.WHITE);
/*     */     
/*  74 */     ImageManager.getImage(this.imageID).draw(oSB, getPosX() + 1 + iTranslateX, getPosY() + 1 + iTranslateY);
/*     */     
/*  76 */     if (getIsHovered()) {
/*  77 */       oSB.setColor(Colors.HOVER_GOLD);
/*  78 */       Renderer.drawBox2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight(), 1.0F);
/*     */       
/*  80 */       drawHover(oSB, iTranslateX, iTranslateY, isActive, scrollableY);
/*     */     } 
/*  82 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public void drawHover(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive, boolean scrollableY) {
/*  86 */     if (this.defenders) {
/*  87 */       int tHeight = InGame_Battle.getMiddleHeight() - 1 + (this.secondLine ? (ImageManager.getImage(this.imageID).getHeight() + 2) : 0);
/*     */       
/*  89 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.4F));
/*  90 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 + 1 + iTranslateX, getPosY() - tHeight + 1 + iTranslateY, 1, tHeight - 1);
/*  91 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 - 1 + iTranslateX, getPosY() - tHeight + 1 + iTranslateY, 1, tHeight - 1);
/*     */       
/*  93 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 - (ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange / 2 + iTranslateX, 
/*  94 */           getPosY() - tHeight + iTranslateY, (
/*  95 */           ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange, 1);
/*     */       
/*  97 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 - 1 - (ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange / 2 + iTranslateX, 
/*  98 */           getPosY() - tHeight - CFG.PADDING - 1 + iTranslateY, 1, CFG.PADDING + 2);
/*     */ 
/*     */       
/* 101 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 + 1 + (ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange / 2 - 1 + iTranslateX, 
/* 102 */           getPosY() - tHeight - CFG.PADDING - 1 + iTranslateY, 1, CFG.PADDING + 2);
/*     */ 
/*     */       
/* 105 */       oSB.setColor(Colors.HOVER_GOLD);
/*     */       
/* 107 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 + iTranslateX, getPosY() - tHeight + iTranslateY, 1, tHeight);
/*     */       
/* 109 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 - (ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange / 2 + iTranslateX, 
/* 110 */           getPosY() - tHeight - 1 + iTranslateY, (
/* 111 */           ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange, 1);
/*     */       
/* 113 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 - (ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange / 2 + iTranslateX, 
/* 114 */           getPosY() - tHeight - CFG.PADDING - 1 + iTranslateY, 1, CFG.PADDING);
/*     */ 
/*     */       
/* 117 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 + (ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange / 2 - 1 + iTranslateX, 
/* 118 */           getPosY() - tHeight - CFG.PADDING - 1 + iTranslateY, 1, CFG.PADDING);
/*     */     }
/*     */     else {
/*     */       
/* 122 */       int tHeight = InGame_Battle.getMiddleHeight() - 1 + (this.secondLine ? (ImageManager.getImage(this.imageID).getHeight() + 2) : 0);
/*     */       
/* 124 */       oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.4F));
/* 125 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 + 1 + iTranslateX, getPosY() + getHeight() + iTranslateY, 1, tHeight - 1);
/* 126 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 - 1 + iTranslateX, getPosY() + getHeight() + iTranslateY, 1, tHeight - 1);
/*     */       
/* 128 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 - (ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange / 2 + iTranslateX, 
/* 129 */           getPosY() + getHeight() + tHeight - 1 + iTranslateY, (
/* 130 */           ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange, 1);
/*     */       
/* 132 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 - 1 - (ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange / 2 + iTranslateX, 
/* 133 */           getPosY() + getHeight() + tHeight - 1 + iTranslateY, 1, CFG.PADDING + 1);
/*     */ 
/*     */       
/* 136 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 + 1 + (ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange / 2 - 1 + iTranslateX, 
/* 137 */           getPosY() + getHeight() + tHeight - 1 + iTranslateY, 1, CFG.PADDING + 1);
/*     */ 
/*     */       
/* 140 */       oSB.setColor(Colors.HOVER_GOLD);
/*     */       
/* 142 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 + iTranslateX, getPosY() + getHeight() + iTranslateY, 1, tHeight);
/*     */       
/* 144 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 - (ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange / 2 + iTranslateX, 
/* 145 */           getPosY() + getHeight() + tHeight + iTranslateY, (
/* 146 */           ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange - 1, 1);
/*     */       
/* 148 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 - (ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange / 2 + iTranslateX, 
/* 149 */           getPosY() + getHeight() + tHeight + iTranslateY, 1, CFG.PADDING);
/*     */ 
/*     */       
/* 152 */       Images.pix.draw(oSB, getPosX() + getWidth() / 2 + (ImageManager.getImage(this.imageID).getWidth() + 1) * this.attackRange / 2 - 1 + iTranslateX, 
/* 153 */           getPosY() + getHeight() + tHeight + iTranslateY, 1, CFG.PADDING);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/* 161 */     int battleID = Game.battleManager.getBattleID(InGame_Battle.key);
/*     */     
/* 163 */     if (battleID >= 0) {
/* 164 */       List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 165 */       List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */       
/* 167 */       nData.add(new MenuElement_HoverElement_Type_FlagCiv_Title((getBattleRegiment(battleID, this.id)).c, RomanNumber.getRoman((getBattleRegiment(battleID, this.id)).rn) + ". " + Game.lang.get("Regiment")));
/* 168 */       nElements.add(new MenuElement_HoverElement(nData));
/* 169 */       nData.clear();
/*     */       
/* 171 */       nData.add(new MenuElement_HoverElement_Type_Army("" + (getBattleRegiment(battleID, this.id)).aR.num, (getBattleRegiment(battleID, this.id)).aR.uID, (getBattleRegiment(battleID, this.id)).aR.aID, (getBattleRegiment(battleID, this.id)).c));
/* 172 */       nElements.add(new MenuElement_HoverElement(nData));
/* 173 */       nData.clear();
/*     */       
/* 175 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 176 */       nElements.add(new MenuElement_HoverElement(nData));
/* 177 */       nData.clear();
/*     */       
/* 179 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Casualties") + ": ", CFG.FONT_REGULAR_SMALL));
/* 180 */       nData.add(new MenuElement_HoverElement_Type_Text("" + (getBattleRegiment(battleID, this.id)).ca, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 181 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.skull, CFG.PADDING, 0));
/* 182 */       nElements.add(new MenuElement_HoverElement(nData));
/* 183 */       nData.clear();
/*     */       
/* 185 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("CasualtiesOfThePreviousDay") + ": ", CFG.FONT_REGULAR_SMALL));
/* 186 */       nData.add(new MenuElement_HoverElement_Type_Text("" + (getBattleRegiment(battleID, this.id)).cL, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 187 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.skull, CFG.PADDING, 0));
/* 188 */       nElements.add(new MenuElement_HoverElement(nData));
/* 189 */       nData.clear();
/*     */       
/* 191 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Retreated") + ": ", CFG.FONT_REGULAR_SMALL));
/* 192 */       nData.add(new MenuElement_HoverElement_Type_Text("" + (getBattleRegiment(battleID, this.id)).re, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 193 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.retreat, CFG.PADDING, 0));
/* 194 */       nElements.add(new MenuElement_HoverElement(nData));
/* 195 */       nData.clear();
/*     */       
/* 197 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("RetreatsOnTheLastDay") + ": ", CFG.FONT_REGULAR_SMALL));
/* 198 */       nData.add(new MenuElement_HoverElement_Type_Text("" + (getBattleRegiment(battleID, this.id)).rL, CFG.FONT_BOLD_SMALL, Colors.COLOR_TEXT_MODIFIER_NEGATIVE));
/* 199 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.retreat, CFG.PADDING, 0));
/* 200 */       nElements.add(new MenuElement_HoverElement(nData));
/* 201 */       nData.clear();
/*     */       
/* 203 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 204 */       nElements.add(new MenuElement_HoverElement(nData));
/* 205 */       nData.clear();
/*     */       
/* 207 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Morale") + ": ", CFG.FONT_REGULAR_SMALL));
/* 208 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2((getBattleRegiment(battleID, this.id)).aR.mo * 100.0F, 1) + "%", CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 209 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.morale, CFG.PADDING, 0));
/* 210 */       nElements.add(new MenuElement_HoverElement(nData));
/* 211 */       nData.clear();
/*     */       
/* 213 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("DiceRoll") + ": ", CFG.FONT_REGULAR_SMALL));
/* 214 */       nData.add(new MenuElement_HoverElement_Type_Text("" + (getBattleRegiment(battleID, this.id)).d, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 215 */       nData.add(new MenuElement_HoverElement_Type_Text(" / " + GameValues.battle.BATTLE_MAX_DICE_ROLL_REGIMENT, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT2));
/* 216 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.dice, CFG.PADDING, 0));
/* 217 */       nElements.add(new MenuElement_HoverElement(nData));
/* 218 */       nData.clear();
/*     */       
/* 220 */       nData.add(new MenuElement_HoverElement_Type_Line());
/* 221 */       nElements.add(new MenuElement_HoverElement(nData));
/* 222 */       nData.clear();
/*     */       
/* 224 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AttackRange") + ": ", CFG.FONT_REGULAR_SMALL));
/* 225 */       nData.add(new MenuElement_HoverElement_Type_Text("" + ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get((getBattleRegiment(battleID, this.id)).aR.uID)).get((getBattleRegiment(battleID, this.id)).aR.aID)).AttackRange, CFG.FONT_REGULAR_SMALL, Colors.HOVER_RIGHT));
/* 226 */       nElements.add(new MenuElement_HoverElement(nData));
/* 227 */       nData.clear();
/*     */       
/* 229 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("SiegeAbility") + ": ", CFG.FONT_REGULAR_SMALL));
/* 230 */       nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get((getBattleRegiment(battleID, this.id)).aR.uID)).get((getBattleRegiment(battleID, this.id)).aR.aID)).SiegeProgress, 100), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 231 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.siege, CFG.PADDING, 0));
/* 232 */       nElements.add(new MenuElement_HoverElement(nData));
/* 233 */       nData.clear();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 240 */       this.menuElementHover = new MenuElement_Hover(nElements)
/*     */         {
/*     */           public int getMinPosX() {
/* 243 */             return InGame_Battle.HOVER_POSX;
/*     */           }
/*     */ 
/*     */           
/*     */           public void draw(SpriteBatch oSB, int nPosX, int nPosY) {
/* 248 */             nPosY = InGame_Battle.HOVER_POSY + (CFG.GAME_HEIGHT - InGame_Battle.HOVER_POSY) / 2 - this.iHeight / 2;
/* 249 */             super.draw(oSB, nPosX, nPosY);
/*     */           }
/*     */         };
/*     */     } else {
/*     */       
/* 254 */       this.menuElementHover = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public BattleRegiment getBattleRegiment(int battleID, int id) {
/* 259 */     return (Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(id);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPosY() {
/* 264 */     return super.getPosY() + this.offsetY;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCurrent(int nCurrent) {
/* 269 */     this.offsetY = nCurrent;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getCurrent() {
/* 274 */     return this.offsetY;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\ButtonBattleRegiment.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */