package xyz.nucleoid.leukocyte.command.argument;

import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.StringArgument;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.commands.suggestions.SuggestionProviders;
import xyz.nucleoid.leukocyte.rule.RuleResult;

public final class RuleResultArgument {
    public static RequiredArgumentBuilder<CommandSourceStack, String> argument(String name) {
        return Commands.argument(name, StringArgument.string())
                .suggests(SuggestionProviders.serverOnly((_, _, builder) -> {
                    return SuggestionContext.suggest(
                            RuleResult.keySet().stream(),
                            builder
                    );
                }));
    }

    public static RuleResult get(CommandContext<CommandSourceStack> context, String name) {
        var key = StringArgument.getString(context, name);
        return RuleResult.byKeyOrPass(key);
    }
}
