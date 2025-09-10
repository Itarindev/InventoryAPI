package itarin.projects.inventory.model.button;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.function.Consumer;

public class MenuButton {
    private final ItemStack item;
    private final Consumer<Player> action;

    public MenuButton(ItemStack item, Consumer<Player> action) {
        this.item = item;
        this.action = action;
    }

    public ItemStack getItem() {
        return item;
    }

    public void click(Player player) {
        if (action != null) action.accept(player);
    }
}
