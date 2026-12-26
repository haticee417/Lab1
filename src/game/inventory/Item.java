package game.inventory;

public class Item {
    private String name;
    private String genre;
    private int stockCount;
    private String serialCode;

    public Item(String name, String genre, int stockCount, String serialCode) {
        this.name = name;
        this.genre = genre;
        this.stockCount = stockCount;
        this.serialCode = serialCode;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public int getStockCount() {
        return stockCount;
    }

    // Erişim belirteci yazmadığımız için yalnızca aynı paketten çağrılabilir.
    String getSerialCode() {
        return serialCode;
    }

    private boolean isAvailable(int quantity) {
        return stockCount >= quantity;
    }

    public void sell(int quantity) {
        // Negatif miktar girilirse stok yanlışlıkla artmasın.
        if (quantity <= 0) {
            System.out.println("WARNING: Quantity must be positive.");
            return;
        }
        if (!isAvailable(quantity)) {
            System.out.println("WARNING: Not enough stock for " + name
                    + ". Requested: " + quantity + ", Available: " + stockCount);
            return;
        }
        stockCount -= quantity;
        System.out.println("Sold " + quantity + " copy/copies of " + name
                + ". Remaining stock: " + stockCount);
    }
}
