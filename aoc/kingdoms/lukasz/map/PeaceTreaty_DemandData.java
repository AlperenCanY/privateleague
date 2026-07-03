/*    */ package aoc.kingdoms.lukasz.map;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class PeaceTreaty_DemandData {
/*    */   public int iCivID2;
/*  8 */   public int iRecipientCivID = -1;
/*  9 */   public List<Integer> lProvinces = new ArrayList<>();
/* 10 */   public List<Integer> lProvinceRecipients = new ArrayList<>();
/* 11 */   public List<Integer> lProvinces_Liberate = new ArrayList<>();
/* 12 */   public List<Integer> lSubjectTransfer = new ArrayList<>();
/* 13 */   public List<Integer> lSubjectTransferRecipients = new ArrayList<>();
/* 14 */   public List<Integer> lLiberateCiv = new ArrayList<>();
/* 15 */   public int demandGold = 0;
/*    */   public boolean demandWarReparations = false;
/*    */   public boolean demandVassalization = false;
/*    */   public boolean demandGovernmentChange = false;
/*    */   public boolean demandReligionConversion = false;
/*    */   public boolean demandMilitaryAccess = false;
/*    */   public boolean demandHumiliate = false;
/*    */   public boolean demandReturnProvinces = false;
/*    */   
/*    */   public PeaceTreaty_DemandData() {}
/*    */   
/*    */   public PeaceTreaty_DemandData(int paramInt) {
/* 27 */     this.iCivID2 = paramInt;
/*    */   }
/*    */ }


/* Location:              C:\Users\User\Desktop\privateleague\test74_multiplayer_ready_meeting_gold_20260612.jar!\aoc\kingdoms\lukasz\map\PeaceTreaty_DemandData.class
 * Java compiler version: 23 (67.0)
 * JD-Core Version:       1.1.3
 */