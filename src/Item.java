/**
 * Item — สิ่งของในคลัง | ผู้รับผิดชอบ: สมาชิก 2
 * Encapsulation: ไม่มี setQuantity() — จำนวนเปลี่ยนได้ผ่าน Inventory เท่านั้น
 */
public class Item {
    private static int nextId = 1;

    private final int itemId;
    private final String itemName;
    private final String category;
    private int quantity;
    private final String unit;

    public Item(String itemName, String category, int quantity, String unit) {
        this.itemName = requireText(itemName, "ชื่อสิ่งของ");
        this.category = requireText(category, "หมวดหมู่");
        this.unit = requireText(unit, "หน่วย");
        if (quantity < 0) {
            throw new IllegalArgumentException("จำนวนเริ่มต้นห้ามติดลบ");
        }
        this.quantity = quantity;
        this.itemId = nextId++;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + "ห้ามว่าง");
        }
        return value.trim();
    }

    public int getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public String getUnit() { return unit; }

    /** package-private: เรียกจาก Inventory เท่านั้น */
    void increaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("จำนวนที่เพิ่มต้องมากกว่า 0");
        }
        if (amount > Integer.MAX_VALUE - quantity) {
            throw new IllegalArgumentException("จำนวนสต็อกเกินขีดจำกัด");
        }
        quantity += amount;
    }

    /** package-private: เรียกจาก Inventory เท่านั้น */
    void decreaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("จำนวนที่ลดต้องมากกว่า 0");
        }
        if (amount > quantity) {
            throw new IllegalArgumentException("ลดเกินจำนวนคงเหลือ");
        }
        quantity -= amount;
    }

    @Override
    public String toString() {
        return "[I" + itemId + "] " + itemName + " (" + category + ") คงเหลือ " + quantity + " " + unit;
    }
}
