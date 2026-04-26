/*     */ package aoc.kingdoms.lukasz.menus.LoadSave;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.events.EventsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.map.MapScale;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.Status;
/*     */ import aoc.kingdoms.lukasz.menus.InitGame;
/*     */ import aoc.kingdoms.lukasz.menus.NewGame.NewGame;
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
/*     */ 
/*     */ public class Menu_LoadScenario
/*     */   extends Menu
/*     */ {
/*  29 */   public int iStepID = 0;
/*  30 */   public int iNumOfSteps = 61;
/*     */   
/*  32 */   public static View goToMenu = View.NEW_GAME;
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean editorMode = false;
/*     */ 
/*     */ 
/*     */   
/*     */   public String loadingName;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Menu_LoadScenario() {
/*  46 */     this.loadingName = "";
/*     */     this.iStepID = 0;
/*     */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.GAME_HEIGHT, menuElements, true);
/*     */     setLoadText("Loading Scenario #1");
/*     */   } public void draw(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean menuIsActive, Status titleStatus) {
/*  52 */     loadScenario();
/*  53 */     if (InitGame.background != null) {
/*  54 */       oSB.setColor(new Color(0.047058824F, 0.047058824F, 0.047058824F, 1.0F));
/*  55 */       Images.pix.draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.GAME_HEIGHT);
/*     */       
/*  57 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, this.iStepID / this.iNumOfSteps * 0.25F));
/*  58 */       InitGame.background.draw(oSB, iTranslateX + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2, iTranslateY + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */ 
/*     */       
/*  61 */       oSB.setColor(new Color(1.0F, 1.0F, 1.0F, 0.95F + this.iStepID / this.iNumOfSteps * 0.05F));
/*     */       
/*  63 */       oSB.setShader(Renderer.shaderAlpha);
/*     */       
/*  65 */       InitGame.background.getTexture().bind(1);
/*  66 */       Gdx.gl.glActiveTexture(33984);
/*     */       
/*  68 */       Images.gradientXY.draw(oSB, getPosX() + (CFG.GAME_WIDTH - InitGame.backgroundWidth) / 2 + iTranslateX, getPosY() + (CFG.GAME_HEIGHT - InitGame.backgroundHeight) / 2 + iTranslateY, InitGame.backgroundWidth, InitGame.backgroundHeight);
/*     */       
/*  70 */       oSB.flush();
/*  71 */       oSB.setShader(Renderer.shaderDefault);
/*     */       
/*  73 */       oSB.setColor(Color.WHITE);
/*     */     } 
/*     */     
/*  76 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
/*  77 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3);
/*  78 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, iTranslateX, CFG.GAME_HEIGHT - CFG.PADDING * 3 + iTranslateY, CFG.GAME_WIDTH, CFG.PADDING * 3, false, true);
/*  79 */     oSB.setColor(Color.WHITE);
/*     */     
/*  81 */     super.draw(oSB, iTranslateX, iTranslateY, menuIsActive, titleStatus);
/*     */     
/*  83 */     Renderer.drawLoading(oSB, iTranslateX, iTranslateY, 0.12F + 0.88F * this.iStepID / this.iNumOfSteps);
/*     */     
/*  85 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.loadingName, iTranslateX + CFG.PADDING * 4, iTranslateY + CFG.PADDING * 4, new Color(1.0F, 1.0F, 1.0F, 0.15F));
/*     */   }
/*     */   
/*     */   public void setLoadText(String sText) {
/*  89 */     this.loadingName = sText;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final void loadScenario() {
/*     */     try {
/*  96 */       if (this.iStepID == 0) {
/*  97 */         Game.mapScenarios.clearData();
/*     */         
/*  99 */         Game.mapScenarios.loadScenario_1();
/*     */         
/* 101 */         setLoadText("Loading Scenario #2 Wasteland");
/*     */       }
/* 103 */       else if (this.iStepID == 1) {
/* 104 */         Game.mapScenarios.loadScenario_2();
/*     */         
/* 106 */         setLoadText("Loading Scenario #3 Civilizations");
/*     */       }
/* 108 */       else if (this.iStepID == 2) {
/* 109 */         Game.mapScenarios.loadScenario_3(editorMode);
/*     */         
/* 111 */         setLoadText("Loading Scenario #3A Civilizations Names");
/*     */       }
/* 113 */       else if (this.iStepID == 3) {
/* 114 */         Game.mapScenarios.loadScenario_3_A();
/*     */         
/* 116 */         setLoadText("Loading Scenario #3B Flags");
/*     */       }
/* 118 */       else if (this.iStepID == 4) {
/* 119 */         Game.mapScenarios.loadScenario_3_B();
/*     */         
/* 121 */         setLoadText("Loading Scenario #3C Civilization's Provinces");
/*     */       }
/* 123 */       else if (this.iStepID == 5) {
/* 124 */         Game.mapScenarios.loadScenario_3_C();
/*     */         
/* 126 */         setLoadText("Loading Scenario #4");
/*     */       }
/* 128 */       else if (this.iStepID == 6) {
/* 129 */         Game.mapScenarios.loadScenario_4();
/*     */         
/* 131 */         setLoadText("Loading Scenario #5");
/*     */       }
/* 133 */       else if (this.iStepID == 7) {
/* 134 */         Game.mapScenarios.loadScenario_5();
/*     */         
/* 136 */         setLoadText("Loading Scenario #6");
/*     */       }
/* 138 */       else if (this.iStepID == 8) {
/* 139 */         Game.mapScenarios.loadScenario_6();
/*     */         
/* 141 */         setLoadText("Loading Scenario #7");
/*     */       }
/* 143 */       else if (this.iStepID == 9) {
/* 144 */         Game.mapScenarios.loadScenario_7();
/*     */         
/* 146 */         setLoadText("Loading Scenario #8");
/*     */       }
/* 148 */       else if (this.iStepID == 10) {
/* 149 */         Game.mapScenarios.loadScenario_8();
/*     */         
/* 151 */         setLoadText("Loading Scenario #9");
/*     */       }
/* 153 */       else if (this.iStepID == 11) {
/* 154 */         Game.mapScenarios.loadScenario_9();
/*     */         
/* 156 */         setLoadText("Loading Scenario #10");
/*     */       }
/* 158 */       else if (this.iStepID == 12) {
/* 159 */         Game.mapScenarios.loadScenario_10();
/*     */         
/* 161 */         setLoadText("Loading Scenario #11");
/*     */       }
/* 163 */       else if (this.iStepID == 13) {
/* 164 */         Game.mapScenarios.loadScenario_11();
/*     */         
/* 166 */         setLoadText("Loading Scenario #12");
/*     */       }
/* 168 */       else if (this.iStepID == 14) {
/* 169 */         Game.mapScenarios.loadScenario_12();
/*     */         
/* 171 */         setLoadText("Loading Scenario #13");
/*     */       }
/* 173 */       else if (this.iStepID == 15) {
/* 174 */         Game.mapScenarios.loadScenario_13();
/*     */         
/* 176 */         setLoadText("Loading Scenario #14");
/*     */       }
/* 178 */       else if (this.iStepID == 16) {
/* 179 */         Game.mapScenarios.loadScenario_14();
/*     */         
/* 181 */         setLoadText("Loading Scenario #15");
/*     */       }
/* 183 */       else if (this.iStepID == 17) {
/* 184 */         Game.mapScenarios.loadScenario_15();
/*     */         
/* 186 */         setLoadText("Loading Scenario #16");
/*     */       }
/* 188 */       else if (this.iStepID == 18) {
/* 189 */         Game.mapScenarios.loadScenario_16();
/*     */         
/* 191 */         setLoadText("Loading Scenario #17");
/*     */       }
/* 193 */       else if (this.iStepID == 19) {
/* 194 */         Game.mapScenarios.loadScenario_17();
/*     */         
/* 196 */         setLoadText("Loading Scenario #18");
/*     */       }
/* 198 */       else if (this.iStepID == 20) {
/* 199 */         Game.mapScenarios.loadScenario_18();
/*     */         
/* 201 */         setLoadText("Loading Scenario #19");
/*     */       }
/* 203 */       else if (this.iStepID == 21) {
/* 204 */         Game.mapScenarios.loadScenario_19();
/*     */         
/* 206 */         setLoadText("Loading Scenario #20");
/*     */       }
/* 208 */       else if (this.iStepID == 22) {
/* 209 */         Game.mapScenarios.loadScenario_20();
/*     */         
/* 211 */         setLoadText("Loading Scenario #21");
/*     */       }
/* 213 */       else if (this.iStepID == 23) {
/* 214 */         Game.mapScenarios.loadScenario_21();
/*     */         
/* 216 */         setLoadText("Loading Scenario #22");
/*     */       }
/* 218 */       else if (this.iStepID == 24) {
/* 219 */         Game.mapScenarios.loadScenario_22();
/*     */         
/* 221 */         setLoadText("Loading Scenario #23");
/*     */       }
/* 223 */       else if (this.iStepID == 25) {
/* 224 */         Game.mapScenarios.loadScenario_23();
/*     */         
/* 226 */         setLoadText("Loading Scenario #24");
/*     */       }
/* 228 */       else if (this.iStepID == 26) {
/* 229 */         Game.mapScenarios.loadScenario_24();
/*     */         
/* 231 */         setLoadText("Loading Scenario #25");
/*     */       }
/* 233 */       else if (this.iStepID == 27) {
/* 234 */         Game.mapScenarios.loadScenario_25(editorMode);
/*     */         
/* 236 */         setLoadText("Loading Scenario #26");
/*     */       }
/* 238 */       else if (this.iStepID == 28) {
/* 239 */         Game.mapScenarios.loadScenario_26();
/*     */         
/* 241 */         setLoadText("Loading Scenario #27");
/*     */       }
/* 243 */       else if (this.iStepID == 29) {
/* 244 */         Game.mapScenarios.loadScenario_27();
/*     */         
/* 246 */         setLoadText("Loading Scenario #28");
/*     */       }
/* 248 */       else if (this.iStepID == 30) {
/* 249 */         Game.mapScenarios.loadScenario_28();
/*     */         
/* 251 */         setLoadText("Loading Scenario #29");
/*     */       }
/* 253 */       else if (this.iStepID == 31) {
/* 254 */         Game.mapScenarios.loadScenario_29();
/*     */         
/* 256 */         setLoadText("Loading Scenario #30");
/*     */       }
/* 258 */       else if (this.iStepID == 32) {
/* 259 */         Game.mapScenarios.loadScenario_30();
/*     */         
/* 261 */         setLoadText("Loading Scenario #31");
/*     */       }
/* 263 */       else if (this.iStepID == 33) {
/* 264 */         Game.mapScenarios.loadScenario_31();
/*     */         
/* 266 */         setLoadText("Loading Scenario #32");
/*     */       }
/* 268 */       else if (this.iStepID == 34) {
/* 269 */         Game.mapScenarios.loadScenario_32();
/*     */         
/* 271 */         setLoadText("Loading Scenario #33");
/*     */       }
/* 273 */       else if (this.iStepID == 35) {
/* 274 */         Game.mapScenarios.loadScenario_33();
/*     */         
/* 276 */         setLoadText("Loading Scenario #34");
/*     */       }
/* 278 */       else if (this.iStepID == 36) {
/* 279 */         Game.mapScenarios.loadScenario_34();
/*     */         
/* 281 */         setLoadText("Loading Scenario #35");
/*     */       }
/* 283 */       else if (this.iStepID == 37) {
/* 284 */         Game.mapScenarios.loadScenario_35();
/*     */         
/* 286 */         setLoadText("Loading Scenario #36");
/*     */       }
/* 288 */       else if (this.iStepID == 38) {
/* 289 */         Game.mapScenarios.loadScenario_36(editorMode);
/*     */         
/* 291 */         setLoadText("Loading Scenario #37");
/*     */       }
/* 293 */       else if (this.iStepID == 39) {
/* 294 */         Game.mapScenarios.loadScenario_37();
/*     */         
/* 296 */         setLoadText("Loading Scenario #38");
/*     */       }
/* 298 */       else if (this.iStepID == 40) {
/* 299 */         Game.mapScenarios.loadScenario_38(editorMode);
/*     */         
/* 301 */         setLoadText("Loading Scenario #39");
/*     */       }
/* 303 */       else if (this.iStepID == 41) {
/* 304 */         Game.mapScenarios.loadScenario_39(editorMode);
/*     */         
/* 306 */         setLoadText("Loading Scenario #40");
/*     */       }
/* 308 */       else if (this.iStepID == 42) {
/* 309 */         Game.mapScenarios.loadScenario_40(editorMode);
/*     */         
/* 311 */         setLoadText("Loading Scenario #41");
/*     */       }
/* 313 */       else if (this.iStepID == 43) {
/* 314 */         Game.mapScenarios.loadScenario_41(editorMode);
/*     */         
/* 316 */         setLoadText("Loading Scenario #42");
/*     */       }
/* 318 */       else if (this.iStepID == 44) {
/* 319 */         Game.mapScenarios.loadScenario_42();
/*     */         
/* 321 */         setLoadText("Loading Scenario #43");
/*     */       }
/* 323 */       else if (this.iStepID == 45) {
/* 324 */         Game.mapScenarios.loadScenario_43();
/*     */         
/* 326 */         setLoadText("Loading Scenario #44");
/*     */       }
/* 328 */       else if (this.iStepID == 46) {
/* 329 */         Game.mapScenarios.loadScenario_44();
/*     */         
/* 331 */         setLoadText("Loading Scenario #45");
/*     */       }
/* 333 */       else if (this.iStepID == 47) {
/* 334 */         Game.mapScenarios.loadScenario_45();
/*     */         
/* 336 */         setLoadText("Loading Scenario #46");
/*     */       }
/* 338 */       else if (this.iStepID == 48) {
/* 339 */         Game.mapScenarios.loadScenario_46();
/*     */         
/* 341 */         setLoadText("Loading Scenario #47");
/*     */       }
/* 343 */       else if (this.iStepID == 49) {
/* 344 */         Game.mapScenarios.loadScenario_47();
/*     */         
/* 346 */         setLoadText("Loading Scenario #48");
/*     */       }
/* 348 */       else if (this.iStepID == 50) {
/* 349 */         Game.mapScenarios.loadScenario_48();
/*     */         
/* 351 */         setLoadText("Loading Scenario #49");
/*     */       }
/* 353 */       else if (this.iStepID == 51) {
/* 354 */         Game.mapScenarios.loadScenario_49(editorMode);
/*     */         
/* 356 */         setLoadText("Loading Scenario #50");
/*     */       }
/* 358 */       else if (this.iStepID == 52) {
/* 359 */         Game.mapScenarios.loadScenario_50(editorMode);
/*     */         
/* 361 */         setLoadText("Loading Scenario #51");
/*     */       }
/* 363 */       else if (this.iStepID == 53) {
/* 364 */         Game.mapScenarios.loadScenario_51(editorMode);
/*     */         
/* 366 */         setLoadText("Loading Scenario #52");
/*     */       }
/* 368 */       else if (this.iStepID == 54) {
/* 369 */         Game.mapScenarios.loadScenario_52();
/*     */         
/* 371 */         setLoadText("Loading Scenario #53");
/*     */       }
/* 373 */       else if (this.iStepID == 55) {
/* 374 */         Game.mapScenarios.loadScenario_53();
/*     */         
/* 376 */         setLoadText("Loading Scenario #54");
/*     */       }
/* 378 */       else if (this.iStepID == 56) {
/* 379 */         Game.mapScenarios.loadScenario_54();
/*     */         
/* 381 */         setLoadText("Loading Scenario #55");
/*     */       
/*     */       }
/* 384 */       else if (this.iStepID == 57) {
/* 385 */         Game.mapScenarios.loadScenario_55();
/*     */         
/* 387 */         setLoadText("Loading Scenario #56");
/*     */       }
/* 389 */       else if (this.iStepID == 58) {
/* 390 */         Game.mapScenarios.loadScenario_56();
/*     */         
/* 392 */         setLoadText("Loading Scenario #57");
/*     */       }
/* 394 */       else if (this.iStepID == 59) {
/* 395 */         Game.mapScenarios.loadScenario_57();
/*     */         
/* 397 */         setLoadText("Loading Scenario #58");
/*     */       }
/* 399 */       else if (this.iStepID == 60) {
/* 400 */         Game.mapScenarios.loadScenario_58();
/*     */         
/* 402 */         setLoadText("Loading Scenario #59");
/*     */       }
/* 404 */       else if (this.iStepID == 61) {
/* 405 */         EventsManager.loadScenarioEventsTag = Game.mapScenarios.lScenarios_TagsList.get(Game.scenarioID);
/* 406 */         Game.mapScenarios.loadScenario_59();
/*     */         
/* 408 */         setLoadText("Loading Scenario #60");
/*     */       }
/* 410 */       else if (this.iStepID == 62) {
/* 411 */         Game.mapScenarios.loadScenario_60();
/*     */         
/* 413 */         setLoadText("Loading Scenario #61");
/*     */       }
/* 415 */       else if (this.iStepID == 63) {
/* 416 */         Game.mapScenarios.loadScenario_61();
/*     */         
/* 418 */         setLoadText("Loading Scenario #62");
/*     */       }
/* 420 */       else if (this.iStepID == 64) {
/* 421 */         Game.mapScenarios.loadScenario_62(editorMode);
/*     */         
/* 423 */         setLoadText("Loading Scenario #63");
/*     */       }
/* 425 */       else if (this.iStepID == 65) {
/* 426 */         Game.mapScenarios.loadScenario_63();
/*     */         
/* 428 */         setLoadText("Loading Scenario #64");
/*     */       }
/* 430 */       else if (this.iStepID == 66) {
/* 431 */         Game.mapScenarios.loadScenario_64();
/*     */         
/* 433 */         setLoadText("Loading Scenario #65");
/*     */       }
/* 435 */       else if (this.iStepID == 67) {
/* 436 */         Game.mapScale.definedScale = MapScale.defScales.definedScale_Default;
/* 437 */         Game.mapScale.setCurrentScale(1.0F);
/* 438 */         NewGame.setRandomCiv();
/*     */         
/* 440 */         Game.mapBG.requestToDisposeMinimap = true;
/*     */         
/* 442 */         Game.menuManager.setViewIDWithoutAnimation(goToMenu);
/*     */       } 
/* 444 */     } catch (Exception ex) {
/* 445 */       CFG.LOG("loadScenario: " + this.iStepID);
/* 446 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 449 */     this.iStepID++;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menus\LoadSave\Menu_LoadScenario.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */