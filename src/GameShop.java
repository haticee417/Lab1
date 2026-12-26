import game.inventory.Item;
import game.inventory.Inventory;

public class GameShop {
    public static void main(String[] args) {
        Inventory shop = new Inventory();
        Item racer = new Item("Galaxy Racer", "Racing", 12, "GR-4421");
        Item shadow = new Item("Shadow Realm", "RPG", 5, "SR-8873");
        Item pixel = new Item("Pixel Legends", "Strategy", 3, "PL-0091");

        shop.addItem(racer);
        shop.addItem(shadow);
        shop.addItem(pixel);
        shop.displayAll();
        System.out.println();

        // İlk satış başarılı olur. İkinci satışta stok yetersiz kalır.
        racer.sell(4);
        shadow.sell(6);
        System.out.println();

        shop.displayAll();
        System.out.println();
        shop.auditSerialCodes();

        // GameShop, game.inventory paketinin dışında olduğu için bu satır derlenmez.
        // System.out.println(racer.getSerialCode());
    }
}
