import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main — จุดเริ่มโปรแกรมและเมนูหลัก
 * ผู้รวมระบบ: main(), seedDemoData(), input helpers
 * สมาชิก 1: donorMenu(), donationMenu(), recordDonation()
 * สมาชิก 2: inventoryMenu()
 * สมาชิก 3: floodAreaMenu(), distributionMenu(), confirmDistribution()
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
    /** ข้อมูลสมมติตาม Project Brief หัวข้อ 10 (น้ำดื่มเริ่ม 0 แล้วให้การบริจาคเป็นตัวเพิ่ม) */
    private static void seedDemoData() {
        Item water = new Item("น้ำดื่ม", "เครื่องดื่ม", 0, "แพ็ก");
        inventory.addItem(water);
        inventory.addItem(new Item("อาหารแห้ง", "อาหาร", 50, "ชุด"));
        inventory.addItem(new Item("ยาสามัญ", "ยา", 30, "กล่อง"));

        Donor somchai = new Donor("สมชาย ใจดี", "0812345678", "somchai@example.com");
        donors.add(somchai);
        recordDonation(new MoneyDonation(somchai, new BigDecimal("10000")));
        recordDonation(new ItemDonation(somchai, water, 100));

        FloodArea hatYai = new FloodArea("สงขลา", "หาดใหญ่", "หาดใหญ่", "High", 100);
        floodAreas.add(hatYai);
        hatYai.addBeneficiary(new Beneficiary("สมหญิง รักดี", "0898765432"));

        System.out.println("(โหลดข้อมูลตัวอย่างแล้ว: ผู้บริจาค 1 คน, สิ่งของ 3 รายการ, พื้นที่ 1 แห่ง — ข้อมูลสมมติ)");
    }

    // ===================== สมาชิก 1: Donor =====================
    private static void donorMenu() {
        while (true) {
            System.out.println();
            System.out.println("--- 1. Donor Management ---");
            System.out.println("1. เพิ่มผู้บริจาค");
            System.out.println("2. ค้นหาผู้บริจาคด้วย ID");
            System.out.println("3. แสดงรายชื่อผู้บริจาค");
            System.out.println("4. ดูประวัติการบริจาค");
            System.out.println("0. กลับเมนูหลัก");
            int choice = readInt("เลือก: ");
            switch (choice) {
                case 1: {
                    String name = readNonEmpty("ชื่อ-นามสกุล: ");
                    String phone = readPhone();
                    String email = readEmail();
                    try {
                        Donor donor = new Donor(name, phone, email);
                        donors.add(donor);
                        System.out.println("เพิ่มผู้บริจาคสำเร็จ: " + donor.getInfo());
                    } catch (IllegalArgumentException e) {
                        System.out.println("เพิ่มไม่สำเร็จ: " + e.getMessage());
                    }
                    break;
                }
                case 2: {
                    Donor donor = Donor.findById(donors, readInt("Donor ID: "));
                    System.out.println(donor == null ? "ไม่พบผู้บริจาค ID นี้" : donor.getInfo());
                    break;
                }
                case 3:
                    if (donors.isEmpty()) {
                        System.out.println("ยังไม่มีผู้บริจาค");
                    }
                    for (Donor donor : donors) {
                        System.out.println(donor.getInfo());
                    }
                    break;
                case 4: {
                    Donor donor = Donor.findById(donors, readInt("Donor ID: "));
                    if (donor == null) {
                        System.out.println("ไม่พบผู้บริจาค ID นี้");
                    } else {
                        donor.displayDonationHistory();
                    }
                    break;
                }
                case 0:
                    return;
                default:
                    System.out.println("กรุณาเลือก 0-4");
            }
        }
    }

    // ===================== สมาชิก 1: Donation =====================
    private static void donationMenu() {
        while (true) {
            System.out.println();
            System.out.println("--- 2. Donation Management ---");
            System.out.println("1. บันทึกการบริจาคเงิน");
            System.out.println("2. บันทึกการบริจาคสิ่งของ");
            System.out.println("3. คำนวณยอดเงินบริจาครวม");
            System.out.println("4. แสดงประวัติการบริจาคทั้งหมด");
            System.out.println("0. กลับเมนูหลัก");
            int choice = readInt("เลือก: ");
            switch (choice) {
                case 1: {
                    Donor donor = Donor.findById(donors, readInt("Donor ID: "));
                    if (donor == null) {
                        System.out.println("ไม่พบผู้บริจาค ID นี้ (เพิ่มผู้บริจาคที่เมนู 1 ก่อน)");
                        break;
                    }
                    BigDecimal amount = readPositiveMoney("จำนวนเงิน (บาท): ");
                    Donation donation = new MoneyDonation(donor, amount);
                    if (recordDonation(donation)) {
                        System.out.println("บันทึกสำเร็จ " + donation);
                    } else {
                        System.out.println("บันทึกไม่สำเร็จ");
                    }
                    break;
                }
                case 2: {
                    Donor donor = Donor.findById(donors, readInt("Donor ID: "));
                    if (donor == null) {
                        System.out.println("ไม่พบผู้บริจาค ID นี้ (เพิ่มผู้บริจาคที่เมนู 1 ก่อน)");
                        break;
                    }
                    inventory.displayAllItems();
                    Item item = inventory.findItemById(readInt("Item ID (ตัวเลขหลัง I): "));
                    if (item == null) {
                        System.out.println("ไม่พบสิ่งของ ID นี้ (เพิ่มสิ่งของที่เมนู 3 ก่อน)");
                        break;
                    }
                    int quantity = readPositiveInt("จำนวน (" + item.getUnit() + "): ");
                    Donation donation = new ItemDonation(donor, item, quantity);
                    if (recordDonation(donation)) {
                        System.out.println("บันทึกสำเร็จ " + donation);
                        System.out.println("สต็อก" + item.getItemName() + "คงเหลือ " + item.getQuantity() + " " + item.getUnit());
                    } else {
                        System.out.println("บันทึกไม่สำเร็จ สต็อกไม่เปลี่ยน");
                    }
                    break;
                }
                case 3:
                    System.out.println("ยอดเงินบริจาครวม: "
                            + Donation.formatMoney(Donation.calculateTotalMoney(donations)) + " บาท");
                    break;
                case 4:
                    if (donations.isEmpty()) {
                        System.out.println("ยังไม่มีการบริจาค");
                    }
                    for (Donation donation : donations) {
                        System.out.println(donation);
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("กรุณาเลือก 0-4");
            }
        }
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

    // ===================== สมาชิก 2: Inventory =====================
    private static void inventoryMenu() {
        while (true) {
            System.out.println();
            System.out.println("--- 3. Inventory Management ---");
            System.out.println("1. เพิ่มสิ่งของ");
            System.out.println("2. ค้นหาสิ่งของ (ID หรือชื่อ)");
            System.out.println("3. เพิ่มสต็อก");
            System.out.println("4. ลดสต็อก");
            System.out.println("5. แสดงรายการและจำนวนคงเหลือ");
            System.out.println("0. กลับเมนูหลัก");
            int choice = readInt("เลือก: ");
            switch (choice) {
                case 1: {
                    String name = readNonEmpty("ชื่อสิ่งของ: ");
                    String category = readNonEmpty("หมวดหมู่: ");
                    int quantity = readNonNegativeInt("จำนวนเริ่มต้น: ");
                    String unit = readNonEmpty("หน่วย: ");
                    Item item = new Item(name, category, quantity, unit);
                    if (inventory.addItem(item)) {
                        System.out.println("เพิ่มสำเร็จ " + item);
                    } else {
                        System.out.println("เพิ่มไม่สำเร็จ: มีสิ่งของชื่อนี้อยู่แล้ว");
                    }
                    break;
                }
                case 2: {
                    String keyword = readNonEmpty("ID หรือชื่อสิ่งของ: ");
                    Item item = keyword.matches("[Ii]?\\d+")
                            ? inventory.findItemById(Integer.parseInt(keyword.replaceAll("[Ii]", "")))
                            : inventory.findItemByName(keyword);
                    System.out.println(item == null ? "ไม่พบสิ่งของ" : item.toString());
                    break;
                }
                case 3: {
                    int itemId = readInt("Item ID: ");
                    int amount = readPositiveInt("จำนวนที่เพิ่ม: ");
                    if (inventory.addStock(itemId, amount)) {
                        System.out.println("เพิ่มสต็อกสำเร็จ " + inventory.findItemById(itemId));
                    } else {
                        System.out.println("ไม่สำเร็จ: ไม่พบสิ่งของ ID นี้");
                    }
                    break;
                }
                case 4: {
                    int itemId = readInt("Item ID: ");
                    Item item = inventory.findItemById(itemId);
                    if (item == null) {
                        System.out.println("ไม่สำเร็จ: ไม่พบสิ่งของ ID นี้");
                        break;
                    }
                    int amount = readPositiveInt("จำนวนที่ลด: ");
                    if (inventory.removeStock(itemId, amount)) {
                        System.out.println("ลดสต็อกสำเร็จ " + item);
                    } else {
                        System.out.println("ปฏิเสธ: ลดเกินจำนวนคงเหลือ (" + item.getQuantity() + " "
                                + item.getUnit() + ") สต็อกไม่เปลี่ยน");
                    }
                    break;
                }
                case 5:
                    inventory.displayAllItems();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("กรุณาเลือก 0-5");
            }
        }
    }

    // ===================== สมาชิก 3: Flood Area =====================
    private static void floodAreaMenu() {
        while (true) {
            System.out.println();
            System.out.println("--- 4. Flood Area Management ---");
            System.out.println("1. เพิ่มพื้นที่ประสบภัย");
            System.out.println("2. ค้นหาพื้นที่ด้วย ID");
            System.out.println("3. แสดงพื้นที่ทั้งหมด");
            System.out.println("4. อัปเดตระดับความรุนแรง/จำนวนผู้ประสบภัย");
            System.out.println("0. กลับเมนูหลัก");
            int choice = readInt("เลือก: ");
            switch (choice) {
                case 1: {
                    String province = readNonEmpty("จังหวัด: ");
                    String district = readNonEmpty("อำเภอ: ");
                    String subdistrict = readNonEmpty("ตำบล: ");
                    String severity = readSeverity();
                    int victims = readNonNegativeInt("จำนวนผู้ประสบภัย (คน): ");
                    FloodArea area = new FloodArea(province, district, subdistrict, severity, victims);
                    floodAreas.add(area);
                    System.out.println("เพิ่มสำเร็จ " + area);
                    break;
                }
                case 2: {
                    FloodArea area = FloodArea.findById(floodAreas, readInt("Area ID: "));
                    if (area == null) {
                        System.out.println("ไม่พบพื้นที่ ID นี้");
                    } else {
                        System.out.println(area);
                        area.displayBeneficiaries();
                    }
                    break;
                }
                case 3:
                    if (floodAreas.isEmpty()) {
                        System.out.println("ยังไม่มีพื้นที่");
                    }
                    for (FloodArea area : floodAreas) {
                        System.out.println(area);
                    }
                    break;
                case 4: {
                    FloodArea area = FloodArea.findById(floodAreas, readInt("Area ID: "));
                    if (area == null) {
                        System.out.println("ไม่พบพื้นที่ ID นี้");
                        break;
                    }
                    System.out.println(area);
                    area.setSeverityLevel(readSeverity());
                    try {
                        area.setNumberOfVictims(readNonNegativeInt("จำนวนผู้ประสบภัยใหม่ (คน): "));
                    } catch (IllegalArgumentException e) {
                        System.out.println("ไม่เปลี่ยนจำนวนผู้ประสบภัย: " + e.getMessage());
                    }
                    System.out.println("อัปเดตแล้ว " + area);
                    break;
                }
                case 0:
                    return;
                default:
                    System.out.println("กรุณาเลือก 0-4");
            }
        }
    }

    // ===================== สมาชิก 3: Distribution =====================
    private static void distributionMenu() {
        while (true) {
            System.out.println();
            System.out.println("--- 5. Relief Distribution ---");
            System.out.println("1. เพิ่มผู้รับความช่วยเหลือ");
            System.out.println("2. สร้างรายการแจกจ่าย");
            System.out.println("3. ยืนยันรายการแจกจ่าย (PENDING)");
            System.out.println("4. ประวัติการแจกจ่าย");
            System.out.println("0. กลับเมนูหลัก");
            int choice = readInt("เลือก: ");
            switch (choice) {
                case 1: {
                    FloodArea area = FloodArea.findById(floodAreas, readInt("Area ID: "));
                    if (area == null) {
                        System.out.println("ไม่พบพื้นที่ ID นี้");
                        break;
                    }
                    String name = readNonEmpty("ชื่อ-นามสกุลผู้รับ: ");
                    String phone = readPhone();
                    try {
                        Beneficiary beneficiary = new Beneficiary(name, phone);
                        if (area.addBeneficiary(beneficiary)) {
                            System.out.println("ลงทะเบียนสำเร็จ " + beneficiary.getInfo() + " ในพื้นที่ A" + area.getAreaId());
                        } else {
                            System.out.println("ลงทะเบียนไม่สำเร็จ: ผู้รับในพื้นที่นี้ครบจำนวนผู้ประสบภัยแล้ว");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("ลงทะเบียนไม่สำเร็จ: " + e.getMessage());
                    }
                    break;
                }
                case 2: {
                    FloodArea area = FloodArea.findById(floodAreas, readInt("Area ID: "));
                    if (area == null) {
                        System.out.println("ไม่พบพื้นที่ ID นี้");
                        break;
                    }
                    area.displayBeneficiaries();
                    Beneficiary beneficiary = area.findBeneficiaryById(readInt("Beneficiary ID (ตัวเลขหลัง B): "));
                    if (beneficiary == null) {
                        System.out.println("ไม่พบผู้รับ ID นี้ในพื้นที่นี้");
                        break;
                    }
                    inventory.displayAllItems();
                    Item item = inventory.findItemById(readInt("Item ID (ตัวเลขหลัง I): "));
                    if (item == null) {
                        System.out.println("ไม่พบสิ่งของ ID นี้");
                        break;
                    }
                    int quantity = readPositiveInt("จำนวนที่แจก (" + item.getUnit() + "): ");
                    Distribution distribution = new Distribution(beneficiary, area, item, quantity);
                    distributions.add(distribution);
                    System.out.println("สร้างรายการ " + distribution);
                    System.out.println("สต็อกคงเหลือตอนนี้: " + item.getQuantity() + " " + item.getUnit()
                            + (inventory.hasEnoughStock(item.getItemId(), quantity) ? " (เพียงพอ)" : " (ไม่เพียงพอ)"));
                    if (readYesNo("ยืนยันการแจกจ่ายตอนนี้เลยไหม")) {
                        confirmDistribution(distribution);
                    } else {
                        System.out.println("เก็บเป็น PENDING ยืนยันภายหลังได้ที่เมนู 3");
                    }
                    break;
                }
                case 3: {
                    boolean anyPending = false;
                    for (Distribution d : distributions) {
                        if (!d.isConfirmed()) {
                            System.out.println(d);
                            anyPending = true;
                        }
                    }
                    if (!anyPending) {
                        System.out.println("(ไม่มีรายการ PENDING)");
                    }
                    Distribution distribution = Distribution.findById(distributions,
                            readInt("Distribution ID (ตัวเลขหลัง R): "));
                    if (distribution == null) {
                        System.out.println("ไม่พบรายการ ID นี้");
                    } else {
                        confirmDistribution(distribution);
                    }
                    break;
                }
                case 4:
                    if (distributions.isEmpty()) {
                        System.out.println("ยังไม่มีการแจกจ่าย");
                    }
                    for (Distribution d : distributions) {
                        System.out.println(d);
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("กรุณาเลือก 0-4");
            }
        }
    }

    /** เรียก confirm() แล้วบอกเหตุผลถ้าไม่สำเร็จ */
    private static void confirmDistribution(Distribution distribution) {
        Item item = distribution.getItem();
        if (distribution.isConfirmed()) {
            System.out.println("ปฏิเสธ: รายการ R" + distribution.getDistributionId()
                    + " ยืนยันไปแล้ว ไม่ตัดสต็อกซ้ำ");
        } else if (distribution.confirm(inventory)) {
            System.out.println("ยืนยันสำเร็จ " + distribution);
            System.out.println("สต็อก" + item.getItemName() + "คงเหลือ " + item.getQuantity() + " " + item.getUnit());
        } else {
            System.out.println("ปฏิเสธ: สต็อกไม่พอ (มี " + item.getQuantity() + " " + item.getUnit()
                    + ") สต็อกไม่เปลี่ยน รายการยังเป็น PENDING");
        }
    }

    // ===================== Input helpers (ใช้ร่วมกัน) =====================
    private static String readLine() {
        if (!scanner.hasNextLine()) {          // input หมด (เช่น ส่ง input จากไฟล์) ให้จบโปรแกรมอย่างสุภาพ
            System.out.println();
            System.out.println("ไม่มีข้อมูลนำเข้าแล้ว จบโปรแกรม");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = readLine();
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
            String line = readLine();
            if (!line.isEmpty()) return line;
            System.out.println("ห้ามเว้นว่าง");
        }
    }

    private static BigDecimal readPositiveMoney(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = readLine().replace(",", "");
            try {
                BigDecimal value = new BigDecimal(line);
                if (value.signum() > 0 && value.stripTrailingZeros().scale() <= 2) return value;
                System.out.println("จำนวนเงินต้องมากกว่า 0 และทศนิยมไม่เกิน 2 ตำแหน่ง");
            } catch (NumberFormatException e) {
                System.out.println("กรุณากรอกจำนวนเงินเป็นตัวเลข");
            }
        }
    }

    private static String readPhone() {
        while (true) {
            String phone = readNonEmpty("เบอร์โทร (9-10 หลัก): ");
            if (phone.matches("\\d{9,10}")) return phone;
            System.out.println("เบอร์โทรต้องเป็นตัวเลข 9-10 หลัก");
        }
    }

    private static String readEmail() {
        while (true) {
            String email = readNonEmpty("อีเมล: ");
            if (email.matches("[^@\\s]+@[^@\\s]+")) return email;
            System.out.println("รูปแบบอีเมลไม่ถูกต้อง");
        }
    }

    private static String readSeverity() {
        while (true) {
            String level = readNonEmpty("ระดับความรุนแรง (Low/Medium/High/Critical): ");
            if (FloodArea.isValidSeverity(level)) return level;
            System.out.println("ต้องเป็น Low, Medium, High หรือ Critical");
        }
    }

    private static boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String line = readLine().toLowerCase();
            if (line.equals("y")) return true;
            if (line.equals("n")) return false;
            System.out.println("กรุณาตอบ y หรือ n");
        }
    }
}
