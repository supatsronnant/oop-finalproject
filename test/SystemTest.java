import java.math.BigDecimal;
import java.util.ArrayList;

/**
 * ทดสอบ Test Case ขั้นต่ำตาม Project Brief หัวข้อ 12 (ไม่ใช่ส่วนหนึ่งของ 11 คลาสหลัก)
 * รัน: javac --release 17 -encoding UTF-8 -d out src/*.java test/SystemTest.java && java -cp out SystemTest
 */
public class SystemTest {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    private static boolean throwsIAE(Runnable action) {
        try {
            action.run();
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Item water = new Item("น้ำดื่ม", "เครื่องดื่ม", 0, "แพ็ก");
        inventory.addItem(water);
        ArrayList<Donor> donors = new ArrayList<>();
        ArrayList<Donation> donations = new ArrayList<>();

        // TC-01 เพิ่มผู้บริจาค
        Donor somchai = new Donor("สมชาย ใจดี", "0812345678", "somchai@example.com");
        donors.add(somchai);
        check("TC-01 เพิ่มผู้บริจาคข้อมูลถูกต้อง", donors.size() == 1 && somchai.getName().equals("สมชาย ใจดี"));
        check("TC-01b ปฏิเสธเบอร์โทรผิด", throwsIAE(() -> new Donor("ก", "12", "a@b.com")));
        check("TC-01c ปฏิเสธอีเมลผิด", throwsIAE(() -> new Donor("ก", "0811111111", "no-at-sign")));

        // TC-02 ค้นหาผู้บริจาค
        check("TC-02 ค้นหา ID ที่มีอยู่", Donor.findById(donors, somchai.getDonorId()) == somchai);
        check("TC-02b ค้นหา ID ที่ไม่มี -> null", Donor.findById(donors, 999) == null);

        // TC-03 บันทึกเงินบริจาค
        Donation money = new MoneyDonation(somchai, new BigDecimal("10000"));
        boolean moneyOk = money.processDonation(inventory);
        if (moneyOk) { somchai.addDonation(money); donations.add(money); }
        check("TC-03 บันทึกเงิน 10,000 และยอดรวมถูกต้อง",
                moneyOk && Donation.calculateTotalMoney(donations).compareTo(new BigDecimal("10000")) == 0);
        check("TC-03b เงินไม่เพิ่มสต็อก", water.getQuantity() == 0);
        check("TC-03c ปฏิเสธเงินติดลบ/ศูนย์", throwsIAE(() -> new MoneyDonation(somchai, BigDecimal.ZERO))
                && throwsIAE(() -> new MoneyDonation(somchai, new BigDecimal("-5"))));
        check("TC-03d ปฏิเสธทศนิยมเกิน 2 ตำแหน่ง", throwsIAE(() -> new MoneyDonation(somchai, new BigDecimal("1.005"))));

        // TC-04 บันทึกสิ่งของบริจาค (เพิ่มสต็อกครั้งเดียว)
        Donation itemDonation = new ItemDonation(somchai, water, 100);   // ใช้ตัวแปรชนิด Donation (polymorphism)
        boolean first = itemDonation.processDonation(inventory);
        boolean second = itemDonation.processDonation(inventory);
        check("TC-04 บริจาคน้ำ 100 -> สต็อก 100 (เพิ่มครั้งเดียว)", first && !second && water.getQuantity() == 100);
        check("TC-04b ปฏิเสธจำนวนสิ่งของ <= 0", throwsIAE(() -> new ItemDonation(somchai, water, 0)));

        // TC-05 เพิ่ม/ลดสต็อก
        Item food = new Item("อาหารแห้ง", "อาหาร", 50, "ชุด");
        inventory.addItem(food);
        boolean add = inventory.addStock(food.getItemId(), 10);
        boolean remove = inventory.removeStock(food.getItemId(), 20);
        check("TC-05 เพิ่ม 10 ลด 20 -> 40", add && remove && food.getQuantity() == 40);
        check("TC-05b ชื่อสิ่งของซ้ำถูกปฏิเสธ", !inventory.addItem(new Item("น้ำดื่ม", "x", 0, "ขวด")));
        check("TC-05c ค้นหาด้วยชื่อ", inventory.findItemByName("อาหารแห้ง") == food);

        // TC-06 ลดสต็อกเกินจำนวน
        check("TC-06 ลดเกินคงเหลือ -> ปฏิเสธ สต็อกไม่เปลี่ยน",
                !inventory.removeStock(food.getItemId(), 41) && food.getQuantity() == 40);
        check("TC-06b ลดด้วยจำนวนติดลบ -> ปฏิเสธ", !inventory.removeStock(food.getItemId(), -1) && food.getQuantity() == 40);

        // TC-07 เพิ่มพื้นที่
        ArrayList<FloodArea> areas = new ArrayList<>();
        FloodArea hatYai = new FloodArea("สงขลา", "หาดใหญ่", "หาดใหญ่", "high", 100);
        areas.add(hatYai);
        check("TC-07 เพิ่มและค้นหาพื้นที่ได้", FloodArea.findById(areas, hatYai.getAreaId()) == hatYai
                && hatYai.getSeverityLevel().equals("High"));
        check("TC-07b ปฏิเสธระดับความรุนแรงผิด", throwsIAE(() -> new FloodArea("ก", "ข", "ค", "Extreme", 10)));
        check("TC-07c ปฏิเสธช่องว่าง", throwsIAE(() -> new FloodArea(" ", "ข", "ค", "Low", 10)));

        Beneficiary somying = new Beneficiary("สมหญิง รักดี", "0898765432");
        check("TC-07d ลงทะเบียนผู้รับ", hatYai.addBeneficiary(somying) && !hatYai.addBeneficiary(somying));
        Beneficiary outsider = new Beneficiary("คนนอกพื้นที่", "0800000000");
        check("TC-07e ผู้รับที่ไม่ได้ลงทะเบียนสร้างรายการแจกไม่ได้",
                throwsIAE(() -> new Distribution(outsider, hatYai, water, 1)));

        // TC-08 แจกจ่าย (สต็อกพอ)
        ArrayList<Distribution> distributions = new ArrayList<>();
        Distribution d1 = new Distribution(somying, hatYai, water, 30);
        distributions.add(d1);
        boolean confirmed = d1.confirm(inventory);
        check("TC-08 แจกน้ำ 30 -> เหลือ 70, CONFIRMED",
                confirmed && water.getQuantity() == 70 && d1.getStatus().equals("CONFIRMED"));

        // TC-09 แจกจ่ายเกินสต็อก
        Distribution d2 = new Distribution(somying, hatYai, water, 500);
        distributions.add(d2);
        check("TC-09 แจกเกินสต็อก -> ปฏิเสธ สต็อกไม่เปลี่ยน ยัง PENDING",
                !d2.confirm(inventory) && water.getQuantity() == 70 && d2.getStatus().equals("PENDING"));

        // TC-10 ยืนยันรายการซ้ำ
        check("TC-10 ยืนยันซ้ำ -> ปฏิเสธ ไม่ตัดสต็อกซ้ำ", !d1.confirm(inventory) && water.getQuantity() == 70);
        check("TC-10b ค้นหารายการแจกจ่าย", Distribution.findById(distributions, d2.getDistributionId()) == d2);

        // OOP เพิ่มเติม
        Person p = somying;   // polymorphism ผ่านตัวแปรชนิด Person
        check("OOP getRole() override", p.getRole().equals("Beneficiary") && ((Person) somchai).getRole().equals("Donor"));
        check("OOP ประวัติผู้บริจาค 1 รายการ (Item ยังไม่ addDonation)", somchai.getDonations().size() == 1);
        check("OOP getDonations() แก้ไขจากภายนอกไม่ได้",
                throwsUnsupported(() -> somchai.getDonations().clear()));

        System.out.println();
        System.out.println("ผลรวม: ผ่าน " + passed + " / ไม่ผ่าน " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static boolean throwsUnsupported(Runnable action) {
        try {
            action.run();
            return false;
        } catch (UnsupportedOperationException e) {
            return true;
        }
    }
}
