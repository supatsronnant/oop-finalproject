/**
 * Person — คลาสแม่ (abstract) ของ Donor และ Beneficiary | ผู้รับผิดชอบ: สมาชิก 1
 */
public abstract class Person {
    private String name;
    private String phone;

    protected Person(String name, String phone) {
        setName(name);
        setPhone(phone);
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }

    public final void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("ชื่อห้ามว่าง");
        }
        this.name = name.trim();
    }

    public final void setPhone(String phone) {
        if (phone == null || !phone.trim().matches("\\d{9,10}")) {
            throw new IllegalArgumentException("เบอร์โทรต้องเป็นตัวเลข 9-10 หลัก");
        }
        this.phone = phone.trim();
    }

    /** Donor -> "Donor", Beneficiary -> "Beneficiary" */
    public abstract String getRole();

    public String getInfo() {
        return name + " | " + phone;
    }

    @Override
    public String toString() {
        return getRole() + ": " + getInfo();
    }
}
