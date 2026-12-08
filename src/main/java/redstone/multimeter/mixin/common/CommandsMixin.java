package redstone.multimeter.mixin.common;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.mojang.brigadier.CommandDispatcher;

import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.Commands.CommandSelection;

import redstone.multimeter.command.MeterGroupCommand;

@Mixin(Commands.class)
public class CommandsMixin {

	@Inject(
		method="registerVanillaCommands",
		at = @At(
			value = "TAIL"
		)
	)
	private static void rsmm$registerCommands(CommandDispatcher<CommandSourceStack> dispatcher, CommandSelection selection, CommandBuildContext context, CallbackInfo ci) {
		MeterGroupCommand.register(dispatcher, context);
	}
}
