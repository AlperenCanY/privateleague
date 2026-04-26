/*     */ package com.badlogic.gdx.graphics.g3d.utils;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.g3d.ModelInstance;
/*     */ import com.badlogic.gdx.graphics.g3d.model.Animation;
/*     */ import com.badlogic.gdx.graphics.g3d.model.Node;
/*     */ import com.badlogic.gdx.graphics.g3d.model.NodeAnimation;
/*     */ import com.badlogic.gdx.graphics.g3d.model.NodeKeyframe;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.math.Quaternion;
/*     */ import com.badlogic.gdx.math.Vector3;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.ObjectMap;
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
/*     */ public class BaseAnimationController
/*     */ {
/*     */   public static final class Transform
/*     */     implements Pool.Poolable
/*     */   {
/*  41 */     public final Vector3 translation = new Vector3();
/*  42 */     public final Quaternion rotation = new Quaternion();
/*  43 */     public final Vector3 scale = new Vector3(1.0F, 1.0F, 1.0F);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Transform idt() {
/*  49 */       this.translation.set(0.0F, 0.0F, 0.0F);
/*  50 */       this.rotation.idt();
/*  51 */       this.scale.set(1.0F, 1.0F, 1.0F);
/*  52 */       return this;
/*     */     }
/*     */     
/*     */     public Transform set(Vector3 t, Quaternion r, Vector3 s) {
/*  56 */       this.translation.set(t);
/*  57 */       this.rotation.set(r);
/*  58 */       this.scale.set(s);
/*  59 */       return this;
/*     */     }
/*     */     
/*     */     public Transform set(Transform other) {
/*  63 */       return set(other.translation, other.rotation, other.scale);
/*     */     }
/*     */     
/*     */     public Transform lerp(Transform target, float alpha) {
/*  67 */       return lerp(target.translation, target.rotation, target.scale, alpha);
/*     */     }
/*     */     
/*     */     public Transform lerp(Vector3 targetT, Quaternion targetR, Vector3 targetS, float alpha) {
/*  71 */       this.translation.lerp(targetT, alpha);
/*  72 */       this.rotation.slerp(targetR, alpha);
/*  73 */       this.scale.lerp(targetS, alpha);
/*  74 */       return this;
/*     */     }
/*     */     
/*     */     public Matrix4 toMatrix4(Matrix4 out) {
/*  78 */       return out.set(this.translation, this.rotation, this.scale);
/*     */     }
/*     */ 
/*     */     
/*     */     public void reset() {
/*  83 */       idt();
/*     */     }
/*     */ 
/*     */     
/*     */     public String toString() {
/*  88 */       return this.translation.toString() + " - " + this.rotation.toString() + " - " + this.scale.toString();
/*     */     }
/*     */   }
/*     */   
/*  92 */   private final Pool<Transform> transformPool = new Pool<Transform>()
/*     */     {
/*     */       protected BaseAnimationController.Transform newObject() {
/*  95 */         return new BaseAnimationController.Transform();
/*     */       }
/*     */     };
/*  98 */   private static final ObjectMap<Node, Transform> transforms = new ObjectMap();
/*     */   
/*     */   private boolean applying = false;
/*     */   
/*     */   public final ModelInstance target;
/*     */ 
/*     */   
/*     */   public BaseAnimationController(ModelInstance target) {
/* 106 */     this.target = target;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void begin() {
/* 112 */     if (this.applying) throw new GdxRuntimeException("You must call end() after each call to being()"); 
/* 113 */     this.applying = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void apply(Animation animation, float time, float weight) {
/* 119 */     if (!this.applying) throw new GdxRuntimeException("You must call begin() before adding an animation"); 
/* 120 */     applyAnimation(transforms, this.transformPool, weight, animation, time);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void end() {
/* 125 */     if (!this.applying) throw new GdxRuntimeException("You must call begin() first"); 
/* 126 */     for (ObjectMap.Entries<ObjectMap.Entry<Node, Transform>> entries = transforms.entries().iterator(); entries.hasNext(); ) { ObjectMap.Entry<Node, Transform> entry = entries.next();
/* 127 */       ((Transform)entry.value).toMatrix4(((Node)entry.key).localTransform);
/* 128 */       this.transformPool.free(entry.value); }
/*     */     
/* 130 */     transforms.clear();
/* 131 */     this.target.calculateTransforms();
/* 132 */     this.applying = false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void applyAnimation(Animation animation, float time) {
/* 137 */     if (this.applying) throw new GdxRuntimeException("Call end() first"); 
/* 138 */     applyAnimation(null, null, 1.0F, animation, time);
/* 139 */     this.target.calculateTransforms();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void applyAnimations(Animation anim1, float time1, Animation anim2, float time2, float weight) {
/* 145 */     if (anim2 == null || weight == 0.0F)
/* 146 */     { applyAnimation(anim1, time1); }
/* 147 */     else if (anim1 == null || weight == 1.0F)
/* 148 */     { applyAnimation(anim2, time2); }
/* 149 */     else { if (this.applying) {
/* 150 */         throw new GdxRuntimeException("Call end() first");
/*     */       }
/* 152 */       begin();
/* 153 */       apply(anim1, time1, 1.0F);
/* 154 */       apply(anim2, time2, weight);
/* 155 */       end(); }
/*     */   
/*     */   }
/*     */   
/* 159 */   private static final Transform tmpT = new Transform();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static final <T> int getFirstKeyframeIndexAtTime(Array<NodeKeyframe<T>> arr, float time) {
/* 166 */     int lastIndex = arr.size - 1;
/*     */ 
/*     */     
/* 169 */     if (lastIndex <= 0 || time < ((NodeKeyframe)arr.get(0)).keytime || time > ((NodeKeyframe)arr.get(lastIndex)).keytime) {
/* 170 */       return 0;
/*     */     }
/*     */ 
/*     */     
/* 174 */     int minIndex = 0;
/* 175 */     int maxIndex = lastIndex;
/*     */     
/* 177 */     while (minIndex < maxIndex) {
/* 178 */       int i = (minIndex + maxIndex) / 2;
/* 179 */       if (time > ((NodeKeyframe)arr.get(i + 1)).keytime) {
/* 180 */         minIndex = i + 1; continue;
/* 181 */       }  if (time < ((NodeKeyframe)arr.get(i)).keytime) {
/* 182 */         maxIndex = i - 1; continue;
/*     */       } 
/* 184 */       return i;
/*     */     } 
/*     */     
/* 187 */     return minIndex;
/*     */   }
/*     */   
/*     */   private static final Vector3 getTranslationAtTime(NodeAnimation nodeAnim, float time, Vector3 out) {
/* 191 */     if (nodeAnim.translation == null) return out.set(nodeAnim.node.translation); 
/* 192 */     if (nodeAnim.translation.size == 1) return out.set((Vector3)((NodeKeyframe)nodeAnim.translation.get(0)).value);
/*     */     
/* 194 */     int index = getFirstKeyframeIndexAtTime(nodeAnim.translation, time);
/* 195 */     NodeKeyframe firstKeyframe = (NodeKeyframe)nodeAnim.translation.get(index);
/* 196 */     out.set((Vector3)firstKeyframe.value);
/*     */     
/* 198 */     if (++index < nodeAnim.translation.size) {
/* 199 */       NodeKeyframe<Vector3> secondKeyframe = (NodeKeyframe<Vector3>)nodeAnim.translation.get(index);
/* 200 */       float t = (time - firstKeyframe.keytime) / (secondKeyframe.keytime - firstKeyframe.keytime);
/* 201 */       out.lerp((Vector3)secondKeyframe.value, t);
/*     */     } 
/* 203 */     return out;
/*     */   }
/*     */   
/*     */   private static final Quaternion getRotationAtTime(NodeAnimation nodeAnim, float time, Quaternion out) {
/* 207 */     if (nodeAnim.rotation == null) return out.set(nodeAnim.node.rotation); 
/* 208 */     if (nodeAnim.rotation.size == 1) return out.set((Quaternion)((NodeKeyframe)nodeAnim.rotation.get(0)).value);
/*     */     
/* 210 */     int index = getFirstKeyframeIndexAtTime(nodeAnim.rotation, time);
/* 211 */     NodeKeyframe firstKeyframe = (NodeKeyframe)nodeAnim.rotation.get(index);
/* 212 */     out.set((Quaternion)firstKeyframe.value);
/*     */     
/* 214 */     if (++index < nodeAnim.rotation.size) {
/* 215 */       NodeKeyframe<Quaternion> secondKeyframe = (NodeKeyframe<Quaternion>)nodeAnim.rotation.get(index);
/* 216 */       float t = (time - firstKeyframe.keytime) / (secondKeyframe.keytime - firstKeyframe.keytime);
/* 217 */       out.slerp((Quaternion)secondKeyframe.value, t);
/*     */     } 
/* 219 */     return out;
/*     */   }
/*     */   
/*     */   private static final Vector3 getScalingAtTime(NodeAnimation nodeAnim, float time, Vector3 out) {
/* 223 */     if (nodeAnim.scaling == null) return out.set(nodeAnim.node.scale); 
/* 224 */     if (nodeAnim.scaling.size == 1) return out.set((Vector3)((NodeKeyframe)nodeAnim.scaling.get(0)).value);
/*     */     
/* 226 */     int index = getFirstKeyframeIndexAtTime(nodeAnim.scaling, time);
/* 227 */     NodeKeyframe firstKeyframe = (NodeKeyframe)nodeAnim.scaling.get(index);
/* 228 */     out.set((Vector3)firstKeyframe.value);
/*     */     
/* 230 */     if (++index < nodeAnim.scaling.size) {
/* 231 */       NodeKeyframe<Vector3> secondKeyframe = (NodeKeyframe<Vector3>)nodeAnim.scaling.get(index);
/* 232 */       float t = (time - firstKeyframe.keytime) / (secondKeyframe.keytime - firstKeyframe.keytime);
/* 233 */       out.lerp((Vector3)secondKeyframe.value, t);
/*     */     } 
/* 235 */     return out;
/*     */   }
/*     */   
/*     */   private static final Transform getNodeAnimationTransform(NodeAnimation nodeAnim, float time) {
/* 239 */     Transform transform = tmpT;
/* 240 */     getTranslationAtTime(nodeAnim, time, transform.translation);
/* 241 */     getRotationAtTime(nodeAnim, time, transform.rotation);
/* 242 */     getScalingAtTime(nodeAnim, time, transform.scale);
/* 243 */     return transform;
/*     */   }
/*     */   
/*     */   private static final void applyNodeAnimationDirectly(NodeAnimation nodeAnim, float time) {
/* 247 */     Node node = nodeAnim.node;
/* 248 */     node.isAnimated = true;
/* 249 */     Transform transform = getNodeAnimationTransform(nodeAnim, time);
/* 250 */     transform.toMatrix4(node.localTransform);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static final void applyNodeAnimationBlending(NodeAnimation nodeAnim, ObjectMap<Node, Transform> out, Pool<Transform> pool, float alpha, float time) {
/* 256 */     Node node = nodeAnim.node;
/* 257 */     node.isAnimated = true;
/* 258 */     Transform transform = getNodeAnimationTransform(nodeAnim, time);
/*     */     
/* 260 */     Transform t = (Transform)out.get(node, null);
/* 261 */     if (t != null) {
/* 262 */       if (alpha > 0.999999F) {
/* 263 */         t.set(transform);
/*     */       } else {
/* 265 */         t.lerp(transform, alpha);
/*     */       } 
/* 267 */     } else if (alpha > 0.999999F) {
/* 268 */       out.put(node, ((Transform)pool.obtain()).set(transform));
/*     */     } else {
/* 270 */       out.put(node, ((Transform)pool.obtain()).set(node.translation, node.rotation, node.scale).lerp(transform, alpha));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static void applyAnimation(ObjectMap<Node, Transform> out, Pool<Transform> pool, float alpha, Animation animation, float time) {
/* 278 */     if (out == null)
/* 279 */     { for (Array.ArrayIterator<NodeAnimation> arrayIterator = animation.nodeAnimations.iterator(); arrayIterator.hasNext(); ) { NodeAnimation nodeAnim = arrayIterator.next();
/* 280 */         applyNodeAnimationDirectly(nodeAnim, time); }
/*     */        }
/* 282 */     else { for (ObjectMap.Keys<Node> keys = out.keys().iterator(); keys.hasNext(); ) { Node node = keys.next();
/* 283 */         node.isAnimated = false; }
/* 284 */        for (Array.ArrayIterator<NodeAnimation> arrayIterator = animation.nodeAnimations.iterator(); arrayIterator.hasNext(); ) { NodeAnimation nodeAnim = arrayIterator.next();
/* 285 */         applyNodeAnimationBlending(nodeAnim, out, pool, alpha, time); }
/* 286 */        for (ObjectMap.Entries<ObjectMap.Entry<Node, Transform>> entries = out.entries().iterator(); entries.hasNext(); ) { ObjectMap.Entry<Node, Transform> e = entries.next();
/* 287 */         if (!((Node)e.key).isAnimated) {
/* 288 */           ((Node)e.key).isAnimated = true;
/* 289 */           ((Transform)e.value).lerp(((Node)e.key).translation, ((Node)e.key).rotation, ((Node)e.key).scale, alpha);
/*     */         }  }
/*     */        }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void removeAnimation(Animation animation) {
/* 298 */     for (Array.ArrayIterator<NodeAnimation> arrayIterator = animation.nodeAnimations.iterator(); arrayIterator.hasNext(); ) { NodeAnimation nodeAnim = arrayIterator.next();
/* 299 */       nodeAnim.node.isAnimated = false; }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3\\utils\BaseAnimationController.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */