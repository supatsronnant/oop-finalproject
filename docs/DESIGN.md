# Flood Relief Foundation Management System — เอกสารออกแบบ (ขั้น 1–5)

> สถานะ: **Design v1.1 — ตรงกับโค้ดที่ implement ครบแล้ว** (v1.1 เพิ่ม `Donation.formatMoney()` และ helper ใน `Main`: `confirmDistribution`, `readLine`, `readPhone`, `readEmail`, `readSeverity`)
> แหล่งข้อกำหนดหลัก: Project Brief (Master Prompt หัวข้อ 14)
> เริ่มพัฒนา 4 ธ.ค. 2026 • นำเสนอ 8 ธ.ค. 2026 • ทีม 3 คน • Java Console • ArrayList

---

## ขั้น 1 — วิเคราะห์ Requirement

### 1.1 Functional Requirements (FR)

| รหัส | โมดูล | ความต้องการ | Class/Method ที่รองรับ |
|---|---|---|---|
| FR-1.1 | Donor | เพิ่มผู้บริจาค | `new Donor(...)` + `donors.add()` ใน `Main` |
| FR-1.2 | Donor | ค้นหาผู้บริจาคด้วย ID | `Donor.findById(List<Donor>, int)` |
| FR-1.3 | Donor | แสดงรายชื่อผู้บริจาค | `Donor.toString()` วนลูปใน `Main` |
| FR-1.4 | Donor | ดูประวัติการบริจาคของผู้บริจาค | `Donor.displayDonationHistory()` |
| FR-2.1 | Donation | บันทึกการบริจาคเงิน | `new MoneyDonation(...)` → `processDonation()` |
| FR-2.2 | Donation | บันทึกการบริจาคสิ่งของ (เพิ่มสต็อก 1 ครั้ง) | `new ItemDonation(...)` → `processDonation(inventory)` |
| FR-2.3 | Donation | คำนวณยอดเงินบริจาครวม | `Donation.calculateTotalMoney(List<Donation>)` |
| FR-2.4 | Donation | แสดงประวัติการบริจาคทั้งหมด | `Donation.toString()` (polymorphic) |
| FR-3.1 | Inventory | เพิ่มสิ่งของ | `Inventory.addItem(Item)` |
| FR-3.2 | Inventory | ค้นหาสิ่งของ (ID / ชื่อ) | `Inventory.findItemById(int)`, `findItemByName(String)` |
| FR-3.3 | Inventory | เพิ่ม/ลดจำนวนสต็อก | `Inventory.addStock(int,int)`, `removeStock(int,int)` |
| FR-3.4 | Inventory | แสดงรายการและจำนวนคงเหลือ | `Inventory.displayAllItems()` |
| FR-4.1 | Flood Area | เพิ่มพื้นที่ประสบภัย | `new FloodArea(...)` + `floodAreas.add()` |
| FR-4.2 | Flood Area | ค้นหาพื้นที่ | `FloodArea.findById(List<FloodArea>, int)` |
| FR-4.3 | Flood Area | แสดงพื้นที่ทั้งหมด | `FloodArea.toString()` |
| FR-4.4 | Flood Area | บันทึก/แก้ระดับความรุนแรงและจำนวนผู้ประสบภัย | `setSeverityLevel(String)`, `setNumberOfVictims(int)` |
| FR-5.1 | Distribution | เพิ่มผู้รับความช่วยเหลือ (ในพื้นที่) | `FloodArea.addBeneficiary(Beneficiary)` |
| FR-5.2 | Distribution | เลือกพื้นที่ ผู้รับ และสิ่งของ | `new Distribution(b, area, item, qty)` |
| FR-5.3 | Distribution | ตรวจสอบสต็อกก่อนแจก | `Inventory.hasEnoughStock(int,int)` |
| FR-5.4 | Distribution | ยืนยันและบันทึกประวัติ (ตัดสต็อก 1 ครั้ง) | `Distribution.confirm(Inventory)` |

### 1.2 Business Rules (BR) → จุดที่บังคับใช้ในโค้ด

| รหัส | กฎ | บังคับที่ |
|---|---|---|
| BR-1 | บริจาคเงินไม่เพิ่มสต็อก | `MoneyDonation.processDonation()` ไม่เรียก Inventory |
| BR-2 | บริจาคสิ่งของเพิ่มสต็อก **ครั้งเดียว** | `ItemDonation.processDonation()` เช็ก `isProcessed()` ก่อน |
| BR-3 | Inventory เป็นจุดเดียวที่แก้จำนวนสต็อก | `Item` ไม่มี `setQuantity()` แบบ public; มีเพียง `increaseQuantity/decreaseQuantity` (package-private) ที่ **ตกลงกันว่าเรียกจาก Inventory เท่านั้น** |
| BR-4 | จำนวนไม่ติดลบ / ห้ามลดเกินที่มี | `Inventory.removeStock()` + `Item.decreaseQuantity()` (ป้องกัน 2 ชั้น) |
| BR-5 | ตรวจสต็อกก่อนยืนยันแจกจ่าย | `Distribution.confirm()` เรียก `hasEnoughStock()` ก่อน |
| BR-6 | ยืนยันสำเร็จ = ตัดสต็อก + บันทึกสถานะ | `confirm()` ตัดสต็อกแล้วตั้ง `confirmed = true` ในเมธอดเดียว |
| BR-7 | ห้ามยืนยันซ้ำ / ตัดสต็อกซ้ำ | `confirm()` คืน `false` ถ้า `confirmed` เป็น `true` อยู่แล้ว |
| BR-8 | ตรวจ input (ID, เงิน, จำนวน, ช่องว่าง) | Constructor/Setter โยน `IllegalArgumentException`; `Main` มี `readInt / readPositiveInt / readNonEmpty / readPositiveMoney` |

### 1.3 Non-Functional Requirements
- Java Console, ไม่มี Database/GUI/Web/Framework — เก็บข้อมูลด้วย `ArrayList` (หายเมื่อปิดโปรแกรม)
- Compile ได้ด้วย Java 17 ขึ้นไป (`javac --release 17`) เพื่อให้เครื่องสมาชิกทุกคนรันได้
- ใช้ default package (ไฟล์อยู่ใน `src/` ตรงตามโครงสร้างที่เอกสารแนะนำ)
- เงินใช้ `BigDecimal`, วันที่ใช้ `LocalDate`, จำนวนใช้ `int`

### 1.4 ข้อสมมติ (Assumptions) — **ทีมต้องอนุมัติ**

| # | ข้อสมมติ | เหตุผล |
|---|---|---|
| A1 | ผู้ใช้ระบบมีคนเดียวคือ **เจ้าหน้าที่มูลนิธิ (Staff)** ผู้บริจาคและผู้รับไม่ได้ใช้โปรแกรมเอง | เป็น Console app เครื่องเดียว |
| A2 | **ID สร้างอัตโนมัติ** (static counter ในแต่ละคลาส เริ่มที่ 1) ผู้ใช้กรอก ID เฉพาะตอนค้นหา/เลือก | ตัดปัญหา ID ซ้ำ ลดการ validate |
| A3 | วันที่บริจาค/แจกจ่าย = `LocalDate.now()` ตั้งใน constructor | ลดการกรอกวันที่ผิดรูปแบบ |
| A4 | `severityLevel` เป็น **String** ที่ต้องเป็นหนึ่งใน `Low, Medium, High, Critical` | คงจำนวน 11 คลาสตามเอกสาร (ไม่เพิ่ม enum) |
| A5 | **Beneficiary extends Person** (นอกจาก Donor) | ผู้รับก็เป็นบุคคล มี name/phone — ใช้ inheritance ซ้ำได้ และแสดง polymorphism ผ่าน `getRole()` |
| A6 | `Person` เป็น **abstract class** (ไม่มีใครสร้าง Person ตรง ๆ) | ชัดเจนกว่า และเสริมหลัก Abstraction |
| A7 | บริจาคสิ่งของต้องเลือก **Item ที่มีอยู่ในคลังแล้ว** ถ้ายังไม่มีให้ไปเพิ่ม Item (จำนวน 0) ที่เมนู Inventory ก่อน | ไม่ให้ Donation สร้าง Item เอง → Inventory เป็นจุดเดียวจริง |
| A8 | การแจกจ่ายมี 2 สถานะ `PENDING` → `CONFIRMED` สร้างรายการแล้วถามยืนยันทันที ถ้ายังไม่ยืนยันสามารถยืนยันภายหลังด้วย ID ได้ | ทำให้ทดสอบ "ยืนยันรายการซ้ำ" ได้จริง |
| A9 | ผู้รับต้องลงทะเบียนอยู่ใน FloodArea ที่เลือก และจำนวนผู้รับที่ลงทะเบียน ≤ `numberOfVictims` | ข้อมูลสัมพันธ์กันถูกต้อง |
| A10 | เบอร์โทรต้องเป็นตัวเลข 9–10 หลัก; email ต้องมี `@` (ตรวจแบบง่าย) | ตรวจ input พื้นฐาน ไม่ซับซ้อนเกิน |
| A11 | Error ของข้อมูล → constructor/setter โยน `IllegalArgumentException`; ผลการทำงานทางธุรกิจ (เพิ่ม/ลดสต็อก, ยืนยัน) → คืน `boolean` | กติกาเดียวกันทั้งทีม Main จับ exception แล้วพิมพ์ข้อความ |
| A12 | ข้อมูล Demo โหลดอัตโนมัติตอนเริ่มโปรแกรม (`seedDemoData()`) | สาธิตได้ทันที |

> ข้อมูล Demo สอดคล้องกันพอดี: สร้าง "น้ำดื่ม" ในคลัง **0 แพ็ก** → สมชายบริจาค **100 แพ็ก** (สต็อก = 100) → แจกจ่าย 30 → เหลือ **70** ✔ ส่วนอาหารแห้ง 50 ชุด และยาสามัญ 30 กล่อง ใส่เป็นจำนวนเริ่มต้นของ Item

### 1.5 ความเสี่ยง (Risks) และแนวทางลด

| ความเสี่ยง | ผลกระทบ | แนวทาง |
|---|---|---|
| เวลา 4 วัน | ไม่ทันรวมระบบ | วันที่ 4 ธ.ค. สร้าง **stub ที่ compile ได้** ทุกคลาส (มีแล้วใน repo) ทุกคนเขียนตาม signature เดียวกัน |
| สมาชิก 1 และ 3 พึ่ง `Inventory` ของสมาชิก 2 | งานติดกัน | สมาชิก 2 ทำ `Item` + `addStock/removeStock/hasEnoughStock` ให้เสร็จก่อน **เช้า 5 ธ.ค.** |
| `Main.java` แก้พร้อมกันหลายคน → merge conflict | รวมไม่ได้ | Main แบ่งเป็น 5 เมธอดเมนูย่อย แต่ละคนแก้ **เฉพาะเมธอดของตัวเอง** (คนละบรรทัด git merge ได้) |
| เปลี่ยนชื่อ method ระหว่างทาง | compile พัง | ล็อก signature ตาม Class Contract (ขั้น 4) ถ้าจะเปลี่ยนต้องแจ้งทั้งทีม + แก้ UML |
| `Scanner` อ่านตัวเลขแล้วค้าง newline | input เพี้ยน | อ่านทุกอย่างด้วย `nextLine()` แล้ว parse ใน helper ของ Main |
| UML ไม่ตรงโค้ด | เสียคะแนน | 7 ธ.ค. ตรวจ UML เทียบโค้ดด้วย checklist ขั้น 5 |
| Item ถูกแก้จำนวนนอก Inventory (default package เข้าถึงได้) | ผิดกฎ BR-3 | ข้อตกลงทีม + คอมเมนต์ในโค้ด + ตรวจด้วย `grep increaseQuantity` ก่อนส่ง |

