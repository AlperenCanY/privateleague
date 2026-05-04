package aoc.kingdoms.lukasz.league.puppet.sale;

import aoc.kingdoms.lukasz.jakowski.CFG;
import aoc.kingdoms.lukasz.jakowski.Game;
import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
import aoc.kingdoms.lukasz.menu.Colors;
import aoc.kingdoms.lukasz.menu_element.button.ButtonStatsRectIMG_Bonuses_Style;
import aoc.kingdoms.lukasz.textures.Images;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public abstract class VassalSaleEntryButton extends ButtonStatsRectIMG_Bonuses_Style {
  private final int vassalCivID;
  private final boolean selected;

  public VassalSaleEntryButton(int vassalCivID, boolean selected, String title, String value, int posX, int posY, int width, int height) {
    super(title, value, Images.diplomacy, posX, posY, width, height, CFG.CIV_FLAG_WIDTH + CFG.PADDING * 2);
    this.vassalCivID = vassalCivID;
    this.selected = selected;
  }

  protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
    int flagWidth = CFG.CIV_FLAG_WIDTH;
    int flagHeight = Math.max(1, flagWidth * 3 / 5);
    int flagX = getPosX() + CFG.PADDING * 2 + iTranslateX;
    int flagY = getPosY() + (getHeight() - flagHeight) / 2 + iTranslateY;
    Game.getCiv(this.vassalCivID).getFlag().draw(oSB, flagX, flagY, flagWidth, flagHeight);
    if (this.selected) {
      oSB.setColor(new Color(0.35F, 0.85F, 0.45F, 0.16F));
      Images.pix.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY, getWidth(), getHeight());
      oSB.setColor(Color.WHITE);
    }

    Renderer.drawTextWithShadow(oSB, this.fontID, getTextToDraw(), getPosX() + CFG.CIV_FLAG_WIDTH + CFG.PADDING * 5 + iTranslateX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColor(isActive));
    int valueX = getPosX() + getWidth() - CFG.PADDING * 2 - this.iTextBonusW + iTranslateX;
    Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD_SMALL, this.sText2, valueX, getPosY() + getHeight() / 2 - this.iTextHeight / 2 + iTranslateY, getColorBonus());
  }

  public Color getColorBonus() {
    return this.selected ? Colors.COLOR_TEXT_MODIFIER_POSITIVE : Colors.COLOR_TEXT_MODIFIER_NEGATIVE;
  }
}
