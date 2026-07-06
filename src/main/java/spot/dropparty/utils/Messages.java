package spot.dropparty.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public class Messages {

	public static Component InvalidInteger(String s) {
		return legacyToComponent(String.format("&f'&b%s&f' is not a valid number!", s));
	}

	public static Component legacyToComponent(String l) {
		return LegacyComponentSerializer.legacyAmpersand().deserialize(l);
	}

}
