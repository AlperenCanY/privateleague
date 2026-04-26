/*     */ package aoc.kingdoms.lukasz.map.map;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import aoc.kingdoms.lukasz.jakowski.FileManager;
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.jakowski.Renderer.Renderer;
/*     */ import aoc.kingdoms.lukasz.textures.Image;
/*     */ import aoc.kingdoms.lukasz.textures.ImageManager;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/*     */ import com.badlogic.gdx.utils.Json;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MapOver
/*     */ {
/*     */   public List<Overlay> lOver;
/*  23 */   public int iOverSize = 0;
/*     */   
/*  25 */   public List<Image> overTile = new ArrayList<>();
/*  26 */   public List<Image> overMask = new ArrayList<>();
/*     */ 
/*     */   
/*     */   public static class Config
/*     */   {
/*     */     public String Age_of_History;
/*     */     
/*     */     public ArrayList Overlay;
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Overlay
/*     */   {
/*     */     public String Tile;
/*     */     public String Mask;
/*     */     public float Scale;
/*     */     public float Alpha;
/*     */     public float AlphaScale;
/*     */     public float AlphaScaleZoomOut;
/*     */     public float ExtraColor;
/*     */     public float u_maskScale;
/*     */     public float u_maskScaleY;
/*     */   }
/*     */   
/*     */   public final void loadOverlay(String sFile) {
/*  51 */     Config data = new Config();
/*  52 */     Json json = new Json();
/*  53 */     json.setElementType(Config.class, "Overlay", Overlay.class);
/*     */     
/*  55 */     data = (Config)json.fromJson(Config.class, FileManager.loadFile("map/" + Game.map.getFile_ActiveMap_Path() + "background/overlays/" + sFile).reader("UTF8"));
/*     */     
/*  57 */     this.lOver = new ArrayList<>();
/*     */     
/*  59 */     for (Object obj : data.Overlay) {
/*  60 */       this.lOver.add((Overlay)obj);
/*     */     }
/*     */     
/*  63 */     this.iOverSize = this.lOver.size();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean loadOverlayImages() {
/*  69 */     int i = MapBG.loadMapBG_FileID++; if (i < this.iOverSize) {
/*  70 */       this.overTile.add(new Image(ImageManager.loadTexture_RGB888("map/" + Game.map.getFile_ActiveMap_Path() + "background/overlays/" + ((Overlay)this.lOver.get(i)).Tile), Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat));
/*     */ 
/*     */       
/*  73 */       return true;
/*     */     } 
/*     */     
/*  76 */     return false;
/*     */   }
/*     */   
/*     */   public final boolean loadOverlayImages_2() {
/*  80 */     int i = MapBG.loadMapBG_FileID++; if (i < this.iOverSize) {
/*  81 */       this.overMask.add(new Image(ImageManager.loadTexture("map/" + Game.map.getFile_ActiveMap_Path() + "background/overlays/" + (Game.highTextureSettings ? "high/" : "low/") + ((Overlay)this.lOver.get(i)).Mask), Texture.TextureFilter.Linear, Texture.TextureWrap.Repeat));
/*     */ 
/*     */       
/*  84 */       ((Overlay)this.lOver.get(i)).u_maskScale = ((Image)this.overMask.get(i)).getWidth() / ((Image)this.overTile.get(i)).getWidth() * ((Overlay)this.lOver.get(i)).Scale;
/*  85 */       ((Overlay)this.lOver.get(i)).u_maskScaleY = ((Image)this.overMask.get(i)).getHeight() / ((Image)this.overTile.get(i)).getHeight() * ((Overlay)this.lOver.get(i)).Scale;
/*     */       
/*  87 */       return true;
/*     */     } 
/*     */     
/*  90 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void drawMapOverlay(SpriteBatch oSB, int nPosX, int nPosY, float fAlpha) {
/*     */     try {
/*  97 */       oSB.setShader(Renderer.shaderAlpha_Map);
/*     */       int i;
/*  99 */       for (i = 0; i < this.iOverSize; i++) {
/* 100 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (((Overlay)this.lOver.get(i)).Alpha + ((Game.mapScale.getCurrentScale() < 1.0F) ? (((Overlay)this.lOver.get(i)).AlphaScaleZoomOut * Game.mapScale.getCurrentScale()) : ((Overlay)this.lOver.get(i)).AlphaScaleZoomOut) + Game.mapScale.getCurrentScale() * ((Overlay)this.lOver.get(i)).AlphaScale) * fAlpha));
/*     */         
/* 102 */         Renderer.shaderAlpha_Map.setUniformf("u_maskScale", ((Overlay)this.lOver.get(i)).u_maskScale);
/* 103 */         Renderer.shaderAlpha_Map.setUniformf("u_maskScaleY", ((Overlay)this.lOver.get(i)).u_maskScaleY);
/* 104 */         Renderer.shaderAlpha_Map.setUniformf("u_extraColor", ((Overlay)this.lOver.get(i)).ExtraColor);
/*     */         
/* 106 */         ((Image)this.overMask.get(i)).getTexture().bind(1);
/* 107 */         Gdx.gl.glActiveTexture(33984);
/*     */         
/* 109 */         ((Image)this.overTile.get(i)).draw(oSB, nPosX, nPosY, MapBG.iWidthOfMap, MapBG.iHeightOfMap);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 114 */         oSB.flush();
/*     */       } 
/*     */       
/* 117 */       if (Game.mapBG.secondSideOfMap) {
/* 118 */         for (i = 0; i < this.iOverSize; i++) {
/* 119 */           oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (((Overlay)this.lOver.get(i)).Alpha + ((Game.mapScale.getCurrentScale() < 1.0F) ? (((Overlay)this.lOver.get(i)).AlphaScaleZoomOut * Game.mapScale.getCurrentScale()) : ((Overlay)this.lOver.get(i)).AlphaScaleZoomOut) + Game.mapScale.getCurrentScale() * ((Overlay)this.lOver.get(i)).AlphaScale) * fAlpha));
/*     */           
/* 121 */           Renderer.shaderAlpha_Map.setUniformf("u_maskScale", ((Overlay)this.lOver.get(i)).u_maskScale);
/* 122 */           Renderer.shaderAlpha_Map.setUniformf("u_maskScaleY", ((Overlay)this.lOver.get(i)).u_maskScaleY);
/* 123 */           Renderer.shaderAlpha_Map.setUniformf("u_extraColor", ((Overlay)this.lOver.get(i)).ExtraColor);
/*     */           
/* 125 */           ((Image)this.overMask.get(i)).getTexture().bind(1);
/* 126 */           Gdx.gl.glActiveTexture(33984);
/*     */           
/* 128 */           ((Image)this.overTile.get(i)).draw(oSB, nPosX + Game.mapBG
/* 129 */               .getWidth(), nPosY, MapBG.iWidthOfMap, MapBG.iHeightOfMap);
/*     */ 
/*     */ 
/*     */           
/* 133 */           oSB.flush();
/*     */         } 
/*     */       }
/* 136 */     } catch (Exception ex) {
/* 137 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 140 */     oSB.setShader(Renderer.shaderDefault);
/* 141 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */   
/*     */   public void drawMapOverlaySea(SpriteBatch oSB, int nPosX, int nPosY, float fAlpha) {
/*     */     try {
/* 146 */       oSB.setShader(Renderer.shaderAlpha_MapSea);
/*     */       int i;
/* 148 */       for (i = 0; i < this.iOverSize; i++) {
/* 149 */         oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (((Overlay)this.lOver.get(i)).Alpha + ((Game.mapScale.getCurrentScale() < 1.0F) ? (((Overlay)this.lOver.get(i)).AlphaScaleZoomOut * Game.mapScale.getCurrentScale()) : ((Overlay)this.lOver.get(i)).AlphaScaleZoomOut) + Game.mapScale.getCurrentScale() * ((Overlay)this.lOver.get(i)).AlphaScale) * fAlpha));
/*     */         
/* 151 */         Renderer.shaderAlpha_MapSea.setUniformf("u_maskScale", ((Overlay)this.lOver.get(i)).u_maskScale);
/* 152 */         Renderer.shaderAlpha_MapSea.setUniformf("u_maskScaleY", ((Overlay)this.lOver.get(i)).u_maskScaleY);
/* 153 */         Renderer.shaderAlpha_MapSea.setUniformf("u_extraColor", ((Overlay)this.lOver.get(i)).ExtraColor);
/*     */         
/* 155 */         ((Image)this.overMask.get(i)).getTexture().bind(1);
/* 156 */         Gdx.gl.glActiveTexture(33984);
/*     */         
/* 158 */         ((Image)this.overTile.get(i)).draw(oSB, nPosX, nPosY, MapBG.iWidthOfMap, MapBG.iHeightOfMap);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 163 */         oSB.flush();
/*     */       } 
/*     */       
/* 166 */       if (Game.mapBG.secondSideOfMap) {
/* 167 */         for (i = 0; i < this.iOverSize; i++) {
/* 168 */           oSB.setColor(new Color(1.0F, 1.0F, 1.0F, (((Overlay)this.lOver.get(i)).Alpha + ((Game.mapScale.getCurrentScale() < 1.0F) ? (((Overlay)this.lOver.get(i)).AlphaScaleZoomOut * Game.mapScale.getCurrentScale()) : ((Overlay)this.lOver.get(i)).AlphaScaleZoomOut) + Game.mapScale.getCurrentScale() * ((Overlay)this.lOver.get(i)).AlphaScale) * fAlpha));
/*     */           
/* 170 */           Renderer.shaderAlpha_MapSea.setUniformf("u_maskScale", ((Overlay)this.lOver.get(i)).u_maskScale);
/* 171 */           Renderer.shaderAlpha_MapSea.setUniformf("u_maskScaleY", ((Overlay)this.lOver.get(i)).u_maskScaleY);
/* 172 */           Renderer.shaderAlpha_MapSea.setUniformf("u_extraColor", ((Overlay)this.lOver.get(i)).ExtraColor);
/*     */           
/* 174 */           ((Image)this.overMask.get(i)).getTexture().bind(1);
/* 175 */           Gdx.gl.glActiveTexture(33984);
/*     */           
/* 177 */           ((Image)this.overTile.get(i)).draw(oSB, nPosX + Game.mapBG
/* 178 */               .getWidth(), nPosY, MapBG.iWidthOfMap, MapBG.iHeightOfMap);
/*     */ 
/*     */ 
/*     */           
/* 182 */           oSB.flush();
/*     */         } 
/*     */       }
/* 185 */     } catch (Exception ex) {
/* 186 */       CFG.exceptionStack(ex);
/*     */     } 
/*     */     
/* 189 */     oSB.setShader(Renderer.shaderDefault);
/* 190 */     oSB.setColor(Color.WHITE);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\MapOver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */