package itarin.projects.inventory.inventories;

import itarin.projects.inventory.manager.MenuManager;
import itarin.projects.inventory.model.Menu;
import itarin.projects.inventory.model.button.MenuButton;
import itarin.projects.inventory.utils.ItemBuilder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public abstract class PagedMenu extends Menu {
    protected int page = 0;

    public PagedMenu(String title, int size) {
        super(title, size);
    }

    protected abstract List<ItemStack> getItems(Player player);

    protected abstract List<Integer> getItemSlots();

    @Override
    public void setup(Player player) {
        buttons.clear();

        List<ItemStack> items = getItems(player);
        List<Integer> slots = getItemSlots();

        int start = page * slots.size();
        int end = Math.min(start + slots.size(), items.size());

        for (int i = start, slotIndex = 0; i < end; i++, slotIndex++) {
            int slot = slots.get(slotIndex);
            ItemStack item = items.get(i);
            buttons.put(slot, new MenuButton(item, p -> onItemClick(p, item)));
        }

        // navegação
        if (page > 0) {
            buttons.put(size - 9, new MenuButton(
                new ItemBuilder(Material.ARROW).setName("&eAnterior").build(),
                p -> { page--; MenuManager.openMenu(p, this); }
            ));
        }

        if (end < items.size()) {
            buttons.put(size - 1, new MenuButton(
                new ItemBuilder(Material.ARROW).setName("&ePróxima").build(),
                p -> { page++; MenuManager.openMenu(p, this); }
            ));
        }
    }

    protected void onItemClick(Player player, ItemStack item) {
        player.sendMessage("§aVocê clicou em " + item.getType());
    }
}
