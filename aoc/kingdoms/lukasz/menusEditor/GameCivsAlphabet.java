/*     */ package aoc.kingdoms.lukasz.menusEditor;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Keyboard;
/*     */ import aoc.kingdoms.lukasz.menu.Menu;
/*     */ import aoc.kingdoms.lukasz.menu.View;
/*     */ import aoc.kingdoms.lukasz.menu_element.MenuElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMain;
/*     */ import aoc.kingdoms.lukasz.menu_element.button.ButtonMainReverse;
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GameCivsAlphabet
/*     */   extends Menu
/*     */ {
/*  21 */   private List<Character> lCharacters = new ArrayList<>();
/*  22 */   private String nSearch = "";
/*     */   
/*     */   public GameCivsAlphabet() {
/*  25 */     List<MenuElement> menuElements = new ArrayList<>();
/*     */     
/*  27 */     int nPosX = 0;
/*     */     
/*  29 */     menuElements.add(new ButtonMain("", 1, -1, nPosX, 0, CFG.BUTTON_WIDTH * 2, true)
/*     */         {
/*     */           public void updateLanguage() {
/*  32 */             setText(Game.lang.get("AddCivilization"));
/*     */           }
/*     */         });
/*  35 */     nPosX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */     
/*  37 */     if (Keyboard.keyboardMode) {
/*  38 */       menuElements.add(new ButtonMainReverse("", 1, -1, nPosX, 0, CFG.BUTTON_WIDTH * 2, true)
/*     */           {
/*     */             public void updateLanguage() {
/*  41 */               if (GameCivs.sSearch.length() > 0) {
/*  42 */                 setText(Game.lang.get("Search") + ": " + GameCivs.sSearch);
/*     */               } else {
/*     */                 
/*  45 */                 setText(Game.lang.get("Search"));
/*     */               } 
/*     */             }
/*     */ 
/*     */             
/*     */             public String getTextToDraw() {
/*  51 */               return super.getTextToDraw() + Keyboard.getKeyboardVerticalLine();
/*     */             }
/*     */           });
/*     */     } else {
/*  55 */       menuElements.add(new ButtonMain("", 1, -1, nPosX, 0, CFG.BUTTON_WIDTH * 2, true)
/*     */           {
/*     */             public void updateLanguage() {
/*  58 */               if (GameCivs.sSearch.length() > 0) {
/*  59 */                 setText(Game.lang.get("Search") + ": " + GameCivs.sSearch);
/*     */               } else {
/*     */                 
/*  62 */                 setText(Game.lang.get("Search"));
/*     */               } 
/*     */             }
/*     */           });
/*     */     } 
/*  67 */     nPosX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */ 
/*     */ 
/*     */     
/*  71 */     if (!Keyboard.keyboardMode && GameCivs.chosen_AlphabetCharachter.length() == 0) {
/*  72 */       menuElements.add(new ButtonMainReverse("", 0, -1, nPosX, 0, CFG.BUTTON_WIDTH * 2, true)
/*     */           {
/*     */             public void updateLanguage() {
/*  75 */               setText(Game.lang.get("AllCivilizations"));
/*     */             }
/*     */           });
/*     */     } else {
/*     */       
/*  80 */       menuElements.add(new ButtonMain("", 1, -1, nPosX, 0, CFG.BUTTON_WIDTH * 2, true)
/*     */           {
/*     */             public void updateLanguage() {
/*  83 */               setText(Game.lang.get("AllCivilizations"));
/*     */             }
/*     */           });
/*     */     } 
/*  87 */     nPosX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */ 
/*     */     
/*  90 */     FileHandle tempFileT = FileManager.loadFile("game/Civilizations.txt");
/*  91 */     String tempT = tempFileT.readString();
/*  92 */     String[] tagsSPLITED = tempT.split(";");
/*     */     int i, iSize;
/*  94 */     for (i = 0, iSize = tagsSPLITED.length; i < iSize; i++) {
/*  95 */       boolean addChar = true;
/*     */       
/*  97 */       for (int a = 0; a < this.lCharacters.size(); a++) {
/*  98 */         if (((Character)this.lCharacters.get(a)).charValue() == Game.lang.getCiv(tagsSPLITED[i]).charAt(0)) {
/*  99 */           addChar = false;
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 104 */       if (addChar) {
/* 105 */         this.lCharacters.add(Character.valueOf(Game.lang.getCiv(tagsSPLITED[i]).charAt(0)));
/*     */       }
/*     */     } 
/*     */     
/* 109 */     for (i = 0; i < this.lCharacters.size() - 1; i++) {
/* 110 */       for (int j = i + 1; j < this.lCharacters.size(); j++) {
/* 111 */         if (((Character)this.lCharacters.get(i)).charValue() > ((Character)this.lCharacters.get(j)).charValue()) {
/* 112 */           char temp = ((Character)this.lCharacters.get(i)).charValue();
/* 113 */           this.lCharacters.set(i, this.lCharacters.get(j));
/* 114 */           this.lCharacters.set(j, Character.valueOf(temp));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 119 */     for (i = 0; i < this.lCharacters.size(); i++) {
/* 120 */       if (GameCivs.chosen_AlphabetCharachter.length() > 0 && ((Character)this.lCharacters.get(i)).charValue() == GameCivs.chosen_AlphabetCharachter.charAt(0)) {
/* 121 */         menuElements.add(new ButtonMainReverse("[" + this.lCharacters.get(i) + "]", 0, -1, nPosX, 0, CFG.BUTTON_HEIGHT, true));
/* 122 */         nPosX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */       } else {
/*     */         
/* 125 */         menuElements.add(new ButtonMain("[" + this.lCharacters.get(i) + "]", 1, -1, nPosX, 0, CFG.BUTTON_HEIGHT, true));
/* 126 */         nPosX += ((MenuElement)menuElements.get(menuElements.size() - 1)).getWidth();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 131 */     initMenu(null, 0, 0, CFG.GAME_WIDTH, CFG.BUTTON_HEIGHT + CFG.PADDING * 2, menuElements, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElement(int nMenuElementID) {
/* 136 */     switch (nMenuElementID) {
/*     */       case 0:
/* 138 */         GameCivsEdit.nCiv = new Game.LoadCivilizationData();
/* 139 */         GameCivsEdit.nCiv.Tag = "";
/* 140 */         GameCivsEdit.nCiv.iR = Game.oR.nextInt(255);
/* 141 */         GameCivsEdit.nCiv.iG = Game.oR.nextInt(255);
/* 142 */         GameCivsEdit.nCiv.iB = Game.oR.nextInt(255);
/* 143 */         GameCivsEdit.nCiv.Wiki = "";
/*     */         
/* 145 */         GameCivsEdit.goBackTo = View.EDITOR_GAMECIVS;
/* 146 */         Game.menuManager.setViewID(View.EDITOR_GAMECIVS_EDIT);
/*     */         return;
/*     */       case 1:
/* 149 */         Game.keyboard.showKeyboard(Keyboard.KeyboardActionType.SEARCH_GAMECIVS, GameCivs.sSearch);
/* 150 */         Game.menuManager.rebuildEditorGameCivs();
/*     */         return;
/*     */       case 2:
/* 153 */         if (GameCivs.chosen_AlphabetCharachter.length() <= 0 && GameCivs.sSearch.length() <= 0) { if (Keyboard.keyboardMode)
/* 154 */           { GameCivs.chosen_AlphabetCharachter = "";
/* 155 */             GameCivs.sSearch = "";
/* 156 */             Game.menuManager.setViewID(View.EDITOR_GAMECIVS); return; }  return; }  GameCivs.chosen_AlphabetCharachter = ""; GameCivs.sSearch = ""; Game.menuManager.setViewID(View.EDITOR_GAMECIVS);
/*     */         return;
/*     */     } 
/*     */ 
/*     */     
/* 161 */     if (GameCivs.chosen_AlphabetCharachter.length() == 0 || GameCivs.sSearch.length() > 0 || (GameCivs.chosen_AlphabetCharachter.length() > 0 && GameCivs.chosen_AlphabetCharachter.charAt(0) != ((Character)this.lCharacters.get(nMenuElementID - 3)).charValue())) {
/* 162 */       GameCivs.chosen_AlphabetCharachter = "" + this.lCharacters.get(nMenuElementID - 3);
/* 163 */       GameCivs.sSearch = "";
/* 164 */       Game.menuManager.setViewID(View.EDITOR_GAMECIVS);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menusEditor\GameCivsAlphabet.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */