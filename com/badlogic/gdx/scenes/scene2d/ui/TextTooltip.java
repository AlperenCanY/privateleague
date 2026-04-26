/*    */ package com.badlogic.gdx.scenes.scene2d.ui;
/*    */ 
/*    */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*    */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*    */ import com.badlogic.gdx.utils.Null;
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
/*    */ public class TextTooltip
/*    */   extends Tooltip<Label>
/*    */ {
/*    */   public TextTooltip(@Null String text, Skin skin) {
/* 28 */     this(text, TooltipManager.getInstance(), skin.<TextTooltipStyle>get(TextTooltipStyle.class));
/*    */   }
/*    */   
/*    */   public TextTooltip(@Null String text, Skin skin, String styleName) {
/* 32 */     this(text, TooltipManager.getInstance(), skin.<TextTooltipStyle>get(styleName, TextTooltipStyle.class));
/*    */   }
/*    */   
/*    */   public TextTooltip(@Null String text, TextTooltipStyle style) {
/* 36 */     this(text, TooltipManager.getInstance(), style);
/*    */   }
/*    */   
/*    */   public TextTooltip(@Null String text, TooltipManager manager, Skin skin) {
/* 40 */     this(text, manager, skin.<TextTooltipStyle>get(TextTooltipStyle.class));
/*    */   }
/*    */   
/*    */   public TextTooltip(@Null String text, TooltipManager manager, Skin skin, String styleName) {
/* 44 */     this(text, manager, skin.<TextTooltipStyle>get(styleName, TextTooltipStyle.class));
/*    */   }
/*    */   
/*    */   public TextTooltip(@Null String text, final TooltipManager manager, TextTooltipStyle style) {
/* 48 */     super(null, manager);
/*    */     
/* 50 */     final Label label = new Label(text, style.label);
/* 51 */     label.setWrap(true);
/*    */     
/* 53 */     this.container.setActor(label);
/* 54 */     this.container.width(new Value() {
/*    */           public float get(@Null Actor context) {
/* 56 */             return Math.min(manager.maxWidth, (label.getGlyphLayout()).width);
/*    */           }
/*    */         });
/*    */     
/* 60 */     setStyle(style);
/*    */   }
/*    */   
/*    */   public void setStyle(TextTooltipStyle style) {
/* 64 */     if (style == null) throw new NullPointerException("style cannot be null"); 
/* 65 */     ((Label)this.container.getActor()).setStyle(style.label);
/* 66 */     this.container.setBackground(style.background);
/* 67 */     this.container.maxWidth(style.wrapWidth);
/*    */   }
/*    */ 
/*    */   
/*    */   public static class TextTooltipStyle
/*    */   {
/*    */     public Label.LabelStyle label;
/*    */     
/*    */     @Null
/*    */     public Drawable background;
/*    */     public float wrapWidth;
/*    */     
/*    */     public TextTooltipStyle() {}
/*    */     
/*    */     public TextTooltipStyle(Label.LabelStyle label, @Null Drawable background) {
/* 82 */       this.label = label;
/* 83 */       this.background = background;
/*    */     }
/*    */     
/*    */     public TextTooltipStyle(TextTooltipStyle style) {
/* 87 */       this.label = new Label.LabelStyle(style.label);
/* 88 */       this.background = style.background;
/* 89 */       this.wrapWidth = style.wrapWidth;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\TextTooltip.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */