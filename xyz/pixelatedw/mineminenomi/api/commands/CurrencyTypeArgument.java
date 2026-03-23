/*    */ package xyz.pixelatedw.mineminenomi.api.commands;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.Collection;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.command.ISuggestionProvider;
/*    */ import xyz.pixelatedw.mineminenomi.api.enums.Currency;
/*    */ 
/*    */ public class CurrencyTypeArgument<T extends Enum<T>> implements ArgumentType<T> {
/*    */   private final Class<T> enumClass;
/*    */   
/*    */   public static CurrencyTypeArgument<Currency> currencyType() {
/* 22 */     return new CurrencyTypeArgument<>(Currency.class);
/*    */   }
/*    */   
/*    */   public CurrencyTypeArgument(Class<T> enumClass) {
/* 26 */     this.enumClass = enumClass;
/*    */   }
/*    */   
/*    */   public T parse(StringReader reader) throws CommandSyntaxException {
/* 31 */     return Enum.valueOf(this.enumClass, reader.readUnquotedString());
/*    */   }
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 36 */     return ISuggestionProvider.func_197013_a(Stream.of(this.enumClass.getEnumConstants()).map(Object::toString), builder);
/*    */   }
/*    */   
/*    */   public Collection<String> getExamples() {
/* 41 */     return (Collection<String>)Stream.of(this.enumClass.getEnumConstants()).map(Object::toString).collect(Collectors.toList());
/*    */   }
/*    */ }


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */