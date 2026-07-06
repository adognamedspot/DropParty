package spot.dropparty;

import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

import spot.dropparty.listeners.ChatInputListener;
import spot.dropparty.listeners.MenuListener;
import spot.dropparty.runnables.DropPartyRunnable;

public final class DropParty extends JavaPlugin implements Listener {

	private static DropParty instance;
	private static DropPartyRunnable DROPPARTY;
	private static ChatInputListener CHATLISTENER;

	@Override
	public void onEnable() {
		instance = this;
		CHATLISTENER = new ChatInputListener(this);
		// Register the event listeners
		getServer().getPluginManager().registerEvents(new MenuListener(), this);
		getServer().getPluginManager().registerEvents(CHATLISTENER, this);
		// Register the command
		DropPartyCommand.register();
		// Register Runnables
		DROPPARTY = new DropPartyRunnable(this);
		DROPPARTY.runTaskTimer(this, 0L, 20L);
		
	}

	@Override
	public void onDisable() {
		// TODO Make this do something
	}

	public static DropParty getInstance() {
		return instance;
	}
	
	public static DropPartyRunnable getDropPartyRunnable() {
		return DROPPARTY;
	}
	
	public static ChatInputListener getChatListener() {
		return CHATLISTENER;
	}

}