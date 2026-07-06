package spot.dropparty.menu;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.InventoryHolder;

public interface CustomMenu extends InventoryHolder {
	/**
	 * Handles the click event for this specific menu.
	 * @param event The click event triggered by the player.
	 */
	void onClick(InventoryClickEvent event);
	void refreshView();
	
}