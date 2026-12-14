package xyz.nucleoid.leukocyte.command.argument;

import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.StringArgument;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.commands.suggestions.SuggestionProviders;
import xyz.nucleoid.leukocyte.roles.RoleAccessor;

public final class RoleArgument {
    public static RequiredArgumentBuilder<CommandSourceStack, String> argument(String name) {
        return Commands.argument(name, StringArgument.string())
                .suggests(SuggestionProviders.serverOnly((_, _, builder) -> {
                    return SuggestionContext.suggest(
                            RoleAccessor.INSTANCE.getAllRoles(),
                            builder
                    );
                }));
    }

    public static String get(CommandContext<CommandSourceStack> context, String name) {
        return StringArgument.getString(context, name);
    }
}
