/*     */ package xyz.pixelatedw.mineminenomi.init;
/*     */ 
/*     */ import java.lang.invoke.SerializedLambda;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraftforge.eventbus.api.IEventBus;
/*     */ import net.minecraftforge.fml.common.Mod;
/*     */ import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
/*     */ import net.minecraftforge.registries.DeferredRegister;
/*     */ import xyz.pixelatedw.mineminenomi.api.ModRegistries;
/*     */ import xyz.pixelatedw.mineminenomi.api.crew.Crew;
/*     */ import xyz.pixelatedw.mineminenomi.api.crew.JollyRoger;
/*     */ import xyz.pixelatedw.mineminenomi.api.crew.JollyRogerElement;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyHelper;
/*     */ import xyz.pixelatedw.mineminenomi.wypi.WyPatreon;
/*     */ 
/*     */ @Mod.EventBusSubscriber(modid = "mineminenomi", bus = Mod.EventBusSubscriber.Bus.MOD)
/*     */ public class ModJollyRogers {
/*  19 */   public static final DeferredRegister<JollyRogerElement> JOLLY_ROGER_ELEMENTS = DeferredRegister.create(ModRegistries.JOLLY_ROGER_ELEMENTS, "mineminenomi");
/*     */   
/*     */   public static JollyRogerElement registerElement(JollyRogerElement element) {
/*  23 */     String resourceName = WyHelper.getResourceName(element.getTexture().toString().replace("mineminenomi", ""));
/*  25 */     JOLLY_ROGER_ELEMENTS.register(resourceName, () -> element);
/*  27 */     return element;
/*     */   }
/*     */   
/*  30 */   public static final JollyRogerElement NULL = null;
/*     */   
/*  33 */   public static final JollyRogerElement BASE_0 = new JollyRogerElement(JollyRogerElement.LayerType.BASE, "base_0");
/*     */   
/*  34 */   public static final JollyRogerElement BASE_1 = new JollyRogerElement(JollyRogerElement.LayerType.BASE, "base_1").setCanBeColored();
/*     */   
/*  35 */   public static final JollyRogerElement BASE_2 = new JollyRogerElement(JollyRogerElement.LayerType.BASE, "base_2").setCanBeColored();
/*     */   
/*  36 */   public static final JollyRogerElement BASE_3 = new JollyRogerElement(JollyRogerElement.LayerType.BASE, "base_3");
/*     */   
/*  39 */   public static final JollyRogerElement DETAIL_0 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_0").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  40 */   public static final JollyRogerElement DETAIL_1 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_1").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  41 */   public static final JollyRogerElement DETAIL_2 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_2").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  42 */   public static final JollyRogerElement DETAIL_3 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_3").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1 })).setCanBeColored();
/*     */   
/*  43 */   public static final JollyRogerElement DETAIL_4 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_4").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1 })).setCanBeColored();
/*     */   
/*  44 */   public static final JollyRogerElement DETAIL_5 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_5").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1, BASE_3 }));
/*     */   
/*  45 */   public static final JollyRogerElement DETAIL_6 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_6").addUseCheck((player, crew) -> WyPatreon.isSupernova(player)).addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1, BASE_3 }));
/*     */   
/*  46 */   public static final JollyRogerElement DETAIL_7 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_7").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1, BASE_3 })).setCanBeColored();
/*     */   
/*  47 */   public static final JollyRogerElement DETAIL_8 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_8").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  48 */   public static final JollyRogerElement DETAIL_9 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_9").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  49 */   public static final JollyRogerElement DETAIL_10 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_10").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  50 */   public static final JollyRogerElement DETAIL_11 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_11").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 }));
/*     */   
/*  51 */   public static final JollyRogerElement DETAIL_12 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_12").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1, BASE_3 })).setCanBeColored();
/*     */   
/*  52 */   public static final JollyRogerElement DETAIL_13 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_13").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1 })).setCanBeColored();
/*     */   
/*  53 */   public static final JollyRogerElement DETAIL_14 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_14").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1 })).setCanBeColored();
/*     */   
/*  54 */   public static final JollyRogerElement DETAIL_15 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_15").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1 })).setCanBeColored();
/*     */   
/*  55 */   public static final JollyRogerElement DETAIL_16 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_16").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1 })).setCanBeColored();
/*     */   
/*  56 */   public static final JollyRogerElement DETAIL_17 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_17").addUseCheck((player, crew) -> WyPatreon.isSupernova(player)).addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1, BASE_3 }));
/*     */   
/*  57 */   public static final JollyRogerElement DETAIL_18 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_18").addUseCheck((player, crew) -> WyPatreon.isSupernova(player)).setCanBeColored();
/*     */   
/*  58 */   public static final JollyRogerElement DETAIL_19 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_19").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  59 */   public static final JollyRogerElement DETAIL_20 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_20").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  60 */   public static final JollyRogerElement DETAIL_21 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_21").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  61 */   public static final JollyRogerElement DETAIL_22 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_22").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  62 */   public static final JollyRogerElement DETAIL_23 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_23").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 })).setCanBeColored();
/*     */   
/*  63 */   public static final JollyRogerElement DETAIL_24 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_24").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 }));
/*     */   
/*  64 */   public static final JollyRogerElement DETAIL_25 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_25").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_1 })).setCanBeColored();
/*     */   
/*  65 */   public static final JollyRogerElement DETAIL_26 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_26").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_1, BASE_3 })).setCanBeColored();
/*     */   
/*  66 */   public static final JollyRogerElement DETAIL_27 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_27").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_1 })).setCanBeColored();
/*     */   
/*  67 */   public static final JollyRogerElement DETAIL_28 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_28").addUseCheck((player, crew) -> WyPatreon.isSupernova(player)).addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 }));
/*     */   
/*  68 */   public static final JollyRogerElement DETAIL_29 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_29").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 }));
/*     */   
/*  69 */   public static final JollyRogerElement DETAIL_30 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_30").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 }));
/*     */   
/*  70 */   public static final JollyRogerElement DETAIL_31 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_31").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 }));
/*     */   
/*  71 */   public static final JollyRogerElement DETAIL_32 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_32").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  72 */   public static final JollyRogerElement DETAIL_33 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_33").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  73 */   public static final JollyRogerElement DETAIL_34 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_34").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 }));
/*     */   
/*  74 */   public static final JollyRogerElement DETAIL_35 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_35").addUseCheck((player, crew) -> WyPatreon.isSupernova(player)).addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 }));
/*     */   
/*  75 */   public static final JollyRogerElement DETAIL_36 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_36").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 })).setCanBeColored();
/*     */   
/*  76 */   public static final JollyRogerElement DETAIL_37 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_37").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 })).setCanBeColored();
/*     */   
/*  77 */   public static final JollyRogerElement DETAIL_38 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_38").setCanBeColored();
/*     */   
/*  78 */   public static final JollyRogerElement DETAIL_39 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_39").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 })).setCanBeColored();
/*     */   
/*  79 */   public static final JollyRogerElement DETAIL_40 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_40").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 })).setCanBeColored();
/*     */   
/*  80 */   public static final JollyRogerElement DETAIL_41 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_41").addUseCheck((player, crew) -> WyPatreon.isSupernova(player)).addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  81 */   public static final JollyRogerElement DETAIL_42 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_42").addUseCheck((player, crew) -> WyPatreon.isSupernova(player)).addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1, BASE_3 }));
/*     */   
/*  82 */   public static final JollyRogerElement DETAIL_43 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_43").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  83 */   public static final JollyRogerElement DETAIL_44 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_44").addUseCheck((player, crew) -> WyPatreon.isSupernova(player)).addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 }));
/*     */   
/*  84 */   public static final JollyRogerElement DETAIL_45 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_45").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1, BASE_3 })).setCanBeColored();
/*     */   
/*  85 */   public static final JollyRogerElement DETAIL_46 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_46").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1, BASE_3 }));
/*     */   
/*  86 */   public static final JollyRogerElement DETAIL_47 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_47").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 })).setCanBeColored();
/*     */   
/*  87 */   public static final JollyRogerElement DETAIL_48 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_48").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 }));
/*     */   
/*  88 */   public static final JollyRogerElement DETAIL_49 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_49").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  89 */   public static final JollyRogerElement DETAIL_50 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_50").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 }));
/*     */   
/*  90 */   public static final JollyRogerElement DETAIL_51 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_51").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 })).setCanBeColored();
/*     */   
/*  91 */   public static final JollyRogerElement DETAIL_52 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_52").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/*  92 */   public static final JollyRogerElement DETAIL_53 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_53").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1 })).setCanBeColored();
/*     */   
/*  93 */   public static final JollyRogerElement DETAIL_54 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_54").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 }));
/*     */   
/*  94 */   public static final JollyRogerElement DETAIL_55 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_55").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1, BASE_3 })).setCanBeColored();
/*     */   
/*  95 */   public static final JollyRogerElement DETAIL_56 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_56").setCanBeColored();
/*     */   
/*  96 */   public static final JollyRogerElement DETAIL_57 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_57").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 }));
/*     */   
/*  97 */   public static final JollyRogerElement DETAIL_58 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_58").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 })).setCanBeColored();
/*     */   
/*  98 */   public static final JollyRogerElement DETAIL_59 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_59").addUseCheck((player, crew) -> WyPatreon.isSupernova(player)).addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 }));
/*     */   
/*  99 */   public static final JollyRogerElement DETAIL_60 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_60").addUseCheck((player, crew) -> WyPatreon.isSupernova(player)).addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 }));
/*     */   
/* 100 */   public static final JollyRogerElement DETAIL_61 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_61").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 }));
/*     */   
/* 101 */   public static final JollyRogerElement DETAIL_62 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_62").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 }));
/*     */   
/* 102 */   public static final JollyRogerElement DETAIL_63 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_63").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 })).setCanBeColored();
/*     */   
/* 103 */   public static final JollyRogerElement DETAIL_64 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_64");
/*     */   
/* 104 */   public static final JollyRogerElement DETAIL_65 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_65");
/*     */   
/* 105 */   public static final JollyRogerElement DETAIL_66 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_66").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 }));
/*     */   
/* 106 */   public static final JollyRogerElement DETAIL_67 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_67").addUseCheck((player, crew) -> WyPatreon.isSupernova(player)).addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 })).setCanBeColored();
/*     */   
/* 107 */   public static final JollyRogerElement DETAIL_68 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_68").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 }));
/*     */   
/* 108 */   public static final JollyRogerElement DETAIL_69 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_69").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 }));
/*     */   
/* 109 */   public static final JollyRogerElement DETAIL_70 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_70").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 })).setCanBeColored();
/*     */   
/* 110 */   public static final JollyRogerElement DETAIL_71 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_71").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 }));
/*     */   
/* 111 */   public static final JollyRogerElement DETAIL_72 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_72").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 }));
/*     */   
/* 112 */   public static final JollyRogerElement DETAIL_73 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_73").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1, BASE_3 }));
/*     */   
/* 113 */   public static final JollyRogerElement DETAIL_74 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_74").addUseCheck((player, crew) -> WyPatreon.isSupernova(player)).addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 }));
/*     */   
/* 114 */   public static final JollyRogerElement DETAIL_75 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_75").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 }));
/*     */   
/* 115 */   public static final JollyRogerElement DETAIL_76 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_76").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_3 })).setCanBeColored();
/*     */   
/* 116 */   public static final JollyRogerElement DETAIL_77 = new JollyRogerElement(JollyRogerElement.LayerType.DETAIL, "detail_77").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0, BASE_1, BASE_3 })).setCanBeColored();
/*     */   
/* 119 */   public static final JollyRogerElement BACKGROUND_0 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_0");
/*     */   
/* 120 */   public static final JollyRogerElement BACKGROUND_1 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_1");
/*     */   
/* 121 */   public static final JollyRogerElement BACKGROUND_2 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_2");
/*     */   
/* 122 */   public static final JollyRogerElement BACKGROUND_3 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_3");
/*     */   
/* 123 */   public static final JollyRogerElement BACKGROUND_4 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_4").setCanBeColored();
/*     */   
/* 124 */   public static final JollyRogerElement BACKGROUND_5 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_5").setCanBeColored();
/*     */   
/* 125 */   public static final JollyRogerElement BACKGROUND_6 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_6").setCanBeColored();
/*     */   
/* 126 */   public static final JollyRogerElement BACKGROUND_7 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_7").setCanBeColored();
/*     */   
/* 127 */   public static final JollyRogerElement BACKGROUND_8 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_8").setCanBeColored();
/*     */   
/* 128 */   public static final JollyRogerElement BACKGROUND_9 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_9");
/*     */   
/* 129 */   public static final JollyRogerElement BACKGROUND_10 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_10");
/*     */   
/* 130 */   public static final JollyRogerElement BACKGROUND_11 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_11").setCanBeColored();
/*     */   
/* 131 */   public static final JollyRogerElement BACKGROUND_12 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_12");
/*     */   
/* 132 */   public static final JollyRogerElement BACKGROUND_13 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_13").setCanBeColored();
/*     */   
/* 133 */   public static final JollyRogerElement BACKGROUND_14 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_14").addUseCheck((player, crew) -> onlyWith(player, crew, new JollyRogerElement[] { BASE_0 }));
/*     */   
/* 134 */   public static final JollyRogerElement BACKGROUND_15 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_15").setCanBeColored();
/*     */   
/* 135 */   public static final JollyRogerElement BACKGROUND_16 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_16").setCanBeColored();
/*     */   
/* 136 */   public static final JollyRogerElement BACKGROUND_17 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_17");
/*     */   
/* 137 */   public static final JollyRogerElement BACKGROUND_18 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_18").setCanBeColored();
/*     */   
/* 138 */   public static final JollyRogerElement BACKGROUND_19 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_19").setCanBeColored();
/*     */   
/* 139 */   public static final JollyRogerElement BACKGROUND_20 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_20").setCanBeColored();
/*     */   
/* 140 */   public static final JollyRogerElement BACKGROUND_21 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_21").setCanBeColored();
/*     */   
/* 141 */   public static final JollyRogerElement BACKGROUND_22 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_22").setCanBeColored();
/*     */   
/* 142 */   public static final JollyRogerElement BACKGROUND_23 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_23").setCanBeColored();
/*     */   
/* 143 */   public static final JollyRogerElement BACKGROUND_24 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_24");
/*     */   
/* 144 */   public static final JollyRogerElement BACKGROUND_25 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_25");
/*     */   
/* 145 */   public static final JollyRogerElement BACKGROUND_26 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_26").addUseCheck((player, crew) -> WyPatreon.isSupernova(player)).setCanBeColored();
/*     */   
/* 146 */   public static final JollyRogerElement BACKGROUND_27 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_27").setCanBeColored();
/*     */   
/* 147 */   public static final JollyRogerElement BACKGROUND_28 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_28").setCanBeColored();
/*     */   
/* 148 */   public static final JollyRogerElement BACKGROUND_29 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_29").addUseCheck((player, crew) -> WyPatreon.isSupernova(player)).setCanBeColored();
/*     */   
/* 149 */   public static final JollyRogerElement BACKGROUND_30 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_30").setCanBeColored();
/*     */   
/* 150 */   public static final JollyRogerElement BACKGROUND_31 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_31").setCanBeColored();
/*     */   
/* 151 */   public static final JollyRogerElement BACKGROUND_32 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_32").setCanBeColored();
/*     */   
/* 152 */   public static final JollyRogerElement BACKGROUND_33 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_33");
/*     */   
/* 153 */   public static final JollyRogerElement BACKGROUND_34 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_34").setCanBeColored();
/*     */   
/* 154 */   public static final JollyRogerElement BACKGROUND_35 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_35").setCanBeColored();
/*     */   
/* 155 */   public static final JollyRogerElement BACKGROUND_36 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_36").setCanBeColored();
/*     */   
/* 156 */   public static final JollyRogerElement BACKGROUND_37 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_37").setCanBeColored();
/*     */   
/* 157 */   public static final JollyRogerElement BACKGROUND_38 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_38").setCanBeColored();
/*     */   
/* 158 */   public static final JollyRogerElement BACKGROUND_39 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_39");
/*     */   
/* 159 */   public static final JollyRogerElement BACKGROUND_40 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_40").setCanBeColored();
/*     */   
/* 160 */   public static final JollyRogerElement BACKGROUND_41 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_41").setCanBeColored();
/*     */   
/* 161 */   public static final JollyRogerElement BACKGROUND_42 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_42").setCanBeColored();
/*     */   
/* 162 */   public static final JollyRogerElement BACKGROUND_43 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_43").addUseCheck((player, crew) -> WyPatreon.isSupernova(player));
/*     */   
/* 163 */   public static final JollyRogerElement BACKGROUND_44 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_44").setCanBeColored();
/*     */   
/* 164 */   public static final JollyRogerElement BACKGROUND_45 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_45").setCanBeColored();
/*     */   
/* 165 */   public static final JollyRogerElement BACKGROUND_46 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_46").setCanBeColored();
/*     */   
/* 166 */   public static final JollyRogerElement BACKGROUND_47 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_47");
/*     */   
/* 167 */   public static final JollyRogerElement BACKGROUND_48 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_48");
/*     */   
/* 168 */   public static final JollyRogerElement BACKGROUND_49 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_49");
/*     */   
/* 169 */   public static final JollyRogerElement BACKGROUND_50 = new JollyRogerElement(JollyRogerElement.LayerType.BACKGROUND, "bg_50").setCanBeColored();
/*     */   
/*     */   public static boolean onlyWith(PlayerEntity player, Crew crew, JollyRogerElement... elements) {
/* 172 */     JollyRoger jollyRoger = crew.getJollyRoger();
/* 174 */     for (JollyRogerElement element : elements) {
/* 175 */       if (jollyRoger.getBase() == null && element == null)
/* 176 */         return true; 
/* 179 */       if (jollyRoger.getBase() != null && jollyRoger.getBase().equals(element))
/* 180 */         return true; 
/*     */     } 
/* 184 */     return false;
/*     */   }
/*     */   
/*     */   public static void register(IEventBus eventBus) {
/* 188 */     JOLLY_ROGER_ELEMENTS.register(eventBus);
/*     */   }
/*     */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */