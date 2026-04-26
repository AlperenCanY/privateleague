package aoc.kingdoms.lukasz.menusInGame.Diplomacy;

import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.SoundsManager;
import aoc.kingdoms.lukasz.menu_element.button.ButtonGame_ImageSparks;
import aoc.kingdoms.lukasz.menusInGame.Civ.InGame_Civ;

class InGame_SendInsult$12 extends ButtonGame_ImageSparks {
   // $FF: synthetic field
   final InGame_SendInsult this$0;

   InGame_SendInsult$12(InGame_SendInsult this$0, String sText, int fontID, int iTextPositionX, int iPosX, int iPosY, int nWidth, boolean isClickable, int imageID) {
      super(sText, fontID, iTextPositionX, iPosX, iPosY, nWidth, isClickable, imageID);
      this.this$0 = this$0;
   }

   public void actionElement() {
      InGame_SendInsult.confirm();
   }

   public void buildElementHover() {
      this.menuElementHover = InGame_Civ.getHoverInsult(Game.player.iCivID, InGame_SendInsult.iCivID);
   }

   public int getSFX() {
      return SoundsManager.DIPLOMACY_CLICK;
   }
}
