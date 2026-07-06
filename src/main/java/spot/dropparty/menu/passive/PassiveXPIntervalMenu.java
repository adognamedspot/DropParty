package spot.dropparty.menu.passive;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import spot.dropparty.menu.CustomMenu;
import spot.dropparty.utils.Utilities;

public class PassiveXPIntervalMenu implements CustomMenu {

	private final Inventory inventory;
	private final PXMainMenu parentMenu; // Reference to the menu that opened this

	public PassiveXPIntervalMenu(PXMainMenu parentMenu) {
		this.parentMenu = parentMenu;
		this.inventory = Bukkit.createInventory(this, 9, Component.text("Interval between Drops", NamedTextColor.GOLD));

		// Provide some options to choose from
		inventory.setItem(1, Utilities.createGuiItem(Material.CLOCK, Component.text("30 Seconds", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(2, Utilities.createGuiItem(Material.CLOCK, Component.text("1 Minute", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(3, Utilities.createGuiItem(Material.CLOCK, Component.text("5 Minutes", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(4, Utilities.createGuiItem(Material.CLOCK, Component.text("10 Minutes", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(5, Utilities.createGuiItem(Material.CLOCK, Component.text("30 Minutes", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(6, Utilities.createGuiItem(Material.CLOCK, Component.text("1 Hour", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(8, Utilities.createGuiItem(Material.REDSTONE_BLOCK, Component.text("Go Back", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false), Component.text("Return to PassiveXP Menu", NamedTextColor.GRAY)));
	}

	@Override
	public Inventory getInventory() {
		return inventory;
	}

	@Override
	public void refreshView() {
		
	}

	@Override
	public void onClick(InventoryClickEvent event) {
		Player player = (Player) event.getWhoClicked();
		ItemStack clicked = event.getCurrentItem();

		if (clicked == null || clicked.getType() == Material.AIR) return;

		int interval = 0;
		
		switch (event.getRawSlot()) {
		case 1:
			interval = 30;		// 30 Seconds
			break;
		case 2:
			interval = 60;		// 1 Minute
			break;
		case 3:
			interval = 300;		// 5 Minutes
			break;
		case 4:
			interval = 600;		// 10 Minutes
			break;
		case 5:
			interval = 1800;	// 30 Minutes
			break;
		case 6:
			interval = 3600;	// 1 Hour
			break;
			
		case 8:
			// Just go back without changing anything
			player.openInventory(parentMenu.getInventory());
			return;
		}
			// Update the parent menu's state
			parentMenu.setInterval(interval);

			// Re-open the updated parent menu
			player.openInventory(parentMenu.getInventory());
	}

}