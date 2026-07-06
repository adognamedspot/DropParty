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

public class PassiveXPAmountMenu implements CustomMenu {

	private final Inventory inventory;
	private final PXMainMenu parentMenu; // Reference to the menu that opened this

	public PassiveXPAmountMenu(PXMainMenu parentMenu) {
		this.parentMenu = parentMenu;
		this.inventory = Bukkit.createInventory(this, 9, Component.text("Amount of each Drop", NamedTextColor.GOLD));

		// Provide some options to choose from
		inventory.setItem(1, Utilities.createGuiItem(Material.EXPERIENCE_BOTTLE, Component.text("1 XP", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(2, Utilities.createGuiItem(Material.EXPERIENCE_BOTTLE, Component.text("5 XP", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(3, Utilities.createGuiItem(Material.EXPERIENCE_BOTTLE, Component.text("10 XP", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(4, Utilities.createGuiItem(Material.EXPERIENCE_BOTTLE, Component.text("20 XP", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(5, Utilities.createGuiItem(Material.EXPERIENCE_BOTTLE, Component.text("50 XP", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(6, Utilities.createGuiItem(Material.EXPERIENCE_BOTTLE, Component.text("100 XP", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false)));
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

		int amount = 0;
		
		switch (event.getRawSlot()) {
		case 1:
			amount = 1;		// 1 XP
			break;
		case 2:
			amount = 5;		// 5 XP
			break;
		case 3:
			amount = 10;	// 10 XP
			break;
		case 4:
			amount = 20;	// 20 XP
			break;
		case 5:
			amount = 50;	// 50 XP
			break;
		case 6:
			amount = 100;	// 100 XP
			break;
			
		case 8:
			// Just go back without changing anything
			player.openInventory(parentMenu.getInventory());
			return;
		}
			// Update the parent menu's state
			parentMenu.setAmount(amount);

			// Re-open the updated parent menu
			player.openInventory(parentMenu.getInventory());
	}

}