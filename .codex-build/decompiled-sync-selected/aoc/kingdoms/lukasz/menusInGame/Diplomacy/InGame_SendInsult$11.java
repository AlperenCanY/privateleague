package aoc.kingdoms.lukasz.menusInGame.Diplomacy;

import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame;

class InGame_SendInsult$11 extends ButtonGame {
   // $FF: synthetic field
   final InGame_SendInsult this$0;

   InGame_SendInsult$11(InGame_SendInsult this$0, String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable) {
      super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, isClickable);
      this.this$0 = this$0;
   }

   public void actionElement() {
      Game.menuManager.setVisibleInGame_PopUp(false);
   }
}
