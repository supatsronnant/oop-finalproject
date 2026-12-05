# Flood Relief Foundation Management System

ระบบบริหารจัดการมูลนิธิรับบริจาคเงินและสิ่งของเพื่อช่วยผู้ประสบภัยน้ำท่วม — Java Console Application (วิชา OOP)

- เริ่มพัฒนา 4 ธ.ค. 2026 · นำเสนอ 8 ธ.ค. 2026 · ทีม 3 คน
- เอกสารออกแบบ: [`docs/DESIGN.md`](docs/DESIGN.md) (Requirement, Use Case, Class Diagram, Class Contract, การตรวจสอบ)
- หน้าเว็บสรุปแบบ: [`docs/index.html`](docs/index.html) (เปิดในเบราว์เซอร์ได้เลย)
- ต้นแบบหน้าเว็บมูลนิธิ: [`web/index.html`](web/index.html) (ส่วนเสริม ใช้ข้อมูลสมมติ ไม่เชื่อมกับโปรแกรม Java)

> สถานะ: **ระบบครบทั้ง 5 โมดูล** ผ่าน Test Case TC-01 ถึง TC-10 (`test/SystemTest.java`) โหลดข้อมูลตัวอย่างอัตโนมัติตอนเริ่มโปรแกรม

## Compile & Run (ต้องใช้ Java 17 ขึ้นไป)

```bash
javac --release 17 -encoding UTF-8 -d out src/*.java
java -cp out Main
```

รัน Test Case อัตโนมัติ:

```bash
javac --release 17 -encoding UTF-8 -d out src/*.java test/SystemTest.java
java -cp out SystemTest
```

### สคริปต์ Demo (ข้อมูลตัวอย่างโหลดให้แล้ว)
1. เมนู 3 → 5: น้ำดื่มคงเหลือ 100 แพ็ก (มาจากการบริจาคของสมชาย)
2. เมนู 2 → 3: ยอดเงินบริจาครวม 10,000.00 บาท
3. เมนู 5 → 2: พื้นที่ 1, ผู้รับ 1, สิ่งของ 1, จำนวน 30, ตอบ y → น้ำดื่มเหลือ 70
4. เมนู 5 → 3: ยืนยัน R1 ซ้ำ → ระบบปฏิเสธ ไม่ตัดสต็อกซ้ำ
5. เมนู 3 → 4: ลดอาหารแห้ง (ID 2) 999 ชุด → ระบบปฏิเสธ สต็อกไม่เปลี่ยน

ใน VS Code: ติดตั้ง **Extension Pack for Java** แล้วเปิดโฟลเดอร์ `FloodReliefFoundation` กด Run ที่ `Main.java`

## การแบ่งงาน

| สมาชิก | ไฟล์ | เมธอดใน Main.java |
|---|---|---|
| 1 — Donor & Donation | `Person`, `Donor`, `Donation`, `MoneyDonation`, `ItemDonation` | `donorMenu()`, `donationMenu()` |
| 2 — Inventory | `Item`, `Inventory` | `inventoryMenu()` |
| 3 — Flood Area & Distribution | `FloodArea`, `Beneficiary`, `Distribution` | `floodAreaMenu()`, `distributionMenu()` |
| ผู้รวมระบบ | `Main.java` (main, seedDemoData, input helpers) | |

ลำดับสำคัญ: สมาชิก 1 ทำ `Person` ให้เสร็จ **4 ธ.ค.** · สมาชิก 2 ทำ `Inventory` ให้เสร็จ **เช้า 5 ธ.ค.**

## Git workflow (กันโค้ดชนกัน)

1. `git checkout -b member1-donation` (หรือ `member2-inventory`, `member3-distribution`)
2. แก้เฉพาะไฟล์และเมธอดของตัวเอง **ห้ามเปลี่ยนชื่อ method/constructor ใน Class Contract** ถ้าจำเป็นต้องแจ้งทีมและแก้ UML
3. ก่อน push ต้อง compile ผ่าน: `javac --release 17 -encoding UTF-8 -d out src/*.java`
4. push แล้วเปิด Pull Request เข้า `main` ให้อีกคนรีวิว

## กฎธุรกิจที่ห้ามพัง
- บริจาคเงินไม่แตะสต็อก · บริจาคสิ่งของเพิ่มสต็อกครั้งเดียว
- แก้จำนวนสต็อกผ่าน `Inventory` เท่านั้น (ห้ามเรียก `Item.increaseQuantity/decreaseQuantity` จากคลาสอื่น)
- ห้ามสต็อกติดลบ · ตรวจสต็อกก่อนยืนยันแจกจ่าย · ห้ามยืนยันซ้ำ
