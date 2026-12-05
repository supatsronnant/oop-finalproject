import java.math.BigDecimal;

/** ItemDonation — บริจาคสิ่งของ (เพิ่มสต็อกผ่าน Inventory ครั้งเดียว) | ผู้รับผิดชอบ: สมาชิก 1 */
public class ItemDonation extends Donation {
    private final Item item;
    private final int quantity;

    public ItemDonation(Donor donor, Item item, int quantity) {
        super(validate(donor, item, quantity));   // ตรวจก่อน super เพื่อไม่ให้ค่าผิดเสียเลข ID
        this.item = item;
        this.quantity = quantity;
    }

    private static Donor validate(Donor donor, Item item, int quantity) {
        if (item == null) {
            throw new IllegalArgumentException("ต้องเลือกสิ่งของ");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("จำนวนสิ่งของต้องมากกว่า 0");
        }
        return donor;
    }

    public Item getItem() { return item; }
    public int getQuantity() { return quantity; }

    @Override
    public boolean processDonation(Inventory inventory) {
        if (isProcessed() || inventory == null) {
            return false;            // BR-2: เพิ่มสต็อกได้ครั้งเดียว
        }
        boolean ok = inventory.addStock(item.getItemId(), quantity);
        if (ok) {
            markProcessed();
        }
        return ok;
    }

    @Override
    public String getDonationType() { return "ITEM"; }

    @Override
    public String getDetails() {
        return item.getItemName() + " " + quantity + " " + item.getUnit();
    }

    @Override
    public BigDecimal getMoneyAmount() { return BigDecimal.ZERO; }
}
