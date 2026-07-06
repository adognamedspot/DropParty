package spot.dropparty.runnables;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import spot.dropparty.DropParty;
import spot.dropparty.containers.EventStatus;
import spot.dropparty.containers.PartyPack;
import spot.dropparty.containers.PassiveXP;
import spot.dropparty.menu.CustomMenu;

public class DropPartyRunnable extends BukkitRunnable {

	DropParty plugin;
	
	PartyPack PARTY = new PartyPack();
	PassiveXP PASSIVE = new PassiveXP();
	Map<Player, CustomMenu> menuRefresh = new HashMap<>();
	
	public DropPartyRunnable(DropParty plugin) {
		this.plugin = plugin;
	}
	
	@Override
	public void run() {
		if (PARTY.status().equals(EventStatus.RUNNING)) PARTY.tick();
		if (PASSIVE.status().equals(EventStatus.RUNNING)) PASSIVE.tick();
		refreshMenus();
	}

	/**
	 * Gets the current DropParty Pack
	 * @return
	 */
	public PartyPack dropParty() {
		return this.PARTY;
	}

	/**
	 * Sets the current DropParty Pack
	 * @param pack
	 */
	public void dropParty(PartyPack pack) {
		this.PARTY = pack;
	}

	/**
	 * Gets the current PassiveXP Pack
	 * @return
	 */
	public PassiveXP passiveXP() {
		return this.PASSIVE;
	}
	
	/**
	 * Sets the current PassiveXP Pack
	 * @param pack
	 */
	public void passiveXP(PassiveXP pack) {
		this.PASSIVE = pack;
	}
	
	public void addMenuRefresh(Player p, CustomMenu m) {
		menuRefresh.put(p, m);
	}
	
	public void delMenuRefresh(Player p) {
		menuRefresh.remove(p);
	}
	
	public List<Component> statusVerbose() {
		List<Component> statusMsg = new ArrayList<>();
		if (this.PASSIVE.status().equals(EventStatus.RUNNING)) {
			statusMsg.add(Component.text("PassiveXP: ", NamedTextColor.GREEN).append(Component.text("Active", NamedTextColor.WHITE)));
			statusMsg.add(PASSIVE.timeLeft());
		} else {
			statusMsg.add(Component.text("PassiveXP: ", NamedTextColor.RED).append(Component.text("Inactive", NamedTextColor.GRAY)));
			
		}
		statusMsg.add(Component.text(" "));
		if (this.PARTY.status().equals(EventStatus.RUNNING)) {
			statusMsg.add(Component.text("DropParty: ", NamedTextColor.GREEN).append(Component.text("Active", NamedTextColor.WHITE)));
			statusMsg.add(PARTY.timeLeft());
		} else {
			statusMsg.add(Component.text("DropParty: ", NamedTextColor.RED).append(Component.text("Inactive", NamedTextColor.GRAY)));
		}
		return statusMsg;
	}
	
	private void refreshMenus() {
		for (var entry : menuRefresh.entrySet()) {
			entry.getValue().refreshView();
		}
	}
	
}