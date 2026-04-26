/*     */ package com.badlogic.gdx.graphics.g3d;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.GLTexture;
/*     */ import com.badlogic.gdx.graphics.Mesh;
/*     */ import com.badlogic.gdx.graphics.Texture;
/*     */ import com.badlogic.gdx.graphics.VertexAttributes;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.BlendingAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.FloatAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.attributes.TextureAttribute;
/*     */ import com.badlogic.gdx.graphics.g3d.model.Animation;
/*     */ import com.badlogic.gdx.graphics.g3d.model.MeshPart;
/*     */ import com.badlogic.gdx.graphics.g3d.model.Node;
/*     */ import com.badlogic.gdx.graphics.g3d.model.NodeAnimation;
/*     */ import com.badlogic.gdx.graphics.g3d.model.NodeKeyframe;
/*     */ import com.badlogic.gdx.graphics.g3d.model.NodePart;
/*     */ import com.badlogic.gdx.graphics.g3d.model.data.ModelAnimation;
/*     */ import com.badlogic.gdx.graphics.g3d.model.data.ModelData;
/*     */ import com.badlogic.gdx.graphics.g3d.model.data.ModelMaterial;
/*     */ import com.badlogic.gdx.graphics.g3d.model.data.ModelMesh;
/*     */ import com.badlogic.gdx.graphics.g3d.model.data.ModelMeshPart;
/*     */ import com.badlogic.gdx.graphics.g3d.model.data.ModelNode;
/*     */ import com.badlogic.gdx.graphics.g3d.model.data.ModelNodeAnimation;
/*     */ import com.badlogic.gdx.graphics.g3d.model.data.ModelNodeKeyframe;
/*     */ import com.badlogic.gdx.graphics.g3d.model.data.ModelNodePart;
/*     */ import com.badlogic.gdx.graphics.g3d.model.data.ModelTexture;
/*     */ import com.badlogic.gdx.graphics.g3d.utils.TextureDescriptor;
/*     */ import com.badlogic.gdx.graphics.g3d.utils.TextureProvider;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.math.Quaternion;
/*     */ import com.badlogic.gdx.math.Vector3;
/*     */ import com.badlogic.gdx.math.collision.BoundingBox;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.ArrayMap;
/*     */ import com.badlogic.gdx.utils.BufferUtils;
/*     */ import com.badlogic.gdx.utils.Disposable;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
/*     */ import com.badlogic.gdx.utils.ObjectMap;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Model
/*     */   implements Disposable
/*     */ {
/*  75 */   public final Array<Material> materials = new Array();
/*     */   
/*  77 */   public final Array<Node> nodes = new Array();
/*     */   
/*  79 */   public final Array<Animation> animations = new Array();
/*     */   
/*  81 */   public final Array<Mesh> meshes = new Array();
/*     */ 
/*     */   
/*  84 */   public final Array<MeshPart> meshParts = new Array();
/*     */   
/*  86 */   protected final Array<Disposable> disposables = new Array();
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private ObjectMap<NodePart, ArrayMap<String, Matrix4>> nodePartBones;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Model(ModelData modelData) {
/*  97 */     this(modelData, (TextureProvider)new TextureProvider.FileTextureProvider());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void load(ModelData modelData, TextureProvider textureProvider) {
/* 108 */     loadMeshes((Iterable<ModelMesh>)modelData.meshes);
/* 109 */     loadMaterials((Iterable<ModelMaterial>)modelData.materials, textureProvider);
/* 110 */     loadNodes((Iterable<ModelNode>)modelData.nodes);
/* 111 */     loadAnimations((Iterable<ModelAnimation>)modelData.animations);
/* 112 */     calculateTransforms();
/*     */   }
/*     */   
/*     */   protected void loadAnimations(Iterable<ModelAnimation> modelAnimations) {
/* 116 */     for (ModelAnimation anim : modelAnimations) {
/* 117 */       Animation animation = new Animation();
/* 118 */       animation.id = anim.id;
/* 119 */       for (Array.ArrayIterator<ModelNodeAnimation> arrayIterator = anim.nodeAnimations.iterator(); arrayIterator.hasNext(); ) { ModelNodeAnimation nanim = arrayIterator.next();
/* 120 */         Node node = getNode(nanim.nodeId);
/* 121 */         if (node == null)
/* 122 */           continue;  NodeAnimation nodeAnim = new NodeAnimation();
/* 123 */         nodeAnim.node = node;
/*     */         
/* 125 */         if (nanim.translation != null) {
/* 126 */           nodeAnim.translation = new Array();
/* 127 */           nodeAnim.translation.ensureCapacity(nanim.translation.size);
/* 128 */           for (Array.ArrayIterator<ModelNodeKeyframe<Vector3>> arrayIterator1 = nanim.translation.iterator(); arrayIterator1.hasNext(); ) { ModelNodeKeyframe<Vector3> kf = arrayIterator1.next();
/* 129 */             if (kf.keytime > animation.duration) animation.duration = kf.keytime; 
/* 130 */             nodeAnim.translation.add(new NodeKeyframe(kf.keytime, new Vector3((kf.value == null) ? node.translation : (Vector3)kf.value))); }
/*     */         
/*     */         } 
/*     */ 
/*     */         
/* 135 */         if (nanim.rotation != null) {
/* 136 */           nodeAnim.rotation = new Array();
/* 137 */           nodeAnim.rotation.ensureCapacity(nanim.rotation.size);
/* 138 */           for (Array.ArrayIterator<ModelNodeKeyframe<Quaternion>> arrayIterator1 = nanim.rotation.iterator(); arrayIterator1.hasNext(); ) { ModelNodeKeyframe<Quaternion> kf = arrayIterator1.next();
/* 139 */             if (kf.keytime > animation.duration) animation.duration = kf.keytime; 
/* 140 */             nodeAnim.rotation.add(new NodeKeyframe(kf.keytime, new Quaternion((kf.value == null) ? node.rotation : (Quaternion)kf.value))); }
/*     */         
/*     */         } 
/*     */ 
/*     */         
/* 145 */         if (nanim.scaling != null) {
/* 146 */           nodeAnim.scaling = new Array();
/* 147 */           nodeAnim.scaling.ensureCapacity(nanim.scaling.size);
/* 148 */           for (Array.ArrayIterator<ModelNodeKeyframe<Vector3>> arrayIterator1 = nanim.scaling.iterator(); arrayIterator1.hasNext(); ) { ModelNodeKeyframe<Vector3> kf = arrayIterator1.next();
/* 149 */             if (kf.keytime > animation.duration) animation.duration = kf.keytime; 
/* 150 */             nodeAnim.scaling.add(new NodeKeyframe(kf.keytime, new Vector3((kf.value == null) ? node.scale : (Vector3)kf.value))); }
/*     */         
/*     */         } 
/*     */ 
/*     */         
/* 155 */         if ((nodeAnim.translation != null && nodeAnim.translation.size > 0) || (nodeAnim.rotation != null && nodeAnim.rotation.size > 0) || (nodeAnim.scaling != null && nodeAnim.scaling.size > 0))
/*     */         {
/* 157 */           animation.nodeAnimations.add(nodeAnim); }  }
/*     */       
/* 159 */       if (animation.nodeAnimations.size > 0) this.animations.add(animation); 
/*     */     } 
/*     */   }
/*     */   
/* 163 */   public Model() { this.nodePartBones = new ObjectMap(); } public Model(ModelData modelData, TextureProvider textureProvider) { this.nodePartBones = new ObjectMap();
/*     */     load(modelData, textureProvider); }
/*     */    protected void loadNodes(Iterable<ModelNode> modelNodes) {
/* 166 */     this.nodePartBones.clear();
/* 167 */     for (ModelNode node : modelNodes) {
/* 168 */       this.nodes.add(loadNode(node));
/*     */     }
/* 170 */     for (ObjectMap.Entries<ObjectMap.Entry<NodePart, ArrayMap<String, Matrix4>>> entries = this.nodePartBones.entries().iterator(); entries.hasNext(); ) { ObjectMap.Entry<NodePart, ArrayMap<String, Matrix4>> e = entries.next();
/* 171 */       if (((NodePart)e.key).invBoneBindTransforms == null)
/* 172 */         ((NodePart)e.key).invBoneBindTransforms = new ArrayMap(Node.class, Matrix4.class); 
/* 173 */       ((NodePart)e.key).invBoneBindTransforms.clear();
/* 174 */       for (ObjectMap.Entry<String, Matrix4> b : (Iterable<ObjectMap.Entry<String, Matrix4>>)((ArrayMap)e.value).entries())
/* 175 */         ((NodePart)e.key).invBoneBindTransforms.put(getNode((String)b.key), (new Matrix4((Matrix4)b.value)).inv());  }
/*     */   
/*     */   }
/*     */   
/*     */   protected Node loadNode(ModelNode modelNode) {
/* 180 */     Node node = new Node();
/* 181 */     node.id = modelNode.id;
/*     */     
/* 183 */     if (modelNode.translation != null) node.translation.set(modelNode.translation); 
/* 184 */     if (modelNode.rotation != null) node.rotation.set(modelNode.rotation); 
/* 185 */     if (modelNode.scale != null) node.scale.set(modelNode.scale);
/*     */     
/* 187 */     if (modelNode.parts != null) {
/* 188 */       for (ModelNodePart modelNodePart : modelNode.parts) {
/* 189 */         MeshPart meshPart = null;
/* 190 */         Material meshMaterial = null;
/*     */         
/* 192 */         if (modelNodePart.meshPartId != null) {
/* 193 */           for (Array.ArrayIterator<MeshPart> arrayIterator = this.meshParts.iterator(); arrayIterator.hasNext(); ) { MeshPart part = arrayIterator.next();
/* 194 */             if (modelNodePart.meshPartId.equals(part.id)) {
/* 195 */               meshPart = part;
/*     */               
/*     */               break;
/*     */             }  }
/*     */         
/*     */         }
/* 201 */         if (modelNodePart.materialId != null) {
/* 202 */           for (Array.ArrayIterator<Material> arrayIterator = this.materials.iterator(); arrayIterator.hasNext(); ) { Material material = arrayIterator.next();
/* 203 */             if (modelNodePart.materialId.equals(material.id)) {
/* 204 */               meshMaterial = material;
/*     */               
/*     */               break;
/*     */             }  }
/*     */         
/*     */         }
/* 210 */         if (meshPart == null || meshMaterial == null) throw new GdxRuntimeException("Invalid node: " + node.id);
/*     */         
/* 212 */         NodePart nodePart = new NodePart();
/* 213 */         nodePart.meshPart = meshPart;
/* 214 */         nodePart.material = meshMaterial;
/* 215 */         node.parts.add(nodePart);
/* 216 */         if (modelNodePart.bones != null) this.nodePartBones.put(nodePart, modelNodePart.bones);
/*     */       
/*     */       } 
/*     */     }
/* 220 */     if (modelNode.children != null) {
/* 221 */       for (ModelNode child : modelNode.children) {
/* 222 */         node.addChild(loadNode(child));
/*     */       }
/*     */     }
/*     */     
/* 226 */     return node;
/*     */   }
/*     */   
/*     */   protected void loadMeshes(Iterable<ModelMesh> meshes) {
/* 230 */     for (ModelMesh mesh : meshes) {
/* 231 */       convertMesh(mesh);
/*     */     }
/*     */   }
/*     */   
/*     */   protected void convertMesh(ModelMesh modelMesh) {
/* 236 */     int numIndices = 0;
/* 237 */     for (ModelMeshPart part : modelMesh.parts) {
/* 238 */       numIndices += part.indices.length;
/*     */     }
/* 240 */     boolean hasIndices = (numIndices > 0);
/* 241 */     VertexAttributes attributes = new VertexAttributes(modelMesh.attributes);
/* 242 */     int numVertices = modelMesh.vertices.length / attributes.vertexSize / 4;
/*     */     
/* 244 */     Mesh mesh = new Mesh(true, numVertices, numIndices, attributes);
/* 245 */     this.meshes.add(mesh);
/* 246 */     this.disposables.add(mesh);
/*     */     
/* 248 */     BufferUtils.copy(modelMesh.vertices, mesh.getVerticesBuffer(), modelMesh.vertices.length, 0);
/* 249 */     int offset = 0;
/* 250 */     mesh.getIndicesBuffer().clear();
/* 251 */     for (ModelMeshPart part : modelMesh.parts) {
/* 252 */       MeshPart meshPart = new MeshPart();
/* 253 */       meshPart.id = part.id;
/* 254 */       meshPart.primitiveType = part.primitiveType;
/* 255 */       meshPart.offset = offset;
/* 256 */       meshPart.size = hasIndices ? part.indices.length : numVertices;
/* 257 */       meshPart.mesh = mesh;
/* 258 */       if (hasIndices) {
/* 259 */         mesh.getIndicesBuffer().put(part.indices);
/*     */       }
/* 261 */       offset += meshPart.size;
/* 262 */       this.meshParts.add(meshPart);
/*     */     } 
/* 264 */     mesh.getIndicesBuffer().position(0);
/* 265 */     for (Array.ArrayIterator<MeshPart> arrayIterator = this.meshParts.iterator(); arrayIterator.hasNext(); ) { MeshPart part = arrayIterator.next();
/* 266 */       part.update(); }
/*     */   
/*     */   }
/*     */   protected void loadMaterials(Iterable<ModelMaterial> modelMaterials, TextureProvider textureProvider) {
/* 270 */     for (ModelMaterial mtl : modelMaterials) {
/* 271 */       this.materials.add(convertMaterial(mtl, textureProvider));
/*     */     }
/*     */   }
/*     */   
/*     */   protected Material convertMaterial(ModelMaterial mtl, TextureProvider textureProvider) {
/* 276 */     Material result = new Material();
/* 277 */     result.id = mtl.id;
/* 278 */     if (mtl.ambient != null) result.set((Attribute)new ColorAttribute(ColorAttribute.Ambient, mtl.ambient)); 
/* 279 */     if (mtl.diffuse != null) result.set((Attribute)new ColorAttribute(ColorAttribute.Diffuse, mtl.diffuse)); 
/* 280 */     if (mtl.specular != null) result.set((Attribute)new ColorAttribute(ColorAttribute.Specular, mtl.specular)); 
/* 281 */     if (mtl.emissive != null) result.set((Attribute)new ColorAttribute(ColorAttribute.Emissive, mtl.emissive)); 
/* 282 */     if (mtl.reflection != null) result.set((Attribute)new ColorAttribute(ColorAttribute.Reflection, mtl.reflection)); 
/* 283 */     if (mtl.shininess > 0.0F) result.set((Attribute)new FloatAttribute(FloatAttribute.Shininess, mtl.shininess)); 
/* 284 */     if (mtl.opacity != 1.0F) result.set((Attribute)new BlendingAttribute(770, 771, mtl.opacity));
/*     */     
/* 286 */     ObjectMap<String, Texture> textures = new ObjectMap();
/*     */ 
/*     */     
/* 289 */     if (mtl.textures != null) {
/* 290 */       for (Array.ArrayIterator<ModelTexture> arrayIterator = mtl.textures.iterator(); arrayIterator.hasNext(); ) { Texture texture; ModelTexture tex = arrayIterator.next();
/*     */         
/* 292 */         if (textures.containsKey(tex.fileName)) {
/* 293 */           texture = (Texture)textures.get(tex.fileName);
/*     */         } else {
/* 295 */           texture = textureProvider.load(tex.fileName);
/* 296 */           textures.put(tex.fileName, texture);
/* 297 */           this.disposables.add(texture);
/*     */         } 
/*     */         
/* 300 */         TextureDescriptor descriptor = new TextureDescriptor((GLTexture)texture);
/* 301 */         descriptor.minFilter = texture.getMinFilter();
/* 302 */         descriptor.magFilter = texture.getMagFilter();
/* 303 */         descriptor.uWrap = texture.getUWrap();
/* 304 */         descriptor.vWrap = texture.getVWrap();
/*     */         
/* 306 */         float offsetU = (tex.uvTranslation == null) ? 0.0F : tex.uvTranslation.x;
/* 307 */         float offsetV = (tex.uvTranslation == null) ? 0.0F : tex.uvTranslation.y;
/* 308 */         float scaleU = (tex.uvScaling == null) ? 1.0F : tex.uvScaling.x;
/* 309 */         float scaleV = (tex.uvScaling == null) ? 1.0F : tex.uvScaling.y;
/*     */         
/* 311 */         switch (tex.usage) {
/*     */           case 2:
/* 313 */             result.set((Attribute)new TextureAttribute(TextureAttribute.Diffuse, descriptor, offsetU, offsetV, scaleU, scaleV));
/*     */           
/*     */           case 5:
/* 316 */             result.set((Attribute)new TextureAttribute(TextureAttribute.Specular, descriptor, offsetU, offsetV, scaleU, scaleV));
/*     */           
/*     */           case 8:
/* 319 */             result.set((Attribute)new TextureAttribute(TextureAttribute.Bump, descriptor, offsetU, offsetV, scaleU, scaleV));
/*     */           
/*     */           case 7:
/* 322 */             result.set((Attribute)new TextureAttribute(TextureAttribute.Normal, descriptor, offsetU, offsetV, scaleU, scaleV));
/*     */           
/*     */           case 4:
/* 325 */             result.set((Attribute)new TextureAttribute(TextureAttribute.Ambient, descriptor, offsetU, offsetV, scaleU, scaleV));
/*     */           
/*     */           case 3:
/* 328 */             result.set((Attribute)new TextureAttribute(TextureAttribute.Emissive, descriptor, offsetU, offsetV, scaleU, scaleV));
/*     */           
/*     */           case 10:
/* 331 */             result.set((Attribute)new TextureAttribute(TextureAttribute.Reflection, descriptor, offsetU, offsetV, scaleU, scaleV));
/*     */         } 
/*     */         
/*     */          }
/*     */     
/*     */     }
/* 337 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void manageDisposable(Disposable disposable) {
/* 344 */     if (!this.disposables.contains(disposable, true)) this.disposables.add(disposable);
/*     */   
/*     */   }
/*     */   
/*     */   public Iterable<Disposable> getManagedDisposables() {
/* 349 */     return (Iterable<Disposable>)this.disposables;
/*     */   }
/*     */ 
/*     */   
/*     */   public void dispose() {
/* 354 */     for (Array.ArrayIterator<Disposable> arrayIterator = this.disposables.iterator(); arrayIterator.hasNext(); ) { Disposable disposable = arrayIterator.next();
/* 355 */       disposable.dispose(); }
/*     */   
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
/* 367 */     int n = this.nodes.size; int i;
/* 368 */     for (i = 0; i < n; i++) {
/* 369 */       ((Node)this.nodes.get(i)).calculateTransforms(true);
/*     */     }
/* 371 */     for (i = 0; i < n; i++) {
/* 372 */       ((Node)this.nodes.get(i)).calculateBoneTransforms(true);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BoundingBox calculateBoundingBox(BoundingBox out) {
/* 380 */     out.inf();
/* 381 */     return extendBoundingBox(out);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BoundingBox extendBoundingBox(BoundingBox out) {
/* 389 */     int n = this.nodes.size;
/* 390 */     for (int i = 0; i < n; i++)
/* 391 */       ((Node)this.nodes.get(i)).extendBoundingBox(out); 
/* 392 */     return out;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Animation getAnimation(String id) {
/* 398 */     return getAnimation(id, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Animation getAnimation(String id, boolean ignoreCase) {
/* 405 */     int n = this.animations.size;
/*     */     
/* 407 */     if (ignoreCase)
/* 408 */     { for (int i = 0; i < n; i++) {
/* 409 */         Animation animation; if ((animation = (Animation)this.animations.get(i)).id.equalsIgnoreCase(id)) return animation; 
/*     */       }  }
/* 411 */     else { for (int i = 0; i < n; i++) {
/* 412 */         Animation animation; if ((animation = (Animation)this.animations.get(i)).id.equals(id)) return animation; 
/*     */       }  }
/* 414 */      return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Material getMaterial(String id) {
/* 420 */     return getMaterial(id, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Material getMaterial(String id, boolean ignoreCase) {
/* 427 */     int n = this.materials.size;
/*     */     
/* 429 */     if (ignoreCase)
/* 430 */     { for (int i = 0; i < n; i++) {
/* 431 */         Material material; if ((material = (Material)this.materials.get(i)).id.equalsIgnoreCase(id)) return material; 
/*     */       }  }
/* 433 */     else { for (int i = 0; i < n; i++) {
/* 434 */         Material material; if ((material = (Material)this.materials.get(i)).id.equals(id)) return material; 
/*     */       }  }
/* 436 */      return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Node getNode(String id) {
/* 442 */     return getNode(id, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Node getNode(String id, boolean recursive) {
/* 449 */     return getNode(id, recursive, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Node getNode(String id, boolean recursive, boolean ignoreCase) {
/* 457 */     return Node.getNode(this.nodes, id, recursive, ignoreCase);
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\g3d\Model.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */