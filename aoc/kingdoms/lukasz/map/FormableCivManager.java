/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FBO.FBOProvincesBG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.Civilization.M_FormCiv;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.Multi.SteamMultiManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Image;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_TextTitle_BG_Clear;
/*     */ import aoc.kingdoms.lukasz.menusInGame.Court.InGame_Court_Government;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import com.codedisaster.steamworks.SteamUGC;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class FormableCivManager
/*     */ {
/*  30 */   public static FormableCiv activeFormableCiv = new FormableCiv();
/*     */ 
/*     */   
/*     */   public static class ConfigJson
/*     */   {
/*     */     public String Age_of_History;
/*     */     public ArrayList Data;
/*     */   }
/*     */   
/*     */   public static class FormableCiv
/*     */   {
/*  41 */     public String FormableCivTag = null;
/*  42 */     public List<String> ClaimantsTag = new ArrayList<>();
/*     */     
/*  44 */     public List<Integer> Provinces = new ArrayList<>();
/*     */     
/*  46 */     public int CapitalProvinceID = -1;
/*     */ 
/*     */ 
/*     */     
/*     */     public final void addProvince(int param1Int) {
/*  51 */       if (param1Int < 0) {
/*     */         return;
/*     */       }
/*     */       
/*  55 */       for (byte b = 0; b < this.Provinces.size(); b++) {
/*  56 */         if (((Integer)this.Provinces.get(b)).intValue() == param1Int) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */       
/*  61 */       this.Provinces.add(Integer.valueOf(param1Int));
/*     */     }
/*     */     
/*     */     public final void removeProvince(int param1Int) {
/*  65 */       if (param1Int < 0) {
/*     */         return;
/*     */       }
/*     */       
/*  69 */       for (byte b = 0; b < this.Provinces.size(); b++) {
/*  70 */         if (((Integer)this.Provinces.get(b)).intValue() == param1Int) {
/*  71 */           this.Provinces.remove(b);
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     public final void addClaimant(String param1String) {
/*  78 */       if (this.FormableCivTag != null && this.FormableCivTag.equals(param1String)) {
/*     */         return;
/*     */       }
/*     */       
/*  82 */       for (byte b = 0; b < this.ClaimantsTag.size(); b++) {
/*  83 */         if (((String)this.ClaimantsTag.get(b)).equals(param1String)) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */       
/*  88 */       this.ClaimantsTag.add(param1String);
/*     */     }
/*     */     
/*     */     public final void removeClaimant(String param1String) {
/*  92 */       for (byte b = 0; b < this.ClaimantsTag.size(); b++) {
/*  93 */         if (((String)this.ClaimantsTag.get(b)).equals(param1String)) {
/*  94 */           this.ClaimantsTag.remove(b);
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     public int getControlledProvinces(int param1Int) {
/* 101 */       byte b = 0;
/*     */       
/* 103 */       for (int i = getProvincesSize() - 1; i >= 0; i--) {
/* 104 */         if (Game.getProvince(((Integer)this.Provinces.get(i)).intValue()).getCivID() == param1Int) {
/* 105 */           b++;
/*     */         }
/*     */       } 
/*     */       
/* 109 */       return b;
/*     */     }
/*     */     
/*     */     public boolean controlsAllProvinces(int param1Int) {
/* 113 */       for (int i = getProvincesSize() - 1; i >= 0; i--) {
/*     */         
/* 115 */         if (Game.getProvince(((Integer)this.Provinces.get(i)).intValue()).getWasteland() < 0 && Game.getProvince(((Integer)this.Provinces.get(i)).intValue()).getCivID() != param1Int && Game.getCiv(Game.getProvince(((Integer)this.Provinces.get(i)).intValue()).getCivID()).getPuppetOfCivID() != param1Int && Game.getProvince(((Integer)this.Provinces.get(i)).intValue()).getCivID() != 0) {
/* 116 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 120 */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public int getClaimantsSize() {
/* 126 */       return this.ClaimantsTag.size();
/*     */     }
/*     */     
/*     */     public int getProvincesSize() {
/* 130 */       return this.Provinces.size();
/*     */     }
/*     */     
/*     */     public int getProvincesSize_WithoutNeutral() {
/* 134 */       byte b = 0;
/*     */       
/* 136 */       for (int i = this.Provinces.size() - 1; i >= 0; i--) {
/* 137 */         if (Game.getProvince(((Integer)this.Provinces.get(i)).intValue()).getCivID() > 0) {
/* 138 */           b++;
/*     */         }
/*     */       } 
/*     */       
/* 142 */       return b;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadActiveFormableCivilization(String paramString) {
/*     */     try {
/* 150 */       FileHandle fileHandle = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/data/" + paramString);
/*     */       
/* 152 */       String str = fileHandle.readString();
/* 153 */       Json json = new Json();
/*     */       
/* 155 */       json.setElementType(ConfigJson.class, "Data", FormableCiv.class);
/* 156 */       activeFormableCiv = (FormableCiv)json.fromJson(FormableCiv.class, str);
/* 157 */     } catch (Exception exception) {
/* 158 */       CFG.LOG(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final FormableCiv getFormableCivilization(String paramString) {
/*     */     try {
/* 164 */       FileHandle fileHandle = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/data/" + paramString + ".txt");
/*     */       
/* 166 */       String str = fileHandle.readString();
/* 167 */       Json json = new Json();
/*     */       
/* 169 */       json.setElementType(ConfigJson.class, "Data", FormableCiv.class);
/* 170 */       return (FormableCiv)json.fromJson(FormableCiv.class, str);
/* 171 */     } catch (Exception exception) {
/* 172 */       CFG.LOG(exception);
/*     */ 
/*     */       
/* 175 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void buildFormableCivilizations() {
/* 181 */     for (byte b = 0; b < Game.getCivsSize(); b++) {
/* 182 */       Game.getCiv(b).clearTagsCanForm();
/*     */     }
/*     */     
/* 185 */     if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/AoH.txt").exists()) {
/* 186 */       FileHandle fileHandle = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/AoH.txt");
/* 187 */       String str = fileHandle.readString();
/* 188 */       String[] arrayOfString = str.split(";"); byte b1;
/*     */       int i;
/* 190 */       for (b1 = 0, i = arrayOfString.length; b1 < i; b1++) {
/*     */         try {
/* 192 */           loadActiveFormableCivilization(arrayOfString[b1]);
/*     */           
/* 194 */           String str1 = Game.ideologiesManager.getRealTag(activeFormableCiv.FormableCivTag); byte b2;
/*     */           int j;
/* 196 */           for (b2 = 0, j = activeFormableCiv.ClaimantsTag.size(); b2 < j; b2++) {
/* 197 */             String str2 = activeFormableCiv.ClaimantsTag.get(b2);
/*     */             
/* 199 */             for (byte b3 = 1; b3 < Game.getCivsSize(); b3++) {
/* 200 */               if (Game.getCiv(b3).getCivTag().equals(str2) || ((Game.getCiv(b3)).realTag.equals(str2) && !(Game.getCiv(b3)).realTag.equals(str1))) {
/* 201 */                 Game.getCiv(b3).addTagsCanForm(activeFormableCiv.FormableCivTag);
/*     */               }
/*     */             } 
/*     */           } 
/* 205 */         } catch (Exception exception) {
/* 206 */           CFG.exceptionStack(exception);
/*     */         } 
/*     */       } 
/*     */       
/* 210 */       for (b1 = 0; b1 < SteamManager.modsFoldersSize; b1++) {
/*     */         FileHandle[] arrayOfFileHandle;
/*     */         
/* 213 */         if (FileManager.IS_MAC) {
/* 214 */           arrayOfFileHandle = Gdx.files.external((String)SteamManager.modsFolders.get(b1) + "map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/").list();
/*     */         } else {
/* 216 */           arrayOfFileHandle = Gdx.files.internal((String)SteamManager.modsFolders.get(b1) + "map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/").list();
/*     */         } 
/*     */         
/* 219 */         for (FileHandle fileHandle1 : arrayOfFileHandle) {
/*     */           try {
/* 221 */             String str1 = fileHandle1.readString();
/* 222 */             Json json = new Json();
/*     */             
/* 224 */             json.setElementType(ConfigJson.class, "Data", FormableCiv.class);
/* 225 */             activeFormableCiv = (FormableCiv)json.fromJson(FormableCiv.class, str1);
/*     */             
/* 227 */             String str2 = Game.ideologiesManager.getRealTag(activeFormableCiv.FormableCivTag); byte b2;
/*     */             int j;
/* 229 */             for (b2 = 0, j = activeFormableCiv.ClaimantsTag.size(); b2 < j; b2++) {
/* 230 */               String str3 = activeFormableCiv.ClaimantsTag.get(b2);
/*     */               
/* 232 */               for (byte b3 = 1; b3 < Game.getCivsSize(); b3++) {
/* 233 */                 if (Game.getCiv(b3).getCivTag().equals(str3) || (Game.ideologiesManager.getRealTag(Game.getCiv(b3).getCivTag()).equals(str3) && !Game.ideologiesManager.getRealTag(Game.getCiv(b3).getCivTag()).equals(str2))) {
/* 234 */                   Game.getCiv(b3).addTagsCanForm(activeFormableCiv.FormableCivTag);
/*     */                 }
/*     */               } 
/*     */             } 
/* 238 */           } catch (Exception exception) {
/* 239 */             CFG.exceptionStack(exception);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 244 */       for (b1 = 0; b1 < SteamManager.itemsInstalledSize; b1++) {
/* 245 */         FileHandle[] arrayOfFileHandle = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(b1)).getFolder() + "/map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/").list();
/*     */         
/* 247 */         for (FileHandle fileHandle1 : arrayOfFileHandle) {
/*     */           try {
/* 249 */             String str1 = fileHandle1.readString();
/* 250 */             Json json = new Json();
/*     */             
/* 252 */             json.setElementType(ConfigJson.class, "Data", FormableCiv.class);
/* 253 */             activeFormableCiv = (FormableCiv)json.fromJson(FormableCiv.class, str1);
/*     */             
/* 255 */             String str2 = Game.ideologiesManager.getRealTag(activeFormableCiv.FormableCivTag); byte b2;
/*     */             int j;
/* 257 */             for (b2 = 0, j = activeFormableCiv.ClaimantsTag.size(); b2 < j; b2++) {
/* 258 */               String str3 = activeFormableCiv.ClaimantsTag.get(b2);
/*     */               
/* 260 */               for (byte b3 = 1; b3 < Game.getCivsSize(); b3++) {
/* 261 */                 if (Game.getCiv(b3).getCivTag().equals(str3) || ((Game.getCiv(b3)).realTag.equals(str3) && !(Game.getCiv(b3)).realTag.equals(str2))) {
/* 262 */                   Game.getCiv(b3).addTagsCanForm(activeFormableCiv.FormableCivTag);
/*     */                 }
/*     */               } 
/*     */             } 
/* 266 */           } catch (Exception exception) {
/* 267 */             CFG.exceptionStack(exception);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateFormableCivilizations(int paramInt) {
/*     */     try {
/* 278 */       Game.getCiv(paramInt).clearTagsCanForm();
/*     */       
/* 280 */       if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/AoH.txt").exists()) {
/* 281 */         FileHandle fileHandle = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/AoH.txt");
/* 282 */         String str = fileHandle.readString();
/* 283 */         String[] arrayOfString = str.split(";"); byte b;
/*     */         int i;
/* 285 */         for (b = 0, i = arrayOfString.length; b < i; b++) {
/*     */           try {
/* 287 */             loadActiveFormableCivilization(arrayOfString[b]);
/*     */             
/* 289 */             String str1 = Game.ideologiesManager.getRealTag(activeFormableCiv.FormableCivTag); byte b1;
/*     */             int j;
/* 291 */             for (b1 = 0, j = activeFormableCiv.ClaimantsTag.size(); b1 < j; b1++) {
/* 292 */               if (Game.getCiv(paramInt).getCivTag().equals(activeFormableCiv.ClaimantsTag.get(b1)) || ((Game.getCiv(paramInt)).realTag.equals(activeFormableCiv.ClaimantsTag.get(b1)) && !(Game.getCiv(paramInt)).realTag.equals(str1))) {
/* 293 */                 Game.getCiv(paramInt).addTagsCanForm(activeFormableCiv.FormableCivTag);
/*     */               }
/*     */             } 
/* 296 */           } catch (Exception exception) {
/* 297 */             CFG.exceptionStack(exception);
/*     */           } 
/*     */         } 
/*     */       } 
/* 301 */     } catch (Exception exception) {
/* 302 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean formCiv(int paramInt, String paramString) {
/* 309 */     return formCiv(paramInt, paramString, false);
/*     */   }
/*     */   
/*     */   public static boolean formCiv(int paramInt, String paramString, boolean paramBoolean) {
/* 313 */     if (paramString == null || paramString.length() == 0) {
/* 314 */       return false;
/*     */     }
/* 316 */     if (!paramBoolean) {
/* 317 */       if (!canFormACiv(paramInt, paramString)) {
/* 318 */         return false;
/*     */       }
/* 320 */       if (SteamMultiManager.isHost()) {
/* 321 */         M_FormCiv.serializeCommand(paramInt, paramString);
/*     */       } else {
/* 323 */         M_FormCiv.requestCommand(paramInt, paramString);
/* 324 */         return true;
/*     */       } 
/*     */     } 
/* 327 */     if (paramString.equals(Game.getCiv(paramInt).getCivTag())) {
/* 328 */       return true;
/*     */     }
/*     */     try {
/* 331 */       if (paramInt == Game.player.iCivID) {
/* 332 */         SteamAchievementsManager.unlockFormable(paramString);
/*     */       }
/* 334 */     } catch (Exception exception) {}
/*     */     
/* 336 */     (Game.getCiv(paramInt)).fGold -= GameValues.government.FORM_CIV_COST_GOLD;
/*     */     
/* 338 */     Game.LoadCivilizationData loadCivilizationData = Game.loadCivilization(paramString);
/*     */     
/* 340 */     Game.getCiv(paramInt).updateCivilizationTAG(paramString, loadCivilizationData.iR, loadCivilizationData.iG, loadCivilizationData.iB);
/*     */     
/* 342 */     Game.getCiv(paramInt).clearTagsCanForm();
/*     */     
/* 344 */     Game.addSimpleTask_First(new Game.SimpleTask("loadRuler" + paramInt, paramInt)
/*     */         {
/*     */           public void update() {
/* 347 */             RulersManager.loadRuler(this.id, Game.getCiv(this.id).getCivTag(), false);
/*     */           }
/*     */         });
/*     */     
/* 351 */     Game.addSimpleTask_First(new Game.SimpleTask("updateFormableCivilizations" + paramInt, paramInt)
/*     */         {
/*     */           public void update() {
/* 354 */             FormableCivManager.updateFormableCivilizations(this.id);
/*     */             
/* 356 */             if (this.id == Game.player.iCivID) {
/* 357 */               Game.player.loadFormableCivs();
/* 358 */               InGame_Court_Government.reloadFlags = true;
/*     */             } 
/*     */             
/* 361 */             FBOProvincesBG.redrawnProvinces();
/*     */           }
/*     */         });
/*     */     
/* 365 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean canFormACiv(int paramInt, String paramString) {
/* 369 */     if (!doesNotExists_FormableCiv(paramString)) {
/* 370 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 374 */     if ((Game.getCiv(paramInt)).diplomacy.isAtWar()) {
/* 375 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 379 */     if (Game.getCiv(paramInt).getPuppetOfCivID() != paramInt) {
/* 380 */       return false;
/*     */     }
/*     */     
/* 383 */     if ((Game.getCiv(paramInt)).fGold < GameValues.government.FORM_CIV_COST_GOLD) {
/* 384 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 388 */     FormableCiv formableCiv = getFormableCivilization(paramString);
/*     */     
/* 390 */     if (formableCiv == null) {
/* 391 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 395 */     if (!formableCiv.controlsAllProvinces(paramInt)) {
/* 396 */       return false;
/*     */     }
/*     */     
/* 399 */     return true;
/*     */   }
/*     */   
/*     */   protected static final boolean doesNotExists_FormableCiv(String paramString) {
/* 403 */     for (byte b = 1; b < Game.getCivsSize(); b++) {
/* 404 */       if (paramString.equals(Game.getCiv(b).getCivTag())) {
/* 405 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 409 */     return true;
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHover(int paramInt) {
/* 413 */     ArrayList<MenuElement_HoverElement> arrayList = new ArrayList();
/* 414 */     ArrayList<MenuElement_HoverElement_Type_TextTitle_BG> arrayList1 = new ArrayList();
/*     */     
/*     */     try {
/* 417 */       arrayList1.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Form") + ": "));
/* 418 */       arrayList1.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear("" + Game.lang.getCiv((Game.getCiv(Game.player.iCivID)).sTagsCanForm.get(paramInt)), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 419 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 420 */       arrayList1.clear();
/*     */       
/* 422 */       arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 423 */       arrayList1.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.government.FORM_CIV_COST_GOLD, 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 424 */       arrayList1.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 425 */       arrayList1.add(new MenuElement_HoverElement_Type_Image(((Game.getCiv(Game.player.iCivID)).fGold >= GameValues.government.FORM_CIV_COST_GOLD) ? Images.v : Images.x, CFG.PADDING, 0));
/* 426 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 427 */       arrayList1.clear();
/*     */       
/* 429 */       arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AtPeace"), CFG.FONT_REGULAR_SMALL));
/* 430 */       arrayList1.add(new MenuElement_HoverElement_Type_Image((Game.getCiv(Game.player.iCivID)).diplomacy.isAtWar() ? Images.x : Images.v, CFG.PADDING, 0));
/* 431 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 432 */       arrayList1.clear();
/*     */       
/* 434 */       arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IsNotAVassal"), CFG.FONT_REGULAR_SMALL));
/* 435 */       arrayList1.add(new MenuElement_HoverElement_Type_Image((Game.getCiv(Game.player.iCivID).getPuppetOfCivID() == Game.player.iCivID) ? Images.v : Images.x, CFG.PADDING, 0));
/* 436 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 437 */       arrayList1.clear();
/*     */       
/* 439 */       arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XDoesNotExist", Game.lang.getCiv((Game.getCiv(Game.player.iCivID)).sTagsCanForm.get(paramInt))), CFG.FONT_REGULAR_SMALL));
/* 440 */       arrayList1.add(new MenuElement_HoverElement_Type_Image(doesNotExists_FormableCiv((Game.getCiv(Game.player.iCivID)).sTagsCanForm.get(paramInt)) ? Images.v : Images.x, CFG.PADDING, 0));
/* 441 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 442 */       arrayList1.clear();
/*     */       
/* 444 */       arrayList1.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("OwnsAllProvinces"), CFG.FONT_REGULAR_SMALL));
/* 445 */       arrayList1.add(new MenuElement_HoverElement_Type_Image(((FormableCiv)Game.player.formableCivs.get(paramInt)).controlsAllProvinces(Game.player.iCivID) ? Images.v : Images.x, CFG.PADDING, 0));
/* 446 */       arrayList.add(new MenuElement_HoverElement(arrayList1));
/* 447 */       arrayList1.clear();
/* 448 */     } catch (Exception exception) {
/* 449 */       CFG.exceptionStack(exception);
/*     */     } 
/*     */     
/* 452 */     return new MenuElement_Hover(arrayList);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\FormableCivManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */