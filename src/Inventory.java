import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Inventory — จุดกลางเพียงจุดเดียวในการเพิ่ม/ลดสต็อก | ผู้รับผิดชอบ: สมาชิก 2
 */
public class Inventory {
    private final ArrayList<Item> items = new ArrayList<>();

    public Inventory() { }

    /** false ถ้า null หรือชื่อซ้ำ (ไม่สนตัวพิมพ์เล็ก/ใหญ่) */
    public boolean addItem(Item item) {
        if (item == null || findItemByName(item.getItemName()) != null) {
            return false;
        }
        items.add(item);
        return true;
    }

    public Item findItemById(int itemId) {
        for (Item item : items) {
            if (item.getItemId() == itemId) {
                return item;
            }
        }
        return null;
    }

    public Item findItemByName(String itemName) {
        if (itemName == null) {
            return null;
        }
        String target = itemName.trim();
        for (Item item : items) {
            if (item.getItemName().equalsIgnoreCase(target)) {
                return item;
            }
        }
        return null;
    }

    /** false ถ้าไม่พบ item หรือ amount <= 0 */
    public boolean addStock(int itemId, int amount) {
        Item item = findItemById(itemId);
        if (item == null || amount <= 0 || amount > Integer.MAX_VALUE - item.getQuantity()) {
            return false;
        }
        item.increaseQuantity(amount);
        return true;
    }

    /** false ถ้าไม่พบ, amount <= 0 หรือ amount > คงเหลือ (สต็อกไม่เปลี่ยน) */
    public boolean removeStock(int itemId, int amount) {
        if (!hasEnoughStock(itemId, amount)) {
            return false;
        }
        findItemById(itemId).decreaseQuantity(amount);
        return true;
    }

    public boolean hasEnoughStock(int itemId, int amount) {
        Item item = findItemById(itemId);
        return item != null && amount > 0 && item.getQuantity() >= amount;
    }

    /** -1 ถ้าไม่พบ */
    public int getStock(int itemId) {
        Item item = findItemById(itemId);
        return item == null ? -1 : item.getQuantity();
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void displayAllItems() {
        if (items.isEmpty()) {
            System.out.println("ยังไม่มีสิ่งของในคลัง");
            return;
        }
        System.out.println("--------------------------------------------------------");
        System.out.printf("%-5s %-16s %-14s %10s  %s%n", "ID", "ชื่อ", "หมวดหมู่", "คงเหลือ", "หน่วย");
        System.out.println("--------------------------------------------------------");
        for (Item item : items) {
            System.out.printf("%-5s %-16s %-14s %10d  %s%n",
                    "I" + item.getItemId(), item.getItemName(), item.getCategory(),
                    item.getQuantity(), item.getUnit());
        }
        System.out.println("--------------------------------------------------------");
    }
}
