/*     */ package aoc.kingdoms.lukasz.menusInGame.Battle;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.map.battles.BattleRegiment;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleTechTree;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBattleRegiment;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBattleRegimentDefeated;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonBattleRegimentEmpty;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InGame_Battle_Full
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  31 */   public static long lTime = 0L;
/*     */   
/*  33 */   public static String key = "";
/*  34 */   public static int iProvinceID = 0;
/*     */   
/*  36 */   public static int battleID = -1;
/*  37 */   public static int TURN_ID = 0;
/*     */   
/*  39 */   public static String sDay = "";
/*     */   public static int iDayWidth;
/*     */   
/*     */   public InGame_Battle_Full() {
/*  43 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  45 */     int paddingLeft = CFG.PADDING * 2;
/*  46 */     int paddingTop = CFG.PADDING * 4;
/*     */     
/*  48 */     int titleHeight = ImageManager.getImage(Images.titleTechTree).getHeight();
/*     */     
/*  50 */     int menuWidth = CFG.GAME_WIDTH;
/*     */     
/*  52 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  53 */     int menuY = ImageManager.getImage(Images.topStats).getHeight() + CFG.PADDING * 2 + ImageManager.getImage(Images.title928).getHeight();
/*     */     
/*  55 */     int buttonY = paddingTop;
/*  56 */     int buttonX = paddingLeft;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  66 */     buttonX = menuWidth / 2 - (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH * ImageManager.getImage(Images.battleArmy0).getWidth() + 1 * (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH + 1)) / 2 + 1;
/*     */     
/*     */     int i;
/*  69 */     for (i = 0; i < (Game.battleManager.getBattle(battleID)).attackingArmy.secondLine.size(); i++) {
/*  70 */       if ((Game.battleManager.getBattle(battleID)).attackingArmy.secondLine.get(i) != null) {
/*  71 */         menuElements.add(new ButtonBattleRegiment(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.secondLine.get(i)).c, getImageRegimentID(((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.secondLine.get(i)).aR.uID)).Line), buttonX, buttonY, i, 0, ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy
/*  72 */               .get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.secondLine.get(i)).aR.uID)).get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.secondLine.get(i)).aR.aID)).AttackRange, true, false)
/*     */             {
/*     */               public BattleRegiment getBattleRegiment(int battleID, int id) {
/*  75 */                 return (Game.battleManager.getBattle(battleID)).attackingArmy.secondLine.get(id);
/*     */               }
/*     */             });
/*     */       } else {
/*     */         
/*  80 */         menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy2, buttonX, buttonY)
/*     */             {
/*     */             
/*     */             });
/*     */       } 
/*  85 */       buttonX += ImageManager.getImage(Images.battleArmy0).getWidth() + 1;
/*     */     } 
/*     */     
/*  88 */     buttonX = menuWidth / 2 - (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH * ImageManager.getImage(Images.battleArmy0).getWidth() + 1 * (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH + 1)) / 2 + 1;
/*  89 */     buttonY += ImageManager.getImage(Images.battleArmy0).getHeight() + 2;
/*     */ 
/*     */ 
/*     */     
/*  93 */     for (i = 0; i < (Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.size(); i++) {
/*  94 */       if ((Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(i) != null) {
/*  95 */         if (((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(i)).aR.num > 0) {
/*  96 */           menuElements.add(new ButtonBattleRegiment(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(i)).c, getImageRegimentID(((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(i)).aR.uID)).Line), buttonX, buttonY, i, 0, ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy
/*  97 */                 .get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(i)).aR.uID)).get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(i)).aR.aID)).AttackRange, false, false)
/*     */               {
/*     */               
/*     */               });
/*     */         } else {
/* 102 */           menuElements.add(new ButtonBattleRegimentDefeated(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(i)).c, getImageRegimentID(((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).attackingArmy.firstLine.get(i)).aR.uID)).Line), buttonX, buttonY, i, 0)
/*     */               {
/*     */               
/*     */               });
/*     */         } 
/*     */       } else {
/* 108 */         menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy0, buttonX, buttonY));
/*     */       } 
/*     */       
/* 111 */       buttonX += ImageManager.getImage(Images.battleArmy0).getWidth() + 1;
/*     */     } 
/*     */ 
/*     */     
/* 115 */     buttonX = menuWidth / 2 - (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH * ImageManager.getImage(Images.battleArmy0).getWidth() + 1 * (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH + 1)) / 2 + 1;
/* 116 */     buttonY += getMiddleHeight() + ImageManager.getImage(Images.battleArmy0).getHeight() + 1;
/*     */ 
/*     */ 
/*     */     
/* 120 */     for (i = 0; i < (Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.size(); i++) {
/* 121 */       if ((Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(i) != null) {
/* 122 */         if (((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(i)).aR.num > 0) {
/* 123 */           menuElements.add(new ButtonBattleRegiment(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(i)).c, getImageRegimentID(((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(i)).aR.uID)).Line), buttonX, buttonY, i, 0, ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy
/* 124 */                 .get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(i)).aR.uID)).get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(i)).aR.aID)).AttackRange, false, true)
/*     */               {
/*     */                 public BattleRegiment getBattleRegiment(int battleID, int id) {
/* 127 */                   return (Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(id);
/*     */                 }
/*     */               });
/*     */         } else {
/*     */           
/* 132 */           menuElements.add(new ButtonBattleRegimentDefeated(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(i)).c, getImageRegimentID(((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(i)).aR.uID)).Line), buttonX, buttonY, i, 0)
/*     */               {
/*     */                 public BattleRegiment getBattleRegiment(int battleID, int id) {
/* 135 */                   return (Game.battleManager.getBattle(battleID)).defendingArmy.firstLine.get(id);
/*     */                 }
/*     */               });
/*     */         } 
/*     */       } else {
/*     */         
/* 141 */         menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy0, buttonX, buttonY));
/*     */       } 
/*     */       
/* 144 */       buttonX += ImageManager.getImage(Images.battleArmy0).getWidth() + 1;
/*     */     } 
/*     */     
/* 147 */     buttonX = menuWidth / 2 - (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH * ImageManager.getImage(Images.battleArmy0).getWidth() + 1 * (GameValues.battle.BATTLE_MAX_BATTLE_WIDTH + 1)) / 2 + 1;
/* 148 */     buttonY += ImageManager.getImage(Images.battleArmy0).getHeight() + 2;
/*     */     
/* 150 */     for (i = 0; i < (Game.battleManager.getBattle(battleID)).defendingArmy.secondLine.size(); i++) {
/* 151 */       if ((Game.battleManager.getBattle(battleID)).defendingArmy.secondLine.get(i) != null) {
/* 152 */         menuElements.add(new ButtonBattleRegiment(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.secondLine.get(i)).c, getImageRegimentID(((ArmyManager.Data_UnitTypes)ArmyManager.lUnitsTypes.get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.secondLine.get(i)).aR.uID)).Line), buttonX, buttonY, i, 0, ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy
/* 153 */               .get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.secondLine.get(i)).aR.uID)).get(((BattleRegiment)(Game.battleManager.getBattle(battleID)).defendingArmy.secondLine.get(i)).aR.aID)).AttackRange, true, true)
/*     */             {
/*     */               public BattleRegiment getBattleRegiment(int battleID, int id) {
/* 156 */                 return (Game.battleManager.getBattle(battleID)).defendingArmy.secondLine.get(id);
/*     */               }
/*     */             });
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 163 */         menuElements.add(new ButtonBattleRegimentEmpty(Images.battleArmy2, buttonX, buttonY)
/*     */             {
/*     */             
/*     */             });
/*     */       } 
/* 168 */       buttonX += ImageManager.getImage(Images.battleArmy0).getWidth() + 1;
/*     */     } 
/*     */ 
/*     */     
/* 172 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 3;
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
/* 205 */     buttonY = 0;
/*     */     int iSize;
/* 207 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 208 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 209 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 213 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 2);
/*     */     
/* 215 */     int tMaxX = 0;
/* 216 */     for (int j = 0, k = menuElements.size(); j < k; j++) {
/* 217 */       if (((MenuElement)menuElements.get(j)).getPosX() + ((MenuElement)menuElements.get(j)).getWidth() > tMaxX) {
/* 218 */         tMaxX = ((MenuElement)menuElements.get(j)).getPosX() + ((MenuElement)menuElements.get(j)).getWidth();
/*     */       }
/*     */     } 
/*     */     
/* 222 */     tMaxX += 100;
/*     */     
/* 224 */     menuElements.add(new Empty(0, 0, tMaxX, Math.max(buttonY, tMenuHeight)));
/*     */     
/* 226 */     initMenu((MenuTitle)new MenuTitleTechTree(Game.lang.get("Battle"), titleHeight, false, false)
/*     */         {
/*     */           public long getTime() {
/* 229 */             return InGame_Battle_Full.lTime;
/*     */           }
/*     */         }0, CFG.GAME_HEIGHT / 2 - tMenuHeight / 2, menuWidth, tMenuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 236 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 237 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 240 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 241 */     ImageManager.getImage(Images.insideTechTree).draw2(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, true);
/*     */     
/* 243 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 248 */     super.setVisible(visible);
/* 249 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onHovered() {
/* 254 */     super.onHovered();
/* 255 */     Game.menuManager.setOrderOfMenu_BattleFull();
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 260 */     super.actionCloseMenu();
/* 261 */     Game.menuManager.setVisibleInGame_BattleFull(false);
/*     */   }
/*     */   
/*     */   public int getImageRegimentID(int iLine) {
/* 265 */     switch (iLine) {
/*     */       case 1:
/* 267 */         return Images.battleArmy1;
/*     */       case 2:
/* 269 */         return Images.battleArmy2;
/*     */     } 
/* 271 */     return Images.battleArmy0;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getMiddleHeight() {
/* 276 */     return ImageManager.getImage(Images.battleArmy0).getHeight();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\Battle\InGame_Battle_Full.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */