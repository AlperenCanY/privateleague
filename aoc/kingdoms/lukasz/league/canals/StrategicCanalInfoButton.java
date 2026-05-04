package aoc.kingdoms.lukasz.league.canals;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
import aoc.kingdoms.lukasz.textures.ImageManager;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class StrategicCanalInfoButton extends ButtonStatsRectIMG_Bonuses_Style {
  public StrategicCanalInfoButton(String title, String value, int imageID, int posX, int posY, int width, int height, int maxIconWidth) {
    super(title, value, imageID, posX, posY, width, height, maxIconWidth);
  }

  protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
    ImageManager.getImage(this.imageID).draw(oSB, getPosX() + CFG.PADDING + this.maxIconWidth / 2 - this.iconWidth / 2 + iTranslateX, getPosY() + (getHeight() - this.iconHeight) / 2 + iTranslateY, this.iconWidth, this.iconHeight);
    Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.PADDING * 2 + this.maxIconWidth + CFG.PADDING * 2 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
    int valueX = getPosX() + getWidth() - CFG.PADDING * 2 - this.iTextBonusW + iTranslateX;
    Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD_SMALL, this.sText2, valueX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColorBonus());
  }
}
