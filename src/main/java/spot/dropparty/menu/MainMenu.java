package spot.dropparty.menu;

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
import spot.dropparty.containers.EventStatus;
import spot.dropparty.menu.item.DPMainMenu;
import spot.dropparty.menu.passive.PXMainMenu;
import spot.dropparty.utils.Utilities;

public class MainMenu implements CustomMenu {

	private final Inventory inventory;

	public MainMenu() {
		this.inventory = Bukkit.createInventory(this, 27, Component.text("Main Menu", NamedTextColor.DARK_AQUA));
		updateMenu(); // Call this to draw the items
	}

	/**
	 * Refreshes the items in the menu based on the current state.
	 */
	public void updateMenu() {
		inventory.clear(); // Clear old items

		// Slot 11 (Middle): Start Passive XP
		if (DropParty.getDropPartyRunnable().passiveXP().status().equals(EventStatus.RUNNING)) {
			inventory.setItem(11, Utilities.createGuiItem(Material.EXPERIENCE_BOTTLE, Component.text("Passive XP", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
					Component.text("Event already Running", NamedTextColor.RED)));
		} else {
			inventory.setItem(11, Utilities.createGuiItem(Material.EXPERIENCE_BOTTLE, Component.text("Passive XP", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
					Component.text("Start a new Passive XP Event", NamedTextColor.YELLOW)));
		}
		// Slot 13 (Middle): Start a new Event
		if (DropParty.getDropPartyRunnable().dropParty().status().equals(EventStatus.RUNNING)) {
			inventory.setItem(13, Utilities.createGuiItem(Material.LECTERN, Component.text("Drop Party", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
					Component.text("Event already Running", NamedTextColor.RED)));
		} else {
			inventory.setItem(13, Utilities.createGuiItem(Material.LECTERN, Component.text("Drop Party", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
					Component.text("Start a new Drop Party Event", NamedTextColor.YELLOW)));
		}

		// Slot 15 (Middle): The button that shows our current selection
		inventory.setItem(15, Utilities.createGuiItem(Material.CLOCK, Component.text("Current Events", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				DropParty.getDropPartyRunnable().statusVerbose().toArray(new Component[0])));

		// Slot 26 (Bottom): Exit button
		inventory.setItem(26, Utilities.createGuiItem(Material.REDSTONE_BLOCK, Component.text("Close Menu", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false), 
				Component.text("Exit the GUI.", NamedTextColor.GRAY)));

	}

	@Override
	public Inventory getInventory() {
		return inventory;
	}

	@Override
	public void refreshView() {
		updateMenu();
	}

	@Override
	public void onClick(InventoryClickEvent event) {
		Player player = (Player) event.getWhoClicked();
		ItemStack clicked = event.getCurrentItem();

		if (clicked == null || clicked.getType() == Material.AIR) return;

		switch (event.getRawSlot()) {
		case 11:
			if (DropParty.getDropPartyRunnable().passiveXP().status().equals(EventStatus.RUNNING)) return;
			// Open the PassiveXPMenu
			// Pass 'this' so the SubMenu knows which MainMenu to update
			PXMainMenu XPsubMenu = new PXMainMenu(this);
			player.openInventory(XPsubMenu.getInventory());
			break;
		case 13:
			if (DropParty.getDropPartyRunnable().dropParty().status().equals(EventStatus.RUNNING)) return;
			// Open the NewEventMenu
			// Pass 'this' so the SubMenu knows which MainMenu to update
			DPMainMenu subMenu = new DPMainMenu(this);
			player.openInventory(subMenu.getInventory());
			break;
		case 15:
			// Open the ControlMenu
			// Pass 'this' so the SubMenu knows which MainMenu to update
			ControlMenu conMenu = new ControlMenu(this);
			player.openInventory(conMenu.getInventory());
			break;
			
		case 26:
			player.closeInventory();
			break;
		}
	}

}