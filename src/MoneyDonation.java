import java.math.BigDecimal;
import java.math.RoundingMode;

/** MoneyDonation — บริจาคเงิน (ไม่เพิ่มสต็อก) | ผู้รับผิดชอบ: สมาชิก 1 */
public class MoneyDonation extends Donation {
    private final BigDecimal amount;

    public MoneyDonation(Donor donor, BigDecimal amount) {
        super(validate(donor, amount));   // ตรวจก่อน super เพื่อไม่ให้ค่าผิดเสียเลข ID
        this.amount = amount.setScale(2, RoundingMode.UNNECESSARY);
    }

    private static Donor validate(Donor donor, BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("จำนวนเงินต้องมากกว่า 0");
        }
        if (amount.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("จำนวนเงินทศนิยมได้ไม่เกิน 2 ตำแหน่ง");
        }
        return donor;
    }

    public BigDecimal getAmount() { return amount; }

    @Override
    public boolean processDonation(Inventory inventory) {
        if (isProcessed()) {
            return false;            // บันทึกซ้ำไม่ได้
        }
        markProcessed();             // BR-1: เงินไม่แตะสต็อก
        return true;
    }

    @Override
    public String getDonationType() { return "MONEY"; }

    @Override
    public String getDetails() {
        return formatMoney(amount) + " บาท";
    }

    @Override
    public BigDecimal getMoneyAmount() { return amount; }
}
