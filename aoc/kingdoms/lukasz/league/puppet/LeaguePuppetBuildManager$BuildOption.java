/*    */ package aoc.kingdoms.lukasz.league.puppet;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.CFG;
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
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
/*    */ public final class BuildOption
/*    */ {
/*    */   public final int lordCivID;
/*    */   public final int puppetCivID;
/*    */   public final int provinceID;
/*    */   public final int building;
/*    */   public final int buildingID;
/*    */   public final int cost;
/*    */   public final int time;
/*    */   public final int imageID;
/*    */   public final String buildingName;
/*    */   public final String error;
/*    */   
/*    */   private BuildOption(int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, int paramInt7, int paramInt8, String paramString1, String paramString2) {
/* 41 */     this.lordCivID = paramInt1;
/* 42 */     this.puppetCivID = paramInt2;
/* 43 */     this.provinceID = paramInt3;
/* 44 */     this.building = paramInt4;
/* 45 */     this.buildingID = paramInt5;
/* 46 */     this.cost = paramInt6;
/* 47 */     this.time = paramInt7;
/* 48 */     this.imageID = paramInt8;
/* 49 */     this.buildingName = paramString1;
/* 50 */     this.error = paramString2;
/*    */   }
/*    */   
/*    */   public boolean isValid() {
/* 54 */     return (this.error == null);
/*    */   }
/*    */   
/*    */   public String getProvinceName() {
/*    */     try {
/* 59 */       return Game.getProvince(this.provinceID).getProvinceName();
/* 60 */     } catch (Exception exception) {
/* 61 */       CFG.exceptionStack(exception);
/* 62 */       return "Bilinmeyen Il";
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\LeaguePuppetBuildManager$BuildOption.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */