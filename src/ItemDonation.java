import java.math.BigDecimal;

/** ItemDonation — บริจาคสิ่งของ (เพิ่มสต็อกผ่าน Inventory ครั้งเดียว) | ผู้รับผิดชอบ: สมาชิก 1 */
public class ItemDonation extends Donation {
    private final Item item;
    private final int quantity;

    public ItemDonation(Donor donor, Item item, int quantity) {
        super(donor);
        // TODO: item null หรือ quantity <= 0 -> throw IllegalArgumentException
        this.item = item;
        this.quantity = quantity;
    }

    public Item getItem() { return item; }
    public int getQuantity() { return quantity; }

    @Override
    public boolean processDonation(Inventory inventory) {
        // TODO: processed แล้ว หรือ inventory == null -> false
        //       boolean ok = inventory.addStock(item.getItemId(), quantity);
        //       if (ok) markProcessed(); return ok;
        return false;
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
