/*    */ package aoc.kingdoms.lukasz.jakowski.Player.More;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class PlayerData
/*    */ {
/* 10 */   public List<String> pinnedArmies = new ArrayList<>();
/*    */   
/* 12 */   public List<Integer> pinnedProvinces = new ArrayList<>();
/*    */   
/* 14 */   public PlayerInvasion invasion = new PlayerInvasion();
/*    */   
/* 16 */   public PlayerEspionage espionage = new PlayerEspionage();
/*    */   
/* 18 */   public List<PlayerActiveEvent> activeEvents = new ArrayList<>();
/*    */   
/* 20 */   public PlayerTechQueue techQueue = new PlayerTechQueue();
/*    */   
/*    */   public boolean wasVassalized = false;
/*    */   
/* 24 */   public int reorganizeArmyStep = 0;
/*    */   
/* 26 */   public int armyImgID = 0;
/*    */   
/* 28 */   public int lowArmyTurnID = -1;
/*    */ 
/*    */ 
/*    */   
/*    */   public void loadUpdate() {
/* 33 */     Game.player.iPinnedArmiesSize = this.pinnedArmies.size();
/* 34 */     Game.player.iPinnedProvincesSize = this.pinnedProvinces.size();
/* 35 */     Game.player.iActiveEventsSize = this.activeEvents.size();
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\More\PlayerData.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */