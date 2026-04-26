/*     */ package aoc.kingdoms.lukasz.menu_element.menuElementHover;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.army.ArmyManager;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MenuElement_HoverElement_Type_Army
/*     */   implements MenuElement_HoverElement_Type
/*     */ {
/*     */   public String sText;
/*     */   public int iTextWidth;
/*     */   public String sTextName;
/*     */   public int iTextNameWidth;
/*     */   public int iUnitTypeID;
/*     */   public int iArmyID;
/*     */   public int iAttackWidth;
/*     */   public int iDefenseWidth;
/*     */   public int attackIconWidth;
/*     */   public int attackIconHeight;
/*     */   public int defenseIconWidth;
/*     */   public int defenseIconHeight;
/*     */   public int iCivID;
/*     */   
/*     */   public MenuElement_HoverElement_Type_Army(String nArmy, int niUnitTypeID, int nArmyID, int iCivID) {
/*  35 */     this.iUnitTypeID = niUnitTypeID;
/*  36 */     this.iArmyID = nArmyID;
/*  37 */     this.iCivID = iCivID;
/*     */     
/*  39 */     this.sText = nArmy;
/*  40 */     this.sTextName = ((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).Name;
/*     */     
/*  42 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_REGULAR_SMALL), this.sText);
/*  43 */     this.iTextWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  45 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD_SMALL), this.sTextName);
/*  46 */     this.iTextNameWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  48 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD_SMALL), "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getAttack(iCivID));
/*  49 */     this.iAttackWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  51 */     Renderer.glyphLayout.setText(Renderer.fontMain.get(CFG.FONT_BOLD_SMALL), "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getDefense(iCivID));
/*  52 */     this.iDefenseWidth = (int)Renderer.glyphLayout.width;
/*     */     
/*  54 */     float iconScale = getImageScale(Images.attack);
/*     */     
/*  56 */     this.attackIconWidth = (int)(ImageManager.getImage(Images.attack).getWidth() * iconScale);
/*  57 */     this.attackIconHeight = (int)(ImageManager.getImage(Images.attack).getHeight() * iconScale);
/*  58 */     this.defenseIconWidth = (int)(ImageManager.getImage(Images.defense).getWidth() * iconScale);
/*  59 */     this.defenseIconHeight = (int)(ImageManager.getImage(Images.defense).getHeight() * iconScale);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void draw(SpriteBatch oSB, int nPosX, int nPosY, float nAlpha, int iMaxWidth) {
/*  66 */     oSB.setColor(new Color(1.0F, 1.0F, 1.0F, nAlpha));
/*  67 */     ((Image)ArmyManager.armyImages.get(((ArmyManager.Data_Army)((ArrayList)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).ImageID)).draw(oSB, nPosX, nPosY, ImageManager.getImage(Images.unitsFrame).getWidth(), ImageManager.getImage(Images.unitsFrame).getHeight());
/*  68 */     ImageManager.getImage(Images.unitsFrame).draw(oSB, nPosX, nPosY);
/*     */     
/*  70 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.5F));
/*  71 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY + ImageManager.getImage(Images.unitsFrame).getHeight(), getWidth(), getStatsHeight());
/*  72 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX, nPosY + ImageManager.getImage(Images.unitsFrame).getHeight(), 1, getStatsHeight());
/*  73 */     ImageManager.getImage(Images.gradientVertical).draw(oSB, nPosX + getWidth() - 1, nPosY + ImageManager.getImage(Images.unitsFrame).getHeight(), 1, getStatsHeight());
/*     */     
/*  75 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.75F));
/*  76 */     Images.gradientFull.draw(oSB, nPosX, nPosY + ImageManager.getImage(Images.unitsFrame).getHeight() - 2 - CFG.PADDING * 2 - CFG.TEXT_HEIGHT_SMALL, this.iAttackWidth + CFG.PADDING * 5 + this.attackIconWidth, CFG.PADDING * 2 + CFG.TEXT_HEIGHT_SMALL);
/*  77 */     Images.gradientFull.draw(oSB, nPosX + getWidth() - CFG.PADDING * 5 - this.iDefenseWidth - this.defenseIconWidth, nPosY + ImageManager.getImage(Images.unitsFrame).getHeight() - 2 - CFG.PADDING * 2 - CFG.TEXT_HEIGHT_SMALL, this.iDefenseWidth + CFG.PADDING * 5 + this.iDefenseWidth, CFG.PADDING * 2 + CFG.TEXT_HEIGHT_SMALL);
/*     */     
/*  79 */     oSB.setColor(new Color(0.0F, 0.0F, 0.0F, 0.6F));
/*  80 */     Images.gradientXY.draw(oSB, nPosX, nPosY + ImageManager.getImage(Images.unitsFrame).getHeight() - 2 - CFG.PADDING * 2 - CFG.TEXT_HEIGHT_SMALL, this.iAttackWidth + CFG.PADDING * 5 + this.attackIconWidth, CFG.PADDING * 2 + CFG.TEXT_HEIGHT_SMALL);
/*  81 */     Images.gradientXY.draw(oSB, nPosX + getWidth() - CFG.PADDING * 5 - this.iDefenseWidth - this.defenseIconWidth, nPosY + ImageManager.getImage(Images.unitsFrame).getHeight() - 2 - CFG.PADDING * 2 - CFG.TEXT_HEIGHT_SMALL, this.iDefenseWidth + CFG.PADDING * 5 + this.iDefenseWidth, CFG.PADDING * 2 + CFG.TEXT_HEIGHT_SMALL);
/*     */     
/*  83 */     oSB.setColor(Color.WHITE);
/*     */     
/*  85 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD_SMALL, this.sTextName, nPosX + getWidth() / 2 - this.iTextNameWidth / 2, nPosY + ImageManager.getImage(Images.unitsFrame).getHeight() + CFG.PADDING, Colors.HOVER_GOLD);
/*  86 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_REGULAR_SMALL, this.sText, nPosX + getWidth() / 2 - this.iTextWidth / 2, nPosY + ImageManager.getImage(Images.unitsFrame).getHeight() + CFG.PADDING * 2 + CFG.TEXT_HEIGHT_SMALL, Colors.BUTTON_TEXT);
/*     */     
/*  88 */     ImageManager.getImage(Images.attack).draw(oSB, nPosX + CFG.PADDING * 2, nPosY + ImageManager.getImage(Images.unitsFrame).getHeight() - 2 - CFG.TEXT_HEIGHT_SMALL / 2 - this.attackIconHeight / 2 - CFG.PADDING, this.attackIconWidth, this.attackIconHeight);
/*  89 */     ImageManager.getImage(Images.defense).draw(oSB, nPosX + getWidth() - CFG.PADDING * 2 - this.defenseIconWidth, nPosY + ImageManager.getImage(Images.unitsFrame).getHeight() - 2 - CFG.TEXT_HEIGHT_SMALL / 2 - this.defenseIconHeight / 2 - CFG.PADDING, this.defenseIconWidth, this.defenseIconHeight);
/*     */     
/*  91 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD_SMALL, "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getAttack(this.iCivID), nPosX + CFG.PADDING * 3 + this.attackIconWidth, nPosY + ImageManager.getImage(Images.unitsFrame).getHeight() - 2 - CFG.TEXT_HEIGHT_SMALL - CFG.PADDING, Colors.HOVER_IMPORTANT);
/*  92 */     Renderer.drawTextWithShadow(oSB, CFG.FONT_BOLD_SMALL, "" + ((ArmyManager.Data_Army)((ArrayList<ArmyManager.Data_Army>)ArmyManager.lArmy.get(this.iUnitTypeID)).get(this.iArmyID)).getDefense(this.iCivID), nPosX + getWidth() - CFG.PADDING * 3 - this.iDefenseWidth - this.defenseIconWidth, nPosY + ImageManager.getImage(Images.unitsFrame).getHeight() - 2 - CFG.TEXT_HEIGHT_SMALL - CFG.PADDING, Colors.HOVER_IMPORTANT);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWidth() {
/*  97 */     return ImageManager.getImage(Images.unitsFrame).getWidth();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight() {
/* 102 */     return ImageManager.getImage(Images.unitsFrame).getHeight() + getStatsHeight();
/*     */   }
/*     */ 
/*     */   
/*     */   public static int getStatsHeight() {
/* 107 */     return CFG.TEXT_HEIGHT_SMALL * 2 + CFG.PADDING * 3;
/*     */   }
/*     */   
/*     */   private final float getImageScale(int iImageID) {
/* 111 */     return CFG.TEXT_HEIGHT / ImageManager.getImage(iImageID).getHeight();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\menuElementHover\MenuElement_HoverElement_Type_Army.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */