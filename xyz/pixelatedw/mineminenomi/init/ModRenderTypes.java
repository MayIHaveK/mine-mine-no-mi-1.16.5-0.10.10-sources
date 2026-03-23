/*     */ package xyz.pixelatedw.mineminenomi.init;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import net.minecraft.client.Minecraft;
/*     */ import net.minecraft.client.renderer.RenderState;
/*     */ import net.minecraft.client.renderer.RenderType;
/*     */ import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
/*     */ import net.minecraft.client.renderer.vertex.VertexFormat;
/*     */ import net.minecraft.util.ResourceLocation;
/*     */ import xyz.pixelatedw.mineminenomi.renderers.blocks.FlagTileEntityRenderer;
/*     */ 
/*     */ public class ModRenderTypes extends RenderType {
/*     */   public ModRenderTypes(String name, VertexFormat format, int drawMode, int bufferSize, boolean useDelegate, boolean needsSorting, Runnable setupTask, Runnable clearTask) {
/*  19 */     super(name, format, drawMode, bufferSize, useDelegate, needsSorting, setupTask, clearTask);
/*     */   }
/*     */   
/*  22 */   public static final RenderState.TargetState AURA_TARGET = new RenderState.TargetState("mineminenomi:aura_target", () -> 
/*  23 */       ModRenderTypeBuffers.getInstance().getHakiAuraFramebuffer().func_147610_a(false), () -> 
/*     */       
/*  25 */       Minecraft.func_71410_x().func_147110_a().func_147610_a(false));
/*     */   
/*  28 */   public static final RenderType ENERGY = (RenderType)func_228633_a_("mineminenomi:energy", DefaultVertexFormats.field_227850_m_, 7, 256, false, true, 
/*  29 */       RenderType.State.func_228694_a_()
/*  30 */       .func_228724_a_(RenderState.field_228523_o_)
/*  31 */       .func_228714_a_(RenderState.field_228534_z_)
/*  32 */       .func_228713_a_(RenderState.field_228517_i_)
/*  33 */       .func_228726_a_(RenderState.field_228512_d_)
/*  34 */       .func_228728_a_(true));
/*     */   
/*  36 */   public static final RenderType ENERGY_NO_CULL = (RenderType)func_228633_a_("mineminenomi:energy_no_cull", DefaultVertexFormats.field_227850_m_, 7, 256, false, true, 
/*  37 */       RenderType.State.func_228694_a_()
/*  38 */       .func_228724_a_(RenderState.field_228523_o_)
/*  39 */       .func_228714_a_(RenderState.field_228491_A_)
/*  40 */       .func_228713_a_(RenderState.field_228517_i_)
/*  41 */       .func_228726_a_(RenderState.field_228512_d_)
/*  42 */       .func_228728_a_(true));
/*     */   
/*  44 */   public static final RenderType SOLID = (RenderType)func_228633_a_("mineminenomi:solid", DefaultVertexFormats.field_227850_m_, 7, 256, false, true, 
/*  45 */       RenderType.State.func_228694_a_()
/*  46 */       .func_228724_a_(RenderState.field_228523_o_)
/*  47 */       .func_228714_a_(RenderState.field_228534_z_)
/*  48 */       .func_228728_a_(true));
/*     */   
/*  50 */   public static final RenderType TRANSPARENT_COLOR2 = (RenderType)func_228633_a_("mineminenomi:translucent_color_notexture2", DefaultVertexFormats.field_227850_m_, 7, 256, false, true, 
/*  51 */       RenderType.State.func_228694_a_()
/*  52 */       .func_228726_a_(field_228515_g_)
/*  53 */       .func_228724_a_(field_228523_o_)
/*  54 */       .func_228714_a_(RenderState.field_228491_A_)
/*  55 */       .func_228719_a_(field_228528_t_)
/*  56 */       .func_228716_a_(field_228532_x_)
/*  57 */       .func_228728_a_(true));
/*     */   
/*  59 */   public static final RenderType TRANSPARENT_COLOR = (RenderType)func_228633_a_("mineminenomi:translucent_color_notexture", DefaultVertexFormats.field_227849_i_, 7, 256, true, true, 
/*  60 */       RenderType.State.func_228694_a_()
/*  61 */       .func_228726_a_(field_228515_g_)
/*  62 */       .func_228724_a_(field_228523_o_)
/*  63 */       .func_228714_a_(RenderState.field_228491_A_)
/*  64 */       .func_228719_a_(field_228528_t_)
/*  65 */       .func_228716_a_(field_228532_x_)
/*  66 */       .func_228728_a_(true));
/*     */   
/*  68 */   public static final RenderType FLAG = (RenderType)func_228633_a_("mineminenomi:flag", DefaultVertexFormats.field_227850_m_, 7, 256, false, true, 
/*  69 */       RenderType.State.func_228694_a_()
/*  70 */       .func_228726_a_(field_228515_g_)
/*  71 */       .func_228724_a_(field_228523_o_)
/*  72 */       .func_228714_a_(RenderState.field_228534_z_)
/*  73 */       .func_228719_a_(field_228528_t_)
/*  74 */       .func_228716_a_(field_228533_y_)
/*  75 */       .func_228728_a_(true));
/*     */   
/*  77 */   public static final RenderType FLAG_ON_FIRE = (RenderType)func_228633_a_("mineminenomi:flag_on_fire", DefaultVertexFormats.field_227849_i_, 7, 256, false, true, 
/*  78 */       RenderType.State.func_228694_a_()
/*  79 */       .func_228726_a_(field_228515_g_)
/*  80 */       .func_228724_a_(new RenderState.TextureState(FlagTileEntityRenderer.ON_FIRE_TEXTURE, false, false))
/*  81 */       .func_228714_a_(RenderState.field_228534_z_)
/*  82 */       .func_228719_a_(field_228528_t_)
/*  83 */       .func_228716_a_(field_228533_y_)
/*  84 */       .func_228725_a_(field_228527_s_)
/*  85 */       .func_228718_a_(field_239235_M_)
/*  86 */       .func_228728_a_(true));
/*     */   
/*     */   public static RenderType getNewAuraRenderType() {
/*  89 */     return (RenderType)func_228633_a_("mineminenomi:aura", DefaultVertexFormats.field_227851_o_, 7, 256, true, true, 
/*  90 */         RenderType.State.func_228694_a_()
/*  91 */         .func_228714_a_(field_228491_A_)
/*  92 */         .func_228713_a_(field_228517_i_)
/*  93 */         .func_228725_a_(field_228525_q_)
/*  94 */         .func_228717_a_(field_228501_K_)
/*  95 */         .func_228721_a_(AURA_TARGET)
/*  96 */         .func_228728_a_(true));
/*     */   }
/*     */   
/*     */   public static RenderType getEnergyRenderType() {
/* 101 */     RenderType.State state = RenderType.State.func_228694_a_()
/* 102 */       .func_228724_a_(RenderState.field_228523_o_)
/* 103 */       .func_228714_a_(RenderState.field_228534_z_)
/* 104 */       .func_228713_a_(RenderState.field_228517_i_)
/* 105 */       .func_228716_a_(RenderState.field_228532_x_)
/*     */       
/* 107 */       .func_228726_a_(RenderState.field_228512_d_)
/* 108 */       .func_228728_a_(true);
/* 110 */     return (RenderType)func_228633_a_("mineminenomi:energy", DefaultVertexFormats.field_227850_m_, 7, 256, false, true, state);
/*     */   }
/*     */   
/*     */   public static RenderType getArenaFogRenderType(ResourceLocation texture) {
/* 114 */     RenderState.TextureState textureState = new RenderState.TextureState(texture, false, false);
/* 115 */     RenderType.State state = RenderType.State.func_228694_a_()
/* 116 */       .func_228724_a_(textureState)
/*     */       
/* 120 */       .func_228714_a_(field_228534_z_)
/* 121 */       .func_228728_a_(true);
/* 123 */     return (RenderType)func_228633_a_("mineminenomi:arena_fog", DefaultVertexFormats.field_227852_q_, 4, 256, false, true, state);
/*     */   }
/*     */   
/*     */   public static RenderType getAuraRenderType(ResourceLocation texture) {
/* 128 */     RenderState.TextureState textureState = new RenderState.TextureState(texture, false, false);
/* 129 */     RenderType.State state = RenderType.State.func_228694_a_()
/* 130 */       .func_228724_a_(textureState)
/* 131 */       .func_228726_a_(field_228515_g_)
/* 132 */       .func_228716_a_(field_228532_x_)
/* 133 */       .func_228713_a_(field_228517_i_)
/* 134 */       .func_228719_a_(field_228528_t_)
/* 135 */       .func_228722_a_(field_228530_v_)
/* 136 */       .func_228728_a_(true);
/* 138 */     return (RenderType)func_228633_a_("mineminenomi:aura_color_notexture", DefaultVertexFormats.field_227849_i_, 7, 256, true, true, state);
/*     */   }
/*     */   
/*     */   public static RenderType getYomiRenderType(ResourceLocation texture) {
/* 143 */     RenderState.TextureState textureState = new RenderState.TextureState(texture, false, false);
/* 144 */     RenderType.State state = RenderType.State.func_228694_a_()
/* 145 */       .func_228726_a_(RenderState.TransparencyState.field_228515_g_)
/* 146 */       .func_228713_a_(RenderState.AlphaState.field_228517_i_)
/* 147 */       .func_228719_a_(RenderState.LightmapState.field_228528_t_)
/* 148 */       .func_228716_a_(RenderState.DiffuseLightingState.field_228532_x_)
/* 149 */       .func_228714_a_(RenderState.CullState.field_228491_A_)
/* 150 */       .func_228724_a_(textureState)
/* 151 */       .func_228728_a_(true);
/* 152 */     return (RenderType)func_228633_a_("mineminenomi:yomi", DefaultVertexFormats.field_227849_i_, 7, 256, true, true, state);
/*     */   }
/*     */   
/*     */   public static RenderType getZoanRenderType(ResourceLocation texture) {
/* 157 */     RenderState.TextureState textureState = new RenderState.TextureState(texture, false, false);
/* 158 */     RenderType.State state = RenderType.State.func_228694_a_()
/* 159 */       .func_228726_a_(RenderState.TransparencyState.field_228515_g_)
/* 160 */       .func_228713_a_(RenderState.AlphaState.field_228517_i_)
/* 161 */       .func_228719_a_(RenderState.LightmapState.field_228528_t_)
/* 162 */       .func_228722_a_(field_228530_v_)
/* 163 */       .func_228716_a_(RenderState.DiffuseLightingState.field_228532_x_)
/* 164 */       .func_228714_a_(RenderState.CullState.field_228491_A_)
/* 165 */       .func_228724_a_(textureState)
/* 166 */       .func_228728_a_(true);
/* 167 */     return (RenderType)func_228633_a_("mineminenomi:zoan", DefaultVertexFormats.field_227849_i_, 7, 256, true, true, state);
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public static RenderType getZoanWithCullingRenderType(ResourceLocation texture) {
/* 173 */     RenderState.TextureState textureState = new RenderState.TextureState(texture, false, false);
/* 174 */     RenderType.State state = RenderType.State.func_228694_a_()
/* 175 */       .func_228726_a_(RenderState.TransparencyState.field_228515_g_)
/* 176 */       .func_228713_a_(RenderState.AlphaState.field_228517_i_)
/* 177 */       .func_228719_a_(RenderState.LightmapState.field_228528_t_)
/* 178 */       .func_228722_a_(field_228530_v_)
/* 179 */       .func_228716_a_(RenderState.DiffuseLightingState.field_228532_x_)
/* 180 */       .func_228724_a_(textureState)
/* 181 */       .func_228728_a_(true);
/* 182 */     return (RenderType)func_228633_a_("mineminenomi:zoan", DefaultVertexFormats.field_227849_i_, 7, 256, true, true, state);
/*     */   }
/*     */   
/*     */   public static RenderType getAbilityBody(ResourceLocation texture) {
/* 187 */     return getAbilityBody(texture, false, false);
/*     */   }
/*     */   
/*     */   public static RenderType getAbilityBody(ResourceLocation texture, boolean equalDepthTest, boolean culling) {
/* 192 */     RenderState.TextureState textureState = new RenderState.TextureState(texture, false, false);
/* 193 */     RenderType.State state = RenderType.State.func_228694_a_()
/* 194 */       .func_228726_a_(RenderState.TransparencyState.field_228515_g_)
/* 195 */       .func_228713_a_(RenderState.AlphaState.field_228517_i_)
/* 196 */       .func_228724_a_(textureState)
/* 197 */       .func_228714_a_(culling ? RenderState.CullState.field_228534_z_ : RenderState.CullState.field_228491_A_)
/* 198 */       .func_228715_a_(equalDepthTest ? RenderState.DepthTestState.field_228493_C_ : RenderState.DepthTestState.field_228494_D_)
/* 199 */       .func_228719_a_(RenderState.LightmapState.field_228528_t_)
/* 200 */       .func_228728_a_(true);
/* 201 */     return (RenderType)func_228633_a_("mineminenomi:ability_body", DefaultVertexFormats.field_227849_i_, 7, 256, true, true, state);
/*     */   }
/*     */   
/*     */   public static RenderType getAbilityHand(ResourceLocation texture) {
/* 206 */     RenderState.TextureState textureState = new RenderState.TextureState(texture, false, false);
/* 207 */     RenderType.State state = RenderType.State.func_228694_a_()
/* 208 */       .func_228726_a_(RenderState.TransparencyState.field_228515_g_)
/* 209 */       .func_228713_a_(RenderState.AlphaState.field_228517_i_)
/* 210 */       .func_228724_a_(textureState)
/* 211 */       .func_228714_a_(RenderState.CullState.field_228491_A_)
/* 212 */       .func_228719_a_(RenderState.LightmapState.field_228528_t_)
/* 213 */       .func_228728_a_(true);
/* 214 */     return (RenderType)func_228633_a_("mineminenomi:ability_hand", DefaultVertexFormats.field_227849_i_, 7, 256, true, true, state);
/*     */   }
/*     */   
/*     */   public static RenderType getWantedPoster(ResourceLocation texture) {
/* 219 */     RenderState.TextureState textureState = new RenderState.TextureState(texture, false, false);
/* 220 */     RenderType.State state = RenderType.State.func_228694_a_()
/* 221 */       .func_228726_a_(field_228515_g_)
/* 222 */       .func_228718_a_(field_239235_M_)
/* 223 */       .func_228713_a_(field_228517_i_)
/* 224 */       .func_228724_a_(textureState)
/* 225 */       .func_228714_a_(field_228491_A_)
/* 226 */       .func_228719_a_(field_228528_t_)
/* 227 */       .func_228728_a_(true);
/* 229 */     return (RenderType)func_228633_a_("mineminenomi:wanted_poster", DefaultVertexFormats.field_176600_a, 7, 256, true, true, state);
/*     */   }
/*     */   
/*     */   public static RenderType getWantedPosterExpiration(ResourceLocation texture) {
/* 234 */     RenderState.TextureState textureState = new RenderState.TextureState(texture, false, false);
/* 235 */     RenderType.State state = RenderType.State.func_228694_a_()
/* 236 */       .func_228726_a_(field_228515_g_)
/* 237 */       .func_228713_a_(field_228517_i_)
/* 238 */       .func_228724_a_(textureState)
/* 239 */       .func_228714_a_(RenderState.CullState.field_228534_z_)
/* 240 */       .func_228719_a_(field_228528_t_)
/* 241 */       .func_228728_a_(true);
/* 242 */     return (RenderType)func_228633_a_("mineminenomi:wanted_poster_expiration", DefaultVertexFormats.field_176600_a, 7, 256, true, true, state);
/*     */   }
/*     */   
/*     */   public static RenderType getEyesLayerRenderType(ResourceLocation texture) {
/* 247 */     RenderState.TextureState textureState = new RenderState.TextureState(texture, false, false);
/* 248 */     RenderType.State state = RenderType.State.func_228694_a_()
/* 249 */       .func_228726_a_(RenderState.TransparencyState.field_228515_g_)
/* 250 */       .func_228713_a_(RenderState.AlphaState.field_228517_i_)
/* 251 */       .func_228719_a_(RenderState.LightmapState.field_228528_t_)
/* 252 */       .func_228716_a_(RenderState.DiffuseLightingState.field_228532_x_)
/* 253 */       .func_228724_a_(textureState)
/* 254 */       .func_228728_a_(true);
/* 255 */     return (RenderType)func_228633_a_("mineminenomi:eyes_layer", DefaultVertexFormats.field_227849_i_, 7, 256, true, true, state);
/*     */   }
/*     */   
/* 258 */   public static final VertexFormat PARTICLE_POSITION_TEX_COLOR_LMAP = new VertexFormat(ImmutableList.builder()
/* 259 */       .add(DefaultVertexFormats.field_181713_m)
/* 260 */       .add(DefaultVertexFormats.field_181715_o)
/* 261 */       .add(DefaultVertexFormats.field_181714_n)
/* 262 */       .add(DefaultVertexFormats.field_227848_e_)
/* 263 */       .build());
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */