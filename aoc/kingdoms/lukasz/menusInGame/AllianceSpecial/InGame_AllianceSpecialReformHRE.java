/*     */ package aoc.kingdoms.lukasz.menusInGame.AllianceSpecial;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.allianceHRE.Alliance;
/*     */ import aoc.kingdoms.lukasz.map.allianceHRE.HREManager;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.MenuManager;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter_HRE;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_HRE_Reform;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.Button_HRE_Reform_Red;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_ImageTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Title_v2_TextLR;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Info.InGame_Info;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Technology.InGame_TechnologyTree;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_AllianceSpecialReformHRE
/*     */   extends Menu {
/*  39 */   public static int allianceID = 0;
/*  40 */   public static int reformID = 0;
/*     */   
/*     */   protected static final int ANIMATION_TIME = 60;
/*  43 */   public static long lTime = 0L;
/*     */   
/*     */   public InGame_AllianceSpecialReformHRE(int nAllianceID, int nReformID) {
/*  46 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  48 */     this; allianceID = nAllianceID;
/*  49 */     this; reformID = nReformID;
/*     */     
/*  51 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  52 */     int titleHeight = ImageManager.getImage(Images.title500).getHeight();
/*     */     
/*  54 */     int menuWidth = ImageManager.getImage(Images.title500).getWidth();
/*     */     
/*  56 */     int menuX = CFG.BUTTON_WIDTH + Renderer.boxBGExtraY + CFG.PADDING;
/*  57 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  59 */     int buttonY = CFG.PADDING * 2;
/*  60 */     int buttonX = paddingLeft;
/*     */     
/*  62 */     if (reformID == ((Alliance)Game.alliancesSpecial.get(allianceID)).iReformsPassed) {
/*  63 */       menuElements.add(new Button_HRE_Reform(Game.lang.get("Reform" + reformID), Game.lang.get("Reform" + reformID + ".d"), paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, reformID, reformID)
/*     */           {
/*     */             public void actionElement() {
/*  66 */               if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 35 && InGame_AllianceSpecial.allianceID == InGame_AllianceSpecialReformHRE.allianceID) {
/*  67 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               } else {
/*  69 */                 Game.menuManager.rebuildInGame_AllianceSpecial(InGame_AllianceSpecialReformHRE.allianceID);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/*  75 */               this.menuElementHover = HREManager.getHoverReform(InGame_AllianceSpecialReformHRE.allianceID, this.reformID);
/*     */             }
/*     */           });
/*     */     } else {
/*     */       
/*  80 */       menuElements.add(new Button_HRE_Reform_Red(Game.lang.get("Reform" + reformID), Game.lang.get("Reform" + reformID + ".d"), paddingLeft + CFG.PADDING, buttonY, menuWidth - paddingLeft * 2 - CFG.PADDING * 2, reformID, reformID)
/*     */           {
/*     */             public void actionElement() {
/*  83 */               if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 35 && InGame_AllianceSpecial.allianceID == InGame_AllianceSpecialReformHRE.allianceID) {
/*  84 */                 Game.menuManager.setVisibleInGame_PopUp(false);
/*     */               } else {
/*  86 */                 Game.menuManager.rebuildInGame_AllianceSpecial(InGame_AllianceSpecialReformHRE.allianceID);
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/*  92 */               this.menuElementHover = HREManager.getHoverReform(InGame_AllianceSpecialReformHRE.allianceID, this.reformID);
/*     */             }
/*     */           });
/*     */     } 
/*  96 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */     
/*  99 */     menuElements.add(new Text_Title_v2_TextLR(Game.lang.get("ReformRequirements"), CFG.BUTTON_WIDTH / 4, Images.boxTitleBORDERWIDTH, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, ""));
/* 100 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */ 
/*     */     
/* 103 */     int iconWidth = (int)Math.ceil((ImageManager.getImage(Images.gold).getWidth() * 1.5F));
/*     */     
/* 105 */     if (GameValues.hre.HRE_REFORM_COST_REQUIRED_TECH[reformID] >= 0) {
/* 106 */       menuElements.add(new TextBonus(Game.lang.get("RequiredTechnology") + ": ", "" + ((TechnologyTree.Technology)TechnologyTree.lTechnology
/* 107 */             .get(GameValues.hre.HRE_REFORM_COST_REQUIRED_TECH[reformID])).Name, Game_Calendar.IMG_TECHNOLOGY, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth)
/*     */           {
/*     */             
/*     */             public void actionElement()
/*     */             {
/* 112 */               if (Game.menuManager.getVisibleInGame_TechnologyTree()) {
/* 113 */                 Game.menuManager.setVisibleInGame_TechnologyTree(false);
/*     */               } else {
/*     */                 
/* 116 */                 Game.menuManager.setVisibleInGame_TechnologyChoose(false);
/* 117 */                 InGame_TechnologyTree.centerToTechID = GameValues.hre.HRE_REFORM_COST_REQUIRED_TECH[InGame_AllianceSpecialReformHRE.reformID];
/* 118 */                 Game.menuManager.rebuildInGame_TechnologyTree(false, true);
/*     */               } 
/*     */             }
/*     */           });
/*     */       
/* 123 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */ 
/*     */     
/* 127 */     if (GameValues.hre.HRE_REFORM_COST_GOLD[reformID] > 0.0F) {
/* 128 */       menuElements.add(new TextBonus(Game.lang.get("Gold") + ": ", "" + 
/* 129 */             CFG.getPrecision2(GameValues.hre.HRE_REFORM_COST_GOLD[reformID], 100), Images.gold, paddingLeft, buttonY, menuWidth - paddingLeft * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth)
/*     */           {
/*     */           
/*     */           });
/* 133 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     } 
/*     */     
/* 136 */     menuElements.add(new TextBonus("", "" + 
/* 137 */           CFG.getPrecision2(GameValues.hre.HRE_REFORM_COST_DIPLOMACY[reformID], 10), Images.diplomacy, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth)
/*     */         {
/*     */           public void buildElementHover()
/*     */           {
/* 141 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 142 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 144 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("DiplomacyPoints") + ": ", CFG.FONT_BOLD));
/* 145 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(this.sText2, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 146 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(this.imageID, CFG.PADDING, 0));
/* 147 */             nElements.add(new MenuElement_HoverElement(nData));
/* 148 */             nData.clear();
/*     */             
/* 150 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 154 */     menuElements.add(new TextBonus("", "" + 
/* 155 */           CFG.getPrecision2(GameValues.hre.HRE_REFORM_COST_LEGACY[reformID], 10), Images.legacy, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, CFG.TEXT_HEIGHT + CFG.PADDING * 5, iconWidth)
/*     */         {
/*     */           public void buildElementHover()
/*     */           {
/* 159 */             List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 160 */             List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */             
/* 162 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(Game.lang.get("LegacyPoints") + ": ", CFG.FONT_BOLD));
/* 163 */             nData.add(new MenuElement_HoverElement_Type_TextTitle(this.sText2, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 164 */             nData.add(new MenuElement_HoverElement_Type_ImageTitle(this.imageID, CFG.PADDING, 0));
/* 165 */             nElements.add(new MenuElement_HoverElement(nData));
/* 166 */             nData.clear();
/*     */             
/* 168 */             this.menuElementHover = new MenuElement_Hover(nElements);
/*     */           }
/*     */         });
/*     */     
/* 172 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */     
/* 175 */     menuElements.add(new ButtonGame(Game.lang.get("Cancel"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, true)
/*     */         {
/*     */           public void actionElement() {
/* 178 */             if (Game.menuManager.getVisibleInGame_PopUp() && MenuManager.IN_GAME_POP_UP_MENU_ID == 35 && InGame_AllianceSpecial.allianceID == InGame_AllianceSpecialReformHRE.allianceID) {
/* 179 */               Game.menuManager.setVisibleInGame_PopUp(false);
/*     */             } else {
/* 181 */               Game.menuManager.rebuildInGame_AllianceSpecial(InGame_AllianceSpecialReformHRE.allianceID);
/*     */             } 
/*     */           }
/*     */         });
/* 185 */     menuElements.add(new ButtonGame(Game.lang.get("PassReform"), CFG.FONT_REGULAR, -1, paddingLeft + CFG.PADDING + (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, buttonY, (menuWidth - paddingLeft * 2 - CFG.PADDING / 2 * 2) / 2, !HREManager.passReform_ReformsPassed(allianceID, reformID))
/*     */         {
/*     */           public void actionElement() {
/* 188 */             InGame_AllianceSpecialReformHRE.confirm();
/*     */           }
/*     */ 
/*     */           
/*     */           public void buildElementHover() {
/* 193 */             this.menuElementHover = HREManager.getHoverReform(InGame_AllianceSpecialReformHRE.allianceID, InGame_AllianceSpecialReformHRE.reformID);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean getClickable() {
/* 198 */             return (super.getClickable() && Game.player.iCivID == ((Alliance)Game.alliancesSpecial.get(InGame_AllianceSpecialReformHRE.allianceID)).iLeaderCivID);
/*     */           }
/*     */         });
/* 201 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING * 2;
/*     */ 
/*     */     
/* 204 */     int tMenuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY * 2);
/*     */     
/* 206 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, tMenuHeight)));
/*     */ 
/*     */     
/* 209 */     initMenu((MenuTitle)new MenuTitleIMG_FlagCenter_HRE(allianceID, Game.lang.get("Reform" + reformID), Game.lang.get("Reform"), true, false, Images.title500)
/*     */         {
/*     */           public long getTime() {
/* 212 */             return InGame_AllianceSpecialReformHRE.lTime;
/*     */           }
/*     */ 
/*     */           
/*     */           public int getFlagCivID() {
/* 217 */             return Game.player.iCivID;
/*     */           }
/*     */         }CFG.GAME_WIDTH / 2 - menuWidth / 2, menuY, menuWidth, tMenuHeight, menuElements, false, true);
/*     */     
/* 221 */     this.drawScrollPositionAlways = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 226 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 227 */       iTranslateY = iTranslateY - CFG.BUTTON_HEIGHT + (int)(CFG.BUTTON_HEIGHT * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 230 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 231 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false, Images.insideTop500, Images.insideBot500);
/* 232 */     ImageManager.getImage(Images.civInfoOver).draw2(oSB, getPosX() + getWidth() / 2 - ImageManager.getImage(Images.civInfoOver).getWidth() / 2 + iTranslateX, getPosY() + iTranslateY, getWidth(), Math.min(getHeight(), ImageManager.getImage(Images.civInfoOver).getHeight()));
/*     */     
/* 234 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 239 */     super.setVisible(visible);
/* 240 */     lTime = CFG.currentTimeMillis;
/*     */   }
/*     */   
/*     */   public static void confirm() {
/* 244 */     if (((Alliance)Game.alliancesSpecial.get(allianceID)).iLeaderCivID == Game.player.iCivID)
/* 245 */       if (HREManager.passReform_Legacy(allianceID, reformID)) {
/* 246 */         Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientLegacy") + ": ", CFG.getPrecision2(GameValues.hre.HRE_REFORM_COST_LEGACY[reformID], 100), Images.legacy);
/*     */       }
/* 248 */       else if (HREManager.passReform_Diplomacy(allianceID, reformID)) {
/* 249 */         Game.menuManager.addToastInsufficient(Game.lang.get("DiplomacyPoints") + ": ", CFG.getPrecision2(GameValues.hre.HRE_REFORM_COST_DIPLOMACY[reformID], 100), Images.diplomacy);
/*     */       }
/* 251 */       else if (HREManager.passReform_RequiredTech(allianceID, reformID)) {
/* 252 */         Game.menuManager.addToastInsufficient(Game.lang.get("RequiredTechnology") + ": ", ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(GameValues.hre.HRE_REFORM_COST_REQUIRED_TECH[reformID])).Name, Game_Calendar.IMG_TECHNOLOGY);
/*     */       
/*     */       }
/* 255 */       else if (HREManager.passReform(allianceID, reformID)) {
/*     */         
/* 257 */         Game.menuManager.rebuildInGame_AllianceSpecial(allianceID);
/*     */         
/* 259 */         InGame_Info.iCivID = Game.player.iCivID;
/* 260 */         InGame_Info.iCivID2 = 0;
/*     */         
/* 262 */         Game.menuManager.rebuildInGame_Info(Game.lang.get("ReformPassed"), Game.lang.get("Reform" + reformID));
/* 263 */         InGame_Info.imgID = Images.infoCrown;
/*     */       }  
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\AllianceSpecial\InGame_AllianceSpecialReformHRE.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */