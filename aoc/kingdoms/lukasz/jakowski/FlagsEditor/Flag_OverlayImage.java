/*    */ package aoc.kingdoms.lukasz.jakowski.FlagsEditor;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.textures.Image;
/*    */ import com.badlogic.gdx.Gdx;
/*    */ import com.badlogic.gdx.graphics.Texture;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Flag_OverlayImage
/*    */ {
/* 12 */   public int iOverlayID = 0;
/*    */   public Image imageOverlay;
/*    */   
/*    */   public Flag_OverlayImage(int iOverlayID) {
/* 16 */     this.iOverlayID = iOverlayID;
/* 17 */     this.imageOverlay = new Image(new Texture(Gdx.files.internal("gfx/editorFlags/overlays/" + ((Flag_Overlay)Game.flagManager.lOverlays.get(iOverlayID)).sName + ".png")), Texture.TextureFilter.Linear);
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\jakowski\FlagsEditor\Flag_OverlayImage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */