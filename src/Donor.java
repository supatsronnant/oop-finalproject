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

    public void setEmail(String email) {
        // TODO: null/ว่าง หรือไม่มี '@' -> throw IllegalArgumentException
        this.email = email;
    }

    /** false ถ้า null, ซ้ำ หรือ donation ไม่ใช่ของผู้บริจาคคนนี้ */
    public boolean addDonation(Donation donation) {
        // TODO
        return false;
    }

    public List<Donation> getDonations() {
        return Collections.unmodifiableList(donations);
    }

    public BigDecimal getTotalMoneyDonated() {
        return Donation.calculateTotalMoney(donations);
    }

    public void displayDonationHistory() {
        // TODO: พิมพ์ทุก donation หรือ "ยังไม่มีประวัติการบริจาค"
    }

    @Override
    public String getRole() { return "Donor"; }

    @Override
    public String getInfo() {
        // TODO: "[D1] ชื่อ | เบอร์ | อีเมล"
        return "[D" + donorId + "] " + super.getInfo();
    }

    /** คืน null ถ้าไม่พบ */
    public static Donor findById(List<Donor> donors, int id) {
        // TODO
        return null;
    }
}
