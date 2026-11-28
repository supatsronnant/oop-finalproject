import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main — จุดเริ่มโปรแกรมและเมนูหลัก
 * ผู้รวมระบบ: main(), seedDemoData(), input helpers
 * สมาชิก 1: donorMenu(), donationMenu(), recordDonation()
 * สมาชิก 2: inventoryMenu()
 * สมาชิก 3: floodAreaMenu(), distributionMenu()
 * กติกา: แก้เฉพาะเมธอดของตัวเอง เพื่อไม่ให้ git merge ชนกัน
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Donor> donors = new ArrayList<>();
    private static final ArrayList<Donation> donations = new ArrayList<>();
    private static final Inventory inventory = new Inventory();
    private static final ArrayList<FloodArea> floodAreas = new ArrayList<>();
    private static final ArrayList<Distribution> distributions = new ArrayList<>();

    public static void main(String[] args) {
        seedDemoData();
        while (true) {
            System.out.println();
            System.out.println("========================================");
            System.out.println("     FLOOD RELIEF FOUNDATION SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Donor Management");
            System.out.println("2. Donation Management");
            System.out.println("3. Inventory Management");
            System.out.println("4. Flood Area Management");
            System.out.println("5. Relief Distribution");
            System.out.println("0. Exit");
            System.out.println("========================================");
            int choice = readInt("Please select menu: ");
            switch (choice) {
                case 1: donorMenu(); break;
                case 2: donationMenu(); break;
                case 3: inventoryMenu(); break;
                case 4: floodAreaMenu(); break;
                case 5: distributionMenu(); break;
                case 0:
                    System.out.println("ขอบคุณที่ใช้งานระบบ");
                    return;
                default:
                    System.out.println("กรุณาเลือก 0-5");
            }
        }
    }

    // ===================== ผู้รวมระบบ =====================
    private static void seedDemoData() {
        // TODO (6 ธ.ค.): ข้อมูลสมมติตามเอกสารหัวข้อ 10
        // Item น้ำดื่ม 0 แพ็ก, อาหารแห้ง 50 ชุด, ยาสามัญ 30 กล่อง
        // Donor สมชาย ใจดี -> MoneyDonation 10,000 + ItemDonation น้ำดื่ม 100 (สต็อกน้ำ = 100)
        // FloodArea สงขลา/หาดใหญ่/หาดใหญ่, High, 100 คน
    }

    // ===================== สมาชิก 1 =====================
    private static void donorMenu() {
        // TODO: 1 เพิ่มผู้บริจาค 2 ค้นหาด้วย ID 3 แสดงรายชื่อ 4 ดูประวัติการบริจาค 0 กลับ
        System.out.println("(ยังไม่เปิดใช้งาน)");
    }

    private static void donationMenu() {
        // TODO: 1 บริจาคเงิน 2 บริจาคสิ่งของ 3 ยอดเงินรวม 4 ประวัติทั้งหมด 0 กลับ
        System.out.println("(ยังไม่เปิดใช้งาน)");
    }

    /** ทั้ง Money/Item ผ่านทางเดียวกัน (polymorphism) */
    private static boolean recordDonation(Donation donation) {
        if (donation.processDonation(inventory)) {
            donation.getDonor().addDonation(donation);
            donations.add(donation);
            return true;
        }
        return false;
    }

    // ===================== สมาชิก 2 =====================
    private static void inventoryMenu() {
        // TODO: 1 เพิ่มสิ่งของ 2 ค้นหา 3 เพิ่มสต็อก 4 ลดสต็อก 5 แสดงคงเหลือ 0 กลับ
        System.out.println("(ยังไม่เปิดใช้งาน)");
    }

    // ===================== สมาชิก 3 =====================
    private static void floodAreaMenu() {
        // TODO: 1 เพิ่มพื้นที่ 2 ค้นหา 3 แสดงทั้งหมด 4 อัปเดตระดับ/จำนวนผู้ประสบภัย 0 กลับ
        System.out.println("(ยังไม่เปิดใช้งาน)");
    }

    private static void distributionMenu() {
        // TODO: 1 เพิ่มผู้รับ 2 สร้างรายการแจกจ่าย(+ถามยืนยัน) 3 ยืนยันรายการ PENDING 4 ประวัติ 0 กลับ
        System.out.println("(ยังไม่เปิดใช้งาน)");
    }

    // ===================== Input helpers (ใช้ร่วมกัน) =====================
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("กรุณากรอกตัวเลขจำนวนเต็ม");
            }
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) return value;
            System.out.println("ต้องมากกว่า 0");
        }
    }

    private static int readNonNegativeInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value >= 0) return value;
            System.out.println("ห้ามติดลบ");
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.println("ห้ามเว้นว่าง");
        }
    }

    private static BigDecimal readPositiveMoney(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().replace(",", "");
            try {
                BigDecimal value = new BigDecimal(line);
                if (value.signum() > 0 && value.scale() <= 2) return value;
                System.out.println("จำนวนเงินต้องมากกว่า 0 และทศนิยมไม่เกิน 2 ตำแหน่ง");
            } catch (NumberFormatException e) {
                System.out.println("กรุณากรอกจำนวนเงินเป็นตัวเลข");
            }
        }
    }

    private static boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String line = scanner.nextLine().trim().toLowerCase();
            if (line.equals("y")) return true;
            if (line.equals("n")) return false;
            System.out.println("กรุณาตอบ y หรือ n");
        }
    }
}
