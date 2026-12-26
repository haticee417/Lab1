package game.inventory;

public class Inventory {
    private Item[] items;
    private int count;

    public Inventory() {
        items = new Item[10];
        count = 0;
    }

    public void addItem(Item item) {
        if (item == null) {
            return;
        }
        if (count == items.length) {
            System.out.println("WARNING: Inventory is full.");
            return;
        }
        items[count] = item;
        count++;
    }

    public void displayAll() {
        System.out.println("--- Inventory Listing ---");
        // Dizinin sadece dolu kısmını geziyoruz.
        for (int i = 0; i < count; i++) {
            Item item = items[i];
            System.out.printf("%-15s | %-8s | Stock: %d%n",
                    item.getName(), item.getGenre(), item.getStockCount());
        }
    }

    public void auditSerialCodes() {
        System.out.println("--- Serial Code Audit ---");
        // Item ve Inventory aynı pakette olduğu için seri koduna erişebiliriz.
        for (int i = 0; i < count; i++) {
            System.out.printf("%-15s -> %s%n", items[i].getName(), items[i].getSerialCode());
        }
    }
}
