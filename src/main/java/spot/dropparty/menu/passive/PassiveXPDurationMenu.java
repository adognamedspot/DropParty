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
import spot.dropparty.DropParty;
import spot.dropparty.menu.CustomMenu;
import spot.dropparty.utils.Messages;
import spot.dropparty.utils.Utilities;

public class PassiveXPDurationMenu implements CustomMenu {

	private final Inventory inventory;
	private final PXMainMenu parentMenu; // Reference to the menu that opened this

	public PassiveXPDurationMenu(PXMainMenu parentMenu) {
		this.parentMenu = parentMenu;
		this.inventory = Bukkit.createInventory(this, 9, Component.text("Duration of Event", NamedTextColor.GOLD));

		// Provide some options to choose from
		inventory.setItem(1, Utilities.createGuiItem(Material.CLOCK, Component.text(Utilities.formatSeconds(DropParty.getDropPartyRunnable().passiveXP().duration()), NamedTextColor.AQUA).decoration(TextDecoration.ITALIC, false),
				Component.text("Custom Amount", NamedTextColor.GRAY)));
		inventory.setItem(2, Utilities.createGuiItem(Material.CLOCK, Component.text("30 Minutes", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(3, Utilities.createGuiItem(Material.CLOCK, Component.text("1 Hour", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(4, Utilities.createGuiItem(Material.CLOCK, Component.text("5 Hours", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(5, Utilities.createGuiItem(Material.CLOCK, Component.text("12 Hours", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(6, Utilities.createGuiItem(Material.CLOCK, Component.text("24 Hours", NamedTextColor.YELLOW).decoration(TextDecoration.ITALIC, false)));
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

		int duration = 0;
		
		switch (event.getRawSlot()) {
		case 1:
			DropParty.getChatListener().requestInput(
					player,
					Component.text("Please type the number of minutes you would like this event to last.", NamedTextColor.GREEN),
					(input) -> {
						if (Utilities.isInteger(input))
							parentMenu.setDuration(Integer.parseInt(input) * 60);
						else
							player.sendMessage(Messages.InvalidInteger(input));
						player.openInventory(parentMenu.getInventory());
					}
			);
			player.closeInventory();
			return;
		case 2:
			duration = 1800;	// 30 Minutes
			break;
		case 3:
			duration = 3600;	// 1 Hour
			break;
		case 4:
			duration = 18000;	// 5 Hours
			break;
		case 5:
			duration = 43200;	// 12 Hours
			break;
		case 6:
			duration = 86400;	// 24 Hours
			break;
			
		case 8:
			// Just go back without changing anything
			player.openInventory(parentMenu.getInventory());
			return;
		}
			// Update the parent menu's state
			parentMenu.setDuration(duration);

			// Re-open the updated parent menu
			player.openInventory(parentMenu.getInventory());
	}

}