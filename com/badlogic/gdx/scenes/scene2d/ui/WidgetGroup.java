/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.Group;
/*     */ import com.badlogic.gdx.scenes.scene2d.Stage;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Layout;
/*     */ import com.badlogic.gdx.utils.SnapshotArray;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WidgetGroup
/*     */   extends Group
/*     */   implements Layout
/*     */ {
/*     */   private boolean needsLayout = true;
/*     */   private boolean fillParent;
/*     */   private boolean layoutEnabled = true;
/*     */   
/*     */   public WidgetGroup() {}
/*     */   
/*     */   public WidgetGroup(Actor... actors) {
/*  46 */     for (Actor actor : actors)
/*  47 */       addActor(actor); 
/*     */   }
/*     */   
/*     */   public float getMinWidth() {
/*  51 */     return getPrefWidth();
/*     */   }
/*     */   
/*     */   public float getMinHeight() {
/*  55 */     return getPrefHeight();
/*     */   }
/*     */   
/*     */   public float getPrefWidth() {
/*  59 */     return 0.0F;
/*     */   }
/*     */   
/*     */   public float getPrefHeight() {
/*  63 */     return 0.0F;
/*     */   }
/*     */   
/*     */   public float getMaxWidth() {
/*  67 */     return 0.0F;
/*     */   }
/*     */   
/*     */   public float getMaxHeight() {
/*  71 */     return 0.0F;
/*     */   }
/*     */   
/*     */   public void setLayoutEnabled(boolean enabled) {
/*  75 */     this.layoutEnabled = enabled;
/*  76 */     setLayoutEnabled(this, enabled);
/*     */   }
/*     */   
/*     */   private void setLayoutEnabled(Group parent, boolean enabled) {
/*  80 */     SnapshotArray<Actor> children = parent.getChildren();
/*  81 */     for (int i = 0, n = children.size; i < n; i++) {
/*  82 */       Actor actor = (Actor)children.get(i);
/*  83 */       if (actor instanceof Layout) {
/*  84 */         ((Layout)actor).setLayoutEnabled(enabled);
/*  85 */       } else if (actor instanceof Group) {
/*  86 */         setLayoutEnabled((Group)actor, enabled);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public void validate() {
/*  91 */     if (!this.layoutEnabled)
/*     */       return; 
/*  93 */     Group parent = getParent();
/*  94 */     if (this.fillParent && parent != null) {
/*     */       float parentWidth, parentHeight;
/*  96 */       Stage stage = getStage();
/*  97 */       if (stage != null && parent == stage.getRoot()) {
/*  98 */         parentWidth = stage.getWidth();
/*  99 */         parentHeight = stage.getHeight();
/*     */       } else {
/* 101 */         parentWidth = parent.getWidth();
/* 102 */         parentHeight = parent.getHeight();
/*     */       } 
/* 104 */       if (getWidth() != parentWidth || getHeight() != parentHeight) {
/* 105 */         setWidth(parentWidth);
/* 106 */         setHeight(parentHeight);
/* 107 */         invalidate();
/*     */       } 
/*     */     } 
/*     */     
/* 111 */     if (!this.needsLayout)
/* 112 */       return;  this.needsLayout = false;
/* 113 */     layout();
/*     */ 
/*     */ 
/*     */     
/* 117 */     if (this.needsLayout) {
/* 118 */       if (parent instanceof WidgetGroup)
/* 119 */         return;  for (int i = 0; i < 5; i++) {
/* 120 */         this.needsLayout = false;
/* 121 */         layout();
/* 122 */         if (!this.needsLayout)
/*     */           break; 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean needsLayout() {
/* 129 */     return this.needsLayout;
/*     */   }
/*     */   
/*     */   public void invalidate() {
/* 133 */     this.needsLayout = true;
/*     */   }
/*     */   
/*     */   public void invalidateHierarchy() {
/* 137 */     invalidate();
/* 138 */     Group parent = getParent();
/* 139 */     if (parent instanceof Layout) ((Layout)parent).invalidateHierarchy(); 
/*     */   }
/*     */   
/*     */   protected void childrenChanged() {
/* 143 */     invalidateHierarchy();
/*     */   }
/*     */   
/*     */   protected void sizeChanged() {
/* 147 */     invalidate();
/*     */   }
/*     */   
/*     */   public void pack() {
/* 151 */     setSize(getPrefWidth(), getPrefHeight());
/* 152 */     validate();
/*     */ 
/*     */     
/* 155 */     setSize(getPrefWidth(), getPrefHeight());
/* 156 */     validate();
/*     */   }
/*     */   
/*     */   public void setFillParent(boolean fillParent) {
/* 160 */     this.fillParent = fillParent;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void layout() {}
/*     */ 
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/* 169 */     validate();
/* 170 */     super.draw(batch, parentAlpha);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\WidgetGroup.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */