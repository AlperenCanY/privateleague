/*     */ package aoc.kingdoms.lukasz.jakowski.Player.More;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.jakowski.Game;
/*     */ import aoc.kingdoms.lukasz.map.technology.TechnologyTree;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class PlayerTechQueue
/*     */ {
/*  11 */   public List<Integer> lTechQueue = new ArrayList<>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final void buildTechQueue(int iTechID) {
/*  18 */     this.lTechQueue.clear();
/*     */     
/*  20 */     this.lTechQueue.add(Integer.valueOf(iTechID));
/*     */     
/*  22 */     buildTechQueue1(iTechID);
/*  23 */     buildTechQueue2(iTechID);
/*     */ 
/*     */ 
/*     */     
/*  27 */     List<Integer> nQueue = new ArrayList<>();
/*  28 */     List<Integer> nAvailable = new ArrayList<>();
/*     */     
/*  30 */     for (int i = this.lTechQueue.size() - 1; i >= 0; i--) {
/*  31 */       if (Game.getCiv(Game.player.iCivID).getAvailableToResearch(((Integer)this.lTechQueue.get(i)).intValue())) {
/*  32 */         nAvailable.add(this.lTechQueue.get(i));
/*  33 */         this.lTechQueue.remove(i);
/*     */       } 
/*     */     } 
/*     */     
/*  37 */     while (nAvailable.size() > 0) {
/*  38 */       int bestID = 0;
/*     */       
/*  40 */       for (int j = nAvailable.size() - 1; j > 0; j--) {
/*  41 */         if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)nAvailable.get(j)).intValue())).getResearchCost() < ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)nAvailable.get(bestID)).intValue())).getResearchCost() || ((TechnologyTree.Technology)TechnologyTree.lTechnology
/*  42 */           .get(((Integer)nAvailable.get(j)).intValue())).TreeColumn < ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)nAvailable.get(bestID)).intValue())).TreeColumn)
/*     */         {
/*  44 */           bestID = j;
/*     */         }
/*     */       } 
/*     */       
/*  48 */       nQueue.add(nAvailable.get(bestID));
/*  49 */       nAvailable.remove(bestID);
/*     */     } 
/*     */     
/*  52 */     while (this.lTechQueue.size() > 0) {
/*  53 */       int bestID = 0;
/*     */       
/*  55 */       for (int j = this.lTechQueue.size() - 1; j > 0; j--) {
/*  56 */         if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)this.lTechQueue.get(j)).intValue())).TreeColumn < ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)this.lTechQueue.get(bestID)).intValue())).TreeColumn) {
/*  57 */           bestID = j;
/*     */         }
/*     */       } 
/*     */       
/*  61 */       nQueue.add(this.lTechQueue.get(bestID));
/*  62 */       this.lTechQueue.remove(bestID);
/*     */     } 
/*     */     
/*  65 */     this.lTechQueue = nQueue;
/*     */   }
/*     */   
/*     */   private final void buildTechQueue1(int iTechID) {
/*  69 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech >= 0 && 
/*  70 */       !Game.getCiv(Game.player.iCivID).getTechResearched(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech)) {
/*  71 */       addTechQueue(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech);
/*     */       
/*  73 */       buildTechQueue1(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech);
/*  74 */       buildTechQueue2(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private final void buildTechQueue2(int iTechID) {
/*  80 */     if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech2 >= 0 && 
/*  81 */       !Game.getCiv(Game.player.iCivID).getTechResearched(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech2)) {
/*  82 */       addTechQueue(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech2);
/*     */       
/*  84 */       buildTechQueue1(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech2);
/*  85 */       buildTechQueue2(((TechnologyTree.Technology)TechnologyTree.lTechnology.get(iTechID)).RequiredTech2);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private final boolean addTechQueue(int iTechID) {
/*  91 */     if (iTechID < 0) {
/*  92 */       return false;
/*     */     }
/*     */     
/*  95 */     for (int i = this.lTechQueue.size() - 1; i >= 0; i--) {
/*  96 */       if (((Integer)this.lTechQueue.get(i)).intValue() == iTechID) {
/*  97 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 101 */     this.lTechQueue.add(Integer.valueOf(iTechID));
/*     */     
/* 103 */     return true;
/*     */   }
/*     */   
/*     */   public final int getTechQueue() {
/* 107 */     List<Integer> possibleToResearch = new ArrayList<>();
/* 108 */     int bestID = 0;
/*     */     int i;
/* 110 */     for (i = this.lTechQueue.size() - 1; i >= 0; i--) {
/* 111 */       if (Game.getCiv(Game.player.iCivID).getAvailableToResearch(((Integer)this.lTechQueue.get(i)).intValue()) && !Game.getCiv(Game.player.iCivID).getTechResearched(((Integer)this.lTechQueue.get(i)).intValue())) {
/* 112 */         possibleToResearch.add(this.lTechQueue.get(i));
/*     */       }
/*     */     } 
/*     */     
/* 116 */     if (possibleToResearch.size() > 0) {
/* 117 */       for (i = possibleToResearch.size() - 1; i >= 1; i--) {
/* 118 */         if (((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)possibleToResearch.get(i)).intValue())).getResearchCost() < ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)possibleToResearch.get(bestID)).intValue())).getResearchCost() || ((TechnologyTree.Technology)TechnologyTree.lTechnology
/* 119 */           .get(((Integer)possibleToResearch.get(i)).intValue())).TreeColumn < ((TechnologyTree.Technology)TechnologyTree.lTechnology.get(((Integer)possibleToResearch.get(bestID)).intValue())).TreeColumn) {
/* 120 */           bestID = i;
/*     */         }
/*     */       } 
/*     */       
/* 124 */       for (i = this.lTechQueue.size() - 1; i >= 0; i--) {
/* 125 */         if (this.lTechQueue.get(i) == possibleToResearch.get(bestID)) {
/* 126 */           this.lTechQueue.remove(i);
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/* 131 */       return ((Integer)possibleToResearch.get(bestID)).intValue();
/*     */     } 
/*     */     
/* 134 */     return -1;
/*     */   }
/*     */   
/*     */   public int getTechIsInQueue(int iTechID) {
/* 138 */     for (int i = this.lTechQueue.size() - 1; i >= 0; i--) {
/* 139 */       if (((Integer)this.lTechQueue.get(i)).intValue() == iTechID) {
/* 140 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 144 */     return -1;
/*     */   }
/*     */   
/*     */   public void clearTechQueue() {
/* 148 */     this.lTechQueue.clear();
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\jakowski\Player\More\PlayerTechQueue.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */