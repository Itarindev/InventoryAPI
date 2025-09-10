package itarin.projects.inventory.manager;

import itarin.projects.inventory.InventoryAPI;
import itarin.projects.inventory.model.Menu;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MenuManager implements Listener {

    private static final Map<UUID, Menu> openMenus = new HashMap<>();

    public MenuManager(InventoryAPI plugin) {
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    public static void openMenu(Player player, Menu menu) {
        openMenus.put(player.getUniqueId(), menu);
        player.openInventory(menu.build(player));
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {
        if (!(e.getWhoClicked() instanceof Player)) return;

        Player player = (Player)e.getWhoClicked();

        Menu menu = openMenus.get(player.getUniqueId());
        if (menu == null) return;
        if (!e.getView().getTitle().equals(menu.getTitle())) return;

        e.setCancelled(true);
        menu.handleClick(player, e);
    }

    @EventHandler
    public void onClose(InventoryCloseEvent e) {
        openMenus.remove(e.getPlayer().getUniqueId());
    }
}
