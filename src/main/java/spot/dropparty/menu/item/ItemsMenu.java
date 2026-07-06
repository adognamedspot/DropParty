package spot.dropparty.menu.item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

public class ItemsMenu implements CustomMenu {

	private final Inventory inventory;
	private final DPMainMenu parentMenu; // Reference to the menu that opened this
	boolean random;
	List<ItemStack> itemList = new ArrayList<>();
	Map<Integer, ItemStack> entry = new HashMap<>();

	public ItemsMenu(DPMainMenu parentMenu, List<ItemStack> items, boolean r) {
		this.parentMenu = parentMenu;
		this.inventory = Bukkit.createInventory(this, 27, Component.text("Choose the Items", NamedTextColor.GOLD));
		random = r;
		preloadDynamicMenuItems(items);
		updateMenu();
	}

	public void updateMenu() {
		inventory.clear(); // Clear old items

		// Provide some options to choose from
		inventory.setItem(0, Utilities.createGuiItem(Material.HEART_OF_THE_SEA, Component.text("Select Items from Inventory", NamedTextColor.WHITE).decoration(TextDecoration.ITALIC, false),
				Component.text("Click inventory items to add to Drop Party"), Component.text("Click event items to remove")));
		if (random)
			inventory.setItem(4, Utilities.createGuiItem(Material.LIGHT_BLUE_CONCRETE_POWDER, Component.text("Drop Type", NamedTextColor.WHITE).decoration(TextDecoration.ITALIC, false),
				Component.text("Random Items", NamedTextColor.GRAY)));
		else
			inventory.setItem(4, Utilities.createGuiItem(Material.PURPLE_CONCRETE_POWDER, Component.text("Drop Type", NamedTextColor.WHITE).decoration(TextDecoration.ITALIC, false),
					Component.text("All Items at once ", NamedTextColor.YELLOW)));
		populateDynamicMenuItems();
		
		inventory.setItem(24, Utilities.createGuiItem(Material.LIME_WOOL, Component.text("Save Selection", NamedTextColor.GREEN).decoration(TextDecoration.ITALIC, false)));
		inventory.setItem(26, Utilities.createGuiItem(Material.REDSTONE_BLOCK, Component.text("Go Back", NamedTextColor.RED).decoration(TextDecoration.ITALIC, false), Component.text("Return to previous Menu", NamedTextColor.GRAY)));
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

//		Bukkit.getLogger().warning(String.format("Slot Number: %d", event.getRawSlot()));

		switch (event.getRawSlot()) {
		case 0:
			return;
		case 4:
			if (this.random) this.random = false;
			else this.random = true;
			updateMenu();
			return;
		case 9:
		case 10:
		case 11:
		case 12:
		case 13:
		case 14:
		case 15:
		case 16:
		case 17:
			entry.remove(event.getRawSlot());
			inventory.setItem(event.getRawSlot(), Utilities.createGuiItem(Material.AIR, Component.text("")));
			updateMenu();
			return;
		case 24:
			entry.forEach((key, item) -> {
				if (item != null)
					itemList.add(item);
			});	
			break;
		case 26:
			// Just go back without changing anything
			player.openInventory(parentMenu.getInventory());
			return;
		default:
			if (nextSlot() == -1) return;
			inventory.setItem(nextSlot(), clicked);
//			Bukkit.getLogger().warning(String.format("OpenSlot Number: %d", nextSlot()));
			entry.put(nextSlot(), clicked);
			updateMenu();
			return;
		}
			// Update the parent menu's state
			parentMenu.setItems(itemList, random);

			// Re-open the updated parent menu
			player.openInventory(parentMenu.getInventory());
	}
	
	private int nextSlot() {
		for (int x = 10; x < 17; x++) {
			if (entry.get(x) == null )
				return x;
		}
		return -1;
	}
	
	private void populateDynamicMenuItems() {	// Places Map items into inventory GUI
		entry.forEach((key, item) -> {
			inventory.setItem(key, item);
		});
	}
	
	private void preloadDynamicMenuItems(List<ItemStack> items) {	// Places List items into Map
		int slot = 10;
		for (ItemStack i : items) {
			if (i.getType() == Material.AIR) continue;
			this.entry.put(slot, i);
			slot++;
		}
	}

}