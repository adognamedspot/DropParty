package spot.dropparty.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;

import net.kyori.adventure.text.Component;

public class Utilities {

	public static ItemStack getCustomHead(String base64) {
		// 1. Create a head item stack
		ItemStack head = new ItemStack(Material.PLAYER_HEAD);
		SkullMeta meta = (SkullMeta) head.getItemMeta();

		// 2. Create a profile with a random UUID (required for unique items)
		PlayerProfile profile = Bukkit.createProfile(UUID.randomUUID());

		// 3. Set the "textures" property using your Base64 string
		profile.setProperty(new ProfileProperty("textures", base64));

		// 4. Apply the profile to the skull meta and save
		meta.setPlayerProfile(profile);
		head.setItemMeta(meta);

		return head;
	}

	public static ItemStack createGuiItem(Material material, Component name, Component... lore) {
		ItemStack item = new ItemStack(material, 1);
		ItemMeta meta = item.getItemMeta();
		if (meta != null) {
			meta.customName(name);
			meta.lore(java.util.Arrays.asList(lore));
//			meta.setHideTooltip(true);
			item.setItemMeta(meta);
		}
		return item;
	}

	public static ItemStack createGuiItem(ItemStack item, Component name, Component... lore) {
		ItemMeta meta = item.getItemMeta();
		if (meta != null) {
			meta.customName(name);
			meta.lore(java.util.Arrays.asList(lore));
			item.setItemMeta(meta);
		}
		return item;
	}

	public static String formatSeconds(int totalSeconds) {
		// Calculate time units
		int days = totalSeconds / 86400;
		int hours = (totalSeconds % 86400) / 3600;
		int minutes = (totalSeconds % 3600) / 60;
		int seconds = totalSeconds % 60;

		// Build the string dynamically to omit empty values and handle plurals
		List<String> parts = new ArrayList<>();

		if (days > 0) {
			parts.add(days + (days == 1 ? " Day" : " Days"));
		}
		if (hours > 0) {
			parts.add(hours + (hours == 1 ? " Hour" : " Hours"));
		}
		if (minutes > 0) {
			parts.add(minutes + (minutes == 1 ? " Minute" : " Minutes"));
		}
		if (seconds > 0) {
			parts.add(seconds + (seconds == 1 ? " Second" : " Seconds"));
		}

		// Join everything together with commas
		return String.join(", ", parts);
	}

	public static int randInt(int num) {
		Random rand = new Random();
		return rand.nextInt(num) + 1;
	}

	public static int randInt(int start, int stop) {
		Random rand = new Random();
		return rand.nextInt(start, stop+1);
//		return rand.nextInt(stop - start + 1) - start;
	}

	public static List<Location> randomLocations(int count, Location source, int radius) {
		List<Location> newLocations = new ArrayList<>();;
		int xLoc = 0;	int yLoc = 0;	int zLoc = 0;
		for (int x = 0; x < count; x++) {
			xLoc = randInt(source.getBlockX() - radius, source.getBlockX() + radius);
			zLoc = randInt(source.getBlockZ() - radius, source.getBlockZ() + radius);
			yLoc = source.getWorld().getMaxHeight();
//			yLoc = getHighestSafeBlockYAt(source.getWorld(), xLoc, zLoc, source.blockY());
			newLocations.add(new Location(source.getWorld(), xLoc, yLoc, zLoc));
		}
		return newLocations;
	}

	public static int getHighestSafeBlockYAt(World world, int x, int z, int min) {
		for (int y = world.getHighestBlockYAt(x, z); y >= min; y--) {
			if (world.getBlockAt(x, y, z).getType().equals(Material.BEDROCK))
				continue;
			
			if (world.getBlockAt(x, y +2, z).getType().equals(Material.AIR) && 
					world.getBlockAt(x, y +1, z).getType().equals(Material.AIR) &&
					world.getBlockAt(x, y, z).isSolid()) {
				// Block is spawnable
				return y;
			}
		}
		return min;
	}

	public static boolean isInteger(String str) {
		if (str == null) {
			return false;
		}
		try {
			Integer.parseInt(str);
			return true;
		} catch (NumberFormatException nfe) {
			return false;
		}
	}

}