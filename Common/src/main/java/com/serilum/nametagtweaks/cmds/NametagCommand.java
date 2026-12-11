package com.serilum.nametagtweaks.cmds;

import com.mojang.brigadier.CommandDispatcher;
import com.serilum.collective.functions.MessageFunctions;
import com.serilum.nametagtweaks.config.ConfigHandler;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.StringArgument;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class NametagCommand {
	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("nametag")
			.executes((command) -> {
				MessageFunctions.sendTranslatableMessage(command.getSource(), "collective.nametagtweaks.message.usagenametagname", ChatFormatting.DARK_GREEN);
				return 1;
			})
			.then(Commands.argument("name", StringArgument.word())
			.executes((command) -> {
				CommandSourceStack source = command.getSource();
				Player player = source.getPlayer();
				if (player == null) {
					MessageFunctions.sendTranslatableMessage(source, "collective.shared.message.playeronly", ChatFormatting.RED);
					return 0;
				}
				
				ItemStack nametagstack;
				if (player.getItemInHand(InteractionHand.MAIN_HAND).getItem().equals(Items.NAME_TAG)) {
					nametagstack = player.getItemInHand(InteractionHand.MAIN_HAND);
				}
				else if (player.getItemInHand(InteractionHand.OFF_HAND).getItem().equals(Items.NAME_TAG)) {
					nametagstack = player.getItemInHand(InteractionHand.OFF_HAND);
				}
				else {
					MessageFunctions.sendTranslatableMessage(player, "collective.nametagtweaks.message.usagenametagname", ChatFormatting.RED);
					return 1;
				}
				
				String name = StringArgument.getString(command, "name");
				if (ConfigHandler.nameTagCommandReplaceUnderscoresWithSpaces) {
					name = name.replace("_", " ");
				}
				
				nametagstack.set(DataComponents.CUSTOM_NAME, Component.literal(name));
				nametagstack.set(DataComponents.REPAIR_COST, 0);
				MessageFunctions.sendTranslatableMessage(player, "collective.nametagtweaks.message.setnamevalue", ChatFormatting.DARK_GREEN, name);
				return 1;
			}))
		);
	}
}