---

## ขั้น 2 — Use Case Diagram

**Actor:** Staff (เจ้าหน้าที่มูลนิธิ) — ผู้ใช้งานระบบเพียงคนเดียว (ข้อสมมติ A1)

```mermaid
flowchart LR
    Staff(["👤 Staff<br/>เจ้าหน้าที่มูลนิธิ"])

    subgraph SYS["Flood Relief Foundation System"]
        direction TB
        subgraph M1["1 Donor Management"]
            UC1(["UC-01 เพิ่มผู้บริจาค"])
            UC2(["UC-02 ค้นหาผู้บริจาคด้วย ID"])
            UC3(["UC-03 แสดงรายชื่อผู้บริจาค"])
            UC4(["UC-04 ดูประวัติการบริจาค"])
        end
        subgraph M2["2 Donation Management"]
            UC5(["UC-05 บันทึกการบริจาคเงิน"])
            UC6(["UC-06 บันทึกการบริจาคสิ่งของ"])
            UC7(["UC-07 คำนวณยอดเงินบริจาครวม"])
            UC8(["UC-08 แสดงประวัติการบริจาคทั้งหมด"])
        end
        subgraph M3["3 Inventory Management"]
            UC9(["UC-09 เพิ่มสิ่งของ"])
            UC10(["UC-10 ค้นหาสิ่งของ"])
            UC11(["UC-11 เพิ่มสต็อก"])
            UC12(["UC-12 ลดสต็อก"])
            UC13(["UC-13 แสดงคงเหลือ"])
        end
        subgraph M4["4 Flood Area Management"]
            UC14(["UC-14 เพิ่มพื้นที่ประสบภัย"])
            UC15(["UC-15 ค้นหาพื้นที่"])
            UC16(["UC-16 แสดงพื้นที่ทั้งหมด"])
            UC17(["UC-17 อัปเดตระดับความรุนแรง/จำนวนผู้ประสบภัย"])
        end
        subgraph M5["5 Relief Distribution"]
            UC18(["UC-18 เพิ่มผู้รับความช่วยเหลือ"])
            UC19(["UC-19 สร้างรายการแจกจ่าย"])
            UC20(["UC-20 ยืนยันการแจกจ่าย"])
            UC21(["UC-21 ดูประวัติการแจกจ่าย"])
        end
        UCX(["ค้นหาผู้บริจาค"])
        UCS(["ตรวจสอบสต็อก"])
    end

    Staff --- UC1 & UC2 & UC3 & UC4
    Staff --- UC5 & UC6 & UC7 & UC8
    Staff --- UC9 & UC10 & UC11 & UC12 & UC13
    Staff --- UC14 & UC15 & UC16 & UC17
    Staff --- UC18 & UC19 & UC20 & UC21

    UC5 -. "&lt;&lt;include&gt;&gt;" .-> UCX
    UC6 -. "&lt;&lt;include&gt;&gt;" .-> UCX
    UC6 -. "&lt;&lt;include&gt;&gt; เพิ่มสต็อก" .-> UC11
    UC20 -. "&lt;&lt;include&gt;&gt;" .-> UCS
    UC20 -. "&lt;&lt;include&gt;&gt; ลดสต็อก" .-> UC12
    UC12 -. "&lt;&lt;include&gt;&gt;" .-> UCS
    UC19 -. "&lt;&lt;extend&gt;&gt; ยืนยันทันที" .-> UC20
```

> Mermaid ไม่มี use case diagram โดยตรง จึงใช้ flowchart แทน (วงรี = use case) — ตอนทำสไลด์แนะนำวาดใหม่ใน draw.io ตามรูปนี้

### คำอธิบาย Use Case หลัก

| Use Case | Pre-condition | Main Flow | Alternative / Error |
|---|---|---|---|
| UC-06 บันทึกการบริจาคสิ่งของ | มีผู้บริจาค + มี Item ในคลัง | 1) กรอก Donor ID 2) กรอก Item ID 3) กรอกจำนวน (>0) 4) ระบบสร้าง `ItemDonation` 5) `processDonation(inventory)` เพิ่มสต็อก **1 ครั้ง** 6) บันทึกลงประวัติผู้บริจาค | ไม่พบ Donor/Item → แจ้งและยกเลิก; จำนวน ≤ 0 → ให้กรอกใหม่ |
| UC-05 บันทึกการบริจาคเงิน | มีผู้บริจาค | 1) กรอก Donor ID 2) กรอกจำนวนเงิน (>0) 3) สร้าง `MoneyDonation` 4) `processDonation()` (ไม่แตะสต็อก) 5) บันทึกประวัติ | เงิน ≤ 0 หรือไม่ใช่ตัวเลข → ให้กรอกใหม่ |
| UC-19 สร้างรายการแจกจ่าย | มีพื้นที่ + ผู้รับในพื้นที่ + Item | 1) เลือกพื้นที่ 2) เลือกผู้รับในพื้นที่ 3) เลือก Item 4) กรอกจำนวน 5) แสดงสรุป + สต็อกคงเหลือ 6) ถามยืนยัน (y/n) → UC-20 | ตอบ n → เก็บเป็น PENDING |
| UC-20 ยืนยันการแจกจ่าย | มีรายการ PENDING | 1) `confirm(inventory)` 2) ตรวจสต็อกพอ 3) ตัดสต็อก 4) สถานะ = CONFIRMED | สต็อกไม่พอ → ปฏิเสธ สต็อกไม่เปลี่ยน; ยืนยันแล้ว → ปฏิเสธ ไม่ตัดซ้ำ |
| UC-12 ลดสต็อก | มี Item | กรอก Item ID + จำนวน → `removeStock()` | จำนวน > คงเหลือ → ปฏิเสธ สต็อกไม่เปลี่ยน |

---

## ขั้น 3 — Class Diagram

```mermaid
classDiagram
    direction TB

    class Person {
        <<abstract>>
        -String name
        -String phone
        #Person(String name, String phone)
        +getName() String
        +getPhone() String
        +setName(String name) void
        +setPhone(String phone) void
        +getRole()* String
        +getInfo() String
        +toString() String
    }

    class Donor {
        -int nextId$
        -int donorId
        -String email
        -ArrayList~Donation~ donations
        +Donor(String name, String phone, String email)
        +getDonorId() int
        +getEmail() String
        +setEmail(String email) void
        +addDonation(Donation donation) boolean
        +getDonations() List~Donation~
        +getTotalMoneyDonated() BigDecimal
        +displayDonationHistory() void
        +getRole() String
        +getInfo() String
        +findById(List~Donor~ donors, int id)$ Donor
    }

    class Beneficiary {
        -int nextId$
        -int beneficiaryId
        +Beneficiary(String name, String phone)
        +getBeneficiaryId() int
        +getRole() String
        +getInfo() String
    }

    class Donation {
        <<abstract>>
        -int nextId$
        -int donationId
        -Donor donor
        -LocalDate donationDate
        -boolean processed
        #Donation(Donor donor)
        +getDonationId() int
        +getDonor() Donor
        +getDonationDate() LocalDate
        +isProcessed() boolean
        #markProcessed() void
        +processDonation(Inventory inventory)* boolean
        +getDonationType()* String
        +getDetails()* String
        +getMoneyAmount()* BigDecimal
        +toString() String
        +calculateTotalMoney(List~Donation~ donations)$ BigDecimal
        +formatMoney(BigDecimal amount)$ String
    }

    class MoneyDonation {
        -BigDecimal amount
        +MoneyDonation(Donor donor, BigDecimal amount)
        +getAmount() BigDecimal
        +processDonation(Inventory inventory) boolean
        +getDonationType() String
        +getDetails() String
        +getMoneyAmount() BigDecimal
    }

    class ItemDonation {
        -Item item
        -int quantity
        +ItemDonation(Donor donor, Item item, int quantity)
        +getItem() Item
        +getQuantity() int
        +processDonation(Inventory inventory) boolean
        +getDonationType() String
        +getDetails() String
        +getMoneyAmount() BigDecimal
    }

    class Item {
        -int nextId$
        -int itemId
        -String itemName
        -String category
        -int quantity
        -String unit
        +Item(String itemName, String category, int quantity, String unit)
        +getItemId() int
        +getItemName() String
        +getCategory() String
        +getQuantity() int
        +getUnit() String
        ~increaseQuantity(int amount) void
        ~decreaseQuantity(int amount) void
        +toString() String
    }

    class Inventory {
        -ArrayList~Item~ items
        +Inventory()
        +addItem(Item item) boolean
        +findItemById(int itemId) Item
        +findItemByName(String itemName) Item
        +addStock(int itemId, int amount) boolean
        +removeStock(int itemId, int amount) boolean
        +hasEnoughStock(int itemId, int amount) boolean
        +getStock(int itemId) int
        +getItems() List~Item~
        +displayAllItems() void
    }

    class FloodArea {
        -int nextId$
        -int areaId
        -String province
        -String district
        -String subdistrict
        -String severityLevel
        -int numberOfVictims
        -ArrayList~Beneficiary~ beneficiaries
        +FloodArea(String province, String district, String subdistrict, String severityLevel, int numberOfVictims)
        +getAreaId() int
        +getProvince() String
        +getDistrict() String
        +getSubdistrict() String
        +getSeverityLevel() String
        +getNumberOfVictims() int
        +setSeverityLevel(String severityLevel) void
        +setNumberOfVictims(int numberOfVictims) void
        +addBeneficiary(Beneficiary beneficiary) boolean
        +findBeneficiaryById(int beneficiaryId) Beneficiary
        +hasBeneficiary(Beneficiary beneficiary) boolean
        +getBeneficiaries() List~Beneficiary~
        +displayBeneficiaries() void
        +toString() String
        +isValidSeverity(String level)$ boolean
        +findById(List~FloodArea~ areas, int id)$ FloodArea
    }

    class Distribution {
        -int nextId$
        -int distributionId
        -Beneficiary beneficiary
        -FloodArea floodArea
        -Item item
        -int quantity
        -LocalDate distributionDate
        -boolean confirmed
        +Distribution(Beneficiary beneficiary, FloodArea floodArea, Item item, int quantity)
        +getDistributionId() int
        +getBeneficiary() Beneficiary
        +getFloodArea() FloodArea
        +getItem() Item
        +getQuantity() int
        +getDistributionDate() LocalDate
        +isConfirmed() boolean
        +getStatus() String
        +confirm(Inventory inventory) boolean
        +toString() String
        +findById(List~Distribution~ list, int id)$ Distribution
    }

    class Main {
        -Scanner scanner$
        -ArrayList~Donor~ donors$
        -ArrayList~Donation~ donations$
        -Inventory inventory$
        -ArrayList~FloodArea~ floodAreas$
        -ArrayList~Distribution~ distributions$
        +main(String[] args)$ void
        -seedDemoData()$ void
        -donorMenu()$ void
        -donationMenu()$ void
        -inventoryMenu()$ void
        -floodAreaMenu()$ void
        -distributionMenu()$ void
        -recordDonation(Donation donation)$ boolean
        -confirmDistribution(Distribution distribution)$ void
        -readLine()$ String
        -readInt(String prompt)$ int
        -readPositiveInt(String prompt)$ int
        -readNonNegativeInt(String prompt)$ int
        -readNonEmpty(String prompt)$ String
        -readPositiveMoney(String prompt)$ BigDecimal
        -readPhone()$ String
        -readEmail()$ String
        -readSeverity()$ String
        -readYesNo(String prompt)$ boolean
    }

    Person <|-- Donor
    Person <|-- Beneficiary
    Donation <|-- MoneyDonation
    Donation <|-- ItemDonation

    Donor "1" -- "0..*" Donation : makes
    ItemDonation "0..*" --> "1" Item : donates
    Inventory "1" o-- "0..*" Item : manages
    FloodArea "1" o-- "0..*" Beneficiary : registers
    Distribution "0..*" --> "1" Beneficiary : to
    Distribution "0..*" --> "1" FloodArea : in
    Distribution "0..*" --> "1" Item : gives
    Donation ..> Inventory : uses
    Distribution ..> Inventory : uses

    Main "1" --> "0..*" Donor
    Main "1" --> "0..*" Donation
    Main "1" --> "1" Inventory
    Main "1" --> "0..*" FloodArea
    Main "1" --> "0..*" Distribution
```

