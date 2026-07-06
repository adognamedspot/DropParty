package spot.dropparty;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import com.mojang.brigadier.Command;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.LifecycleEventManager;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import spot.dropparty.menu.MainMenu;

public class DropPartyCommand {

	public static void register() {
		LifecycleEventManager<Plugin> manager = DropParty.getInstance().getLifecycleManager();
		
		manager.registerEventHandler(LifecycleEvents.COMMANDS, event -> {
			final Commands commands = event.registrar();
			commands.register(
				// DropParty Main Command
				Commands.literal("dropparty")
//				.requires(source -> source.getSender().hasPermission("DropParty.use")) // This line controls visibility
				.executes(ctx -> {
					return openDropPartyMenu(ctx.getSource().getSender());
				})
				.build(),
				"DropParty Main Command"
			);
		});

	}

	private static int openDropPartyMenu(CommandSender sender) {
		if (sender instanceof Player) {
			MainMenu menu = new MainMenu();
			((Player)sender).openInventory(menu.getInventory());
		} else
			sender.sendMessage("This command cannot be run by Console");
		return Command.SINGLE_SUCCESS;
	}
}