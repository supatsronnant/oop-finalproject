# Flood Relief Foundation Management System

ระบบบริหารจัดการมูลนิธิรับบริจาคเงินและสิ่งของเพื่อช่วยผู้ประสบภัยน้ำท่วม — Java Console Application (วิชา OOP)

- เริ่มพัฒนา 4 ธ.ค. 2026 · นำเสนอ 8 ธ.ค. 2026 · ทีม 3 คน
- เอกสารออกแบบ: [`docs/DESIGN.md`](docs/DESIGN.md) (Requirement, Use Case, Class Diagram, Class Contract, การตรวจสอบ)
- หน้าเว็บสรุปแบบ: [`docs/index.html`](docs/index.html) (เปิดในเบราว์เซอร์ได้เลย)
- ต้นแบบหน้าเว็บมูลนิธิ: [`web/index.html`](web/index.html) (ส่วนเสริม ใช้ข้อมูลสมมติ ไม่เชื่อมกับโปรแกรม Java)

> สถานะตอนนี้: **โครง (stub) ที่ compile ได้** ทุกคลาสมี signature ตาม Class Contract แล้ว เหลือเติม `// TODO` ตามที่รับผิดชอบ

## Compile & Run (ต้องใช้ Java 17 ขึ้นไป)

```bash
javac --release 17 -encoding UTF-8 -d out src/*.java
java -cp out Main
```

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
