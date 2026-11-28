import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Donation — abstract class ของการบริจาค | ผู้รับผิดชอบ: สมาชิก 1 */
public abstract class Donation {
    private static int nextId = 1;

    private final int donationId;
    private final Donor donor;
    private final LocalDate donationDate;
    private boolean processed;

    protected Donation(Donor donor) {
        if (donor == null) {
            throw new IllegalArgumentException("ต้องระบุผู้บริจาค");
        }
        this.donor = donor;
        this.donationDate = LocalDate.now();
        this.processed = false;
        this.donationId = nextId++;
    }

    public int getDonationId() { return donationId; }
    public Donor getDonor() { return donor; }
    public LocalDate getDonationDate() { return donationDate; }
    public boolean isProcessed() { return processed; }

    protected void markProcessed() { this.processed = true; }

    /** Polymorphism: Money ไม่แตะสต็อก, Item เพิ่มสต็อกผ่าน Inventory ครั้งเดียว */
    public abstract boolean processDonation(Inventory inventory);

    /** "MONEY" หรือ "ITEM" */
    public abstract String getDonationType();

    public abstract String getDetails();

    /** Money -> amount, Item -> BigDecimal.ZERO */
    public abstract BigDecimal getMoneyAmount();

    @Override
    public String toString() {
        return "[#" + donationId + "] " + donationDate + " | " + getDonationType()
                + " | " + donor.getName() + " | " + getDetails();
    }

    /** รวมเงินเฉพาะรายการที่ processed แล้ว */
    public static BigDecimal calculateTotalMoney(List<Donation> donations) {
        // TODO: วนลูปบวก getMoneyAmount() ของรายการที่ isProcessed()
        return BigDecimal.ZERO;
    }
}