**สัญลักษณ์:** `-` private, `+` public, `#` protected, `~` package-private, `*` abstract, `$` static

### เหตุผลของ multiplicity (ตรงกับการเก็บข้อมูลจริง)
- `Donor 1 — 0..* Donation` — Donor เก็บ `ArrayList<Donation>` และ Donation เก็บ `Donor` → association สองทาง
- `Inventory 1 o-- 0..* Item` — Inventory เก็บ `ArrayList<Item>` (aggregation: Item สร้างใน Main แล้วส่งเข้า `addItem`)
- `FloodArea 1 o-- 0..* Beneficiary` — FloodArea เก็บ `ArrayList<Beneficiary>`; Beneficiary ไม่เก็บพื้นที่ (ทางเดียว) 1 คนอยู่ได้ 1 พื้นที่
- `Distribution 0..* --> 1` Beneficiary / FloodArea / Item — Distribution เก็บ reference ตัวละ 1 ตัว (ทางเดียว)
- `..> Inventory` — dependency เพราะรับ Inventory เป็น parameter ใน `processDonation()` / `confirm()` ไม่ได้เก็บเป็น attribute
- `Main` ถือ `ArrayList` ทั้งหมด (static) และ `Inventory` 1 ตัว

---

## ขั้น 4 — Class Contract (สัญญาระหว่างคลาส)

> **กติกากลาง:** ID ทุกตัวสร้างอัตโนมัติจาก `private static int nextId = 1` • ข้อมูลผิด → `IllegalArgumentException` พร้อมข้อความภาษาไทย • การทำงานทางธุรกิจ → คืน `boolean` • find ไม่เจอ → คืน `null` • getter ของ list คืน `Collections.unmodifiableList(...)`

### สมาชิก 1 — Person, Donor, Donation, MoneyDonation, ItemDonation

#### `Person` (abstract)
| Member | Signature | Return | กติกา |
|---|---|---|---|
| Attr | `private String name`, `private String phone` | | |
| Constructor | `protected Person(String name, String phone)` | | เรียก setter เพื่อ validate |
| | `public String getName()` / `getPhone()` | String | |
| | `public void setName(String name)` | void | ว่าง/null → IAE |
| | `public void setPhone(String phone)` | void | ต้องเป็นตัวเลข 9–10 หลัก (`\\d{9,10}`) |
| abstract | `public abstract String getRole()` | String | Donor → "Donor", Beneficiary → "Beneficiary" |
| | `public String getInfo()` | String | `"name (phone)"` — subclass override |
| | `public String toString()` | String | `getRole() + ": " + getInfo()` |

#### `Donor extends Person`
| Member | Signature | Return | กติกา |
|---|---|---|---|
| Attr | `private static int nextId`, `private final int donorId`, `private String email`, `private final ArrayList<Donation> donations` | | |
| Constructor | `public Donor(String name, String phone, String email)` | | `super(name, phone)`; setEmail; donorId = nextId++ |
| | `public int getDonorId()` / `public String getEmail()` | | |
| | `public void setEmail(String email)` | void | ต้องมี `@` และไม่ว่าง |
| | `public boolean addDonation(Donation d)` | boolean | false ถ้า null, ซ้ำ หรือ `d.getDonor() != this` |
| | `public List<Donation> getDonations()` | List | unmodifiable |
| | `public BigDecimal getTotalMoneyDonated()` | BigDecimal | `Donation.calculateTotalMoney(donations)` |
| | `public void displayDonationHistory()` | void | พิมพ์ทุก donation หรือ "ยังไม่มีประวัติ" |
| override | `getRole()`, `getInfo()` | String | getInfo: `"[D001] สมชาย ใจดี | 0812345678 | somchai@mail.com"` |
| static | `public static Donor findById(List<Donor> donors, int id)` | Donor/null | |

