/*     */ package com.badlogic.gdx.graphics.g3d;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.g3d.model.Animation;
/*     */ import com.badlogic.gdx.graphics.g3d.model.Node;
/*     */ import com.badlogic.gdx.graphics.g3d.model.NodeAnimation;
/*     */ import com.badlogic.gdx.graphics.g3d.model.NodeKeyframe;
/*     */ import com.badlogic.gdx.graphics.g3d.model.NodePart;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.math.Quaternion;
/*     */ import com.badlogic.gdx.math.Vector3;
/*     */ import com.badlogic.gdx.math.collision.BoundingBox;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.ArrayMap;
/*     */ import com.badlogic.gdx.utils.Pool;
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
/*     */ 
/*     */ public class ModelInstance
/*     */   implements RenderableProvider
/*     */ {
/*     */   public static boolean defaultShareKeyframes = true;
/*  46 */   public final Array<Material> materials = new Array();
/*     */   
/*  48 */   public final Array<Node> nodes = new Array();
/*     */   
/*  50 */   public final Array<Animation> animations = new Array();
/*     */ 
/*     */   
/*     */   public final Model model;
/*     */   
/*     */   public Matrix4 transform;
/*     */   
/*     */   public Object userData;
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model) {
/*  61 */     this(model, (String[])null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, String nodeId, boolean mergeTransform) {
/*  68 */     this(model, null, nodeId, false, false, mergeTransform);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, Matrix4 transform, String nodeId, boolean mergeTransform) {
/*  76 */     this(model, transform, nodeId, false, false, mergeTransform);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, String nodeId, boolean parentTransform, boolean mergeTransform) {
/*  85 */     this(model, null, nodeId, true, parentTransform, mergeTransform);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, Matrix4 transform, String nodeId, boolean parentTransform, boolean mergeTransform) {
/*  96 */     this(model, transform, nodeId, true, parentTransform, mergeTransform);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, String nodeId, boolean recursive, boolean parentTransform, boolean mergeTransform) {
/* 106 */     this(model, null, nodeId, recursive, parentTransform, mergeTransform);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, Matrix4 transform, String nodeId, boolean recursive, boolean parentTransform, boolean mergeTransform) {
/* 117 */     this(model, transform, nodeId, recursive, parentTransform, mergeTransform, defaultShareKeyframes);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, Matrix4 transform, String nodeId, boolean recursive, boolean parentTransform, boolean mergeTransform, boolean shareKeyframes) {
/* 128 */     this.model = model;
/* 129 */     this.transform = (transform == null) ? new Matrix4() : transform;
/* 130 */     Node node = model.getNode(nodeId, recursive); Node copy;
/* 131 */     this.nodes.add(copy = node.copy());
/* 132 */     if (mergeTransform)
/* 133 */     { this.transform.mul(parentTransform ? node.globalTransform : node.localTransform);
/* 134 */       copy.translation.set(0.0F, 0.0F, 0.0F);
/* 135 */       copy.rotation.idt();
/* 136 */       copy.scale.set(1.0F, 1.0F, 1.0F); }
/* 137 */     else if (parentTransform && copy.hasParent()) { this.transform.mul((node.getParent()).globalTransform); }
/* 138 */      invalidate();
/* 139 */     copyAnimations((Iterable<Animation>)model.animations, shareKeyframes);
/* 140 */     calculateTransforms();
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, String... rootNodeIds) {
/* 145 */     this(model, (Matrix4)null, rootNodeIds);
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, Matrix4 transform, String... rootNodeIds) {
/* 150 */     this.model = model;
/* 151 */     this.transform = (transform == null) ? new Matrix4() : transform;
/* 152 */     if (rootNodeIds == null) {
/* 153 */       copyNodes(model.nodes);
/*     */     } else {
/* 155 */       copyNodes(model.nodes, rootNodeIds);
/* 156 */     }  copyAnimations((Iterable<Animation>)model.animations, defaultShareKeyframes);
/* 157 */     calculateTransforms();
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, Array<String> rootNodeIds) {
/* 162 */     this(model, (Matrix4)null, rootNodeIds);
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, Matrix4 transform, Array<String> rootNodeIds) {
/* 167 */     this(model, transform, rootNodeIds, defaultShareKeyframes);
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, Matrix4 transform, Array<String> rootNodeIds, boolean shareKeyframes) {
/* 172 */     this.model = model;
/* 173 */     this.transform = (transform == null) ? new Matrix4() : transform;
/* 174 */     copyNodes(model.nodes, rootNodeIds);
/* 175 */     copyAnimations((Iterable<Animation>)model.animations, shareKeyframes);
/* 176 */     calculateTransforms();
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, Vector3 position) {
/* 181 */     this(model);
/* 182 */     this.transform.setToTranslation(position);
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, float x, float y, float z) {
/* 187 */     this(model);
/* 188 */     this.transform.setToTranslation(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelInstance(Model model, Matrix4 transform) {
/* 193 */     this(model, transform, (String[])null);
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelInstance(ModelInstance copyFrom) {
/* 198 */     this(copyFrom, copyFrom.transform.cpy());
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelInstance(ModelInstance copyFrom, Matrix4 transform) {
/* 203 */     this(copyFrom, transform, defaultShareKeyframes);
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelInstance(ModelInstance copyFrom, Matrix4 transform, boolean shareKeyframes) {
/* 208 */     this.model = copyFrom.model;
/* 209 */     this.transform = (transform == null) ? new Matrix4() : transform;
/* 210 */     copyNodes(copyFrom.nodes);
/* 211 */     copyAnimations((Iterable<Animation>)copyFrom.animations, shareKeyframes);
/* 212 */     calculateTransforms();
/*     */   }
/*     */ 
/*     */   
/*     */   public ModelInstance copy() {
/* 217 */     return new ModelInstance(this);
/*     */   }
/*     */   
/*     */   private void copyNodes(Array<Node> nodes) {
/* 221 */     for (int i = 0, n = nodes.size; i < n; i++) {
/* 222 */       Node node = (Node)nodes.get(i);
/* 223 */       this.nodes.add(node.copy());
/*     */     } 
/* 225 */     invalidate();
/*     */   }
/*     */   
/*     */   private void copyNodes(Array<Node> nodes, String... nodeIds) {
/* 229 */     for (int i = 0, n = nodes.size; i < n; i++) {
/* 230 */       Node node = (Node)nodes.get(i);
/* 231 */       for (String nodeId : nodeIds) {
/* 232 */         if (nodeId.equals(node.id)) {
/* 233 */           this.nodes.add(node.copy());
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 238 */     invalidate();
/*     */   }
/*     */   
/*     */   private void copyNodes(Array<Node> nodes, Array<String> nodeIds) {
/* 242 */     for (int i = 0, n = nodes.size; i < n; i++) {
/* 243 */       Node node = (Node)nodes.get(i);
/* 244 */       for (Array.ArrayIterator<String> arrayIterator = nodeIds.iterator(); arrayIterator.hasNext(); ) { String nodeId = arrayIterator.next();
/* 245 */         if (nodeId.equals(node.id)) {
/* 246 */           this.nodes.add(node.copy());
/*     */           break;
/*     */         }  }
/*     */     
/*     */     } 
/* 251 */     invalidate();
/*     */   }
/*     */   
/*     */   private void invalidate(Node node) {
/*     */     int i;
/*     */     int n;
/* 257 */     for (i = 0, n = node.parts.size; i < n; i++) {
/* 258 */       NodePart part = (NodePart)node.parts.get(i);
/* 259 */       ArrayMap<Node, Matrix4> bindPose = part.invBoneBindTransforms;
/* 260 */       if (bindPose != null) {
/* 261 */         for (int j = 0; j < bindPose.size; j++) {
/* 262 */           ((Node[])bindPose.keys)[j] = getNode((((Node[])bindPose.keys)[j]).id);
/*     */         }
/*     */       }
/* 265 */       if (!this.materials.contains(part.material, true)) {
/* 266 */         int midx = this.materials.indexOf(part.material, false);
/* 267 */         if (midx < 0) {
/* 268 */           this.materials.add(part.material = part.material.copy());
/*     */         } else {
/* 270 */           part.material = (Material)this.materials.get(midx);
/*     */         } 
/*     */       } 
/* 273 */     }  for (i = 0, n = node.getChildCount(); i < n; i++) {
/* 274 */       invalidate(node.getChild(i));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void invalidate() {
/* 281 */     for (int i = 0, n = this.nodes.size; i < n; i++) {
/* 282 */       invalidate((Node)this.nodes.get(i));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void copyAnimations(Iterable<Animation> source) {
/* 289 */     for (Animation anim : source) {
/* 290 */       copyAnimation(anim, defaultShareKeyframes);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void copyAnimations(Iterable<Animation> source, boolean shareKeyframes) {
/* 298 */     for (Animation anim : source) {
/* 299 */       copyAnimation(anim, shareKeyframes);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void copyAnimation(Animation sourceAnim) {
/* 306 */     copyAnimation(sourceAnim, defaultShareKeyframes);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void copyAnimation(Animation sourceAnim, boolean shareKeyframes) {
/* 313 */     Animation animation = new Animation();
/* 314 */     animation.id = sourceAnim.id;
/* 315 */     animation.duration = sourceAnim.duration;
/* 316 */     for (Array.ArrayIterator<NodeAnimation> arrayIterator = sourceAnim.nodeAnimations.iterator(); arrayIterator.hasNext(); ) { NodeAnimation nanim = arrayIterator.next();
/* 317 */       Node node = getNode(nanim.node.id);
/* 318 */       if (node == null)
/* 319 */         continue;  NodeAnimation nodeAnim = new NodeAnimation();
/* 320 */       nodeAnim.node = node;
/* 321 */       if (shareKeyframes) {
/* 322 */         nodeAnim.translation = nanim.translation;
/* 323 */         nodeAnim.rotation = nanim.rotation;
/* 324 */         nodeAnim.scaling = nanim.scaling;
/*     */       } else {
/* 326 */         if (nanim.translation != null) {
/* 327 */           nodeAnim.translation = new Array();
/* 328 */           for (Array.ArrayIterator<NodeKeyframe<Vector3>> arrayIterator1 = nanim.translation.iterator(); arrayIterator1.hasNext(); ) { NodeKeyframe<Vector3> kf = arrayIterator1.next();
/* 329 */             nodeAnim.translation.add(new NodeKeyframe(kf.keytime, kf.value)); }
/*     */         
/* 331 */         }  if (nanim.rotation != null) {
/* 332 */           nodeAnim.rotation = new Array();
/* 333 */           for (Array.ArrayIterator<NodeKeyframe<Quaternion>> arrayIterator1 = nanim.rotation.iterator(); arrayIterator1.hasNext(); ) { NodeKeyframe<Quaternion> kf = arrayIterator1.next();
/* 334 */             nodeAnim.rotation.add(new NodeKeyframe(kf.keytime, kf.value)); }
/*     */         
/* 336 */         }  if (nanim.scaling != null) {
/* 337 */           nodeAnim.scaling = new Array();
/* 338 */           for (Array.ArrayIterator<NodeKeyframe<Vector3>> arrayIterator1 = nanim.scaling.iterator(); arrayIterator1.hasNext(); ) { NodeKeyframe<Vector3> kf = arrayIterator1.next();
/* 339 */             nodeAnim.scaling.add(new NodeKeyframe(kf.keytime, kf.value)); }
/*     */         
/*     */         } 
/* 342 */       }  if (nodeAnim.translation != null || nodeAnim.rotation != null || nodeAnim.scaling != null)
/* 343 */         animation.nodeAnimations.add(nodeAnim);  }
/*     */     
/* 345 */     if (animation.nodeAnimations.size > 0) this.animations.add(animation);
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void getRenderables(Array<Renderable> renderables, Pool<Renderable> pool) {
/* 354 */     for (Array.ArrayIterator<Node> arrayIterator = this.nodes.iterator(); arrayIterator.hasNext(); ) { Node node = arrayIterator.next();
/* 355 */       getRenderables(node, renderables, pool); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public Renderable getRenderable(Renderable out) {
/* 361 */     return getRenderable(out, (Node)this.nodes.get(0));
/*     */   }
/*     */ 
/*     */   
/*     */   public Renderable getRenderable(Renderable out, Node node) {
/* 366 */     return getRenderable(out, node, (NodePart)node.parts.get(0));
/*     */   }
/*     */   
/*     */   public Renderable getRenderable(Renderable out, Node node, NodePart nodePart) {
/* 370 */     nodePart.setRenderable(out);
/* 371 */     if (nodePart.bones == null && this.transform != null) {
/* 372 */       out.worldTransform.set(this.transform).mul(node.globalTransform);
/* 373 */     } else if (this.transform != null) {
/* 374 */       out.worldTransform.set(this.transform);
/*     */     } else {
/* 376 */       out.worldTransform.idt();
/* 377 */     }  out.userData = this.userData;
/* 378 */     return out;
/*     */   }
/*     */   
/*     */   protected void getRenderables(Node node, Array<Renderable> renderables, Pool<Renderable> pool) {
/* 382 */     if (node.parts.size > 0) {
/* 383 */       for (Array.ArrayIterator<NodePart> arrayIterator = node.parts.iterator(); arrayIterator.hasNext(); ) { NodePart nodePart = arrayIterator.next();
/* 384 */         if (nodePart.enabled) renderables.add(getRenderable((Renderable)pool.obtain(), node, nodePart));
/*     */          }
/*     */     
/*     */     }
/* 388 */     for (Node child : node.getChildren()) {
/* 389 */       getRenderables(child, renderables, pool);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void calculateTransforms() {
/* 401 */     int n = this.nodes.size; int i;
/* 402 */     for (i = 0; i < n; i++) {
/* 403 */       ((Node)this.nodes.get(i)).calculateTransforms(true);
/*     */     }
/* 405 */     for (i = 0; i < n; i++) {
/* 406 */       ((Node)this.nodes.get(i)).calculateBoneTransforms(true);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BoundingBox calculateBoundingBox(BoundingBox out) {
/* 414 */     out.inf();
/* 415 */     return extendBoundingBox(out);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BoundingBox extendBoundingBox(BoundingBox out) {
/* 423 */     int n = this.nodes.size;
/* 424 */     for (int i = 0; i < n; i++)
/* 425 */       ((Node)this.nodes.get(i)).extendBoundingBox(out); 
/* 426 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Animation getAnimation(String id) {
/* 432 */     return getAnimation(id, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Animation getAnimation(String id, boolean ignoreCase) {
/* 439 */     int n = this.animations.size;
/*     */     
/* 441 */     if (ignoreCase)
/* 442 */     { for (int i = 0; i < n; i++) {
/* 443 */         Animation animation; if ((animation = (Animation)this.animations.get(i)).id.equalsIgnoreCase(id)) return animation; 
/*     */       }  }
/* 445 */     else { for (int i = 0; i < n; i++) {
/* 446 */         Animation animation; if ((animation = (Animation)this.animations.get(i)).id.equals(id)) return animation; 
/*     */       }  }
/* 448 */      return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Material getMaterial(String id) {
/* 454 */     return getMaterial(id, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Material getMaterial(String id, boolean ignoreCase) {
/* 461 */     int n = this.materials.size;
/*     */     
/* 463 */     if (ignoreCase)
/* 464 */     { for (int i = 0; i < n; i++) {
/* 465 */         Material material; if ((material = (Material)this.materials.get(i)).id.equalsIgnoreCase(id)) return material; 
/*     */       }  }
/* 467 */     else { for (int i = 0; i < n; i++) {
/* 468 */         Material material; if ((material = (Material)this.materials.get(i)).id.equals(id)) return material; 
/*     */       }  }
/* 470 */      return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Node getNode(String id) {
/* 476 */     return getNode(id, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Node getNode(String id, boolean recursive) {
/* 483 */     return getNode(id, recursive, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Node getNode(String id, boolean recursive, boolean ignoreCase) {
/* 491 */     return Node.getNode(this.nodes, id, recursive, ignoreCase);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\ModelInstance.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */