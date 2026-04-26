/*    */ package aoc.kingdoms.lukasz.map.plague;
/*    */ 
/*    */ 
/*    */ public class ProvincePlague
/*    */ {
/*  6 */   public int id = 0;
/*    */   
/*  8 */   public int sinceTurnID = 0;
/*  9 */   public int deaths = 0;
/* 10 */   public float turnsLeft = 0.0F;
/*    */   
/*    */   public ProvincePlague() {}
/*    */   
/*    */   public ProvincePlague(int iPlagueID_InGame, int iSinceTurnID, float iDurationTurnsLeft, int iDeaths) {
/* 15 */     this.id = iPlagueID_InGame;
/* 16 */     this.sinceTurnID = iSinceTurnID;
/* 17 */     this.turnsLeft = iDurationTurnsLeft;
/* 18 */     this.deaths = iDeaths;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\map\plague\ProvincePlague.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */