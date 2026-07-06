package spot.dropparty.menu.item;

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

public class RadiusMenu implements CustomMenu {

	private final Inventory inventory;
	private final DPMainMenu parentMenu; // Reference to the menu that opened this

	public RadiusMenu(DPMainMenu parentMenu) {
		this.parentMenu = parentMenu;
		this.inventory = Bukkit.createInventory(this, 9, Component.text("Radius from Location", NamedTextColor.GOLD));

		// Provide some options to choose from
		inventory.setItem(2, Utilities.createGuiItem(Material.CLOCK, Component.text("5 Blocks", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(3, Utilities.createGuiItem(Material.CLOCK, Component.text("15 Blocks", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(4, Utilities.createGuiItem(Material.CLOCK, Component.text("30 Blocks", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(5, Utilities.createGuiItem(Material.CLOCK, Component.text("100 Blocks", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(8, Utilities.createGuiItem(Material.REDSTONE_BLOCK, Component.text("Go Back", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false), Component.text("Return to previous Menu", NamedTextColor.GRAY)));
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

		int radius = 0;
		
		switch (event.getRawSlot()) {
		case 2:
			radius = 5;		// 5 Blocks
			break;
		case 3:
			radius = 15;	// 15 Blocks
			break;
		case 4:
			radius = 30;	// 30 Blocks
			break;
		case 5:
			radius = 100;	// 100 Blocks
			break;
			
		case 8:
			// Just go back without changing anything
			player.openInventory(parentMenu.getInventory());
			return;
		}
			// Update the parent menu's state
			parentMenu.setRadius(radius);

			// Re-open the updated parent menu
			player.openInventory(parentMenu.getInventory());
	}

}