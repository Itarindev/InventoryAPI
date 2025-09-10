package itarin.projects.inventory.model;

import itarin.projects.inventory.model.button.MenuButton;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;

import java.util.HashMap;
import java.util.Map;

public abstract class Menu {
    protected final String title;
    protected final int size;
    protected final Map<Integer, MenuButton> buttons = new HashMap<>();

    public Menu(String title, int size) {
        this.title = title;
        this.size = size;
    }

    public abstract void setup(Player player);

    public Inventory build(Player player) {
        Inventory inv = Bukkit.createInventory(null, size, title);
        setup(player);
        buttons.forEach((slot, btn) -> inv.setItem(slot, btn.getItem()));
        return inv;
    }

    public void handleClick(Player player, InventoryClickEvent e) {
        MenuButton button = buttons.get(e.getRawSlot());
        if (button != null) button.click(player);
    }

    public String getTitle() {
        return title;
    }
}
