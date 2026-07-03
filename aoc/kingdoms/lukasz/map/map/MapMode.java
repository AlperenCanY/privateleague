/*    */ package aoc.kingdoms.lukasz.map.map;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import aoc.kingdoms.lukasz.jakowski.SoundsManager;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceDraw;
/*    */ import aoc.kingdoms.lukasz.map.province.ProvinceHover;
/*    */ 
/*    */ public class MapMode
/*    */ {
/*    */   public ProvinceDraw.DrawProvinces drawProvinces;
/*    */   public ProvinceHover.ProvinceHoverBuild provinceHoverBuild;
/*    */   
/*    */   public MapMode(ProvinceDraw.DrawProvinces drawProvinces, ProvinceHover.ProvinceHoverBuild provinceHoverBuild) {
/* 14 */     this.drawProvinces = drawProvinces;
/* 15 */     this.provinceHoverBuild = provinceHoverBuild;
/*    */   }
/*    */ 
/*    */   
/*    */   public void enableViewAction() {}
/*    */   
/*    */   public void playSFX_ProvinceClick() {
/* 22 */     Game.soundsManager.playSound(SoundsManager.SOUND_PROVINCE, SoundsManager.PERC_VOLUME_SELECT_PROVINCE);
/*    */   }
/*    */   
/*    */   public void disableViewAction() {}
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\map\MapMode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */