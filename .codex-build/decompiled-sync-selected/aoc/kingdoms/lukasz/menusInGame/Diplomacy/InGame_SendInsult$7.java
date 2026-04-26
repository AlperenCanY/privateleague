package aoc.kingdoms.lukasz.menusInGame.Diplomacy;

import aoc.kingdoms.lukasz.map.RulersManager;
import aoc.kingdoms.lukasz.menu_element.button.ButtonRuler_Diplomacy;
import aoc.kingdoms.lukasz.textures.Image;

class InGame_SendInsult$7 extends ButtonRuler_Diplomacy {
   // $FF: synthetic field
   final InGame_SendInsult this$0;

   InGame_SendInsult$7(InGame_SendInsult this$0, int iCivID, int iPosX, int iPosY) {
      super(iCivID, iPosX, iPosY);
      this.this$0 = this$0;
   }

   public Image getRulerImage() {
      return RulersManager.rulerIMG_DiplomacyRight;
   }
}
