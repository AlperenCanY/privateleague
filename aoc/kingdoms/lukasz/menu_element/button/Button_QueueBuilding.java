/*     */ package aoc.kingdoms.lukasz.menu_element.button;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.map.BuildingsManager;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceConstructionBuilding;
/*     */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*     */ import aoc.kingdoms.lukasz.menu.Colors;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_Hover;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Flag;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Line;
/*     */ import aoc.kingdoms.lukasz.menu_element.menuElementHover.MenuElement_HoverElement_Type_Text;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import aoc.kingdoms.lukasz.textures.Images;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Button_QueueBuilding
/*     */   extends Button
/*     */ {
/*     */   public ProvinceConstructionBuilding building;
/*     */   public int provinceID;
/*     */   
/*     */   public Button_QueueBuilding(int nPosX, int nPosY, int provinceID, ProvinceConstructionBuilding building) {
/*  34 */     init((String)null, CFG.FONT_BOLD_SMALL, -1, nPosX, nPosY, ImageManager.getImage(Images.unitsFrameMap).getWidth(), ImageManager.getImage(Images.unitsFrameMap).getHeight(), true, true, false, false);
/*  35 */     this.provinceID = provinceID;
/*  36 */     this.building = building;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawButtonBG(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {
/*  41 */     Image progressBarFrame = ImageManager.getImage(Images.progressBarFrame);
/*  42 */     Image progressBarFrameMask = ImageManager.getImage(Images.progressBarFrameMask);
/*  43 */     Image unitsFrameMap = ImageManager.getImage(Images.unitsFrameMap);
/*     */     
/*  45 */     oSB.setShader(Renderer.shaderAlpha);
/*     */     
/*  47 */     ((Image)BuildingsManager.buildingImages.get(((BuildingsManager.Buildings)BuildingsManager.buildings.get(this.building.getBuilding())).ImageID[this.building.getBuildingID()])).getTexture().bind(1);
/*  48 */     Gdx.gl.glActiveTexture(33984);
/*     */     
/*  50 */     ImageManager.getImage(Images.unitsFrameMapMask).draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*  51 */     oSB.flush();
/*  52 */     oSB.setShader(Renderer.shaderDefault);
/*     */     
/*  54 */     unitsFrameMap.draw(oSB, getPosX() + iTranslateX, getPosY() + iTranslateY);
/*     */     
/*  56 */     int tCenterX = (progressBarFrame.getWidth() - progressBarFrameMask.getWidth()) / 2;
/*  57 */     int tCenterY = (progressBarFrame.getHeight() - progressBarFrameMask.getHeight()) / 2;
/*     */     
/*  59 */     oSB.setColor(new Color(ProvinceDraw.progressBarBG));
/*  60 */     progressBarFrameMask.draw(oSB, 
/*  61 */         getPosX() + iTranslateX + tCenterX, 
/*  62 */         getPosY() + iTranslateY + unitsFrameMap.getHeight() - progressBarFrame.getHeight() + tCenterY);
/*     */     
/*  64 */     oSB.setColor(ProvinceDraw.progressBar);
/*  65 */     progressBarFrameMask.draw(oSB, 
/*  66 */         getPosX() + iTranslateX + tCenterX, 
/*  67 */         getPosY() + iTranslateY + unitsFrameMap.getHeight() - progressBarFrame.getHeight() + tCenterY, 
/*  68 */         (int)(progressBarFrameMask.getWidth() * (1.0F - this.building.getConstructionTimeLeft() / this.building.getConstructionTime())), progressBarFrameMask
/*  69 */         .getHeight());
/*     */     
/*  71 */     oSB.setColor(Color.WHITE);
/*     */     
/*  73 */     progressBarFrame.draw(oSB, 
/*  74 */         getPosX() + iTranslateX + unitsFrameMap.getWidth() / 2 - progressBarFrame.getWidth() / 2, 
/*  75 */         getPosY() + iTranslateY + unitsFrameMap.getHeight() - progressBarFrame.getHeight());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void drawText(SpriteBatch oSB, int iTranslateX, int iTranslateY, boolean isActive) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void actionElement() {
/*  85 */     Game.mapCoords.centerToProvinceID(this.provinceID);
/*     */   }
/*     */ 
/*     */   
/*     */   public void actionElementPPM() {
/*  90 */     Game.getProvince(this.provinceID).cancelBuildingConstruction(Game.player.iCivID, this.building.getBuilding(), this.building.getBuildingID());
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildElementHover() {
/*  95 */     List<MenuElement_HoverElement> nElements = new ArrayList<>();
/*  96 */     List<MenuElement_HoverElement_Type> nData = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 102 */     nData.add(new MenuElement_HoverElement_Type_Line());
/* 103 */     nElements.add(new MenuElement_HoverElement(nData));
/* 104 */     nData.clear();
/*     */     
/* 106 */     nData.add(new MenuElement_HoverElement_Type_Text(Game.getProvince(this.provinceID).getProvinceName(), Colors.HOVER_GOLD));
/* 107 */     nData.add(new MenuElement_HoverElement_Type_Flag(Game.getProvince(this.provinceID).getCivID(), CFG.PADDING, 0));
/* 108 */     nElements.add(new MenuElement_HoverElement(nData));
/* 109 */     nData.clear();
/*     */     
/* 111 */     this.menuElementHover = new MenuElement_Hover(nElements);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\menu_element\button\Button_QueueBuilding.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */