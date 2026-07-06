package spot.dropparty.containers;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import spot.dropparty.utils.Utilities;

public class PassiveXP {

	EventStatus STATUS = EventStatus.NEW;
	boolean EVENT_ADVERTISE = false;
	boolean EVENT_SOUND = false;
	int EVENT_DURATION = 0;
	int EVENT_INTERVAL = 0;
	int EVENT_AMOUNT = 0;
	
	/**
	 * Duration Timer
	 */
	int TIMER_D = 0;
	/**
	 * Iteration Timer
	 */
	int TIMER_I = 0;

	public PassiveXP() {
		
	}
	
	/**
	 * What is the Status of this event?
	 * @return
	 */
	public EventStatus status() {
		return this.STATUS;
	}
	/**
	 * Manually set the Event Status
	 * @param es
	 */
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
	
	
	/**
	 * Are we advertising this event?
	 * @return
	 */
	public boolean advertise() {
		return this.EVENT_ADVERTISE;
	}
	/**
	 * Set this event to Advertise
	 * @param a
	 */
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
	
	public int amount() {
		return this.EVENT_AMOUNT;
	}
	public void amount(int a) {
		this.EVENT_AMOUNT = a;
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
		// Run one iteration of Passive XP Event
		if (this.EVENT_ADVERTISE) {
			if (this.EVENT_DURATION == this.TIMER_D)
				Bukkit.broadcast(Component.text("Passive XP has ended", NamedTextColor.GREEN));
			else
				Bukkit.broadcast(Component.text("Passive XP - ")
					.append(Component.text(Utilities.formatSeconds(this.EVENT_DURATION - this.TIMER_D), NamedTextColor.YELLOW))
					.append(Component.text(" remain.", NamedTextColor.WHITE)));
		}
		for (Player p : Bukkit.getOnlinePlayers()) {
			p.giveExp(this.EVENT_AMOUNT);
			if (this.EVENT_SOUND) 
				p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1, 1);
		}
	}

	/**
	 * Start the Event
	 */
	public void start() {
		this.STATUS = EventStatus.RUNNING;
		Bukkit.getLogger().info("Passive XP Event - Starting");
		this.TIMER_I = 0;
		this.TIMER_D = 0;
		debug();
	}

	/**
	 * Pause/Resume the Event (Auto-Toggle)
	 */
	public void pause() {
		if (this.STATUS == EventStatus.RUNNING) {
			this.STATUS = EventStatus.PAUSED;
			Bukkit.getLogger().info("Passive XP Event - Paused");
		} else if (this.STATUS == EventStatus.PAUSED){
			this.STATUS = EventStatus.RUNNING;
			Bukkit.getLogger().info("Passive XP Event - Resumed");
		}
	}

	/**
	 * Stop the Event - Reset internal counters
	 */
	public void stop() {
		this.STATUS = EventStatus.STOPPED;
		Bukkit.getLogger().info("Passive XP Event - Ending");
		debug();
	}
	
	/**
	 * Reset the Event to New
	 */
	public void reset() {
//		stop();
		this.STATUS = EventStatus.NEW;
		this.EVENT_ADVERTISE = false;
		this.EVENT_SOUND = false;
		this.EVENT_DURATION = 0;
		this.EVENT_INTERVAL = 0;
		this.EVENT_AMOUNT = 0;
		this.TIMER_D = 0;
		this.TIMER_I = 0;
		debug();
	}

	private void debug() {
		Bukkit.broadcast(Component.text("- BASICS ---", NamedTextColor.GRAY));
		Bukkit.broadcast(Component.text("Status:    ", NamedTextColor.YELLOW).append(Component.text(this.STATUS.toString(), NamedTextColor.WHITE)));
		Bukkit.broadcast(Component.text("Advertise: ", NamedTextColor.YELLOW).append(Component.text(String.valueOf(this.EVENT_ADVERTISE), NamedTextColor.WHITE)));
		Bukkit.broadcast(Component.text("Sound:     ", NamedTextColor.YELLOW).append(Component.text(String.valueOf(this.EVENT_SOUND), NamedTextColor.WHITE)));
		Bukkit.broadcast(Component.text("Duration:  ", NamedTextColor.YELLOW).append(Component.text(Utilities.formatSeconds(this.EVENT_DURATION), NamedTextColor.WHITE)));
		Bukkit.broadcast(Component.text("Interval:  ", NamedTextColor.YELLOW).append(Component.text(Utilities.formatSeconds(this.EVENT_INTERVAL), NamedTextColor.WHITE)));
		Bukkit.broadcast(Component.text("Amount:    ", NamedTextColor.YELLOW).append(Component.text(String.valueOf(this.EVENT_AMOUNT), NamedTextColor.WHITE)));
		Bukkit.broadcast(Component.text("- TECHNICAL ---", NamedTextColor.GRAY));
		Bukkit.broadcast(Component.text("Duration Timer:    ", NamedTextColor.YELLOW).append(Component.text(String.valueOf(this.TIMER_D), NamedTextColor.WHITE)));
		Bukkit.broadcast(Component.text("Interval Timer:    ", NamedTextColor.YELLOW).append(Component.text(String.valueOf(this.TIMER_I), NamedTextColor.WHITE)));
	}

}