import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Donor — ผู้บริจาค (extends Person) | ผู้รับผิดชอบ: สมาชิก 1 */
public class Donor extends Person {
    private static int nextId = 1;

    private final int donorId;
    private String email;
    private final ArrayList<Donation> donations = new ArrayList<>();

    public Donor(String name, String phone, String email) {
        super(name, phone);
        setEmail(email);
        this.donorId = nextId++;
    }

    public int getDonorId() { return donorId; }
    public String getEmail() { return email; }

    public final void setEmail(String email) {
        if (email == null || !email.trim().matches("[^@\\s]+@[^@\\s]+")) {
            throw new IllegalArgumentException("รูปแบบอีเมลไม่ถูกต้อง");
        }
        this.email = email.trim();
    }

    /** false ถ้า null, ซ้ำ หรือ donation ไม่ใช่ของผู้บริจาคคนนี้ */
    public boolean addDonation(Donation donation) {
        if (donation == null || donation.getDonor() != this || donations.contains(donation)) {
            return false;
        }
        donations.add(donation);
        return true;
    }

    public List<Donation> getDonations() {
        return Collections.unmodifiableList(donations);
    }

    public BigDecimal getTotalMoneyDonated() {
        return Donation.calculateTotalMoney(donations);
    }

    public void displayDonationHistory() {
        System.out.println("ประวัติการบริจาคของ " + getInfo());
        if (donations.isEmpty()) {
            System.out.println("  ยังไม่มีประวัติการบริจาค");
            return;
        }
        for (Donation donation : donations) {
            System.out.println("  " + donation);   // polymorphism: toString เรียก getDetails() ของคลาสลูก
        }
        System.out.println("  ยอดเงินบริจาครวม: " + Donation.formatMoney(getTotalMoneyDonated()) + " บาท");
    }

    @Override
    public String getRole() { return "Donor"; }

    @Override
    public String getInfo() {
        return "[D" + donorId + "] " + super.getInfo() + " | " + email;
    }

    /** คืน null ถ้าไม่พบ */
    public static Donor findById(List<Donor> donors, int id) {
        for (Donor donor : donors) {
            if (donor.getDonorId() == id) {
                return donor;
            }
        }
        return null;
    }
}
