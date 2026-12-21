package redstone.multimeter.mixin.common;

import java.util.function.Predicate;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.mojang.brigadier.tree.CommandNode;

import net.minecraft.commands.CommandBox;
import net.minecraft.server.permissions.PermissionSetSupplier;

import redstone.multimeter.command.RSMMPermissionCheck;

@Mixin(CommandBox.class)
public class CommandBoxMixin {

	@Inject(
		method = "canNodeRun",
		cancellable = true,
		at = @At(
			value = "NEW",
			target = "java/lang/UnsupportedOperationException"
		)
	)
	private static void rsmm$allowCustomPermissionCheck(CommandNode<? extends PermissionSetSupplier> node, PermissionSetSupplier s, CallbackInfoReturnable<Boolean> cir) {
		if (node.getRequirement() instanceof RSMMPermissionCheck<?> check) {
			cir.setReturnValue(((Predicate) check).test(s));
		}
	}

	@Inject(
		method = "convertNodePermissionCheck",
		cancellable = true,
		at = @At(
			value = "NEW",
			target = "java/lang/UnsupportedOperationException"
		)
	)
	private static void rsmm$allowCustomPermissionCheck(Predicate<? extends PermissionSetSupplier> check, CallbackInfoReturnable<Predicate<PermissionSetSupplier>> cir) {
		if (check instanceof RSMMPermissionCheck<?> owner) {
			cir.setReturnValue((Predicate) owner);
		}
	}
}
