package me.senseiwells.puppet.action.impl

import com.mojang.brigadier.Command
import com.mojang.brigadier.builder.LiteralArgumentBuilder
import com.mojang.brigadier.context.CommandContext
import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import me.senseiwells.puppet.action.PlayerAction
import me.senseiwells.puppet.action.PlayerActionProvider
import net.casual.arcade.commands.utils.argument
import net.casual.arcade.commands.utils.suggests
import net.minecraft.commands.CommandSourceStack
import net.minecraft.commands.arguments.IntegerArgument
import net.minecraft.resources.Identifier
import net.minecraft.server.level.ServerPlayer

class SwapSlotAction(private val slot: Int): PlayerAction {
    override fun run(player: ServerPlayer): PlayerAction.Result {
        player.inventory.selectedSlot = this.slot
        return PlayerAction.Result.Complete
    }

    override fun provider(): PlayerActionProvider {
        return SwapSlotAction
    }

    companion object: PlayerActionProvider {
        override val id: Identifier = Identifier.withDefaultNamespace("swap_slot")

        override val codec: MapCodec<out SwapSlotAction> = RecordCodecBuilder.mapCodec { instance ->
            instance.group(
                Codec.intRange(0, 8).fieldOf("slot").forGetter(SwapSlotAction::slot)
            ).apply(instance, ::SwapSlotAction)
        }

        override fun addCommandArguments(
            builder: LiteralArgumentBuilder<CommandSourceStack>,
            command: Command<CommandSourceStack>
        ) {
            builder.argument("slot", IntegerArgument.integer(0, 8)) {
                suggests((0..8).map(Int::toString))
                executes(command)
            }
        }

        override fun createCommandAction(context: CommandContext<CommandSourceStack>): PlayerAction {
            return SwapSlotAction(IntegerArgument.getInteger(context, "slot"))
        }
    }
}