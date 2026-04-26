/*    */ package com.badlogic.gdx.utils;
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
/*    */ public class IdentityMap<K, V>
/*    */   extends ObjectMap<K, V>
/*    */ {
/*    */   public IdentityMap() {}
/*    */   
/*    */   public IdentityMap(int initialCapacity) {
/* 44 */     super(initialCapacity);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public IdentityMap(int initialCapacity, float loadFactor) {
/* 51 */     super(initialCapacity, loadFactor);
/*    */   }
/*    */ 
/*    */   
/*    */   public IdentityMap(IdentityMap<K, V> map) {
/* 56 */     super(map);
/*    */   }
/*    */   
/*    */   protected int place(K item) {
/* 60 */     return (int)(System.identityHashCode(item) * -7046029254386353131L >>> this.shift);
/*    */   }
/*    */   
/*    */   int locateKey(K key) {
/* 64 */     if (key == null) throw new IllegalArgumentException("key cannot be null."); 
/* 65 */     K[] keyTable = this.keyTable;
/* 66 */     for (int i = place(key);; i = i + 1 & this.mask) {
/* 67 */       K other = keyTable[i];
/* 68 */       if (other == null) return -(i + 1); 
/* 69 */       if (other == key) return i; 
/*    */     } 
/*    */   }
/*    */   
/*    */   public int hashCode() {
/* 74 */     int h = this.size;
/* 75 */     K[] keyTable = this.keyTable;
/* 76 */     V[] valueTable = this.valueTable;
/* 77 */     for (int i = 0, n = keyTable.length; i < n; i++) {
/* 78 */       K key = keyTable[i];
/* 79 */       if (key != null) {
/* 80 */         h += System.identityHashCode(key);
/* 81 */         V value = valueTable[i];
/* 82 */         if (value != null) h += value.hashCode(); 
/*    */       } 
/*    */     } 
/* 85 */     return h;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\IdentityMap.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */