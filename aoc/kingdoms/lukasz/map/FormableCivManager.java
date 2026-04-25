/*     */ package aoc.kingdoms.lukasz.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FBO.FBOProvincesBG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.GameValues;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamAchievementsManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Steam.SteamManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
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
/*     */     public final void addProvince(int id) {
/*  51 */       if (id < 0) {
/*     */         return;
/*     */       }
/*     */       
/*  55 */       for (int i = 0; i < this.Provinces.size(); i++) {
/*  56 */         if (((Integer)this.Provinces.get(i)).intValue() == id) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */       
/*  61 */       this.Provinces.add(Integer.valueOf(id));
/*     */     }
/*     */     
/*     */     public final void removeProvince(int id) {
/*  65 */       if (id < 0) {
/*     */         return;
/*     */       }
/*     */       
/*  69 */       for (int i = 0; i < this.Provinces.size(); i++) {
/*  70 */         if (((Integer)this.Provinces.get(i)).intValue() == id) {
/*  71 */           this.Provinces.remove(i);
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     public final void addClaimant(String nTag) {
/*  78 */       if (this.FormableCivTag != null && this.FormableCivTag.equals(nTag)) {
/*     */         return;
/*     */       }
/*     */       
/*  82 */       for (int i = 0; i < this.ClaimantsTag.size(); i++) {
/*  83 */         if (((String)this.ClaimantsTag.get(i)).equals(nTag)) {
/*     */           return;
/*     */         }
/*     */       } 
/*     */       
/*  88 */       this.ClaimantsTag.add(nTag);
/*     */     }
/*     */     
/*     */     public final void removeClaimant(String nTag) {
/*  92 */       for (int i = 0; i < this.ClaimantsTag.size(); i++) {
/*  93 */         if (((String)this.ClaimantsTag.get(i)).equals(nTag)) {
/*  94 */           this.ClaimantsTag.remove(i);
/*     */           return;
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     public int getControlledProvinces(int civID) {
/* 101 */       int out = 0;
/*     */       
/* 103 */       for (int i = getProvincesSize() - 1; i >= 0; i--) {
/* 104 */         if (Game.getProvince(((Integer)this.Provinces.get(i)).intValue()).getCivID() == civID) {
/* 105 */           out++;
/*     */         }
/*     */       } 
/*     */       
/* 109 */       return out;
/*     */     }
/*     */     
/*     */     public boolean controlsAllProvinces(int civID) {
/* 113 */       for (int i = getProvincesSize() - 1; i >= 0; i--) {
/*     */         
/* 115 */         if (Game.getProvince(((Integer)this.Provinces.get(i)).intValue()).getWasteland() < 0 && Game.getProvince(((Integer)this.Provinces.get(i)).intValue()).getCivID() != civID && Game.getCiv(Game.getProvince(((Integer)this.Provinces.get(i)).intValue()).getCivID()).getPuppetOfCivID() != civID && Game.getProvince(((Integer)this.Provinces.get(i)).intValue()).getCivID() != 0) {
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
/* 134 */       int out = 0;
/*     */       
/* 136 */       for (int i = this.Provinces.size() - 1; i >= 0; i--) {
/* 137 */         if (Game.getProvince(((Integer)this.Provinces.get(i)).intValue()).getCivID() > 0) {
/* 138 */           out++;
/*     */         }
/*     */       } 
/*     */       
/* 142 */       return out;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void loadActiveFormableCivilization(String sFile) {
/*     */     try {
/* 150 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/" + "data/" + sFile);
/*     */       
/* 152 */       String fileContent = fileList.readString();
/* 153 */       Json json = new Json();
/*     */       
/* 155 */       json.setElementType(ConfigJson.class, "Data", FormableCiv.class);
/* 156 */       activeFormableCiv = (FormableCiv)json.fromJson(FormableCiv.class, fileContent);
/* 157 */     } catch (Exception ex) {
/* 158 */       CFG.LOG(ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static final FormableCiv getFormableCivilization(String sFile) {
/*     */     try {
/* 164 */       FileHandle fileList = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/" + "data/" + sFile + ".txt");
/*     */       
/* 166 */       String fileContent = fileList.readString();
/* 167 */       Json json = new Json();
/*     */       
/* 169 */       json.setElementType(ConfigJson.class, "Data", FormableCiv.class);
/* 170 */       return (FormableCiv)json.fromJson(FormableCiv.class, fileContent);
/* 171 */     } catch (Exception ex) {
/* 172 */       CFG.LOG(ex);
/*     */ 
/*     */       
/* 175 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static final void buildFormableCivilizations() {
/* 181 */     for (int i = 0; i < Game.getCivsSize(); i++) {
/* 182 */       Game.getCiv(i).clearTagsCanForm();
/*     */     }
/*     */     
/* 185 */     if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/" + "AoH.txt").exists()) {
/* 186 */       FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/" + "AoH.txt");
/* 187 */       String tempT = tempFileT.readString();
/* 188 */       String[] tagsSPLITED = tempT.split(";");
/*     */       int j, iSize;
/* 190 */       for (j = 0, iSize = tagsSPLITED.length; j < iSize; j++) {
/*     */         try {
/* 192 */           loadActiveFormableCivilization(tagsSPLITED[j]);
/*     */           
/* 194 */           String formableRealTag = Game.ideologiesManager.getRealTag(activeFormableCiv.FormableCivTag);
/*     */           
/* 196 */           for (int k = 0, jSize = activeFormableCiv.ClaimantsTag.size(); k < jSize; k++) {
/* 197 */             String claimantTag = activeFormableCiv.ClaimantsTag.get(k);
/*     */             
/* 199 */             for (int m = 1; m < Game.getCivsSize(); m++) {
/* 200 */               if (Game.getCiv(m).getCivTag().equals(claimantTag) || ((Game.getCiv(m)).realTag.equals(claimantTag) && !(Game.getCiv(m)).realTag.equals(formableRealTag))) {
/* 201 */                 Game.getCiv(m).addTagsCanForm(activeFormableCiv.FormableCivTag);
/*     */               }
/*     */             } 
/*     */           } 
/* 205 */         } catch (Exception ex) {
/* 206 */           CFG.exceptionStack(ex);
/*     */         } 
/*     */       } 
/*     */       
/* 210 */       for (j = 0; j < SteamManager.modsFoldersSize; j++) {
/*     */         FileHandle[] files;
/*     */         
/* 213 */         if (FileManager.IS_MAC) {
/* 214 */           files = Gdx.files.external((String)SteamManager.modsFolders.get(j) + "map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/").list();
/*     */         } else {
/* 216 */           files = Gdx.files.internal((String)SteamManager.modsFolders.get(j) + "map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/").list();
/*     */         } 
/*     */         
/* 219 */         for (FileHandle file : files) {
/*     */           try {
/* 221 */             String fileContent = file.readString();
/* 222 */             Json json = new Json();
/*     */             
/* 224 */             json.setElementType(ConfigJson.class, "Data", FormableCiv.class);
/* 225 */             activeFormableCiv = (FormableCiv)json.fromJson(FormableCiv.class, fileContent);
/*     */             
/* 227 */             String formableRealTag = Game.ideologiesManager.getRealTag(activeFormableCiv.FormableCivTag);
/*     */             
/* 229 */             for (int k = 0, jSize = activeFormableCiv.ClaimantsTag.size(); k < jSize; k++) {
/* 230 */               String claimantTag = activeFormableCiv.ClaimantsTag.get(k);
/*     */               
/* 232 */               for (int m = 1; m < Game.getCivsSize(); m++) {
/* 233 */                 if (Game.getCiv(m).getCivTag().equals(claimantTag) || (Game.ideologiesManager.getRealTag(Game.getCiv(m).getCivTag()).equals(claimantTag) && !Game.ideologiesManager.getRealTag(Game.getCiv(m).getCivTag()).equals(formableRealTag))) {
/* 234 */                   Game.getCiv(m).addTagsCanForm(activeFormableCiv.FormableCivTag);
/*     */                 }
/*     */               } 
/*     */             } 
/* 238 */           } catch (Exception ex) {
/* 239 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 244 */       for (j = 0; j < SteamManager.itemsInstalledSize; j++) {
/* 245 */         FileHandle[] files = Gdx.files.absolute(((SteamUGC.ItemInstallInfo)SteamManager.itemsInstalled.get(j)).getFolder() + "/" + "map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/").list();
/*     */         
/* 247 */         for (FileHandle file : files) {
/*     */           try {
/* 249 */             String fileContent = file.readString();
/* 250 */             Json json = new Json();
/*     */             
/* 252 */             json.setElementType(ConfigJson.class, "Data", FormableCiv.class);
/* 253 */             activeFormableCiv = (FormableCiv)json.fromJson(FormableCiv.class, fileContent);
/*     */             
/* 255 */             String formableRealTag = Game.ideologiesManager.getRealTag(activeFormableCiv.FormableCivTag);
/*     */             
/* 257 */             for (int k = 0, jSize = activeFormableCiv.ClaimantsTag.size(); k < jSize; k++) {
/* 258 */               String claimantTag = activeFormableCiv.ClaimantsTag.get(k);
/*     */               
/* 260 */               for (int m = 1; m < Game.getCivsSize(); m++) {
/* 261 */                 if (Game.getCiv(m).getCivTag().equals(claimantTag) || ((Game.getCiv(m)).realTag.equals(claimantTag) && !(Game.getCiv(m)).realTag.equals(formableRealTag))) {
/* 262 */                   Game.getCiv(m).addTagsCanForm(activeFormableCiv.FormableCivTag);
/*     */                 }
/*     */               } 
/*     */             } 
/* 266 */           } catch (Exception ex) {
/* 267 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final void updateFormableCivilizations(int nCivID) {
/*     */     try {
/* 278 */       Game.getCiv(nCivID).clearTagsCanForm();
/*     */       
/* 280 */       if (FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/" + "AoH.txt").exists()) {
/* 281 */         FileHandle tempFileT = FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "formableCivs/" + "AoH.txt");
/* 282 */         String tempT = tempFileT.readString();
/* 283 */         String[] tagsSPLITED = tempT.split(";");
/*     */         
/* 285 */         for (int i = 0, iSize = tagsSPLITED.length; i < iSize; i++) {
/*     */           try {
/* 287 */             loadActiveFormableCivilization(tagsSPLITED[i]);
/*     */             
/* 289 */             String formableRealTag = Game.ideologiesManager.getRealTag(activeFormableCiv.FormableCivTag);
/*     */             
/* 291 */             for (int j = 0, jSize = activeFormableCiv.ClaimantsTag.size(); j < jSize; j++) {
/* 292 */               if (Game.getCiv(nCivID).getCivTag().equals(activeFormableCiv.ClaimantsTag.get(j)) || ((Game.getCiv(nCivID)).realTag.equals(activeFormableCiv.ClaimantsTag.get(j)) && !(Game.getCiv(nCivID)).realTag.equals(formableRealTag))) {
/* 293 */                 Game.getCiv(nCivID).addTagsCanForm(activeFormableCiv.FormableCivTag);
/*     */               }
/*     */             } 
/* 296 */           } catch (Exception ex) {
/* 297 */             CFG.exceptionStack(ex);
/*     */           } 
/*     */         } 
/*     */       } 
/* 301 */     } catch (Exception ex) {
/* 302 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean formCiv(int civID, String nCivTag) {
/* 309 */     if (!canFormACiv(civID, nCivTag)) {
/* 310 */       return false;
/*     */     }
/*     */     
/*     */     try {
/* 314 */       if (civID == Game.player.iCivID) {
/* 315 */         SteamAchievementsManager.unlockFormable(nCivTag);
/*     */       }
/* 317 */     } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */     
/* 321 */     (Game.getCiv(civID)).fGold -= GameValues.government.FORM_CIV_COST_GOLD;
/*     */     
/* 323 */     Game.LoadCivilizationData civData = Game.loadCivilization(nCivTag);
/*     */     
/* 325 */     Game.getCiv(civID).updateCivilizationTAG(nCivTag, civData.iR, civData.iG, civData.iB);
/*     */     
/* 327 */     Game.getCiv(civID).clearTagsCanForm();
/*     */     
/* 329 */     Game.addSimpleTask_First(new Game.SimpleTask("loadRuler" + civID, civID)
/*     */         {
/*     */           public void update() {
/* 332 */             RulersManager.loadRuler(this.id, Game.getCiv(this.id).getCivTag(), false);
/*     */           }
/*     */         });
/*     */     
/* 336 */     Game.addSimpleTask_First(new Game.SimpleTask("updateFormableCivilizations" + civID, civID)
/*     */         {
/*     */           public void update() {
/* 339 */             FormableCivManager.updateFormableCivilizations(this.id);
/*     */             
/* 341 */             if (this.id == Game.player.iCivID) {
/* 342 */               Game.player.loadFormableCivs();
/* 343 */               InGame_Court_Government.reloadFlags = true;
/*     */             } 
/*     */             
/* 346 */             FBOProvincesBG.redrawnProvinces();
/*     */           }
/*     */         });
/*     */     
/* 350 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean canFormACiv(int civID, String nCivTag) {
/* 355 */     if (!doesNotExists_FormableCiv(nCivTag)) {
/* 356 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 360 */     if ((Game.getCiv(civID)).diplomacy.isAtWar()) {
/* 361 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 365 */     if (Game.getCiv(civID).getPuppetOfCivID() != civID) {
/* 366 */       return false;
/*     */     }
/*     */     
/* 369 */     if ((Game.getCiv(civID)).fGold < GameValues.government.FORM_CIV_COST_GOLD) {
/* 370 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 374 */     FormableCiv formableCiv = getFormableCivilization(nCivTag);
/*     */     
/* 376 */     if (formableCiv == null) {
/* 377 */       return false;
/*     */     }
/*     */ 
/*     */     
/* 381 */     if (!formableCiv.controlsAllProvinces(civID)) {
/* 382 */       return false;
/*     */     }
/*     */     
/* 385 */     return true;
/*     */   }
/*     */   
/*     */   protected static final boolean doesNotExists_FormableCiv(String nCivTag) {
/* 389 */     for (int i = 1; i < Game.getCivsSize(); i++) {
/* 390 */       if (nCivTag.equals(Game.getCiv(i).getCivTag())) {
/* 391 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 395 */     return true;
/*     */   }
/*     */   
/*     */   public static MenuElement_Hover getHover(int playerTagID) {
/* 399 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/* 400 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */     
/*     */     try {
/* 403 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG(Game.lang.get("Form") + ": "));
/* 404 */       nData.add(new MenuElement_HoverElement_Type_TextTitle_BG_Clear("" + Game.lang.getCiv((Game.getCiv(Game.player.iCivID)).sTagsCanForm.get(playerTagID)), CFG.FONT_BOLD, Colors.HOVER_GOLD));
/* 405 */       nElements.add(new MenuElement_HoverElement(nData));
/* 406 */       nData.clear();
/*     */       
/* 408 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("Cost") + ": ", CFG.FONT_REGULAR_SMALL));
/* 409 */       nData.add(new MenuElement_HoverElement_Type_Text(CFG.getPrecision2(GameValues.government.FORM_CIV_COST_GOLD, 1), CFG.FONT_BOLD_SMALL, Colors.HOVER_GOLD));
/* 410 */       nData.add(new MenuElement_HoverElement_Type_Image(Images.gold, CFG.PADDING, 0));
/* 411 */       nData.add(new MenuElement_HoverElement_Type_Image(((Game.getCiv(Game.player.iCivID)).fGold >= GameValues.government.FORM_CIV_COST_GOLD) ? Images.v : Images.x, CFG.PADDING, 0));
/* 412 */       nElements.add(new MenuElement_HoverElement(nData));
/* 413 */       nData.clear();
/*     */       
/* 415 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("AtPeace"), CFG.FONT_REGULAR_SMALL));
/* 416 */       nData.add(new MenuElement_HoverElement_Type_Image((Game.getCiv(Game.player.iCivID)).diplomacy.isAtWar() ? Images.x : Images.v, CFG.PADDING, 0));
/* 417 */       nElements.add(new MenuElement_HoverElement(nData));
/* 418 */       nData.clear();
/*     */       
/* 420 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("IsNotAVassal"), CFG.FONT_REGULAR_SMALL));
/* 421 */       nData.add(new MenuElement_HoverElement_Type_Image((Game.getCiv(Game.player.iCivID).getPuppetOfCivID() == Game.player.iCivID) ? Images.v : Images.x, CFG.PADDING, 0));
/* 422 */       nElements.add(new MenuElement_HoverElement(nData));
/* 423 */       nData.clear();
/*     */       
/* 425 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("XDoesNotExist", Game.lang.getCiv((Game.getCiv(Game.player.iCivID)).sTagsCanForm.get(playerTagID))), CFG.FONT_REGULAR_SMALL));
/* 426 */       nData.add(new MenuElement_HoverElement_Type_Image(doesNotExists_FormableCiv((Game.getCiv(Game.player.iCivID)).sTagsCanForm.get(playerTagID)) ? Images.v : Images.x, CFG.PADDING, 0));
/* 427 */       nElements.add(new MenuElement_HoverElement(nData));
/* 428 */       nData.clear();
/*     */       
/* 430 */       nData.add(new MenuElement_HoverElement_Type_Text(Game.lang.get("OwnsAllProvinces"), CFG.FONT_REGULAR_SMALL));
/* 431 */       nData.add(new MenuElement_HoverElement_Type_Image(((FormableCiv)Game.player.formableCivs.get(playerTagID)).controlsAllProvinces(Game.player.iCivID) ? Images.v : Images.x, CFG.PADDING, 0));
/* 432 */       nElements.add(new MenuElement_HoverElement(nData));
/* 433 */       nData.clear();
/* 434 */     } catch (Exception ex) {
/* 435 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 438 */     return new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi.jar!\aoc\kingdoms\lukasz\map\FormableCivManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */