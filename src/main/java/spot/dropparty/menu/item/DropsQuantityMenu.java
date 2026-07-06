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

public class DropsQuantityMenu implements CustomMenu {

	private final Inventory inventory;
	private final DPMainMenu parentMenu; // Reference to the menu that opened this

	public DropsQuantityMenu(DPMainMenu parentMenu) {
		this.parentMenu = parentMenu;
		this.inventory = Bukkit.createInventory(this, 9, Component.text("Radius from Location", NamedTextColor.GOLD));

		// Provide some options to choose from
		inventory.setItem(1, Utilities.createGuiItem(Material.CLOCK, Component.text("1x", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false), 
				Component.text("Drop 1 set of Items at a time", NamedTextColor.GRAY)));
		inventory.setItem(2, Utilities.createGuiItem(Material.CLOCK, Component.text("2x", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false),
				Component.text("Drop 2 sets of Items at a time", NamedTextColor.GRAY)));
		inventory.setItem(3, Utilities.createGuiItem(Material.CLOCK, Component.text("5x", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false),
				Component.text("Drop 5 sets of Items at a time", NamedTextColor.GRAY)));
		inventory.setItem(4, Utilities.createGuiItem(Material.CLOCK, Component.text("10x", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false),
				Component.text("Drop 10 sets of Items at a time", NamedTextColor.GRAY)));
		inventory.setItem(5, Utilities.createGuiItem(Material.CLOCK, Component.text("25x", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false),
				Component.text("Drop 25 sets of Items at a time", NamedTextColor.GRAY)));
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

		int drops = 0;
		
		switch (event.getRawSlot()) {
		case 1:
			drops = 1;		// 1 set at a time
			break;
		case 2:
			drops = 2;		// 2 sets at a time
			break;
		case 3:
			drops = 5;		// 5 sets at a time
			break;
		case 4:
			drops = 10;		// 10 sets at a time
			break;
		case 5:
			drops = 25;		// 25 sets at a time
			break;
			
		case 8:
			// Just go back without changing anything
			player.openInventory(parentMenu.getInventory());
			return;
		}
			// Update the parent menu's state
			parentMenu.setQuantity(drops);

			// Re-open the updated parent menu
			player.openInventory(parentMenu.getInventory());
	}

}