#### `Donation` (abstract)
| Member | Signature | Return | กติกา |
|---|---|---|---|
| Attr | `private static int nextId`, `private final int donationId`, `private final Donor donor`, `private final LocalDate donationDate`, `private boolean processed` | | |
| Constructor | `protected Donation(Donor donor)` | | donor null → IAE; date = `LocalDate.now()`; processed = false |
| | `getDonationId()`, `getDonor()`, `getDonationDate()`, `isProcessed()` | | |
| | `protected void markProcessed()` | void | ตั้ง processed = true |
| abstract | `public abstract boolean processDonation(Inventory inventory)` | boolean | **polymorphism หลัก** |
| abstract | `public abstract String getDonationType()` | String | "MONEY" / "ITEM" |
| abstract | `public abstract String getDetails()` | String | เช่น "10,000.00 บาท" / "น้ำดื่ม 100 แพ็ก" |
| abstract | `public abstract BigDecimal getMoneyAmount()` | BigDecimal | Money → amount, Item → ZERO |
| | `public String toString()` | String | `"[#1] 2026-12-06 | MONEY | สมชาย ใจดี | 10,000.00 บาท"` |
| static | `public static BigDecimal calculateTotalMoney(List<Donation> list)` | BigDecimal | รวมเฉพาะที่ `isProcessed()`; เรียก `getMoneyAmount()` แบบ polymorphic |

#### `MoneyDonation extends Donation`
| Member | Signature | กติกา |
|---|---|---|
| Attr | `private final BigDecimal amount` | |
| Constructor | `public MoneyDonation(Donor donor, BigDecimal amount)` | amount null หรือ ≤ 0 → IAE; ตั้ง scale 2 |
| | `public BigDecimal getAmount()` | |
| override | `processDonation(Inventory inventory)` | ถ้า processed แล้ว → false; ไม่ใช้ inventory (รับ null ได้); markProcessed → true |
| override | `getDonationType()` → "MONEY", `getDetails()`, `getMoneyAmount()` → amount | |

#### `ItemDonation extends Donation`
| Member | Signature | กติกา |
|---|---|---|
| Attr | `private final Item item`, `private final int quantity` | |
| Constructor | `public ItemDonation(Donor donor, Item item, int quantity)` | item null / quantity ≤ 0 → IAE |
| | `getItem()`, `getQuantity()` | |
| override | `processDonation(Inventory inventory)` | processed แล้ว หรือ inventory null → false; `ok = inventory.addStock(item.getItemId(), quantity)`; ถ้า ok → markProcessed; return ok |
| override | `getDonationType()` → "ITEM", `getDetails()`, `getMoneyAmount()` → `BigDecimal.ZERO` | |

### สมาชิก 2 — Item, Inventory

#### `Item`
| Member | Signature | กติกา |
|---|---|---|
| Attr | `private static int nextId`, `private final int itemId`, `private final String itemName`, `private final String category`, `private int quantity`, `private final String unit` | |
| Constructor | `public Item(String itemName, String category, int quantity, String unit)` | ชื่อ/หมวด/หน่วยว่าง → IAE; quantity < 0 → IAE |
| | `getItemId()`, `getItemName()`, `getCategory()`, `getQuantity()`, `getUnit()` | **ไม่มี setQuantity** |
| package | `void increaseQuantity(int amount)` | amount ≤ 0 → IAE — **เรียกจาก Inventory เท่านั้น** |
| package | `void decreaseQuantity(int amount)` | amount ≤ 0 หรือ > quantity → IAE — **เรียกจาก Inventory เท่านั้น** |
| | `toString()` | `"[I1] น้ำดื่ม (เครื่องดื่ม) คงเหลือ 70 แพ็ก"` |

#### `Inventory`
| Member | Signature | Return | กติกา |
|---|---|---|---|
| Attr | `private final ArrayList<Item> items` | | |
| Constructor | `public Inventory()` | | |
| | `public boolean addItem(Item item)` | boolean | false ถ้า null หรือชื่อซ้ำ (ไม่สนตัวพิมพ์เล็ก/ใหญ่) |
| | `public Item findItemById(int itemId)` | Item/null | |
| | `public Item findItemByName(String name)` | Item/null | ตรงชื่อแบบ ignore case |
| | `public boolean addStock(int itemId, int amount)` | boolean | false ถ้าไม่พบ หรือ amount ≤ 0 |
| | `public boolean removeStock(int itemId, int amount)` | boolean | false ถ้าไม่พบ, amount ≤ 0 หรือ > คงเหลือ (**สต็อกไม่เปลี่ยน**) |
| | `public boolean hasEnoughStock(int itemId, int amount)` | boolean | item มีอยู่ && amount > 0 && quantity ≥ amount |
| | `public int getStock(int itemId)` | int | ไม่พบ → -1 |
| | `public List<Item> getItems()` | List | unmodifiable |
| | `public void displayAllItems()` | void | ตาราง ID/ชื่อ/หมวด/คงเหลือ/หน่วย |

### สมาชิก 3 — FloodArea, Beneficiary, Distribution

#### `Beneficiary extends Person`
| Member | Signature | กติกา |
|---|---|---|
| Attr | `private static int nextId`, `private final int beneficiaryId` | |
| Constructor | `public Beneficiary(String name, String phone)` | `super(name, phone)` |
| | `getBeneficiaryId()` | |
| override | `getRole()` → "Beneficiary", `getInfo()` → `"[B1] สมหญิง รักดี | 0898765432"` | |

