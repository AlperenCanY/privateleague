package aoc.kingdoms.lukasz.menusInGame.Diplomacy;

import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu_element.textStatic.Text_Desc;
import com.badlogic.gdx.graphics.Color;

class InGame_SendInsult$8 extends Text_Desc {
   // $FF: synthetic field
   final InGame_SendInsult this$0;

   InGame_SendInsult$8(InGame_SendInsult this$0, String sText, int iPosX, int iPosY, int iWidth) {
      super(sText, iPosX, iPosY, iWidth);
      this.this$0 = this$0;
   }

   protected Color getColor(boolean isActive) {
      return Colors.getColorButtonHover2(isActive, this.getIsHovered());
   }
}
