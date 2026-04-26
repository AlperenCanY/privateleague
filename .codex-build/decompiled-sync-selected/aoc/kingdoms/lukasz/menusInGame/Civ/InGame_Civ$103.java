package aoc.kingdoms.lukasz.menusInGame.Civ;

import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Keyboard;
import aoc.kingdoms.lukasz.jakowski.Keyboard.KeyboardActionType;
import aoc.kingdoms.lukasz.menu.menuTitle.MenuTitleIMG;
import aoc.kingdoms.lukasz.textures.Images;

class InGame_Civ$103 extends MenuTitleIMG {
   // $FF: synthetic field
   final InGame_Civ this$0;

   InGame_Civ$103(InGame_Civ this$0, String sText, boolean moveable, boolean resizable, int imageID) {
      super(sText, moveable, resizable, imageID);
      this.this$0 = this$0;
   }

   public long getTime() {
      return InGame_Civ.lTime2;
   }

   public String getText() {
      return Keyboard.keyboardActionType == KeyboardActionType.INGAME_RENAME_CIV ? InGame_Civ.renameCiv + Keyboard.getKeyboardVerticalLine() : super.getText();
   }

   public void action() {
      super.action();
      if (Keyboard.keyboardActionType != KeyboardActionType.INGAME_RENAME_CIV) {
         InGame_Civ.renameCiv = Game.getCiv(InGame_Civ.iActiveCivID).getCivName();
         Game.keyboard.showKeyboard(KeyboardActionType.INGAME_RENAME_CIV, Game.getCiv(InGame_Civ.iActiveCivID).getCivName());
         Game.menuManager.addToastGold(Game.lang.get("CivilizationName") + ": " + Game.getCiv(InGame_Civ.iActiveCivID).getCivName(), Images.council);
      } else {
         Game.keyboard.hideKeyboard();
      }

   }
}
