/*    */ package aoc.kingdoms.lukasz.league.puppet.sale;
/*    */ 
/*    */ import aoc.kingdoms.lukasz.jakowski.Game;
/*    */ 
/*    */ public class VassalSaleOffer {
/*    */   public final String offerKey;
/*    */   public final int sellerCivID;
/*    */   public final int buyerCivID;
/*    */   public final int[] vassalCivIDs;
/*    */   public final float askedPrice;
/*    */   public final float suggestedPrice;
/*    */   public final float vassalValue;
/*    */   public final float economyValue;
/*    */   public final float populationValue;
/*    */   public final float resourceValue;
/*    */   public final float strategicValue;
/*    */   public final float acceptanceScore;
/*    */   public final int acceptancePercent;
/*    */   public final int createdTurnID;
/*    */   
/*    */   public VassalSaleOffer(String paramString, int paramInt1, int paramInt2, int[] paramArrayOfint, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, int paramInt3, int paramInt4) {
/* 22 */     this.offerKey = paramString;
/* 23 */     this.sellerCivID = paramInt1;
/* 24 */     this.buyerCivID = paramInt2;
/* 25 */     this.vassalCivIDs = (paramArrayOfint == null) ? new int[0] : paramArrayOfint;
/* 26 */     this.askedPrice = paramFloat1;
/* 27 */     this.suggestedPrice = paramFloat2;
/* 28 */     this.vassalValue = paramFloat3;
/* 29 */     this.economyValue = paramFloat4;
/* 30 */     this.populationValue = paramFloat5;
/* 31 */     this.resourceValue = paramFloat6;
/* 32 */     this.strategicValue = paramFloat7;
/* 33 */     this.acceptanceScore = paramFloat8;
/* 34 */     this.acceptancePercent = paramInt3;
/* 35 */     this.createdTurnID = paramInt4;
/*    */   }
/*    */   
/*    */   public int getVassalCount() {
/* 39 */     return this.vassalCivIDs.length;
/*    */   }
/*    */   
/*    */   public int getFirstVassalCivID() {
/* 43 */     return (this.vassalCivIDs.length > 0) ? this.vassalCivIDs[0] : -1;
/*    */   }
/*    */   
/*    */   public String getVassalNamesText() {
/* 47 */     if (this.vassalCivIDs.length <= 0) {
/* 48 */       return "-";
/*    */     }
/* 50 */     StringBuilder stringBuilder = new StringBuilder();
/* 51 */     for (byte b = 0; b < this.vassalCivIDs.length; b++) {
/* 52 */       if (b > 0) {
/* 53 */         stringBuilder.append(", ");
/*    */       }
/* 55 */       stringBuilder.append(Game.getCiv(this.vassalCivIDs[b]).getCivName());
/*    */     } 
/* 57 */     return stringBuilder.toString();
/*    */   }
/*    */   
/*    */   public boolean isHighChance() {
/* 61 */     return (this.acceptanceScore >= 70.0F);
/*    */   }
/*    */   
/*    */   public boolean isMediumChance() {
/* 65 */     return (this.acceptanceScore >= 40.0F && this.acceptanceScore < 70.0F);
/*    */   }
/*    */   
/*    */   public boolean isLowChance() {
/* 69 */     return (this.acceptanceScore < 40.0F);
/*    */   }
/*    */ }


/* Location:              C:\Users\PC\Downloads\Test16.jar!\aoc\kingdoms\lukasz\league\puppet\sale\VassalSaleOffer.class
 * Java compiler version: 26 (70.0)
 * JD-Core Version:       1.1.3
 */