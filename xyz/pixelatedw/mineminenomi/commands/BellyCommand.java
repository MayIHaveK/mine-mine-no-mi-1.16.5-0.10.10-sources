/*    */ package xyz.pixelatedw.mineminenomi.commands;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.LongArgumentType;
/*    */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.Collection;
/*    */ import javax.annotation.Nullable;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.command.Commands;
/*    */ import net.minecraft.command.arguments.EntityArgument;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.ServerPlayerEntity;
/*    */ import net.minecraft.util.text.StringTextComponent;
/*    */ import net.minecraft.util.text.TextFormatting;
/*    */ import xyz.pixelatedw.mineminenomi.api.enums.StatChangeSource;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.EntityStatsCapability;
/*    */ import xyz.pixelatedw.mineminenomi.data.entity.entitystats.IEntityStats;
/*    */ import xyz.pixelatedw.mineminenomi.integrations.perms.WyPermissions;
/*    */ import xyz.pixelatedw.mineminenomi.packets.server.SSyncEntityStatsPacket;
/*    */ import xyz.pixelatedw.mineminenomi.wypi.WyNetwork;
/*    */ 
/*    */ public class BellyCommand {
/*    */   public static void register(CommandDispatcher<CommandSource> dispatcher, @Nullable LiteralArgumentBuilder<CommandSource> masterBuilder) {
/* 29 */     LiteralArgumentBuilder<CommandSource> builder = (LiteralArgumentBuilder<CommandSource>)Commands.func_197057_a("belly").requires(Requires.hasPermission(2, WyPermissions.BELLY_COMMAND));
/* 32 */     builder.then(((RequiredArgumentBuilder)Commands.func_197056_a("amount", (ArgumentType)LongArgumentType.longArg(-999999999L, 999999999L))
/* 33 */         .executes(context -> alterBelly(context, LongArgumentType.getLong(context, "amount"), getDefaultCollection(context))))
/* 34 */         .then(((RequiredArgumentBuilder)Commands.func_197056_a("targets", (ArgumentType)EntityArgument.func_197094_d())
/* 35 */           .requires(source -> true))
/* 36 */           .executes(context -> alterBelly(context, LongArgumentType.getLong(context, "amount"), EntityArgument.func_197090_e(context, "targets")))));
/* 38 */     if (masterBuilder != null) {
/* 39 */       masterBuilder.then((ArgumentBuilder)builder);
/*    */     } else {
/* 41 */       dispatcher.register(builder);
/*    */     } 
/*    */   }
/*    */   
/*    */   private static Collection<ServerPlayerEntity> getDefaultCollection(CommandContext<CommandSource> context) throws CommandSyntaxException {
/* 46 */     return Lists.newArrayList(new ServerPlayerEntity[] { ((CommandSource)context.getSource()).func_197035_h() });
/*    */   }
/*    */   
/*    */   private static int alterBelly(CommandContext<CommandSource> context, long amount, Collection<ServerPlayerEntity> targets) throws CommandSyntaxException {
/* 51 */     for (ServerPlayerEntity player : targets) {
/* 53 */       IEntityStats entityStatsProps = EntityStatsCapability.get((LivingEntity)player);
/* 55 */       if (entityStatsProps.alterBelly(amount, StatChangeSource.COMMAND)) {
/* 57 */         WyNetwork.sendTo(new SSyncEntityStatsPacket(player.func_145782_y(), entityStatsProps), (PlayerEntity)player);
/* 58 */         ((CommandSource)context.getSource()).func_197030_a(new StringTextComponent(TextFormatting.GREEN + "" + ((amount > 0L) ? "+" : "") + amount + " belly for " + player.func_145748_c_().getString()), true);
/*    */       } 
/*    */     } 
/* 62 */     return 1;
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */