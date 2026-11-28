import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Inventory — จุดกลางเพียงจุดเดียวในการเพิ่ม/ลดสต็อก | ผู้รับผิดชอบ: สมาชิก 2
 * (ต้องเสร็จเช้า 5 ธ.ค. เพราะ ItemDonation และ Distribution เรียกใช้)
 */
public class Inventory {
    private final ArrayList<Item> items = new ArrayList<>();

    public Inventory() { }

    /** false ถ้า null หรือชื่อซ้ำ (ignore case) */
    public boolean addItem(Item item) {
        // TODO
        return false;
    }

    public Item findItemById(int itemId) {
        // TODO
        return null;
    }

    public Item findItemByName(String itemName) {
        // TODO: equalsIgnoreCase
        return null;
    }

    /** false ถ้าไม่พบ item หรือ amount <= 0 */
    public boolean addStock(int itemId, int amount) {
        // TODO: item.increaseQuantity(amount)
        return false;
    }

    /** false ถ้าไม่พบ, amount <= 0 หรือ amount > คงเหลือ (สต็อกต้องไม่เปลี่ยน) */
    public boolean removeStock(int itemId, int amount) {
        // TODO: item.decreaseQuantity(amount)
        return false;
    }

    public boolean hasEnoughStock(int itemId, int amount) {
        // TODO
        return false;
    }

    /** -1 ถ้าไม่พบ */
    public int getStock(int itemId) {
        // TODO
        return -1;
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void displayAllItems() {
        // TODO: แสดงตาราง หรือ "ยังไม่มีสิ่งของในคลัง"
    }
}
