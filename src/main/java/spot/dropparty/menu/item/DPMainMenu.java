package spot.dropparty.menu.item;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import spot.dropparty.DropParty;
import spot.dropparty.containers.PartyPack;
import spot.dropparty.menu.CustomMenu;
import spot.dropparty.menu.MainMenu;
import spot.dropparty.utils.Utilities;

public class DPMainMenu implements CustomMenu {

	private final Inventory inventory;
	private final MainMenu parentMenu; // Reference to the menu that opened this

	// The states we want to update and remember
	private PartyPack PARTYPACK; 

	public DPMainMenu(MainMenu parentMenu) {
		this.parentMenu = parentMenu;
		this.inventory = Bukkit.createInventory(this, 27, Component.text("New Event - Drop Party", NamedTextColor.DARK_AQUA));
		this.PARTYPACK = DropParty.getDropPartyRunnable().dropParty(); 
		updateMenu(); // Call this to draw the items
	}

	/**
	 * Refreshes the items in the menu based on the current state.
	 */
	public void updateMenu() {
		List<Component> ERROR = new ArrayList<Component>();
		inventory.clear(); // Clear old items

		// Slot 10 (Middle): Toggle Advertise Event in chat
		inventory.setItem(10, Utilities.createGuiItem(Material.PALE_OAK_HANGING_SIGN, Component.text("Advertise Event", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				Component.text(String.valueOf(this.PARTYPACK.advertise()), NamedTextColor.YELLOW)));
		// Slot 11 (Middle): Toggle Sound Event during Drop
		inventory.setItem(11, Utilities.createGuiItem(Material.BELL, Component.text("Sound Notification", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				Component.text(String.valueOf(this.PARTYPACK.sound()), NamedTextColor.YELLOW)));
		// Slot 12 (Middle): Select Event Duration
		inventory.setItem(12, Utilities.createGuiItem(Material.CLOCK, Component.text("Event Duration", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				Component.text(Utilities.formatSeconds(this.PARTYPACK.duration()), NamedTextColor.YELLOW)));
		// Slot 13 (Middle): Select Event Interval
		inventory.setItem(13, Utilities.createGuiItem(Material.CLOCK, Component.text("Event Interval", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				Component.text(Utilities.formatSeconds(this.PARTYPACK.interval()), NamedTextColor.YELLOW)));
		// Slot 14 (Middle): Select Event Location
		inventory.setItem(14, Utilities.createGuiItem(Material.LODESTONE, Component.text("Event Location", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				this.PARTYPACK.locationVerbose().toArray(new Component[0])));
		// Slot 15 (Middle): Select Event Radius
		inventory.setItem(15, Utilities.createGuiItem(Material.MAGENTA_GLAZED_TERRACOTTA, Component.text("Location Radius", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				Component.text(String.valueOf(this.PARTYPACK.radius()), NamedTextColor.YELLOW)));
		// Slot 16 (Middle): Select Event Items
		inventory.setItem(16, Utilities.createGuiItem(Material.DIAMOND, Component.text("Event Items", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				this.PARTYPACK.itemsVerbose().toArray(new Component[0])));
		// Slot 17 (Middle): Select Event Items
		inventory.setItem(17, Utilities.createGuiItem(Material.BUCKET, Component.text("Simultaneous Drops", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				this.PARTYPACK.quantityVerbose()));

		if (this.PARTYPACK.duration() == 0) {
			ERROR.add(Component.text("Duration cannot be 0", NamedTextColor.GRAY));
		}
		if (this.PARTYPACK.interval() == 0) {
			ERROR.add(Component.text("Interval cannot be 0", NamedTextColor.GRAY));
		}
		if (this.PARTYPACK.interval() > this.PARTYPACK.duration()) {
			ERROR.add(Component.text("Interval cannot exceed Duration", NamedTextColor.GRAY));
		}
		if (this.PARTYPACK.location() == null) {
			ERROR.add(Component.text("Location must be set", NamedTextColor.GRAY));
		}
		if (this.PARTYPACK.radius() == 0) {
			ERROR.add(Component.text("Radius cannot be 0", NamedTextColor.GRAY));
		}
		if (this.PARTYPACK.items().size() == 0) {
			ERROR.add(Component.text("At least one Item required", NamedTextColor.GRAY));
		}
		if (this.PARTYPACK.quantity() == 0) {
			ERROR.add(Component.text("Simultaneous Drops cannot be 0", NamedTextColor.GRAY));
		}
		if (ERROR.size() > 0) {
			// Slot 24 (Bottom): Error button
			inventory.setItem(24, Utilities.createGuiItem(Material.GRAY_WOOL, Component.text("ERROR", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false), 
					ERROR.toArray(new Component[0])));
		} else {		
			// Slot 24 (Bottom): Start/Stop/Error button
			inventory.setItem(24, Utilities.createGuiItem(Material.YELLOW_WOOL, Component.text("Start", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false), 
				Component.text("Start this Drop Party", NamedTextColor.GRAY)));
		}
		// Slot 26 (Bottom): Exit button
		inventory.setItem(26, Utilities.createGuiItem(Material.REDSTONE_BLOCK, Component.text("Go Back", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false), 
				Component.text("Back to Main Menu", NamedTextColor.GRAY)));

	}

	/**
	 * Called by the SubMenus to change our states.
	 */
	public void setDuration(int d) {
		this.PARTYPACK.duration(d);
		updateMenu(); // Redraw the inventory with the new options
	}
	public void setInterval(int i) {
		this.PARTYPACK.interval(i);
		updateMenu(); // Redraw the inventory with the new options
	}
	public void setLocation(Location l) {
		this.PARTYPACK.location(l);
		updateMenu();
	}
	public void setRadius(int r) {
		this.PARTYPACK.radius(r);
		updateMenu();
	}
	public void setItems(List<ItemStack> i, boolean random) {
		this.PARTYPACK.random(random);
		this.PARTYPACK.items(i);
		updateMenu();
	}
	public void setQuantity(int q) {
		this.PARTYPACK.quantity(q);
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
		case 10:	// Advertise Toggle
			if (this.PARTYPACK.advertise()) this.PARTYPACK.advertise(false);
			else this.PARTYPACK.advertise(true);
			updateMenu();
			break;
		case 11:	// Sound Toggle
			if (this.PARTYPACK.sound()) this.PARTYPACK.sound(false);
			else this.PARTYPACK.sound(true);
			updateMenu();
			break;
		case 12:
			// Open the DurationMenu
			// Pass 'this' so the SubMenu knows which MainMenu to update
			DurationMenu durSubMenu = new DurationMenu(this);
			player.openInventory(durSubMenu.getInventory());
			break;
		case 13:
			// Open the IntervalMenu
			// Pass 'this' so the SubMenu knows which MainMenu to update
			IntervalMenu intSubMenu = new IntervalMenu(this);
			player.openInventory(intSubMenu.getInventory());
			break;
		case 14:
			// Open the LocationMenu
			// Pass 'this' so the SubMenu knows which MainMenu to update
			LocationMenu locSubMenu = new LocationMenu(this);
			player.openInventory(locSubMenu.getInventory());
			break;
		case 15:
			// Open the RadiusMenu
			// Pass 'this' so the SubMenu knows which MainMenu to update
			RadiusMenu radSubMenu = new RadiusMenu(this);
			player.openInventory(radSubMenu.getInventory());
			break;
		case 16:
			// Open the ItemsMenu
			// Pass 'this' so the SubMenu knows which MainMenu to update
			ItemsMenu itemSubMenu = new ItemsMenu(this, PARTYPACK.items(), PARTYPACK.random());
			player.openInventory(itemSubMenu.getInventory());
			break;
		case 17:
			// Open the DropsQuantityMenu
			// Pass 'this' so the SubMenu knows which MainMenu to update
			DropsQuantityMenu quanSubMenu = new DropsQuantityMenu(this);
			player.openInventory(quanSubMenu.getInventory());
			break;

		case 24:	// Start/Stop/Error
			Material clickedType = clicked.getType();
			if (clickedType == Material.GRAY_WOOL) return;
			this.PARTYPACK.start();
			DropParty.getDropPartyRunnable().dropParty(PARTYPACK);
			player.openInventory(parentMenu.getInventory());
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