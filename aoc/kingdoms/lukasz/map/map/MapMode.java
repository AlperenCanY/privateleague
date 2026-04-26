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


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\map\MapMode.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */