package redstone.multimeter.command;

import java.util.function.Predicate;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.permissions.PermissionSetSupplier;

public record RSMMPermissionCheck<S extends PermissionSetSupplier>(Predicate<CommandSourceStack> predicate) implements Predicate<S> {

	@Override
	public boolean test(S s) {
		// as far as I can tell the only non-CommandSourceStack passed in here is
		// SuggestionBox.noPermissionSource = () -> PermissionSet.NO_PERMISSIONS
		// and is only used when serializing commands to mark a node as restricted
		return !(s instanceof CommandSourceStack source) || this.predicate.test(source);
	}
}
