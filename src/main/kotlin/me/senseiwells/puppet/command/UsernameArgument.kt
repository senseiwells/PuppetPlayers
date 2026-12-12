package me.senseiwells.puppet.command

import com.mojang.brigadier.arguments.ArgumentType
import com.mojang.brigadier.context.CommandContext
import net.minecraft.commands.arguments.PatternStringArgument
import net.minecraft.network.chat.Component
import java.util.Optional

object UsernameArgument {
    private val ARGUMENT = PatternStringArgument("[a-zA-Z0-9_]{1,16}".toPattern(), Optional.of(Component.literal("Invalid username")))

    @JvmStatic
    fun username(): ArgumentType<String> {
        return ARGUMENT.toBrigadier()
    }

    @JvmStatic
    fun getUsername(context: CommandContext<*>, string: String): String {
        return context.getArgument(string, String::class.java)
    }
}
