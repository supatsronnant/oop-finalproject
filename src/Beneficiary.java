/** Beneficiary — ผู้รับความช่วยเหลือ (extends Person) | ผู้รับผิดชอบ: สมาชิก 3 */
public class Beneficiary extends Person {
    private static int nextId = 1;

    private final int beneficiaryId;

    public Beneficiary(String name, String phone) {
        super(name, phone);
        this.beneficiaryId = nextId++;
    }

    public int getBeneficiaryId() { return beneficiaryId; }

    @Override
    public String getRole() { return "Beneficiary"; }

    @Override
    public String getInfo() {
        return "[B" + beneficiaryId + "] " + super.getInfo();
    }
}
