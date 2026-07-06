package spot.dropparty.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.InventoryHolder;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import spot.dropparty.DropParty;
import spot.dropparty.menu.CustomMenu;

public class MenuListener implements Listener {

	@EventHandler
	public void onMenuClick(InventoryClickEvent event) {
		// Check if the clicked inventory has our custom holder
		if (event.getInventory().getHolder() instanceof CustomMenu) {
			// Cancel the event so players can't take items out of the menu
			event.setCancelled(true);

			// If they clicked outside the GUI, do nothing
			if (event.getClickedInventory() == null) return;

			// Cast the holder and call our custom click method
			CustomMenu menu = (CustomMenu) event.getInventory().getHolder();
			menu.onClick(event);
		}
	}

	// Optional: Cancel drag events so players can't mess up the GUI
	@EventHandler
	public void onMenuDrag(InventoryDragEvent event) {
		if (event.getInventory().getHolder() instanceof CustomMenu) {
			event.setCancelled(true);
		}
	}
	
	@EventHandler
	public void onOpen(InventoryOpenEvent event) {
		InventoryHolder holder = event.getInventory().getHolder();
		if (holder instanceof CustomMenu) {
			DropParty.getDropPartyRunnable().addMenuRefresh((Player)event.getPlayer(), (CustomMenu) holder);
		}
	}
	
	@EventHandler
	public void onClose(InventoryCloseEvent event) {
		InventoryHolder holder = event.getInventory().getHolder();
		if (holder instanceof CustomMenu) {
			DropParty.getDropPartyRunnable().delMenuRefresh((Player)event.getPlayer());
		}
	}
}