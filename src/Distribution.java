import java.time.LocalDate;
import java.util.List;

/** Distribution — รายการแจกจ่าย (PENDING -> CONFIRMED) | ผู้รับผิดชอบ: สมาชิก 3 */
public class Distribution {
    private static int nextId = 1;

    private final int distributionId;
    private final Beneficiary beneficiary;
    private final FloodArea floodArea;
    private final Item item;
    private final int quantity;
    private final LocalDate distributionDate;
    private boolean confirmed;

    public Distribution(Beneficiary beneficiary, FloodArea floodArea, Item item, int quantity) {
        if (beneficiary == null || floodArea == null || item == null) {
            throw new IllegalArgumentException("ต้องระบุผู้รับ พื้นที่ และสิ่งของให้ครบ");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("จำนวนที่แจกต้องมากกว่า 0");
        }
        if (!floodArea.hasBeneficiary(beneficiary)) {
            throw new IllegalArgumentException("ผู้รับไม่ได้ลงทะเบียนในพื้นที่นี้");
        }
        this.beneficiary = beneficiary;
        this.floodArea = floodArea;
        this.item = item;
        this.quantity = quantity;
        this.distributionDate = LocalDate.now();
        this.confirmed = false;
        this.distributionId = nextId++;
    }

    public int getDistributionId() { return distributionId; }
    public Beneficiary getBeneficiary() { return beneficiary; }
    public FloodArea getFloodArea() { return floodArea; }
    public Item getItem() { return item; }
    public int getQuantity() { return quantity; }
    public LocalDate getDistributionDate() { return distributionDate; }
    public boolean isConfirmed() { return confirmed; }

    public String getStatus() { return confirmed ? "CONFIRMED" : "PENDING"; }

    /**
     * 1) confirmed แล้ว -> false (ไม่ตัดซ้ำ)
     * 2) inventory null หรือ !hasEnoughStock -> false (สต็อกไม่เปลี่ยน)
     * 3) removeStock สำเร็จ -> confirmed = true -> true
     */
    public boolean confirm(Inventory inventory) {
        if (confirmed || inventory == null) {
            return false;
        }
        if (!inventory.hasEnoughStock(item.getItemId(), quantity)) {
            return false;
        }
        if (!inventory.removeStock(item.getItemId(), quantity)) {
            return false;
        }
        confirmed = true;
        return true;
    }

    @Override
    public String toString() {
        return "[R" + distributionId + "] " + distributionDate + " | " + getStatus() + " | "
                + beneficiary.getName() + " | อ." + floodArea.getDistrict() + " จ." + floodArea.getProvince()
                + " | " + item.getItemName() + " " + quantity + " " + item.getUnit();
    }

    public static Distribution findById(List<Distribution> list, int id) {
        for (Distribution d : list) {
            if (d.getDistributionId() == id) {
                return d;
            }
        }
        return null;
    }
}