#### `FloodArea`
| Member | Signature | Return | กติกา |
|---|---|---|---|
| Attr | `nextId$`, `areaId`, `province`, `district`, `subdistrict`, `severityLevel`, `numberOfVictims`, `ArrayList<Beneficiary> beneficiaries` | | ทั้งหมด private |
| Constructor | `public FloodArea(String province, String district, String subdistrict, String severityLevel, int numberOfVictims)` | | ช่องว่าง → IAE; validate ผ่าน setter |
| | getter ทุก attribute | | |
| | `public void setSeverityLevel(String level)` | void | ต้องเป็น Low/Medium/High/Critical (ignore case แล้วเก็บแบบตัวแรกพิมพ์ใหญ่) |
| | `public void setNumberOfVictims(int n)` | void | n < 0 หรือ n < จำนวนผู้รับที่ลงทะเบียน → IAE |
| | `public boolean addBeneficiary(Beneficiary b)` | boolean | false ถ้า null, ซ้ำ หรือจำนวนผู้รับ ≥ numberOfVictims |
| | `public Beneficiary findBeneficiaryById(int id)` | Beneficiary/null | |
| | `public boolean hasBeneficiary(Beneficiary b)` | boolean | |
| | `public List<Beneficiary> getBeneficiaries()` | List | unmodifiable |
| | `public void displayBeneficiaries()` | void | |
| static | `public static boolean isValidSeverity(String level)` | boolean | |
| static | `public static FloodArea findById(List<FloodArea> areas, int id)` | FloodArea/null | |

#### `Distribution`
| Member | Signature | Return | กติกา |
|---|---|---|---|
| Attr | `nextId$`, `distributionId`, `beneficiary`, `floodArea`, `item`, `quantity`, `distributionDate`, `confirmed` | | ทั้งหมด private |
| Constructor | `public Distribution(Beneficiary b, FloodArea area, Item item, int quantity)` | | null → IAE; quantity ≤ 0 → IAE; `!area.hasBeneficiary(b)` → IAE; date = now; confirmed = false |
| | getter ทุก attribute, `isConfirmed()` | | |
| | `public String getStatus()` | String | "PENDING" / "CONFIRMED" |
| | `public boolean confirm(Inventory inventory)` | boolean | 1) confirmed แล้ว → false 2) inventory null หรือ `!hasEnoughStock` → false 3) `removeStock()` 4) ถ้าสำเร็จ confirmed = true → true |
| static | `public static Distribution findById(List<Distribution> list, int id)` | Distribution/null | |

### งานร่วม — `Main` (ผู้รวมระบบ 1 คน + ทุกคนเติมเมนูของตัวเอง)
| Method | ผู้เขียน | หน้าที่ |
|---|---|---|
| `main`, เมนูหลัก, `seedDemoData()` | ผู้รวมระบบ | วนเมนู 0–5, โหลดข้อมูล demo |
| `readInt / readPositiveInt / readNonNegativeInt / readNonEmpty / readPositiveMoney / readYesNo` | ผู้รวมระบบ (ทำวันแรก) | อ่านด้วย `nextLine()` วนถามจนกว่าจะถูก |
| `donorMenu()`, `donationMenu()`, `recordDonation()` | สมาชิก 1 | |
| `inventoryMenu()` | สมาชิก 2 | |
| `floodAreaMenu()`, `distributionMenu()` | สมาชิก 3 | |

`recordDonation(Donation d)` = `if (d.processDonation(inventory)) { d.getDonor().addDonation(d); donations.add(d); return true; } return false;` → ทั้ง Money และ Item ผ่านทางเดียวกัน (polymorphism ใน Main)

### ลำดับการทำงานสำคัญ (Sequence)

```mermaid
sequenceDiagram
    actor Staff
    participant Main
    participant ID as ItemDonation
    participant Inv as Inventory
    participant It as Item
    participant D as Donor
    Staff->>Main: บริจาคสิ่งของ (donorId, itemId, qty)
    Main->>ID: new ItemDonation(donor, item, qty)
    Main->>ID: processDonation(inventory)
    ID->>Inv: addStock(itemId, qty)
    Inv->>It: increaseQuantity(qty)
    Inv-->>ID: true
    ID->>ID: markProcessed()
    ID-->>Main: true
    Main->>D: addDonation(donation)
```

```mermaid
sequenceDiagram
    actor Staff
    participant Main
    participant Dist as Distribution
    participant Inv as Inventory
    participant It as Item
    Staff->>Main: ยืนยันแจกจ่าย
    Main->>Dist: confirm(inventory)
    alt confirmed แล้ว
        Dist-->>Main: false (ไม่ตัดซ้ำ)
    else สต็อกไม่พอ
        Dist->>Inv: hasEnoughStock(itemId, qty)
        Inv-->>Dist: false
        Dist-->>Main: false (สต็อกไม่เปลี่ยน)
    else ปกติ
        Dist->>Inv: hasEnoughStock → true
        Dist->>Inv: removeStock(itemId, qty)
        Inv->>It: decreaseQuantity(qty)
        Dist->>Dist: confirmed = true
        Dist-->>Main: true
    end
```

---

## ขั้น 5 — ตรวจสอบความสอดคล้อง

