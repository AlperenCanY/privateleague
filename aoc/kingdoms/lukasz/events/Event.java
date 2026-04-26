/*     */ package aoc.kingdoms.lukasz.events;
/*     */ 
/*     */ import aoc.kingdoms.lukasz.events.triggers.EventTrigger;
/*     */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class Event
/*     */ {
/*     */   public String id;
/*  12 */   public String title = "";
/*  13 */   public String desc = "";
/*  14 */   public String mission_desc = "";
/*     */   
/*  16 */   public String image = null;
/*     */   
/*     */   public boolean only_once = true;
/*     */   
/*  20 */   public int mission_image = 0;
/*     */   
/*     */   public boolean show_in_missions = false;
/*     */   
/*     */   public boolean popUp = false;
/*     */   
/*     */   public boolean run_in_background = false;
/*     */   
/*     */   public boolean possible_to_run = true;
/*  29 */   public int runCivsID = 0;
/*     */ 
/*     */ 
/*     */   
/*  33 */   public List<EventOption> options = new ArrayList<>();
/*     */   
/*  35 */   public List<EventTrigger> triggersAnd = new ArrayList<>();
/*  36 */   public List<EventTrigger> triggersAndNot = new ArrayList<>();
/*     */   
/*  38 */   public List<EventTrigger> triggersOr = new ArrayList<>();
/*  39 */   public List<EventTrigger> triggersOrNot = new ArrayList<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public void addTrigger(EventTrigger trigger, int typeID) {
/*  44 */     switch (typeID) {
/*     */       case 0:
/*  46 */         this.triggersAnd.add(trigger);
/*     */         break;
/*     */       
/*     */       case 1:
/*  50 */         this.triggersAndNot.add(trigger);
/*     */         break;
/*     */       
/*     */       case 2:
/*  54 */         this.triggersOr.add(trigger);
/*     */         break;
/*     */       
/*     */       case 3:
/*  58 */         this.triggersOrNot.add(trigger);
/*     */         break;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final boolean runTriggers(int iCivID) {
/*  67 */     int iProvinceID = 0;
/*     */     int i;
/*  69 */     for (i = this.triggersOr.size() - 1; i >= 0; i--) {
/*     */       try {
/*  71 */         if (((EventTrigger)this.triggersOr.get(i)).runTriggers(iCivID, iProvinceID)) {
/*  72 */           return true;
/*     */         }
/*  74 */       } catch (Exception ex) {
/*  75 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     } 
/*     */     
/*  79 */     for (i = this.triggersOrNot.size() - 1; i >= 0; i--) {
/*     */       try {
/*  81 */         if (!((EventTrigger)this.triggersOrNot.get(i)).runTriggers(iCivID, iProvinceID)) {
/*  82 */           return true;
/*     */         }
/*  84 */       } catch (Exception ex) {
/*  85 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     } 
/*     */     
/*  89 */     for (i = this.triggersAnd.size() - 1; i >= 0; i--) {
/*     */       try {
/*  91 */         if (!((EventTrigger)this.triggersAnd.get(i)).runTriggers(iCivID, iProvinceID)) {
/*  92 */           return false;
/*     */         }
/*  94 */       } catch (Exception ex) {
/*  95 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     } 
/*     */     
/*  99 */     for (i = this.triggersAndNot.size() - 1; i >= 0; i--) {
/*     */       try {
/* 101 */         if (((EventTrigger)this.triggersAndNot.get(i)).runTriggers(iCivID, iProvinceID)) {
/* 102 */           return false;
/*     */         }
/* 104 */       } catch (Exception ex) {
/* 105 */         CFG.exceptionStack(ex);
/*     */       } 
/*     */     } 
/*     */     
/* 109 */     return (this.triggersAnd.size() > 0 || this.triggersAndNot.size() > 0);
/*     */   }
/*     */   
/*     */   public boolean addEvent() {
/* 113 */     return (this.triggersAnd.size() + this.triggersOr.size() + this.triggersOrNot.size() + this.triggersAndNot.size() > 0 && this.options.size() > 0);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\aoc\kingdoms\lukasz\events\Event.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */