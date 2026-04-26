/*     */ package com.badlogic.gdx.scenes.scene2d.ui;
/*     */ 
/*     */ import com.badlogic.gdx.Application;
/*     */ import com.badlogic.gdx.Gdx;
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.g2d.Batch;
/*     */ import com.badlogic.gdx.math.Rectangle;
/*     */ import com.badlogic.gdx.math.Vector2;
/*     */ import com.badlogic.gdx.scenes.scene2d.Actor;
/*     */ import com.badlogic.gdx.scenes.scene2d.EventListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.Group;
/*     */ import com.badlogic.gdx.scenes.scene2d.InputEvent;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Layout;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.Selection;
/*     */ import com.badlogic.gdx.scenes.scene2d.utils.UIUtils;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.Null;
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
/*     */ public class Tree<N extends Tree.Node, V>
/*     */   extends WidgetGroup
/*     */ {
/*  47 */   private static final Vector2 tmp = new Vector2();
/*     */   
/*     */   TreeStyle style;
/*  50 */   final Array<N> rootNodes = new Array();
/*     */   final Selection<N> selection;
/*  52 */   float ySpacing = 4.0F; float iconSpacingLeft = 2.0F; float iconSpacingRight = 2.0F; float paddingLeft; float paddingRight; float indentSpacing; private float prefWidth; private float prefHeight;
/*     */   private boolean sizeInvalid = true;
/*     */   private N foundNode;
/*     */   private N overNode;
/*     */   N rangeStart;
/*     */   private ClickListener clickListener;
/*     */   
/*     */   public Tree(Skin skin) {
/*  60 */     this(skin.<TreeStyle>get(TreeStyle.class));
/*     */   }
/*     */   
/*     */   public Tree(Skin skin, String styleName) {
/*  64 */     this(skin.<TreeStyle>get(styleName, TreeStyle.class));
/*     */   }
/*     */   
/*     */   public Tree(TreeStyle style) {
/*  68 */     this.selection = new Selection<N>() {
/*     */         protected void changed() {
/*  70 */           switch (size()) {
/*     */             case 0:
/*  72 */               Tree.this.rangeStart = null;
/*     */               break;
/*     */             case 1:
/*  75 */               Tree.this.rangeStart = (N)first();
/*     */               break;
/*     */           } 
/*     */         }
/*     */       };
/*  80 */     this.selection.setActor((Actor)this);
/*  81 */     this.selection.setMultiple(true);
/*  82 */     setStyle(style);
/*  83 */     initialize();
/*     */   }
/*     */   
/*     */   private void initialize() {
/*  87 */     addListener((EventListener)(this.clickListener = new ClickListener() {
/*     */           public void clicked(InputEvent event, float x, float y) {
/*  89 */             N node = (N)Tree.this.getNodeAt(y);
/*  90 */             if (node == null)
/*  91 */               return;  if (node != Tree.this.getNodeAt(getTouchDownY()))
/*  92 */               return;  if (Tree.this.selection.getMultiple() && Tree.this.selection.notEmpty() && UIUtils.shift()) {
/*     */               
/*  94 */               if (Tree.this.rangeStart == null) Tree.this.rangeStart = node; 
/*  95 */               N rangeStart = Tree.this.rangeStart;
/*  96 */               if (!UIUtils.ctrl()) Tree.this.selection.clear(); 
/*  97 */               float start = ((Tree.Node)rangeStart).actor.getY(), end = ((Tree.Node)node).actor.getY();
/*  98 */               if (start > end) {
/*  99 */                 Tree.this.selectNodes(Tree.this.rootNodes, end, start);
/*     */               } else {
/* 101 */                 Tree.this.selectNodes(Tree.this.rootNodes, start, end);
/* 102 */                 Tree.this.selection.items().orderedItems().reverse();
/*     */               } 
/*     */               
/* 105 */               Tree.this.selection.fireChangeEvent();
/* 106 */               Tree.this.rangeStart = rangeStart;
/*     */               return;
/*     */             } 
/* 109 */             if (((Tree.Node)node).children.size > 0 && (!Tree.this.selection.getMultiple() || !UIUtils.ctrl())) {
/*     */               
/* 111 */               float rowX = ((Tree.Node)node).actor.getX();
/* 112 */               if (((Tree.Node)node).icon != null) rowX -= Tree.this.iconSpacingRight + ((Tree.Node)node).icon.getMinWidth(); 
/* 113 */               if (x < rowX) {
/* 114 */                 node.setExpanded(!((Tree.Node)node).expanded);
/*     */                 return;
/*     */               } 
/*     */             } 
/* 118 */             if (!node.isSelectable())
/* 119 */               return;  Tree.this.selection.choose(node);
/* 120 */             if (!Tree.this.selection.isEmpty()) Tree.this.rangeStart = node; 
/*     */           }
/*     */           
/*     */           public boolean mouseMoved(InputEvent event, float x, float y) {
/* 124 */             Tree.this.setOverNode(Tree.this.getNodeAt(y));
/* 125 */             return false;
/*     */           }
/*     */           
/*     */           public void enter(InputEvent event, float x, float y, int pointer, Actor fromActor) {
/* 129 */             super.enter(event, x, y, pointer, fromActor);
/* 130 */             Tree.this.setOverNode(Tree.this.getNodeAt(y));
/*     */           }
/*     */           
/*     */           public void exit(InputEvent event, float x, float y, int pointer, @Null Actor toActor) {
/* 134 */             super.exit(event, x, y, pointer, toActor);
/* 135 */             if (toActor == null || !toActor.isDescendantOf((Actor)Tree.this)) Tree.this.setOverNode((Object)null); 
/*     */           }
/*     */         }));
/*     */   }
/*     */   
/*     */   public void setStyle(TreeStyle style) {
/* 141 */     this.style = style;
/*     */ 
/*     */     
/* 144 */     if (this.indentSpacing == 0.0F) this.indentSpacing = plusMinusWidth(); 
/*     */   }
/*     */   
/*     */   public void add(N node) {
/* 148 */     insert(this.rootNodes.size, node);
/*     */   }
/*     */   public void insert(int index, N node) {
/*     */     int actorIndex;
/* 152 */     if (((Node)node).parent != null) {
/* 153 */       ((Node)node).parent.remove(node);
/* 154 */       ((Node)node).parent = null;
/*     */     } else {
/* 156 */       int existingIndex = this.rootNodes.indexOf(node, true);
/* 157 */       if (existingIndex != -1) {
/* 158 */         if (existingIndex == index)
/* 159 */           return;  if (existingIndex < index) index--; 
/* 160 */         this.rootNodes.removeIndex(existingIndex);
/* 161 */         int i = ((Node)node).actor.getZIndex();
/* 162 */         if (i != -1) node.removeFromTree(this, i);
/*     */       
/*     */       } 
/*     */     } 
/* 166 */     this.rootNodes.insert(index, node);
/*     */ 
/*     */     
/* 169 */     if (index == 0) {
/* 170 */       actorIndex = 0;
/* 171 */     } else if (index < this.rootNodes.size - 1) {
/* 172 */       actorIndex = ((Node)this.rootNodes.get(index + 1)).actor.getZIndex();
/*     */     } else {
/* 174 */       Node node1 = (Node)this.rootNodes.get(index - 1);
/* 175 */       actorIndex = node1.actor.getZIndex() + node1.countActors();
/*     */     } 
/* 177 */     node.addToTree(this, actorIndex);
/*     */   }
/*     */   
/*     */   public void remove(N node) {
/* 181 */     if (((Node)node).parent != null) {
/* 182 */       ((Node)node).parent.remove(node);
/*     */       return;
/*     */     } 
/* 185 */     if (!this.rootNodes.removeValue(node, true))
/* 186 */       return;  int actorIndex = ((Node)node).actor.getZIndex();
/* 187 */     if (actorIndex != -1) node.removeFromTree(this, actorIndex);
/*     */   
/*     */   }
/*     */   
/*     */   public void clearChildren(boolean unfocus) {
/* 192 */     super.clearChildren(unfocus);
/* 193 */     setOverNode((N)null);
/* 194 */     this.rootNodes.clear();
/* 195 */     this.selection.clear();
/*     */   }
/*     */   
/*     */   public void invalidate() {
/* 199 */     super.invalidate();
/* 200 */     this.sizeInvalid = true;
/*     */   }
/*     */   
/*     */   private float plusMinusWidth() {
/* 204 */     float width = Math.max(this.style.plus.getMinWidth(), this.style.minus.getMinWidth());
/* 205 */     if (this.style.plusOver != null) width = Math.max(width, this.style.plusOver.getMinWidth()); 
/* 206 */     if (this.style.minusOver != null) width = Math.max(width, this.style.minusOver.getMinWidth()); 
/* 207 */     return width;
/*     */   }
/*     */   
/*     */   private void computeSize() {
/* 211 */     this.sizeInvalid = false;
/* 212 */     this.prefWidth = plusMinusWidth();
/* 213 */     this.prefHeight = 0.0F;
/* 214 */     computeSize(this.rootNodes, 0.0F, this.prefWidth);
/* 215 */     this.prefWidth += this.paddingLeft + this.paddingRight;
/*     */   }
/*     */   
/*     */   private void computeSize(Array<N> nodes, float indent, float plusMinusWidth) {
/* 219 */     float ySpacing = this.ySpacing;
/* 220 */     float spacing = this.iconSpacingLeft + this.iconSpacingRight;
/* 221 */     for (int i = 0, n = nodes.size; i < n; i++) {
/* 222 */       Node node = (Node)nodes.get(i);
/* 223 */       float rowWidth = indent + plusMinusWidth;
/* 224 */       A a = node.actor;
/* 225 */       if (a instanceof Layout) {
/* 226 */         Layout layout = (Layout)a;
/* 227 */         rowWidth += layout.getPrefWidth();
/* 228 */         node.height = layout.getPrefHeight();
/*     */       } else {
/* 230 */         rowWidth += a.getWidth();
/* 231 */         node.height = a.getHeight();
/*     */       } 
/* 233 */       if (node.icon != null) {
/* 234 */         rowWidth += spacing + node.icon.getMinWidth();
/* 235 */         node.height = Math.max(node.height, node.icon.getMinHeight());
/*     */       } 
/* 237 */       this.prefWidth = Math.max(this.prefWidth, rowWidth);
/* 238 */       this.prefHeight += node.height + ySpacing;
/* 239 */       if (node.expanded) computeSize(node.children, indent + this.indentSpacing, plusMinusWidth); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void layout() {
/* 244 */     if (this.sizeInvalid) computeSize(); 
/* 245 */     layout(this.rootNodes, this.paddingLeft, getHeight() - this.ySpacing / 2.0F, plusMinusWidth());
/*     */   }
/*     */   
/*     */   private float layout(Array<N> nodes, float indent, float y, float plusMinusWidth) {
/* 249 */     float ySpacing = this.ySpacing;
/* 250 */     float iconSpacingLeft = this.iconSpacingLeft;
/* 251 */     float spacing = iconSpacingLeft + this.iconSpacingRight;
/* 252 */     for (int i = 0, n = nodes.size; i < n; i++) {
/* 253 */       Node node = (Node)nodes.get(i);
/* 254 */       float x = indent + plusMinusWidth;
/* 255 */       if (node.icon != null) {
/* 256 */         x += spacing + node.icon.getMinWidth();
/*     */       } else {
/* 258 */         x += iconSpacingLeft;
/* 259 */       }  if (node.actor instanceof Layout) ((Layout)node.actor).pack(); 
/* 260 */       y -= node.getHeight();
/* 261 */       node.actor.setPosition(x, y);
/* 262 */       y -= ySpacing;
/* 263 */       if (node.expanded) y = layout(node.children, indent + this.indentSpacing, y, plusMinusWidth); 
/*     */     } 
/* 265 */     return y;
/*     */   }
/*     */   
/*     */   public void draw(Batch batch, float parentAlpha) {
/* 269 */     drawBackground(batch, parentAlpha);
/* 270 */     Color color = getColor();
/* 271 */     float a = color.a * parentAlpha;
/* 272 */     batch.setColor(color.r, color.g, color.b, a);
/* 273 */     draw(batch, color.r, color.g, color.b, a, this.rootNodes, this.paddingLeft, plusMinusWidth());
/* 274 */     super.draw(batch, parentAlpha);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void drawBackground(Batch batch, float parentAlpha) {
/* 279 */     if (this.style.background != null) {
/* 280 */       Color color = getColor();
/* 281 */       batch.setColor(color.r, color.g, color.b, color.a * parentAlpha);
/* 282 */       this.style.background.draw(batch, getX(), getY(), getWidth(), getHeight());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void draw(Batch batch, float r, float g, float b, float a, Array<N> nodes, float indent, float plusMinusWidth) {
/* 288 */     Rectangle cullingArea = getCullingArea();
/* 289 */     float cullBottom = 0.0F, cullTop = 0.0F;
/* 290 */     if (cullingArea != null) {
/* 291 */       cullBottom = cullingArea.y;
/* 292 */       cullTop = cullBottom + cullingArea.height;
/*     */     } 
/* 294 */     TreeStyle style = this.style;
/* 295 */     float x = getX(), y = getY(), expandX = x + indent, iconX = expandX + plusMinusWidth + this.iconSpacingLeft;
/* 296 */     for (int i = 0, n = nodes.size; i < n; i++) {
/* 297 */       Node node = (Node)nodes.get(i);
/* 298 */       A a1 = node.actor;
/* 299 */       float actorY = a1.getY(), height = node.height;
/* 300 */       if (cullingArea == null || (actorY + height >= cullBottom && actorY <= cullTop)) {
/* 301 */         if (this.selection.contains(node) && style.selection != null) {
/* 302 */           drawSelection((N)node, style.selection, batch, x, y + actorY - this.ySpacing / 2.0F, getWidth(), height + this.ySpacing);
/* 303 */         } else if (node == this.overNode && style.over != null) {
/* 304 */           drawOver((N)node, style.over, batch, x, y + actorY - this.ySpacing / 2.0F, getWidth(), height + this.ySpacing);
/*     */         } 
/*     */         
/* 307 */         if (node.icon != null) {
/* 308 */           float iconY = y + actorY + Math.round((height - node.icon.getMinHeight()) / 2.0F);
/* 309 */           Color actorColor = a1.getColor();
/* 310 */           batch.setColor(actorColor.r, actorColor.g, actorColor.b, actorColor.a * a);
/* 311 */           drawIcon((N)node, node.icon, batch, iconX, iconY);
/* 312 */           batch.setColor(r, g, b, a);
/*     */         } 
/*     */         
/* 315 */         if (node.children.size > 0) {
/* 316 */           Drawable expandIcon = getExpandIcon((N)node, iconX);
/* 317 */           float iconY = y + actorY + Math.round((height - expandIcon.getMinHeight()) / 2.0F);
/* 318 */           drawExpandIcon((N)node, expandIcon, batch, expandX, iconY);
/*     */         } 
/* 320 */       } else if (actorY < cullBottom) {
/*     */         return;
/*     */       } 
/* 323 */       if (node.expanded && node.children.size > 0)
/* 324 */         draw(batch, r, g, b, a, node.children, indent + this.indentSpacing, plusMinusWidth); 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void drawSelection(N node, Drawable selection, Batch batch, float x, float y, float width, float height) {
/* 329 */     selection.draw(batch, x, y, width, height);
/*     */   }
/*     */   
/*     */   protected void drawOver(N node, Drawable over, Batch batch, float x, float y, float width, float height) {
/* 333 */     over.draw(batch, x, y, width, height);
/*     */   }
/*     */   
/*     */   protected void drawExpandIcon(N node, Drawable expandIcon, Batch batch, float x, float y) {
/* 337 */     expandIcon.draw(batch, x, y, expandIcon.getMinWidth(), expandIcon.getMinHeight());
/*     */   }
/*     */   
/*     */   protected void drawIcon(N node, Drawable icon, Batch batch, float x, float y) {
/* 341 */     icon.draw(batch, x, y, icon.getMinWidth(), icon.getMinHeight());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Drawable getExpandIcon(N node, float iconX) {
/* 349 */     boolean over = false;
/* 350 */     if (node == this.overNode && Gdx.app
/* 351 */       .getType() == Application.ApplicationType.Desktop && (
/* 352 */       !this.selection.getMultiple() || (!UIUtils.ctrl() && !UIUtils.shift()))) {
/*     */       
/* 354 */       float mouseX = (screenToLocalCoordinates(tmp.set(Gdx.input.getX(), 0.0F))).x;
/* 355 */       if (mouseX >= 0.0F && mouseX < iconX) over = true; 
/*     */     } 
/* 357 */     if (over) {
/* 358 */       Drawable icon = ((Node)node).expanded ? this.style.minusOver : this.style.plusOver;
/* 359 */       if (icon != null) return icon; 
/*     */     } 
/* 361 */     return ((Node)node).expanded ? this.style.minus : this.style.plus;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public N getNodeAt(float y) {
/* 366 */     this.foundNode = null;
/* 367 */     getNodeAt(this.rootNodes, y, getHeight());
/* 368 */     return this.foundNode;
/*     */   }
/*     */   
/*     */   private float getNodeAt(Array<N> nodes, float y, float rowY) {
/* 372 */     for (int i = 0, n = nodes.size; i < n; i++) {
/* 373 */       Node node = (Node)nodes.get(i);
/* 374 */       float height = node.height;
/* 375 */       rowY -= node.getHeight() - height;
/* 376 */       if (y >= rowY - height - this.ySpacing && y < rowY) {
/* 377 */         this.foundNode = (N)node;
/* 378 */         return -1.0F;
/*     */       } 
/* 380 */       rowY -= height + this.ySpacing;
/* 381 */       if (node.expanded) {
/* 382 */         rowY = getNodeAt(node.children, y, rowY);
/* 383 */         if (rowY == -1.0F) return -1.0F; 
/*     */       } 
/*     */     } 
/* 386 */     return rowY;
/*     */   }
/*     */   
/*     */   void selectNodes(Array<N> nodes, float low, float high) {
/* 390 */     for (int i = 0, n = nodes.size; i < n; i++) {
/* 391 */       Node node = (Node)nodes.get(i);
/* 392 */       if (node.actor.getY() < low)
/* 393 */         break;  if (node.isSelectable()) {
/* 394 */         if (node.actor.getY() <= high) this.selection.add(node); 
/* 395 */         if (node.expanded) selectNodes(node.children, low, high); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public Selection<N> getSelection() {
/* 400 */     return this.selection;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public N getSelectedNode() {
/* 405 */     return (N)this.selection.first();
/*     */   }
/*     */   
/*     */   @Null
/*     */   public V getSelectedValue() {
/* 410 */     Node node = (Node)this.selection.first();
/* 411 */     return (node == null) ? null : (V)node.getValue();
/*     */   }
/*     */   
/*     */   public TreeStyle getStyle() {
/* 415 */     return this.style;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Array<N> getRootNodes() {
/* 421 */     return this.rootNodes;
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public Array<N> getNodes() {
/* 427 */     return this.rootNodes;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateRootNodes() {
/*     */     int i;
/*     */     int n;
/* 434 */     for (i = 0, n = this.rootNodes.size; i < n; i++) {
/* 435 */       Node node = (Node)this.rootNodes.get(i);
/* 436 */       int j = node.actor.getZIndex();
/* 437 */       if (j != -1) node.removeFromTree(this, j); 
/*     */     }  int actorIndex;
/* 439 */     for (i = 0, n = this.rootNodes.size, actorIndex = 0; i < n; i++)
/* 440 */       actorIndex += ((Node)this.rootNodes.get(i)).addToTree(this, actorIndex); 
/*     */   }
/*     */   
/*     */   @Null
/*     */   public N getOverNode() {
/* 445 */     return this.overNode;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public V getOverValue() {
/* 450 */     if (this.overNode == null) return null; 
/* 451 */     return (V)this.overNode.getValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOverNode(@Null N overNode) {
/* 456 */     this.overNode = overNode;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPadding(float padding) {
/* 461 */     this.paddingLeft = padding;
/* 462 */     this.paddingRight = padding;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPadding(float left, float right) {
/* 467 */     this.paddingLeft = left;
/* 468 */     this.paddingRight = right;
/*     */   }
/*     */   
/*     */   public void setIndentSpacing(float indentSpacing) {
/* 472 */     this.indentSpacing = indentSpacing;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getIndentSpacing() {
/* 477 */     return this.indentSpacing;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setYSpacing(float ySpacing) {
/* 482 */     this.ySpacing = ySpacing;
/*     */   }
/*     */   
/*     */   public float getYSpacing() {
/* 486 */     return this.ySpacing;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setIconSpacing(float left, float right) {
/* 492 */     this.iconSpacingLeft = left;
/* 493 */     this.iconSpacingRight = right;
/*     */   }
/*     */   
/*     */   public float getPrefWidth() {
/* 497 */     if (this.sizeInvalid) computeSize(); 
/* 498 */     return this.prefWidth;
/*     */   }
/*     */   
/*     */   public float getPrefHeight() {
/* 502 */     if (this.sizeInvalid) computeSize(); 
/* 503 */     return this.prefHeight;
/*     */   }
/*     */   
/*     */   public void findExpandedValues(Array<V> values) {
/* 507 */     findExpandedValues(this.rootNodes, values);
/*     */   }
/*     */   
/*     */   public void restoreExpandedValues(Array<V> values) {
/* 511 */     for (int i = 0, n = values.size; i < n; i++) {
/* 512 */       N node = findNode((V)values.get(i));
/* 513 */       if (node != null) {
/* 514 */         node.setExpanded(true);
/* 515 */         node.expandTo();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   static boolean findExpandedValues(Array<? extends Node> nodes, Array values) {
/* 521 */     boolean expanded = false;
/* 522 */     for (int i = 0, n = nodes.size; i < n; i++) {
/* 523 */       Node node = (Node)nodes.get(i);
/* 524 */       if (node.expanded && !findExpandedValues(node.children, values)) values.add(node.value); 
/*     */     } 
/* 526 */     return expanded;
/*     */   }
/*     */   
/*     */   @Null
/*     */   public N findNode(V value) {
/* 531 */     if (value == null) throw new IllegalArgumentException("value cannot be null."); 
/* 532 */     return (N)findNode(this.rootNodes, value); } @Null
/*     */   static Node findNode(Array<? extends Node> nodes, Object value) {
/*     */     int i;
/*     */     int n;
/* 536 */     for (i = 0, n = nodes.size; i < n; i++) {
/* 537 */       Node node = (Node)nodes.get(i);
/* 538 */       if (value.equals(node.value)) return node; 
/*     */     } 
/* 540 */     for (i = 0, n = nodes.size; i < n; i++) {
/* 541 */       Node node = (Node)nodes.get(i);
/* 542 */       Node found = findNode(node.children, value);
/* 543 */       if (found != null) return found; 
/*     */     } 
/* 545 */     return null;
/*     */   }
/*     */   
/*     */   public void collapseAll() {
/* 549 */     collapseAll(this.rootNodes);
/*     */   }
/*     */   
/*     */   static void collapseAll(Array<? extends Node> nodes) {
/* 553 */     for (int i = 0, n = nodes.size; i < n; i++) {
/* 554 */       Node node = (Node)nodes.get(i);
/* 555 */       node.setExpanded(false);
/* 556 */       collapseAll(node.children);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void expandAll() {
/* 561 */     expandAll(this.rootNodes);
/*     */   }
/*     */   
/*     */   static void expandAll(Array<? extends Node> nodes) {
/* 565 */     for (int i = 0, n = nodes.size; i < n; i++) {
/* 566 */       ((Node)nodes.get(i)).expandAll();
/*     */     }
/*     */   }
/*     */   
/*     */   public ClickListener getClickListener() {
/* 571 */     return this.clickListener;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static abstract class Node<N extends Node, V, A extends Actor>
/*     */   {
/*     */     A actor;
/*     */ 
/*     */     
/*     */     N parent;
/*     */ 
/*     */     
/* 584 */     final Array<N> children = new Array(0);
/*     */     boolean selectable = true;
/*     */     boolean expanded;
/*     */     Drawable icon;
/*     */     float height;
/*     */     V value;
/*     */     
/*     */     public Node(A actor) {
/* 592 */       if (actor == null) throw new IllegalArgumentException("actor cannot be null."); 
/* 593 */       this.actor = actor;
/*     */     }
/*     */ 
/*     */     
/*     */     public Node() {}
/*     */ 
/*     */     
/*     */     public void setExpanded(boolean expanded) {
/* 601 */       if (expanded == this.expanded)
/* 602 */         return;  this.expanded = expanded;
/* 603 */       if (this.children.size == 0)
/* 604 */         return;  Tree<N, V> tree = getTree();
/* 605 */       if (tree == null)
/* 606 */         return;  Object[] children = this.children.items;
/* 607 */       int actorIndex = this.actor.getZIndex() + 1;
/* 608 */       if (expanded) {
/* 609 */         for (int i = 0, n = this.children.size; i < n; i++)
/* 610 */           actorIndex += ((Node<N, V, Actor>)children[i]).addToTree(tree, actorIndex); 
/*     */       } else {
/* 612 */         for (int i = 0, n = this.children.size; i < n; i++) {
/* 613 */           ((Node<N, V, Actor>)children[i]).removeFromTree(tree, actorIndex);
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     protected int addToTree(Tree<N, V> tree, int actorIndex) {
/* 620 */       tree.addActorAt(actorIndex, (Actor)this.actor);
/* 621 */       if (!this.expanded) return 1; 
/* 622 */       int childIndex = actorIndex + 1;
/* 623 */       Object[] children = this.children.items;
/* 624 */       for (int i = 0, n = this.children.size; i < n; i++)
/* 625 */         childIndex += ((Node<N, V, Actor>)children[i]).addToTree(tree, childIndex); 
/* 626 */       return childIndex - actorIndex;
/*     */     }
/*     */ 
/*     */     
/*     */     protected void removeFromTree(Tree<N, V> tree, int actorIndex) {
/* 631 */       Actor removeActorAt = tree.removeActorAt(actorIndex, true);
/*     */       
/* 633 */       if (!this.expanded)
/* 634 */         return;  Object[] children = this.children.items;
/* 635 */       for (int i = 0, n = this.children.size; i < n; i++)
/* 636 */         ((Node<N, V, Actor>)children[i]).removeFromTree(tree, actorIndex); 
/*     */     }
/*     */     
/*     */     public void add(N node) {
/* 640 */       insert(this.children.size, node);
/*     */     }
/*     */     
/*     */     public void addAll(Array<N> nodes) {
/* 644 */       for (int i = 0, n = nodes.size; i < n; i++)
/* 645 */         insert(this.children.size, (N)nodes.get(i)); 
/*     */     }
/*     */     
/*     */     public void insert(int childIndex, N node) {
/* 649 */       ((Node)node).parent = (N)this;
/* 650 */       this.children.insert(childIndex, node);
/* 651 */       if (!this.expanded)
/* 652 */         return;  Tree<N, V> tree = getTree();
/* 653 */       if (tree != null) {
/*     */         int actorIndex;
/* 655 */         if (childIndex == 0) {
/* 656 */           actorIndex = this.actor.getZIndex() + 1;
/* 657 */         } else if (childIndex < this.children.size - 1) {
/* 658 */           actorIndex = ((Node)this.children.get(childIndex + 1)).actor.getZIndex();
/*     */         } else {
/* 660 */           Node node1 = (Node)this.children.get(childIndex - 1);
/* 661 */           actorIndex = node1.actor.getZIndex() + node1.countActors();
/*     */         } 
/* 663 */         node.addToTree(tree, actorIndex);
/*     */       } 
/*     */     }
/*     */     
/*     */     int countActors() {
/* 668 */       if (!this.expanded) return 1; 
/* 669 */       int count = 1;
/* 670 */       Object[] children = this.children.items;
/* 671 */       for (int i = 0, n = this.children.size; i < n; i++)
/* 672 */         count += ((Node<Node, ?, Actor>)children[i]).countActors(); 
/* 673 */       return count;
/*     */     }
/*     */ 
/*     */     
/*     */     public void remove() {
/* 678 */       Tree<N, V> tree = getTree();
/* 679 */       if (tree != null) {
/* 680 */         tree.remove((N)this);
/* 681 */       } else if (this.parent != null) {
/* 682 */         this.parent.remove(this);
/*     */       } 
/*     */     }
/*     */     
/*     */     public void remove(N node) {
/* 687 */       if (!this.children.removeValue(node, true))
/* 688 */         return;  if (!this.expanded)
/* 689 */         return;  Tree<N, V> tree = getTree();
/* 690 */       if (tree != null) node.removeFromTree(tree, ((Node)node).actor.getZIndex());
/*     */     
/*     */     }
/*     */     
/*     */     public void clearChildren() {
/* 695 */       if (this.expanded) {
/* 696 */         Tree<N, V> tree = getTree();
/* 697 */         if (tree != null) {
/* 698 */           int actorIndex = this.actor.getZIndex() + 1;
/* 699 */           Object[] children = this.children.items;
/* 700 */           for (int i = 0, n = this.children.size; i < n; i++)
/* 701 */             ((Node<N, V, Actor>)children[i]).removeFromTree(tree, actorIndex); 
/*     */         } 
/*     */       } 
/* 704 */       this.children.clear();
/*     */     }
/*     */ 
/*     */     
/*     */     @Null
/*     */     public Tree<N, V> getTree() {
/* 710 */       Group parent = this.actor.getParent();
/* 711 */       if (parent instanceof Tree) return (Tree<N, V>)parent; 
/* 712 */       return null;
/*     */     }
/*     */     
/*     */     public void setActor(A newActor) {
/* 716 */       if (this.actor != null) {
/* 717 */         Tree<N, V> tree = getTree();
/* 718 */         if (tree != null) {
/* 719 */           int index = this.actor.getZIndex();
/* 720 */           tree.removeActorAt(index, true);
/* 721 */           tree.addActorAt(index, (Actor)newActor);
/*     */         } 
/*     */       } 
/* 724 */       this.actor = newActor;
/*     */     }
/*     */     
/*     */     public A getActor() {
/* 728 */       return this.actor;
/*     */     }
/*     */     
/*     */     public boolean isExpanded() {
/* 732 */       return this.expanded;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Array<N> getChildren() {
/* 739 */       return this.children;
/*     */     }
/*     */     
/*     */     public boolean hasChildren() {
/* 743 */       return (this.children.size > 0);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void updateChildren() {
/* 750 */       if (!this.expanded)
/* 751 */         return;  Tree<N, V> tree = getTree();
/* 752 */       if (tree == null)
/* 753 */         return;  Object[] children = this.children.items;
/* 754 */       int n = this.children.size;
/* 755 */       int actorIndex = this.actor.getZIndex() + 1; int i;
/* 756 */       for (i = 0; i < n; i++)
/* 757 */         ((Node<N, V, Actor>)children[i]).removeFromTree(tree, actorIndex); 
/* 758 */       for (i = 0; i < n; i++)
/* 759 */         actorIndex += ((Node<N, V, Actor>)children[i]).addToTree(tree, actorIndex); 
/*     */     }
/*     */     
/*     */     @Null
/*     */     public N getParent() {
/* 764 */       return this.parent;
/*     */     }
/*     */ 
/*     */     
/*     */     public void setIcon(@Null Drawable icon) {
/* 769 */       this.icon = icon;
/*     */     }
/*     */     @Null
/*     */     public V getValue() {
/* 773 */       return this.value;
/*     */     }
/*     */ 
/*     */     
/*     */     public void setValue(@Null V value) {
/* 778 */       this.value = value;
/*     */     }
/*     */     @Null
/*     */     public Drawable getIcon() {
/* 782 */       return this.icon;
/*     */     }
/*     */     
/*     */     public int getLevel() {
/* 786 */       int level = 0;
/* 787 */       Node<N, V, A> current = this;
/*     */       while (true) {
/* 789 */         level++;
/* 790 */         current = (Node<N, V, A>)current.getParent();
/* 791 */         if (current == null)
/* 792 */           return level; 
/*     */       } 
/*     */     }
/*     */     @Null
/*     */     public N findNode(V value) {
/* 797 */       if (value == null) throw new IllegalArgumentException("value cannot be null."); 
/* 798 */       if (value.equals(this.value)) return (N)this; 
/* 799 */       return (N)Tree.findNode(this.children, value);
/*     */     }
/*     */ 
/*     */     
/*     */     public void collapseAll() {
/* 804 */       setExpanded(false);
/* 805 */       Tree.collapseAll(this.children);
/*     */     }
/*     */ 
/*     */     
/*     */     public void expandAll() {
/* 810 */       setExpanded(true);
/* 811 */       if (this.children.size > 0) Tree.expandAll(this.children);
/*     */     
/*     */     }
/*     */     
/*     */     public void expandTo() {
/* 816 */       N n = this.parent;
/* 817 */       while (n != null) {
/* 818 */         n.setExpanded(true);
/* 819 */         n = ((Node)n).parent;
/*     */       } 
/*     */     }
/*     */     
/*     */     public boolean isSelectable() {
/* 824 */       return this.selectable;
/*     */     }
/*     */     
/*     */     public void setSelectable(boolean selectable) {
/* 828 */       this.selectable = selectable;
/*     */     }
/*     */     
/*     */     public void findExpandedValues(Array<V> values) {
/* 832 */       if (this.expanded && !Tree.findExpandedValues(this.children, values)) values.add(this.value); 
/*     */     }
/*     */     
/*     */     public void restoreExpandedValues(Array<V> values) {
/* 836 */       for (int i = 0, n = values.size; i < n; i++) {
/* 837 */         N node = findNode((V)values.get(i));
/* 838 */         if (node != null) {
/* 839 */           node.setExpanded(true);
/* 840 */           node.expandTo();
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public float getHeight() {
/* 848 */       return this.height;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isAscendantOf(N node) {
/* 853 */       if (node == null) throw new IllegalArgumentException("node cannot be null."); 
/* 854 */       N n = node;
/*     */       while (true) {
/* 856 */         if (n == this) return true; 
/* 857 */         n = ((Node)n).parent;
/* 858 */         if (n == null)
/* 859 */           return false; 
/*     */       } 
/*     */     }
/*     */     
/*     */     public boolean isDescendantOf(N node) {
/* 864 */       if (node == null) throw new IllegalArgumentException("node cannot be null."); 
/* 865 */       Node<N, V, A> parent = this;
/*     */       while (true) {
/* 867 */         if (parent == node) return true; 
/* 868 */         N n = parent.parent;
/* 869 */         if (n == null)
/* 870 */           return false; 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public static class TreeStyle
/*     */   {
/*     */     public Drawable plus;
/*     */     public Drawable minus;
/*     */     @Null
/*     */     public Drawable plusOver;
/*     */     @Null
/*     */     public Drawable minusOver;
/*     */     
/*     */     public TreeStyle(Drawable plus, Drawable minus, @Null Drawable selection) {
/* 885 */       this.plus = plus;
/* 886 */       this.minus = minus;
/* 887 */       this.selection = selection; } @Null
/*     */     public Drawable over; @Null
/*     */     public Drawable selection; @Null
/*     */     public Drawable background; public TreeStyle() {} public TreeStyle(TreeStyle style) {
/* 891 */       this.plus = style.plus;
/* 892 */       this.minus = style.minus;
/*     */       
/* 894 */       this.plusOver = style.plusOver;
/* 895 */       this.minusOver = style.minusOver;
/*     */       
/* 897 */       this.over = style.over;
/* 898 */       this.selection = style.selection;
/* 899 */       this.background = style.background;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\scenes\scene2\\ui\Tree.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */