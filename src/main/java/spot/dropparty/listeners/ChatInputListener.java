package spot.dropparty.listeners;

import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;

public class ChatInputListener implements Listener {

	private final Plugin plugin;
	// Maps a player's UUID to the action we want to run when they type
	private final Map<UUID, Consumer<String>> pendingInputs = new HashMap<>();

	public ChatInputListener(Plugin plugin) {
		this.plugin = plugin;
	}

	/**
	 * Call this method to start listening for a player's input.
	 */
	public void requestInput(Player player, Component promptText, Consumer<String> onInput) {
		pendingInputs.put(player.getUniqueId(), onInput);
		player.sendMessage(promptText);
		player.sendMessage(Component.text("Type 'cancel' to abort.", NamedTextColor.GRAY));
	}

	@EventHandler(priority = EventPriority.LOWEST)
	public void onPlayerChat(AsyncChatEvent event) {
		Player player = event.getPlayer();
		UUID uuid = player.getUniqueId();

		// Check if we are waiting for this player's input
		if (pendingInputs.containsKey(uuid)) {
			// Cancel the event so the message doesn't broadcast to the server
			event.setCancelled(true);

			// Convert Paper's Adventure Component message to a plain String
			String input = PlainTextComponentSerializer.plainText().serialize(event.message());

			// Handle cancellation
			if (input.equalsIgnoreCase("cancel")) {
				pendingInputs.remove(uuid);
				player.sendMessage(Component.text("Input cancelled.", NamedTextColor.RED));
				return;
			}

			// Remove them from the map and get the callback
			Consumer<String> callback = pendingInputs.remove(uuid);

			// CRITICAL: Chat events are Async. If your callback modifies the world, 
			// inventories, or entities, you MUST run it on the main server thread.
			Bukkit.getScheduler().runTask(plugin, () -> {
				callback.accept(input);
			});
		}
	}
}