/*     */ package aoc.kingdoms.lukasz.menusInGame;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game_Calendar;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.WondersManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceBorderManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitle;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
/*     */ import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG_FlagCenter;
/*     */ import aoc.kingdoms.lukasz.menu_element.Empty;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonWonder;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menu_element.textStatic.TextBonus;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_CourtOptions2;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InGame_Wonder
/*     */   extends Menu
/*     */ {
/*     */   protected static final int ANIMATION_TIME = 60;
/*  41 */   public static long lTime = 0L;
/*     */   
/*  43 */   public static int iProvinceID = 0;
/*     */   
/*  45 */   public static Image wonderIMG = null;
/*     */   
/*     */   public static boolean rebuildMenu = false;
/*     */   
/*     */   public InGame_Wonder(boolean visible) {
/*  50 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  52 */     int paddingLeft = CFG.PADDING * 2 + Images.boxTitleBORDERWIDTH;
/*  53 */     int titleHeight = ImageManager.getImage(Images.title2).getHeight();
/*     */     
/*  55 */     int menuWidth = ImageManager.getImage(Images.insideTop).getWidth();
/*     */     
/*  57 */     int menuX = InGame_CourtOptions2.getOtherMenuPosX_2();
/*  58 */     int menuY = ImageManager.getImage(Images.flagBG).getHeight() + Renderer.boxBGExtraY + CFG.PADDING + ImageManager.getImage(Images.title1Red).getHeight();
/*     */     
/*  60 */     int buttonYPadding = CFG.PADDING * 2;
/*  61 */     int buttonY = 0;
/*     */     
/*  63 */     int buttonX = Images.boxTitleBORDERWIDTH + CFG.PADDING * 2;
/*     */     
/*     */     try {
/*  66 */       if (visible) {
/*     */         try {
/*  68 */           if (wonderIMG != null) {
/*  69 */             wonderIMG.dispose();
/*  70 */             wonderIMG = null;
/*     */           } 
/*  72 */         } catch (Exception ex) {
/*  73 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */         
/*  76 */         if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "wonders/" + "wondersImagesBig/" + CFG.getRescouresPath_Short() + ((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(iProvinceID)).wonderID)).ImageID + ".png").exists()) {
/*  77 */           wonderIMG = new Image(ImageManager.loadTexture("map/" + Game.map.getFile_ActiveMap_Path() + "wonders/" + "wondersImagesBig/" + CFG.getRescouresPath_Short() + ((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(iProvinceID)).wonderID)).ImageID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         } else {
/*     */           
/*  80 */           wonderIMG = new Image(ImageManager.loadTexture("map/" + Game.map.getFile_ActiveMap_Path() + "wonders/" + "wondersImagesBig/" + CFG.getRescouresPath_Short_H() + ((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(iProvinceID)).wonderID)).ImageID + ".png"), Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge);
/*     */         } 
/*     */         
/*  83 */         menuElements.add(new ButtonWonder(Images.boxTitleBORDERWIDTH, buttonY));
/*  84 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */       } 
/*  86 */     } catch (Exception ex) {
/*  87 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */ 
/*     */     
/*  91 */     int iconWidth = (int)Math.ceil((ImageManager.getImage(Images.gold).getWidth() * 1.5F));
/*     */ 
/*     */     
/*  94 */     int wonderID = (Game.getProvince(iProvinceID)).wonderID;
/*     */     
/*  96 */     menuElements.add(new TextBonus(Game.lang.get("Province") + ": ", 
/*  97 */           Game.getProvince(iProvinceID).getProvinceName(), Images.provinces, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth)
/*     */         {
/*     */           
/*     */           public void actionElement()
/*     */           {
/* 102 */             Game.mapCoords.centerToProvinceID(InGame_Wonder.iProvinceID);
/*     */             
/* 104 */             Game.setActiveProvinceID(InGame_Wonder.iProvinceID);
/* 105 */             ProvinceBorderManager.action.setProvinceID(Game.iActiveProvince);
/*     */           }
/*     */         });
/* 108 */     buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     
/* 110 */     if (wonderID >= 0) {
/* 111 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MonthlyIncome != 0.0F) {
/* 112 */         menuElements.add(new TextBonus(Game.lang.get("MonthlyIncome") + ": ", "" + (
/* 113 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MonthlyIncome > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MonthlyIncome, 100) + "", Images.gold, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 115 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 118 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).LocalTaxEfficiency != 0.0F) {
/* 119 */         menuElements.add(new TextBonus(Game.lang.get("LocalTaxEfficiency") + ": ", "" + (
/* 120 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).LocalTaxEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).LocalTaxEfficiency, 100) + "%", Images.gold, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 122 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 125 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).TaxEfficiency != 0.0F) {
/* 126 */         menuElements.add(new TextBonus(Game.lang.get("TaxEfficiency") + ": ", "" + (
/* 127 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).TaxEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).TaxEfficiency, 100) + "%", Images.gold, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 129 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 132 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ProductionEfficiency != 0.0F) {
/* 133 */         menuElements.add(new TextBonus(Game.lang.get("ProductionEfficiency") + ": ", "" + (
/* 134 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ProductionEfficiency > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ProductionEfficiency, 100) + "%", Images.goods, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 136 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 139 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ProvinceMaintenance != 0.0F) {
/* 140 */         menuElements.add(new TextBonus(Game.lang.get("ProvinceMaintenance") + ": ", "" + (
/* 141 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ProvinceMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ProvinceMaintenance, 100) + "%", Images.provinces, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 143 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 146 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BuildingsMaintenanceCost != 0.0F) {
/* 147 */         menuElements.add(new TextBonus(Game.lang.get("BuildingsMaintenanceCost") + ": ", "" + (
/* 148 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BuildingsMaintenanceCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BuildingsMaintenanceCost * 100.0F, 100) + "%", Images.buildings, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 150 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 153 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Economy != 0.0F) {
/* 154 */         menuElements.add(new TextBonus(Game.lang.get("Economy") + ": ", "" + (
/* 155 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Economy > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Economy, 100) + "", Game_Calendar.IMG_ECONOMY, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 157 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */ 
/*     */       
/* 161 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GrowthRate != 0.0F) {
/* 162 */         menuElements.add(new TextBonus(Game.lang.get("GrowthRate") + ": ", "" + (
/* 163 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GrowthRate > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GrowthRate, 100) + "%", Images.populationGrowth, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 165 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 168 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Research != 0.0F) {
/* 169 */         menuElements.add(new TextBonus(Game.lang.get("Research") + ": ", "" + (
/* 170 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Research > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Research, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 172 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 175 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ResearchPoints != 0.0F) {
/* 176 */         menuElements.add(new TextBonus(Game.lang.get("ResearchPerMonth") + ": ", "" + (
/* 177 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ResearchPoints > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ResearchPoints, 100) + "", Game_Calendar.IMG_TECHNOLOGY, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 179 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 182 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).TechnologyCost != 0.0F) {
/* 183 */         menuElements.add(new TextBonus(Game.lang.get("TechnologyCost") + ": ", "" + (
/* 184 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).TechnologyCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).TechnologyCost, 100) + "%", Game_Calendar.IMG_TECHNOLOGY, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 186 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 189 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MonthlyLegacy != 0.0F) {
/* 190 */         menuElements.add(new TextBonus(Game.lang.get("MonthlyLegacy") + ": ", "" + (
/* 191 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MonthlyLegacy > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MonthlyLegacy, 100) + "", Images.legacy, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 193 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 196 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ArmyMaintenance != 0.0F) {
/* 197 */         menuElements.add(new TextBonus(Game.lang.get("ArmyMaintenance") + ": ", "" + (
/* 198 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ArmyMaintenance > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ArmyMaintenance, 100) + "%", Images.armyMaintenance, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 200 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 203 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxManpower != 0.0F) {
/* 204 */         menuElements.add(new TextBonus(Game.lang.get("MaximumManpower") + ": ", "" + (
/* 205 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxManpower > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxManpower, 100) + "", Game_Calendar.IMG_MANPOWER_UP, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 207 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 210 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ManpowerRecoverySpeed != 0.0F) {
/* 211 */         menuElements.add(new TextBonus(Game.lang.get("ManpowerRecoverySpeed") + ": ", "" + (
/* 212 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ManpowerRecoverySpeed > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ManpowerRecoverySpeed * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 214 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 217 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitmentTime != 0.0F) {
/* 218 */         menuElements.add(new TextBonus(Game.lang.get("RecruitmentTime") + ": ", "" + (
/* 219 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitmentTime > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitmentTime, 100) + "%", Game_Calendar.IMG_MANPOWER_TIME, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 221 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 224 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmyCost != 0.0F) {
/* 225 */         menuElements.add(new TextBonus(Game.lang.get("ArmyRecruitmentCost") + ": ", "" + (
/* 226 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmyCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmyCost, 100) + "%", Images.gold, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 228 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 231 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmyFirstLineCost != 0.0F) {
/* 232 */         menuElements.add(new TextBonus(Game.lang.get("FirstLineArmyRecruitmentCost") + ": ", "" + (
/* 233 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmyFirstLineCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmyFirstLineCost, 100) + "%", Images.gold, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 235 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 238 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmySecondLineCost != 0.0F) {
/* 239 */         menuElements.add(new TextBonus(Game.lang.get("SecondLineArmyRecruitmentCost") + ": ", "" + (
/* 240 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmySecondLineCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RecruitArmySecondLineCost, 100) + "%", Images.gold, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 242 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 245 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ConstructionCost != 0.0F) {
/* 246 */         menuElements.add(new TextBonus(Game.lang.get("ConstructionCost") + ": ", "" + (
/* 247 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ConstructionCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ConstructionCost * 100.0F, 100) + "%", Images.construction, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 249 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 252 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdministrationBuildingsCost != 0.0F) {
/* 253 */         menuElements.add(new TextBonus(Game.lang.get("AdministrationBuildingsCost") + ": ", "" + (
/* 254 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdministrationBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdministrationBuildingsCost * 100.0F, 100) + "%", Images.construction, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 256 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 259 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).EconomyBuildingsCost != 0.0F) {
/* 260 */         menuElements.add(new TextBonus(Game.lang.get("EconomyBuildingsCost") + ": ", "" + (
/* 261 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).EconomyBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).EconomyBuildingsCost * 100.0F, 100) + "%", Images.construction, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 263 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 266 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MilitaryBuildingsCost != 0.0F) {
/* 267 */         menuElements.add(new TextBonus(Game.lang.get("MilitaryBuildingsCost") + ": ", "" + (
/* 268 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MilitaryBuildingsCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MilitaryBuildingsCost * 100.0F, 100) + "%", Images.construction, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 270 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 273 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ConstructionTimeBonus != 0.0F) {
/* 274 */         menuElements.add(new TextBonus(Game.lang.get("ConstructionTime") + ": ", "" + (
/* 275 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ConstructionTimeBonus > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ConstructionTimeBonus * 100.0F, 100) + "%", Images.buildTime, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 277 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 280 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxInfrastructure != 0) {
/* 281 */         menuElements.add(new TextBonus(Game.lang.get("MaximumInfrastructureLevel") + ": ", "" + (
/* 282 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxInfrastructure > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxInfrastructure, Images.infrastructure, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 284 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 287 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdvisorMaxLevel != 0) {
/* 288 */         menuElements.add(new TextBonus(Game.lang.get("MaximumAdvisorSkillLevel") + ": ", "" + (
/* 289 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdvisorMaxLevel > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdvisorMaxLevel, Images.skill, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 291 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 294 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdvisorPoolSize != 0) {
/* 295 */         menuElements.add(new TextBonus(Game.lang.get("AdvisorPool") + ": ", "" + (
/* 296 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdvisorPoolSize > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AdvisorPoolSize, Images.council, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 298 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 301 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BuildingSlot != 0) {
/* 302 */         menuElements.add(new TextBonus(Game.lang.get("BuildingSlot") + ": ", "" + (
/* 303 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BuildingSlot > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BuildingSlot, Images.build, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 305 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 308 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).InvestInEconomyCost != 0.0F) {
/* 309 */         menuElements.add(new TextBonus(Game.lang.get("InvestInEconomyCost") + ": ", "" + (
/* 310 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).InvestInEconomyCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).InvestInEconomyCost * 100.0F, 100) + "%", Game_Calendar.IMG_ECONOMY_UP, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 312 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */ 
/*     */       
/* 316 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseTaxEfficiencyCost != 0.0F) {
/* 317 */         menuElements.add(new TextBonus(Game.lang.get("IncreaseTaxEfficiencyCost") + ": ", "" + (
/* 318 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseTaxEfficiencyCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseTaxEfficiencyCost * 100.0F, 100) + "%", Images.taxUp, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 320 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 323 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseGrowthRateCost != 0.0F) {
/* 324 */         menuElements.add(new TextBonus(Game.lang.get("IncreaseGrowthRateCost") + ": ", "" + (
/* 325 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseGrowthRateCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseGrowthRateCost * 100.0F, 100) + "%", Images.populationUp, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 327 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 330 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DevelopInfrastructureCost != 0.0F) {
/* 331 */         menuElements.add(new TextBonus(Game.lang.get("DevelopInfrastructureCost") + ": ", "" + (
/* 332 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DevelopInfrastructureCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DevelopInfrastructureCost * 100.0F, 100) + "%", Images.infrastructureUp, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 334 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 337 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseManpowerCost != 0.0F) {
/* 338 */         menuElements.add(new TextBonus(Game.lang.get("IncreaseManpowerCost") + ": ", "" + (
/* 339 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseManpowerCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncreaseManpowerCost, 100) + "%", Game_Calendar.IMG_MANPOWER_UP, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 341 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 344 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GeneralAttack != 0) {
/* 345 */         menuElements.add(new TextBonus(Game.lang.get("GeneralsAttack") + ": ", "" + (
/* 346 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GeneralAttack > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GeneralAttack, Images.attack, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 348 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 351 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GeneralDefense != 0) {
/* 352 */         menuElements.add(new TextBonus(Game.lang.get("GeneralsDefense") + ": ", "" + (
/* 353 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GeneralDefense > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).GeneralDefense, Images.defense, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 355 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 358 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).UnitsAttack != 0) {
/* 359 */         menuElements.add(new TextBonus(Game.lang.get("UnitsAttack") + ": ", "" + (
/* 360 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).UnitsAttack > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).UnitsAttack, Images.attack, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 362 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 365 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).UnitsDefense != 0) {
/* 366 */         menuElements.add(new TextBonus(Game.lang.get("UnitsDefense") + ": ", "" + (
/* 367 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).UnitsDefense > 0) ? "+" : "") + ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).UnitsDefense, Images.defense, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 369 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 372 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxMorale != 0.0F) {
/* 373 */         menuElements.add(new TextBonus(Game.lang.get("MaxMorale") + ": ", "" + (
/* 374 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxMorale > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxMorale * 100.0F, 100) + "%", Images.morale, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 376 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 379 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ArmyMovementSpeed != 0.0F) {
/* 380 */         menuElements.add(new TextBonus(Game.lang.get("ArmyMovementSpeed") + ": ", "" + (
/* 381 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ArmyMovementSpeed > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ArmyMovementSpeed, 100) + "%", Images.movementSpeed, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 383 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 386 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).SiegeEffectiveness != 0.0F) {
/* 387 */         menuElements.add(new TextBonus(Game.lang.get("SiegeEffectiveness") + ": ", "" + (
/* 388 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).SiegeEffectiveness > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).SiegeEffectiveness * 100.0F, 100) + "%", Images.siege, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 390 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 393 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ImproveRelationsModifier != 0.0F) {
/* 394 */         menuElements.add(new TextBonus(Game.lang.get("ImproveRelationsModifier") + ": ", "" + (
/* 395 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ImproveRelationsModifier > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ImproveRelationsModifier, 100) + "%", Images.relations, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 397 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 400 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncomeFromVassals != 0.0F) {
/* 401 */         menuElements.add(new TextBonus(Game.lang.get("IncomeFromVassals") + ": ", "" + (
/* 402 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncomeFromVassals > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).IncomeFromVassals * 100.0F, 100) + "%", Images.vassal, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 404 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 407 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).LoanInterest != 0.0F) {
/* 408 */         menuElements.add(new TextBonus(Game.lang.get("LoanInterest") + ": ", "" + (
/* 409 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).LoanInterest > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).LoanInterest, 100) + "%", Images.loan, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 411 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 414 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxNumberOfLoans != 0) {
/* 415 */         menuElements.add(new TextBonus(Game.lang.get("MaximumNumberOfLoans") + ": ", "" + (
/* 416 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxNumberOfLoans > 0) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaxNumberOfLoans, 100) + "", Images.loan, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 418 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 421 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DiplomacyPoints != 0.0F) {
/* 422 */         menuElements.add(new TextBonus(Game.lang.get("DiplomacyPoints") + ": ", "" + (
/* 423 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DiplomacyPoints > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DiplomacyPoints * 100.0F, 100) + "%", Images.diplomacy, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 425 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 428 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AggressiveExpansion != 0.0F) {
/* 429 */         menuElements.add(new TextBonus(Game.lang.get("AggressiveExpansion") + ": ", "" + (
/* 430 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AggressiveExpansion > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AggressiveExpansion, 100) + "%", Images.war, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 432 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 435 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RevolutionaryRisk != 0.0F) {
/* 436 */         menuElements.add(new TextBonus(Game.lang.get("RevolutionaryRisk") + ": ", "" + (
/* 437 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RevolutionaryRisk > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RevolutionaryRisk, 100) + "%", Images.revolutionRisk, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 439 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 442 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).CoreCost != 0.0F) {
/* 443 */         menuElements.add(new TextBonus(Game.lang.get("CoreConstruction") + ": ", "" + (
/* 444 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).CoreCost > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).CoreCost, 100) + "%", Images.core, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 446 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 449 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AllCharactersLifeExpectancy != 0) {
/* 450 */         menuElements.add(new TextBonus(Game.lang.get("AllCharactersLifeExpectancy") + ": ", "" + (
/* 451 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AllCharactersLifeExpectancy > 0) ? "+" : "") + Game.lang.get("YearsX", ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).AllCharactersLifeExpectancy), Images.council, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 453 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 456 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DefenseBonus != 0) {
/* 457 */         menuElements.add(new TextBonus(Game.lang.get("Defense") + ": ", "" + (
/* 458 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DefenseBonus > 0) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DefenseBonus, 100), Images.defense, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 460 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 463 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).FortLevel != 0) {
/* 464 */         menuElements.add(new TextBonus(Game.lang.get("DefenseLevel") + ": ", "" + (
/* 465 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).FortLevel > 0) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).FortLevel, 100), Images.fort, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 467 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 470 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).FortDefense != 0) {
/* 471 */         menuElements.add(new TextBonus(Game.lang.get("ProvinceDefense") + ": ", "" + (
/* 472 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).FortDefense > 0) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).FortDefense, 100), Game_Calendar.IMG_FORT_DEFENSE, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 474 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 477 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DiseaseDeathRate != 0.0F) {
/* 478 */         menuElements.add(new TextBonus(Game.lang.get("DiseasesDeathRate") + ": ", "" + (
/* 479 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DiseaseDeathRate > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).DiseaseDeathRate * 100.0F, 100) + "%", Images.disease, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 481 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 484 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaximumAmountOfGold != 0.0F) {
/* 485 */         menuElements.add(new TextBonus(Game.lang.get("MaximumAmountOfGold") + ": ", "" + (
/* 486 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaximumAmountOfGold > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaximumAmountOfGold * 100.0F, 100) + "%", Images.gold, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 488 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 491 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Discipline != 0.0F) {
/* 492 */         menuElements.add(new TextBonus(Game.lang.get("Discipline") + ": ", "" + (
/* 493 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Discipline > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Discipline * 100.0F, 100) + "%", Images.discipline, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 495 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 498 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RegimentsLimit != 0) {
/* 499 */         menuElements.add(new TextBonus(Game.lang.get("RegimentsLimit") + ": ", "" + (
/* 500 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RegimentsLimit > 0) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).RegimentsLimit, 1), Images.regimentsLimit, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 502 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 505 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BattleWidth != 0) {
/* 506 */         menuElements.add(new TextBonus(Game.lang.get("BattleWidth") + ": ", "" + (
/* 507 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BattleWidth > 0) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).BattleWidth, 1), Images.battleWidth, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 509 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 512 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ManpowerRecoveryFromADisbandedArmy != 0.0F) {
/* 513 */         menuElements.add(new TextBonus(Game.lang.get("ManpowerRecoveryFromADisbandedArmy") + ": ", "" + (
/* 514 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ManpowerRecoveryFromADisbandedArmy > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ManpowerRecoveryFromADisbandedArmy * 100.0F, 100) + "%", Game_Calendar.IMG_MANPOWER_DISBAND, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 516 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 519 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Legacy != 0.0F) {
/* 520 */         menuElements.add(new TextBonus(Game.lang.get("Legacy") + ": ", "" + (
/* 521 */               (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Legacy > 0.0F) ? "+" : "") + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).Legacy, 100), Images.legacy, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 523 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 528 */       if (!Game.getProvince(iProvinceID).getWonderBuilt() && (Game.getProvince(iProvinceID)).wonderConstruction == null) {
/* 529 */         menuElements.add(new TextBonus(Game.lang.get("Cost") + ": ", "" + 
/* 530 */               CFG.getPrecision2(WondersManager.getWonderConstructionCost(iProvinceID, wonderID), 10), Images.gold, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 532 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */         
/* 534 */         menuElements.add(new TextBonus(Game.lang.get("ConstructionTime") + ": ", Game.lang
/* 535 */               .get("DaysX", ((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).ConstructionTime), Images.buildTime, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 537 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */       
/* 540 */       if (((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaintenanceCost != 0.0F) {
/* 541 */         menuElements.add(new TextBonus(Game.lang.get("MaintenanceCost") + ": ", Game.lang
/* 542 */               .get("XPerMonth", "" + CFG.getPrecision2(((WondersManager.Wonders)WondersManager.wonders.get(wonderID)).MaintenanceCost, 100)), Images.gold, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */         
/* 544 */         buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */       } 
/*     */     } 
/*     */     
/* 548 */     buttonY += CFG.PADDING;
/*     */     
/* 550 */     if ((Game.getProvince(iProvinceID)).wonderConstruction != null) {
/* 551 */       menuElements.add(new TextBonus(Game.lang.get("ConstructionWillBeCompleted") + ": ", 
/* 552 */             Game_Calendar.getDate_ByTurnID(Game_Calendar.TURN_ID + (Game.getProvince(iProvinceID)).wonderConstruction.daysLeft), Images.time, Images.boxTitleBORDERWIDTH + CFG.PADDING, buttonY, menuWidth - Images.boxTitleBORDERWIDTH * 2 - CFG.PADDING * 2, CFG.TEXT_HEIGHT + CFG.PADDING * 4, iconWidth));
/*     */       
/* 554 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + CFG.PADDING;
/*     */     }
/* 556 */     else if (!Game.getProvince(iProvinceID).getWonderBuilt()) {
/* 557 */       menuElements.add(new ButtonGame(Game.lang.get("ConstructAWonder"), CFG.FONT_REGULAR, -1, paddingLeft, buttonY, menuWidth - paddingLeft * 2, (Game.getProvince(iProvinceID).getCivID() == Game.player.iCivID))
/*     */           {
/*     */             public void actionElement() {
/* 560 */               if (Game.getProvince(InGame_Wonder.iProvinceID).getCivID() == Game.player.iCivID && 
/* 561 */                 (Game.getProvince(InGame_Wonder.iProvinceID)).wonderID >= 0) {
/* 562 */                 if (Game.getProvince(InGame_Wonder.iProvinceID).buildWonder()) {
/* 563 */                   Game.hoverManager.resetHoverActive_Menu_Force();
/* 564 */                   Game.menuManager.rebuildInGame_Wonder();
/* 565 */                   InGame_Wonder.lTime = 0L;
/*     */                   
/* 567 */                   Game.player.currSituation.updateCurrentSituation();
/*     */                 } else {
/*     */                   
/* 570 */                   Game.menuManager.addToastInsufficient(Game.lang.get("InsufficientGold") + ": ", CFG.getPrecision2(WondersManager.getWonderConstructionCost(InGame_Wonder.iProvinceID, (Game.getProvince(InGame_Wonder.iProvinceID)).wonderID), 100), Images.gold);
/*     */                 } 
/*     */               }
/*     */             }
/*     */ 
/*     */ 
/*     */             
/*     */             public void buildElementHover() {
/* 578 */               if (Game.getProvince(InGame_Wonder.iProvinceID).getCivID() == Game.player.iCivID) {
/* 579 */                 List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 580 */                 List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */                 
/* 582 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("ConstructAWonder") + ": ", CFG.FONT_BOLD));
/* 583 */                 nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear(((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(InGame_Wonder.iProvinceID)).wonderID)).Name, CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 584 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 585 */                 nData.clear();
/*     */                 
/* 587 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 588 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + CFG.getPrecision2(WondersManager.getWonderConstructionCost(InGame_Wonder.iProvinceID, (Game.getProvince(InGame_Wonder.iProvinceID)).wonderID), 10), CFG.FONT_BOLD_SMALL, ((Game.getCiv(Game.player.iCivID)).fGold >= ((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(InGame_Wonder.iProvinceID)).wonderID)).CostGold) ? Colors.HOVER_GOLD : Colors.HOVER_NEGATIVE));
/* 589 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 590 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 591 */                 nData.clear();
/*     */                 
/* 593 */                 nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("ConstructionTime") + ": ", CFG.FONT_REGULAR_SMALL));
/* 594 */                 nData.add(new MenuElement_HoverElement_Type_Text("" + Game.lang.get("DaysX", ((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(InGame_Wonder.iProvinceID)).wonderID)).ConstructionTime), CFG.FONT_BOLD_SMALL, Colors.HOVER_RIGHT));
/* 595 */                 nData.add(new MenuElement_HoverElement_Type_Image(Images.buildTime, CFG.PADDING, 0));
/* 596 */                 nElements.add(new MenuElement_HoverElement(nData));
/* 597 */                 nData.clear();
/*     */                 
/* 599 */                 this.menuElementHover = new MenuElement_Hover(nElements);
/*     */               } else {
/*     */                 
/* 602 */                 this.menuElementHover = null;
/*     */               } 
/*     */             }
/*     */           });
/* 606 */       buttonY += ((MenuElement)menuElements.get(menuElements.size() - 1)).getHeight() + buttonYPadding;
/*     */     } 
/*     */ 
/*     */     
/* 610 */     buttonY = 0;
/*     */     
/* 612 */     for (int i = 0, iSize = menuElements.size(); i < iSize; i++) {
/* 613 */       if (buttonY < ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2) {
/* 614 */         buttonY = ((MenuElement)menuElements.get(i)).getPosY() + ((MenuElement)menuElements.get(i)).getHeight() + CFG.PADDING * 2;
/*     */       }
/*     */     } 
/*     */     
/* 618 */     int menuHeight = Math.min(buttonY, CFG.GAME_HEIGHT - menuY - CFG.PADDING * 3);
/*     */     
/* 620 */     menuElements.add(new Empty(0, 0, menuWidth, Math.max(buttonY, menuHeight)));
/*     */ 
/*     */     
/* 623 */     if (Game.getProvince(iProvinceID).getWonderBuilt()) {
/* 624 */       initMenu((MenuTitle)new MenuTitleIMG_FlagCenter("", Game.lang.get("WonderConstructed"), false, false, Images.title1Red)
/*     */           {
/*     */             public int getFlagCivID() {
/* 627 */               return Game.getProvince(InGame_Wonder.iProvinceID).getCivID();
/*     */             }
/*     */ 
/*     */             
/*     */             public long getTime() {
/* 632 */               return InGame_Wonder.lTime;
/*     */             }
/*     */           }menuX, menuY, menuWidth, menuHeight, menuElements, visible, true);
/*     */     } else {
/*     */       
/* 637 */       initMenu((MenuTitle)new MenuTitleIMG("", false, false, Images.title1Red)
/*     */           {
/*     */             public long getTime() {
/* 640 */               return InGame_Wonder.lTime;
/*     */             }
/*     */           }menuX, menuY, menuWidth, menuHeight, menuElements, visible, true);
/*     */     } 
/*     */ 
/*     */     
/* 646 */     if (visible) {
/* 647 */       lTime = CFG.currentTimeMillis;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/* 653 */     if (lTime + 60L >= CFG.currentTimeMillis) {
/* 654 */       iTranslateX = iTranslateX - CFG.BUTTON_WIDTH + (int)((CFG.BUTTON_WIDTH * 4 / 5) * (float)(CFG.currentTimeMillis - lTime) / 60.0F);
/*     */     }
/*     */     
/* 657 */     Renderer.drawBoxCorner(oSB, getPosX() + iTranslateX, getPosY() - getTitle().getHeight() + iTranslateY, getWidth(), getHeight() + getTitle().getHeight() + CFG.PADDING);
/* 658 */     Renderer.drawMenusBox(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight() + CFG.PADDING, false);
/*     */     
/* 660 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/* 662 */     if (rebuildMenu) {
/* 663 */       rebuildMenu = false;
/*     */       
/* 665 */       Game.menuManager.rebuildInGame_Wonder();
/* 666 */       lTime = 0L;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLanguage() {
/* 672 */     super.updateLanguage();
/*     */     
/* 674 */     getTitle().setText(((Game.getProvince(iProvinceID)).wonderID >= 0) ? ((WondersManager.Wonders)WondersManager.wonders.get((Game.getProvince(iProvinceID)).wonderID)).Name : Game.lang.get("Wonder"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVisible(boolean visible) {
/* 679 */     super.setVisible(visible);
/* 680 */     lTime = CFG.currentTimeMillis;
/*     */     
/*     */     try {
/* 683 */       if (!visible && 
/* 684 */         wonderIMG != null) {
/* 685 */         wonderIMG.dispose();
/* 686 */         wonderIMG = null;
/*     */       }
/*     */     
/* 689 */     } catch (Exception exception) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionCloseMenu() {
/* 696 */     super.actionCloseMenu();
/*     */     
/* 698 */     if (Game.mapModes.iActiveMapModeID == Game.mapModes.MODE_WONDERS)
/* 699 */       Game.mapModes.setActiveViewID(Game.mapModes.MODE_DEFAULT); 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusInGame\InGame_Wonder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */