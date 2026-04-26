/*    */ package com.badlogic.gdx.utils;
/*    */ 
/*    */ import java.util.Comparator;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Sort
/*    */ {
/*    */   private static Sort instance;
/*    */   private TimSort timSort;
/*    */   private ComparableTimSort comparableTimSort;
/*    */   
/*    */   public <T extends Comparable> void sort(Array<T> a) {
/* 31 */     if (this.comparableTimSort == null) this.comparableTimSort = new ComparableTimSort(); 
/* 32 */     this.comparableTimSort.doSort((Object[])a.items, 0, a.size);
/*    */   }
/*    */ 
/*    */   
/*    */   public void sort(Object[] a) {
/* 37 */     if (this.comparableTimSort == null) this.comparableTimSort = new ComparableTimSort(); 
/* 38 */     this.comparableTimSort.doSort(a, 0, a.length);
/*    */   }
/*    */ 
/*    */   
/*    */   public void sort(Object[] a, int fromIndex, int toIndex) {
/* 43 */     if (this.comparableTimSort == null) this.comparableTimSort = new ComparableTimSort(); 
/* 44 */     this.comparableTimSort.doSort(a, fromIndex, toIndex);
/*    */   }
/*    */   
/*    */   public <T> void sort(Array<T> a, Comparator<? super T> c) {
/* 48 */     if (this.timSort == null) this.timSort = new TimSort(); 
/* 49 */     this.timSort.doSort(a.items, (Comparator)c, 0, a.size);
/*    */   }
/*    */   
/*    */   public <T> void sort(T[] a, Comparator<? super T> c) {
/* 53 */     if (this.timSort == null) this.timSort = new TimSort(); 
/* 54 */     this.timSort.doSort(a, (Comparator)c, 0, a.length);
/*    */   }
/*    */   
/*    */   public <T> void sort(T[] a, Comparator<? super T> c, int fromIndex, int toIndex) {
/* 58 */     if (this.timSort == null) this.timSort = new TimSort(); 
/* 59 */     this.timSort.doSort(a, (Comparator)c, fromIndex, toIndex);
/*    */   }
/*    */ 
/*    */   
/*    */   public static Sort instance() {
/* 64 */     if (instance == null) instance = new Sort(); 
/* 65 */     return instance;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\Sort.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */