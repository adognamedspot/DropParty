package spot.dropparty.containers;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import spot.dropparty.utils.Utilities;

public class PartyPack {

	// Event Status
	private EventStatus STATUS = EventStatus.NEW;
	// Is this event running
//	private boolean RUNNING = false;
	// Do we advertise event
	private boolean EVENT_ADVERTISE = false;
	// Does this event make a sound
	private boolean EVENT_SOUND = false;
	// Duration in seconds
	private int EVENT_DURATION = 0;
	// Drop interval in seconds
	private int EVENT_INTERVAL = 0;
	// Location of event
	private Location EVENT_LOCATION = null;
	// Radius around Location
	private int EVENT_RADIUS = 0;
	// Whether items are randomized or all dropped together
	private boolean EVENT_ITEM_RANDOM = true;
	// Items included in event
	private List<ItemStack> EVENT_ITEM_LIST = new ArrayList<ItemStack>();
	// Number of Simultaneous Drops
	private int EVENT_DROP_QUANTITY = 0;

	/**
	 * Duration Timer
	 */
	int TIMER_D = 0;
	/**
	 * Iteration Timer
	 */
	int TIMER_I = 0;


	public PartyPack() {
		
	}
	
	public EventStatus status() {
		return this.STATUS;
	}
	public void status(EventStatus es) {
		this.STATUS = es;
	}
	public Component statusVerbose() {
		switch (this.STATUS) {
		case NEW:
			return Component.text("Event has been Reset", NamedTextColor.AQUA);
		case PAUSED:
			return Component.text("Event has been Paused and may be Resumed", NamedTextColor.AQUA);
		case RUNNING:
			return Component.text("Event is currently Running", NamedTextColor.AQUA);
		case STOPPED:
			return Component.text("Event has been Stopped", NamedTextColor.AQUA);
			default:
				return Component.text("-Unknown-", NamedTextColor.DARK_AQUA);
		}
	}
	
	public boolean advertise() {
		return this.EVENT_ADVERTISE;
	}
	public void advertise(boolean a) {
		this.EVENT_ADVERTISE = a;
	}
	
	public boolean sound() {
		return this.EVENT_SOUND;
	}
	public void sound(boolean s) {
		this.EVENT_SOUND = s;
	}
	
	public int duration() {
		return this.EVENT_DURATION;
	}
	public void duration(int d) {
		this.EVENT_DURATION = d;
	}

	public int interval() {
		return this.EVENT_INTERVAL;
	}
	public void interval(int i) {
		this.EVENT_INTERVAL = i;
	}

	public boolean random() {
		return this.EVENT_ITEM_RANDOM;
	}
	public void random(boolean r) {
		this.EVENT_ITEM_RANDOM = r;
	}

	public Location location() {
		return this.EVENT_LOCATION;
	}
	public void location(Location l) {
		this.EVENT_LOCATION = l;
	}
	public List<Component> locationVerbose() {
		if (this.EVENT_LOCATION != null)
			return List.of(Component.text(String.format("World: %s", this.EVENT_LOCATION.getWorld().getName())),
					Component.text(String.format("X: %d   Z: %d", this.EVENT_LOCATION.getBlockX(), this.EVENT_LOCATION.getBlockZ())));
		return List.of(Component.text("-Not Set-", NamedTextColor.GRAY));
	}
	
	public int radius() {
		return this.EVENT_RADIUS;
	}
	public void radius(int r) {
		this.EVENT_RADIUS = r;
	}
	
	public List<ItemStack> items() {
		return this.EVENT_ITEM_LIST;
	}
	public void items(List<ItemStack> i) {
		this.EVENT_ITEM_LIST = i;
	}
	public List<Component> itemsVerbose() {
		if (this.EVENT_ITEM_LIST.size() == 0) return List.of(Component.text("-None-", NamedTextColor.GRAY));
		List<Component> i = new ArrayList<>();
		if (this.EVENT_ITEM_RANDOM)
			i.add(Component.text("Type: ", NamedTextColor.WHITE).append(Component.text("Random", NamedTextColor.AQUA)));
		else
			i.add(Component.text("Type: ", NamedTextColor.WHITE).append(Component.text("MEGA Drop", NamedTextColor.LIGHT_PURPLE)));
		for (ItemStack is : this.EVENT_ITEM_LIST) {
			i.add(is.displayName());
		}
		return i;
	}
	
	public int quantity() {
		return this.EVENT_DROP_QUANTITY;
	}
	public void quantity(int q) {
		this.EVENT_DROP_QUANTITY = q;
	}
	public Component quantityVerbose() {
		if (this.EVENT_DROP_QUANTITY == 0) return Component.text("-Not Set-", NamedTextColor.GRAY);
		if (this.EVENT_ITEM_RANDOM)
			return Component.text(String.format("%dx (%d total items)", this.EVENT_DROP_QUANTITY, this.EVENT_DROP_QUANTITY), NamedTextColor.GRAY);
		else
			return Component.text(String.format("%dx (%d total items)", this.EVENT_DROP_QUANTITY, this.EVENT_DROP_QUANTITY * this.EVENT_ITEM_LIST.size()), NamedTextColor.GRAY);
	}
	
	public Component timeLeft() {
		return Component.text("  -  ").append(Component.text(Utilities.formatSeconds(this.EVENT_DURATION - this.TIMER_D), NamedTextColor.YELLOW))
		.append(Component.text(" remain.", NamedTextColor.WHITE));
	}

	/**
	 * Process one second
	 */
	public void tick() {
		if (this.STATUS != EventStatus.RUNNING) return;
		Bukkit.getLogger().info(String.format("D: %d  -  I: %d", this.TIMER_D, this.TIMER_I));
		if (this.TIMER_I == 0) run_once();	// Run once at the start of Interval
		if (this.TIMER_I == this.EVENT_INTERVAL - 1) this.TIMER_I = -1;	// Reset Interval for next round
		if (this.TIMER_D == this.EVENT_DURATION ) {	// End of Life for Event
//			run_once();	// One last Hurrah
			stop();
		}
		this.TIMER_D++;
		this.TIMER_I++;
		
	}

	/**
	 * Run one iteration of the event
	 */
	private void run_once() {
		Item dropped;
		if (this.EVENT_ADVERTISE) {
			if (this.EVENT_DURATION == this.TIMER_D)
				Bukkit.broadcast(Component.text("Drop Party has ended", NamedTextColor.GREEN));
			else
				Bukkit.broadcast(Component.text("Drop Party - ")
					.append(Component.text(Utilities.formatSeconds(this.EVENT_DURATION - this.TIMER_D), NamedTextColor.YELLOW))
					.append(Component.text(" remain.", NamedTextColor.WHITE)));
		}
		if (this.EVENT_SOUND) {
			Sound sound = Sound.sound(Key.key("minecraft:block.lava.extinguish"), Sound.Source.MASTER, 1f, 1f);
			Bukkit.getServer().playSound(sound);
		}
		if (this.EVENT_ITEM_RANDOM) {	// Drop 1 item, x times
			List<Location> drop_locations = Utilities.randomLocations(this.EVENT_DROP_QUANTITY, this.EVENT_LOCATION, this.EVENT_RADIUS);
			ItemStack item;
			for (Location lo : drop_locations) {
				item = this.EVENT_ITEM_LIST.get(Utilities.randInt(this.EVENT_ITEM_LIST.size())-1);
				Bukkit.broadcast(Component.text(String.format("Loc: %d - %d - %d : %s", lo.getBlockX(), lo.getBlockY(), lo.getBlockZ(), item.getType().toString())));
				dropped = lo.getWorld().dropItem(lo, item);
				dropped.setGlowing(true);
			}
		} else {						// Drop all items, x times
			List<Location> drop_locations = Utilities.randomLocations(this.EVENT_DROP_QUANTITY * this.EVENT_ITEM_LIST.size(), this.EVENT_LOCATION, this.EVENT_RADIUS);
			int itemNo = 0;
			for (Location lo : drop_locations) {
				Bukkit.broadcast(Component.text(String.format("Loc: %d - %d - %d : %s", lo.getBlockX(), lo.getBlockY(), lo.getBlockZ(), this.EVENT_ITEM_LIST.get(itemNo).getType().toString())));
				dropped = lo.getWorld().dropItem(lo, this.EVENT_ITEM_LIST.get(itemNo));
				dropped.setGlowing(true);
				itemNo++;
				if (itemNo == this.EVENT_ITEM_LIST.size()) itemNo = 0;
			}
		}
	}

	/**
	 * Start the Event
	 */
	public void start() {
		this.STATUS = EventStatus.RUNNING;
		Bukkit.getLogger().info("Drop Party Event - Starting");
	}

	/**
	 * Pause/Resume the Event (Auto-Toggle)
	 */
	public void pause() {
		if (this.STATUS == EventStatus.RUNNING) {
			this.STATUS = EventStatus.PAUSED;
			Bukkit.getLogger().info("Drop Party Event - Paused");
		} else if (this.STATUS == EventStatus.PAUSED){
			this.STATUS = EventStatus.RUNNING;
			Bukkit.getLogger().info("Drop Party Event - Resumed");
		}
	}

	/**
	 * Stop the Event - Reset internal counters
	 */
	public void stop() {
		this.STATUS = EventStatus.STOPPED;
		this.TIMER_I = 0;
		this.TIMER_D = 0;
		Bukkit.getLogger().info("Drop Party Event - Ending");
	}
	
	/**
	 * Reset the Event to New
	 */
	public void reset() {
		stop();
		this.STATUS = EventStatus.NEW;
		this.EVENT_ADVERTISE = false;
		this.EVENT_SOUND = false;
		this.EVENT_DURATION = 0;
		this.EVENT_INTERVAL = 0;
		this.EVENT_LOCATION = null;
		this.EVENT_RADIUS = 0;
		this.EVENT_ITEM_RANDOM = true;
		this.EVENT_ITEM_LIST = new ArrayList<ItemStack>();
		this.EVENT_DROP_QUANTITY = 0;
	}

}