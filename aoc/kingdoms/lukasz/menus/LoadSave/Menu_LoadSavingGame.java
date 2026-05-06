/*     */ package aoc.kingdoms.lukasz.menus.LoadSave;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.jakowski.SaveLoad.SaveGameManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menus.InitGame;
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
/*     */ public class Menu_LoadSavingGame
/*     */   extends Menu
/*     */ {
/*  26 */   public int iStepID = 0;
/*  27 */   public int iNumOfSteps = 200;
/*     */   
/*  29 */   public static int SAVE_FILE_ID = 0;
/*     */   
/*  31 */   public static View goToMenu = View.IN_GAME;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String loadingName;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Menu_LoadSavingGame() {
/*  43 */     this.loadingName = "";
/*     */     this.iStepID = 0;
/*     */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */     setLoadText(Game.lang.get("Saving") + " #1");
/*     */   } public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  49 */     loadAction();
/*  50 */     if (InitGame.background != null) {
/*  51 */       oSB.setColor(new Color(0.047058824F, 0.047058824F, 0.047058824F, 1.0F));
/*  52 */       Images.pix.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */       
/*  54 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, this.iStepID / this.iNumOfSteps * 0.25F));
/*  55 */       InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */ 
/*     */       
/*  58 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.95F + this.iStepID / this.iNumOfSteps * 0.05F));
/*     */       
/*  60 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/*  62 */       InitGame.background.getTexture().bind(1);
/*  63 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  65 */       Images.gradientXY.draw(oSB, getPosX() + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, getPosY() + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */       
/*  67 */       oSB.flush();
/*  68 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/*  70 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  73 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
/*  74 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3);
/*  75 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, CFG.GAME_HEIGHT - CFG.PADDING * 3 + iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3, false, true);
/*  76 */     oSB.setColor(Color.WHITE);
/*     */     
/*  78 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/*  80 */     Renderer.drawLoading(oSB, iTranslateX, iTranslateY, 0.12F + 0.88F * this.iStepID / this.iNumOfSteps);
/*     */     
/*  82 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.loadingName, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, new Color(1.0F, 1.0F, 1.0F, 0.15F));
/*     */   }
/*     */   
/*     */   public void setLoadText(String sText) {
/*  86 */     this.loadingName = sText;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void loadAction() {
/*     */     try {
/*  93 */       setLoadText(Game.lang.get("Saving") + " #" + (this.iStepID + 2));
/*     */       
/*  95 */       switch (this.iStepID) {
/*     */         case 0:
/*  97 */           SAVE_FILE_ID = 0;
/*     */           
/*  99 */           SaveGameManager.Save_1();
/*     */           break;
/*     */         
/*     */         case 2:
/* 103 */           SaveGameManager.Save_Provinces_Data();
/*     */           break;
/*     */         
/*     */         case 5:
/* 107 */           SaveGameManager.Save_Provinces_Data2();
/*     */           break;
/*     */         
/*     */         case 9:
/* 111 */           SaveGameManager.Save_Provinces_Data3();
/*     */           break;
/*     */         
/*     */         case 12:
/* 115 */           SaveGameManager.Save_Provinces_Data4();
/*     */           break;
/*     */         
/*     */         case 16:
/* 119 */           SaveGameManager.Save_Provinces_Data5();
/*     */           break;
/*     */         
/*     */         case 20:
/* 123 */           SaveGameManager.Save_Provinces_Data6();
/*     */           break;
/*     */         
/*     */         case 24:
/* 127 */           SaveGameManager.Save_Provinces_Data7();
/*     */           break;
/*     */         
/*     */         case 28:
/* 131 */           SaveGameManager.Save_Provinces_Data8();
/*     */           break;
/*     */         
/*     */         case 32:
/* 135 */           SaveGameManager.Save_Provinces_Data9();
/*     */           break;
/*     */         
/*     */         case 35:
/* 139 */           SaveGameManager.Save_Provinces_Data_Population();
/*     */           break;
/*     */         
/*     */         case 40:
/* 143 */           SaveGameManager.Save_Provinces_Data_ConstructionBuilding();
/*     */           break;
/*     */         
/*     */         case 42:
/* 147 */           SAVE_FILE_ID = 0;
/*     */           break;
/*     */         
/*     */         case 43:
/* 151 */           if (SAVE_FILE_ID * GameValues.value.SAVE_PROVINCES_BUILDINGS_PER_FILE < Game.getProvincesSize()) {
/* 152 */             SaveGameManager.Save_Provinces_Data_Buildings(SAVE_FILE_ID++);
/*     */             return;
/*     */           } 
/*     */           break;
/*     */         
/*     */         case 44:
/* 158 */           SAVE_FILE_ID = 0;
/*     */           break;
/*     */         
/*     */         case 46:
/* 162 */           SaveGameManager.saveGuarantee();
/*     */           break;
/*     */         
/*     */         case 48:
/* 166 */           SaveGameManager.saveAlliances();
/*     */           break;
/*     */         
/*     */         case 50:
/* 170 */           SaveGameManager.saveRivals();
/*     */           break;
/*     */         
/*     */         case 53:
/* 174 */           SaveGameManager.saveRelationsImprove();
/*     */           break;
/*     */         
/*     */         case 55:
/* 178 */           SaveGameManager.saveRelationsDamage();
/*     */           break;
/*     */         
/*     */         case 57:
/* 182 */           SaveGameManager.saveDefensive();
/*     */           break;
/*     */         
/*     */         case 59:
/* 186 */           SaveGameManager.saveMilitaryAccess();
/*     */           break;
/*     */         
/*     */         case 61:
/* 190 */           SaveGameManager.saveNonAggression();
/*     */           break;
/*     */         
/*     */         case 63:
/* 194 */           SaveGameManager.saveTruces();
/*     */           break;
/*     */         
/*     */         case 65:
/* 198 */           SaveGameManager.saveRelations();
/*     */           break;
/*     */         
/*     */         case 69:
/* 202 */           SaveGameManager.saveRelations2();
/*     */           break;
/*     */         
/*     */         case 73:
/* 206 */           SaveGameManager.saveWars();
/*     */           break;
/*     */         
/*     */         case 76:
/* 210 */           SaveGameManager.Save_Provinces_Data_InvestDaysLeft();
/*     */           break;
/*     */         
/*     */         case 79:
/* 214 */           SaveGameManager.Save_Provinces_Data_InvestTax();
/*     */           break;
/*     */         
/*     */         case 82:
/* 218 */           SaveGameManager.Save_Provinces_Data_InvestManpower();
/*     */           break;
/*     */         
/*     */         case 85:
/* 222 */           SaveGameManager.Save_Provinces_Data_InvestGrowthRate();
/*     */           break;
/*     */         
/*     */         case 88:
/* 226 */           SaveGameManager.Save_Provinces_Data_Infrastructure();
/*     */           break;
/*     */         
/*     */         case 91:
/* 230 */           SaveGameManager.Save_Provinces_Data_CoreConstruction();
/*     */           break;
/*     */         
/*     */         case 93:
/* 234 */           SaveGameManager.Save_Provinces_Data_ReligionConversion();
/*     */           break;
/*     */         
/*     */         case 95:
/* 238 */           SaveGameManager.Save_Provinces_Data_WondersConstruction();
/*     */           break;
/*     */         
/*     */         case 97:
/* 242 */           SaveGameManager.Save_Civ_Data_UnlockedTechnologies();
/*     */           break;
/*     */         
/*     */         case 101:
/* 246 */           SaveGameManager.Save_Civ_Data_NukeProduction();
/*     */           break;
/*     */         
/*     */         case 103:
/* 250 */           SaveGameManager.Save_Civ_Data_ResearchProgress();
/*     */           break;
/*     */         
/*     */         case 106:
/* 254 */           SaveGameManager.Save_Civ_Data_UnlockedAdvantages();
/*     */           break;
/*     */         
/*     */         case 109:
/* 258 */           SaveGameManager.Save_Civ_Data_Laws();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 111:
/* 263 */           SaveGameManager.Save_Civ_Data_RecruitingArmy();
/*     */           break;
/*     */         
/*     */         case 112:
/* 267 */           SaveGameManager.Save_Civ_Data_RecruitArmyCreate();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 115:
/* 272 */           if (SAVE_FILE_ID * GameValues.value.SAVE_PROVINCES_ARMIES_PER_FILE < Game.getProvincesSize()) {
/* 273 */             SaveGameManager.Save_Provinces_Data_Armies_MoreFiles(SAVE_FILE_ID++);
/*     */             return;
/*     */           } 
/*     */           break;
/*     */ 
/*     */         
/*     */         case 121:
/* 280 */           SaveGameManager.Save_Map_Data_Plagues();
/*     */           break;
/*     */         
/*     */         case 123:
/* 284 */           SaveGameManager.Save_Provinces_Data10();
/*     */           break;
/*     */         
/*     */         case 125:
/* 288 */           SaveGameManager.Save_Provinces_Data_Plagues();
/*     */           break;
/*     */         
/*     */         case 127:
/* 292 */           SaveGameManager.Save_Civs_Data_Rulers();
/*     */           break;
/*     */         
/*     */         case 129:
/* 296 */           SaveGameManager.Save_Civs_Data_RulersBonuses();
/*     */           break;
/*     */         
/*     */         case 132:
/* 300 */           SaveGameManager.Save_Civs_Data_AdvisorsAdm();
/*     */           break;
/*     */         
/*     */         case 134:
/* 304 */           SaveGameManager.Save_Civs_Data_AdvisorsAdmBonuses();
/*     */           break;
/*     */         
/*     */         case 136:
/* 308 */           SaveGameManager.Save_Civs_Data_AdvisorsEconomy();
/*     */           break;
/*     */         
/*     */         case 138:
/* 312 */           SaveGameManager.Save_Civs_Data_AdvisorsEconomyBonuses();
/*     */           break;
/*     */         
/*     */         case 141:
/* 316 */           SaveGameManager.Save_Civs_Data_AdvisorsInnovation();
/*     */           break;
/*     */         
/*     */         case 143:
/* 320 */           SaveGameManager.Save_Civs_Data_AdvisorsInnovationBonuses();
/*     */           break;
/*     */         
/*     */         case 145:
/* 324 */           SaveGameManager.Save_Civs_Data_AdvisorsMilitary();
/*     */           break;
/*     */         
/*     */         case 147:
/* 328 */           SaveGameManager.Save_Civs_Data_AdvisorsMilitaryBonuses();
/*     */           break;
/*     */         
/*     */         case 149:
/* 332 */           SaveGameManager.Save_Civs_Data_GeneralsNotAssigned();
/*     */           break;
/*     */         
/*     */         case 152:
/* 336 */           SaveGameManager.Save_Civs_Data_TemporaryBonuses();
/*     */           break;
/*     */         
/*     */         case 155:
/* 340 */           SaveGameManager.Save_Civs_Data_EventsVariables();
/*     */           break;
/*     */         
/*     */         case 158:
/* 344 */           SaveGameManager.Save_Civs_Data_EventsVariables2();
/*     */           break;
/*     */         
/*     */         case 160:
/* 348 */           SaveGameManager.Save_Civs_Data_GoldenAges();
/*     */           break;
/*     */         
/*     */         case 162:
/* 352 */           SaveGameManager.Save_Civs_Data_Loans();
/*     */           break;
/*     */         
/*     */         case 164:
/* 356 */           SaveGameManager.Save_Civs_Data_Legacies();
/*     */           break;
/*     */         
/*     */         case 165:
/* 360 */           SaveGameManager.Save_Civs_Data_MoveUnits();
/*     */           break;
/*     */         
/*     */         case 168:
/* 364 */           SaveGameManager.Save_Civs_Data_EventsData();
/*     */           break;
/*     */         
/*     */         case 170:
/* 368 */           SaveGameManager.Save_Civs_Data_EventsData2();
/*     */           break;
/*     */         
/*     */         case 172:
/* 372 */           SaveGameManager.Save_Civs_Data_EventsData3();
/*     */           break;
/*     */         
/*     */         case 175:
/* 376 */           SaveGameManager.Save_Civs_Data();
/*     */           break;
/*     */         
/*     */         case 178:
/* 380 */           SaveGameManager.Save_Civs_Data2();
/*     */           break;
/*     */         
/*     */         case 181:
/* 384 */           SaveGameManager.Save_Civs_Data3();
/*     */           break;
/*     */         
/*     */         case 183:
/* 388 */           SaveGameManager.Save_Civs_Data4();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 186:
/* 393 */           SaveGameManager.Save_Player_Data();
/*     */           break;
/*     */         
/*     */         case 188:
/* 397 */           SaveGameManager.Save_Player_Stats();
/*     */           break;
/*     */         
/*     */         case 191:
/* 401 */           SaveGameManager.Save_Player_Stats2();
/*     */           break;
/*     */         
/*     */         case 193:
/* 405 */           SaveGameManager.Save_Player_Stats3();
/*     */           break;
/*     */         
/*     */         case 195:
/* 409 */           SaveGameManager.Save_Map_AlliancesSpecial();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 198:
/* 414 */           SaveGameManager.Save_Map_Data_Battles();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 202:
/* 419 */           SaveGameManager.Save_Rebels_Data_MoveUnits();
/*     */           break;
/*     */         
/*     */         case 205:
/* 423 */           SaveGameManager.Save_Rebels_Data();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 208:
/* 428 */           SaveGameManager.Save_Civs_Data_AI_Merge();
/*     */           break;
/*     */         
/*     */         case 211:
/* 432 */           SaveGameManager.Save_Civs_Data_AI_CreateNewArmy();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 213:
/* 437 */           SaveGameManager.Save_Civs_Data_AI_Diplomacy();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 215:
/* 442 */           SaveGameManager.Save_Civs_Data_AI_Budget();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 218:
/* 447 */           Game.stats.saveStats();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 221:
/* 452 */           SaveGameManager.Save_Provinces_Data_Vassals();
/*     */           break;
/*     */ 
/*     */         
/*     */         case 223:
/* 457 */           if (SteamMultiManager.hasPendingHotJoinSnapshot()) {
/* 458 */             SteamMultiManager.finishPendingHotJoinSnapshot();
/*     */           }
/* 460 */           Game.menuManager.setViewIDWithoutAnimation(goToMenu);
/*     */           break;
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 466 */     } catch (Exception ex) {
/* 467 */       CFG.LOG(Game.lang.get("Saving") + ": " + this.iStepID);
/* 468 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 471 */     this.iStepID++;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\LoadSave\Menu_LoadSavingGame.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */
