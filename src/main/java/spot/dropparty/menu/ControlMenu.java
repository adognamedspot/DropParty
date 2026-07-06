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
import spot.dropparty.utils.Utilities;

public class ControlMenu implements CustomMenu {

	private final Inventory inventory;
	private final MainMenu parentMenu; // Reference to the menu that opened this

	public ControlMenu(MainMenu parentMenu) {
		this.parentMenu = parentMenu;
		this.inventory = Bukkit.createInventory(this, 27, Component.text("Event Controller Menu", NamedTextColor.DARK_AQUA));
		updateMenu(); // Call this to draw the items
	}

	/**
	 * Refreshes the items in the menu based on the current state.
	 */
	public void updateMenu() {
		inventory.clear(); // Clear old items

		// Slot 2 (Top): Passive XP Icon
		inventory.setItem(2, Utilities.createGuiItem(Material.EXPERIENCE_BOTTLE, Component.text("Passive XP", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				DropParty.getDropPartyRunnable().passiveXP().statusVerbose()));
		// Slot 6 (Top): Drop Party Icon
		inventory.setItem(6, Utilities.createGuiItem(Material.DIAMOND, Component.text("Drop Party", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				DropParty.getDropPartyRunnable().dropParty().statusVerbose()));

		// Slot 10 (Middle): Pause Event
		switch (DropParty.getDropPartyRunnable().passiveXP().status()) {
		case RUNNING:
			inventory.setItem(10, Utilities.createGuiItem(Material.YELLOW_WOOL, Component.text("[PAUSE]", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
					Component.text("Pause XP Event", NamedTextColor.GRAY)));
			break;
		case PAUSED:
			inventory.setItem(10, Utilities.createGuiItem(Material.GREEN_WOOL, Component.text("[RESUME]", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
					Component.text("Resume XP Event", NamedTextColor.GRAY)));
			break;
		case NEW:
		case STOPPED:
			inventory.setItem(10, Utilities.createGuiItem(Material.GRAY_WOOL, Component.text("[PAUSE]", NamedTextColor.DARK_GRAY).decoration(TextDecoration.ITALIC, true)));
			break;
		}
		// Slot 11 (Middle): Stop Event
		switch (DropParty.getDropPartyRunnable().passiveXP().status()) {
		case RUNNING:
		case PAUSED:
			inventory.setItem(11, Utilities.createGuiItem(Material.RED_WOOL, Component.text("[STOP]", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
					Component.text("Stop XP Event", NamedTextColor.GRAY)));
			break;
		case NEW:
		case STOPPED:
			inventory.setItem(11, Utilities.createGuiItem(Material.GRAY_WOOL, Component.text("[STOP]", NamedTextColor.DARK_GRAY).decoration(TextDecoration.ITALIC, false)));
			break;
		}
		// Slot 12 (Middle): Reset Event
		switch (DropParty.getDropPartyRunnable().passiveXP().status()) {
		case STOPPED:
			inventory.setItem(12, Utilities.createGuiItem(Material.CYAN_WOOL, Component.text("[RESET]", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
					Component.text("Reset XP Event", NamedTextColor.GRAY)));
			break;
		case RUNNING:
		case PAUSED:
			inventory.setItem(12, Utilities.createGuiItem(Material.GRAY_WOOL, Component.text("[RESET]", NamedTextColor.DARK_GRAY).decoration(TextDecoration.ITALIC, false), 
					Component.text("Stop Event to Reset", NamedTextColor.GRAY)));
			break;
		case NEW:
			inventory.setItem(12, Utilities.createGuiItem(Material.GRAY_WOOL, Component.text("[RESET]", NamedTextColor.DARK_GRAY).decoration(TextDecoration.ITALIC, false)));
			break;
		}

		// Slot 14 (Middle): Pause Event
		switch (DropParty.getDropPartyRunnable().dropParty().status()) {
		case RUNNING:
			inventory.setItem(14, Utilities.createGuiItem(Material.YELLOW_WOOL, Component.text("[PAUSE]", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
					Component.text("Pause Drop Event", NamedTextColor.GRAY)));
			break;
		case PAUSED:
			inventory.setItem(14, Utilities.createGuiItem(Material.GREEN_WOOL, Component.text("[RESUME]", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
					Component.text("Resume Drop Event", NamedTextColor.GRAY)));
			break;
		case NEW:
		case STOPPED:
			inventory.setItem(14, Utilities.createGuiItem(Material.GRAY_WOOL, Component.text("[PAUSE]", NamedTextColor.DARK_GRAY).decoration(TextDecoration.ITALIC, true)));
			break;
		}
		// Slot 15 (Middle): Stop Event
		switch (DropParty.getDropPartyRunnable().dropParty().status()) {
		case RUNNING:
		case PAUSED:
			inventory.setItem(15, Utilities.createGuiItem(Material.RED_WOOL, Component.text("[STOP]", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
					Component.text("Stop Drop Event", NamedTextColor.GRAY)));
			break;
		case NEW:
		case STOPPED:
			inventory.setItem(15, Utilities.createGuiItem(Material.GRAY_WOOL, Component.text("[STOP]", NamedTextColor.DARK_GRAY).decoration(TextDecoration.ITALIC, false)));
			break;
		}
		// Slot 16 (Middle): Reset Event
		switch (DropParty.getDropPartyRunnable().dropParty().status()) {
		case STOPPED:
			inventory.setItem(16, Utilities.createGuiItem(Material.CYAN_WOOL, Component.text("[RESET]", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
					Component.text("Reset Drop Event", NamedTextColor.GRAY)));
			break;
		case RUNNING:
		case PAUSED:
			inventory.setItem(16, Utilities.createGuiItem(Material.GRAY_WOOL, Component.text("[RESET]", NamedTextColor.DARK_GRAY).decoration(TextDecoration.ITALIC, false), 
					Component.text("Stop Event to Reset", NamedTextColor.GRAY)));
			break;
		case NEW:
			inventory.setItem(16, Utilities.createGuiItem(Material.GRAY_WOOL, Component.text("[RESET]", NamedTextColor.DARK_GRAY).decoration(TextDecoration.ITALIC, false)));
			break;
		}

		// Slot 26 (Bottom): Exit button
		inventory.setItem(26, Utilities.createGuiItem(Material.REDSTONE_BLOCK, Component.text("Go Back", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false), 
				Component.text("Back to Main Menu", NamedTextColor.GRAY)));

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
		Material clickedType = clicked.getType();
		if (clickedType == Material.GRAY_WOOL) return;

		switch (event.getRawSlot()) {
		case 10:	// Pause/Resume XP
			DropParty.getDropPartyRunnable().passiveXP().pause();
			updateMenu();
			break;
		case 11:	// Stop XP
			DropParty.getDropPartyRunnable().passiveXP().stop();
			updateMenu();
			break;
		case 12:	// Reset XP
			DropParty.getDropPartyRunnable().passiveXP().reset();
			updateMenu();
			break;
		case 14:	// Pause/Resume Drop
			DropParty.getDropPartyRunnable().dropParty().pause();
			updateMenu();
			break;
		case 15:	// Stop Drop
			DropParty.getDropPartyRunnable().dropParty().stop();
			updateMenu();
			break;
		case 16:	// Reset Drop
			DropParty.getDropPartyRunnable().dropParty().reset();
			updateMenu();
			break;
		case 26:
			// Just go back without changing anything
			player.openInventory(parentMenu.getInventory());
			updateMenu();
			break;
		}
	}

}