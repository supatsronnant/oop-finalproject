/**
 * Item — สิ่งของในคลัง | ผู้รับผิดชอบ: สมาชิก 2
 * กฎ: ไม่มี setQuantity() — จำนวนเปลี่ยนได้ผ่าน Inventory เท่านั้น
 */
public class Item {
    private static int nextId = 1;

    private final int itemId;
    private final String itemName;
    private final String category;
    private int quantity;
    private final String unit;

    public Item(String itemName, String category, int quantity, String unit) {
        // TODO: name/category/unit ว่าง -> IAE; quantity < 0 -> IAE
        this.itemName = itemName;
        this.category = category;
        this.quantity = quantity;
        this.unit = unit;
        this.itemId = nextId++;
    }

    public int getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public String getUnit() { return unit; }

    /** package-private: เรียกจาก Inventory เท่านั้น */
    void increaseQuantity(int amount) {
        // TODO: amount <= 0 -> IAE
        quantity += amount;
    }

    /** package-private: เรียกจาก Inventory เท่านั้น */
    void decreaseQuantity(int amount) {
        // TODO: amount <= 0 หรือ amount > quantity -> IAE
        quantity -= amount;
    }

    @Override
    public String toString() {
        return "[I" + itemId + "] " + itemName + " (" + category + ") คงเหลือ " + quantity + " " + unit;
    }
}
