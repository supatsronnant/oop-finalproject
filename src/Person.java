/**
 * Person — คลาสแม่ (abstract) ของ Donor และ Beneficiary
 * ผู้รับผิดชอบ: สมาชิก 1 (ทำให้เสร็จ 4 ธ.ค. เพราะสมาชิก 3 ใช้ด้วย)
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

    public void setName(String name) {
        // TODO: null/ว่าง -> throw new IllegalArgumentException("ชื่อห้ามว่าง")
        this.name = name;
    }

    public void setPhone(String phone) {
        // TODO: ต้องตรงกับ "\\d{9,10}" ไม่งั้น throw IllegalArgumentException
        this.phone = phone;
    }

    /** Donor -> "Donor", Beneficiary -> "Beneficiary" */
    public abstract String getRole();

    public String getInfo() {
        return name + " (" + phone + ")";
    }

    @Override
    public String toString() {
        return getRole() + ": " + getInfo();
    }
}
