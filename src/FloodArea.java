import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** FloodArea — พื้นที่ประสบภัย | ผู้รับผิดชอบ: สมาชิก 3 */
public class FloodArea {
    private static int nextId = 1;
    private static final String[] SEVERITY_LEVELS = {"Low", "Medium", "High", "Critical"};

    private final int areaId;
    private final String province;
    private final String district;
    private final String subdistrict;
    private String severityLevel;
    private int numberOfVictims;
    private final ArrayList<Beneficiary> beneficiaries = new ArrayList<>();

    public FloodArea(String province, String district, String subdistrict,
                     String severityLevel, int numberOfVictims) {
        this.province = requireText(province, "จังหวัด");
        this.district = requireText(district, "อำเภอ");
        this.subdistrict = requireText(subdistrict, "ตำบล");
        setSeverityLevel(severityLevel);
        setNumberOfVictims(numberOfVictims);
        this.areaId = nextId++;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + "ห้ามว่าง");
        }
        return value.trim();
    }

    public int getAreaId() { return areaId; }
    public String getProvince() { return province; }
    public String getDistrict() { return district; }
    public String getSubdistrict() { return subdistrict; }
    public String getSeverityLevel() { return severityLevel; }
    public int getNumberOfVictims() { return numberOfVictims; }

    public final void setSeverityLevel(String severityLevel) {
        if (!isValidSeverity(severityLevel)) {
            throw new IllegalArgumentException("ระดับความรุนแรงต้องเป็น Low, Medium, High หรือ Critical");
        }
        for (String level : SEVERITY_LEVELS) {
            if (level.equalsIgnoreCase(severityLevel.trim())) {
                this.severityLevel = level;
            }
        }
    }

    public final void setNumberOfVictims(int numberOfVictims) {
        if (numberOfVictims < 0) {
            throw new IllegalArgumentException("จำนวนผู้ประสบภัยห้ามติดลบ");
        }
        if (numberOfVictims < beneficiaries.size()) {
            throw new IllegalArgumentException("จำนวนผู้ประสบภัยต้องไม่น้อยกว่าผู้รับที่ลงทะเบียนแล้ว ("
                    + beneficiaries.size() + " คน)");
        }
        this.numberOfVictims = numberOfVictims;
    }

    /** false ถ้า null, ซ้ำ หรือผู้รับเต็มจำนวน numberOfVictims แล้ว */
    public boolean addBeneficiary(Beneficiary beneficiary) {
        if (beneficiary == null || beneficiaries.contains(beneficiary)
                || beneficiaries.size() >= numberOfVictims) {
            return false;
        }
        beneficiaries.add(beneficiary);
        return true;
    }

    public Beneficiary findBeneficiaryById(int beneficiaryId) {
        for (Beneficiary b : beneficiaries) {
            if (b.getBeneficiaryId() == beneficiaryId) {
                return b;
            }
        }
        return null;
    }

    public boolean hasBeneficiary(Beneficiary beneficiary) {
        return beneficiaries.contains(beneficiary);
    }

    public List<Beneficiary> getBeneficiaries() {
        return Collections.unmodifiableList(beneficiaries);
    }

    public void displayBeneficiaries() {
        System.out.println("ผู้รับความช่วยเหลือในพื้นที่ A" + areaId + " (" + beneficiaries.size()
                + "/" + numberOfVictims + " คน)");
        if (beneficiaries.isEmpty()) {
            System.out.println("  ยังไม่มีผู้ลงทะเบียน");
            return;
        }
        for (Beneficiary b : beneficiaries) {
            System.out.println("  " + b.getInfo());
        }
    }

    @Override
    public String toString() {
        return "[A" + areaId + "] ต." + subdistrict + " อ." + district + " จ." + province
                + " | ระดับ " + severityLevel + " | ผู้ประสบภัย " + numberOfVictims
                + " คน | ลงทะเบียนรับ " + beneficiaries.size() + " คน";
    }

    public static boolean isValidSeverity(String level) {
        if (level == null) {
            return false;
        }
        for (String valid : SEVERITY_LEVELS) {
            if (valid.equalsIgnoreCase(level.trim())) {
                return true;
            }
        }
        return false;
    }

    public static FloodArea findById(List<FloodArea> areas, int id) {
        for (FloodArea area : areas) {
            if (area.getAreaId() == id) {
                return area;
            }
        }
        return null;
    }
}
