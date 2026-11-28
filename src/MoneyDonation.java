import java.math.BigDecimal;

/** MoneyDonation — บริจาคเงิน (ไม่เพิ่มสต็อก) | ผู้รับผิดชอบ: สมาชิก 1 */
public class MoneyDonation extends Donation {
    private final BigDecimal amount;

    public MoneyDonation(Donor donor, BigDecimal amount) {
        super(donor);
        // TODO: amount null หรือ <= 0 -> throw IllegalArgumentException; setScale(2)
        this.amount = amount;
    }

    public BigDecimal getAmount() { return amount; }

    @Override
    public boolean processDonation(Inventory inventory) {
        // TODO: ถ้า isProcessed() -> false; ไม่เรียก inventory; markProcessed(); return true
        return false;
    }

    @Override
    public String getDonationType() { return "MONEY"; }

    @Override
    public String getDetails() {
        // TODO: เช่น "10,000.00 บาท"
        return amount + " บาท";
    }

    @Override
    public BigDecimal getMoneyAmount() { return amount; }
}
