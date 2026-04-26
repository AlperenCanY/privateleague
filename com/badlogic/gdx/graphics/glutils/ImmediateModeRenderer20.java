/*     */ package com.badlogic.gdx.graphics.glutils;
/*     */ 
/*     */ import com.badlogic.gdx.graphics.Color;
/*     */ import com.badlogic.gdx.graphics.Mesh;
/*     */ import com.badlogic.gdx.graphics.VertexAttribute;
/*     */ import com.badlogic.gdx.math.Matrix4;
/*     */ import com.badlogic.gdx.utils.Array;
/*     */ import com.badlogic.gdx.utils.GdxRuntimeException;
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
/*     */ public class ImmediateModeRenderer20
/*     */   implements ImmediateModeRenderer
/*     */ {
/*     */   private int primitiveType;
/*     */   private int vertexIdx;
/*     */   private int numSetTexCoords;
/*     */   private final int maxVertices;
/*     */   private int numVertices;
/*     */   private final Mesh mesh;
/*     */   private ShaderProgram shader;
/*     */   private boolean ownsShader;
/*     */   private final int numTexCoords;
/*     */   private final int vertexSize;
/*     */   private final int normalOffset;
/*     */   private final int colorOffset;
/*     */   private final int texCoordOffset;
/*  45 */   private final Matrix4 projModelView = new Matrix4();
/*     */   private final float[] vertices;
/*     */   private final String[] shaderUniformNames;
/*     */   
/*     */   public ImmediateModeRenderer20(boolean hasNormals, boolean hasColors, int numTexCoords) {
/*  50 */     this(5000, hasNormals, hasColors, numTexCoords, createDefaultShader(hasNormals, hasColors, numTexCoords));
/*  51 */     this.ownsShader = true;
/*     */   }
/*     */   
/*     */   public ImmediateModeRenderer20(int maxVertices, boolean hasNormals, boolean hasColors, int numTexCoords) {
/*  55 */     this(maxVertices, hasNormals, hasColors, numTexCoords, createDefaultShader(hasNormals, hasColors, numTexCoords));
/*  56 */     this.ownsShader = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public ImmediateModeRenderer20(int maxVertices, boolean hasNormals, boolean hasColors, int numTexCoords, ShaderProgram shader) {
/*  61 */     this.maxVertices = maxVertices;
/*  62 */     this.numTexCoords = numTexCoords;
/*  63 */     this.shader = shader;
/*     */     
/*  65 */     VertexAttribute[] attribs = buildVertexAttributes(hasNormals, hasColors, numTexCoords);
/*  66 */     this.mesh = new Mesh(false, maxVertices, 0, attribs);
/*     */     
/*  68 */     this.vertices = new float[maxVertices * (this.mesh.getVertexAttributes()).vertexSize / 4];
/*  69 */     this.vertexSize = (this.mesh.getVertexAttributes()).vertexSize / 4;
/*  70 */     this.normalOffset = (this.mesh.getVertexAttribute(8) != null) ? ((this.mesh.getVertexAttribute(8)).offset / 4) : 0;
/*  71 */     this.colorOffset = (this.mesh.getVertexAttribute(4) != null) ? ((this.mesh.getVertexAttribute(4)).offset / 4) : 0;
/*     */     
/*  73 */     this
/*  74 */       .texCoordOffset = (this.mesh.getVertexAttribute(16) != null) ? ((this.mesh.getVertexAttribute(16)).offset / 4) : 0;
/*     */ 
/*     */     
/*  77 */     this.shaderUniformNames = new String[numTexCoords];
/*  78 */     for (int i = 0; i < numTexCoords; i++) {
/*  79 */       this.shaderUniformNames[i] = "u_sampler" + i;
/*     */     }
/*     */   }
/*     */   
/*     */   private VertexAttribute[] buildVertexAttributes(boolean hasNormals, boolean hasColor, int numTexCoords) {
/*  84 */     Array<VertexAttribute> attribs = new Array();
/*  85 */     attribs.add(new VertexAttribute(1, 3, "a_position"));
/*  86 */     if (hasNormals) attribs.add(new VertexAttribute(8, 3, "a_normal")); 
/*  87 */     if (hasColor) attribs.add(new VertexAttribute(4, 4, "a_color")); 
/*  88 */     for (int i = 0; i < numTexCoords; i++) {
/*  89 */       attribs.add(new VertexAttribute(16, 2, "a_texCoord" + i));
/*     */     }
/*  91 */     VertexAttribute[] array = new VertexAttribute[attribs.size];
/*  92 */     for (int j = 0; j < attribs.size; j++)
/*  93 */       array[j] = (VertexAttribute)attribs.get(j); 
/*  94 */     return array;
/*     */   }
/*     */   
/*     */   public void setShader(ShaderProgram shader) {
/*  98 */     if (this.ownsShader) this.shader.dispose(); 
/*  99 */     this.shader = shader;
/* 100 */     this.ownsShader = false;
/*     */   }
/*     */   
/*     */   public ShaderProgram getShader() {
/* 104 */     return this.shader;
/*     */   }
/*     */   
/*     */   public void begin(Matrix4 projModelView, int primitiveType) {
/* 108 */     this.projModelView.set(projModelView);
/* 109 */     this.primitiveType = primitiveType;
/*     */   }
/*     */   
/*     */   public void color(Color color) {
/* 113 */     this.vertices[this.vertexIdx + this.colorOffset] = color.toFloatBits();
/*     */   }
/*     */   
/*     */   public void color(float r, float g, float b, float a) {
/* 117 */     this.vertices[this.vertexIdx + this.colorOffset] = Color.toFloatBits(r, g, b, a);
/*     */   }
/*     */   
/*     */   public void color(float colorBits) {
/* 121 */     this.vertices[this.vertexIdx + this.colorOffset] = colorBits;
/*     */   }
/*     */   
/*     */   public void texCoord(float u, float v) {
/* 125 */     int idx = this.vertexIdx + this.texCoordOffset;
/* 126 */     this.vertices[idx + this.numSetTexCoords] = u;
/* 127 */     this.vertices[idx + this.numSetTexCoords + 1] = v;
/* 128 */     this.numSetTexCoords += 2;
/*     */   }
/*     */   
/*     */   public void normal(float x, float y, float z) {
/* 132 */     int idx = this.vertexIdx + this.normalOffset;
/* 133 */     this.vertices[idx] = x;
/* 134 */     this.vertices[idx + 1] = y;
/* 135 */     this.vertices[idx + 2] = z;
/*     */   }
/*     */   
/*     */   public void vertex(float x, float y, float z) {
/* 139 */     int idx = this.vertexIdx;
/* 140 */     this.vertices[idx] = x;
/* 141 */     this.vertices[idx + 1] = y;
/* 142 */     this.vertices[idx + 2] = z;
/*     */     
/* 144 */     this.numSetTexCoords = 0;
/* 145 */     this.vertexIdx += this.vertexSize;
/* 146 */     this.numVertices++;
/*     */   }
/*     */   
/*     */   public void flush() {
/* 150 */     if (this.numVertices == 0)
/* 151 */       return;  this.shader.bind();
/* 152 */     this.shader.setUniformMatrix("u_projModelView", this.projModelView);
/* 153 */     for (int i = 0; i < this.numTexCoords; i++)
/* 154 */       this.shader.setUniformi(this.shaderUniformNames[i], i); 
/* 155 */     this.mesh.setVertices(this.vertices, 0, this.vertexIdx);
/* 156 */     this.mesh.render(this.shader, this.primitiveType);
/*     */     
/* 158 */     this.numSetTexCoords = 0;
/* 159 */     this.vertexIdx = 0;
/* 160 */     this.numVertices = 0;
/*     */   }
/*     */   
/*     */   public void end() {
/* 164 */     flush();
/*     */   }
/*     */   
/*     */   public int getNumVertices() {
/* 168 */     return this.numVertices;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxVertices() {
/* 173 */     return this.maxVertices;
/*     */   }
/*     */   
/*     */   public void dispose() {
/* 177 */     if (this.ownsShader && this.shader != null) this.shader.dispose(); 
/* 178 */     this.mesh.dispose();
/*     */   }
/*     */   
/*     */   private static String createVertexShader(boolean hasNormals, boolean hasColors, int numTexCoords) {
/* 182 */     String shader = "attribute vec4 a_position;\n" + (hasNormals ? "attribute vec3 a_normal;\n" : "") + (hasColors ? "attribute vec4 a_color;\n" : "");
/*     */     
/*     */     int i;
/*     */     
/* 186 */     for (i = 0; i < numTexCoords; i++) {
/* 187 */       shader = shader + "attribute vec2 a_texCoord" + i + ";\n";
/*     */     }
/*     */     
/* 190 */     shader = shader + "uniform mat4 u_projModelView;\n" + (hasColors ? "varying vec4 v_col;\n" : "");
/*     */ 
/*     */     
/* 193 */     for (i = 0; i < numTexCoords; i++) {
/* 194 */       shader = shader + "varying vec2 v_tex" + i + ";\n";
/*     */     }
/*     */     
/* 197 */     shader = shader + "void main() {\n   gl_Position = u_projModelView * a_position;\n";
/* 198 */     if (hasColors) {
/* 199 */       shader = shader + "   v_col = a_color;\n   v_col.a *= 255.0 / 254.0;\n";
/*     */     }
/*     */ 
/*     */     
/* 203 */     for (i = 0; i < numTexCoords; i++) {
/* 204 */       shader = shader + "   v_tex" + i + " = " + "a_texCoord" + i + ";\n";
/*     */     }
/* 206 */     shader = shader + "   gl_PointSize = 1.0;\n}\n";
/*     */     
/* 208 */     return shader;
/*     */   }
/*     */   
/*     */   private static String createFragmentShader(boolean hasNormals, boolean hasColors, int numTexCoords) {
/* 212 */     String shader = "#ifdef GL_ES\nprecision mediump float;\n#endif\n";
/*     */     
/* 214 */     if (hasColors) shader = shader + "varying vec4 v_col;\n";  int i;
/* 215 */     for (i = 0; i < numTexCoords; i++) {
/* 216 */       shader = shader + "varying vec2 v_tex" + i + ";\n";
/* 217 */       shader = shader + "uniform sampler2D u_sampler" + i + ";\n";
/*     */     } 
/*     */     
/* 220 */     shader = shader + "void main() {\n   gl_FragColor = " + (hasColors ? "v_col" : "vec4(1, 1, 1, 1)");
/*     */ 
/*     */     
/* 223 */     if (numTexCoords > 0) shader = shader + " * ";
/*     */     
/* 225 */     for (i = 0; i < numTexCoords; i++) {
/* 226 */       if (i == numTexCoords - 1) {
/* 227 */         shader = shader + " texture2D(u_sampler" + i + ",  v_tex" + i + ")";
/*     */       } else {
/* 229 */         shader = shader + " texture2D(u_sampler" + i + ",  v_tex" + i + ") *";
/*     */       } 
/*     */     } 
/*     */     
/* 233 */     shader = shader + ";\n}";
/* 234 */     return shader;
/*     */   }
/*     */ 
/*     */   
/*     */   public static ShaderProgram createDefaultShader(boolean hasNormals, boolean hasColors, int numTexCoords) {
/* 239 */     String vertexShader = createVertexShader(hasNormals, hasColors, numTexCoords);
/* 240 */     String fragmentShader = createFragmentShader(hasNormals, hasColors, numTexCoords);
/* 241 */     ShaderProgram program = new ShaderProgram(vertexShader, fragmentShader);
/* 242 */     if (!program.isCompiled()) throw new GdxRuntimeException("Error compiling shader: " + program.getLog()); 
/* 243 */     return program;
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gdx\graphics\glutils\ImmediateModeRenderer20.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */