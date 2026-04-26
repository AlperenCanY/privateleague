/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Army.M_Army_Add;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyDivision;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyRegiment;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonArmy;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonReorganize;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class InGame_ReorganizeUnits
/*     */   extends Menu
/*     */ {
/*     */   public static boolean restartAnimation = true;
/*     */   protected static final int ANIMATION_TIME = 60;
/*  32 */   private long lTime = 0L;
/*     */   
/*  34 */   public static ArmyDivision armyLeft = new ArmyDivision(0, 0, new ArrayList());
/*  35 */   public static ArmyDivision armyRight = new ArmyDivision(0, 0, new ArrayList());
/*     */   
/*     */   public InGame_ReorganizeUnits() {
/*  38 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  40 */     int paddingLeft = CFG.PADDING * 4;
/*  41 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  43 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/*  45 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  46 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  48 */     int buttonYPadding = CFG.PADDING * 2;
/*  49 */     int buttonY = buttonYPadding;
/*     */     
/*  51 */     int buttonX = menuWidth / 4 - ButtonArmy.getButtonWidth() / 2;
/*     */     
/*  53 */     int numOfUnits = 0;
/*     */     int i;
/*  55 */     for (i = 0; i < armyLeft.iArmyRegimentSize; i++) {
/*  56 */       numOfUnits += ((ArmyRegiment)armyLeft.lArmyRegiment.get(i)).num;
/*     */     }
/*     */     
/*  59 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  62 */             InGame_ReorganizeUnits.this.setVisible(false);
/*     */           }
/*     */         });
/*  65 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  67 */     menuElements.add(new ButtonReorganize(Game.lang.get("Army"), "" + numOfUnits, 0, buttonY, menuWidth / 2));
/*  68 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/*  70 */     for (i = 0; i < armyLeft.iArmyRegimentSize; i++) {
/*  71 */       menuElements.add(new ButtonArmy("" + ((ArmyRegiment)armyLeft.lArmyRegiment.get(i)).num, 1, armyLeft.civID, buttonX, buttonY, ((ArmyRegiment)armyLeft.lArmyRegiment.get(i)).uID, ((ArmyRegiment)armyLeft.lArmyRegiment.get(i)).aID, i, -1)
/*     */           {
/*     */             public void actionElement() {
/*  74 */               InGame_ReorganizeUnits.armyRight.addRegiment(InGame_ReorganizeUnits.armyLeft.lArmyRegiment.get(getCurrent()));
/*  75 */               InGame_ReorganizeUnits.armyLeft.removeRegiment(getCurrent());
/*  76 */               Game.menuManager.rebuildInGame_ReorganizeUnits();
/*     */             }
/*     */           });
/*  79 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */     
/*  82 */     buttonX = menuWidth / 2 + menuWidth / 4 - ButtonArmy.getButtonWidth() / 2;
/*  83 */     buttonY = buttonYPadding;
/*     */     
/*  85 */     numOfUnits = 0;
/*  86 */     for (i = 0; i < armyRight.iArmyRegimentSize; i++) {
/*  87 */       numOfUnits += ((ArmyRegiment)armyRight.lArmyRegiment.get(i)).num;
/*     */     }
/*     */     
/*  90 */     menuElements.add(new ButtonGame(Game.lang.get("Save"), CFG.FONT_REGULAR, -1, paddingLeft + (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2 + CFG.PADDING, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/*  93 */             int tArmYID = Game.getProvince(InGame_ReorganizeUnits.armyLeft.provinceID).getArmyKeyID(InGame_ReorganizeUnits.armyLeft.key);
/*     */             
/*  95 */             if (tArmYID >= 0) {
/*  96 */               if (InGame_ReorganizeUnits.armyLeft.iArmyRegimentSize > 0 && InGame_ReorganizeUnits.armyRight.iArmyRegimentSize > 0) {
/*  97 */                 Game.getProvince(InGame_ReorganizeUnits.armyLeft.provinceID).updateRegiment(tArmYID, InGame_ReorganizeUnits.armyLeft.lArmyRegiment);
/*  98 */                 String key = Game.getProvince(InGame_ReorganizeUnits.armyLeft.provinceID).addArmy(new ArmyDivision(InGame_ReorganizeUnits.armyLeft.civID, InGame_ReorganizeUnits.armyLeft.provinceID, InGame_ReorganizeUnits.armyRight.lArmyRegiment));
/*     */                 
/*     */                 try {
/* 101 */                   if (key != null) {
/* 102 */                     ArmyDivision armyDivision = Game.getProvince(InGame_ReorganizeUnits.armyLeft.provinceID).getArmy(key);
/*     */                     
/* 104 */                     if (armyDivision != null) {
/* 105 */                       M_Army_Add.serializeArmy(armyDivision);
/*     */                     }
/*     */                   } 
/* 108 */                 } catch (Exception ex) {
/* 109 */                   CFG.exceptionStack(ex);
/*     */                 } 
/*     */                 
/* 112 */                 InGame_ReorganizeUnits.this.setVisible(false);
/*     */                 
/* 114 */                 if (Game.menuManager.getVisibleInGame_ProvinceArmy()) {
/* 115 */                   Game.menuManager.rebuildInGame_ProvinceArmy();
/*     */                 }
/*     */                 
/* 118 */                 if (Game.menuManager.getVisibleInGame_Armies()) {
/* 119 */                   Game.menuManager.rebuildInGame_Armies(false, false);
/* 120 */                   Game.menuManager.setVisibleInGame_Armies(true);
/* 121 */                   InGame_Armies.lTime = 0L;
/*     */                 } 
/*     */               } 
/*     */             } else {
/*     */               
/* 126 */               Game.menuManager.addToast_Error("ArmyNotFound");
/*     */             } 
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 132 */             return (super.getClickable() && InGame_ReorganizeUnits.armyLeft.iArmyRegimentSize > 0 && InGame_ReorganizeUnits.armyRight.iArmyRegimentSize > 0);
/*     */           }
/*     */         });
/* 135 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 137 */     menuElements.add(new ButtonReorganize(Game.lang.get("NewArmy"), "" + numOfUnits, menuWidth / 2, buttonY, menuWidth / 2));
/* 138 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     
/* 140 */     for (i = 0; i < armyRight.iArmyRegimentSize; i++) {
/* 141 */       menuElements.add(new ButtonArmy("" + ((ArmyRegiment)armyRight.lArmyRegiment.get(i)).num, 1, armyRight.civID, buttonX, buttonY, ((ArmyRegiment)armyRight.lArmyRegiment.get(i)).uID, ((ArmyRegiment)armyRight.lArmyRegiment.get(i)).aID, i, -1)
/*     */           {
/*     */             public void actionElement() {
/* 144 */               InGame_ReorganizeUnits.armyLeft.addRegiment(InGame_ReorganizeUnits.armyRight.lArmyRegiment.get(getCurrent()));
/* 145 */               InGame_ReorganizeUnits.armyRight.removeRegiment(getCurrent());
/* 146 */               Game.menuManager.rebuildInGame_ReorganizeUnits();
/*     */             }
/*     */           });
/* 149 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */     
/* 152 */     buttonY = 0;
/*     */     int iSize;
/* 154 */     for (i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 155 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING) {
/* 156 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING;
/*     */       }
/*     */     } 
/*     */     
/* 160 */     buttonY += buttonYPadding;
/*     */     
/* 162 */     int menuHeight = Math.min(Math.max(ImageManager.getImage(Images.recruitArmyOver).getHeight(), buttonY), CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 164 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */     
/* 166 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter("", Game.getProvince(armyLeft.provinceID).getProvinceName(), false, false, Images.title1Red)
/*     */         {
/*     */           public int getFlagCivID() {
/* 169 */             return InGame_ReorganizeUnits.armyLeft.civID;
/*     */           }
/*     */ 
/*     */           
/*     */           public long getTime() {
/* 174 */             return InGame_ReorganizeUnits.this.lTime;
/*     */           }
/*     */         }menuX, menuY, menuWidth, menuHeight, menuElements, false, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 181 */     if (this.lTime + 60L >= CFG.currentTimeMillis) {
/* 182 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)((CFG.BUTTON_WIDTH * 4 / 5) * (float)(CFG.currentTimeMillis - this.lTime) / 60.0F);
/*     */     }
/*     */     
/* 185 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 186 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/* 187 */     ImageManager.getImage(Images.recruitArmyOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.recruitArmyOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.recruitArmyOver).getHeight()));
/*     */     
/* 189 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.2F));
/* 190 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth() / 2, getHeight());
/* 191 */     ImageManager.getImage(Images.gradientHorizontal).draw(oSB, getPosX() + getWidth() / 2 - getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth() / 2, getHeight(), true, false);
/* 192 */     oSB.setColor(Color.WHITE);
/*     */     
/* 194 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 199 */     super.updateLanguage();
/*     */     
/* 201 */     getTitle().setText(Game.lang.get("ReorganizeUnits"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 206 */     super.setVisible(visible);
/*     */     
/* 208 */     if (restartAnimation) {
/* 209 */       this.lTime = CFG.currentTimeMillis;
/*     */     }
/*     */   }
/*     */   
/*     */   public static void setArmyLeft(ArmyDivision nArmyLeft) {
/* 214 */     armyLeft = null;
/* 215 */     armyRight = null;
/*     */     
/* 217 */     List<ArmyRegiment> tempArmyRegiment = new ArrayList<>();
/* 218 */     for (int i = 0, iSize = nArmyLeft.lArmyRegiment.size(); i < iSize; i++) {
/* 219 */       tempArmyRegiment.add(nArmyLeft.lArmyRegiment.get(i));
/*     */     }
/* 221 */     armyLeft = new ArmyDivision(nArmyLeft.civID, nArmyLeft.provinceID, tempArmyRegiment);
/* 222 */     armyLeft.key = nArmyLeft.key;
/* 223 */     armyRight = new ArmyDivision(nArmyLeft.civID, nArmyLeft.provinceID, new ArrayList());
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_ReorganizeUnits.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */