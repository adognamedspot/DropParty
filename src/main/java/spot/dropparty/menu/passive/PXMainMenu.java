package spot.dropparty.menu.passive;

import java.util.ArrayList;
import java.util.List;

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
import spot.dropparty.containers.PassiveXP;
import spot.dropparty.menu.CustomMenu;
import spot.dropparty.menu.MainMenu;
import spot.dropparty.utils.Utilities;

public class PXMainMenu implements CustomMenu {

	private final Inventory inventory;
	private final MainMenu parentMenu; // Reference to the menu that opened this

	// The states we want to update and remember
	private PassiveXP EVENT_CONTAINER;

	public PXMainMenu(MainMenu parentMenu) {
		this.parentMenu = parentMenu;
		this.inventory = Bukkit.createInventory(this, 27, Component.text("New Event - Passive XP", NamedTextColor.DARK_AQUA));
		this.EVENT_CONTAINER = DropParty.getDropPartyRunnable().passiveXP();
		updateMenu(); // Call this to draw the items
	}

	/**
	 * Refreshes the items in the menu based on the current state.
	 */
	public void updateMenu() {
		List<Component> ERROR = new ArrayList<Component>();
		inventory.clear(); // Clear old items

		// Slot 11 (Middle): Toggle Advertise Event in chat
		inventory.setItem(11, Utilities.createGuiItem(Material.PALE_OAK_HANGING_SIGN, Component.text("Advertise Event", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				Component.text(String.valueOf(this.EVENT_CONTAINER.advertise()), NamedTextColor.YELLOW)));
		// Slot 12 (Middle): Toggle Event Sound
		inventory.setItem(12, Utilities.createGuiItem(Material.BELL, Component.text("Sound Notification", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				Component.text(String.valueOf(this.EVENT_CONTAINER.sound()), NamedTextColor.YELLOW)));
		// Slot 13 (Middle): Select Event Duration
		inventory.setItem(13, Utilities.createGuiItem(Material.CLOCK, Component.text("Event Duration", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				Component.text(Utilities.formatSeconds(this.EVENT_CONTAINER.duration()), NamedTextColor.YELLOW)));
		// Slot 14 (Middle): Select Length between XP drops
		inventory.setItem(14, Utilities.createGuiItem(Material.CLOCK, Component.text("Event Interval", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				Component.text(Utilities.formatSeconds(this.EVENT_CONTAINER.interval()), NamedTextColor.YELLOW)));
		// Slot 15 (Middle): XP Amount
		inventory.setItem(15, Utilities.createGuiItem(Material.PAPER, Component.text("XP Amount", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				Component.text(String.valueOf(this.EVENT_CONTAINER.amount()), NamedTextColor.YELLOW)));

		if (this.EVENT_CONTAINER.duration() == 0) {
			ERROR.add(Component.text("Duration cannot be 0", NamedTextColor.GRAY));
		}
		if (this.EVENT_CONTAINER.interval() == 0) {
			ERROR.add(Component.text("Interval cannot be 0", NamedTextColor.GRAY));
		}
		if (this.EVENT_CONTAINER.amount() == 0) {
			ERROR.add(Component.text("Amount cannot be 0", NamedTextColor.GRAY));
		}
		if (this.EVENT_CONTAINER.interval() > this.EVENT_CONTAINER.duration()) {
			ERROR.add(Component.text("Interval cannot be greater than Duration", NamedTextColor.GRAY));
		}
		if (ERROR.size() > 0) {
			// Slot 24 (Bottom): Error button
			inventory.setItem(24, Utilities.createGuiItem(Material.GRAY_WOOL, Component.text("ERROR", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false), 
					ERROR.toArray(new Component[0])));
		} else {
			if (!this.EVENT_CONTAINER.status().equals(EventStatus.RUNNING)) {
				// Slot 24 (Bottom): Start button
				inventory.setItem(24, Utilities.createGuiItem(Material.YELLOW_WOOL, Component.text("Start", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
						Component.text("Start Passive XP Event", NamedTextColor.GRAY)));
			} else {
				// Slot 24 (Bottom): Stop button
				inventory.setItem(24, Utilities.createGuiItem(Material.LIME_WOOL, Component.text("Stop", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
						Component.text("Stop Passive XP Event", NamedTextColor.GRAY)));
			}
		}
		// Slot 26 (Bottom): Back button
		inventory.setItem(26, Utilities.createGuiItem(Material.REDSTONE_BLOCK, Component.text("Go Back", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false), 
				Component.text("Back to Main Menu", NamedTextColor.GRAY)));
	}

	/**
	 * Called by the SubMenus to change our states.
	 */
	public void setAdvertise(boolean a) {
		this.EVENT_CONTAINER.advertise(a);
		updateMenu(); // Redraw the inventory with the new options
	}
	public void setDuration(int d) {
		this.EVENT_CONTAINER.duration(d);
		updateMenu();
	}
	public void setInterval(int i) {
		this.EVENT_CONTAINER.interval(i);
		updateMenu();
	}
	public void setAmount(int a) {
		this.EVENT_CONTAINER.amount(a);
		updateMenu();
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

		switch (event.getRawSlot()) {
		case 11:	// Advertise Toggle
			if (this.EVENT_CONTAINER.advertise()) this.EVENT_CONTAINER.advertise(false);
			else this.EVENT_CONTAINER.advertise(true);
			updateMenu();
			break;
		case 12:	// Sound Toggle
			if (this.EVENT_CONTAINER.sound()) this.EVENT_CONTAINER.sound(false);
			else this.EVENT_CONTAINER.sound(true);
			updateMenu();
			break;
		case 13:	// Duration
			// Open the Duration SubMenu
			// Pass 'this' so the SubMenu knows which MainMenu to update
			PassiveXPDurationMenu durSubMenu = new PassiveXPDurationMenu(this);
			player.openInventory(durSubMenu.getInventory());
			break;
		case 14:	// Interval
			// Open the Interval SubMenu
			// Pass 'this' so the SubMenu knows which MainMenu to update
			PassiveXPIntervalMenu intSubMenu = new PassiveXPIntervalMenu(this);
			player.openInventory(intSubMenu.getInventory());
			break;
		case 15:	// Amount
			// Open the Amount SubMenu
			// Pass 'this' so the SubMenu knows which MainMenu to update
			PassiveXPAmountMenu amtSubMenu = new PassiveXPAmountMenu(this);
			player.openInventory(amtSubMenu.getInventory());
			break;

		case 24:	// Start/Stop/Error
			Material clickedType = clicked.getType();
			if (clickedType == Material.GRAY_WOOL) return;
			this.EVENT_CONTAINER.start();
			DropParty.getDropPartyRunnable().passiveXP(EVENT_CONTAINER);
			player.openInventory(parentMenu.getInventory());
			updateMenu();
			break;
		case 26:	// Back
			player.openInventory(parentMenu.getInventory());
			parentMenu.updateMenu();
			break;
		}
	}

}