### 5.1 ตรวจกับข้อบังคับใน Master Prompt
| ข้อ | ข้อบังคับ | ผล |
|---|---|---|
| 1 | 5 โมดูลเท่าเดิม | ✅ เมนู 1–5 ตรงเอกสาร |
| 2 | 11 คลาสตามที่กำหนด | ✅ ไม่เพิ่ม/ลดคลาส (ไม่ใช้ enum, ไม่มี Service class) |
| 3 | OOP 4 หลัก | ✅ ดู 5.3 |
| 4 | UML ตรงโค้ด | ✅ stub ใน `src/` สร้างจาก contract นี้และ compile ผ่านแล้ว |
| 5 | ArrayList, ไม่มี DB/GUI/Web | ✅ (หน้าเว็บใน `docs/` เป็นแค่เอกสารออกแบบ ไม่ใช่ส่วนของโปรแกรม) |
| 6 | Interface ชัดก่อนแยกงาน | ✅ ขั้น 4 + stub |
| 7 | กันติดลบ/ตัดเกิน/ยืนยันซ้ำ | ✅ BR-4, BR-7 |
| 8 | บริจาคเพิ่มสต็อกครั้งเดียว + ตัดสต็อกผ่าน Inventory จุดเดียว | ✅ BR-2, BR-3 |

### 5.2 Test Case → Method ที่ต้องผ่าน
| Test Case | Method ที่รับผิดชอบ | ผลที่คาดหวัง |
|---|---|---|
| TC-01 เพิ่มผู้บริจาค | `new Donor()` | แสดงในรายชื่อ |
| TC-02 ค้นหาผู้บริจาค มี/ไม่มี | `Donor.findById()` | Donor / null → "ไม่พบ" |
| TC-03 บันทึกเงินบริจาค | `MoneyDonation` + `calculateTotalMoney()` | ยอดรวม +10,000 |
| TC-04 บันทึกสิ่งของบริจาค | `ItemDonation.processDonation()` | สต็อกน้ำ 0 → 100 (ครั้งเดียว; เรียกซ้ำคืน false) |
| TC-05 เพิ่ม/ลดสต็อก | `addStock/removeStock` | จำนวนเปลี่ยนถูกต้อง |
| TC-06 ลดสต็อกเกิน | `removeStock()` | false, สต็อกเท่าเดิม |
| TC-07 เพิ่มพื้นที่ | `new FloodArea()` + `findById()` | ค้นหา/แสดงได้ |
| TC-08 แจกจ่าย | `Distribution.confirm()` | CONFIRMED, น้ำ 100 → 70 |
| TC-09 แจกจ่ายเกินสต็อก | `confirm()` | false, สต็อกเท่าเดิม, ยัง PENDING |
| TC-10 ยืนยันซ้ำ | `confirm()` ครั้งที่ 2 | false, สต็อกไม่ลดซ้ำ |
| TC-11 (เพิ่ม) input ผิด | `readInt`, constructor IAE | แจ้งเตือน ไม่ crash |

### 5.3 OOP 4 หลักการ → ตัวอย่างในโค้ดที่ใช้ตอนนำเสนอ
| หลักการ | ตัวอย่าง |
|---|---|
| Encapsulation | attribute ทุกตัว `private`; `Item` ไม่มี `setQuantity()` แก้ได้ผ่าน `Inventory` เท่านั้น; setter มี validation |
| Inheritance | `Donor extends Person`, `Beneficiary extends Person`, `MoneyDonation/ItemDonation extends Donation` |
| Abstraction | `abstract class Donation` (4 abstract methods), `abstract class Person` (`getRole()`) |
| Polymorphism | `Donation d = new ItemDonation(...); d.processDonation(inventory);` • `calculateTotalMoney()` เรียก `getMoneyAmount()` • `Person.toString()` เรียก `getRole()` ที่ override |

### 5.4 Dependency ระหว่างสมาชิก (ใครรอใคร)
```
Person (สมาชิก 1, ทำ 4 ธ.ค.) ──► Beneficiary (สมาชิก 3)
Item + Inventory (สมาชิก 2, เสร็จเช้า 5 ธ.ค.) ──► ItemDonation (สมาชิก 1), Distribution (สมาชิก 3)
```
ระหว่างรอ ทุกคนใช้ stub ใน repo ซึ่ง compile ได้อยู่แล้ว จึงเขียนคู่ขนานได้

### 5.5 ประเด็นที่ตรวจพบและแก้ไขแล้วในแบบนี้
1. เอกสารให้ "Inventory คลังตัวอย่างมีน้ำ 100" และ "บริจาคน้ำ 100" — ถ้าใส่ทั้งสองจะได้ 200 แล้วแจก 30 เหลือ 170 ≠ 70 → **แก้: Item น้ำเริ่มที่ 0 แล้วให้การบริจาคเป็นตัวเพิ่ม**
2. ถ้า Distribution สร้างแล้วตัดสต็อกทันที จะทดสอบ "ยืนยันซ้ำ" ไม่ได้ → **แก้: แยก PENDING/CONFIRMED**
3. ถ้า Item มี `setQuantity()` แบบ public ทุกคลาสจะแก้สต็อกได้ → **แก้: ตัดออก ใช้ package-private + ข้อตกลง**
4. ถ้าให้ผู้ใช้กรอก ID เอง ต้องตรวจซ้ำทุกคลาส → **แก้: auto ID**
5. multiplicity Beneficiary–FloodArea ในเอกสารเป็น "หลายคน" → กำหนด `1 o-- 0..*` ตามการเก็บใน ArrayList ของ FloodArea

---

## ✅ สิ่งที่ทีมต้องอนุมัติก่อนเริ่ม coding (4 ธ.ค.)
1. ข้อสมมติ A1–A12 (โดยเฉพาะ **A5 Beneficiary extends Person**, **A2 auto ID**, **A4 severity เป็น String**, **A8 PENDING/CONFIRMED**)
2. Signature ทุกเมธอดในขั้น 4 (ล็อกแล้ว ห้ามเปลี่ยนชื่อเองคนเดียว)
3. ใครเป็น **ผู้รวมระบบ (Main)**
4. ใช้ `BigDecimal` สำหรับเงิน (ไม่ใช่ double)
5. Java ขั้นต่ำ 17
